// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.rewardgenerator.SFRewardSourceType;

public class arv {
    private int ggx;
    private int ggy;
    private SFRewardSourceType ggz;
    private String gha;

    public arv(int n, int n2, SFRewardSourceType sFRewardSourceType, String string) {
        this.ggx = n;
        this.ggy = n2;
        this.ggz = sFRewardSourceType;
        this.gha = string;
    }

    public int getResourceType() {
        return this.ggx;
    }

    public int byd() {
        return this.ggy;
    }

    public SFRewardSourceType bye() {
        return this.ggz;
    }

    public String byf() {
        return this.gha;
    }

    public void akr(int n) {
        this.ggy += n;
    }
}

