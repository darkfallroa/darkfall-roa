// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public class ezd
extends cii {
    private int ResourceType = 0;
    private int jW = 0;
    private float oM = 0.0f;
    private float oN = 0.0f;

    public ezd() {
        super(SFStateObjectConstants$EventPropertyTypes.ITEM_REPRESENTATION);
        this.gUr = new hyr[4];
        this.gUr[0] = new hyr(this, 1);
        this.gUr[1] = new hyr(this, 4);
        this.gUr[2] = new hyr(this, 128);
        this.gUr[3] = new hyr(this, 16);
    }

    public int br() {
        return this.ResourceType;
    }

    public void S(int n2) {
        this.ResourceType = n2;
    }

    public int eo() {
        return this.jW;
    }

    public void aa(int n2) {
        this.jW = n2;
    }

    public float mV() {
        return this.oM;
    }

    public void al(float f2) {
        this.oM = f2;
    }

    public float getWeight() {
        return this.oN;
    }

    public void setWeight(float f2) {
        this.oN = f2;
    }

    public String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }

    @Override
    public all cl(int n2) {
        jf jf2 = new jf();
        jf2.tj = this.aPj();
        if (this.ur(1) > n2 && !this.gUq) {
            jf2.aGI = 1;
            jf2.GUID = this.GUID;
            jf2.ResourceType = this.ResourceType;
            jf2.jW = this.jW;
            jf2.oM = this.oM;
            jf2.oN = this.oN;
            return jf2;
        }
        if (this.ur(128) > n2) {
            jf2.aGI |= 0x88;
            jf2.GUID = this.GUID;
            jf2.jW = this.jW;
        }
        if (this.ur(16) > n2) {
            jf2.aGI |= 0x18;
            jf2.GUID = this.GUID;
            jf2.oM = this.oM;
        }
        if (this.ur(4) > n2 && this.gUq) {
            if (this.uu(n2)) {
                return null;
            }
            jf2.aGI = 4;
            jf2.GUID = this.GUID;
        }
        if (jf2.GUID == null) {
            return null;
        }
        return jf2;
    }

    public String toString() {
        return "SFItemRepresentationEventProperty: GUID=" + this.GUID + " ResourceType='" + this.getResourceName() + "'";
    }
}

