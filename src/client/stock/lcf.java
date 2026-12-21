// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanActivitySchedule;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lcf
extends kgd {
    private static final int cxbv = 22;
    private static final int cxbw = 24;
    private static final int cxbx = 150;
    private static final int cxby = 28;
    private static final int cxbz = 52;
    private static final nkh cxca = new nkh(32, 32, "gui/test_32x32_bright_white.dds", true, true);
    private final ndk bbhv = new lcg(this);
    private final ndk cxcb = new lch(this);
    private final SFGuiDarkfall cxcc;
    private final SFComponentText cxcd;
    private final SFComponentText cxce;
    private final SFComponentText cxcf;
    private final SFComponentText bbia;
    private final SFComponentText cxcg;
    private final SFComponentText cxch;
    private final SFComponentText cxci;
    private final SFComponentText cxcj;
    private final SFComponentText bbhy;
    private final SFComponentText cxck;
    private final SFComponentText cxcl;
    private final SFComponentText cxcm;
    private final SFComponentText cxcn;
    private final SFComponentText bbid;
    private final ldc cxco;
    private final ldc cxcp;
    private final sjm cxcq;
    final lfp bbig;
    private kvo[] cxcr = new kvo[0];
    boolean bber;
    boolean cmmj;

    public lcf(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.cxcc = sFGuiDarkfall;
        sFGuiDarkfall.mfz().aofz.ocu();
        kwy kwy2 = this.aac(sFGuiDarkfall.awtk.awin, sjj.cwbz);
        kwy kwy3 = this.aac(sFGuiDarkfall.awtk.awiq, sjj.cwby);
        kwy kwy4 = this.aac(sFGuiDarkfall.awtk.awin, sjj.cwca);
        kwz kwz2 = new kwz(sFGuiDarkfall.awtk.awin, sjj.cwcc, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.cxcd = this.aaa(kwy2, (sjm.yoz() ? nfb.cxwy : nfb.cxxl).fjh());
        kwy kwy5 = this.aac(sFGuiDarkfall.awtk.awin, sjj.cwce);
        this.cxce = this.aaa(kwy3, nfb.cxxm.fjh());
        this.cxcf = this.aaa(kwz2, nfb.cxxn.fjh());
        this.bbia = this.aaa(kwy4, nfb.cxxo.fjh());
        this.cxco = this.yqx();
        this.cxcg = this.aaa(this.aac(sFGuiDarkfall.awtk.awit, sjj.cwdd), "");
        this.cxch = this.aaa(kwy5, "");
        this.cxci = this.aaa(kwy3, nfb.cxxp.fjh());
        this.cxcj = this.aaa(kwz2, nfb.cxxq.fjh());
        this.bbhy = this.aaa(kwy4, nfb.cxxr.fjh());
        this.cxcp = this.yqx();
        this.cxck = this.aaa(this.aac(sFGuiDarkfall.awtk.awit, sjj.cwde), "");
        this.cxcl = this.aaa(kwy5, "");
        this.cxcm = this.aaa(kwy3, nfb.cxxs.fjh());
        this.cxcq = new sjm(sFGuiDarkfall, "activity schedule preview", SFPoint.ZERO, Math.max(400, sFSize.W - lcf.fry(sFSize.W) - 22), true);
        this.aal(this.cxcq);
        this.cxcn = this.aaa(this.aac(sFGuiDarkfall.awtk.awit, sjj.cwby), nfb.cxxt.fjh());
        this.bbid = this.aaa(kwz2, nfb.bsgj.aad(new nly(String.format("%,d", 10000))).fjh());
        this.bbig = new lfp((kbr)sFGuiDarkfall, "accept button", SFPoint.ZERO, new SFSize(130, 32), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cxxu.fjh());
        this.bbig.pti().aaa(true, new lci(this));
        this.bbig.bga(true);
        this.aal(this.bbig);
        this.yqy();
        this.psw();
        this.ptg();
    }

    private kwy aac(kbp kbp2, SFColorRGBA sFColorRGBA) {
        return new kxa(kbp2, sFColorRGBA, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    }

    private SFComponentText aaa(kwy kwy2, String string) {
        SFComponentText sFComponentText = new SFComponentText(this.cxcc, null, SFPoint.ZERO, new SFSize(10, 10), kwy2, string);
        this.aal(sFComponentText);
        return sFComponentText;
    }

    private ldc yqx() {
        lda lda2 = new lda(this.cxcc.awyn, this.cxcc.awyr, this.cxcc.awut, new kxa(this.cxcc.awtk.awin, sjj.cwca, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE), this.cxcc.awtk.awsk, this.cxcc.axcd, this.cxcc.axad, this.cxcc.awtk.awki);
        ldc ldc2 = new ldc(this.cxcc, null, SFPoint.ZERO, new SFSize(150, 28), lda2, this.cxcc.axcj, 150, this.cxcb);
        for (int i = 0; i < 24; ++i) {
            ldc2.bbll.bef(SFClanActivitySchedule.exc(i));
        }
        this.aal(ldc2);
        return ldc2;
    }

    private static int frw(int n) {
        return n < 0 ? 0 : n % 24;
    }

    private int aaa(ldc ldc2) {
        int n = ldc2.bbks.pca();
        return n < 0 ? 0 : n;
    }

    private void yqy() {
        this.cmmj = true;
        try {
            this.cxcp.bbks.dem(lcf.frw(this.cxcc.mfz().aofz.oam().oez()));
            this.cxco.bbks.dem(lcf.frw(this.cxcc.mfz().aofz.oam().efk()));
        }
        finally {
            this.cmmj = false;
        }
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bal(true);
    }

    @Override
    public void cne() {
        super.cne();
        this.bal(false);
    }

    @Override
    public SFSize aad(SFSize sFSize) {
        this.psw();
        return super.aad(sFSize);
    }

    private static int frx(int n) {
        return Math.max(300, (int)((double)n * 0.36));
    }

    private static int fry(int n) {
        return 22 + lcf.frx(n) + 24;
    }

    private void psw() {
        int n = this.ovl().W;
        int n2 = this.ovl().H;
        int n3 = lcf.frx(n);
        int n4 = 22;
        this.aaa(this.cxcd, 22, 12, n - 44, 18);
        int n5 = 44;
        this.aaa(this.cxce, 22, n5, n3, 20);
        int n6 = this.aab(this.cxcf, n3);
        this.aaa(this.cxcf, 22, n5 += 22, n3, n6);
        this.aaa(this.bbia, 22, n5 += n6 + 8, n3, 20);
        this.cxco.ahl(22, n5 += 24);
        n5 += 34;
        int n7 = n5 = this.aaa(this.cxcg, this.cxch, 22, n5, n3) + 14;
        this.aaa(this.cxci, 22, n5 += 14, n3, 20);
        n6 = this.aab(this.cxcj, n3);
        this.aaa(this.cxcj, 22, n5 += 22, n3, n6);
        this.aaa(this.bbhy, 22, n5 += n6 + 8, n3, 20);
        this.cxcp.ahl(22, n5 += 24);
        this.aaa(this.cxck, this.cxcl, 22, n5 += 34, n3);
        int n8 = lcf.fry(n);
        this.aaa(this.cxcm, n8, 44, n - n8 - 22, 20);
        this.cxcq.ahl(n8, 72);
        int n9 = n2 - 52;
        this.aaa(this.cxcn, 22, n9 + 6, 160, 20);
        this.aaa(this.bbid, 192, n9 + 6, n - 22 - 170 - 150 - 22, 42);
        this.bbig.ahl(n - 22 - this.bbig.ovt(), n9 + 10);
        for (kvo kvo2 : this.cxcr) {
            kvo2.ous();
        }
        this.cxcr = new kvo[]{this.abs(22, 36, n - 44, 1), this.abs(22, n7, n3, 1), this.abs(n8 - 12, 44, 1, n9 - 54), this.abs(22, n9 - 2, n - 44, 1)};
    }

    private int aaa(SFComponentText sFComponentText, SFComponentText sFComponentText2, int n, int n2, int n3) {
        this.aaa(sFComponentText, n, n2, n3, 20);
        n2 += 20;
        boolean bl = sjm.yoz();
        sFComponentText2.bew(!bl);
        if (bl) {
            this.aaa(sFComponentText2, n, n2, n3, 18);
            n2 += 18;
        }
        return n2;
    }

    private int aab(SFComponentText sFComponentText, int n) {
        return Math.max(18, this.cxcc.aaa(this.cxcc.awtk.awin, sFComponentText.pqo(), true, n, false) + 2);
    }

    private void aaa(SFComponentText sFComponentText, int n, int n2, int n3, int n4) {
        sFComponentText.ahl(n, n2);
        sFComponentText.aak(new SFSize(Math.max(1, n3), Math.max(1, n4)));
    }

    private kvo abs(int n, int n2, int n3, int n4) {
        kvo kvo2 = new kvo((kbr)this.cxcc, null, new SFPoint(n, n2), new SFSize(Math.max(1, n3), Math.max(1, n4)), cxca);
        kvo2.abi((float)Math.max(1, n3) / 32.0f, (float)Math.max(1, n4) / 32.0f);
        kvo2.abw(sjj.cwbu);
        this.aal(kvo2);
        return kvo2;
    }

    void ptg() {
        int n = this.aaa(this.cxcp);
        int n2 = this.aaa(this.cxco);
        this.cxcq.ary(n, n2);
        this.cxcg.bdx(nfb.cxxv.aad(new nly(SFClanActivitySchedule.ana(n2, 6) + " UTC"), new nly(String.valueOf(6))).fjh());
        this.cxck.bdx(nfb.cxxv.aad(new nly(SFClanActivitySchedule.ana(n, 6) + " UTC"), new nly(String.valueOf(6))).fjh());
        this.cxch.bdx(nfb.cxwz.aad(new nly(sjm.arz(n2, 6))).fjh());
        this.cxcl.bdx(nfb.cxwz.aad(new nly(sjm.arz(n, 6))).fjh());
    }

    void por() {
        if (!this.bber) {
            return;
        }
        SFGuiManagerDarkfall sFGuiManagerDarkfall = this.cxcc.mfz();
        int n = this.aaa(this.cxcp);
        int n2 = this.aaa(this.cxco);
        if (n2 == n) {
            sFGuiManagerDarkfall.aaa(new nlg[]{nfb.bsgp}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            return;
        }
        if (SFClanActivitySchedule.abr(n2, n, 7)) {
            sFGuiManagerDarkfall.aaa(new nlg[]{nfb.bsgn}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            return;
        }
        if (SFClanActivitySchedule.abr(n, n2, 7)) {
            sFGuiManagerDarkfall.aaa(new nlg[]{nfb.bsgo}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            return;
        }
        sFGuiManagerDarkfall.aad("clan_update_activity_start_timers " + n + " " + n2, null, "");
    }

    void pth() {
        this.yqy();
        this.bber = false;
        this.bbig.bga(true);
        this.ptg();
    }

    private void bal(boolean bl) {
        this.cxcc.mfz().aofz.oef().aaa(bl, this.bbhv);
    }
}

