// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;

public class lut {
    public static final double luK = -2.0;
    public static final int luL = 1;
    public static final int luM = 2;
    public static final int luN = 3;
    public static final int luO = 4;
    public static final int luP = 5;
    public static final int luQ = 6;
    public static final int luR = 7;
    public static final int luS = 8;
    public static final int luT = 9;
    public static final int luU = 10;
    public static final int luV = 11;
    public static final int luW = 12;
    public static final int luX = 13;
    public static final int luY = 14;
    public static final int luZ = 15;
    public static final int lva = 16;
    public static final int lvb = 17;
    public static final int lvc = 18;
    public static final int lvd = 19;
    public static final int lve = 20;
    public static final int lvf = 21;
    public static final int lvg = 22;
    public static final int lvh = 23;
    public static final int lvi = 24;
    public static final int lvj = 25;
    public static final int lvk = 26;
    public static final int lvl = 27;
    public static final int lvm = 28;
    public static final int lvn = 29;
    public static final int lvo = 30;
    public static final int lvp = 31;
    public static final int lvq = 32;
    public static final int lvr = 33;
    public static final int lvs = 34;
    public static final int lvt = 35;
    public static final int lvu = 36;
    public static final int lvv = 37;
    public static final int lvw = 38;
    public static final int lvx = 39;
    public static final int lvy = 40;
    public static final int lvz = 41;
    public static final int lvA = 42;
    public static final int lvB = 43;
    public static final int lvC = 44;
    public static final int lvD = 45;
    public static final int lvE = 46;
    public static final int lvF = 47;
    public static final int lvG = 48;
    public static final int lvH = 49;
    public static final int lvI = 50;
    public static final int lvJ = 51;
    public static final int lvK = 52;
    public static final int lvL = 53;
    public static final int lvM = 54;
    public static final int lvN = 55;
    public static final int lvO = 56;
    public static final int lvP = 57;
    public static final int lvQ = 58;
    public static final int lvR = 59;
    public static final int lvS = 60;
    public static final int lvT = 61;
    public static final int lvU = 62;
    public static final int lvV = 63;
    public static final int lvW = 64;
    public static final int lvX = 65;
    public static final int lvY = 66;
    public static final int lvZ = 67;
    public static final int lwa = 68;
    public static final int lwb = 69;
    public static final int lwc = 70;
    public static final int lwd = 71;
    public static final int lwe = 72;
    public static final int lwf = 73;
    public static final int lwg = 74;
    public static final int lwh = 75;
    public static final int lwi = 76;
    public static final int lwj = 77;
    public static final int lwk = 78;
    public static final int lwl = 79;
    public static final int lwm = 80;
    public static final int lwn = 81;
    public static final int lwo = 82;
    public static final int lwp = 83;
    public static final int lwq = 84;
    public static final int lwr = 85;
    public static final int lws = 86;
    public static final int lwt = 87;
    public static final int lwu = 88;
    public static final int lwv = 89;
    public static final int lww = 90;
    public static final int lwx = 91;
    public static final int lwy = 92;
    public static final int lwz = 93;
    public static final int lwA = 94;
    public static final int lwB = 95;
    public static final int lwC = 96;
    public static final int lwD = 97;
    public static final int lwE = 98;
    private static final String[] glo = new String[]{"Undefined EffectClass", "EffectClass SpecialEffect", "EffectClass MainObject", "EffectClass ObjectParticleStream", "EffectClass ParticleMissileWithTrailAndLight", "EffectClass SingleLight", "EffectClass LightningGun", "EffectClass LightningBeam", "EffectClass MissileParticle", "EffectClass Explosion", "EffectClass Single3DAudio", "EffectClass ParticleTrail", "EffectClass Tracer", "EffectClass LightExplode", "EffectClass ParticleSphere", "EffectClass BloodSplatter", "EffectClass LightExpand", "EffectClass Object2ObjectParticleStream", "EffectClass LightningStorm", "EffectClass FlashingLight", "EffectClass LightSphereRandom", "EffectClass LightSphereOrbit", "EffectClass LightP2PRandom", "EffectClass ParticleSphereOrbit", "EffectClass ParticleSphereRandom", "EffectClass ParticleP2PRandom", "EffectClass ParticleMultiEmitter", "EffectClass 3DAudioP2PRandom", "EffectClass LightBurn", "EffectClass Point2PointParticleStream", "EffectClass Mesh", "EffectClass Particle DustBalls", "EffectClass Random 3D Audio", "EffectClass Animation Audio", "EffectClass Mesh P2P Random", "EffectClass Particle Fountain", "EffectClass Decapitate", "EffectClass Mesh Circle Orbit", "EffectClass Particle AttachPoint", "EffectClass HeadBash", "EffectClass Mesh Spell", "EffectClass Mesh AttachPoint", "EffectClass Random Single 3D Audio", "EffectClass Mesh Orient", "EffectClass Relation Particle Emitter", "EffectClass Explosion Particle System", "EffectClass Debris Particle System", "EffectClass Explosive Debris Particle System", "EffectClass Simple Mesh", "EffectClass Mesh Impale", "EffectClass Single Light Flash", "EffectClass Mesh P2P", "EffectClass Mesh Explode", "EffectClass 2D Flash", "EffectClass Mesh Simple", "EffectClass Physics Cylinder Force", "EffectClass Single Particle System", "EffectClass RenderBox", "EffectClass Infinite Camera Shaker", "EffectClass Mesh Stacker", "EffectClass Explosion OFFSET Particle System", "EffectClass Object2Position Particle Stream", "EffectClass Delayed SpecialEffect", "EffectClass Reassign Source To Target", "EffectClass Single2D Audio", "EffectClass Random Single Chance 3D Audio", "EffectClass Timed Mesh Explosion", "EffectClass Light Pulse SphereOrbit", "EffectClass Dynamic Tracer", "EffectClass Physics Source Target Force", "EffectClass Relation PositionSensor SFX Starter", "EffectClass 3DAudio Sphere PRandom", "EffectClass Mesh Grower", "EffectClass Particle Spiral", "EffectClass Light Spiral", "EffectClass Animated MissileParticle", "EffectClass Mesh Missile", "EffectClass Pulsating Light", "EffectClass Mesh BezierStacker", "EffectClass Switch Source Target Information", "EffectClass Start Effect On Cleanup", "EffectClass Random Target Position SFX Starter", "EffectClass Start Random SFX", "EffectClass Bone AttachPoint Mesh", "EffectClass Bone AttachPoint Particle", "EffectClass Bone AttachPoint Explosion Particle", "EffectClass LightningBeam Guard Towers", "EffectClass 2D Zoomer", "EffectClass Start SFX If Flag Set", "EffectClass Physics Sphere Force", "EffectClass Multi Light Burn", "EffectClass MissileParticle Trajectory ", "EffectClass Loop", "EffectClassComponent Flicker", "EffectClassComponent Offset", "EffectClassComponent Fade", "EffectClassComponent ParticleSystem ScaleY", "EffectClassComponent UV Scroller", "EffectClass Targeting Line"};
    public static final short lwF = 0;
    public static final short lwG = 1;
    public static final short lwH = 2;
    public static final short lwI = 3;
    public static final String[] lwJ = new String[]{"Component Bezier Float", "Component Bezier Vector", "Component Flicker Float", "Component UV Scroll"};
    public static final int lwK = 1;
    public static final int lwL = 2;
    public static final int lwM = 3;
    public static final int lwN = 4;
    public static final int lwO = 5;
    public static final int lwP = 6;
    public static final int lwQ = 7;
    public static final int lwR = 8;
    public static final int lwS = 9;
    public static final int lwT = 10;
    public static final int lwU = 11;
    public static final int lwV = 12;
    public static final int lwW = 13;
    public static final int lwX = 14;
    public static final int lwY = 15;
    public static final int lwZ = 16;
    public static final int lxa = 17;
    public static final int lxb = 18;
    public static final int lxc = 19;
    public static final int lxd = 20;
    public static final int lxe = 21;
    public static final int lxf = 22;
    public static final int lxg = 23;
    public static final int lxh = 24;
    public static final int lxi = 25;
    public static final int lxj = 26;
    public static final int lxk = 27;
    private static final String[] lxl = new String[]{"Undefined AtomClass", "AtomClass 2D", "AtomClass Animation", "AtomClass Audio 2D", "AtomClass Audio 3D", "AtomClass Audio Shader", "AtomClass Camera", "AtomClass Global Environment", "AtomClass Light", "AtomClass LineMesh", "AtomClass Material", "AtomClass Mesh", "AtomClass Microphone", "AtomClass ObjectToObject ParticleStream", "AtomClass Particle", "AtomClass RenderEffect 2D", "AtomClass RenderEffect After", "AtomClass Shader", "AtomClass Texture", "AtomClass Tracer", "AtomClass WorldMesh", "AtomClass Spherical Light", "AtomClass Splatter Light", "AtomClass Render Box", "AtomClass Global Sky Object", "AtomClass Explosion Particle", "AtomClass Physics Force Field", "AtomClass 2D Text"};
    private static final Map ixp = hsj.bvM();
    public static final int lxm = 1;
    public static final int lxn = 2;
    public static final int lxo = 3;
    public static final int lxp = 1;
    public static final int lxq = 2;
    public static final int lxr = 3;
    public static final int lxs = 4;
    public static final int lxt = 5;
    public static final int lxu = 6;
    public static final int lxv = 1;
    public static final int lxw = 2;
    public static final int lxx = 4;
    public static final int lxy = 8;
    public static final int lxz = 16;
    public static final int lxA = 32;
    public static final float hXK = 0.25f;
    public static final float hXL = 0.5f;
    public static final float hXM = 0.75f;
    public static final float hXN = 1.0f;
    public static final String[] lxB = new String[]{"", "_2", "_3", "_4", "_5"};
    public static boolean lxC = true;
    public static int lxD;
    public static int lxE;
    public static int lxF;
    public static int lxG;
    public static int lxH;
    public static int lxI;
    public static int lxJ;
    public static int lxK;
    public static int lxL;
    public static int lxM;
    public static int lxN;
    public static int lxO;
    public static int lxP;
    public static int lxQ;
    public static int lxR;
    public static int lxS;
    public static int lxT;
    public static int lxU;
    public static int lxV;
    public static int lxW;
    public static int lxX;
    public static int lxY;
    public static int lxZ;
    public static int lya;
    public static int lyb;
    public static int lyc;
    public static int lyd;
    public static int lye;
    public static int lyf;
    public static int lyg;
    public static int lyh;
    public static int lyi;
    public static int lyj;
    public static int lyk;
    public static int lyl;
    public static int lym;
    public static int lyn;
    public static int lyo;
    public static int lyp;
    public static int lyq;
    public static int lyr;
    public static int lys;
    public static int lyt;
    public static int lyu;
    public static int lyv;
    public static int lyw;
    public static int lyx;
    public static int lyy;
    public static int lyz;
    public static int lyA;
    public static int lyB;
    public static int lyC;
    public static int lyD;
    public static int lyE;
    public static int lyF;
    public static int lyG;
    public static int lyH;
    public static int lyI;
    public static int lyJ;
    public static int lyK;
    public static int lyL;
    public static int lyM;
    public static int lyN;
    public static int lyO;
    public static int lyP;
    public static int lyQ;
    public static int lyR;
    public static int lyS;
    public static int lyT;
    public static int lyU;
    public static int lyV;
    public static int lKD;
    public static int lKE;
    public static int lKF;

