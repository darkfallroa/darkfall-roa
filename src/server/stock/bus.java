// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class bus
extends ids {
    private final bql cRH;
    private boolean Initialized;

    public static SFSize a(hnf hnf2, bql bql2, lzk lzk2, az[] azArray) {
        int n2;
        int n3 = lzk2 == null ? 0 : lzk2.ang.W;
        for (n2 = 0; n2 < azArray.length; ++n2) {
            if (azArray[n2].bC.dd instanceof hbq) {
                if (n3 >= bql2.cLu) continue;
                n3 = bql2.cLu;
                continue;
            }
            SFSize sFSize = hnf2.b(azArray[n2].bC.dd.axJ, azArray[n2].bD);
            azArray[n2].bE = sFSize.H;
            if (n3 >= sFSize.W) continue;
            n3 = sFSize.W;
        }
        n2 = lzk2 == null ? 0 : lzk2.ang.H;
        for (int i2 = 0; i2 < azArray.length; ++i2) {
            azArray[i2].bE = azArray[i2].bC.dd instanceof hbq ? hnf2.c(azArray[i2].bC.dd.axJ, azArray[i2].bD, true, n3, true) : hnf2.b((dhe)azArray[i2].bC.dd.axJ, (String)azArray[i2].bD).H;
            n2 += azArray[i2].bE;
        }
        return new SFSize(bql2.cIa.W + n3 + bql2.cIa.W, bql2.cIa.H + n2 + bql2.cIa.H);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
    }

    @Override
    public void B() {
        assert (this.Initialized);
        super.B();
        this.Initialized = false;
    }

    public bus(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, bql bql2, lzk lzk2, bie bie2) {
        super(hnf2, string, sFPoint, sFSize, bql2.Rb);
        Object object;
        SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray;
        Comparable comparable;
        Object object3;
        this.cRH = bql2;
        int n2 = this.cRH.cIa.H;
        int n3 = this.cRH.cIa.W;
        if (lzk2 != null) {
            object3 = new att(this.fvt, (String)null, new SFPoint(n3, n2), null, lzk2);
            this.c((eqi)object3);
            n2 += lzk2.ang.H;
        }
        object3 = (bcs)hnf2;
        gft gft2 = ((bcs)object3).cN().aHN.d(bie2);
        ca ca2 = ((bcs)object3).kEC;
        this.a((bcs)object3, 54, 22, bie2.aDl().h(), ca2);
        ca2 = ((bcs)object3).dEE;
        this.a((bcs)object3, n3, 55, bie2.bHg().h(), ca2);
        if (gft2 != null) {
            ca2 = ((bcs)object3).dED;
            comparable = eab.eWh.a(new jhx(gft2.getLevel()));
            this.a((bcs)object3, n3, 120, ((hbe)comparable).h(), ca2);
        }
        if (gft2 == null) {
            return;
        }
        comparable = gft2.bdE();
        if (comparable == null) {
            return;
        }
        if (!(comparable instanceof loa)) {
            return;
        }
        lfn[] lfnArray = ((loa)comparable).cnT();
        if (lfnArray == null) {
            return;
        }
        ArrayList arrayList = kvs.cgy();
        for (lfn object22 : lfnArray) {
            if (!(object22 instanceof gty)) continue;
            sFSkillExtension$ExtensionTypeArray = (gty)object22;
            arrayList.add(sFSkillExtension$ExtensionTypeArray);
        }
        int n4 = 26;
        int n5 = 224;
        n2 = this.cRH.cIa.H - 3;
        for (gty gty2 : arrayList) {
            sFSkillExtension$ExtensionTypeArray = new SFPoint(n5, n2);
            object = (cex)hsj.bvJ().hv(gty2.getResourceName());
            lzk lzk3 = ((cex)object).kS();
            att att2 = new att(hnf2, gty2.getResourceName(), (SFPoint)sFSkillExtension$ExtensionTypeArray, new SFSize(24, 24), lzk3);
            att2.d(0.375f, 0.375f);
            this.c(att2);
            this.a((bcs)object3, n5 + 18, n2 + 11, Integer.toString(gty2.RZ()), ((bcs)object3).kEB);
            n2 += n4;
        }
        Map map2 = ((bcs)object3).cN().aHN.chU();
        Object var19_24 = null;
        if (map2 == null) {
            ((bcs)object3).cN().aHN.chK();
            return;
        }
        efc efc2 = (efc)map2.get(gft2.hWb.Type);
        if (efc2 == null) {
            return;
        }
        sFSkillExtension$ExtensionTypeArray = efc2.fil;
        if (sFSkillExtension$ExtensionTypeArray.length == 1) {
            object = new att(hnf2, "Tooltip extension sprite", new SFPoint(190, 12), new SFSize(24, 24), this.a(sFSkillExtension$ExtensionTypeArray[0]));
            this.c((eqi)object);
        } else {
            dkh.c(5, this.getClass().getSimpleName(), "onRenderColumn() : Nr of skillextensions [" + sFSkillExtension$ExtensionTypeArray.length + "] is invalid:  " + efc2);
            assert (false);
        }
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
        }
        assert (false);
        return lzk.lEn;
    }

    private bcs Xm() {
        return (bcs)this.fvt;
    }

    private void a(bcs bcs2, int n2, int n3, String string, ca ca2) {
        int n4 = 210;
        int n5 = ca2.dd instanceof hbq ? bcs2.c(ca2.dd.axJ, string, true, n4, true) : bcs2.b((dhe)ca2.dd.axJ, (String)string).H;
        dck dck2 = new dck(this.fvt, null, new SFPoint(n2, n3), new SFSize(n4, n5), ca2.dd, string);
        this.c(dck2);
    }
}

