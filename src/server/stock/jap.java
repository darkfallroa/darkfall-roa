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

public class jap
extends eio {
    private static final SFSize cuM = new SFSize(88, 16);
    private static final int cuN = 16;
    private static final SFSize cuO = new SFSize(10, 25);
    private final gh cuP;
    private final bie cuQ;
    private final EnumMap cuS = new EnumMap(SFEnchantmentConstants$EnchantmentType.class);
    private final ge bbj = new ge();
    private final lmm jtN;
    private final cvv bjm;
    private final dck jtO;
    private final dck jtP;
    private final kii bjK = new dyj(this);
    private final hcz cuT = new dyk(this);
    private final hcz cuU = new dyo(this);
    private final hcz jtQ = new dyp(this);
    private final hcz bjI = new dyl(this);
    private final hcz bjJ = new dym(this);
    private boolean Initialized;
    private dvl jtR;
    private final ArrayList cuW = new ArrayList();
    private clk cuX;
    private final int cuY;
    private dck cDi;

    public jap(bcs bcs2, String string, SFPoint sFPoint, eis eis2, bie bie2) {
        super(bcs2, string, sFPoint, new SFSize(bcs2.byg.kfU, 0), bcs2.bzr, eis2, null);
        this.cuQ = bie2;
        this.cuX = null;
        int n2 = bcs2.byg.kfQ.H;
        int n3 = 331;
        n2 = 40;
        this.jtR = new dvl(this, SFEnchantmentConstants$EnchantmentSlotTypes.ITEM, new SFPoint(n3, n2));
        n2 += dvl.a(this.jtR).getHeight();
        n2 += 2;
        this.cDi = new dck(bcs2, null, new SFPoint(26, 6), new SFSize(400, 16), bcs2.kDC, eab.eYb.h());
        this.c(this.cDi);
        this.jtO = new dck(bcs2, null, new SFPoint(22, 45), new SFSize(293, 16), bcs2.kDF, eab.eYc.h());
        this.c(this.jtO);
        this.jtP = new dck(bcs2, null, new SFPoint(336, 180), new SFSize(120, 250), bcs2.kDM, eab.eYd.h());
        this.c(this.jtP);
        n3 = 20;
        n2 = 66;
        this.bjm = new cvv((hnf)bcs2, (String)null, new SFPoint(n3, n2), new SFSize(293, 101), bcs2.Tq);
        n2 += this.bjm.getHeight();
        this.c(this.bjm);
        bie bie3 = bie.hP(arc.aTZ);
        this.jtN = new lmm(bcs2, (String)null, SFPoint.ZERO, SFSize.llm, this.bbj, bcs2.byg.kbe);
        this.bjm.akR().bPe().a(this.jtN);
        this.cuY = n2 += bcs2.byg.kfH.Y;
        n2 += bcs2.byg.kfQ.H;
        n3 = bcs2.byg.kfT.W * 2 + bcs2.byg.kfQ.W;
        int n4 = (this.getWidth() - n3) / 2;
        this.cuP = new bua(bcs2, null, new SFPoint(331, 445), bcs2.byg.kfT, SFControlButton$Mode.Click, bcs2.kDZ, eab.eVT.h());
        this.cuP.eB().a(true, this.cuT);
        this.c(this.cuP);
        this.cuP.pv(true);
        n4 += this.cuP.getWidth();
        n4 += bcs2.byg.kfQ.W;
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
        dvl dvl2 = this.o(clk2);
        if (dvl2 == null) {
            return new SFPoint(0, 0);
        }
        return this.a(clk2, dvl2);
    }

    @Override
    protected boolean a(fzj fzj2, boolean bl2, boolean bl3, int n2) {
        dvl dvl2;
        Object object;
        assert (n2 == -1);
        clk clk2 = fzj2.aZr();
        if (!bl2) {
            Object object2 = object = clk2.agf() == null ? "outside" : "at " + this.o(clk2);
        }
        if ((dvl2 = this.b((SFPoint)(object = this.aFW()), clk2)) == null) {
            return false;
        }
        if (!dvl2.h(clk2)) {
            return false;
        }
        return super.a(fzj2, bl2, bl3, dvl2.eHK.ordinal());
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
            object = (fnp)this.cuS.get(object2);
            if (object == null) continue;
            bee bee2 = this.cuX.lG(((SFEnchantmentConstants$EnchantmentType)((Object)object2)).AttributeType);
            ((fnp)object).b(bee2);
        }
        super.NN();
        this.tW();
    }

    @Override
    protected Collection NO() {
        ArrayList<clk> arrayList = new ArrayList<clk>(super.NO());
        for (fnp fnp2 : this.cuS.values()) {
            for (dvl dvl2 : fnp2.arz()) {
                clk clk2 = dvl2.awm();
                if (clk2 == null) continue;
                arrayList.add(clk2);
            }
        }
        return arrayList;
    }

    @Override
    protected void a(clk clk2, int n2, int n3, SFPoint sFPoint, int n4) {
        assert (n4 == -1);
        dvl dvl2 = this.b(sFPoint, clk2);
        if (dvl2 == null) {
            return;
        }
        if (!dvl2.h(clk2)) {
            return;
        }
        super.a(clk2, n2, n3, sFPoint, dvl2.eHK.ordinal());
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

    private dvl o(clk clk2) {
        SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes = clk2.agf();
        if (sFEnchantmentConstants$EnchantmentSlotTypes == null) {
            return null;
        }
        for (dvl dvl2 : this.cuW) {
            if (sFEnchantmentConstants$EnchantmentSlotTypes != dvl2.eHK) continue;
            return dvl2;
        }
        return null;
    }

    private SFPoint a(clk clk2, dvl dvl2) {
        SFRectangle sFRectangle = clk2.agc().kV();
        SFPoint sFPoint = dvl2.anf;
        SFSize sFSize = dvl.a(dvl2).getSize();
        sFPoint = new SFPoint(sFPoint.X + (sFSize.W - sFRectangle.W) / 2, sFPoint.Y + (sFSize.H - sFRectangle.H) / 2);
        return sFPoint;
    }

    private void tW() {
        boolean bl2 = this.cN().aHK.SV();
        boolean bl3 = this.cM(bl2);
        this.cuP.pv(!bl3);
        if (this.cuX == null) {
            this.cDi.D(eab.eYb.h());
        } else {
            this.cDi.D(this.cuX.aDl().h());
        }
        for (fzj fzj2 : eoq.a(this.yk(), fzj.class)) {
            clk clk2 = fzj2.aZr();
            dvl dvl2 = this.o(clk2);
            if (dvl2 == null) continue;
            SFPoint sFPoint = this.a(clk2, dvl2);
            fzj2.a(sFPoint, (float)this.fvt.bta());
        }
        this.bNW();
    }

    private void bNW() {
        krt krt2 = this.cN().aHN.kNU;
        dux dux2 = hsj.bvJ();
        Collection collection = krt2.arS();
        this.bbj.clear();
        int n2 = 0;
        for (lqj lqj2 : collection) {
            if (!(lqj2 instanceof clk)) continue;
            fcv fcv2 = dux2.pi(lqj2.hWb.Type);
            n2 += this.a(this.bbj, (clk)lqj2, null);
        }
        this.jtN.Dz();
    }

    private int a(ge ge2, clk clk2, clk clk3) {
        if (!lft.Jf(clk2.hWb.Type)) {
            return 0;
        }
        ge2.a((Object)clk2, (Object)clk3, null);
        return 1;
    }

    private boolean cM(boolean bl2) {
        if (bl2) {
            return false;
        }
        for (fnp fnp2 : this.cuS.values()) {
            if (!fnp2.arA()) continue;
            return true;
        }
        return false;
    }

    private dvl b(SFPoint sFPoint, clk clk2) {
        dvl dvl2 = this.I(sFPoint);
        if (dvl2 != null) {
            return dvl2;
        }
        dvl2 = this.b(sFPoint, clk2, true);
        if (dvl2 != null) {
            return dvl2;
        }
        dvl2 = this.b(sFPoint, clk2, false);
        return dvl2;
    }

    private dvl I(SFPoint sFPoint) {
        for (dvl dvl2 : this.cuW) {
            if (!dvl.a(dvl2).aGe().contains(sFPoint)) continue;
            return dvl2;
        }
        return null;
    }

    private dvl b(SFPoint sFPoint, clk clk2, boolean bl2) {
        dvl dvl2 = null;
        int n2 = 0;
        for (dvl dvl3 : this.cuW) {
            clk clk3;
            if (clk2 != null && !dvl3.h(clk2) || bl2 && (dvl3.awm() != null || (clk3 = this.b(dvl3)) != null && clk3 != clk2)) continue;
            int n3 = sFPoint.distanceSq(dvl3.getCenterPoint());
            if (dvl2 != null && n3 >= n2) continue;
            dvl2 = dvl3;
            n2 = n3;
        }
        return dvl2;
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
        SFEnchantmentConstants$EnchantmentType[] sFEnchantmentConstants$EnchantmentTypeArray;
        int n2 = 192;
        for (fnp fnp2 : this.cuS.values()) {
            fnp2.dispose();
        }
        this.cuS.clear();
        this.cuW.clear();
        this.cuW.add(this.jtR);
        if (this.cuX == null) {
            sFEnchantmentConstants$EnchantmentTypeArray = new SFEnchantmentConstants$EnchantmentType[]{};
            this.cDi.D(eab.eYb.h());
        } else {
            sFEnchantmentConstants$EnchantmentTypeArray = hwh.Bg(this.cuX.hWb.Type);
            this.cDi.D(this.cuX.aDl().h());
        }
        boolean bl2 = sFEnchantmentConstants$EnchantmentTypeArray.length == 0;
        for (SFEnchantmentConstants$EnchantmentType sFEnchantmentConstants$EnchantmentType : sFEnchantmentConstants$EnchantmentTypeArray) {
            int n3 = 14;
            fnp fnp3 = new fnp(this, sFEnchantmentConstants$EnchantmentType, n3, n2);
            this.cuS.put(sFEnchantmentConstants$EnchantmentType, fnp3);
            this.cuW.addAll(fnp3.arz());
            int n4 = fnp3.bE;
            n2 += n4;
            n2 += jap.cuO.H;
        }
        if (sFEnchantmentConstants$EnchantmentTypeArray.length > 0) {
            n2 += jap.cuO.H;
        }
        int n5 = this.cM().byg.kfT.W * 2 + this.cM().byg.kfQ.W;
        int n6 = (this.getWidth() - n5) / 2;
        n2 += this.cuP.getHeight();
        n2 += this.cM().byg.kfQ.W;
    }

    private lzk b(SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        switch (sFEnchantmentConstants$EnchantmentSlotTypes) {
            case ITEM: {
                return this.cM().byg.kcI;
            }
            case POSTFIX_RARE_INGREDIENT: 
            case PREFIX_RARE_INGREDIENT: 
            case TRANSMUTATION_RARE_INGREDIENT: {
                return this.cM().byg.kcR;
            }
        }
        return this.cM().byg.kcQ;
    }

    private SFSize c(SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        return this.b((SFEnchantmentConstants$EnchantmentSlotTypes)sFEnchantmentConstants$EnchantmentSlotTypes).ang;
    }

    private clk b(dvl dvl2) {
        Collection collection = this.fhC.arS();
        for (lqj lqj2 : collection) {
            clk clk2;
            if (!(lqj2 instanceof clk) || (clk2 = (clk)lqj2).agf() != dvl2.eHK) continue;
            return clk2;
        }
        return null;
    }

    private void d(boolean bl2) {
        this.cN().aHN.kNV.aDr().a(bl2, this.jtQ);
        this.cN().aHK.SU().a(bl2, this.cuU);
        this.a(bl2, this.bjK, 27, SFKeyModifier.SetOfNone);
        this.jtN.aJK.bXk().a(bl2, this.bjI);
        this.jtN.Ag().a(bl2, this.bjJ);
    }

    static /* synthetic */ SFSize a(jap jap2, SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        return jap2.c(sFEnchantmentConstants$EnchantmentSlotTypes);
    }

    static /* synthetic */ lzk b(jap jap2, SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        return jap2.b(sFEnchantmentConstants$EnchantmentSlotTypes);
    }

    static /* synthetic */ SFSize NQ() {
        return cuM;
    }

    static /* synthetic */ hbe b(SFEnchantmentConstants$EnchantmentType sFEnchantmentConstants$EnchantmentType) {
        return jap.a(sFEnchantmentConstants$EnchantmentType);
    }

    static /* synthetic */ SFSize NR() {
        return cuO;
    }

    static /* synthetic */ clk a(jap jap2, dvl dvl2) {
        return jap2.b(dvl2);
    }

    static /* synthetic */ bie a(jap jap2) {
        return jap2.cuQ;
    }

    static /* synthetic */ void b(jap jap2) {
        jap2.tW();
    }

    static /* synthetic */ void c(jap jap2) {
        jap2.bNW();
    }

    static /* synthetic */ lmm d(jap jap2) {
        return jap2.jtN;
    }
}

