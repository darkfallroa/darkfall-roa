// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.Map;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class bzp
extends bjg {
    private static final SFSize boY = new SFSize(0, 4);
    private static final int boZ = 450;
    private final hcz drd = new bwi(this);
    private final hcz bpj = new bwg(this);
    private cei dre;
    private static final ljj bbT = new ljj(eab.eRi);
    private static final ljj bbU = new ljj(eab.eRj, true);
    private static final ljj drf = new ljj(eab.eRk);
    private final int drg = 34;
    private final int drh = 144;
    private final SFGUID dri;
    private final hcz drj = new bwe(this);
    private final hcz bpi = new bwd(this);
    private final hcz bpk = new bwa(this);
    private final hcz drk = new bvz(this);
    private final hcz drl = new bvx(this);
    private final hcz drm = new bvw(this);
    private boolean Initialized;
    private kca drn;
    private dck oo;
    private dck op;
    private final ge dro = new ge();
    private final asu drp;
    private final cvv oz;
    private att cDh;
    private att drq;
    private dck cDi;
    private dck cDj;
    private dck drr;
    private cew drs;
    private bua drt;
    private bie dru;

    @Override
    protected boolean ar(int n2) {
        this.oz.rm(n2);
        return true;
    }

    private void eV(String string) {
        this.cM().a(string, null, new ljj[]{drf}, null, drf, drf, this.drd);
    }

    private void a(gft gft2) {
        if (gft2 == null) {
            this.cDh.b(lzk.lEn);
            this.drq.b(lzk.lEn);
            this.cDi.D("");
            this.cDj.D("");
            this.drr.D("");
            if (this.drs != null) {
                this.drs.remove();
                this.drs = null;
            }
            if (this.dre != null) {
                this.dre.remove();
                this.dre = null;
            }
            return;
        }
        if (this.dre != null) {
            this.dre.remove();
            this.dre = null;
        }
        bie bie2 = gft2.bdD();
        efc efc2 = lji.Lc(bie2.Type);
        if (efc2 == null) {
            dkh.c(5, this.getClass().getSimpleName(), "fillInSkillDetails() : SkillExtensionAllowed is null.");
            this.a((gft)null);
            return;
        }
        lzk lzk2 = this.cM().kCZ.arP;
        this.cDh.b(lzk2);
        this.cDi.D(bie2.aDl().h());
        this.cDj.D(bie2.bHg().h());
        float f2 = gft2.getLevel();
        hbe hbe2 = f2 == 0.0f ? lns.loC : new jhx(f2);
        this.drr.D(hbe2.h());
        if (this.drs != null) {
            this.drs.remove();
        }
        this.drs = new cew(this.cM(), (String)null, new SFPoint(44, 157), bie2, gft2, true, true);
        this.c(this.drs);
        int n2 = 24;
        int n3 = 268;
        SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray = new bsp(lzk.lEn, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.dre = new cei(this, this.fvt, "skill extensions", new SFPoint(n2, n3), new SFSize(450, 200), (bsp)sFSkillExtension$ExtensionTypeArray, efc2.fil);
        this.c(this.dre);
        Map map2 = this.cN().aHN.chU();
        efc efc3 = null;
        if (map2 == null) {
            this.cN().aHN.chK();
        } else {
            efc3 = (efc)map2.get(bie2.Type);
        }
        if (efc3 != null) {
            sFSkillExtension$ExtensionTypeArray = efc3.fil;
            if (sFSkillExtension$ExtensionTypeArray.length == 1) {
                lzk lzk3 = this.a(sFSkillExtension$ExtensionTypeArray[0]);
                this.drq.b(lzk3);
            } else {
                dkh.c(5, this.getClass().getSimpleName(), "fillInSkillDetails() : Nr of skillextensions [" + sFSkillExtension$ExtensionTypeArray.length + "] is invalid:  " + efc3);
                this.drq.b(lzk.lEn);
                assert (false);
            }
        } else {
            this.drq.b(lzk.lEn);
        }
    }

    public bzp(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, SFGUID sFGUID, bie bie2) {
        super(bcs2, string, sFPoint, sFSize, new SFSize(1, 3), SFPoint.ZERO);
        this.dru = bie2;
        this.a(SFDimension.HORIZONTAL, 0, 360);
        this.a(SFDimension.VERTICAL, 0, 300);
        this.a(SFDimension.VERTICAL, 1, bcs2.byg.kbl.ang.H);
        bcs2.byg.getClass();
        this.a(SFDimension.VERTICAL, 2, 40);
        assert (sFGUID != null);
        this.dri = sFGUID;
        lzk lzk2 = new lzk(470, 492, "gui/background/background_spell_upgrade.dds");
        att att2 = new att((hnf)bcs2, (String)null, new SFPoint(0, 0), null, lzk2);
        this.c(att2);
        Object object = new dck(this.fvt, null, new SFPoint(14, 10), new SFSize(250, 20), bcs2.kDF, "Choose Spell to upgrade");
        this.c((eqi)object);
        object = new dck(this.fvt, null, new SFPoint(14, 217), new SFSize(250, 20), bcs2.kDF, "Choose upgrade to apply to selected spell");
        this.c((eqi)object);
        this.oz = new cvv((hnf)bcs2, (String)null, new SFPoint(6, 32), new SFSize(458, 101), bcs2.Tq);
        this.c(this.oz);
        this.drp = new asu(bcs2, (String)null, SFPoint.ZERO, SFSize.llm, this.dro, bcs2.byg.kbe);
        this.oz.akR().bPe().a(this.drp);
        object = this.cM().byy;
        int n2 = 34;
        int n3 = 144;
        this.cDh = new att(this.fvt, (String)null, new SFPoint(n2, n3), new SFSize(406, 64), lzk.lEn);
        this.c(this.cDh);
        this.cDi = new dck(this.fvt, null, new SFPoint(n2 + 56, n3 + 8), new SFSize(180, 20), ((gzy)object).hPI.am, "");
        this.c(this.cDi);
        this.cDj = new dck(this.fvt, null, new SFPoint(n2 + 56, n3 + 22), new SFSize(300, 60), ((gzy)object).hPI.an, "");
        this.c(this.cDj);
        this.drr = new dck(this.fvt, null, new SFPoint(n2 + 320, n3 + 8), new SFSize(40, 20), ((gzy)object).hPI.bho, "");
        this.c(this.drr);
        this.drq = new att(this.fvt, (String)null, new SFPoint(n2 + 366, n3 + 8), new SFSize(24, 24), lzk.lEn);
        this.c(this.drq);
        object = new att((hnf)bcs2, (String)null, SFPoint.ZERO, SFSize.llm, bcs2.byg.kbl);
        this.b(1, 0, (eqi)object);
        object = new ids(bcs2, null, SFPoint.ZERO, SFSize.llm, bcs2.kEy);
        this.b(2, 0, (eqi)object);
        this.drt = new bua(bcs2, null, new SFPoint(338, 4), new SFSize(128, 32), SFControlButton$Mode.Click, bcs2.kDZ, "Upgrade Spell");
        this.drt.eB().a(true, this.drm);
        this.drt.pv(true);
        ((alc)object).c(this.drt);
        this.oo = new dck(this.fvt, null, new SFPoint(10, 10), new SFSize(148, 32), bcs2.kDk, eab.eSf.h());
        ((alc)object).c(this.oo);
        this.op = new dck(this.fvt, null, new SFPoint(140, 2), new SFSize(66, 32), bcs2.kDJ, eab.eXi.a(new vv(1000)).h());
        ((alc)object).c(this.op);
    }

    private String b(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        switch (sFSkillExtension$ExtensionType) {
            case ALLOW_JUMPING: {
                return eab.eXa.h();
            }
            case EXTRA_DAMAGE: {
                int n2 = Math.round(10.000002f);
                vv vv2 = new vv(n2);
                return eab.eXb.a(vv2).h();
            }
            case FASTER_MISSILE: {
                int n3 = Math.round(39.999996f);
                vv vv3 = new vv(n3);
                return eab.eXc.a(vv3).h();
            }
            case LONGER_MAX_TRAVEL: {
                int n4 = Math.round(100.0f);
                vv vv4 = new vv(n4);
                return eab.eXd.a(vv4).h();
            }
            case ALLOW_FIRING_UNDER_WATER: 
            case CONSUME_LESS_STAMINA: 
            case DESTROYER: 
            case DOUBLE_JUMP: 
            case GUARDSMAN: 
            case INDESTRUCTIBLE: 
            case MAGE_HUNTER: 
            case MAGE_KILLER: 
            case MANA_SHIELD: 
            case MASTER_SCOUT: 
            case SIDE_STEP: 
            case UNFAZED: {
                return "BAD EXTENSION: " + (Object)((Object)sFSkillExtension$ExtensionType);
            }
        }
        assert (false);
        return "BAD EXTENSION: " + (Object)((Object)sFSkillExtension$ExtensionType);
    }

    private lzk a(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        switch (sFSkillExtension$ExtensionType) {
            case ALLOW_JUMPING: {
                return this.Xm().byg.arT;
            }
            case EXTRA_DAMAGE: {
                return this.Xm().byg.arU;
            }
            case FASTER_MISSILE: {
                return this.Xm().byg.arV;
            }
            case LONGER_MAX_TRAVEL: {
                return this.Xm().byg.arW;
            }
            case ALLOW_FIRING_UNDER_WATER: 
            case CONSUME_LESS_STAMINA: 
            case DESTROYER: 
            case DOUBLE_JUMP: 
            case GUARDSMAN: 
            case INDESTRUCTIBLE: 
            case MAGE_HUNTER: 
            case MAGE_KILLER: 
            case MANA_SHIELD: 
            case MASTER_SCOUT: 
            case SIDE_STEP: 
            case UNFAZED: {
                return lzk.lEn;
            }
        }
        assert (false);
        return lzk.lEn;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.d(true);
        this.Initialized = true;
        this.layout();
        this.ZZ();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        if (this.drn != null) {
            this.ZY();
        }
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void cL() {
        super.cL();
    }

    @Override
    protected void cK() {
        assert (this.Initialized);
        bie bie2 = (bie)this.drp.getSelectedItem();
        if (bie2 == null) {
            super.cK();
            return;
        }
        if (this.drs != null && this.drs.aGh() && hsj.bvK().isDescendant(bie2.Type, arc.aSL) && this.dro.c(bie2)) {
            bus bus2 = new bus(this.fvt, "test tooltip", this.aFW(), new SFSize(256, 145), ((bcs)this.fvt).bzC, bie2.kS(), bie2);
            this.fvt.a(bie2.kS(), (eqi)bus2);
            return;
        }
        super.cK();
    }

    private void a(lqj lqj2) {
        if (lqj2 != null) {
            LinkedList linkedList = new LinkedList();
            this.Xm().a(lqj2, lqj2.hWb, linkedList);
            this.fvt.a(lqj2.hWb.kS(), linkedList);
            return;
        }
    }

    private gft ZX() {
        bie bie2 = (bie)this.drp.getSelectedItem();
        if (bie2 == null) {
            return null;
        }
        if (!this.dro.c(bie2)) {
            return null;
        }
        gft gft2 = this.cN().aHN.d(bie2);
        if (gft2 == null) {
            return null;
        }
        return gft2;
    }

    private void layout() {
        int n2 = this.getHeight() - this.cM().byg.kcr;
        int n3 = 200;
        if (n3 < 450) {
            n3 = 450;
        }
    }

    private bcs Xm() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.Xm().cN();
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    private void ZY() {
        assert (this.Initialized);
        assert (this.drn != null);
        this.fvt.v(this.drn);
        assert (this.drn == null);
    }

    private void ZZ() {
        this.dro.clear();
        for (bie bie2 = this.dru.Nm(); bie2 != null; bie2 = bie2.Nn()) {
            this.a(null, bie2);
        }
        this.dro.a((Object)null, bie.biK, true);
        this.drp.Dz();
    }

    private int a(bie bie2, bie bie3) {
        this.dro.a((Object)bie3, (Object)bie2, null);
        int n2 = 0;
        if (bie3.bHi() != null) {
            bie bie4;
            for (bie4 = bie3.Nm(); bie4 != null; bie4 = bie4.Nn()) {
                n2 += this.a(bie3, bie4);
            }
            for (bie4 = (bie)bie3.bHi(); bie4 != null; bie4 = (bie)bie4.bHj()) {
                n2 += this.b(bie3, bie4);
            }
        } else {
            for (bie bie5 = (bie)bie3.bHi(); bie5 != null; bie5 = (bie)bie5.bHj()) {
                n2 += this.b(bie3, bie5);
            }
        }
        if (this.dro.getChildCount(bie3) == 0) {
            this.dro.e(bie3);
        }
        return n2;
    }

    private int b(bie bie2, bie bie3) {
        if (bie3.No()) {
            return 0;
        }
        int n2 = this.c(bie2, bie3);
        for (bie bie4 = (bie)bie3.bHi(); bie4 != null; bie4 = (bie)bie4.bHj()) {
            n2 += this.b(bie2, bie4);
        }
        return n2;
    }

    private int c(bie bie2, bie bie3) {
        gft gft2;
        if (bie3.Nl() && (gft2 = this.cN().aHN.d(bie3)) != null && lji.Ld(bie3.Type)) {
            this.dro.a((Object)bie3, (Object)bie2, null);
            return 1;
        }
        return 0;
    }

    private void d(boolean bl2) {
        this.drp.aFQ().a(bl2, this.bpi);
        this.oz.akR().bPe().aHN().a(bl2, this.bpk);
        this.drp.Ag().a(bl2, this.bpj);
        this.drp.aJK.bXk().a(bl2, this.bpj);
        this.cN().aHN.kNU.aDr().a(bl2, this.drk);
        this.cN().aHN.chP().a(bl2, this.drl);
    }

    static /* synthetic */ lzk a(bzp bzp2, SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        return bzp2.a(sFSkillExtension$ExtensionType);
    }

    static /* synthetic */ String b(bzp bzp2, SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        return bzp2.b(sFSkillExtension$ExtensionType);
    }

    static /* synthetic */ boolean a(bzp bzp2) {
        return bzp2.Initialized;
    }

    static /* synthetic */ gft b(bzp bzp2) {
        return bzp2.ZX();
    }

    static /* synthetic */ bua c(bzp bzp2) {
        return bzp2.drt;
    }

    static /* synthetic */ void a(bzp bzp2, gft gft2) {
        bzp2.a(gft2);
    }

    static /* synthetic */ kca d(bzp bzp2) {
        return bzp2.drn;
    }

    static /* synthetic */ kca a(bzp bzp2, kca kca2) {
        bzp2.drn = kca2;
        return bzp2.drn;
    }

    static /* synthetic */ void e(bzp bzp2) {
        bzp2.layout();
    }

    static /* synthetic */ void a(bzp bzp2, String string) {
        bzp2.eV(string);
    }

    static /* synthetic */ cei f(bzp bzp2) {
        return bzp2.dre;
    }

    static /* synthetic */ bcs g(bzp bzp2) {
        return bzp2.Xm();
    }

    static /* synthetic */ SFGUID h(bzp bzp2) {
        return bzp2.dri;
    }
}

