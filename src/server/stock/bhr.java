// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class bhr
extends jnc
implements hbm {
    private int bu = -1;
    private String[] csK = null;
    private SFGUID[] aCu = null;

    public bhr() {
        super(13936);
    }

    public String[] getNames() {
        return this.csK;
    }

    public void i(String[] stringArray) {
        this.csK = stringArray;
    }

    public SFGUID[] Mo() {
        return this.aCu;
    }

    public void c(SFGUID[] sFGUIDArray) {
        this.aCu = sFGUIDArray;
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }
}

