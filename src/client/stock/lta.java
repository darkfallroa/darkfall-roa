// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FilenameFilter;

class lta
implements FilenameFilter {
    lta() {
    }

    @Override
    public boolean accept(File file, String string) {
        return string.contains(".xml");
    }
}

