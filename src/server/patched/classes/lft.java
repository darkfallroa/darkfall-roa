// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.interaction.quest.utils.QuestMarkerTypes;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;

public class lft {
    public static int kXQ;
    public static int kXR;
    public static int kXS;
    public static int kXT;
    public static int kXU;
    public static int kXV;
    public static int kXW;
    public static int kXX;
    public static int kXY;
    public static int kXZ;
    public static int kYa;
    public static int kYb;
    public static int kYc;
    public static int kYd;
    public static int kYe;
    public static int kYf;
    public static int kYg;
    public static int kYh;
    public static int kYi;
    public static int kYj;
    public static int kYk;
    public static int kYl;
    public static int kYm;
    public static int kYn;
    public static int kYo;
    public static int kYp;
    public static int kYq;
    public static int kYr;
    public static int kYs;
    public static int kYt;
    public static int kYu;
    public static int kYv;
    public static int kYw;
    public static int kYx;
    public static int kYy;
    public static int kYz;
    public static int kYA;
    public static int kYB;
    public static int kYC;
    public static int kYD;
    public static int kYE;
    public static int kYF;
    public static int kYG;
    public static int kYH;
    public static int kYI;
    public static int kYJ;
    public static int kYK;
    public static int kYL;
    public static int kYM;
    public static int kYN;
    public static int kYO;
    public static int kYP;
    public static int kYQ;
    public static int kYR;
    public static int kYS;
    public static int kYT;
    public static int kYU;
    public static int kYV;
    public static int kYW;
    public static int kYX;
    public static int kYY;
    public static int kYZ;
    public static int kZa;
    public static int kZb;
    public static int kZc;
    public static int kZd;
    public static int kZe;
    public static int kZf;
    public static int kZg;
    public static int kZh;
    public static int kZi;
    public static int kZj;
    public static int kZk;
    public static int kZl;
    public static int kZm;
    public static int kZn;
    public static int kZo;
    public static int kZp;
    public static int kZq;
    public static int kZr;
    public static int kZs;
    public static int kZt;
    public static int kZu;
    public static int kZv;
    public static int kZw;
    public static int kZx;
    public static int kZy;
    public static int kZz;
    public static int kZA;
    public static int kZB;
    public static int kZC;
    public static int kZD;
    public static int kZE;
    public static int kZF;
    public static int kZG;
    public static int kZH;
    public static int kZI;
    public static int kZJ;
    public static int kZK;
    public static int kZL;
    public static int kZM;
    public static int kZN;
    public static int kZO;
    public static int kZP;
    public static int kZQ;
    public static int kZR;
    public static int kZS;
    public static int kZT;
    public static int kZU;
    public static int kZV;
    public static int kZW;
    public static int kZX;
    public static int kZY;
    public static int kZZ;
    public static int laa;
    public static int lab;
    public static int lac;
    public static int lad;
    public static int lae;
    public static int laf;
    public static int lag;
    public static int lah;
    public static int lai;
    public static int laj;
    public static int lak;
    public static int lal;
    public static int lam;
    public static int lan;
    public static int lao;
    public static int lap;
    public static int laq;
    public static int lar;
    public static int las;
    public static int lat;
    public static int lau;
    public static int lav;
    public static int law;
    public static int lax;
    public static int lay;
    public static int laz;
    public static int laA;
    public static int laB;
    public static int laC;
    public static int laD;
    public static int laE;
    public static int laF;
    public static int laG;
    public static int laH;
    public static int laI;
    public static int laJ;
    public static int laK;
    public static int laL;
    public static int laM;
    public static int laN;
    public static int laO;
    public static int laP;
    public static int laQ;
    public static int laR;
    public static int laS;
    public static int laT;
    public static int laU;
    public static int laV;
    public static int laW;
    public static int laX;
    public static int laY;
    public static int laZ;
    public static int lba;
    public static int lbb;
    public static int lbc;
    public static int lKw;
    public static int lKx;
    public static int lbd;
    public static int lbe;
    public static int lbf;
    public static int lbg;
    public static int lbh;
    public static int lbi;
    public static int lKy;
    public static int lbj;
    public static int lbk;
    public static int lbl;
    public static int lbm;
    public static int lbn;
    public static int lbo;
    public static int lbp;
    public static int lbq;
    public static int lbr;
    public static int lbs;
    public static int lbt;
    public static int lbu;
    public static int lbv;
    public static int lbw;
    public static int lbx;
    public static int lby;
    public static int lbz;
    public static int lbA;
    public static int lbB;
    public static int lbC;
    public static int lbD;
    public static int lbE;
    public static int lbF;
    public static int lbG;
    public static int lbH;
    public static int lbI;
    public static int lbJ;
    public static int lbK;
    public static int lbL;
    public static int lbM;
    public static int lbN;
    public static int lbO;
    public static int lbP;
    public static int lbQ;
    public static int lbR;
    public static int lbS;
    public static int lbT;
    public static int lbU;
    public static int lbV;
    public static int lbW;
    public static int lbX;
    public static int lbY;
    public static int lbZ;
    public static int lca;
    public static int lcb;
    public static int lcc;
    public static int lcd;
    public static int lce;
    public static int lcf;
    public static int lcg;
    public static int lch;
    public static int lci;
    public static int lcj;
    public static int lck;
    public static int lcl;
    public static int lcm;
    public static int lcn;
    public static int lco;
    public static int lcp;
    public static int lcq;
    public static int lcr;
    public static int lcs;
    public static int lct;
    public static int lcu;
    public static int lcv;
    public static int lcw;
    public static int lcx;
    public static int lcy;
    public static int lcz;
    public static int lcA;
    public static int lcB;
    public static int lcC;
    public static int lcD;
    public static int lcE;
    public static int lcF;
    public static int lcG;
    public static int lcH;
    public static int lcI;
    public static int lcJ;
    public static int lcK;
    public static int lcL;
    public static int lcM;
    public static int lcN;
    public static int lcO;
    public static int lcP;
    public static int lcQ;
    public static int lcR;
    public static int lcS;
    public static int lcT;
    public static int lcU;
    public static int lcV;
    public static int lcW;
    public static int lcX;
    public static int lcY;
    public static int lcZ;
    public static int lda;
    public static int ldb;
    public static int ldc;
    public static int ldd;
    public static int lde;
    public static int ldf;
    public static int ldg;
    public static int ldh;
    public static int ldi;
    public static int ldj;
    public static int ldk;
    public static int ldl;
    public static int ldm;
    public static int ldn;
    public static int ldo;
    public static int ldp;
    public static int ldq;
    public static int ldr;
    public static int lds;
    public static int ldt;
    public static int ldu;
    public static int ldv;
    public static int ldw;
    public static int ldx;
    public static int ldy;
    public static int ldz;
    public static int ldA;
    public static int ldB;
    public static int ldC;
    public static int ldD;
    public static int ldE;
    public static int ldF;
    public static int ldG;
    public static int ldH;
    public static int ldI;
    public static int ldJ;
    public static int ldK;
    public static int ldL;
    public static int ldM;
    public static int ldN;
    public static int ldO;
    public static int ldP;
    public static int ldQ;
    public static int ldR;
    public static int ldS;
    public static int ldT;
    public static int ldU;
    public static int ldV;
    public static int ldW;
    public static int ldX;
    public static int ldY;
    public static int ldZ;
    public static int lea;
    public static int leb;
    public static int lec;
    public static int led;
    public static int lee;
    public static int lef;
    public static int leg;
    public static int leh;
    public static int lei;
    public static int lej;
    public static int lek;
    public static int lel;
    public static int lem;
    public static int len;
    public static int leo;
    public static int lep;
    public static int leq;
    public static int ler;
    public static int les;
    public static int let;
    public static int leu;
    public static int lev;
    public static int lew;
    public static int lex;
    public static int ley;
    public static int lez;
    public static int leA;
    public static int leB;
    public static int leC;
    public static int leD;
    public static int leE;
    public static int leF;
    public static int leG;
    public static int leH;
    public static int leI;
    public static int leJ;
    public static int leK;
    public static int leL;
    public static int leM;
    public static int leN;
    public static int leO;
    public static int leP;
    public static int leQ;
    public static int leR;
    public static int leS;
    public static int leT;
    public static int leU;
    public static int leV;
    public static int leW;
    public static int leX;
    public static int leY;
    public static int leZ;
    public static int lfa;
    public static int lfb;
    public static int lfc;
    public static int lfd;
    public static int lfe;
    public static int lff;
    public static int lfg;
    public static int lfh;
    public static int lfi;
    public static int lfj;
    public static int lfk;
    public static int lfl;
    public static int lfm;
    public static int lfn;
    public static int lfo;
    public static int lfp;
    public static int lfq;
    public static int lfr;
    public static int lfs;
    public static int lft;
    public static int lfu;
    public static int lfv;
    public static int lfw;
    public static int lfx;
    public static int lfy;
    public static int lfz;
    public static int lfA;
    public static int lfB;
    public static int lfC;
    public static int lfD;
    public static int lfE;
    public static int lfF;
    public static int lfG;
    public static int lfH;
    public static int lfI;
    public static int lfJ;
    public static int lfK;
    public static int lfL;
    public static int lfM;
    public static int lfN;
    public static int lfO;
    public static int lfP;
    public static int lfQ;
    public static int lfR;
    public static int lfS;
    public static int lfT;
    public static int lfU;
    public static int lfV;
    public static int lfW;
    public static int lfX;
    public static int lfY;
    public static int lfZ;
    public static int lga;
    public static int lgb;
    public static int lgc;
    public static int lgd;
    public static int lge;
    public static int lgf;
    public static int lgg;
    public static int lgh;
    public static int lgi;
    public static int lgj;
    public static int lgk;
    public static int lgl;
    public static int lgm;
    public static int lgn;
    public static int lgo;
    public static int lgp;
    public static int lgq;
    public static int lgr;
    public static int lgs;
    public static int lgt;
    public static int lgu;
    public static int lgv;
    public static int lgw;
    public static int lgx;
    public static int lgy;
    public static int lgz;
    public static int lgA;
    public static int lgB;
    public static int lgC;
    public static int lgD;
    public static int lgE;
    public static int lgF;
    public static int lgG;
    public static int lgH;
    public static int lgI;
    public static int lgJ;
    public static int lgK;
    public static int lgL;
    public static int lgM;
    public static int lgN;
    public static int lgO;
    public static int lgP;
    public static int lgQ;
    public static int lgR;
    public static int lgS;
    public static int lgT;
    public static int lgU;
    public static int lgV;
    public static int lgW;
    public static int lgX;
    public static final String lgY = "inv_default.xml";
    public static final String lgZ = "animations";
    public static final String lha = "animations/";
    public static final String lhb = "r_Figurine ";
    public static final String lhc = "inv_";
    public static final String lhd = ".xml";
    public static final String lhe = " Base";
    private static final String lhf = "AquaticMonsterStateManager.xml";
    private static final String lhg = "BoatStateManager.xml";
    private static final String lhh = "FlyingMonsterStateManager.xml";
    private static final String lhi = "GroundedMonsterStateManager.xml";
    private static final String lhj = "MountStateManager.xml";
    private static final String lhk = "PlayerStateManager.xml";
    private static final String lhl = "WarhulkStateManager.xml";
    public static final String lhm = "r_";
    public static final int lhn;
    public static final float lho = 200.0f;
    public static final float lhp = 2.0f;
    public static final float lhq = 80.0f;
    public static final float lhr = 1.0f;
    public static final int lhs = 1;
    private static int[] lht;
    public static Map lhu;
    public static Map lhv;
    public static List lhw;
    public static List lhx;
    private static final Map lhy;
    private static dux ResourceTree;
    private static final boolean lhz = false;

