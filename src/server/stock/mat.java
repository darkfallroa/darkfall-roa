// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ActiveDirectionTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ControllerTypes;

public class mat
extends faz {
    public mat(SFObjectStateConstants$ControllerTypes sFObjectStateConstants$ControllerTypes) {
        super(sFObjectStateConstants$ControllerTypes);
    }

    @Override
    public SFObjectStateConstants$ActiveDirectionTypes a(boolean[] blArray) {
        if (this.j(blArray)) {
            return SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE;
        }
        if (blArray[0]) {
            return SFObjectStateConstants$ActiveDirectionTypes.ADT_FORWARD;
        }
        if (blArray[4] || blArray[5]) {
            return SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE;
        }
        return SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE;
    }

    private boolean j(boolean[] blArray) {
        if (blArray[1]) {
            return true;
        }
        if (blArray[2]) {
            return true;
        }
        return blArray[3];
    }
}

