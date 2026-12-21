// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public class ajk
extends ajj {
    public SFStateObjectConstants$EventPropertyTypes dhr = null;

    public String ass() {
        return this.dhr.name();
    }

    @Override
    public String toString() {
        assert (this.dhr != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFPropertyDefinitionGeneral: ");
        stringBuilder.append(super.toString());
        stringBuilder.append(" EventPropertyType='");
        stringBuilder.append(this.ass());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

