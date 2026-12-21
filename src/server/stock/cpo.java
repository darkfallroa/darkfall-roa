// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.MessageDigest;

public class cpo {
    public static void main(String[] stringArray) {
        if (stringArray.length == 2) {
            if (stringArray[0].equals("create")) {
                System.exit(new cpo().fz(stringArray[1]));
            } else if (stringArray[0].equals("check")) {
                System.exit(new cpo().fA(stringArray[1]));
            }
        } else {
            System.out.println("Usage : java Checksum create [filename]\n        java Checksum check  [filename]");
        }
    }

    public int fz(String string) {
        try {
            byte[] byArray = this.fB(string);
            jtz jtz2 = new jtz(string + ".chk");
            FileOutputStream fileOutputStream = new FileOutputStream(jtz2);
            ((OutputStream)fileOutputStream).write(byArray);
            ((OutputStream)fileOutputStream).close();
            return 1;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return 0;
        }
    }

    public int fA(String string) {
        int n2 = 0;
        try {
            byte[] byArray = this.fB(string);
            byte[] byArray2 = new byte[byArray.length];
            jtz jtz2 = new jtz(string + ".chk");
            FileInputStream fileInputStream = new FileInputStream(jtz2);
            ((InputStream)fileInputStream).read(byArray2);
            if (new String(byArray2).equals(new String(byArray))) {
                System.out.println("Same!");
                n2 = 1;
            } else {
                System.out.println("Different!");
                n2 = 2;
            }
            ((InputStream)fileInputStream).close();
            return n2;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return n2;
        }
    }

    public byte[] fB(String string) {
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
}

