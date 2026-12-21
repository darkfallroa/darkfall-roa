// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileFilter;

public class lrb
implements FileFilter {
    private String beko = null;

    public lrb(String string) {
        this.beko = "." + string.toLowerCase();
    }

    @Override
    public boolean accept(File file) {
        if (file.isFile()) {
            return file.getAbsolutePath().toLowerCase().endsWith(this.beko);
        }
        return true;
    }
}

