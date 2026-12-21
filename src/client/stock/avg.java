// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;
import spenefett.util.SFGamelogicInfo;

public class avg
extends avk {
    private int ResourceType = 0;
    private int gpd = 0;
    private int gjm = 0;
    private float god = 0.0f;
    private int gpe = -1;
    private int gpg = -1;
    private boolean gph = true;

    public avg() {
        super(SFStateObjectConstants$EventPropertyTypes.INVENTORY_ITEM);
        this.grj = new auy[13];
        this.grj[0] = new auy(this, 1);
        this.grj[1] = new auy(this, 2);
        this.grj[2] = new auy(this, 4);
        this.grj[3] = new auy(this, 64);
        this.grj[4] = new auy(this, 128);
        this.grj[5] = new auy(this, 256);
        this.grj[6] = new auz(this, 512);
        this.grj[7] = new auz(this, 1024);
        this.grj[8] = new auz(this, 2048);
        this.grj[9] = new auz(this, 4096);
        this.grj[10] = new auz(this, 8192);
        this.grj[11] = new auz(this, 16384);
        this.grj[12] = new auy(this, 32768);
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public void aai(int n) {
        this.ResourceType = n;
    }

    public int cbi() {
        return this.gpd;
    }

    public void ami(int n) {
        this.gpd = n;
    }

    public int byd() {
        return this.gjm;
    }

    public void akx(int n) {
        this.gjm = n;
    }

    public float cat() {
        return this.god;
    }

    public void abp(float f) {
        this.god = f;
    }

    public int cbj() {
        return this.gpe;
    }

    public void amj(int n) {
        this.gpe = n;
    }

    public int cbk() {
        return this.gpg;
    }

    public void amk(int n) {
        this.gpg = n;
    }

    public boolean cbl() {
        return this.gph;
    }

    public void afc(boolean bl) {
        this.gph = bl;
    }

    @Override
    public atj alf(int n) {
        ato ato2 = new ato();
        ato2.dhv = this.caz();
        ato2.gpd = this.gpd;
        if (this.alz(1) > n && !this.gri) {
            ato2.goz = 1;
            ato2.GUID = this.GUID;
            ato2.gpb = this.cbp();
            ato2.gpc = this.cbo();
            ato2.ResourceType = this.ResourceType;
            ato2.gpd = this.gpd;
            ato2.gjm = this.gjm;
            ato2.god = this.god;
            ato2.gpe = this.gpe;
            ato2.gpg = this.gpg;
            ato2.gph = this.gph;
            if (this.alz(4096) > n) {
                ato2.goz |= 0x1000;
            }
            if (this.alz(512) > n) {
                ato2.goz |= 0x200;
            }
            if (this.alz(8192) > n) {
                ato2.goz |= 0x2000;
            }
            return ato2;
        }
        if (this.alz(2) > n && !this.gri) {
            ato2.goz |= 2;
            ato2.GUID = this.GUID;
            ato2.gpb = this.cbp();
            ato2.gpc = this.cbo();
            ato2.ResourceType = this.ResourceType;
            ato2.gpd = this.gpd;
            ato2.gjm = this.gjm;
            ato2.god = this.god;
            ato2.gpe = this.gpe;
            ato2.gpg = this.gpg;
            ato2.gph = this.gph;
        }
        if (this.alz(64) > n) {
            ato2.goz |= 0x48;
            ato2.GUID = this.GUID;
            ato2.gpb = this.cbp();
            ato2.gpc = this.cbo();
        }
        if (this.alz(256) > n) {
            ato2.goz |= 0x108;
            ato2.GUID = this.GUID;
            ato2.god = this.god;
        }
        if (this.alz(512) > n) {
            ato2.goz |= 0x208;
            ato2.GUID = this.GUID;
            ato2.gpe = this.gpe;
        }
        if (this.alz(1024) > n) {
            ato2.goz |= 0x408;
            ato2.GUID = this.GUID;
        }
        if (this.alz(2048) > n) {
            ato2.goz |= 0x808;
            ato2.GUID = this.GUID;
        }
        if (this.alz(4096) > n) {
            ato2.goz |= 0x1008;
            ato2.GUID = this.GUID;
            ato2.gph = this.gph;
        }
        if (this.alz(128) > n) {
            ato2.goz |= 0x88;
            ato2.GUID = this.GUID;
            ato2.gjm = this.gjm;
            ato2.god = this.god;
        }
        if (this.alz(8192) > n) {
            ato2.goz |= 0x2008;
            ato2.GUID = this.GUID;
            ato2.gpg = this.gpg;
        }
        if (this.alz(16384) > n) {
            ato2.goz |= 0x4008;
            ato2.GUID = this.GUID;
        }
        if (this.alz(32768) > n) {
            ato2.goz |= 0x8008;
            ato2.GUID = this.GUID;
            ato2.gpe = this.gpe;
            ato2.gpg = this.gpg;
        }
        if (this.alz(4) > n && this.gri) {
            if (this.amd(n)) {
                return null;
            }
            ato2.goz = 4;
            ato2.GUID = this.GUID;
        }
        if (ato2.GUID == null) {
            return null;
        }
        return ato2;
    }

    public String getResourceName() {
        return SFGamelogicInfo.sby().dww(this.ResourceType);
    }

    public String toString() {
        return "SFInventoryItemEventProperty: GUID=" + String.valueOf(this.GUID) + " ResourceType='" + this.getResourceName() + "'";
    }
}

