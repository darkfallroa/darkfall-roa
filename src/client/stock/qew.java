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

public class qew
extends kgd {
    public static final int cefx = 48;
    public static final int cefy = 36;
    private static final int cefz = 100;
    private static final int cega = 8;
    private static final int cegb = 6;
    private final SFGuiDarkfall cegc;
    private kvo aynv;
    private nkh aynw = null;
    private final SFComponentText cegd;
    private final SFComponentText cege;
    private final lfp cegf;
    final qey cegg;
    private boolean aycg = false;
    int ayod = -1;
    boolean ayoe = false;
    boolean cegh = false;
    private final kwy cegi = new kwz(new kbp("Arial", 11, 600, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy cegj = new kwz(new kbp("Arial", 9, 400, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    private final ndk cegk = new qex(this);

    public qew(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, SFSize sFSize, qey qey2) {
        super(sFGuiDarkfall, "Achievement item", sFPoint, sFSize);
        this.cegc = sFGuiDarkfall;
        this.cegg = qey2;
        int n = sFSize.W;
        int n2 = 44;
        int n3 = 6 + n2;
        int n4 = Math.max(0, n - n3 - 100 - 16);
        this.cegd = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n3, 2), new SFSize(n4, 20), this.cegi, "");
        this.aal(this.cegd);
        this.cege = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n3, 22), new SFSize(n4, 24), this.cegj, "");
        this.aal(this.cege);
        int n5 = n3 + n4 + 8;
        this.cegf = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(n5, 12), new SFSize(100, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "");
        this.aal(this.cegf);
        if (this.cegg != null) {
            this.cegf.pti().aaa(true, this.cegk);
            this.aycg = true;
        }
        this.pex();
    }

    public void aaa(int n, String string, String string2, nkh nkh2, boolean bl, boolean bl2) {
        this.ayod = n;
        this.ayoe = bl;
        this.cegh = bl2;
        this.aaf(nkh2);
        if (this.cegd != null) {
            this.cegd.bdx(string == null ? "" : string);
        }
        if (this.cege != null) {
            this.cege.bdx(string2 == null ? "" : string2);
        }
        if (this.cegf != null) {
            this.cegf.setText(bl ? nfb.ceso.fjh() : nfb.cesn.fjh());
            this.cegf.bga(bl || !bl2);
            this.cegf.bew(false);
        }
        this.bew(false);
    }

    public void pex() {
        this.ayod = -1;
        this.ayoe = false;
        this.cegh = false;
        if (this.cegd != null) {
            this.cegd.bdx("");
        }
        if (this.cege != null) {
            this.cege.bdx("");
        }
        if (this.cegf != null) {
            this.cegf.bew(true);
        }
        if (this.aynv != null) {
            this.aynv.bew(true);
        }
        this.bew(true);
    }

    private void aaf(nkh nkh2) {
        if (nkh2 == null) {
            this.aynw = null;
            if (this.aynv != null) {
                this.aynv.bew(true);
            }
            return;
        }
        if (this.aynv == null) {
            int n = 6;
            this.aynv = new kvo((kbr)this.cegc, "Achievement row icon", new SFPoint(6, n), new SFSize(36, 36), nkh2);
            this.aal(this.aynv);
            this.aynw = nkh2;
        } else if (nkh2 != this.aynw) {
            this.aynv.aag(nkh2);
            this.aynw = nkh2;
        }
        this.aynv.bew(false);
    }

    public int pga() {
        return this.ayod;
    }

    @Override
    public void cne() {
        super.cne();
        if (this.aycg && this.cegf != null) {
            this.cegf.pti().aaa(false, this.cegk);
            this.aycg = false;
        }
    }
}