    private lft() {
    }

    public static final void iu() {
        Object object;
        block9: {
            Object object2;
            kXQ = lft.rt("r_Titles");
            kXR = lft.rt("r_Exterior Objects");
            kXS = lft.rt("r_Interior Objects");
            kXT = lft.rt("r_Aquatic Monsters");
            kXU = lft.rt("r_Corpses");
            kXV = lft.rt("r_Dragons");
            kXW = lft.rt("r_Fauna");
            kXX = lft.rt("r_Flying Monsters");
            kXY = lft.rt("r_Gankable Player");
            kXZ = lft.rt("r_Gankables");
            kYa = lft.rt("r_Grounded Monsters");
            kYb = lft.rt("r_Living Creatures");
            kYc = lft.rt("r_Monster Corpse");
            kYd = lft.rt("r_Monsters");
            kYe = lft.rt("r_Mounts");
            kYf = lft.rt("r_Player Corpse");
            kYg = lft.rt("r_Player Races");
            kYh = lft.rt("r_Water Dwellers");
            kYi = lft.rt("r_Water Floaters");
            kYj = lft.rt("r_Svartdvergir Doombringer");
            kYE = lft.rt("r_Humanoids");
            kYk = lft.rt("r_Wildlife");
            kYl = lft.rt("r_Wildlife Small");
            kYm = lft.rt("r_Destroyable Monster Structures");
            kYn = lft.rt("r_Animals");
            kYo = lft.rt("r_Stone Golems");
            kYp = lft.rt("r_Ice Golems");
            kYq = lft.rt("r_Stone Golem Rock");
            kYr = lft.rt("r_Ice Golem Cage");
            kYs = lft.rt("r_Ice Golem Platform");
            kYt = lft.rt("r_Burrow Worm");
            kYu = lft.rt("r_Gorra Dar");
            kYv = lft.rt("r_Gorra Slave");
            kYw = lft.rt("r_Dragon Ice");
            kYx = lft.rt("r_Dragon Fire");
            kYy = lft.rt("r_Hags");
            kYz = lft.rt("r_Shades");
            kYA = lft.rt("r_Ghosts");
            kYB = lft.rt("r_Demon");
            kYC = lft.rt("r_Demon Stone");
            kYD = lft.rt("r_Menhirs");
            kYF = lft.rt("r_Alfar");
            kYG = lft.rt("r_Dwarves");
            kYH = lft.rt("r_Humans");
            kYI = lft.rt("r_Mahirim");
            kYJ = lft.rt("r_Mirdain");
            kYK = lft.rt("r_Orks");
            kYL = lft.rt("r_Alfar Female");
            kYM = lft.rt("r_Alfar Male");
            kYN = lft.rt("r_Dwarf Female");
            kYO = lft.rt("r_Dwarf Male");
            kYP = lft.rt("r_Human Female");
            kYQ = lft.rt("r_Human Male");
            kYR = lft.rt("r_Mahirim Female");
            kYS = lft.rt("r_Mahirim Male");
            kYT = lft.rt("r_Mirdain Female");
            kYU = lft.rt("r_Mirdain Male");
            kYV = lft.rt("r_Ork Female");
            kYW = lft.rt("r_Ork Male");
            kYX = lft.rt("r_NPC");
            kYY = lft.rt("r_NPC Alfars");
            kYZ = lft.rt("r_NPC Dwarves");
            kZa = lft.rt("r_NPC Humans");
            kZb = lft.rt("r_NPC Mahirims");
            kZc = lft.rt("r_NPC Mirdains");
            kZd = lft.rt("r_NPC Orks");
            kZe = lft.rt("r_Axes");
            kZf = lft.rt("r_Bows");
            kZg = lft.rt("r_Clubs");
            kZh = lft.rt("r_Greataxes");
            kZi = lft.rt("r_Greatclubs");
            kZj = lft.rt("r_Greatswords");
            kZk = lft.rt("r_Grenades");
            kZl = lft.rt("r_Knives");
            kZm = lft.rt("r_Magic Staffs");
            kZn = lft.rt("r_Melee Weapons");
            kZo = lft.rt("r_Natural Magic Staffs");
            kZp = lft.rt("r_Natural Melee Weapons");
            kZq = lft.rt("r_Natural Ranged Weapons");
            kZr = lft.rt("r_Natural Weapons");
            kZs = lft.rt("r_Polearms");
            kZt = lft.rt("r_Sithras");
            kZu = lft.rt("r_Swords");
            kZv = lft.rt("r_Throwable Weapons");
            kZw = lft.rt("r_Weapons");
            kZx = lft.rt("r_Siege Weapons");
            kZy = lft.rt("r_Default Axes");
            kZz = lft.rt("r_Default Bows");
            kZA = lft.rt("r_Default Clubs");
            kZB = lft.rt("r_Default Greataxes");
            kZC = lft.rt("r_Default Greatclubs");
            kZD = lft.rt("r_Default Greatswords");
            kZE = lft.rt("r_Default Knives Parent");
            kZF = lft.rt("r_Default Magic Staffs");
            kZG = lft.rt("r_Default Polearms");
            kZH = lft.rt("r_Default Swords");
            kZI = lft.rt("r_Aldermoon");
            kZJ = lft.rt("r_Dawnstaff");
            kZK = lft.rt("r_Jadetalons");
            kZL = lft.rt("r_Leafblade");
            kZM = lft.rt("r_Redreach");
            kZN = lft.rt("r_Rustbeard");
            kZO = lft.rt("r_Shearsword");
            kZP = lft.rt("r_Stormsong");
            kZQ = lft.rt("r_Wormtooth");
            kZR = lft.rt("r_Conscript Bow");
            kZS = lft.rt("r_Ammo");
            kZT = lft.rt("r_Apparel");
            kZU = lft.rt("r_Armor");
            kZV = lft.rt("r_Robes");
            kZW = lft.rt("r_Armor Infernal");
            kZX = lft.rt("r_Armor Monsters");
            kZY = lft.rt("r_Arrow AntiTank");
            kZZ = lft.rt("r_Black Powder");
            laa = lft.rt("r_Arrows");
            lab = lft.rt("r_Beards");
            lac = lft.rt("r_Bushes");
            lad = lft.rt("r_Chests");
            lae = lft.rt("r_Dynamic Chests");
            laf = lft.rt("r_Dynamic Loot");
            lag = lft.rt("r_Chaos Chest");
            lah = lft.rt("r_Clothing");
            lai = lft.rt("r_Clothing Monsters");
            laj = lft.rt("r_Containers");
            lak = lft.rt("r_Drink");
            lal = lft.rt("r_Ear Accessories");
            lam = lft.rt("r_Elixirs");
            lan = lft.rt("r_Enchantment Station");
            lao = lft.rt("r_Facial Variations");
            lap = lft.rt("r_Fish");
            laq = lft.rt("r_Flora");
            lar = lft.rt("r_Food");
            las = lft.rt("r_Gold");
            lat = lft.rt("r_Hair");
            lau = lft.rt("r_Items");
            lav = lft.rt("r_Keys");
            law = lft.rt("r_Materials");
            lax = lft.rt("r_Mustaches");
            lay = lft.rt("r_Natural Ammo");
            laz = lft.rt("r_Portals");
            laA = lft.rt("r_Potions");
            laB = lft.rt("r_Props");
            laC = lft.rt("r_Terrain");
            lbo = lft.rt("r_Generic Prop");
            laD = lft.rt("r_Quest Items");
            laE = lft.rt("r_Quest Random Reward");
            laF = lft.rt("r_Repair Shard");
            laG = lft.rt("r_Shields");
            laH = lft.rt("r_Skin Rare");
            laI = lft.rt("r_Skin Regular");
            laJ = lft.rt("r_Skinning Items");
            laK = lft.rt("r_Test Resources");
            laL = lft.rt("r_Trees");
            laM = lft.rt("r_Tusks");
            laN = lft.rt("r_Vehicles");
            laO = lft.rt("r_Visual Features");
            laP = lft.rt("r_Workstations");
            laQ = lft.rt("r_Dynamic Workstations");
            laR = lft.rt("r_Treasure Map Items");
            laS = lft.rt("r_Treasure Map Item");
            laT = lft.rt("r_Small Treasure Map Item");
            laU = lft.rt("r_Large Treasure Map Item");
            laV = lft.rt("r_Deployable Strongboxes");
            laW = lft.rt("r_Deployable Personal Strongbox");
            laX = lft.rt("r_Deployable Party Strongbox");
            laY = lft.rt("r_Deployable Clan Strongbox");
            lbb = lft.rt("r_Deployable Ship Strongbox");
            lbc = lft.rt("r_Deployable Ship Clan Strongbox");
            lKw = lft.rt("r_Deployable Depth Charger");
            lKx = lft.rt("r_PrayAltar");
            lbd = lft.rt("r_Deployable Personal Strongbox Item");
            lbe = lft.rt("r_Deployable Party Strongbox Item");
            lbf = lft.rt("r_Deployable Clan Strongbox Item");
            lbh = lft.rt("r_Deployable Ship Strongbox Item");
            lbi = lft.rt("r_Deployable Ship Clan Strongbox Item");
            lbg = lft.rt("r_Deployable Ship Fishbox Item");
            lKy = lft.rt("r_Deployable Depth Charger Item");
            lbj = lft.rt("r_Deployable Lootable Personal StrongBox");
            lbk = lft.rt("r_Deployable Lootable Party StrongBox");
            lbl = lft.rt("r_Deployable Lootable Clan StrongBox");
            laZ = lft.rt("r_Deployable Ship FishBox");
            lba = lft.rt("r_Deployable Ship FishNet");
            lbm = lft.rt("r_Deployable Lootable Ship StrongBox");
            lbn = lft.rt("r_Deployable Lootable Ship Clan StrongBox");
            lbp = lft.rt("r_Ladders");
            lbq = lft.rt("r_Elevator");
            lbr = lft.rt("r_Quest Factions");
            lbs = lft.rt("r_Annotation Markers");
            lbt = lft.rt("r_Bindstone Markers");
            lbu = lft.rt("r_Conquest Markers");
            lbv = lft.rt("r_Marker Party Player");
            lbw = lft.rt("r_Marker Party Waypoint");
            lbx = lft.rt("r_Quest Markers");
            lby = lft.rt("r_City Markers");
            lbz = lft.rt("r_Clan Member Markers");
            lbA = lft.rt("r_Housing Markers");
            lbB = lft.rt("r_Control Point Markers");
            lbC = lft.rt("r_Traderoute Markers");
            lbD = lft.rt("r_Fortress Markers");
            lbE = lft.rt("r_Player Markers");
            lbF = lft.rt("r_Siege Bindstone Markers");
            lbG = lft.rt("r_Player Deployed Objects Markers");
            lbH = lft.rt("r_Fun Flag Markers");
            lbI = lft.rt("r_Marker Fun Flag Start");
            lbJ = lft.rt("r_Marker Fun Flag End");
            lbK = lft.rt("r_Marker Fun Flag Middle");
            lbL = lft.rt("r_Marker Party Player");
            lbM = lft.rt("r_Marker Party Waypoint");
            lbN = lft.rt("r_Marker Rabbit");
            lbO = lft.rt("r_Marker Vendor");
            lbP = lft.rt("r_Marker Player Dead");
            lbQ = lft.rt("r_Marker City Defend");
            lbR = lft.rt("r_Marker City Attack");
            lbS = lft.rt("r_Marker Clan City");
            lbT = lft.rt("r_Marker Clan Hamlet");
            lbU = lft.rt("r_Village Control Point Marker");
            lbV = lft.rt("r_Sea Fortress Marker");
            lbW = lft.rt("r_Siege Bindstone Marker");
            lbX = lft.rt("r_Marker Bindstone");
            lbY = lft.rt("r_Marker Greaterstone");
            lbZ = lft.rt("r_Marker Chaosstone");
            lca = lft.rt("r_Marker Clan Member");
            lcb = lft.rt("r_Traderoute Start Marker");
            lcc = lft.rt("r_Traderoute Start Marker");
            lcd = lft.rt("r_Marker Deliver");
            lce = lft.rt("r_Marker Gather");
            lcf = lft.rt("r_Marker Kill");
            lcg = lft.rt("r_Marker Reward");
            lch = lft.rt("r_Marker Talk");
            lci = lft.rt("r_Marker Use Skill");
            lcj = lft.rt("r_Marker Search");
            lck = lft.rt("r_Fishing Pole");
            lcl = lft.rt("r_Mortar and Pestle");
            lcm = lft.rt("r_Pickaxe");
            lcn = lft.rt("r_Repair Tools");
            lco = lft.rt("r_Sickle");
            lcp = lft.rt("r_Skinner");
            lcq = lft.rt("r_Tamers Whistle");
            lcr = lft.rt("r_Tools");
            lcs = lft.rt("r_Wood Axe");
            lct = lft.rt("r_Shovel");
            lcu = lft.rt("r_Accessories");
            lcv = lft.rt("r_Earrings");
            lcw = lft.rt("r_Necklaces");
            lcx = lft.rt("r_Rings");
            lcy = lft.rt("r_Sack");
            lcz = lft.rt("r_GenericSFX");
            lcA = lft.rt("r_Bindstones");
            lcB = lft.rt("r_Bindstone Bind");
            lcC = lft.rt("r_Bindstone Chaos");
            lcD = lft.rt("r_Clanstones");
            lcE = lft.rt("r_Clanstone City");
            lcF = lft.rt("r_Clanstone Hamlet");
            lcG = lft.rt("r_Bindstone Greater");
            lcH = lft.rt("r_Bindstone Greater Alfar");
            lcI = lft.rt("r_Bindstone Greater Dwarf");
            lcJ = lft.rt("r_Bindstone Greater Human");
            lcK = lft.rt("r_Bindstone Greater Mahirim");
            lcL = lft.rt("r_Bindstone Greater Mirdain");
            lcM = lft.rt("r_Bindstone Greater Ork");
            lcN = lft.rt("r_Figurines");
            lcO = lft.rt("r_Figurines Boats");
            lcP = lft.rt("r_Figurines Guns");
            lcQ = lft.rt("r_Figurines Mounts");
            lcR = lft.rt("r_Figurines Warhulks");
            lcS = lft.rt("r_Artillery");
            lcT = lft.rt("r_Bank");
            lcU = lft.rt("r_Ship Fishnet");
            lcV = lft.rt("r_Buildings");
            lcW = lft.rt("r_Cannons");
            lcX = lft.rt("r_Clan Stationary Guns");
            lcY = lft.rt("r_Land Vehicles");
            lcZ = lft.rt("r_Funhulks");
            lda = lft.rt("r_Mailbox");
            ldb = lft.rt("r_Ships Helm");
            ldc = lft.rt("r_Stationary Guns");
            ldd = lft.rt("r_Steering Wheels");
            lde = lft.rt("r_Structures");
            ldf = lft.rt("r_Trader");
            ldg = lft.rt("r_Warhulk Cannons");
            ldh = lft.rt("r_Funhulk Cannons");
            ldi = lft.rt("r_Water Vessels");
            ldj = lft.rt("r_Clan Teleportation Chambers");
            ldl = lft.rt("r_Clan Teleportation Chamber Entrance Building");
            ldo = lft.rt("r_Clan Teleportation Chamber Entrance");
            ldk = lft.rt("r_Clan Teleportation Chamber Entrances");
            ldm = lft.rt("r_Clan Teleportation Chamber Entrance Building u1");
            ldp = lft.rt("r_Clan Teleportation Chamber Entrance u1");
            ldn = lft.rt("r_Clan Teleportation Chamber Entrance Building u2");
            ldq = lft.rt("r_Clan Teleportation Chamber Entrance u2");
            ldr = lft.rt("r_Clan Teleportation Chamber Exit");
            lds = lft.rt("r_Portal Shard");
            ldt = lft.rt("r_Clan Wall Entrance Human");
            ldu = lft.rt("r_Clan Wall Entrance Human d1");
            ldv = lft.rt("r_Clan Wall Entrance Human d2");
            ldw = lft.rt("r_Clan Wall Entrance Dwarf");
            ldx = lft.rt("r_Clan Wall Entrance Dwarf d1");
            ldy = lft.rt("r_Clan Wall Entrance Dwarf d2");
            ldz = lft.rt("r_Clan Wall Entrance Ork");
            ldA = lft.rt("r_Clan Wall Entrance Ork d1");
            ldB = lft.rt("r_Clan Wall Entrance Ork d2");
            ldC = lft.rt("r_Clan Wall Entrance Mahirim");
            ldD = lft.rt("r_Clan Wall Entrance Mahirim d1");
            ldE = lft.rt("r_Clan Wall Entrance Mahirim d2");
            ldF = lft.rt("r_Clan Wall Entrance Alfar");
            ldG = lft.rt("r_Clan Wall Entrance Alfar d1");
            ldH = lft.rt("r_Clan Wall Entrance Alfar d2");
            ldI = lft.rt("r_Clan Wall Entrance Mirdain");
            ldJ = lft.rt("r_Clan Wall Entrance Mirdain d1");
            ldK = lft.rt("r_Clan Wall Entrance Mirdain d2");
            ldL = lft.rt("r_Clan Gate");
            ldM = lft.rt("r_Mortar");
            ldN = lft.rt("r_Mortar Base");
            ldO = lft.rt("r_Dragon Cannon");
            ldP = lft.rt("r_Dragon Cannon Base");
            ldQ = lft.rt("r_Cannon Headshot");
            ldR = lft.rt("r_Cannon Headshot Base");
            ldS = lft.rt("r_Stormhammer");
            ldT = lft.rt("r_Vileforge");
            ldU = lft.rt("r_Battle Ark");
            ldV = lft.rt("r_Spider Scarab");
            ldW = lft.rt("r_Raft_01");
            ldX = lft.rt("r_Ship_01");
            ldY = lft.rt("r_Ship_02");
            ldZ = lft.rt("r_Ship_03");
            lea = lft.rt("r_Ship_04");
            leb = lft.rt("r_Ship_05");
            lec = lft.rt("r_Ship_06");
            led = lft.rt("r_Ship_07");
            lee = lft.rt("r_Warship_01");
            lef = lft.rt("r_Warship_02");
            leg = lft.rt("r_Warship_03");
            leh = lft.rt("r_Warship_04");
            lei = lft.rt("r_Small Ship_01");
            lej = lft.rt("r_Medium Ship_01");
            lek = lft.rt("r_Hobgoblin Grunt");
            lel = lft.rt("r_Small Cannon");
            lem = lft.rt("r_Horse");
            len = lft.rt("r_Death Pig");
            leo = lft.rt("r_Eradan");
            lep = lft.rt("r_Garmir");
            leq = lft.rt("r_Shulgan Drake");
            ler = lft.rt("r_Bluetail Runner");
            les = lft.rt("r_Tribeland Bear");
            let = lft.rt("r_Clan Banks");
            leu = lft.rt("r_Clan Bank Storage");
            lev = lft.rt("r_Clan Buildings");
            lew = lft.rt("r_Clan Guardtowers");
            lex = lft.rt("r_Clan Keeps");
            ley = lft.rt("r_Clan Post Offices");
            lez = lft.rt("r_Clan Props");
            leA = lft.rt("r_Clan Resource Spawns");
            leB = lft.rt("r_Clan Structures");
            leC = lft.rt("r_Clan Thaumaturgist");
            leD = lft.rt("r_Clan Walls");
            leE = lft.rt("r_Clan Wonders");
            leF = lft.rt("r_Clan WorkStations");
            leG = lft.rt("r_Clan Spawn Farm");
            leH = lft.rt("r_Clan Spawn Metal_01");
            leI = lft.rt("r_Clan Spawn Metal_02");
            leJ = lft.rt("r_Clan Spawn Metal_03");
            leK = lft.rt("r_Clan Spawn Stone");
            leL = lft.rt("r_Clan Spawn Timber");
            leM = lft.rt("r_Clan Foundry");
            leN = lft.rt("r_Clan Laboratory");
            leO = lft.rt("r_Clan Oven");
            leP = lft.rt("r_Clan Shipyard");
            leQ = lft.rt("r_Clan Smelter");
            leR = lft.rt("r_Clan Smithy");
            leS = lft.rt("r_Clan Smithy u1");
            leT = lft.rt("r_Clan Workbench");
            leU = lft.rt("r_Runestone");
            leV = lft.rt("r_Teleport Rune");
            leW = lft.rt("r_Teleport Runes");
            leX = lft.rt("r_Clan Shard");
            leY = lft.rt("r_Clan Shard Active");
            leZ = lft.rt("r_Clan Shards");
            lfa = lft.rt("r_Dynamic Clan Bindstone Items");
            lfb = lft.rt("r_Dynamic Clan Bindstones");
            lfc = lft.rt("r_Marker Bindstone");
            lfd = lft.rt("r_Marker User Annotation");
            lfe = lft.rt("r_Module Building");
            lff = lft.rt("r_Module Cannon");
            lfg = lft.rt("r_Module Ship");
            lfh = lft.rt("r_Module Warhulk");
            lfi = lft.rt("r_Modules");
            lfj = lft.rt("r_Acid");
            lfk = lft.rt("r_Lava");
            lfl = lft.rt("r_Liquid Planes");
            lfm = lft.rt("r_Swamp");
            lfn = lft.rt("r_Tar");
            lfo = lft.rt("r_Water");
            lfp = lft.rt("r_Ashes");
            lfq = lft.rt("r_Bone");
            lfr = lft.rt("r_Mandrake");
            lfs = lft.rt("r_Nacre");
            lft = lft.rt("r_Resin");
            lfu = lft.rt("r_Sulfur");
            lfv = lft.rt("r_Quest Target Props");
            lfw = lft.rt("r_Herb Spawn Standard");
            lfx = lft.rt("r_Mining Spawn Rock");
            lfy = lft.rt("r_Mining Spawn Metal");
            lfz = lft.rt("r_Logging Spawn Tree");
            lfA = lft.rt("r_Manuals");
            lfB = lft.rt("r_Control Points");
            lfC = lft.rt("r_Player Houses");
            lfD = lft.rt("r_Player House Structures");
            lfE = lft.rt("r_House Deed_01");
            lfF = lft.rt("r_Front Door");
            lfG = lft.rt("r_House Key");
            lfH = lft.rt("r_Deeds");
            lfI = lft.rt("r_Buildables");
            lfJ = lft.rt("r_House Door");
            lfK = lft.rt("r_Player House Resource Spawns");
            lfL = lft.rt("r_Player House Props");
            lfM = lft.rt("r_Player House Banks");
            lfN = lft.rt("r_Player Gambling Structures");
            lfO = lft.rt("r_Player Slot Machine");
            lfP = lft.rt("r_Player Slot Machine_02");
            lfQ = lft.rt("r_Player House Tenant Extensions");
            lfR = lft.rt("r_House Tenant Extension_1");
            lfS = lft.rt("r_House Tenant Extension_2");
            lfT = lft.rt("r_Player House Vendors");
            lfU = lft.rt("r_Player House Markers");
            lfV = lft.rt("r_Player House Marker");
            lfW = lft.rt("r_Flag Tax Paid");
            lfX = lft.rt("r_Flag Tax Unpaid");
            lfY = lft.rt("r_Player House Buildings");
            lfZ = lft.rt("r_Player House Bases");
            lga = lft.rt("r_Player House Extensions");
            lgd = lft.rt("r_House Workstations");
            lge = lft.rt("r_Player House Safe");
            lgf = lft.rt("r_House_01");
            lgg = lft.rt("r_House_02");
            lgh = lft.rt("r_House_03");
            lgi = lft.rt("r_House_04");
            lgj = lft.rt("r_House_01_Base");
            lgk = lft.rt("r_House_02_Base");
            lgl = lft.rt("r_House_03_Base");
            lgm = lft.rt("r_House_04_Base");
            lgn = lft.rt("r_Village Control Point");
            lgo = lft.rt("r_Small Enchantment Station");
            lgs = lft.rt("r_Teleporters");
            lgt = lft.rt("r_Nexus Entrance");
            lgu = lft.rt("r_Nexus Entrance Inactive");
            lgv = lft.rt("r_Nexus Exit");
            lgp = lft.rt("r_Teleporter Items");
            lgq = lft.rt("r_Nexus Entrance Item");
            lgr = lft.rt("r_Nexus Exit Item");
            lgw = lft.rt("r_Teleporter Entrance Items");
            lgx = lft.rt("r_Teleporter Exit Items");
            lgz = lft.rt("r_Teleporter Entrances");
            lgy = lft.rt("r_Teleporter Exits");
            lgA = lft.rt("r_Fun Flags Items");
            lgB = lft.rt("r_Fun Flags");
            lgC = lft.rt("r_Fun Flags Start items");
            lgD = lft.rt("r_Fun Flags End items");
            lgE = lft.rt("r_Fun Flags Middle items");
            lgH = lft.rt("r_Fun Flags Start");
            lgI = lft.rt("r_Fun Flags End");
            lgJ = lft.rt("r_Fun Flags Middle");
            lgF = lft.rt("r_Fun Flag Effects");
            lgG = lft.rt("r_Fun Flag Effect");
            lgK = lft.rt("r_Player Use Flags Items");
            lgL = lft.rt("r_Player Use Flags");
            lgM = lft.rt("r_Guard Towers");
            lgN = lft.rt("r_Fortress");
            lgO = lft.rt("r_Fortress Bases");
            lgP = lft.rt("r_Fortress Mains");
            lgQ = lft.rt("r_Clan Stations");
            lgR = lft.rt("r_Traderoute Structures");
            lgS = lft.rt("r_Traderoute Start Structures");
            lgT = lft.rt("r_Traderoute End Structures");
            lgU = lft.rt("r_Traderoute Start Vendors");
            lgV = lft.rt("r_Traderoute End Vendors");
            lgW = lft.rt("r_Traderoute Items");
            lgX = lft.rt("r_Delete When Possible");
            lht = new int[]{kZI, kZJ, kZK, kZL, kZM, kZN, kZO, kZP, kZQ, kZR};
            Map map2 = kvs.cgz();
            for (int i = 0; i < lht.length; ++i) {
                object = (cex)ResourceTree.pi(lht[i]);
                object2 = new jzy();
                object2.setGUID(SFGUID.DUMMY_GUID);
                ((jzy)((Object)object2)).S(object.getType());
                ((jzy)((Object)object2)).al(20.0f);
                ((jzy)((Object)object2)).setWeight(1.0f);
                map2.put(object.getType(), object2);
            }
            lhu = Collections.unmodifiableMap(map2);
            ery ery2 = new ery();
            try {
                lhv = kvs.cgz();
                object = kvs.cgy();
                object.add(ResourceTree.getName(kYL));
                object.add(ResourceTree.getName(kYM));
                object.add(ResourceTree.getName(kYN));
                object.add(ResourceTree.getName(kYO));
                object.add(ResourceTree.getName(kYP));
                object.add(ResourceTree.getName(kYQ));
                object.add(ResourceTree.getName(kYR));
                object.add(ResourceTree.getName(kYS));
                object.add(ResourceTree.getName(kYT));
                object.add(ResourceTree.getName(kYU));
                object.add(ResourceTree.getName(kYV));
                object.add(ResourceTree.getName(kYW));
                object2 = object.iterator();
                while (object2.hasNext()) {
                    String string = (String)object2.next();
                    Map map3 = ery2.ip(string);
                    assert (map3 != null);
                    lhv.put(ResourceTree.getType(string), map3);
                }
            }
            catch (kfc kfc2) {
                dkh.c((int)5, (String)"SFResourceConstants", (String)"initializeConstants() : Error Parsing BarberResourceMap");
                kfc2.printStackTrace();
                if (s) break block9;
                throw new AssertionError();
            }
        }
        if (lhw.isEmpty()) {
            for (jzy jzy2 : object = igs.iRU) {
                lhw.add(lft.rC((String)((Object)jzy2)));
            }
        }
        if (lhx.isEmpty()) {
            for (jzy jzy2 : object = igs.iRV) {
                lhx.add(lft.rC((String)((Object)jzy2)));
            }
        }
    }

