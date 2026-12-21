// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumMap;
import java.util.Map;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ActiveDirectionTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ControllerTypes;

public class ktu {
    private Map kKF = new EnumMap(SFObjectStateConstants$ActiveDirectionTypes.class);
    public final SFObjectStateConstants$ControllerTypes fUc;

    public ktu(SFObjectStateConstants$ControllerTypes sFObjectStateConstants$ControllerTypes) {
        this.fUc = sFObjectStateConstants$ControllerTypes;
    }

    public void a(vz vz2) {
        if (vz2 == null) {
            return;
        }
        if (this.kKF.containsKey((Object)vz2.oF())) {
            return;
        }
        this.kKF.put(vz2.oF(), vz2);
    }

    public vz a(SFObjectStateConstants$ActiveDirectionTypes sFObjectStateConstants$ActiveDirectionTypes) {
        if (sFObjectStateConstants$ActiveDirectionTypes == null) {
            return null;
        }
        return (vz)this.kKF.get((Object)sFObjectStateConstants$ActiveDirectionTypes);
    }
}

