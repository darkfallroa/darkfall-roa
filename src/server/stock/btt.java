// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.util.IPersistable;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class btt
extends eqn {
    private final hcz cQu = new bvj(this);

    public btt(bcs bcs2) {
        super(bcs2, null, "CRAFT_PROMPT", 340, null);
    }

    @Override
    protected egc jT() {
        Object object;
        Object object2;
        IPersistable iPersistable;
        ArrayList<fmg> arrayList = new ArrayList<fmg>();
        Object object3 = this.cN().aHJ.It();
        for (int i2 = 0; i2 < ((bie[])object3).length; ++i2) {
            iPersistable = object3[i2];
            object2 = null;
            if (this.Ud.cN().aHN.d((bie)iPersistable) != null) {
                object2 = new dvu(this, (bie)iPersistable);
            }
            object = new fmg((hcz)object2, iPersistable.aDl());
            arrayList.add((fmg)object);
        }
        Object object4 = new fmg(this.cQu, eab.eRp);
        arrayList.add((fmg)object4);
        object3 = new ght(this.Ud, null, SFPoint.ZERO, this.Ud.byz, this.Ud.byg.kfJ, arrayList, this.cQu);
        object4 = this.Ud.byE;
        iPersistable = ((eqi)object3).getSize().h(((fkr)object4).ggb.iWk.Tl.bIy());
        object2 = this.Ud.e(this.Ud.byg.kgE, (SFSize)iPersistable);
        object = new egc(this.Ud, (String)null, (SFPoint)object2, (SFSize)iPersistable, (fkr)object4, new kfn(eab.eUK), new coz(this.cQu), new pi(true), new kwl(this.hasAttribute(256)));
        ((kca)object).y((eqi)object3);
        return object;
    }

    private amh cN() {
        return this.Ud.cN();
    }

    static /* synthetic */ bcs a(btt btt2) {
        return btt2.Ud;
    }

    static /* synthetic */ amh b(btt btt2) {
        return btt2.cN();
    }
}