    private static int rt(String string) {
        assert (string != null);
        int n = ResourceTree.getType(string);
        if (n <= 0) {
            return -1;
        }
        return n;
    }

    public static final float jU(float f) {
        if (f <= 1.0f) {
            return f;
        }
        return izc.r((float)(f * 0.1f + (float)Math.random() * f * 0.7f), (float)1.0f, (float)f);
    }

    public static final boolean Jb(int n) {
        return ResourceTree.isDescendant(n, kYb);
    }

    public static final boolean Jc(int n) {
        if (!ResourceTree.isDescendant(n, lau)) {
            return false;
        }
        if (n == las) {
            return false;
        }
        return !lft.Km(n);
    }

    public static final boolean cB(int n, int n2) {
        if (lft.MD(n2)) {
            return lft.Mz(n);
        }
        if (lft.JY(n2)) {
            return lft.My(n);
        }
        if (lft.JX(n2)) {
            return lft.Mx(n);
        }
        return false;
    }

    public static final boolean Mw(int n) {
        return lft.Mx(n) || lft.My(n) || lft.Mz(n);
    }

    private static boolean Mx(int n) {
        if (n == ldX || n == ldW || n == lei) {
            return false;
        }
        return hsj.bvJ().isDescendant(n, ldi);
    }

    public static final boolean My(int n) {
        return n == ldX || n == ldY || n == ldZ || n == lea || n == lej || n == leb || n == lec || n == led;
    }

