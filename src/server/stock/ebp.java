// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ebp
extends kjj
implements hbm {
    private int bu = -1;
    private SFGUID drH = null;
    private jlu fdD = null;

    ebp() {
        super(20226);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public SFGUID aad() {
        return this.drH;
    }

    public void dW(SFGUID sFGUID) {
        this.drH = sFGUID;
    }

    public jlu azT() {
        return this.fdD;
    }

    public void a(jlu jlu2) {
        this.fdD = jlu2;
    }
}

