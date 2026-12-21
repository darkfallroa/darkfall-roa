// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class iao {
    private SFGUID adm;
    private SFVector3 dHD;
    private String dHB;
    private String iHk;
    private List iIa = kvs.cgy();

    public final SFGUID bAu() {
        return this.adm;
    }

    public final void jB(SFGUID sFGUID) {
        this.adm = sFGUID;
    }

    public final SFVector3 bAv() {
        return this.dHD;
    }

    public final void cm(SFVector3 sFVector3) {
        this.dHD = sFVector3;
    }

    public final String bAw() {
        return this.dHB;
    }

    public final hbe bAx() {
        return new fsj(this.bAw());
    }

    public final void no(String string) {
        this.dHB = string;
    }

    public final String bzO() {
        return this.iHk;
    }

    public final void nj(String string) {
        this.iHk = string;
    }

    public final List bAy() {
        return this.iIa;
    }

    public final void aO(List list) {
        this.iIa = list;
    }

    public final void h(SFVector3[] sFVector3Array) {
        if (sFVector3Array == null) {
            return;
        }
        for (SFVector3 sFVector3 : sFVector3Array) {
            if (sFVector3 == null) continue;
            this.iIa.add(sFVector3);
        }
    }
}

