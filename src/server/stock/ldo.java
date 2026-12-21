// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class ldo
extends eqn {
    private final hcz kVC = new etw(this);
    private final hcz fju = new etu(this);
    private final hcz kVD = new etx(this);

    public ldo(bcs bcs2) {
        super(bcs2, null, "CONTEXT_MENU", 64, null);
        this.d(true);
    }

    @Override
    protected egc jT() {
        Object object;
        Object object2;
        ArrayList<fmg> arrayList = new ArrayList<fmg>();
        Object object3 = this.Ud.cN().aHQ.vf();
        for (int i2 = 0; i2 < ((kbr[])object3).length; ++i2) {
            object2 = object3[i2].Yk ? null : new kco(this, object3[i2].fdK);
            object = new fmg((hcz)object2, object3[i2].LG);
            arrayList.add((fmg)object);
        }
        Object object4 = new fmg(this.kVC, eab.eRp);
        arrayList.add((fmg)object4);
        object3 = this.Ud.byC;
        object4 = new ght(this.Ud, null, SFPoint.ZERO, this.Ud.byz, 0, arrayList, this.kVC);
        object2 = ((eqi)object4).getSize().h(object3.ggb.iWk.Tl.bIy());
        object = this.Ud.iqK.Se().getPointToCenter((SFSize)object2);
        egc egc2 = new egc(this.Ud, (String)null, (SFPoint)object, (SFSize)object2, (fkr)object3, new yh[0]);
        egc2.y((eqi)object4);
        return egc2;
    }

    @Override
    protected void ah() {
        this.d(false);
        super.ah();
    }

    private amh cN() {
        return this.Ud.cN();
    }

    private void d(boolean bl2) {
        this.Ud.IW().a(bl2, this.fju);
        this.cN().aHQ.bTZ().a(bl2, this.kVD);
    }

    static /* synthetic */ amh a(ldo ldo2) {
        return ldo2.cN();
    }

    static /* synthetic */ bcs b(ldo ldo2) {
        return ldo2.Ud;
    }
}

