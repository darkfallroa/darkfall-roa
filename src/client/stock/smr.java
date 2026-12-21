// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;

public final class smr {
    private static final String[] cxia = new String[]{"crash_report_title", "crash_report_message", "crash_report_pending_message", "crash_report_description_label", "crash_report_send", "crash_report_dont_send", "crash_report_sending", "crash_report_sent", "crash_report_failed", "crash_report_close"};

    private smr() {
    }

    public static void yri() {
        String string = System.getenv("LOCALAPPDATA");
        if (string == null || string.isEmpty()) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (String string2 : cxia) {
            String string3 = ntu.bus(string2);
            if (string3 == null) {
                string3 = ntu.cse(string2);
            }
            if (string3 == null) {
                nhv.acz("SFCrashReportStrings", "No translation for " + string2 + ", crash reporter strings not written");
                return;
            }
            stringBuilder.append(string2).append('=').append(string3.replace("\r", "").replace("\n", "\\n")).append('\n');
        }
        try {
            Path path = new File(string, "DarkfallRoA" + File.separator + "Crashes").toPath();
            Files.createDirectories(path, new FileAttribute[0]);
            Path path2 = path.resolve("reporter_strings.txt.tmp");
            Files.write(path2, stringBuilder.toString().getBytes(StandardCharsets.UTF_8), new OpenOption[0]);
            Files.move(path2, path.resolve("reporter_strings.txt"), StandardCopyOption.REPLACE_EXISTING);
        }
        catch (IOException iOException) {
            nhv.acz("SFCrashReportStrings", "Could not write the crash reporter strings: " + String.valueOf(iOException));
        }
    }
}

