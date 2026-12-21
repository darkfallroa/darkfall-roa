// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import spenefett.util.SFGUID;

public class dna {
    protected static final hlf gJ = hlf.ioy;
    private final kki bao;
    private final Map ewA = new HashMap();
    private final Map ewB = new HashMap();
    private final esj gN;
    private final aps ewC = new fwa(this);

    private void a(boolean bl2, cef cef2, SFGUID sFGUID) {
        awy awy2;
        if (bl2) {
            assert (this.ewA.get(cef2) == null);
            awy2 = new awy(this, cef2, sFGUID);
            this.ewA.put(cef2, awy2);
        } else {
            awy2 = (awy)this.ewA.get(cef2);
            assert (awy2.bbp == cef2);
            assert (awy2.bck == sFGUID);
            this.ewA.remove(cef2);
        }
        this.gN.a(bl2, cef2, awy2);
    }

    private void a(boolean bl2, kdn kdn2, SFGUID sFGUID) {
        elb elb2;
        if (bl2) {
            assert (this.ewB.get(kdn2) == null);
            elb2 = new elb(this, kdn2, sFGUID);
            this.ewB.put(kdn2, elb2);
        } else {
            elb2 = (elb)this.ewB.get(kdn2);
            assert (elb2.bbp == kdn2);
            assert (elb2.bck == sFGUID);
            this.ewB.remove(kdn2);
        }
        this.gN.a(bl2, kdn2, elb2);
    }

    public dna(esj esj2, kki kki2) {
        assert (kki2 != null);
        this.gN = esj2;
        this.bao = kki2;
        this.bao.dIH.a(true, ata.class, this.ewC);
    }

    protected final void a(SFGUID sFGUID, iwk iwk2) {
        this.bao.kyU.l(jrz.a(this.bao.kyT, sFGUID, iwk2));
    }

    static /* synthetic */ void a(dna dna2, boolean bl2, cef cef2, SFGUID sFGUID) {
        dna2.a(bl2, cef2, sFGUID);
    }

    static /* synthetic */ void a(dna dna2, boolean bl2, kdn kdn2, SFGUID sFGUID) {
        dna2.a(bl2, kdn2, sFGUID);
    }
}

