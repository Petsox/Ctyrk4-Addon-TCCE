package cz.ctyrkaten.train.dev.client;

/** A line that does something when clicked. */
abstract class ActionRow extends TunerRow {

    private final String label;

    ActionRow(String label) {
        this.label = label;
    }

    @Override
    String label() {
        return label;
    }

    @Override
    String text() {
        return null;
    }

    @Override
    abstract void click();
}
