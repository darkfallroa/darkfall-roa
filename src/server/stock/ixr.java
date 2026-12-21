// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import javax.swing.filechooser.FileFilter;

public class ixr
extends FileFilter {
    private String cIj;
    private String fZM;

    public ixr(String string, String string2) {
        this.fZM = string;
        this.cIj = string2;
    }

    @Override
    public boolean accept(File file) {
        if (file != null) {
            if (file.isDirectory()) {
                return true;
            }
            String string = this.f(file);
            if (string != null && string.equals(this.fZM)) {
                return true;
            }
        }
        return false;
    }

    private String f(File file) {
        String string;
        int n2;
        if (file != null && (n2 = (string = file.getName()).lastIndexOf(46)) > 0 && n2 < string.length() - 1) {
            return string.substring(n2 + 1).toLowerCase();
        }
        return null;
    }

    @Override
    public String getDescription() {
        return this.cIj;
    }
}

