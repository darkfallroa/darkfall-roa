// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;

public class muk
extends muj {
    @Override
    public boolean duw(int n) {
        return SFAttributeTypes.aeh(n);
    }

    @Override
    public String ccy() {
        return "unknown";
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFRuleForProtection: ");
        stringBuilder.append(super.toString());
        return stringBuilder.toString();
    }
}

