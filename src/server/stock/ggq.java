// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileFilter;

final class ggq
implements FileFilter {
    final /* synthetic */ String hkq;

    ggq(String string) {
        this.hkq = string;
    }

    @Override
    public boolean accept(File file) {
        return file.getName().toLowerCase().contains(this.hkq);
    }
}

