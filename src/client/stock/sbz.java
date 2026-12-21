// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.colors.SFColorFactory$Color;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class sbz
extends kay {
    private static final int cugv = 8;
    private static final int cugw = 8;
    private static final int cugx = 26;
    private static final int cugy = 2;
    private static final int cugz = 160;
    private static final int cuha = 76;
    private static final int cuhb = 104;
    private static final int cuhc = 18;
    private static final int cuhd = 3;
    private static final String cuhe = "";
    final SFGuiDarkfall cuhf;
    private final SFComponentText cuhg;
    private final kvo cuhh;
    private final SFComponentText cuhi;
    private final lev cuhj;
    private final laz cuhk;
    private final lev cuhl;
    private final laz cuhm;
    private final int cuhn;
    private final List cuho = new ArrayList();
    private final List cuhp = new ArrayList();
    private final List cuhq = new ArrayList();
    private final List cuhr = new ArrayList();
    private int cuhs;
    private String cuht;
    private String cuhu = "";
    private final ndk cuhv = new sca(this);

    public sbz(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, null, sFPoint, sFSize);
        this.cuhf = sFGuiDarkfall;
        this.aaa(SFColorFactory$Color.OFF_BLACK.getColor(), sFGuiDarkfall.awtk.awhl);
        int n = this.ovt();
        int n2 = this.ovu();
        this.cuhg = new SFComponentText(sFGuiDarkfall, null, new SFPoint(8, 8), new SFSize(Math.max(1, n - 16), 26), sFGuiDarkfall.awvu, cuhe);
        this.aal(this.cuhg);
        int n3 = 42;
        int n4 = Math.max(1, n2 - n3 - 8);
        this.cuhj = new lev((kbr)sFGuiDarkfall, null, new SFPoint(8, n3), new SFSize(160, n4), sFGuiDarkfall.axad);
        this.aal(this.cuhj);
        this.cuhk = new laz(sFGuiDarkfall, null, new SFPoint(1, 1), new SFSize(142, 1), sFGuiDarkfall.axac);
        this.cuhj.pvk().ouf().aaa(this.cuhk);
        int n5 = 176;
        int n6 = Math.max(1, n - n5 - 8);
        int n7 = 114;
        int n8 = Math.max(64, Math.min(512, Math.min(n6, n4 - 8 - n7)));
        SFPoint sFPoint2 = new SFPoint(n5 + (n6 - n8) / 2, n3);
        this.aal(new kuh(sFGuiDarkfall, null, new SFPoint(sFPoint2.X - 4, sFPoint2.Y - 4), new SFSize(n8 + 8, n8 + 8), sFGuiDarkfall.axar));
        this.cuhh = new kvo((kbr)sFGuiDarkfall, null, sFPoint2, new SFSize(n8, n8), nkh.btxu);
        this.aal(this.cuhh);
        int n9 = n3 + n8 + 8;
        this.cuhi = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n5, n9), new SFSize(n6, 26), sFGuiDarkfall.awvu, cuhe);
        this.aal(this.cuhi);
        int n10 = n9 + 26;
        this.cuhl = new lev((kbr)sFGuiDarkfall, null, new SFPoint(n5, n10), new SFSize(n6, Math.max(1, n2 - 8 - n10)), sFGuiDarkfall.axad);
        this.aal(this.cuhl);
        this.cuhn = Math.max(1, n6 - 18);
        this.cuhm = new laz(sFGuiDarkfall, null, new SFPoint(1, 1), new SFSize(this.cuhn, 1), sFGuiDarkfall.axac);
        this.cuhl.pvk().ouf().aaa(this.cuhm);
        this.wgb();
    }

    @Override
    public void cnd() {
        super.cnd();
        rcq.cljf.aaa(true, this.cuhv);
        this.cuhf.mfz().clkq.amf(0, 0);
    }

    @Override
    public void cne() {
        rcq.cljf.aaa(false, this.cuhv);
        super.cne();
    }

    @Override
    public boolean cww(int n) {
        int n2 = Math.abs(n) * this.cuhf.pac() * 10 * n;
        if (this.cuhj.own()) {
            this.cuhk.ddv(this.cuhk.ovo() + n2);
        } else if (this.cuhl.own()) {
            this.cuhm.ddv(this.cuhm.ovo() + n2);
        }
        return super.cww(n);
    }

    private static String cgy(String string) {
        return new nmc(string).fjh();
    }

    static String fop(int n) {
        nlg nlg2 = SFResourceConstants.brs(n);
        return nlg2 == null ? cuhe : nlg2.fjh();
    }

    public static String aem(int[] nArray) {
        String string = cuhe;
        for (int n : nArray) {
            String string2 = sbz.fop(n);
            if (string2.length() == 0) continue;
            string = string.length() == 0 ? string2 : new nmd("cosmetic_mount_and", new nlg[]{new nly(string), new nly(string2)}).fjh();
        }
        return string;
    }

    void wgb() {
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        int[] nArray = rcq.wmx();
        int n = nArray.length;
        for (int i = 0; i < n; ++i) {
            int n2 = nArray[i];
            if (!res.evs(n2)) continue;
            arrayList.add(n2);
        }
        for (int n3 : nArray = rcq.wmy()) {
            if (!res.evs(n3) || arrayList.contains(n3)) continue;
            arrayList.add(n3);
        }
        Collections.sort(arrayList, new scb(this));
        if (!arrayList.contains(this.cuhs)) {
            this.cuhs = arrayList.isEmpty() ? 0 : (Integer)arrayList.get(0);
            this.cuht = null;
        }
        this.cuhg.bdx(sbz.cgy(arrayList.isEmpty() ? "cosmetic_mount_empty" : (nArray.length > 0 ? "cosmetic_mount_examples_help" : "cosmetic_mount_help")));
        sbz.aab(this.cuhk);
        this.cuho.clear();
        this.cuhp.clear();
        int n4 = 0;
        for (Integer n5 : arrayList) {
            lfp lfp2 = new lfp((kbr)this.cuhf, null, new SFPoint(0, n4), new SFSize(142, 26), SFControlButton$Mode.Toggle, this.cuhf.awyx, sbz.fop(n5));
            this.cuhk.aal(lfp2);
            lfp2.bgn(n5 == this.cuhs);
            lfp2.pti().aaa(true, new scc(this, n5));
            this.cuho.add(lfp2);
            this.cuhp.add(n5);
            n4 += 28;
        }
        this.cuhk.ddx(Math.max(1, n4));
        this.yhh();
    }

    void foq(int n) {
        if (n == this.cuhs) {
            return;
        }
        this.cuhs = n;
        this.cuht = null;
        for (int i = 0; i < this.cuho.size(); ++i) {
            ((lfp)this.cuho.get(i)).bgn((Integer)this.cuhp.get(i) == n);
        }
        this.yhh();
        this.cuhm.ddv(1);
    }

    private void yhh() {
        sbz.aab(this.cuhm);
        this.cuhq.clear();
        this.cuhr.clear();
        if (this.cuhs <= 0) {
            this.cuht = null;
            this.cuhm.ddx(1);
            this.yhi();
            return;
        }
        rct[] rctArray = rcq.evi(this.cuhs);
        rct rct2 = rcq.evj(this.cuhs);
        ArrayList<rct> arrayList = new ArrayList<rct>();
        for (rct rct3 : rcq.evk(this.cuhs)) {
            boolean bl = false;
            for (rct rct4 : rctArray) {
                bl |= rct4.Name.equals(rct3.Name);
            }
            if (bl) continue;
            arrayList.add(rct3);
        }
        boolean bl = cuhe.equals(this.cuht);
        for (rct rct5 : rctArray) {
            bl |= rct5.Name.equals(this.cuht);
        }
        for (rct rct6 : arrayList) {
            bl |= rct6.Name.equals(this.cuht);
        }
        if (!bl) {
            this.cuht = rct2 == null ? cuhe : rct2.Name;
        }
        int n = 0;
        n = this.aaa(n, cuhe, sbz.cgy("cosmetic_mount_standard"), rct2 == null ? "cosmetic_mount_active" : cuhe, "cosmetic_mount_use", rct2 != null, 2, rct2 == null ? 0 : rct2.ID);
        for (rct rct5 : rctArray) {
            n = this.aaa(n, rct5.Name, sbz.cgy(rct5.cljl), rct5.Active ? "cosmetic_mount_active" : (rct5.cljo ? "cosmetic_mount_owned" : "cosmetic_mount_locked"), rct5.Active ? "cosmetic_mount_default" : "cosmetic_mount_use", rct5.Active || rct5.cljo, rct5.Active ? 2 : 1, rct5.ID);
        }
        for (rct rct7 : arrayList) {
            n = this.aaa(n, rct7.Name, sbz.cgy(rct7.cljl), "cosmetic_mount_example", "cosmetic_mount_use", false, 1, 0);
        }
        this.cuhm.ddx(Math.max(1, n));
        this.yhi();
    }

    private int aaa(int n, String string, String string2, String string3, String string4, boolean bl, int n2, int n3) {
        int n4 = Math.max(40, this.cuhn - 76 - 104 - 16);
        lfp lfp2 = new lfp((kbr)this.cuhf, null, new SFPoint(0, n), new SFSize(n4, 26), SFControlButton$Mode.Toggle, this.cuhf.awyx, string2);
        this.cuhm.aal(lfp2);
        lfp2.bgn(string.equals(this.cuht));
        lfp2.pti().aaa(true, new scd(this, string));
        this.cuhq.add(lfp2);
        this.cuhr.add(string);
        this.cuhm.aal(new SFComponentText(this.cuhf, null, new SFPoint(n4 + 8, n + 2), new SFSize(76, 22), this.cuhf.awvu, string3.length() == 0 ? cuhe : sbz.cgy(string3)));
        lfp lfp3 = new lfp((kbr)this.cuhf, null, new SFPoint(n4 + 8 + 76 + 8, n), new SFSize(104, 26), SFControlButton$Mode.Click, this.cuhf.awyx, sbz.cgy(string4));
        this.cuhm.aal(lfp3);
        lfp3.bga(!bl || n3 <= 0);
        lfp3.pti().aaa(true, new sce(this, n3, n2));
        return n + 26 + 2;
    }

    void cpz(String string) {
        this.cuht = string;
        for (int i = 0; i < this.cuhq.size(); ++i) {
            ((lfp)this.cuhq.get(i)).bgn(((String)this.cuhr.get(i)).equals(string));
        }
        this.yhi();
    }

    private void yhi() {
        String string;
        boolean bl;
        String string2 = null;
        if (this.cuhs > 0 && this.cuht != null) {
            string2 = cuhe.equals(this.cuht) ? res.evp(this.cuhs) : this.cuht;
        }
        boolean bl2 = bl = res.cil(string2) && !res.cio(string2);
        if (bl) {
            this.cuhi.bdx(sbz.cgy("cosmetic_mount_preview_missing"));
        } else {
            this.cuhi.bdx(this.yhj());
        }
        String string3 = string = res.cil(string2) && !bl ? res.cin(string2) : cuhe;
        if (string.equals(this.cuhu)) {
            return;
        }
        this.cuhu = string;
        this.cuhh.aag(string.length() == 0 ? nkh.btxu : new nkh(new SFSize(512, 512), string, true));
    }

    private String yhj() {
        if (this.cuhs <= 0 || this.cuht == null) {
            return cuhe;
        }
        int[] nArray = res.acr(this.cuhs, cuhe.equals(this.cuht) ? null : this.cuht);
        if (nArray.length < 2) {
            return cuhe;
        }
        int[] nArray2 = new int[nArray.length - 1];
        System.arraycopy(nArray, 1, nArray2, 0, nArray2.length);
        String string = sbz.aem(nArray2);
        return string.length() == 0 ? cuhe : new nmd("cosmetic_mount_family_note", new nlg[]{new nly(string)}).fjh();
    }

    private static void aab(laz laz2) {
        ArrayList arrayList = new ArrayList(laz2.oxp());
        for (SFComponent sFComponent : arrayList) {
            sFComponent.ous();
        }
    }
}

