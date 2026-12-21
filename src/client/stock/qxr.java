// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFHideBackgroundBinding$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPersistence;
import spenefett.util.SFPersistentStore$Direction;

public class qxr
implements ndu {
    public static final float cjxo = 0.25f;
    public static final nfo crqb = new nfo();
    private final String cjxp;
    private int cjxq = -1;
    private int cjxr = -1;
    private boolean cjxs = true;
    private boolean cjxt = false;
    private boolean crqc = false;
    private boolean crqd = false;
    private float erh = 1.0f;
    private boolean cjxu = false;
    private boolean cksk = false;
    private boolean clfp = true;
    private float Scale = 1.0f;
    private boolean jcl = false;

    public qxr(String string) {
        this.cjxp = string;
    }

    public final boolean vwd() {
        this.vwl();
        return this.cjxq >= 0 && this.cjxr >= 0;
    }

    public final int vwe() {
        this.vwl();
        return this.cjxq;
    }

    public final int vwf() {
        this.vwl();
        return this.cjxr;
    }

    public final void amb(int n, int n2) {
        this.vwl();
        if (n == this.cjxq && n2 == this.cjxr) {
            return;
        }
        this.cjxq = n;
        this.cjxr = n2;
        this.hkh();
    }

    public final boolean vwg() {
        this.vwl();
        return this.cjxs;
    }

    public final void buq(boolean bl) {
        this.vwl();
        if (bl == this.cjxs) {
            return;
        }
        this.cjxs = bl;
        this.hkh();
    }

    public final boolean aap(SFGuiDarkfall sFGuiDarkfall) {
        this.vwl();
        return !this.crqc && (this.cjxt || sFGuiDarkfall.mgd());
    }

    public final SFHideBackgroundBinding$Mode xvx() {
        this.vwl();
        return this.crqc ? SFHideBackgroundBinding$Mode.HiddenAlways : (this.cjxt ? SFHideBackgroundBinding$Mode.Shown : SFHideBackgroundBinding$Mode.HiddenInCombat);
    }

    public final void aaa(SFHideBackgroundBinding$Mode sFHideBackgroundBinding$Mode) {
        boolean bl;
        this.vwl();
        boolean bl2 = sFHideBackgroundBinding$Mode == SFHideBackgroundBinding$Mode.Shown;
        boolean bl3 = bl = sFHideBackgroundBinding$Mode == SFHideBackgroundBinding$Mode.HiddenAlways;
        if (bl2 == this.cjxt && bl == this.crqc) {
            return;
        }
        this.cjxt = bl2;
        this.crqc = bl;
        this.hkh();
        crqb.say();
    }

    public final boolean xvy() {
        this.vwl();
        return this.crqc;
    }

    public final void bye(boolean bl) {
        this.vwl();
        if (bl == this.crqc) {
            return;
        }
        this.crqc = bl;
        this.hkh();
        crqb.say();
    }

    public final boolean xvz() {
        this.vwl();
        return this.crqd;
    }

    public final void byf(boolean bl) {
        this.vwl();
        if (bl == this.crqd) {
            return;
        }
        this.crqd = bl;
        this.hkh();
        crqb.say();
    }

    public final boolean aaq(SFGuiDarkfall sFGuiDarkfall) {
        return !this.xvz() || sFGuiDarkfall.mgd() || sFGuiDarkfall.anvb.vff().sse();
    }

    public final boolean vwh() {
        this.vwl();
        return this.cjxt;
    }

    public final void bur(boolean bl) {
        this.vwl();
        if (bl == this.cjxt) {
            return;
        }
        this.cjxt = bl;
        this.hkh();
        crqb.say();
    }

    public final boolean wbw() {
        this.vwl();
        return this.cksk;
    }

    public final void buy(boolean bl) {
        this.vwl();
        if (bl == this.cksk) {
            return;
        }
        this.cksk = bl;
        this.hkh();
    }

    public final boolean wey() {
        this.vwl();
        return this.clfp;
    }

    public final void bvf(boolean bl) {
        this.vwl();
        if (bl == this.clfp) {
            return;
        }
        this.clfp = bl;
        this.hkh();
    }

    public final boolean vwi() {
        this.vwl();
        return this.cjxu;
    }

    public final void bus(boolean bl) {
        this.vwl();
        if (bl == this.cjxu) {
            return;
        }
        this.cjxu = bl;
        this.hkh();
    }

    public final float vwj() {
        this.vwl();
        return this.erh;
    }

    public final void bcw(float f) {
        this.vwl();
        if (f < 0.25f) {
            f = 0.25f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (f == this.erh) {
            return;
        }
        this.erh = f;
        this.hkh();
    }

    public final float xwa() {
        this.vwl();
        return this.Scale;
    }

    public final void bgl(float f) {
        this.vwl();
        if (f == this.Scale) {
            return;
        }
        this.Scale = f;
        this.hkh();
    }

    public final SFColorRGBA adi(SFColorRGBA sFColorRGBA) {
        this.vwl();
        return new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a * this.erh);
    }

    @Override
    public final boolean persistentPersist(SFPersistence sFPersistence) {
        this.cjxq = sFPersistence.persist("IconX", this.cjxq);
        this.cjxr = sFPersistence.persist("IconY", this.cjxr);
        this.cjxs = sFPersistence.persist("ShowBorder", this.cjxs);
        this.cjxt = sFPersistence.persist("ShowBackground", this.cjxt);
        this.crqc = sFPersistence.persist("HideBackgroundAlways", this.crqc);
        this.crqd = sFPersistence.persist("GuiOnly", this.crqd);
        this.erh = sFPersistence.persist("Opacity", this.erh);
        this.cjxu = sFPersistence.persist("ShowGainLog", this.cjxu);
        this.cksk = sFPersistence.persist("Compact", this.cksk);
        this.clfp = sFPersistence.persist("PinnedOpen", this.clfp);
        this.Scale = sFPersistence.persist("Scale", this.Scale);
        return sFPersistence.isReading();
    }

    private void vwl() {
        if (this.jcl) {
            return;
        }
        this.jcl = true;
        nie.aaa(this, SFPersistentStore$Direction.INPUT, this.cjxp, "GuiPersistence", SFDarkfallConfig.bpim);
    }

    private void hkh() {
        nie.aaa(this, SFPersistentStore$Direction.OUTPUT, this.cjxp, "GuiPersistence", SFDarkfallConfig.bpim);
    }
}

