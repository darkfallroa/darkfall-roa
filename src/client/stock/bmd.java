// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bmd
extends cgf {
    protected String gql = null;
    protected String kvf = null;
    protected SFGUID kvg = null;
    protected SFVector3 gqn = null;
    private int kvh = -1;
    protected float gqo = 0.0f;
    protected boolean kvi = false;
    protected long kvj = 0L;
    protected SFCityType kvk = SFCityType.Unknown;

    public bmd() {
        this.ObjectType = 105;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        super.receiveMessage(sFMessageBase);
    }

    public String dxa() {
        return this.gql;
    }

    public void aev(String string) {
        this.gql = string;
    }

    public float dxb() {
        return this.gqo;
    }

    public void abo(float f) {
        this.gqo = f;
    }

    public SFVector3 dxc() {
        return this.gqn;
    }

    public void abs(SFVector3 sFVector3) {
        this.gqn = sFVector3;
    }

    public boolean dxd() {
        return this.kvi;
    }

    public void aht(boolean bl) {
        this.kvi = bl;
    }

    public void aat(long l) {
        this.kvj = l;
    }

    public long dxe() {
        return this.kvj;
    }

    public SFGUID dxf() {
        return this.kvg;
    }

    public void ajx(SFGUID sFGUID) {
        this.kvg = sFGUID;
    }

    public int dxg() {
        return this.kvh;
    }

    public void atu(int n) {
        this.kvh = n;
    }

    public String dxh() {
        return this.kvf;
    }

    public void ajh(String string) {
        this.kvf = string;
    }

    public SFCityType dxi() {
        if (this.kvk == null) {
            return SFCityType.Unknown;
        }
        return this.kvk;
    }

    public void aaa(SFCityType sFCityType) {
        this.kvk = sFCityType;
    }
}