    public static final boolean Mz(int n) {
        if (!hsj.bvJ().isDescendant(n, ldi)) {
            return false;
        }
        return n == lee || n == lef || n == leg || n == leh || n == ldZ || n == lea || n == leb || n == lec || n == led || n == lej;
    }

    public static final boolean Je(int n) {
        if (ResourceTree.isDescendant(n, lcY)) {
            return true;
        }
        if (ResourceTree.isDescendant(n, kYe)) {
            return true;
        }
        if (ResourceTree.isDescendant(n, ldi)) {
            return true;
        }
        return n == ldb;
    }

    public static final boolean Jf(int n) {
        if (lft.Kg(n)) {
            return false;
        }
        if (ResourceTree.isDescendant(n, kZU)) {
            if (ResourceTree.isDescendant(n, kZX)) {
                return false;
            }
            String string = ResourceTree.getName(n).toLowerCase();
            return string.endsWith("helmet") || string.endsWith("torso");
        }
        if (ResourceTree.isDescendant(n, kZf)) {
            return true;
        }
        if (ResourceTree.isDescendant(n, kZm)) {
            return true;
        }
        if (ResourceTree.isDescendant(n, kZn)) {
            return true;
        }
        if (ResourceTree.isDescendant(n, lcw)) {
            return true;
        }
        if (ResourceTree.isDescendant(n, lcx)) {
            return true;
        }
        return ResourceTree.isDescendant(n, laG);
    }

