// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ixp
extends kwm
implements jzv {
    private boolean Initialized;

    public ixp(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kwo kwo2, boolean bl, boolean bl2) {
        super(kbr2, string, sFPoint, sFSize, kwo2, bl, bl2);
    }

    public boolean aaa(hju hju2, boolean bl) {
        kay kay2 = this.noq().anuw.otp();
        if (kay2 != this) {
            return false;
        }
        if (!bl) {
            int n = this.acc(this.ovk());
            if (n == -1 || n >= this.baoo.size()) {
                n = this.baoo.size();
            }
            int n2 = this.aaf(hju2.bbtp);
            this.baoo.remove(hju2);
            if (n >= n2) {
                --n;
            }
            hju2.aad(this);
            this.baoo.add(n, hju2);
            this.abp(-1, false);
            this.abp(n, true);
        }
        return true;
    }

    @Override
    public boolean aab(SFComponent sFComponent) {
        return sFComponent instanceof hju;
    }

    @Override
    public void mot() {
    }

    @Override
    public void mou() {
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        this.Initialized = false;
        super.cne();
    }

    @Override
    protected lfl aaa(kag kag2, String string) {
        return new hju(this.noq(), string, kag2, this.baon.baoz, this.baoq, this.baor);
    }

    protected final SFGuiDarkfall noq() {
        return (SFGuiDarkfall)this.axfv;
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

