// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentType;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$SlotType;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class bis
extends eio {
    private static final SFSize cuM = new SFSize(150, 16);
    private static final int cuN = 16;
    private static final SFSize cuO = new SFSize(10, 10);
    private final gh cuP;
    private final bua or;
    private final bie cuQ;
    private final EnumMap cuR = new EnumMap(SFEnchantmentConstants$SlotType.class);
    private final EnumMap cuS = new EnumMap(SFEnchantmentConstants$EnchantmentType.class);
    private final kii bjK = new iyt(this);
    private final hcz ow = new iyu(this);
    private final hcz cuT = new iyv(this);
    private final hcz cuU = new iyx(this);
    private boolean Initialized;
    private fwg cuV;
    private final ArrayList cuW = new ArrayList();
    private clk cuX;
    private final int cuY;

    public bis(bcs bcs2, String string, SFPoint sFPoint, eis eis2, bie bie2) {
        super(bcs2, string, sFPoint, new SFSize(bcs2.byg.kfU, 0), bcs2.bzr, eis2, null);
        this.cuQ = bie2;
        this.cuX = null;
        int n2 = bcs2.byg.kfQ.H;
        int n3 = (bcs2.byg.kfU - this.c((SFEnchantmentConstants$EnchantmentSlotTypes)SFEnchantmentConstants$EnchantmentSlotTypes.ITEM).W) / 2;
        this.cuV = new fwg(this, SFEnchantmentConstants$EnchantmentSlotTypes.ITEM, new SFPoint(n3, n2));
        n2 += fwg.b(this.cuV).getHeight();
        dck dck2 = new dck(bcs2, null, new SFPoint(0, n2 += 2), new SFSize(bcs2.byg.kfU, 16), bcs2.kDK, eab.eYe.h());
        this.c(dck2);
        n2 += 16;
        n2 += bis.cuO.H;
        int n4 = bcs2.byg.kfQ.W;
        n4 += bis.cuM.W;
        n4 += bis.cuO.W;
        for (SFEnchantmentConstants$SlotType sFEnchantmentConstants$SlotType : SFEnchantmentConstants$SlotType.ListOfValue) {
            SFSize sFSize = new SFSize(bcs2.byg.kcK.ang.W + bis.cuO.W, 16);
            dck dck3 = new dck(this.fvt, null, new SFPoint(n4, n2), sFSize, this.cM().kDK, bis.a(sFEnchantmentConstants$SlotType).h());
            this.c(dck3);
            this.cuR.put(sFEnchantmentConstants$SlotType, dck3);
            n4 += sFSize.W;
        }
        this.cuY = n2;
        n4 = bcs2.byg.kfT.W * 2 + bcs2.byg.kfQ.W;
        int n5 = (this.getWidth() - n4) / 2;
        this.cuP = new bua(bcs2, null, new SFPoint(n5, n2 += bcs2.byg.kfQ.H), bcs2.byg.kfT, SFControlButton$Mode.Click, bcs2.kDZ, eab.eVT.h());
        this.cuP.eB().a(true, this.cuT);
        this.c(this.cuP);
        this.cuP.pv(true);
        n5 += this.cuP.getWidth();
        this.or = new bua(bcs2, null, new SFPoint(n5 += bcs2.byg.kfQ.W, n2), bcs2.byg.kfT, SFControlButton$Mode.Click, bcs2.kDZ, eab.eRp.h());
        this.or.eB().a(true, this.ow);
        this.c(this.or);
        n2 += this.cuP.getHeight();
        n2 += bcs2.byg.kfQ.W;
        this.NP();
        this.tW();
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.d(true);
        this.tW();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void nh() {
        assert (this.Initialized);
        super.nh();
        this.tW();
    }

    @Override
    protected void cL() {
        assert (this.Initialized);
        super.cL();
    }

    @Override
    protected SFPoint c(clk clk2) {
        fwg fwg2 = this.d(clk2);
        if (fwg2 == null) {
            return new SFPoint(0, 0);
        }
        return this.a(clk2, fwg2);
    }

    @Override
    protected boolean a(fzj fzj2, boolean bl2, boolean bl3, int n2) {
        fwg fwg2;
        Object object;
        assert (n2 == -1);
        clk clk2 = fzj2.aZr();
        if (!bl2) {
            Object object2 = object = clk2.agf() == null ? "outside" : "at " + this.d(clk2);
        }
        if ((fwg2 = this.a((SFPoint)(object = this.aFW()), clk2)) == null) {
            return false;
        }
        if (!fwg2.h(clk2)) {
            return false;
        }
        return super.a(fzj2, bl2, bl3, fwg2.eHK.ordinal());
    }

    @Override
    protected void NN() {
        Object object;
        clk clk2 = null;
        for (Object object2 : this.fhC.arS()) {
            if (!(object2 instanceof clk) || ((clk)(object = (clk)object2)).agf() != SFEnchantmentConstants$EnchantmentSlotTypes.ITEM) continue;
            clk2 = object;
            break;
        }
        this.e(clk2);
        for (Object object2 : SFEnchantmentConstants$EnchantmentType.ListOfValue) {
            object = (dmt)this.cuS.get(object2);
            if (object == null) continue;
            bee bee2 = this.cuX.lG(((SFEnchantmentConstants$EnchantmentType)((Object)object2)).AttributeType);
            ((dmt)object).b(bee2);
        }
        super.NN();
        this.tW();
    }

    @Override
    protected Collection NO() {
        ArrayList<clk> arrayList = new ArrayList<clk>(super.NO());
        for (dmt dmt2 : this.cuS.values()) {
            for (fwg fwg2 : dmt2.arz()) {
                clk clk2 = fwg2.awm();
                if (clk2 == null) continue;
                arrayList.add(clk2);
            }
        }
        return arrayList;
    }

    @Override
    protected void a(clk clk2, int n2, int n3, SFPoint sFPoint, int n4) {
        assert (n4 == -1);
        fwg fwg2 = this.a(sFPoint, clk2);
        if (fwg2 == null) {
            return;
        }
        if (!fwg2.h(clk2)) {
            return;
        }
        super.a(clk2, n2, n3, sFPoint, fwg2.eHK.ordinal());
    }

    @Override
    protected boolean g(SFPersistence sFPersistence) {
        assert (kax.bz(sFPersistence));
        return false;
    }

    @Override
    protected boolean a(clk clk2, SFPoint sFPoint) {
        return false;
    }

    private fwg d(clk clk2) {
        SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes = clk2.agf();
        if (sFEnchantmentConstants$EnchantmentSlotTypes == null) {
            return null;
        }
        for (fwg fwg2 : this.cuW) {
            if (sFEnchantmentConstants$EnchantmentSlotTypes != fwg2.eHK) continue;
            return fwg2;
        }
        return null;
    }

    private SFPoint a(clk clk2, fwg fwg2) {
        SFRectangle sFRectangle = clk2.agc().kV();
        SFPoint sFPoint = fwg2.anf;
        SFSize sFSize = fwg.b(fwg2).getSize();
        sFPoint = new SFPoint(sFPoint.X + (sFSize.W - sFRectangle.W) / 2, sFPoint.Y + (sFSize.H - sFRectangle.H) / 2);
        return sFPoint;
    }

    private void tW() {
        boolean bl2 = this.cN().aHK.SV();
        boolean bl3 = this.cM(bl2);
        this.cuP.pv(!bl3);
        this.or.pv(bl2);
        this.or.setText(eab.eRq.h());
        for (fzj fzj2 : eoq.a(this.yk(), fzj.class)) {
            clk clk2 = fzj2.aZr();
            fwg fwg2 = this.d(clk2);
            if (fwg2 == null) continue;
            SFPoint sFPoint = this.a(clk2, fwg2);
            fzj2.a(sFPoint, (float)this.fvt.bta());
        }
    }

    private boolean cM(boolean bl2) {
        if (bl2) {
            return false;
        }
        for (dmt dmt2 : this.cuS.values()) {
            if (!dmt2.arA()) continue;
            return true;
        }
        return false;
    }

    private fwg a(SFPoint sFPoint, clk clk2) {
        fwg fwg2 = this.f(sFPoint);
        if (fwg2 != null) {
            return fwg2;
        }
        fwg2 = this.a(sFPoint, clk2, true);
        if (fwg2 != null) {
            return fwg2;
        }
        fwg2 = this.a(sFPoint, clk2, false);
        return fwg2;
    }

    private fwg f(SFPoint sFPoint) {
        for (fwg fwg2 : this.cuW) {
            if (!fwg.b(fwg2).aGe().contains(sFPoint)) continue;
            return fwg2;
        }
        return null;
    }

    private fwg a(SFPoint sFPoint, clk clk2, boolean bl2) {
        fwg fwg2 = null;
        int n2 = 0;
        for (fwg fwg3 : this.cuW) {
            clk clk3;
            if (clk2 != null && !fwg3.h(clk2) || bl2 && (fwg3.awm() != null || (clk3 = this.a(fwg3)) != null && clk3 != clk2)) continue;
            int n3 = sFPoint.distanceSq(fwg3.getCenterPoint());
            if (fwg2 != null && n3 >= n2) continue;
            fwg2 = fwg3;
            n2 = n3;
        }
        return fwg2;
    }

    private static final hbe a(SFEnchantmentConstants$EnchantmentType sFEnchantmentConstants$EnchantmentType) {
        switch (sFEnchantmentConstants$EnchantmentType) {
            case PREFIX: {
                return eab.eYf;
            }
            case POSTFIX: {
                return eab.eYg;
            }
            case TRANSMUTATION: {
                return eab.eYh;
            }
        }
        assert (false);
        return null;
    }

    private static final hbe a(SFEnchantmentConstants$SlotType sFEnchantmentConstants$SlotType) {
        switch (sFEnchantmentConstants$SlotType) {
            case INGREDIENT_1: {
                return eab.eYj;
            }
            case INGREDIENT_2: {
                return eab.eYk;
            }
            case INGREDIENT_3: {
                return eab.eYl;
            }
            case RARE_INGREDIENT: {
                return eab.eYm;
            }
        }
        assert (false);
        return null;
    }

    private void e(clk clk2) {
        if (clk2 == this.cuX) {
            return;
        }
        this.cuX = clk2;
        this.NP();
    }

    private void NP() {
        int n2 = this.cuY;
        for (dmt dmt2 : this.cuS.values()) {
            dmt2.dispose();
        }
        this.cuS.clear();
        this.cuW.clear();
        this.cuW.add(this.cuV);
        SFEnchantmentConstants$EnchantmentType[] sFEnchantmentConstants$EnchantmentTypeArray = this.cuX == null ? new SFEnchantmentConstants$EnchantmentType[]{} : hwh.Bg(this.cuX.hWb.Type);
        boolean bl2 = sFEnchantmentConstants$EnchantmentTypeArray.length == 0;
        for (SFEnchantmentConstants$SlotType sFEnchantmentConstants$SlotType : SFEnchantmentConstants$SlotType.ListOfValue) {
            dck dck2 = (dck)this.cuR.get((Object)sFEnchantmentConstants$SlotType);
            dck2.ht(bl2);
        }
        if (sFEnchantmentConstants$EnchantmentTypeArray.length > 0) {
            n2 += 16;
            n2 += bis.cuO.H;
        }
        for (SFEnchantmentConstants$EnchantmentType sFEnchantmentConstants$EnchantmentType : sFEnchantmentConstants$EnchantmentTypeArray) {
            int n3 = this.cM().byg.kfQ.W;
            dmt dmt3 = new dmt(this, sFEnchantmentConstants$EnchantmentType, n3, n2);
            this.cuS.put(sFEnchantmentConstants$EnchantmentType, dmt3);
            this.cuW.addAll(dmt3.arz());
            int n4 = dmt3.bE;
            n2 += n4;
            n2 += bis.cuO.H;
        }
        if (sFEnchantmentConstants$EnchantmentTypeArray.length > 0) {
            n2 += bis.cuO.H;
        }
        int n5 = this.cM().byg.kfT.W * 2 + this.cM().byg.kfQ.W;
        int n6 = (this.getWidth() - n5) / 2;
        this.cuP.x(new SFPoint(n6, n2));
        n6 += this.cuP.getWidth();
        this.or.x(new SFPoint(n6 += this.cM().byg.kfQ.W, n2));
        n2 += this.cuP.getHeight();
        this.rk(n2 += this.cM().byg.kfQ.W);
    }

    private lzk b(SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        switch (sFEnchantmentConstants$EnchantmentSlotTypes) {
            case ITEM: {
                return this.cM().byg.kcI;
            }
        }
        return this.cM().byg.kcK;
    }

    private SFSize c(SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        return this.b((SFEnchantmentConstants$EnchantmentSlotTypes)sFEnchantmentConstants$EnchantmentSlotTypes).ang;
    }

    private clk a(fwg fwg2) {
        Collection collection = this.fhC.arS();
        for (lqj lqj2 : collection) {
            clk clk2;
            if (!(lqj2 instanceof clk) || (clk2 = (clk)lqj2).agf() != fwg2.eHK) continue;
            return clk2;
        }
        return null;
    }

    private void d(boolean bl2) {
        this.cN().aHK.SU().a(bl2, this.cuU);
        this.a(bl2, this.bjK, 27, SFKeyModifier.SetOfNone);
    }

    static /* synthetic */ SFSize a(bis bis2, SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        return bis2.c(sFEnchantmentConstants$EnchantmentSlotTypes);
    }

    static /* synthetic */ lzk b(bis bis2, SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        return bis2.b(sFEnchantmentConstants$EnchantmentSlotTypes);
    }

    static /* synthetic */ SFSize NQ() {
        return cuM;
    }

    static /* synthetic */ hbe b(SFEnchantmentConstants$EnchantmentType sFEnchantmentConstants$EnchantmentType) {
        return bis.a(sFEnchantmentConstants$EnchantmentType);
    }

    static /* synthetic */ SFSize NR() {
        return cuO;
    }

    static /* synthetic */ clk a(bis bis2, fwg fwg2) {
        return bis2.a(fwg2);
    }

    static /* synthetic */ bie a(bis bis2) {
        return bis2.cuQ;
    }

    static /* synthetic */ void b(bis bis2) {
        bis2.tW();
    }
}

