// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFObjectSpaceInfoManager;
import spenefett.util.SFGUID;

public class ajw {
    public final SFObjectSpaceInfoManager ehi;
    public final SFGUID ehj;
    public final boolean ehk;
    public int dcd = 0;

    public ajw(SFObjectSpaceInfoManager sFObjectSpaceInfoManager, SFGUID sFGUID) {
        this.ehi = sFObjectSpaceInfoManager;
        this.ehj = sFGUID;
        this.ehk = net.bmu(sFGUID) || net.bmv(sFGUID);
    }

    public String toString() {
        return "[OSGUID " + String.valueOf(this.ehj) + ", CreatureOS " + this.ehk + ", RefCount=" + this.dcd + "]";
    }
}

