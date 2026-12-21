// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import javax.swing.filechooser.FileFilter;

public class fez
extends FileFilter {
    private String cIj;
    private String fZM;

    public fez(String string, String string2) {
        this.fZM = "." + string.toLowerCase();
        this.cIj = string2;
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
        if (this.fZM.equals("") || this.fZM.equals(".*")) {
            return true;
        }
        return file.getAbsolutePath().toLowerCase().endsWith(this.fZM);
    }

    @Override
    public String getDescription() {
        return this.cIj;
    }
}

