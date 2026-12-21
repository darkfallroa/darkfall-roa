// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileFilter;
import java.io.FilenameFilter;

public class lqo
extends File {
    public static final String bejs = "/";

    public lqo(String string) {
        super(string);
    }

    public lqo(lqo lqo2, String string) {
        super(lqo2, string);
    }

    public lqo[] qlt() {
        return this.aaa(super.listFiles());
    }

    public lqo[] aaa(FilenameFilter filenameFilter) {
        return this.aaa(super.listFiles(filenameFilter));
    }

    public lqo[] aaa(FileFilter fileFilter) {
        return this.aaa(super.listFiles(fileFilter));
    }

    public lqo qlu() {
        File file = super.getParentFile();
        if (file == null) {
            return null;
        }
        return new lqo(file.getAbsolutePath());
    }

    public lqo qlv() {
        File file = super.getCanonicalFile();
        if (file == null) {
            return null;
        }
        return new lqo(this.getCanonicalPath());
    }

    public lqo qlw() {
        try {
            return new lqo(this.getAbsolutePath());
        }
        catch (Exception exception) {
            return null;
        }
    }

    private lqo[] aaa(File[] fileArray) {
        if (fileArray == null) {
            lqo[] lqoArray = new lqo[]{};
            return lqoArray;
        }
        lqo[] lqoArray = new lqo[fileArray.length];
        for (int i = 0; i < fileArray.length; ++i) {
            lqoArray[i] = new lqo(fileArray[i].getAbsolutePath());
        }
        return lqoArray;
    }

    @Override
    public /* synthetic */ File[] listFiles(FileFilter fileFilter) {
        return this.aaa(fileFilter);
    }

    @Override
    public /* synthetic */ File[] listFiles(FilenameFilter filenameFilter) {
        return this.aaa(filenameFilter);
    }

    @Override
    public /* synthetic */ File[] listFiles() {
        return this.qlt();
    }

    @Override
    public /* synthetic */ File getCanonicalFile() {
        return this.qlv();
    }

    @Override
    public /* synthetic */ File getAbsoluteFile() {
        return this.qlw();
    }

    @Override
    public /* synthetic */ File getParentFile() {
        return this.qlu();
    }
}

