// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class atf
extends atj {
    public static final int gnx = 1;
    public static final int gny = 2;
    public static final int gnz = 3;
    public static final int goa = 4;
    public static final int gob = 5;
    public SFGUID GUID = null;
    public int goc = 0;
    public float god = 0.0f;

    public atf() {
        super(13);
    }

    @Override
    protected void aab(asq asq2) {
        super.aab(asq2);
        atf atf2 = (atf)asq2;
        atf2.GUID = this.GUID;
        atf2.goc = this.goc;
        atf2.god = this.god;
    }
}

