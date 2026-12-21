// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class pza {
    private static final boolean ccbv = false;
    private static final float ccbw = 0.6f;
    private static final float ccby = 15.0f;
    private static final double ccca = 1.0;
    private static final float cccb = 15.0f;
    private static final float cccc = 25.0f;
    private static final float cccd = 1.2f;
    private static final float ccce = 15.0f;
    private static final float cccf = 5.0f;
    private static final float cccg = 0.1f;
    private static final float ccch = 214.0f;
    private static final float cccj = 1024.0f;
    private static final double cccl = 2.5;
    private static final float cccm = 350.0f;
    private static final int cccq = 32;
    private static final int ccbx = 20;
    private static final double ccbz = 120.0;
    private static final double ccci = 0.1;
    private static final float cccs = 3.5f;
    private static final float ccct = 0.5f;
    public static final String cccu = "special_effects/sfx_waterspout_glide.xml";
    private static final SFMeshObjectConstants$MeshTypes cccv = SFMeshObjectConstants$MeshTypes.GENERIC_MESH;
    private static final int cccw = 0;
    private Set cccx = new HashSet();
    private ekm cccy = null;
    private SFGameTime ael = null;
    private static final double cccz = 0.9;
    private List ccda = null;
    private double ccdb = -1.0;
    private final List ccdc = ner.rzj();
    private double ccdf = 0.0;

    public void aaa(Map map2, SFGameTime sFGameTime, ekm ekm2) {
        boolean bl;
        if (map2 == null) {
            return;
        }
        this.cccy = ekm2;
        this.ael = sFGameTime;
        Set set2 = this.abq(map2);
        boolean bl2 = !this.cccx.isEmpty();
        boolean bl3 = bl = !set2.isEmpty();
        if (bl2 && !bl) {
            this.ujc();
        } else if (bl) {
            this.aaz(set2);
        }
        this.cccx = set2;
    }

    public void shutdown() {
        this.ujc();
        this.cccx.clear();
        this.cccy = null;
        this.ael = null;
    }

    private Set abq(Map map2) {
        HashSet<Integer> hashSet = new HashSet<Integer>();
        if (map2 == null) {
            return hashSet;
        }
        for (Map.Entry entry : map2.entrySet()) {
            Float f = (Float)entry.getValue();
            if (f == null || !(f.floatValue() >= 0.6f)) continue;
            hashSet.add((Integer)entry.getKey());
        }
        return hashSet;
    }

    private boolean ale(SFVector3 sFVector3) {
        if (sFVector3 == null || this.ccdc.size() >= 32) {
            return false;
        }
        pzg pzg2 = this.alf(sFVector3);
        if (pzg2 == null) {
            return false;
        }
        pzc pzc2 = new pzc();
        pzc2.ccdj = pzg2;
        pzc2.Position = new SFVector3(sFVector3);
        double d = this.ael != null ? this.ael.TotalTime : 0.0;
        pzc2.ccdl = d + 1.0;
        this.ccdc.add(pzc2);
        return true;
    }

    private List ujb() {
        ArrayList<SFVector3> arrayList = new ArrayList<SFVector3>();
        List list = this.ujf();
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            pzb pzb2 = (pzb)list.get(i);
            if (pzb2 == null || !pzb2.ccdi || pzb2.ccdh == null) continue;
            arrayList.add(pzb2.ccdh);
        }
        return arrayList;
    }

    private void aaa(pzc pzc2) {
        if (pzc2 == null) {
            return;
        }
        SFObjectSpaceManager sFObjectSpaceManager = this.ujd();
        if (sFObjectSpaceManager != null && pzc2.ccdj != null && pzc2.ccdj.getGUID() != null) {
            sFObjectSpaceManager.aoi(pzc2.ccdj.getGUID());
        }
    }

    private void ujc() {
        if (this.ccdc.isEmpty()) {
            return;
        }
        SFObjectSpaceManager sFObjectSpaceManager = this.ujd();
        int n = 0;
        int n2 = this.ccdc.size();
        for (int i = 0; i < n2; ++i) {
            pzc pzc2 = (pzc)this.ccdc.get(i);
            if (pzc2 == null || pzc2.ccdj == null || sFObjectSpaceManager == null || pzc2.ccdj.getGUID() == null) continue;
            sFObjectSpaceManager.aoi(pzc2.ccdj.getGUID());
            ++n;
        }
        this.ccdc.clear();
    }

    private pzg alf(SFVector3 sFVector3) {
        ekm ekm2 = this.cccy;
        if (ekm2 == null || sFVector3 == null) {
            return null;
        }
        SFObjectSpaceManager sFObjectSpaceManager = this.ujd();
        if (sFObjectSpaceManager == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "createTornado() : object-space manager unavailable -- cannot spawn into a streamed OS");
            return null;
        }
        SFGUID sFGUID = net.boye;
        if (sFGUID == null) {
            return null;
        }
        pzg pzg2 = new pzg(true);
        pzg2.setGUID(ekm2.azx(sFGUID));
        pzg2.bhn(0);
        cqv cqv2 = new cqv();
        cqv2.aae(cccv);
        cqv2.setGUID(ekm2.azx(sFGUID));
        cqv2.setFileName(cccu);
        cqv2.setPosition(new SFVector3(sFVector3));
        cqv2.setRotation(new nir());
        pzg2.aaa(cqv2);
        cjc cjc2 = pzg2.gwc();
        if (cjc2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "createTornado() : mesh creation failed for anchor 'special_effects/sfx_waterspout_glide.xml'");
            return null;
        }
        pzg2.aae(cjc2);
        sFObjectSpaceManager.aaa(pzg2);
        pzg2.xqv();
        return pzg2;
    }

    private SFObjectSpaceManager ujd() {
        if (this.cccy == null) {
            return null;
        }
        dxg dxg2 = this.cccy.kbw();
        if (dxg2 == null) {
            return null;
        }
        return dxg2.kbs();
    }

    private static float aau(SFVector3 sFVector3, SFVector3 sFVector32) {
        float f = sFVector3.x - sFVector32.x;
        float f2 = sFVector3.z - sFVector32.z;
        return (float)Math.sqrt(f * f + f2 * f2);
    }

    private void uje() {
        if (this.ccdc.isEmpty() || this.ael == null || this.cccy == null) {
            return;
        }
        double d = this.ael.TotalTime;
        boolean bl = false;
        int n = this.ccdc.size();
        for (int i = 0; i < n; ++i) {
            pzc pzc2 = (pzc)this.ccdc.get(i);
            if (pzc2 == null || pzc2.ccdj == null || !(d >= pzc2.ccdl)) continue;
            bl = true;
            break;
        }
        if (!bl) {
            return;
        }
        List list = this.ujf();
        int n2 = this.ccdc.size();
        for (n = 0; n < n2; ++n) {
            pzc pzc3 = (pzc)this.ccdc.get(n);
            if (pzc3 == null || pzc3.ccdj == null || pzc3.Position == null || d < pzc3.ccdl) continue;
            pzc3.ccdl = d + 1.0;
            if (list.isEmpty()) continue;
            this.aaa(pzc3, list);
        }
    }

    private List ujf() {
        if (this.ccda != null && this.ael != null && this.ael.TotalTime - this.ccdb < 0.9) {
            return this.ccda;
        }
        ArrayList<pzb> arrayList = new ArrayList<pzb>();
        if (this.cccy == null || this.cccy.kbw() == null || this.cccy.kbw().kbs() == null) {
            return arrayList;
        }
        Map map2 = this.cccy.kbw().kbs().aby();
        if (map2 == null) {
            return arrayList;
        }
        for (dxg dxg2 : map2.values()) {
            Collection collection;
            if (dxg2 == null || (collection = dxg2.kbr()) == null) continue;
            for (SFObject sFObject : collection) {
                cjc cjc2;
                if (sFObject instanceof cux) {
                    cjc2 = ((cux)sFObject).gdz();
                    if (cjc2 == null || cjc2.gav() == null) continue;
                    arrayList.add(new pzb((SFPhysicalObject)sFObject, new SFVector3(cjc2.gav()), true));
                    continue;
                }
                if (!(sFObject instanceof cyg) || (cjc2 = ((cyg)sFObject).gdz()) == null || cjc2.gav() == null) continue;
                arrayList.add(new pzb((SFPhysicalObject)sFObject, new SFVector3(cjc2.gav()), false));
            }
        }
        this.ccda = arrayList;
        this.ccdb = this.ael != null ? this.ael.TotalTime : 0.0;
        return arrayList;
    }

    private void aaa(pzc pzc2, List list) {
        SFVector3 sFVector3 = pzc2.Position;
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            float f;
            pzb pzb2 = (pzb)list.get(i);
            if (pzb2 == null || pzb2.ccdh == null || pzb2.ccdg == null || (f = pza.aau(sFVector3, pzb2.ccdh)) > 15.0f) continue;
            float f2 = 1.0f - f / 15.0f;
            if (f2 < 0.0f) {
                f2 = 0.0f;
            }
            if (pzb2.ccdi) {
                this.aab((cux)pzb2.ccdg, f2);
                this.aaa((cux)pzb2.ccdg, pzc2, sFVector3, pzb2.ccdh, f2);
                continue;
            }
            this.aaa((cyg)pzb2.ccdg, f2);
        }
    }

    private void aab(cux cux2, float f) {
        if (cux2 == null || cux2.gvx() == null) {
            return;
        }
        float f2 = cux2.gvx().adf(352);
        if (f2 <= 0.0f) {
            return;
        }
        float f3 = 15.0f * f;
        if (f3 <= 0.0f) {
            return;
        }
        cux2.gvx().aac(352, f2 - f3);
    }

    private void aaa(cux cux2, pzc pzc2, SFVector3 sFVector3, SFVector3 sFVector32, float f) {
        float f2;
        float f3;
        if (cux2 == null || cux2.getGUID() == null || pzc2.ccdj == null || pzc2.ccdj.getGUID() == null) {
            return;
        }
        float f4 = sFVector32.x - sFVector3.x;
        float f5 = sFVector32.z - sFVector3.z;
        float f6 = (float)Math.sqrt(f4 * f4 + f5 * f5);
        if (f6 > 1.0E-4f) {
            f3 = f4 / f6;
            f2 = f5 / f6;
        } else {
            f3 = 1.0f;
            f2 = 0.0f;
        }
        float f7 = 1.2f;
        float f8 = 25.0f * f;
        if (pza.aax(cux2)) {
            f7 = 0.5f;
            f8 = 25.0f * f * 3.5f;
        }
        SFVector3 sFVector33 = new SFVector3(f3, f7, f2);
        sFVector33.normalize();
        gqs gqs2 = (gqs)this.cccy.aap(4622, pzc2.ccdj.getGUID(), net.bpck);
        if (gqs2 == null) {
            return;
        }
        gqs2.dho = cux2.getGUID();
        gqs2.Direction = sFVector33;
        gqs2.xtt = f8;
        this.cccy.abd(gqs2);
    }

    private static boolean aax(cux cux2) {
        if (cux2 == null || cux2.hfk() == null) {
            return false;
        }
        cnw cnw2 = cux2.hfk().goy();
        return cnw2 != null && cnw2.goc();
    }

    private void aaa(cyg cyg2, float f) {
        if (cyg2 == null || cyg2.gvx() == null) {
            return;
        }
        float f2 = cyg2.gvx().adf(352);
        if (f2 <= 0.0f) {
            return;
        }
        float f3 = cyg2.gvx().adf(354);
        float f4 = f3 > 0.0f ? 0.1f * f3 : 1.0f;
        float f5 = 5.0f + 10.0f * f;
        if (f5 <= 0.0f) {
            return;
        }
        float f6 = Math.min(f2, Math.max(f4, f2 - f5));
        if (f6 < f2) {
            cyg2.gvx().aac(352, f6);
        }
    }

    private void aaz(Set set2) {
        if (this.ael == null || set2 == null || set2.isEmpty()) {
            return;
        }
        double d = this.ael.TotalTime;
        this.akz(d);
        if (d >= this.ccdf) {
            this.ccdf = d + 2.5;
            this.aaa(set2, d);
        }
        this.uje();
    }

    private void akz(double d) {
        int n = this.ccdc.size();
        for (int i = 0; i < n; ++i) {
            SFVector3 sFVector3;
            pzc pzc2 = (pzc)this.ccdc.get(i);
            if (pzc2 == null || pzc2.ccdj == null || (sFVector3 = this.aaa(pzc2.ccck, pzc2.cckv, d)) == null) continue;
            pzc2.Position = sFVector3;
            pzc2.ccdj.abg(sFVector3.x, sFVector3.y, sFVector3.z);
        }
    }

    private void aaa(Set set2, double d) {
        int n;
        int n2;
        List list = this.ujb();
        ArrayList arrayList = new ArrayList(set2);
        Collections.sort(arrayList);
        ArrayList<Long> arrayList2 = new ArrayList<Long>();
        ArrayList<SFVector3> arrayList3 = new ArrayList<SFVector3>();
        int n3 = arrayList.size();
        for (n2 = 0; n2 < n3 && arrayList2.size() < 32; ++n2) {
            int n4 = (Integer)arrayList.get(n2);
            for (n = 0; n < 20 && arrayList2.size() < 32; ++n) {
                SFVector3 sFVector3 = this.aaa(n4, n, d);
                if (sFVector3 == null || !pza.aaa(sFVector3, list, 350.0f)) continue;
                arrayList2.add(pza.alg(n4, n));
                arrayList3.add(sFVector3);
            }
        }
        n2 = 0;
        Iterator iterator = this.ccdc.iterator();
        while (iterator.hasNext()) {
            pzc pzc2 = (pzc)iterator.next();
            if (pzc2 == null) {
                iterator.remove();
                continue;
            }
            if (arrayList2.contains(pza.alg(pzc2.ccck, pzc2.cckv))) continue;
            this.aaa(pzc2);
            iterator.remove();
            ++n2;
        }
        int n5 = 0;
        n = arrayList2.size();
        for (int i = 0; i < n; ++i) {
            long l = (Long)arrayList2.get(i);
            if (this.ada(l) || this.ccdc.size() >= 32 || !this.ale((SFVector3)arrayList3.get(i))) continue;
            pzc pzc3 = (pzc)this.ccdc.get(this.ccdc.size() - 1);
            pzc3.ccck = pza.adb(l);
            pzc3.cckv = pza.adc(l);
            ++n5;
        }
    }

    private boolean ada(long l) {
        int n = this.ccdc.size();
        for (int i = 0; i < n; ++i) {
            pzc pzc2 = (pzc)this.ccdc.get(i);
            if (pzc2 == null || pza.alg(pzc2.ccck, pzc2.cckv) != l) continue;
            return true;
        }
        return false;
    }

    private static boolean aaa(SFVector3 sFVector3, List list, float f) {
        if (sFVector3 == null || list == null) {
            return false;
        }
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            SFVector3 sFVector32 = (SFVector3)list.get(i);
            if (sFVector32 == null || !(pza.aau(sFVector3, sFVector32) <= f)) continue;
            return true;
        }
        return false;
    }

    private static long alg(int n, int n2) {
        return (long)n << 8 | (long)(n2 & 0xFF);
    }

    private static int adb(long l) {
        return (int)(l >> 8);
    }

    private static int adc(long l) {
        return (int)(l & 0xFFL);
    }

    private SFVector3 aaa(int n, int n2, double d) {
        double d2 = d / 120.0;
        long l = (long)Math.floor(d2);
        double d3 = d2 - (double)l;
        SFVector3 sFVector3 = this.aab(n, n2, l);
        SFVector3 sFVector32 = this.aab(n, n2, l + 1L);
        if (sFVector3 == null || sFVector32 == null) {
            return null;
        }
        return new SFVector3((float)((double)sFVector3.x + (double)(sFVector32.x - sFVector3.x) * d3), 214.0f, (float)((double)sFVector3.z + (double)(sFVector32.z - sFVector3.z) * d3));
    }

    private SFVector3 aab(int n, int n2, long l) {
        SFVector3 sFVector3 = this.eei(n);
        if (sFVector3 == null) {
            return null;
        }
        long l2 = pza.add(pza.add((long)n << 20 ^ (long)n2 << 8) ^ l);
        double d = 0.1 + 0.8 * pza.ade(l2);
        double d2 = 0.1 + 0.8 * pza.ade(pza.add(l2));
        return new SFVector3((float)((double)sFVector3.x + d * 1024.0), 214.0f, (float)((double)sFVector3.z - d2 * 1024.0));
    }

    private SFVector3 eei(int n) {
        int n2 = n - 100;
        if (n2 < 0) {
            return null;
        }
        int n3 = n2 % 32;
        int n4 = n2 / 32;
        if (n3 < 0 || n3 > 31 || n4 < 0 || n4 > 31) {
            return null;
        }
        return SFDarkfallConfig.aae(new ngk(n3, n4));
    }

    private static long add(long l) {
        l += -7046029254386353131L;
        l = (l ^ l >>> 30) * -4658895280553007687L;
        l = (l ^ l >>> 27) * -7723592293110705685L;
        return l ^ l >>> 31;
    }

    private static double ade(long l) {
        return (double)(l >>> 11) * (double)1.110223E-16f;
    }
}

