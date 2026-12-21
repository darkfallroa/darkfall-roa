// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileFilter;

public class bbz
implements FileFilter {
    final /* synthetic */ String icb;

    public bbz(String string) {
        this.icb = string;
    }

    @Override
    public boolean accept(File file) {
        return file.getName().toLowerCase().contains(this.icb);
    }
}