    public static final boolean cd(int n, int n2) {
        if (n <= 0) {
            return false;
        }
        if (!ResourceTree.isDescendant(n, laA)) {
            return false;
        }
        ltj ltj2 = lft.JF(n);
        if (ltj2 == null) {
            return false;
        }
        dux dux2 = hsj.bvG();
        if (!dux2.contains(n2)) {
            return false;
        }
        int n3 = ltj2.ey().length;
        for (int i = 0; i < n3; ++i) {
            dsy dsy2 = ltj2.ey()[i];
            if (!dux2.isDescendant(n2, dsy2.getType())) continue;
            return true;
        }
        return false;
    }

    public static final boolean Jg(int n) {
        if (ResourceTree.isDescendant(n, kZT)) {
            return true;
        }
        if (ResourceTree.isDescendant(n, kZf)) {
            return true;
        }
        if (ResourceTree.isDescendant(n, kZm)) {
            return true;
        }
        if (ResourceTree.isDescendant(n, kZn)) {
            return true;
        }
        return ResourceTree.isDescendant(n, lcr);
    }

    public static final boolean ce(int n, int n2) {
        ltj ltj2 = lft.JF(n);
        if (ltj2 == null) {
            return false;
        }
        dsy dsy2 = ltj2.js(n2);
        return dsy2 != null;
    }

    public static final boolean Jh(int n) {
        return ResourceTree.isDescendant(n, kZT);
    }

    public static final boolean Ji(int n) {
        if (ResourceTree.isDescendant(n, kZf)) {
            return true;
        }
        if (ResourceTree.isDescendant(n, kZm)) {
            return true;
        }
        if (ResourceTree.isDescendant(n, kZn)) {
            return true;
        }
        return ResourceTree.isDescendant(n, kZr);
    }

    public static final String U(int n, String string) {
        if (n <= 0) {
            return string;
        }
        if (string == null) {
            return "";
        }
        if (string.length() > lhn) {
            if (string.startsWith(lhm)) {
                string = string.substring(lhn, string.length());
            }
            string = string.replace('_', ' ');
        }
        return string;
    }

    public static final void clh() {
        assert (hip.ieO == 12);
        for (ltj ltj2 : hsj.bwg().values()) {
            eme eme2 = (eme)ltj2.js(1328);
            if (eme2 == null) {
                return;
            }
            lhy.put(eme2.getStringValue(), ltj2.getResourceName());
        }
    }

    public static final boolean Jj(int n) {
        String string = ResourceTree.getName(n) + " Key";
        return ResourceTree.getType(string) > 0;
    }

    public static final String Jk(int n) {
        if (!ResourceTree.isDescendant(n, lad)) {
            return null;
        }
        String string = ResourceTree.getName(n).toLowerCase();
        return lhc + string.substring(2, string.length()) + lhd;
    }

    public static final String Jl(int n) {
        if (!ResourceTree.isDescendant(n, laR)) {
            return null;
        }
        String string = ResourceTree.getName(n).toLowerCase();
        return lhc + string.substring(2, string.length()) + lhd;
    }

    public static final int ru(String string) {
        if (string == null) {
            return -1;
        }
        int n = lft.rB(string);
        if (!ResourceTree.isDescendant(n, lad)) {
            return -1;
        }
        return n;
    }

    public static final int Jm(int n) {
        if (n <= 0) {
            return -1;
        }
        dgl dgl2 = (dgl)hsj.bwh().get(n);
        if (dgl2 == null) {
            return 1;
        }
        return dgl2.jW;
    }

    public static final String Jn(int n) {
        cex cex2 = (cex)ResourceTree.pi(n);
        if (cex2 == null) {
            dkh.c((int)5, (String)"SFResourceConstants", (String)("getDisplayName() ResourceType " + n + " is invalid."));
            return null;
        }
        return cex2.KQ().h();
    }

    public static final hbe Jo(int n) {
        cex cex2 = (cex)ResourceTree.pi(n);
        if (cex2 == null) {
            dkh.c((int)5, (String)"SFResourceConstants", (String)("getDisplayNameUtterance() ResourceType " + n + " is invalid."));
            return null;
        }
        return cex2.KQ();
    }

    public static final int Jp(int n) {
        if (ResourceTree.isDescendant(n, lcY)) {
            String string = ResourceTree.getName(n);
            String string2 = lhb + string.substring(2, string.length());
            return ResourceTree.getType(string2);
        }
        if (ResourceTree.isDescendant(n, kYe)) {
            String string = ResourceTree.getName(n);
            String string3 = lhb + string.substring(2, string.length());
            return ResourceTree.getType(string3);
        }
        if (ResourceTree.isDescendant(n, ldi)) {
            String string = ResourceTree.getName(n);
            String string4 = lhb + string.substring(2, string.length());
            return ResourceTree.getType(string4);
        }
        return -1;
    }

    public static String Jq(int n) {
        String string = null;
        if (n == kYL) {
            string = "alfar_f_hands.xml";
        } else if (n == kYM) {
            string = "alfar_m_hands.xml";
        } else if (n == kYN) {
            string = "dwarf_f_hands.xml";
        } else if (n == kYO) {
            string = "dwarf_m_hands.xml";
        } else if (n == kYP) {
            string = "human_f_hands.xml";
        } else if (n == kYQ) {
            string = "human_m_hands.xml";
        } else if (n == kYR) {
            string = "mahirim_f_hands.xml";
        } else if (n == kYS) {
            string = "mahirim_m_hands.xml";
        } else if (n == kYT) {
            string = "mirdain_f_hands.xml";
        } else if (n == kYU) {
            string = "mirdain_m_hands.xml";
        } else if (n == kYV) {
            string = "ork_f_hands.xml";
        } else if (n == kYW) {
            string = "ork_m_hands.xml";
        }
        return string;
    }

    public static final dsy cf(int n, int n2) {
        ltj ltj2 = lft.JF(n);
        if (ltj2 == null) {
            return null;
        }
        dsy dsy2 = ltj2.js(n2);
        if (dsy2 == null) {
            return null;
        }
        return dsy2;
    }

    public static String Jr(int n) {
        dsy dsy2 = lft.cf(n, 1328);
        if (dsy2 == null) {
            return lft.Jn(n);
        }
        if (!(dsy2 instanceof eme)) {
            return lft.Jn(n);
        }
        return ((eme)dsy2).getStringValue();
    }

    public static final float cg(int n, int n2) {
        if (n <= 0) {
            return 0.0f;
        }
        if (n2 <= 0) {
            return 0.0f;
        }
        efr efr2 = (efr)lft.cf(n, n2);
        if (efr2 == null) {
            return 0.0f;
        }
        return efr2.OX();
    }

