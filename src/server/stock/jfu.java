// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Random;

public class jfu
extends ebf {
    private static final char[] iZe = "abcdefghijklmnopqrstuvwxyz0123456789".toCharArray();
    private Random cmN = new Random();
    private int QL;
    private int jyy;
    private int jyz;
    private String jyA;
    private String jyB;
    private String jyC;

    public jfu(fdn fdn2, int n2, String string, String string2, String string3, int n3, int n4) {
        super(fdn2, 2);
        this.QL = n2;
        this.jyy = n3;
        this.jyz = n4;
        this.jyA = string;
        this.jyB = string2;
        this.jyC = string3;
    }

    int bHd() {
        int n2 = this.jyy == 2 ? 1 : 2;
        switch (this.jyz) {
            case 1: {
                return n2;
            }
            case 2: {
                return n2 + 2;
            }
            case 3: {
                return n2 + 4;
            }
            case 4: {
                return n2 + 6;
            }
            case 5: {
                return n2 + 8;
            }
            case 6: {
                return n2 + 10;
            }
        }
        assert (false);
        return 0;
    }

    @Override
    protected void ni() {
        this.pO(0);
    }

    @Override
    protected void a(ebt ebt2, int n2) {
        this.pO(n2);
    }

    private String bHc() {
        char[] cArray = new char[3];
        for (int i2 = 0; i2 < 3; ++i2) {
            cArray[i2] = iZe[this.cmN.nextInt(iZe.length)];
        }
        return new String(cArray);
    }

    private String b(byte[] byArray) {
        String string = "";
        for (int i2 = 0; i2 < byArray.length; ++i2) {
            String string2;
            short s2 = byArray[i2];
            if (s2 < 0) {
                s2 = (short)(s2 + 256);
            }
            if ((string2 = Integer.toHexString(s2)).length() < 2) {
                string2 = "0" + string2;
            }
            string = string + string2;
        }
        return string;
    }

    private String Y(String string, String string2) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(string2.getBytes());
            String string3 = this.b(messageDigest.digest());
            messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(string3.getBytes());
            messageDigest.update(string.getBytes());
            string3 = this.b(messageDigest.digest());
            return string3;
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            return "";
        }
    }

    @Override
    public void start() {
        if (this.jyC == null) {
            this.pO(1);
            return;
        }
        String string = this.bHc();
        String string2 = this.Y(string, this.jyC);
        if (string2.length() == 0) {
            this.pO(1);
            return;
        }
        String string3 = "Call CreateUser(" + this.QL + "," + "'" + this.jyB + " " + this.jyA + "'" + "," + this.bHd() + "," + "'" + string + "'" + "," + "'" + string2 + "'" + ")";
        this.a(new ckc(this, string3));
    }
}

