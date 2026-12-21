// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public class kjw
extends aat {
    public SFStateObjectConstants$EventPropertyTypes NM = null;

    public String getEventPropertyName() {
        return this.NM.name();
    }

    @Override
    public String toString() {
        assert (this.NM != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFPropertyDefinitionGeneral: ");
        stringBuilder.append(super.toString());
        stringBuilder.append(" EventPropertyType='");
        stringBuilder.append(this.getEventPropertyName());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

