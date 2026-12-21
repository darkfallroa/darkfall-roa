// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileFilter;

class hp
implements FileFilter {
    final /* synthetic */ kfj mC;

    hp(kfj kfj2) {
        this.mC = kfj2;
    }

    @Override
    public boolean accept(File file) {
        return file.getName().startsWith("inv_");
    }
}

