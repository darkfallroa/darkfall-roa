// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileFilter;

class ial
implements FileFilter {
    final /* synthetic */ bqz fTS;

    ial(bqz bqz2) {
        this.fTS = bqz2;
    }

    @Override
    public boolean accept(File file) {
        String string = file.getName();
        return file.isDirectory() && !string.startsWith(".") && (this.fTS.Vt() == null || this.nn(string));
    }

    private boolean nn(String string) {
        for (String string2 : this.fTS.Vt()) {
            if (!string.startsWith(string2)) continue;
            return true;
        }
        return false;
    }
}

