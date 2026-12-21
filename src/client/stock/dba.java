// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dba {
    private SFGUID lms = null;
    private SFGUID jmw = null;
    private int gqj = 0;
    private int lmv = 0;
    private SFVector3 gqn = null;
    private float gqo = 0.0f;
    private String gql = null;
    private SFCityType kvk = SFCityType.FactionCity;
    private nmc lna = new nmc("CITY NAME");

    public SFGUID bod() {
        return this.lms;
    }

    public void als(SFGUID sFGUID) {
        this.lms = sFGUID;
    }

    public SFGUID ehs() {
        return this.jmw;
    }

    public void alr(SFGUID sFGUID) {
        this.jmw = sFGUID;
    }

    public int eht() {
        return this.gqj;
    }

    public void aln(int n) {
        this.gqj = n;
    }

    public int ehv() {
        return this.lmv;
    }

    public void avg(int n) {
        this.lmv = n;
    }

    public SFVector3 dxc() {
        return this.gqn;
    }

    public void abs(SFVector3 sFVector3) {
        this.gqn = sFVector3;
    }

    public float dxb() {
        return this.gqo;
    }

    public void abo(float f) {
        this.gqo = f;
    }

    public String dxa() {
        return this.gql;
    }

    public void aev(String string) {
        this.gql = string;
        if (this.gql != null) {
            this.lna = new nmc(this.gql);
        }
    }

    public SFCityType dxi() {
        return this.kvk;
    }

    public void aaa(SFCityType sFCityType) {
        this.kvk = sFCityType;
    }

    public nmc eia() {
        return this.lna;
    }

    private dba() {
    }

    public static dba aaa(gmw gmw2) {
        dba dba2 = new dba();
        dba2.alr(gmw2.jmw);
        dba2.als(gmw2.lms);
        dba2.abs(gmw2.gqn);
        dba2.abo(gmw2.gqo);
        dba2.aln(gmw2.gqj);
        dba2.avg(gmw2.lmv);
        dba2.aev(gmw2.gql);
        dba2.aaa(SFCityType.getValueByOrdinal(gmw2.afse));
        return dba2;
    }
}

