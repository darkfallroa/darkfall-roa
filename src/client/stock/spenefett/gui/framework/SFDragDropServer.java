// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework;

import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.SFDragDropServer$STATE;
import spenefett.util.SFPoint;

public class SFDragDropServer
implements jzu {
    private static final hhq axim = hhq.akxy;
    public final kbr axin;
    private final nfo axio = new nfo();
    private final ndk axip = new kbj(this);
    private final ndk axiq = new kbk(this);
    private final ndk axir = new kbl(this);
    private final ndk axis = new kbm(this);
    private SFComponent axit;
    private jzw axiu;
    private int axiv;
    private int axiw;
    public SFDragDropServer$STATE axix;
    private SFPoint axiy;
    public kay axiz;
    private SFPoint axja;
    private kay axjb;
    private SFPoint axjc;
    private kom axjd;

    public SFDragDropServer(kbr kbr2) {
        this.axin = kbr2;
        this.axix = SFDragDropServer$STATE.IDLE;
        this.bal(true);
    }

    public final void oye() {
        if (this.axix != SFDragDropServer$STATE.IDLE) {
            this.otm();
        }
        this.bal(false);
    }

    public final void oyf() {
        if (this.axix != SFDragDropServer$STATE.IDLE) {
            this.otm();
        }
    }

    @Override
    public final void aaa(SFComponent sFComponent, int n) {
        assert (this.axin.pad());
        assert (sFComponent != null);
        assert (sFComponent.ovj() != null);
        assert (this.axix == SFDragDropServer$STATE.IDLE);
        this.axit = sFComponent;
        this.axjb = this.axit.ovj();
        this.axiu = this.axit instanceof jzw ? (jzw)((Object)this.axit) : null;
        this.axiv = n;
        this.axiw = this.axiv * this.axiv;
        this.bfb(true);
        this.axix = SFDragDropServer$STATE.CHECKING;
        this.axio.say();
        this.axjd = this.axit.owr();
        this.axit.oxc();
    }

    @Override
    public final void otm() {
        assert (this.axix != SFDragDropServer$STATE.IDLE);
        this.aaf(null);
        this.czk();
    }

    @Override
    public final SFComponent otn() {
        assert (this.axix != SFDragDropServer$STATE.IDLE);
        return this.axit;
    }

    @Override
    public final boolean oto() {
        assert (this.axix == SFDragDropServer$STATE.ACTIVE);
        return this.axiz != null;
    }

    @Override
    public final kay otp() {
        assert (this.axix != SFDragDropServer$STATE.IDLE);
        return this.axjb;
    }

    @Override
    public final SFPoint otq() {
        assert (this.axix != SFDragDropServer$STATE.IDLE);
        return this.axjc;
    }

    public final SFComponent oyg() {
        assert (this.axix != SFDragDropServer$STATE.IDLE);
        return this.axiz;
    }

    @Override
    public final SFPoint otr() {
        assert (this.axix != SFDragDropServer$STATE.IDLE);
        return this.axja;
    }

    @Override
    public final boolean ots() {
        return this.axix == SFDragDropServer$STATE.IDLE;
    }

    @Override
    public final boolean ott() {
        return this.axix == SFDragDropServer$STATE.CHECKING;
    }

    @Override
    public final boolean otu() {
        return this.axix == SFDragDropServer$STATE.ACTIVE;
    }

    @Override
    public final ndi otv() {
        return this.axio;
    }

    private boolean aae(kay kay2) {
        return kay2 instanceof jzv && ((jzv)((Object)kay2)).aab(this.axit);
    }

    private void aaf(kay kay2) {
        if (kay2 == this.axiz) {
            this.oyh();
            return;
        }
        if (this.axiz != null && this.axiz instanceof jzv) {
            ((jzv)((Object)this.axiz)).mou();
        }
        this.axiz = kay2;
        if (this.axiz != null && this.axiz instanceof jzv) {
            this.oyh();
            ((jzv)((Object)this.axiz)).mot();
        }
    }

    private void oyh() {
        if (this.axiz != null) {
            SFPoint sFPoint = this.axit.ovm();
            this.axja = this.axiz.abi(sFPoint);
        }
    }

    private void bfb(boolean bl) {
        this.axit.oux().aaa(bl, this.axip);
        this.axjb.oux().aaa(bl, this.axip);
        this.axin.axkj.rym().aaa(bl, this.axiq);
    }

    public void czk() {
        assert (this.axix != SFDragDropServer$STATE.IDLE);
        this.bfb(false);
        boolean bl = true;
        switch (this.axix.ordinal()) {
            case 1: {
                if (!this.axit.ouu() || !this.axit.oxe()) break;
                this.axit.oxd();
                break;
            }
            case 2: {
                if (this.axjd.ouu() && this.axjd.oxe()) {
                    this.axjd.oxd();
                }
                bl = this.oyi();
                break;
            }
            default: {
                assert (false) : this.axix;
                break;
            }
        }
        this.axix = SFDragDropServer$STATE.IDLE;
        this.axio.say();
        if (!bl && this.axit.ouu()) {
            if (this.axjb.ouu()) {
                this.axit.aad(this.axjb);
                this.axit.abk(this.axjc);
                if (this.axiu != null) {
                    this.axiu.lyo();
                }
            } else {
                this.axit.ous();
            }
            if (this.axiu != null && ((SFComponent)((Object)this.axiu)).ouu()) {
                this.axiu.lyp();
            }
        }
        this.axit = null;
        this.aaf(null);
        this.axjb = null;
    }

    private boolean oyi() {
        if (this.axiz == null || !this.axiz.ouu()) {
            return false;
        }
        if (!((jzv)((Object)this.axiz)).aab(this.axit)) {
            return false;
        }
        if (this.axiu != null) {
            return this.axiu.aaa(this.axiz, false);
        }
        return true;
    }

    private void oyj() {
        assert (this.axin.pad());
        assert (this.axix == SFDragDropServer$STATE.CHECKING);
        SFPoint sFPoint = this.axin.pai();
        int n = sFPoint.X * sFPoint.X + sFPoint.Y * sFPoint.Y;
        if (n >= this.axiw) {
            this.axiy = this.axit.ovk().newSubtracted(sFPoint);
            this.axjc = this.axit.ovm();
            this.axix = SFDragDropServer$STATE.ACTIVE;
            this.axio.say();
            this.axit.aad(this.axjd);
            this.axjd.oxc();
            if (this.axiu != null) {
                this.axiu.lyn();
            }
            this.oyk();
        }
    }

    private void oyk() {
        if (!this.axin.pad() || this.axix != SFDragDropServer$STATE.ACTIVE || this.axin.ozq() != this.axjd) {
            return;
        }
        SFPoint sFPoint = this.axin.pah().newSubtracted(this.axiy);
        this.axit.abk(sFPoint);
        kay kay2 = null;
        kay kay3 = this.axjb;
        if (!(kay3 instanceof kom)) {
            kay3 = kay3.owr();
        }
        if (this.aae(kay3)) {
            kay2 = kay3;
        } else {
            for (kay3 = (kay)kay3.aaa(kay3.ovk(), lay.class); kay3 != null; kay3 = (kay)kay3.aaa(kay3.ovk(), kay.class)) {
                if (!this.aae(kay3)) continue;
                kay2 = kay3;
            }
        }
        if (kay2 != null && this.axiu != null && !this.axiu.aaa(kay2, true)) {
            kay2 = null;
        }
        this.aaf(kay2);
        if (this.axiu != null) {
            this.axiu.lyo();
        }
    }

    public void oyl() {
        switch (this.axix.ordinal()) {
            case 1: {
                this.oyj();
                break;
            }
            case 2: {
                this.oyk();
                break;
            }
        }
    }

    private void bal(boolean bl) {
        this.axin.oyv().aaa(bl, this.axir);
        this.axin.oyw().aaa(bl, this.axis);
    }
}

