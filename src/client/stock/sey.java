// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class sey
extends kay {
    private static final int cvch = 6;
    private static final int cvci = 2;
    private static final int cvcj = 2;
    private static final int cvck = 3;
    private static final int cvcl = 12;
    private static final int cvcm = 4;
    private static final int cvcn = 40;
    private static final int cvco = 8;
    private static final float cvcp = 0.7f;
    private static final float cvcq = 0.6f;
    private static final int cvcr = 100;
    private static final int cvcs = 80;
    private static final int cvct = 70;
    private static final int cvcu = 60;
    private static final int cvcv = 50;
    private static final int cvcw = 40;
    private static final Map cvcx = new HashMap();
    private final irm cvcy;
    private final boolean cvcz;
    private final kay cvda;
    private final kay cvdb;
    boolean Initialized;
    private boolean cdpl = true;
    private boolean cvdc;
    private int cvdd;
    private int cvde;
    private int cvdf;
    private int cvdg;
    private float cvdh;
    private int jen;
    private long cvdi;
    private final List cvdj = new ArrayList();
    private final Map cvdk = new HashMap();
    private final Map cvdl = new HashMap();
    private final List cvdm = new ArrayList();
    private String cvdn = "";
    private final Map cvdo = new HashMap();
    private int alnd = -1;
    private final ndk cvdp = new sez(this);
    private final Map cvdq = new HashMap();
    private static final float cvdr = 0.4f;
    private static final float cvds = 0.85f;
    private static final List cvdt;
    private static final nkh cvdu;
    private static final nkh cvdv;

    public sey(SFGuiDarkfall sFGuiDarkfall, irm irm2, boolean bl) {
        super(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(1, 1));
        this.cvcy = irm2;
        this.cvcz = bl;
        this.cvda = new kay(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(1, 1));
        this.cvdb = new kay(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(1, 1));
        this.aal(this.cvda);
        this.aal(this.cvdb);
    }

    void ykj() {
        for (Map.Entry entry : this.cvdk.entrySet()) {
            isg isg2 = (isg)this.cvdq.get(entry.getKey());
            ((sff)entry.getValue()).adl(isg2 == null ? null : isg2.ygl());
        }
    }

    public final void ykk() {
        this.cdpl = true;
    }

    @Override
    public boolean agi(int n, int n2) {
        return false;
    }

    @Override
    public void cnd() {
        super.cnd();
        this.Initialized = true;
        this.axfv.axkj.rym().aaa(true, this.cvdp);
    }

    @Override
    public void cne() {
        this.axfv.axkj.rym().aaa(false, this.cvdp);
        this.Initialized = false;
        this.cvdn = "";
        this.cvdm.clear();
        super.cne();
    }

    void ykl() {
        if (++this.jen % 6 != 0) {
            return;
        }
        kay kay2 = this.cvcy.ovj();
        if (kay2 == null) {
            return;
        }
        SFPoint sFPoint = this.cvcy.ovm();
        this.cvdd = -sFPoint.X;
        this.cvde = -sFPoint.Y;
        int n = kay2.ovt();
        int n2 = kay2.ovu();
        sfd sfd2 = new sfd(this.cvdd, this.cvde, n, n2);
        boolean bl = this.cdpl || !this.cvdc || n != this.cvdf || n2 != this.cvdg || this.cvcy.njb() != this.cvdh;
        long l = this.aab(sfd2);
        if (!bl) {
            boolean bl2 = bl = l != this.cvdi || this.aaa(new sfd(this.cvdd + 8, this.cvde + 8, n - 16, n2 - 16));
        }
        if (!bl) {
            return;
        }
        this.cdpl = false;
        this.cvdc = true;
        this.cvdf = n;
        this.cvdg = n2;
        this.cvdh = this.cvcy.njb();
        this.cvdi = l;
        this.aaa(kay2, sfd2, new sfd(this.cvdd + 8, this.cvde + 8, n - 16, n2 - 16));
    }

    private boolean aaa(sfd sfd2) {
        for (sfd sfd3 : this.cvdj) {
            if (sfd3.aac(sfd2)) continue;
            return true;
        }
        return false;
    }

    private long aab(sfd sfd2) {
        long l = 0L;
        long l2 = 0L;
        for (isg isg2 : this.cvcy.ygb()) {
            if (!isg2.ouu() || isg2.ovr()) continue;
            SFRectangle sFRectangle = isg2.ygm();
            if (!new sfd(sFRectangle.X, sFRectangle.Y, Math.max(1, sFRectangle.W), Math.max(1, sFRectangle.H)).aaa(sfd2, 0)) continue;
            l += (long)System.identityHashCode(isg2) * 31L + (long)(isg2.ygh() ? 7 : 0);
            ++l2;
        }
        return l * 1009L + l2;
    }

    private static sfd aaa(SFRectangle sFRectangle, int n) {
        float f = sey.fps(n) ? 0.4f : 0.85f;
        int n2 = Math.max(4, Math.round((float)sFRectangle.W * f));
        int n3 = Math.max(4, Math.round((float)sFRectangle.H * f));
        return new sfd(sFRectangle.X + (sFRectangle.W - n2) / 2, sFRectangle.Y + (sFRectangle.H - n3) / 2, n2, n3);
    }

    private static boolean fps(int n) {
        return sey.fpt(n) || n == SFResourceConstants.uor || n == SFResourceConstants.cebq;
    }

    private List aak(kay kay2) {
        ArrayList<sfd> arrayList = new ArrayList<sfd>();
        if (kay2 instanceof ire) {
            for (SFRectangle sFRectangle : ((ire)kay2).yer()) {
                arrayList.add(new sfd(sFRectangle.X + this.cvdd, sFRectangle.Y + this.cvde, sFRectangle.W, sFRectangle.H));
            }
        }
        return arrayList;
    }

    private void aaa(kay kay2, sfd sfd2, sfd sfd3) {
        Object object2;
        Object object322;
        this.ahl(0, 0);
        this.aak(this.cvcy.ovl());
        this.cvda.aak(this.cvcy.ovl());
        this.cvdb.aak(this.cvcy.ovl());
        this.ovx();
        List list = this.aak(kay2);
        float f = this.cvcy.njb();
        int n = !this.cvcz ? 0 : (f < 0.59900004f ? 50 : (f < 0.699f ? 60 : 0));
        ArrayList<sfd> arrayList = new ArrayList<sfd>();
        ArrayList<sfe> arrayList2 = new ArrayList<sfe>();
        for (Object object322 : this.cvcy.ygb()) {
            int n2;
            boolean bl;
            int n3;
            SFRectangle object4;
            if (!((SFComponent)object322).ouu() || ((SFComponent)object322).ovr() || !((sfd)(object2 = sey.aaa(object4 = ((isg)object322).ygm(), n3 = ((isg)object322).ygk().aonn.Type))).aaa(sfd2, 0)) continue;
            arrayList.add((sfd)object2);
            if (!((isg)object322).ygh() || (bl = ((isg)object322).ygk().aonn.aab(hry.aodf)) && this.aaa((isg)object322) || (n2 = sey.fpu(n3)) <= n && !bl) continue;
            sfe sfe2 = new sfe((isg)object322, (sfd)object2, n2, sey.fpt(n3), sey.fps(n3));
            sfe2.cveg = bl;
            arrayList2.add(sfe2);
        }
        Collections.sort(arrayList2, new sfa(this));
        ArrayList arrayList3 = new ArrayList();
        for (sfe sfe3 : arrayList2) {
            if (!sfe3.cveg) continue;
            sfe3.erd = this.aga(sfe3.cvec, sfe3.cved);
            sfe3.cvee = sey.aaa(sfe3, 0);
            sfe3.cvef = false;
            arrayList3.add(sfe3.cvee);
        }
        object322 = new ArrayList<sfe>();
        for (sfe sfe4 : arrayList2) {
            if (sfe4.cveg) continue;
            object2 = (sfg)this.cvdl.get(sfe4.cvdy.ygk());
            if (object2 != null && (((sfg)object2).cvep.equals(sfe4.cvec) || ((sfg)object2).cvep.equals(sey.cqn(sfe4.cvec)))) {
                SFSize sFSize = this.aga(((sfg)object2).cvep, sfe4.cved);
                sfd sfd4 = ((sfg)object2).cven;
                if (sfd4.W == sFSize.W && sfd4.H == sFSize.H && sfd4.aac(sfd3) && sey.aaa(sfd4, sfe4.cvdz, (List)arrayList3, arrayList, cvdt)) {
                    sfe4.cvec = ((sfg)object2).cvep;
                    sfe4.erd = sFSize;
                    sfe4.cvee = sfd4;
                    sfe4.cvef = ((sfg)object2).cveo;
                    arrayList3.add(sfd4);
                    continue;
                }
            }
            object322.add(sfe4);
        }
        ArrayList<Object> arrayList4 = new ArrayList<Object>();
        Iterator iterator = object322.iterator();
        while (iterator.hasNext()) {
            String string;
            object2 = (sfe)iterator.next();
            ((sfe)object2).erd = this.aga(((sfe)object2).cvec, ((sfe)object2).cved);
            if (sey.aaa((sfe)object2, sfd3, (List)arrayList3, arrayList, list)) continue;
            String string2 = string = ((sfe)object2).atto < 80 ? sey.cqn(((sfe)object2).cvec) : null;
            if (string != null) {
                String string3 = ((sfe)object2).cvec;
                ((sfe)object2).cvec = string;
                ((sfe)object2).erd = this.aga(((sfe)object2).cvec, ((sfe)object2).cved);
                if (sey.aaa((sfe)object2, sfd3, (List)arrayList3, arrayList, list)) continue;
                ((sfe)object2).cvec = string3;
                ((sfe)object2).erd = this.aga(((sfe)object2).cvec, ((sfe)object2).cved);
            }
            arrayList4.add(object2);
        }
        for (Object object2 : sey.ajf(arrayList4)) {
            if (object2.size() == 1) {
                sfe sfe5 = (sfe)object2.get(0);
                if (sey.aaa(sfe5, sfd3, (List)arrayList3, cvdt, list)) continue;
                sfe5.cvee = null;
                continue;
            }
            sey.aaa((List)object2, sfd3, (List)arrayList3, arrayList, list);
        }
        this.ajg(arrayList2);
    }

    private boolean aaa(isg isg2) {
        SFGuiManagerDarkfall sFGuiManagerDarkfall = ((SFGuiDarkfall)this.axfv).mfz();
        String string = sFGuiManagerDarkfall != null && sFGuiManagerDarkfall.aofz != null ? sFGuiManagerDarkfall.aofz.obq() : null;
        String string2 = isg2.ygk().mnl() == null ? null : isg2.ygk().mnl().fjh();
        return string != null && string2 != null && string2.equalsIgnoreCase(string);
    }

    private static sfd aaa(sfe sfe2, int n) {
        sfd sfd2 = sfe2.cvdz;
        int n2 = sfe2.erd.W;
        int n3 = sfe2.erd.H;
        switch (n) {
            case 0: {
                return new sfd(sfd2.yko() - n2 / 2, sfd2.ykn() + 2, n2, n3);
            }
            case 1: {
                return new sfd(sfd2.yko() - n2 / 2, sfd2.cvdx - 2 - n3, n2, n3);
            }
            case 2: {
                return new sfd(sfd2.ykm() + 2, sfd2.ykp() - n3 / 2, n2, n3);
            }
            case 3: {
                return new sfd(sfd2.X - 2 - n2, sfd2.ykp() - n3 / 2, n2, n3);
            }
            case 4: {
                return new sfd(sfd2.ykm(), sfd2.cvdx - n3, n2, n3);
            }
            case 5: {
                return new sfd(sfd2.X - n2, sfd2.cvdx - n3, n2, n3);
            }
            case 6: {
                return new sfd(sfd2.ykm(), sfd2.ykn(), n2, n3);
            }
        }
        return new sfd(sfd2.X - n2, sfd2.ykn(), n2, n3);
    }

    private static boolean aaa(sfe sfe2, sfd sfd2, List list, List list2, List list3) {
        for (int i = 0; i < 8; ++i) {
            sfd sfd3 = sey.aaa(sfe2, i);
            if (!sfd3.aac(sfd2) || !sey.aaa(sfd3, sfe2.cvdz, list, list2, list3)) continue;
            sfe2.cvee = sfd3;
            list.add(sfd3);
            return true;
        }
        return false;
    }

    private static boolean aaa(sfd sfd2, sfd sfd3, List list, List list2, List list3) {
        for (sfd sfd4 : list) {
            if (!sfd2.aaa(sfd4, 2)) continue;
            return false;
        }
        for (sfd sfd4 : list3) {
            if (!sfd2.aaa(sfd4, 0)) continue;
            return false;
        }
        for (sfd sfd4 : list2) {
            if (sfd4 == sfd3 || !sfd2.aaa(sfd4, 0)) continue;
            return false;
        }
        return true;
    }

    private static List ajf(List list) {
        ArrayList arrayList = new ArrayList();
        for (sfe sfe2 : list) {
            List<sfe> list2 = null;
            for (List list3 : arrayList) {
                for (sfe sfe3 : list3) {
                    if (Math.abs(sfe3.cvdz.yko() - sfe2.cvdz.yko()) > 40 || Math.abs(sfe3.cvdz.ykp() - sfe2.cvdz.ykp()) > 40) continue;
                    list2 = list3;
                    break;
                }
                if (list2 == null) continue;
                break;
            }
            if (list2 == null) {
                list2 = new ArrayList<sfe>();
                arrayList.add(list2);
            }
            list2.add(sfe2);
        }
        return arrayList;
    }

    private static void aaa(List list, sfd sfd2, List list2, List list3, List list4) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList, new sfb());
        while (arrayList.size() > 4) {
            arrayList.remove(arrayList.size() - 1);
        }
        while (!arrayList.isEmpty()) {
            if (sey.aab(arrayList, sfd2, list2, list3, list4)) {
                return;
            }
            arrayList.remove(arrayList.size() - 1);
        }
    }

    private static boolean aab(List list, sfd sfd2, List list2, List list3, List list4) {
        if (list.size() == 1) {
            return sey.aaa((sfe)list.get(0), sfd2, list2, cvdt, list4);
        }
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList, new sfc());
        int n = 0;
        int n2 = 0;
        int n3 = Integer.MAX_VALUE;
        int n4 = Integer.MIN_VALUE;
        int n5 = 0;
        for (sfe sfe2 : arrayList) {
            n = Math.max(n, sfe2.erd.W);
            n2 += sfe2.erd.H;
            n3 = Math.min(n3, sfe2.cvdz.X);
            n4 = Math.max(n4, sfe2.cvdz.ykm());
            n5 += sfe2.cvdz.ykp();
        }
        int n6 = n5 / arrayList.size() - (n2 += 3 * (arrayList.size() - 1)) / 2;
        boolean bl = sfd2.ykm() - n4 >= n3 - sfd2.X;
        for (int i = 12; i <= 24; i += 12) {
            for (int j = 0; j < 2; ++j) {
                boolean bl2 = j == 0 == bl;
                int n7 = bl2 ? n4 + i : n3 - i - n;
                for (int k = 0; k <= 32; k += 8) {
                    int n8;
                    int n9 = n8 = k == 0 ? 1 : -1;
                    while (n8 <= 1) {
                        sfd sfd3 = new sfd(n7, n6 + n8 * k, n, n2);
                        if (sfd3.aac(sfd2) && sey.aaa(sfd3, list2, list3, list4)) {
                            ArrayList<sfd> arrayList2 = new ArrayList<sfd>();
                            int n10 = sfd3.cvdx;
                            for (sfe sfe3 : arrayList) {
                                int n11 = bl2 ? sfd3.X : sfd3.ykm() - sfe3.erd.W;
                                arrayList2.add(new sfd(n11, n10, sfe3.erd.W, sfe3.erd.H));
                                n10 += sfe3.erd.H + 3;
                            }
                            if (!sey.aac(arrayList, arrayList2, list2)) {
                                for (int i2 = 0; i2 < arrayList.size(); ++i2) {
                                    ((sfe)arrayList.get((int)i2)).cvee = (sfd)arrayList2.get(i2);
                                    ((sfe)arrayList.get((int)i2)).cvef = true;
                                    list2.add((sfd)arrayList2.get(i2));
                                }
                                return true;
                            }
                        }
                        n8 += 2;
                    }
                }
            }
        }
        return false;
    }

    private static boolean aac(List list, List list2, List list3) {
        for (int i = 0; i < list.size(); ++i) {
            for (sfd sfd2 : sey.aaa((sfd)list2.get(i), ((sfe)list.get((int)i)).cvdz, ((sfe)list.get((int)i)).cveb)) {
                for (sfd sfd3 : list3) {
                    if (!sfd2.aaa(sfd3, 0)) continue;
                    return true;
                }
                for (int j = 0; j < list2.size(); ++j) {
                    if (j == i || !sfd2.aaa((sfd)list2.get(j), 0)) continue;
                    return true;
                }
            }
        }
        return false;
    }

    private static List aaa(sfd sfd2, sfd sfd3, boolean bl) {
        ArrayList<sfd> arrayList = new ArrayList<sfd>();
        int[] nArray = sey.aab(sfd2, sfd3, bl);
        boolean bl2 = sfd2.X >= sfd3.yko();
        int n = sfd2.ykp();
        int n2 = bl2 ? sfd2.X - 2 : sfd2.ykm() + 1;
        arrayList.add(new sfd(Math.min(n2, nArray[0]), n, Math.abs(n2 - nArray[0]) + 1, 1));
        if (nArray[1] != n) {
            arrayList.add(new sfd(nArray[0], Math.min(n, nArray[1]), 1, Math.abs(nArray[1] - n) + 1));
        }
        return arrayList;
    }

    private static int[] aab(sfd sfd2, sfd sfd3, boolean bl) {
        if (bl) {
            return new int[]{sfd3.yko(), sfd3.ykp()};
        }
        boolean bl2 = sfd2.X >= sfd3.yko();
        int n = sfd2.ykp();
        if (n >= sfd3.cvdx && n <= sfd3.ykn()) {
            return new int[]{bl2 ? sfd3.ykm() + 1 : sfd3.X - 1, n};
        }
        return new int[]{sfd3.yko(), n < sfd3.cvdx ? sfd3.cvdx - 1 : sfd3.ykn() + 1};
    }

    private static boolean aaa(sfd sfd2, List list, List list2, List list3) {
        for (sfd sfd3 : list) {
            if (!sfd2.aaa(sfd3, 2)) continue;
            return false;
        }
        for (sfd sfd3 : list3) {
            if (!sfd2.aaa(sfd3, 0)) continue;
            return false;
        }
        for (sfd sfd3 : list2) {
            if (!sfd2.aaa(sfd3, 0)) continue;
            return false;
        }
        return true;
    }

    private void ajg(List list) {
        boolean bl;
        Object object3;
        HashMap<huc, sfg> hashMap2;
        StringBuilder stringBuilder = new StringBuilder();
        for (HashMap<huc, sfg> hashMap2 : list) {
            if (((sfe)((Object)hashMap2)).cvee == null || !((sfe)((Object)hashMap2)).cvef) continue;
            for (Object object2 : sey.aaa(((sfe)((Object)hashMap2)).cvee, ((sfe)((Object)hashMap2)).cvdz, ((sfe)((Object)hashMap2)).cveb)) {
                stringBuilder.append(((sfd)object2).X).append(',').append(((sfd)object2).cvdx).append(',').append(((sfd)object2).W).append(',').append(((sfd)object2).H).append(';');
            }
            object3 = sey.aab(((sfe)((Object)hashMap2)).cvee, ((sfe)((Object)hashMap2)).cvdz, ((sfe)((Object)hashMap2)).cveb);
            stringBuilder.append((int)object3[0]).append(',').append((int)object3[1]).append('|');
        }
        boolean bl2 = bl = !stringBuilder.toString().equals(this.cvdn);
        if (bl) {
            for (Object object3 : this.cvdm) {
                ((SFComponent)object3).ous();
            }
            this.cvdm.clear();
            this.cvdn = stringBuilder.toString();
        }
        hashMap2 = new HashMap<huc, sfg>();
        this.cvdj.clear();
        for (Object object2 : list) {
            if (((sfe)object2).cvee == null) continue;
            huc huc2 = ((sfe)object2).cvdy.ygk();
            hashMap2.put(huc2, new sfg(((sfe)object2).cvee, ((sfe)object2).cvef, ((sfe)object2).cvec));
            this.cvdq.put(huc2, ((sfe)object2).cvdy);
            this.cvdj.add(((sfe)object2).cvee);
            sff sff2 = (sff)this.cvdk.get(huc2);
            if (sff2 == null) {
                sff2 = new sff((SFGuiDarkfall)this.axfv);
                this.cvdb.aal(sff2);
                this.cvdk.put(huc2, sff2);
            }
            sff2.aaa(((sfe)object2).cvec, ((sfe)object2).cved, ((sfe)object2).cvea, ((sfe)object2).cvee.X, ((sfe)object2).cvee.cvdx, ((sfe)object2).erd);
            if (!((sfe)object2).cvef || !bl) continue;
            this.aaa((sfe)object2);
        }
        object3 = this.cvdk.entrySet().iterator();
        while (object3.hasNext()) {
            Object object2;
            object2 = (Map.Entry)object3.next();
            if (hashMap2.containsKey(object2.getKey())) continue;
            ((sff)object2.getValue()).ous();
            object3.remove();
        }
        this.cvdl.clear();
        this.cvdl.putAll(hashMap2);
        this.cvdq.keySet().retainAll(hashMap2.keySet());
    }

    private void aaa(sfe sfe2) {
        for (sfd sfd2 : sey.aaa(sfe2.cvee, sfe2.cvdz, sfe2.cveb)) {
            this.abq(sfd2.X, sfd2.cvdx, sfd2.W, sfd2.H);
        }
        Object object = sey.aab(sfe2.cvee, sfe2.cvdz, sfe2.cveb);
        this.aru((int)object[0], (int)object[1]);
    }

    private void abq(int n, int n2, int n3, int n4) {
        this.aab(cvdu, n - 1, n2 - 1, n3 + 2, n4 + 2, sjj.cwcv);
        this.aab(cvdu, n, n2, n3, n4, sjj.cwcu);
    }

    private void aru(int n, int n2) {
        this.aab(cvdv, n - 3, n2 - 3, 7, 7, sjj.cwcv);
        this.aab(cvdv, n - 2, n2 - 2, 5, 5, sjj.cwcu);
    }

    private void aab(nkh nkh2, int n, int n2, int n3, int n4, SFColorRGBA sFColorRGBA) {
        kvo kvo2 = new kvo(this.axfv, null, new SFPoint(n, n2), new SFSize(n3, n4), nkh2);
        kvo2.abi((float)n3 / (float)nkh2.btxx.W, (float)n4 / (float)nkh2.btxx.H);
        kvo2.abw(sFColorRGBA);
        this.cvda.aal(kvo2);
        this.cvdm.add(kvo2);
    }

    static int aav(SFGuiDarkfall sFGuiDarkfall) {
        return sFGuiDarkfall.aaa((kbp)sFGuiDarkfall.awtk.awie, (String)"Gg").H;
    }

    private SFSize aga(String string, String string2) {
        int n;
        SFGuiDarkfall sFGuiDarkfall = (SFGuiDarkfall)this.axfv;
        int n2 = this.aac(sFGuiDarkfall, string);
        if (string2.length() > 0) {
            n2 = Math.max(n2, this.aac(sFGuiDarkfall, string2));
        }
        int n3 = n = string2.length() > 0 ? 2 : 1;
        if (this.alnd < 0) {
            this.alnd = sey.aav(sFGuiDarkfall);
        }
        return new SFSize(n2 + 3, this.alnd * n + 2);
    }

    private int aac(SFGuiDarkfall sFGuiDarkfall, String string) {
        Integer n = (Integer)this.cvdo.get(string);
        if (n == null) {
            if (this.cvdo.size() > 2048) {
                this.cvdo.clear();
            }
            n = sFGuiDarkfall.aaa((kbp)sFGuiDarkfall.awtk.awie, (String)string).W;
            this.cvdo.put(string, n);
        }
        return n;
    }

    private static boolean arv(int n, int n2) {
        return n2 != 0 && (n == n2 || SFGamelogicInfo.sby().adz(n, n2));
    }

    private static boolean fpt(int n) {
        return sey.arv(n, SFResourceConstants.upg);
    }

    private static int fpu(int n) {
        if (sey.arv(n, SFResourceConstants.unr) || sey.arv(n, SFResourceConstants.unp) || sey.arv(n, SFResourceConstants.unq)) {
            return 100;
        }
        if (n == SFResourceConstants.uqf || n == SFResourceConstants.uor || n == SFResourceConstants.cebq || n == SFResourceConstants.upt || sey.arv(n, SFResourceConstants.upp)) {
            return 80;
        }
        if (sey.arv(n, SFResourceConstants.uns) || n == SFResourceConstants.ups) {
            return 70;
        }
        if (n == SFResourceConstants.upz || n == SFResourceConstants.uqa || n == SFResourceConstants.uqb || n == SFResourceConstants.uqc || n == SFResourceConstants.uqd || n == SFResourceConstants.uqe) {
            return 60;
        }
        if (sey.fpt(n)) {
            return 50;
        }
        return 40;
    }

    private static String cqn(String string) {
        String string2 = (String)cvcx.get(string);
        if (string2 != null) {
            return string2;
        }
        if (string.endsWith(" Sewers") && string.length() > " Sewers".length()) {
            return "Sewers";
        }
        return null;
    }

    static {
        cvcx.put("Black Market Vendor", "BM Vendor");
        cvcx.put("Enchantment Station", "Enchant");
        cvcx.put("Laboratory", "Lab");
        cvdt = Collections.emptyList();
        cvdu = new nkh(32, 32, "gui/test_32x32_bright_white.dds", true, true);
        cvdv = new nkh(SFPoint.ZERO, new SFSize(36, 36), "gui/village/circle_center.dds", true, true);
    }
}

