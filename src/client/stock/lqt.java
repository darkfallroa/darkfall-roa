// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.OutputStream;

public class lqt
implements lqu {
    @Override
    public boolean qmb() {
        return false;
    }

    @Override
    public void bgf() {
    }

    @Override
    public InputStream bfn(String string) {
        BufferedInputStream bufferedInputStream = null;
        try {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(string));
        }
        catch (FileNotFoundException fileNotFoundException) {
            System.out.println("SFFile not found when trying to load: " + String.valueOf(fileNotFoundException));
        }
        return bufferedInputStream;
    }

    @Override
    public OutputStream qmc() {
        return null;
    }
}

