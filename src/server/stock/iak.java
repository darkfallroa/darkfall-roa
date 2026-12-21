// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileFilter;

class iak
implements FileFilter {
    final /* synthetic */ bqz fTS;

    iak(bqz bqz2) {
        this.fTS = bqz2;
    }

    @Override
    public boolean accept(File file) {
        return file.isDirectory() && file.getName().startsWith("dungeon");
    }
}

