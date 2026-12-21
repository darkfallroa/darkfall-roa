// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class gco
extends gcq {
    public static final int aisr = -2;
    private SFGUID qbl;
    private int ResourceType = -1;

    public gco() {
        super(30723);
    }

    public boolean dwj() {
        return this.qbl != null && (this.lgr() || this.lgq());
    }

    private boolean lgq() {
        return this.ResourceType == -2;
    }

    public boolean lgr() {
        return SFGamelogicInfo.sby().adz(this.ResourceType, SFResourceConstants.vfy);
    }

    public SFGUID gke() {
        return this.qbl;
    }

    public void avs(SFGUID sFGUID) {
        this.qbl = sFGUID;
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public void aai(int n) {
        this.ResourceType = n;
    }
}

