// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FilenameFilter;

class ozg
implements FilenameFilter {
    final /* synthetic */ File bzfd;

    ozg(ozc ozc2, File file) {
        this.bzfd = file;
    }

    @Override
    public boolean accept(File file, String string) {
        return file.equals(this.bzfd) && string.contains("_spawns_") && string.endsWith("xml");
    }
}

