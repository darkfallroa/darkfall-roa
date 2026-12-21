// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$RaceGenderEnum;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants$CharacterEffectTypes;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFGamelogicInfo;

public class SFSpecialEffectConstants {
    public static final double xwj = -2.0;
    public static final String xwk = "se_pe_carrying_obelisk_";
    public static final String xwl = "se_obelisk_floating_on_altar_";
    public static final int xwm = 1;
    public static final int xwn = 2;
    public static final int xwo = 3;
    public static final int xwp = 4;
    public static final int xwq = 5;
    public static final int xwr = 6;
    public static final int xws = 7;
    public static final int xwt = 8;
    public static final int xwu = 9;
    public static final int xwv = 10;
    public static final int xww = 11;
    public static final int xwx = 12;
    public static final int xwy = 13;
    public static final int xwz = 14;
    public static final int xxa = 15;
    public static final int xxb = 16;
    public static final int xxc = 17;
    public static final int xxd = 18;
    public static final int xxe = 19;
    public static final int xxf = 20;
    public static final int xxg = 21;
    public static final int xxh = 22;
    public static final int xxi = 23;
    public static final int xxj = 24;
    public static final int xxk = 25;
    public static final int xxl = 26;
    public static final int xxm = 27;
    public static final int xxn = 28;
    public static final int xxo = 29;
    public static final int xxp = 30;
    public static final int xxq = 31;
    public static final int xxr = 32;
    public static final int xxs = 33;
    public static final int xxt = 34;
    public static final int xxu = 35;
    public static final int xxv = 36;
    public static final int xxw = 37;
    public static final int xxx = 38;
    public static final int xxy = 39;
    public static final int xxz = 40;
    public static final int xya = 41;
    public static final int xyb = 42;
    public static final int xyc = 43;
    public static final int xyd = 44;
    public static final int xye = 45;
    public static final int xyf = 46;
    public static final int xyg = 47;
    public static final int xyh = 48;
    public static final int xyi = 49;
    public static final int xyj = 50;
    public static final int xyk = 51;
    public static final int xyl = 52;
    public static final int xym = 53;
    public static final int xyn = 54;
    public static final int xyo = 55;
    public static final int xyp = 56;
    public static final int xyq = 57;
    public static final int xyr = 58;
    public static final int xys = 59;
    public static final int xyt = 60;
    public static final int xyu = 61;
    public static final int xyv = 62;
    public static final int xyw = 63;
    public static final int xyx = 64;
    public static final int xyy = 65;
    public static final int xyz = 66;
    public static final int xza = 67;
    public static final int xzb = 68;
    public static final int xzc = 69;
    public static final int xzd = 70;
    public static final int xze = 71;
    public static final int xzf = 72;
    public static final int xzg = 73;
    public static final int xzh = 74;
    public static final int xzi = 75;
    public static final int xzj = 76;
    public static final int xzk = 77;
    public static final int xzl = 78;
    public static final int xzm = 79;
    public static final int xzn = 80;
    public static final int xzo = 81;
    public static final int xzp = 82;
    public static final int xzq = 83;
    public static final int xzr = 84;
    public static final int xzs = 85;
    public static final int xzt = 86;
    public static final int xzu = 87;
    public static final int xzv = 88;
    public static final int xzw = 89;
    public static final int xzx = 90;
    public static final int xzy = 91;
    public static final int xzz = 92;
    public static final int yaa = 93;
    public static final int yab = 94;
    public static final int yac = 95;
    public static final int yad = 96;
    public static final int yae = 97;
    public static final int yaf = 98;
    public static final int yag = 99;
    public static final int cebx = 100;
    public static final int cigx = 101;
    public static final int cpfu = 102;
    public static final int cpfv = 103;
    public static final int cpfw = 104;
    public static final int cpfx = 105;
    public static final int cpfy = 106;
    public static final int cpfz = 107;
    public static final int cpga = 108;
    public static final int cpgb = 109;
    private static final String[] yah = new String[]{"Undefined EffectClass", "EffectClass SpecialEffect", "EffectClass MainObject", "EffectClass ObjectParticleStream", "EffectClass ParticleMissileWithTrailAndLight", "EffectClass SingleLight", "EffectClass LightningGun", "EffectClass LightningBeam", "EffectClass MissileParticle", "EffectClass Explosion", "EffectClass Single3DAudio", "EffectClass ParticleTrail", "EffectClass Tracer", "EffectClass LightExplode", "EffectClass ParticleSphere", "EffectClass BloodSplatter", "EffectClass LightExpand", "EffectClass Object2ObjectParticleStream", "EffectClass LightningStorm", "EffectClass FlashingLight", "EffectClass LightSphereRandom", "EffectClass LightSphereOrbit", "EffectClass LightP2PRandom", "EffectClass ParticleSphereOrbit", "EffectClass ParticleSphereRandom", "EffectClass ParticleP2PRandom", "EffectClass ParticleMultiEmitter", "EffectClass 3DAudioP2PRandom", "EffectClass LightBurn", "EffectClass Point2PointParticleStream", "EffectClass Mesh", "EffectClass Particle DustBalls", "EffectClass Random 3D Audio", "EffectClass Animation Audio", "EffectClass Mesh P2P Random", "EffectClass Particle Fountain", "EffectClass Decapitate", "EffectClass Mesh Circle Orbit", "EffectClass Particle AttachPoint", "EffectClass HeadBash", "EffectClass Mesh Spell", "EffectClass Mesh AttachPoint", "EffectClass Random Single 3D Audio", "EffectClass Mesh Orient", "EffectClass Relation Particle Emitter", "EffectClass Explosion Particle System", "EffectClass Debris Particle System", "EffectClass Explosive Debris Particle System", "EffectClass Simple Mesh", "EffectClass Mesh Impale", "EffectClass Single Light Flash", "EffectClass Mesh P2P", "EffectClass Mesh Explode", "EffectClass 2D Flash", "EffectClass Mesh Simple", "EffectClass Physics Cylinder Force", "EffectClass Single Particle System", "EffectClass RenderBox", "EffectClass Infinite Camera Shaker", "EffectClass Mesh Stacker", "EffectClass Explosion OFFSET Particle System", "EffectClass Object2Position Particle Stream", "EffectClass Delayed SpecialEffect", "EffectClass Reassign Source To Target", "EffectClass Single2D Audio", "EffectClass Random Single Chance 3D Audio", "EffectClass Timed Mesh Explosion", "EffectClass Light Pulse SphereOrbit", "EffectClass Dynamic Tracer", "EffectClass Physics Source Target Force", "EffectClass Relation PositionSensor SFX Starter", "EffectClass 3DAudio Sphere PRandom", "EffectClass Mesh Grower", "EffectClass Particle Spiral", "EffectClass Light Spiral", "EffectClass Animated MissileParticle", "EffectClass Mesh Missile", "EffectClass Pulsating Light", "EffectClass Mesh BezierStacker", "EffectClass Switch Source Target Information", "EffectClass Start Effect On Cleanup", "EffectClass Random Target Position SFX Starter", "EffectClass Start Random SFX", "EffectClass Bone AttachPoint Mesh", "EffectClass Bone AttachPoint Particle", "EffectClass Bone AttachPoint Explosion Particle", "EffectClass LightningBeam Guard Towers", "EffectClass 2D Zoomer", "EffectClass 2D World Position", "EffectClass Start SFX If Flag Set", "EffectClass Physics Sphere Force", "EffectClass Multi Light Burn", "EffectClass MissileParticle Trajectory ", "EffectClass Loop", "EffectClassComponent Flicker", "EffectClassComponent Offset", "EffectClassComponent Fade", "EffectClassComponent ParticleSystem ScaleY", "EffectClassComponent UV Scroller", "EffectClass Targeting Line", "EffectClass Damage Number", "EffectClass Mesh Radius", "EffectClass Mesh Radius Grower", "EffectClass ParticleMultiEmitter Radius", "EffectClass Ground Decal", "EffectClass MeshBezierStacker Radius", "EffectClass SingleParticleSystem Radius", "EffectClass LightBurn Radius", "EffectClass Prop Overlay", "EffectClass InstrumentNote"};
    public static final short yai = 0;
    public static final short yaj = 1;
    public static final short yak = 2;
    public static final short yal = 3;
    public static final String[] yam = new String[]{"Component Bezier Float", "Component Bezier Vector", "Component Flicker Float", "Component UV Scroll"};
    public static final int yan = 1;
    public static final int yao = 2;
    public static final int yap = 3;
    public static final int yaq = 4;
    public static final int yar = 5;
    public static final int yas = 6;
    public static final int yat = 7;
    public static final int yau = 8;
    public static final int yav = 9;
    public static final int yaw = 10;
    public static final int yax = 11;
    public static final int yay = 12;
    public static final int yaz = 13;
    public static final int yba = 14;
    public static final int ybb = 15;
    public static final int ybc = 16;
    public static final int ybd = 17;
    public static final int ybe = 18;
    public static final int ybf = 19;
    public static final int ybg = 20;
    public static final int ybh = 21;
    public static final int ybi = 22;
    public static final int ybj = 23;
    public static final int ybk = 24;
    public static final int ybl = 25;
    public static final int ybm = 26;
    public static final int ybn = 27;
    private static final String[] ybo = new String[]{"Undefined AtomClass", "AtomClass 2D", "AtomClass Animation", "AtomClass Audio 2D", "AtomClass Audio 3D", "AtomClass Audio Shader", "AtomClass Camera", "AtomClass Global Environment", "AtomClass Light", "AtomClass LineMesh", "AtomClass Material", "AtomClass Mesh", "AtomClass Microphone", "AtomClass ObjectToObject ParticleStream", "AtomClass Particle", "AtomClass RenderEffect 2D", "AtomClass RenderEffect After", "AtomClass Shader", "AtomClass Texture", "AtomClass Tracer", "AtomClass WorldMesh", "AtomClass Spherical Light", "AtomClass Splatter Light", "AtomClass Render Box", "AtomClass Global Sky Object", "AtomClass Explosion Particle", "AtomClass Physics Force Field", "AtomClass 2D Text"};
    private static final Map ybp = SFGamelogicInfo.scb();
    public static final int ybq = 1;
    public static final int ybr = 2;
    public static final int ybs = 3;
    public static final int ybt = 1;
    public static final int ybu = 2;
    public static final int ybv = 3;
    public static final int ybw = 4;
    public static final int ybx = 5;
    public static final int yby = 6;
    public static final int ybz = 1;
    public static final int yca = 2;
    public static final int ycb = 4;
    public static final int ycc = 8;
    public static final int ycd = 16;
    public static final int yce = 32;
    public static final int cpgc = 64;
    public static final float ycf = 0.2f;
    public static final float ycg = 0.4f;
    public static final float ych = 0.6f;
    public static final float yci = 1.0f;
    public static final String[] ycj = new String[]{"", "_2", "_3", "_4", "_5"};
    private static int[] yck;
    private static int[] ycl;
    private static int[] ycm;
    private static int[] ycn;
    private static int[] yco;
    private static int[] ycp;
    private static int[] ycq;
    private static int[] ycr;
    private static int[] ycs;
    private static int[] yct;
    private static int[] ycu;
    private static int[] ycv;
    private static int[] ycw;
    public static boolean ycx;
    public static int ycy;
    public static int ycz;
    public static int yda;
    public static int ydb;
    public static int ydc;
    public static int ydd;
    public static int yde;
    public static int ydf;
    public static int ydg;
    public static int ydh;
    public static int ydi;
    public static int ydj;
    public static int ydk;
    public static int ydl;
    public static int ydm;
    public static int ydn;
    public static int ydo;
    public static int ydp;
    public static int ydq;
    public static int ydr;
    public static int yds;
    public static int ydt;
    public static int ydu;
    public static int ydv;
    public static int ydw;
    public static int ydx;
    public static int ydy;
    public static int ydz;
    public static int yea;
    public static int yeb;
    public static int yec;
    public static int yed;
    public static int yee;
    public static int yef;
    public static int yeg;
    public static int yeh;
    public static int yei;
    public static int yej;
    public static int yek;
    public static int yel;
    public static int yem;
    public static int yen;
    public static int yeo;
    public static int yep;
    public static int yeq;
    public static int yer;
    public static int yes;
    public static int yet;
    public static int yeu;
    public static int yev;
    public static int yew;
    public static int yex;
    public static int yey;
    public static int yez;
    public static int yfa;
    public static int yfb;
    public static int yfc;
    public static int yfd;
    public static int yfe;
    public static int yff;
    public static int yfg;
    public static int yfh;
    public static int yfi;
    public static int yfj;
    public static int yfk;
    public static int yfl;
    public static int yfm;
    public static int yfn;
    public static int yfo;
    public static int yfp;
    public static int yfq;
    public static int yfr;
    public static int yfs;
    public static int yft;
    public static int yfu;
    public static int yfv;
    public static int yfw;
    public static int yfx;
    public static int yfy;
    public static int yfz;
    public static int yga;
    public static int ygb;
    public static int ygc;
    public static int ygd;
    public static int yge;
    public static int ygf;
    public static int ygg;
    public static int ygh;
    public static int ygi;
    public static int ygj;
    public static int ygk;
    public static int ygl;
    public static int ygm;
    public static int ygn;
    public static int ygo;
    public static int ygp;
    public static int ygq;
    public static int ygr;
    public static int ygs;
    public static int ygt;
    public static int ygu;
    public static int ygv;
    public static int ygw;
    public static int ygx;
    public static int ygy;
    public static int ygz;
    public static int yha;
    public static int yhb;
    public static int yhc;
    public static int yhd;
    public static int yhe;
    public static int yhf;
    public static int yhg;
    public static int yhh;
    public static int yhi;
    public static int yhj;
    public static int yhk;
    public static int yhl;
    public static int yhm;
    public static int yhn;
    public static int yho;
    public static int yhp;
    public static int clpq;
    public static int clpr;
    public static int clps;
    public static int clpt;
    public static int clpu;
    public static int clpv;
    public static int clpw;
    public static int yhq;
    public static int yhr;
    public static int yhs;
    public static int yht;
    public static int yhu;
    public static int yhv;
    public static int yhw;
    public static int ceby;
    public static int ccco;

