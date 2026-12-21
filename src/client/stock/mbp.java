// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.util.SFVector3;

public class mbp
extends mbb {
    private String kxo = null;
    private String gql = null;
    private SFVector3 gqn = null;
    private float gqo = 0.0f;
    private int kvh = -1;
    private boolean kvi = false;
    private long kvj = 0L;
    private mbn[] bjbs = null;
    private int kxq = SFCityType.Unknown.ordinal();
    private double kxr = 0.0;

    private mbp() {
    }

    public mbp(bml bml2) {
        this.aaf(bml2);
    }

    public bml qsk() {
        bml bml2 = new bml();
        bml2.ajn(this.kxo);
        bml2.aev(this.gql);
        bml2.abs(this.gqn);
        bml2.abo(this.gqo);
        bml2.atu(this.kvh);
        bml2.aaa(this.qsl());
        bml2.aug(this.kxq);
        bml2.aht(this.kvi);
        bml2.aat(this.kvj);
        bml2.acu(this.kxr);
        return bml2;
    }

    private bmk[] qsl() {
        ArrayList arrayList = ner.dwb(this.bjbs.length);
        for (mbn mbn2 : this.bjbs) {
            arrayList.add(mbn2.qsj());
        }
        return arrayList.toArray(new bmk[arrayList.size()]);
    }

    private void aaf(bml bml2) {
        this.kxo = bml2.eaa();
        this.gql = bml2.dxa();
        this.gqn = bml2.dxc();
        this.gqo = bml2.dxb();
        this.kvh = bml2.dxg();
        this.bjbs = this.afd(bml2.dzu());
        this.kxq = bml2.dzz();
        this.kvi = bml2.dzv();
        this.kvj = bml2.dxe();
        this.kxr = bml2.dzw();
    }

    private mbn[] afd(List list) {
        ArrayList arrayList = ner.dwb(list.size());
        for (bmk bmk2 : list) {
            arrayList.add(new mbn(bmk2));
        }
        return arrayList.toArray(new mbn[arrayList.size()]);
    }

    public String dxa() {
        return this.gql;
    }

    public mbn[] qsm() {
        return this.bjbs;
    }
}

