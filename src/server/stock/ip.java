// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.gamelogic.SFCameraManager$CameraControllerTypes;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class ip
extends hfa {
    private final SFGUID oj;
    private final att ok;
    private final att ol;
    private final ids om;
    private final ids on;
    private final dck oo;
    private final dck op;
    private final bua oq;
    private final bua or;
    private final SFSize os = new SFSize(200, 8);
    private final int ot = 9;
    public boolean ou = true;
    private final hcz ov = new fdo(this);
    private final hcz ow = new fdq(this);
    private final hcz ox = new fdp(this);
    private final aps oy = new fdu(this);
    private boolean Initialized;
    private final cvv oz;
    private List oA = kvs.cgy();
    private Map oB;
    private List oC = kvs.cgy();
    private krp oD;
    private krp oE;

    private static tu b(bcs bcs2) {
        return new tu(bcs2.bzq, SFPoint.ZERO, SFPoint.ZERO, SFSize.llm);
    }

    public ip(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, SFGUID sFGUID) {
        super((hnf)bcs2, string, sFPoint, sFSize, ip.b(bcs2));
        assert (sFGUID != null);
        this.oj = sFGUID;
        int n2 = sFSize.W - 2;
        ids ids2 = new ids(bcs2, null, new SFPoint(0, 0), new SFSize(n2, 495), bcs2.kEy);
        this.c(ids2);
        this.ok = new att(this.fvt, (String)null, new SFPoint(0, 0), null, bcs2.byg.jZH);
        this.c(this.ok);
        int n3 = 100;
        this.oz = new cvv(this.fvt, (String)null, new SFPoint(0, n3), SFSize.llm, bcs2.kEn);
        this.om = new hfa((hnf)bcs2, (String)null, new SFPoint(0, 0), new SFSize(n2 - 20, 480), bcs2.end);
        n3 = 492;
        this.oz.akR().bPe().a(this.om);
        this.c(this.oz);
        this.i(this.oz);
        ery ery2 = new ery();
        int n4 = -1;
        try {
            n4 = ltp.cqN().bQU();
            if (n4 < 0) {
                dkh.c(5, this.getClass().getSimpleName(), "SFComponentInteractionBarber() : Char Type is invalid.");
                assert (false);
            }
            String string2 = hsj.bvJ().getName(n4);
            this.oA = ery2.L(string2);
        }
        catch (kfc kfc2) {
            kfc2.printStackTrace();
        }
        int n5 = 8;
        int n6 = 8;
        int n7 = 42;
        int n8 = 140;
        int n9 = 32;
        int n10 = 0;
        assert (n4 != -1);
        n10 = igs.Cv(n4);
        Object object = igs.iRV[n10];
        Object object22 = cvh.eba[n10];
        this.oD = new krp(this, 3, SFPaperdollConstants$LayerTypes.LAYER_HAIR_COLOR);
        this.a(n5, n6, n8 + 30, n9, "Hair Color", this.oD, (String)object, (lzk)object22);
        object = igs.iRU[n10];
        object22 = cvh.eaZ[n10];
        this.oE = new krp(this, 4, SFPaperdollConstants$LayerTypes.LAYER_SKIN_COLOR);
        this.a(n5, n6 += n7, n8, n9, "Skin Tone", this.oE, (String)object, (lzk)object22);
        n6 += n7;
        for (Object object22 : this.oA) {
            Object object3 = new SFPoint(n5, n6);
            Object object4 = new att(this.fvt, "", (SFPoint)object3, null, this.cM().byg.jZG);
            this.om.c((eqi)object4);
            object3 = new SFSize(180, 50);
            object4 = new SFPoint(n5 + 10, n6 + 9);
            Object object5 = new dck(this.fvt, "", (SFPoint)object4, (SFSize)object3, this.cM().kDk, ((ecd)object22).DisplayName);
            this.om.c((eqi)object5);
            object3 = null;
            float f2 = 0.0f;
            if (((ecd)object22).awL >= 0 && ((ecd)object22).awL < ((ecd)object22).fdT.length && (object5 = (cex)hsj.bvJ().hv(((ecd)object22).fdT[((ecd)object22).awL])) != null) {
                f2 = this.a((cex)object5);
            }
            object5 = new kep(f2);
            SFSize sFSize2 = new SFSize(180, 50);
            SFPoint sFPoint2 = new SFPoint(n5 + 375, n6 + 9);
            object3 = new dck(this.fvt, "", sFPoint2, sFSize2, this.cM().kDk, ((hbe)object5).h());
            this.om.c((eqi)object3);
            object4 = new dgk(this, (ecd)object22, true, (dck)object3);
            object5 = new dgk(this, (ecd)object22, false, (dck)object3);
            int n11 = ((ecd)object22).fdT.length;
            int n12 = ((ecd)object22).awL;
            SFRectangle sFRectangle = new SFRectangle(n5 + this.os.W, n6 + this.os.H, n8, n9);
            hbu hbu2 = new hbu(this.cM(), sFRectangle, (hcz)object5, (hcz)object4, this.f(n12, n11), false);
            ((dgk)object4).a(hbu2);
            ((dgk)object5).a(hbu2);
            hbu2.yD(n12);
            hbu2.yE(n11);
            this.om.c(hbu2);
            this.oC.add(object4);
            fdr fdr2 = new fdr(this, (dgk)object4);
            SFPoint sFPoint3 = new SFPoint(n5 + 155, n6 + 10);
            jat jat2 = new jat(this.fvt, null, sFPoint3, this.cM().byg.jZI.ang, SFControlButton$Mode.Click, this.cM().Tm, this.cM().byg.jZI);
            jat2.eB().a(true, fdr2);
            this.om.c(jat2);
            dgk.a((dgk)object4, jat2);
            dgk.a((dgk)object5, jat2);
            n6 += n7;
        }
        this.ol = new att(this.fvt, (String)null, new SFPoint(0, n3), new SFSize(n2, 4), bcs2.byg.kbl);
        this.c(this.ol);
        this.on = new ids(this.fvt, null, new SFPoint(0, n3 += this.ol.getSize().H), new SFSize(n2, 40), bcs2.kEy);
        this.c(this.on);
        this.oo = new dck(this.fvt, null, new SFPoint(10, 10), new SFSize(148, 32), bcs2.kDk, eab.eSa.h());
        this.on.c(this.oo);
        this.op = new dck(this.fvt, null, new SFPoint(140, 2), new SFSize(66, 32), bcs2.kDJ, eab.eRu.h());
        this.on.c(this.op);
        this.oq = new bua(this.fvt, null, new SFPoint(338, 4), new SFSize(128, 32), SFControlButton$Mode.Click, bcs2.kDZ, eab.eSd.h());
        this.oq.eB().a(true, this.ov);
        this.on.c(this.oq);
        this.or = new bua(this.fvt, null, new SFPoint(258, 4), new SFSize(64, 32), SFControlButton$Mode.Click, bcs2.kDZ, eab.eSe.h());
        this.or.eB().a(true, this.ow);
        this.on.c(this.or);
    }

    private float a(cex cex2) {
        float f2 = 0.0f;
        f2 = cex2.acZ() == 0.0f ? 150.0f : cex2.acZ();
        return f2;
    }

    private void a(int n2, int n3, int n4, int n5, String string, krp krp2, String string2, lzk lzk2) {
        Object object = new SFPoint(n2, n3);
        Object object2 = new att(this.fvt, "", (SFPoint)object, null, this.cM().byg.jZG);
        this.om.c((eqi)object2);
        object = new SFSize(180, 50);
        object2 = new SFPoint(n2 + 10, n3 + 9);
        dck dck2 = new dck(this.fvt, "", (SFPoint)object2, (SFSize)object, this.cM().kDk, string);
        this.om.c(dck2);
        object = new kxs(new gyk(this.cM().cvK, SFDimension.HORIZONTAL, this.cM().kCZ.aqV, lzk2, this.cM().kCZ.aqX, SFColorRGBA.COLORSHIFT_NEUTRAL, this.cM().kCZ.aqZ, this.cM().kCZ.ara), kns.pl(string2));
        object2 = new hrr(this.fvt, "", new SFPoint(n2 + this.os.W, n3), new SFSize(144, 42), (kxs)object, new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f), krp2);
        krp2.a((hrr)object2);
        this.om.c((eqi)object2);
        float f2 = 150.0f;
        Object object3 = new kep(f2);
        Object object4 = new SFSize(180, 50);
        SFPoint sFPoint = new SFPoint(n2 + 375, n3 + 9);
        dck dck3 = new dck(this.fvt, "", sFPoint, (SFSize)object4, this.cM().kDk, ((hbe)object3).h());
        this.om.c(dck3);
        krp.a(krp2, dck3);
        fdv fdv2 = new fdv(this, krp2);
        object3 = new SFPoint(n2 + 155, n3 + 10);
        object4 = new jat(this.fvt, null, (SFPoint)object3, this.cM().byg.jZI.ang, SFControlButton$Mode.Click, this.cM().Tm, this.cM().byg.jZI);
        ((gh)object4).eB().a(true, fdv2);
        this.om.c((eqi)object4);
        krp.a(krp2, (jat)object4);
    }

    private String f(int n2, int n3) {
        String string = "" + (n2 + 1) + " " + imk.iXe.h() + " " + n3;
        return string;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.d(true);
        this.gs();
        int n2 = this.getHeight() - 140;
        this.oz.aJ(this.getWidth(), n2);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        this.Initialized = false;
        super.B();
    }

    @Override
    protected boolean ar(int n2) {
        boolean bl2 = this.oz.rm(n2);
        return true;
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.cM().cN();
    }

    private float gq() {
        float f2 = 0.0f;
        for (ecd ecd2 : this.oA) {
            cex cex2;
            float f3;
            if (ecd2.awL == -1) continue;
            String string = ecd2.fdT[ecd2.awL];
            if (string.length() == 0 && ecd2.awL != this.a(ecd2)) {
                f2 += 150.0f;
                continue;
            }
            fcv fcv2 = hsj.bvJ().hv(string);
            if (fcv2 == null || !(fcv2 instanceof cex) || (f3 = this.a(cex2 = (cex)fcv2)) == 0.0f) continue;
            if (f3 < 0.0f) {
                dkh.c(5, this.getClass().getSimpleName(), "calculateTotal() : BaseCost is below zero: " + f3);
                continue;
            }
            if (ecd2.awL == this.a(ecd2)) {
                f3 = 0.0f;
            }
            f2 += f3;
        }
        if (this.oD.hasChanged() && krp.a(this.oD) != null && this.oB.get((Object)SFPaperdollConstants$LayerTypes.LAYER_HAIR_COLOR) != null) {
            f2 += 150.0f;
        }
        if (this.oE.hasChanged() && krp.a(this.oE) != null && this.oB.get((Object)SFPaperdollConstants$LayerTypes.LAYER_SKIN_COLOR) != null) {
            f2 += 150.0f;
        }
        return f2;
    }

    private void gr() {
        Object object;
        int n2;
        ArrayList arrayList = kvs.cgy();
        ArrayList arrayList2 = kvs.cgy();
        for (ecd ecd2 : this.oA) {
            kts kts2;
            SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes;
            if (ecd2.awL == -1) continue;
            String string = ecd2.fdT[ecd2.awL];
            n2 = hsj.bvJ().getType(string);
            if (n2 == -1 && !string.equals("")) continue;
            if (string.equals("")) {
                string = ecd2.fdT[1];
                n2 = hsj.bvJ().getType(string);
                sFPaperdollConstants$LayerTypes = this.getLayerType(n2);
                kts2 = (kts)this.oB.get((Object)sFPaperdollConstants$LayerTypes);
                if (sFPaperdollConstants$LayerTypes == null || kts2 == null) continue;
                arrayList.add(sFPaperdollConstants$LayerTypes.ordinal());
                arrayList2.add(ecd2.awL);
                continue;
            }
            sFPaperdollConstants$LayerTypes = this.getLayerType(n2);
            kts2 = (kts)this.oB.get((Object)sFPaperdollConstants$LayerTypes);
            if (kts2 != null && kts2.ResourceType == n2) continue;
            arrayList.add(sFPaperdollConstants$LayerTypes.ordinal());
            arrayList2.add(ecd2.awL);
        }
        if (this.oD.hasChanged() && krp.a(this.oD) != null && this.oB.get((Object)SFPaperdollConstants$LayerTypes.LAYER_HAIR_COLOR) != null) {
            object = (hro)this.oB.get((Object)SFPaperdollConstants$LayerTypes.LAYER_HAIR_COLOR);
            if (!krp.a(this.oD).bul().equals(((hro)object).Color)) {
                arrayList.add(SFPaperdollConstants$LayerTypes.LAYER_HAIR_COLOR.ordinal());
                arrayList2.add(new Integer((int)krp.a(this.oD).aci()));
            }
        }
        if (this.oE.hasChanged() && krp.a(this.oE) != null && this.oB.get((Object)SFPaperdollConstants$LayerTypes.LAYER_SKIN_COLOR) != null) {
            object = (hro)this.oB.get((Object)SFPaperdollConstants$LayerTypes.LAYER_SKIN_COLOR);
            if (!krp.a(this.oE).bul().equals(((hro)object).Color)) {
                arrayList.add(SFPaperdollConstants$LayerTypes.LAYER_SKIN_COLOR.ordinal());
                arrayList2.add(new Integer((int)krp.a(this.oE).aci()));
            }
        }
        if (arrayList2.size() != arrayList.size()) {
            dkh.c(5, this.getClass().getSimpleName(), "buyButtonPressed() : Indexes.size (" + arrayList2.size() + ") != LayerTypes.size (" + arrayList.size() + ")");
            assert (false) : "WTF";
            return;
        }
        if (arrayList2.size() == 0) {
            return;
        }
        this.as(3);
        object = new int[arrayList2.size()];
        int n3 = arrayList2.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            object[i2] = (Integer)arrayList2.get(i2);
        }
        int[] nArray = new int[arrayList.size()];
        n2 = arrayList.size();
        for (n3 = 0; n3 < n2; ++n3) {
            nArray[n3] = (Integer)arrayList.get(n3);
        }
        ggz ggz2 = (ggz)this.cM().aFr.bV(11781);
        ggz2.hD(this.oj);
        ggz2.l(bvd.cXH);
        ggz2.hnI = (int[])object;
        ggz2.hnH = nArray;
        ggz2.Uk = this.cN().aHN.gQ;
        this.cN().aHN.a(ggz2);
    }

    private SFPaperdollConstants$LayerTypes getLayerType(int n2) {
        cex cex2 = (cex)hsj.bvJ().pi(n2);
        if (cex2 == null) {
            return null;
        }
        return cex2.zr();
    }

    private void gs() {
        float f2 = this.gq();
        kep kep2 = new kep(f2);
        this.op.D(((hbe)kep2).h());
        boolean bl2 = f2 <= this.cN().aHN.kNU.cfE();
        this.oq.pv(!bl2);
        for (dgk dgk2 : this.oC) {
            dgk.a(dgk2);
        }
        this.oD.apz();
        this.oE.apz();
    }

    private void d(boolean bl2) {
        if (bl2) {
            this.as(1);
            this.gu();
        } else {
            this.as(2);
            this.gv();
        }
        this.cN().aHM.a(this.oy, bl2);
        this.cN().aHN.kNU.aDr().a(bl2, this.ox);
    }

    private void as(int n2) {
        aey aey2 = (aey)this.cM().aFr.bV(7686);
        aey2.hD(this.cN().aHN.gQ);
        aey2.l(bvd.cXH);
        aey2.Type = n2;
        this.cN().aHN.a(aey2);
    }

    public int a(ecd ecd2) {
        int n2 = 0;
        if (this.oB == null) {
            return n2;
        }
        int n3 = hsj.bvJ().getType(ecd2.fdT[1]);
        if (n3 < 0) {
            return n2;
        }
        SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes = this.getLayerType(n3);
        kts kts2 = (kts)this.oB.get((Object)sFPaperdollConstants$LayerTypes);
        if (kts2 == null) {
            return n2;
        }
        String string = kts2.getResourceName();
        for (int i2 = 0; i2 < ecd2.fdT.length; ++i2) {
            if (!ecd2.fdT[i2].equalsIgnoreCase(string)) continue;
            n2 = i2;
            return n2;
        }
        return n2;
    }

    private void gt() {
        if (this.oC == null || this.oC.isEmpty()) {
            return;
        }
        this.ou = false;
        for (dgk dgk2 : this.oC) {
            dgk2.apA();
        }
        this.oD.reset();
        this.oE.reset();
        this.ou = true;
    }

    protected final void a(int n2, int n3, SFColorRGBA sFColorRGBA) {
        if (!this.ou) {
            return;
        }
        if (n2 == 3 || n2 == 4 ? !s && sFColorRGBA == null : !s && n3 <= 0) {
            throw new AssertionError();
        }
        fnw fnw2 = (fnw)this.cM().aFr.bV(9241);
        fnw2.hD(this.cN().aHN.gQ);
        fnw2.l(bvd.cXH);
        fnw2.bt = lmr.lnP;
        fnw2.SourceObjectGUID = this.cN().aHN.gQ;
        fnw2.TargetObjectGUID = this.cN().aHN.gQ;
        fnw2.FO = n2;
        fnw2.ResourceType = n3;
        fnw2.Color = sFColorRGBA;
        this.cN().aHN.a(fnw2);
    }

    private void gu() {
        ldd ldd2 = (ldd)this.cM().aFr.bV(2052);
        ldd2.hD(bvd.cWX);
        ldd2.l(bvd.cXH);
        ldd2.csm = SFCameraManager$CameraControllerTypes.BARBER_CAM;
        ldd2.ConfigType = 1;
        ldd2.kVo = false;
        this.cN().aHN.a(ldd2);
    }

    private void gv() {
        ldd ldd2 = (ldd)this.cM().aFr.bV(2052);
        ldd2.hD(bvd.cWX);
        ldd2.l(bvd.cXH);
        ldd2.ConfigType = 2;
        ldd2.kVo = true;
        ldd2.kVp = SFCameraManager$CameraControllerTypes.BARBER_CAM;
        this.cN().aHN.a(ldd2);
    }

    static /* synthetic */ void a(ip ip2) {
        ip2.gr();
    }

    static /* synthetic */ void a(ip ip2, int n2) {
        ip2.as(n2);
    }

    static /* synthetic */ void b(ip ip2) {
        ip2.gs();
    }

    static /* synthetic */ Map a(ip ip2, Map map2) {
        ip2.oB = map2;
        return ip2.oB;
    }

    static /* synthetic */ void c(ip ip2) {
        ip2.gt();
    }

    static /* synthetic */ Map d(ip ip2) {
        return ip2.oB;
    }

    static /* synthetic */ float a(ip ip2, cex cex2) {
        return ip2.a(cex2);
    }

    static /* synthetic */ String a(ip ip2, int n2, int n3) {
        return ip2.f(n2, n3);
    }
}