    public static short sj(String string) {
        short s2 = (short)lwJ.length;
        for (short s3 = 0; s3 < s2; s3 = (short)(s3 + 1)) {
            if (!string.equals(lwJ[s3])) continue;
            return s3;
        }
        return -1;
    }

    public static int getEffectClassType(String string) {
        if (string == null) {
            dkh.c(5, "SFSpecialEffectConstants", "getEffectClassType() EffectClassName is null.");
            return -1;
        }
        int n2 = glo.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!glo[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        dkh.c(5, "SFSpecialEffectConstants", "getEffectClassType() EffectClassName '" + string + "' is invalid.");
        return -1;
    }

    public static String LO(int n2) {
        if (n2 <= 0 || n2 >= glo.length) {
            dkh.c(5, "SFSpecialEffectConstants", "getEffectClassName() EffectClassType " + n2 + " is invalid.");
            return null;
        }
        return glo[n2];
    }

    public static String[] cqZ() {
        return lwJ;
    }

    public static String[] cra() {
        String[] stringArray = new String[glo.length - 1];
        int n2 = stringArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            stringArray[i2] = glo[i2 + 1];
        }
        return stringArray;
    }

    public static String a(short s2) {
        return lwJ[s2];
    }

    public static int sk(String string) {
        if (string == null) {
            dkh.c(5, "SFSpecialEffectConstants", "getAtomClassType() AtomClassName is null.");
            return -1;
        }
        int n2 = lxl.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!lxl[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        dkh.c(5, "SFSpecialEffectConstants", "getAtomClassType() AtomClassName '" + string + "' is invalid.");
        return -1;
    }

    public static String LP(int n2) {
        if (n2 <= 0 || n2 >= lxl.length) {
            dkh.c(5, "SFSpecialEffectConstants", "getAtomClassName() AtomClassType " + n2 + " is invalid.");
            return null;
        }
        return lxl[n2];
    }

    public static String[] crb() {
        String[] stringArray = new String[lxl.length - 1];
        int n2 = stringArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            stringArray[i2] = lxl[i2 + 1];
        }
        return stringArray;
    }