    public static final String e(int n, int n2, String string) {
        assert (string.endsWith(".dds")) : string;
        String string2 = string.substring(0, string.length() - 5);
        if (!string2.endsWith("_")) {
            if (ResourceTree.isDescendant(n2, kZW)) {
                return string;
            }
            if (ResourceTree.isDescendant(n2, lai)) {
                return string;
            }
            return null;
        }
        if (ResourceTree.isDescendant(n, kYF)) {
            string2 = string2 + "a.dds";
        } else if (ResourceTree.isDescendant(n, kYG)) {
            string2 = string2 + "d.dds";
        } else if (ResourceTree.isDescendant(n, kYH)) {
            string2 = string2 + "h.dds";
        } else if (ResourceTree.isDescendant(n, kYI)) {
            string2 = string2 + "ma.dds";
        } else if (ResourceTree.isDescendant(n, kYJ)) {
            string2 = string2 + "mi.dds";
        } else if (ResourceTree.isDescendant(n, kYK)) {
            string2 = string2 + "o.dds";
        } else {
            return null;
        }
        return string2;
    }

    public static final float Js(int n) {
        if (n <= 0) {
            return 0.0f;
        }
        return lft.cg(n, 352);
    }

    public static final int Jt(int n) {
        if (!ResourceTree.isDescendant(n, lad)) {
            return -1;
        }
        String string = ResourceTree.getName(n) + " Key";
        return ResourceTree.getType(string);
    }

    public static final SFPaperdollConstants$LayerTypes getLayerType(int n) {
        cex cex2 = (cex)ResourceTree.pi(n);
        if (cex2 == null) {
            dkh.c((int)5, (String)"SFResourceConstants", (String)("getLayerType() ListItem is null for resource '" + ResourceTree.getName(n) + "'"));
            return null;
        }
        return cex2.zr();
    }

    public static final int Ju(int n) {
        QuestMarkerTypes questMarkerTypes = QuestMarkerTypes.getValueByOrdinal((int)n);
        if (questMarkerTypes == null) {
            return -1;
        }
        switch (bsd.awJ[questMarkerTypes.ordinal()]) {
            case 1: {
                return lcg;
            }
            case 2: {
                return lch;
            }
            case 3: {
                return lcd;
            }
            case 4: {
                return lcf;
            }
            case 5: {
                return lci;
            }
            case 6: {
                return lce;
            }
            case 7: {
                return lcj;
            }
        }
        return -1;
    }

    public static final String Jv(int n) {
        cex cex2 = (cex)ResourceTree.pi(n);
        if (cex2 == null) {
            return null;
        }
        if (ResourceTree.isDescendant(n, kYb)) {
            return lha + cex2.bv();
        }
        return cex2.bv();
    }

    public static final SFMeshObjectConstants.MeshTypes getMeshType(int n) {
        if (n <= 0) {
            return null;
        }
        if (ResourceTree.isDescendant(n, kXW)) {
            if (ResourceTree.isDescendant(n, kXU)) {
                return SFMeshObjectConstants.MeshTypes.MESH_FOR_STRUCTURE;
            }
            return SFMeshObjectConstants.MeshTypes.MESH_FOR_PLAYER;
        }
        return SFMeshObjectConstants.MeshTypes.MESH_FOR_STRUCTURE;
    }

    public static final String Jw(int n) {
        if (!ResourceTree.isDescendant(n, kYd)) {
            dkh.c((int)5, (String)"SFResourceConstants", (String)("getMonsterInventoryFileName() Resource '" + ResourceTree.getName(n) + "' is not a monster."));
            return null;
        }
        String string = ResourceTree.getName(n).toLowerCase();
        return lhc + string.substring(2, string.length()) + lhd;
    }

    public static final int rv(String string) {
        if (string == null) {
            dkh.c((int)5, (String)"SFResourceConstants", (String)"getTreasureMapResourceType() FileName is null.");
            return -1;
        }
        int n = lft.rB(string);
        if (n <= 0) {
            dkh.c((int)5, (String)"SFResourceConstants", (String)("getTreasureMapResourceType() FileName '" + string + "' is an invalid treasure map inventoryfile."));
            return -1;
        }
        if (!ResourceTree.isDescendant(n, laR)) {
            dkh.c((int)5, (String)"SFResourceConstants", (String)("getTreasureMapResourceType() Resource '" + ResourceTree.getName(n) + "' is not a treasure map item."));
            return -1;
        }
        return n;
    }

    public static final int rw(String string) {
        if (string == null) {
            dkh.c((int)5, (String)"SFResourceConstants", (String)"getMonsterResourceType() FileName is null.");
            return -1;
        }
        int n = lft.rB(string);
        if (n <= 0) {
            dkh.c((int)5, (String)"SFResourceConstants", (String)("getMonsterResourceType() FileName '" + string + "' is an invalid monster inventoryfile."));
            return -1;
        }
        if (!ResourceTree.isDescendant(n, kYd)) {
            dkh.c((int)5, (String)"SFResourceConstants", (String)("getMonsterResourceType() Resource '" + ResourceTree.getName(n) + "' is not a monster."));
            return -1;
        }
        return n;
    }

    public static final String Jx(int n) {
        if (ResourceTree.isDescendant(n, ldi)) {
            return lhg;
        }
        if (ResourceTree.isDescendant(n, kXT)) {
            return lhf;
        }
        if (ResourceTree.isDescendant(n, kXX)) {
            return lhh;
        }
        if (ResourceTree.isDescendant(n, kYa)) {
            return lhi;
        }
        if (ResourceTree.isDescendant(n, kYe)) {
            return lhj;
        }
        if (ResourceTree.isDescendant(n, kYg)) {
            return lhk;
        }
        if (ResourceTree.isDescendant(n, lcY)) {
            return lhl;
        }
        return null;
    }

    public static final int Jy(int n) {
        if (n <= 0) {
            return -1;
        }
        if (ResourceTree.isDescendant(n, kYL)) {
            return 0;
        }
        if (ResourceTree.isDescendant(n, kYM)) {
            return 1;
        }
        if (ResourceTree.isDescendant(n, kYN)) {
            return 2;
        }
        if (ResourceTree.isDescendant(n, kYO)) {
            return 3;
        }
        if (ResourceTree.isDescendant(n, kYP)) {
            return 4;
        }
        if (ResourceTree.isDescendant(n, kYQ)) {
            return 5;
        }
        if (ResourceTree.isDescendant(n, kYR)) {
            return 6;
        }
        if (ResourceTree.isDescendant(n, kYS)) {
            return 7;
        }
        if (ResourceTree.isDescendant(n, kYT)) {
            return 8;
        }
        if (ResourceTree.isDescendant(n, kYU)) {
            return 9;
        }
        if (ResourceTree.isDescendant(n, kYV)) {
            return 10;
        }
        if (ResourceTree.isDescendant(n, kYW)) {
            return 11;
        }
        if (ResourceTree.isDescendant(n, kYY)) {
            return 12;
        }
        if (ResourceTree.isDescendant(n, kYZ)) {
            return 13;
        }
        if (ResourceTree.isDescendant(n, kZa)) {
            return 14;
        }
        if (ResourceTree.isDescendant(n, kZb)) {
            return 15;
        }
        if (ResourceTree.isDescendant(n, kZc)) {
            return 16;
        }
        if (ResourceTree.isDescendant(n, kZd)) {
            return 17;
        }
        return -1;
    }

    public static final int Jz(int n) {
        switch (n) {
            case 0: {
                return kYL;
            }
            case 1: {
                return kYM;
            }
            case 2: {
                return kYN;
            }
            case 3: {
                return kYO;
            }
            case 4: {
                return kYP;
            }
            case 5: {
                return kYQ;
            }
            case 6: {
                return kYR;
            }
            case 7: {
                return kYS;
            }
            case 8: {
                return kYT;
            }
            case 9: {
                return kYU;
            }
            case 10: {
                return kYV;
            }
            case 11: {
                return kYW;
            }
        }
        return -1;
    }

    public static float JA(int n) {
        if (ResourceTree.isDescendant(n, laG)) {
            return 0.8f;
        }
        if (ResourceTree.isDescendant(n, kZe)) {
            return 0.5f;
        }
        if (ResourceTree.isDescendant(n, kZg)) {
            return 0.5f;
        }
        if (ResourceTree.isDescendant(n, kZh)) {
            return 0.6f;
        }
        if (ResourceTree.isDescendant(n, kZi)) {
            return 0.6f;
        }
        if (ResourceTree.isDescendant(n, kZj)) {
            return 0.6f;
        }
        if (ResourceTree.isDescendant(n, kZl)) {
            return 0.3f;
        }
        if (ResourceTree.isDescendant(n, kZs)) {
            return 0.6f;
        }
        if (ResourceTree.isDescendant(n, kZt)) {
            return 0.5f;
        }
        if (ResourceTree.isDescendant(n, kZu)) {
            return 0.5f;
        }
        if (ResourceTree.isDescendant(n, kZx)) {
            return 0.4f;
        }
        return 0.0f;
    }

    public static final String JB(int n) {
        String string = ResourceTree.getName(n);
        if (string == null) {
            dkh.c((int)5, (String)"SFResourceConstants", (String)("getPrettyResourceName() Invalid resourcetype provided: " + n));
            return null;
        }
        if (string.length() <= 2) {
            return string;
        }
        if (string.contains(lhm)) {
            return string.substring(2, string.length());
        }
        return string;
    }

    public static final String rx(String string) {
        cex cex2;
        if (string == null) {
            dkh.c((int)5, (String)"SFResourceConstants", (String)"getPrettyResourceNameFromResourceName() ResourceName is null.");
            return string;
        }
        fcv fcv2 = ResourceTree.hv(string);
        if (fcv2 != null && fcv2 instanceof cex && (cex2 = (cex)fcv2).KQ() != null) {
            return cex2.KQ().h();
        }
        if (string.length() > 2 && string.contains(lhm)) {
            return string.substring(2, string.length());
        }
        return string;
    }

