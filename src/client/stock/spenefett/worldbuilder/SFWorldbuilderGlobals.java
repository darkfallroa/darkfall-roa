// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder;

import java.awt.Dimension;
import java.awt.Point;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Vector;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFObjectConvertType;
import spenefett.worldbuilder.SFObjectConvertType$ConvertTypes;
import spenefett.worldbuilder.SFObjectConvertType$PhysicsTypes;
import spenefett.worldbuilder.SFWorldbuilderGlobals$WorldbuilderModes;

public class SFWorldbuilderGlobals {
    public static aad bvvr;
    public static final String bvvs = "gizmos\\gizmo_arrows01.xml";
    public static final String bvvt = "gizmos\\gizmo_rotate01.xml";
    public static final String bvvu = "gizmos\\gizmo_light01.xml";
    public static final String bvvv = "gizmos\\gizmo_collection_01.xml";
    public static final String bvvw = "gizmos\\gizmo_spawnpoint_01.xml";
    public static final String bvvx = "gizmos\\gizmo_elevator_01.xml";
    public static final String bvvy = "gizmos\\gizmo_ambienteffect_01.xml";
    public static final String bvvz = "gizmos\\gizmo_clan_city_marker_01.xml";
    public static final String bvwa = "gizmos\\gizmo_spawnpoint_01.xml";
    public static final String bvwb = "gizmos\\gizmo_road_marker_01.xml";
    public static final String bvwc = "gizmos\\gizmo_sound_emitter_01.xml";
    public static boolean bvwd;
    public static boolean cyoi;
    public static final String bvwe = "final";
    public static final String bvwf = "terrain_";
    public static final int bvwg = 1;
    public static final int bvwh = 2;
    public static final int bvwi = 3;
    public static final int bvwj = 4;
    public static final int bvwk = 5;
    public static SFWorldbuilderGlobals$WorldbuilderModes bvwl;
    public static SFGUID zvd;
    public static SFVector3 cyoj;
    public static SFGUID cyok;
    public static SFGUID bvwm;
    public static SFGUID bvwn;
    public static SFGUID bvwo;
    public static String bvwp;
    public static SFGUID bvwq;
    public static boolean bvwr;
    public static boolean bvws;
    public static boolean bvwt;
    public static boolean bvwu;
    public static boolean bvwv;
    public static boolean bvww;
    public static boolean bvwx;
    public static long bvwy;
    public static float bvwz;
    public static boolean bvxa;
    public static boolean bvxb;
    public static boolean bvxc;
    public static boolean bvxd;
    public static boolean bvxe;
    public static SFVector3 bvxf;
    public static SFVector3 bvxg;
    public static boolean bvxh;
    public static boolean bvxi;
    public static boolean bvxj;
    public static String bvxk;
    public static String bvxl;
    public static final String bvxm = ".\\worldbuilder\\LatestBuild";
    public static final String bvxn = ".\\worldbuilder\\LatestBuild";
    public static boolean bvxo;
    public static final nmk bvxp;
    public static final String bvxq = "Go worldbuilders go!";
    public static boolean bbs;
    public static final Map bvxr;
    public static boolean bvxs;
    public static afk bvxt;
    public static SFGUID bvxu;
    public static SFVector3 bvxv;
    public static Vector bvxw;
    private static String bvxx;
    public static final boolean bvxy = false;
    public static boolean bvxz;
    public static boolean bvya;
    public static Point PositionRenderWindow;
    public static Point bvyb;
    public static Dimension MainWindowSize;
    public static String bvyc;
    public static lqo bvyd;
    public static lqo bvye;
    public static final SFObjectConvertType[] bvyf;
    public static boolean bvyg;
    public static boolean bvyh;
    public static boolean bvyi;
    public static boolean bvyj;
    public static boolean bvyk;
    public static boolean bvyl;
    public static boolean bvym;
    public static boolean bvyn;
    public static boolean bvyo;
    public static boolean bvyp;
    public static List bvyq;
    public static Set bvyr;
    public static boolean bvys;
    public static boolean bvyt;
    public static boolean bvyu;
    public static double bvyv;
    public static Map bvyw;
    public static Map bvyx;
    public static Map bvyy;

    private SFWorldbuilderGlobals() {
    }

    public static synchronized void buu(String string) {
        bvxx = string;
    }

    public static synchronized String syf() {
        return bvxx;
    }

    public static SFGUID syg() {
        return zvd;
    }

    public static void syh() {
        bvyw.clear();
        for (Map.Entry entry : bvyx.entrySet()) {
            List list = (List)bvyw.get(entry.getValue());
            if (list == null) {
                list = ner.rzj();
                bvyw.put((SFGUID)entry.getValue(), list);
            }
            list.add((SFGUID)entry.getKey());
        }
    }