    public static int sl(String string) {
        if (string == null) {
            dkh.c(5, "SFSpecialEffectConstants", "addSpecialEffectNameMapping() SpecialEffectName is null.");
            return -1;
        }
        if (lut.sm(string)) {
            dkh.c(5, "SFSpecialEffectConstants", "addSpecialEffectNameMapping() There already exists a specialeffect called '" + string + "'");
            return -1;
        }
        int n2 = string.hashCode();
        n2 = Math.abs(n2);
        Integer n3 = new Integer(n2);
        ixp.put(n3, string);
        ixp.put(string.toLowerCase(), n3);
        return n2;
    }

    public static boolean V(int n2, String string) {
        if (n2 <= 0) {
            dkh.c(5, "SFSpecialEffectConstants", "SFSpecialEffectConstants() SpecialEffectType " + n2 + " is invalid.");
            return false;
        }
        Integer n3 = new Integer(n2);
        String string2 = (String)ixp.get(n3);
        if (string2 == null) {
            dkh.c(5, "SFSpecialEffectConstants", "changeSpecialEffectName() SpecialEffectType " + n2 + " is invalid.");
            return false;
        }
        if (lut.sm(string)) {
            dkh.c(5, "SFSpecialEffectConstants", "changeSpecialEffectName() There already exists a specialeffect called '" + string + "'");
            return false;
        }
        ixp.remove(n3);
        ixp.put(n3, string);
        ixp.put(string.toLowerCase(), n3);
        return true;
    }

