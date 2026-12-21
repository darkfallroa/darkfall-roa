// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.physicalobject.creature.player.SFFirstPersonViewManager;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.gamelogic.message.level.SFLevelRemoveDynamicObjectsMessage;
import spenefett.gamelogic.message.level.SFLevelRemoveDynamicObjectsMessage$RemoveTypes;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFRectangle;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class bkh
extends bja {
    private static final int kja = 0;
    private static final int kjb = 1;
    private static final int kjc = 2;
    private static final int kjd = 3;
    private static final int kje = 4;
    private static final int kjf = 5;
    private static final int kjg = 6;
    private static final int kjh = 7;
    private static final int kji = 8;
    private static final int kjj = 9;
    private static final int kjk = 10;
    private static final int kjl = 11;
    private static final int kjm = 12;
    private static final int kjn = 13;
    private static final int kjo = 14;
    private static final int kjp = 15;
    private static final int kjq = 16;
    private static final int kjr = 17;
    private static final int kjs = 18;
    private static final int kjt = 19;
    private static final int kju = 20;
    private static final int kjv = 21;
    private static final int kjw = 22;
    private static final int kjx = 23;
    private static final int kjy = 24;
    private static final int kjz = 25;
    private static final int kka = 26;
    private static final int kkb = 27;
    private static final int kkc = 28;
    private static final int kkd = 29;
    private static final int kke = 30;
    private static final int kkf = 31;
    private static final int kkg = 32;
    private static final int kkh = 33;
    private static final int kki = 34;
    private static final int kkj = 35;
    private static final int kkk = 36;
    private static final int kkl = 37;
    private static final int kkm = 38;
    private static final int kkn = 39;
    private static final int kko = 40;
    private static final int kkp = 41;
    private static final int kkq = 42;
    private static final int kkr = 43;
    private static final int kks = 44;
    private static final int kkt = 45;
    private static final int kku = 46;
    private static final int kkv = 47;
    private static final int kkw = 48;
    private static final int kkx = 49;
    private static final int kky = 50;
    private static final int kkz = 51;
    private static final int kla = 52;
    private static final int klb = 53;
    private static final int klc = 54;
    private static final int kld = 55;
    private static final int kle = 56;
    private static final int klf = 57;
    private static final int klg = 58;
    private static final int klh = 59;
    private static final int kli = 60;
    private static final int klj = 61;
    private static final int klk = 62;
    private static final int kll = 63;
    private static final int klm = 64;
    private static final int kln = 65;
    private static final int klo = 66;
    private static final int klp = 67;
    private static final int klq = 68;
    private static final int klr = 69;
    private static final int kls = 70;
    private static final int klt = 71;
    private static final int klu = 72;
    private static final int klv = 73;
    private static final int klw = 74;
    private static final int klx = 75;
    private static final int kly = 76;
    private static final int klz = 77;
    private static final int kma = 78;
    private static final int kmb = 79;
    private static final int kmc = 80;
    private static final int kmd = 81;
    private static final int kme = 82;
    private static final int kmf = 83;
    private static final int kmg = 84;
    private static final int kmh = 85;
    private static final int kmi = 86;
    private static final int kmj = 87;
    protected static final int kmk = 88;
    private static final int kml = 0;
    private static final int kmm = 1;
    private static final int kmn = 2;
    private static final int kmo = 3;
    private static final int kmp = 4;
    private static final int kmq = 5;
    private static final int kmr = 6;
    private static final int kms = 7;
    private static final int kmt = 8;
    private static final int kmu = 9;
    private static final int kmv = 10;
    private static final int kmw = 11;
    private static final int kmx = 12;
    private static final int kmy = 13;
    private static final int kmz = 14;
    private static final int kna = 15;
    private static final int knb = 16;
    private static final int knc = 17;
    private static final int knd = 18;
    private static final int kne = 19;
    private static final int knf = 20;
    private static final int kng = 21;
    private static final int knh = 22;
    private static final int kni = 23;
    private static final int knj = 24;
    private static final int knk = 25;
    private static final int knl = 26;
    private static final int knm = 27;
    private static final int knn = 28;
    private static final int cmrd = 29;
    protected static final int kno = 30;
    private static final SFChatCommandParameter[] knp = new SFChatCommandParameter[]{new SFChatCommandParameter("text", SFChatCommandParameter$TYPE.STRING, false, nfb.bqhp)};
    private static final SFChatCommandParameter[] knq = new SFChatCommandParameter[]{new SFChatCommandParameter("filename", SFChatCommandParameter$TYPE.STRING, false, nfb.bqfy)};
    private static final SFChatCommandParameter[] knr = new SFChatCommandParameter[]{new SFChatCommandParameter("filename", SFChatCommandParameter$TYPE.STRING, false, nfb.bqga)};
    private static final SFChatCommandParameter[] kns = new SFChatCommandParameter[]{new SFChatCommandParameter("texture", SFChatCommandParameter$TYPE.STRING, true, nfb.bqhr)};
    private static final SFChatCommandParameter[] knt = new SFChatCommandParameter[0];
    private static final SFChatCommandParameter[] knu = new SFChatCommandParameter[0];
    private static final SFChatCommandParameter[] knv = new SFChatCommandParameter[0];
    private static final SFChatCommandParameter[] knw = new SFChatCommandParameter[0];
    private static final SFChatCommandParameter[] knx = new SFChatCommandParameter[0];
    private static final SFChatCommandParameter[] kny = new SFChatCommandParameter[0];
    private static final SFChatCommandParameter[] knz = new SFChatCommandParameter[0];
    private static final SFChatCommandParameter[] cmre = new SFChatCommandParameter[]{new SFChatCommandParameter("TextureName", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] koa = new SFChatCommandParameter[]{new SFChatCommandParameter("MacroName", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp), new SFChatCommandParameter("MacroDefinition", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] kob = new SFChatCommandParameter[]{new SFChatCommandParameter("MacroName", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp), new SFChatCommandParameter("MacroDefinition", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] koc = new SFChatCommandParameter[]{new SFChatCommandParameter("MacroName", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] kod = new SFChatCommandParameter[]{new SFChatCommandParameter("Model", SFChatCommandParameter$TYPE.INTEGER, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] koe = new SFChatCommandParameter[]{new SFChatCommandParameter("Percentage", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] kof = new SFChatCommandParameter[]{new SFChatCommandParameter("Bool", SFChatCommandParameter$TYPE.BOOLEAN, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] kog = new SFChatCommandParameter[]{new SFChatCommandParameter("0", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp), new SFChatCommandParameter("1", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp), new SFChatCommandParameter("2", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp), new SFChatCommandParameter("3", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] koh = new SFChatCommandParameter[]{new SFChatCommandParameter("X", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp), new SFChatCommandParameter("Y", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp), new SFChatCommandParameter("Z", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] koi = new SFChatCommandParameter[]{new SFChatCommandParameter("Percentage", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] koj = new SFChatCommandParameter[]{new SFChatCommandParameter("Level", SFChatCommandParameter$TYPE.INTEGER, false, nfb.bqdp)};
    private static final dao[] kok = new dao[]{new dau(SFPlayerAccessLevelType.ADMIN, 0, "g_integer", false, new ngj(0), 0, 9999999, nfb.bqdp), new day(SFPlayerAccessLevelType.ADMIN, 1, "g_string", true, "hello, world", nfb.bqdp), new das(SFPlayerAccessLevelType.ADMIN, 2, "g_double", true, new nfi(0.0), 0.0, 9999999.0, nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 3, "g_boolean", true, new nek(false), nfb.bqdp), new daz(SFPlayerAccessLevelType.ADMIN, 4, "g_vector3", true, new SFVector3(0.0f, 0.0f, 0.0f), nfb.bqdp), new dat(SFPlayerAccessLevelType.ADMIN, 5, "g_float", true, new nfu(0.0f), 0.0f, 1.0f, nfb.bqdp), new daw(SFPlayerAccessLevelType.ADMIN, 6, "g_quaternion", true, new nir(0.0f, 0.0f, 0.0f, 0.0f), nfb.bqdp), new daq(SFPlayerAccessLevelType.ADMIN, 7, "g_color", true, SFColorRGBA.BRIGHT_WHITE, nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 8, "g_animrendering", true, new nek(true), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 9, "g_animupdate", true, new nek(true), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 10, "g_meshrendering", true, new nek(true), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 11, "g_envrendering", true, new nek(true), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 12, "g_pp", true, new nek(true), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 13, "g_shadows", true, new nek(true), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 14, "g_lightrendering", true, new nek(true), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 15, "g_transanimrendering", true, new nek(true), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 16, "g_transmeshrendering", true, new nek(true), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 17, "g_vegrendering", true, new nek(true), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 18, "g_rendering2d", true, new nek(true), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 19, "g_particlerendering", true, new nek(true), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 20, "g_linerendering", true, new nek(true), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 21, "g_mirrorrendering", true, new nek(true), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 22, "g_opt_farplanereduction", true, new nek(false), nfb.bqdp), new dat(SFPlayerAccessLevelType.PLAYER, 23, "g_opt_farplaneminpercent", true, new nfu(0.5f), 0.0f, 1.0f, nfb.bqdp), new dat(SFPlayerAccessLevelType.PLAYER, 24, "g_opt_farplanemaxpercentprsecond", true, new nfu(0.02f), 0.0f, 1.0f, nfb.bqdp), new dat(SFPlayerAccessLevelType.PLAYER, 25, "g_opt_farplaneswitchdirectionwaittime", true, new nfu(1.0f), 0.0f, 10.0f, nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 26, "g_opt_shaderdegrade", true, new nek(false), nfb.bqdp), new dat(SFPlayerAccessLevelType.PLAYER, 27, "g_opt_shaderdegrademaxradius", true, new nfu(10.0f), 0.0f, Float.MAX_VALUE, nfb.bqdp), new dat(SFPlayerAccessLevelType.PLAYER, 28, "g_opt_shaderdegrademaxfuncval", true, new nfu(1.0f), 0.0f, Float.MAX_VALUE, nfb.bqdp), new dat(SFPlayerAccessLevelType.PLAYER, 29, "g_opt_shaderdegrademindistance", true, new nfu(50.0f), 0.0f, Float.MAX_VALUE, nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 30, "g_opt_objectclipping", true, new nek(true), nfb.bqdp), new dat(SFPlayerAccessLevelType.PLAYER, 31, "g_opt_objectclippingmaxradius", true, new nfu(100.0f), 0.0f, Float.MAX_VALUE, nfb.bqdp), new dat(SFPlayerAccessLevelType.PLAYER, 32, "g_opt_objectclippingmaxfuncval", true, new nfu(0.016666668f), 0.0f, Float.MAX_VALUE, nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 33, "g_opt_animshadreplace", true, new nek(false), nfb.bqdp), new dat(SFPlayerAccessLevelType.PLAYER, 34, "g_opt_animshadmaxradius", true, new nfu(20.0f), 0.0f, Float.MAX_VALUE, nfb.bqdp), new dat(SFPlayerAccessLevelType.PLAYER, 35, "g_opt_animshadmaxfuncval", true, new nfu(1.0f), 0.0f, Float.MAX_VALUE, nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 36, "g_opt_submatclipping", true, new nek(true), nfb.bqdp), new dat(SFPlayerAccessLevelType.PLAYER, 37, "g_opt_submatclippingglobalmaxradius", true, new nfu(100.0f), 0.0f, Float.MAX_VALUE, nfb.bqdp), new dat(SFPlayerAccessLevelType.PLAYER, 38, "g_opt_submatclippinglocalmaxradius", true, new nfu(100.0f), 0.0f, Float.MAX_VALUE, nfb.bqdp), new dat(SFPlayerAccessLevelType.ADMIN, 39, "g_opt_targetfps", true, new nfu(25.0f), 0.0f, Float.MAX_VALUE, nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 40, "g_opt_animupdatedistance", true, new nek(false), nfb.bqdp), new dat(SFPlayerAccessLevelType.ADMIN, 41, "g_opt_animupdatewait", true, new nfu(0.0f), 0.0f, Float.MAX_VALUE, nfb.bqdp), new dat(SFPlayerAccessLevelType.PLAYER, 42, "g_opt_animupdatedistancereductionstart", true, new nfu(0.001f), 0.0f, Float.MAX_VALUE, nfb.bqdp), new dat(SFPlayerAccessLevelType.PLAYER, 43, "g_opt_animupdatedistancereductionprmeter", true, new nfu(0.001f), 0.0f, Float.MAX_VALUE, nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 44, "g_opt_objectlod", true, new nek(false), nfb.bqdp), new day(SFPlayerAccessLevelType.PLAYER, 45, "g_screenshotdir", false, "./", nfb.bqdp), new day(SFPlayerAccessLevelType.PLAYER, 46, "g_screenshotprefix", false, "DF_Screen", nfb.bqdp), new dau(SFPlayerAccessLevelType.PLAYER, 47, "g_screenshottype", false, new ngj(1), 0, 2, nfb.bqdp), new dau(SFPlayerAccessLevelType.PLAYER, 48, "g_dev_windowwidth", false, new ngj(SFDarkfallConfig.bpja), 640, Integer.MAX_VALUE, nfb.bqdp), new dau(SFPlayerAccessLevelType.PLAYER, 49, "g_dev_windowheight", false, new ngj(SFDarkfallConfig.bpjb), 400, Integer.MAX_VALUE, nfb.bqdp), new dau(SFPlayerAccessLevelType.PLAYER, 50, "g_dev_backbuffercount", false, new ngj(2), 1, 3, nfb.bqdp), new dau(SFPlayerAccessLevelType.PLAYER, 51, "g_dev_backbufferswapeffect", false, new ngj(0), 0, 2, nfb.bqdp), new dau(SFPlayerAccessLevelType.PLAYER, 52, "g_dev_multisampletype", false, new ngj(0), 0, 16, nfb.bqdp), new dau(SFPlayerAccessLevelType.PLAYER, 53, "g_dev_multisamplequality", false, new ngj(0), 0, Integer.MAX_VALUE, nfb.bqdp), new dau(SFPlayerAccessLevelType.PLAYER, 54, "g_dev_monitorrefresh", false, new ngj(80), 60, Integer.MAX_VALUE, nfb.bqdp), new dau(SFPlayerAccessLevelType.PLAYER, 55, "g_dev_presentationtype", false, new ngj(5), 0, 5, nfb.bqdp), new dap(SFPlayerAccessLevelType.PLAYER, 56, "g_dev_windowed", false, new nek(true), nfb.bqdp), new dat(SFPlayerAccessLevelType.ADMIN, 57, "g_hdrl_afterimagereductionfactor", false, new nfu(0.1f), 0.0f, Float.MAX_VALUE, nfb.bqdp), new dat(SFPlayerAccessLevelType.ADMIN, 58, "g_hdrl_dirtremovefactor", false, new nfu(0.2f), 0.0f, 0.99f, nfb.bqdp), new dat(SFPlayerAccessLevelType.ADMIN, 59, "g_hdrl_bloommultiplier", false, new nfu(1.0f), 0.0f, Float.MAX_VALUE, nfb.bqdp), new dat(SFPlayerAccessLevelType.ADMIN, 60, "g_veg_boxsize", false, new nfu(50.0f), 1.0f, 1000.0f, nfb.bqdp), new dau(SFPlayerAccessLevelType.ADMIN, 61, "g_veg_numvegfaces", false, new ngj(70000), 0, Integer.MAX_VALUE, nfb.bqdp), new dau(SFPlayerAccessLevelType.ADMIN, 62, "g_veg_numdivisions", false, new ngj(10), 1, 500, nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 63, "g_shadowmaprendering", true, new nek(false), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 64, "g_animstop", true, new nek(false), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 65, "g_shadowrendering", true, new nek(true), nfb.bqdp), new dat(SFPlayerAccessLevelType.ADMIN, 66, "g_shadowmap_ambient", false, new nfu(0.5f), 0.0f, 1.0f, nfb.bqdp), new dat(SFPlayerAccessLevelType.ADMIN, 67, "g_shadowmap_depthmodifier", false, new nfu(1.0E-5f), 0.0f, 1.0f, nfb.bqdp), new dau(SFPlayerAccessLevelType.ADMIN, 68, "g_shadowmap_sizelevel", false, new ngj(0), 0, 15, nfb.bqdp), new dau(SFPlayerAccessLevelType.ADMIN, 69, "g_shadowmap_sizedirect", false, new ngj(4096), 16, Integer.MAX_VALUE, nfb.bqdp), new dat(SFPlayerAccessLevelType.ADMIN, 70, "g_shadowmap_splitvalue", false, new nfu(0.9f), 0.0f, 1.0f, nfb.bqdp), new dau(SFPlayerAccessLevelType.ADMIN, 71, "g_shadowmap_numsplits", false, new ngj(4), 1, 4, nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 72, "g_cam_perspective", true, new nek(true), nfb.bqdp), new dat(SFPlayerAccessLevelType.ADMIN, 73, "g_cam_farplane", false, new nfu(380.0f), 380.0f, 2000.0f, nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 74, "g_view_transferobjects", true, new nek(true), nfb.bqdp), new dat(SFPlayerAccessLevelType.ADMIN, 75, "g_anim_externalboneinfluence", false, new nfu(0.7f), 0.0f, 1.0f, nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 76, "g_ssao_enable", true, new nek(false), nfb.bqdp), new dat(SFPlayerAccessLevelType.ADMIN, 77, "g_ssao_lerp", false, new nfu(0.99f), 0.0f, 1.0f, nfb.bqdp), new dat(SFPlayerAccessLevelType.ADMIN, 78, "g_ssao_subtractor", false, new nfu(0.0f), 0.0f, 1.0f, nfb.bqdp), new dat(SFPlayerAccessLevelType.ADMIN, 79, "g_ssao_sphere_xy", false, new nfu(0.8f), 0.0f, 1000.0f, nfb.bqdp), new dat(SFPlayerAccessLevelType.ADMIN, 80, "g_ssao_sphere_z", false, new nfu(3.0f), 0.0f, 1000.0f, nfb.bqdp), new dat(SFPlayerAccessLevelType.ADMIN, 81, "g_ssao_small_area_min", false, new nfu(75.0f), 0.0f, 1000.0f, nfb.bqdp), new dat(SFPlayerAccessLevelType.ADMIN, 82, "g_ssao_big_area_min", false, new nfu(90.0f), 0.0f, 1000.0f, nfb.bqdp), new dat(SFPlayerAccessLevelType.ADMIN, 83, "g_ssao_depth_range_factor", false, new nfu(200.0f), 0.0f, 1000.0f, nfb.bqdp), new dat(SFPlayerAccessLevelType.ADMIN, 84, "g_ssao_default_value", false, new nfu(0.55f), 0.0f, 1.0f, nfb.bqdp), new dat(SFPlayerAccessLevelType.ADMIN, 85, "g_ssao_main_factor", false, new nfu(0.2f), 0.0f, 2.0f, nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 86, "g_ssao_random_sphere", true, new nek(false), nfb.bqdp), new dap(SFPlayerAccessLevelType.ADMIN, 87, "g_opt_depthsort", true, new nek(true), nfb.bqdp)};
    public static final bbf kol = new bbf(bkh.class, bja.jtu, "ChatProxyRenderingEngine", kok, null);
    private boolean Initialized;

    private void aaa(mqs mqs2) {
        nlg nlg2 = nfb.brar.aad(new nly("" + mqs2.kph()));
        this.aab(nlg2);
    }

    public bkh() {
        super(kol);
    }

    @Override
    protected final void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.aaa(SFPlayerAccessLevelType.ADMIN, 0, "g_text", nfb.bqho, knp);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 1, "g_sprite", nfb.bqhq, kns);
        this.aaa(SFPlayerAccessLevelType.PLAYER, 2, "g_screenshot", nfb.bqhs, knt);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 3, "g_appplydevice", nfb.bqht, knu);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 4, "g_togglewf", nfb.bqhu, knv);
        this.aaa(SFPlayerAccessLevelType.PLAYER, 5, "g_veg_forceupdate", nfb.bqhw, knx);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 6, "g_veg_applychanges", nfb.bqhx, knx);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 7, "crash_me", nfb.bqhv, knw);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 8, "g_unload_effects", nfb.bqhv, knw);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 9, "cam_play", nfb.bqfy, knq);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 10, "a_city_load", nfb.bqga, knr);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 11, "sfx_reload", nfb.bqdp, kny);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 13, "g_toggle_hands", nfb.bqhv, knw);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 15, "g_ssao_regenerate_sphere", nfb.bqdp, knx);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 14, "g_ssao_save_sphere", nfb.bqdp, knx);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 16, "g_reload_shaders", nfb.bqdp, knz);
        if (Boolean.getBoolean("df.devtools")) {
            this.aaa(SFPlayerAccessLevelType.ADMIN, 29, "g_reload_textures", nfb.bqdp, cmre);
        }
        this.aaa(SFPlayerAccessLevelType.ADMIN, 17, "g_shader_set_macro", nfb.bqdp, koa);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 18, "g_shader_modify_macro", nfb.bqdp, kob);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 19, "g_shader_delete_macro", nfb.bqdp, koc);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 20, "g_shader_target_model", nfb.bqdp, kod);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 21, "g_sm_farplane_percentage", nfb.bqdp, koe);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 22, "g_sm_use_hardcoded_splits", nfb.bqdp, kof);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 23, "g_sm_splits", nfb.bqdp, kog);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 24, "g_sm_deltas", nfb.bqdp, koh);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 25, "g_sm_fadepercentstart", nfb.bqdp, koi);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 26, "g_wireframe_on", nfb.bqdp, knx);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 27, "g_wireframe_off", nfb.bqdp, knx);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 28, "g_lod_override", nfb.bqdp, koj);
    }

    @Override
    protected final void cne() {
        assert (this.Initialized);
        this.dta();
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 256: {
                this.aaa((mqs)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    protected void aab(int n, Object[] objectArray, String string) {
        assert (this.Initialized);
        switch (n) {
            case 0: {
                assert (objectArray.length == 1) : objectArray.length;
                this.air((String)objectArray[0]);
                return;
            }
            case 1: {
                assert (objectArray.length == 1) : objectArray.length;
                this.ais((String)objectArray[0]);
                return;
            }
            case 2: {
                assert (objectArray.length == 0) : objectArray.length;
                this.dvj();
                return;
            }
            case 3: {
                assert (objectArray.length == 0) : objectArray.length;
                this.dvk();
                return;
            }
            case 4: {
                assert (objectArray.length == 0) : objectArray.length;
                this.dvn();
                return;
            }
            case 12: {
                if (objectArray.length != 1) {
                    return;
                }
                this.afm(((nfu)objectArray[0]).sbe());
                return;
            }
            case 5: {
                this.dvl();
                return;
            }
            case 6: {
                this.dvm();
                return;
            }
            case 7: {
                assert (false);
                throw new NullPointerException();
            }
            case 8: {
                SFLevelRemoveDynamicObjectsMessage sFLevelRemoveDynamicObjectsMessage = (SFLevelRemoveDynamicObjectsMessage)this.MessageDelegator.aap(3844, this.GUID, net.bpgm);
                sFLevelRemoveDynamicObjectsMessage.aaa(SFLevelRemoveDynamicObjectsMessage$RemoveTypes.ALL_DYNMIC_OBJECTS);
                this.MessageDelegator.abd(sFLevelRemoveDynamicObjectsMessage);
                return;
            }
            case 9: {
                if (objectArray.length != 1) {
                    return;
                }
                this.aip((String)objectArray[0]);
                return;
            }
            case 10: {
                if (objectArray.length != 1) {
                    return;
                }
                this.aiq((String)objectArray[0]);
                return;
            }
            case 11: {
                String string2 = "xml-files/common/specialeffect/specialeffects.xml";
                String string3 = "xml-files/common/specialeffect/specialeffects_1air_arc_em_fm_gm.xml";
                String string4 = "xml-files/common/specialeffect/specialeffects_2lm_nm_sc_wat_wc.xml";
                try {
                    lzj lzj2 = new lzj();
                    lzj2.aaf(string2, SFGamelogicInfo.jde());
                    lzj2.aaa(string3, SFGamelogicInfo.jde(), false, false);
                    lzj2.aaa(string4, SFGamelogicInfo.jde(), false, false);
                }
                catch (acf acf2) {
                    acf2.printStackTrace();
                    assert (false);
                    return;
                }
                return;
            }
            case 13: {
                SFFirstPersonViewManager.rna = true;
                return;
            }
            case 15: {
                mfc mfc2 = this.dvq();
                mfc2.dne(4096);
                this.MessageDelegator.aab(mfc2);
                return;
            }
            case 14: {
                mfc mfc3 = this.dvq();
                mfc3.dne(8192);
                this.MessageDelegator.aab(mfc3);
                return;
            }
            case 16: {
                mps mps2 = this.dvr();
                mps2.cwc(4);
                this.MessageDelegator.aaa(mps2);
                return;
            }
            case 29: {
                mps mps3 = this.dvr();
                mps3.cwc(256);
                mps3.setTextureName((String)objectArray[0]);
                this.MessageDelegator.aaa(mps3);
                return;
            }
            case 17: {
                mpx mpx2 = this.dvs();
                mpx2.bmwk = 4;
                mpx2.bmwm = (String)objectArray[0];
                mpx2.bmwn = (String)objectArray[1];
                this.MessageDelegator.aaa(mpx2);
                return;
            }
            case 18: {
                mpx mpx3 = this.dvs();
                mpx3.bmwk = 8;
                mpx3.bmwm = (String)objectArray[0];
                mpx3.bmwn = (String)objectArray[1];
                this.MessageDelegator.aaa(mpx3);
                return;
            }
            case 19: {
                mpx mpx4 = this.dvs();
                mpx4.bmwk = 2;
                mpx4.bmwm = (String)objectArray[0];
                this.MessageDelegator.aaa(mpx4);
                return;
            }
            case 20: {
                mpx mpx5 = this.dvs();
                mpx5.bmwk = 1;
                mpx5.bmwl = ((ngj)objectArray[0]).sfm();
                this.MessageDelegator.aaa(mpx5);
                return;
            }
            case 21: {
                mfe mfe2 = this.dvp();
                mfe2.dng(2048);
                mfe2.avp(((nfu)objectArray[0]).sbe());
                this.MessageDelegator.aab(mfe2);
                return;
            }
            case 22: {
                mfe mfe3 = this.dvp();
                mfe3.dng(4096);
                mfe3.bkc(((nek)objectArray[0]).rzh());
                this.MessageDelegator.aab(mfe3);
                return;
            }
            case 23: {
                mfe mfe4 = this.dvp();
                mfe4.dng(8192);
                nmh nmh2 = new nmh();
                nmh2.x = ((nfu)objectArray[0]).sbe();
                nmh2.y = ((nfu)objectArray[1]).sbe();
                nmh2.z = ((nfu)objectArray[2]).sbe();
                nmh2.btms = ((nfu)objectArray[3]).sbe();
                mfe4.aac(nmh2);
                this.MessageDelegator.aab(mfe4);
                return;
            }
            case 24: {
                mfe mfe5 = this.dvp();
                mfe5.dng(114688);
                mfe5.avq(((nfu)objectArray[0]).sbe());
                mfe5.avr(((nfu)objectArray[1]).sbe());
                mfe5.avs(((nfu)objectArray[2]).sbe());
                this.MessageDelegator.aab(mfe5);
                return;
            }
            case 25: {
                mfe mfe6 = this.dvp();
                mfe6.dng(131072);
                mfe6.avt(((nfu)objectArray[0]).sbe());
                this.MessageDelegator.aab(mfe6);
                return;
            }
            case 26: {
                mfg mfg2 = this.dvo();
                mfg2.dnm(0x1000000);
                mfg2.bjtd = true;
                this.aaa(mfg2);
                return;
            }
            case 27: {
                mfg mfg3 = this.dvo();
                mfg3.dnm(0x1000000);
                mfg3.bjtd = false;
                this.aaa(mfg3);
                return;
            }
            case 28: {
                assert (objectArray.length == 1);
                int n2 = ((ngj)objectArray[0]).sfm();
                mfg mfg4 = this.dvo();
                mfg4.dnm(0x2000000);
                mfg4.bjte = n2;
                this.aaa(mfg4);
                return;
            }
        }
        super.aab(n, objectArray, string);
    }

    @Override
    protected void aab(int n, Object object) {
        switch (n) {
            case 0: {
                return;
            }
            case 1: {
                return;
            }
            case 2: {
                return;
            }
            case 3: {
                return;
            }
            case 4: {
                return;
            }
            case 5: {
                return;
            }
            case 6: {
                return;
            }
            case 7: {
                return;
            }
            case 8: {
                nek nek2 = (nek)this.aqk(8);
                mfg mfg2 = this.dvo();
                mfg2.dnm(1);
                mfg2.blc(nek2.rzh());
                this.aaa(mfg2);
                return;
            }
            case 9: {
                nek nek3 = (nek)this.aqk(9);
                mfg mfg3 = this.dvo();
                mfg3.dnm(2);
                mfg3.bld(nek3.rzh());
                this.aaa(mfg3);
                return;
            }
            case 10: {
                nek nek4 = (nek)this.aqk(10);
                mfg mfg4 = this.dvo();
                mfg4.dnm(4);
                mfg4.blh(nek4.rzh());
                this.aaa(mfg4);
                return;
            }
            case 11: {
                nek nek5 = (nek)this.aqk(11);
                mfg mfg5 = this.dvo();
                mfg5.dnm(8);
                mfg5.ble(nek5.rzh());
                this.aaa(mfg5);
                return;
            }
            case 12: {
                nek nek6 = (nek)this.aqk(12);
                mfg mfg6 = this.dvo();
                mfg6.dnm(16);
                mfg6.blk(nek6.rzh());
                this.aaa(mfg6);
                return;
            }
            case 13: {
                nek nek7 = (nek)this.aqk(13);
                mfg mfg7 = this.dvo();
                mfg7.dnm(32);
                mfg7.aqk(nek7.rzh());
                this.aaa(mfg7);
                return;
            }
            case 14: {
                nek nek8 = (nek)this.aqk(14);
                mfg mfg8 = this.dvo();
                mfg8.dnm(64);
                mfg8.blf(nek8.rzh());
                this.aaa(mfg8);
                return;
            }
            case 15: {
                nek nek9 = (nek)this.aqk(15);
                mfg mfg9 = this.dvo();
                mfg9.dnm(256);
                mfg9.bll(nek9.rzh());
                this.aaa(mfg9);
                return;
            }
            case 16: {
                nek nek10 = (nek)this.aqk(16);
                mfg mfg10 = this.dvo();
                mfg10.dnm(128);
                mfg10.blm(nek10.rzh());
                this.aaa(mfg10);
                return;
            }
            case 17: {
                nek nek11 = (nek)this.aqk(17);
                mfg mfg11 = this.dvo();
                mfg11.dnm(512);
                mfg11.bln(nek11.rzh());
                this.aaa(mfg11);
                return;
            }
            case 18: {
                nek nek12 = (nek)this.aqk(18);
                mfg mfg12 = this.dvo();
                mfg12.dnm(1024);
                mfg12.blb(nek12.rzh());
                this.aaa(mfg12);
                return;
            }
            case 19: {
                nek nek13 = (nek)this.aqk(19);
                mfg mfg13 = this.dvo();
                mfg13.dnm(2048);
                mfg13.blj(nek13.rzh());
                this.aaa(mfg13);
                return;
            }
            case 20: {
                nek nek14 = (nek)this.aqk(20);
                mfg mfg14 = this.dvo();
                mfg14.dnm(4096);
                mfg14.blg(nek14.rzh());
                this.aaa(mfg14);
                return;
            }
            case 21: {
                nek nek15 = (nek)this.aqk(21);
                mfg mfg15 = this.dvo();
                mfg15.dnm(8192);
                mfg15.bli(nek15.rzh());
                this.aaa(mfg15);
                return;
            }
            case 63: {
                nek nek16 = (nek)this.aqk(63);
                mfe mfe2 = this.dvp();
                mfe2.dng(1);
                mfe2.bka(nek16.rzh());
                this.aaa(mfe2);
                return;
            }
            case 66: {
                nfu nfu2 = (nfu)this.aqk(66);
                mfe mfe3 = this.dvp();
                mfe3.dng(2);
                mfe3.avn(nfu2.sbe());
                this.aaa(mfe3);
                return;
            }
            case 67: {
                nfu nfu3 = (nfu)this.aqk(67);
                mfe mfe4 = this.dvp();
                mfe4.dng(4);
                mfe4.setDepthModifier(nfu3.sbe());
                this.aaa(mfe4);
                return;
            }
            case 70: {
                nfu nfu4 = (nfu)this.aqk(70);
                mfe mfe5 = this.dvp();
                mfe5.dng(16);
                mfe5.avo(nfu4.sbe());
                this.aaa(mfe5);
                return;
            }
            case 68: {
                ngj ngj2 = (ngj)this.aqk(68);
                mfe mfe6 = this.dvp();
                mfe6.dng(8);
                mfe6.dni(ngj2.sfm());
                this.aaa(mfe6);
                return;
            }
            case 69: {
                ngj ngj3 = (ngj)this.aqk(69);
                mfe mfe7 = this.dvp();
                mfe7.dng(64);
                mfe7.dnh(ngj3.sfm());
                this.aaa(mfe7);
                return;
            }
            case 71: {
                ngj ngj4 = (ngj)this.aqk(71);
                mfe mfe8 = this.dvp();
                mfe8.dng(32);
                mfe8.dnf(ngj4.sfm());
                this.aaa(mfe8);
                return;
            }
            case 64: {
                nek nek17 = (nek)this.aqk(64);
                SFDarkfallConfig.bpiw = nek17.rzh();
                return;
            }
            case 65: {
                nek nek18 = (nek)this.aqk(65);
                mfg mfg16 = this.dvo();
                mfg16.dnm(32);
                mfg16.bka(nek18.rzh());
                this.aaa(mfg16);
                return;
            }
            case 22: {
                nek nek19 = (nek)this.aqk(22);
                mev mev2 = this.dvt();
                mev2.dnb(1);
                mev2.bjp(nek19.rzh());
                mev2.auv(((nfu)this.aqk(23)).sbe());
                mev2.aur(((nfu)this.aqk(24)).sbe());
                mev2.aup(((nfu)this.aqk(25)).sbe());
                this.aaa(mev2);
                return;
            }
            case 26: {
                nek nek20 = (nek)this.aqk(26);
                mev mev3 = this.dvt();
                mev3.dnb(4);
                mev3.bjt(nek20.rzh());
                mev3.aut(((nfu)this.aqk(27)).sbe());
                mev3.auz(((nfu)this.aqk(28)).sbe());
                mev3.auu(((nfu)this.aqk(29)).sbe());
                this.aaa(mev3);
                return;
            }
            case 30: {
                nek nek21 = (nek)this.aqk(30);
                mev mev4 = this.dvt();
                mev4.dnb(2);
                mev4.bjr(nek21.rzh());
                mev4.aus(((nfu)this.aqk(31)).sbe());
                mev4.auo(((nfu)this.aqk(32)).sbe());
                this.aaa(mev4);
                return;
            }
            case 33: {
                nek nek22 = (nek)this.aqk(33);
                mev mev5 = this.dvt();
                mev5.dnb(32);
                mev5.bjo(nek22.rzh());
                mev5.auq(((nfu)this.aqk(27)).sbe());
                mev5.aun(((nfu)this.aqk(28)).sbe());
                this.aaa(mev5);
                return;
            }
            case 36: {
                nek nek23 = (nek)this.aqk(36);
                mev mev6 = this.dvt();
                mev6.dnb(16);
                mev6.bjq(nek23.rzh());
                mev6.auw(((nfu)this.aqk(37)).sbe());
                mev6.auy(((nfu)this.aqk(38)).sbe());
                this.aaa(mev6);
                return;
            }
            case 87: {
                nek nek24 = (nek)this.aqk(87);
                mev mev7 = this.dvt();
                mev7.dnb(2048);
                mev7.bjv(nek24.rzh());
                this.aaa(mev7);
                return;
            }
            case 39: {
                mev mev8 = this.dvt();
                mev8.dnb(64);
                mev8.ava(((nfu)this.aqk(39)).sbe());
                this.aaa(mev8);
                return;
            }
            case 44: {
                nek nek25 = (nek)this.aqk(44);
                mev mev9 = this.dvt();
                mev9.dnb(8);
                mev9.bjs(nek25.rzh());
                this.aaa(mev9);
                return;
            }
            case 40: {
                nek nek26 = (nek)this.aqk(40);
                mev mev10 = this.dvt();
                mev10.dnb(256);
                mev10.bju(nek26.rzh());
                mev10.avb(((nfu)this.aqk(42)).sbe());
                mev10.avc(((nfu)this.aqk(43)).sbe());
                this.aaa(mev10);
                return;
            }
            case 41: {
                mev mev11 = this.dvt();
                mev11.dnb(128);
                mev11.avd(((nfu)this.aqk(41)).sbe());
                this.aaa(mev11);
                return;
            }
            case 57: {
                meu meu2 = this.dvv();
                meu2.dna(1);
                meu2.auk(((nfu)this.aqk(57)).sbe());
                this.aaa(meu2);
                return;
            }
            case 58: {
                meu meu3 = this.dvv();
                meu3.dna(2);
                meu3.aul(((nfu)this.aqk(58)).sbe());
                this.aaa(meu3);
                return;
            }
            case 59: {
                meu meu4 = this.dvv();
                meu4.dna(4);
                meu4.aum(((nfu)this.aqk(59)).sbe());
                this.aaa(meu4);
                return;
            }
            case 60: {
                return;
            }
            case 62: {
                return;
            }
            case 61: {
                return;
            }
            case 72: {
                boolean bl = ((nek)this.aqk(72)).rzh();
                mha mha2 = this.duu();
                if (bl) {
                    mha2.dpg(1024);
                } else {
                    mha2.dpg(2048);
                }
                this.MessageDelegator.aaa(mha2);
                return;
            }
            case 73: {
                float f = ((nfu)this.aqk(73)).sbe();
                SFObject sFObject = this.MessageDelegator.aad(net.bbr);
                if (sFObject instanceof dpv) {
                    ((dpv)sFObject).aoe(f);
                }
                mha mha3 = this.duu();
                mha3.dpg(2);
                mha3.aoe(f);
                this.MessageDelegator.aaa(mha3);
                return;
            }
            case 74: {
                nek nek27 = (nek)this.aqk(74);
                mfg mfg17 = this.dvo();
                mfg17.dnm(65536);
                mfg17.blp(nek27.rzh());
                this.aaa(mfg17);
                return;
            }
            case 75: {
                float f = ((nfu)this.aqk(75)).sbe();
                mgd mgd2 = (mgd)this.MessageDelegator.aae(3085);
                mgd2.doh(1);
                mgd2.avx(f);
                mgd2.ahm(this.getGUID());
                mgd2.blu(this.getGUID());
                this.MessageDelegator.aaa(mgd2);
                return;
            }
            case 76: {
                boolean bl = ((nek)this.aqk(76)).rzh();
                mfc mfc2 = this.dvq();
                mfc2.dne(1);
                mfc2.bjy(bl);
                this.aaa(mfc2);
                return;
            }
            case 77: {
                float f = ((nfu)this.aqk(77)).sbe();
                mfc mfc3 = this.dvq();
                mfc3.dne(2);
                mfc3.ave(f);
                this.aaa(mfc3);
                return;
            }
            case 78: {
                float f = ((nfu)this.aqk(78)).sbe();
                mfc mfc4 = this.dvq();
                mfc4.dne(4);
                mfc4.avf(f);
                this.aaa(mfc4);
                return;
            }
            case 79: {
                float f = ((nfu)this.aqk(79)).sbe();
                mfc mfc5 = this.dvq();
                mfc5.dne(8);
                mfc5.avg(f);
                this.aaa(mfc5);
                return;
            }
            case 80: {
                float f = ((nfu)this.aqk(80)).sbe();
                mfc mfc6 = this.dvq();
                mfc6.dne(16);
                mfc6.avh(f);
                this.aaa(mfc6);
                return;
            }
            case 81: {
                float f = ((nfu)this.aqk(81)).sbe();
                mfc mfc7 = this.dvq();
                mfc7.dne(32);
                mfc7.avi(f);
                this.aaa(mfc7);
                return;
            }
            case 82: {
                float f = ((nfu)this.aqk(82)).sbe();
                mfc mfc8 = this.dvq();
                mfc8.dne(64);
                mfc8.avj(f);
                this.aaa(mfc8);
                return;
            }
            case 83: {
                float f = ((nfu)this.aqk(83)).sbe();
                mfc mfc9 = this.dvq();
                mfc9.dne(128);
                mfc9.avk(f);
                this.aaa(mfc9);
                return;
            }
            case 84: {
                float f = ((nfu)this.aqk(84)).sbe();
                mfc mfc10 = this.dvq();
                mfc10.dne(256);
                mfc10.avl(f);
                this.aaa(mfc10);
                return;
            }
            case 85: {
                float f = ((nfu)this.aqk(85)).sbe();
                mfc mfc11 = this.dvq();
                mfc11.dne(512);
                mfc11.avm(f);
                this.aaa(mfc11);
                return;
            }
            case 86: {
                boolean bl = ((nek)this.aqk(76)).rzh();
                mfc mfc12 = this.dvq();
                if (bl) {
                    mfc12.dne(1024);
                } else {
                    mfc12.dne(2048);
                }
                this.aaa(mfc12);
                return;
            }
        }
        super.aab(n, object);
    }

    private void aip(String string) {
        ltm ltm2 = new ltm();
        nnq nnq2 = ltm2.bho(string);
        if (nnq2 == null) {
            return;
        }
        SFGUID sFGUID = this.MessageDelegator.kbu();
        nnr nnr2 = new nnr();
        nnr2.setGUID(sFGUID);
        nnr2.aaa(nnq2);
        this.MessageDelegator.aaa(nnr2);
    }

    private void aiq(String string) {
        ltt ltt2 = new ltt();
        bml bml2 = ltt2.bhr(string);
        if (bml2 == null) {
            return;
        }
        ewh ewh2 = (ewh)this.MessageDelegator.aap(18689, this.GUID, net.bpcc);
        ewh2.aae(bml2);
        this.MessageDelegator.abd(ewh2);
    }

    private void air(String string) {
        mlw mlw2 = (mlw)this.atj(257);
        mlw2.ahm(this.MessageDelegator.azx(this.GUID));
        mlw2.csy(1);
        mlw2.setColor(SFColorRGBA.BRIGHT_WHITE);
        mlw2.setDisplayMethod(288);
        mlw2.bas(null);
        mlw2.setPosition(new SFVector2(100.0f, 100.0f));
        mlw2.setRectStop(new SFVector2(300.0f, 120.0f));
        mlw2.setText(string);
        mlw2.csz(0);
        mlw2.cta(0);
        mlw2.setVisible(true);
        mlw2.setZPos(0.0f);
        this.aab(mlw2);
    }

    private void ais(String string) {
        mlv mlv2 = (mlv)this.atj(259);
        mlv2.ahm(this.MessageDelegator.azx(this.GUID));
        mlv2.bjk(true);
        mlv2.dsn(1);
        mlv2.bng(true);
        mlv2.aar(new SFRectangle(200, 200, 100, 100));
        mlv2.acn(SFColorRGBA.BRIGHT_WHITE);
        mlv2.aao(new SFVector2(100.0f, 100.0f));
        mlv2.axa(0.0f);
        mlv2.ain(new SFVector3(10.0f, 10.0f, 0.0f));
        mlv2.aan(new SFVector2(1.0f, 1.0f));
        mlv2.bly(string);
        mlv2.bnf(false);
        mlv2.bne(false);
        mlv2.setVisible(true);
        mlv2.setZPos(0.0f);
        this.aab(mlv2);
    }

    private void dvj() {
    }

    private void dvk() {
        mer mer2 = this.dvu();
        mer2.dmu(1);
        mer2.dmv(((ngj)this.aqk(48)).sfm());
        mer2.dmw(((ngj)this.aqk(49)).sfm());
        mer2.dmp(((ngj)this.aqk(50)).sfm());
        mer2.dmq(((ngj)this.aqk(51)).sfm());
        mer2.dmx(((ngj)this.aqk(52)).sfm());
        mer2.dms(((ngj)this.aqk(53)).sfm());
        mer2.dmr(((ngj)this.aqk(54)).sfm());
        mer2.dmt(((ngj)this.aqk(55)).sfm());
        this.aaa(mer2);
    }

    private void dvl() {
        mfh mfh2 = new mfh();
        mfh2.blt(SFGUID.DUMMY_GUID);
        mfh2.blu(SFGUID.DUMMY_GUID);
        mfh2.dnt(8);
        this.aaa(mfh2);
    }

    private void dvm() {
        mfh mfh2 = new mfh();
        mfh2.blt(SFGUID.DUMMY_GUID);
        mfh2.blu(SFGUID.DUMMY_GUID);
        mfh2.dnt(7);
        mfh2.avv(((nfu)this.aqk(60)).sbe());
        mfh2.dnr(((ngj)this.aqk(62)).sfm());
        mfh2.dns(((ngj)this.aqk(61)).sfm());
        this.aaa(mfh2);
    }

    private void dvn() {
        int n = ((ngj)this.aqk(48)).sfm();
        int n2 = ((ngj)this.aqk(49)).sfm();
        mer mer2 = this.dvu();
        mer2.dmv(n);
        mer2.dmw(n2);
        this.aaa(mer2);
    }

    private mfg dvo() {
        mfg mfg2 = new mfg();
        mfg2.blt(SFGUID.DUMMY_GUID);
        mfg2.blu(this.getGUID());
        return mfg2;
    }

    private mfe dvp() {
        mfe mfe2 = new mfe();
        mfe2.blt(SFGUID.DUMMY_GUID);
        mfe2.blu(this.getGUID());
        return mfe2;
    }

    private mfc dvq() {
        mfc mfc2 = new mfc();
        mfc2.blt(SFGUID.DUMMY_GUID);
        mfc2.blu(this.getGUID());
        return mfc2;
    }

    private mps dvr() {
        mps mps2 = (mps)this.MessageDelegator.aag(12);
        mps2.blu(this.getGUID());
        mps2.TextureName = "";
        mps2.kyl = "";
        mps2.oia = "";
        mps2.akty = "";
        mps2.aktz = "";
        mps2.akua = "";
        mps2.akub = "";
        mps2.akuc = "";
        return mps2;
    }

    private mpx dvs() {
        mpx mpx2 = (mpx)this.MessageDelegator.aag(24);
        mpx2.blu(this.getGUID());
        return mpx2;
    }

    private void afm(float f) {
        assert (this.MessageDelegator != null);
        flh flh2 = (flh)this.MessageDelegator.aap(1795, this.GUID, net.bpfn);
        flh2.hlv = f;
        flh2.cnu(64);
        this.MessageDelegator.abd(flh2);
    }

    private mev dvt() {
        mev mev2 = new mev();
        mev2.blt(SFGUID.DUMMY_GUID);
        mev2.blu(SFGUID.DUMMY_GUID);
        return mev2;
    }

    private mer dvu() {
        mer mer2 = new mer();
        mer2.blt(SFGUID.DUMMY_GUID);
        mer2.blu(SFGUID.DUMMY_GUID);
        return mer2;
    }

    private meu dvv() {
        meu meu2 = new meu();
        meu2.blt(SFGUID.DUMMY_GUID);
        meu2.blu(SFGUID.DUMMY_GUID);
        return meu2;
    }

    private mha duu() {
        mha mha2 = (mha)this.MessageDelegator.aae(2054);
        mha2.blu(this.GUID);
        mha2.bjk(false);
        mha2.avf(false);
        mha2.bgk(net.bbr);
        return mha2;
    }
}

