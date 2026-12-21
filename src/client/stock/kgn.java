// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kgn
extends kgd {
    public static final int aybl = 26;
    private static final int aybm = 80;
    private static final int aybn = 80;
    private static final int aybo = 8;
    private static final int aybp = 12;
    private static final int aybq = 24;
    private static final int aybr = 1;
    private static final int aybs = 8;
    private static final int aybt = 32;
    private static final int aybu = 32;
    private static final double aybv = 2.5;
    private final SFGuiDarkfall aybw;
    private kvo aybx;
    private final SFComponentText ayby;
    private final SFComponentText aybz;
    private final lfp ayca;
    private String aycb = null;
    String aycc = null;
    String aycd = null;
    private int ayce = 0;
    final kgr aycf;
    private boolean aycg = false;
    private final boolean aych;
    private final String ayci;
    final boolean aycj;
    private final nkq ayck;
    boolean aycl = false;
    final kgs aycm;
    private final kwy aycn = new kwz(new kbp("Arial", 11, 600, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private static final SFColorRGBA ayco = new SFColorRGBA(0.45f, 0.95f, 0.45f, 1.0f);
    private static final SFColorRGBA aycp = sjj.cwce;
    private final kwy aycq = new kwz(new kbp("Arial", 10, 600, false), ayco, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy aycr = new kwz(new kbp("Arial", 10, 400, false), aycp, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final ndk aycs = new kgo(this);
    private final ndk ayct = new kgp(this);

    public kgn(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, SFSize sFSize, kgr kgr2) {
        this(sFGuiDarkfall, sFPoint, sFSize, kgr2, nfb.bsst.fjh(), true, null, true);
    }

    public kgn(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, SFSize sFSize, kgr kgr2, kgs kgs2) {
        this(sFGuiDarkfall, sFPoint, sFSize, kgr2, nfb.bsst.fjh(), true, kgs2, true);
    }

    public kgn(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, SFSize sFSize, kgr kgr2, String string) {
        this(sFGuiDarkfall, sFPoint, sFSize, kgr2, string, true, null, false);
    }

    public kgn(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, SFSize sFSize, kgr kgr2, String string, boolean bl) {
        this(sFGuiDarkfall, sFPoint, sFSize, kgr2, string, bl, null, false);
    }

    public kgn(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, SFSize sFSize, kgr kgr2, String string, boolean bl, kgs kgs2, boolean bl2) {
        super(sFGuiDarkfall, "Friend list item", sFPoint, sFSize);
        this.aybw = sFGuiDarkfall;
        this.aycf = kgr2;
        this.aycm = kgs2;
        this.ayci = string == null ? "" : string;
        this.aycj = bl;
        this.aych = bl2;
        int n = sFSize.W;
        int n2 = 12 + (this.aych ? 32 : 0);
        int n3 = 176;
        int n4 = Math.max(0, n - n2 - 176);
        this.aybx = null;
        this.ayby = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n2, 0), new SFSize(n4, 26), this.aycn, "");
        this.aal(this.ayby);
        int n5 = n2 + n4 + 8;
        this.aybz = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n5, 0), new SFSize(80, 26), this.aycr, "");
        this.aal(this.aybz);
        int n6 = n5 + 80 + 8;
        this.ayca = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(n6, 2), new SFSize(80, 22), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, this.ayci);
        this.aal(this.ayca);
        if (this.aycf != null) {
            this.ayca.pti().aaa(true, this.aycs);
            this.aycg = true;
        }
        if (this.aycj) {
            this.ayck = new nkq(sFGuiDarkfall.axkk, false);
            this.ayck.slb().aaa(true, this.ayct);
        } else {
            this.ayck = null;
        }
        this.pex();
    }

    void pev() {
        this.aycl = true;
        if (this.ayca != null) {
            this.ayca.setText(nfb.bssu.fjh());
        }
        if (this.ayck != null) {
            if (this.ayck.sla()) {
                this.ayck.slc();
            }
            this.ayck.aiw(2.5);
        }
    }

    void pew() {
        this.aycl = false;
        if (this.ayca != null) {
            this.ayca.setText(this.ayci);
        }
        if (this.ayck != null && this.ayck.sla()) {
            this.ayck.slc();
        }
    }

    public void aae(String string, String string2, boolean bl) {
        if (string == null) {
            string = "";
        }
        if (string2 == null) {
            string2 = "";
        }
        this.aycb = string;
        String[] stringArray = khk.bde(string);
        if (stringArray != null) {
            this.aycc = stringArray[0];
            this.aycd = stringArray[1];
        } else {
            this.aycc = null;
            this.aycd = null;
        }
        if (this.aycl) {
            this.pew();
        }
        if (this.ayby != null) {
            this.ayby.bdx(string);
        }
        if (this.aybz != null) {
            this.aybz.aab(bl ? this.aycq : this.aycr);
            this.aybz.bdx(string2);
        }
        if (this.ayca != null) {
            this.ayca.bew(this.aycc == null);
        }
        this.bew(false);
    }

    public void pex() {
        this.aycb = null;
        this.aycc = null;
        this.aycd = null;
        this.ayce = 0;
        if (this.aycl) {
            this.pew();
        }
        if (this.aybx != null) {
            this.aybx.bew(true);
        }
        if (this.ayby != null) {
            this.ayby.bdx("");
        }
        if (this.aybz != null) {
            this.aybz.bdx("");
        }
        if (this.ayca != null) {
            this.ayca.bew(true);
        }
        this.bew(true);
    }

    public String pey() {
        return this.aycb;
    }

    public void det(int n) {
        this.ayce = n;
    }

    public int pez() {
        return this.ayce;
    }

    public void ahu(int n, int n2) {
        if (!this.aych) {
            return;
        }
        String string = kgn.ahv(n, n2);
        if (string == null) {
            if (this.aybx != null) {
                this.aybx.bew(true);
            }
            return;
        }
        nkh nkh2 = new nkh(32, 32, string, true, true);
        if (this.aybx == null) {
            this.aybx = new kvo((kbr)this.aybw, "race icon", new SFPoint(12, 1), new SFSize(24, 24), nkh2);
            this.aal(this.aybx);
        } else {
            this.aybx.aag(nkh2);
            this.aybx.bew(false);
        }
    }

    public void pfa() {
        if (this.aybx != null) {
            this.aybx.bew(true);
        }
    }

    private static String ahv(int n, int n2) {
        String string;
        String string2;
        switch (n) {
            case 1: {
                string2 = "alfar";
                break;
            }
            case 2: {
                string2 = "dwarf";
                break;
            }
            case 3: {
                string2 = "human";
                break;
            }
            case 4: {
                string2 = "mahirim";
                break;
            }
            case 5: {
                string2 = "mirdain";
                break;
            }
            case 6: {
                string2 = "ork";
                break;
            }
            default: {
                return null;
            }
        }
        switch (n2) {
            case 1: {
                string = "male";
                break;
            }
            case 2: {
                string = "female";
                break;
            }
            default: {
                return null;
            }
        }
        return "gui/resources/race_" + string2 + "_" + string + ".dds";
    }

    @Override
    public void lzj() {
        super.lzj();
        if (this.aycm == null) {
            return;
        }
        if (this.aycb == null || this.aycb.length() == 0) {
            return;
        }
        String string = this.aycb;
        String[] stringArray = new String[]{nfb.bssv.fjh()};
        ndk[] ndkArray = new ndk[]{new kgq(this, string)};
        this.aybw.aaa(stringArray, ndkArray);
    }

    @Override
    public void cne() {
        super.cne();
        if (this.aycg && this.ayca != null) {
            this.ayca.pti().aaa(false, this.aycs);
            this.aycg = false;
        }
        if (this.ayck != null) {
            this.ayck.slb().aaa(false, this.ayct);
            if (this.ayck.sla()) {
                this.ayck.slc();
            }
        }
    }
}

