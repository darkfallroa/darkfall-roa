// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import spenefett.util.SFGUID;

public class lok {
    protected static final llk bech = llk.bdbh;
    private final njj beci;
    private final Map becj = new HashMap();
    private final Map beck = new HashMap();
    private final lmc becl;
    private final ndf becm = new lol(this);

    void aaa(boolean bl, lml lml2, SFGUID sFGUID) {
        loo loo2;
        if (bl) {
            assert (this.becj.get(lml2) == null);
            loo2 = new loo(this, lml2, sFGUID);
            this.becj.put(lml2, loo2);
        } else {
            loo2 = (loo)this.becj.get(lml2);
            assert (loo2.becq == lml2);
            assert (loo2.becr == sFGUID);
            this.becj.remove(lml2);
        }
        this.becl.aaa(bl, lml2, loo2);
    }

    void aaa(boolean bl, lmk lmk2, SFGUID sFGUID) {
        lon lon2;
        if (bl) {
            assert (this.beck.get(lmk2) == null);
            lon2 = new lon(this, lmk2, sFGUID);
            this.beck.put(lmk2, lon2);
        } else {
            lon2 = (lon)this.beck.get(lmk2);
            assert (lon2.becq == lmk2);
            assert (lon2.becr == sFGUID);
            this.beck.remove(lmk2);
        }
        this.becl.aaa(bl, lmk2, lon2);
    }

    public lok(lmc lmc2, njj njj2) {
        assert (njj2 != null);
        this.becl = lmc2;
        this.beci = njj2;
        this.beci.btpz.aab(true, fsr.class, this.becm);
    }

    protected final void aaa(SFGUID sFGUID, lmw lmw2) {
        this.beci.btqb.aah(fss.aaa(this.beci.btqa, sFGUID, lmw2));
    }
}

