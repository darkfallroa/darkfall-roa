// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import javax.swing.filechooser.FileFilter;

public class pxa
extends FileFilter {
    private String Description;
    private String cbsi;

    public pxa(String string, String string2) {
        this.cbsi = "." + string.toLowerCase();
        this.Description = string2;
    }

    @Override
    public boolean accept(File file) {
        if (file == null) {
            System.out.println("SFFileChooserFileFilter.accept() --> ERROR: Gave me NULL as SFFile. w000t!");
            return false;
        }
        if (file.isDirectory()) {
            return true;
        }
        if (this.cbsi.equals("") || this.cbsi.equals(".*")) {
            return true;
        }
        return file.getAbsolutePath().toLowerCase().endsWith(this.cbsi);
    }

    @Override
    public String getDescription() {
        return this.Description;
    }
}

