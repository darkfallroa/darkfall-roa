// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint;
import spenefett.util.SFGUID;

public class bfj {
    public float iwz = 0.0f;
    public SFGUID dqd = null;
    private double ixa = 0.0;

    public bfj(SFAISpawnpoint sFAISpawnpoint, SFGUID sFGUID, float f) {
        this.dqd = sFGUID;
        this.iwz += f;
    }

    public boolean acc(double d) {
        return d > this.ixa;
    }

    public void aaa(float f, double d) {
        this.iwz += f;
        this.ixa = d + 150.0;
    }
}

