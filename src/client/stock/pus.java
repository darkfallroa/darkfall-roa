// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileFilter;

class pus
implements FileFilter {
    pus(pur pur2) {
    }

    @Override
    public boolean accept(File file) {
        return file.isDirectory() && !file.getName().toLowerCase().contains("svn") || file.getName().toLowerCase().endsWith(".xml") && file.getName().toLowerCase().contains("quest_targets");
    }

    public String getDescription() {
        return "Xml files.";
    }
}

