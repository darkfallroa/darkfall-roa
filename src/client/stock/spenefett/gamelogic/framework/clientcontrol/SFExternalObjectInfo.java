// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

import spenefett.gamelogic.framework.clientcontrol.SFExternalObjectInfo$States;
import spenefett.util.SFGUID;

public class SFExternalObjectInfo {
    public SFExternalObjectInfo$States dhx = SFExternalObjectInfo$States.STATE_DETACHED;
    public SFGUID dhy = null;
    public int dhz = 0;
    public int dia = 0;

    public void reset() {
        this.dhx = SFExternalObjectInfo$States.STATE_DETACHED;
        this.dhy = null;
        this.dhz = 0;
        this.dia = 0;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFExternalObjectInfo: '");
        stringBuilder.append(this.dhx.name());
        stringBuilder.append("' ExternalObjectGUID=");
        stringBuilder.append(this.dhy);
        stringBuilder.append(" ExternalObjectType='");
        stringBuilder.append(this.ast());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    private String ast() {
        switch (this.dhz) {
            case 1: {
                return "Boat";
            }
            case 2: {
                return "Cannon";
            }
            case 3: {
                return "Mount";
            }
            case 4: {
                return "Stationary Gun";
            }
            case 5: {
                return "Steering Wheel";
            }
            case 6: {
                return "Tanks";
            }
        }
        return "Undefined";
    }
}

