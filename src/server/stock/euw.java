// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.util.SFVector3;

public class euw
extends dox {
    private String aHa = null;
    private String fG = null;
    private SFVector3 aHb = null;
    private float aHc = 0.0f;
    private int WH = -1;
    private cak[] fCt = null;
    private int iF = SFCityType.Unknown.ordinal();

    private euw() {
    }

    public euw(alr alr2) {
        this.b(alr2);
    }

    public alr aIy() {
        alr alr2 = new alr();
        alr2.cp(this.aHa);
        alr2.bp(this.fG);
        alr2.E(this.aHb);
        alr2.bp(this.aHc);
        alr2.ct(this.WH);
        alr2.a(this.aIz());
        alr2.cu(this.iF);
        return alr2;
    }

    private gfh[] aIz() {
        ArrayList arrayList = kvs.Il(this.fCt.length);
        for (cak cak2 : this.fCt) {
            arrayList.add(cak2.aaM());
        }
        return arrayList.toArray(new gfh[arrayList.size()]);
    }

    private void b(alr alr2) {
        this.aHa = alr2.zo();
        this.fG = alr2.pe();
        this.aHb = alr2.zl();
        this.aHc = alr2.zn();
        this.WH = alr2.pd();
        this.fCt = this.ai(alr2.zk());
        this.iF = alr2.pf();
    }

    private cak[] ai(List list) {
        ArrayList arrayList = kvs.Il(list.size());
        for (gfh gfh2 : list) {
            arrayList.add(new cak(gfh2));
        }
        return arrayList.toArray(new cak[arrayList.size()]);
    }

    public String pe() {
        return this.fG;
    }
}

