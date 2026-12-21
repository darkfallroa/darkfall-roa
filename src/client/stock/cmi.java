// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumMap;
import java.util.Map;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ActiveDirectionTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ControllerTypes;

public class cmi {
    private Map qef = new EnumMap(SFObjectStateConstants$ActiveDirectionTypes.class);
    public final SFObjectStateConstants$ControllerTypes qeg;

    public cmi(SFObjectStateConstants$ControllerTypes sFObjectStateConstants$ControllerTypes) {
        this.qeg = sFObjectStateConstants$ControllerTypes;
    }

    public void aaa(cmj cmj2) {
        if (cmj2 == null) {
            return;
        }
        if (this.qef.containsKey((Object)cmj2.gma())) {
            return;
        }
        this.qef.put(cmj2.gma(), cmj2);
    }

    public cmj aaa(SFObjectStateConstants$ActiveDirectionTypes sFObjectStateConstants$ActiveDirectionTypes) {
        if (sFObjectStateConstants$ActiveDirectionTypes == null) {
            return null;
        }
        return (cmj)this.qef.get((Object)sFObjectStateConstants$ActiveDirectionTypes);
    }
}

