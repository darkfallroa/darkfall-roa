// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class evx
extends ewy {
    private SFGUID lms = null;
    private SFGUID jmw = null;
    private float lmt = 0.0f;
    private float lmu = 0.0f;
    private int gqj = 0;
    private int lmv = 0;
    private SFVector3 gqn = null;
    private float gqo = 0.0f;
    private String gql = null;
    private int kxq = 0;
    private boolean agfy = false;

    evx() {
        super(18700);
    }

    public SFGUID ehs() {
        return this.jmw;
    }

    public void alr(SFGUID sFGUID) {
        this.jmw = sFGUID;
    }

    public SFGUID bod() {
        return this.lms;
    }

    public void als(SFGUID sFGUID) {
        this.lms = sFGUID;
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

    public int eht() {
        return this.gqj;
    }

    public void aln(int n) {
        this.gqj = n;
    }

    public float ehu() {
        return this.lmu;
    }

    public void afw(float f) {
        this.lmu = f;
    }

    public int ehv() {
        return this.lmv;
    }

    public void avg(int n) {
        this.lmv = n;
    }

    public float ehw() {
        return this.lmt;
    }

    public void afx(float f) {
        this.lmt = f;
    }

    public String dxa() {
        return this.gql;
    }

    public void aev(String string) {
        this.gql = string;
    }

    public SFCityType dxi() {
        return SFCityType.getValueByOrdinal(this.kxq);
    }

    public void aaa(SFCityType sFCityType) {
        this.kxq = sFCityType.ordinal();
    }

    public boolean isLawless() {
        return this.agfy;
    }

    public void avw(boolean bl) {
        this.agfy = bl;
    }
}

