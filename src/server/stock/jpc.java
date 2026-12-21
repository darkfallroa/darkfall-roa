// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.util.SFGUID;

public class jpc {
    public final SFPlayerAccessLevelType acL;
    public final int ID;
    public final String bmM;
    public final hbe LG;
    public final SFGUID jNe;
    public final ikv[] jNf;

    public jpc(SFPlayerAccessLevelType sFPlayerAccessLevelType, int n2, String string, hbe hbe2, SFGUID sFGUID, ikv ... ikvArray) {
        this.acL = sFPlayerAccessLevelType;
        this.ID = n2;
        this.bmM = string.toLowerCase();
        this.LG = hbe2;
        this.jNe = sFGUID;
        this.jNf = ikvArray == null ? new ikv[0] : ikvArray;
        boolean bl2 = false;
        for (int i2 = 0; i2 < this.jNf.length; ++i2) {
            if (!bl2 && this.jNf[i2].ace) {
                bl2 = true;
                continue;
            }
            if (bl2 && !this.jNf[i2].ace) assert (false) : "Optional parameters cannot be followed by nonoptional";
        }
    }

    public jpc(SFPlayerAccessLevelType sFPlayerAccessLevelType, int n2, String string, hbe hbe2, SFGUID sFGUID) {
        this.acL = sFPlayerAccessLevelType;
        this.ID = n2;
        this.bmM = string.toLowerCase();
        this.LG = hbe2;
        this.jNe = sFGUID;
        this.jNf = new ikv[0];
    }
}

