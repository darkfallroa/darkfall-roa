// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public class hew
extends cii {
    private int ResourceType = 0;
    private int ka = 0;
    private int jW = 0;
    private float oN = 0.0f;
    private int cRt = -1;
    private int cRs = -1;
    private boolean cRu = true;

    public hew() {
        super(SFStateObjectConstants$EventPropertyTypes.INVENTORY_ITEM);
        this.gUr = new hyr[13];
        this.gUr[0] = new hyr(this, 1);
        this.gUr[1] = new hyr(this, 2);
        this.gUr[2] = new hyr(this, 4);
        this.gUr[3] = new hyr(this, 64);
        this.gUr[4] = new hyr(this, 128);
        this.gUr[5] = new hyr(this, 256);
        this.gUr[6] = new jlt(this, 512);
        this.gUr[7] = new jlt(this, 1024);
        this.gUr[8] = new jlt(this, 2048);
        this.gUr[9] = new jlt(this, 4096);
        this.gUr[10] = new jlt(this, 8192);
        this.gUr[11] = new jlt(this, 16384);
        this.gUr[12] = new hyr(this, 32768);
    }

    public int br() {
        return this.ResourceType;
    }

    public void S(int n2) {
        this.ResourceType = n2;
    }

    public int WQ() {
        return this.ka;
    }

    public void jo(int n2) {
        this.ka = n2;
    }

    public int eo() {
        return this.jW;
    }

    public void aa(int n2) {
        this.jW = n2;
    }

    public float getWeight() {
        return this.oN;
    }

    public void setWeight(float f2) {
        this.oN = f2;
    }

    public int WS() {
        return this.cRt;
    }

    public void jq(int n2) {
        this.cRt = n2;
    }

    public int WR() {
        return this.cRs;
    }

    public void jp(int n2) {
        this.cRs = n2;
    }

    public boolean WU() {
        return this.cRu;
    }

    public void dG(boolean bl2) {
        this.cRu = bl2;
    }

    @Override
    public all cl(int n2) {
        gpo gpo2 = new gpo();
        gpo2.tj = this.aPj();
        gpo2.ka = this.ka;
        if (this.ur(1) > n2 && !this.gUq) {
            gpo2.aGI = 1;
            gpo2.GUID = this.GUID;
            gpo2.Mc = this.rL();
            gpo2.dFL = this.aek();
            gpo2.ResourceType = this.ResourceType;
            gpo2.ka = this.ka;
            gpo2.jW = this.jW;
            gpo2.oN = this.oN;
            gpo2.cRt = this.cRt;
            gpo2.cRs = this.cRs;
            gpo2.cRu = this.cRu;
            if (this.ur(4096) > n2) {
                gpo2.aGI |= 0x1000;
            }
            if (this.ur(512) > n2) {
                gpo2.aGI |= 0x200;
            }
            if (this.ur(8192) > n2) {
                gpo2.aGI |= 0x2000;
            }
            return gpo2;
        }
        if (this.ur(2) > n2 && !this.gUq) {
            gpo2.aGI |= 2;
            gpo2.GUID = this.GUID;
            gpo2.Mc = this.rL();
            gpo2.dFL = this.aek();
            gpo2.ResourceType = this.ResourceType;
            gpo2.ka = this.ka;
            gpo2.jW = this.jW;
            gpo2.oN = this.oN;
            gpo2.cRt = this.cRt;
            gpo2.cRs = this.cRs;
            gpo2.cRu = this.cRu;
        }
        if (this.ur(64) > n2) {
            gpo2.aGI |= 0x48;
            gpo2.GUID = this.GUID;
            gpo2.Mc = this.rL();
            gpo2.dFL = this.aek();
        }
        if (this.ur(256) > n2) {
            gpo2.aGI |= 0x108;
            gpo2.GUID = this.GUID;
            gpo2.oN = this.oN;
        }
        if (this.ur(512) > n2) {
            gpo2.aGI |= 0x208;
            gpo2.GUID = this.GUID;
            gpo2.cRt = this.cRt;
        }
        if (this.ur(1024) > n2) {
            gpo2.aGI |= 0x408;
            gpo2.GUID = this.GUID;
        }
        if (this.ur(2048) > n2) {
            gpo2.aGI |= 0x808;
            gpo2.GUID = this.GUID;
        }
        if (this.ur(4096) > n2) {
            gpo2.aGI |= 0x1008;
            gpo2.GUID = this.GUID;
            gpo2.cRu = this.cRu;
        }
        if (this.ur(128) > n2) {
            gpo2.aGI |= 0x88;
            gpo2.GUID = this.GUID;
            gpo2.jW = this.jW;
            gpo2.oN = this.oN;
        }
        if (this.ur(8192) > n2) {
            gpo2.aGI |= 0x2008;
            gpo2.GUID = this.GUID;
            gpo2.cRs = this.cRs;
        }
        if (this.ur(16384) > n2) {
            gpo2.aGI |= 0x4008;
            gpo2.GUID = this.GUID;
        }
        if (this.ur(32768) > n2) {
            gpo2.aGI |= 0x8008;
            gpo2.GUID = this.GUID;
            gpo2.cRt = this.cRt;
            gpo2.cRs = this.cRs;
        }
        if (this.ur(4) > n2 && this.gUq) {
            if (this.uu(n2)) {
                return null;
            }
            gpo2.aGI = 4;
            gpo2.GUID = this.GUID;
        }
        if (gpo2.GUID == null) {
            return null;
        }
        return gpo2;
    }

    public String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }

    public String toString() {
        return "SFInventoryItemEventProperty: GUID=" + this.GUID + " ResourceType='" + this.getResourceName() + "'";
    }
}