    public static short ari(String string) {
        short s = (short)yam.length;
        for (short s2 = 0; s2 < s; s2 = (short)(s2 + 1)) {
            if (!string.equals(yam[s2])) continue;
            return s2;
        }
        return -1;
    }

    public static int getEffectClassType(String string) {
        if (string == null) {
            nhv.aav(5, "SFSpecialEffectConstants", "getEffectClassType() EffectClassName is null.");
            return -1;
        }
        int n = yah.length;
        for (int i = 0; i < n; ++i) {
            if (!yah[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        nhv.aav(5, "SFSpecialEffectConstants", "getEffectClassType() EffectClassName '" + string + "' is invalid.");
        return -1;
    }

    public static String cca(int n) {
        if (n <= 0 || n >= yah.length) {
            nhv.aav(5, "SFSpecialEffectConstants", "getEffectClassName() EffectClassType " + n + " is invalid.");
            return null;
        }
        return yah[n];
    }

    public static String[] jct() {
        return yam;
    }

    public static String[] jcu() {
        String[] stringArray = new String[yah.length - 1];
        int n = stringArray.length;
        for (int i = 0; i < n; ++i) {
            stringArray[i] = yah[i + 1];
        }
        return stringArray;
    }

    public static String aaa(short s) {
        return yam[s];
    }

    public static int arj(String string) {
        if (string == null) {
            nhv.aav(5, "SFSpecialEffectConstants", "getAtomClassType() AtomClassName is null.");
            return -1;
        }
        int n = ybo.length;
        for (int i = 0; i < n; ++i) {
            if (!ybo[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        nhv.aav(5, "SFSpecialEffectConstants", "getAtomClassType() AtomClassName '" + string + "' is invalid.");
        return -1;
    }

    public static String ccb(int n) {
        if (n <= 0 || n >= ybo.length) {
            nhv.aav(5, "SFSpecialEffectConstants", "getAtomClassName() AtomClassType " + n + " is invalid.");
            return null;
        }
        return ybo[n];
    }

    public static String[] jcv() {
        String[] stringArray = new String[ybo.length - 1];
        int n = stringArray.length;
        for (int i = 0; i < n; ++i) {
            stringArray[i] = ybo[i + 1];
        }
        return stringArray;
    }

    public static int ark(String string) {
        if (string == null) {
            nhv.aav(5, "SFSpecialEffectConstants", "addSpecialEffectNameMapping() SpecialEffectName is null.");
            return -1;
        }
        if (SFSpecialEffectConstants.arl(string)) {
            nhv.aav(5, "SFSpecialEffectConstants", "addSpecialEffectNameMapping() There already exists a specialeffect called '" + string + "'");
            return -1;
        }
        int n = string.hashCode();
        n = Math.abs(n);
        Integer n2 = new Integer(n);
        ybp.put(n2, string);
        ybp.put(string.toLowerCase(), n2);
        return n;
    }

    public static boolean aap(int n, String string) {
        if (n <= 0) {
            return false;
        }
        Integer n2 = new Integer(n);
        String string2 = (String)ybp.get(n2);
        if (string2 == null) {
            nhv.aav(5, "SFSpecialEffectConstants", "changeSpecialEffectName() SpecialEffectType " + n + " is invalid.");
            return false;
        }
        if (SFSpecialEffectConstants.arl(string)) {
            nhv.aav(5, "SFSpecialEffectConstants", "changeSpecialEffectName() There already exists a specialeffect called '" + string + "'");
            return false;
        }
        ybp.remove(n2);
        ybp.put(n2, string);
        ybp.put(string.toLowerCase(), n2);
        return true;
    }

    public static boolean arl(String string) {
        if (string == null) {
            nhv.aav(5, "SFSpecialEffectConstants", "existsSpecialEffect() SpecialEffectName is null.");
            return false;
        }
        return ybp.get(string.toLowerCase()) != null;
    }

    public static boolean ccc(int n) {
        return ybp.get(new Integer(n)) != null;
    }

    public static int[] jcw() {
        return yck;
    }

    public static SFSpecialEffectConstants$CharacterEffectTypes ccd(int n) {
        if (n == ycy) {
            return SFSpecialEffectConstants$CharacterEffectTypes.DeathEffect;
        }
        if (n == ycz) {
            return SFSpecialEffectConstants$CharacterEffectTypes.DeathEffect;
        }
        return SFSpecialEffectConstants$CharacterEffectTypes.None;
    }

    public static String cce(int n) {
        if (n == ycy) {
            return "Help Me! (Male)";
        }
        if (n == ycz) {
            return "Help Me! (Female)";
        }
        return "Default";
    }

    public static Map ccf(int n) {
        Map map2 = ner.rzk();
        SFSpecialEffectConstants.aaa(map2, n);
        return map2;
    }

    public static Map ccg(int n) {
        Map map2 = ner.rzk();
        SFSpecialEffectConstants.aab(map2, n);
        return map2;
    }

    private static void aaa(Map map2, int n) {
        List list;
        SFSpecialEffectConstants$CharacterEffectTypes sFSpecialEffectConstants$CharacterEffectTypes;
        lcl lcl2;
        ArrayList arrayList = ner.rzj();
        if ((n & ycy) == ycy) {
            lcl2 = new lcl(SFSpecialEffectConstants.cce(ycy), ycy);
            arrayList.add(lcl2);
            sFSpecialEffectConstants$CharacterEffectTypes = SFSpecialEffectConstants$CharacterEffectTypes.DeathEffect;
            list = (List)map2.get((Object)sFSpecialEffectConstants$CharacterEffectTypes);
            if (list == null) {
                list = ner.rzj();
            }
            list.add(lcl2);
            map2.put(sFSpecialEffectConstants$CharacterEffectTypes, list);
        }
        if ((n & ycz) == ycz) {
            lcl2 = new lcl(SFSpecialEffectConstants.cce(ycz), ycz);
            arrayList.add(lcl2);
            sFSpecialEffectConstants$CharacterEffectTypes = SFSpecialEffectConstants$CharacterEffectTypes.DeathEffect;
            list = (List)map2.get((Object)sFSpecialEffectConstants$CharacterEffectTypes);
            if (list == null) {
                list = ner.rzj();
            }
            list.add(lcl2);
            map2.put(sFSpecialEffectConstants$CharacterEffectTypes, list);
        }
    }

    private static void aab(Map map2, int n) {
        int[] nArray = yck;
        int n2 = nArray.length;
        for (int i = 0; i < n2; ++i) {
            Integer n3 = nArray[i];
            if ((n & n3) != n3) continue;
            map2.put(SFSpecialEffectConstants$CharacterEffectTypes.DeathEffect, n3);
            return;
        }
    }

    public static int jcx() {
        Iterator iterator = ybp.values().iterator();
        int n = 0;
        while (iterator.hasNext()) {
            Integer n2;
            Object v = iterator.next();
            if (!(v instanceof Integer) || (n2 = (Integer)v) <= n) continue;
            n = n2;
        }
        assert (!ybp.containsKey(new Integer(++n)));
        return n;
    }

    public static int abd(int n, float f) {
        int n2;
        if (n <= 0) {
            nhv.aav(5, "SFSpecialEffectConstants", "getEffectiveSpecialEffectType() SpecialEffectType is invalid.");
            return -1;
        }
        if (f < 0.0f || f > 1.0f) {
            nhv.aav(5, "SFSpecialEffectConstants", "getEffectiveSpecialEffectType() Power is invalid.");
            return -1;
        }
        boolean bl = false;
        String string = rcr.cgs(SFSpecialEffectConstants.cch(n));
        Object v = ybp.get(string);
        int n3 = n2 = v instanceof Integer ? (Integer)v : n;
        if (n2 == 1747374152 || n2 == 522015018) {
            bl = true;
        }
        String string2 = f < 0.2f ? ycj[0] : (f < 0.4f ? ycj[1] : (f < 0.6f ? ycj[2] : (f < 1.0f ? (bl ? ycj[2] : ycj[3]) : (bl ? (niu.six().agu(0.05f) ? ycj[3] : ycj[2]) : (niu.six().agu(0.05f) ? ycj[4] : ycj[3])))));
        if (string2.equals("")) {
            return n;
        }
        String string3 = SFSpecialEffectConstants.cch(n) + string2;
        int n4 = SFSpecialEffectConstants.ago(string3);
        if (n4 <= 0) {
            return n;
        }
        return n4;
    }

    public static String cch(int n) {
        if (n <= 0) {
            return null;
        }
        String string = (String)ybp.get(new Integer(n));
        if (string == null) {
            return null;
        }
        return string;
    }

    public static int cci(int n) {
        SFDarkfallConstants$RaceGenderEnum sFDarkfallConstants$RaceGenderEnum = SFDarkfallConstants.aay(n);
        if (sFDarkfallConstants$RaceGenderEnum.equals((Object)SFDarkfallConstants$RaceGenderEnum.HUMAN_MALE)) {
            return ycn[niu.six().ajx(0, ycn.length - 1)];
        }
        if (sFDarkfallConstants$RaceGenderEnum.equals((Object)SFDarkfallConstants$RaceGenderEnum.HUMAN_FEMALE)) {
            return yco[niu.six().ajx(0, yco.length - 1)];
        }
        if (sFDarkfallConstants$RaceGenderEnum.equals((Object)SFDarkfallConstants$RaceGenderEnum.ALFAR_MALE)) {
            return ycl[niu.six().ajx(0, ycl.length - 1)];
        }
        if (sFDarkfallConstants$RaceGenderEnum.equals((Object)SFDarkfallConstants$RaceGenderEnum.ALFAR_FEMALE)) {
            return ycm[niu.six().ajx(0, ycm.length - 1)];
        }
        if (sFDarkfallConstants$RaceGenderEnum.equals((Object)SFDarkfallConstants$RaceGenderEnum.MIRDAIN_MALE)) {
            return ycv[niu.six().ajx(0, ycv.length - 1)];
        }
        if (sFDarkfallConstants$RaceGenderEnum.equals((Object)SFDarkfallConstants$RaceGenderEnum.MIRDAIN_FEMALE)) {
            return ycw[niu.six().ajx(0, ycw.length - 1)];
        }
        if (sFDarkfallConstants$RaceGenderEnum.equals((Object)SFDarkfallConstants$RaceGenderEnum.MAHIRIM_FEMALE)) {
            return ycu[niu.six().ajx(0, ycu.length - 1)];
        }
        if (sFDarkfallConstants$RaceGenderEnum.equals((Object)SFDarkfallConstants$RaceGenderEnum.MAHIRIM_MALE)) {
            return yct[niu.six().ajx(0, yct.length - 1)];
        }
        if (sFDarkfallConstants$RaceGenderEnum.equals((Object)SFDarkfallConstants$RaceGenderEnum.DWARF_MALE)) {
            return ycr[niu.six().ajx(0, ycr.length - 1)];
        }
        if (sFDarkfallConstants$RaceGenderEnum.equals((Object)SFDarkfallConstants$RaceGenderEnum.DWARF_FEMALE)) {
            return ycs[niu.six().ajx(0, ycs.length - 1)];
        }
        if (sFDarkfallConstants$RaceGenderEnum.equals((Object)SFDarkfallConstants$RaceGenderEnum.ORK_FEMALE)) {
            return ycq[niu.six().ajx(0, ycq.length - 1)];
        }
        if (sFDarkfallConstants$RaceGenderEnum.equals((Object)SFDarkfallConstants$RaceGenderEnum.ORK_MALE)) {
            return ycp[niu.six().ajx(0, ycp.length - 1)];
        }
        return ycn[niu.six().ajx(0, ycn.length - 1)];
    }

    public static int ago(String string) {
        if (string == null) {
            return -1;
        }
        Integer n = (Integer)ybp.get(string.toLowerCase());
        if (n == null) {
            return -1;
        }
        return n;
    }

    public static boolean ccj(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFSpecialEffectConstants", "hasInfiniteDuration() SpecialEffectType " + n + " is invalid.");
            return false;
        }
        SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)dox.jde().get(n);
        if (sFSpecialEffect == null) {
            nhv.aav(5, "SFSpecialEffectConstants", "hasInfiniteDuration() SpecialEffectType " + n + " is invalid.");
            return false;
        }
        return sFSpecialEffect.hasInfiniteDuration();
    }

    public static void aan(String string, int n) {
        if (string == null) {
            nhv.aav(5, "SFSpecialEffectConstants", "removeSpecialEffectNameMapping() SpecialEffectName is null.");
            return;
        }
        if (n <= 0) {
            nhv.aav(5, "SFSpecialEffectConstants", "removeSpecialEffectNameMapping() SpecialEffectType is invalid.");
            return;
        }
        if (!SFSpecialEffectConstants.arl(string)) {
            nhv.aav(5, "SFSpecialEffectConstants", "removeSpecialEffectNameMapping() There does not exist a specialeffectname '" + string + "' in the map.");
            return;
        }
        Integer n2 = new Integer(n);
        if (!SFSpecialEffectConstants.ccc(n)) {
            nhv.aav(5, "SFSpecialEffectConstants", "removeSpecialEffectNameMapping() There does not exist a specialeffecttype " + n + " in the map.");
            return;
        }
        ybp.remove(n2);
        ybp.remove(string.toLowerCase());
    }

    private SFSpecialEffectConstants() {
    }

    public static final void jcy() {
        ycy = SFSpecialEffectConstants.arm("se_help_me");
        ycz = SFSpecialEffectConstants.arm("se_help_me_female");
        yda = SFSpecialEffectConstants.arm("se_alfar_m_fall_and_die_01");
        ydb = SFSpecialEffectConstants.arm("se_alfar_m_fall_and_die_02");
        ydc = SFSpecialEffectConstants.arm("se_alfar_m_fall_and_die_03");
        ydd = SFSpecialEffectConstants.arm("se_alfar_m_fall_and_die_04");
        yde = SFSpecialEffectConstants.arm("se_alfar_f_fall_and_die_01");
        ydf = SFSpecialEffectConstants.arm("se_alfar_f_fall_and_die_02");
        ydg = SFSpecialEffectConstants.arm("se_alfar_f_fall_and_die_03");
        ydh = SFSpecialEffectConstants.arm("se_alfar_f_fall_and_die_04");
        ydi = SFSpecialEffectConstants.arm("se_mirdain_m_fall_and_die_01");
        ydj = SFSpecialEffectConstants.arm("se_mirdain_m_fall_and_die_02");
        ydk = SFSpecialEffectConstants.arm("se_mirdain_m_fall_and_die_03");
        ydl = SFSpecialEffectConstants.arm("se_mirdain_m_fall_and_die_04");
        ydm = SFSpecialEffectConstants.arm("se_mirdain_f_fall_and_die_01");
        ydn = SFSpecialEffectConstants.arm("se_mirdain_f_fall_and_die_02");
        ydo = SFSpecialEffectConstants.arm("se_mirdain_f_fall_and_die_03");
        ydp = SFSpecialEffectConstants.arm("se_mirdain_f_fall_and_die_04");
        ydq = SFSpecialEffectConstants.arm("se_mahirim_m_fall_and_die_01");
        ydr = SFSpecialEffectConstants.arm("se_mahirim_m_fall_and_die_02");
        yds = SFSpecialEffectConstants.arm("se_mahirim_m_fall_and_die_03");
        ydt = SFSpecialEffectConstants.arm("se_mahirim_m_fall_and_die_04");
        ydu = SFSpecialEffectConstants.arm("se_mahirim_f_fall_and_die_01");
        ydv = SFSpecialEffectConstants.arm("se_mahirim_f_fall_and_die_02");
        ydw = SFSpecialEffectConstants.arm("se_mahirim_f_fall_and_die_03");
        ydx = SFSpecialEffectConstants.arm("se_mahirim_f_fall_and_die_04");
        ydy = SFSpecialEffectConstants.arm("se_dwarf_m_fall_and_die_01");
        ydz = SFSpecialEffectConstants.arm("se_dwarf_m_fall_and_die_02");
        yea = SFSpecialEffectConstants.arm("se_dwarf_m_fall_and_die_03");
        yeb = SFSpecialEffectConstants.arm("se_dwarf_m_fall_and_die_04");
        yec = SFSpecialEffectConstants.arm("se_dwarf_f_fall_and_die_01");
        yed = SFSpecialEffectConstants.arm("se_dwarf_f_fall_and_die_02");
        yee = SFSpecialEffectConstants.arm("se_dwarf_f_fall_and_die_03");
        yef = SFSpecialEffectConstants.arm("se_dwarf_f_fall_and_die_04");
        yeg = SFSpecialEffectConstants.arm("se_ork_m_fall_and_die_01");
        yeh = SFSpecialEffectConstants.arm("se_ork_m_fall_and_die_02");
        yei = SFSpecialEffectConstants.arm("se_ork_m_fall_and_die_03");
        yej = SFSpecialEffectConstants.arm("se_ork_m_fall_and_die_04");
        yek = SFSpecialEffectConstants.arm("se_ork_f_fall_and_die_01");
        yel = SFSpecialEffectConstants.arm("se_ork_f_fall_and_die_02");
        yem = SFSpecialEffectConstants.arm("se_ork_f_fall_and_die_03");
        yen = SFSpecialEffectConstants.arm("se_ork_f_fall_and_die_04");
        yeo = SFSpecialEffectConstants.arm("se_human_m_fall_and_die_01");
        yep = SFSpecialEffectConstants.arm("se_human_m_fall_and_die_02");
        yeq = SFSpecialEffectConstants.arm("se_human_m_fall_and_die_03");
        yer = SFSpecialEffectConstants.arm("se_human_m_fall_and_die_04");
        yes = SFSpecialEffectConstants.arm("se_human_f_fall_and_die_01");
        yet = SFSpecialEffectConstants.arm("se_human_f_fall_and_die_02");
        yeu = SFSpecialEffectConstants.arm("se_human_f_fall_and_die_03");
        yev = SFSpecialEffectConstants.arm("se_human_f_fall_and_die_04");
        yew = SFSpecialEffectConstants.arm("se_Decapitate");
        yex = SFSpecialEffectConstants.arm("se_Headbash");
        yey = SFSpecialEffectConstants.arm("se_hum_f_die");
        yez = SFSpecialEffectConstants.arm("se_hum_f_gank");
        yfa = SFSpecialEffectConstants.arm("se_hum_m_die");
        yfb = SFSpecialEffectConstants.arm("se_crafting_success");
        yfc = SFSpecialEffectConstants.arm("se_HealingChant01");
        yfd = SFSpecialEffectConstants.arm("se_party_waypoint");
        yfe = SFSpecialEffectConstants.arm("se_party_goto_waypoint");
        yff = SFSpecialEffectConstants.arm("se_pe_invulnerability");
        yfg = SFSpecialEffectConstants.arm("se_player_on_fire");
        yfh = SFSpecialEffectConstants.arm("se_pe_skillup");
        yfi = SFSpecialEffectConstants.arm("se_pe_skillmax");
        yfj = SFSpecialEffectConstants.arm("se_clancity_initiate_deactivation");
        yfk = SFSpecialEffectConstants.arm("se_clancity_initiate_activation");
        yfl = SFSpecialEffectConstants.arm("se_clancity_deactivated");
        yfm = SFSpecialEffectConstants.arm("se_pe_parry_shield");
        yfn = SFSpecialEffectConstants.arm("se_pe_parry_1_hand");
        yfo = SFSpecialEffectConstants.arm("se_pe_parry_2_hand");
        yfp = SFSpecialEffectConstants.arm("se_pe_parry_daggers");
        yfq = SFSpecialEffectConstants.arm("se_pe_parry_halberd");
        yfr = SFSpecialEffectConstants.arm("se_pe_hit_in_back");
        yfs = SFSpecialEffectConstants.arm("se_pe_admin_01");
        yft = SFSpecialEffectConstants.arm("se_pe_gm_01");
        yfu = SFSpecialEffectConstants.arm("se_pe_clan_member");
        yfv = SFSpecialEffectConstants.arm("se_pe_clan_allied");
        yfw = SFSpecialEffectConstants.arm("se_pe_party_member");
        yfx = SFSpecialEffectConstants.arm("se_clancity_entrance_door_move");
        yfy = SFSpecialEffectConstants.arm("se_player_house_door_open");
        yfz = SFSpecialEffectConstants.arm("se_player_house_door_close");
        ygb = SFSpecialEffectConstants.arm("se_teleporter_placement");
        ygc = SFSpecialEffectConstants.arm("se_teleporter_destruction");
        yga = SFSpecialEffectConstants.arm("se_player_house_extension_placement");
        ygd = SFSpecialEffectConstants.arm("se_pe_backpack_small");
        yge = SFSpecialEffectConstants.arm("se_pe_backpack_big");
        ygf = SFSpecialEffectConstants.arm("se_gmbl_slotmachine_start");
        ygg = SFSpecialEffectConstants.arm("se_gmbl_slotmachine_win");
        ygh = SFSpecialEffectConstants.arm("se_gmbl_slotmachine_ding_1");
        ygi = SFSpecialEffectConstants.arm("se_gmbl_slotmachine_ding_2");
        ygj = SFSpecialEffectConstants.arm("se_gmbl_slotmachine_ding_3");
        ygk = SFSpecialEffectConstants.arm("se_fs_explode");
        ygl = SFSpecialEffectConstants.arm("se_fs_damaged_to_invuln");
        ygm = SFSpecialEffectConstants.arm("se_fs_invuln_to_vuln");
        ygn = SFSpecialEffectConstants.arm("se_pe_bloodcraft_01");
        ygo = SFSpecialEffectConstants.arm("se_pe_bloodcraft_02");
        ygp = SFSpecialEffectConstants.arm("se_pe_bloodcraft_03");
        ygq = SFSpecialEffectConstants.arm("se_pe_bloodcraft_04");
        ygr = SFSpecialEffectConstants.arm("se_pe_shadecraft_01");
        ygs = SFSpecialEffectConstants.arm("se_pe_shadecraft_02");
        ygt = SFSpecialEffectConstants.arm("se_pe_shadecraft_03");
        ygu = SFSpecialEffectConstants.arm("se_pe_shadecraft_04");
        ygv = SFSpecialEffectConstants.arm("se_pe_nonblock_01");
        ygw = SFSpecialEffectConstants.arm("se_pe_nonblock_02");
        ygx = SFSpecialEffectConstants.arm("se_fh_pass_gate_01");
        ygy = SFSpecialEffectConstants.arm("se_fh_start_countdown_01");
        ygz = SFSpecialEffectConstants.arm("se_fh_winner_01");
        yhb = SFSpecialEffectConstants.arm("se_mount_spawn_01");
        yhc = SFSpecialEffectConstants.arm("se_mob_spawn_effect_01");
        yhd = SFSpecialEffectConstants.arm("se_mob_teleport_effect_01");
        yhe = SFSpecialEffectConstants.arm("se_mob_smokebomb_02");
        yhf = SFSpecialEffectConstants.arm("se_mob_smokebomb_01");
        yhg = SFSpecialEffectConstants.arm("se_mob_smokebomb_03");
        yhh = SFSpecialEffectConstants.arm("se_mob_mist_grow_01");
        yhi = SFSpecialEffectConstants.arm("se_golem_rock_explotion_01");
        yhj = SFSpecialEffectConstants.arm("se_mob_levelup_01");
        yhk = SFSpecialEffectConstants.arm("se_burrow_worm_digUp_01");
        yhl = SFSpecialEffectConstants.arm("se_water_splash_big_01");
        yhm = SFSpecialEffectConstants.arm("se_dragon_whirpool");
        yhn = SFSpecialEffectConstants.arm("se_ice_column_01");
        yho = SFSpecialEffectConstants.arm("se_ice_cage_01");
        yhp = SFSpecialEffectConstants.arm("se_ice_cage_02");
        clpq = SFSpecialEffectConstants.arm("se_mob_demon_nova_ring");
        clpr = SFSpecialEffectConstants.arm("se_mob_demon_slam_ring");
        clps = SFSpecialEffectConstants.arm("se_mob_demon_nova_sweep");
        clpt = SFSpecialEffectConstants.arm("se_mob_demon_slam_sweep");
        clpu = SFSpecialEffectConstants.arm("se_mob_demon_leap_ring");
        clpv = SFSpecialEffectConstants.arm("se_mob_demon_roar");
        clpw = SFSpecialEffectConstants.arm("se_mob_demon_slam_impact");
        yha = SFSpecialEffectConstants.arm("se_pe_newbie_protection");
        yhq = SFSpecialEffectConstants.arm("se_depth_charge_small");
        yhr = SFSpecialEffectConstants.arm("se_depth_charge_medium");
        yhs = SFSpecialEffectConstants.arm("se_depth_charge_large");
        yht = SFSpecialEffectConstants.arm("se_duel_countdown_3");
        yhu = SFSpecialEffectConstants.arm("se_duel_countdown_2");
        yhv = SFSpecialEffectConstants.arm("se_duel_countdown_1");
        yhw = SFSpecialEffectConstants.arm("se_duel_player_defeated");
        ceby = SFSpecialEffectConstants.arm("se_pe_quest_icon_01");
        ccco = SFSpecialEffectConstants.arm("se_pe_quest_turnin_icon");
        yck = new int[]{ycy, ycz};
        ycl = new int[]{yda, ydb, ydc, ydd};
        ycm = new int[]{yde, ydf, ydg, ydh};
        yco = new int[]{yes, yet, yeu, yev};
        ycn = new int[]{yeo, yep, yeq, yer};
        ycp = new int[]{yeg, yeh, yei, yej};
        ycq = new int[]{yek, yel, yem, yen};
        ycs = new int[]{yec, yed, yee, yef};
        ycr = new int[]{ydy, ydz, yea, yeb};
        ycu = new int[]{ydu, ydv, ydw, ydx};
        yct = new int[]{ydq, ydr, yds, ydt};
        ycw = new int[]{ydm, ydn, ydo, ydp};
        ycv = new int[]{ydi, ydj, ydk, ydl};
    }

    private static int arm(String string) {
        assert (string != null);
        int n = SFSpecialEffectConstants.ago(string);
        if (n <= 0) {
            nhv.aav(5, "SFSpecialEffectConstants", "getType() SpecialEffectName '" + string + "' is invalid.");
            assert (false);
            return -1;
        }
        return n;
    }

    public static int arn(String string) {
        String string2 = SFResourceConstants.apw(string);
        String string3 = String.format("%s%s", xwk, string2);
        return SFSpecialEffectConstants.ago(string3);
    }

    public static int aro(String string) {
        String string2 = SFResourceConstants.apw(string);
        String string3 = String.format("%s%s", xwl, string2);
        return SFSpecialEffectConstants.ago(string3);
    }

    static {
        ycx = true;
    }
}

