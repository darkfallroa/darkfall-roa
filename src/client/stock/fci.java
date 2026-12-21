// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.util.SFGUID;

public class fci
extends fbh
implements ekp {
    public int agqx = 0;
    public int nhn = -1;
    public int aglz = SFClanOperationsResult.NO_RESULT.ordinal();
    public double agqy = 0.0;
    public double agqz = 0.0;
    public SFGUID[] agra = null;
    public int[] agrb = null;
    public int[] agrc = null;
    public int[] agrd = null;
    public static final int agre = 0;
    public static final int agrf = 1;
    public static final int agrg = 2;

    fci() {
        super(13844);
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    @Override
    public int hqo() {
        return this.nhn;
    }
}

