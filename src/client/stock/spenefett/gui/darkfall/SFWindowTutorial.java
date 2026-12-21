// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

import spenefett.gui.darkfall.ActionObservers;
import spenefett.gui.darkfall.ActionObservers$EVENT;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.SFWindowTutorial$Steps;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class SFWindowTutorial
extends lay
implements jzw {
    private final kvo aoyk;
    private final lft aoyl;
    private final lft aoym;
    private final lft aoyn;
    private final lft aoyo;
    public static final kuw aoyp = new kuw(nfb.bqla);
    public static final kuw aoyq = new kuw(nfb.bqlb);
    private final ndk aoyr;
    public kdw aoys;
    private double aoyt = 0.0;
    private double aoyu = 0.5;
    private boolean aoyv = false;
    private static final double cssd = 5.0;
    private double csse = 0.0;
    private boolean cssf = false;
    private boolean cssg = false;
    private boolean cssh = false;
    private boolean[] aoyw = new boolean[4];
    private boolean[] aoyx = new boolean[2];
    private final ActionObservers aoyy = new hxc(this);
    private final ndk aoyz = new hxd(this);
    private final ndk cssi = new hxe(this);
    private final ndk aoza = new hxf(this);
    public final ndk aozb = new hxg(this);
    private final ndk aozc = new hxh(this);
    private final ndk aozd = new rwx(this);
    public boolean Initialized;
    private SFWindowTutorial$Steps aoze;
    private boolean aozf = true;
    private final boolean cssj;

    public SFWindowTutorial(SFGuiDarkfall sFGuiDarkfall, String string, ndk ndk2, boolean bl) {
        this(sFGuiDarkfall, string, ndk2, bl, sFGuiDarkfall.annr.ankq.btxx);
    }

    private SFWindowTutorial(SFGuiDarkfall sFGuiDarkfall, String string, ndk ndk2, boolean bl, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFGuiDarkfall.axln.ovw().getPointFromRight(sFSize), sFSize);
        this.aoyr = ndk2;
        this.cssj = bl;
        this.aoyk = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, null, sFGuiDarkfall.annr.ankr);
        this.aal(this.aoyk);
        this.aoyl = new lft(this.axfv, null, sFGuiDarkfall.annr.ankd, null, SFControlButton$Mode.Click, sFGuiDarkfall.awyr, sFGuiDarkfall.annr.ankc);
        this.aoyl.pti().aaa(true, this.aoza);
        this.aal(this.aoyl);
        this.aoyl.bew(!this.cssj);
        this.aoyn = new lft(this.axfv, null, sFGuiDarkfall.annr.ankh, null, SFControlButton$Mode.Click, sFGuiDarkfall.awyr, sFGuiDarkfall.annr.ankg);
        this.aoyn.pti().aaa(true, this.aozd);
        this.aal(this.aoyn);
        this.aoyo = new lft(this.axfv, null, sFGuiDarkfall.annr.ankk, null, SFControlButton$Mode.Click, sFGuiDarkfall.awyr, sFGuiDarkfall.annr.anki);
        this.aoyo.pti().aaa(true, () -> this.cyp());
        this.aal(this.aoyo);
        this.aoyo.bew(true);
        this.aoym = new lft(this.axfv, null, sFGuiDarkfall.annr.ankf, null, SFControlButton$Mode.Click, sFGuiDarkfall.awyr, sFGuiDarkfall.annr.anke);
        this.aoym.pti().aaa(true, this.aozc);
        this.aal(this.aoym);
        this.aoym.bew(true);
        this.aoze = SFWindowTutorial$Steps.MOVEMENT;
        this.imx();
    }

    public void aad(lmi lmi2) {
        if (lmi2.equals(lll.bdhg)) {
            this.cssg = true;
            if (this.aoze == SFWindowTutorial$Steps.INTERACTION) {
                this.yae();
            }
            return;
        }
        switch (this.aoze.ordinal()) {
            case 0: {
                if (lmi2.equals(lll.bdel)) {
                    this.aoyw[0] = true;
                }
                if (lmi2.equals(lll.bdem)) {
                    this.aoyw[1] = true;
                }
                if (lmi2.equals(lll.bden)) {
                    this.aoyw[2] = true;
                }
                if (lmi2.equals(lll.bdeo)) {
                    this.aoyw[3] = true;
                }
                for (boolean bl : this.aoyw) {
                    if (bl) continue;
                    return;
                }
                this.cyp();
                break;
            }
            case 1: {
                if (lmi2.equals(lll.bder) || lmi2.equals(lll.bdfr)) {
                    this.aoyx[0] = true;
                }
                this.aoyx[1] = true;
                for (boolean bl : this.aoyx) {
                    if (bl) continue;
                    return;
                }
                this.cyp();
                break;
            }
            case 2: {
                if (!lmi2.equals(lll.bdeq)) break;
                this.cyp();
                break;
            }
            case 3: {
                if (!lmi2.equals(lll.bdep)) break;
                this.cyp();
                break;
            }
            case 4: {
                if (!lmi2.equals(lll.bdbt) || this.lyt().mgd()) break;
                this.cyp();
                break;
            }
            case 5: {
                if (!lmi2.equals(lll.bdbt)) break;
                this.cyp();
            }
        }
    }

    public final boolean mqr() {
        return this.aozf;
    }

    public final boolean yad() {
        return this.cssj;
    }

    @Override
    public void lyq() {
        this.mpg();
        super.lyq();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        if (this.axfv.axkj.rym().aaa(this.aoyz)) {
            this.axfv.axkj.rym().aaa(false, this.aoyz);
        }
        if (this.axfv.axkj.rym().aaa(this.cssi)) {
            this.axfv.axkj.rym().aaa(false, this.cssi);
        }
        super.cne();
        this.Initialized = false;
    }

    @Override
    public final void lyn() {
    }

    @Override
    public final void lyo() {
    }

    @Override
    public final boolean aaa(kay kay2, boolean bl) {
        assert (nfe.ahn(kay2));
        if (!bl) {
            SFPoint sFPoint = this.lyt().anuw.otr();
            this.abk(sFPoint);
            koo koo2 = (koo)kay2;
            koo2.aab(this);
        }
        return true;
    }

    @Override
    public final void lyp() {
    }

    private void mpg() {
        this.lyt().anuw.aaa(this, this.axfv.ozi());
    }

    private void cyp() {
        if (this.aoyv) {
            return;
        }
        this.axfv.aaa(new njs("se_ui_advance_tutorial"));
        this.bbl(true);
    }

    private void bbl(boolean bl) {
        this.aoyv = bl;
        this.aoyt = this.axfv.axkj.ryj();
        this.axfv.axkj.rym().aaa(bl, this.aoyz);
    }

    public void mqs() {
        if (this.axfv.axkj.ryj() > this.aoyt + this.aoyu) {
            this.bbl(false);
            this.aoze = this.aoze.next();
            if (this.aoze == SFWindowTutorial$Steps.ENTER_ACTION && !this.lyt().mgd()) {
                this.aoze = this.aoze.next();
            }
            if (this.aoze == SFWindowTutorial$Steps.INTERACTION && this.cssg) {
                this.yae();
                return;
            }
            if (this.aoze.ordinal() == SFWindowTutorial$Steps.values().length - 1) {
                this.aoym.bew(false);
            }
            this.imx();
        }
    }

    private void yae() {
        if (this.cssf) {
            return;
        }
        this.cssf = true;
        if (this.aoyv) {
            this.bbl(false);
        }
        this.axfv.aaa(new njs("se_ui_advance_tutorial"));
        this.aoze = SFWindowTutorial$Steps.COMPLETED;
        this.imx();
        this.aozf = false;
        this.lyt().anvb.mdu().bqe(false);
        if (SFGuiManagerDarkfall.aoff != null) {
            SFGuiManagerDarkfall.aoff.vkd();
        }
        this.csse = this.axfv.axkj.ryj() + 5.0;
        this.axfv.axkj.rym().aaa(true, this.cssi);
    }

    public void yaf() {
        if (this.axfv.axkj.ryj() < this.csse) {
            return;
        }
        this.axfv.axkj.rym().aaa(false, this.cssi);
        this.mqu();
    }

    public void mqt() {
        this.aoze = this.aoze.previous();
        this.imx();
    }

    private void imx() {
        this.aoyk.aag(this.aoze.Texture);
        this.aoyn.bga(this.aoze.ordinal() == 0);
    }

    public void mqu() {
        if (this.cssh) {
            return;
        }
        this.cssh = true;
        this.aozf = false;
        this.aoyr.observeEvent();
    }

    private SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }

    private void bal(boolean bl) {
        ActionObservers$EVENT.GUI.registerObserver(bl, this.aoyy);
        ActionObservers$EVENT.CROUCH.registerObserver(bl, this.aoyy);
        ActionObservers$EVENT.JUMP.registerObserver(bl, this.aoyy);
        ActionObservers$EVENT.RUN_FORWARD.registerObserver(bl, this.aoyy);
        ActionObservers$EVENT.RUN_BACKWARD.registerObserver(bl, this.aoyy);
        ActionObservers$EVENT.RUN_LEFT.registerObserver(bl, this.aoyy);
        ActionObservers$EVENT.RUN_RIGHT.registerObserver(bl, this.aoyy);
        ActionObservers$EVENT.SPRINT.registerObserver(bl, this.aoyy);
        ActionObservers$EVENT.COUNCILLOR.registerObserver(bl, this.aoyy);
    }
}

