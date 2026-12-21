// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.rewardgenerator.SFRewardSourceType;

public class gow
extends gou {
    public int[] ResourceTypes = null;
    public int[] ahtg = null;
    public int ajmy = -1;
    public String ajmz = "";

    gow() {
        super(34049);
    }

    public SFRewardSourceType bye() {
        return SFRewardSourceType.getValueByOrdinal(this.ajmy);
    }

    public boolean llr() {
        if (this.ResourceTypes == null) {
            return false;
        }
        if (this.ahtg == null) {
            return false;
        }
        if (this.ResourceTypes.length == 0) {
            return false;
        }
        return this.ahtg.length != 0;
    }
}

