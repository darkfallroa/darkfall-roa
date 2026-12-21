// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ActiveDirectionTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ControllerTypes;

public class cmw
extends cmt {
    public cmw(SFObjectStateConstants$ControllerTypes sFObjectStateConstants$ControllerTypes) {
        super(sFObjectStateConstants$ControllerTypes);
    }

    @Override
    public SFObjectStateConstants$ActiveDirectionTypes aab(boolean[] blArray) {
        if (blArray[0] == blArray[1]) {
            if (blArray[2] == blArray[3]) {
                return SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE;
            }
            if (blArray[2]) {
                return SFObjectStateConstants$ActiveDirectionTypes.ADT_LEFT;
            }
            return SFObjectStateConstants$ActiveDirectionTypes.ADT_RIGHT;
        }
        if (blArray[0]) {
            if (blArray[2] == blArray[3]) {
                return SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD;
            }
            if (blArray[2]) {
                return SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_LEFT;
            }
            return SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD_AND_RIGHT;
        }
        if (blArray[2] == blArray[3]) {
            return SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD;
        }
        if (blArray[2]) {
            return SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_LEFT;
        }
        return SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD_AND_RIGHT;
    }
}

