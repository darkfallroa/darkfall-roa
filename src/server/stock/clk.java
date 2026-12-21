// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.util.SFGUID;

public class clk
extends lqj {
    protected hbe bkL;
    protected glt dJe;
    protected SFGUID dJf;
    protected SFGUID dJg;
    protected int jW;
    protected float oN;
    protected SFPaperdollConstants$LayerTypes br;
    protected int cRt = -1;
    protected boolean dJh;
    protected hbe dJi;
    protected SFEnchantmentConstants$EnchantmentSlotTypes sa;
    protected List bcs = new ArrayList();
    protected List dJj = Collections.unmodifiableList(this.bcs);
    private static final Comparator dJk = new iku();

    public clk(dow dow2, SFGUID sFGUID, aur aur2) {
        super(dow2, sFGUID, aur2);
    }

    public final aur agc() {
        return (aur)this.hWb;
    }

    public final SFGUID agd() {
        return this.dJf;
    }

    public final SFGUID age() {
        return this.dJg;
    }

    public final int eo() {
        return this.jW;
    }

    public final float getWeight() {
        return this.oN;
    }

    public final SFPaperdollConstants$LayerTypes zr() {
        return this.br;
    }

    public final int WS() {
        return this.cRt;
    }

    public final SFEnchantmentConstants$EnchantmentSlotTypes agf() {
        return this.sa;
    }

    public final boolean Xa() {
        return this.cRt >= 0;
    }

    @Override
    public final List getAttributes() {
        return this.dJj;
    }

    public final boolean Xc() {
        return this.dJh;
    }

    @Override
    public final hbe agg() {
        return this.dJi;
    }

    public boolean agh() {
        if (this.jt(1680) != null) {
            return true;
        }
        if (this.jt(1744) != null) {
            return true;
        }
        if (this.jt(6416) != null) {
            return true;
        }
        if (this.jt(1936) != null) {
            return true;
        }
        if (this.jt(2096) != null) {
            return true;
        }
        if (this.jt(2704) != null) {
            return true;
        }
        if (this.jt(3248) != null) {
            return true;
        }
        if (this.jt(3280) != null) {
            return true;
        }
        if (this.jt(4464) != null) {
            return true;
        }
        if (this.jt(3536) != null) {
            return true;
        }
        if (this.jt(3568) != null) {
            return true;
        }
        if (this.jt(4016) != null) {
            return true;
        }
        if (this.jt(4496) != null) {
            return true;
        }
        if (this.jt(4912) != null) {
            return true;
        }
        if (this.jt(5536) != null) {
            return true;
        }
        return this.jt(4208) != null;
    }

    public efr jt(int n2) {
        dsy dsy2 = this.lH(n2);
        if (dsy2 == null) {
            return null;
        }
        if (!(dsy2 instanceof efr)) {
            return null;
        }
        return (efr)dsy2;
    }

    public biu ju(int n2) {
        dsy dsy2 = this.lH(n2);
        if (dsy2 == null) {
            return null;
        }
        if (!(dsy2 instanceof biu)) {
            return null;
        }
        return (biu)dsy2;
    }

    public eme lE(int n2) {
        dsy dsy2 = this.lH(n2);
        if (dsy2 == null) {
            return null;
        }
        if (!(dsy2 instanceof eme)) {
            return null;
        }
        return (eme)dsy2;
    }

    public avv lF(int n2) {
        dsy dsy2 = this.lH(n2);
        if (dsy2 == null) {
            return null;
        }
        if (!(dsy2 instanceof avv)) {
            return null;
        }
        return (avv)dsy2;
    }

    public bee lG(int n2) {
        assert (n2 == 1440 || n2 == 1456 || n2 == 1568 || n2 == 1600 || n2 == 1584 || n2 == 1616);
        dsy dsy2 = this.lH(n2);
        if (dsy2 == null) {
            return null;
        }
        if (!(dsy2 instanceof bee)) {
            return null;
        }
        return (bee)dsy2;
    }

    public dsy lH(int n2) {
        assert (n2 > 0);
        if (this.bcs == null) {
            return null;
        }
        for (dsy dsy2 : this.bcs) {
            if (dsy2.getType() != n2) continue;
            return dsy2;
        }
        return null;
    }

    public hkl agi() {
        return (hkl)this.cpk();
    }

    @Override
    protected void ah() {
        super.ah();
    }

    @Override
    protected hbe kY() {
        return this.bkL;
    }

    @Override
    protected glt Ir() {
        return this.dJe;
    }

    @Override
    protected void G(List list) {
        Object object;
        if (this.jW != 1) {
            list.add(new gtl(eab.eOd, new ezl(this.jW)));
        }
        list.add(new gtl(eab.eOf, new hya(this.oN)));
        Object object2 = (efr)this.lH(1232);
        Object object3 = (efr)this.lH(1234);
        if (object2 != null && object3 != null) {
            object = eab.eOm.a(new jhx(((efr)object2).OX()), new jhx(((efr)object3).OX()));
            list.add(new gtl(eab.eOl, (hbe)object));
        }
        if ((object2 = (efr)this.lH(1088)) != null) {
            list.add(new gtl(eab.eOn, new jhx(((efr)object2).OX())));
        }
        if ((object2 = this.lE(1360)) != null) {
            object3 = new lns(((eme)object2).getStringValue());
            list.add(new gtl(eab.eOe, (hbe)object3));
        }
        if (this.agi() != null && this.agi().br() > 0 && (object2 = (fmy)hsj.bwd().get(hsj.bvJ().getName(this.agi().br()))) != null) {
            list.add(new gtl(eab.eOp, new jhx(((fmy)object2).ghU)));
        }
        if ((object2 = this.jt(640)) != null) {
            list.add(new gtl(eab.eOo, new jhx(((efr)object2).OX())));
        }
        if ((object2 = this.jt(624)) != null) {
            list.add(new gtl(eab.eOq, new jhx(((efr)object2).OX())));
        }
        if ((object2 = this.jt(768)) != null && ((efr)object2).OX() > 0.0f) {
            list.add(new gtl(new lns(((dsy)object2).getName()), new jhx(((efr)object2).OX())));
        }
        if ((object3 = this.jt(1552)) != null) {
            float f2 = ((efr)object3).OX();
            list.add(new gtl(eab.eOi, new kep(f2)));
        }
        if (this.agc().c(aur.biM)) {
            object3 = this.lE(9632);
            object = object3 == null ? "" : ((eme)object3).getStringValue();
            list.add(new gtl(eab.eOj, new lns((String)object)));
            biu biu2 = this.ju(1248);
            int n2 = biu2 == null ? 0 : biu2.NS();
            list.add(new gtl(eab.eOJ, new vv(n2)));
        }
    }

    public void a(hkl hkl2) {
        float f2;
        int n2;
        hbe hbe2;
        assert (lft.Kg(hkl2.br()));
        float f3 = hkl2.mV();
        if (!koz.E(this.oM, f3)) {
            this.oM = f3;
        }
        if ((hbe2 = hkl2.aLT()) == null) {
            hbe2 = lns.loC;
        }
        if (!eoq.f(hbe2, this.bkL)) {
            this.bkL = hbe2;
        }
        if ((n2 = hkl2.eo()) != this.jW) {
            this.jW = n2;
        }
        if ((f2 = hkl2.brU()) != this.oN) {
            this.oN = f2;
        }
    }

    @Override
    protected boolean b(fbg fbg2) {
        eme eme2;
        int n2;
        SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes;
        int n3;
        SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes;
        float f2;
        int n4;
        SFGUID sFGUID;
        SFGUID sFGUID2;
        fho fho2;
        boolean bl2 = super.b(fbg2);
        hkl hkl2 = (hkl)fbg2;
        hbe hbe2 = fbg2.aLT();
        if (hbe2 == null) {
            hbe2 = lns.loC;
        }
        if (!eoq.f(hbe2, this.bkL)) {
            this.bkL = hbe2;
            bl2 = true;
        }
        if (!eoq.f(fho2 = new fho(hkl2.WQ()), this.dJe)) {
            this.dJe = fho2;
            bl2 = true;
        }
        if (!eoq.f(sFGUID2 = hkl2.rL(), this.dJf)) {
            assert (sFGUID2 != null);
            this.dJf = sFGUID2;
            bl2 = true;
        }
        if (!eoq.f(sFGUID = hkl2.brV(), this.dJg)) {
            assert (sFGUID != null);
            this.dJg = sFGUID;
            bl2 = true;
        }
        if ((n4 = hkl2.eo()) != this.jW) {
            this.jW = n4;
            bl2 = true;
        }
        if ((f2 = hkl2.brU()) != this.oN) {
            this.oN = f2;
            bl2 = true;
        }
        if (!eoq.f((Object)(sFPaperdollConstants$LayerTypes = hkl2.zr()), (Object)this.br)) {
            this.br = sFPaperdollConstants$LayerTypes;
            bl2 = true;
        }
        if ((n3 = hkl2.WS()) != this.cRt) {
            this.cRt = n3;
            bl2 = true;
        }
        if ((sFEnchantmentConstants$EnchantmentSlotTypes = hkl2.agf()) != this.sa) {
            this.sa = sFEnchantmentConstants$EnchantmentSlotTypes;
            bl2 = true;
        }
        dsy[] dsyArray = hkl2.ey();
        Arrays.sort(dsyArray, dJk);
        int n5 = Math.min(dsyArray.length, this.bcs.size());
        for (n2 = 0; n2 < n5; ++n2) {
            if (eoq.f(this.bcs.get(n2), dsyArray[n2])) continue;
            this.bcs.set(n2, dsyArray[n2]);
            bl2 = true;
        }
        for (n2 = n5; n2 < this.bcs.size(); ++n2) {
            this.bcs.remove(n2);
            bl2 = true;
        }
        for (n2 = n5; n2 < dsyArray.length; ++n2) {
            this.bcs.add(dsyArray[n2]);
            bl2 = true;
        }
        int n6 = n2 = !hkl2.WU() ? 1 : 0;
        if (n2 != this.dJh) {
            this.dJh = n2;
            bl2 = true;
        }
        String string = (eme2 = this.lE(10368)) == null ? null : eme2.getStringValue();
        if (this.dJi == null || !eoq.f(this.dJi.h(), string)) {
            this.dJi = string == null ? null : new lns(string);
            bl2 = true;
        }
        return bl2;
    }

    @Override
    public String toString() {
        return null;
    }
}

