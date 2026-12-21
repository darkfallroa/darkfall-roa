// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileFilter;

class gsp
implements FileFilter {
    final /* synthetic */ hx hCK;

    gsp(hx hx2) {
        this.hCK = hx2;
    }

    @Override
    public boolean accept(File file) {
        return file.isDirectory() && !file.getName().toLowerCase().contains("svn") || file.getName().toLowerCase().endsWith(".xml") && file.getName().toLowerCase().contains("quest_targets");
    }

    public String getDescription() {
        return "Xml files.";
    }
}

