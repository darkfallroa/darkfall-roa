// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileFilter;

class ug
implements FileFilter {
    final /* synthetic */ crp RO;

    ug(crp crp2) {
        this.RO = crp2;
    }

    @Override
    public boolean accept(File file) {
        if (file.isFile() && !file.getName().endsWith(".xml")) {
            return false;
        }
        String string = file.getParentFile().getName();
        return !string.equals("audio") && !string.equals("shader") && !string.equals("detailtexture");
    }
}

