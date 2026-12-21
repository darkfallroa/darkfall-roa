// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.FileInputStream;
import java.io.InputStream;
import java.security.MessageDigest;

public class ixx {
    public static byte[] fB(String string) {
        int n2;
        FileInputStream fileInputStream = new FileInputStream(string);
        byte[] byArray = new byte[1024];
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        do {
            if ((n2 = ((InputStream)fileInputStream).read(byArray)) <= 0) continue;
            messageDigest.update(byArray, 0, n2);
        } while (n2 != -1);
        ((InputStream)fileInputStream).close();
        return messageDigest.digest();
    }

    public static String oQ(String string) {
        byte[] byArray = ixx.fB(string);
        String string2 = "";
        for (int i2 = 0; i2 < byArray.length; ++i2) {
            string2 = string2 + Integer.toString((byArray[i2] & 0xFF) + 256, 16).substring(1);
        }
        return string2;
    }

    public static void main(String[] stringArray) {
        try {
            System.out.println(ixx.oQ("apache-tomcat-5.5.17.exe"));
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}

