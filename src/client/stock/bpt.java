// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bpt {
    private SFGUID mde = null;
    private SFVector3 mdf = null;
    private SFVector3 mdg = null;

    public bpt(bps bps2, SFGUID sFGUID, SFVector3 sFVector3, SFVector3 sFVector32) {
        this.mde = new SFGUID(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID());
        this.mdf = new SFVector3(sFVector3);
        this.mdg = new SFVector3(sFVector32);
    }

    public SFGUID ess() {
        return this.mde;
    }

    public SFVector3 est() {
        return this.mdf;
    }

    public SFVector3 esu() {
        return this.mdg;
    }
}

