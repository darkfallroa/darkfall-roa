// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.MessageDigest;

public class nns {
    public static void main(String[] stringArray) {
        if (stringArray.length == 2) {
            if (stringArray[0].equals("create")) {
                System.exit(new nns().btv(stringArray[1]));
            } else if (stringArray[0].equals("check")) {
                System.exit(new nns().btw(stringArray[1]));
            }
        } else {
            System.out.println("Usage : java Checksum create [filename]\n        java Checksum check  [filename]");
        }
    }

    public int btv(String string) {
        try {
            byte[] byArray = this.btx(string);
            lqo lqo2 = new lqo(string + ".chk");
            FileOutputStream fileOutputStream = new FileOutputStream(lqo2);
            ((OutputStream)fileOutputStream).write(byArray);
            ((OutputStream)fileOutputStream).close();
            return 1;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return 0;
        }
    }

    public int btw(String string) {
        int n = 0;
        try {
            byte[] byArray = this.btx(string);
            byte[] byArray2 = new byte[byArray.length];
            lqo lqo2 = new lqo(string + ".chk");
            FileInputStream fileInputStream = new FileInputStream(lqo2);
            ((InputStream)fileInputStream).read(byArray2);
            if (new String(byArray2).equals(new String(byArray))) {
                System.out.println("Same!");
                n = 1;
            } else {
                System.out.println("Different!");
                n = 2;
            }
            ((InputStream)fileInputStream).close();
            return n;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return n;
        }
    }

    public byte[] btx(String string) {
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
}