    public static boolean sm(String string) {
        if (string == null) {
            dkh.c(5, "SFSpecialEffectConstants", "existsSpecialEffect() SpecialEffectName is null.");
            return false;
        }
        return ixp.get(string.toLowerCase()) != null;
    }

    public static boolean LQ(int n2) {
        return ixp.get(new Integer(n2)) != null;
    }

    public static int crc() {
        Iterator iterator = ixp.values().iterator();
        int n2 = 0;
        while (iterator.hasNext()) {
            Integer n3;
            Object v2 = iterator.next();
            if (!(v2 instanceof Integer) || (n3 = (Integer)v2) <= n2) continue;
            n2 = n3;
        }
        assert (!ixp.containsKey(new Integer(++n2)));
        return n2;
    }

    public static int z(int n2, float f2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSpecialEffectConstants", "getEffectiveSpecialEffectType() SpecialEffectType is invalid.");
            return -1;
        }
        if (f2 < 0.0f || f2 > 1.0f) {
            dkh.c(5, "SFSpecialEffectConstants", "getEffectiveSpecialEffectType() Power is invalid.");
            return -1;
        }
        String string = f2 < 0.25f ? lxB[0] : (f2 < 0.5f ? lxB[1] : (f2 < 0.75f ? lxB[2] : (f2 < 1.0f ? lxB[3] : lxB[4])));
        if (string.equals("")) {
            return n2;
        }
        String string2 = lut.N(n2) + string;
        int n3 = lut.Q(string2);
        if (n3 <= 0) {
            return n2;
        }
        return n3;
    }

    public static String N(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSpecialEffectConstants", "getSpecialEffectName() SpecialEffectType " + n2 + " is invalid.");
            return null;
        }
        String string = (String)ixp.get(new Integer(n2));
        if (string == null) {
            dkh.c(5, "SFSpecialEffectConstants", "getSpecialEffectType() SpecialEffectType " + n2 + " is invalid.");
            return null;
        }
        return string;
    }

    public static int Q(String string) {
        if (string == null) {
            return -1;
        }
        Integer n2 = (Integer)ixp.get(string.toLowerCase());
        if (n2 == null) {
            return -1;
        }
        return n2;
    }

    public static boolean LR(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSpecialEffectConstants", "hasInfiniteDuration() SpecialEffectType " + n2 + " is invalid.");
            return false;
        }
        SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)hvt.bvN().get(n2);
        if (sFSpecialEffect == null) {
            dkh.c(5, "SFSpecialEffectConstants", "hasInfiniteDuration() SpecialEffectType " + n2 + " is invalid.");
            return false;
        }
        return sFSpecialEffect.hasInfiniteDuration();
    }

    public static void I(String string, int n2) {
        if (string == null) {
            dkh.c(5, "SFSpecialEffectConstants", "removeSpecialEffectNameMapping() SpecialEffectName is null.");
            return;
        }
        if (n2 <= 0) {
            dkh.c(5, "SFSpecialEffectConstants", "removeSpecialEffectNameMapping() SpecialEffectType is invalid.");
            return;
        }
        if (!lut.sm(string)) {
            dkh.c(5, "SFSpecialEffectConstants", "removeSpecialEffectNameMapping() There does not exist a specialeffectname '" + string + "' in the map.");
            return;
        }
        Integer n3 = new Integer(n2);
        if (!lut.LQ(n2)) {
            dkh.c(5, "SFSpecialEffectConstants", "removeSpecialEffectNameMapping() There does not exist a specialeffecttype " + n2 + " in the map.");
            return;
        }
        ixp.remove(n3);
        ixp.remove(string.toLowerCase());
    }

    private lut() {
    }

    public static final void iu() {
        lxD = lut.getType("se_Decapitate");
        lxE = lut.getType("se_Headbash");
        lxF = lut.getType("se_hum_f_die");
        lxG = lut.getType("se_hum_f_gank");
        lxH = lut.getType("se_hum_m_die");
        lxI = lut.getType("se_hum_m_gank");
        lxJ = lut.getType("se_crafting_success");
        lxK = lut.getType("se_HealingChant01");
        lxL = lut.getType("se_party_waypoint");
        lxM = lut.getType("se_pe_invulnerability");
        lxN = lut.getType("se_player_on_fire");
        lxO = lut.getType("se_pe_skillup");
        lxP = lut.getType("se_pe_skillmax");
        lxQ = lut.getType("se_clancity_initiate_deactivation");
        lxR = lut.getType("se_clancity_initiate_activation");
        lxS = lut.getType("se_clancity_deactivated");
        lxT = lut.getType("se_pe_parry_shield");
        lxU = lut.getType("se_pe_parry_1_hand");
        lxV = lut.getType("se_pe_parry_2_hand");
        lxW = lut.getType("se_pe_parry_daggers");
        lxX = lut.getType("se_pe_parry_halberd");
        lxY = lut.getType("se_pe_hit_in_back");
        lxZ = lut.getType("se_pe_admin_01");
        lya = lut.getType("se_pe_gm_01");
        lyb = lut.getType("se_pe_clan_member");
        lyc = lut.getType("se_pe_party_member");
        lyd = lut.getType("se_clancity_entrance_door_move");
        lye = lut.getType("se_player_house_door_open");
        lyf = lut.getType("se_player_house_door_close");
        lyh = lut.getType("se_teleporter_placement");
        lyi = lut.getType("se_teleporter_destruction");
        lyg = lut.getType("se_player_house_extension_placement");
        lyj = lut.getType("se_pe_backpack_small");
        lyk = lut.getType("se_pe_backpack_big");
        lyl = lut.getType("se_gmbl_slotmachine_start");
        lym = lut.getType("se_gmbl_slotmachine_win");
        lyn = lut.getType("se_gmbl_slotmachine_ding_1");
        lyo = lut.getType("se_gmbl_slotmachine_ding_2");
        lyp = lut.getType("se_gmbl_slotmachine_ding_3");
        lyq = lut.getType("se_fs_explode");
        lyr = lut.getType("se_fs_damaged_to_invuln");
        lys = lut.getType("se_fs_invuln_to_vuln");
        lyt = lut.getType("se_pe_bloodcraft_01");
        lyu = lut.getType("se_pe_bloodcraft_02");
        lyv = lut.getType("se_pe_bloodcraft_03");
        lyw = lut.getType("se_pe_bloodcraft_04");
        lyx = lut.getType("se_pe_shadecraft_01");
        lyy = lut.getType("se_pe_shadecraft_02");
        lyz = lut.getType("se_pe_shadecraft_03");
        lyA = lut.getType("se_pe_shadecraft_04");
        lyB = lut.getType("se_pe_nonblock_01");
        lyC = lut.getType("se_pe_nonblock_02");
        lyD = lut.getType("se_fh_pass_gate_01");
        lyE = lut.getType("se_fh_start_countdown_01");
        lyF = lut.getType("se_fh_winner_01");
        lyH = lut.getType("se_mount_spawn_01");
        lyI = lut.getType("se_mob_spawn_effect_01");
        lyJ = lut.getType("se_mob_teleport_effect_01");
        lyK = lut.getType("se_mob_smokebomb_02");
        lyL = lut.getType("se_mob_smokebomb_01");
        lyM = lut.getType("se_mob_smokebomb_03");
        lyN = lut.getType("se_mob_mist_grow_01");
        lyO = lut.getType("se_golem_rock_explotion_01");
        lyP = lut.getType("se_mob_levelup_01");
        lyQ = lut.getType("se_burrow_worm_digUp_01");
        lyR = lut.getType("se_water_splash_big_01");
        lyS = lut.getType("se_dragon_whirpool");
        lyT = lut.getType("se_ice_column_01");
        lyU = lut.getType("se_ice_cage_01");
        lyV = lut.getType("se_ice_cage_02");
        lyG = lut.getType("se_pe_newbie_protection");
        lKD = lut.getType("se_depth_charge_small");
        lKE = lut.getType("se_depth_charge_medium");
        lKF = lut.getType("se_depth_charge_large");
    }

    private static int getType(String string) {
        assert (string != null);
        int n2 = lut.Q(string);
        if (n2 <= 0) {
            dkh.c(5, "SFSpecialEffectConstants", "getType() SpecialEffectName '" + string + "' is invalid.");
            assert (false);
            return -1;
        }
        return n2;
    }
}

