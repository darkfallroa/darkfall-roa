// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ActiveDirectionTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ControllerTypes;

public class cne
extends cmt {
    public cne(SFObjectStateConstants$ControllerTypes sFObjectStateConstants$ControllerTypes) {
        super(sFObjectStateConstants$ControllerTypes);
    }

    @Override
    public SFObjectStateConstants$ActiveDirectionTypes aab(boolean[] blArray) {
        if (blArray[4] == blArray[5]) {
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
        if (blArray[0] == blArray[1]) {
            return SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE;
        }
        if (blArray[0]) {
            return SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD;
        }
        return SFObjectStateConstants$ActiveDirectionTypes.ADT_BACKWARD;
    }
}

