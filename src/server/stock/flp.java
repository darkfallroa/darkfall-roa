// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;

public class flp {
    private final boolean bX = false;
    private final dux ResourceTree = hsj.bvJ();
    private final gjv ggU;
    private final jis gT;
    private static final bhk avl = new bhk(true);
    protected exv MessageDelegator = null;

    public flp(exv exv2, jis jis2) {
        this.MessageDelegator = exv2;
        this.gT = jis2;
        this.ggU = new gjv(this.MessageDelegator);
    }

    public void a(gf gf2) {
        assert (this.MessageDelegator != null);
        if (hip.bqA()) {
            // empty if block
        }
        this.f(gf2);
        this.e(gf2);
        this.d(gf2);
        this.c(gf2);
    }

    public void b(gf gf2) {
        if (hip.bqA()) {
            return;
        }
        lwx lwx2 = gf2.eA();
        if (lwx2 != null) {
            return;
        }
        this.ggU.a(0, this.gT);
    }

    private void c(gf gf2) {
        lwx lwx2 = gf2.kB;
        arw arw2 = this.gT.bQR().yg();
        if (!(arw2 instanceof hnd)) {
            assert (false) : "SessionObject is not SFSessionObjectPlayer. Actual classname = " + arw2.getClass().getSimpleName();
            return;
        }
        hty hty2 = ((hnd)arw2).bsI();
        if (hty2 == null || lwx2 == null) {
            return;
        }
        ((gxu)hty2.eR().rK()).ya(this.gT.bRf());
        lwx2.a(null);
        this.ggU.a(lwx2, hty2);
    }

    private void d(gf gf2) {
        dsy[] dsyArray = gf2.ey();
        if (dsyArray == null || dsyArray.length == 0) {
            dkh.c(4, this.getClass().getSimpleName(), "getCharacterTraitsAttributes() : Not Attributes in PSO!");
            return;
        }
        Map map2 = this.gT.bQR().aup().getAttributeMap();
        for (dsy dsy2 : dsyArray) {
            dsy dsy3 = (dsy)map2.get(dsy2.getType());
            if (dsy3 == null) {
                dkh.c(4, this.getClass().getSimpleName(), "getCharacterTraitsAttributes() : PsoAttribute [" + dsy2.getDataType() + "], [" + dsy2.getName() + "] found in Persistence, but not on char. Attrib == null");
                continue;
            }
            if (dsy3 instanceof efr) {
                if (dsy2.getType() == 352 && dsy2 instanceof efr) {
                    Float f2 = (Float)((efr)dsy2).getValue();
                    if ((double)f2.floatValue() <= 20.0) {
                        f2 = new Float(20.0);
                    }
                    ((efr)dsy3).setValue(f2);
                    continue;
                }
                ((efr)dsy3).setValue(((efr)dsy2).getValue());
                continue;
            }
            if (dsy3 instanceof biu) {
                ((biu)dsy3).setValue(((biu)dsy2).getValue());
                if (dsy2.getType() != 1296) continue;
                continue;
            }
            dkh.c(4, this.getClass().getSimpleName(), "getCharacterTraitsAttributes() : PsoAttribute [" + dsy2.getName() + "] found in Persistence, but not supported. Attrib Class = " + dsy3.getClass().getName() + ", PsoAttribClass = " + dsy2.getClass().getSimpleName());
        }
    }

    private void e(gf gf2) {
        ajb ajb2 = gf2.ez();
        if (ajb2 == null || ajb2.aCq == null || ajb2.aCq.length == 0) {
            dkh.c(4, this.getClass().getSimpleName(), "getCharacterTraitsFromPSO() : Found not PSO Skills, so using default values on all skills!");
            return;
        }
        Map map2 = this.gT.bQR().aty().bWP();
        int[] nArray = ajb2.aCq;
        float[] fArray = ajb2.aCr;
        if (nArray.length != fArray.length) {
            assert (false) : "SkillTypes.length [" + nArray.length + "] != SkillLevels.length [" + fArray.length + "]";
            return;
        }
        int n2 = nArray.length;
        for (int i2 = 0; i2 < n2 && nArray[i2] != 0; ++i2) {
            kor kor2 = (kor)map2.get(nArray[i2]);
            if (kor2 != null) {
                kor2.cq(fArray[i2]);
                continue;
            }
            kor kor3 = avl.hG(nArray[i2]);
            if (kor3 != null) {
                kor3.setGUID(this.MessageDelegator.DT());
                kor3.cq(fArray[i2]);
                this.gT.bQR().bi(kor3);
                continue;
            }
            dkh.c(5, this.getClass().getSimpleName(), "loadCharacterTraitsSkills() : Could not create Skill [" + nArray[i2] + "] !");
        }
    }

    private void f(gf gf2) {
        if (hip.bqA()) {
            return;
        }
        lwx lwx2 = gf2.eA();
        if (lwx2 == null) {
            return;
        }
        int n2 = lwx2.a(null);
        ((jua)this.gT.bQR().eR().rK()).FQ(n2);
        this.ggU.a(lwx2, this.gT.bQR().eR().rK());
    }

