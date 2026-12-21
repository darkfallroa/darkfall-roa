// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileFilter;

class mwv
implements FileFilter {
    private boolean bnwv = false;

    public mwv(boolean bl) {
        this.bnwv = bl;
    }

    @Override
    public boolean accept(File file) {
        String string = file.getName().toLowerCase();
        if (this.bnwv) {
            return string.startsWith("r_") && string.endsWith(".xml");
        }
        return string.startsWith("s_") && string.endsWith(".xml");
    }
}

