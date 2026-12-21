// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;
import spenefett.util.SFGUID;

public class inl
extends ebf {
    private static final char[] iZe = "abcdefghijklmnopqrstuvwxyz0123456789".toCharArray();
    private Random cmN = new Random();
    private SFGUID L;
    private int M;
    private int OM;
    private String LastName;
    private String FirstName;
    private int Race;
    private int Gender;
    private String OO;

    public inl(fdn fdn2, SFGUID sFGUID, int n2, int n3, String string, String string2, int n4, int n5, String string3) {
        super(fdn2, 7);
        this.L = sFGUID;
        this.M = n2;
        this.OM = n3;
        this.LastName = string;
        this.FirstName = string2;
        this.Race = n4;
        this.Gender = n5;
        this.OO = string3;
    }

    @Override
    protected void ni() {
        this.pO(0);
    }

    @Override
    protected void a(ebt ebt2, int n2) {
        this.pO(n2);
    }

    @Override
    protected void start() {
        String string = "Call updateAutologin(" + this.M + "," + "'" + this.OO + "'" + "," + (this.L == null ? 0L : this.L.getGUID()) + "," + this.OM + "," + "'" + this.FirstName + " " + this.LastName + "'" + "," + this.bHd() + "," + "'" + this.bHc() + "'" + ")";
        this.a(new ckc(this, string));
    }

    private String bHc() {
        char[] cArray = new char[3];
        for (int i2 = 0; i2 < 3; ++i2) {
            cArray[i2] = iZe[this.cmN.nextInt(iZe.length)];
        }
        return new String(cArray);
    }

    private int bHd() {
        int n2 = this.Gender == 2 ? 1 : 2;
        switch (this.Race) {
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
}

