// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;
import spenefett.util.SFGUID;

public class bhz
extends bhr {
    private static final char[] jpg = "abcdefghijklmnopqrstuvwxyz0123456789".toCharArray();
    private Random cba = new Random();
    private SFGUID esz;
    private int dfe;
    private int jph;
    private String LastName;
    private String FirstName;
    private int Race;
    private int Gender;
    private String dfh;

    public bhz(bho bho2, SFGUID sFGUID, int n, int n2, String string, String string2, int n3, int n4, String string3) {
        super(bho2, 7);
        this.esz = sFGUID;
        this.dfe = n;
        this.jph = n2;
        this.LastName = string;
        this.FirstName = string2;
        this.Race = n3;
        this.Gender = n4;
        this.dfh = string3;
    }

    @Override
    protected void drz() {
        this.ate(0);
    }

    @Override
    protected void aaa(bhs bhs2, int n) {
        this.ate(n);
    }

    @Override
    protected void bmb() {
        String string = "Call updateAutologin(" + this.dfe + ",'" + this.dfh + "'," + (this.esz == null ? 0L : this.esz.getGUID()) + "," + this.jph + ",'" + this.FirstName + " " + this.LastName + "'," + this.dsa() + ",'" + this.dsb() + "')";
        this.aaa(new bht(this, string));
    }

    private String dsb() {
        char[] cArray = new char[3];
        for (int i = 0; i < 3; ++i) {
            cArray[i] = jpg[this.cba.nextInt(jpg.length)];
        }
        return new String(cArray);
    }

    private int dsa() {
        int n = this.Gender == 2 ? 1 : 2;
        switch (this.Race) {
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
}

