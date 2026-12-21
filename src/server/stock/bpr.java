// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ActiveDirectionTypes;

public class bpr
extends faz {
    public bpr(SFObjectStateConstants.ControllerTypes controllerTypes) {
        super(controllerTypes);
    }

    @Override
    public SFObjectStateConstants$ActiveDirectionTypes a(boolean[] blArray) {
        return SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE;
    }
}

