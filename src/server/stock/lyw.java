// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public class lyw
extends fui {
    private kts lCm = null;

    public lyw() {
        super(SFStateObjectConstants$EventPropertyTypes.APPAREL_ITEM);
        this.gUr = new hyr[3];
        this.gUr[0] = new hyr(this, 1);
        this.gUr[1] = new hyr(this, 4);
        this.gUr[2] = new hyr(this, 8);
    }

    public kts csg() {
        return this.lCm;
    }

    public void d(kts kts2) {
        this.lCm = kts2;
    }

    @Override
    public all cl(int n2) {
        hlv hlv2 = new hlv();
        hlv2.tj = this.aPj();
        if (this.ur(1) > n2 && !this.gUq) {
            hlv2.aGI = 1;
            hlv2.ResourceType = this.lCm.ResourceType;
            return hlv2;
        }
        if (this.ur(8) > n2) {
            hlv2.aGI |= 8;
            hlv2.ResourceType = this.lCm.ResourceType;
        }
        if (this.ur(4) > n2 && this.gUq) {
            if (this.uu(n2)) {
                return null;
            }
            hlv2.aGI = 4;
            hlv2.ResourceType = this.lCm.ResourceType;
        }
        if (hlv2.ResourceType == 0) {
            return null;
        }
        return hlv2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFFeatureItemEventProperty: LayerType='");
        stringBuilder.append(this.lCm.WZ());
        stringBuilder.append("' ResourceType='");
        stringBuilder.append(this.lCm.getResourceName());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

