// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bpg {
    private SFGUID lzm;
    private SFVector3 lzn;
    private String lzo;
    private String lzh;
    private List lzp = ner.rzj();

    public final SFGUID equ() {
        return this.lzm;
    }

    public final void anr(SFGUID sFGUID) {
        this.lzm = sFGUID;
    }

    public final SFVector3 eqv() {
        return this.lzn;
    }

    public final void acv(SFVector3 sFVector3) {
        this.lzn = sFVector3;
    }

    public final String eqw() {
        return this.lzo;
    }

    public final nlg eqx() {
        return new nmc(this.eqw());
    }

    public final void ajz(String string) {
        this.lzo = string;
    }

    public final String eqy() {
        return this.lzh;
    }

    public final void aka(String string) {
        this.lzh = string;
    }

    public final List eqz() {
        return this.lzp;
    }

    public final void abs(List list) {
        this.lzp = list;
    }

    public final void aad(SFVector3[] sFVector3Array) {
        if (sFVector3Array == null) {
            return;
        }
        for (SFVector3 sFVector3 : sFVector3Array) {
            if (sFVector3 == null) continue;
            this.lzp.add(sFVector3);
        }
    }
}

