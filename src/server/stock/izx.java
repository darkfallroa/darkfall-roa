// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class izx
extends jnc
implements hbm {
    int bu = -1;
    public SFGUID[] jfW = null;

    izx() {
        super(13868);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public SFGUID[] bMS() {
        return this.jfW;
    }

    public void n(SFGUID[] sFGUIDArray) {
        this.jfW = sFGUIDArray;
    }
}

