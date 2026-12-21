// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileFilter;

public class muu
extends javax.swing.filechooser.FileFilter
implements FileFilter {
    private String[] bnla = new String[]{"log", "txt"};

    public muu() {
    }

    public muu(String[] stringArray) {
        assert (stringArray != null);
        this.bnla = stringArray;
    }

    @Override
    public boolean accept(File file) {
        if (file.isFile()) {
            String string = file.getName().toLowerCase();
            String string2 = string.substring(string.lastIndexOf(46) + 1, string.length());
            for (int i = 0; i < this.bnla.length; ++i) {
                if (!this.bnla[i].equalsIgnoreCase(string2)) continue;
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public String getDescription() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Filter for [ ");
        for (int i = 0; i < this.bnla.length; ++i) {
            if (i > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(this.bnla[i]);
        }
        stringBuilder.append(" ]");
        return stringBuilder.toString();
    }
}

