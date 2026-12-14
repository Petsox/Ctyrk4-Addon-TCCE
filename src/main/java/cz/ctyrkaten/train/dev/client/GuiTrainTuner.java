package cz.ctyrkaten.train.dev.client;

import cz.ctyrkaten.train.client.render.Ctyrk4RenderEnum;
import cz.ctyrkaten.train.client.render.RenderParam;
import cz.ctyrkaten.train.client.render.RenderSpec;
import cz.ctyrkaten.train.common.Ctyrk4_Addon_FoxTC;
import cz.ctyrkaten.train.common.entity.SeatedTrain;
import cz.ctyrkaten.train.common.library.Ctyrk4EnumTrains;
import cz.ctyrkaten.train.common.spec.TrainParam;
import cz.ctyrkaten.train.common.spec.TrainSpec;
import cz.ctyrkaten.train.dev.DevTools;
import cz.ctyrkaten.train.dev.SourceWriter;
import cz.ctyrkaten.train.dev.TuneMessage;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import train.common.api.EntityRollingStock;
import train.common.api.Locomotive;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Panel at the left edge of the screen with all constants of one train. The game keeps running behind it.
 * Values change with the - and + buttons, by scrolling over them or by clicking and typing. Right click puts back
 * the one from source. Scrolling over the labels moves a list that does not fit.
 */
public class GuiTrainTuner extends GuiScreen {

    private enum Tab {
        TRAIN("Train"), RENDER("Render"), PARTICLES("Particles"), SEATS("Seats");

        final String title;

        Tab(String title) {
            this.title = title;
        }
    }

    private static final int WIDTH = 214;
    private static final int ROW_HEIGHT = 11;
    private static final int ROWS_TOP = 39;
    /** Space for the buttons and the status line. */
    private static final int FOOTER_HEIGHT = 35;
    private static final int VALUE_X = 92;
    private static final int MINUS_X = 185;
    private static final int PLUS_X = 199;
    private static final int STEP_WIDTH = 12;
    /** Ticks a step button has to be held before it repeats. */
    private static final int REPEAT_DELAY = 8;
    private static final int PREVIEW_INTERVAL = 4;

    private static final int BUTTON_SAVE = 100;
    private static final int BUTTON_REVERT = 101;

    private static final int WHITE = 0xFFFFFF;
    private static final int GRAY = 0xA0A0A0;
    private static final int BLUE = 0x90B0FF;
    private static final int YELLOW = 0xFFE060;

    private final Ctyrk4EnumTrains train;
    private final EntityRollingStock entity;
    private final TrainSpec trainSpec;
    private final RenderSpec renderSpec;
    private final SeatRows seatRows;

    private Tab tab = Tab.TRAIN;
    private List<TunerRow> rows;
    private int firstRow;

    private GuiTextField editor;
    private int editedRow = -1;
    private int heldRow = -1;
    private int heldDirection;
    private int ticks;
    private int heldSince;
    private String status = "";

    /** @param entity the placed train that shows the particle preview */
    public GuiTrainTuner(Ctyrk4EnumTrains train, EntityRollingStock entity) {
        this.train = train;
        this.entity = entity;
        trainSpec = train.getSpec();
        renderSpec = Ctyrk4RenderEnum.valueOf(train.name()).getSpec();
        seatRows = new SeatRows(train, entity instanceof Locomotive);
        rows = createRows();
    }

    private List<TunerRow> createRows() {
        List<TunerRow> rows = new ArrayList<TunerRow>();
        switch (tab) {
            case TRAIN:
                for (TrainParam param : TrainParam.values()) {
                    rows.add(new TrainParamRow(param));
                }
                return rows;
            case RENDER:
                for (RenderParam param : RenderParam.values()) {
                    rows.add(new ParamRow<RenderParam>(renderSpec, param));
                }
                return rows;
            case PARTICLES:
                return ParticleRows.of(renderSpec);
            default:
                return seatRows.create();
        }
    }

    /** Shows at once here, the server then applies it to the trains and tells the other clients. */
    private class TrainParamRow extends ParamRow<TrainParam> {
        TrainParamRow(TrainParam param) {
            super(trainSpec, param);
        }