    public static final float JC(int n) {
        if (n <= 0) {
            return -1.0f;
        }
        efr efr2 = (efr)lft.cf(n, 1088);
        if (efr2 == null) {
            return -1.0f;
        }
        return efr2.OX();
    }

    public static QuestMarkerTypes JD(int n) {
        if (n == lcg) {
            return QuestMarkerTypes.RewardMarkerType;
        }
        if (n == lch) {
            return QuestMarkerTypes.QuestTalkMarkerType;
        }
        if (n == lcd) {
            return QuestMarkerTypes.QuestDeliveryMarkerType;
        }
        if (n == lcf) {
            return QuestMarkerTypes.QuestKillMarkerType;
        }
        if (n == lci) {
            return QuestMarkerTypes.QuestUseSkillMarkerType;
        }
        if (n == lce) {
            return QuestMarkerTypes.QuestGatherMarkerType;
        }
        if (n == lcj) {
            return QuestMarkerTypes.QuestSearchMarkerType;
        }
        return null;
    }

    public static final int JE(int n) {
        if (ResourceTree.isDescendant(n, kYF)) {
            return kYF;
        }
        if (ResourceTree.isDescendant(n, kYG)) {
            return kYG;
        }
        if (ResourceTree.isDescendant(n, kYH)) {
            return kYH;
        }
        if (ResourceTree.isDescendant(n, kYI)) {
            return kYI;
        }
        if (ResourceTree.isDescendant(n, kYJ)) {
            return kYJ;
        }
        if (ResourceTree.isDescendant(n, kYK)) {
            return kYK;
        }
        dkh.c((int)5, (String)"SFResourceConstants", (String)("getRaceResourceType() Resource '" + ResourceTree.getName(n) + "' is not a player race."));
        return -1;
    }

    public static final ltj JF(int n) {
        if (n <= 0) {
            dkh.c((int)5, (String)"SFResourceConstants", (String)"getResourceAttributeInfo() ResourceType is invalid.");
            return null;
        }
        return (ltj)hsj.bwg().get(n);
    }

    public static final float JG(int n) {
        cex cex2 = (cex)ResourceTree.pi(n);
        if (cex2 == null) {
            dkh.c((int)5, (String)"SFResourceConstants", (String)("getResourceBaseCost() ResourceType " + n + " is invalid."));
            return 0.0f;
        }
        return cex2.acZ();
    }

    public static final String ry(String string) {
        assert (hip.ieO == 12);
        if (string == null) {
            dkh.c((int)5, (String)"SFResourceConstants", (String)"getResourceName() HarvestedDisplayName is null.");
            return null;
        }
        return (String)lhy.get(string);
    }

    public static final int rz(String string) {
        cex cex2;
        if (string == null) {
            dkh.c((int)5, (String)"SFResourceConstants", (String)"getResourceTypeForMeshFileName() MeshFileName is null.");
            return -1;
        }
        if (string.toLowerCase().startsWith(lgZ)) {
            string = string.substring(lgZ.length() + 1);
        }
        if ((cex2 = ResourceTree.q(kYX, string)) != null) {
            return cex2.getType();
        }
        cex2 = ResourceTree.q(kYg, string);
        if (cex2 != null) {
            return cex2.getType();
        }
        cex2 = ResourceTree.q(kYd, string);
        if (cex2 != null) {
            return cex2.getType();
        }
        dkh.c((int)5, (String)"SFResourceConstants", (String)("getResourceTypeForMeshFileName() Could not find any matching resource for meshfilename '" + string + "'"));
        return -1;
    }

    public static final lzk JH(int n) {
        cex cex2 = (cex)ResourceTree.pi(n);
        while (cex2 != null) {
            if (cex2.acW() != null) {
                return cex2.acW();
            }
            cex2 = (cex)ResourceTree.f((fcv)cex2);
        }
        return null;
    }

    public static final su JI(int n) {
        if (n <= 0) {
            dkh.c((int)5, (String)"SFResourceConstants", (String)"isDefaultWeapon() ResourceType is invalid.");
            return null;
        }
        su su2 = (su)hsj.bwu().get(n);
        if (su2 != null) {
            return su2;
        }
        int n2 = ResourceTree.ph(n);
        return lft.JI(n2);
    }

    public static float JJ(int n) {
        float f = 1.5f;
        String string = lft.Jv(n);
        Map map2 = ezk.iG((String)string);
        if (map2 == null) {
            return f;
        }
        dqc dqc2 = (dqc)map2.get("AttachPoint Character Eye Center");
        if (dqc2 == null || (f = dqc2.kD().y) <= 0.0f || f >= 10.0f) {
            // empty if block
        }
        return f;
    }

    public static float JK(int n) {
        float f = 1.0f;
        String string = lft.Jv(n);
        Map map2 = ezk.iG((String)string);
        if (map2 == null) {
            return f;
        }
        dqc dqc2 = (dqc)map2.get("AttachPoint Character Chest Center");
        if (dqc2 == null || (f = dqc2.kD().y) <= 0.0f || f >= 10.0f) {
            // empty if block
        }
        return f;
    }

    public static float yb(int n) {
        if (n <= 0) {
            dkh.c((int)5, (String)"SFResourceConstants", (String)"getUnitWeight() ResourceType is invalid.");
            return -1.0f;
        }
        efr efr2 = (efr)lft.cf(n, 1104);
        if (efr2 == null) {
            dkh.c((int)5, (String)"SFResourceConstants", (String)("getUnitWeight() Weight attribute for '" + ResourceTree.getName(n) + "' was not found."));
            return -1.0f;
        }
        int n2 = lft.Jm(n);
        if (n2 == 1) {
            return efr2.OX();
        }
        return efr2.OX() / (float)n2;
    }

    public static final float JL(int n) {
        if (!lft.Je(n)) {
            dkh.c((int)5, (String)"SFResourceConstants", (String)("getUnspawnTimer() This resourcestype can NOT be unspawned: '" + ResourceTree.getName(n) + "'"));
            return 0.0f;
        }
        if (ResourceTree.isDescendant(n, kYe)) {
            return 5.0f;
        }
        if (ResourceTree.isDescendant(n, lcY)) {
            return 120.0f;
        }
        if (ResourceTree.isDescendant(n, ldi)) {
            if (n == ldW) {
                return 5.0f;
            }
            if (n == lei) {
                return 60.0f;
            }
            if (n == ldX || n == ldY || n == ldZ || n == lea || n == leb || n == lec || n == led || n == lej) {
                return 120.0f;
            }
            if (n == lee || n == lef || n == leg) {
                return 180.0f;
            }
            if (n == leh) {
                return 300.0f;
            }
            dkh.c((int)5, (String)"SFResourceConstants", (String)("getUnspawnTimer() Unknown shiptype: '" + ResourceTree.getName(n) + "'"));
            return 60.0f;
        }
        dkh.c((int)0, (String)"SFResourceConstants", (String)("getUnspawnTimer() Unknown resourcetype: '" + ResourceTree.getName(n) + "'"));
        return 0.0f;
    }

    public static final boolean JM(int n) {
        return n == kZY;
    }

    public static final boolean JN(int n) {
        return n == ldl || n == ldm || n == ldn;
    }

    public static final boolean JO(int n) {
        return n == ldo || n == ldp || n == ldq;
    }

    public static final boolean JP(int n) {
        return n == ldl || n == ldm || n == ldn || n == ldr;
    }

    public static final int JQ(int n) {
        if (n == ldl) {
            return ldo;
        }
        if (n == ldm) {
            return ldp;
        }
        if (n == ldn) {
            return ldq;
        }
        assert (false);
        return ldp;
    }

    public static final boolean JR(int n) {
        if (ResourceTree.isDescendant(n, lcS)) {
            return true;
        }
        if (ResourceTree.isDescendant(n, kYe)) {
            return true;
        }
        if (ResourceTree.isDescendant(n, laN)) {
            return true;
        }
        return ResourceTree.isDescendant(n, ldd);
    }

    public static boolean JS(int n) {
        return n == laW || n == laX || n == laY;
    }

    public static boolean JT(int n) {
        return n == lbj || n == lbk || n == lbl;
    }

    public static int JU(int n) {
        if (n == laW) {
            return lbj;
        }
        if (n == laX) {
            return lbk;
        }
        if (n == laY) {
            return lbl;
        }
        return -1;
    }

    public static int JV(int n) {
        if (n == lbj) {
            return laW;
        }
        if (n == lbk) {
            return laX;
        }
        if (n == lbl) {
            return laY;
        }
        return -1;
    }

    public static boolean MA(int n) {
        return n == lbh || n == lbi || n == lbg || n == lKy;
    }

    public static boolean MB(int n) {
        return n == lbb || n == lbc || n == laZ || n == lKw;
    }

    public static boolean JX(int n) {
        return n == lbb || n == lbc;
    }

    public static boolean JY(int n) {
        return n == laZ;
    }

    public static boolean JZ(int n) {
        return n == lbm || n == lbn;
    }

    public static int Ka(int n) {
        if (n == lbb) {
            return lbm;
        }
        if (n == lbc) {
            return lbn;
        }
        return -1;
    }

    public static int Kb(int n) {
        if (n == lbm) {
            return lbb;
        }
        if (n == lbn) {
            return lbc;
        }
        return -1;
    }

    public static int MC(int n) {
        if (lbh == n) {
            return lbb;
        }
        if (lbi == n) {
            return lbc;
        }
        if (lbf == n) {
            return laY;
        }
        if (lbe == n) {
            return laX;
        }
        if (lbd == n) {
            return laW;
        }
        if (lbh == n) {
            return lbb;
        }
        if (lbh == n) {
            return lbb;
        }
        if (lbg == n) {
            return laZ;
        }
        if (lKy == n) {
            return lKw;
        }
        return -1;
    }

