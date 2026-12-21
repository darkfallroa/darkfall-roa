// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileFilter;
import spenefett.worldbuilder.managers.SFLevelConverter;

public class pyk
implements FileFilter {
    public pyk(SFLevelConverter sFLevelConverter) {
    }

    @Override
    public boolean accept(File file) {
        return file.isDirectory() && file.getName().startsWith("dungeon");
    }
}

