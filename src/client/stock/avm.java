// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;
import spenefett.util.SFGamelogicInfo;

public class avm
extends avk {
    private int ResourceType = 0;
    private int gjm = 0;
    private float gpi = 0.0f;
    private float god = 0.0f;
    private String Skin = null;

    public avm() {
        super(SFStateObjectConstants$EventPropertyTypes.ITEM_REPRESENTATION);
        this.grj = new auy[4];
        this.grj[0] = new auy(this, 1);
        this.grj[1] = new auy(this, 4);
        this.grj[2] = new auy(this, 128);
        this.grj[3] = new auy(this, 16);
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public void aai(int n) {
        this.ResourceType = n;
    }

    public int byd() {
        return this.gjm;
    }

    public void akx(int n) {
        this.gjm = n;
    }

    public float cbu() {
        return this.gpi;
    }

    public void abs(float f) {
        this.gpi = f;
    }

    public float cat() {
        return this.god;
    }

    public void abp(float f) {
        this.god = f;
    }

    public String wml() {
        return this.Skin;
    }

    public void cii(String string) {
        this.Skin = string;
    }

    public String getResourceName() {
        return SFGamelogicInfo.sby().dww(this.ResourceType);
    }

    @Override
    public atj alf(int n) {
        atp atp2 = new atp();
        atp2.dhv = this.caz();
        if (this.alz(1) > n && !this.gri) {
            atp2.goz = 1;
            atp2.GUID = this.GUID;
            atp2.ResourceType = this.ResourceType;
            atp2.gjm = this.gjm;
            atp2.gpi = this.gpi;
            atp2.god = this.god;
            atp2.Skin = this.Skin;
            return atp2;
        }
        if (this.alz(128) > n) {
            atp2.goz |= 0x88;
            atp2.GUID = this.GUID;
            atp2.gjm = this.gjm;
        }
        if (this.alz(16) > n) {
            atp2.goz |= 0x18;
            atp2.GUID = this.GUID;
            atp2.gpi = this.gpi;
        }
        if (this.alz(4) > n && this.gri) {
            if (this.amd(n)) {
                return null;
            }
            atp2.goz = 4;
            atp2.GUID = this.GUID;
        }
        if (atp2.GUID == null) {
            return null;
        }
        return atp2;
    }

    public String toString() {
        return "SFItemRepresentationEventProperty: GUID=" + String.valueOf(this.GUID) + " ResourceType='" + this.getResourceName() + "'";
    }
}

