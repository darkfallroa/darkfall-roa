// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FilenameFilter;

class pmm
implements FilenameFilter {
    final /* synthetic */ File caqs;

    pmm(pml pml2, File file) {
        this.caqs = file;
    }

    @Override
    public boolean accept(File file, String string) {
        boolean bl = file.equals(this.caqs);
        boolean bl2 = !string.startsWith("gamelogic");
        boolean bl3 = string.contains("spawns");
        boolean bl4 = string.endsWith("xml");
        return bl && bl2 && bl3 && bl4;
    }
}

