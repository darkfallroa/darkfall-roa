// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ryw
extends kay {
    public static final SFSize ctie = new SFSize(400, 330);
    private static final int ctif = 65;
    private final SFGuiDarkfall ctig;
    private final let ctih;
    private final SFComponentText ctii;
    private final SFComponentText ctij;
    final lez ctik;
    private final lfp ctil;
    private final nkq ctim;
    String ctin;
    String ctio;
    boolean cnfx = false;
    private final sgf ctip = new ryx(this);
    private final ndk ctiq = new ryy(this);
    private final ndk ctir = new ryz(this);
    private final ndk ctis = new rza(this);
    private final ndk ctit = new rzb(this);

    public ryw(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint) {
        super(sFGuiDarkfall, null, sFPoint, ctie);
        this.ctig = sFGuiDarkfall;
        this.aal(new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, this.ovl(), new nkh(SFPoint.ZERO, ctie, "gui/background/background.dds")));
        this.aal(new SFComponentText(sFGuiDarkfall, null, new SFPoint(30, 30), new SFSize(340, 30), sFGuiDarkfall.awxj, nfb.cyim.fjh()));
        this.aal(new SFComponentText(sFGuiDarkfall, null, new SFPoint(40, 66), new SFSize(320, 48), sFGuiDarkfall.awts, nfb.cyin.fjh()));
        this.aal(new SFComponentText(sFGuiDarkfall, null, new SFPoint(40, 122), new SFSize(320, 18), sFGuiDarkfall.awvu, nfb.cyio.fjh()));
        this.ctih = new let(sFGuiDarkfall, null, new SFPoint(40, 144), new SFSize(320, 22), sFGuiDarkfall.axag, 65);
        this.aal(this.ctih);
        this.ctii = new SFComponentText(sFGuiDarkfall, null, new SFPoint(40, 170), new SFSize(320, 18), sFGuiDarkfall.awvv, "");
        this.aal(this.ctii);
        this.ctij = new SFComponentText(sFGuiDarkfall, null, new SFPoint(40, 170), new SFSize(320, 18), sFGuiDarkfall.awvu, "");
        this.aal(this.ctij);
        lfa lfa2 = new lfa(sFGuiDarkfall.awys.bbsd, sFGuiDarkfall.awys.bbse, sFGuiDarkfall.awys.bbsf, sFGuiDarkfall.awts);
        this.ctik = new lez((kbr)sFGuiDarkfall, null, new SFPoint(40, 200), new SFSize(320, 48), lfa2, nfb.cyip.fjh());
        this.aal(this.ctik);
        this.ctil = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(140, 266), new SFSize(120, 32), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cyiq.fjh());
        this.aal(this.ctil);
        this.ctim = new nkq(sFGuiDarkfall.mfz().bcam, false);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.ctig.mfz().crkp.aaa(this.ctip);
        this.ctih.pvj().mvk().aaa(true, this.ctiq);
        this.ctik.pti().aaa(true, this.ctir);
        this.ctil.pti().aaa(true, this.ctit);
        this.ctim.slb().aaa(true, this.ctis);
        this.imx();
    }

    @Override
    public void cne() {
        this.ctig.mfz().crkp.aab(this.ctip);
        this.ctih.pvj().mvk().aaa(false, this.ctiq);
        this.ctik.pti().aaa(false, this.ctir);
        this.ctil.pti().aaa(false, this.ctit);
        if (this.ctim.sla()) {
            this.ctim.slc();
        }
        this.ctim.slb().aaa(false, this.ctis);
        super.cne();
    }

    void yco() {
        if (this.cnfx || this.ctin != null) {
            return;
        }
        if (this.ctik.ptk()) {
            this.ctio = null;
            this.ctik.bgn(false);
            this.abq(null, false);
            this.imx();
            return;
        }
        String string = rsz.cnx(this.ctih.pvj().mvl());
        if (string == null) {
            this.abq(nfb.cyiv.fjh(), true);
            return;
        }
        this.ctin = string;
        this.abq(nfb.cyir.fjh(), false);
        this.ctig.mfz().crkp.cqt(string);
        this.ctim.aix(60.0);
    }

    void aaa(rta rta2) {
        if (this.ctin == null || !this.ctin.equalsIgnoreCase(rta2.aai)) {
            return;
        }
        this.ctin = null;
        if (this.ctim.sla()) {
            this.ctim.slc();
        }
        if (rta2.agn == 1) {
            this.ctio = rta2.aai;
            this.ctik.bgn(true);
            this.abq(nfb.cyis.aad(new nly(this.ctio)).fjh(), false);
        } else {
            this.abq(sgb.fqc(rta2.agn), true);
        }
        this.imx();
    }

    void ycp() {
        if (this.cnfx || this.ctio == null || !this.ctik.ptk()) {
            return;
        }
        this.cnfx = true;
        this.abq(nfb.cyit.fjh(), false);
        this.imx();
        this.ctim.aix(60.0);
        this.ctig.mfz().crkp.cqu(this.ctio);
    }

    void aab(rta rta2) {
        if (!this.cnfx) {
            return;
        }
        this.cnfx = false;
        if (this.ctim.sla()) {
            this.ctim.slc();
        }
        if (rta2.agn == 3 || rta2.agn == 4) {
            this.ctio = null;
            this.ctik.bgn(false);
        }
        this.abq(sgb.fqc(rta2.agn), true);
        this.imx();
    }

    void imx() {
        this.ctih.bga(this.cnfx);
        this.ctik.bga(this.cnfx);
        this.ctil.bga(this.cnfx || this.ctio == null || !this.ctik.ptk());
    }

    void abq(String string, boolean bl) {
        this.ctii.bdx(bl && string != null ? string : "");
        this.ctij.bdx(!bl && string != null ? string : "");
    }
}

