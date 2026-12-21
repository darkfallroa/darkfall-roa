// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Random;

public class bhv
extends bhr {
    private static final char[] jor = "abcdefghijklmnopqrstuvwxyz0123456789".toCharArray();
    private Random cba = new Random();
    private int joo;
    private int jos;
    private int jot;
    private String jou;
    private String jov;
    private String jow;

    public bhv(bho bho2, int n, String string, String string2, String string3, int n2, int n3) {
        super(bho2, 2);
        this.joo = n;
        this.jos = n2;
        this.jot = n3;
        this.jou = string;
        this.jov = string2;
        this.jow = string3;
    }

    int dsa() {
        int n = this.jos == 2 ? 1 : 2;
        switch (this.jot) {
            case 1: {
                return n;
            }
            case 2: {
                return n + 2;
            }
            case 3: {
                return n + 4;
            }
            case 4: {
                return n + 6;
            }
            case 5: {
                return n + 8;
            }
            case 6: {
                return n + 10;
            }
        }
        assert (false);
        return 0;
    }

    @Override
    protected void drz() {
        this.ate(0);
    }

    @Override
    protected void aaa(bhs bhs2, int n) {
        this.ate(n);
    }

    private String dsb() {
        char[] cArray = new char[3];
        for (int i = 0; i < 3; ++i) {
            cArray[i] = jor[this.cba.nextInt(jor.length)];
        }
        return new String(cArray);
    }

    private String aaa(byte[] byArray) {
        Object object = "";
        for (int i = 0; i < byArray.length; ++i) {
            Object object2;
            short s = byArray[i];
            if (s < 0) {
                s = (short)(s + 256);
            }
            if (((String)(object2 = Integer.toHexString(s))).length() < 2) {
                object2 = "0" + (String)object2;
            }
            object = (String)object + (String)object2;
        }
        return object;
    }

    private String aap(String string, String string2) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(string2.getBytes());
            String string3 = this.aaa(messageDigest.digest());
            messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(string3.getBytes());
            messageDigest.update(string.getBytes());
            string3 = this.aaa(messageDigest.digest());
            return string3;
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            return "";
        }
    }

    @Override
    public void bmb() {
        if (this.jow == null) {
            this.ate(1);
            return;
        }
        String string = this.dsb();
        String string2 = this.aap(string, this.jow);
        if (string2.length() == 0) {
            this.ate(1);
            return;
        }
        String string3 = "Call CreateUser(" + this.joo + ",'" + this.jov + " " + this.jou + "'," + this.dsa() + ",'" + string + "','" + string2 + "')";
        this.aaa(new bht(this, string3));
    }
}

