// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lfl
extends lfp {
    public final kag bbtp;
    public final lfo bbtq;
    public final boolean bbtr;
    public final boolean bbts;
    private boolean Initialized;
    private boolean apto;
    private String[] apdl;
    private ndk[] aoxq;

    public lfl(kbr kbr2, String string, kag kag2, lfo lfo2, boolean bl, boolean bl2) {
        super(kbr2, string, SFPoint.ZERO, SFSize.btwg, SFControlButton$Mode.Toggle, lfo2.bbtw, kag2.mth());
        this.bbtp = kag2;
        this.bbtq = lfo2;
        this.bbtr = bl;
        this.bbts = bl2;
    }

    public void vec() {
        this.setText(this.bbtp.mth());
    }

    public void bar(boolean bl) {
        if (bl == this.apto) {
            return;
        }
        this.apto = bl;
        if (this.Initialized) {
            this.pvt();
        }
    }

    public boolean pvs() {
        return this.apto;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        assert (this.ovj() instanceof kwm);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
        this.mag();
        this.msh();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        this.Initialized = false;
        super.cne();
    }

    @Override
    public void lys() {
        kay kay2 = this.ovj();
        if (kay2 instanceof kwm) {
            kwm kwm2 = (kwm)kay2;
            kwm2.aaa(this.bbtp, true);
        }
    }

    @Override
    public String toString() {
        return null;
    }

    @Override
    public void lzw() {
        assert (this.Initialized);
        super.lzw();
        this.mag();
    }

    @Override
    public void lyq() {
        super.lyq();
    }

    @Override
    public void lxz() {
        super.lxz();
    }

    @Override
    public void lzj() {
        if (this.bbts || this.bbtr) {
            this.axfv.aaa(this.uxi(), this.uxj());
        }
        super.lzj();
    }

    protected String[] uxi() {
        return this.apdl;
    }

    protected ndk[] uxj() {
        return this.aoxq;
    }

    @Override
    public void oww() {
        if (this.bbtr) {
            this.lzk();
        }
        super.oww();
    }

    protected void pvt() {
        assert (this.Initialized);
        this.mag();
    }

    protected void lzk() {
    }

    protected void lzl() {
    }

    private void mag() {
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }

    private void msh() {
        String[] stringArray = new String[]{"Options", "Close Tab"};
        ndk[] ndkArray = new ndk[]{new lfm(this), new lfn(this)};
        if (this.bbtr && this.bbts) {
            this.apdl = Arrays.copyOf(stringArray, 2);
            this.aoxq = Arrays.copyOf(ndkArray, 2);
        } else if (this.bbts) {
            this.apdl = Arrays.copyOf(stringArray, 1);
            this.aoxq = Arrays.copyOf(ndkArray, 1);
        }
    }
}

