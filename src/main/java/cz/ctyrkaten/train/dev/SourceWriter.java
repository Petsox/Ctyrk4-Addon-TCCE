package cz.ctyrkaten.train.dev;

import com.google.common.base.Charsets;
import com.google.common.io.Files;
import cz.ctyrkaten.train.common.spec.ParamSet;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Writes tuned values back into the enum they came from. Touches only the builder calls that changed. */
public final class SourceWriter {

    private SourceWriter() {
    }

    /**
     * @param constant name of the enum constant to edit
     * @return the edited file
     * @throws IOException also when the source or the constant in it cannot be found, nothing is written then
     */
    public static File save(Class<? extends Enum<?>> enumClass, String constant, ParamSet<?> values) throws IOException {
        File file = findSource(enumClass);
        String source = Files.toString(file, Charsets.UTF_8);
        Files.write(update(source, constant, values.changedCalls()), file, Charsets.UTF_8);
        values.markSaved();
        return file;
    }

    /** The game runs either in the project folder or in its run folder. */
    private static File findSource(Class<?> type) throws IOException {
        String path = "src/main/java/" + type.getName().replace('.', '/') + ".java";
        File folder = new File("").getAbsoluteFile();
        while (folder != null) {
            File file = new File(folder, path);
            if (file.isFile()) return file;
            folder = folder.getParentFile();
        }
        throw new IOException("Source not found: " + path);
    }

    static String update(String source, String constant, Map<String, String> calls) throws IOException {
        Matcher start = Pattern.compile("(?m)^[ \\t]*" + Pattern.quote(constant) + "\\(").matcher(source);
        if (!start.find()) throw new IOException("No " + constant + " in source");
        int end = closingBracket(source, start.end() - 1);
        String entry = source.substring(start.end(), end);
        for (Map.Entry<String, String> call : calls.entrySet()) {
            entry = replaceCall(entry, call.getKey(), call.getValue());
        }
        return source.substring(0, start.end()) + entry + source.substring(end);
    }

    private static String replaceCall(String entry, String call, String replacement) throws IOException {
        Matcher existing = Pattern.compile("\\." + call + "\\(").matcher(entry);
        if (!existing.find()) return entry + replacement;
        int from = existing.start();
        int to = closingBracket(entry, existing.end() - 1) + 1;
        if (replacement.isEmpty()) {
            while (Character.isWhitespace(entry.charAt(from - 1))) from--;
        }
        return entry.substring(0, from) + replacement + entry.substring(to);
    }

    private static int closingBracket(String source, int open) throws IOException {
        int depth = 0;
        boolean quoted = false;
        for (int i = open; i < source.length(); i++) {
            char c = source.charAt(i);
            if (c == '"') quoted = !quoted;
            if (quoted) continue;
            if (c == '(') depth++;
            if (c == ')' && --depth == 0) return i;
        }
        throw new IOException("Unbalanced brackets in source");
    }
}