    static {
        bvwd = true;
        cyoi = false;
        bvwl = SFWorldbuilderGlobals$WorldbuilderModes.CAMERA_CONTROL;
        zvd = null;
        cyoj = null;
        cyok = null;
        bvwm = null;
        bvwn = null;
        bvwo = null;
        bvwp = null;
        bvwr = true;
        bvws = true;
        bvwt = false;
        bvwu = false;
        bvwv = false;
        bvww = true;
        bvwx = true;
        bvwy = 10L;
        bvwz = 1440.0f;
        bvxa = true;
        bvxb = true;
        bvxc = true;
        bvxd = false;
        bvxe = false;
        bvxf = new SFVector3();
        bvxg = new SFVector3();
        bvxh = true;
        bvxi = true;
        bvxj = false;
        bvxk = "\\\\apollon\\work\\dfart\\dfdata";
        bvxl = "\\\\styx\\www\\tools\\htdocs\\xml\\skilltree_beta\\skills\\trees\\resourcetree.xml";
        bvxo = false;
        bvxp = new nmk(0, 9, 112);
        bbs = true;
        bvxr = ner.rzk();
        bvxs = true;
        bvxw = new Vector();
        bvxx = "no string";
        bvxz = false;
        bvya = true;
        bvyc = null;
        bvyd = null;
        bvye = null;
        bvyf = new SFObjectConvertType[]{new SFObjectConvertType(SFObjectConvertType$ConvertTypes.DEFAULT, SFObjectConvertType$PhysicsTypes.PHY_STATIC, "shaderdefault.xml", "Default"), new SFObjectConvertType(SFObjectConvertType$ConvertTypes.DUMMY, SFObjectConvertType$PhysicsTypes.PHY_STATIC, "shaderdefault.xml", "Dummy"), new SFObjectConvertType(SFObjectConvertType$ConvertTypes.TERRAIN, SFObjectConvertType$PhysicsTypes.PHY_STATIC, "shaderterraindetailnormal.xml", "Terrain tile"), new SFObjectConvertType(SFObjectConvertType$ConvertTypes.TREE, SFObjectConvertType$PhysicsTypes.PHY_STATIC, "shadertreepinevp.xml", "Trees (swaying)"), new SFObjectConvertType(SFObjectConvertType$ConvertTypes.TOMBSTONE, SFObjectConvertType$PhysicsTypes.PHY_TOMBSTONE, "shaderdefault.xml", "Tombstone Object"), new SFObjectConvertType(SFObjectConvertType$ConvertTypes.LIQUID, SFObjectConvertType$PhysicsTypes.PHY_LIQUID, "shaderwatermoat.xml", "Water Object"), new SFObjectConvertType(SFObjectConvertType$ConvertTypes.WATERFALL, SFObjectConvertType$PhysicsTypes.PHY_WATERFALL, "shaderwatermoat.xml", "Waterfall Object"), new SFObjectConvertType(SFObjectConvertType$ConvertTypes.LADDER, SFObjectConvertType$PhysicsTypes.PHY_LADDER, "shaderdefault.xml", "Ladder"), new SFObjectConvertType(SFObjectConvertType$ConvertTypes.TANK, SFObjectConvertType$PhysicsTypes.PHY_TANK, "shaderdefault.xml", "Tank"), new SFObjectConvertType(SFObjectConvertType$ConvertTypes.SMALLBOAT, SFObjectConvertType$PhysicsTypes.PHY_SMALLBOAT, "shaderdefault.xml", "Small Boat (non-controllable)"), new SFObjectConvertType(SFObjectConvertType$ConvertTypes.LARGEBOAT, SFObjectConvertType$PhysicsTypes.PHY_LARGEBOAT, "shaderdefault.xml", "Large Boat (controllable)"), new SFObjectConvertType(SFObjectConvertType$ConvertTypes.ELEVATOR, SFObjectConvertType$PhysicsTypes.PHY_ELEVATOR, "shaderdefault.xml", "Elevator"), new SFObjectConvertType(SFObjectConvertType$ConvertTypes.CHARACTER, SFObjectConvertType$PhysicsTypes.PHY_CHARACTER, "shaderdefault.xml", "Character, NPC, or Monster"), new SFObjectConvertType(SFObjectConvertType$ConvertTypes.MOUNT, SFObjectConvertType$PhysicsTypes.PHY_MOUNT, "shaderdefault.xml", "Mount"), new SFObjectConvertType(SFObjectConvertType$ConvertTypes.SPAWNABLE, SFObjectConvertType$PhysicsTypes.PHY_SPAWNABLE, "shaderdefault.xml", "Buildable/Spawnable objects")};
        bvyg = false;
        bvyh = false;
        bvyi = false;
        bvyj = false;
        bvyk = false;
        bvyl = false;
        bvym = false;
        bvyn = false;
        bvyo = false;
        bvyp = false;
        bvys = false;
        bvyt = false;
        bvyu = true;
        bvyv = -1.0;
        bvyw = ner.rzk();
        bvyx = ner.rzk();
        bvyy = ner.rzk();
    }
}

