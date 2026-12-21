// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileFilter;

class ipt
implements FileFilter {
    private boolean jdi = false;

    public ipt(boolean bl2) {
        this.jdi = bl2;
    }

    @Override
    public boolean accept(File file) {
        String string = file.getName().toLowerCase();
        if (this.jdi) {
            return string.startsWith("r_") && string.endsWith(".xml");
        }
        return string.startsWith("s_") && string.endsWith(".xml");
    }
}

