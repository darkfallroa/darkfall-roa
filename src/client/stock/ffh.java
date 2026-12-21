// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.util.SFGUID;

public class ffh
extends fgl {
    private String gql = null;
    private SFGUID lms = null;
    private int kxq = SFCityType.Unknown.ordinal();
    private int kvh = -1;

    ffh() {
        super(19973);
    }

    public SFGUID bod() {
        return this.lms;
    }

    public void als(SFGUID sFGUID) {
        this.lms = sFGUID;
    }

    public int dxg() {
        return this.kvh;
    }

    public void atu(int n) {
        this.kvh = n;
    }

    public String dxa() {
        return this.gql;
    }

    public void aev(String string) {
        this.gql = string;
    }

    public int dzz() {
        return this.kxq;
    }

    public void aug(int n) {
        this.kxq = n;
    }
}

