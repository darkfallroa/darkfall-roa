// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class sjs
extends kgd {
    private static final int cwik = 12;
    private static final int cwil = 290;
    private static final int cwim = 26;
    private static final int cwin = 24;
    private static final int cwio = 22;
    private static final int cwip = 26;
    private static final int cwiq = 22;
    private static final int cwir = 18;
    private static final int cwis = 16;
    private static final int cwit = 64;
    private static final int cwiu = 48;
    private static final int cwiv = 104;
    private static final int cwiw = 24;
    private static final int cwix = 20;
    private static final int cwiy = 34;
    private static final int cwiz = 6;
    private static final String cwja = "gui//resources//doom_01.dds";
    static Integer cwjb = null;
    static final Set cwjc = new HashSet();
    static boolean cwjd = false;
    private static int cwje = 0;
    final SFGuiDarkfall cwjf;
    private final kwy cwjg;
    private final kwy cwjh;
    private final kwy cwji;
    private final kwy cwjj;
    private final kwy cwjk;
    private final kwy cwjl;
    private final kwy cwjm;
    private final kwy cwjn;
    private final kwy cwjo;
    private final kwy cwjp;
    final nkh cwjq;
    private final SFComponentText cwjr;
    private final SFComponentText cwjs;
    private final kgb cwjt;
    final lfp cwju;
    private final lev cwjv;
    final laz cwjw;
    private final List cwjx = new ArrayList();
    private kay cujl;
    int cwjy = 0;
    Map cwjz = null;
    private boolean afns = false;
    private final ndq cwka = new sjt(this);
    private final ndq cwkb = new sjw(this);
    private final ndk cwkc = new sjx(this);
    private final ndk cwkd = new sjy(this);
    private static final int cwke = 50;
    private static final int cwkf = 170;
    private static final int cwkg = 120;
    private static final int cwkh = 200;
    private static final int cwki = 90;
    private static final int cwkj = 110;
    private static final int cwkk = 0;
    private static final int cwkl = 1;
    private static final int cwkm = 2;
    int cwkn = 0;

    public static void frd(int n) {
        cwje = n;
    }

    public sjs(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.cwjf = sFGuiDarkfall;
        kbp kbp2 = sFGuiDarkfall.awvu.bapz;
        this.cwjg = sjs.aaa(kbp2, sjj.cwcc, 0);
        this.cwjh = sjs.aaa(kbp2, sjj.cwce, 0);
        this.cwji = sjs.aaa(kbp2, sjj.cwcf, 0);
        this.cwjj = sjs.aaa(kbp2, sjj.cwby, 0);
        this.cwjk = sjs.aaa(kbp2, sjj.cwbz, 1);
        this.cwjl = sjs.aaa(kbp2, sjj.cwca, 4);
        this.cwjm = new kwz(kbp2, sjj.cwcc, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.cwjn = sjs.aaa(kbp2, sjj.cwcj, 0);
        this.cwjo = this.cwjm;
        this.cwjp = new kwz(kbp2, sjj.cwcf, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.cwjq = sFGuiDarkfall.annr.awhl;
        this.cwjr = new SFComponentText(sFGuiDarkfall, null, new SFPoint(12, 8), new SFSize(290, 26), sFGuiDarkfall.aaa(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false), nfb.cydz.fjh());
        this.aal(this.cwjr);
        this.cwjs = new SFComponentText(sFGuiDarkfall, null, new SFPoint(12, 34), new SFSize(290, 18), this.cwjh, "");
        this.aal(this.cwjs);
        int n = 56;
        this.cwjt = new kgb(sFGuiDarkfall, null, new SFPoint(12, n), new SFSize(290, 24));
        this.cwjt.aaj(nfb.cyeb);
        this.aal(this.cwjt);
        this.cwju = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(12, n + 24 + 6), new SFSize(290, 22), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, sjs.ypc());
        this.aal(this.cwju);
        int n2 = n + 24 + 6 + 22 + 8;
        this.cwjv = new lev(sFGuiDarkfall, null, new SFPoint(12, n2), new SFSize(290, Math.max(40, sFSize.H - n2 - 12)), sFGuiDarkfall.axad, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.IfNeeded);
        this.cwjv.aaa(sFGuiDarkfall.awyn);
        this.cwjw = new sjz(this, sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(265, 0), new lbb(nkh.btxu, SFColorRGBA.COLORSHIFT_NEUTRAL));
        this.cwjv.pvk().ouf().aaa(this.cwjw);
        this.aal(this.cwjv);
    }

    private static kwy aaa(kbp kbp2, SFColorRGBA sFColorRGBA, int n) {
        kbp kbp3 = n == 0 ? kbp2 : new kbp(kbp2.axka, kbp2.axkb + n, kbp2.axkc, kbp2.axkd);
        return new kxa(kbp3, sFColorRGBA, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    }

    static String ypc() {
        return (cwjd ? nfb.cyee : nfb.cyed).fjh();
    }

    private sfv ypd() {
        return this.cwjf.mfz() == null ? null : this.cwjf.mfz().crkk;
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bdb(true);
        if (cwje > 0) {
            cwjb = cwje;
            cwje = 0;
        }
        sfv sfv2 = this.ypd();
        this.pjb();
        this.vdp();
        if (sfv2 != null) {
            sfv2.ykx();
            if (cwjb != null && sfv2.fpz(cwjb) != null) {
                sfv2.fpx(cwjb);
            }
        }
    }

    @Override
    public void cne() {
        this.bdb(false);
        super.cne();
    }

    private void bdb(boolean bl) {
        sfv sfv2 = this.ypd();
        if (bl == this.afns || sfv2 == null) {
            return;
        }
        sfv2.ylb().aaa(bl, this.cwka);
        sfv2.ylc().aaa(bl, this.cwkb);
        this.cwjt.pen().aaa(bl, this.cwkc);
        this.cwju.pti().aaa(bl, this.cwkd);
        this.afns = bl;
    }

    @Override
    public void lzw() {
        super.lzw();
        int n = this.cwjv.aae(SFDimension.VERTICAL);
        this.cwjv.ahm(290, Math.max(40, this.ovu() - n - 12));
        if (this.ouu()) {
            this.vdp();
        }
    }

    @Override
    public boolean cww(int n) {
        return this.cwjv.ddz(n);
    }

    void pjb() {
        Object object;
        Object object22;
        for (Object object22 : this.cwjx) {
            ((SFComponent)object22).ous();
        }
        this.cwjx.clear();
        sfv sfv2 = this.ypd();
        if (sfv2 == null) {
            return;
        }
        object22 = sfv2.yla();
        List list = sfv2.fst();
        int n = 0;
        int n2 = 0;
        Object object3 = object22.iterator();
        while (object3.hasNext()) {
            sfy sfy2 = (sfy)object3.next();
            n += sfy2.cvil;
            n2 += sfy2.cvim;
        }
        this.cwjs.bdx(nfb.cyea.aad(new nly(String.valueOf(n)), new nly(String.valueOf(n2))).fjh());
        object3 = this.cwjt.getText() == null ? "" : this.cwjt.getText().trim().toLowerCase();
        int n3 = this.cwjw.ovt();
        int n4 = 2;
        if (sfv2.ykz() && n == 0 && cwjd && ((String)object3).isEmpty()) {
            object = new SFComponentText(this.cwjf, null, new SFPoint(6, n4), new SFSize(n3 - 12, 60), this.cwjm, nfb.cyef.fjh());
            this.acb((SFComponent)object);
            n4 += 64;
        }
        if (!((String)object3).isEmpty()) {
            n4 = this.aaa(list, (String)object3, n4, n3);
        }
        object = object22.iterator();
        while (object.hasNext()) {
            sfy sfy3 = (sfy)object.next();
            String string = sjs.crh(sfy3.cvik);
            boolean bl = !((String)object3).isEmpty() && string.toLowerCase().contains((CharSequence)object3);
            ArrayList<sfx> arrayList = new ArrayList<sfx>();
            for (sfx sfx4 : list) {
                if (!sfx4.cvid.equals(sfy3.cvik) || cwjd && sfx4.cvif <= 0 || !((String)object3).isEmpty() && !bl && !sfx4.displayName().toLowerCase().contains((CharSequence)object3)) continue;
                arrayList.add(sfx4);
            }
            if (arrayList.isEmpty()) continue;
            arrayList.sort((sfx2, sfx3) -> sfx2.displayName().compareToIgnoreCase(sfx3.displayName()));
            String string2 = sfy3.cvik;
            boolean bl2 = !((String)object3).isEmpty() || cwjc.contains(string2);
            this.acb(this.aaa(string2, (bl2 ? "-  " : "+  ") + string, sfy3.cvil + " / " + sfy3.cvim, n4, n3));
            n4 += 26;
            if (!bl2) continue;
            for (sfx sfx5 : arrayList) {
                this.acb(this.aaa(sfx5, n4, n3));
                n4 += 22;
            }
            n4 += 4;
        }
        this.cwjw.ahm(n3, n4 + 4);
    }

    private void acb(SFComponent sFComponent) {
        this.cwjw.aal(sFComponent);
        this.cwjx.add(sFComponent);
    }

    private SFComponent aaa(String string, String string2, String string3, int n, int n2) {
        ske ske2 = new ske(this, new SFPoint(0, n), new SFSize(n2, 26), false, new ska(this, string));
        ske2.aal(new SFComponentText(this.cwjf, null, new SFPoint(4, 0), new SFSize(n2 - 64 - 8, 26), this.cwjk, string2));
        ske2.aal(new SFComponentText(this.cwjf, null, new SFPoint(n2 - 64 - 4, 0), new SFSize(64, 26), this.cwjh, string3));
        return ske2;
    }

    private SFComponent aaa(sfx sfx2, int n, int n2) {
        boolean bl = cwjb != null && cwjb == sfx2.cvib;
        ske ske2 = new ske(this, new SFPoint(0, n), new SFSize(n2, 22), bl, new skb(this, sfx2));
        kvo kvo2 = this.aaa(sfx2.cvib, new SFPoint(18, 3), 16);
        if (kvo2 != null) {
            ske2.aal(kvo2);
        }
        int n3 = 40;
        ske2.aal(new SFComponentText(this.cwjf, null, new SFPoint(n3, 0), new SFSize(n2 - n3 - 64 - 4, 22), sfx2.cvig >= 3 ? this.cwjj : (sfx2.cvif > 0 ? this.cwjg : this.cwjh), sfx2.displayName()));
        ske2.aal(new SFComponentText(this.cwjf, null, new SFPoint(n2 - 64 - 4, 0), new SFSize(64, 22), this.cwjh, String.valueOf(sfx2.cvif)));
        return ske2;
    }

    private int aaa(List list, String string, int n, int n2) {
        ArrayList<Object[]> arrayList = new ArrayList<Object[]>();
        for (Object object : list) {
            for (Map.Entry entry : (cwjd && ((sfx)object).cvif <= 0 ? Collections.emptyMap() : ((sfx)object).cvij).entrySet()) {
                String string2 = sfv.fqa((Integer)entry.getKey());
                if (string2 == null || !string2.toLowerCase().contains(string)) continue;
                arrayList.add(new Object[]{object, string2, entry.getValue()});
            }
        }
        if (arrayList.isEmpty()) {
            return n;
        }
        arrayList.sort((objectArray, objectArray2) -> {
            int n = rfx.aac((int[])objectArray[2], (int[])objectArray2[2]);
            if (n == 0) {
                n = ((String)objectArray[1]).compareToIgnoreCase((String)objectArray2[1]);
            }
            return n != 0 ? n : ((sfx)objectArray[0]).displayName().compareToIgnoreCase(((sfx)objectArray2[0]).displayName());
        });
        this.acb(new SFComponentText(this.cwjf, null, new SFPoint(4, n), new SFSize(n2 - 8, 26), this.cwjk, nfb.cyec.fjh()));
        n += 26;
        HashSet hashSet = new HashSet();
        for (Object[] objectArray3 : arrayList) {
            hashSet.add(((String)objectArray3[1]).toLowerCase());
        }
        boolean bl = hashSet.size() > 1;
        for (Object[] objectArray4 : arrayList) {
            this.acb(this.aaa((sfx)objectArray4[0], bl ? (String)objectArray4[1] : null, (int[])objectArray4[2], n, n2));
            n += 22;
        }
        return n + 8;
    }

    private SFComponent aaa(sfx sfx2, String string, int[] nArray, int n, int n2) {
        ske ske2 = new ske(this, new SFPoint(0, n), new SFSize(n2, 22), false, new skc(this, sfx2));
        kvo kvo2 = this.aaa(sfx2.cvib, new SFPoint(18, 3), 16);
        if (kvo2 != null) {
            ske2.aal(kvo2);
        }
        int n3 = 40;
        ske2.aal(new SFComponentText(this.cwjf, null, new SFPoint(n3, 0), new SFSize(n2 - n3 - 50 - 4, 22), this.cwjg, (String)(string == null ? sfx2.displayName() : sfx2.displayName() + " - " + string)));
        ske2.aal(new SFComponentText(this.cwjf, null, new SFPoint(n2 - 50 - 4, 0), new SFSize(50, 22), nArray[0] < 0 ? this.cwji : this.cwjh, (String)(nArray[0] < 0 ? "?" : (nArray[0] == nArray[1] ? String.valueOf(nArray[0]) : nArray[0] + " - " + nArray[1]))));
        return ske2;
    }

    void fnf(int n) {
        cwjb = n;
        this.cwjz = null;
        this.pjb();
        this.vdp();
        sfv sfv2 = this.ypd();
        if (sfv2 != null) {
            sfv2.fpx(n);
        }
    }

    void vdp() {
        nlg[] nlgArray;
        sfx sfx2;
        if (this.cujl != null) {
            this.cujl.ous();
        }
        int n = 326;
        int n2 = Math.max(200, this.ovt() - n - 12);
        this.cujl = new kay(this.cwjf, null, new SFPoint(n, 8), new SFSize(n2, Math.max(100, this.ovu() - 16)));
        this.aal(this.cujl);
        sfv sfv2 = this.ypd();
        sfx sfx3 = sfx2 = sfv2 != null && cwjb != null ? sfv2.fpz(cwjb) : null;
        if (sfx2 == null) {
            this.cujl.aal(new SFComponentText(this.cwjf, null, new SFPoint(0, 4), new SFSize(n2, 60), this.cwjm, nfb.cyeg.fjh()));
            return;
        }
        int n3 = 0;
        kvo kvo2 = this.aaa(sfx2.cvib, new SFPoint(0, n3), 48);
        if (kvo2 != null) {
            this.cujl.aal(kvo2);
        }
        int n4 = kvo2 != null ? 60 : 0;
        this.cujl.aal(new SFComponentText(this.cwjf, null, new SFPoint(n4, n3), new SFSize(n2 - n4, 26), this.cwjl, sfx2.displayName()));
        String string = sjs.crh(sfx2.cvid) + (String)(sfx2.cvie.isEmpty() ? "" : "  /  " + sjs.crh(sfx2.cvie));
        this.cujl.aal(new SFComponentText(this.cwjf, null, new SFPoint(n4, n3 + 26), new SFSize(n2 - n4, 20), this.cwjh, string + "    " + sjs.cri(sfx2.btps).fjh()));
        this.cujl.aal(new SFComponentText(this.cwjf, null, new SFPoint(0, n3 += 58), new SFSize(n2, 20), this.cwjg, nfb.cyeh.aad(new nly(String.valueOf(sfx2.cvif))).fjh()));
        n3 += 24;
        for (int i = 0; i < 3; ++i) {
            nlgArray = new kvo((kbr)this.cwjf, null, new SFPoint(i * 38, n3), new SFSize(34, 6), this.cwjq);
            nlgArray.abi(1.0625f, 0.1875f);
            nlgArray.abw(i < sfx2.cvig ? sjj.cwby : sjj.cwbu);
            this.cujl.aal((SFComponent)nlgArray);
        }
        String string2 = sfx2.cvih < 0 ? nfb.cyew.fjh() : nfb.cyei.aad(sfv.fpy(sfx2.cvig + 1), new nly(String.valueOf(sfx2.cvih))).fjh();
        this.cujl.aal(new SFComponentText(this.cwjf, null, new SFPoint(0, n3 += 12), new SFSize(n2, 20), sfx2.cvih < 0 ? this.cwjj : this.cwjh, string2));
        n3 += 30;
        nlgArray = new nlg[]{nfb.cyep, nfb.cyeq, nfb.cyer, nfb.cyes};
        for (int i = 0; i < nlgArray.length; ++i) {
            int n5 = i;
            lfp lfp2 = new lfp((kbr)this.cwjf, null, new SFPoint(i * 108, n3), new SFSize(104, 24), SFControlButton$Mode.Click, this.cwjf.awyx, nlgArray[i].fjh());
            lfp2.pti().aaa(true, new skd(this, n5));
            this.cujl.aal(lfp2);
            if (i != this.cwjy) continue;
            kvo kvo3 = new kvo((kbr)this.cwjf, null, new SFPoint(i * 108, n3 + 24 - 3), new SFSize(104, 3), this.cwjq);
            kvo3.abi(3.25f, 0.09375f);
            kvo3.abw(sjj.cwby);
            this.cujl.aal(kvo3);
        }
        kvo kvo4 = new kvo((kbr)this.cwjf, null, new SFPoint(0, n3 += 26), new SFSize(n2, 1), this.cwjq);
        kvo4.abi((float)n2 / 32.0f, 0.03125f);
        kvo4.abw(sjj.cwbu);
        this.cujl.aal(kvo4);
        n3 += 10;
        switch (this.cwjy) {
            case 0: {
                this.aab(sfx2, n3, n2);
                break;
            }
            case 1: {
                this.aac(sfx2, n3, n2);
                break;
            }
            case 2: {
                this.aad(sfx2, n3, n2);
                break;
            }
            default: {
                this.aae(sfx2, n3, n2);
            }
        }
    }

    private int aab(sfx sfx2, int n, int n2) {
        n = this.aaa(nfb.cyez, this.crd("health"), sfx2, 2, n, n2, this.cwjo);
        return this.aaa(nfb.cyfa, sjs.cre(this.crd("attacks")), sfx2, 2, n, n2, this.cwjo);
    }

    private int aac(sfx sfx2, int n, int n2) {
        n = this.aaa(nfb.cyfa, sjs.cre(this.crd("attacks")), sfx2, 2, n, n2, this.cwjo);
        n = this.aaa(nfb.cyfb, sjs.crg(this.crd("abilities")), sfx2, 2, n, n2, this.cwjo);
        return this.aab(rfv.cjc(this.crd("learned")), n += 6, n2);
    }

    private int aab(Map map2, int n, int n2) {
        n = this.aaa(nfb.cyfv.fjh(), this.cwjj, n, n2);
        int n3 = n2 >= 648 ? 2 : 1;
        int n4 = n3 == 2 ? (n2 - 8) / 2 : n2;
        int n5 = 0;
        for (rfw rfw2 : map2.values()) {
            kwy kwy2;
            String string;
            int n6 = n5 * n4;
            if (rfw2.cmmz >= 2) {
                string = rfw2.cmna;
                kwy2 = rfw2.cmna.startsWith("-") ? this.cwjn : this.cwjg;
            } else if (rfw2.cmmz == 1) {
                String string2 = "W".equals(rfw2.cmna) ? nfb.cyfw.fjh() : ("R".equals(rfw2.cmna) ? nfb.cyfy.fjh() : nfb.cyfx.fjh());
                string = nfb.cyga.aad(new nly(string2), new nly(String.valueOf(rfw2.cmmx)), new nly(String.valueOf(rfw2.cmmy))).fjh();
                kwy2 = "W".equals(rfw2.cmna) ? this.cwjn : this.cwjh;
            } else {
                string = nfb.cyfz.aad(new nly(String.valueOf(rfw2.cmmx)), new nly(String.valueOf(rfw2.cmmy))).fjh();
                kwy2 = this.cwji;
            }
            this.cujl.aal(new SFComponentText(this.cwjf, null, new SFPoint(n6, n), new SFSize(116, 20), this.cwjg, sjs.crf(rfw2.cmmw)));
            this.cujl.aal(new SFComponentText(this.cwjf, null, new SFPoint(n6 + 120, n), new SFSize(n4 - 120 - 4, 20), kwy2, string));
            if (++n5 != n3) continue;
            n5 = 0;
            n += 20;
        }
        if (n5 != 0) {
            n += 20;
        }
        return this.aaa(nfb.cygb.fjh(), this.cwji, n += 6, n2);
    }

    private int aad(sfx sfx2, int n, int n2) {
        Map map2 = rfx.cje(this.crd("lootdetail"));
        if (map2.isEmpty()) {
            for (Map.Entry object2 : sfx2.cvij.entrySet()) {
                map2.put((Integer)object2.getKey(), new int[]{((int[])object2.getValue())[0], ((int[])object2.getValue())[1], 0});
            }
        }
        if (map2.isEmpty()) {
            return this.aaa(nfb.cyfd.fjh(), this.cwjh, n, n2);
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry n4 : map2.entrySet()) {
            arrayList.add(new Object[]{sfv.fqa((Integer)n4.getKey()), n4.getValue()});
        }
        arrayList.sort((objectArray, objectArray2) -> {
            int[] nArray = (int[])objectArray[1];
            int[] nArray2 = (int[])objectArray2[1];
            int n = 0;
            if (this.cwkn == 1) {
                n = rfx.aac(nArray, nArray2);
            } else if (this.cwkn == 2) {
                n = sjs.fre(nArray[2]) - sjs.fre(nArray2[2]);
            }
            return n != 0 ? n : ((String)objectArray[0]).compareToIgnoreCase((String)objectArray2[0]);
        });
        int n3 = Math.max(120, n2 - 90 - 110);
        n = this.aaa(nfb.cyfe, 0, 0, n3, n);
        this.aaa(nfb.cyff, 1, n3, 90, n - 20);
        this.aaa(nfb.cyfg, 2, n3 + 90, 110, n - 20);
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            String string;
            Object[] objectArray3 = (Object[])iterator.next();
            int[] nArray = (int[])objectArray3[1];
            String string2 = nArray[0] < 0 ? "?" : (string = nArray[0] == nArray[1] ? String.valueOf(nArray[0]) : nArray[0] + " - " + nArray[1]);
            String string3 = nArray[2] == 1 ? nfb.cyfh.fjh() : (nArray[2] == 2 ? nfb.cyfi.fjh() : (nArray[2] == 3 ? nfb.cyfj.fjh() : (nArray[2] == -1 ? "" : "?")));
            this.cujl.aal(new SFComponentText(this.cwjf, null, new SFPoint(0, n), new SFSize(n3 - 8, 20), this.cwjg, (String)objectArray3[0]));
            this.cujl.aal(new SFComponentText(this.cwjf, null, new SFPoint(n3, n), new SFSize(82, 20), nArray[0] < 0 ? this.cwji : this.cwjh, string));
            this.cujl.aal(new SFComponentText(this.cwjf, null, new SFPoint(n3 + 90, n), new SFSize(102, 20), nArray[2] <= 0 ? this.cwji : this.cwjh, string3));
            n += 20;
        }
        n += 6;
        n = this.aaa(nfb.cyfk.fjh(), this.cwji, n, n2);
        int n4 = this.aaa(sfx2, 3);
        if (sfx2.cvig < 3 && n4 > 0) {
            n = this.aaa(nfb.cyfl.aad(new nly(String.valueOf(n4))).fjh(), this.cwji, n, n2);
        }
        return n;
    }

    private static int fre(int n) {
        return n > 0 ? n : (n == 0 ? 4 : 5);
    }

    private int aaa(nlg nlg2, int n, int n2, int n3, int n4) {
        ske ske2 = new ske(this, new SFPoint(n2, n4), new SFSize(n3 - 8, 20), false, new sju(this, n));
        ske2.aal(new SFComponentText(this.cwjf, null, new SFPoint(0, 0), new SFSize(n3 - 8, 20), this.cwjj, nlg2.fjh() + (this.cwkn == n ? " v" : "")));
        this.cujl.aal(ske2);
        return n4 + 20;
    }

    private int aae(sfx sfx2, int n, int n2) {
        Object object222;
        nlg nlg2 = SFResourceConstants.brs(sfx2.cvib);
        String string = nlg2 == null ? "" : nlg2.fjh();
        TreeMap<String, Integer> treeMap = new TreeMap<String, Integer>(String.CASE_INSENSITIVE_ORDER);
        SFVector2 object3 = null;
        double d = Double.MAX_VALUE;
        SFVector3 sFVector3 = this.cwjf.mfz().aofz.obb();
        int n3 = 0;
        for (Object object222 : this.cwjf.mfz().aogj.olo()) {
            String string2;
            String[] object5 = ((huc)object222).mno();
            if (object5 == null || string.isEmpty()) continue;
            boolean bl = false;
            for (String string3 : object5) {
                bl |= string.equalsIgnoreCase(string3);
            }
            if (!bl) continue;
            SFVector2 sFVector2 = ((huc)object222).mnr();
            Integer n4 = (Integer)treeMap.get(string2 = new nmc(SFGamelogicInfo.ajs(new SFVector3(sFVector2.x, 0.0f, sFVector2.y))).fjh());
            treeMap.put(string2, n4 == null ? 1 : n4 + 1);
            ++n3;
            double d2 = sFVector3 == null ? 0.0 : Math.hypot(sFVector2.x - sFVector3.x, sFVector2.y - sFVector3.z);
            double d3 = d2;
            if (!(d3 < d)) continue;
            d = d3;
            object3 = sFVector2;
        }
        if (n3 == 0) {
            return this.aaa(nfb.cyft.fjh(), this.cwjh, n, n2);
        }
        n = this.aaa(nfb.cyfu.aad(new nly(String.valueOf(n3))).fjh(), this.cwjg, n, n2);
        int n5 = 0;
        for (Map.Entry entry : treeMap.entrySet()) {
            if (++n5 > 10) break;
            n = this.aaa("   " + (String)entry.getKey() + (String)((Integer)entry.getValue() > 1 ? "  (" + String.valueOf(entry.getValue()) + ")" : ""), this.cwjh, n, n2);
        }
        object222 = object3;
        lfp lfp2 = new lfp((kbr)this.cwjf, null, new SFPoint(0, n += 8), new SFSize(180, 24), SFControlButton$Mode.Click, this.cwjf.awyx, nfb.cyfs.fjh());
        lfp2.pti().aaa(true, new sjv(this, string, (SFVector2)object222));
        this.cujl.aal(lfp2);
        return n + 24;
    }

    private int aaa(nlg nlg2, String string, sfx sfx2, int n, int n2, int n3, kwy kwy2) {
        String string2;
        int n4;
        this.cujl.aal(new SFComponentText(this.cwjf, null, new SFPoint(0, n2), new SFSize(170, 20), this.cwjj, nlg2.fjh()));
        kwy kwy3 = kwy2;
        if (sfx2.cvig < n) {
            n4 = this.aaa(sfx2, n);
            string2 = n4 > 0 ? nfb.cyfn.aad(new nly(String.valueOf(n4))).fjh() : "";
            kwy3 = this.cwjp;
        } else {
            string2 = string == null ? (this.cwjz == null ? "" : nfb.cyfc.fjh()) : (string.isEmpty() ? nfb.cyfc.fjh() : string);
        }
        n4 = string2.length() > 60 ? 2 : 1;
        this.cujl.aal(new SFComponentText(this.cwjf, null, new SFPoint(170, n2 + 2), new SFSize(Math.max(40, n3 - 170), 20 * n4), kwy3, string2));
        return n2 + 20 * n4;
    }

    private String crd(String string) {
        return this.cwjz == null ? null : (String)this.cwjz.get(string);
    }

    private static String cre(String string) {
        if (string == null) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (String string2 : string.split(",")) {
            if (string2.isEmpty()) continue;
            stringBuilder.append(stringBuilder.length() == 0 ? "" : ", ").append(sjs.crf(string2));
        }
        return stringBuilder.toString();
    }

    static String crf(String string) {
        return new nmc("bestiary_type_" + string.toLowerCase()).fjh();
    }

    private static String crg(String string) {
        if (string == null) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (String string2 : string.split(",")) {
            if (string2.isEmpty()) continue;
            stringBuilder.append(stringBuilder.length() == 0 ? "" : ", ").append(new nmc(string2).fjh());
        }
        return stringBuilder.toString();
    }

    private int aaa(sfx sfx2, int n) {
        String string = this.crd("thresholds");
        if (string != null) {
            String[] stringArray = string.split(",");
            if (n >= 1 && n <= stringArray.length) {
                try {
                    return Integer.parseInt(stringArray[n - 1].trim());
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
        }
        return n == sfx2.cvig + 1 ? sfx2.cvih : -1;
    }

    private int aaa(String string, kwy kwy2, int n, int n2) {
        this.cujl.aal(new SFComponentText(this.cwjf, null, new SFPoint(0, n), new SFSize(n2, 20), kwy2, string));
        return n + 20;
    }

    private kvo aaa(int n, SFPoint sFPoint, int n2) {
        Object object;
        ngx ngx2;
        String string = SFGamelogicInfo.sby() == null ? null : SFGamelogicInfo.sby().dww(n);
        String string2 = cwja;
        ngx ngx3 = ngx2 = string == null ? null : SFGamelogicInfo.sby().brf(string);
        if (ngx2 instanceof njb && (object = ((njb)ngx2).sav()) != null && ((String)object).length() > 0 && !"NULL".equals(object)) {
            string2 = object;
        }
        if (string2.toLowerCase().contains("doom_01")) {
            return null;
        }
        object = new nkh(new SFSize(64, 64), string2, true);
        kvo kvo2 = new kvo((kbr)this.cwjf, null, sFPoint, new SFSize(n2, n2), (nkh)object);
        kvo2.abi((float)n2 / 64.0f, (float)n2 / 64.0f);
        return kvo2;
    }

    static String crh(String string) {
        if (string == null || string.isEmpty()) {
            return "";
        }
        String string2 = "display_name_" + string;
        String string3 = new nmc(string2).fjh();
        if (string3 == null || string3.isEmpty() || string3.equals(string2)) {
            return string.startsWith("r_") ? string.substring(2) : string;
        }
        return string3;
    }

    private static nlg cri(String string) {
        if ("BOSS".equals(string)) {
            return nfb.cyeo;
        }
        if ("HIGH".equals(string)) {
            return nfb.cyen;
        }
        if ("MID".equals(string)) {
            return nfb.cyem;
        }
        return nfb.cyel;
    }
}

