// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileFilter;

public class lrc
implements FileFilter {
    private String bekp = null;
    private boolean bekq = true;
    private boolean bekr = false;

    public lrc(String string) {
        this.bekp = string.toLowerCase();
    }

    public lrc(String string, boolean bl, boolean bl2) {
        this.bekp = string.toLowerCase();
        this.bekq = bl;
        this.bekr = bl2;
    }

    @Override
    public boolean accept(File file) {
        if (file.isFile()) {
            if (this.bekq) {
                return file.getAbsolutePath().toLowerCase().contains(this.bekp);
            }
            return false;
        }
        if (this.bekr) {
            return file.getAbsolutePath().toLowerCase().contains(this.bekp);
        }
        return false;
    }

    public boolean qme() {
        return this.bekr;
    }

    public void bim(boolean bl) {
        this.bekr = bl;
    }

    public boolean qmf() {
        return this.bekq;
    }

    public void bin(boolean bl) {
        this.bekq = bl;
    }
}

