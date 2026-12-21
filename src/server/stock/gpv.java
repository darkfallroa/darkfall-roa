// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.OutputStream;

public class gpv
implements kix {
    @Override
    public boolean Hb() {
        return false;
    }

    @Override
    public void xc() {
    }

    @Override
    public InputStream dh(String string) {
        BufferedInputStream bufferedInputStream = null;
        try {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(string));
        }
        catch (FileNotFoundException fileNotFoundException) {
            System.out.println("SFFile not found when trying to load: " + fileNotFoundException);
        }
        return bufferedInputStream;
    }

    @Override
    public OutputStream Hc() {
        return null;
    }
}

