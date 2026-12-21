// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FilenameFilter;

class cue
implements FilenameFilter {
    final /* synthetic */ File eaa;
    final /* synthetic */ kra eab;

    cue(kra kra2, File file) {
        this.eab = kra2;
        this.eaa = file;
    }

    @Override
    public boolean accept(File file, String string) {
        boolean bl2 = file.equals(this.eaa);
        boolean bl3 = !string.startsWith("gamelogic");
        boolean bl4 = string.contains("spawns");
        boolean bl5 = string.endsWith("xml");
        return bl2 && bl3 && bl4 && bl5;
    }
}

