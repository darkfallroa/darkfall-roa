// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.zip.Checksum;

public class dcw {
    public static long a(Checksum checksum, jtz jtz2) {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(jtz2));
            byte[] byArray = new byte[1024];
            int n2 = 0;
            while ((n2 = bufferedInputStream.read(byArray)) >= 0) {
                checksum.update(byArray, 0, n2);
            }
            bufferedInputStream.close();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        return checksum.getValue();
    }

    public static void main(String[] stringArray) {
        if (stringArray.length != 1) {
            System.err.println("Usage: java ComputeCRC32 <file>");
            System.exit(1);
        }
    }
}

