// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ActiveDirectionTypes;

public class apv
extends faz {
    public apv(SFObjectStateConstants.ControllerTypes controllerTypes) {
        super(controllerTypes);
    }

    @Override
    public SFObjectStateConstants$ActiveDirectionTypes a(boolean[] blArray) {
        if (blArray[0] == blArray[1]) {
            return SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE;
        }
        if (blArray[0]) {
            return SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD;
        }
        return SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD;
    }
}

