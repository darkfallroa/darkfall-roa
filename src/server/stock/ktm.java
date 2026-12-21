// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.util.SFGUID;

public class ktm
extends jnc
implements hbm {
    public int kKp = 0;
    public int bu = -1;
    public int cvJ = SFClanOperationsResult.NO_RESULT.ordinal();
    public double kKq = 0.0;
    public double kKr = 0.0;
    public SFGUID[] kKs = null;
    public int[] kKt = null;
    public int[] kKu = null;
    public int[] kKv = null;
    public static final int kKw = 0;
    public static final int kKx = 1;
    public static final int kKy = 2;

    ktm() {
        super(13844);
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    @Override
    public int ac() {
        return this.bu;
    }
}

