// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.environment.SFEnvironment;
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;

public class brk
extends cgf
implements cgj {
    protected final boolean mmb = false;
    private static boolean mmc = false;
    private static boolean mmd = false;
    private static boolean mme = false;
    private static boolean mmf = false;
    private static boolean mmg = false;
    private static boolean mmh = false;
    private static boolean mmi = false;
    private static boolean mmj = false;
    private static boolean mmk = false;
    private static boolean mml = false;
    private static boolean mmm = false;
    private static boolean mmn = false;
    protected List mmo = ner.rzj();
    protected double mmp = 0.0;
    protected int mmq = -1;
    protected int mmr = -1;
    protected boolean mkt;

    public static boolean aac(SFEnvironmentObjectTypes sFEnvironmentObjectTypes) {
        boolean bl = false;
        switch (brl.mmt[sFEnvironmentObjectTypes.ordinal()]) {
            case 1: {
                return mmh;
            }
            case 2: {
                return mmk;
            }
            case 3: {
                return mmi;
            }
            case 4: {
                return mmd;
            }
            case 5: {
                return mmf;
            }
            case 6: {
                return mme;
            }
            case 7: {
                return mmc;
            }
            case 8: {
                return mmg;
            }
            case 9: {
                return mmj;
            }
            case 10: {
                return mml;
            }
            case 11: {
                return mmm;
            }
            case 12: {
                return mmn;
            }
        }
        assert (false);
        return bl;
    }

    public static void aad(SFEnvironmentObjectTypes sFEnvironmentObjectTypes) {
        brk.aaa(sFEnvironmentObjectTypes, true);
    }

    public static void aae(SFEnvironmentObjectTypes sFEnvironmentObjectTypes) {
        brk.aaa(sFEnvironmentObjectTypes, false);
    }

    private static void aaa(SFEnvironmentObjectTypes sFEnvironmentObjectTypes, boolean bl) {
        switch (brl.mmt[sFEnvironmentObjectTypes.ordinal()]) {
            case 1: {
                mmh = bl;
                break;
            }
            case 2: {
                mmk = bl;
                break;
            }
            case 3: {
                mmi = bl;
                break;
            }
            case 4: {
                mmd = bl;
                break;
            }
            case 5: {
                mmf = bl;
                break;
            }
            case 6: {
                mme = bl;
                break;
            }
            case 7: {
                mmc = bl;
                break;
            }
            case 8: {
                mmg = bl;
                break;
            }
            case 9: {
                mmj = bl;
                break;
            }
            case 10: {
                mml = bl;
                break;
            }
            case 11: {
                mmm = bl;
                break;
            }
            case 12: {
                mmn = bl;
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    public void initialize() {
        super.initialize();
    }

    public void doTick(SFGameTime sFGameTime) {
    }

    protected int abb(SFGameTime sFGameTime) {
        double d = sFGameTime.TotalTime;
        double d2 = (double)SFEnvironment.mkc + d * SFDarkfallConfig.bpzt;
        double d3 = d2 % 86400.0;
        int n = (int)Math.floor(d2 / 86400.0);
        if (n != this.mmq) {
            this.mkt = true;
            this.mmq = n;
        }
        return (int)d3;
    }
}

