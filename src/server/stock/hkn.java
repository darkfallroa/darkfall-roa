// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public class hkn
extends cii {
    private int dzG = 0;
    private float oN = 0.0f;

    public hkn(boolean bl2) {
        super(SFStateObjectConstants$EventPropertyTypes.CONTAINER_ITEM);
        if (bl2) {
            this.gUr = new hyr[1];
            this.gUr[0] = new hyr(this, 256);
        } else {
            this.gUr = new hyr[3];
            this.gUr[0] = new hyr(this, 1);
            this.gUr[1] = new hyr(this, 4);
            this.gUr[2] = new hyr(this, 256);
        }
    }

    public void zH(int n2) {
        this.dzG = n2;
    }

    public float getWeight() {
        return this.oN;
    }

    public void setWeight(float f2) {
        this.oN = f2;
    }

    @Override
    public all cl(int n2) {
        cdp cdp2 = new cdp();
        cdp2.tj = this.aPj();
        if (this.dzG != 4) {
            if (this.ur(1) > n2 && !this.gUq) {
                cdp2.aGI = 1;
                cdp2.dzG = this.dzG;
                cdp2.GUID = this.GUID;
                return cdp2;
            }
            if (this.ur(4) > n2 && this.gUq) {
                cdp2.aGI = 4;
                cdp2.dzG = this.dzG;
                cdp2.GUID = this.GUID;
                return cdp2;
            }
        }
        if (this.ur(256) > n2) {
            cdp2.aGI |= 0x108;
            cdp2.GUID = this.GUID;
            cdp2.oN = this.oN;
        }
        if (cdp2.GUID == null) {
            return null;
        }
        return cdp2;
    }

    public String toString() {
        return "SFContainerItemEventProperty: ContainerType=" + this.dzG + " GUID=" + this.GUID;
    }
}

