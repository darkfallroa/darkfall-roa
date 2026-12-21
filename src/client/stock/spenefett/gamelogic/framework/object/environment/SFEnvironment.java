// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.environment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeSet;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.environment.SFEnvironment$AllowedEffects;
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class SFEnvironment
extends cgf {
    private final boolean mjz = false;
    private SFEnvironment$AllowedEffects mka = SFEnvironment$AllowedEffects.NONE;
    private SFEnvironment$AllowedEffects[] cbzy;
    private float[] cbzz;
    public static final int mkb = 1;
    public static int mkc = 50400;
    public static final int mkd = 60;
    public static final int mke = 3600;
    public static final int mkf = 86400;
    public static final int mkg = 1440;
    public static final int mkh = 0;
    public static final int mki = 86400;
    public static final int mkj = 1296;
    public static final int mkk = 28;
    public static final int mkl = 259;
    public static final int mkm = 360;
    public static final int mkn = 60;
    public static final int mko = 2;
    public static final int mkp = 1800;
    private TreeSet mkq = ner.rzu();
    private TreeSet mkr = ner.rzu();
    private brs[] mks;
    private brh ccaa;
    private boolean mkt = false;
    private Map mku = new HashMap();
    private List mkv = ner.rzj();
    private static final float cnbj = 0.25f;
    private static boolean cnbk = false;
    private dpv cnbl;
    private boolean mkw = false;
    private int mkx;
    private double mky;
    private double mkz;
    private boolean aih = true;
    private boolean mla;
    public static int mlb = 20;
    private boolean mlc;

    dvk aaa(SFEnvironmentObjectTypes sFEnvironmentObjectTypes) {
        return (dvk)this.mku.get((Object)sFEnvironmentObjectTypes);
    }

    public void axk(int n) {
        if (this.aih) {
            if (!this.mlc) {
                this.axl(n);
            }
            this.aih = false;
        }
        this.axo(n);
        this.axn(n);
    }

    public void axl(int n) {
        this.evx();
        List list = this.axq(n);
        for (brs brs2 : list) {
            assert (brs2 != null);
            Object object = this.aaa(brs2.ewt(), brs2.exi());
            if (object == null) continue;
            brj brj2 = new brj();
            brj2.aab(brs2.ewt());
            brj2.axu(brs2.exi());
            int n2 = 0;
            int n3 = 0;
            if (brs2.exh() > 0) {
                n3 += brs2.exh();
            }
            if (n2 > 86400 && (n2 -= 86400) > 86400) {
                String string = "StartTime is invalid = " + n2;
                assert (false) : string;
                return;
            }
            if (n3 > 86400 && (n3 -= 86400) > 86400) {
                String string = "EndTime is invalid = " + n3;
                assert (false) : string;
                return;
            }
            brj2.axv(n2);
            brj2.axt(n3);
            brj2.aam(object);
            brj2.aan(brs2.anl());
            brj2.aal(brs2.anl());
            this.mkv.add(brj2);
        }
    }

    public void axm(int n) {
        this.mkr.clear();
        this.mkv.clear();
        this.axl(n);
    }

    private void evx() {
        boolean bl = true;
        if (this.mlc) {
            return;
        }
        dvk dvk2 = (dvk)this.MessageDelegator.aad(net.bpfn);
        if (dvk2 == null) {
            assert (false);
        } else {
            this.aaa(dvk2);
        }
        if ((dvk2 = (dvk)this.MessageDelegator.aad(net.bpfm)) == null) {
            assert (false);
        } else {
            this.aaa(dvk2);
        }
        if ((dvk2 = (dvk)this.MessageDelegator.aad(net.bpfh)) == null) {
            assert (false);
        } else {
            this.aaa(dvk2);
        }
        if ((dvk2 = (dvk)this.MessageDelegator.aad(net.bpfi)) == null) {
            assert (false);
        } else {
            this.aaa(dvk2);
        }
        if ((dvk2 = (dvk)this.MessageDelegator.aad(net.bpfk)) == null) {
            assert (false);
        } else {
            this.aaa(dvk2);
        }
        if ((dvk2 = (dvk)this.MessageDelegator.aad(net.bpfj)) == null) {
            assert (false);
        } else {
            this.aaa(dvk2);
        }
        if ((dvk2 = (dvk)this.MessageDelegator.aad(net.bpfo)) == null) {
            assert (false);
        } else {
            this.aaa(dvk2);
        }
        if ((dvk2 = (dvk)this.MessageDelegator.aad(net.bpfl)) == null) {
            assert (false);
        } else {
            this.aaa(dvk2);
        }
        if ((dvk2 = (dvk)this.MessageDelegator.aad(net.bpfp)) != null) {
            this.aaa(dvk2);
        }
        dvk2 = (dvk)this.MessageDelegator.aad(net.bpfq);
        if (dvk2 != null) {
            this.aaa(dvk2);
        }
        dvk2 = (dvk)this.MessageDelegator.aad(net.ccgj);
        if (dvk2 != null) {
            this.aaa(dvk2);
        }
        dvk2 = (dvk)this.MessageDelegator.aad(net.ccgk);
        if (dvk2 != null) {
            this.aaa(dvk2);
        }
        this.mlc = true;
    }

    private void axn(int n) {
        Iterator iterator = this.mkv.iterator();
        while (iterator.hasNext()) {
            float f;
            brj brj2 = (brj)iterator.next();
            if (!brj2.ewv()) {
                iterator.remove();
                brj2.aan(brj2.ewp());
                this.aaa(brj2);
                continue;
            }
            if (n > brj2.ewo()) {
                iterator.remove();
                brj2.aan(brj2.ewp());
                this.aaa(brj2);
                continue;
            }
            if (brj2.ews().equals(brj2.ewp())) {
                iterator.remove();
                brj2.aan(brj2.ewp());
                this.aaa(brj2);
                continue;
            }
            if (brj2.ews() instanceof Boolean) {
                brj2.aan(brj2.ewp());
                this.aaa(brj2);
                iterator.remove();
                continue;
            }
            if (brj2.ews() instanceof String) {
                brj2.aan(brj2.ewp());
                this.aaa(brj2);
                iterator.remove();
                continue;
            }
            float f2 = brj2.ewo() - brj2.ewr();
            float f3 = n - brj2.ewr();
            if (f2 < 0.0f) assert ((f2 += 86400.0f) >= 0.0f) : "total time is still messed up.";
            if (f3 < 0.0f) {
                f3 = 86400 - n;
                assert (f3 >= 0.0f) : "total time is still messed up.";
            }
            if ((f = f3 / f2) < 0.0f) {
                // empty if block
            }
            if (f < 0.0f || f > 1.0f) {
                iterator.remove();
                continue;
            }
            if (f > 1.0f) {
                f = 1.0f;
            }
            if (f < 0.0f) {
                f = 0.0f;
            }
            assert (f >= 0.0f && f <= 1.0f) : "Lerp value invalid = " + f;
            Object object = this.aaa(brj2, brj2.ews(), brj2.ewp(), f);
            brj2.aan(object);
            this.aaa(brj2);
        }
    }

    public Object aaa(brj brj2, Object object, Object object2, float f) {
        if (brj2.ewt() == SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_FOG && object instanceof Float && object2 instanceof Float) {
            dpv dpv2;
            boolean bl;
            Float f2;
            int n = brj2.ewq() & 0xFF;
            float f3 = ((Float)object).floatValue();
            float f4 = ((Float)object2).floatValue();
            if ((n == 2 || n == 3) && f3 > 1.0f != f4 > 1.0f && (f2 = dvx.aaa(f3, f4, f, (bl = (dpv2 = this.wub()) != null && dpv2.jhg() > dpv2.jhf()) ? dpv2.jhf() : 0.25f, bl ? dpv2.jhg() : 380.0f)) != null) {
                return f2;
            }
        }
        return this.aaa(object, object2, f);
    }

    private dpv wub() {
        SFObject sFObject;
        if (this.cnbl != null) {
            return this.cnbl;
        }
        dxg dxg2 = this.MessageDelegator != null ? this.MessageDelegator.kbw() : null;
        SFObjectSpaceManager sFObjectSpaceManager = dxg2 != null ? dxg2.kbs() : null;
        SFObject sFObject2 = sFObject = sFObjectSpaceManager != null ? sFObjectSpaceManager.aad(net.bbr) : null;
        if (sFObject instanceof dpv) {
            this.cnbl = (dpv)sFObject;
        } else if (!cnbk) {
            cnbk = true;
            nhv.aav(4, "SFEnvironment", "getFogBlendCamera() : no camera object, fog distance blends use the default view distance.");
        }
        return this.cnbl;
    }

    public Object aaa(Object object, Object object2, float f) {
        if (object instanceof SFColorRGBA) {
            SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp((SFColorRGBA)object, (SFColorRGBA)object2, f);
            return sFColorRGBA;
        }
        if (object instanceof Float) {
            return new Float(nhd.lerp(((Float)object).floatValue(), ((Float)object2).floatValue(), f));
        }
        if (object instanceof SFVector3) {
            return SFVector3.lerp((SFVector3)object, (SFVector3)object2, f);
        }
        return null;
    }

    private void axo(int n) {
        List list = this.axp(n);
        int n2 = list.size();
        for (int i = 0; i < n2; ++i) {
            int n3;
            brs brs2 = (brs)list.get(i);
            assert (brs2 != null);
            Object object = this.aaa(brs2.ewt(), brs2.exi());
            if (object == null) continue;
            brj brj2 = new brj();
            brj2.aab(brs2.ewt());
            brj2.axu(brs2.exi());
            int n4 = n3 = brs2.ewr();
            if (brs2.exh() > 0) {
                n4 += brs2.exh();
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
            brj2.axv(n3);
            brj2.axt(n4);
            brj2.aam(object);
            brj2.aal(brs2.anl());
            brj2.aji(brs2.ewv());
            this.aac(brj2);
        }
    }

    public void aaa(SFEnvironmentObjectTypes sFEnvironmentObjectTypes, int n, Object object, int n2, int n3) {
        Object object2;
        Object object3 = this.aaa(sFEnvironmentObjectTypes, n);
        if (object3 == null || object == null) {
            return;
        }
        int n4 = n3;
        int n5 = 86400 - n2;
        if (n4 > n5) {
            object2 = this.aaa(object3, object, (float)n5 / (float)n4);
            if (object2 != null) {
                object = object2;
            }
            n4 = n5;
        }
        object2 = new brj();
        ((brj)object2).aab(sFEnvironmentObjectTypes);
        ((brj)object2).axu(n);
        ((brj)object2).axv(n2);
        ((brj)object2).axt(n2 + Math.max(n4, 0));
        ((brj)object2).aam(object3);
        ((brj)object2).aan(object3);
        ((brj)object2).aal(object);
        ((brj)object2).aji(n4 > 0);
        this.aac((brj)object2);
    }

    private void aac(brj brj2) {
        Iterator iterator = this.mkv.iterator();
        while (iterator.hasNext()) {
            brj brj3 = (brj)iterator.next();
            if (brj3.ewt() != brj2.ewt() || brj3.ewq() != brj2.ewq()) continue;
            iterator.remove();
        }
        this.mkv.add(brj2);
    }

    private float abb(int n, float f) {
        for (brj brj2 : this.mkv) {
            if (brj2.ewt() != SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE || (brj2.ewq() & 0xFF) != n || !(brj2.ewp() instanceof Float)) continue;
            return Math.max(f, ((Float)brj2.ewp()).floatValue());
        }
        return f;
    }

    public void aaa(brj brj2) {
        if (!this.mkw) {
            return;
        }
        dvk dvk2 = (dvk)this.mku.get((Object)brj2.ewt());
        if (dvk2 == null) {
            return;
        }
        if (brj2.ewt() == SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_RAIN && brj2.ewq() == 1 && ((Boolean)brj2.ewp()).booleanValue()) {
            dvo dvo2 = (dvo)this.mku.get((Object)SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE);
            if (dvo2 == null) {
                nhv.aav(5, "SFEnvironment", "setEnvironmentProperty() Did not find atmosphere. Not Good.");
                assert (false);
                return;
            }
            float f = this.abb(1, dvo2.jtv());
            float f2 = this.abb(2, dvo2.jtw());
            if (this.mka != SFEnvironment$AllowedEffects.SEASTORM && ((double)f < 0.6 || (double)f2 < 0.6)) {
                return;
            }
        } else if (brj2.ewt() == SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SNOW && brj2.ewq() == 1 && ((Boolean)brj2.ewp()).booleanValue()) {
            dvo dvo3 = (dvo)this.mku.get((Object)SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE);
            if (dvo3 == null) {
                nhv.aav(5, "SFEnvironment", "setEnvironmentProperty() Did not find atmosphere. Not Good.");
                assert (false);
                return;
            }
            float f = this.abb(1, dvo3.jtv());
            float f3 = this.abb(2, dvo3.jtw());
            if ((double)f < 0.5 || (double)f3 < 0.4) {
                return;
            }
        }
        dvk2.aaa(brj2.ewq(), brj2.eww());
        dvk2.jto();
    }

    private Object aaa(SFEnvironmentObjectTypes sFEnvironmentObjectTypes, int n) {
        dvk dvk2 = (dvk)this.mku.get((Object)sFEnvironmentObjectTypes);
        if (dvk2 == null) {
            return null;
        }
        Object object = dvk2.aqk(n & 0xFF);
        if (object == null) {
            return null;
        }
        return object;
    }

    public List axp(int n) {
        if (this.mkr.isEmpty()) {
            if (!this.mkt) {
                return ner.rzj();
            }
            this.mkr = (TreeSet)this.mkq.clone();
            this.mkt = false;
        }
        Iterator iterator = this.mkr.iterator();
        brs brs2 = null;
        Map map2 = ner.rzk();
        while (iterator.hasNext() && n >= (brs2 = (brs)iterator.next()).ewr()) {
            map2.put(brs2.ewu(), brs2);
            iterator.remove();
        }
        ArrayList arrayList = ner.rzj();
        for (brs brs3 : map2.values()) {
            arrayList.add(brs3);
        }
        return arrayList;
    }

    private List axq(int n) {
        List<brs> list = ner.rzj();
        Map map2 = ner.rzk();
        for (brs brs2 : this.mkq) {
            map2.put(brs2.ewu(), brs2);
        }
        this.mkr = (TreeSet)this.mkq.clone();
        list = this.axp(n);
        for (brs brs2 : list) {
            map2.put(brs2.ewu(), brs2);
        }
        list.clear();
        for (brs brs2 : map2.values()) {
            list.add(brs2);
        }
        return list;
    }

    @Override
    public void cleanUp() {
        this.evy();
        super.cleanUp();
    }

    public void evy() {
        this.mkr.clear();
        this.mkv.clear();
    }

    @Override
    public void addRelation(dyr dyr2) {
        if (dyr2.ccb().equals(this.GUID) && !dyr2.ccc().equals(this.GUID)) {
            SFObject sFObject = this.MessageDelegator.aad(dyr2.ccc());
            if (sFObject != null && sFObject instanceof dvk) {
                this.aaa((dvk)sFObject);
            } else {
                nhv.aav(4, this.getClass().getSimpleName(), "addRelation() : Object-Type not SFEnvironmentObjectInterface! Object= " + String.valueOf(sFObject));
            }
        } else {
            String string = "Cannot add Relation for Object [" + String.valueOf(this.GUID) + "]. StartPoint doesnt have matching GUID, or Endpoint has matching GUID. The Relation is: " + String.valueOf(dyr2) + ".";
            nhv.aav(5, "spenefett.gamelogic.framework.object.logicobject.SFLogicObject", "addRelation() : " + string);
            assert (false) : string;
        }
    }

    private void aaa(dvk dvk2) {
        if (dvk2 == null) {
            nhv.aav(4, this.getClass().getSimpleName(), "addEnvironmentObject() : ++++ EnvObject is null! +++");
            return;
        }
        this.mku.put(dvk2.jtn(), dvk2);
    }

    public void aaa(brs brs2) {
        this.mkq.add(brs2);
    }

    public int evz() {
        return this.mkq.size();
    }

    public void ewa() {
        this.mkr.clear();
    }

    public void ewb() {
        this.mkv.clear();
    }

    public int ewc() {
        return this.mkx;
    }

    public void axr(int n) {
        this.mkx = n;
    }

    public boolean ewd() {
        return this.mkw;
    }

    public void ajf(boolean bl) {
        this.mkw = bl;
    }

    public List ewe() {
        return this.mkv;
    }

    public Map ewf() {
        Map map2 = ner.rzk();
        for (brj brj2 : this.mkv) {
            map2.put(brj2.ewu(), brj2);
        }
        return map2;
    }

    public void ajg(boolean bl) {
        this.mkt = bl;
    }

    public boolean ewg() {
        return this.mla;
    }

    public void ajh(boolean bl) {
        this.mla = bl;
    }

    public SFEnvironment$AllowedEffects ewh() {
        return this.mka;
    }

    public void aaa(SFEnvironment$AllowedEffects sFEnvironment$AllowedEffects) {
        this.mka = sFEnvironment$AllowedEffects;
    }

    public void axs(int n) {
        SFEnvironment$AllowedEffects[] sFEnvironment$AllowedEffectsArray = SFEnvironment$AllowedEffects.values();
        this.mka = n < 0 || n >= sFEnvironment$AllowedEffectsArray.length ? SFEnvironment$AllowedEffects.NONE : sFEnvironment$AllowedEffectsArray[n];
    }

    public void aac(int[] nArray, float[] fArray) {
        if (nArray == null || fArray == null || nArray.length == 0 || nArray.length != fArray.length) {
            this.cbzy = null;
            this.cbzz = null;
            return;
        }
        SFEnvironment$AllowedEffects[] sFEnvironment$AllowedEffectsArray = SFEnvironment$AllowedEffects.values();
        SFEnvironment$AllowedEffects[] sFEnvironment$AllowedEffectsArray2 = new SFEnvironment$AllowedEffects[nArray.length];
        float[] fArray2 = new float[nArray.length];
        float f = 0.0f;
        for (int i = 0; i < nArray.length; ++i) {
            int n = nArray[i];
            sFEnvironment$AllowedEffectsArray2[i] = n >= 0 && n < sFEnvironment$AllowedEffectsArray.length ? sFEnvironment$AllowedEffectsArray[n] : SFEnvironment$AllowedEffects.NONE;
            float f2 = fArray[i];
            if (f2 < 0.0f) {
                f2 = 0.0f;
            }
            fArray2[i] = f += f2;
        }
        if (f <= 0.0f) {
            this.cbzy = null;
            this.cbzz = null;
            return;
        }
        this.cbzy = sFEnvironment$AllowedEffectsArray2;
        this.cbzz = fArray2;
        SFEnvironment$AllowedEffects sFEnvironment$AllowedEffects = sFEnvironment$AllowedEffectsArray2[0];
        float f3 = fArray2[0];
        for (int i = 1; i < sFEnvironment$AllowedEffectsArray2.length; ++i) {
            float f4 = fArray2[i] - fArray2[i - 1];
            if (!(f4 > f3)) continue;
            f3 = f4;
            sFEnvironment$AllowedEffects = sFEnvironment$AllowedEffectsArray2[i];
        }
        this.mka = sFEnvironment$AllowedEffects;
    }

    public SFEnvironment$AllowedEffects aaa(Random random) {
        if (this.cbzy == null || this.cbzz == null) {
            return this.mka;
        }
        float f = this.cbzz[this.cbzz.length - 1];
        if (f < 100.0f) {
            f = 100.0f;
        }
        float f2 = random.nextFloat() * f;
        for (int i = 0; i < this.cbzy.length; ++i) {
            if (!(f2 < this.cbzz[i])) continue;
            return this.cbzy[i];
        }
        return SFEnvironment$AllowedEffects.NONE;
    }

    public brs[] ewi() {
        return this.mks;
    }

    public void aaa(brs[] brsArray) {
        this.mks = brsArray;
    }

    public brh uiw() {
        return this.ccaa;
    }

    public void aaa(brh brh2) {
        this.ccaa = brh2;
    }

    public TreeSet ewj() {
        return this.mkq;
    }
}

