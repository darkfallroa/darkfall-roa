// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.ActionObservers;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.SFWindowHotbar;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public final class juo
extends hpd {
    SFWindowHotbar avxp;
    private sek cvzg;
    private sed cvzh;
    private final ndk cvzi = new siw(this);

    public SFWindowHotbar ynv() {
        return this.mfm() ? this.avxp : null;
    }

    public juo(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "HOTBAR", 15, lll.bdcs);
        sFGuiDarkfall.crii.xuv().aaa(true, (ndm)this.cvzi);
    }

    public boolean aac(SFPersistence sFPersistence) {
        boolean bl = false;
        return bl |= super.aac(sFPersistence);
    }

    protected hus mfr() {
        this.avxp = new SFWindowHotbar(this.amlx, null, SFPoint.ZERO, (ndk)new hpi((hpd)this));
        SFSize sFSize = this.avxp.ovl();
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.anfl, sFSize);
        this.avxp.abk(sFPoint);
        return this.avxp;
    }

    protected void lxh() {
        this.amlx.crii.xuv().aaa(false, (ndm)this.cvzi);
        super.lxh();
    }

    void ynw() {
        if (!this.mfm() || this.avxp == null) {
            return;
        }
        boolean bl = this.amlx.crii.xuw();
        SFPoint sFPoint = this.avxp.ovm();
        SFWindowHotbar.aaa(this.amlx, bl, this.avxp.xyj());
        if (this.amlx.ansg.mfm()) {
            this.amlx.ansg.mfp();
        }
        this.bay(false);
        this.bay(true);
        if (!this.mfm()) {
            return;
        }
        this.avxp.abk(sFPoint);
        this.amlx.anux.aaa((lay)((Object)this.avxp), 0.0f);
    }

    protected void bax(boolean bl) {
        super.bax(bl);
        if (!this.amlx.ansk.mfm()) {
            this.amlx.ansk.bay(true);
        }
        ActionObservers.EVENT.HOTBAR.triggerEvent();
        if (bl && this.amlx.crii.xuz()) {
            this.amlx.crhv.yok();
        }
        this.ynx();
        this.yod();
    }

    private void ynx() {
        boolean bl;
        boolean bl2 = bl = this.mfm() && this.avxp != null && this.avxp.ouu();
        if (bl && this.cvzg == null) {
            this.cvzg = new sek(this.amlx, this.amlx.crii.xuw());
            this.amlx.anux.aal((SFComponent)this.cvzg);
            this.avxp.bym(false);
            this.cvzg.bzw(!this.yny());
            this.aaa(this.avxp);
        } else if (!bl && this.cvzg != null) {
            if (this.cvzg.ouu()) {
                this.cvzg.ous();
            }
            this.cvzg = null;
        }
    }

    public void aaa(SFWindowHotbar sFWindowHotbar) {
        int n;
        if (sFWindowHotbar != this.avxp) {
            return;
        }
        if (this.cvzg != null && this.cvzg.ouu() && sFWindowHotbar.ouu()) {
            this.cvzg.acz(sFWindowHotbar.xyh());
            n = this.amlx.anux.aao((SFComponent)sFWindowHotbar);
            if (this.amlx.anux.aao((SFComponent)this.cvzg) < n) {
                this.amlx.anux.aab((SFComponent)this.cvzg, n);
            }
        }
        this.aab(sFWindowHotbar);
        if (this.cvzh != null && this.cvzh.ouu() && this.cvzg != null && this.cvzg.ouu()) {
            n = this.amlx.anux.aao((SFComponent)this.cvzg);
            if (this.amlx.anux.aao((SFComponent)this.cvzh) < n) {
                this.amlx.anux.aab((SFComponent)this.cvzh, n);
            }
        }
    }

    public boolean yny() {
        return this.amlx.crhv != null && this.amlx.crhv.mfc();
    }

    public void ynz() {
        if (this.amlx.crhv != null) {
            this.amlx.crhv.baw(!this.amlx.crhv.mfc());
        }
    }

    public void yoa() {
        if (this.cvzg != null && this.cvzg.ouu()) {
            this.cvzg.bzw(!this.yny());
        }
        this.yod();
    }

    public SFRectangle yob() {
        return this.cvzg != null && this.cvzg.ouu() ? this.cvzg.yjz() : null;
    }

    public void yoc() {
        this.amlx.crii.byc(!this.amlx.crii.xuy());
        this.yod();
    }

    public void aab(SFWindowHotbar sFWindowHotbar) {
        if (LocalCombatHud.weaponIndependent(sFWindowHotbar)) {
            return;
        }
        if (this.cvzh != null && sFWindowHotbar == this.avxp && this.cvzh.ouu()) {
            this.cvzh.abk(sFWindowHotbar.abj(this.cvzh.ovl()));
        }
    }

    private void yod() {
        boolean bl;
        boolean bl2 = bl = this.mfm() && this.avxp != null && this.avxp.ouu() && this.amlx.crii.xuy() && !this.yny();
        if (bl && this.cvzh == null) {
            this.cvzh = new sed(this.amlx, null, SFPoint.ZERO);
            this.amlx.anux.aal((SFComponent)this.cvzh);
            this.aab(this.avxp);
            this.cvzh.ovx();
        } else if (!bl && this.cvzh != null) {
            if (this.cvzh.ouu()) {
                this.cvzh.ous();
            }
            this.cvzh = null;
        }
    }

    public void mpp() {
        if (this.avxp != null) {
            this.avxp.mpp();
        }
    }

    public void aag(SFGuiItemClass sFGuiItemClass) {
        if (this.avxp != null) {
            this.avxp.aag(sFGuiItemClass);
        }
    }

    public void fnb(int n) {
        if (this.avxp != null) {
            this.avxp.fnb(n);
        }
    }
}

