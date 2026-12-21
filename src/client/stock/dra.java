// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.traderoutesystem.SFTradeRouteSystemType;
import spenefett.util.SFGUID;

public class dra {
    private String ywl;
    private SFGUID ywm;
    private String ywn;
    private SFTradeRouteSystemType ywo = SFTradeRouteSystemType.NO_TYPE;
    private List ywp = ner.rzj();

    public dqz jlh() {
        for (dqz dqz2 : this.ywp) {
            if (!dqz2.jkz()) continue;
            return dqz2;
        }
        return null;
    }

    public dqz jli() {
        for (dqz dqz2 : this.ywp) {
            if (!dqz2.jla()) continue;
            return dqz2;
        }
        return null;
    }

    public dqz jlj() {
        for (dqz dqz2 : this.ywp) {
            if (!dqz2.jlb()) continue;
            return dqz2;
        }
        return null;
    }

    public boolean jlk() {
        return this.jlh() != null;
    }

    public boolean jll() {
        return this.jli() != null;
    }

    public boolean jlm() {
        return this.jlj() != null;
    }

    public final SFTradeRouteSystemType jln() {
        return this.ywo;
    }

    public final void aaa(SFTradeRouteSystemType sFTradeRouteSystemType) {
        this.ywo = sFTradeRouteSystemType;
    }

    public final List jlo() {
        return this.ywp;
    }

    public final void adc(List list) {
        this.ywp = list;
    }

    public final void aaa(dqz dqz2) {
        this.ywp.add(dqz2);
    }

    public final String jlp() {
        return this.ywl;
    }

    public final void arr(String string) {
        this.ywl = string;
    }

    public final SFGUID jlq() {
        return this.ywm;
    }

    public final void bcs(SFGUID sFGUID) {
        this.ywm = sFGUID;
    }

    public final String jlr() {
        return this.ywn;
    }

    public final void ars(String string) {
        this.ywn = string;
    }
}

