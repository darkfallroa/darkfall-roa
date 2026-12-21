// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.level.SFLevelRemoveDynamicObjectsMessage;

public class fyt {
    public fys cpp(int n) {
        fys fys2 = null;
        switch (n) {
            case 3841: {
                fys2 = new fyr();
                break;
            }
            case 3842: {
                fys2 = new fyu();
                break;
            }
            case 3843: {
                fys2 = new fyp();
                break;
            }
            case 3844: {
                fys2 = new SFLevelRemoveDynamicObjectsMessage();
                break;
            }
            case 3845: {
                fys2 = new fyq();
                break;
            }
            default: {
                nhv.aav(5, "SFLevelMessageFactory", "createLevelMessage() Invalid messagetype provided " + n);
                return null;
            }
        }
        return fys2;
    }
}

