// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.util.SFGUID;

public class ewd
extends ewy
implements ekp {
    private int nhn = -1;
    private boolean afsd = false;
    private String gql = null;
    private SFGUID lms = null;
    private int kxq = SFCityType.Unknown.ordinal();

    ewd() {
        super(18697);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public boolean kqb() {
        return this.afsd;
    }

    public void avm(boolean bl) {
        this.afsd = bl;
    }

    public SFGUID bod() {
        return this.lms;
    }

    public void als(SFGUID sFGUID) {
        this.lms = sFGUID;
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

