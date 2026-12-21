// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileFilter;

public class fyp
implements FileFilter {
    private String gZC = null;

    public fyp(String string) {
        this.gZC = "." + string.toLowerCase();
    }

    @Override
    public boolean accept(File file) {
        if (file.isFile()) {
            return file.getAbsolutePath().toLowerCase().endsWith(this.gZC);
        }
        return true;
    }
}

