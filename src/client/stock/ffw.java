// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.util.SFVector3;

public class ffw
extends fgl {
    private int lnp = 0;
    private String fjk = null;
    private String gql = null;
    private SFVector3 gqn = null;
    private float gqo = 0.0f;
    private int loj = 0;
    private int kxq = 0;

    public int eii() {
        return this.lnp;
    }

    public void avi(int n) {
        this.lnp = n;
    }

    public String awc() {
        return this.fjk;
    }

    public void acy(String string) {
        this.fjk = string;
    }

    public String dxa() {
        return this.gql;
    }

    public void aev(String string) {
        this.gql = string;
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

    public int eis() {
        return this.loj;
    }

    public void avm(int n) {
        this.loj = n;
    }

    public SFCityType dxi() {
        return SFCityType.getValueByOrdinal(this.kxq);
    }

    public void aaa(SFCityType sFCityType) {
        this.kxq = sFCityType.ordinal();
    }

    public ffw() {
        super(20002);
    }
}

