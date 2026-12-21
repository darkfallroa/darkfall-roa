// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class klo
extends kgd {
    private static final int cfxf = 41;
    private static final int cfxg = 28;
    private static final int azaj = 30;
    private static final float cfxh = 0.72f;
    private static final int cfxi = 8;
    private static final int cfxj = 240;
    final SFGuiDarkfall azao;
    final SFManagerForCharacter azap;
    private final boolean azaq;
    static final kuw cfxk = new kuw(nfb.bqla);
    private static final kuw cfxl = new kuw(nfb.bqlb);
    final kwy cfxm = new kwz(new kbp("Arial", 9, 800, false), sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    private final kwy cfxn = new kwz(new kbp("Arial", 11, 800, false), sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    private final kwy cfxo = new kwz(new kbp("Arial", 9, 800, false), sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
    private kkc azas;
    private SFComponentText cfsz;
    kgb cfxp;
    kgb cfxq;
    private lfp azav;
    private int cfxr = 400;
    private qmr cfxs;
    private lev cfxt;
    private laz cfxu;
    private SFComponentText azaz;
    private kay cfxv;
    private SFComponentText cfxw;
    private kay cfxx;
    private final List azba = new ArrayList();
    private String cfxy;
    private String cfxz;
    private boolean cfya = false;
    private int cfyb = 0;
    private final ndk azbb = new klp(this);
    private final ndk azbc = new klq(this);
    private final ndk azbd = new klr(this);

    public klo(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.azao = sFGuiDarkfall;
        this.azap = sFGuiDarkfall.mfz().aofz;
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.azap.obd());
        this.azaq = sFClanAccessLevelType != null && sFClanAccessLevelType.canRemoveBannedPlayer();
        this.aay(sFSize);
        this.aaz(sFSize);
        this.aba(sFSize);
        this.abb(sFSize);
    }

    private void aay(SFSize sFSize) {
        this.azas = new kkc(this.azao, "banned bar", SFPoint.ZERO, new SFSize(sFSize.W, 41), nfb.cgqk);
        this.aal(this.azas);
        this.cfsz = new SFComponentText(this.azao, "text", new SFPoint(210, 10), new SFSize(200, 24), this.cfxm, "");
        this.azas.aal(this.cfsz);
        if (this.azaq) {
            this.cfxp = new kgb(this.azao, "banned first", new SFPoint(sFSize.W - 330, 6), new SFSize(105, 28), 32);
            this.cfxp.aaj(nfb.cgqo);
            this.azas.aal(this.cfxp);
            this.cfxq = new kgb(this.azao, "banned last", new SFPoint(sFSize.W - 220, 6), new SFSize(105, 28), 32);
            this.cfxq.aaj(nfb.cgqp);
            this.azas.aal(this.cfxq);
            this.azav = new lfp((kbr)this.azao, "banned add", new SFPoint(sFSize.W - 110, 6), new SFSize(100, 28), SFControlButton$Mode.Click, this.azao.awyx, nfb.bsfl.fjh());
            this.azas.aal(this.azav);
        }
    }

    private void aaz(SFSize sFSize) {
        this.cfxs = new qmr(this, this.azao, "banned header", new SFPoint(0, 41), new SFSize(sFSize.W, 28));
        this.aal(this.cfxs);
        this.cfxt = new lev(this.azao, "banned viewport", new SFPoint(0, 69), new SFSize(sFSize.W, sFSize.H - 41 - 28), this.azao.axad, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.IfNeeded);
        this.aal(this.cfxt);
        this.cfxu = new laz(this.azao, "banned workspace", new SFPoint(1, 1), new SFSize(0, 0), this.azao.axac);
        this.cfxt.pvk().ouf().aaa(this.cfxu);
        this.azaz = new SFComponentText(this.azao, "text", new SFPoint(0, 81), new SFSize(sFSize.W, 30), this.azao.awwd, nfb.bsfn.fjh());
        this.aal(this.azaz);
        this.azaz.bew(true);
    }

    private void aba(SFSize sFSize) {
        this.cfxv = new kay(this.azao, "banned detail panel", new SFPoint(0, 0), new SFSize(1, 1));
        this.aal(this.cfxv);
        kvo kvo2 = new kvo((kbr)this.azao, "background sprite", SFPoint.ZERO, new SFSize(1, 1), this.azao.annr.awhl);
        this.cfxv.aal(kvo2);
        kvo2.abw(new SFColorRGBA(new Color(0, 0, 0, 90)));
        this.cfxw = new SFComponentText(this.azao, "text", new SFPoint(10, 20), new SFSize(1, 60), this.cfxo, nfb.cgqe.fjh());
        this.cfxv.aal(this.cfxw);
        this.cfxx = new kay(this.azao, "banned detail content", new SFPoint(0, 0), new SFSize(1, 1));
        this.cfxv.aal(this.cfxx);
        this.cfxx.bew(true);
    }

    private void abb(SFSize sFSize) {
        int n = (int)((float)sFSize.W * 0.72f);
        int n2 = Math.max(240, sFSize.W - n - 8);
        this.cfxr = n = sFSize.W - n2 - 8;
        if (this.azas != null) {
            this.azas.ddw(sFSize.W);
        }
        int n3 = sFSize.W;
        if (this.azav != null) {
            this.azav.ddu(n3 - 110);
        }
        if (this.cfxq != null) {
            this.cfxq.ddu(n3 - 220);
        }
        if (this.cfxp != null) {
            this.cfxp.ddu(n3 - 330);
        }
        if (this.cfxs != null) {
            this.cfxs.ejs(n);
        }
        if (this.cfxt != null) {
            this.cfxt.aak(new SFSize(n, sFSize.H - 41 - 28));
        }
        if (this.azaz != null) {
            this.azaz.ddw(n);
        }
        if (this.cfxv != null) {
            this.cfxv.ahl(n + 8, 41);
            this.cfxv.aak(new SFSize(n2, sFSize.H - 41));
            for (SFComponent sFComponent : this.cfxv.oxp()) {
                if (!(sFComponent instanceof kvo)) continue;
                ((kvo)sFComponent).aak(this.cfxv.ovl());
            }
            if (this.cfxw != null) {
                this.cfxw.ddw(n2 - 20);
            }
            if (this.cfxx != null) {
                this.cfxx.aak(new SFSize(n2, this.cfxv.ovu()));
            }
        }
        this.pjb();
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bal(true);
        this.azap.odm();
        this.pjb();
    }

    public void vck() {
        this.azap.odm();
    }

    @Override
    public void cne() {
        this.bal(false);
        super.cne();
    }

    @Override
    public void lzw() {
        super.lzw();
        SFSize sFSize = this.azao.anrq.mfl().ovl();
        sFSize = sFSize.aav(this.azao.anoz.aorp.axdw.axud.piq());
        SFSize sFSize2 = new SFSize(sFSize.W, sFSize.H - 34 - 48);
        this.abb(sFSize2);
    }

    void pjb() {
        int n;
        SFGUID[] sFGUIDArray = this.azap.odo();
        String[] stringArray = this.azap.odp();
        String[] stringArray2 = this.azap.odq();
        int n2 = sFGUIDArray != null ? sFGUIDArray.length : 0;
        String string = this.azas != null && this.azas.getText() != null ? this.azas.getText().trim().toLowerCase() : "";
        this.cfsz.bdx(n2 + " " + nfb.bsfi.fjh());
        int n3 = 0;
        boolean bl = false;
        for (n = 0; n < n2; ++n) {
            String string2;
            String string3 = stringArray != null && n < stringArray.length && stringArray[n] != null ? stringArray[n] : "";
            String string4 = string2 = stringArray2 != null && n < stringArray2.length && stringArray2[n] != null ? stringArray2[n] : "";
            if (string.length() > 0 && !string3.toLowerCase().contains(string) && !string2.toLowerCase().contains(string)) continue;
            kls kls2 = this.dfr(n3);
            kls2.ejs(this.cfxr);
            kls2.abz(string3, string2);
            kls2.ddv(n3 * 30);
            kls2.bew(false);
            kls2.aap(this.cfya && klo.aaf(string3, string2, this.cfxy, this.cfxz));
            if (this.cfya && klo.aaf(string3, string2, this.cfxy, this.cfxz)) {
                bl = true;
            }
            ++n3;
        }
        for (n = n3; n < this.azba.size(); ++n) {
            ((kls)this.azba.get(n)).bew(true);
        }
        this.cfyb = n3;
        this.azaz.bew(n3 != 0);
        this.cfxu.ddx(Math.max(1, n3 * 30 + 4));
        this.cfxu.ddw(this.cfxr);
        if (this.cfya && !bl) {
            this.cfya = false;
            this.cfxy = null;
            this.cfxz = null;
        }
        this.vcl();
    }

    private static boolean aaf(String string, String string2, String string3, String string4) {
        return string != null && string2 != null && string.equals(string3) && string2.equals(string4);
    }

    private kls dfr(int n) {
        while (this.azba.size() <= n) {
            kls kls2 = new kls(this, this.azao, "banned row " + this.azba.size(), new SFPoint(0, this.azba.size() * 30), new SFSize(this.cfxr, 30));
            this.cfxu.aal(kls2);
            this.azba.add(kls2);
        }
        return (kls)this.azba.get(n);
    }

    void aed(String string, String string2) {
        this.cfya = string != null;
        this.cfxy = string;
        this.cfxz = string2;
        for (kls kls2 : this.azba) {
            kls2.aap(this.cfya && klo.aaf(kls2.edl, kls2.edm, this.cfxy, this.cfxz));
        }
        this.vcl();
    }

    private void vcl() {
        Object object2;
        for (Object object2 : new ArrayList(this.cfxx.oxp())) {
            ((SFComponent)object2).ous();
        }
        if (!this.cfya) {
            this.cfxw.bdx(this.cfyb == 0 ? "" : nfb.cgqn.fjh());
            this.cfxw.bew(this.cfyb == 0);
            this.cfxx.bew(true);
            return;
        }
        this.cfxw.bew(true);
        this.cfxx.bew(false);
        int n = this.cfxx.ovt();
        object2 = (this.cfxy + " " + this.cfxz).trim();
        if (((String)object2).isEmpty()) {
            object2 = "(unknown)";
        }
        SFComponentText sFComponentText = new SFComponentText(this.azao, "text", new SFPoint(10, 10), new SFSize(n - 20, 26), this.cfxn, (String)object2);
        this.cfxx.aal(sFComponentText);
        if (this.azaq) {
            String string = this.cfxy;
            String string2 = this.cfxz;
            lfp lfp2 = new lfp((kbr)this.azao, "banned unban", new SFPoint(14, 50), new SFSize(n - 28, 28), SFControlButton$Mode.Click, this.azao.awyx, nfb.bsfm.fjh());
            this.cfxx.aal(lfp2);
            lfp2.pti().aaa(true, new qmp(this, string, string2));
        }
    }

    void pjc() {
        kdw[] kdwArray;
        if (this.cfxp == null || this.cfxq == null) {
            return;
        }
        String string = this.cfxp.getText();
        String string2 = this.cfxq.getText();
        if (string.trim().isEmpty() && string2.trim().isEmpty()) {
            return;
        }
        nly nly2 = new nly(string);
        nly nly3 = new nly(string2);
        String string3 = nfb.cgtv.aad(nly2, nly3).fjh();
        kdwArray = new kdw[]{this.azao.aaa(nfb.cgtu.fjh(), string3, new kuw[]{cfxk, cfxl}, null, cfxk, cfxl, new qmq(this, kdwArray, string, string2))};
    }

    private void bal(boolean bl) {
        this.azap.odn().aaa(bl, this.azbb);
        this.azas.pen().aaa(bl, this.azbd);
        if (this.azav != null) {
            this.azav.pti().aaa(bl, this.azbc);
        }
    }
}

