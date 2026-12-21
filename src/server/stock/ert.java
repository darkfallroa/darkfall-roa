// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FilenameFilter;

class ert
implements FilenameFilter {
    final /* synthetic */ File eaa;
    final /* synthetic */ gmt fzf;

    ert(gmt gmt2, File file) {
        this.fzf = gmt2;
        this.eaa = file;
    }

    @Override
    public boolean accept(File file, String string) {
        return file.equals(this.eaa) && string.contains("_spawns_") && string.endsWith("xml");
    }
}

