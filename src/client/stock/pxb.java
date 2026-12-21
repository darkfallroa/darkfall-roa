// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import javax.swing.filechooser.FileFilter;

public class pxb
extends FileFilter {
    private String Description = "Processable files";

    @Override
    public boolean accept(File file) {
        if (file == null) {
            System.out.println("SFFileChooserFileFilter.accept() --> ERROR: Gave me NULL as SFFile. w000t!");
            return false;
        }
        if (file.isDirectory()) {
            return true;
        }
        String string = file.getAbsolutePath().toLowerCase();
        return string.endsWith(".x") || string.endsWith(".sfm");
    }

    @Override
    public String getDescription() {
        return this.Description;
    }
}

