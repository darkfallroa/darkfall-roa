// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qrf
extends kuh {
    private static final int cvsb = 6;
    private static final int cvsc = 16;
    private static final int chgm = 24;
    private static final int cvsd = 70;
    private static final int cvse = 20;
    private static final int cvsf = 52;
    private static final int cvsg = 72;
    private static final int cvsh = 6;
    private static final int chgg = 6;
    private final kvo cvsi;
    private final SFComponentText cvsj;
    private final SFComponentText chgr;
    private final SFComponentText cvsk;
    private final kvp cvsl;
    private final lfp chgs;
    private final lfp chgt;
    hue chgf;
    private boolean ckqy;
    private boolean ckqz;
    private int cnre;
    private int cnrg;
    private final kyo cvsm;
    private static final int cvsn = 18;
    private static final int cvso = 11;
    private final ndk chgu = new qrg(this);
    private final ndk chgv = new qrh(this);
    private static final String[] cvsp = new String[]{null, "berserker", "cutthroat", "vanguard", "elementalist", "oracle", "blightcaller", "deadeye"};
    private static final boolean[] cvsq = new boolean[]{false, true, true, true, false, true, false, true};

    public qrf(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.axar);
        this.cvsi = sie.aaa(sFGuiDarkfall, this, sjj.cwck);
        this.cvsi.bew(true);
        this.cvsj = sie.aaa(sFGuiDarkfall, this, sie.aac(sFGuiDarkfall, sjj.cwby), "");
        this.chgr = sie.aaa(sFGuiDarkfall, this, sie.aaz(sFGuiDarkfall), "");
        this.cvsk = sie.aaa(sFGuiDarkfall, this, sie.abf(sFGuiDarkfall), "");
        this.cvsl = new kvp(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(20, 20), nkh.btxu, "", sFGuiDarkfall.axba);
        this.aal(this.cvsl);
        this.cvsl.bew(true);
        this.cvsm = new kyo(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(18, 11), new kyp(new kbp("Arial", 8, 700, false), sjj.cwcb, sjj.cwcb.newShiftedBy(sFGuiDarkfall.awtk.awnm), SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.BOTTOM, false, new SFSize(1, 1)), "");
        this.aal(this.cvsm);
        this.cvsm.bew(true);
        this.chgs = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(72, 20), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cxzm.fjh());
        this.aal(this.chgs);
        this.chgs.pti().aaa(true, this.chgu);
        this.chgs.bew(true);
        this.chgt = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(52, 20), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cxzl.fjh());
        this.aal(this.chgt);
        this.chgt.pti().aaa(true, this.chgv);
        this.chgt.bew(true);
        this.mrg();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.mrg();
    }

    private void mrg() {
        int n = this.ovt();
        int n2 = this.ovu();
        int n3 = (n2 - 20) / 2;
        sie.aaa(this.cvsi, 0, 0, n, n2);
        this.cvsj.aaj(6, 0, 16, n2);
        int n4 = n - 6 - 72;
        int n5 = n4 - 6 - 52;
        this.chgs.ahl(n4, n3);
        this.chgt.ahl(n5, n3);
        boolean bl = !this.chgt.ovr() || !this.chgs.ovr();
        int n6 = (bl ? n5 : n - 6 + 6) - 6 - 20;
        this.cvsl.ahl(n6, (n2 - 20) / 2);
        this.cvsm.ahl(n6 + 20 - 18 + 4, (n2 - 20) / 2 + 20 - 11 + 3);
        int n7 = this.cvsk.pqo() == null || this.cvsk.pqo().isEmpty() ? 0 : 70;
        int n8 = n6 - (n7 == 0 ? 0 : 6 + n7);
        this.cvsk.aaj(n8, 0, Math.max(1, n7), n2);
        this.chgr.aaj(24, 0, Math.max(1, n8 - 6 - 24), n2);
    }

    public void aaa(hue hue2, boolean bl) {
        this.chgf = hue2;
        String string = hue2.aooe == null ? "" : hue2.aooe.fjh();
        this.chgr.bdx((String)(bl ? string + " " + nfb.cxzg.fjh() : string));
    }

    public void fqn(int n) {
        if (!qsz.elf(n)) {
            n = 0;
        }
        if (n == this.cnre) {
            return;
        }
        this.cnre = n;
        if (n == 0) {
            this.cvsl.bew(true);
            return;
        }
        String string = cvsp[n];
        boolean bl = cvsq[n];
        int n2 = bl ? 32 : 64;
        this.cvsl.aag(new nkh(n2, n2, "gui//resources//mastery_emblem_" + string + (bl ? "_32" : "") + ".dds"));
        this.cvsl.abi(20.0f / (float)n2, 20.0f / (float)n2);
        this.cvsl.bew(false);
        this.ynh();
    }

    public void fqo(int n) {
        if (n == this.cnrg) {
            return;
        }
        this.cnrg = n;
        this.ynh();
    }

    private void ynh() {
        boolean bl = this.cnre != 0 && this.cnrg > 0;
        this.cvsm.bew(!bl);
        this.cvsm.bdy(bl ? String.valueOf(this.cnrg) : "");
        if (this.cnre == 0) {
            return;
        }
        String string = hhp.akxx.ayf(qsz.elj(this.cnre));
        this.cvsl.aab(bl ? nfb.cycs.aad(new nly(string), new nls(this.cnrg)).fjh() : string, ((SFGuiDarkfall)this.axfv).axba);
    }

    public void btq(boolean bl) {
        this.ckqy = bl;
        this.cvsi.bew(!bl);
        this.yni();
    }

    public void bux(boolean bl) {
        this.ckqz = bl;
        this.yni();
    }

    private void yni() {
        this.cvsj.bdx((this.ckqy ? "*" : "") + (this.ckqz ? ">" : ""));
    }

    public void cdx(String string) {
        this.cvsk.bdx(string == null ? "" : string);
        this.mrg();
    }

    public void btt(boolean bl) {
        this.chgs.bew(!bl);
        this.mrg();
    }

    public void btu(boolean bl) {
        this.chgt.bew(!bl);
        this.mrg();
    }

    public void clear() {
        this.chgf = null;
        this.ckqy = false;
        this.ckqz = false;
        this.cnre = 0;
        this.cnrg = 0;
        this.cvsl.bew(true);
        this.cvsm.bew(true);
        this.chgr.bdx("");
        this.cvsj.bdx("");
        this.cvsk.bdx("");
        this.cvsi.bew(true);
        this.chgs.bew(true);
        this.chgt.bew(true);
        this.mrg();
    }

    public hue vhl() {
        return this.chgf;
    }

    SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }
}

