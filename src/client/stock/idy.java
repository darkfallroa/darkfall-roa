// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForConquest$ChallengePhase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFCursor;
import spenefett.util.SFPoint;

public class idy
extends kuh {
    private boolean apue = false;
    private boolean apuf = false;
    private SFGuiDarkfall pxr = null;
    private jms apug = null;
    private SFManagerForConquest$ChallengePhase apuh = null;
    private ief apui = null;
    private kuh[] apuj = null;
    private ndk apnq = null;

    public idy(SFGuiDarkfall sFGuiDarkfall, jms jms2, boolean bl) {
        super(sFGuiDarkfall, null, SFPoint.ZERO, sFGuiDarkfall.annr.anap, new lbb(bl ? sFGuiDarkfall.annr.awmg : nkh.btxu, SFColorRGBA.COLORSHIFT_NEUTRAL));
        this.pxr = sFGuiDarkfall;
        this.apug = jms2;
        this.apue = bl;
    }

    private void mxo() {
        if (this.apui != null && this.oxp().contains(this.apui)) {
            this.apui.ous();
        }
        if (this.apuj != null) {
            for (kuh kuh2 : this.apuj) {
                if (!this.oxp().contains(kuh2)) continue;
                kuh2.ous();
            }
            this.apuj = null;
        }
    }

    void mxp() {
        this.mxo();
        if (this.apui == null || this.apuh != this.apug.ogk()) {
            this.apui = new ief(this.pxr, this.apug, this.apue);
        }
        if (this.apuf | this.apue) {
            this.apuj = this.mxq();
        }
        int n = 0;
        this.apui.ahl(0, n);
        this.aal(this.apui);
        n += this.apui.ovl().H;
        if (this.apuj != null) {
            for (kuh kuh2 : this.apuj) {
                kuh2.ahl(0, n);
                this.aal(kuh2);
                n += kuh2.ovl().H;
            }
        }
        this.ahm(this.pxr.annr.anap.W, n);
        this.apuh = this.apug.ogk();
    }

    private kuh[] mxq() {
        switch (this.apug.ogh()) {
            case Attack: {
                switch (this.apug.ogk()) {
                    case PhaseOne: 
                    case SiegeStonePlacement: {
                        return new kuh[]{new ieb(this.pxr, this.apug)};
                    }
                    case PhaseTwo: {
                        return new kuh[]{new ieb(this.pxr, this.apug), new iec(this.pxr, this.apug)};
                    }
                }
                return null;
            }
            case Defence: {
                switch (this.apug.ogk()) {
                    case PhaseOne: {
                        return new kuh[]{new iee(this.pxr, this.apug)};
                    }
                    case PhaseTwo: {
                        return new kuh[]{new iee(this.pxr, this.apug), new ied(this.pxr, this.apug)};
                    }
                }
                return null;
            }
        }
        return null;
    }

    void mxr() {
        if (this.apue) {
            return;
        }
        this.apuf = !this.apuf;
        this.mxp();
        if (!this.apue && this.ovj() != null && this.ovj() instanceof iek) {
            ((iek)this.ovj()).mxw();
        }
    }

    @Override
    public void cnd() {
        super.cnd();
        if (this.apue) {
            this.apnq = new iea(this);
            this.pxr.mfz().aohd.aaa(true, this.apnq, this.apug);
        }
        this.mxp();
    }

    @Override
    public void cne() {
        this.mxo();
        if (this.apnq != null) {
            this.pxr.mfz().aohd.aaa(false, this.apnq, this.apug);
        }
        super.cne();
    }

    @Override
    public SFCursor mpq() {
        if (this.apue) {
            return this.axfv.axla;
        }
        return super.mpq();
    }

    @Override
    public void lyq() {
        if (this.apue) {
            ((hus)this.ovj()).mpg();
        } else {
            super.lyq();
        }
    }
}

