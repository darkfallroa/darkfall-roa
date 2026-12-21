// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.Point;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Vector;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFObjectConvertType$ConvertTypes;
import spenefett.worldbuilder.SFObjectConvertType$PhysicsTypes;
import spenefett.worldbuilder.SFWorldbuilderGlobals$WorldbuilderModes;

public class act {
    public static uo afX;
    public static final String afY = "gizmos\\gizmo_arrows01.xml";
    public static final String afZ = "gizmos\\gizmo_rotate01.xml";
    public static final String aga = "gizmos\\gizmo_light01.xml";
    public static final String agb = "gizmos\\gizmo_collection_01.xml";
    public static final String agc = "gizmos\\gizmo_spawnpoint_01.xml";
    public static final String agd = "gizmos\\gizmo_elevator_01.xml";
    public static final String age = "gizmos\\gizmo_ambienteffect_01.xml";
    public static final String agf = "gizmos\\gizmo_clan_city_marker_01.xml";
    public static final String agg = "gizmos\\gizmo_road_marker_01.xml";
    public static final String agh = "gizmos\\gizmo_sound_emitter_01.xml";
    public static boolean agi;
    public static final String agj = "final";
    public static final String agk = "terrain_";
    public static final int agl = 1;
    public static final int agm = 2;
    public static final int agn = 3;
    public static final int ago = 4;
    public static final int agp = 5;
    public static SFWorldbuilderGlobals$WorldbuilderModes agq;
    public static SFGUID agr;
    public static SFGUID ags;
    public static SFGUID agt;
    public static SFGUID agu;
    public static String agv;
    public static SFGUID agw;
    public static boolean agx;
    public static boolean agy;
    public static boolean agz;
    public static boolean agA;
    public static boolean agB;
    public static boolean agC;
    public static boolean agD;
    public static long agE;
    public static float agF;
    public static boolean agG;
    public static boolean agH;
    public static boolean agI;
    public static boolean agJ;
    public static boolean agK;
    public static SFVector3 agL;
    public static SFVector3 agM;
    public static boolean agN;
    public static boolean agO;
    public static boolean agP;
    public static String agQ;
    public static String agR;
    public static final String agS = ".\\worldbuilder\\LatestBuild";
    public static final String agT = ".\\worldbuilder\\LatestBuild";
    public static boolean agU;
    public static final hhc agV;
    public static final String agW = "Go worldbuilders go!";
    public static boolean agX;
    public static final Map agY;
    public static boolean agZ;
    public static dqc aha;
    public static SFGUID ahb;
    public static SFVector3 ahc;
    public static Vector ahd;
    private static String ahe;
    public static final boolean ahf = false;
    public static boolean ahg;
    public static boolean ahh;
    public static Point PositionRenderWindow;
    public static Point ahi;
    public static Dimension MainWindowSize;
    public static String ahj;
    public static jtz ahk;
    public static jtz ahl;
    public static final boa[] ahm;
    public static boolean ahn;
    public static boolean aho;
    public static boolean ahp;
    public static boolean ahq;
    public static boolean ahr;
    public static boolean ahs;
    public static boolean aht;
    public static boolean ahu;
    public static boolean ahv;
    public static boolean ahw;
    public static List ahx;
    public static Set ahy;
    public static boolean ahz;
    public static boolean ahA;
    public static boolean ahB;
    public static double ahC;
    public static Map ahD;
    public static Map ahE;
    public static Map ahF;

    private act() {
    }

    public static synchronized void bz(String string) {
        ahe = string;
    }

    public static synchronized String sR() {
        return ahe;
    }

    public static SFGUID sS() {
        return agr;
    }

    public static void sT() {
        ahD.clear();
        for (Map.Entry entry : ahE.entrySet()) {
            List list = (List)ahD.get(entry.getValue());
            if (list == null) {
                list = kvs.cgy();
                ahD.put(entry.getValue(), list);
            }
            list.add(entry.getKey());
        }
    }