        @Override
        void set(double value) {
            super.set(value);
            DevTools.NETWORK.sendToServer(new TuneMessage(train, param, trainSpec.get(param)));
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public void initGui() {
        Keyboard.enableRepeatEvents(true);
        buttonList.clear();
        int tabWidth = (WIDTH - 8) / Tab.values().length;
        for (Tab each : Tab.values()) {
            GuiButton button = new GuiButton(each.ordinal(), 4 + each.ordinal() * tabWidth, 16, tabWidth - 1, 20, each.title);
            button.enabled = each != tab && (each != Tab.SEATS || entity instanceof SeatedTrain);
            buttonList.add(button);
        }
        int half = (WIDTH - 8) / 2;
        int bottom = height - FOOTER_HEIGHT + 2;
        buttonList.add(new GuiButton(BUTTON_SAVE, 4, bottom, half - 1, 20, "Save"));
        buttonList.add(new GuiButton(BUTTON_REVERT, 4 + half, bottom, half - 1, 20, "Revert"));
        stopEditing();
        scrollList(0);
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents(false);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    @Override
    protected void actionPerformed(GuiButton button) {
        applyEditor();
        if (button.id == BUTTON_SAVE) {
            save();
        } else if (button.id == BUTTON_REVERT) {
            revertAll();
        } else {
            tab = Tab.values()[button.id];
            firstRow = 0;
            status = tab == Tab.PARTICLES && !(entity instanceof Locomotive) ? "Only locomotives emit these" : "";
            rows = createRows();
            initGui();
        }
    }

    private void save() {
        try {
            SourceWriter.save(Ctyrk4EnumTrains.class, train.name(), trainSpec);
            SourceWriter.save(Ctyrk4RenderEnum.class, train.name(), renderSpec);
            status = "Saved to source";
        } catch (IOException e) {
            Ctyrk4_Addon_FoxTC.log.error("Could not save constants of " + train, e);
            status = e.getMessage();
        }
    }

    private void revertAll() {
        for (TrainParam param : TrainParam.values()) {
            if (trainSpec.isChanged(param)) new TrainParamRow(param).revert();
        }
        for (RenderParam param : RenderParam.values()) {
            renderSpec.set(param, renderSpec.getSource(param));
        }
        renderSpec.getSmoke().revert();
        renderSpec.getExplosion().revert();
        seatRows.revert();
        rows = createRows();
        scrollList(0);
        status = "Reverted to source";
    }

    private int visibleRows() {
        return Math.min(rows.size(), Math.max(1, (height - FOOTER_HEIGHT - ROWS_TOP) / ROW_HEIGHT));
    }

    private void scrollList(int by) {
        firstRow = Math.max(0, Math.min(rows.size() - visibleRows(), firstRow + by));
    }

    private static int rowY(int visibleIndex) {
        return ROWS_TOP + visibleIndex * ROW_HEIGHT;
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawRect(0, 0, WIDTH, height, 0xB0000000);
        fontRendererObj.drawStringWithShadow(trainSpec.getDisplayName() + " (" + train + ")", 4, 4, WHITE);

        int hovered = rowAt(mouseX, mouseY);
        for (int i = 0; i < visibleRows(); i++) {
            drawRow(firstRow + i, rowY(i), mouseX, firstRow + i == hovered);
        }

        String hint = hovered < 0 ? null : rows.get(hovered).hint();
        if (hint == null) hint = rows.size() > visibleRows() ? "Scroll over labels for more" : "Shift x10, ctrl /10";
        fontRendererObj.drawStringWithShadow(status.isEmpty() ? hint : status, 4, height - 10, status.isEmpty() ? GRAY : YELLOW);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    private void drawRow(int index, int y, int mouseX, boolean hovered) {
        TunerRow row = rows.get(index);
        if (hovered) drawRect(0, y - 1, WIDTH, y + ROW_HEIGHT - 1, 0x40FFFFFF);
        boolean hasValue = row.text() != null;
        fontRendererObj.drawStringWithShadow(row.label(), 4, y, hasValue ? GRAY : BLUE);
        if (!hasValue) return;
        if (index == editedRow) {
            editor.drawTextBox();
        } else {
            String text = fontRendererObj.trimStringToWidth(row.text(), MINUS_X - VALUE_X - 2);
            fontRendererObj.drawStringWithShadow(text, VALUE_X, y, row.isChanged() ? YELLOW : WHITE);
        }
        drawStepButton(MINUS_X, y, "-", hovered && isOver(MINUS_X, mouseX));
        drawStepButton(PLUS_X, y, "+", hovered && isOver(PLUS_X, mouseX));
    }

    private void drawStepButton(int x, int y, String label, boolean hovered) {
        drawRect(x, y - 1, x + STEP_WIDTH, y + ROW_HEIGHT - 2, hovered ? 0xFF8090C0 : 0xFF505050);
        drawCenteredString(fontRendererObj, label, x + STEP_WIDTH / 2, y, WHITE);
    }

    private static boolean isOver(int buttonX, int mouseX) {
        return mouseX >= buttonX && mouseX < buttonX + STEP_WIDTH;
    }

    private int rowAt(int mouseX, int mouseY) {
        if (mouseX < 0 || mouseX >= WIDTH || mouseY < ROWS_TOP - 1) return -1;
        int visibleIndex = (mouseY - ROWS_TOP + 1) / ROW_HEIGHT;
        return visibleIndex < visibleRows() ? firstRow + visibleIndex : -1;
    }

    private static double stepScale() {
        return isShiftKeyDown() ? 10 : isCtrlKeyDown() ? 0.1 : 1;
    }

    @Override
    public void handleMouseInput() {
        super.handleMouseInput();
        int wheel = Integer.signum(Mouse.getEventDWheel());
        if (wheel == 0) return;
        int mouseX = Mouse.getEventX() * width / mc.displayWidth;
        int mouseY = height - Mouse.getEventY() * height / mc.displayHeight - 1;
        onWheel(mouseX, mouseY, wheel);
    }

    private void onWheel(int mouseX, int mouseY, int direction) {
        int row = rowAt(mouseX, mouseY);
        if (row < 0) return;
        applyEditor();
        if (mouseX < VALUE_X && rows.size() > visibleRows()) {
            scrollList(-direction * 3);
        } else {
            step(row, direction);
        }
    }

    private void step(int row, int direction) {
        status = "";
        rows.get(row).step(direction, stepScale());
        refreshRows();
    }

    /** Adding and removing things changes which rows there are. */
    private void refreshRows() {
        rows = createRows();
        scrollList(0);
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int button) {
        int row = rowAt(mouseX, mouseY);
        int direction = isOver(MINUS_X, mouseX) ? -1 : isOver(PLUS_X, mouseX) ? 1 : 0;
        if (row < 0 || row != editedRow || direction != 0 || button == 1) applyEditor();
        if (row >= 0 && row < rows.size()) {
            boolean hasValue = rows.get(row).text() != null;
            if (button == 1) {
                rows.get(row).revert();
                refreshRows();
            } else if (!hasValue) {
                rows.get(row).click();
                refreshRows();
            } else if (direction != 0) {
                heldRow = row;
                heldDirection = direction;
                heldSince = ticks;
                step(row, direction);
            } else if (row != editedRow) {
                startEditing(row);
            }
        }
        super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    protected void keyTyped(char character, int key) {
        if (editor == null) {
            super.keyTyped(character, key);
        } else if (key == Keyboard.KEY_RETURN || key == Keyboard.KEY_NUMPADENTER) {
            applyEditor();
        } else if (key == Keyboard.KEY_ESCAPE) {
            stopEditing();
        } else {
            editor.textboxKeyTyped(character, key);
        }
    }

    @Override
    public void updateScreen() {
        ticks++;
        if (editor != null) editor.updateCursorCounter();
        if (!Mouse.isButtonDown(0)) heldRow = -1;
        if (heldRow >= 0 && heldRow < rows.size() && ticks - heldSince > REPEAT_DELAY) step(heldRow, heldDirection);
        if (entity.isDead || ticks % PREVIEW_INTERVAL != 0) return;
        if (tab == Tab.PARTICLES) ParticleRows.preview(entity, renderSpec);
        if (tab == Tab.SEATS) seatRows.preview(entity);
    }

    private void startEditing(int row) {
        status = "";
        editedRow = row;
        editor = new GuiTextField(fontRendererObj, VALUE_X, rowY(row - firstRow) - 1, MINUS_X - VALUE_X - 3, ROW_HEIGHT - 1);
        editor.setText(rows.get(row).text());
        editor.setFocused(true);
        editor.setSelectionPos(0);
    }

    private void stopEditing() {
        editedRow = -1;
        editor = null;
    }

    private void applyEditor() {
        if (editor == null) return;
        String text = editor.getText();
        int row = editedRow;
        stopEditing();
        try {
            rows.get(row).type(text);
            refreshRows();
        } catch (NumberFormatException e) {
            status = "Not a number: " + text;
        }
    }
}
