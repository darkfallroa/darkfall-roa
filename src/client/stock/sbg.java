// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.pvemastery.SFPveMasteryConfig;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class sbg {
    final int ctyw;
    final kvo ctyx;
    final kvo ctyy;
    final SFComponentText ctyz;
    final SFComponentText ctza;
    final sbf ctzb;
    final sbf[] ctzc = new sbf[5];
    String chvj;
    final /* synthetic */ sbc ctzd;

    sbg(sbc sbc2, SFGuiDarkfall sFGuiDarkfall, int n, int n2) {
        this.ctzd = sbc2;
        this.ctyw = n;
        this.ctyx = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(22, n2), new SFSize(1036, 64), sFGuiDarkfall.annr.awhl);
        sbc2.aal(this.ctyx);
        this.ctyx.abw(qto.cmar);
        this.ctyy = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(32, n2 + 10), new SFSize(44, 44), nkh.btxu);
        sbc2.aal(this.ctyy);
        this.ctyz = new SFComponentText(sFGuiDarkfall, null, new SFPoint(88, n2 + 12), new SFSize(250, 16), sFGuiDarkfall.awvw, "");
        sbc2.aal(this.ctyz);
        this.ctza = new SFComponentText(sFGuiDarkfall, null, new SFPoint(88, n2 + 12 + 16 + 4), new SFSize(250, 16), sFGuiDarkfall.awvu, "");
        sbc2.aal(this.ctza);
        this.ctzb = new sbf(sbc2, sFGuiDarkfall, n, -1, new SFPoint(346, n2 + 6), 112);
        sbc2.aal(this.ctzb);
        for (int i = 0; i < this.ctzc.length; ++i) {
            this.ctzc[i] = new sbf(sbc2, sFGuiDarkfall, n, i, new SFPoint(470 + i * 118, n2 + 6), 112);
            sbc2.aal(this.ctzc[i]);
        }
    }

    void bzh(boolean bl) {
        this.ctyx.bew(!bl);
        this.ctyy.bew(!bl);
        this.ctyz.bew(!bl);
        this.ctza.bew(!bl);
        this.ctzb.bew(!bl);
        for (int i = 0; i < this.ctzc.length; ++i) {
            this.ctzc[i].bew(!bl);
        }
    }

    void aac(SFPveMasteryConfig sFPveMasteryConfig, String string) {
        String string2;
        qsx qsx2;
        boolean bl = this.ctyw == 5;
        qsx qsx3 = qsx2 = bl ? null : this.aai(sFPveMasteryConfig);
        String string3 = bl ? qto.enm(this.ctzd.crlm) : (string2 = qsx2 != null ? qsx2.vjb() : null);
        if (string2 != null && string2.length() > 0 && !string2.equals(this.chvj)) {
            this.ctyy.aag(new nkh(sbc.cek(string2), string2, true));
            this.chvj = string2;
        }
        String string4 = bl ? hhp.akxx.ayf(qsz.els(this.ctzd.crlm)) : (qsx2 != null ? qto.aej(qsx2.vvb(), qsx2.getName()) : "");
        this.ctyz.bdx(this.ctyw == 4 ? hhp.akxx.aaa("mastery_rank_tab_capstone_name", new String[]{string4}) : string4);
        int n = qsz.abu(this.ctzd.crlm, this.ctyw, this.ctzd.aamw);
        int n2 = qsz.aaw(string, this.ctzd.crlm, this.ctyw);
        int n3 = qsz.aad(this.ctzd.crlm, this.ctyw, this.ctzd.aamw, string);
        boolean bl2 = n != -1;
        this.ctyy.abw(bl2 ? qto.cily : qto.cimb);
        if (!bl2) {
            this.ctza.bdx(hhp.akxx.aaa("mastery_rank_tab_state_locked", new String[]{String.valueOf(qsz.abv(this.ctzd.crlm, this.ctyw, 0))}));
        } else if (n2 == -1) {
            this.ctza.bdx(hhp.akxx.aaa("mastery_rank_tab_state_top", new String[]{sbc.arc(this.ctyw, n3)}));
        } else {
            this.ctza.bdx(hhp.akxx.aaa("mastery_rank_tab_state_chosen", new String[]{sbc.arc(this.ctyw, n3), sbc.arc(this.ctyw, n)}));
        }
        this.ctzb.aab(hhp.akxx.ayf("mastery_rank_tab_highest"), hhp.akxx.ayf("mastery_rank_tab_highest_hint"), "", sbh.aab(this.ctzd.crlm, this.ctyw, this.ctzd.aamw, this.ctzd.cfak), bl2 && n2 == -1);
        for (int i = 0; i < this.ctzc.length; ++i) {
            int n4 = qsz.abv(this.ctzd.crlm, this.ctyw, i);
            this.ctzc[i].bew(n4 < 0);
            if (n4 < 0) continue;
            boolean bl3 = bl2 && i <= n;
            this.ctzc[i].aab(sbc.arc(this.ctyw, i), sbc.aad(sFPveMasteryConfig, this.ctyw, i), bl3 ? "" : nfb.ciqf.aad(new nls(n4)).fjh(), sbh.aab(this.ctzd.crlm, this.ctyw, i, this.ctzd.aamw, this.ctzd.cfak), bl2 && i == n3);
        }
    }

    private qsx aai(SFPveMasteryConfig sFPveMasteryConfig) {
        qsx[] qsxArray = sFPveMasteryConfig.getAlterations(this.ctzd.crlm);
        for (int i = 0; qsxArray != null && i < qsxArray.length; ++i) {
            if (qsxArray[i] == null || qsxArray[i].vjd() != this.ctyw) continue;
            return qsxArray[i];
        }
        return null;
    }
}

