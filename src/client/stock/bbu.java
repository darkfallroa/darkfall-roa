// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileFilter;

class bbu
implements FileFilter {
    bbu(bbt bbt2) {
    }

    @Override
    public boolean accept(File file) {
        return file.getName().startsWith("inv_");
    }
}

