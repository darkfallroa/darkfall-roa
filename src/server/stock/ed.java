// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;

public class ed {
    protected static final hlf gJ = hlf.ioy;
    private final Map gK = new HashMap();
    private final Map gL = new HashMap();
    public final aps gM = new hde(this);
    public final esj gN = new hdc(this);

    private boolean a(ibw ibw2) {
        fak fak2 = (fak)this.gK.get(ibw2.iJA);
        if (fak2 == null) {
            return false;
        }
        fak2.a(ibw2.iJA, ibw2.fYo);
        return true;
    }

    private boolean a(ejl ejl2) {
        if (ejl2.foF == 0.0f) {
            return false;
        }
        aum aum2 = (aum)this.gL.get(ejl2.foE);
        if (aum2 == null) {
            return false;
        }
        aum2.a(ejl2.foE, ejl2.foF);
        return true;
    }

    static /* synthetic */ boolean a(ed ed2, ibw ibw2) {
        return ed2.a(ibw2);
    }

    static /* synthetic */ boolean a(ed ed2, ejl ejl2) {
        return ed2.a(ejl2);
    }

    static /* synthetic */ Map a(ed ed2) {
        return ed2.gK;
    }

    static /* synthetic */ Map b(ed ed2) {
        return ed2.gL;
    }
}

