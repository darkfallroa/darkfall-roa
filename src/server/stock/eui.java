// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class eui
extends dbm {
    public static final int fBh = 0;
    public static final int fBi = 1;
    private int fBj = -1;
    private SFGUID kb = null;

    public eui() {
        super(19994);
    }

    public int aIl() {
        return this.fBj;
    }

    public void rx(int n2) {
        this.fBj = n2;
    }

    public SFGUID el() {
        return this.kb;
    }

    public void r(SFGUID sFGUID) {
        this.kb = sFGUID;
    }
}

