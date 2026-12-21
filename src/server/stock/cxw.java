// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class cxw {
    private SFGUID egp = null;
    private SFVector3 egq = null;
    private SFVector3 egr = null;
    final /* synthetic */ gqn egs;

    public cxw(gqn gqn2, SFGUID sFGUID, SFVector3 sFVector3, SFVector3 sFVector32) {
        this.egs = gqn2;
        this.egp = new SFGUID(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID());
        this.egq = new SFVector3(sFVector3);
        this.egr = new SFVector3(sFVector32);
    }

    public SFGUID alC() {
        return this.egp;
    }

    public SFVector3 alD() {
        return this.egq;
    }

    public SFVector3 alE() {
        return this.egr;
    }
}

