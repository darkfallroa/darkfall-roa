// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import javax.swing.filechooser.FileFilter;

public class pxc
extends FileFilter {
    private String Description;
    private String cbsi;

    public pxc(String string, String string2) {
        this.cbsi = string;
        this.Description = string2;
    }

    @Override
    public boolean accept(File file) {
        if (file != null) {
            if (file.isDirectory()) {
                return true;
            }
            String string = this.aai(file);
            if (string != null && string.equals(this.cbsi)) {
                return true;
            }
        }
        return false;
    }

    private String aai(File file) {
        String string;
        int n;
        if (file != null && (n = (string = file.getName()).lastIndexOf(46)) > 0 && n < string.length() - 1) {
            return string.substring(n + 1).toLowerCase();
        }
        return null;
    }

    @Override
    public String getDescription() {
        return this.Description;
    }
}

