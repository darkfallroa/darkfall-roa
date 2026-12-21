// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileFilter;

public class kyr
implements FileFilter {
    private String kPN = null;
    private boolean kPO = true;
    private boolean kPP = false;

    public kyr(String string) {
        this.kPN = string.toLowerCase();
    }

    public kyr(String string, boolean bl2, boolean bl3) {
        this.kPN = string.toLowerCase();
        this.kPO = bl2;
        this.kPP = bl3;
    }

    @Override
    public boolean accept(File file) {
        if (file.isFile()) {
            if (this.kPO) {
                return file.getAbsolutePath().toLowerCase().contains(this.kPN);
            }
            return false;
        }
        if (this.kPP) {
            return file.getAbsolutePath().toLowerCase().contains(this.kPN);
        }
        return false;
    }

    public boolean civ() {
        return this.kPP;
    }

    public void on(boolean bl2) {
        this.kPP = bl2;
    }

    public boolean ciw() {
        return this.kPO;
    }

    public void oo(boolean bl2) {
        this.kPO = bl2;
    }
}

