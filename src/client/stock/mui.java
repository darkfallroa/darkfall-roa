// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.util.SFGamelogicInfo;

public class mui
extends muj {
    public int EffectType = 0;

    @Override
    public boolean duw(int n) {
        if (!SFAttributeTypes.adq(n)) {
            return false;
        }
        return SFGamelogicInfo.sbv().adz(n, this.EffectType);
    }

    public String getEffectName() {
        return SFGamelogicInfo.sbv().dww(this.EffectType);
    }

    @Override
    public String ccy() {
        return this.getEffectName();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFRuleForEffect: EffectType='");
        stringBuilder.append(this.getEffectName());
        stringBuilder.append("' ");
        stringBuilder.append(super.toString());
        return stringBuilder.toString();
    }
}

