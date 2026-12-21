// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.gamelogic.message.level.SFLevelRemoveDynamicObjectsMessage$RemoveTypes;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFRectangle;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class gpu
extends hwv {
    private static final int gXG = 0;
    private static final int hxv = 1;
    private static final int hxw = 2;
    private static final int hxx = 3;
    private static final int hxy = 4;
    private static final int hxz = 5;
    private static final int hxA = 6;
    private static final int hxB = 7;
    private static final int hxC = 8;
    private static final int hxD = 9;
    private static final int hxE = 10;
    private static final int hxF = 11;
    private static final int hxG = 12;
    private static final int hxH = 13;
    private static final int hxI = 14;
    private static final int hxJ = 15;
    private static final int hxK = 16;
    private static final int hxL = 17;
    private static final int hxM = 18;
    private static final int hxN = 19;
    private static final int hxO = 20;
    private static final int hxP = 21;
    private static final int hxQ = 22;
    private static final int hxR = 23;
    private static final int hxS = 24;
    private static final int hxT = 25;
    private static final int hxU = 26;
    private static final int hxV = 27;
    private static final int hxW = 28;
    private static final int hxX = 29;
    private static final int hxY = 30;
    private static final int hxZ = 31;
    private static final int hya = 32;
    private static final int hyb = 33;
    private static final int hyc = 34;
    private static final int hyd = 35;
    private static final int hye = 36;
    private static final int hyf = 37;
    private static final int hyg = 38;
    private static final int hyh = 39;
    private static final int hyi = 40;
    private static final int hyj = 41;
    private static final int hyk = 42;
    private static final int hyl = 43;
    private static final int hym = 44;
    private static final int hyn = 45;
    private static final int hyo = 46;
    private static final int hyp = 47;
    private static final int hyq = 48;
    private static final int hyr = 49;
    private static final int hys = 50;
    private static final int hyt = 51;
    private static final int hyu = 52;
    private static final int hyv = 53;
    private static final int hyw = 54;
    private static final int hyx = 55;
    private static final int hyy = 56;
    private static final int hyz = 57;
    private static final int hyA = 58;
    private static final int hyB = 59;
    private static final int hyC = 60;
    private static final int hyD = 61;
    private static final int hyE = 62;
    private static final int hyF = 63;
    private static final int hyG = 64;
    private static final int hyH = 65;
    private static final int hyI = 66;
    private static final int hyJ = 67;
    private static final int hyK = 68;
    private static final int hyL = 69;
    private static final int hyM = 70;
    private static final int hyN = 71;
    private static final int hyO = 72;
    private static final int hyP = 73;
    private static final int hyQ = 74;
    private static final int hyR = 75;
    private static final int hyS = 76;
    private static final int hyT = 77;
    private static final int hyU = 78;
    private static final int hyV = 79;
    private static final int hyW = 80;
    private static final int hyX = 81;
    private static final int hyY = 82;
    private static final int hyZ = 83;
    private static final int hza = 84;
    private static final int hzb = 85;
    private static final int hzc = 86;
    private static final int hzd = 87;
    protected static final int dwr = 88;
    private static final int hze = 0;
    private static final int hzf = 1;
    private static final int hzg = 2;
    private static final int hzh = 3;
    private static final int hzi = 4;
    private static final int hzj = 5;
    private static final int hzk = 6;
    private static final int hzl = 7;
    private static final int hzm = 8;
    private static final int hzn = 9;
    private static final int hzo = 10;
    private static final int hzp = 11;
    private static final int hzq = 12;
    private static final int hzr = 13;
    private static final int hzs = 14;
    private static final int hzt = 15;
    private static final int hzu = 16;
    private static final int hzv = 17;
    private static final int hzw = 18;
    private static final int hzx = 19;
    private static final int hzy = 20;
    private static final int hzz = 21;
    private static final int hzA = 22;
    private static final int hzB = 23;
    private static final int hzC = 24;
    private static final int hzD = 25;
    private static final int hzE = 26;
    private static final int hzF = 27;
    private static final int hzG = 28;
    protected static final int Iw = 29;
    private static final aan[] hzH = new aan[]{new aan("text", SFChatCommandParameter$TYPE.STRING, false, eab.ePE)};
    private static final aan[] hzI = new aan[]{new aan("filename", SFChatCommandParameter$TYPE.STRING, false, eab.eON)};
    private static final aan[] hzJ = new aan[]{new aan("filename", SFChatCommandParameter$TYPE.STRING, false, eab.eOP)};
    private static final aan[] hzK = new aan[]{new aan("texture", SFChatCommandParameter$TYPE.STRING, true, eab.ePG)};
    private static final aan[] hzL = new aan[0];
    private static final aan[] hzM = new aan[0];
    private static final aan[] hzN = new aan[0];
    private static final aan[] hzO = new aan[0];
    private static final aan[] hzP = new aan[0];
    private static final aan[] hzQ = new aan[0];
    private static final aan[] hzR = new aan[0];
    private static final aan[] hzS = new aan[]{new aan("MacroName", SFChatCommandParameter$TYPE.STRING, false, eab.eNT), new aan("MacroDefinition", SFChatCommandParameter$TYPE.STRING, false, eab.eNT)};
    private static final aan[] hzT = new aan[]{new aan("MacroName", SFChatCommandParameter$TYPE.STRING, false, eab.eNT), new aan("MacroDefinition", SFChatCommandParameter$TYPE.STRING, false, eab.eNT)};
    private static final aan[] hzU = new aan[]{new aan("MacroName", SFChatCommandParameter$TYPE.STRING, false, eab.eNT)};
    private static final aan[] hzV = new aan[]{new aan("Model", SFChatCommandParameter$TYPE.INTEGER, false, eab.eNT)};
    private static final aan[] hzW = new aan[]{new aan("Percentage", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT)};
    private static final aan[] hzX = new aan[]{new aan("Bool", SFChatCommandParameter$TYPE.BOOLEAN, false, eab.eNT)};
    private static final aan[] hzY = new aan[]{new aan("0", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT), new aan("1", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT), new aan("2", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT), new aan("3", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT)};
    private static final aan[] hzZ = new aan[]{new aan("X", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT), new aan("Y", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT), new aan("Z", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT)};
    private static final aan[] hAa = new aan[]{new aan("Percentage", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT)};
    private static final aan[] hAb = new aan[]{new aan("Level", SFChatCommandParameter$TYPE.INTEGER, false, eab.eNT)};
    private static final ezp[] eH = new ezp[]{new emd(SFPlayerAccessLevelType.ADMIN, 0, "g_integer", false, new lth(0), 0, 9999999, eab.eNT), new hdi(SFPlayerAccessLevelType.ADMIN, 1, "g_string", true, "hello, world", eab.eNT), new hgb(SFPlayerAccessLevelType.ADMIN, 2, "g_double", true, new hkv(0.0), 0.0, 9999999.0, eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 3, "g_boolean", true, new hnz(false), eab.eNT), new chf(SFPlayerAccessLevelType.ADMIN, 4, "g_vector3", true, new SFVector3(0.0f, 0.0f, 0.0f), eab.eNT), new jez(SFPlayerAccessLevelType.ADMIN, 5, "g_float", true, new koz(0.0f), 0.0f, 1.0f, eab.eNT), new brt(SFPlayerAccessLevelType.ADMIN, 6, "g_quaternion", true, new jei(0.0f, 0.0f, 0.0f, 0.0f), eab.eNT), new its(SFPlayerAccessLevelType.ADMIN, 7, "g_color", true, SFColorRGBA.BRIGHT_WHITE, eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 8, "g_animrendering", true, new hnz(true), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 9, "g_animupdate", true, new hnz(true), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 10, "g_meshrendering", true, new hnz(true), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 11, "g_envrendering", true, new hnz(true), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 12, "g_pp", true, new hnz(true), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 13, "g_shadows", true, new hnz(true), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 14, "g_lightrendering", true, new hnz(true), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 15, "g_transanimrendering", true, new hnz(true), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 16, "g_transmeshrendering", true, new hnz(true), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 17, "g_vegrendering", true, new hnz(true), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 18, "g_rendering2d", true, new hnz(true), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 19, "g_particlerendering", true, new hnz(true), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 20, "g_linerendering", true, new hnz(true), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 21, "g_mirrorrendering", true, new hnz(true), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 22, "g_opt_farplanereduction", true, new hnz(false), eab.eNT), new jez(SFPlayerAccessLevelType.PLAYER, 23, "g_opt_farplaneminpercent", true, new koz(0.5f), 0.0f, 1.0f, eab.eNT), new jez(SFPlayerAccessLevelType.PLAYER, 24, "g_opt_farplanemaxpercentprsecond", true, new koz(0.02f), 0.0f, 1.0f, eab.eNT), new jez(SFPlayerAccessLevelType.PLAYER, 25, "g_opt_farplaneswitchdirectionwaittime", true, new koz(1.0f), 0.0f, 10.0f, eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 26, "g_opt_shaderdegrade", true, new hnz(false), eab.eNT), new jez(SFPlayerAccessLevelType.PLAYER, 27, "g_opt_shaderdegrademaxradius", true, new koz(10.0f), 0.0f, Float.MAX_VALUE, eab.eNT), new jez(SFPlayerAccessLevelType.PLAYER, 28, "g_opt_shaderdegrademaxfuncval", true, new koz(1.0f), 0.0f, Float.MAX_VALUE, eab.eNT), new jez(SFPlayerAccessLevelType.PLAYER, 29, "g_opt_shaderdegrademindistance", true, new koz(50.0f), 0.0f, Float.MAX_VALUE, eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 30, "g_opt_objectclipping", true, new hnz(true), eab.eNT), new jez(SFPlayerAccessLevelType.PLAYER, 31, "g_opt_objectclippingmaxradius", true, new koz(100.0f), 0.0f, Float.MAX_VALUE, eab.eNT), new jez(SFPlayerAccessLevelType.PLAYER, 32, "g_opt_objectclippingmaxfuncval", true, new koz(0.016666668f), 0.0f, Float.MAX_VALUE, eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 33, "g_opt_animshadreplace", true, new hnz(false), eab.eNT), new jez(SFPlayerAccessLevelType.PLAYER, 34, "g_opt_animshadmaxradius", true, new koz(20.0f), 0.0f, Float.MAX_VALUE, eab.eNT), new jez(SFPlayerAccessLevelType.PLAYER, 35, "g_opt_animshadmaxfuncval", true, new koz(1.0f), 0.0f, Float.MAX_VALUE, eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 36, "g_opt_submatclipping", true, new hnz(true), eab.eNT), new jez(SFPlayerAccessLevelType.PLAYER, 37, "g_opt_submatclippingglobalmaxradius", true, new koz(100.0f), 0.0f, Float.MAX_VALUE, eab.eNT), new jez(SFPlayerAccessLevelType.PLAYER, 38, "g_opt_submatclippinglocalmaxradius", true, new koz(100.0f), 0.0f, Float.MAX_VALUE, eab.eNT), new jez(SFPlayerAccessLevelType.ADMIN, 39, "g_opt_targetfps", true, new koz(25.0f), 0.0f, Float.MAX_VALUE, eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 40, "g_opt_animupdatedistance", true, new hnz(false), eab.eNT), new jez(SFPlayerAccessLevelType.ADMIN, 41, "g_opt_animupdatewait", true, new koz(0.0f), 0.0f, Float.MAX_VALUE, eab.eNT), new jez(SFPlayerAccessLevelType.PLAYER, 42, "g_opt_animupdatedistancereductionstart", true, new koz(0.001f), 0.0f, Float.MAX_VALUE, eab.eNT), new jez(SFPlayerAccessLevelType.PLAYER, 43, "g_opt_animupdatedistancereductionprmeter", true, new koz(0.001f), 0.0f, Float.MAX_VALUE, eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 44, "g_opt_objectlod", true, new hnz(false), eab.eNT), new hdi(SFPlayerAccessLevelType.PLAYER, 45, "g_screenshotdir", false, "./", eab.eNT), new hdi(SFPlayerAccessLevelType.PLAYER, 46, "g_screenshotprefix", false, "DF_Screen", eab.eNT), new emd(SFPlayerAccessLevelType.PLAYER, 47, "g_screenshottype", false, new lth(1), 0, 2, eab.eNT), new emd(SFPlayerAccessLevelType.PLAYER, 48, "g_dev_windowwidth", false, new lth(hip.idk), 640, Integer.MAX_VALUE, eab.eNT), new emd(SFPlayerAccessLevelType.PLAYER, 49, "g_dev_windowheight", false, new lth(hip.idl), 400, Integer.MAX_VALUE, eab.eNT), new emd(SFPlayerAccessLevelType.PLAYER, 50, "g_dev_backbuffercount", false, new lth(2), 1, 3, eab.eNT), new emd(SFPlayerAccessLevelType.PLAYER, 51, "g_dev_backbufferswapeffect", false, new lth(0), 0, 2, eab.eNT), new emd(SFPlayerAccessLevelType.PLAYER, 52, "g_dev_multisampletype", false, new lth(0), 0, 16, eab.eNT), new emd(SFPlayerAccessLevelType.PLAYER, 53, "g_dev_multisamplequality", false, new lth(0), 0, Integer.MAX_VALUE, eab.eNT), new emd(SFPlayerAccessLevelType.PLAYER, 54, "g_dev_monitorrefresh", false, new lth(80), 60, Integer.MAX_VALUE, eab.eNT), new emd(SFPlayerAccessLevelType.PLAYER, 55, "g_dev_presentationtype", false, new lth(5), 0, 5, eab.eNT), new hyv(SFPlayerAccessLevelType.PLAYER, 56, "g_dev_windowed", false, new hnz(true), eab.eNT), new jez(SFPlayerAccessLevelType.ADMIN, 57, "g_hdrl_afterimagereductionfactor", false, new koz(0.1f), 0.0f, Float.MAX_VALUE, eab.eNT), new jez(SFPlayerAccessLevelType.ADMIN, 58, "g_hdrl_dirtremovefactor", false, new koz(0.2f), 0.0f, 0.99f, eab.eNT), new jez(SFPlayerAccessLevelType.ADMIN, 59, "g_hdrl_bloommultiplier", false, new koz(1.0f), 0.0f, Float.MAX_VALUE, eab.eNT), new jez(SFPlayerAccessLevelType.ADMIN, 60, "g_veg_boxsize", false, new koz(50.0f), 1.0f, 1000.0f, eab.eNT), new emd(SFPlayerAccessLevelType.ADMIN, 61, "g_veg_numvegfaces", false, new lth(70000), 0, Integer.MAX_VALUE, eab.eNT), new emd(SFPlayerAccessLevelType.ADMIN, 62, "g_veg_numdivisions", false, new lth(10), 1, 500, eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 63, "g_shadowmaprendering", true, new hnz(false), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 64, "g_animstop", true, new hnz(false), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 65, "g_shadowrendering", true, new hnz(true), eab.eNT), new jez(SFPlayerAccessLevelType.ADMIN, 66, "g_shadowmap_ambient", false, new koz(0.5f), 0.0f, 1.0f, eab.eNT), new jez(SFPlayerAccessLevelType.ADMIN, 67, "g_shadowmap_depthmodifier", false, new koz(1.0E-5f), 0.0f, 1.0f, eab.eNT), new emd(SFPlayerAccessLevelType.ADMIN, 68, "g_shadowmap_sizelevel", false, new lth(0), 0, 15, eab.eNT), new emd(SFPlayerAccessLevelType.ADMIN, 69, "g_shadowmap_sizedirect", false, new lth(4096), 16, Integer.MAX_VALUE, eab.eNT), new jez(SFPlayerAccessLevelType.ADMIN, 70, "g_shadowmap_splitvalue", false, new koz(0.9f), 0.0f, 1.0f, eab.eNT), new emd(SFPlayerAccessLevelType.ADMIN, 71, "g_shadowmap_numsplits", false, new lth(4), 1, 4, eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 72, "g_cam_perspective", true, new hnz(true), eab.eNT), new jez(SFPlayerAccessLevelType.ADMIN, 73, "g_cam_farplane", false, new koz(380.0f), 380.0f, 2000.0f, eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 74, "g_view_transferobjects", true, new hnz(true), eab.eNT), new jez(SFPlayerAccessLevelType.ADMIN, 75, "g_anim_externalboneinfluence", false, new koz(0.7f), 0.0f, 1.0f, eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 76, "g_ssao_enable", true, new hnz(false), eab.eNT), new jez(SFPlayerAccessLevelType.ADMIN, 77, "g_ssao_lerp", false, new koz(0.99f), 0.0f, 1.0f, eab.eNT), new jez(SFPlayerAccessLevelType.ADMIN, 78, "g_ssao_subtractor", false, new koz(0.0f), 0.0f, 1.0f, eab.eNT), new jez(SFPlayerAccessLevelType.ADMIN, 79, "g_ssao_sphere_xy", false, new koz(0.8f), 0.0f, 1000.0f, eab.eNT), new jez(SFPlayerAccessLevelType.ADMIN, 80, "g_ssao_sphere_z", false, new koz(3.0f), 0.0f, 1000.0f, eab.eNT), new jez(SFPlayerAccessLevelType.ADMIN, 81, "g_ssao_small_area_min", false, new koz(75.0f), 0.0f, 1000.0f, eab.eNT), new jez(SFPlayerAccessLevelType.ADMIN, 82, "g_ssao_big_area_min", false, new koz(90.0f), 0.0f, 1000.0f, eab.eNT), new jez(SFPlayerAccessLevelType.ADMIN, 83, "g_ssao_depth_range_factor", false, new koz(200.0f), 0.0f, 1000.0f, eab.eNT), new jez(SFPlayerAccessLevelType.ADMIN, 84, "g_ssao_default_value", false, new koz(0.55f), 0.0f, 1.0f, eab.eNT), new jez(SFPlayerAccessLevelType.ADMIN, 85, "g_ssao_main_factor", false, new koz(0.2f), 0.0f, 2.0f, eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 86, "g_ssao_random_sphere", true, new hnz(false), eab.eNT), new hyv(SFPlayerAccessLevelType.ADMIN, 87, "g_opt_depthsort", true, new hnz(true), eab.eNT)};
    public static final ahr hAc = new ahr(gpu.class, hwv.iDE, "ChatProxyRenderingEngine", eH, null);
    private boolean Initialized;

    private void a(ny ny2) {
        hbe hbe2 = eab.eWM.a(new lns("" + ny2.getResult()));
        this.l(hbe2);
    }

    public gpu() {
        super(hAc);
    }

    @Override
    protected final void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.a(SFPlayerAccessLevelType.ADMIN, 0, "g_text", eab.ePD, hzH);
        this.a(SFPlayerAccessLevelType.ADMIN, 1, "g_sprite", eab.ePF, hzK);
        this.a(SFPlayerAccessLevelType.PLAYER, 2, "g_screenshot", eab.ePH, hzL);
        this.a(SFPlayerAccessLevelType.ADMIN, 3, "g_appplydevice", eab.ePI, hzM);
        this.a(SFPlayerAccessLevelType.ADMIN, 4, "g_togglewf", eab.ePJ, hzN);
        this.a(SFPlayerAccessLevelType.PLAYER, 5, "g_veg_forceupdate", eab.ePL, hzP);
        this.a(SFPlayerAccessLevelType.ADMIN, 6, "g_veg_applychanges", eab.ePM, hzP);
        this.a(SFPlayerAccessLevelType.ADMIN, 7, "crash_me", eab.ePK, hzO);
        this.a(SFPlayerAccessLevelType.ADMIN, 8, "g_unload_effects", eab.ePK, hzO);
        this.a(SFPlayerAccessLevelType.ADMIN, 9, "cam_play", eab.eON, hzI);
        this.a(SFPlayerAccessLevelType.ADMIN, 10, "a_city_load", eab.eOP, hzJ);
        this.a(SFPlayerAccessLevelType.ADMIN, 11, "sfx_reload", eab.eNT, hzQ);
        this.a(SFPlayerAccessLevelType.ADMIN, 13, "g_toggle_hands", eab.ePK, hzO);
        this.a(SFPlayerAccessLevelType.ADMIN, 15, "g_ssao_regenerate_sphere", eab.eNT, hzP);
        this.a(SFPlayerAccessLevelType.ADMIN, 14, "g_ssao_save_sphere", eab.eNT, hzP);
        this.a(SFPlayerAccessLevelType.ADMIN, 16, "g_reload_shaders", eab.eNT, hzR);
        this.a(SFPlayerAccessLevelType.ADMIN, 17, "g_shader_set_macro", eab.eNT, hzS);
        this.a(SFPlayerAccessLevelType.ADMIN, 18, "g_shader_modify_macro", eab.eNT, hzT);
        this.a(SFPlayerAccessLevelType.ADMIN, 19, "g_shader_delete_macro", eab.eNT, hzU);
        this.a(SFPlayerAccessLevelType.ADMIN, 20, "g_shader_target_model", eab.eNT, hzV);
        this.a(SFPlayerAccessLevelType.ADMIN, 21, "g_sm_farplane_percentage", eab.eNT, hzW);
        this.a(SFPlayerAccessLevelType.ADMIN, 22, "g_sm_use_hardcoded_splits", eab.eNT, hzX);
        this.a(SFPlayerAccessLevelType.ADMIN, 23, "g_sm_splits", eab.eNT, hzY);
        this.a(SFPlayerAccessLevelType.ADMIN, 24, "g_sm_deltas", eab.eNT, hzZ);
        this.a(SFPlayerAccessLevelType.ADMIN, 25, "g_sm_fadepercentstart", eab.eNT, hAa);
        this.a(SFPlayerAccessLevelType.ADMIN, 26, "g_wireframe_on", eab.eNT, hzP);
        this.a(SFPlayerAccessLevelType.ADMIN, 27, "g_wireframe_off", eab.eNT, hzP);
        this.a(SFPlayerAccessLevelType.ADMIN, 28, "g_lod_override", eab.eNT, hAb);
    }

    @Override
    protected final void B() {
        assert (this.Initialized);
        this.byv();
        super.B();
        this.Initialized = false;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 256: {
                this.a((ny)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    protected void a(int n2, Object[] objectArray, String string) {
        assert (this.Initialized);
        switch (n2) {
            case 0: {
                assert (objectArray.length == 1) : objectArray.length;
                this.kG((String)objectArray[0]);
                return;
            }
            case 1: {
                assert (objectArray.length == 1) : objectArray.length;
                this.kH((String)objectArray[0]);
                return;
            }
            case 2: {
                assert (objectArray.length == 0) : objectArray.length;
                this.bhG();
                return;
            }
            case 3: {
                assert (objectArray.length == 0) : objectArray.length;
                this.bhH();
                return;
            }
            case 4: {
                assert (objectArray.length == 0) : objectArray.length;
                this.bhK();
                return;
            }
            case 12: {
                if (objectArray.length != 1) {
                    return;
                }
                this.gM(((koz)objectArray[0]).floatValue());
                return;
            }
            case 5: {
                this.bhI();
                return;
            }
            case 6: {
                this.bhJ();
                return;
            }
            case 7: {
                assert (false);
                throw new NullPointerException();
            }
            case 8: {
                ilf ilf2 = (ilf)this.MessageDelegator.a(3844, this.GUID, bvd.cZo);
                ilf2.a(SFLevelRemoveDynamicObjectsMessage$RemoveTypes.ALL_DYNMIC_OBJECTS);
                this.MessageDelegator.w(ilf2);
                return;
            }
            case 9: {
                if (objectArray.length != 1) {
                    return;
                }
                this.kE((String)objectArray[0]);
                return;
            }
            case 10: {
                if (objectArray.length != 1) {
                    return;
                }
                this.kF((String)objectArray[0]);
                return;
            }
            case 11: {
                String string2 = "xml-files/common/specialeffect/specialeffects.xml";
                String string3 = "xml-files/common/specialeffect/specialeffects_1air_arc_em_fm_gm.xml";
                String string4 = "xml-files/common/specialeffect/specialeffects_2lm_nm_sc_wat_wc.xml";
                try {
                    jal jal2 = new jal();
                    jal2.d(string2, hsj.bvN());
                    jal2.a(string3, hsj.bvN(), false, false);
                    jal2.a(string4, hsj.bvN(), false, false);
                }
                catch (iyg iyg2) {
                    iyg2.printStackTrace();
                    assert (false);
                    return;
                }
                return;
            }
            case 13: {
                yg.Yt = true;
                return;
            }
            case 15: {
                cvl cvl2 = this.bhN();
                cvl2.mx(4096);
                this.MessageDelegator.a(cvl2);
                return;
            }
            case 14: {
                cvl cvl3 = this.bhN();
                cvl3.mx(8192);
                this.MessageDelegator.a(cvl3);
                return;
            }
            case 16: {
                acp acp2 = this.bhO();
                acp2.db(4);
                this.MessageDelegator.a(acp2);
                return;
            }
            case 17: {
                lfi lfi2 = this.bhP();
                lfi2.kXg = 4;
                lfi2.kXi = (String)objectArray[0];
                lfi2.kXj = (String)objectArray[1];
                this.MessageDelegator.a(lfi2);
                return;
            }
            case 18: {
                lfi lfi3 = this.bhP();
                lfi3.kXg = 8;
                lfi3.kXi = (String)objectArray[0];
                lfi3.kXj = (String)objectArray[1];
                this.MessageDelegator.a(lfi3);
                return;
            }
            case 19: {
                lfi lfi4 = this.bhP();
                lfi4.kXg = 2;
                lfi4.kXi = (String)objectArray[0];
                this.MessageDelegator.a(lfi4);
                return;
            }
            case 20: {
                lfi lfi5 = this.bhP();
                lfi5.kXg = 1;
                lfi5.kXh = ((lth)objectArray[0]).intValue();
                this.MessageDelegator.a(lfi5);
                return;
            }
            case 21: {
                ghm ghm2 = this.bhM();
                ghm2.wf(2048);
                ghm2.gx(((koz)objectArray[0]).floatValue());
                this.MessageDelegator.a(ghm2);
                return;
            }
            case 22: {
                ghm ghm3 = this.bhM();
                ghm3.wf(4096);
                ghm3.ki(((hnz)objectArray[0]).booleanValue());
                this.MessageDelegator.a(ghm3);
                return;
            }
            case 23: {
                ghm ghm4 = this.bhM();
                ghm4.wf(8192);
                lkp lkp2 = new lkp();
                lkp2.x = ((koz)objectArray[0]).floatValue();
                lkp2.y = ((koz)objectArray[1]).floatValue();
                lkp2.z = ((koz)objectArray[2]).floatValue();
                lkp2.jxk = ((koz)objectArray[3]).floatValue();
                ghm4.f(lkp2);
                this.MessageDelegator.a(ghm4);
                return;
            }
            case 24: {
                ghm ghm5 = this.bhM();
                ghm5.wf(114688);
                ghm5.gy(((koz)objectArray[0]).floatValue());
                ghm5.gz(((koz)objectArray[1]).floatValue());
                ghm5.gA(((koz)objectArray[2]).floatValue());
                this.MessageDelegator.a(ghm5);
                return;
            }
            case 25: {
                ghm ghm6 = this.bhM();
                ghm6.wf(131072);
                ghm6.gB(((koz)objectArray[0]).floatValue());
                this.MessageDelegator.a(ghm6);
                return;
            }
            case 26: {
                fbx fbx2 = this.bhL();
                fbx2.ss(0x1000000);
                fbx2.fVE = true;
                this.f(fbx2);
                return;
            }
            case 27: {
                fbx fbx3 = this.bhL();
                fbx3.ss(0x1000000);
                fbx3.fVE = false;
                this.f(fbx3);
                return;
            }
            case 28: {
                assert (objectArray.length == 1);
                int n3 = ((lth)objectArray[0]).intValue();
                fbx fbx4 = this.bhL();
                fbx4.ss(0x2000000);
                fbx4.fVF = n3;
                this.f(fbx4);
                return;
            }
        }
        super.a(n2, objectArray, string);
    }

    @Override
    protected void b(int n2, Object object) {
        switch (n2) {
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
                hnz hnz2 = (hnz)this.C(8);
                fbx fbx2 = this.bhL();
                fbx2.ss(1);
                fbx2.if(hnz2.booleanValue());
                this.f(fbx2);
                return;
            }
            case 9: {
                hnz hnz3 = (hnz)this.C(9);
                fbx fbx3 = this.bhL();
                fbx3.ss(2);
                fbx3.ig(hnz3.booleanValue());
                this.f(fbx3);
                return;
            }
            case 10: {
                hnz hnz4 = (hnz)this.C(10);
                fbx fbx4 = this.bhL();
                fbx4.ss(4);
                fbx4.ik(hnz4.booleanValue());
                this.f(fbx4);
                return;
            }
            case 11: {
                hnz hnz5 = (hnz)this.C(11);
                fbx fbx5 = this.bhL();
                fbx5.ss(8);
                fbx5.ih(hnz5.booleanValue());
                this.f(fbx5);
                return;
            }
            case 12: {
                hnz hnz6 = (hnz)this.C(12);
                fbx fbx6 = this.bhL();
                fbx6.ss(16);
                fbx6.in(hnz6.booleanValue());
                this.f(fbx6);
                return;
            }
            case 13: {
                hnz hnz7 = (hnz)this.C(13);
                fbx fbx7 = this.bhL();
                fbx7.ss(32);
                fbx7.io(hnz7.booleanValue());
                this.f(fbx7);
                return;
            }
            case 14: {
                hnz hnz8 = (hnz)this.C(14);
                fbx fbx8 = this.bhL();
                fbx8.ss(64);
                fbx8.ii(hnz8.booleanValue());
                this.f(fbx8);
                return;
            }
            case 15: {
                hnz hnz9 = (hnz)this.C(15);
                fbx fbx9 = this.bhL();
                fbx9.ss(256);
                fbx9.ip(hnz9.booleanValue());
                this.f(fbx9);
                return;
            }
            case 16: {
                hnz hnz10 = (hnz)this.C(16);
                fbx fbx10 = this.bhL();
                fbx10.ss(128);
                fbx10.iq(hnz10.booleanValue());
                this.f(fbx10);
                return;
            }
            case 17: {
                hnz hnz11 = (hnz)this.C(17);
                fbx fbx11 = this.bhL();
                fbx11.ss(512);
                fbx11.ir(hnz11.booleanValue());
                this.f(fbx11);
                return;
            }
            case 18: {
                hnz hnz12 = (hnz)this.C(18);
                fbx fbx12 = this.bhL();
                fbx12.ss(1024);
                fbx12.ie(hnz12.booleanValue());
                this.f(fbx12);
                return;
            }
            case 19: {
                hnz hnz13 = (hnz)this.C(19);
                fbx fbx13 = this.bhL();
                fbx13.ss(2048);
                fbx13.im(hnz13.booleanValue());
                this.f(fbx13);
                return;
            }
            case 20: {
                hnz hnz14 = (hnz)this.C(20);
                fbx fbx14 = this.bhL();
                fbx14.ss(4096);
                fbx14.ij(hnz14.booleanValue());
                this.f(fbx14);
                return;
            }
            case 21: {
                hnz hnz15 = (hnz)this.C(21);
                fbx fbx15 = this.bhL();
                fbx15.ss(8192);
                fbx15.il(hnz15.booleanValue());
                this.f(fbx15);
                return;
            }
            case 63: {
                hnz hnz16 = (hnz)this.C(63);
                ghm ghm2 = this.bhM();
                ghm2.wf(1);
                ghm2.it(hnz16.booleanValue());
                this.f(ghm2);
                return;
            }
            case 66: {
                koz koz2 = (koz)this.C(66);
                ghm ghm3 = this.bhM();
                ghm3.wf(2);
                ghm3.gv(koz2.floatValue());
                this.f(ghm3);
                return;
            }
            case 67: {
                koz koz3 = (koz)this.C(67);
                ghm ghm4 = this.bhM();
                ghm4.wf(4);
                ghm4.setDepthModifier(koz3.floatValue());
                this.f(ghm4);
                return;
            }
            case 70: {
                koz koz4 = (koz)this.C(70);
                ghm ghm5 = this.bhM();
                ghm5.wf(16);
                ghm5.gw(koz4.floatValue());
                this.f(ghm5);
                return;
            }
            case 68: {
                lth lth2 = (lth)this.C(68);
                ghm ghm6 = this.bhM();
                ghm6.wf(8);
                ghm6.wh(lth2.intValue());
                this.f(ghm6);
                return;
            }
            case 69: {
                lth lth3 = (lth)this.C(69);
                ghm ghm7 = this.bhM();
                ghm7.wf(64);
                ghm7.wg(lth3.intValue());
                this.f(ghm7);
                return;
            }
            case 71: {
                lth lth4 = (lth)this.C(71);
                ghm ghm8 = this.bhM();
                ghm8.wf(32);
                ghm8.we(lth4.intValue());
                this.f(ghm8);
                return;
            }
            case 64: {
                hnz hnz17 = (hnz)this.C(64);
                hip.idg = hnz17.booleanValue();
                return;
            }
            case 65: {
                hnz hnz18 = (hnz)this.C(65);
                fbx fbx16 = this.bhL();
                fbx16.ss(32);
                fbx16.it(hnz18.booleanValue());
                this.f(fbx16);
                return;
            }
            case 22: {
                hnz hnz19 = (hnz)this.C(22);
                kim kim2 = this.bhQ();
                kim2.Hm(1);
                kim2.nJ(hnz19.booleanValue());
                kim2.jj(((koz)this.C(23)).floatValue());
                kim2.jf(((koz)this.C(24)).floatValue());
                kim2.jd(((koz)this.C(25)).floatValue());
                this.f(kim2);
                return;
            }
            case 26: {
                hnz hnz20 = (hnz)this.C(26);
                kim kim3 = this.bhQ();
                kim3.Hm(4);
                kim3.nN(hnz20.booleanValue());
                kim3.jh(((koz)this.C(27)).floatValue());
                kim3.jm(((koz)this.C(28)).floatValue());
                kim3.ji(((koz)this.C(29)).floatValue());
                this.f(kim3);
                return;
            }
            case 30: {
                hnz hnz21 = (hnz)this.C(30);
                kim kim4 = this.bhQ();
                kim4.Hm(2);
                kim4.nL(hnz21.booleanValue());
                kim4.jg(((koz)this.C(31)).floatValue());
                kim4.jc(((koz)this.C(32)).floatValue());
                this.f(kim4);
                return;
            }
            case 33: {
                hnz hnz22 = (hnz)this.C(33);
                kim kim5 = this.bhQ();
                kim5.Hm(32);
                kim5.nI(hnz22.booleanValue());
                kim5.je(((koz)this.C(27)).floatValue());
                kim5.jb(((koz)this.C(28)).floatValue());
                this.f(kim5);
                return;
            }
            case 36: {
                hnz hnz23 = (hnz)this.C(36);
                kim kim6 = this.bhQ();
                kim6.Hm(16);
                kim6.nK(hnz23.booleanValue());
                kim6.jk(((koz)this.C(37)).floatValue());
                kim6.jl(((koz)this.C(38)).floatValue());
                this.f(kim6);
                return;
            }
            case 87: {
                hnz hnz24 = (hnz)this.C(87);
                kim kim7 = this.bhQ();
                kim7.Hm(2048);
                kim7.nP(hnz24.booleanValue());
                this.f(kim7);
                return;
            }
            case 39: {
                kim kim8 = this.bhQ();
                kim8.Hm(64);
                kim8.jn(((koz)this.C(39)).floatValue());
                this.f(kim8);
                return;
            }
            case 44: {
                hnz hnz25 = (hnz)this.C(44);
                kim kim9 = this.bhQ();
                kim9.Hm(8);
                kim9.nM(hnz25.booleanValue());
                this.f(kim9);
                return;
            }
            case 40: {
                hnz hnz26 = (hnz)this.C(40);
                kim kim10 = this.bhQ();
                kim10.Hm(256);
                kim10.nO(hnz26.booleanValue());
                kim10.jo(((koz)this.C(42)).floatValue());
                kim10.jp(((koz)this.C(43)).floatValue());
                this.f(kim10);
                return;
            }
            case 41: {
                kim kim11 = this.bhQ();
                kim11.Hm(128);
                kim11.jq(((koz)this.C(41)).floatValue());
                this.f(kim11);
                return;
            }
            case 57: {
                jvy jvy2 = this.bhS();
                jvy2.FV(1);
                jvy2.iO(((koz)this.C(57)).floatValue());
                this.f(jvy2);
                return;
            }
            case 58: {
                jvy jvy3 = this.bhS();
                jvy3.FV(2);
                jvy3.iP(((koz)this.C(58)).floatValue());
                this.f(jvy3);
                return;
            }
            case 59: {
                jvy jvy4 = this.bhS();
                jvy4.FV(4);
                jvy4.iQ(((koz)this.C(59)).floatValue());
                this.f(jvy4);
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
                boolean bl2 = ((hnz)this.C(72)).booleanValue();
                cxg cxg2 = this.abe();
                if (bl2) {
                    cxg2.mL(1024);
                } else {
                    cxg2.mL(2048);
                }
                this.MessageDelegator.a(cxg2);
                return;
            }
            case 73: {
                float f2 = ((koz)this.C(73)).floatValue();
                cxg cxg3 = this.abe();
                cxg3.mL(2);
                cxg3.cs(f2);
                this.MessageDelegator.a(cxg3);
                return;
            }
            case 74: {
                hnz hnz27 = (hnz)this.C(74);
                fbx fbx17 = this.bhL();
                fbx17.ss(65536);
                fbx17.iu(hnz27.booleanValue());
                this.f(fbx17);
                return;
            }
            case 75: {
                float f3 = ((koz)this.C(75)).floatValue();
                lga lga2 = (lga)this.MessageDelegator.ef(3085);
                lga2.KD(1);
                lga2.jV(f3);
                lga2.c(this.getGUID());
                lga2.i(this.getGUID());
                this.MessageDelegator.a(lga2);
                return;
            }
            case 76: {
                boolean bl3 = ((hnz)this.C(76)).booleanValue();
                cvl cvl2 = this.bhN();
                cvl2.mx(1);
                cvl2.eU(bl3);
                this.f(cvl2);
                return;
            }
            case 77: {
                float f4 = ((koz)this.C(77)).floatValue();
                cvl cvl3 = this.bhN();
                cvl3.mx(2);
                cvl3.dU(f4);
                this.f(cvl3);
                return;
            }
            case 78: {
                float f5 = ((koz)this.C(78)).floatValue();
                cvl cvl4 = this.bhN();
                cvl4.mx(4);
                cvl4.dV(f5);
                this.f(cvl4);
                return;
            }
            case 79: {
                float f6 = ((koz)this.C(79)).floatValue();
                cvl cvl5 = this.bhN();
                cvl5.mx(8);
                cvl5.dW(f6);
                this.f(cvl5);
                return;
            }
            case 80: {
                float f7 = ((koz)this.C(80)).floatValue();
                cvl cvl6 = this.bhN();
                cvl6.mx(16);
                cvl6.dX(f7);
                this.f(cvl6);
                return;
            }
            case 81: {
                float f8 = ((koz)this.C(81)).floatValue();
                cvl cvl7 = this.bhN();
                cvl7.mx(32);
                cvl7.dY(f8);
                this.f(cvl7);
                return;
            }
            case 82: {
                float f9 = ((koz)this.C(82)).floatValue();
                cvl cvl8 = this.bhN();
                cvl8.mx(64);
                cvl8.dZ(f9);
                this.f(cvl8);
                return;
            }
            case 83: {
                float f10 = ((koz)this.C(83)).floatValue();
                cvl cvl9 = this.bhN();
                cvl9.mx(128);
                cvl9.ea(f10);
                this.f(cvl9);
                return;
            }
            case 84: {
                float f11 = ((koz)this.C(84)).floatValue();
                cvl cvl10 = this.bhN();
                cvl10.mx(256);
                cvl10.eb(f11);
                this.f(cvl10);
                return;
            }
            case 85: {
                float f12 = ((koz)this.C(85)).floatValue();
                cvl cvl11 = this.bhN();
                cvl11.mx(512);
                cvl11.ec(f12);
                this.f(cvl11);
                return;
            }
            case 86: {
                boolean bl4 = ((hnz)this.C(76)).booleanValue();
                cvl cvl12 = this.bhN();
                if (bl4) {
                    cvl12.mx(1024);
                } else {
                    cvl12.mx(2048);
                }
                this.f(cvl12);
                return;
            }
        }
        super.b(n2, object);
    }

    private void kE(String string) {
        ctp ctp2 = new ctp();
        lk lk2 = ctp2.fL(string);
        if (lk2 == null) {
            return;
        }
        SFGUID sFGUID = this.MessageDelegator.DT();
        els els2 = new els();
        els2.setGUID(sFGUID);
        els2.a(lk2);
        this.MessageDelegator.a(els2);
    }

    private void kF(String string) {
        aie aie2 = new aie();
        alr alr2 = aie2.cd(string);
        if (alr2 == null) {
            return;
        }
        fhs fhs2 = (fhs)this.MessageDelegator.a(18689, this.GUID, bvd.cXs);
        fhs2.c(alr2);
        this.MessageDelegator.w(fhs2);
    }

    private void kG(String string) {
        eep eep2 = (eep)this.uk(257);
        eep2.c(this.MessageDelegator.bk(this.GUID));
        eep2.gG(1);
        eep2.setColor(SFColorRGBA.BRIGHT_WHITE);
        eep2.setDisplayMethod(288);
        eep2.cw(null);
        eep2.setPosition(new SFVector2(100.0f, 100.0f));
        eep2.setRectStop(new SFVector2(300.0f, 120.0f));
        eep2.setText(string);
        eep2.gH(0);
        eep2.gI(0);
        eep2.setVisible(true);
        eep2.setZPos(0.0f);
        this.a(eep2);
    }

    private void kH(String string) {
        gsw gsw2 = (gsw)this.uk(259);
        gsw2.c(this.MessageDelegator.bk(this.GUID));
        gsw2.ey(true);
        gsw2.xu(1);
        gsw2.kL(true);
        gsw2.n(new SFRectangle(200, 200, 100, 100));
        gsw2.setColor(SFColorRGBA.BRIGHT_WHITE);
        gsw2.setPosition(new SFVector2(100.0f, 100.0f));
        gsw2.setRotation(0.0f);
        gsw2.setRotationCenter(new SFVector3(10.0f, 10.0f, 0.0f));
        gsw2.setScaling(new SFVector2(1.0f, 1.0f));
        gsw2.setTextureName(string);
        gsw2.setUseRotation(false);
        gsw2.setUseScaling(false);
        gsw2.setVisible(true);
        gsw2.setZPos(0.0f);
        this.a(gsw2);
    }

    private void bhG() {
    }

    private void bhH() {
        dur dur2 = this.bhR();
        dur2.oX(2);
        dur2.oY(((lth)this.C(48)).intValue());
        dur2.oZ(((lth)this.C(49)).intValue());
        dur2.oS(((lth)this.C(50)).intValue());
        dur2.oT(((lth)this.C(51)).intValue());
        dur2.pa(((lth)this.C(52)).intValue());
        dur2.oV(((lth)this.C(53)).intValue());
        dur2.oU(((lth)this.C(54)).intValue());
        dur2.oW(((lth)this.C(55)).intValue());
        dur2.gp(((hnz)this.C(56)).booleanValue());
        this.f(dur2);
    }

    private void bhI() {
        hvj hvj2 = new hvj();
        hvj2.y(SFGUID.DUMMY_GUID);
        hvj2.i(SFGUID.DUMMY_GUID);
        hvj2.Bb(8);
        this.f(hvj2);
    }

    private void bhJ() {
        hvj hvj2 = new hvj();
        hvj2.y(SFGUID.DUMMY_GUID);
        hvj2.i(SFGUID.DUMMY_GUID);
        hvj2.Bb(7);
        hvj2.hD(((koz)this.C(60)).floatValue());
        hvj2.AZ(((lth)this.C(62)).intValue());
        hvj2.Ba(((lth)this.C(61)).intValue());
        this.f(hvj2);
    }

    private void bhK() {
        int n2 = ((lth)this.C(48)).intValue();
        int n3 = ((lth)this.C(49)).intValue();
        dur dur2 = this.bhR();
        dur2.oX(1);
        dur2.oY(n2);
        dur2.oZ(n3);
        this.f(dur2);
    }

    private fbx bhL() {
        fbx fbx2 = new fbx();
        fbx2.y(SFGUID.DUMMY_GUID);
        fbx2.i(this.getGUID());
        return fbx2;
    }

    private ghm bhM() {
        ghm ghm2 = new ghm();
        ghm2.y(SFGUID.DUMMY_GUID);
        ghm2.i(this.getGUID());
        return ghm2;
    }

    private cvl bhN() {
        cvl cvl2 = new cvl();
        cvl2.y(SFGUID.DUMMY_GUID);
        cvl2.i(this.getGUID());
        return cvl2;
    }

    private acp bhO() {
        acp acp2 = (acp)this.MessageDelegator.eh(12);
        acp2.i(this.getGUID());
        acp2.TextureName = "";
        acp2.afr = "";
        acp2.Hj = "";
        acp2.afs = "";
        acp2.aft = "";
        acp2.afu = "";
        acp2.afv = "";
        acp2.afw = "";
        return acp2;
    }

    private lfi bhP() {
        lfi lfi2 = (lfi)this.MessageDelegator.eh(24);
        lfi2.i(this.getGUID());
        return lfi2;
    }

    private void gM(float f2) {
        assert (this.MessageDelegator != null);
        cqk cqk2 = (cqk)this.MessageDelegator.a(1795, this.GUID, bvd.cYS);
        cqk2.ju = f2;
        cqk2.mf(64);
        this.MessageDelegator.w(cqk2);
    }

    private kim bhQ() {
        kim kim2 = new kim();
        kim2.y(SFGUID.DUMMY_GUID);
        kim2.i(SFGUID.DUMMY_GUID);
        return kim2;
    }

    private dur bhR() {
        dur dur2 = new dur();
        dur2.y(SFGUID.DUMMY_GUID);
        dur2.i(SFGUID.DUMMY_GUID);
        return dur2;
    }

    private jvy bhS() {
        jvy jvy2 = new jvy();
        jvy2.y(SFGUID.DUMMY_GUID);
        jvy2.i(SFGUID.DUMMY_GUID);
        return jvy2;
    }

    private cxg abe() {
        cxg cxg2 = (cxg)this.MessageDelegator.ef(2054);
        cxg2.i(this.GUID);
        cxg2.ey(false);
        cxg2.mP(false);
        cxg2.ba(bvd.cyr);
        return cxg2;
    }
}

