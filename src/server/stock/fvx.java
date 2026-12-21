// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import spenefett.gamelogic.framework.object.environment.SFEnvironment$AllowedEffects;
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class fvx
extends esw {
    private final boolean bX = false;
    private SFEnvironment$AllowedEffects cQB = SFEnvironment$AllowedEffects.NONE;
    public static final int gVs = 1;
    public static final int gVt = 50400;
    public static final int gVu = 60;
    public static final int gVv = 3600;
    public static final int gVw = 86400;
    public static final int gVx = 1440;
    public static final int gVy = 0;
    public static final int gVz = 86400;
    public static final int gVA = 1296;
    public static final int gVB = 28;
    public static final int gVC = 259;
    public static final int gVD = 360;
    public static final int gVE = 60;
    public static final int gVF = 2;
    public static final int gVG = 1800;
    private TreeSet gVH = kvs.cgK();
    private TreeSet gVI = kvs.cgK();
    private fio[] gVJ;
    private boolean foz = false;
    private Map gVK = new HashMap();
    private List gVL = kvs.cgy();
    private boolean gVM = false;
    private int gVN;
    private double gVO;
    private double gVP;
    private boolean vJ = true;
    private boolean gVQ;
    public static int gVR = 20;
    private boolean gVS;

    dt e(SFEnvironmentObjectTypes sFEnvironmentObjectTypes) {
        return (dt)this.gVK.get((Object)sFEnvironmentObjectTypes);
    }

    public void uv(int n2) {
        if (this.vJ) {
            if (!this.gVS) {
                this.uw(n2);
            }
            this.vJ = false;
        }
        this.uz(n2);
        this.uy(n2);
    }

    public void uw(int n2) {
        this.aWN();
        List list = this.uB(n2);
        for (fio fio2 : list) {
            assert (fio2 != null);
            Object object = this.a(fio2.Bu(), fio2.aPj());
            if (object == null) continue;
            apy apy2 = new apy();
            apy2.a(fio2.Bu());
            apy2.eQ(fio2.aPj());
            int n3 = 0;
            int n4 = 0;
            if (fio2.aPi() > 0) {
                n4 += fio2.aPi();
            }
            if (n3 > 86400 && (n3 -= 86400) > 86400) {
                String string = "StartTime is invalid = " + n3;
                assert (false) : string;
                return;
            }
            if (n4 > 86400 && (n4 -= 86400) > 86400) {
                String string = "EndTime is invalid = " + n4;
                assert (false) : string;
                return;
            }
            apy2.eR(n3);
            apy2.eP(n4);
            apy2.v(object);
            apy2.w(fio2.getValue());
            apy2.u(fio2.getValue());
            this.gVL.add(apy2);
        }
    }

    public void ux(int n2) {
        this.gVI.clear();
        this.gVL.clear();
        this.uw(n2);
    }

    private void aWN() {
        boolean bl2 = true;
        if (this.gVS) {
            return;
        }
        dt dt2 = (dt)this.MessageDelegator.br(bvd.cYS);
        if (dt2 == null) {
            assert (false);
        } else {
            this.a(dt2);
        }
        if ((dt2 = (dt)this.MessageDelegator.br(bvd.cYR)) == null) {
            assert (false);
        } else {
            this.a(dt2);
        }
        if ((dt2 = (dt)this.MessageDelegator.br(bvd.cYM)) == null) {
            assert (false);
        } else {
            this.a(dt2);
        }
        if ((dt2 = (dt)this.MessageDelegator.br(bvd.cYN)) == null) {
            assert (false);
        } else {
            this.a(dt2);
        }
        if ((dt2 = (dt)this.MessageDelegator.br(bvd.cYP)) == null) {
            assert (false);
        } else {
            this.a(dt2);
        }
        if ((dt2 = (dt)this.MessageDelegator.br(bvd.cYO)) == null) {
            assert (false);
        } else {
            this.a(dt2);
        }
        if ((dt2 = (dt)this.MessageDelegator.br(bvd.cYT)) == null) {
            assert (false);
        } else {
            this.a(dt2);
        }
        if ((dt2 = (dt)this.MessageDelegator.br(bvd.cYQ)) == null) {
            assert (false);
        } else {
            this.a(dt2);
        }
        if ((dt2 = (dt)this.MessageDelegator.br(bvd.cYU)) != null) {
            this.a(dt2);
        }
        dt2 = (dt)this.MessageDelegator.br(bvd.cYV);
        if (dt2 != null) {
            this.a(dt2);
        }
        this.gVS = true;
    }

    private void uy(int n2) {
        Iterator iterator = this.gVL.iterator();
        while (iterator.hasNext()) {
            float f2;
            apy apy2 = (apy)iterator.next();
            if (!apy2.Bw()) {
                iterator.remove();
                apy2.w(apy2.Bq());
                this.a(apy2);
                continue;
            }
            if (n2 > apy2.Bp()) {
                iterator.remove();
                apy2.w(apy2.Bq());
                this.a(apy2);
                continue;
            }
            if (apy2.Bt().equals(apy2.Bq())) {
                iterator.remove();
                apy2.w(apy2.Bq());
                this.a(apy2);
                continue;
            }
            if (apy2.Bt() instanceof Boolean) {
                apy2.w(apy2.Bq());
                this.a(apy2);
                iterator.remove();
                continue;
            }
            if (apy2.Bt() instanceof String) {
                apy2.w(apy2.Bq());
                this.a(apy2);
                iterator.remove();
                continue;
            }
            float f3 = apy2.Bp() - apy2.Bs();
            float f4 = n2 - apy2.Bs();
            if (f3 < 0.0f) assert ((f3 += 86400.0f) >= 0.0f) : "total time is still messed up.";
            if (f4 < 0.0f) {
                f4 = 86400 - n2;
                assert (f4 >= 0.0f) : "total time is still messed up.";
            }
            if ((f2 = f4 / f3) < 0.0f) {
                // empty if block
            }
            if (f2 < 0.0f || f2 > 1.0f) {
                iterator.remove();
                continue;
            }
            if (f2 > 1.0f) {
                f2 = 1.0f;
            }
            if (f2 < 0.0f) {
                f2 = 0.0f;
            }
            assert (f2 >= 0.0f && f2 <= 1.0f) : "Lerp value invalid = " + f2;
            Object object = this.c(apy2.Bt(), apy2.Bq(), f2);
            apy2.w(object);
            this.a(apy2);
        }
    }

    public Object c(Object object, Object object2, float f2) {
        if (object instanceof SFColorRGBA) {
            SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp((SFColorRGBA)object, (SFColorRGBA)object2, f2);
            return sFColorRGBA;
        }
        if (object instanceof Float) {
            return new Float(izc.lerp(((Float)object).floatValue(), ((Float)object2).floatValue(), f2));
        }
        if (object instanceof SFVector3) {
            return SFVector3.lerp((SFVector3)object, (SFVector3)object2, f2);
        }
        return null;
    }

    private void uz(int n2) {
        List list = this.uA(n2);
        int n3 = list.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            int n4;
            fio fio2 = (fio)list.get(i2);
            assert (fio2 != null);
            Object object = this.a(fio2.Bu(), fio2.aPj());
            if (object == null) continue;
            apy apy2 = new apy();
            apy2.a(fio2.Bu());
            apy2.eQ(fio2.aPj());
            int n5 = n4 = fio2.Bs();
            if (fio2.aPi() > 0) {
                n5 += fio2.aPi();
            }
            if (n4 > 86400 && (n4 -= 86400) > 86400) {
                String string = "StartTime is invalid = " + n4;
                assert (false) : string;
                return;
            }
            if (n5 > 86400 && (n5 -= 86400) > 86400) {
                String string = "EndTime is invalid = " + n5;
                assert (false) : string;
                return;
            }
            apy2.eR(n4);
            apy2.eP(n5);
            apy2.v(object);
            apy2.u(fio2.getValue());
            apy2.bs(fio2.Bw());
            this.gVL.add(apy2);
        }
    }

    public void a(apy apy2) {
        if (!this.gVM) {
            return;
        }
        dt dt2 = (dt)this.gVK.get((Object)apy2.Bu());
        if (dt2 == null) {
            return;
        }
        if (apy2.Bu() == SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_RAIN && apy2.Br() == 1 && ((Boolean)apy2.Bq()).booleanValue()) {
            kbh kbh2 = (kbh)this.gVK.get((Object)SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE);
            if (kbh2 == null) {
                dkh.c(5, "SFEnvironment", "setEnvironmentProperty() Did not find atmosphere. Not Good.");
                assert (false);
                return;
            }
            if ((double)kbh2.Bj() < 0.5 || (double)kbh2.Bk() < 0.7) {
                return;
            }
        } else if (apy2.Bu() == SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SNOW && apy2.Br() == 1 && ((Boolean)apy2.Bq()).booleanValue()) {
            kbh kbh3 = (kbh)this.gVK.get((Object)SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE);
            if (kbh3 == null) {
                dkh.c(5, "SFEnvironment", "setEnvironmentProperty() Did not find atmosphere. Not Good.");
                assert (false);
                return;
            }
            if ((double)kbh3.Bj() < 0.5 || (double)kbh3.Bk() < 0.4) {
                return;
            }
        }
        dt2.a(apy2.Br(), apy2.Bx());
        dt2.ci();
    }

    private Object a(SFEnvironmentObjectTypes sFEnvironmentObjectTypes, int n2) {
        dt dt2 = (dt)this.gVK.get((Object)sFEnvironmentObjectTypes);
        if (dt2 == null) {
            return null;
        }
        Object object = dt2.C(n2 & 0xFF);
        if (object == null) {
            return null;
        }
        return object;
    }

    public List uA(int n2) {
        if (this.gVI.isEmpty()) {
            if (!this.foz) {
                return kvs.cgy();
            }
            this.gVI = (TreeSet)this.gVH.clone();
            this.foz = false;
        }
        Iterator iterator = this.gVI.iterator();
        fio fio2 = null;
        Map map2 = kvs.cgz();
        while (iterator.hasNext() && n2 >= (fio2 = (fio)iterator.next()).Bs()) {
            map2.put(fio2.Bv(), fio2);
            iterator.remove();
        }
        ArrayList arrayList = kvs.cgy();
        for (fio fio3 : map2.values()) {
            arrayList.add(fio3);
        }
        return arrayList;
    }

    private List uB(int n2) {
        List<fio> list = kvs.cgy();
        Map map2 = kvs.cgz();
        for (fio fio2 : this.gVH) {
            map2.put(fio2.Bv(), fio2);
        }
        this.gVI = (TreeSet)this.gVH.clone();
        list = this.uA(n2);
        for (fio fio2 : list) {
            map2.put(fio2.Bv(), fio2);
        }
        list.clear();
        for (fio fio2 : map2.values()) {
            list.add(fio2);
        }
        return list;
    }

    @Override
    public void cleanUp() {
        this.aWO();
        super.cleanUp();
    }

    public void aWO() {
        this.gVI.clear();
        this.gVL.clear();
    }

    @Override
    public void addRelation(abg abg2) {
        if (abg2.rG().equals(this.GUID) && !abg2.rH().equals(this.GUID)) {
            kof kof2 = this.MessageDelegator.br(abg2.rH());
            if (kof2 != null && kof2 instanceof dt) {
                this.a((dt)kof2);
            } else {
                dkh.c(4, this.getClass().getSimpleName(), "addRelation() : Object-Type not SFEnvironmentObjectInterface! Object= " + kof2);
            }
        } else {
            String string = "Cannot add Relation for Object [" + this.GUID + "]. StartPoint doesnt have matching GUID, or Endpoint has matching GUID. The Relation is: " + abg2 + ".";
            dkh.c(5, "spenefett.gamelogic.framework.object.logicobject.SFLogicObject", "addRelation() : " + string);
            assert (false) : string;
        }
    }

    private void a(dt dt2) {
        if (dt2 == null) {
            dkh.c(4, this.getClass().getSimpleName(), "addEnvironmentObject() : ++++ EnvObject is null! +++");
            return;
        }
        this.gVK.put(dt2.ch(), dt2);
    }

    public void a(fio fio2) {
        this.gVH.add(fio2);
    }

    public int aWP() {
        return this.gVH.size();
    }

    public void aWQ() {
        this.gVI.clear();
    }

    public void aWR() {
        this.gVL.clear();
    }

    public int aWS() {
        return this.gVN;
    }

    public void uC(int n2) {
        this.gVN = n2;
    }

    public boolean aWT() {
        return this.gVM;
    }

    public void jg(boolean bl2) {
        this.gVM = bl2;
    }

    public List aWU() {
        return this.gVL;
    }

    public Map aWV() {
        Map map2 = kvs.cgz();
        for (apy apy2 : this.gVL) {
            map2.put(apy2.Bv(), apy2);
        }
        return map2;
    }

    public void jh(boolean bl2) {
        this.foz = bl2;
    }

    public boolean aWW() {
        return this.gVQ;
    }

    public void ji(boolean bl2) {
        this.gVQ = bl2;
    }

    public SFEnvironment$AllowedEffects Wi() {
        return this.cQB;
    }

    public void a(SFEnvironment$AllowedEffects sFEnvironment$AllowedEffects) {
        this.cQB = sFEnvironment$AllowedEffects;
    }

    public void uD(int n2) {
        SFEnvironment$AllowedEffects[] sFEnvironment$AllowedEffectsArray = SFEnvironment$AllowedEffects.values();
        this.cQB = n2 < 0 || n2 >= sFEnvironment$AllowedEffectsArray.length ? SFEnvironment$AllowedEffects.NONE : sFEnvironment$AllowedEffectsArray[n2];
    }

    public fio[] aWX() {
        return this.gVJ;
    }

    public void a(fio[] fioArray) {
        this.gVJ = fioArray;
    }

    public TreeSet aWY() {
        return this.gVH;
    }
}

