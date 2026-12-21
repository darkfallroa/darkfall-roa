// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class lov
extends lop {
    private final ndf beeo;

    public lov(lpe lpe2, SFGUID sFGUID, ndf ndf2) {
        super(lpe2, sFGUID);
        assert (ndf2 != null);
        this.beeo = ndf2;
    }

    public final void bih(boolean bl) {
        this.becu.aaa(this.becv, bl, new int[0]);
    }

    public final void qkf() {
        this.becu.blh(this.becv);
    }

    public final void aaa(int n, int n2, int n3, int n4, int n5, int n6) {
        assert (nfe.dwt(n6));
        lni lni2 = new lni(n, n2, n3, n4, n5);
        this.beeo.aah(lni2);
    }

    @Override
    protected String mcv() {
        return "Winmsg";
    }
}

