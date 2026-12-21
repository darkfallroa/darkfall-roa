// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qge
extends kgd
implements qgd {
    private static final int cenh = 0;
    private static final int ceni = 1;
    private final SFGuiDarkfall cenj;
    final qgt cenk;
    private final lfp cenl;
    private final SFComponentText cenm;
    private final lfp cenn;
    private final lfp ayzi;
    private final SFComponentText ceno;
    private final SFComponentText cenp;
    private final lev cenq;
    private final laz cenr;
    private final List cens = new ArrayList();
    int aamw = 0;
    private String cent = null;
    int assh = 0;
    int cenu = 1;
    private static final int cenv = 16;
    private static final int cenw = 28;
    private static final int cenx = 8;
    private static final int ceny = 22;
    private static final int cenz = 6;
    private static final int ceoa = 8;
    private static final int ceob = 80;
    private static final int ceoc = 90;
    private static final int ceod = 140;
    private final kwy ceoe = new kwz(new kbp("Arial", 10, 400, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy ceof = new kwz(new kbp("Arial", 11, 600, false), jze.awkw, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final qgk ceog = new qgf(this);
    private final ndk ceoh = new qgg(this);
    private final ndk ceoi = new qgh(this);
    private final ndk ceoj = new qgi(this);

    public qge(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.cenj = sFGuiDarkfall;
        this.cenk = new qgt();
        int n = Math.max(0, this.ovt() - 32);
        int n2 = 4;
        this.cenl = new lfp((kbr)sFGuiDarkfall, "Crafting back", new SFPoint(16, n2), new SFSize(80, 22), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.ceto.fjh());
        this.aal(this.cenl);
        int n3 = 104;
        this.cenm = new SFComponentText(sFGuiDarkfall, "Crafting drill header", new SFPoint(n3, n2), new SFSize(Math.max(0, n - 80 - 8), 28), sFGuiDarkfall.aaa(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false), nfb.cetj.fjh());
        this.aal(this.cenm);
        this.cenn = new lfp((kbr)sFGuiDarkfall, "Crafting drill prev", new SFPoint(16, n2 += 34), new SFSize(90, 22), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.ceua.fjh());
        this.aal(this.cenn);
        this.ceno = new SFComponentText(sFGuiDarkfall, "Crafting drill page", new SFPoint(114, n2), new SFSize(140, 22), this.ceof, "");
        this.aal(this.ceno);
        this.ayzi = new lfp((kbr)sFGuiDarkfall, "Crafting drill next", new SFPoint(262, n2), new SFSize(90, 22), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.ceub.fjh());
        this.aal(this.ayzi);
        this.cenp = new SFComponentText(sFGuiDarkfall, "Crafting drill status", new SFPoint(16, n2 += 28), new SFSize(n, 22), this.ceoe, "");
        this.aal(this.cenp);
        int n4 = n2 += 28;
        int n5 = Math.max(0, this.ovu() - n4);
        SFSize sFSize2 = new SFSize(this.ovt(), n5);
        this.cenq = new lev(sFGuiDarkfall, null, new SFPoint(0, n4), sFSize2, sFGuiDarkfall.axad, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.IfNeeded);
        this.cenq.aaa(sFGuiDarkfall.awyn);
        this.aal(this.cenq);
        SFSize sFSize3 = new SFSize(Math.max(0, sFSize2.W - 25), Math.max(0, sFSize2.H - 25));
        this.cenr = new laz(sFGuiDarkfall, null, SFPoint.ZERO, sFSize3, sFGuiDarkfall.axac);
        this.cenq.pvk().ouf().aaa(this.cenr);
        this.cenl.pti().aaa(true, this.ceoh);
        this.cenn.pti().aaa(true, this.ceoi);
        this.ayzi.pti().aaa(true, this.ceoj);
        this.cenk.aaa(this);
        this.uwt();
    }

    public void uwp() {
        this.cenk.initialize();
    }

    public void uwq() {
        this.cenk.abg();
    }

    public void ffo() {
        this.aamw = 0;
        this.cent = null;
        this.assh = 0;
        this.uwt();
        this.cenk.eip(11);
    }

    void cby(String string) {
        this.aamw = 1;
        this.cent = string;
        this.assh = 0;
        this.cenm.bdx(this.cca(string));
        this.uwt();
        this.cenk.aci(10, string);
    }

    void uwr() {
        this.aamw = 0;
        this.cent = null;
        this.assh = 0;
        this.cenm.bdx(nfb.cetj.fjh());
        this.uwt();
        this.cenk.eip(11);
    }

    private int uws() {
        return this.aamw == 1 ? 10 : 11;
    }

    @Override
    public void aac(qdy qdy2) {
        boolean bl;
        if (qdy2 == null || qdy2.cear != this.uws()) {
            return;
        }
        this.assh = qdy2.ceaw;
        this.cenu = qdy2.uud();
        int n = Math.max(0, this.cenr.ovt() - 32);
        int n2 = 218;
        int n3 = Math.max(1, n / n2);
        boolean bl2 = this.aamw == 0;
        boolean bl3 = bl = this.aamw == 0;
        if (qdy2.ceat.length == 0) {
            this.uwu();
            this.cenp.bdx(nfb.ceuc.fjh());
            this.ehs(46);
            this.uwt();
            return;
        }
        this.cenp.bdx("");
        this.eii(qdy2.ceat.length);
        int n4 = 6;
        for (int i = 0; i < this.cens.size(); ++i) {
            qgj qgj2 = (qgj)this.cens.get(i);
            if (i < qdy2.ceat.length) {
                String string = qdy2.ceat[i].length > 0 ? qdy2.ceat[i][0] : "";
                int n5 = this.ccd(qdy2.ceat[i].length > 1 ? qdy2.ceat[i][1] : "0");
                String string2 = bl ? this.cca(string) : this.cbz(string);
                nkh nkh2 = bl ? this.ccb(string) : this.ccc(string);
                qgj2.aaa(string, string2, n5, nkh2, bl2 ? this.ceog : null);
                int n6 = i % n3;
                int n7 = i / n3;
                qgj2.ddu(16 + n6 * n2);
                qgj2.ddv(6 + n7 * 48);
                n4 = 6 + (n7 + 1) * 48;
                continue;
            }
            qgj2.pex();
        }
        this.ehs(n4 + 6);
        this.uwt();
    }

    private void uwt() {
        this.cenl.bew(this.aamw != 1);
        this.ceno.bdx(this.assh + 1 + " / " + Math.max(1, this.cenu));
        this.cenn.bga(this.assh <= 0);
        this.ayzi.bga(this.assh + 1 >= this.cenu);
    }

    private void eii(int n) {
        while (this.cens.size() < n) {
            qgj qgj2 = new qgj(this.cenj, SFPoint.ZERO);
            this.cenr.aal(qgj2);
            this.cens.add(qgj2);
        }
    }

    private void uwu() {
        for (int i = 0; i < this.cens.size(); ++i) {
            ((qgj)this.cens.get(i)).pex();
        }
    }

    private void ehs(int n) {
        if (this.cenq == null || this.cenr == null) {
            return;
        }
        int n2 = Math.max(this.cenq.ovu() - 25, n);
        this.cenr.aak(new SFSize(this.cenr.ovt(), n2));
    }

    private String cbz(String string) {
        String string2 = SFResourceConstants.aqc(string);
        return string2 == null ? (string == null ? "" : string) : string2;
    }

    private String cca(String string) {
        String string2;
        int n = SFSkillConstants.aqr(string);
        if (n > 0 && (string2 = SFSkillConstants.bwo(n)) != null && string2.length() > 0) {
            return string2;
        }
        return string == null ? "" : string.replace("s_", "");
    }

    private nkh ccb(String string) {
        int n = SFSkillConstants.aqr(string);
        if (n <= 0) {
            return null;
        }
        ngx ngx2 = SFGamelogicInfo.sbz().dxj(n);
        if (!(ngx2 instanceof njq)) {
            return null;
        }
        nkh nkh2 = ((njq)ngx2).fja();
        if (nkh2 == null || nkh2.btxv == null) {
            return null;
        }
        return new nkh(nkh2.btxx, nkh2.btxv, true);
    }

    private nkh ccc(String string) {
        if (string == null || string.length() == 0) {
            return null;
        }
        int n = SFGamelogicInfo.sby().arm(string);
        if (n < 0) {
            return null;
        }
        ngx ngx2 = SFGamelogicInfo.sby().dxj(n);
        if (!(ngx2 instanceof njb)) {
            return null;
        }
        nkh nkh2 = ((njb)ngx2).fja();
        if (nkh2 == null || nkh2.btxv == null) {
            return null;
        }
        return new nkh(nkh2.btxx, nkh2.btxv, true);
    }

    private int ccd(String string) {
        try {
            return (int)Float.parseFloat(string.trim());
        }
        catch (NumberFormatException numberFormatException) {
            return 0;
        }
    }

    @Override
    public void cne() {
        super.cne();
        if (this.cenl != null) {
            this.cenl.pti().aaa(false, this.ceoh);
        }
        if (this.cenn != null) {
            this.cenn.pti().aaa(false, this.ceoi);
        }
        if (this.ayzi != null) {
            this.ayzi.pti().aaa(false, this.ceoj);
        }
    }
}

