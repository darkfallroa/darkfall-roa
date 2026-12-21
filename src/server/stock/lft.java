// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.InvalidObjectException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.interaction.quest.utils.QuestMarkerTypes;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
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
        String[] stringArray;
        block9: {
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
            for (int i2 = 0; i2 < lht.length; ++i2) {
                stringArray = (cex)ResourceTree.pi(lht[i2]);
                String[] stringArray2 = new jzy();
                stringArray2.setGUID(SFGUID.DUMMY_GUID);
                stringArray2.S(stringArray.getType());
                stringArray2.al(20.0f);
                stringArray2.setWeight(1.0f);
                map2.put(stringArray.getType(), stringArray2);
            }
            lhu = Collections.unmodifiableMap(map2);
            ery ery2 = new ery();
            try {
                lhv = kvs.cgz();
                stringArray = kvs.cgy();
                stringArray.add(ResourceTree.getName(kYL));
                stringArray.add(ResourceTree.getName(kYM));
                stringArray.add(ResourceTree.getName(kYN));
                stringArray.add(ResourceTree.getName(kYO));
                stringArray.add(ResourceTree.getName(kYP));
                stringArray.add(ResourceTree.getName(kYQ));
                stringArray.add(ResourceTree.getName(kYR));
                stringArray.add(ResourceTree.getName(kYS));
                stringArray.add(ResourceTree.getName(kYT));
                stringArray.add(ResourceTree.getName(kYU));
                stringArray.add(ResourceTree.getName(kYV));
                stringArray.add(ResourceTree.getName(kYW));
                for (String string : stringArray) {
                    Map map3 = ery2.ip(string);
                    assert (map3 != null);
                    lhv.put(ResourceTree.getType(string), map3);
                }
            }
            catch (kfc kfc2) {
                dkh.c(5, "SFResourceConstants", "initializeConstants() : Error Parsing BarberResourceMap");
                kfc2.printStackTrace();
                if (s) break block9;
                throw new AssertionError();
            }
        }
        if (lhw.isEmpty()) {
            stringArray = igs.iRU;
            for (String string : stringArray) {
                lhw.add(lft.rC(string));
            }
        }
        if (lhx.isEmpty()) {
            stringArray = igs.iRV;
            for (String string : stringArray) {
                lhx.add(lft.rC(string));
            }
        }
    }

    private static int rt(String string) {
        assert (string != null);
        int n2 = ResourceTree.getType(string);
        if (n2 <= 0) {
            return -1;
        }
        return n2;
    }

    public static final float jU(float f2) {
        if (f2 <= 1.0f) {
            return f2;
        }
        return izc.r(f2 * 0.1f + (float)Math.random() * f2 * 0.7f, 1.0f, f2);
    }

    public static final boolean Jb(int n2) {
        return ResourceTree.isDescendant(n2, kYb);
    }

    public static final boolean Jc(int n2) {
        if (!ResourceTree.isDescendant(n2, lau)) {
            return false;
        }
        if (n2 == las) {
            return false;
        }
        return !lft.Km(n2);
    }

    public static final boolean cB(int n2, int n3) {
        if (lft.MD(n3)) {
            return lft.Mz(n2);
        }
        if (lft.JY(n3)) {
            return lft.My(n2);
        }
        if (lft.JX(n3)) {
            return lft.Mx(n2);
        }
        return false;
    }

    public static final boolean Mw(int n2) {
        return lft.Mx(n2) || lft.My(n2) || lft.Mz(n2);
    }

    private static boolean Mx(int n2) {
        if (n2 == ldX || n2 == ldW || n2 == lei) {
            return false;
        }
        return hsj.bvJ().isDescendant(n2, ldi);
    }

    public static final boolean My(int n2) {
        return n2 == ldX || n2 == ldY || n2 == ldZ || n2 == lea || n2 == lej || n2 == leb || n2 == lec || n2 == led;
    }

    public static final boolean Mz(int n2) {
        if (!hsj.bvJ().isDescendant(n2, ldi)) {
            return false;
        }
        return n2 == lee || n2 == lef || n2 == leg || n2 == leh || n2 == ldZ || n2 == lea || n2 == leb || n2 == lec || n2 == led || n2 == lej;
    }

    public static final boolean Je(int n2) {
        if (ResourceTree.isDescendant(n2, lcY)) {
            return true;
        }
        if (ResourceTree.isDescendant(n2, kYe)) {
            return true;
        }
        if (ResourceTree.isDescendant(n2, ldi)) {
            return true;
        }
        return n2 == ldb;
    }

    public static final boolean Jf(int n2) {
        if (lft.Kg(n2)) {
            return false;
        }
        if (ResourceTree.isDescendant(n2, kZU)) {
            if (ResourceTree.isDescendant(n2, kZX)) {
                return false;
            }
            String string = ResourceTree.getName(n2).toLowerCase();
            return string.endsWith("helmet") || string.endsWith("torso");
        }
        if (ResourceTree.isDescendant(n2, kZf)) {
            return true;
        }
        if (ResourceTree.isDescendant(n2, kZm)) {
            return true;
        }
        if (ResourceTree.isDescendant(n2, kZn)) {
            return true;
        }
        if (ResourceTree.isDescendant(n2, lcw)) {
            return true;
        }
        if (ResourceTree.isDescendant(n2, lcx)) {
            return true;
        }
        return ResourceTree.isDescendant(n2, laG);
    }

    public static final boolean cd(int n2, int n3) {
        if (n2 <= 0) {
            return false;
        }
        if (!ResourceTree.isDescendant(n2, laA)) {
            return false;
        }
        ltj ltj2 = lft.JF(n2);
        if (ltj2 == null) {
            return false;
        }
        dux dux2 = hsj.bvG();
        if (!dux2.contains(n3)) {
            return false;
        }
        int n4 = ltj2.ey().length;
        for (int i2 = 0; i2 < n4; ++i2) {
            dsy dsy2 = ltj2.ey()[i2];
            if (!dux2.isDescendant(n3, dsy2.getType())) continue;
            return true;
        }
        return false;
    }

    public static final boolean Jg(int n2) {
        if (ResourceTree.isDescendant(n2, kZT)) {
            return true;
        }
        if (ResourceTree.isDescendant(n2, kZf)) {
            return true;
        }
        if (ResourceTree.isDescendant(n2, kZm)) {
            return true;
        }
        if (ResourceTree.isDescendant(n2, kZn)) {
            return true;
        }
        return ResourceTree.isDescendant(n2, lcr);
    }

    public static final boolean ce(int n2, int n3) {
        ltj ltj2 = lft.JF(n2);
        if (ltj2 == null) {
            return false;
        }
        dsy dsy2 = ltj2.js(n3);
        return dsy2 != null;
    }

    public static final boolean Jh(int n2) {
        return ResourceTree.isDescendant(n2, kZT);
    }

    public static final boolean Ji(int n2) {
        if (ResourceTree.isDescendant(n2, kZf)) {
            return true;
        }
        if (ResourceTree.isDescendant(n2, kZm)) {
            return true;
        }
        if (ResourceTree.isDescendant(n2, kZn)) {
            return true;
        }
        return ResourceTree.isDescendant(n2, kZr);
    }

    public static final String U(int n2, String string) {
        if (n2 <= 0) {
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

    public static final boolean Jj(int n2) {
        String string = ResourceTree.getName(n2) + " Key";
        return ResourceTree.getType(string) > 0;
    }

    public static final String Jk(int n2) {
        if (!ResourceTree.isDescendant(n2, lad)) {
            return null;
        }
        String string = ResourceTree.getName(n2).toLowerCase();
        return lhc + string.substring(2, string.length()) + lhd;
    }

    public static final String Jl(int n2) {
        if (!ResourceTree.isDescendant(n2, laR)) {
            return null;
        }
        String string = ResourceTree.getName(n2).toLowerCase();
        return lhc + string.substring(2, string.length()) + lhd;
    }

    public static final int ru(String string) {
        if (string == null) {
            return -1;
        }
        int n2 = lft.rB(string);
        if (!ResourceTree.isDescendant(n2, lad)) {
            return -1;
        }
        return n2;
    }

    public static final int Jm(int n2) {
        if (n2 <= 0) {
            return -1;
        }
        dgl dgl2 = (dgl)hsj.bwh().get(n2);
        if (dgl2 == null) {
            return 1;
        }
        return dgl2.jW;
    }

    public static final String Jn(int n2) {
        cex cex2 = (cex)ResourceTree.pi(n2);
        if (cex2 == null) {
            dkh.c(5, "SFResourceConstants", "getDisplayName() ResourceType " + n2 + " is invalid.");
            return null;
        }
        return cex2.KQ().h();
    }

    public static final hbe Jo(int n2) {
        cex cex2 = (cex)ResourceTree.pi(n2);
        if (cex2 == null) {
            dkh.c(5, "SFResourceConstants", "getDisplayNameUtterance() ResourceType " + n2 + " is invalid.");
            return null;
        }
        return cex2.KQ();
    }

    public static final int Jp(int n2) {
        if (ResourceTree.isDescendant(n2, lcY)) {
            String string = ResourceTree.getName(n2);
            String string2 = lhb + string.substring(2, string.length());
            return ResourceTree.getType(string2);
        }
        if (ResourceTree.isDescendant(n2, kYe)) {
            String string = ResourceTree.getName(n2);
            String string3 = lhb + string.substring(2, string.length());
            return ResourceTree.getType(string3);
        }
        if (ResourceTree.isDescendant(n2, ldi)) {
            String string = ResourceTree.getName(n2);
            String string4 = lhb + string.substring(2, string.length());
            return ResourceTree.getType(string4);
        }
        return -1;
    }

    public static String Jq(int n2) {
        String string = null;
        if (n2 == kYL) {
            string = "alfar_f_hands.xml";
        } else if (n2 == kYM) {
            string = "alfar_m_hands.xml";
        } else if (n2 == kYN) {
            string = "dwarf_f_hands.xml";
        } else if (n2 == kYO) {
            string = "dwarf_m_hands.xml";
        } else if (n2 == kYP) {
            string = "human_f_hands.xml";
        } else if (n2 == kYQ) {
            string = "human_m_hands.xml";
        } else if (n2 == kYR) {
            string = "mahirim_f_hands.xml";
        } else if (n2 == kYS) {
            string = "mahirim_m_hands.xml";
        } else if (n2 == kYT) {
            string = "mirdain_f_hands.xml";
        } else if (n2 == kYU) {
            string = "mirdain_m_hands.xml";
        } else if (n2 == kYV) {
            string = "ork_f_hands.xml";
        } else if (n2 == kYW) {
            string = "ork_m_hands.xml";
        }
        return string;
    }

    public static final dsy cf(int n2, int n3) {
        ltj ltj2 = lft.JF(n2);
        if (ltj2 == null) {
            return null;
        }
        dsy dsy2 = ltj2.js(n3);
        if (dsy2 == null) {
            return null;
        }
        return dsy2;
    }

    public static String Jr(int n2) {
        dsy dsy2 = lft.cf(n2, 1328);
        if (dsy2 == null) {
            return lft.Jn(n2);
        }
        if (!(dsy2 instanceof eme)) {
            return lft.Jn(n2);
        }
        return ((eme)dsy2).getStringValue();
    }

    public static final float cg(int n2, int n3) {
        if (n2 <= 0) {
            return 0.0f;
        }
        if (n3 <= 0) {
            return 0.0f;
        }
        efr efr2 = (efr)lft.cf(n2, n3);
        if (efr2 == null) {
            return 0.0f;
        }
        return efr2.OX();
    }

    public static final String e(int n2, int n3, String string) {
        assert (string.endsWith(".dds")) : string;
        String string2 = string.substring(0, string.length() - 5);
        if (!string2.endsWith("_")) {
            if (ResourceTree.isDescendant(n3, kZW)) {
                return string;
            }
            if (ResourceTree.isDescendant(n3, lai)) {
                return string;
            }
            return null;
        }
        if (ResourceTree.isDescendant(n2, kYF)) {
            string2 = string2 + "a.dds";
        } else if (ResourceTree.isDescendant(n2, kYG)) {
            string2 = string2 + "d.dds";
        } else if (ResourceTree.isDescendant(n2, kYH)) {
            string2 = string2 + "h.dds";
        } else if (ResourceTree.isDescendant(n2, kYI)) {
            string2 = string2 + "ma.dds";
        } else if (ResourceTree.isDescendant(n2, kYJ)) {
            string2 = string2 + "mi.dds";
        } else if (ResourceTree.isDescendant(n2, kYK)) {
            string2 = string2 + "o.dds";
        } else {
            return null;
        }
        return string2;
    }

    public static final float Js(int n2) {
        if (n2 <= 0) {
            return 0.0f;
        }
        return lft.cg(n2, 352);
    }

    public static final int Jt(int n2) {
        if (!ResourceTree.isDescendant(n2, lad)) {
            return -1;
        }
        String string = ResourceTree.getName(n2) + " Key";
        return ResourceTree.getType(string);
    }

    public static final SFPaperdollConstants$LayerTypes getLayerType(int n2) {
        cex cex2 = (cex)ResourceTree.pi(n2);
        if (cex2 == null) {
            dkh.c(5, "SFResourceConstants", "getLayerType() ListItem is null for resource '" + ResourceTree.getName(n2) + "'");
            return null;
        }
        return cex2.zr();
    }

    public static final int Ju(int n2) {
        QuestMarkerTypes questMarkerTypes = QuestMarkerTypes.getValueByOrdinal(n2);
        if (questMarkerTypes == null) {
            return -1;
        }
        switch (questMarkerTypes) {
            case RewardMarkerType: {
                return lcg;
            }
            case QuestTalkMarkerType: {
                return lch;
            }
            case QuestDeliveryMarkerType: {
                return lcd;
            }
            case QuestKillMarkerType: {
                return lcf;
            }
            case QuestUseSkillMarkerType: {
                return lci;
            }
            case QuestGatherMarkerType: {
                return lce;
            }
            case QuestSearchMarkerType: {
                return lcj;
            }
        }
        return -1;
    }

    public static final String Jv(int n2) {
        cex cex2 = (cex)ResourceTree.pi(n2);
        if (cex2 == null) {
            return null;
        }
        if (ResourceTree.isDescendant(n2, kYb)) {
            return lha + cex2.bv();
        }
        return cex2.bv();
    }

    public static final SFMeshObjectConstants$MeshTypes getMeshType(int n2) {
        if (n2 <= 0) {
            return null;
        }
        if (ResourceTree.isDescendant(n2, kXW)) {
            if (ResourceTree.isDescendant(n2, kXU)) {
                return SFMeshObjectConstants$MeshTypes.MESH_FOR_STRUCTURE;
            }
            return SFMeshObjectConstants$MeshTypes.MESH_FOR_PLAYER;
        }
        return SFMeshObjectConstants$MeshTypes.MESH_FOR_STRUCTURE;
    }

    public static final String Jw(int n2) {
        if (!ResourceTree.isDescendant(n2, kYd)) {
            dkh.c(5, "SFResourceConstants", "getMonsterInventoryFileName() Resource '" + ResourceTree.getName(n2) + "' is not a monster.");
            return null;
        }
        String string = ResourceTree.getName(n2).toLowerCase();
        return lhc + string.substring(2, string.length()) + lhd;
    }

    public static final int rv(String string) {
        if (string == null) {
            dkh.c(5, "SFResourceConstants", "getTreasureMapResourceType() FileName is null.");
            return -1;
        }
        int n2 = lft.rB(string);
        if (n2 <= 0) {
            dkh.c(5, "SFResourceConstants", "getTreasureMapResourceType() FileName '" + string + "' is an invalid treasure map inventoryfile.");
            return -1;
        }
        if (!ResourceTree.isDescendant(n2, laR)) {
            dkh.c(5, "SFResourceConstants", "getTreasureMapResourceType() Resource '" + ResourceTree.getName(n2) + "' is not a treasure map item.");
            return -1;
        }
        return n2;
    }

    public static final int rw(String string) {
        if (string == null) {
            dkh.c(5, "SFResourceConstants", "getMonsterResourceType() FileName is null.");
            return -1;
        }
        int n2 = lft.rB(string);
        if (n2 <= 0) {
            dkh.c(5, "SFResourceConstants", "getMonsterResourceType() FileName '" + string + "' is an invalid monster inventoryfile.");
            return -1;
        }
        if (!ResourceTree.isDescendant(n2, kYd)) {
            dkh.c(5, "SFResourceConstants", "getMonsterResourceType() Resource '" + ResourceTree.getName(n2) + "' is not a monster.");
            return -1;
        }
        return n2;
    }

    public static final String Jx(int n2) {
        if (ResourceTree.isDescendant(n2, ldi)) {
            return lhg;
        }
        if (ResourceTree.isDescendant(n2, kXT)) {
            return lhf;
        }
        if (ResourceTree.isDescendant(n2, kXX)) {
            return lhh;
        }
        if (ResourceTree.isDescendant(n2, kYa)) {
            return lhi;
        }
        if (ResourceTree.isDescendant(n2, kYe)) {
            return lhj;
        }
        if (ResourceTree.isDescendant(n2, kYg)) {
            return lhk;
        }
        if (ResourceTree.isDescendant(n2, lcY)) {
            return lhl;
        }
        return null;
    }

    public static final int Jy(int n2) {
        if (n2 <= 0) {
            return -1;
        }
        if (ResourceTree.isDescendant(n2, kYL)) {
            return 0;
        }
        if (ResourceTree.isDescendant(n2, kYM)) {
            return 1;
        }
        if (ResourceTree.isDescendant(n2, kYN)) {
            return 2;
        }
        if (ResourceTree.isDescendant(n2, kYO)) {
            return 3;
        }
        if (ResourceTree.isDescendant(n2, kYP)) {
            return 4;
        }
        if (ResourceTree.isDescendant(n2, kYQ)) {
            return 5;
        }
        if (ResourceTree.isDescendant(n2, kYR)) {
            return 6;
        }
        if (ResourceTree.isDescendant(n2, kYS)) {
            return 7;
        }
        if (ResourceTree.isDescendant(n2, kYT)) {
            return 8;
        }
        if (ResourceTree.isDescendant(n2, kYU)) {
            return 9;
        }
        if (ResourceTree.isDescendant(n2, kYV)) {
            return 10;
        }
        if (ResourceTree.isDescendant(n2, kYW)) {
            return 11;
        }
        if (ResourceTree.isDescendant(n2, kYY)) {
            return 12;
        }
        if (ResourceTree.isDescendant(n2, kYZ)) {
            return 13;
        }
        if (ResourceTree.isDescendant(n2, kZa)) {
            return 14;
        }
        if (ResourceTree.isDescendant(n2, kZb)) {
            return 15;
        }
        if (ResourceTree.isDescendant(n2, kZc)) {
            return 16;
        }
        if (ResourceTree.isDescendant(n2, kZd)) {
            return 17;
        }
        return -1;
    }

    public static final int Jz(int n2) {
        switch (n2) {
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

    public static float JA(int n2) {
        if (ResourceTree.isDescendant(n2, laG)) {
            return 0.8f;
        }
        if (ResourceTree.isDescendant(n2, kZe)) {
            return 0.5f;
        }
        if (ResourceTree.isDescendant(n2, kZg)) {
            return 0.5f;
        }
        if (ResourceTree.isDescendant(n2, kZh)) {
            return 0.6f;
        }
        if (ResourceTree.isDescendant(n2, kZi)) {
            return 0.6f;
        }
        if (ResourceTree.isDescendant(n2, kZj)) {
            return 0.6f;
        }
        if (ResourceTree.isDescendant(n2, kZl)) {
            return 0.3f;
        }
        if (ResourceTree.isDescendant(n2, kZs)) {
            return 0.6f;
        }
        if (ResourceTree.isDescendant(n2, kZt)) {
            return 0.5f;
        }
        if (ResourceTree.isDescendant(n2, kZu)) {
            return 0.5f;
        }
        if (ResourceTree.isDescendant(n2, kZx)) {
            return 0.4f;
        }
        return 0.0f;
    }

    public static final String JB(int n2) {
        String string = ResourceTree.getName(n2);
        if (string == null) {
            dkh.c(5, "SFResourceConstants", "getPrettyResourceName() Invalid resourcetype provided: " + n2);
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
            dkh.c(5, "SFResourceConstants", "getPrettyResourceNameFromResourceName() ResourceName is null.");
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

    public static final float JC(int n2) {
        if (n2 <= 0) {
            return -1.0f;
        }
        efr efr2 = (efr)lft.cf(n2, 1088);
        if (efr2 == null) {
            return -1.0f;
        }
        return efr2.OX();
    }

    public static QuestMarkerTypes JD(int n2) {
        if (n2 == lcg) {
            return QuestMarkerTypes.RewardMarkerType;
        }
        if (n2 == lch) {
            return QuestMarkerTypes.QuestTalkMarkerType;
        }
        if (n2 == lcd) {
            return QuestMarkerTypes.QuestDeliveryMarkerType;
        }
        if (n2 == lcf) {
            return QuestMarkerTypes.QuestKillMarkerType;
        }
        if (n2 == lci) {
            return QuestMarkerTypes.QuestUseSkillMarkerType;
        }
        if (n2 == lce) {
            return QuestMarkerTypes.QuestGatherMarkerType;
        }
        if (n2 == lcj) {
            return QuestMarkerTypes.QuestSearchMarkerType;
        }
        return null;
    }

    public static final int JE(int n2) {
        if (ResourceTree.isDescendant(n2, kYF)) {
            return kYF;
        }
        if (ResourceTree.isDescendant(n2, kYG)) {
            return kYG;
        }
        if (ResourceTree.isDescendant(n2, kYH)) {
            return kYH;
        }
        if (ResourceTree.isDescendant(n2, kYI)) {
            return kYI;
        }
        if (ResourceTree.isDescendant(n2, kYJ)) {
            return kYJ;
        }
        if (ResourceTree.isDescendant(n2, kYK)) {
            return kYK;
        }
        dkh.c(5, "SFResourceConstants", "getRaceResourceType() Resource '" + ResourceTree.getName(n2) + "' is not a player race.");
        return -1;
    }

    public static final ltj JF(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFResourceConstants", "getResourceAttributeInfo() ResourceType is invalid.");
            return null;
        }
        return (ltj)hsj.bwg().get(n2);
    }

    public static final float JG(int n2) {
        cex cex2 = (cex)ResourceTree.pi(n2);
        if (cex2 == null) {
            dkh.c(5, "SFResourceConstants", "getResourceBaseCost() ResourceType " + n2 + " is invalid.");
            return 0.0f;
        }
        return cex2.acZ();
    }

    public static final String ry(String string) {
        assert (hip.ieO == 12);
        if (string == null) {
            dkh.c(5, "SFResourceConstants", "getResourceName() HarvestedDisplayName is null.");
            return null;
        }
        return (String)lhy.get(string);
    }

    public static final int rz(String string) {
        cex cex2;
        if (string == null) {
            dkh.c(5, "SFResourceConstants", "getResourceTypeForMeshFileName() MeshFileName is null.");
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
        dkh.c(5, "SFResourceConstants", "getResourceTypeForMeshFileName() Could not find any matching resource for meshfilename '" + string + "'");
        return -1;
    }

    public static final lzk JH(int n2) {
        cex cex2 = (cex)ResourceTree.pi(n2);
        while (cex2 != null) {
            if (cex2.acW() != null) {
                return cex2.acW();
            }
            cex2 = (cex)ResourceTree.f(cex2);
        }
        return null;
    }

    public static final su JI(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFResourceConstants", "isDefaultWeapon() ResourceType is invalid.");
            return null;
        }
        su su2 = (su)hsj.bwu().get(n2);
        if (su2 != null) {
            return su2;
        }
        int n3 = ResourceTree.ph(n2);
        return lft.JI(n3);
    }

    public static float JJ(int n2) {
        float f2 = 1.5f;
        String string = lft.Jv(n2);
        Map map2 = ezk.iG(string);
        if (map2 == null) {
            return f2;
        }
        dqc dqc2 = (dqc)map2.get("AttachPoint Character Eye Center");
        if (dqc2 == null || (f2 = dqc2.kD().y) <= 0.0f || f2 >= 10.0f) {
            // empty if block
        }
        return f2;
    }

    public static float JK(int n2) {
        float f2 = 1.0f;
        String string = lft.Jv(n2);
        Map map2 = ezk.iG(string);
        if (map2 == null) {
            return f2;
        }
        dqc dqc2 = (dqc)map2.get("AttachPoint Character Chest Center");
        if (dqc2 == null || (f2 = dqc2.kD().y) <= 0.0f || f2 >= 10.0f) {
            // empty if block
        }
        return f2;
    }

    public static float yb(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFResourceConstants", "getUnitWeight() ResourceType is invalid.");
            return -1.0f;
        }
        efr efr2 = (efr)lft.cf(n2, 1104);
        if (efr2 == null) {
            dkh.c(5, "SFResourceConstants", "getUnitWeight() Weight attribute for '" + ResourceTree.getName(n2) + "' was not found.");
            return -1.0f;
        }
        int n3 = lft.Jm(n2);
        if (n3 == 1) {
            return efr2.OX();
        }
        return efr2.OX() / (float)n3;
    }

    public static final float JL(int n2) {
        if (!lft.Je(n2)) {
            dkh.c(5, "SFResourceConstants", "getUnspawnTimer() This resourcestype can NOT be unspawned: '" + ResourceTree.getName(n2) + "'");
            return 0.0f;
        }
        if (ResourceTree.isDescendant(n2, kYe)) {
            return 5.0f;
        }
        if (ResourceTree.isDescendant(n2, lcY)) {
            return 120.0f;
        }
        if (ResourceTree.isDescendant(n2, ldi)) {
            if (n2 == ldW) {
                return 5.0f;
            }
            if (n2 == lei) {
                return 60.0f;
            }
            if (n2 == ldX || n2 == ldY || n2 == ldZ || n2 == lea || n2 == leb || n2 == lec || n2 == led || n2 == lej) {
                return 120.0f;
            }
            if (n2 == lee || n2 == lef || n2 == leg) {
                return 180.0f;
            }
            if (n2 == leh) {
                return 300.0f;
            }
            dkh.c(5, "SFResourceConstants", "getUnspawnTimer() Unknown shiptype: '" + ResourceTree.getName(n2) + "'");
            return 60.0f;
        }
        dkh.c(0, "SFResourceConstants", "getUnspawnTimer() Unknown resourcetype: '" + ResourceTree.getName(n2) + "'");
        return 0.0f;
    }

    public static final boolean JM(int n2) {
        return n2 == kZY;
    }

    public static final boolean JN(int n2) {
        return n2 == ldl || n2 == ldm || n2 == ldn;
    }

    public static final boolean JO(int n2) {
        return n2 == ldo || n2 == ldp || n2 == ldq;
    }

    public static final boolean JP(int n2) {
        return n2 == ldl || n2 == ldm || n2 == ldn || n2 == ldr;
    }

    public static final int JQ(int n2) {
        if (n2 == ldl) {
            return ldo;
        }
        if (n2 == ldm) {
            return ldp;
        }
        if (n2 == ldn) {
            return ldq;
        }
        assert (false);
        return ldp;
    }

    public static final boolean JR(int n2) {
        if (ResourceTree.isDescendant(n2, lcS)) {
            return true;
        }
        if (ResourceTree.isDescendant(n2, kYe)) {
            return true;
        }
        if (ResourceTree.isDescendant(n2, laN)) {
            return true;
        }
        return ResourceTree.isDescendant(n2, ldd);
    }

    public static boolean JS(int n2) {
        return n2 == laW || n2 == laX || n2 == laY;
    }

    public static boolean JT(int n2) {
        return n2 == lbj || n2 == lbk || n2 == lbl;
    }

    public static int JU(int n2) {
        if (n2 == laW) {
            return lbj;
        }
        if (n2 == laX) {
            return lbk;
        }
        if (n2 == laY) {
            return lbl;
        }
        return -1;
    }

    public static int JV(int n2) {
        if (n2 == lbj) {
            return laW;
        }
        if (n2 == lbk) {
            return laX;
        }
        if (n2 == lbl) {
            return laY;
        }
        return -1;
    }

    public static boolean MA(int n2) {
        return n2 == lbh || n2 == lbi || n2 == lbg || n2 == lKy;
    }

    public static boolean MB(int n2) {
        return n2 == lbb || n2 == lbc || n2 == laZ || n2 == lKw;
    }

    public static boolean JX(int n2) {
        return n2 == lbb || n2 == lbc;
    }

    public static boolean JY(int n2) {
        return n2 == laZ;
    }

    public static boolean JZ(int n2) {
        return n2 == lbm || n2 == lbn;
    }

    public static int Ka(int n2) {
        if (n2 == lbb) {
            return lbm;
        }
        if (n2 == lbc) {
            return lbn;
        }
        return -1;
    }

    public static int Kb(int n2) {
        if (n2 == lbm) {
            return lbb;
        }
        if (n2 == lbn) {
            return lbc;
        }
        return -1;
    }

    public static int MC(int n2) {
        if (lbh == n2) {
            return lbb;
        }
        if (lbi == n2) {
            return lbc;
        }
        if (lbf == n2) {
            return laY;
        }
        if (lbe == n2) {
            return laX;
        }
        if (lbd == n2) {
            return laW;
        }
        if (lbh == n2) {
            return lbb;
        }
        if (lbh == n2) {
            return lbb;
        }
        if (lbg == n2) {
            return laZ;
        }
        if (lKy == n2) {
            return lKw;
        }
        return -1;
    }

    public static boolean Kd(int n2) {
        if (lft.JS(n2)) {
            return true;
        }
        if (lft.JX(n2)) {
            return true;
        }
        return lft.JY(n2);
    }

    public static boolean Ke(int n2) {
        if (lft.JT(n2)) {
            return true;
        }
        return lft.JZ(n2);
    }

    public static boolean MD(int n2) {
        return lKw == n2;
    }

    public static final boolean Kf(int n2) {
        if (n2 == lcT) {
            return true;
        }
        if (ResourceTree.isDescendant(n2, let)) {
            return true;
        }
        if (ResourceTree.isDescendant(n2, lfM)) {
            return true;
        }
        return ResourceTree.isDescendant(n2, laV) && !ResourceTree.isDescendant(n2, lba);
    }

    public static final boolean Kg(int n2) {
        if (ResourceTree.isDescendant(n2, kZy)) {
            return true;
        }
        if (ResourceTree.isDescendant(n2, kZz)) {
            return true;
        }
        if (ResourceTree.isDescendant(n2, kZA)) {
            return true;
        }
        if (ResourceTree.isDescendant(n2, kZB)) {
            return true;
        }
        if (ResourceTree.isDescendant(n2, kZC)) {
            return true;
        }
        if (ResourceTree.isDescendant(n2, kZD)) {
            return true;
        }
        if (ResourceTree.isDescendant(n2, kZE)) {
            return true;
        }
        if (ResourceTree.isDescendant(n2, kZF)) {
            return true;
        }
        if (ResourceTree.isDescendant(n2, kZG)) {
            return true;
        }
        return ResourceTree.isDescendant(n2, kZH);
    }

    public static final boolean Kh(int n2) {
        return n2 == lfj || n2 == lfk || n2 == lfl || n2 == lfm || n2 == lfn || n2 == lfo;
    }

    public static final boolean Ki(int n2) {
        if (!ResourceTree.isDescendant(n2, kYg)) {
            return true;
        }
        if (ResourceTree.isDescendant(n2, kYF)) {
            return !ResourceTree.isDescendant(n2, kYL);
        }
        if (ResourceTree.isDescendant(n2, kYG)) {
            return !ResourceTree.isDescendant(n2, kYN);
        }
        if (ResourceTree.isDescendant(n2, kYH)) {
            return !ResourceTree.isDescendant(n2, kYP);
        }
        if (ResourceTree.isDescendant(n2, kYI)) {
            return !ResourceTree.isDescendant(n2, kYR);
        }
        if (ResourceTree.isDescendant(n2, kYJ)) {
            return !ResourceTree.isDescendant(n2, kYT);
        }
        if (ResourceTree.isDescendant(n2, kYK)) {
            return !ResourceTree.isDescendant(n2, kYV);
        }
        dkh.c(5, "SFResourceConstants", "isMaleResource() Resource '" + ResourceTree.getName(n2) + "' is not a player race.");
        assert (false);
        return false;
    }

    public static final boolean Kj(int n2) {
        return ResourceTree.isDescendant(n2, kYd);
    }

    public static final boolean Kk(int n2) {
        return lft.Kj(n2) || lft.Kn(n2);
    }

    public static final boolean Kl(int n2) {
        if (ResourceTree.isDescendant(n2, lay)) {
            return true;
        }
        return ResourceTree.isDescendant(n2, kZr);
    }

    public static final boolean Km(int n2) {
        if (n2 <= 0) {
            return false;
        }
        if (n2 == leY) {
            return true;
        }
        if (lft.Kg(n2)) {
            return true;
        }
        if (lft.Kl(n2)) {
            return true;
        }
        if (ResourceTree.isDescendant(n2, kZY)) {
            return true;
        }
        if (ResourceTree.isDescendant(n2, laD)) {
            return true;
        }
        return ResourceTree.isDescendant(n2, lgW);
    }

    public static final boolean Kn(int n2) {
        if (n2 <= 0) {
            return false;
        }
        if (ResourceTree.isDescendant(n2, kYg)) {
            return true;
        }
        return n2 == kXY;
    }

    public static final boolean Ko(int n2) {
        return n2 == laS || n2 == laT || n2 == laU;
    }

    public static final boolean Kp(int n2) {
        if (n2 <= 0) {
            return false;
        }
        return ResourceTree.isDescendant(n2, lcS);
    }

    public static final boolean Kq(int n2) {
        return ResourceTree.isDescendant(n2, kYg);
    }

    public static final boolean Kr(int n2) {
        cex cex2 = (cex)ResourceTree.pi(n2);
        if (cex2 == null) {
            return false;
        }
        return cex2.zu();
    }

    public static final boolean Ks(int n2) {
        if (n2 <= 0) {
            return false;
        }
        if (lft.ce(n2, 1328)) {
            return true;
        }
        return lft.JH(n2) != null;
    }

    public static final boolean Kt(int n2) {
        return !ResourceTree.isDescendant(n2, laa);
    }

    public static final boolean Ku(int n2) {
        if (lft.Kv(n2)) {
            return true;
        }
        if (ResourceTree.isDescendant(n2, laa)) {
            return true;
        }
        return ResourceTree.isDescendant(n2, lay);
    }

    public static final boolean Kv(int n2) {
        if (n2 <= 0) {
            return false;
        }
        if (ResourceTree.isDescendant(n2, law)) {
            if (n2 == lfp) {
                return true;
            }
            if (n2 == lfr) {
                return true;
            }
            if (n2 == lfs) {
                return true;
            }
            if (n2 == lft) {
                return true;
            }
            if (n2 == lfu) {
                return true;
            }
        } else if (n2 == lfq) {
            return true;
        }
        return false;
    }

    public static final boolean ch(int n2, int n3) {
        if (n2 <= 0) {
            return false;
        }
        if (n3 <= 0) {
            return false;
        }
        if (ResourceTree.isDescendant(n2, kYe)) {
            return n3 == 352;
        }
        return !ResourceTree.isDescendant(n2, lde);
    }

    public static final boolean Kw(int n2) {
        if (ResourceTree.isDescendant(n2, kZU)) {
            return true;
        }
        return ResourceTree.isDescendant(n2, lah);
    }

    public static final boolean Kx(int n2) {
        return ResourceTree.isDescendant(n2, laJ);
    }

    public static final boolean Ky(int n2) {
        return ResourceTree.isDescendant(n2, kYk);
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

    public static final boolean Kz(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFResourceConstants", "needsPaperdollItemMap() ResourceType is invalid.");
            return false;
        }
        if (ResourceTree.isDescendant(n2, kYg)) {
            return true;
        }
        return ResourceTree.isDescendant(n2, kYX);
    }

    private static final int rB(String string) {
        if (string == null) {
            dkh.c(5, "SFResourceConstants", "getResourceTypeFromInventoryFileName() FileName is null.");
            return -1;
        }
        if (!(string = string.toLowerCase()).startsWith(lhc)) {
            dkh.c(5, "SFResourceConstants", "getResourceTypeFromInventoryFileName() FileName does not start with 'inv_'");
            return -1;
        }
        if (!string.endsWith(lhd)) {
            dkh.c(5, "SFResourceConstants", "getResourceTypeFromInventoryFileName() FileName does not end with '.xml'");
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
            byte[] byArray = kqo.qD("bitmap/" + string);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
            hpg hpg2 = new hpg();
            hpg2.read(byteArrayInputStream);
            if (hpg2.btX() != 24) {
                throw new InvalidObjectException("expected 24 bits per pixel");
            }
            if (hpg2.getHeight() != 1) {
                throw new InvalidObjectException("expected 1 pixel height");
            }
            byteArrayInputStream.close();
            byte[] byArray2 = hpg2.btY();
            SFColorRGBA[] sFColorRGBAArray = new SFColorRGBA[hpg2.getWidth()];
            int n2 = 0;
            for (int i2 = 0; i2 < sFColorRGBAArray.length; ++i2) {
                int n3 = byArray2[n2++] & 0xFF;
                int n4 = byArray2[n2++] & 0xFF;
                int n5 = byArray2[n2++] & 0xFF;
                sFColorRGBAArray[i2] = new SFColorRGBA((float)n5 / 255.0f, (float)n4 / 255.0f, (float)n3 / 255.0f, 1.0f);
            }
            return sFColorRGBAArray;
        }
        catch (Exception exception) {
            dkh.c(5, "SFResourceConstants", "loadColorBitmap() SliderBitmap [" + string + "] not found. Color customization wil not work. Error: " + exception);
            return new SFColorRGBA[]{SFColorRGBA.BRIGHT_WHITE};
        }
    }

    static {
        lhn = lhm.length();
        lhu = null;
        lhv = null;
        lhw = kvs.Il(6);
        lhx = kvs.Il(6);
        lhy = kvs.cgz();
        ResourceTree = hsj.bvJ();
    }
}

