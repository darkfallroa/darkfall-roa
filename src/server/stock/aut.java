// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class aut
extends hfa {
    private final dck[] bjj;
    private final dck[] bjk;
    private final ge bbj = new ge();
    private final cka bjl;
    private final cvv bjm;
    private final dck bjn;
    private final SFPoint bjo;
    private final cag bjp;
    private final dck bjq;
    private final dck bjr;
    private final dck bjs;
    private final dck bjt;
    private final cvv bju;
    private final lei bjv;
    private final dck bjw;
    private final dck bjx;
    private final dck bjy;
    private final dck bjz;
    private final gh bjA;
    private final bua or;
    private final bie bjB;
    private final aur bjC;
    private final gft bjD;
    private final lzk bjE;
    private final isu bjF;
    private final bpc bjG;
    private final List bjH = kvs.cgy();
    private final hcz bjI = new doj(this);
    private final hcz bjJ = new doi(this);
    private final kii bjK = new doh(this);
    private final hcz ow = new dof(this);
    private final hcz bjL = new doe(this);
    private final hcz bjM = new dod(this);
    private final hcz bjN = new doc(this);
    private final hcz bjO = new dlj(this);
    private boolean Initialized;
    private py bjP;

    private static tu b(bcs bcs2) {
        return new tu(bcs2.bzo, SFPoint.ZERO, SFPoint.ZERO, SFSize.llm);
    }

    public aut(bcs bcs2, String string, SFPoint sFPoint, bie bie2, aur aur2) {
        super((hnf)bcs2, string, sFPoint, new SFSize(bcs2.byg.kfI, 0), aut.b(bcs2));
        this.bjH.add("Display Name");
        this.bjH.add("Durability Max");
        this.bjB = bie2;
        this.bjE = this.gc(bie2.Type);
        this.bjF = new isu();
        this.bjC = aur2;
        bcs2.byg.getClass();
        this.bjj = new dck[7];
        bcs2.byg.getClass();
        this.bjk = new dck[7];
        this.bjD = this.cN().aHN.d(this.bjB);
        assert (this.bjD != null);
        assert (this.bjD.getLevel() > 0.0f);
        int n2 = bcs2.byg.kfH.X;
        int n3 = bcs2.byg.kfH.Y;
        this.bjn = new dck(bcs2, null, new SFPoint(n2 * 2, n3), new SFSize(this.getWidth() - bcs2.byg.kfH.X - n2, 16), bcs2.kDF, eab.eVO.h());
        n3 += this.bjn.getHeight();
        this.c(this.bjn);
        this.bjm = new cvv((hnf)bcs2, (String)null, new SFPoint(n2, n3 += 16), new SFSize(this.getWidth() - bcs2.byg.kfH.X - n2, (int)(bcs2.byg.kfB * 16.0f)), bcs2.Tq);
        n3 += this.bjm.getHeight();
        this.c(this.bjm);
        this.bjl = new cka(bcs2, (String)null, SFPoint.ZERO, SFSize.llm, this.bbj, this.bjD, bcs2.byg.kbe);
        this.bjm.akR().bPe().a(this.bjl);
        this.bjo = new SFPoint(n2, n3 += bcs2.byg.kfH.Y);
        att att2 = new att((hnf)bcs2, (String)null, new SFPoint(n2, n3), bcs2.byg.kfA, bcs2.byg.kfz);
        this.c(att2);
        this.bjp = new cag(this, bcs2, (String)null, this.bjo, bcs2.byg.kfG, lzk.lEn);
        this.c(this.bjp);
        bcs2.byg.getClass();
        this.bjq = new dck(bcs2, null, new SFPoint(n2 += 128 + bcs2.byg.kfH.X, n3 + 6), new SFSize(this.getWidth() - bcs2.byg.kfH.X - n2, 26), bcs2.kDP, "");
        this.c(this.bjq);
        this.bjr = new dck(bcs2, null, new SFPoint(n2, n3 + 30), new SFSize(this.getWidth() - bcs2.byg.kfH.X - n2 - 10, 110), bcs2.kDS, "");
        this.c(this.bjr);
        n2 = bcs2.byg.kfH.X;
        this.bjs = new dck(bcs2, null, new SFPoint(bcs2.byg.kfH.X * 2, n3 += this.bjp.getHeight() + 7), new SFSize(this.getWidth() - bcs2.byg.kfH.X - n2 - 10, 110), bcs2.kDP, "Requirements:");
        this.c(this.bjs);
        n3 += 16;
        int n4 = 0;
        while (true) {
            bcs2.byg.getClass();
            if (n4 >= 7) break;
            int n5 = n2 + bcs2.byg.kfH.X;
            String string2 = null;
            SFPoint sFPoint2 = new SFPoint(n5, n3);
            bcs2.byg.getClass();
            this.bjj[n4] = new dck(bcs2, string2, sFPoint2, new SFSize(128 + 80, 16), bcs2.kDF, "");
            this.c(this.bjj[n4]);
            this.bjk[n4] = new dck(bcs2, null, new SFPoint(n5 += this.bjj[n4].getWidth(), n3), new SFSize(this.getWidth() - bcs2.byg.kfH.X - n5, 16), bcs2.kDF, "");
            this.c(this.bjk[n4]);
            n3 += 16;
            ++n4;
        }
        n3 = 410;
        n2 = bcs2.byg.kfH.X;
        this.bjt = new dck(bcs2, null, new SFPoint(n2, n3), new SFSize(130, 16), bcs2.kDP, eab.eVP.h());
        this.c(this.bjt);
        n4 = this.getWidth() - bcs2.byg.kfH.X * 2;
        this.bju = new cvv((hnf)bcs2, (String)null, new SFPoint(bcs2.byg.kfH.X, n3 += this.bjt.getHeight()), new SFSize(n4, (int)(bcs2.byg.kfE * 16.0f)), bcs2.Tq);
        this.c(this.bju);
        n3 += this.bju.getHeight();
        this.bjG = new bpc(this.bjF.a(SFDimension.VERTICAL));
        this.bjv = new lei(bcs2, null, SFPoint.ZERO, SFSize.llm, bcs2.kEK, new dfv[]{bcs2.kEO, bcs2.kEO, bcs2.kEO}, new int[]{150, 54, 54}, this.bjF, this.bjG);
        this.bju.akR().bPe().a(this.bjv);
        this.bjw = new dck(bcs2, null, new SFPoint(bcs2.byg.kfH.X * 2, n3 += bcs2.byg.kfH.Y), new SFSize(200, 16), bcs2.kDP, eab.eVQ.h());
        this.c(this.bjw);
        this.bjx = new dck(bcs2, null, new SFPoint(this.bjw.getWidth() + bcs2.byg.kfH.X, n3), new SFSize(70, 16), bcs2.kDJ, "");
        this.c(this.bjx);
        n3 += this.bjx.getHeight();
        this.bjy = new dck(bcs2, null, new SFPoint(bcs2.byg.kfH.X * 2, (n3 += bcs2.byg.kfH.Y) - 10), new SFSize(200, 16), bcs2.kDP, eab.eXt.h());
        this.c(this.bjy);
        this.bjz = new dck(bcs2, null, new SFPoint(this.bjy.getWidth() + bcs2.byg.kfH.X, n3 - 10), new SFSize(70, 16), bcs2.kDJ, "");
        this.c(this.bjz);
        n3 += this.bjy.getHeight();
        dck dck2 = new dck(bcs2, null, new SFPoint(bcs2.byg.kfH.X, (n3 += 2) + 8), new SFSize(55, 16), bcs2.kDP, eab.eVR.h());
        this.c(dck2);
        n2 = bcs2.byg.kfI - (bcs2.byg.kfH.X + bcs2.byg.kfF.W) * 2;
        this.bjA = new bua(bcs2, null, new SFPoint(n2, n3), bcs2.byg.kfF, SFControlButton$Mode.Click, bcs2.kDZ, eab.eVS.h());
        this.bjA.eB().a(true, this.bjL);
        this.c(this.bjA);
        this.bjA.pv(true);
        n2 = bcs2.byg.kfI - (bcs2.byg.kfH.X + bcs2.byg.kfF.W);
        this.or = new bua(bcs2, null, new SFPoint(n2, n3), bcs2.byg.kfF, SFControlButton$Mode.Click, bcs2.kDZ, eab.eRp.h());
        this.or.eB().a(true, this.ow);
        this.c(this.or);
        n2 = 68;
        this.bjP = new py(this.fvt, null, new SFPoint(n2, n3 + 4), new SFSize(54, 24), bcs2.kEI, 1.0, 100.0, 1.0, 0, 1.0);
        this.c(this.bjP);
        n3 += this.bjA.getHeight();
        this.rk(n3 += bcs2.byg.kfH.Y);
        this.Fb();
        this.oY();
    }

    private lzk gc(int n2) {
        String string = null;
        if (n2 == arc.aTZ) {
            string = "gui/crafting_weaponsmithing.dds";
        } else if (n2 == arc.aSX) {
            string = "gui/crafting_taming.dds";
        } else if (n2 == arc.aSP) {
            string = "gui/crafting_herbalism.dds";
        } else if (n2 == arc.aTY) {
            string = "gui/crafting_armorsmithing.dds";
        } else if (n2 == arc.aSs) {
            string = "gui/crafting_alchemy.dds";
        } else if (n2 == arc.aSA) {
            string = "gui/crafting_woodcutting.dds";
        } else if (n2 == arc.aSz) {
            string = "gui/crafting_tailoring.dds";
        } else if (n2 == arc.aSy) {
            string = "gui/crafting_smelting.dds";
        } else if (n2 == arc.aSx) {
            string = "gui/crafting_jewelsmithing.dds";
        } else if (n2 == arc.aSw) {
            string = "gui/crafting_cooking.dds";
        } else if (n2 == arc.aSv) {
            string = "gui/crafting_construction.dds";
        } else if (n2 == arc.aSu) {
            string = "gui/crafting_bowyer.dds";
        } else if (n2 == arc.aSt) {
            string = "gui/crafting_artillery.dds";
        } else if (n2 == arc.aSB) {
            string = "gui/crafting_warhulk_construction.dds";
        } else {
            return lzk.lEn;
        }
        lzk lzk2 = new lzk(new SFSize(128, 128), string);
        return lzk2;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.d(true);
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
        this.oY();
    }

    private void oY() {
        int[] nArray = euj.c(this.bjB.Type, this.bjC.Type, false);
        assert (nArray != null);
        this.bbj.clear();
        dux dux2 = hsj.bvJ();
        int n2 = 0;
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            fcv fcv2 = dux2.pi(nArray[i2]);
            aur aur2 = aur.gb(fcv2.getType());
            n2 += this.a(this.bbj, dux2, aur2, null);
        }
        this.bbj.a((Object)null, aur.biK, true);
        this.bjl.Dz();
        this.Fc();
    }

    private void Fb() {
        boolean bl2 = this.cN().aHJ.Iy();
        this.bjA.pv(bl2);
        hbe hbe2 = bl2 ? eab.eRq : eab.eRp;
        this.or.setText(hbe2.h());
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.cM().cN();
    }

    private int a(ge ge2, dux dux2, aur aur2, aur aur3) {
        if (aur2.bHi() == null) {
            aax aax2 = aur2.eo(this.bjD.bdE().gQ());
            if (aax2 == null) {
                return 0;
            }
            ge2.a((Object)aur2, (Object)aur3, null);
            return 1;
        }
        ge2.a((Object)aur2, (Object)aur3, null);
        int n2 = 0;
        for (aur aur4 = (aur)aur2.bHi(); aur4 != null; aur4 = (aur)aur4.bHj()) {
            n2 += this.a(ge2, dux2, aur4, aur2);
        }
        if (n2 == 0) {
            ge2.e(aur2);
        }
        return n2;
    }

    private void a(ge ge2, aur aur2) {
    }

    private void Fc() {
        String string;
        int[] nArray;
        hou[] houArray;
        Object object;
        aur aur2 = (aur)this.bjl.getSelectedItem();
        if (aur2 == null) {
            object = this.bjE;
        } else if (aur2.bHi() != null) {
            this.bjp.cDm = null;
            object = this.bjE;
        } else {
            this.bjp.cDm = aur2;
            object = aur2.kS();
        }
        this.bjp.b((lzk)object);
        this.bjp.aI(this.bjo.X + (this.cM().byg.kfG.W - ((lzk)object).ang.W) / 2, this.bjo.Y + (this.cM().byg.kfG.H - ((lzk)object).ang.H) / 2);
        this.bjp.e(((lzk)object).ang);
        object = aur2 == null ? lns.loC : aur2.aDl();
        this.bjq.D(((hbe)object).h());
        if (this.bjp.cDm != null && aur2 != null) {
            object = aur2.bHg();
            this.bjr.D(((hbe)object).h());
        } else {
            this.bjr.D("");
        }
        this.cM().byg.getClass();
        int n2 = 7;
        List list = this.b(aur2);
        int n3 = 0;
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            houArray = (hou[])iterator.next();
            if (n3 == n2) break;
            this.bjj[n3].D((String)houArray.fGI);
            this.bjk[n3].D((String)houArray.fGJ);
            ++n3;
        }
        if (n3 < n2) {
            for (int i2 = n3; i2 < n2; ++i2) {
                this.bjj[i2].D("");
                this.bjk[i2].D("");
            }
        }
        this.bjj[n2 - 1].D("See tooltip for attributes.");
        this.bjk[n2 - 1].D("");
        Iterator iterator2 = iterator = aur2 == null ? null : aur2.eo(this.bjD.bdE().gQ());
        if (iterator == null) {
            houArray = new hou[]{};
            nArray = new int[]{};
        } else {
            houArray = this.bjD.e((aax)((Object)iterator));
            assert (houArray != null);
            nArray = this.bjD.c((aax)((Object)iterator));
            assert (nArray != null);
            assert (nArray.length == houArray.length);
        }
        this.bjF.a(houArray, nArray);
        boolean bl2 = aur2 != null && this.bjD.c(aur2);
        this.bjA.pv(!bl2);
        if (iterator == null) {
            string = "";
        } else {
            float f2 = this.bjD.f((aax)((Object)iterator));
            if (!bl2) {
                f2 = 0.0f;
            }
            aj aj2 = new aj(f2);
            string = aj2.h();
        }
        this.bjx.D(string);
        if (iterator == null) {
            string = "";
        } else {
            double d2 = this.bjD.g((aax)((Object)iterator));
            bcp bcp2 = new bcp(d2);
            string = ((hbe)bcp2).h();
        }
        this.bjz.D(string);
    }

    private List a(aur aur2) {
        dsy[] dsyArray;
        ArrayList arrayList = kvs.cgy();
        if (aur2 == null) {
            dsyArray = new dsy[]{};
        } else {
            dsyArray = aur2.EW();
            arrayList.add(new gms("", ""));
            fmy fmy2 = (fmy)hsj.bwd().get(hsj.bvJ().getName(aur2.Type));
            if (fmy2 != null) {
                gms gms2 = new gms(eab.eOp.h(), Float.toString(fmy2.ghU));
                arrayList.add(gms2);
                arrayList.add(new gms("", ""));
            }
        }
        for (int i2 = 0; i2 < dsyArray.length; ++i2) {
            if (dsyArray[i2] == null) continue;
            int n2 = dsyArray[i2].getType();
            String string = nc.bg(n2);
            String string2 = dsyArray[i2].toString();
            if (this.bjH.contains(string)) continue;
            if (string.equals("Weapon Attack Time Multiplier")) {
                string = "Attack Speed";
            } else if (string.equals("Durability")) {
                string = "Base Durability";
            } else if (string.equals("Nourishment Duration")) {
                double d2 = ((Float)dsyArray[i2].getValue()).doubleValue();
                bcp bcp2 = new bcp(d2);
                string2 = ((hbe)bcp2).h();
            }
            arrayList.add(new gms(string, string2));
        }
        return arrayList;
    }

    private List b(aur aur2) {
        aax aax2;
        ArrayList arrayList = kvs.cgy();
        aax aax3 = aax2 = aur2 == null ? null : aur2.eo(this.bjD.bdE().gQ());
        if (aax2 != null) {
            String string;
            jhw[] jhwArray = aax2.rp();
            if (jhwArray != null) {
                int n2 = jhwArray.length;
                for (int i2 = 0; i2 < n2; ++i2) {
                    String string2 = bie.hP(jhwArray[i2].SkillType).aDl().h();
                    gms gms2 = new gms(string2, Float.toString(jhwArray[i2].SkillLevel));
                    arrayList.add(gms2);
                }
            }
            if (hsj.bvJ().b(aax2.ro(), lft.kYg, false) && (string = lft.Jn(aax2.ro())) != null) {
                gms gms3 = new gms("Required Race:", string);
                arrayList.add(gms3);
            }
        }
        return arrayList;
    }

    private void d(boolean bl2) {
        this.bjl.aJK.bXk().a(bl2, this.bjI);
        this.bjl.Ag().a(bl2, this.bjJ);
        this.cN().aHJ.Ix().a(bl2, this.bjM);
        this.cN().aHN.kNU.aDr().a(bl2, this.bjN);
        this.bjD.gO().a(bl2, this.bjO);
        this.a(bl2, this.bjK, 27, SFKeyModifier.SetOfNone);
    }

    static /* synthetic */ List a(aut aut2, aur aur2) {
        return aut2.a(aur2);
    }

    static /* synthetic */ List b(aut aut2, aur aur2) {
        return aut2.b(aur2);
    }

    static /* synthetic */ void a(aut aut2) {
        aut2.Fc();
    }

    static /* synthetic */ cka b(aut aut2) {
        return aut2.bjl;
    }

    static /* synthetic */ gft c(aut aut2) {
        return aut2.bjD;
    }

    static /* synthetic */ bie d(aut aut2) {
        return aut2.bjB;
    }

    static /* synthetic */ py e(aut aut2) {
        return aut2.bjP;
    }

    static /* synthetic */ void f(aut aut2) {
        aut2.Fb();
    }
}

