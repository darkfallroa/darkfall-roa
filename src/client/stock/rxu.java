// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class rxu
extends kay {
    public static final int cszo = 96;
    public static final int cszp = 480;
    private static final int cszq = 900;
    public static final int cszr = 240;
    public static final int cszs = 1600;
    public static final int cszt = 58;
    public static final int cszu = 240;
    private static final float cszv = 0.4f;
    private static final float cszw = 120.0f;
    private static final float cszx = 22.0f;
    private static final int cszy = 0;
    private static final int cszz = 15;
    private static final int ctaa = 15;
    private static final int ctab = 16;
    private static final int ctac = 12;
    private static final int ctad = 25;
    private static final int ctae = 6;
    private static final int ctaf = 11;
    private static final int ctag = 37;
    private static final int ctah = 15;
    private static final int ctai = 40;
    private static final int ctaj = 20;
    private static final int ctak = 22;
    private static final int ctal = 52;
    private static final int ctam = 240;
    private static final int ctan = 14;
    private static final int ctao = 3;
    private static final int ctap = 6;
    private static final int ctaq = 15;
    private static final nkh ctar = new nkh(16, 12, "gui/compass/pointer.dds", true, true);
    private static final nkh ctas = new nkh(64, 64, "gui/compass/smoke.dds", true, true);
    private static final int ctat = 11;
    private static final float ctau = 0.34f;
    private static final nkh ctav = new nkh(32, 32, "gui/compass/marker_disc.dds", true, true);
    private static final nkh ctaw = new nkh(32, 32, "gui/skills/mastery_slayer01.dds", true, true);
    private static final Map ctax = new LinkedHashMap();
    private final Map ctay = new LinkedHashMap();
    private int ctaz = 0;
    private boolean ctba = true;
    final SFGuiDarkfall ctbb;
    private final kvo[] ctbc = new kvo[36];
    private float Scale = 1.0f;
    private final List ctbd = new ArrayList();
    private final List ctbe = new ArrayList();
    private final List ctbf = new ArrayList();
    private final List ctbg = new ArrayList();
    private kvo ctbh;
    private final kay ctbi;
    private kyo ctbj;
    private final List ctbk = new ArrayList();
    private final List ctbl = new ArrayList();
    private final List ctbm = new ArrayList();
    private final List ctbn = new ArrayList();
    private String ctbo = null;
    private final List ctbp = new ArrayList();
    private final float[] ctbq = new float[36];
    private final List ctbr = new ArrayList();
    private float ctbs = Float.NaN;
    private String ctbt = "";
    private final ndk ctbu = new rxv(this);
    private kyp ctbv;
    private int ctbw = 14;
    private boolean ctbx;
    private int ctby = -1;
    private int ctbz = -1;

    public static void aaa(String string, float f, float f2, nkh nkh2, SFColorRGBA sFColorRGBA) {
        ctax.put(string, new rxx(f, f2, nkh2, sFColorRGBA, null));
    }

    public static void cps(String string) {
        ctax.remove(string);
    }

    private void ybq() {
        Object object;
        this.ctay.clear();
        this.ctay.putAll(ctax);
        SFGuiManagerDarkfall sFGuiManagerDarkfall = this.ctbb.mfz();
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aogj == null) {
            return;
        }
        SFColorRGBA sFColorRGBA = new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f);
        hoi hoi2 = this.ctbb.anvb;
        boolean bl = hoi2.xsu().sse();
        boolean bl2 = hoi2.xsv().sse();
        boolean bl3 = hoi2.xsw().sse();
        boolean bl4 = hoi2.xsx().sse();
        boolean bl5 = hoi2.xsy().sse();
        boolean bl6 = hoi2.xsz().sse();
        this.ctba = hoi2.xta().sse();
        int n = hoi2.xtc().sti();
        SFVector3 sFVector3 = sFGuiManagerDarkfall.aofz != null ? sFGuiManagerDarkfall.aofz.obb() : null;
        for (Integer object2 : bl ? this.ctbb.ckpr.wbf() : new Integer[]{}) {
            if (object2 == null || (object = qyy.aad(sFGuiManagerDarkfall, (int)object2)) == null || ((huc)object).getWorldPosition() == null) continue;
            this.ctay.put("quest:" + object2, new rxx(((huc)object).getWorldPosition().x, ((huc)object).getWorldPosition().z, rxu.aaa((huc)object), sFColorRGBA, ((huc)object).mnl() == null ? null : ((huc)object).mnl().fjh()));
        }
        rva rva2 = this.ctbb.crie;
        if (bl && rva2 != null && qyy.abl(sFGuiManagerDarkfall) != 0 && rva2.xwy()) {
            this.ctay.put("contract", new rxx(rva2.xwz(), rva2.xxb(), ctaw, sFColorRGBA, rva2.xwx()));
        }
        for (huc huc2 : sFGuiManagerDarkfall.aogj.olo()) {
            String string;
            if (huc2 == null || huc2.aonn == null || huc2.getWorldPosition() == null) continue;
            if (huc2.aonn.aab(hry.aodf)) {
                String string2;
                String string3 = string2 = huc2.mnl() == null ? null : huc2.mnl().fjh();
                if (string2 != null && string2.equalsIgnoreCase(sFGuiManagerDarkfall.aofz.obq()) || (huc2.chak != null ? !bl3 : !bl2)) continue;
                this.ctay.put("party:" + string2, new rxx(huc2.getWorldPosition().x, huc2.getWorldPosition().z, rxu.aaa(huc2), sFColorRGBA, string2));
                continue;
            }
            if (huc2.aonn.aab(hry.aodg)) {
                if (!huc2.xwc() || (!huc2.mnx() ? !bl4 : !bl5)) continue;
                String string4 = huc2.mnl() == null ? "" : huc2.mnl().fjh();
                this.ctay.put("wp:" + huc2.cquh, new rxx(huc2.getWorldPosition().x, huc2.getWorldPosition().z, huc.crqf, huc2.flj(255), string4));
                continue;
            }
            if (!bl6 || !huc2.aonn.aab(hry.aodd)) continue;
            String string5 = string = huc2.mnl() == null ? null : huc2.mnl().fjh();
            if (huc2.aonk && ruj.flg(huc2.aonl)) continue;
            object = huc2.mnr();
            if (sFVector3 != null && Math.hypot(((SFVector2)object).x - sFVector3.x, ((SFVector2)object).y - sFVector3.z) > (double)n) continue;
            this.ctay.put("note:" + System.identityHashCode(huc2), new rxx(((SFVector2)object).x, ((SFVector2)object).y, rxu.aaa(huc2), sFColorRGBA, string));
        }
    }

    private static nkh aaa(huc huc2) {
        return huc2.chak != null ? huc2.chak : huc2.aonn.fja();
    }

    private int fnv(int n) {
        return Math.max(1, Math.round((float)n * this.Scale));
    }

    public rxu(SFGuiDarkfall sFGuiDarkfall, String string) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, new SFSize(480, 96));
        this.ctbb = sFGuiDarkfall;
        this.ctbi = new kay(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(480, 96));
        this.aal(this.ctbi);
        this.ybr();
    }

    private kyp aad(kyp kyp2) {
        if (this.Scale == 1.0f) {
            return kyp2;
        }
        kbp kbp2 = kyp2.batz;
        return new kyp(new kbp(kbp2.axka, Math.max(6, Math.round((float)kbp2.axkb * this.Scale)), kbp2.axkc, kbp2.axkd), kyp2.baua, kyp2.baub, kyp2.bauc, kyp2.baud, kyp2.baue, kyp2.bauf);
    }

    private void ybr() {
        int n;
        for (kvo kvo2 : this.ctbc) {
            if (kvo2 == null) continue;
            this.abr(kvo2);
        }
        for (kyo kyo2 : this.ctbd) {
            this.abr(kyo2);
        }
        this.ctbd.clear();
        this.ctbe.clear();
        this.ctbf.clear();
        this.ctbg.clear();
        this.ctbr.clear();
        if (this.ctbh != null) {
            this.abr(this.ctbh);
        }
        if (this.ctbj != null) {
            this.abr(this.ctbj);
        }
        Iterator iterator = this.ctbk.iterator();
        while (iterator.hasNext()) {
            kvo[] kvoArray;
            for (kvo kvo3 : kvoArray = (kvo[])iterator.next()) {
                this.abr(kvo3);
            }
        }
        for (kyo kyo3 : this.ctbl) {
            this.abr(kyo3);
        }
        this.ctbk.clear();
        this.ctbl.clear();
        this.ctbm.clear();
        this.ctbn.clear();
        this.ctbo = null;
        this.ctbv = this.aad(this.ctbb.cwep);
        this.ctbw = this.aaa(this.ctbv, 14);
        for (int i = 0; i < this.ctbc.length; ++i) {
            this.ctbc[i] = new kvo((kbr)this.ctbb, null, SFPoint.ZERO, new SFSize(this.fnv(2), this.fnv(i % 9 == 0 ? 11 : 6)), this.ctbb.annr.awhl);
            this.aal(this.ctbc[i]);
            this.ctbq[i] = -1.0f;
        }
        String[] stringArray = new String[]{"N", "NE", "E", "SE", "S", "SW", "W", "NW"};
        for (n = 0; n < 8; ++n) {
            this.aaa(n * 45, stringArray[n], this.aad(n == 0 ? this.ctbb.cwem : this.ctbb.cwel));
        }
        for (n = 30; n < 360; n += 30) {
            if (n % 45 == 0) continue;
            this.aaa(n, Integer.toString(n), this.aad(this.ctbb.cwen));
        }
        this.ctbh = new kvo((kbr)this.ctbb, null, SFPoint.ZERO, new SFSize(this.fnv(16), this.fnv(12)), ctar);
        this.aal(this.ctbh);
        kyp kyp2 = this.aad(this.ctbb.cweo);
        this.ctbj = new kyo(this.ctbb, null, SFPoint.ZERO, new SFSize(this.fnv(60), this.aaa(kyp2, 15)), kyp2, "");
        this.aal(this.ctbj);
        this.ctbt = "";
    }

    private int aaa(kyp kyp2, int n) {
        return Math.max(this.fnv(n), this.ctbb.aaa((kbp)kyp2.batz, (String)"Ag0").H + 2);
    }

    private void abr(SFComponent sFComponent) {
        if (sFComponent.ovj() != this) {
            return;
        }
        if (sFComponent.ouu()) {
            sFComponent.ous();
        } else {
            this.aaa(sFComponent, false);
        }
    }

    private void aaa(int n, String string, kyp kyp2) {
        kyo kyo2 = new kyo(this.ctbb, null, SFPoint.ZERO, new SFSize(this.fnv(40), this.aaa(kyp2, 15)), kyp2, string);
        this.aal(kyo2);
        this.ctbd.add(kyo2);
        this.ctbe.add(n);
        this.ctbf.add(kyp2.baua);
        this.ctbg.add(kyp2.baub);
    }

    @Override
    public void lzj() {
        super.lzj();
        this.ctbb.aaa(new String[]{nfb.bqte.fjh()}, new ndk[]{new rxw(this)});
    }

    public final void byv(boolean bl) {
        this.ctbx = bl;
    }

    @Override
    public boolean agi(int n, int n2) {
        return !this.ctbx && super.agi(n, n2);
    }

    public void aaa(SFSize sFSize, int n, int n2, int n3, int n4, int n5) {
        int n6 = n4 > 0 ? Math.max(240, Math.min(1600, n4)) : Math.max(480, Math.min(900, (int)((float)sFSize.W * 0.4f)));
        int n7 = n5 > 0 ? Math.max(58, Math.min(240, n5)) : 96;
        float f = (float)n7 / 96.0f;
        if (f != this.Scale) {
            this.Scale = f;
            this.ybr();
        }
        this.ahm(n6, n7);
        this.ahl((sFSize.W - n6) / 2 + n2, n + n3);
        if (n6 == this.ctby && n7 == this.ctbz) {
            this.imx();
            return;
        }
        this.ctby = n6;
        this.ctbz = n7;
        int n8 = n7;
        this.ctbi.aaj(0, 0, n6, n7);
        for (SFComponent sFComponent : new ArrayList(this.ctbi.oxp())) {
            sFComponent.ous();
        }
        int n9 = Math.max(64, n6 / 3);
        for (int i = 0; i < 11; ++i) {
            float f2 = (float)i / 10.0f * 2.0f - 1.0f;
            int n10 = Math.round((float)n6 / 2.0f + f2 * ((float)n6 / 2.0f - (float)n9 / 2.0f));
            kvo kvo2 = new kvo((kbr)this.ctbb, null, new SFPoint(n10 - n9 / 2, 0), new SFSize(n9, n8), ctas);
            kvo2.abi((float)n9 / 64.0f, (float)n8 / 64.0f);
            kvo2.abw(new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.34f * (1.0f - 0.3f * f2 * f2)));
            this.ctbi.aal(kvo2);
        }
        this.imx();
    }

    @Override
    public void cnd() {
        super.cnd();
        this.ctbb.axkj.rym().aaa(true, this.ctbu);
        this.imx();
    }

    @Override
    public void cne() {
        this.ctbb.axkj.rym().aaa(false, this.ctbu);
        super.cne();
    }

    private static float acx(float f, float f2) {
        float f3 = (f - f2) % 360.0f;
        if (f3 >= 180.0f) {
            f3 -= 360.0f;
        }
        if (f3 < -180.0f) {
            f3 += 360.0f;
        }
        return f3;
    }

    private static float bgv(float f) {
        float f2 = 60.0f - Math.abs(f);
        return f2 <= 0.0f ? 0.0f : Math.min(1.0f, f2 / 22.0f);
    }

    void imx() {
        SFColorRGBA sFColorRGBA;
        SFComponent sFComponent;
        float f;
        float f2;
        int n;
        if (this.ouu() && this.ovr()) {
            return;
        }
        float f3 = rvk.abh(this.ctbb.mfz());
        if (Float.isNaN(f3)) {
            return;
        }
        float f4 = (float)Math.toDegrees((double)f3 - Math.PI);
        f4 = (f4 % 360.0f + 360.0f) % 360.0f;
        this.ctbs = Float.isNaN(this.ctbs) ? f4 : ((this.ctbs + rxu.acx(f4, this.ctbs) * 0.35f) % 360.0f + 360.0f) % 360.0f;
        int n2 = this.ovt();
        int n3 = n2 / 2;
        float f5 = (float)n2 / 120.0f;
        for (n = 0; n < this.ctbc.length; ++n) {
            f2 = rxu.acx(n * 10, this.ctbs);
            f = rxu.bgv(f2);
            sFComponent = this.ctbc[n];
            sFComponent.bew(f <= 0.0f);
            if (f <= 0.0f) continue;
            int n4 = sFComponent.ovu();
            sFComponent.ahl(n3 + Math.round(f2 * f5) - sFComponent.ovt() / 2, this.fnv(25) + this.fnv(11) - n4);
            if (f == this.ctbq[n]) continue;
            sFColorRGBA = n % 9 == 0 ? sjj.cwcb : sjj.cwce;
            ((kuo)sFComponent).abw(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, f));
            this.ctbq[n] = f;
        }
        for (n = 0; n < this.ctbd.size(); ++n) {
            f2 = rxu.acx(((Integer)this.ctbe.get(n)).intValue(), this.ctbs);
            f = rxu.bgv(f2);
            sFComponent = (kyo)this.ctbd.get(n);
            sFComponent.bew(f <= 0.0f);
            if (f <= 0.0f) continue;
            sFComponent.ahl(n3 + Math.round(f2 * f5) - sFComponent.ovt() / 2, this.fnv(37));
            while (this.ctbr.size() <= n) {
                this.ctbr.add(Float.valueOf(-1.0f));
            }
            if (f == ((Float)this.ctbr.get(n)).floatValue()) continue;
            SFColorRGBA sFColorRGBA2 = (SFColorRGBA)this.ctbf.get(n);
            sFColorRGBA = (SFColorRGBA)this.ctbg.get(n);
            ((kyo)sFComponent).aaa(new SFColorRGBA(sFColorRGBA2.r, sFColorRGBA2.g, sFColorRGBA2.b, f), new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, f));
            this.ctbr.set(n, Float.valueOf(f));
        }
        this.ctbh.ahl(n3 - this.ctbh.ovt() / 2, this.fnv(15));
        this.ctbj.ahl(n3 - this.ctbj.ovt() / 2, 0);
        String string = Integer.toString(Math.round(this.ctbs) % 360);
        if (!string.equals(this.ctbt)) {
            this.ctbj.bdy(string);
            this.ctbt = string;
        }
        this.acc(n3, f5);
    }

    private void acc(int n, float f) {
        int n2;
        int n3;
        kvo[] kvoArray;
        Object object;
        boolean bl = false;
        if (--this.ctaz <= 0) {
            this.ybq();
            this.ctaz = 15;
            bl = true;
        }
        SFVector3 sFVector3 = this.ctbb.mfz().aofz.obb();
        String string = this.ctbo;
        if (bl || this.ctbo == null) {
            this.ctbp.clear();
            object = new StringBuilder();
            for (Map.Entry object2 : this.ctay.entrySet()) {
                kvoArray = (kvo[])object2.getValue();
                this.ctbp.add(kvoArray);
                ((StringBuilder)object).append((String)object2.getKey()).append('|').append(kvoArray.ctce == null ? "" : kvoArray.ctce.btxv).append('|').append((String)(kvoArray.ctcf == null ? "" : kvoArray.ctcf.r + "," + kvoArray.ctcf.g + "," + kvoArray.ctcf.b)).append('\n');
            }
            string = ((StringBuilder)object).toString();
        }
        object = this.ctbp;
        if (!string.equals(this.ctbo)) {
            kvo kvo2;
            Iterator iterator = this.ctbk.iterator();
            while (iterator.hasNext()) {
                kvo[] kvoArray2;
                kvoArray = kvoArray2 = (kvo[])iterator.next();
                n3 = kvoArray.length;
                for (int i = 0; i < n3; ++i) {
                    kvo2 = kvoArray[i];
                    kvo2.ous();
                }
            }
            for (kyo kyo2 : this.ctbl) {
                kyo2.ous();
            }
            this.ctbk.clear();
            this.ctbl.clear();
            this.ctbm.clear();
            this.ctbn.clear();
            iterator = object.iterator();
            while (iterator.hasNext()) {
                rxx rxx2 = (rxx)((Object)iterator.next());
                int n4 = this.fnv(20);
                n3 = n4 - this.fnv(6);
                kvo kvo3 = new kvo((kbr)this.ctbb, null, SFPoint.ZERO, new SFSize(n4, n4), ctav);
                kvo2 = new kvo((kbr)this.ctbb, null, SFPoint.ZERO, new SFSize(n3, n3), rxx2.ctce != null ? rxx2.ctce : nkh.btxu);
                if (rxx2.ctce != null && rxx2.ctce.btxx.W > 0 && rxx2.ctce.btxx.H > 0) {
                    kvo2.abi((float)n3 / (float)rxx2.ctce.btxx.W, (float)n3 / (float)rxx2.ctce.btxx.H);
                }
                kvo2.abw(rxx2.ctcf);
                kyo kyo3 = new kyo(this.ctbb, null, SFPoint.ZERO, new SFSize(this.fnv(240), this.ctbw), this.ctbv, "");
                this.aal(kvo3);
                this.aal(kvo2);
                this.aal(kyo3);
                this.ctbk.add(new kvo[]{kvo3, kvo2});
                this.ctbl.add(kyo3);
                this.ctbm.add("");
                this.ctbn.add(0);
            }
            this.ctbo = string;
        }
        if (object.isEmpty() || sFVector3 == null) {
            return;
        }
        int n5 = (int)(60.0f * f) - this.fnv(20) / 2;
        int n6 = object.size();
        int[] nArray = new int[n6];
        for (n3 = 0; n3 < n6; ++n3) {
            String string2;
            rxx rxx3 = (rxx)object.get(n3);
            float f2 = rxx3.ctcc - sFVector3.x;
            float f3 = rxx3.ctcd - sFVector3.z;
            float f4 = rxu.acx((float)Math.toDegrees(Math.atan2(f2, f3)), this.ctbs);
            n2 = Math.max(-n5, Math.min(n5, Math.round(f4 * f)));
            nArray[n3] = n + n2;
            kvo[] kvoArray3 = (kvo[])this.ctbk.get(n3);
            kvoArray3[0].ahl(nArray[n3] - this.fnv(20) / 2, this.fnv(22));
            kvoArray3[1].ahl(nArray[n3] - this.fnv(20) / 2 + this.fnv(3), this.fnv(22) + this.fnv(3));
            if (!bl && ((String)this.ctbm.get(n3)).length() > 0 || (string2 = (String)(this.ctba && rxx3.ctcg != null && rxx3.ctcg.length() > 0 ? rxx3.ctcg + "  " : "") + Math.round((float)Math.hypot(f2, f3)) + " m").equals(this.ctbm.get(n3))) continue;
            kyo kyo4 = (kyo)this.ctbl.get(n3);
            kyo4.bdy(string2);
            int n7 = this.ctbb.aaa((kbp)this.ctbv.batz, (String)string2).W + 4;
            kyo4.ahm(n7, this.ctbw);
            this.ctbm.set(n3, string2);
            this.ctbn.set(n3, n7);
        }
        int[] nArray2 = new int[n6];
        int n8 = 0;
        while (n8 < n6) {
            for (int i = n8; i > 0 && nArray[nArray2[i - 1]] > nArray[n8]; --i) {
                nArray2[i] = nArray2[i - 1];
            }
            nArray2[i] = n8++;
        }
        n8 = Math.max(1, Math.min(3, (this.ovu() - this.fnv(52)) / Math.max(1, this.ctbw)));
        int[] nArray3 = new int[n8];
        Arrays.fill(nArray3, Integer.MIN_VALUE);
        int n9 = this.ovt();
        for (int i = 0; i < n6; ++i) {
            int n10;
            n2 = nArray2[i];
            int n11 = Math.max(1, (Integer)this.ctbn.get(n2));
            int n12 = Math.max(0, Math.min(n9 - n11, nArray[n2] - n11 / 2));
            for (n10 = 0; n10 < n8 - 1 && n12 < nArray3[n10] + this.fnv(6); ++n10) {
            }
            nArray3[n10] = Math.max(nArray3[n10], n12 + n11);
            ((kyo)this.ctbl.get(n2)).ahl(n12, this.fnv(52) + n10 * this.ctbw);
        }
    }
}

