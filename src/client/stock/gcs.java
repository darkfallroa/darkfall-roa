// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class gcs
extends gcq {
    public static final int aiss = 1;
    public static final int aist = 2;
    public static final int aisu = 3;
    public static final int aisv = 4;
    public static final int aisw = 5;
    public static final int aisx = 6;
    public static final int aisy = 7;
    private SFGUID ezz = null;
    private int rjq = -1;
    private SFVector3 qaw;
    private SFGUID qbl;
    private SFGUID dbz;
    private int ResourceType = -1;

    public gcs() {
        super(30722);
    }

    public int kkn() {
        return this.rjq;
    }

    public void chy(int n) {
        this.rjq = n;
    }

    public SFVector3 gjw() {
        return this.qaw;
    }

    public void aeg(SFVector3 sFVector3) {
        this.qaw = sFVector3;
    }

    public SFGUID gke() {
        return this.qbl;
    }

    public void avs(SFGUID sFGUID) {
        this.qbl = sFGUID;
    }

    public SFGUID boo() {
        return this.dbz;
    }

    public void avt(SFGUID sFGUID) {
        this.dbz = sFGUID;
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public void aai(int n) {
        this.ResourceType = n;
    }

    public SFGUID bok() {
        return this.ezz;
    }

    public void avr(SFGUID sFGUID) {
        this.ezz = sFGUID;
    }

    public boolean dwj() {
        switch (this.rjq) {
            case 1: {
                return this.lgs();
            }
            case 3: 
            case 4: 
            case 7: {
                return this.lgt();
            }
            case 2: {
                return this.lgu();
            }
            case 5: {
                return this.lgv();
            }
            case 6: {
                return this.lgw();
            }
        }
        nhv.acz("SFObeliskStatusUpdateMessage", String.format("Unhandled operation validation!! Operation type: %d", this.rjq));
        return false;
    }

    private boolean lgs() {
        if (this.dbz == null) {
            return false;
        }
        return this.lgx();
    }

    private boolean lgt() {
        if (this.dbz == null) {
            return false;
        }
        return this.lgx();
    }

    private boolean lgu() {
        if (this.dbz == null) {
            return false;
        }
        if (this.qbl == null) {
            return false;
        }
        return this.lgx();
    }

    private boolean lgv() {
        if (this.dbz == null) {
            return false;
        }
        if (this.qbl == null) {
            return false;
        }
        return this.lgx();
    }

    private boolean lgw() {
        if (this.qbl == null) {
            return false;
        }
        return this.lgx();
    }

    private boolean lgx() {
        if (this.ezz == null) {
            this.avt("Null obeliskGUID");
            return false;
        }
        if (!SFGamelogicInfo.sby().adz(this.ResourceType, SFResourceConstants.vfy)) {
            this.avt(String.format("Resource type [%d] is not an obelisk", this.ResourceType));
            return false;
        }
        if (this.qaw == null) {
            this.avt("Null location");
            return false;
        }
        return true;
    }

    private void avt(String string) {
        nhv.acz("SFObeliskStatusUpdateMessage", string);
    }

    @Override
    public String toString() {
        return "SFObeliskStatusUpdateMessage{ObeliskGUID=" + String.valueOf(this.ezz) + ", OperationType=" + this.rjq + ", Location=" + String.valueOf(this.qaw) + ", AltarGUID=" + String.valueOf(this.qbl) + ", PSOGUID=" + String.valueOf(this.dbz) + ", ResourceType=" + this.ResourceType + "}";
    }
}

