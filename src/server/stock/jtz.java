// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileFilter;
import java.io.FilenameFilter;

public class jtz
extends File {
    public static final String separator = "/";

    public jtz(String string) {
        super(string);
    }

    public jtz(jtz jtz2, String string) {
        super(jtz2, string);
    }

    public jtz[] bUB() {
        return this.b(super.listFiles());
    }

    public jtz[] a(FilenameFilter filenameFilter) {
        return this.b(super.listFiles(filenameFilter));
    }

    public jtz[] a(FileFilter fileFilter) {
        return this.b(super.listFiles(fileFilter));
    }

    public jtz bUC() {
        File file = super.getParentFile();
        if (file == null) {
            return null;
        }
        return new jtz(file.getAbsolutePath());
    }

    public jtz bUD() {
        File file = super.getCanonicalFile();
        if (file == null) {
            return null;
        }
        return new jtz(this.getCanonicalPath());
    }

    public jtz bUE() {
        try {
            return new jtz(this.getAbsolutePath());
        }
        catch (Exception exception) {
            return null;
        }
    }

    private jtz[] b(File[] fileArray) {
        if (fileArray == null) {
            jtz[] jtzArray = new jtz[]{};
            return jtzArray;
        }
        jtz[] jtzArray = new jtz[fileArray.length];
        for (int i2 = 0; i2 < fileArray.length; ++i2) {
            jtzArray[i2] = new jtz(fileArray[i2].getAbsolutePath());
        }
        return jtzArray;
    }
}

