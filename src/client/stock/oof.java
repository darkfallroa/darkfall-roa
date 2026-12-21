// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import javax.swing.filechooser.FileFilter;

class oof
extends FileFilter {
    oof(ooe ooe2) {
    }

    @Override
    public boolean accept(File file) {
        if (file.isDirectory()) {
            return true;
        }
        String string = file.getName().toLowerCase();
        return string.endsWith(".xml") || string.endsWith(".xlk");
    }

    @Override
    public String getDescription() {
        return "XML Files or xml link files (*.xml;*.xlk)";
    }
}

