// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public abstract class kqw
extends kay {
    private boolean Initialized;
    private int axnh;

    public final void plp() {
        assert (this.Initialized);
        if (this.axnh > 0) {
            return;
        }
        ++this.axnh;
        this.plq();
        --this.axnh;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.plp();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lzw() {
        assert (this.Initialized);
        super.lzw();
        this.plp();
    }

    protected abstract void plq();

    protected kqw(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize) {
        super(kbr2, string, sFPoint, sFSize);
    }
}