    static {
        agi = true;
        agq = SFWorldbuilderGlobals$WorldbuilderModes.CAMERA_CONTROL;
        agr = null;
        ags = null;
        agt = null;
        agu = null;
        agv = null;
        agx = true;
        agy = true;
        agz = false;
        agA = false;
        agB = false;
        agC = true;
        agD = true;
        agE = 10L;
        agF = 1440.0f;
        agG = true;
        agH = true;
        agI = true;
        agJ = false;
        agK = false;
        agL = new SFVector3();
        agM = new SFVector3();
        agN = true;
        agO = true;
        agP = false;
        agQ = "\\\\apollon\\work\\dfart\\dfdata";
        agR = "\\\\styx\\www\\tools\\htdocs\\xml\\skilltree_beta\\skills\\trees\\resourcetree.xml";
        agU = false;
        agV = new hhc(0, 9, 112);
        agX = true;
        agY = kvs.cgz();
        agZ = true;
        ahd = new Vector();
        ahe = "no string";
        ahg = false;
        ahh = true;
        ahj = null;
        ahk = null;
        ahl = null;
        ahm = new boa[]{new boa(SFObjectConvertType$ConvertTypes.DEFAULT, SFObjectConvertType$PhysicsTypes.PHY_STATIC, "shaderdefault.xml", "Default"), new boa(SFObjectConvertType$ConvertTypes.DUMMY, SFObjectConvertType$PhysicsTypes.PHY_STATIC, "shaderdefault.xml", "Dummy"), new boa(SFObjectConvertType$ConvertTypes.TERRAIN, SFObjectConvertType$PhysicsTypes.PHY_STATIC, "shaderterraindetailnormal.xml", "Terrain tile"), new boa(SFObjectConvertType$ConvertTypes.TREE, SFObjectConvertType$PhysicsTypes.PHY_STATIC, "shadertreepinevp.xml", "Trees (swaying)"), new boa(SFObjectConvertType$ConvertTypes.TOMBSTONE, SFObjectConvertType$PhysicsTypes.PHY_TOMBSTONE, "shaderdefault.xml", "Tombstone Object"), new boa(SFObjectConvertType$ConvertTypes.LIQUID, SFObjectConvertType$PhysicsTypes.PHY_LIQUID, "shaderwatermoat.xml", "Water Object"), new boa(SFObjectConvertType$ConvertTypes.WATERFALL, SFObjectConvertType$PhysicsTypes.PHY_WATERFALL, "shaderwatermoat.xml", "Waterfall Object"), new boa(SFObjectConvertType$ConvertTypes.LADDER, SFObjectConvertType$PhysicsTypes.PHY_LADDER, "shaderdefault.xml", "Ladder"), new boa(SFObjectConvertType$ConvertTypes.TANK, SFObjectConvertType$PhysicsTypes.PHY_TANK, "shaderdefault.xml", "Tank"), new boa(SFObjectConvertType$ConvertTypes.SMALLBOAT, SFObjectConvertType$PhysicsTypes.PHY_SMALLBOAT, "shaderdefault.xml", "Small Boat (non-controllable)"), new boa(SFObjectConvertType$ConvertTypes.LARGEBOAT, SFObjectConvertType$PhysicsTypes.PHY_LARGEBOAT, "shaderdefault.xml", "Large Boat (controllable)"), new boa(SFObjectConvertType$ConvertTypes.ELEVATOR, SFObjectConvertType$PhysicsTypes.PHY_ELEVATOR, "shaderdefault.xml", "Elevator"), new boa(SFObjectConvertType$ConvertTypes.CHARACTER, SFObjectConvertType$PhysicsTypes.PHY_CHARACTER, "shaderdefault.xml", "Character, NPC, or Monster"), new boa(SFObjectConvertType$ConvertTypes.MOUNT, SFObjectConvertType$PhysicsTypes.PHY_MOUNT, "shaderdefault.xml", "Mount"), new boa(SFObjectConvertType$ConvertTypes.SPAWNABLE, SFObjectConvertType$PhysicsTypes.PHY_SPAWNABLE, "shaderdefault.xml", "Buildable/Spawnable objects")};
        ahn = false;
        aho = false;
        ahp = false;
        ahq = false;
        ahr = false;
        ahs = false;
        aht = false;
        ahu = false;
        ahv = false;
        ahw = false;
        ahz = false;
        ahA = false;
        ahB = true;
        ahC = -1.0;
        ahD = kvs.cgz();
        ahE = kvs.cgz();
        ahF = kvs.cgz();
    }
}

