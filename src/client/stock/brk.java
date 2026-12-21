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
        switch (sFEnvironmentObjectTypes) {
            case ENVIRONMENT_TYPE_ATMOSPHERE: {
                return mmh;
            }
            case ENVIRONMENT_TYPE_FOG: {
                return mmk;
            }
            case ENVIRONMENT_TYPE_HEMISPHERE: {
                return mmi;
            }
            case ENVIRONMENT_TYPE_MOON_BLUE: {
                return mmd;
            }
            case ENVIRONMENT_TYPE_MOON_GHOST: {
                return mmf;
            }
            case ENVIRONMENT_TYPE_MOON_RED: {
                return mme;
            }
            case ENVIRONMENT_TYPE_SUN: {
                return mmc;
            }
            case ENVIRONMENT_TYPE_WIND: {
                return mmg;
            }
            case ENVIRONMENT_TYPE_LIGHT_MANAGER: {
                return mmj;
            }
            case ENVIRONMENT_TYPE_STARDOME: {
                return mml;
            }
            case ENVIRONMENT_TYPE_AUDIO_AMBIENCE: {
                return mmm;
            }
            case ENVIRONMENT_TYPE_AUDIO_ENVIRONMENTAL: {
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
        switch (sFEnvironmentObjectTypes) {
            case ENVIRONMENT_TYPE_ATMOSPHERE: {
                mmh = bl;
                break;
            }
            case ENVIRONMENT_TYPE_FOG: {
                mmk = bl;
                break;
            }
            case ENVIRONMENT_TYPE_HEMISPHERE: {
                mmi = bl;
                break;
            }
            case ENVIRONMENT_TYPE_MOON_BLUE: {
                mmd = bl;
                break;
            }
            case ENVIRONMENT_TYPE_MOON_GHOST: {
                mmf = bl;
                break;
            }
            case ENVIRONMENT_TYPE_MOON_RED: {
                mme = bl;
                break;
            }
            case ENVIRONMENT_TYPE_SUN: {
                mmc = bl;
                break;
            }
            case ENVIRONMENT_TYPE_WIND: {
                mmg = bl;
                break;
            }
            case ENVIRONMENT_TYPE_LIGHT_MANAGER: {
                mmj = bl;
                break;
            }
            case ENVIRONMENT_TYPE_STARDOME: {
                mml = bl;
                break;
            }
            case ENVIRONMENT_TYPE_AUDIO_AMBIENCE: {
                mmm = bl;
                break;
            }
            case ENVIRONMENT_TYPE_AUDIO_ENVIRONMENTAL: {
                mmn = bl;
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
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

