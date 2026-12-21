// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileFilter;

public class bbr
implements FileFilter {
    @Override
    public boolean accept(File file) {
        return file.getName().startsWith("inv_");
    }
}

