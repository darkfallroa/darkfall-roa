// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ActiveDirectionTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ControllerTypes;

public class cmv
extends cmt {
    public cmv(SFObjectStateConstants$ControllerTypes sFObjectStateConstants$ControllerTypes) {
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
            return SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD;
        }
        return SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD;
    }
}

