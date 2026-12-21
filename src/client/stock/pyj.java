// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileFilter;
import spenefett.worldbuilder.managers.SFLevelConverter;

public class pyj
implements FileFilter {
    final /* synthetic */ SFLevelConverter cbxg;

    public pyj(SFLevelConverter sFLevelConverter) {
        this.cbxg = sFLevelConverter;
    }

    @Override
    public boolean accept(File file) {
        String string = file.getName();
        return file.isDirectory() && !string.startsWith(".") && (this.cbxg.uhi() == null || this.byv(string));
    }

    private boolean byv(String string) {
        for (String string2 : this.cbxg.uhi()) {
            if (!string.equals(string2)) continue;
            return true;
        }
        return false;
    }
}