    public static boolean Kd(int n) {
        if (lft.JS(n)) {
            return true;
        }
        if (lft.JX(n)) {
            return true;
        }
        return lft.JY(n);
    }

    public static boolean Ke(int n) {
        if (lft.JT(n)) {
            return true;
        }
        return lft.JZ(n);
    }

    public static boolean MD(int n) {
        return lKw == n;
    }

    public static final boolean Kf(int n) {
        if (n == lcT) {
            return true;
        }
        if (ResourceTree.isDescendant(n, let)) {
            return true;
        }
        if (ResourceTree.isDescendant(n, lfM)) {
            return true;
        }
        return ResourceTree.isDescendant(n, laV) && !ResourceTree.isDescendant(n, lba);
    }

    public static final boolean Kg(int n) {
        if (ResourceTree.isDescendant(n, kZy)) {
            return true;
        }
        if (ResourceTree.isDescendant(n, kZz)) {
            return true;
        }
        if (ResourceTree.isDescendant(n, kZA)) {
            return true;
        }
        if (ResourceTree.isDescendant(n, kZB)) {
            return true;
        }
        if (ResourceTree.isDescendant(n, kZC)) {
            return true;
        }
        if (ResourceTree.isDescendant(n, kZD)) {
            return true;
        }
        if (ResourceTree.isDescendant(n, kZE)) {
            return true;
        }
        if (ResourceTree.isDescendant(n, kZF)) {
            return true;
        }
        if (ResourceTree.isDescendant(n, kZG)) {
            return true;
        }
        return ResourceTree.isDescendant(n, kZH);
    }

    public static final boolean Kh(int n) {
        return n == lfj || n == lfk || n == lfl || n == lfm || n == lfn || n == lfo;
    }

    public static final boolean Ki(int n) {
        if (!ResourceTree.isDescendant(n, kYg)) {
            return true;
        }
        if (ResourceTree.isDescendant(n, kYF)) {
            return !ResourceTree.isDescendant(n, kYL);
        }
        if (ResourceTree.isDescendant(n, kYG)) {
            return !ResourceTree.isDescendant(n, kYN);
        }
        if (ResourceTree.isDescendant(n, kYH)) {
            return !ResourceTree.isDescendant(n, kYP);
        }
        if (ResourceTree.isDescendant(n, kYI)) {
            return !ResourceTree.isDescendant(n, kYR);
        }
        if (ResourceTree.isDescendant(n, kYJ)) {
            return !ResourceTree.isDescendant(n, kYT);
        }
        if (ResourceTree.isDescendant(n, kYK)) {
            return !ResourceTree.isDescendant(n, kYV);
        }
        dkh.c((int)5, (String)"SFResourceConstants", (String)("isMaleResource() Resource '" + ResourceTree.getName(n) + "' is not a player race."));
        assert (false);
        return false;
    }

    public static final boolean Kj(int n) {
        return ResourceTree.isDescendant(n, kYd);
    }

    public static final boolean Kk(int n) {
        return lft.Kj(n) || lft.Kn(n);
    }

    public static final boolean Kl(int n) {
        if (ResourceTree.isDescendant(n, lay)) {
            return true;
        }
        return ResourceTree.isDescendant(n, kZr);
    }

    public static final boolean Km(int n) {
        if (DfRoa64Items.protectedTool(n)) {
            return true;
        }
        if (n <= 0) {
            return false;
        }
        if (n == leY) {
            return true;
        }
        if (lft.Kg(n)) {
            return true;
        }
        if (lft.Kl(n)) {
            return true;
        }
        if (ResourceTree.isDescendant(n, kZY)) {
            return true;
        }
        if (ResourceTree.isDescendant(n, laD)) {
            return true;
        }
        return ResourceTree.isDescendant(n, lgW);
    }

    public static final boolean Kn(int n) {
        if (n <= 0) {
            return false;
        }
        if (ResourceTree.isDescendant(n, kYg)) {
            return true;
        }
        return n == kXY;
    }

    public static final boolean Ko(int n) {
        return n == laS || n == laT || n == laU;
    }

    public static final boolean Kp(int n) {
        if (n <= 0) {
            return false;
        }
        return ResourceTree.isDescendant(n, lcS);
    }

    public static final boolean Kq(int n) {
        return ResourceTree.isDescendant(n, kYg);
    }

    public static final boolean Kr(int n) {
        cex cex2 = (cex)ResourceTree.pi(n);
        if (cex2 == null) {
            return false;
        }
        return cex2.zu();
    }

    public static final boolean Ks(int n) {
        if (n <= 0) {
            return false;
        }
        if (lft.ce(n, 1328)) {
            return true;
        }
        return lft.JH(n) != null;
    }

    public static final boolean Kt(int n) {
        return !ResourceTree.isDescendant(n, laa);
    }

    public static final boolean Ku(int n) {
        if (lft.Kv(n)) {
            return true;
        }
        if (ResourceTree.isDescendant(n, laa)) {
            return true;
        }
        return ResourceTree.isDescendant(n, lay);
    }

    public static final boolean Kv(int n) {
        if (n <= 0) {
            return false;
        }
        if (ResourceTree.isDescendant(n, law)) {
            if (n == lfp) {
                return true;
            }
            if (n == lfr) {
                return true;
            }
            if (n == lfs) {
                return true;
            }
            if (n == lft) {
                return true;
            }
            if (n == lfu) {
                return true;
            }
        } else if (n == lfq) {
            return true;
        }
        return false;
    }

    public static final boolean ch(int n, int n2) {
        if (n <= 0) {
            return false;
        }
        if (n2 <= 0) {
            return false;
        }
        if (ResourceTree.isDescendant(n, kYe)) {
            return n2 == 352;
        }
        return !ResourceTree.isDescendant(n, lde);
    }

    public static final boolean Kw(int n) {
        if (ResourceTree.isDescendant(n, kZU)) {
            return true;
        }
        return ResourceTree.isDescendant(n, lah);
    }

    public static final boolean Kx(int n) {
        return ResourceTree.isDescendant(n, laJ);
    }

    public static final boolean Ky(int n) {
        return ResourceTree.isDescendant(n, kYk);
    }

    public static final boolean rA(String string) {
        if (string.startsWith("race_")) {
            return false;
        }
        if (string.startsWith("mm_")) {
            if (string.startsWith("mm_marker_chaosstone")) {
                return false;
            }
            if (string.startsWith("mm_marker_clan_")) {
                return false;
            }
            if (string.startsWith("mm_marker_greaterstone")) {
                return false;
            }
            if (string.startsWith("mm_marker_playerhouse")) {
                return false;
            }
            if (string.startsWith("mm_marker_search")) {
                return false;
            }
            if (string.startsWith("mm_marker_villagecontrolpoint")) {
                return false;
            }
        } else {
            if (string.startsWith("qf_")) {
                return false;
            }
            if (string.startsWith("test")) {
                return false;
            }
            if (string.startsWith("gui_ingredient_test")) {
                return false;
            }
            if (string.startsWith("cb_")) {
                if (string.startsWith("cb_all_iron_smelter")) {
                    return true;
                }
                if (string.startsWith("cb_human_house_closed")) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final boolean Kz(int n) {
        if (n <= 0) {
            dkh.c((int)5, (String)"SFResourceConstants", (String)"needsPaperdollItemMap() ResourceType is invalid.");
            return false;
        }
        if (ResourceTree.isDescendant(n, kYg)) {
            return true;
        }
        return ResourceTree.isDescendant(n, kYX);
    }

    private static final int rB(String string) {
        if (string == null) {
            dkh.c((int)5, (String)"SFResourceConstants", (String)"getResourceTypeFromInventoryFileName() FileName is null.");
            return -1;
        }
        if (!(string = string.toLowerCase()).startsWith(lhc)) {
            dkh.c((int)5, (String)"SFResourceConstants", (String)"getResourceTypeFromInventoryFileName() FileName does not start with 'inv_'");
            return -1;
        }
        if (!string.endsWith(lhd)) {
            dkh.c((int)5, (String)"SFResourceConstants", (String)"getResourceTypeFromInventoryFileName() FileName does not end with '.xml'");
            return -1;
        }
        String string2 = lhm + string.substring(lhc.length(), string.length() - lhd.length());
        return ResourceTree.getType(string2);
    }

    private static final SFColorRGBA[] rC(String string) {
        if (string == null) {
            return new SFColorRGBA[0];
        }
        try {
            byte[] byArray = kqo.qD((String)("bitmap/" + string));
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
            hpg hpg2 = new hpg();
            hpg2.read((InputStream)byteArrayInputStream);
            if (hpg2.btX() != 24) {
                throw new InvalidObjectException("expected 24 bits per pixel");
            }
            if (hpg2.getHeight() != 1) {
                throw new InvalidObjectException("expected 1 pixel height");
            }
            byteArrayInputStream.close();
            byte[] byArray2 = hpg2.btY();
            SFColorRGBA[] sFColorRGBAArray = new SFColorRGBA[hpg2.getWidth()];
            int n = 0;
            for (int i = 0; i < sFColorRGBAArray.length; ++i) {
                int n2 = byArray2[n++] & 0xFF;
                int n3 = byArray2[n++] & 0xFF;
                int n4 = byArray2[n++] & 0xFF;
                sFColorRGBAArray[i] = new SFColorRGBA((float)n4 / 255.0f, (float)n3 / 255.0f, (float)n2 / 255.0f, 1.0f);
            }
            return sFColorRGBAArray;
        }
        catch (Exception exception) {
            dkh.c((int)5, (String)"SFResourceConstants", (String)("loadColorBitmap() SliderBitmap [" + string + "] not found. Color customization wil not work. Error: " + exception));
            return new SFColorRGBA[]{SFColorRGBA.BRIGHT_WHITE};
        }
    }

    static {
        lhn = lhm.length();
        lhu = null;
        lhv = null;
        lhw = kvs.Il((int)6);
        lhx = kvs.Il((int)6);
        lhy = kvs.cgz();
        ResourceTree = hsj.bvJ();
    }
}

