// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ve
extends jnc {
    private int bu = -1;
    private SFGUID L = null;

    ve() {
        super(13841);
    }

    public SFGUID nu() {
        return this.L;
    }

    public void ai(SFGUID sFGUID) {
        this.L = sFGUID;
    }

    public void j(int n2) {
        this.bu = n2;
    }

    public int ac() {
        return this.bu;
    }
}

