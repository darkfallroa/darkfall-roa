// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileFilter;

public class cvx
extends javax.swing.filechooser.FileFilter
implements FileFilter {
    private String[] eeu = new String[]{"log", "txt"};

    public cvx() {
    }

    public cvx(String[] stringArray) {
        assert (stringArray != null);
        this.eeu = stringArray;
    }

    @Override
    public boolean accept(File file) {
        if (file.isFile()) {
            String string = file.getName().toLowerCase();
            String string2 = string.substring(string.lastIndexOf(46) + 1, string.length());
            for (int i2 = 0; i2 < this.eeu.length; ++i2) {
                if (!this.eeu[i2].equalsIgnoreCase(string2)) continue;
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
        for (int i2 = 0; i2 < this.eeu.length; ++i2) {
            if (i2 > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(this.eeu[i2]);
        }
        stringBuilder.append(" ]");
        return stringBuilder.toString();
    }
}

