// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;

public class csb {
    public int ObjectType = 0;
    public int bt = 0;
    public SFFunctionConstants$FunctionObjectTypes dYu = null;
    public int dYv = 0;

    public boolean ag(int n2, int n3) {
        return this.ObjectType == n2 && this.bt == n3;
    }

    public String getObjectName() {
        return kiv.hC(this.ObjectType);
    }

    public String getFunctionName() {
        return hsj.bvH().getName(this.bt);
    }

    public String ajl() {
        return this.dYu.name();
    }

    public String ajm() {
        return hsj.bvH().getName(this.dYv);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFObjectFunctionMapping: Object='");
        stringBuilder.append(this.getObjectName());
        stringBuilder.append("' Function='");
        stringBuilder.append(this.getFunctionName());
        stringBuilder.append("' FunctionObject='");
        stringBuilder.append(this.ajl());
        stringBuilder.append("' ReactionFunction='");
        stringBuilder.append(this.ajm());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    public String ajn() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFObjectFunctionMapping: ObjectType=");
        stringBuilder.append(this.ObjectType);
        stringBuilder.append(" FunctionType=");
        stringBuilder.append(this.bt);
        stringBuilder.append(" FunctionObjectType=");
        stringBuilder.append((Object)this.dYu);
        stringBuilder.append(" ReactionFunctionType=");
        stringBuilder.append(this.dYv);
        return stringBuilder.toString();
    }
}

