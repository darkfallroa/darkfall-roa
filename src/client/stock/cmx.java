// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ActiveDirectionTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ControllerTypes;

public class cmx
extends cmt {
    public cmx(SFObjectStateConstants$ControllerTypes sFObjectStateConstants$ControllerTypes) {
        super(sFObjectStateConstants$ControllerTypes);
    }

    @Override
    public SFObjectStateConstants$ActiveDirectionTypes aab(boolean[] blArray) {
        if (this.aac(blArray)) {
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

    private boolean aac(boolean[] blArray) {
        if (blArray[1]) {
            return true;
        }
        if (blArray[2]) {
            return true;
        }
        return blArray[3];
    }
}

