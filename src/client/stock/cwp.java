// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class cwp
extends cgf
implements cgj {
    private cuv oxy = null;
    private cwq sbm = null;
    private SFGameTime ihy = null;

    public cuv fvk() {
        return this.oxy;
    }

    public void aaa(cuv cuv2) {
        this.oxy = cuv2;
        this.hly();
    }

    public cwq hlw() {
        return this.sbm;
    }

    @Override
    public void cleanUp() {
        if (this.sbm != null) {
            this.MessageDelegator.aoi(this.sbm.getGUID());
            this.sbm = null;
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.ihy = sFGameTime;
        if (SFDarkfallConfig.saf() || this.GUID.getNodeID() == 7000) {
            return;
        }
        if (this.sbm != null) {
            this.sbm.doTick(sFGameTime);
        }
    }

    public void gta() {
        this.oxy = null;
        if (SFDarkfallConfig.saf() || this.GUID.getNodeID() == 7000) {
            return;
        }
        if (this.sbm != null) {
            this.MessageDelegator.aoi(this.sbm.getGUID());
            this.sbm = null;
        }
    }

    public void hlx() {
        if (this.sbm != null) {
            this.sbm.hlx();
        }
    }

    private void hly() {
        assert (this.oxy != null);
        if (SFGamelogicInfo.sby().adz(this.oxy.getResourceType(), SFResourceConstants.ucs)) {
            this.sbm = new cwq();
            this.sbm.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.sbm);
            this.sbm.aaa(this.oxy);
        }
    }
}

