// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileFilter;

class mws
implements FileFilter {
    @Override
    public boolean accept(File file) {
        String string = file.getName().toLowerCase();
        return string.endsWith("statemanager.xml");
    }
}

