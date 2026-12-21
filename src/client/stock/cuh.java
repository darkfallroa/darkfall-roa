// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.creature.player.SFFirstPersonViewManager;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class cuh {
    private SFGUID rnk;
    private SFGUID rnl;
    private String rnm;
    private String rnn;
    private boolean rno;
    private SFVector3 rnp;
    private SFVector3 rnq;
    public cjc rnr;

    public cuh(SFFirstPersonViewManager sFFirstPersonViewManager) {
    }

    public SFGUID her() {
        return this.rnk;
    }

    public void awv(SFGUID sFGUID) {
        this.rnk = sFGUID;
    }

    public SFGUID hes() {
        return this.rnl;
    }

    public void aww(SFGUID sFGUID) {
        this.rnl = sFGUID;
    }

    public boolean het() {
        return this.rno;
    }

    public void aou(boolean bl) {
        this.rno = bl;
    }

    public String heu() {
        return this.rnm;
    }

    public void aol(String string) {
        this.rnm = string;
    }

    public final String hev() {
        return this.rnn;
    }

    public final void aom(String string) {
        this.rnn = string;
    }

    public final SFVector3 hew() {
        return this.rnp;
    }

    public final void aen(SFVector3 sFVector3) {
        this.rnp = sFVector3;
    }

    public final SFVector3 hex() {
        return this.rnq;
    }

    public final void aeo(SFVector3 sFVector3) {
        this.rnq = sFVector3;
    }
}

