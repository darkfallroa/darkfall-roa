// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;

public class ddj {
    public int AttributeType = 0;
    public boolean tvn = true;
    public float tvo = 0.0f;
    public float tvp = 0.0f;
    public float tvq = 0.0f;
    public float tvr = 0.0f;
    public boolean tvs = false;

    public final String ifc() {
        if (this.AttributeType == 0) {
            return "Protections";
        }
        return SFAttributeTypes.adx(this.AttributeType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFAttributeModificationRule: AttributeName='");
        stringBuilder.append(this.ifc());
        stringBuilder.append("' ModificationAddition=");
        stringBuilder.append(this.tvn);
        stringBuilder.append(" MaxLevel_0=");
        stringBuilder.append(this.tvo);
        stringBuilder.append(" MaxLevel_100=");
        stringBuilder.append(this.tvp);
        stringBuilder.append(" MinLevel_0=");
        stringBuilder.append(this.tvq);
        stringBuilder.append(" MinLevel_100=");
        stringBuilder.append(this.tvr);
        stringBuilder.append(" Deterministic=");
        stringBuilder.append(this.tvs);
        return stringBuilder.toString();
    }
}

