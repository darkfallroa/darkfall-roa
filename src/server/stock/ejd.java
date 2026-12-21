// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.util.SFGameTime;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class ejd
extends esw
implements lct {
    protected final boolean bX = false;
    private static boolean foj = false;
    private static boolean fok = false;
    private static boolean fol = false;
    private static boolean fom = false;
    private static boolean fon = false;
    private static boolean foo = false;
    private static boolean fop = false;
    private static boolean foq = false;
    private static boolean for = false;
    private static boolean fos = false;
    private static boolean fot = false;
    private static boolean fou = false;
    protected List fov = kvs.cgy();
    protected double fow = 0.0;
    protected int fox = -1;
    protected int foy = -1;
    protected boolean foz;

    public static boolean b(SFEnvironmentObjectTypes sFEnvironmentObjectTypes) {
        boolean bl2 = false;
        switch (sFEnvironmentObjectTypes) {
            case ENVIRONMENT_TYPE_ATMOSPHERE: {
                return foo;
            }
            case ENVIRONMENT_TYPE_FOG: {
                return for;
            }
            case ENVIRONMENT_TYPE_HEMISPHERE: {
                return fop;
            }
            case ENVIRONMENT_TYPE_MOON_BLUE: {
                return fok;
            }
            case ENVIRONMENT_TYPE_MOON_GHOST: {
                return fom;
            }
            case ENVIRONMENT_TYPE_MOON_RED: {
                return fol;
            }
            case ENVIRONMENT_TYPE_SUN: {
                return foj;
            }
            case ENVIRONMENT_TYPE_WIND: {
                return fon;
            }
            case ENVIRONMENT_TYPE_LIGHT_MANAGER: {
                return foq;
            }
            case ENVIRONMENT_TYPE_STARDOME: {
                return fos;
            }
            case ENVIRONMENT_TYPE_AUDIO_AMBIENCE: {
                return fot;
            }
            case ENVIRONMENT_TYPE_AUDIO_ENVIRONMENTAL: {
                return fou;
            }
        }
        assert (false);
        return bl2;
    }

    public static void c(SFEnvironmentObjectTypes sFEnvironmentObjectTypes) {
        ejd.a(sFEnvironmentObjectTypes, true);
    }

    public static void d(SFEnvironmentObjectTypes sFEnvironmentObjectTypes) {
        ejd.a(sFEnvironmentObjectTypes, false);
    }

    private static void a(SFEnvironmentObjectTypes sFEnvironmentObjectTypes, boolean bl2) {
        switch (sFEnvironmentObjectTypes) {
            case ENVIRONMENT_TYPE_ATMOSPHERE: {
                foo = bl2;
                break;
            }
            case ENVIRONMENT_TYPE_FOG: {
                for = bl2;
                break;
            }
            case ENVIRONMENT_TYPE_HEMISPHERE: {
                fop = bl2;
                break;
            }
            case ENVIRONMENT_TYPE_MOON_BLUE: {
                fok = bl2;
                break;
            }
            case ENVIRONMENT_TYPE_MOON_GHOST: {
                fom = bl2;
                break;
            }
            case ENVIRONMENT_TYPE_MOON_RED: {
                fol = bl2;
                break;
            }
            case ENVIRONMENT_TYPE_SUN: {
                foj = bl2;
                break;
            }
            case ENVIRONMENT_TYPE_WIND: {
                fon = bl2;
                break;
            }
            case ENVIRONMENT_TYPE_LIGHT_MANAGER: {
                foq = bl2;
                break;
            }
            case ENVIRONMENT_TYPE_STARDOME: {
                fos = bl2;
                break;
            }
            case ENVIRONMENT_TYPE_AUDIO_AMBIENCE: {
                fot = bl2;
                break;
            }
            case ENVIRONMENT_TYPE_AUDIO_ENVIRONMENTAL: {
                fou = bl2;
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

    protected int D(SFGameTime sFGameTime) {
        double d2 = sFGameTime.TotalTime;
        double d3 = 50400.0 + d2 * hip.ikP;
        double d4 = d3 % 86400.0;
        int n2 = (int)Math.floor(d3 / 86400.0);
        if (n2 != this.fox) {
            this.foz = true;
            this.fox = n2;
        }
        return (int)d4;
    }
}

