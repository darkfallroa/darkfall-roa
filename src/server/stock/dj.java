// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFExternalObjectInfo$States;
import spenefett.util.SFGUID;

public class dj {
    public SFExternalObjectInfo$States fu = SFExternalObjectInfo$States.STATE_DETACHED;
    public SFGUID fv = null;
    public int fw = 0;

    public void reset() {
        this.fu = SFExternalObjectInfo$States.STATE_DETACHED;
        this.fv = null;
        this.fw = 0;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFExternalObjectInfo: '");
        stringBuilder.append(this.fu.name());
        stringBuilder.append("' ExternalObjectGUID=");
        stringBuilder.append(this.fv);
        stringBuilder.append(" ExternalObjectType='");
        stringBuilder.append(this.bW());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    private String bW() {
        switch (this.fw) {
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

