// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class clu {
    private SFGUID ezz;
    private SFGUID fid;
    private SFVector3 qaw;
    private SFGUID qbl;
    private SFGUID dbz;
    private long qbm = 0L;
    private int ResourceType = -1;
    private boolean qbn = false;

    public boolean gkb() {
        return this.qbl == null && this.dbz == null;
    }

    public boolean gkc() {
        return this.qbl != null;
    }

    public boolean gkd() {
        return this.dbz != null;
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

    public long gkf() {
        return this.qbm;
    }

    public void aaz(long l) {
        this.qbm = l;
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

    public SFGUID bol() {
        return this.fid;
    }

    public void ahh(SFGUID sFGUID) {
        this.fid = sFGUID;
    }

    public boolean gkg() {
        return this.qbn;
    }

    public void ano(boolean bl) {
        this.qbn = bl;
    }

    public String toString() {
        return "SFObeliskPersistenceInfo{ObeliskGUID=" + String.valueOf(this.ezz) + ", PersistenceGUID=" + String.valueOf(this.fid) + ", Location=" + String.valueOf(this.qaw) + ", AltarGUID=" + String.valueOf(this.qbl) + ", PSOGUID=" + String.valueOf(this.dbz) + ", CreationTime=" + this.qbm + ", ResourceType=" + this.ResourceType + ", PendingDeletion=" + this.qbn + "}";
    }

    public String gkh() {
        int n = this.ezz == null ? -2 : this.ezz.getObjectGUID();
        return String.format("%d - %s at %s; %s; Created %d; %s", n, this.gkj(), this.qaw, this.gki(), this.qbm, this.gkg() ? "<< DELETE IN PROGRESS >>" : "");
    }

    private String gki() {
        ngx ngx2 = SFGamelogicInfo.sby().dxj(this.ResourceType);
        if (ngx2 == null) {
            nhv.acz("SFObeliskPersistenceInfo", String.format("getObeliskDisplayName: Invalid resource type [%d]!", this.ResourceType));
            return "Obelisk";
        }
        return ngx2.getDisplayName();
    }

    private String gkj() {
        if (this.qbl != null) {
            return String.format("[On altar %s]", this.qbl);
        }
        if (this.dbz != null) {
            return String.format("[On player %s]", this.dbz);
        }
        return "[On the ground]";
    }
}

