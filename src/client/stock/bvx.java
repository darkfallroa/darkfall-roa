// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.util.SFGamelogicInfo;

public class bvx {
    public int ObjectType = 0;
    public int hig = 0;
    public SFFunctionConstants$FunctionObjectTypes nhw = null;
    public int nhx = 0;

    public boolean acp(int n, int n2) {
        return this.ObjectType == n && this.hig == n2;
    }

    public String abn() {
        return bbi.aqq(this.ObjectType);
    }

    public String cia() {
        return SFGamelogicInfo.sbw().dww(this.hig);
    }

    public String fct() {
        return this.nhw.name();
    }

    public String fcu() {
        return SFGamelogicInfo.sbw().dww(this.nhx);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFObjectFunctionMapping: Object='");
        stringBuilder.append(this.abn());
        stringBuilder.append("' Function='");
        stringBuilder.append(this.cia());
        stringBuilder.append("' FunctionObject='");
        stringBuilder.append(this.fct());
        stringBuilder.append("' ReactionFunction='");
        stringBuilder.append(this.fcu());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    public String fcv() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFObjectFunctionMapping: ObjectType=");
        stringBuilder.append(this.ObjectType);
        stringBuilder.append(" FunctionType=");
        stringBuilder.append(this.hig);
        stringBuilder.append(" FunctionObjectType=");
        stringBuilder.append((Object)this.nhw);
        stringBuilder.append(" ReactionFunctionType=");
        stringBuilder.append(this.nhx);
        return stringBuilder.toString();
    }
}

