// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gamelogic.framework.object.level.SFLevelObject$Types;
import spenefett.util.SFVector3;

public class alr
extends ckm {
    private String aHa = null;
    private String fG = null;
    private SFVector3 aHb = null;
    private float aHc = 0.0f;
    private int WH = -1;
    private gfh[] aHd = null;
    private int iF = SFCityType.Unknown.ordinal();

    public alr() {
        this.dHF = SFLevelObject$Types.CITY;
    }

    public List zk() {
        ArrayList arrayList = kvs.Il(this.aHd.length);
        for (gfh gfh2 : this.aHd) {
            arrayList.add(gfh2);
        }
        return arrayList;
    }

    public void v(List list) {
        this.aHd = new gfh[list.size()];
        list.toArray(this.aHd);
    }

    public String pe() {
        return this.fG;
    }

    public void bp(String string) {
        this.fG = string;
    }

    public SFVector3 zl() {
        return this.aHb;
    }

    public void E(SFVector3 sFVector3) {
        this.aHb = sFVector3;
    }

    public boolean zm() {
        if (this.aHd == null) {
            return false;
        }
        for (gfh gfh2 : this.aHd) {
            if (!gfh2.bcJ()) continue;
            return true;
        }
        return false;
    }

    public float zn() {
        return this.aHc;
    }

    public void bp(float f2) {
        this.aHc = f2;
    }

    public int pd() {
        return this.WH;
    }

    public void ct(int n2) {
        this.WH = n2;
    }

    public void a(gfh[] gfhArray) {
        this.aHd = gfhArray;
    }

    @Override
    public String toString() {
        return this.fG;
    }

    public int pf() {
        return this.iF;
    }

    public void cu(int n2) {
        this.iF = n2;
    }

    public String zo() {
        return this.aHa;
    }

    public void cp(String string) {
        this.aHa = string;
    }
}