    public void g(gf gf2) {
        block5: {
            block4: {
                assert (this.gT != null);
                if (!hip.bqA()) break block4;
                int[] nArray = (int[])hsj.bwp().get(this.gT.bQR().yg().Cz());
                if (nArray == null || nArray.length <= 0) break block5;
                for (int i2 = 0; i2 < nArray.length; ++i2) {
                    this.bb(1, nArray[i2]);
                }
                break block5;
            }
            goj[] gojArray = gf2.ex();
            if (gojArray == null) {
                return;
            }
            for (goj goj2 : gojArray) {
                int n2 = this.ResourceTree.getType(goj2.hwI);
                this.bb(1, n2);
            }
        }
    }

    protected final void bb(int n2, int n3) {
        assert (n3 > 0);
        fnw fnw2 = (fnw)this.MessageDelegator.a(9241, this.gT.bQR().yg().getGUID(), this.gT.bQR().getGUID().getOSGUID());
        fnw2.bt = lmr.lnP;
        fnw2.SourceObjectGUID = this.gT.bQR().getGUID();
        fnw2.TargetObjectGUID = this.gT.bQR().getGUID();
        fnw2.FO = n2;
        fnw2.ResourceType = n3;
        fnw2.Color = null;
        this.MessageDelegator.w(fnw2);
    }

    public gf j(boolean bl2, boolean bl3) {
        gf gf2 = new gf();
        gf2.M = this.gT.getGUID().getObjectSpaceGUID();
        if (this.gT.bQR() == null) {
            dkh.c(5, this.getClass().getSimpleName(), "saveCharacterTraitsInPSO() : PlayerObject is null!");
            return null;
        }
        gf2.M = this.gT.getGUID().getObjectSpaceGUID();
        this.ggU.ko(bl2);
        this.a(gf2, bl3);
        this.j(gf2);
        this.i(gf2);
        this.h(gf2);
        this.b(gf2, bl3);
        this.ggU.ko(false);
        return gf2;
    }

    private void a(gf gf2, boolean bl2) {
        gf2.a(this.ggU.a(this.gT.bQR().eR().rK(), gf2.M, bl2));
    }

    private void h(gf gf2) {
        SFPaperdollConstants$LayerTypes[] sFPaperdollConstants$LayerTypesArray;
        ArrayList arrayList = kvs.cgy();
        assert (this.gT != null) : "PSO is null";
        beo beo2 = this.gT.bQR();
        assert (beo2 != null) : "PSO.getCharacterObject() is null.";
        fcn fcn2 = (fcn)this.gT.bQR().ED();
        Map map2 = fcn2.aMU();
        if (map2 == null) {
            map2 = fcn2.bYh();
        }
        for (SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes : sFPaperdollConstants$LayerTypesArray = ctf.dZo) {
            kts kts2 = (kts)map2.get((Object)sFPaperdollConstants$LayerTypes);
            if (kts2 == null) continue;
            goj goj2 = new goj(kts2.getResourceName());
            arrayList.add(goj2);
        }
        gf2.a(arrayList.toArray(new goj[arrayList.size()]));
    }

    private void b(gf gf2, boolean bl2) {
        arw arw2 = this.gT.bQR().yg();
        if (!(arw2 instanceof hnd)) {
            assert (false) : "SessionObject is not SFSessionObjectPlayer. Actual classname = " + arw2.getClass().getSimpleName();
            return;
        }
        hty hty2 = ((hnd)arw2).bsI();
        if (hty2 == null) {
            return;
        }
        kna kna2 = hty2.eR().rK();
        lwx lwx2 = this.ggU.a(hty2, gf2.M, bl2);
        this.gT.fA(((gxu)kna2).blu());
        gf2.kB = lwx2;
    }

    private void i(gf gf2) {
        Map map2 = this.gT.bQR().atU().bWP();
        Collection collection = map2.values();
        int[] nArray = new int[collection.size()];
        float[] fArray = new float[collection.size()];
        int n2 = 0;
        for (kor kor2 : collection) {
            if (!(kor2.getAdvancementRate() > 0.0f)) continue;
            nArray[n2] = kor2.gQ();
            fArray[n2] = kor2.NM();
            ++n2;
        }
        ajb ajb2 = new ajb();
        ajb2.aCr = fArray;
        ajb2.aCq = nArray;
        gf2.a(ajb2);
    }

    private void j(gf gf2) {
        int[] nArray = nc.FM;
        ArrayList arrayList = kvs.Il(nArray.length);
        Map map2 = this.gT.bQR().aup().getAttributeMap();
        for (int n2 : nArray) {
            dsy dsy2 = (dsy)map2.get(n2);
            if (dsy2 == null) {
                dkh.c(5, this.getClass().getSimpleName(), "saveCharacterTraitsAttributes() : Could not find AttributeType [" + n2 + "] for player = " + gf2);
                continue;
            }
            arrayList.add(dsy2);
        }
        gf2.a(arrayList.toArray(new dsy[arrayList.size()]));
    }
}

