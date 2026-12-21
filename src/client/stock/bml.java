// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gamelogic.framework.object.level.SFLevelObject;
import spenefett.gamelogic.framework.object.level.SFLevelObject$Types;
import spenefett.util.SFVector3;

public class bml
extends SFLevelObject {
    private String kxo = null;
    private String gql = null;
    private SFVector3 gqn = null;
    private float gqo = 0.0f;
    private int kvh = -1;
    private bmk[] kxp = null;
    private boolean kvi = false;
    private long kvj = 0L;
    private int kxq = SFCityType.Unknown.ordinal();
    private double kxr = 0.0;

    public bml() {
        this.ouk = SFLevelObject$Types.CITY;
    }

    public List dzu() {
        ArrayList arrayList = ner.dwb(this.kxp.length);
        for (bmk bmk2 : this.kxp) {
            arrayList.add(bmk2);
        }
        return arrayList;
    }

    public void abk(List list) {
        this.kxp = new bmk[list.size()];
        list.toArray(this.kxp);
    }

    public String dxa() {
        return this.gql;
    }

    public void aev(String string) {
        this.gql = string;
    }

    public void aht(boolean bl) {
        this.kvi = bl;
    }

    public boolean dzv() {
        return this.kvi;
    }

    public void aat(long l) {
        this.kvj = l;
    }

    public long dxe() {
        return this.kvj;
    }

    public double dzw() {
        return this.kxr;
    }

    public void acu(double d) {
        this.kxr = d;
    }

    public SFVector3 dxc() {
        return this.gqn;
    }

    public void abs(SFVector3 sFVector3) {
        this.gqn = sFVector3;
    }

    public boolean dzx() {
        if (this.kxp == null) {
            return false;
        }
        for (bmk bmk2 : this.kxp) {
            if (!bmk2.dyv()) continue;
            return true;
        }
        return false;
    }

    public bmk dzy() {
        for (bmk bmk2 : this.kxp) {
            if (!bmk2.dyv()) continue;
            return bmk2;
        }
        return null;
    }

    public float dxb() {
        return this.gqo;
    }

    public void abo(float f) {
        this.gqo = f;
    }

    public int dxg() {
        return this.kvh;
    }

    public void atu(int n) {
        this.kvh = n;
    }

    public void aaa(bmk[] bmkArray) {
        this.kxp = bmkArray;
    }

    @Override
    public String toString() {
        return this.gql;
    }

    public int dzz() {
        return this.kxq;
    }

    public void aug(int n) {
        this.kxq = n;
    }

    public String eaa() {
        return this.kxo;
    }

    public void ajn(String string) {
        this.kxo = string;
    }
}

