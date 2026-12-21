// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.FileInputStream;
import java.io.InputStream;
import java.security.MessageDigest;

public class nnu {
    public static byte[] btx(String string) {
        int n;
        FileInputStream fileInputStream = new FileInputStream(string);
        byte[] byArray = new byte[1024];
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        do {
            if ((n = ((InputStream)fileInputStream).read(byArray)) <= 0) continue;
            messageDigest.update(byArray, 0, n);
        } while (n != -1);
        ((InputStream)fileInputStream).close();
        return messageDigest.digest();
    }

    public static String bty(String string) {
        byte[] byArray = nnu.btx(string);
        Object object = "";
        for (int i = 0; i < byArray.length; ++i) {
            object = (String)object + Integer.toString((byArray[i] & 0xFF) + 256, 16).substring(1);
        }
        return object;
    }

    public static void main(String[] stringArray) {
        try {
            System.out.println(nnu.bty("apache-tomcat-5.5.17.exe"));
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}

