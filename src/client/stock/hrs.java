// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class hrs {
    public static final hhq aobb = hhq.akxy;
    private final ndk aobc = new hrt(this);
    private final ndk cgyw = new qpp(this);
    private final SFGuiDarkfall aobd;
    boolean amkw;
    private final HashMap aobe = new HashMap();
    private final HashMap cgyx = new HashMap();
    private final Map aobf = Collections.emptyMap();
    private final Collection aobg = Collections.unmodifiableCollection(this.aobe.values());
    private static final int cgyy = 0;

    public hrs(SFGuiDarkfall sFGuiDarkfall) {
        this.aobd = sFGuiDarkfall;
        this.amkw = true;
        this.bal(true);
        this.mhq();
    }

    public final void mhp() {
        assert (this.amkw);
        this.aau(this.aobf);
        this.bal(false);
        this.amkw = false;
    }

    void mhq() {
        this.aau(this.aobd.mfz().aogl.omv());
    }

    private jxf aaa(SFGUID sFGUID, nlg nlg2) {
        int n;
        List list = this.aobd.mga();
        boolean[] blArray = new boolean[list.size()];
        int[] nArray = new int[list.size()];
        for (n = 0; n < list.size(); ++n) {
            jxf jxf2 = (jxf)list.get(n);
            nArray[n] = jxf2.yoj();
            if (jxf2.osg() == null) {
                blArray[n] = true;
                continue;
            }
            if (this.aobe.containsKey(jxf2.osg().aooe)) {
                assert (this.aobe.get(jxf2.osg().aooe) == jxf2);
                continue;
            }
            if (jxf2.osg().moa().equals(sFGUID)) {
                return jxf2;
            }
            if (!jxf2.osg().aooe.aal(nlg2)) continue;
            return jxf2;
        }
        n = hrs.aaa(blArray, nArray);
        return n < 0 ? null : (jxf)list.get(n);
    }

    private static int aaa(boolean[] blArray, int[] nArray) {
        int n;
        int n2 = -1;
        for (n = 0; n < blArray.length; ++n) {
            if (!blArray[n] || nArray[n] <= 0 || n2 >= 0 && nArray[n] <= nArray[n2]) continue;
            n2 = n;
        }
        if (n2 >= 0) {
            return n2;
        }
        for (n = 0; n < blArray.length; ++n) {
            if (!blArray[n]) continue;
            return n;
        }
        return -1;
    }

    private int xuo() {
        int n = 0;
        for (jxf jxf2 : this.aobd.mga()) {
            n = Math.max(n, jxf2.yoj());
        }
        return n;
    }

    private jxf aap(nlg nlg2) {
        for (jxf jxf2 : this.aobd.mga()) {
            if (jxf2.osg() != null || !jxf2.aaq(nlg2)) continue;
            return jxf2;
        }
        return null;
    }

    private void aaa(hue hue2, jxf jxf2) {
        jxf2.aac(hue2);
        this.aobe.put(hue2.aooe, jxf2);
        jxf2.abg(this.aac(jxf.aag(this.aobd)));
        SFSize sFSize = this.aaa(jxf2);
        jxf jxf3 = jxf2;
        hwu.aab(new rty(this, jxf3));
        this.aaa(jxf2, sFSize);
    }

    private void aau(Map map2) {
        Object object;
        this.vfj();
        assert (map2.size() <= 15);
        int n = this.xuo() + 1;
        Iterator iterator = this.aobe.keySet().iterator();
        while (iterator.hasNext()) {
            nlg nlg2 = (nlg)iterator.next();
            if (map2.containsKey(nlg2)) continue;
            object = (jxf)this.aobe.get(nlg2);
            ((hpd)object).mfp();
            ((jxf)object).aac((hue)null);
            ((jxf)object).fqv(n);
            iterator.remove();
        }
        for (nlg nlg2 : map2.keySet()) {
            if (this.aobe.containsKey(nlg2) || (object = this.aap(nlg2)) == null) continue;
            this.aaa((hue)map2.get(nlg2), (jxf)object);
        }
        for (nlg nlg2 : map2.keySet()) {
            if (this.aobe.containsKey(nlg2)) continue;
            object = (hue)map2.get(nlg2);
            assert (((hue)object).aooe.aal(nlg2));
            this.aaa((hue)object, this.aaa(((hue)object).moa(), ((hue)object).aooe));
        }
    }

    private void vfj() {
        Object object;
        jpo jpo2 = this.aobd.mfz().aogl;
        List list = jpo2.vgy();
        for (int i = 0; i < list.size(); ++i) {
            object = (qqi)list.get(i);
            if (((qqi)object).chcp == null) continue;
            qrw qrw2 = (qrw)this.cgyx.get(((qqi)object).chcp);
            if (qrw2 == null) {
                qrw2 = this.vfl();
                if (qrw2 == null) continue;
                this.cgyx.put(((qqi)object).chcp, qrw2);
                qrw2.aab(((qqi)object).chcp, ((qqi)object).chcq, ((qqi)object).chcr, ((qqi)object).chct, jpo2.ekc(((qqi)object).chct));
                qrw2.abg(this.aac(qrw.aag(this.aobd)));
                qrw2.mfo();
                continue;
            }
            qrw2.aab(((qqi)object).chcp, ((qqi)object).chcq, ((qqi)object).chcr, ((qqi)object).chct, jpo2.ekc(((qqi)object).chct));
        }
        Iterator iterator = this.cgyx.keySet().iterator();
        while (iterator.hasNext()) {
            object = (SFGUID)iterator.next();
            boolean bl = false;
            for (int i = 0; i < list.size(); ++i) {
                if (!((SFGUID)object).equals(((qqi)list.get((int)i)).chcp)) continue;
                bl = true;
                break;
            }
            if (bl) continue;
            qrw qrw3 = (qrw)this.cgyx.get(object);
            qrw3.mfp();
            qrw3.vhs();
            iterator.remove();
        }
    }

    void vfk() {
        jpo jpo2 = this.aobd.mfz().aogl;
        for (qqi qqi2 : jpo2.vgy()) {
            qrw qrw2;
            if (qqi2.chcp == null || (qrw2 = (qrw)this.cgyx.get(qqi2.chcp)) == null) continue;
            qrw2.aab(qqi2.chcp, qqi2.chcq, qqi2.chcr, qqi2.chct, jpo2.ekc(qqi2.chct));
        }
    }

    private qrw vfl() {
        for (qrw qrw2 : this.aobd.vfg()) {
            if (qrw2.azj() != null) continue;
            return qrw2;
        }
        return null;
    }

    public void aaa(hus hus2, boolean bl) {
        assert (hus2 != null);
        ArrayList<hus> arrayList = new ArrayList<hus>();
        for (jxf jxf2 : this.aobd.mga()) {
            hus hus3;
            if (jxf2.osg() == null || (hus3 = jxf2.mfl()) == null || hus3 == hus2) continue;
            arrayList.add(hus3);
        }
        this.aaa(hus2, bl, arrayList);
    }

    public void aab(hus hus2, boolean bl) {
        assert (hus2 != null);
        ArrayList<hus> arrayList = new ArrayList<hus>();
        for (qrw qrw2 : this.aobd.vfg()) {
            hus hus3;
            if (qrw2.azj() == null || (hus3 = qrw2.mfl()) == null || hus3 == hus2) continue;
            arrayList.add(hus3);
        }
        this.aaa(hus2, bl, arrayList);
    }

    private void aaa(hus hus2, boolean bl, List list) {
        assert (hus2 != null);
        SFRectangle sFRectangle = hus2.ovv();
        SFSize sFSize = sFRectangle.getSize();
        SFSize sFSize2 = this.aobd.axln.ovl();
        SFPoint sFPoint = sFRectangle.getLocation();
        int n = bl ? sFSize.W + 0 : 0;
        int n2 = bl ? 0 : sFSize.H + 0;
        int n3 = bl ? 0 : sFSize.W + 0;
        int n4 = bl ? sFSize.H + 0 : 0;
        int n5 = 0;
        int n6 = 0;
        for (hus hus3 : list) {
            boolean bl2;
            int n7 = n5 == 0 ? n6 + 1 : n6;
            int n8 = sFPoint.X + n * n7 + n3 * n5;
            int n9 = sFPoint.Y + n2 * n7 + n4 * n5;
            boolean bl3 = bl ? n8 + sFSize.W > sFSize2.W : (bl2 = n9 + sFSize.H > sFSize2.H);
            if (bl2 && n6 > 0) {
                n7 = n6 = 0;
                n8 = sFPoint.X + n * n7 + n3 * ++n5;
                n9 = sFPoint.Y + n2 * n7 + n4 * n5;
            }
            hus3.ahl(n8, n9);
            this.aobd.anux.aaa(hus3, 3000.0f);
            ++n6;
        }
    }

    private void aaa(jxf jxf2, SFSize sFSize) {
        hus hus2 = jxf2.mfl();
        if (hus2 == null) {
            return;
        }
        if (sFSize == null) {
            return;
        }
        SFSize sFSize2 = hus2.ovl();
        if (sFSize2.W != sFSize.W || sFSize2.H != sFSize.H) {
            hus2.aak(sFSize);
        }
        SFRectangle sFRectangle = hus2.ovv();
        for (jxf jxf3 : this.aobg) {
            if (jxf3 == jxf2 || jxf3.mfl() == null || !hrs.aab(sFRectangle, jxf3.mfl().ovv())) continue;
            hus2.abk(this.aaa(hus2.ovl(), jxf2));
            return;
        }
    }

    private static boolean aab(SFRectangle sFRectangle, SFRectangle sFRectangle2) {
        SFRectangle sFRectangle3 = sFRectangle.newIntersection(sFRectangle2);
        if (sFRectangle3.isEmpty()) {
            return false;
        }
        int n = Math.min(sFRectangle.W, sFRectangle.H) / 4;
        return sFRectangle3.W > n && sFRectangle3.H > n;
    }

    private SFSize aaa(jxf jxf2) {
        for (jxf jxf3 : this.aobg) {
            if (jxf3 == jxf2 || jxf3.mfl() == null) continue;
            return jxf3.mfl().ovl();
        }
        return null;
    }

    private SFPoint aac(SFSize sFSize) {
        return this.aaa(sFSize, null);
    }

    private SFPoint aaa(SFSize sFSize, jxf jxf2) {
        boolean bl;
        if (this.aobg.isEmpty() || this.aobg.size() == 1) {
            return this.aobd.annr.anjx;
        }
        SFPoint sFPoint = new SFPoint(-1000, -1000);
        SFPoint sFPoint2 = new SFPoint(10000, 10000);
        for (jxf jxf3 : this.aobg) {
            hus hus2;
            if (jxf3 == jxf2 || (hus2 = jxf3.mfl()) == null) continue;
            SFRectangle sFRectangle = hus2.ovv();
            if (sFRectangle.Y < sFPoint2.Y) {
                sFPoint2 = sFRectangle.getLocation();
            }
            if (sFRectangle.Y + sFRectangle.H <= sFPoint.Y) continue;
            sFPoint = new SFPoint(sFRectangle.X, sFRectangle.Y + sFRectangle.H);
        }
        SFSize sFSize2 = this.aobd.axln.ovl();
        boolean bl2 = sFPoint.X + sFSize.W > sFSize2.W;
        boolean bl3 = bl = sFPoint.Y + sFSize.H > sFSize2.H;
        if (bl) {
            bl2 = sFPoint2.X + sFSize.W > sFSize2.W;
            boolean bl4 = bl = sFPoint2.Y - sFSize.H < 0;
            if (bl) {
                return this.aobd.annr.anjx;
            }
            if (bl2) {
                return new SFPoint(sFSize2.W - sFSize.W, sFPoint2.Y);
            }
            return new SFPoint(sFPoint2.X, sFPoint2.Y - sFSize.H);
        }
        if (bl2) {
            return new SFPoint(sFSize2.W - sFSize.W, sFPoint.Y);
        }
        return sFPoint;
    }

    private void bal(boolean bl) {
        this.aobd.mfz().aogl.omt().aaa(bl, this.aobc);
        this.aobd.mfz().aogl.vgp().aaa(bl, this.cgyw);
    }
}

