// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jbj
extends kgd {
    private static final int atem = 10;
    private final int aten = 20;
    private static final int ateo = 30;
    private static final int atep = 135;
    public static final int ateq = 200;
    public static final int ater = 100;
    private final SFGuiDarkfall ates;
    ldc atet;
    private kay ateu;
    private kay atev;
    private SFComponentText atew;
    private SFComponentText atex;
    ldc atey;
    private lfp atez;
    lfp atfa;
    private lfp atfb;
    private kay atfc;
    private kgb atfd;
    SFComponentText atfe;
    private lfp atff;
    lev atfg;
    private kvy atfh;
    private List atfi = new ArrayList();
    private final int[] atfj = new int[]{-1, 60, 120, 120};
    final kwy atfk = new kwz(new kbp("Arial", 9, 800, false), new SFColorRGBA(new Color(235, 191, 92)), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    afg[] atfl = new afg[0];
    exx[] atfm = new exx[0];
    private afg atfn = null;
    private final ndk atfo = new jbk(this);
    private final ndk atfp = new jbn(this);
    private final ndk atfq = new jbo(this);
    private final ndk atfr = new jbp(this);
    private final ndq atfs = new jbq(this);
    private ndk atft = new jbr(this);
    private ndk atfu = new jbs(this);
    private final ndq atfv = new jbt(this);
    private final ndt atfw = new jbu(this);

    void nsk() {
        boolean bl;
        this.atey.bbks.dem(-1);
        this.atey.bbll.pwi();
        boolean bl2 = bl = this.atfl.length > 0;
        if (!bl) {
            this.atey.bbll.bef("None");
            this.atey.bga(true);
        } else {
            this.atex.bdx(String.format("%d cities owned: ", this.atfl.length));
            for (afg afg2 : this.atfl) {
                this.atey.bbll.bef(afg2.getName());
            }
            this.atey.puk();
        }
        this.atev.bew(!bl);
        this.atew.bew(bl);
    }

    void agw(int n, int n2) {
        exx exx2 = this.atfm[n];
        if (exx2 == null) {
            return;
        }
        switch (n2) {
            case 2: {
                this.nsm().ahy(exx2.Position);
                break;
            }
            case 3: {
                this.nsm().aag(this.atfn.getGUID(), new int[]{exx2.kwd});
            }
        }
    }

    void nsl() {
        this.atfh.ppq();
        for (kwe kwe2 : this.atfi) {
            kwe2.ppy().aaa(false, this.atfw);
        }
        this.atfi.clear();
        Object object = this.atfd.getText();
        if (object == null) {
            object = "";
        }
        object = ((String)object).trim().toLowerCase();
        for (int i = 0; i < this.atfm.length; ++i) {
            String string = SFGamelogicInfo.sby().dww(this.atfm[i].ResourceType);
            String string2 = new nmc(string).fjh();
            if (!string.toLowerCase().contains((CharSequence)object) && !string2.toLowerCase().contains((CharSequence)object)) continue;
            kwe kwe3 = new kwe(this.ates, "City elements table row " + i, new SFSize(this.atfh.ovt(), 38), this.atfk);
            kwe3.aab(new lbe[]{new lbe(string2, this.atfj[0], false), new lbe(String.valueOf(this.atfm[i].kwd), this.atfj[1], false), new lbe("Teleport", this.atfj[2], true), new lbe("Build", this.atfj[3], true)});
            kwe3.ppy().aaa(true, this.atfw);
            kwe3.dhn(i);
            this.atfi.add(kwe3);
        }
        this.atfh.aaa(this.atfi.toArray(new kwe[0]));
        this.atfh.dhm(this.atfh.ovt());
        this.atfg.pvk().ouf().otj().ddx(this.atfh.ovu() + 20);
        this.atfg.bew(this.atfm.length == 0);
    }

    public jbj(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.ates = sFGuiDarkfall;
        SFPoint sFPoint = new SFPoint(20, 30);
        this.dbe(sFPoint.Y);
        sFPoint = sFPoint.newAdded(0, 40);
        this.aay(sFPoint);
        sFPoint = sFPoint.newAdded(0, 40);
        this.aaw(sFPoint);
        sFPoint = sFPoint.newAdded(-sFPoint.X, 40);
        this.aax(sFPoint);
    }

    private void aaw(SFPoint sFPoint) {
        this.atfc = new kay(this.ates, "Structures row", sFPoint, new SFSize(this.ovt() - sFPoint.X, 30));
        this.atfc.bew(true);
        this.aal(this.atfc);
        SFPoint sFPoint2 = SFPoint.ZERO;
        this.atfd = new kgb(this.ates, "Structures filter", sFPoint2, new SFSize(250, 30));
        this.atfc.aal(this.atfd);
        sFPoint2 = sFPoint2.newAdded(this.atfd.ovt() + 6, 0);
        this.atfe = new SFComponentText(this.ates, "Structures label", sFPoint2, new SFSize(200, 30), this.ates.awvu, "No buildable structures loaded");
        this.atfc.aal(this.atfe);
        sFPoint2 = sFPoint2.newAdded(this.atfe.ovt(), 0);
        this.atff = new lfp((kbr)this.ates, "City request buildable structures button", sFPoint2, new SFSize(200, 30), SFControlButton$Mode.Click, this.ates.axal, "Reload buildable structures");
        this.atfc.aal(this.atff);
    }

    private void aax(SFPoint sFPoint) {
        this.atfg = new lev((kbr)this.ates, "City elements table viewport", sFPoint, new SFSize(this.ovt(), this.ovu() - sFPoint.Y), this.ates.axad);
        laz laz2 = new laz(this.ates, "City elements table workspace", SFPoint.ZERO, this.atfg.ovl().ajy(-25, -25), this.ates.axac);
        this.atfg.pvk().ouf().aaa(laz2);
        this.aal(this.atfg);
        this.atfh = new kvy(this.ates, laz2, "City elements table", SFPoint.ZERO, new SFSize(laz2.ovt(), 38), this.atfk);
        this.atfh.acq(new int[]{0, 10, 0, 10});
        this.atfh.aaa(new lbe[]{new lbe("Element", this.atfj[0]), new lbe("ID", this.atfj[1], false), new lbe("Teleport", this.atfj[2], false), new lbe("Build", this.atfj[3], false)});
        this.atfh.dhm(laz2.ovt());
        laz2.aal(this.atfh);
        this.atfg.bew(true);
    }

    private void aay(SFPoint sFPoint) {
        this.ateu = new kay(this.ates, "Cities row", sFPoint, new SFSize(this.ovt() - sFPoint.X, 30));
        SFPoint sFPoint2 = SFPoint.ZERO;
        this.aal(this.ateu);
        this.atev = new kay(this.ates, "Cities found content", SFPoint.ZERO, this.ateu.ovl());
        this.ateu.aal(this.atev);
        this.atev.bew(true);
        this.atew = new SFComponentText(this.ates, "Cities not found content", SFPoint.ZERO, this.ateu.ovl(), this.ates.awvu, "No cities found or no race alliance selected.");
        this.ateu.aal(this.atew);
        this.atew.bew(false);
        this.atex = this.aaa("Cities", 0, 0, new nly(""));
        this.atev.aal(this.atex);
        sFPoint2 = sFPoint2.newAdded(this.atex.ovt(), 0);
        this.atey = this.aaz(sFPoint2);
        this.atev.aal(this.atey);
        this.atey.bbll.bef("None");
        sFPoint2 = sFPoint2.newAdded(this.atey.ovt(), 0);
        this.atez = new lfp((kbr)this.ates, "City teleport button", sFPoint2, new SFSize(100, 30), SFControlButton$Mode.Click, this.ates.axal, "Teleport");
        this.atez.bga(true);
        this.atev.aal(this.atez);
        sFPoint2 = sFPoint2.newAdded(this.atez.ovt(), 0);
        this.atfa = new lfp((kbr)this.ates, "City build all structures button", sFPoint2, new SFSize(100, 30), SFControlButton$Mode.Click, this.ates.axal, "Build all");
        this.atfa.bga(true);
        this.atev.aal(this.atfa);
        sFPoint2 = sFPoint2.newAdded(this.atfa.ovt(), 0);
        this.atfb = new lfp((kbr)this.ates, "City raze button", sFPoint2, new SFSize(100, 30), SFControlButton$Mode.Click, this.ates.axal, "RAZE");
        this.atfb.bga(true);
        this.atev.bew(true);
    }

    private ldc aaz(SFPoint sFPoint) {
        return this.aaa(sFPoint, 200, new jbl(this));
    }

    private void dbe(int n) {
        SFPoint sFPoint = new SFPoint(20, n);
        SFComponentText sFComponentText = this.aaa("Race Alliance", sFPoint.X, sFPoint.Y, new nmc("Race Alliance"));
        this.aal(sFComponentText);
        sFPoint = sFPoint.newAdded(sFComponentText.ovt(), 0);
        this.atet = this.aba(sFPoint);
        this.aal(this.atet);
    }

    private ldc aaa(SFPoint sFPoint, int n, ndk ndk2) {
        return new ldc(this.ates, null, sFPoint, new SFSize(n, 30), this.ates.axcm, this.ates.axci, n, ndk2);
    }

    private SFComponentText aaa(String string, int n, int n2, nlg nlg2) {
        return new SFComponentText(this.ates, null, new SFPoint(n, n2), new SFSize(135, 30), this.ates.awvu, nlg2.fjh());
    }

    private ldc aba(SFPoint sFPoint) {
        ldc ldc2 = this.aaa(sFPoint, 200, new jbm(this));
        for (SFRaceAlliance sFRaceAlliance : SFRaceAlliance.values()) {
            ldc2.bbll.bef(sFRaceAlliance.getDisplayUtterance().fjh());
        }
        ldc2.bbks.dem(0);
        return ldc2;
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

    private void bal(boolean bl) {
        this.atez.pti().aaa(bl, this.atfo);
        this.atff.pti().aaa(bl, this.atfp);
        this.atfa.pti().aaa(bl, this.atfq);
        this.atfd.pen().aaa(bl, this.atfu);
        this.atfb.pti().aaa(bl, this.atfr);
        this.nsm().oqi().aaa(bl, this.atfs);
        this.nsm().oqj().aaa(bl, this.atfv);
        this.ouz().aaa(bl, this.atft);
    }

    private jrd nsm() {
        return this.ates.mfz().aoga;
    }

    void aah(SFRaceAlliance sFRaceAlliance) {
        this.nsm().aah(sFRaceAlliance);
        this.atey.bbks.dem(-1);
    }

    void dbf(int n) {
        this.atfn = n == -1 ? null : this.atfl[n];
        boolean bl = this.atfn != null;
        this.atfc.bew(!bl);
        this.atez.bga(!bl);
        this.atfb.bga(!bl);
        if (!bl) {
            this.atfa.bga(true);
        }
        this.nsm().aaa(this.atfn);
    }

    void nsn() {
        this.nsm().bks(this.atfn.getGUID());
    }

    void nso() {
        this.nsm().bcn(this.atfn.getName());
    }

    void nsp() {
        int[] nArray = new int[this.atfm.length];
        for (int i = 0; i < this.atfm.length; ++i) {
            nArray[i] = this.atfm[i].kwd;
        }
        this.nsm().aag(this.atfn.getGUID(), nArray);
        this.nsm().bks(this.atfn.getGUID());
    }

    void nsq() {
        this.nsm().bkt(this.atfn.getGUID());
    }
}

