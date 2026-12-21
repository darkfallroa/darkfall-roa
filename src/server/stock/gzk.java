// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileFilter;

class gzk
implements FileFilter {
    final /* synthetic */ gwc hPw;

    gzk(gwc gwc2) {
        this.hPw = gwc2;
    }

    @Override
    public boolean accept(File file) {
        String string = file.getName().toLowerCase();
        return string.startsWith("r_") && string.endsWith(".xml");
    }
}

