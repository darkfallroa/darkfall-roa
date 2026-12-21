// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import spenefett.util.SFPoint;

public class dqy
extends alc {
    private final hcz eAJ = new hov(this);
    private boolean Initialized;
    private int eAK;

    public dqy(bcs bcs2, String string, SFPoint sFPoint) {
        super(bcs2, string, sFPoint, bcs2.byg.kbq);
    }

    @Override
    protected void A() {
        super.A();
        this.Initialized = true;
        this.aD(true);
        this.eAK = (this.cM().byg.kbq.W - this.cM().byg.kbp.W) / (hip.ikj.W + this.cM().byg.kbp.W);
        this.refresh();
    }

    @Override
    protected void B() {
        this.aD(false);
        super.B();
        this.Initialized = false;
    }

    private void refresh() {
        Object object2;
        int n2;
        assert (this.Initialized);
        lof[] lofArray = this.cN().aHN.chH();
        double d2 = this.fvt.JP.auk();
        for (int i2 = 0; i2 < lofArray.length; ++i2) {
            lof lof2 = lofArray[i2];
            if (lof2.coI() < d2 || lof2.coF() > d2) continue;
            if (!lof2.coJ().ang.j(hip.ikj)) {
                // empty if block
            }
            boolean bl2 = false;
            n2 = 0;
            for (Object object2 : eoq.a(this.yk(), ixe.class)) {
                if (((ixe)object2).jkT.equals(lof2)) {
                    bl2 = true;
                    break;
                }
                ++n2;
            }
            if (bl2) continue;
            int n3 = n2++;
            object2 = new ixe(this.cM(), (String)null, this.au(n3, n2), lof2);
            this.c((eqi)object2);
        }
        ArrayList<ixe> arrayList = new ArrayList<ixe>();
        for (ixe ixe2 : eoq.a(this.yk(), ixe.class)) {
            n2 = 0;
            for (int i3 = 0; i3 < lofArray.length; ++i3) {
                object2 = lofArray[i3];
                if (!((lof)object2).equals(ixe2.jkT)) continue;
                n2 = 1;
                break;
            }
            if (n2 != 0) continue;
            arrayList.add(ixe2);
        }
        for (ixe ixe3 : arrayList) {
            ixe3.remove();
        }
        int n4 = 0;
        Collection collection = eoq.a(this.yk(), ixe.class);
        n2 = collection.size();
        for (Object object2 : collection) {
            SFPoint sFPoint = this.au(n4++, n2);
            ((eqi)object2).a(sFPoint, this.cM().byg.kbm);
        }
    }

    private SFPoint au(int n2, int n3) {
        int n4 = n2 / this.eAK;
        int n5 = n2 - n4 * this.eAK;
        int n6 = n5 * (hip.ikj.W + this.cM().byg.kbp.W);
        int n7 = n4 * (hip.ikj.H + this.cM().byg.kbp.H);
        int n8 = n3 - n4 * this.eAK;
        assert (n8 >= 1);
        if (n8 > this.eAK) {
            n8 = this.eAK;
        }
        int n9 = n8 * (hip.ikj.W + this.cM().byg.kbp.W) - this.cM().byg.kbp.W;
        return new SFPoint(n6 += (this.getWidth() - n9) / 2, n7);
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.cM().cN();
    }

    private void aD(boolean bl2) {
        this.cM().cN().aHN.chz().a(bl2, this.eAJ);
    }

    static /* synthetic */ boolean a(dqy dqy2) {
        return dqy2.Initialized;
    }

    static /* synthetic */ void b(dqy dqy2) {
        dqy2.refresh();
    }
}

