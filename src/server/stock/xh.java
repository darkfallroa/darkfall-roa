// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.util.SFGUID;

public class xh
extends dbm {
    private String fG = null;
    private SFGUID kb = null;
    private int iF = SFCityType.Unknown.ordinal();
    private int WH = -1;

    xh() {
        super(19973);
    }

    public SFGUID el() {
        return this.kb;
    }

    public void r(SFGUID sFGUID) {
        this.kb = sFGUID;
    }

    public int pd() {
        return this.WH;
    }

    public void ct(int n2) {
        this.WH = n2;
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

