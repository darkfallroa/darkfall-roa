// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.util.SFGUID;

public class kqb
extends lxm
implements hbm {
    private int bu = -1;
    private boolean aYU = false;
    private String fG = null;
    private SFGUID kb = null;
    private int iF = SFCityType.Unknown.ordinal();

    kqb() {
        super(18697);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public boolean Cv() {
        return this.aYU;
    }

    public void bu(boolean bl2) {
        this.aYU = bl2;
    }

    public SFGUID el() {
        return this.kb;
    }

    public void r(SFGUID sFGUID) {
        this.kb = sFGUID;
    }

    public String pe() {
        return this.fG;
    }

    public void bp(String string) {
        this.fG = string;
    }

    public int pf() {
        return this.iF;
    }

    public void cu(int n2) {
        this.iF = n2;
    }
}

