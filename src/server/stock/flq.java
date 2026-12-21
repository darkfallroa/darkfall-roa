// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;
import spenefett.util.SFVector3;

public class flq
extends fui {
    public int ID = 0;
    public String bD = null;
    public int ResourceType = 0;
    public SFVector3 Position = null;
    public boolean dCB = false;

    public flq() {
        super(SFStateObjectConstants$EventPropertyTypes.ANNOTATION);
        this.gUr = new hyr[3];
        this.gUr[0] = new hyr(this, 1);
        this.gUr[1] = new hyr(this, 2);
        this.gUr[2] = new hyr(this, 4);
    }

    @Override
    public all cl(int n2) {
        fan fan2 = new fan();
        fan2.tj = this.aPj();
        if (this.ur(1) > n2 && !this.gUq) {
            fan2.aGI = 1;
            fan2.ID = this.ID;
            fan2.bD = this.bD;
            fan2.ResourceType = this.ResourceType;
            fan2.Position = this.Position;
            fan2.dCB = this.dCB;
            return fan2;
        }
        if (this.ur(2) > n2 && !this.gUq) {
            fan2.aGI = 2;
            fan2.ID = this.ID;
            fan2.bD = this.bD;
            fan2.ResourceType = this.ResourceType;
            fan2.Position = this.Position;
            fan2.dCB = this.dCB;
        }
        if (this.ur(4) > n2 && this.gUq) {
            if (this.uu(n2)) {
                return null;
            }
            fan2.aGI = 4;
            fan2.ID = this.ID;
        }
        if (fan2.ID == 0) {
            return null;
        }
        return fan2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFAnnotationEventProperty: ID=");
        stringBuilder.append(this.ID);
        stringBuilder.append(" Text='");
        stringBuilder.append(this.bD);
        stringBuilder.append("' ResourceType='");
        stringBuilder.append(hsj.bvJ().getName(this.ResourceType));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

