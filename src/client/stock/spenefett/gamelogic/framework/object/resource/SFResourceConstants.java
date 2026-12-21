// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.resource;

import java.io.ByteArrayInputStream;
import java.io.InvalidObjectException;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.interaction.quest.utils.QuestMarkerTypes;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants$SpawnClass;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class SFResourceConstants {
    public static int ubv = 8;
    public static int ubw;
    public static int ubx;
    public static int uby;
    public static int ubz;
    public static int clkc;
    public static int clkd;
    public static int conj;
    public static int cifv;
    public static int conk;
    public static int conl;
    public static int conm;
    public static int conn;
    public static int cono;
    public static int conp;
    public static int conq;
    public static int conr;
    public static int cons;
    public static int cont;
    public static int conu;
    public static int conv;
    public static int uca;
    public static int ucb;
    public static int ucc;
    public static int ucd;
    public static int uce;
    public static int ucf;
    public static int ucg;
    public static int uch;
    public static int uci;
    public static int ucj;
    public static int uck;
    public static int ucl;
    public static int ucm;
    public static int ucn;
    public static int uco;
    public static int ucp;
    public static int ucq;
    public static int ucr;
    public static int ucs;
    public static int conw;
    public static int uct;
    public static int ucu;
    public static int ucv;
    public static int ucw;
    public static int ucx;
    public static int ucy;
    public static int ucz;
    public static int uda;
    public static int udb;
    public static int udc;
    public static int udd;
    public static int ude;
    public static int udf;
    public static int udg;
    public static int udh;
    public static int udi;
    public static int udj;
    public static int udk;
    public static int udl;
    public static int udm;
    public static int udn;
    public static int udo;
    public static int udp;
    public static int udq;
    public static int conx;
    public static int udr;
    public static int uds;
    public static int udt;
    public static int udu;
    public static int udv;
    public static int udw;
    public static int udx;
    public static int udy;
    public static int udz;
    public static int uea;
    public static int ueb;
    public static int uec;
    public static int cony;
    public static int ckrf;
    public static int ckrg;
    public static int ckrh;
    public static int clke;
    public static int clkf;
    public static int conz;
    public static int cooa;
    public static int coob;
    public static int cooc;
    public static int cood;
    public static int ued;
    public static int uee;
    public static int uef;
    public static int ueg;
    public static int ueh;
    public static int uei;
    public static int uej;
    public static int uek;
    public static int uel;
    public static int uem;
    public static int uen;
    public static int ueo;
    public static int uep;
    public static int ueq;
    public static int uer;
    public static int ues;
    public static int uet;
    public static int ueu;
    public static int uev;
    public static int uew;
    public static int uex;
    public static int uey;
    public static int uez;
    public static int ufa;
    public static int ufb;
    public static int ufc;
    public static int ufd;
    public static int ufe;
    public static int uff;
    public static int ufg;
    public static int ufh;
    public static int ufi;
    public static int ufj;
    public static int ufk;
    public static int ufl;
    public static int ufm;
    public static int ufn;
    public static int ufo;
    public static int ufp;
    public static int ufq;
    public static int ufr;
    public static int ufs;
    public static int uft;
    public static int ufu;
    public static int ufv;
    public static int ufw;
    public static int ufx;
    public static int ufy;
    public static int ufz;
    public static int uga;
    public static int ugb;
    public static int ugc;
    public static int ugd;
    public static int uge;
    public static int ugf;
    public static int ugg;
    public static int ugh;
    public static int ugi;
    public static int ugj;
    public static int ugk;
    public static int ugl;
    public static int ugm;
    public static int ugn;
    public static int ugo;
    public static int ugp;
    public static int ugq;
    public static int ugr;
    public static int ugs;
    public static int ugt;
    public static int ugu;
    public static int ugv;
    public static int ugw;
    public static int ugx;
    public static int ugy;
    public static int ugz;
    public static int uha;
    public static int uhb;
    public static int uhc;
    public static int uhd;
    public static int uhe;
    public static int uhf;
    public static int uhg;
    public static int uhh;
    public static int uhi;
    public static int uhj;
    public static int uhk;
    public static int uhl;
    public static int uhm;
    public static int uhn;
    public static int uho;
    public static int uhp;
    public static int uhq;
    public static int uhr;
    public static int uhs;
    public static int uht;
    public static int uhu;
    public static int uhv;
    public static int uhw;
    public static int uhx;
    public static int uhy;
    public static int uhz;
    public static int uia;
    public static int uib;
    public static int uic;
    public static int uid;
    public static int uie;
    public static int uif;
    public static int uig;
    public static int uih;
    public static int uii;
    public static int uij;
    public static int uik;
    public static int uil;
    public static int uim;
    public static int uin;
    public static int uio;
    public static int uip;
    public static int uiq;
    public static int uir;
    public static int uis;
    public static int uit;
    public static int uiu;
    public static int uiv;
    public static int uiw;
    public static int uix;
    public static int uiy;
    public static int uiz;
    public static int uja;
    public static int ujb;
    public static int ujc;
    public static int ujd;
    public static int uje;
    public static int ujf;
    public static int ujg;
    public static int ujh;
    public static int uji;
    public static int ujj;
    public static int ujk;
    public static int ujl;
    public static int ujm;
    public static int ujn;
    public static int ujo;
    public static int ujp;
    public static int ujq;
    public static int ujr;
    public static int ujs;
    public static int ujt;
    public static int uju;
    public static int ujv;
    public static int cjgr;
    public static int ujw;
    public static int ujx;
    public static int ujy;
    public static int ujz;
    public static int uka;
    public static int ukb;
    public static int ukc;
    public static int ukd;
    public static int uke;
    public static int ukf;
    public static int ukg;
    public static int ukh;
    public static int uki;
    public static int ukj;
    public static int ukk;
    public static int ukl;
    public static int ukm;
    public static int ukn;
    public static int uko;
    public static int ukp;
    public static int ukq;
    public static int ukr;
    public static int uks;
    public static int ukt;
    public static int uku;
    public static int ukv;
    public static int ccpf;
    public static int ukw;
    public static int ukx;
    public static int uky;
    public static int ukz;
    public static int ula;
    public static int ulb;
    public static int ulc;
    public static int cooe;
    public static int uld;
    public static int ule;
    public static int cdju;
    public static int cdjv;
    public static int cigk;
    public static int ulf;
    public static int ulg;
    public static int ulh;
    public static int cjgs;
    public static int uli;
    public static int ulj;
    public static int ulk;
    public static int ull;
    public static int ulm;
    public static int uln;
    public static int ulo;
    public static int ulp;
    public static int ulq;
    public static int ulr;
    public static int uls;
    public static int ult;
    public static int aybg;
    public static int ulu;
    public static int ulv;
    public static int ulw;
    public static int ulx;
    public static int uly;
    public static int ulz;
    public static int uma;
    public static int umb;
    public static int umc;
    public static int umd;
    public static int ume;
    public static int umf;
    public static int umg;
    public static int umh;
    public static int umi;
    public static int umj;
    public static int umk;
    public static int uml;
    public static int umm;
    public static int umn;
    public static int umo;
    public static int ump;
    public static int umq;
    public static int umr;
    public static int ums;
    public static int umt;
    public static int umu;
    public static int umv;
    public static int umw;
    public static int umx;
    public static int umy;
    public static int umz;
    public static int una;
    public static int unb;
    public static int unc;
    public static int und;
    public static int une;
    public static int unf;
    public static int ung;
    public static int unh;
    public static int uni;
    public static int unj;
    public static int unk;
    public static int unl;
    public static int unm;
    public static int unn;
    public static int uno;
    public static int unp;
    public static int unq;
    public static int unr;
    public static int cebo;
    public static int cebp;
    public static int cebq;
    public static int uns;
    public static int unt;
    public static int unu;
    public static int unv;
    public static int unw;
    public static int unx;
    public static int uny;
    public static int unz;
    public static int uoa;
    public static int uob;
    public static int uoc;
    public static int uod;
    public static int uoe;
    public static int uof;
    public static int uog;
    public static int uoh;
    public static int uoi;
    public static int uoj;
    public static int uok;
    public static int uol;
    public static int uom;
    public static int uon;
    public static int uoo;
    public static int uop;
    public static int uoq;
    public static int uor;
    public static int uos;
    public static int coof;
    public static int coog;
    public static int uot;
    public static int uou;
    public static int uov;
    public static int uow;
    public static int uox;
    public static int uoy;
    public static int uoz;
    public static int upa;
    public static int upb;
    public static int upc;
    public static int upd;
    public static int upe;
    public static int upf;
    public static int upg;
    public static int uph;
    public static int upi;
    public static int upj;
    public static int upk;
    public static int upl;
    public static int upm;
    public static int upn;
    public static int upo;
    public static int upp;
    public static int upq;
    public static int upr;
    public static int ups;
    public static int upt;
    public static int upu;
    public static int upv;
    public static int upw;
    public static int upx;
    public static int upy;
    public static int upz;
    public static int uqa;
    public static int uqb;
    public static int uqc;
    public static int uqd;
    public static int uqe;
    public static int uqf;
    public static int cooh;
    public static int cooi;
    public static int uqg;
    public static int uqh;
    public static int uqi;
    public static int uqj;
    public static int uqk;
    public static int uql;
    public static int uqm;
    public static int uqn;
    public static int uqo;
    public static int uqp;
    public static int uqq;
    public static int uqr;
    public static int uqs;
    public static int uqt;
    public static int uqu;
    public static int uqv;
    public static int uqw;
    public static int uqx;
    public static int uqy;
    public static int uqz;
    public static int ura;
    public static int urb;
    public static int urc;
    public static int urd;
    public static int ure;
    public static int urf;
    public static int urg;
    public static int urh;
    public static int uri;
    public static int urj;
    public static int urk;
    public static int url;
    public static int urm;
    public static int urn;
    public static int uro;
    public static int urp;
    public static int urq;
    public static int urr;
    public static int urs;
    public static int urt;
    public static int uru;
    public static int urv;
    public static int urw;
    public static int urx;
    public static int ury;
    public static int urz;
    public static int cooj;
    public static int usa;
    public static int usb;
    public static int usc;
    public static int usd;
    public static int use;
    public static int usf;
    public static int usg;
    public static int ush;
    public static int usi;
    public static int usj;
    public static int usk;
    public static int usl;
    public static int usm;
    public static int usn;
    public static int uso;
    public static int usp;
    public static int usq;
    public static int usr;
    public static int uss;
    public static int ust;
    public static int usu;
    public static int usv;
    public static int usw;
    public static int usx;
    public static int usy;
    public static int usz;
    public static int uta;
    public static int utb;
    public static int utc;
    public static int utd;
    public static int ute;
    public static int utf;
    public static int utg;
    public static int uth;
    public static int uti;
    public static int utj;
    public static int utk;
    public static int utl;
    public static int utm;
    public static int utn;
    public static int uto;
    public static int utp;
    public static int utq;
    public static int utr;
    public static int uts;
    public static int utt;
    public static int utu;
    public static int utv;
    public static int utw;
    public static int utx;
    public static int uty;
    public static int utz;
    public static int uua;
    public static int uub;
    public static int uuc;
    public static int uud;
    public static int uue;
    public static int uuf;
    public static int uug;
    public static int uuh;
    public static int uui;
    public static int uuj;
    public static int uuk;
    public static int uul;
    public static int uum;
    public static int uun;
    public static int uuo;
    public static int uup;
    public static int uuq;
    public static int uur;
    public static int uus;
    public static int uut;
    public static int uuu;
    public static int uuv;
    public static int uuw;
    public static int uux;
    public static int uuy;
    public static int uuz;
    public static int uva;
    public static int uvb;
    public static int uvc;
    public static int uvd;
    public static int uve;
    public static int uvf;
    public static int uvg;
    public static int uvh;
    public static int uvi;
    public static int uvj;
    public static int uvk;
    public static int uvl;
    public static int uvm;
    public static int uvn;
    public static int uvo;
    public static int uvp;
    public static int uvq;
    public static int uvr;
    public static int uvs;
    public static int uvt;
    public static int uvu;
    public static int uvv;
    public static int uvw;
    public static int uvx;
    public static int uvy;
    public static int uvz;
    public static int uwa;
    public static int uwb;
    public static int uwc;
    public static int uwd;
    public static int uwe;
    public static int uwf;
    public static int uwg;
    public static int uwh;
    public static int uwi;
    public static int uwj;
    public static int uwk;
    public static int uwl;
    public static int uwm;
    public static int uwn;
    public static int uwo;
    public static int uwp;
    public static int uwq;
    public static int uwr;
    public static int uws;
    public static int uwt;
    public static int uwu;
    public static int uwv;
    public static int uww;
    public static int uwx;
    public static int uwy;
    public static int uwz;
    public static int uxa;
    public static int uxb;
    public static int uxc;
    public static int uxd;
    public static int uxe;
    public static int uxf;
    public static int uxg;
    public static int uxh;
    public static int uxi;
    public static int cebr;
    public static int cebs;
    public static int cebt;
    public static int cebu;
    public static int cebv;
    public static int cebw;
    public static int uxj;
    public static int uxk;
    public static int uxl;
    public static int uxm;
    public static int uxn;
    public static int uxo;
    public static int uxp;
    public static int uxq;
    public static int uxr;
    public static int uxs;
    public static int uxt;
    public static int[] ccpg;
    public static int uxu;
    public static int uxv;
    public static int uxw;
    public static int uxx;
    public static int uxy;
    public static int uxz;
    public static int uya;
    public static int uyb;
    public static int uyc;
    public static int uyd;
    public static int uye;
    public static int uyf;
    public static int uyg;
    public static int uyh;
    public static int uyi;
    public static int uyj;
    public static int uyk;
    public static int uyl;
    public static int uym;
    public static int uyn;
    public static int uyo;
    public static int uyp;
    public static int uyq;
    public static int uyr;
    public static int uys;
    public static int uyt;
    public static int uyu;
    public static int uyv;
    public static int uyw;
    public static int uyx;
    public static int uyy;
    public static int uyz;
    public static int uza;
    public static int uzb;
    public static int uzc;
    public static int uzd;
    public static int uze;
    public static int uzf;
    public static int uzg;
    public static int uzh;
    public static int uzi;
    public static int uzj;
    public static int uzk;
    public static int uzl;
    public static int uzm;
    public static int uzn;
    public static int uzo;
    public static int uzp;
    public static int uzq;
    public static int uzr;
    public static int uzs;
    public static int uzt;
    public static int uzu;
    public static int uzv;
    public static int uzw;
    public static int uzx;
    public static int uzy;
    public static int uzz;
    public static int vaa;
    public static int vab;
    public static int vac;
    public static int vad;
    public static int vae;
    public static int vaf;
    public static int vag;
    public static int vah;
    public static int vai;
    public static int vaj;
    public static int vak;
    public static int val;
    public static int vam;
    public static int van;
    public static int vao;
    public static int cook;
    public static int vap;
    public static int vaq;
    public static int vas;
    public static int vat;
    public static int vau;
    public static int vav;
    public static int vaw;
    public static int vax;
    public static int vay;
    public static int vaz;
    public static int vba;
    public static int vbb;
    public static int vbc;
    public static int vbd;
    public static int vbe;
    public static int vbf;
    public static int vbg;
    public static int vbh;
    public static int vbi;
    public static int vbj;
    public static int vbk;
    public static int vbl;
    public static int vbm;
    public static int vbn;
    public static int vbo;
    public static int vbp;
    public static int vbq;
    public static int vbr;
    public static int vbs;
    public static int vbt;
    public static int vbu;
    public static int vbv;
    public static int vbw;
    public static int vbx;
    public static int vby;
    public static int vbz;
    public static int vca;
    public static int vcb;
    public static int vcc;
    public static int vcd;
    public static int vce;
    public static int vcf;
    public static int vcg;
    public static int vch;
    public static int vci;
    public static int vcj;
    public static int vck;
    public static int vcl;
    public static int vcm;
    public static int vcn;
    public static int vco;
    public static int vcp;
    public static int vcq;
    public static int vcr;
    public static int vcs;
    public static int vct;
    public static int vcu;
    public static int vcv;
    public static int vcw;
    public static int vcx;
    public static int vcy;
    public static int vcz;
    public static int vda;
    public static int vdb;
    public static int vdc;
    public static int vdd;
    public static int vde;
    public static int vdf;
    public static int vdg;
    public static int vdh;
    public static int vdi;
    public static int vdj;
    public static int vdk;
    public static int vdl;
    public static int vdm;
    public static int vdn;
    public static int vdo;
    public static int vdp;
    public static int vdq;
    public static int vdr;
    public static int vds;
    public static int vdt;
    public static int vdu;
    public static int vdv;
    public static int vdw;
    public static int vdx;
    public static int vdy;
    public static int vdz;
    public static int vea;
    public static int veb;
    public static int vec;
    public static int ved;
    public static int vee;
    public static int vef;
    public static int veg;
    public static int veh;
    public static int vei;
    public static int vej;
    public static int vek;
    public static int vel;
    public static int vem;
    public static int ven;
    public static int veo;
    public static int vep;
    public static int veq;
    public static int ver;
    public static int ves;
    public static int vet;
    public static int veu;
    public static int vev;
    public static int vew;
    public static int vex;
    public static int vey;
    public static int vez;
    public static int vfa;
    public static int vfb;
    public static int vfc;
    public static int vfd;
    public static int vfe;
    public static int vff;
    public static int vfg;
    public static int vfh;
    public static int vfi;
    public static int vfj;
    public static int vfk;
    public static int vfl;
    public static int vfm;
    public static int vfn;
    public static int vfo;
    public static int vfp;
    public static int vfq;
    public static int vfr;
    public static int vfs;
    public static int vft;
    public static int vfu;
    public static int vfv;
    public static int vfw;
    public static int vfx;
    public static int vfy;
    public static int vfz;
    public static int vga;
    public static int vgb;
    public static int vgc;
    public static int vgd;
    public static int vge;
    public static int vgf;
    public static int vgg;
    public static int vgh;
    public static int vgi;
    public static int vgj;
    public static int vgk;
    public static int vgl;
    public static int vgm;
    public static int vgn;
    public static int vgo;
    public static int vgp;
    public static int vgq;
    public static int vgr;
    public static int vgs;
    public static int vgt;
    public static int vgu;
    public static int vgv;
    public static int vgw;
    public static int vgx;
    public static int vgy;
    public static int vgz;
    public static int vha;
    public static int vhb;
    public static int vhc;
    public static int vhd;
    public static int vhe;
    public static final String vhf = "inv_default.xml";
    public static final String vhg = "animations";
    public static final String vhh = "animations/";
    public static final String vhi = "r_Figurine ";
    public static final String vhj = "inv_";
    public static final String vhk = ".xml";
    public static final String vhl = " Base";
    private static final String vhm = "AquaticMonsterStateManager.xml";
    private static final String vhn = "BoatStateManager.xml";
    private static final String vho = "FlyingMonsterStateManager.xml";
    private static final String vhp = "GroundedMonsterStateManager.xml";
    private static final String vhq = "MountStateManager.xml";
    private static final String vhr = "PlayerStateManager.xml";
    private static final String vhs = "WarhulkStateManager.xml";
    public static final String vht = "r_obelisk_";
    public static final String vhu = "r_";
    public static final int vhv;
    public static final String cool = "display_name_";
    public static final String coom = "display_name_plural_";
    public static final float vhw = 200.0f;
    public static final float vhx = 2.0f;
    public static final float vhy = 80.0f;
    public static final int vhz = 1;
    private static int[] via;
    public static Map vib;
    public static Map vic;
    public static List vid;
    public static List vie;
    private static final Map vif;
    public static SFListItemTree ResourceTree;
    private static def vig;
    private static final boolean vih = false;
    public static int vii;
    public static int vij;
    public static int vik;
    public static int vil;
    public static int vim;
    public static int vin;
    public static int vio;
    public static int vip;
    public static int viq;
    public static int vir;
    public static int vis;
    public static int vit;
    public static deo[] viu;
    public static final float cklf = 150.0f;
    public static final float cklg = 300.0f;
    public static final float cklh = 400.0f;
    public static final float ckli = 700.0f;
    public static final String[] cklj;
    public static final String[] cklk;
    private static final Set coon;
    public static final int[] viv;
    public static final int[] viw;
    private static final rnc cooo;
    private static final String[] coop;
    private static int[] cooq;
    public static int uas;
    private static final Map cigl;

    private SFResourceConstants() {
    }

    public static final void igi() {
        Object object;
        block10: {
            ubw = SFResourceConstants.apv("r_Unique Materials");
            ubx = SFResourceConstants.apv("r_Personal Bank Extension");
            uby = SFResourceConstants.apv("r_Title Scroll");
            ubz = SFResourceConstants.apv("r_Item Skin Scroll");
            clkc = SFResourceConstants.cej("r_Spell Skin Scroll");
            clkd = SFResourceConstants.cej("r_Emote Scroll");
            conj = SFResourceConstants.cej("r_Mount Skin Scroll");
            cifv = SFResourceConstants.cej("r_Ancient Essence");
            conk = SFResourceConstants.cej("r_Mastery Orb");
            conl = SFResourceConstants.cej("r_Ancient Orb");
            conm = SFResourceConstants.cej("r_Slayer Cache Key");
            conn = SFResourceConstants.cej("r_Slayer Contract Slot");
            cono = SFResourceConstants.cej("r_Slayer Extra Talisman Slot");
            conp = SFResourceConstants.cej("r_Slayer Slow Recall");
            String[] stringArray = rnv.cosx;
            conq = SFResourceConstants.cej("r_Slayer Talisman " + stringArray[1]);
            conr = SFResourceConstants.cej("r_Slayer Talisman " + stringArray[2]);
            cons = SFResourceConstants.cej("r_Slayer Talisman " + stringArray[3]);
            cont = SFResourceConstants.cej("r_Slayer Talisman " + stringArray[4]);
            conu = SFResourceConstants.cej("r_Slayer Talisman " + stringArray[5]);
            conv = SFResourceConstants.cej("r_Slayer Cache");
            uca = SFResourceConstants.apv("r_Titles");
            ucb = SFResourceConstants.apv("r_Exterior Objects");
            ucc = SFResourceConstants.apv("r_Interior Objects");
            ucd = SFResourceConstants.apv("r_Aquatic Monsters");
            uce = SFResourceConstants.apv("r_Corpses");
            conw = SFResourceConstants.aql("r_mage totem tutorial");
            ucf = SFResourceConstants.apv("r_Dragons");
            ucg = SFResourceConstants.apv("r_Fauna");
            uch = SFResourceConstants.apv("r_Flying Monsters");
            uci = SFResourceConstants.apv("r_Gankable Player");
            ucj = SFResourceConstants.apv("r_Gankables");
            uck = SFResourceConstants.apv("r_Grounded Monsters");
            ucl = SFResourceConstants.apv("r_Living Creatures");
            ucm = SFResourceConstants.apv("r_Monster Corpse");
            ucn = SFResourceConstants.apv("r_Monsters");
            uco = SFResourceConstants.apv("r_Mounts");
            ucp = SFResourceConstants.apv("r_Player Corpse");
            ucq = SFResourceConstants.apv("r_Player Dropped Item");
            ucr = SFResourceConstants.apv("r_Player Dropped Container");
            ucs = SFResourceConstants.apv("r_Player Races");
            uct = SFResourceConstants.apv("r_Water Dwellers");
            ucu = SFResourceConstants.apv("r_Water Floaters");
            ucv = SFResourceConstants.apv("r_Svartdvergir Doombringer");
            uea = SFResourceConstants.apv("r_Humanoids");
            ucw = SFResourceConstants.apv("r_Wildlife");
            ucx = SFResourceConstants.apv("r_Wildlife Small");
            ucy = SFResourceConstants.apv("r_Destroyable Monster Structures");
            ueb = SFResourceConstants.apv("r_Store Items");
            uec = SFResourceConstants.apv("r_Game Time Token");
            ckrf = SFResourceConstants.cej("r_ut_Game Time Token");
            cony = SFResourceConstants.cej("r_Lifetime Token");
            ckrg = SFResourceConstants.cej("r_ut_Title Scroll");
            ckrh = SFResourceConstants.cej("r_ut_Item Skin Scroll");
            clke = SFResourceConstants.cej("r_ut_Spell Skin Scroll");
            clkf = SFResourceConstants.cej("r_ut_Emote Scroll");
            conz = SFResourceConstants.cej("r_ut_Mount Skin Scroll");
            cooa = SFResourceConstants.cej("r_ut_XP Boost 1 Hour");
            coob = SFResourceConstants.cej("r_ut_XP Boost 3 Hours");
            cooc = SFResourceConstants.cej("r_ut_XP Boost 8 Hours");
            cood = SFResourceConstants.cej("r_ut_toy_the_white_rabbit");
            ued = SFResourceConstants.apv("r_Loadout Slot Token");
            uee = SFResourceConstants.apv("r_Loadout Slot Token 5");
            uef = SFResourceConstants.apv("r_character alteration token");
            ueg = SFResourceConstants.apv("r_name change token");
            ueh = SFResourceConstants.apv("r_clan name change token");
            uei = SFResourceConstants.apv("r_name history veiling token");
            uej = SFResourceConstants.apv("r_special effect help me");
            uek = SFResourceConstants.apv("r_special effect help me female");
            ucz = SFResourceConstants.apv("r_Papyrus Bush");
            uda = SFResourceConstants.apv("r_Flatsedge Bush");
            udb = SFResourceConstants.apv("r_Mushroom Patch");
            udc = SFResourceConstants.apv("r_Animals");
            udd = SFResourceConstants.apv("r_Stone Golems");
            ude = SFResourceConstants.apv("r_Ice Golems");
            udf = SFResourceConstants.apv("r_Stone Golem Rock");
            udg = SFResourceConstants.apv("r_Ice Golem Cage");
            udh = SFResourceConstants.apv("r_Ice Golem Platform");
            udi = SFResourceConstants.apv("r_Burrow Worm");
            udj = SFResourceConstants.apv("r_Gorra Dar");
            udk = SFResourceConstants.apv("r_Gorra Slave");
            udl = SFResourceConstants.apv("r_Dragon Ice");
            udm = SFResourceConstants.apv("r_Dragon Fire");
            udn = SFResourceConstants.apv("r_Hags");
            udo = SFResourceConstants.apv("r_Shades");
            udp = SFResourceConstants.apv("r_Ghosts");
            udq = SFResourceConstants.apv("r_Goblins Common");
            conx = SFResourceConstants.apv("r_Quest Guard Break");
            udr = SFResourceConstants.apv("r_Kobolds");
            uds = SFResourceConstants.apv("r_Akathars");
            udt = SFResourceConstants.apv("r_Trolls");
            udu = SFResourceConstants.apv("r_Zombies");
            udv = SFResourceConstants.apv("r_Demon");
            udx = SFResourceConstants.apv("r_Demon Stone");
            udw = SFResourceConstants.apv("r_Devil");
            udy = SFResourceConstants.apv("r_Menhirs");
            udz = SFResourceConstants.apv("r_Kraken");
            uel = SFResourceConstants.apv("r_Alfar");
            uem = SFResourceConstants.apv("r_Dwarves");
            uen = SFResourceConstants.apv("r_Humans");
            ueo = SFResourceConstants.apv("r_Mahirim");
            uep = SFResourceConstants.apv("r_Mirdain");
            ueq = SFResourceConstants.apv("r_Orks");
            uer = SFResourceConstants.apv("r_Alfar Female");
            ues = SFResourceConstants.apv("r_Alfar Male");
            uet = SFResourceConstants.apv("r_Dwarf Female");
            ueu = SFResourceConstants.apv("r_Dwarf Male");
            uev = SFResourceConstants.apv("r_Human Female");
            uew = SFResourceConstants.apv("r_Human Male");
            uex = SFResourceConstants.apv("r_Mahirim Female");
            uey = SFResourceConstants.apv("r_Mahirim Male");
            uez = SFResourceConstants.apv("r_Mirdain Female");
            ufa = SFResourceConstants.apv("r_Mirdain Male");
            ufb = SFResourceConstants.apv("r_Ork Female");
            ufc = SFResourceConstants.apv("r_Ork Male");
            ufd = SFResourceConstants.apv("r_NPC");
            ufe = SFResourceConstants.apv("r_NPC Alfars");
            uff = SFResourceConstants.apv("r_NPC Dwarves");
            ufg = SFResourceConstants.apv("r_NPC Humans");
            ufh = SFResourceConstants.apv("r_NPC Mahirims");
            ufi = SFResourceConstants.apv("r_NPC Mirdains");
            ufj = SFResourceConstants.apv("r_NPC Orks");
            ufk = SFResourceConstants.apv("r_NPC Alfar Elder Male");
            ufl = SFResourceConstants.apv("r_NPC Alfar Elder Male_2");
            ufm = SFResourceConstants.apv("r_NPC Dwarf Elder Male");
            ufn = SFResourceConstants.apv("r_NPC Dwarf Elder Male_2");
            ufo = SFResourceConstants.apv("r_NPC Human Elder Male");
            ufp = SFResourceConstants.apv("r_NPC Human Elder Male_2");
            ufq = SFResourceConstants.apv("r_NPC Mahirim Elder Male");
            ufr = SFResourceConstants.apv("r_NPC Mahirim Elder Male_2");
            ufs = SFResourceConstants.apv("r_NPC Mirdain Elder Male");
            uft = SFResourceConstants.apv("r_NPC Mirdain Elder Male_2");
            ufu = SFResourceConstants.apv("r_NPC Ork Elder Male");
            ufv = SFResourceConstants.apv("r_NPC Ork Elder Male_2");
            ufw = SFResourceConstants.apv("r_NPC Alfar Robe Female");
            ufx = SFResourceConstants.apv("r_NPC Dwarf Robe Female");
            ufy = SFResourceConstants.apv("r_NPC Human Robe Female");
            ufz = SFResourceConstants.apv("r_NPC Mahirim Robe Female");
            uga = SFResourceConstants.apv("r_NPC Mirdain Robe Female");
            ugb = SFResourceConstants.apv("r_NPC Ork Robe Female");
            ugc = SFResourceConstants.apv("r_Item Packages");
            ugd = SFResourceConstants.apv("r_Axes");
            uge = SFResourceConstants.apv("r_Bows");
            ugf = SFResourceConstants.apv("r_Clubs");
            ugg = SFResourceConstants.apv("r_Greataxes");
            ugh = SFResourceConstants.apv("r_Greatclubs");
            ugi = SFResourceConstants.apv("r_Greatswords");
            ugj = SFResourceConstants.apv("r_Grenades");
            ugl = SFResourceConstants.apv("r_Grenade_05");
            ugk = SFResourceConstants.apv("r_Grenade_04");
            ugm = SFResourceConstants.apv("r_Knives");
            ugn = SFResourceConstants.apv("r_Magic Staffs");
            ugo = SFResourceConstants.apv("r_Melee Weapons");
            ugp = SFResourceConstants.apv("r_Natural Magic Staffs");
            ugq = SFResourceConstants.apv("r_Natural Melee Weapons");
            ugr = SFResourceConstants.apv("r_Natural Ranged Weapons");
            ugs = SFResourceConstants.apv("r_Natural Weapons");
            ugt = SFResourceConstants.apv("r_Polearms");
            ugu = SFResourceConstants.apv("r_Sithras");
            ugv = SFResourceConstants.apv("r_Swords");
            ugw = SFResourceConstants.apv("r_Throwable Weapons");
            ugx = SFResourceConstants.apv("r_Weapons");
            ugy = SFResourceConstants.apv("r_Siege Weapons");
            vdb = SFResourceConstants.apv("r_player vendor cart");
            vdc = SFResourceConstants.apv("r_maintenance deed_hamlet");
            vdd = SFResourceConstants.apv("r_maintenance deed_city");
            ugz = SFResourceConstants.apv("r_Default Axes");
            uha = SFResourceConstants.apv("r_Default Bows");
            uhb = SFResourceConstants.apv("r_Default Clubs");
            uhc = SFResourceConstants.apv("r_Default Greataxes");
            uhd = SFResourceConstants.apv("r_Default Greatclubs");
            uhe = SFResourceConstants.apv("r_Default Greatswords");
            uhf = SFResourceConstants.apv("r_Default Knives Parent");
            uhg = SFResourceConstants.apv("r_Default Magic Staffs");
            uhh = SFResourceConstants.apv("r_Default Polearms");
            uhi = SFResourceConstants.apv("r_Default Swords");
            uhj = SFResourceConstants.apv("r_Default Tools");
            uhk = SFResourceConstants.apv("r_Aldermoon");
            uhl = SFResourceConstants.apv("r_Dawnstaff");
            uhm = SFResourceConstants.apv("r_Jadetalons");
            uhn = SFResourceConstants.apv("r_Leafblade");
            uho = SFResourceConstants.apv("r_Redreach");
            uhp = SFResourceConstants.apv("r_Rustbeard");
            uhq = SFResourceConstants.apv("r_Shearsword");
            uhr = SFResourceConstants.apv("r_Stormsong");
            uhs = SFResourceConstants.apv("r_Wormtooth");
            uix = SFResourceConstants.apv("r_Conscript Bow");
            uiy = SFResourceConstants.apv("r_Founders Blade");
            uiz = SFResourceConstants.apv("r_Ammo");
            uja = SFResourceConstants.apv("r_Apparel");
            ujb = SFResourceConstants.apv("r_Armor");
            ujc = SFResourceConstants.apv("r_Robes");
            ujd = SFResourceConstants.apv("r_Armor Infernal");
            uje = SFResourceConstants.apv("r_Armor Banded");
            ujf = SFResourceConstants.apv("r_Armor Chain");
            ujg = SFResourceConstants.apv("r_Armor Dragon");
            ujh = SFResourceConstants.apv("r_Armor Full Plate");
            uji = SFResourceConstants.apv("r_Armor Plate");
            ujj = SFResourceConstants.apv("r_Armor Scale");
            ujk = SFResourceConstants.apv("r_Armor Bone");
            ujl = SFResourceConstants.apv("r_Armor Monsters");
            ujm = SFResourceConstants.apv("r_Arrow AntiTank");
            ujn = SFResourceConstants.apv("r_Black Powder");
            ujo = SFResourceConstants.apv("r_Chaldean Black Powder");
            ujp = SFResourceConstants.apv("r_Arrows");
            ujq = SFResourceConstants.apv("r_Arrow_01");
            ujr = SFResourceConstants.apv("r_Arrow_03");
            ujs = SFResourceConstants.apv("r_Elemental Arrows");
            ujt = SFResourceConstants.apv("r_Beards");
            uju = SFResourceConstants.apv("r_Bushes");
            ujv = SFResourceConstants.apv("r_Chests");
            cjgr = SFResourceConstants.apv("r_Beneath Roots Chest");
            ujw = SFResourceConstants.apv("r_Dynamic Chests");
            ujx = SFResourceConstants.apv("r_Dynamic Loot");
            ujz = SFResourceConstants.apv("r_Obelisk Chests");
            uht = SFResourceConstants.apv("r_Heads");
            uhu = SFResourceConstants.apv("r_Head Alfar Female");
            uhv = SFResourceConstants.apv("r_Head Alfar Male");
            uhw = SFResourceConstants.apv("r_Head Dwarf Female");
            uhx = SFResourceConstants.apv("r_Head Dwarf Male");
            uhy = SFResourceConstants.apv("r_Head Human Female");
            uhz = SFResourceConstants.apv("r_Head Human Male");
            uia = SFResourceConstants.apv("r_Head Mahirim Female");
            uib = SFResourceConstants.apv("r_Head Mahirim Male");
            uic = SFResourceConstants.apv("r_Head Mirdain Female");
            uid = SFResourceConstants.apv("r_Head Mirdain Male");
            uie = SFResourceConstants.apv("r_Head Ork Female");
            uif = SFResourceConstants.apv("r_Head Ork Male");
            uig = SFResourceConstants.apv("r_Siharo Darkbinder");
            uih = SFResourceConstants.apv("r_Chieftain Khalos");
            uii = SFResourceConstants.apv("r_Hellfire Juggernaught");
            uij = SFResourceConstants.apv("r_Ironbark the Ancient");
            uik = SFResourceConstants.apv("r_Vlad Duskward");
            uil = SFResourceConstants.apv("r_Void Breaker");
            uim = SFResourceConstants.apv("r_Warlord Choppah");
            uin = SFResourceConstants.apv("r_Ironbeard Heavyfist");
            uio = SFResourceConstants.apv("r_Fenris Alpha");
            uip = SFResourceConstants.apv("r_Hjor the Great");
            uiq = SFResourceConstants.apv("r_Grand Tikoloshe");
            uis = SFResourceConstants.apv("r_Champion Bow");
            uir = SFResourceConstants.apv("r_Champion Warhammer");
            uiu = SFResourceConstants.apv("r_Champion Greatsword");
            uit = SFResourceConstants.apv("r_Champion Greataxe");
            uiv = SFResourceConstants.apv("r_Champion Daggers");
            uiw = SFResourceConstants.apv("r_Champion Polearm");
            ujy = SFResourceConstants.apv("r_Chaos Chest");
            uka = SFResourceConstants.apv("r_Clothing");
            ukb = SFResourceConstants.apv("r_Clothing Monsters");
            ukc = SFResourceConstants.apv("r_Containers");
            ukd = SFResourceConstants.apv("r_Drink");
            uke = SFResourceConstants.apv("r_Ear Accessories");
            ukf = SFResourceConstants.apv("r_Elixirs");
            ukg = SFResourceConstants.apv("r_Nectar of the Gods");
            ukh = SFResourceConstants.apv("r_Enchantment Station");
            uki = SFResourceConstants.apv("r_Laboratory");
            ukj = SFResourceConstants.apv("r_Anvil");
            ukk = SFResourceConstants.apv("r_Oven");
            ukl = SFResourceConstants.apv("r_Smelter");
            ukm = SFResourceConstants.apv("r_Workbench");
            ukn = SFResourceConstants.apv("r_Facial Variations");
            uko = SFResourceConstants.apv("r_Fish");
            ukp = SFResourceConstants.apv("r_Flora");
            ukq = SFResourceConstants.apv("r_Food");
            ukr = SFResourceConstants.apv("r_Holiday Food");
            uks = SFResourceConstants.apv("r_Consumables");
            ukt = SFResourceConstants.apv("r_Attribute Food");
            uku = SFResourceConstants.apv("r_Protection Food");
            ukv = SFResourceConstants.apv("r_Gold");
            ccpf = SFResourceConstants.apv("r_Platinum");
            ukw = SFResourceConstants.apv("r_Global Currency");
            ukx = SFResourceConstants.apv("r_Hair");
            uky = SFResourceConstants.apv("r_Items");
            ukz = SFResourceConstants.apv("r_Keys");
            ula = SFResourceConstants.apv("r_Materials");
            ulb = SFResourceConstants.apv("r_Reagents");
            ulc = SFResourceConstants.apv("r_Dyes");
            cooe = SFResourceConstants.apv("r_Dye Components");
            uld = SFResourceConstants.apv("r_Pigments");
            ule = SFResourceConstants.apv("r_Monster Toys");
            cdju = SFResourceConstants.apv("r_Pets");
            cdjv = SFResourceConstants.apv("r_Pets Flying");
            cigk = SFResourceConstants.apv("r_Companions");
            ulf = SFResourceConstants.apv("r_Mustaches");
            ulg = SFResourceConstants.apv("r_Natural Ammo");
            ulh = SFResourceConstants.apv("r_Portals");
            cjgs = SFResourceConstants.apv("r_Beneath Roots Tree");
            uli = SFResourceConstants.apv("r_Potions");
            ulj = SFResourceConstants.apv("r_Props");
            ulk = SFResourceConstants.apv("r_Terrain");
            uni = SFResourceConstants.apv("r_Generic Prop");
            ull = SFResourceConstants.apv("r_Quest Items");
            ulm = SFResourceConstants.apv("r_Quest Random Reward");
            uln = SFResourceConstants.apv("r_Repair Shard");
            ulo = SFResourceConstants.apv("r_Shields");
            ulp = SFResourceConstants.apv("r_Skin Rare");
            ulq = SFResourceConstants.apv("r_Skin Regular");
            ulr = SFResourceConstants.apv("r_Skinning Items");
            uls = SFResourceConstants.apv("r_Test Resources");
            ult = SFResourceConstants.apv("r_Trees");
            aybg = SFResourceConstants.apv("r_Rocks");
            ulu = SFResourceConstants.apv("r_Tusks");
            ulv = SFResourceConstants.apv("r_Vehicles");
            ulw = SFResourceConstants.apv("r_Visual Features");
            ulx = SFResourceConstants.apv("r_Workstations");
            uly = SFResourceConstants.apv("r_Dynamic Workstations");
            ulz = SFResourceConstants.apv("r_Treasure Map Items");
            uma = SFResourceConstants.apv("r_Treasure Map Item");
            umb = SFResourceConstants.apv("r_Small Treasure Map Item");
            umc = SFResourceConstants.apv("r_Large Treasure Map Item");
            umd = SFResourceConstants.apv("r_Chaldean Treasure Map Item");
            ume = SFResourceConstants.apv("r_mysterious essence");
            umf = SFResourceConstants.apv("r_Easter Eggs");
            umg = SFResourceConstants.apv("r_Easter Eggs Item");
            umh = SFResourceConstants.apv("r_Enchantable Gems");
            umi = SFResourceConstants.apv("r_Magical Gems");
            umk = SFResourceConstants.apv("r_Blank Schematics");
            uml = SFResourceConstants.apv("r_Schematics");
            umj = SFResourceConstants.apv("r_Meditation");
            umm = SFResourceConstants.apv("r_Deployable Strongboxes");
            umn = SFResourceConstants.apv("r_Deployable Personal Strongbox");
            umo = SFResourceConstants.apv("r_Deployable Party Strongbox");
            ump = SFResourceConstants.apv("r_Deployable Clan Strongbox");
            ums = SFResourceConstants.apv("r_Deployable Ship Strongbox");
            umt = SFResourceConstants.apv("r_Deployable Ship Clan Strongbox");
            umu = SFResourceConstants.apv("r_Deployable Depth Charger");
            umv = SFResourceConstants.apv("r_PrayAltar");
            umw = SFResourceConstants.apv("r_Deployable Personal Strongbox Item");
            umx = SFResourceConstants.apv("r_Deployable Party Strongbox Item");
            umy = SFResourceConstants.apv("r_Deployable Clan Strongbox Item");
            una = SFResourceConstants.apv("r_Deployable Ship Strongbox Item");
            unb = SFResourceConstants.apv("r_Deployable Ship Clan Strongbox Item");
            umz = SFResourceConstants.apv("r_Deployable Ship Fishbox Item");
            unc = SFResourceConstants.apv("r_Deployable Depth Charger Item");
            und = SFResourceConstants.apv("r_Deployable Lootable Personal StrongBox");
            une = SFResourceConstants.apv("r_Deployable Lootable Party StrongBox");
            unf = SFResourceConstants.apv("r_Deployable Lootable Clan StrongBox");
            umq = SFResourceConstants.apv("r_Deployable Ship FishBox");
            umr = SFResourceConstants.apv("r_Deployable Ship FishNet");
            ung = SFResourceConstants.apv("r_Deployable Lootable Ship StrongBox");
            unh = SFResourceConstants.apv("r_Deployable Lootable Ship Clan StrongBox");
            unj = SFResourceConstants.apv("r_Ladders");
            unk = SFResourceConstants.apv("r_Elevator");
            unl = SFResourceConstants.apv("r_Quest Factions");
            unm = SFResourceConstants.apv("r_Annotation Markers");
            unn = SFResourceConstants.apv("r_Bindstone Markers");
            uno = SFResourceConstants.apv("r_Conquest Markers");
            unp = SFResourceConstants.apv("r_Marker Party Player");
            unq = SFResourceConstants.apv("r_Marker Party Waypoint");
            unr = SFResourceConstants.apv("r_Quest Markers");
            cebo = SFResourceConstants.apv("r_Marker Quest Available");
            cebp = SFResourceConstants.apv("r_Marker Quest Turnin");
            cebq = SFResourceConstants.apv("r_Marker Vendor Available");
            uns = SFResourceConstants.apv("r_City Markers");
            unt = SFResourceConstants.apv("r_Clan Member Markers");
            unu = SFResourceConstants.apv("r_Housing Markers");
            unv = SFResourceConstants.apv("r_Control Point Markers");
            unw = SFResourceConstants.apv("r_Traderoute Markers");
            unx = SFResourceConstants.apv("r_Fortress Markers");
            uny = SFResourceConstants.apv("r_Player Markers");
            unz = SFResourceConstants.apv("r_Siege Bindstone Markers");
            uoa = SFResourceConstants.apv("r_Player Deployed Objects Markers");
            uob = SFResourceConstants.apv("r_Fun Flag Markers");
            uoc = SFResourceConstants.apv("r_Marker Fun Flag Start");
            uod = SFResourceConstants.apv("r_Marker Fun Flag End");
            uoe = SFResourceConstants.apv("r_Marker Fun Flag Middle");
            uof = SFResourceConstants.apv("r_Markers Npc City");
            uog = SFResourceConstants.apv("r_Marker Npc Capital");
            uoh = SFResourceConstants.apv("r_Marker Npc City");
            uoi = SFResourceConstants.apv("r_Markers Player City");
            uoj = SFResourceConstants.apv("r_Marker Player City");
            uok = SFResourceConstants.apv("r_Marker Player Hamlet");
            uol = SFResourceConstants.apv("r_Markers Faction Player City");
            uom = SFResourceConstants.apv("r_Marker Faction Player City");
            uon = SFResourceConstants.apv("r_Marker Faction Player Hamlet");
            uoo = SFResourceConstants.apv("r_Marker Party Player");
            uop = SFResourceConstants.apv("r_Marker Party Waypoint");
            uoq = SFResourceConstants.apv("r_Marker Rabbit");
            uor = SFResourceConstants.apv("r_Marker Vendor");
            uos = SFResourceConstants.apv("r_Marker Player Dead");
            coof = SFResourceConstants.apv("r_Marker Capital Invader");
            coog = SFResourceConstants.apv("r_Marker My Mount");
            uot = SFResourceConstants.apv("r_Marker City Defend");
            uou = SFResourceConstants.apv("r_Marker City Attack");
            uov = SFResourceConstants.apv("r_Marker Clan City");
            uow = SFResourceConstants.apv("r_Marker Clan Hamlet");
            uox = SFResourceConstants.apv("r_Village Control Point Marker");
            uoy = SFResourceConstants.apv("r_Village Control Point Marker Lawful");
            uoz = SFResourceConstants.apv("r_Village Control Point Marker Lawless Land");
            upa = SFResourceConstants.apv("r_Village Control Point Marker Lawless Sea");
            upe = SFResourceConstants.apv("r_Grove Marker");
            upf = SFResourceConstants.apv("r_Marker Mine");
            upb = SFResourceConstants.apv("r_Village Platform Marker");
            upg = SFResourceConstants.apv("r_Spawn Point Markers");
            uph = SFResourceConstants.apv("r_Spawn Point Marker Very Easy");
            upi = SFResourceConstants.apv("r_Spawn Point Marker Easy");
            upj = SFResourceConstants.apv("r_Spawn Point Marker Medium");
            upk = SFResourceConstants.apv("r_Spawn Point Marker Hard");
            upl = SFResourceConstants.apv("r_Spawn Point Marker Very Hard");
            upm = SFResourceConstants.apv("r_Spawn Point Marker Boss");
            upn = SFResourceConstants.apv("r_Spawn Point Marker Dungeon");
            upo = SFResourceConstants.apv("r_Spawn Point Marker Champion");
            upp = SFResourceConstants.apv("r_Portal Markers");
            upq = SFResourceConstants.apv("r_Portal Marker");
            upr = SFResourceConstants.apv("r_Portal Marker Exit");
            ups = SFResourceConstants.apv("r_Portal Marker Dungeon");
            upc = SFResourceConstants.apv("r_Sea Fortress Marker");
            upd = SFResourceConstants.apv("r_Siege Bindstone Marker");
            upt = SFResourceConstants.apv("r_Marker Bindstone");
            upu = SFResourceConstants.apv("r_Marker Greaterstone");
            upv = SFResourceConstants.apv("r_Marker Chaosstone");
            upw = SFResourceConstants.apv("r_Marker Clan Member");
            upx = SFResourceConstants.apv("r_Traderoute Start Marker");
            upy = SFResourceConstants.apv("r_Traderoute Start Marker");
            upz = SFResourceConstants.apv("r_Marker Enchantment Station");
            uqa = SFResourceConstants.apv("r_Marker Laboratory");
            uqb = SFResourceConstants.apv("r_Marker Anvil");
            uqc = SFResourceConstants.apv("r_Marker Oven");
            uqd = SFResourceConstants.apv("r_Marker Smelter");
            uqe = SFResourceConstants.apv("r_Marker Workbench");
            uqf = SFResourceConstants.apv("r_Marker Bank");
            cooh = SFResourceConstants.apv("r_Key Chest Markers");
            cooi = SFResourceConstants.apv("r_Wilderness Bank Markers");
            uqg = SFResourceConstants.apv("r_Marker Deliver");
            uqh = SFResourceConstants.apv("r_Marker Gather");
            uqi = SFResourceConstants.apv("r_Marker Kill");
            uqj = SFResourceConstants.apv("r_Marker Reward");
            uqk = SFResourceConstants.apv("r_Marker Talk");
            uql = SFResourceConstants.apv("r_Marker Use Skill");
            uqm = SFResourceConstants.apv("r_Marker Search");
            uqn = SFResourceConstants.apv("r_Dirt");
            uqo = SFResourceConstants.apv("r_Clay");
            uqp = SFResourceConstants.apv("r_Sand");
            uqq = SFResourceConstants.apv("r_Multi Tool");
            uqr = SFResourceConstants.apv("r_Fishing Pole");
            uqs = SFResourceConstants.apv("r_Mortar and Pestle");
            uqt = SFResourceConstants.apv("r_Pickaxe");
            uqu = SFResourceConstants.apv("r_Blessed_Pickaxe");
            uqv = SFResourceConstants.apv("r_Blessed_Wood_Axe");
            uqw = SFResourceConstants.apv("r_Blessed_Sickle");
            uqx = SFResourceConstants.apv("r_Blessed_Fishing_Rod");
            uqy = SFResourceConstants.apv("r_Blessed_Shovel");
            uqz = SFResourceConstants.apv("r_Repair Tools");
            ura = SFResourceConstants.apv("r_Sickle");
            urb = SFResourceConstants.apv("r_Skinner");
            urc = SFResourceConstants.apv("r_Tamers Whistle");
            urd = SFResourceConstants.apv("r_Saw");
            ure = SFResourceConstants.apv("r_Hammer");
            urf = SFResourceConstants.apv("r_Alchemists Stone");
            urg = SFResourceConstants.apv("r_Dropper");
            urh = SFResourceConstants.apv("r_Quill");
            uri = SFResourceConstants.apv("r_Woodworking Knife");
            urj = SFResourceConstants.apv("r_Needle and Thread");
            urk = SFResourceConstants.apv("r_Tools");
            url = SFResourceConstants.apv("r_Wood Axe");
            urm = SFResourceConstants.apv("r_Shovel");
            urn = SFResourceConstants.apv("r_Crafting Tools");
            uro = SFResourceConstants.apv("r_Accessories");
            urp = SFResourceConstants.apv("r_Earrings");
            urq = SFResourceConstants.apv("r_Necklaces");
            urr = SFResourceConstants.apv("r_Rings");
            urs = SFResourceConstants.apv("r_Sack");
            urt = SFResourceConstants.apv("r_Rune Books");
            uru = SFResourceConstants.apv("r_Simple Rune Book");
            urv = SFResourceConstants.apv("r_GenericSFX");
            urw = SFResourceConstants.apv("r_Bindstones");
            urx = SFResourceConstants.apv("r_Bindstone Bind");
            ury = SFResourceConstants.apv("r_Bindstone Chaos");
            urz = SFResourceConstants.apv("r_Bindstone Chaos City");
            cooj = SFResourceConstants.apv("r_Bindstone Tutorial");
            usa = SFResourceConstants.apv("r_Clanstones");
            usb = SFResourceConstants.apv("r_Clanstone City");
            usc = SFResourceConstants.apv("r_Clanstone Hamlet");
            usd = SFResourceConstants.apv("r_Factionstones");
            use = SFResourceConstants.apv("r_Factionstone City");
            usf = SFResourceConstants.apv("r_Factionstone Hamlet");
            usg = SFResourceConstants.apv("r_Bindstone Minor");
            ush = SFResourceConstants.apv("r_Bindstone Minor Alfar");
            usi = SFResourceConstants.apv("r_Bindstone Minor Dwarf");
            usj = SFResourceConstants.apv("r_Bindstone Minor Human");
            usk = SFResourceConstants.apv("r_Bindstone Minor Mahirim");
            usl = SFResourceConstants.apv("r_Bindstone Minor Mirdain");
            usm = SFResourceConstants.apv("r_Bindstone Minor Ork");
            usn = SFResourceConstants.apv("r_Bindstone Greater");
            uso = SFResourceConstants.apv("r_Bindstone Greater Alfar");
            usp = SFResourceConstants.apv("r_Bindstone Greater Dwarf");
            usq = SFResourceConstants.apv("r_Bindstone Greater Human");
            usr = SFResourceConstants.apv("r_Bindstone Greater Mahirim");
            uss = SFResourceConstants.apv("r_Bindstone Greater Mirdain");
            ust = SFResourceConstants.apv("r_Bindstone Greater Ork");
            usu = SFResourceConstants.apv("r_Bindstone Capital");
            usv = SFResourceConstants.apv("r_Bindstone Capital Alfar");
            usw = SFResourceConstants.apv("r_Bindstone Capital Dwarf");
            usx = SFResourceConstants.apv("r_Bindstone Capital Human");
            usy = SFResourceConstants.apv("r_Bindstone Capital Mahirim");
            usz = SFResourceConstants.apv("r_Bindstone Capital Mirdain");
            uta = SFResourceConstants.apv("r_Bindstone Capital Ork");
            utb = SFResourceConstants.apv("r_Figurines");
            utc = SFResourceConstants.apv("r_Figurines Boats");
            utd = SFResourceConstants.apv("r_Figurines Tier1 Boats");
            ute = SFResourceConstants.apv("r_Figurines Tier2 Boats");
            utf = SFResourceConstants.apv("r_Figurines Guns");
            utg = SFResourceConstants.apv("r_Figurines Mounts");
            uth = SFResourceConstants.apv("r_Figurines Warhulks");
            uti = SFResourceConstants.apv("r_Artillery");
            utj = SFResourceConstants.apv("r_Bank");
            utk = SFResourceConstants.apv("r_Bank Extension1");
            utl = SFResourceConstants.apv("r_Market");
            utm = SFResourceConstants.apv("r_Ship Fishnet");
            utn = SFResourceConstants.apv("r_Buildings");
            uto = SFResourceConstants.apv("r_Cannons");
            utp = SFResourceConstants.apv("r_Clan Stationary Guns");
            utq = SFResourceConstants.apv("r_Land Vehicles");
            utr = SFResourceConstants.apv("r_Funhulks");
            uts = SFResourceConstants.apv("r_Mailbox");
            utt = SFResourceConstants.apv("r_billboard");
            utu = SFResourceConstants.apv("r_Ships Helm");
            utv = SFResourceConstants.apv("r_Stationary Guns");
            utw = SFResourceConstants.apv("r_Steering Wheels");
            utx = SFResourceConstants.apv("r_Structures");
            uty = SFResourceConstants.apv("r_Trader");
            utz = SFResourceConstants.apv("r_Warhulk Cannons");
            uua = SFResourceConstants.apv("r_Funhulk Cannons");
            uub = SFResourceConstants.apv("r_Water Vessels");
            uuc = SFResourceConstants.apv("r_clan market");
            uud = SFResourceConstants.apv("r_clan billboard");
            uue = SFResourceConstants.apv("r_Clan Teleportation Chambers");
            uug = SFResourceConstants.apv("r_Clan Teleportation Chamber Entrance Building");
            uuj = SFResourceConstants.apv("r_Clan Teleportation Chamber Entrance");
            uuf = SFResourceConstants.apv("r_Clan Teleportation Chamber Entrances");
            uuh = SFResourceConstants.apv("r_Clan Teleportation Chamber Entrance Building u1");
            uuk = SFResourceConstants.apv("r_Clan Teleportation Chamber Entrance u1");
            uui = SFResourceConstants.apv("r_Clan Teleportation Chamber Entrance Building u2");
            uul = SFResourceConstants.apv("r_Clan Teleportation Chamber Entrance u2");
            uum = SFResourceConstants.apv("r_Clan Teleportation Chamber Exit");
            uun = SFResourceConstants.apv("r_Portal Shard");
            uuo = SFResourceConstants.apv("r_Clan Obelisk Altar");
            uup = SFResourceConstants.apv("r_Clan Wall Entrance Human");
            uuq = SFResourceConstants.apv("r_Clan Wall Entrance Human d1");
            uur = SFResourceConstants.apv("r_Clan Wall Entrance Human d2");
            uus = SFResourceConstants.apv("r_Clan Wall Entrance Dwarf");
            uut = SFResourceConstants.apv("r_Clan Wall Entrance Dwarf d1");
            uuu = SFResourceConstants.apv("r_Clan Wall Entrance Dwarf d2");
            uuv = SFResourceConstants.apv("r_Clan Wall Entrance Ork");
            uuw = SFResourceConstants.apv("r_Clan Wall Entrance Ork d1");
            uux = SFResourceConstants.apv("r_Clan Wall Entrance Ork d2");
            uuy = SFResourceConstants.apv("r_Clan Wall Entrance Mahirim");
            uuz = SFResourceConstants.apv("r_Clan Wall Entrance Mahirim d1");
            uva = SFResourceConstants.apv("r_Clan Wall Entrance Mahirim d2");
            uvb = SFResourceConstants.apv("r_Clan Wall Entrance Alfar");
            uvc = SFResourceConstants.apv("r_Clan Wall Entrance Alfar d1");
            uvd = SFResourceConstants.apv("r_Clan Wall Entrance Alfar d2");
            uve = SFResourceConstants.apv("r_Clan Wall Entrance Mirdain");
            uvf = SFResourceConstants.apv("r_Clan Wall Entrance Mirdain d1");
            uvg = SFResourceConstants.apv("r_Clan Wall Entrance Mirdain d2");
            uvh = SFResourceConstants.apv("r_Faction Wall Entrance Human");
            uvi = SFResourceConstants.apv("r_Faction Wall Entrance Human d1");
            uvj = SFResourceConstants.apv("r_Faction Wall Entrance Human d2");
            uvk = SFResourceConstants.apv("r_Faction Wall Entrance Dwarf");
            uvl = SFResourceConstants.apv("r_Faction Wall Entrance Dwarf d1");
            uvm = SFResourceConstants.apv("r_Faction Wall Entrance Dwarf d2");
            uvn = SFResourceConstants.apv("r_Faction Wall Entrance Ork");
            uvo = SFResourceConstants.apv("r_Faction Wall Entrance Ork d1");
            uvp = SFResourceConstants.apv("r_Faction Wall Entrance Ork d2");
            uvq = SFResourceConstants.apv("r_Faction Wall Entrance Mahirim");
            uvr = SFResourceConstants.apv("r_Faction Wall Entrance Mahirim d1");
            uvs = SFResourceConstants.apv("r_Faction Wall Entrance Mahirim d2");
            uvt = SFResourceConstants.apv("r_Faction Wall Entrance Alfar");
            uvu = SFResourceConstants.apv("r_Faction Wall Entrance Alfar d1");
            uvv = SFResourceConstants.apv("r_Faction Wall Entrance Alfar d2");
            uvw = SFResourceConstants.apv("r_Faction Wall Entrance Mirdain");
            uvx = SFResourceConstants.apv("r_Faction Wall Entrance Mirdain d1");
            uvy = SFResourceConstants.apv("r_Faction Wall Entrance Mirdain d2");
            uvz = SFResourceConstants.apv("r_Clan Gate");
            uwa = SFResourceConstants.apv("r_Mortar");
            uwb = SFResourceConstants.apv("r_Mortar Base");
            uwc = SFResourceConstants.apv("r_Dragon Cannon");
            uwd = SFResourceConstants.apv("r_Dragon Cannon Base");
            uwe = SFResourceConstants.apv("r_Cannon Headshot");
            uwf = SFResourceConstants.apv("r_Cannon Headshot Base");
            uwg = SFResourceConstants.apv("r_Land Fortress Cannon");
            uwh = SFResourceConstants.apv("r_Stormhammer");
            uwi = SFResourceConstants.apv("r_Vileforge");
            uwj = SFResourceConstants.apv("r_Battle Ark");
            uwk = SFResourceConstants.apv("r_Spider Scarab");
            uwl = SFResourceConstants.apv("r_Raft_01");
            uwm = SFResourceConstants.apv("r_Ship_01");
            uwn = SFResourceConstants.apv("r_Ship_02");
            uwo = SFResourceConstants.apv("r_Ship_03");
            uwp = SFResourceConstants.apv("r_Ship_04");
            uwq = SFResourceConstants.apv("r_Ship_05");
            uwr = SFResourceConstants.apv("r_Ship_06");
            uws = SFResourceConstants.apv("r_Ship_07");
            uwt = SFResourceConstants.apv("r_Warship_01");
            uwu = SFResourceConstants.apv("r_Warship_02");
            uwv = SFResourceConstants.apv("r_Warship_03");
            uww = SFResourceConstants.apv("r_Warship_04");
            uwx = SFResourceConstants.apv("r_Small Ship_01");
            uwy = SFResourceConstants.apv("r_Medium Ship_01");
            uwz = SFResourceConstants.apv("r_Hobgoblin Grunt");
            uxa = SFResourceConstants.apv("r_Small Cannon");
            uxb = SFResourceConstants.apv("r_Horse");
            uxc = SFResourceConstants.apv("r_Death Pig");
            uxd = SFResourceConstants.apv("r_Eradan");
            uxe = SFResourceConstants.apv("r_Garmir");
            uxf = SFResourceConstants.apv("r_Shulgan Drake");
            uxg = SFResourceConstants.apv("r_Bluetail Runner");
            uxh = SFResourceConstants.apv("r_Tribeland Bear");
            uxi = SFResourceConstants.apv("r_Battlehorn");
            cebr = SFResourceConstants.apv("r_Swift Horse");
            cebs = SFResourceConstants.apv("r_Swift Eradan");
            cebt = SFResourceConstants.apv("r_Swift Garmir");
            cebu = SFResourceConstants.apv("r_Swift Tribeland Bear");
            cebv = SFResourceConstants.apv("r_Swift Shulgan Drake");
            cebw = SFResourceConstants.apv("r_Swift Death Pig");
            uxj = SFResourceConstants.apv("r_Clan Banks");
            uxk = SFResourceConstants.apv("r_Clan Bank Storage");
            uxl = SFResourceConstants.apv("r_Clan Bank2 Storage");
            uxm = SFResourceConstants.apv("r_Clan Bank3 Storage");
            uxn = SFResourceConstants.apv("r_Clan Bank4 Storage");
            uxo = SFResourceConstants.apv("r_Clan Bank5 Storage");
            uxp = SFResourceConstants.apv("r_Clan Buildings");
            uxq = SFResourceConstants.apv("r_Clan Guardtowers");
            uxt = SFResourceConstants.apv("r_Clan Keeps");
            ccpg = new int[]{SFResourceConstants.apv("r_Clan Church Alfar"), SFResourceConstants.apv("r_Clan Church Alfar u1"), SFResourceConstants.apv("r_Clan Church Alfar u2"), SFResourceConstants.apv("r_Clan Church Dwarf"), SFResourceConstants.apv("r_Clan Church Dwarf u1"), SFResourceConstants.apv("r_Clan Church Dwarf u2"), SFResourceConstants.apv("r_Clan Church Human"), SFResourceConstants.apv("r_Clan Church Human u1"), SFResourceConstants.apv("r_Clan Church Human u2"), SFResourceConstants.apv("r_Clan Church Mahirim"), SFResourceConstants.apv("r_Clan Church Mahirim u1"), SFResourceConstants.apv("r_Clan Church Mahirim u2"), SFResourceConstants.apv("r_Clan Church Mirdain"), SFResourceConstants.apv("r_Clan Church Mirdain u1"), SFResourceConstants.apv("r_Clan Church Mirdain u2"), SFResourceConstants.apv("r_Clan Church Ork"), SFResourceConstants.apv("r_Clan Church Ork u1"), SFResourceConstants.apv("r_Clan Church Ork u2")};
            uxu = SFResourceConstants.apv("r_Clan Post Offices");
            uxv = SFResourceConstants.apv("r_Clan Props");
            uxw = SFResourceConstants.apv("r_Clan Resource Spawns");
            uxx = SFResourceConstants.apv("r_Clan Structures");
            uxy = SFResourceConstants.apv("r_Clan Thaumaturgist");
            uxz = SFResourceConstants.apv("r_Clan Walls");
            uya = SFResourceConstants.apv("r_Clan Wonders");
            uyb = SFResourceConstants.apv("r_Clan WorkStations");
            uxr = SFResourceConstants.apv("r_Clan City Guardtowers");
            uxs = SFResourceConstants.apv("r_Clan Hamlet Guardtowers");
            uyc = SFResourceConstants.apv("r_Clan Spawn Farm");
            uyd = SFResourceConstants.apv("r_Clan Spawn Metal_01");
            uye = SFResourceConstants.apv("r_Clan Spawn Metal_02");
            uyf = SFResourceConstants.apv("r_Clan Spawn Metal_03");
            uyg = SFResourceConstants.apv("r_Clan Spawn Metal_04");
            uyh = SFResourceConstants.apv("r_Clan Spawn Metal_05");
            uyi = SFResourceConstants.apv("r_Clan Spawn Metal_06");
            uyj = SFResourceConstants.apv("r_Clan Spawn Stone");
            uyk = SFResourceConstants.apv("r_Clan Spawn Timber");
            uyl = SFResourceConstants.apv("r_Clan Spawn Selentine");
            uym = SFResourceConstants.apv("r_Clan Spawn Veilron");
            uyn = SFResourceConstants.apv("r_Clan Spawn Neithal");
            uyo = SFResourceConstants.apv("r_Clan Spawn Leenspar");
            uyp = SFResourceConstants.apv("r_Clan Spawn Theyril");
            uyq = SFResourceConstants.apv("r_Clan Foundry");
            uyr = SFResourceConstants.apv("r_Clan Laboratory");
            uys = SFResourceConstants.apv("r_Clan Oven");
            uyt = SFResourceConstants.apv("r_Clan Shipyard");
            uyu = SFResourceConstants.apv("r_Clan Smelter");
            uyv = SFResourceConstants.apv("r_Clan Smithy");
            uyw = SFResourceConstants.apv("r_Clan Smithy u1");
            uyx = SFResourceConstants.apv("r_Clan Workbench");
            uyy = SFResourceConstants.apv("r_Faction Structures");
            uyz = SFResourceConstants.apv("r_Faction Guardtowers");
            uza = SFResourceConstants.apv("r_Faction City Guardtowers");
            uzc = SFResourceConstants.apv("r_Faction Guardtower Alfar");
            uzd = SFResourceConstants.apv("r_Faction Guardtower Dwarf");
            uze = SFResourceConstants.apv("r_Faction Guardtower Human");
            uzf = SFResourceConstants.apv("r_Faction Guardtower Mahirim");
            uzg = SFResourceConstants.apv("r_Faction Guardtower Mirdain");
            uzh = SFResourceConstants.apv("r_Faction Guardtower Ork");
            uzb = SFResourceConstants.apv("r_Faction Hamlet Guardtowers");
            uzi = SFResourceConstants.apv("r_Faction Hamlet Guardtower Alfar");
            uzj = SFResourceConstants.apv("r_Faction Hamlet Guardtower Dwarf");
            uzk = SFResourceConstants.apv("r_Faction Hamlet Guardtower Human");
            uzl = SFResourceConstants.apv("r_Faction Hamlet Guardtower Mahirim");
            uzm = SFResourceConstants.apv("r_Faction Hamlet Guardtower Mirdain");
            uzn = SFResourceConstants.apv("r_Faction Hamlet Guardtower Ork");
            uzo = SFResourceConstants.apv("r_Faction Banks");
            uzp = SFResourceConstants.apv("r_Faction Market");
            uzq = SFResourceConstants.apv("r_Faction Billboard");
            uzr = SFResourceConstants.apv("r_Faction Spawn Farm");
            uzs = SFResourceConstants.apv("r_Faction Spawn Metal_01");
            uzt = SFResourceConstants.apv("r_Faction Spawn Metal_02");
            uzu = SFResourceConstants.apv("r_Faction Spawn Metal_03");
            uzv = SFResourceConstants.apv("r_Faction Spawn Metal_04");
            uzw = SFResourceConstants.apv("r_Faction Spawn Metal_05");
            uzx = SFResourceConstants.apv("r_Faction Spawn Metal_06");
            uzy = SFResourceConstants.apv("r_Faction Spawn Stone");
            uzz = SFResourceConstants.apv("r_Faction Spawn Timber");
            vaa = SFResourceConstants.apv("r_Faction Spawn Selentine");
            vab = SFResourceConstants.apv("r_Faction Spawn Veilron");
            vac = SFResourceConstants.apv("r_Faction Spawn Neithal");
            vad = SFResourceConstants.apv("r_Faction Spawn Leenspar");
            vae = SFResourceConstants.apv("r_Faction Spawn Theyril");
            vaf = SFResourceConstants.apv("r_Faction Obelisk Altar");
            vag = SFResourceConstants.apv("r_Faction Workstations");
            vah = SFResourceConstants.apv("r_Faction Thaumaturgist");
            vai = SFResourceConstants.apv("r_Runestone");
            vaj = SFResourceConstants.apv("r_Teleport Rune");
            vak = SFResourceConstants.apv("r_Teleport Runes");
            val = SFResourceConstants.apv("r_Glyph Wand");
            vam = SFResourceConstants.apv("r_Clan Shard");
            van = SFResourceConstants.apv("r_Clan Shard Active");
            vao = SFResourceConstants.apv("r_Clan Shards");
            cook = SFResourceConstants.apv("r_Faction Clanstone");
            vap = SFResourceConstants.apv("r_Dynamic Clan Bindstone Items");
            vaq = SFResourceConstants.apv("r_Dynamic Clan Bindstones");
            vas = SFResourceConstants.apv("r_Protection Shards");
            vat = SFResourceConstants.apv("r_Protection Shard Small");
            vau = SFResourceConstants.apv("r_Protection Shard Large");
            vav = SFResourceConstants.apv("r_Extension Shards");
            vaw = SFResourceConstants.apv("r_Extension Shard Small");
            vax = SFResourceConstants.apv("r_Extension Shard Large");
            vay = SFResourceConstants.apv("r_Permits");
            vaz = SFResourceConstants.apv("r_Obelisk Wand");
            vba = SFResourceConstants.apv("r_Marker Bindstone");
            vbb = SFResourceConstants.apv("r_Marker User Annotation");
            vbc = SFResourceConstants.apv("r_Module Building");
            vbd = SFResourceConstants.apv("r_Module Cannon");
            vbe = SFResourceConstants.apv("r_Module Ship");
            vbf = SFResourceConstants.apv("r_Module Warhulk");
            vbg = SFResourceConstants.apv("r_Modules");
            vbh = SFResourceConstants.apv("r_Acid");
            vbi = SFResourceConstants.apv("r_Lava");
            vbj = SFResourceConstants.apv("r_Liquid Planes");
            vbk = SFResourceConstants.apv("r_Swamp");
            vbl = SFResourceConstants.apv("r_Tar");
            vbm = SFResourceConstants.apv("r_Water");
            vbn = SFResourceConstants.apv("r_Ashes");
            vbo = SFResourceConstants.apv("r_Bone");
            vbp = SFResourceConstants.apv("r_Mandrake");
            vbq = SFResourceConstants.apv("r_Nacre");
            vbr = SFResourceConstants.apv("r_Resin");
            vbs = SFResourceConstants.apv("r_Sulfur");
            vbt = SFResourceConstants.apv("r_Quest Target Props");
            vbu = SFResourceConstants.apv("r_Herb Spawn Standard");
            vbv = SFResourceConstants.apv("r_Mining Spawns");
            vbw = SFResourceConstants.apv("r_Mining Spawn Rock");
            vbx = SFResourceConstants.apv("r_Mining Spawn Metal");
            vby = SFResourceConstants.apv("r_Logging Spawn Tree");
            vbz = SFResourceConstants.apv("r_Logging Spawn Tree Mahogany");
            vca = SFResourceConstants.apv("r_Mining Spawn Selentine");
            vcb = SFResourceConstants.apv("r_Mining Spawn Veilron");
            vcc = SFResourceConstants.apv("r_Mining Spawn Neithal");
            vcd = SFResourceConstants.apv("r_Mining Spawn Leenspar");
            vce = SFResourceConstants.apv("r_Mining Spawn Theyril");
            vcp = SFResourceConstants.apv("r_Mining Spawn Platinum");
            vcf = SFResourceConstants.apv("r_WE Selentine Mine");
            vcg = SFResourceConstants.apv("r_WE Veilron Mine");
            vch = SFResourceConstants.apv("r_WE Neithal Mine");
            vci = SFResourceConstants.apv("r_WE Leenspar Mine");
            vcj = SFResourceConstants.apv("r_WE Theyril Mine");
            vck = SFResourceConstants.apv("r_WE Selentine Grove");
            vcl = SFResourceConstants.apv("r_WE Veilron Grove");
            vcm = SFResourceConstants.apv("r_WE Neithal Grove");
            vcn = SFResourceConstants.apv("r_WE Leenspar Grove");
            vco = SFResourceConstants.apv("r_WE Theyril Grove");
            vcq = SFResourceConstants.apv("r_Selentine Ore");
            vcr = SFResourceConstants.apv("r_Neithal Ore");
            vcs = SFResourceConstants.apv("r_Veilron Ore");
            vct = SFResourceConstants.apv("r_Leenspar Ore");
            vcu = SFResourceConstants.apv("r_Theyril Ore");
            vcv = SFResourceConstants.apv("r_Manuals");
            vcw = SFResourceConstants.apv("r_Scroll");
            vcx = SFResourceConstants.apv("r_Book");
            vcy = SFResourceConstants.apv("r_Books");
            vcz = SFResourceConstants.apv("r_player vendor items");
            vda = SFResourceConstants.apv("r_player vendor cart item");
            vde = SFResourceConstants.apv("r_Control Platforms");
            vdf = SFResourceConstants.apv("r_Control Points");
            vdg = SFResourceConstants.apv("r_Player Houses");
            vdh = SFResourceConstants.apv("r_Player House Structures");
            vdi = SFResourceConstants.apv("r_House Deed_01");
            vdj = SFResourceConstants.apv("r_Front Door");
            vdk = SFResourceConstants.apv("r_House Key");
            vdl = SFResourceConstants.apv("r_Deeds");
            vdm = SFResourceConstants.apv("r_Buildables");
            vdn = SFResourceConstants.apv("r_House Door");
            vdo = SFResourceConstants.apv("r_Player House Resource Spawns");
            vdp = SFResourceConstants.apv("r_Player House Herb Gathering");
            vdq = SFResourceConstants.apv("r_Player House Logging");
            vdr = SFResourceConstants.apv("r_Player House Props");
            vds = SFResourceConstants.apv("r_Player House Banks");
            vdt = SFResourceConstants.apv("r_Player Gambling Structures");
            vdu = SFResourceConstants.apv("r_Player Slot Machine");
            vdv = SFResourceConstants.apv("r_Player Slot Machine_02");
            vdw = SFResourceConstants.apv("r_Player Slot Machine_03");
            vdx = SFResourceConstants.apv("r_Player Slot Machine_04");
            vdy = SFResourceConstants.apv("r_Player House Tenant Extensions");
            vdz = SFResourceConstants.apv("r_House Tenant Extension_1");
            vea = SFResourceConstants.apv("r_House Tenant Extension_2");
            veb = SFResourceConstants.apv("r_Player House Vendors");
            vec = SFResourceConstants.apv("r_Player House Markers");
            ved = SFResourceConstants.apv("r_Player House Marker");
            vee = SFResourceConstants.apv("r_Flag Tax Paid");
            vef = SFResourceConstants.apv("r_Flag Tax Unpaid");
            veg = SFResourceConstants.apv("r_Player House Buildings");
            veh = SFResourceConstants.apv("r_Player House Bases");
            vei = SFResourceConstants.apv("r_Player House Extensions");
            vel = SFResourceConstants.apv("r_House Workstations");
            vem = SFResourceConstants.apv("r_Player House Safe");
            ven = SFResourceConstants.apv("r_House_01");
            veo = SFResourceConstants.apv("r_House_02");
            vep = SFResourceConstants.apv("r_House_03");
            veq = SFResourceConstants.apv("r_House_04");
            ver = SFResourceConstants.apv("r_House_01_Base");
            ves = SFResourceConstants.apv("r_House_02_Base");
            vet = SFResourceConstants.apv("r_House_03_Base");
            veu = SFResourceConstants.apv("r_House_04_Base");
            vev = SFResourceConstants.apv("r_Village Control Platform North");
            vew = SFResourceConstants.apv("r_Village Control Platform South East");
            vex = SFResourceConstants.apv("r_Village Control Platform South West");
            vey = SFResourceConstants.apv("r_Village Control Point");
            vez = SFResourceConstants.apv("r_Small Enchantment Station");
            vfd = SFResourceConstants.apv("r_Teleporters");
            vfe = SFResourceConstants.apv("r_Nexus Entrance");
            vff = SFResourceConstants.apv("r_Nexus Entrance Inactive");
            vfg = SFResourceConstants.apv("r_Nexus Exit");
            vfa = SFResourceConstants.apv("r_Teleporter Items");
            vfb = SFResourceConstants.apv("r_Nexus Entrance Item");
            vfc = SFResourceConstants.apv("r_Nexus Exit Item");
            vfh = SFResourceConstants.apv("r_Teleporter Entrance Items");
            vfi = SFResourceConstants.apv("r_Teleporter Exit Items");
            vfk = SFResourceConstants.apv("r_Teleporter Entrances");
            vfj = SFResourceConstants.apv("r_Teleporter Exits");
            vfl = SFResourceConstants.apv("r_Dynamic Portals");
            vfm = SFResourceConstants.apv("r_Dynamic Portal Default");
            vfn = SFResourceConstants.apv("r_Fun Flags Items");
            vfo = SFResourceConstants.apv("r_Fun Flags");
            vfp = SFResourceConstants.apv("r_Fun Flags Start items");
            vfq = SFResourceConstants.apv("r_Fun Flags End items");
            vfr = SFResourceConstants.apv("r_Fun Flags Middle items");
            vfu = SFResourceConstants.apv("r_Fun Flags Start");
            vfv = SFResourceConstants.apv("r_Fun Flags End");
            vfw = SFResourceConstants.apv("r_Fun Flags Middle");
            vfs = SFResourceConstants.apv("r_Fun Flag Effects");
            vft = SFResourceConstants.apv("r_Fun Flag Effect");
            vfz = SFResourceConstants.apv("r_Player Use Flags Items");
            vga = SFResourceConstants.apv("r_Player Use Flags");
            vfx = SFResourceConstants.apv("r_City Element Add Ons");
            vfy = SFResourceConstants.apv("r_Obelisks");
            vgb = SFResourceConstants.apv("r_Guard Towers");
            vgc = SFResourceConstants.apv("r_Fortress");
            vgd = SFResourceConstants.apv("r_Fortress Bases");
            vge = SFResourceConstants.apv("r_Fortress Mains");
            vgf = SFResourceConstants.apv("r_Sea Fortress Main Land");
            vgg = SFResourceConstants.apv("r_Clan Stations");
            vgh = SFResourceConstants.apv("r_Traderoute Structures");
            vgi = SFResourceConstants.apv("r_Traderoute Start Structures");
            vgj = SFResourceConstants.apv("r_Traderoute End Structures");
            vgk = SFResourceConstants.apv("r_Traderoute Start Vendors");
            vgl = SFResourceConstants.apv("r_Traderoute Middle Vendors");
            vgm = SFResourceConstants.apv("r_Traderoute End Vendors");
            vgn = SFResourceConstants.apv("r_Traderoute Items");
            vgo = SFResourceConstants.apv("r_trade packs");
            vgp = SFResourceConstants.apv("r_small trade pack");
            vgq = SFResourceConstants.apv("r_large trade pack");
            vgr = SFResourceConstants.apv("r_Tombstones");
            vgs = SFResourceConstants.apv("r_Clan City Category_16");
            vgt = SFResourceConstants.apv("r_Iron Ore");
            vgu = SFResourceConstants.apv("r_Stone");
            vgv = SFResourceConstants.apv("r_Timber");
            vgw = SFResourceConstants.apv("r_Herbs");
            vgx = SFResourceConstants.apv("r_Snakeweed");
            vgy = SFResourceConstants.apv("r_Archangelica");
            vgz = SFResourceConstants.apv("r_Baneberry");
            vha = SFResourceConstants.apv("r_Hellbore");
            vhb = SFResourceConstants.apv("r_Steedgrass");
            vhc = SFResourceConstants.apv("r_Cotton");
            vhd = SFResourceConstants.apv("r_Wheat");
            vhe = SFResourceConstants.apv("r_Delete When Possible");
            via = new int[]{uhk, uhl, uhm, uhn, uho, uhp, uhq, uhr, uhs, uix, uiy};
            Map map2 = ner.rzk();
            for (int i = 0; i < via.length; ++i) {
                object = (njb)ResourceTree.dxj(via[i]);
                if (object == null) {
                    nhv.brk("Missing starting weapon " + via[i] + " probably XML file could not be read");
                }
                String[] stringArray2 = new cen();
                stringArray2.ath(SFGUID.DUMMY_GUID);
                stringArray2.aai(object.getType());
                stringArray2.abs(20.0f);
                stringArray2.abp(1.0f);
                map2.put(object.getType(), stringArray2);
            }
            vib = Collections.unmodifiableMap(map2);
            ltk ltk2 = new ltk();
            try {
                vic = ner.rzk();
                object = ner.rzj();
                object.add(ResourceTree.dww(uer));
                object.add(ResourceTree.dww(ues));
                object.add(ResourceTree.dww(uet));
                object.add(ResourceTree.dww(ueu));
                object.add(ResourceTree.dww(uev));
                object.add(ResourceTree.dww(uew));
                object.add(ResourceTree.dww(uex));
                object.add(ResourceTree.dww(uey));
                object.add(ResourceTree.dww(uez));
                object.add(ResourceTree.dww(ufa));
                object.add(ResourceTree.dww(ufb));
                object.add(ResourceTree.dww(ufc));
                for (String string : object) {
                    Map map3 = ltk2.bhl(string);
                    assert (map3 != null);
                    vic.put(ResourceTree.arm(string), map3);
                }
            }
            catch (acn acn2) {
                nhv.aav(5, "SFResourceConstants", "initializeConstants() : Error Parsing BarberResourceMap");
                acn2.printStackTrace();
                if (vix) break block10;
                throw new AssertionError();
            }
        }
        if (vid.isEmpty()) {
            object = SFDarkfallConstants.ami;
            for (String string : object) {
                vid.add(SFResourceConstants.aqk(string));
            }
        }
        if (vie.isEmpty()) {
            object = SFDarkfallConstants.amj;
            for (String string : object) {
                vie.add(SFResourceConstants.aqk(string));
            }
        }
        vig = new def();
        SFResourceConstants.peu();
        SFInventoryConstants.wvt();
    }

    public static int cej(String string) {
        assert (string != null);
        int n = ResourceTree.arm(string);
        return n > 0 ? n : 0;
    }

    public static int apv(String string) {
        assert (string != null);
        int n = ResourceTree.arm(string);
        if (n <= 0) {
            return -1;
        }
        return n;
    }

    public static String apw(String string) {
        String[] stringArray = string.split(vht);
        return stringArray.length == 2 ? stringArray[1] : "jisune";
    }

    public static deo bqm(int n) {
        if (n <= 0) {
            return viu[0];
        }
        if (n > vit) {
            return viu[0];
        }
        return viu[n];
    }

    public static int apx(String string) {
        for (deo deo2 : viu) {
            if (deo2.Name.equals("") || !string.contains(deo2.Name)) continue;
            return deo2.viz;
        }
        return vii;
    }

    public static deo bqn(int n) {
        return switch (n) {
            case 2 -> viu[vis];
            case 1 -> viu[vit];
            default -> viu[vir];
        };
    }

    public static void aaa(agi agi2, deo deo2, int n) {
        if (agi2 == null || agi2.aqc().equals("")) {
            return;
        }
        if (deo2.igp() == vit) {
            if (SFGamelogicInfo.sby().adz(n, ugn)) {
                agi2.ach(deo2.getName() + " " + agi2.aqc());
            }
        } else if (deo2.igp() == vis && (SFResourceConstants.bqt(n) || ResourceTree.adz(n, ugo) || ResourceTree.adz(n, ulo))) {
            agi2.ach(deo2.getName() + " " + agi2.aqc());
        }
    }

    public static boolean bqo(int n) {
        return SFResourceConstants.bqp(n) || SFResourceConstants.bqq(n);
    }

    public static boolean bqp(int n) {
        return ResourceTree.adz(n, uyy) || ResourceTree.adz(n, usd);
    }

    public static boolean bqq(int n) {
        return ResourceTree.adz(n, uxx) || ResourceTree.adz(n, usa) || ResourceTree.adz(n, utp);
    }

    public static boolean efd(int n) {
        if (ccpg == null) {
            return false;
        }
        for (int i = 0; i < ccpg.length; ++i) {
            if (ccpg[i] != n) continue;
            return true;
        }
        return false;
    }

    public static boolean bqr(int n) {
        return ResourceTree.adz(n, ugx) || ResourceTree.adz(n, ujb) || ResourceTree.adz(n, ulo);
    }

    public static boolean bqs(int n) {
        if (SFResourceConstants.bqt(n)) {
            return true;
        }
        if (ResourceTree.adz(n, ugo)) {
            return true;
        }
        return ResourceTree.adz(n, ulo);
    }

    public static final boolean bqt(int n) {
        if (ResourceTree.adz(n, uje)) {
            return true;
        }
        if (ResourceTree.adz(n, ujf)) {
            return true;
        }
        if (ResourceTree.adz(n, ujg)) {
            return true;
        }
        if (ResourceTree.adz(n, ujh)) {
            return true;
        }
        if (ResourceTree.adz(n, ujd)) {
            return true;
        }
        if (ResourceTree.adz(n, uji)) {
            return true;
        }
        return ResourceTree.adz(n, ujj);
    }

    public static final boolean bqu(int n) {
        if (n == vca) {
            return true;
        }
        if (n == vcb) {
            return true;
        }
        if (n == vcc) {
            return true;
        }
        if (n == vcd) {
            return true;
        }
        if (n == vce) {
            return true;
        }
        return n == vcp;
    }

    public static final boolean bqv(int n) {
        if (n == vcf) {
            return true;
        }
        if (n == vcg) {
            return true;
        }
        if (n == vch) {
            return true;
        }
        if (n == vci) {
            return true;
        }
        if (n == vcj) {
            return true;
        }
        if (n == vck) {
            return true;
        }
        if (n == vcl) {
            return true;
        }
        if (n == vcm) {
            return true;
        }
        if (n == vcn) {
            return true;
        }
        return n == vco;
    }

    public static final boolean bqw(int n) {
        if (n == vck) {
            return true;
        }
        if (n == vcl) {
            return true;
        }
        if (n == vcm) {
            return true;
        }
        if (n == vcn) {
            return true;
        }
        return n == vco;
    }

    public static final boolean ekh(int n) {
        if (n <= 0) {
            return false;
        }
        if (SFResourceConstants.adz(n, uyc)) {
            return true;
        }
        if (SFResourceConstants.adz(n, uyj)) {
            return true;
        }
        if (SFResourceConstants.adz(n, uyk)) {
            return true;
        }
        if (SFResourceConstants.adz(n, uyl)) {
            return true;
        }
        if (SFResourceConstants.adz(n, uym)) {
            return true;
        }
        if (SFResourceConstants.adz(n, uyn)) {
            return true;
        }
        if (SFResourceConstants.adz(n, uyo)) {
            return true;
        }
        if (SFResourceConstants.adz(n, uyp)) {
            return true;
        }
        if (SFResourceConstants.adz(n, uyd)) {
            return true;
        }
        if (SFResourceConstants.adz(n, uye)) {
            return true;
        }
        if (SFResourceConstants.adz(n, uyf)) {
            return true;
        }
        if (SFResourceConstants.adz(n, uyg)) {
            return true;
        }
        if (SFResourceConstants.adz(n, uyh)) {
            return true;
        }
        if (SFResourceConstants.adz(n, uyi)) {
            return true;
        }
        if (SFResourceConstants.adz(n, uzr)) {
            return true;
        }
        if (SFResourceConstants.adz(n, uzy)) {
            return true;
        }
        if (SFResourceConstants.adz(n, uzz)) {
            return true;
        }
        if (SFResourceConstants.adz(n, vaa)) {
            return true;
        }
        if (SFResourceConstants.adz(n, vab)) {
            return true;
        }
        if (SFResourceConstants.adz(n, vac)) {
            return true;
        }
        if (SFResourceConstants.adz(n, vad)) {
            return true;
        }
        if (SFResourceConstants.adz(n, vae)) {
            return true;
        }
        if (SFResourceConstants.adz(n, uzs)) {
            return true;
        }
        if (SFResourceConstants.adz(n, uzt)) {
            return true;
        }
        if (SFResourceConstants.adz(n, uzu)) {
            return true;
        }
        if (SFResourceConstants.adz(n, uzv)) {
            return true;
        }
        if (SFResourceConstants.adz(n, uzw)) {
            return true;
        }
        return SFResourceConstants.adz(n, uzx);
    }

    public static final boolean bqx(int n) {
        if (n == vcq) {
            return true;
        }
        if (n == vcr) {
            return true;
        }
        if (n == vcs) {
            return true;
        }
        if (n == vct) {
            return true;
        }
        return n == vcu;
    }

    public static boolean bqy(int n) {
        if (!ResourceTree.adz(n, utb)) {
            return false;
        }
        if (ResourceTree.adz(n, uth)) {
            return true;
        }
        if (ResourceTree.adz(n, utc)) {
            return true;
        }
        return ResourceTree.adz(n, utg);
    }

    public static final boolean bqz(int n) {
        if (SFResourceConstants.egh(n)) {
            return false;
        }
        return ResourceTree.adz(n, ucl);
    }

    public static final boolean bra(int n) {
        if (SFResourceConstants.erl(n)) {
            return false;
        }
        if (ResourceTree.adz(n, ueb)) {
            return true;
        }
        return SFResourceConstants.brb(n);
    }

    public static final boolean brb(int n) {
        if (!ResourceTree.adz(n, uky)) {
            return false;
        }
        if (n == ukv) {
            return false;
        }
        if (SFResourceConstants.bup(n)) {
            return false;
        }
        if (SFResourceConstants.erl(n)) {
            return false;
        }
        if (SFResourceConstants.fdk(n)) {
            return false;
        }
        return !ResourceTree.adz(n, vfy);
    }

    public static final boolean ads(int n, int n2) {
        if (SFResourceConstants.buc(n2)) {
            return SFResourceConstants.brf(n);
        }
        if (SFResourceConstants.btv(n2)) {
            return SFResourceConstants.bre(n);
        }
        if (SFResourceConstants.btu(n2)) {
            return SFResourceConstants.brd(n);
        }
        return false;
    }

    public static final boolean brc(int n) {
        return SFResourceConstants.brd(n) || SFResourceConstants.bre(n) || SFResourceConstants.brf(n);
    }

    private static boolean brd(int n) {
        if (n == uwm || n == uwl || n == uwx) {
            return false;
        }
        return SFGamelogicInfo.sby().adz(n, uub);
    }

    public static final boolean bre(int n) {
        return n == uwq;
    }

    public static final boolean brf(int n) {
        if (!SFGamelogicInfo.sby().adz(n, uub)) {
            return false;
        }
        return n == uwt || n == uwu || n == uwv || n == uww || n == uwo || n == uwp || n == uwq || n == uwr || n == uws || n == uwy;
    }

    public static final boolean brg(int n) {
        if (ResourceTree.adz(n, utq)) {
            return true;
        }
        if (ResourceTree.adz(n, uco)) {
            return true;
        }
        if (ResourceTree.adz(n, uub)) {
            return true;
        }
        return n == utu;
    }

    public static final boolean brh(int n) {
        if (SFResourceConstants.buf(n)) {
            return false;
        }
        if (rnv.fet(n)) {
            return false;
        }
        if (ResourceTree.adz(n, ujb)) {
            if (ResourceTree.adz(n, ujl)) {
                return false;
            }
            String string = ResourceTree.dww(n).toLowerCase();
            return string.endsWith("helmet") || string.endsWith("torso");
        }
        if (ResourceTree.adz(n, uge)) {
            return true;
        }
        if (ResourceTree.adz(n, ugn)) {
            return true;
        }
        if (ResourceTree.adz(n, ugo)) {
            return true;
        }
        if (ResourceTree.adz(n, urq)) {
            return true;
        }
        if (ResourceTree.adz(n, urr)) {
            return true;
        }
        if (ResourceTree.adz(n, ulo)) {
            return true;
        }
        if (ResourceTree.adz(n, umi)) {
            return true;
        }
        return ResourceTree.adz(n, ujc);
    }

    public static final boolean bri(int n) {
        return ResourceTree.adz(n, umh);
    }

    public static final boolean adt(int n, int n2) {
        if (n <= 0) {
            return false;
        }
        if (!ResourceTree.adz(n, uli)) {
            return false;
        }
        dem dem2 = SFResourceConstants.bsp(n);
        if (dem2 == null) {
            return false;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sbv();
        if (!sFListItemTree.dxh(n2)) {
            return false;
        }
        int n3 = dem2.bpj().length;
        for (int i = 0; i < n3; ++i) {
            afm afm2 = dem2.bpj()[i];
            if (!sFListItemTree.adz(n2, afm2.getType())) continue;
            return true;
        }
        return false;
    }

    public static final boolean brj(int n) {
        if (ResourceTree.adz(n, uja)) {
            return true;
        }
        if (ResourceTree.adz(n, uge)) {
            return true;
        }
        if (ResourceTree.adz(n, ugn)) {
            return true;
        }
        if (ResourceTree.adz(n, ugo)) {
            return true;
        }
        return ResourceTree.adz(n, urk);
    }

    public static final boolean adu(int n, int n2) {
        dem dem2 = SFResourceConstants.bsp(n);
        if (dem2 == null) {
            return false;
        }
        afm afm2 = dem2.acx(n2);
        return afm2 != null;
    }

    public static final boolean brk(int n) {
        return ResourceTree.adz(n, uja);
    }

    public static final boolean brl(int n) {
        if (ResourceTree.adz(n, uge)) {
            return true;
        }
        if (ResourceTree.adz(n, ugn)) {
            return true;
        }
        if (ResourceTree.adz(n, ugo)) {
            return true;
        }
        return ResourceTree.adz(n, ugs);
    }

    public static final String aam(int n, String string) {
        if (n <= 0) {
            return string;
        }
        if (string == null) {
            return "";
        }
        if (string.length() > vhv) {
            if (string.startsWith(vhu)) {
                string = string.substring(vhv, string.length());
            }
            string = string.replace('_', ' ');
        }
        return string;
    }

    public static final void igj() {
        assert (SFDarkfallConfig.bpmh == 12);
        for (dem dem2 : SFGamelogicInfo.scu().values()) {
            agi agi2 = (agi)dem2.acx(1328);
            if (agi2 == null) {
                return;
            }
            vif.put(agi2.aqc(), dem2.igh());
        }
    }

    public static final boolean brm(int n) {
        String string = ResourceTree.dww(n) + " Key";
        return ResourceTree.arm(string) > 0;
    }

    public static final String brn(int n) {
        if (!ResourceTree.adz(n, ugc)) {
            return null;
        }
        String string = ResourceTree.dww(n).toLowerCase();
        return vhj + string.substring(2, string.length()) + vhk;
    }

    public static final String bro(int n) {
        if (!ResourceTree.adz(n, ujv)) {
            return null;
        }
        String string = ResourceTree.dww(n).toLowerCase();
        return vhj + string.substring(2, string.length()) + vhk;
    }

    public static final String brp(int n) {
        if (!ResourceTree.adz(n, ulz)) {
            return null;
        }
        String string = ResourceTree.dww(n).toLowerCase();
        return vhj + string.substring(2, string.length()) + vhk;
    }

    public static final int apy(String string) {
        if (string == null) {
            return -1;
        }
        int n = SFResourceConstants.aqj(string);
        if (!ResourceTree.adz(n, ujv)) {
            return -1;
        }
        return n;
    }

    public static final int apz(String string) {
        if (string == null) {
            return -1;
        }
        int n = SFResourceConstants.aqj(string);
        if (!ResourceTree.adz(n, vfy)) {
            return -1;
        }
        return n;
    }

    public static final int brq(int n) {
        int n2 = 30;
        if (n == 2) {
            n2 = 32;
        } else if (n == 3) {
            n2 = 34;
        } else if (n == 4) {
            n2 = 36;
        } else if (n == 5) {
            n2 = 40;
        } else if (n == 6) {
            n2 = 50;
        } else if (n == 7) {
            n2 = 55;
        } else if (n == 8) {
            n2 = 60;
        } else if (n == 9) {
            n2 = 65;
        }
        return n2;
    }

    public static final int brr(int n) {
        if (n <= 0) {
            return -1;
        }
        det det2 = (det)SFGamelogicInfo.scv().get(n);
        if (det2 == null) {
            return 1;
        }
        return det2.vju;
    }

    public static final nlg brs(int n) {
        njb njb2 = (njb)ResourceTree.dxj(n);
        if (njb2 == null) {
            nhv.aav(5, "SFResourceConstants", "getDisplayNameUtterance() ResourceType " + n + " is invalid.");
            return null;
        }
        if (njb2.getDisplayName() != null) {
            return njb2.fnw();
        }
        return njb2.getNameUtterance();
    }

    public static final String brt(int n) {
        njb njb2 = (njb)ResourceTree.dxj(n);
        if (njb2 == null) {
            nhv.aav(5, "SFResourceConstants", "getDisplayName() ResourceType " + n + " is invalid.");
            return null;
        }
        if (njb2.getDisplayName() != null && !njb2.getDisplayName().equals("") && !njb2.getDisplayName().equalsIgnoreCase("Dummy Item")) {
            return njb2.getDisplayName();
        }
        return njb2.getNameUtterance().fjh();
    }

    public static final String cly(String string) {
        if (string == null || !string.startsWith(cool) || string.startsWith(coom)) {
            return null;
        }
        String string2 = coom + string.substring(cool.length());
        return ntu.bus(string2) != null ? string2 : null;
    }

    public static final nlg bru(int n) {
        njb njb2 = (njb)ResourceTree.dxj(n);
        if (njb2 == null) {
            nhv.aav(5, "SFResourceConstants", "getNameUtterance() ResourceType " + n + " is invalid.");
            return null;
        }
        return njb2.getNameUtterance();
    }

    public static final int brv(int n) {
        if (ResourceTree.adz(n, utq)) {
            String string = ResourceTree.dww(n);
            String string2 = vhi + string.substring(2, string.length());
            return ResourceTree.arm(string2);
        }
        if (ResourceTree.adz(n, uco)) {
            String string = ResourceTree.dww(n);
            String string3 = vhi + string.substring(2, string.length());
            return ResourceTree.arm(string3);
        }
        if (ResourceTree.adz(n, uub)) {
            String string = ResourceTree.dww(n);
            String string4 = vhi + string.substring(2, string.length());
            return ResourceTree.arm(string4);
        }
        return -1;
    }

    public static String brw(int n) {
        String string = null;
        if (n == uer) {
            string = "alfar_f_hands.xml";
        } else if (n == ues) {
            string = "alfar_m_hands.xml";
        } else if (n == uet) {
            string = "dwarf_f_hands.xml";
        } else if (n == ueu) {
            string = "dwarf_m_hands.xml";
        } else if (n == uev) {
            string = "human_f_hands.xml";
        } else if (n == uew) {
            string = "human_m_hands.xml";
        } else if (n == uex) {
            string = "mahirim_f_hands.xml";
        } else if (n == uey) {
            string = "mahirim_m_hands.xml";
        } else if (n == uez) {
            string = "mirdain_f_hands.xml";
        } else if (n == ufa) {
            string = "mirdain_m_hands.xml";
        } else if (n == ufb) {
            string = "ork_f_hands.xml";
        } else if (n == ufc) {
            string = "ork_m_hands.xml";
        }
        return string;
    }

    public static final afm adv(int n, int n2) {
        dem dem2 = SFResourceConstants.bsp(n);
        if (dem2 == null) {
            return null;
        }
        afm afm2 = dem2.acx(n2);
        if (afm2 == null) {
            return null;
        }
        return afm2;
    }

    public static String brx(int n) {
        afm afm2 = SFResourceConstants.adv(n, 1328);
        if (afm2 == null) {
            return SFResourceConstants.brt(n);
        }
        if (!(afm2 instanceof agi)) {
            return SFResourceConstants.brt(n);
        }
        return ((agi)afm2).aqc();
    }

    public static final float ame(int n, int n2) {
        if (n <= 0 || n2 <= 0) {
            return 0.0f;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sbv();
        if (sFListItemTree == null) {
            return 0.0f;
        }
        nfl nfl2 = (nfl)sFListItemTree.dxj(n2);
        if (nfl2 == null) {
            return 0.0f;
        }
        HashSet<Integer> hashSet = new HashSet<Integer>();
        float f = 0.0f;
        while (nfl2 != null) {
            int n3 = nfl2.sat();
            if (n3 > 0 && hashSet.add(new Integer(n3))) {
                f += SFResourceConstants.adw(n, n3);
            }
            if ((nfl2 = (nfl)sFListItemTree.aai(nfl2)) != null && !sFListItemTree.sgl().equals(nfl2)) continue;
            break;
        }
        return f;
    }

    public static final float adw(int n, int n2) {
        if (n <= 0) {
            return 0.0f;
        }
        if (n2 <= 0) {
            return 0.0f;
        }
        afu afu2 = (afu)SFResourceConstants.adv(n, n2);
        if (afu2 == null) {
            return 0.0f;
        }
        return afu2.aom();
    }

    public static final String aad(int n, int n2, String string) {
        assert (string.endsWith(".dds")) : string;
        Object object = string.substring(0, string.length() - 5);
        if (!((String)object).endsWith("_")) {
            if (ResourceTree.adz(n2, ujd)) {
                return string;
            }
            if (ResourceTree.adz(n2, ukb)) {
                return string;
            }
            return null;
        }
        if (ResourceTree.adz(n, uel)) {
            object = (String)object + "a.dds";
        } else if (ResourceTree.adz(n, uem)) {
            object = (String)object + "d.dds";
        } else if (ResourceTree.adz(n, uen)) {
            object = (String)object + "h.dds";
        } else if (ResourceTree.adz(n, ueo)) {
            object = (String)object + "ma.dds";
        } else if (ResourceTree.adz(n, uep)) {
            object = (String)object + "mi.dds";
        } else if (ResourceTree.adz(n, ueq)) {
            object = (String)object + "o.dds";
        } else {
            return null;
        }
        return object;
    }

    public static final float bry(int n) {
        if (n <= 0) {
            return 0.0f;
        }
        return SFResourceConstants.adw(n, 352);
    }

    public static final int brz(int n) {
        if (!ResourceTree.adz(n, ujv)) {
            return -1;
        }
        String string = ResourceTree.dww(n) + " Key";
        return ResourceTree.arm(string);
    }

    public static final SFPaperdollConstants$LayerTypes bsa(int n) {
        njb njb2 = (njb)ResourceTree.dxj(n);
        if (njb2 == null) {
            nhv.aav(5, "SFResourceConstants", "getLayerType() ListItem is null for resource '" + ResourceTree.dww(n) + "'");
            return null;
        }
        return njb2.fnn();
    }

    public static final int bsb(int n) {
        QuestMarkerTypes questMarkerTypes = QuestMarkerTypes.getValueByOrdinal(n);
        if (questMarkerTypes == null) {
            return -1;
        }
        switch (questMarkerTypes) {
            case RewardMarkerType: {
                return uqj;
            }
            case QuestTalkMarkerType: {
                return uqk;
            }
            case QuestDeliveryMarkerType: {
                return uqg;
            }
            case QuestKillMarkerType: {
                return uqi;
            }
            case QuestUseSkillMarkerType: {
                return uql;
            }
            case QuestGatherMarkerType: {
                return uqh;
            }
            case QuestSearchMarkerType: {
                return uqm;
            }
        }
        return -1;
    }

    public static final String bsc(int n) {
        njb njb2 = (njb)ResourceTree.dxj(n);
        if (njb2 == null) {
            return null;
        }
        if (ResourceTree.adz(n, ucl)) {
            return vhh + njb2.kfe();
        }
        return njb2.kfe();
    }

    public static final SFMeshObjectConstants$MeshTypes bsd(int n) {
        if (n <= 0) {
            return null;
        }
        if (ResourceTree.adz(n, ucg)) {
            if (ResourceTree.adz(n, uce)) {
                return SFMeshObjectConstants$MeshTypes.MESH_FOR_STRUCTURE;
            }
            return SFMeshObjectConstants$MeshTypes.MESH_FOR_PLAYER;
        }
        return SFMeshObjectConstants$MeshTypes.MESH_FOR_STRUCTURE;
    }

    public static final String bse(int n) {
        if (!ResourceTree.adz(n, ucn)) {
            nhv.aav(5, "SFResourceConstants", "getMonsterInventoryFileName() Resource '" + ResourceTree.dww(n) + "' is not a monster.");
            return null;
        }
        String string = ResourceTree.dww(n).toLowerCase();
        return vhj + string.substring(2, string.length()) + vhk;
    }

    public static final int aqa(String string) {
        if (string == null) {
            nhv.aav(5, "SFResourceConstants", "getTreasureMapResourceType() FileName is null.");
            return -1;
        }
        int n = SFResourceConstants.aqj(string);
        if (n <= 0) {
            nhv.aav(5, "SFResourceConstants", "getTreasureMapResourceType() FileName '" + string + "' is an invalid treasure map inventoryfile.");
            return -1;
        }
        if (!ResourceTree.adz(n, ulz)) {
            nhv.aav(5, "SFResourceConstants", "getTreasureMapResourceType() Resource '" + ResourceTree.dww(n) + "' is not a treasure map item.");
            return -1;
        }
        return n;
    }

    public static SFResourceConstants$SpawnClass ben(float f) {
        if (f > 700.0f) {
            return SFResourceConstants$SpawnClass.VERY_HARD;
        }
        if (f > 400.0f) {
            return SFResourceConstants$SpawnClass.HARD;
        }
        if (f > 300.0f) {
            return SFResourceConstants$SpawnClass.MEDIUM;
        }
        if (f > 150.0f) {
            return SFResourceConstants$SpawnClass.EASY;
        }
        return SFResourceConstants$SpawnClass.VERY_EASY;
    }

    public static boolean bsf(int n) {
        if (n == udm) {
            return true;
        }
        if (n == udl) {
            return true;
        }
        if (n == udw) {
            return true;
        }
        if (n == udv) {
            return true;
        }
        return n == udz;
    }

    public static final boolean fdj(int n) {
        if (SFResourceConstants.bsf(n) || SFResourceConstants.bsw(n)) {
            return false;
        }
        return SFResourceConstants.ben(SFResourceConstants.bry(n)) == SFResourceConstants$SpawnClass.VERY_EASY;
    }

    public static final int bsg(int n) {
        if (SFResourceConstants.bsf(n)) {
            return upm;
        }
        if (SFResourceConstants.bsw(n)) {
            return upo;
        }
        switch (SFResourceConstants.ben(SFResourceConstants.bry(n)).ordinal()) {
            case 4: {
                return upl;
            }
            case 3: {
                return upk;
            }
            case 2: {
                return upj;
            }
            case 1: {
                return upi;
            }
        }
        return uph;
    }

    public static final int aqb(String string) {
        if (string == null) {
            nhv.aav(5, "SFResourceConstants", "getMonsterResourceType() FileName is null.");
            return -1;
        }
        int n = SFResourceConstants.aqj(string);
        if (n <= 0) {
            nhv.aav(5, "SFResourceConstants", "getMonsterResourceType() FileName '" + string + "' is an invalid monster inventoryfile.");
            return -1;
        }
        if (!ResourceTree.adz(n, ucn)) {
            nhv.aav(5, "SFResourceConstants", "getMonsterResourceType() Resource '" + ResourceTree.dww(n) + "' is not a monster.");
            return -1;
        }
        return n;
    }

    public static final String bsh(int n) {
        if (ResourceTree.adz(n, uub)) {
            return vhn;
        }
        if (ResourceTree.adz(n, ucd)) {
            return vhm;
        }
        if (ResourceTree.adz(n, uch)) {
            return vho;
        }
        if (ResourceTree.adz(n, uck)) {
            return vhp;
        }
        if (ResourceTree.adz(n, uco)) {
            return vhq;
        }
        if (ResourceTree.adz(n, ucs)) {
            return vhr;
        }
        if (ResourceTree.adz(n, utq)) {
            return vhs;
        }
        return null;
    }

    public static final int bsi(int n) {
        if (n <= 0) {
            return -1;
        }
        int n2 = SFResourceConstants.emu(n);
        if (n2 > 0) {
            n = n2;
        }
        if (ResourceTree.adz(n, uer)) {
            return 0;
        }
        if (ResourceTree.adz(n, ues)) {
            return 1;
        }
        if (ResourceTree.adz(n, uet)) {
            return 2;
        }
        if (ResourceTree.adz(n, ueu)) {
            return 3;
        }
        if (ResourceTree.adz(n, uev)) {
            return 4;
        }
        if (ResourceTree.adz(n, uew)) {
            return 5;
        }
        if (ResourceTree.adz(n, uex)) {
            return 6;
        }
        if (ResourceTree.adz(n, uey)) {
            return 7;
        }
        if (ResourceTree.adz(n, uez)) {
            return 8;
        }
        if (ResourceTree.adz(n, ufa)) {
            return 9;
        }
        if (ResourceTree.adz(n, ufb)) {
            return 10;
        }
        if (ResourceTree.adz(n, ufc)) {
            return 11;
        }
        if (ResourceTree.adz(n, ufe)) {
            return 12;
        }
        if (ResourceTree.adz(n, uff)) {
            return 13;
        }
        if (ResourceTree.adz(n, ufg)) {
            return 14;
        }
        if (ResourceTree.adz(n, ufh)) {
            return 15;
        }
        if (ResourceTree.adz(n, ufi)) {
            return 16;
        }
        if (ResourceTree.adz(n, ufj)) {
            return 17;
        }
        if (ResourceTree.adz(n, uco)) {
            return 18;
        }
        return -1;
    }

    public static final int bsj(int n) {
        switch (n) {
            case 0: {
                return uer;
            }
            case 1: {
                return ues;
            }
            case 2: {
                return uet;
            }
            case 3: {
                return ueu;
            }
            case 4: {
                return uev;
            }
            case 5: {
                return uew;
            }
            case 6: {
                return uex;
            }
            case 7: {
                return uey;
            }
            case 8: {
                return uez;
            }
            case 9: {
                return ufa;
            }
            case 10: {
                return ufb;
            }
            case 11: {
                return ufc;
            }
        }
        return -1;
    }

    public static float aag(float f, float f2, int n) {
        float f3 = 0.025f;
        if (!SFResourceConstants.buk(n)) {
            return f;
        }
        return f - (80.0f - f2) / 10.0f * f3;
    }

    public static float bsk(int n) {
        if (ResourceTree.adz(n, ugx) || ResourceTree.adz(n, ugn)) {
            Map map2 = SFGamelogicInfo.scr();
            dex dex2 = (dex)map2.get(SFGamelogicInfo.sby().dww(n));
            if (dex2 == null) {
                return 0.0f;
            }
            return dex2.vkr;
        }
        if (ResourceTree.adz(n, ulo)) {
            return dhc.bwc(n);
        }
        return 0.0f;
    }

    public static float adx(int n, int n2) {
        if (ResourceTree.adz(n, ulo)) {
            float f = dhc.bwc(n);
            return SFResourceConstants.aag(0.8f, f, n2);
        }
        Map map2 = SFGamelogicInfo.scr();
        float f = ((dex)map2.get((Object)SFGamelogicInfo.sby().dww((int)n))).vkr;
        if (ResourceTree.adz(n, ugd)) {
            return SFResourceConstants.aag(0.5f, f, n2);
        }
        if (ResourceTree.adz(n, ugf)) {
            return SFResourceConstants.aag(0.5f, f, n2);
        }
        if (ResourceTree.adz(n, ugg)) {
            return SFResourceConstants.aag(0.6f, f, n2);
        }
        if (ResourceTree.adz(n, ugh)) {
            return SFResourceConstants.aag(0.6f, f, n2);
        }
        if (ResourceTree.adz(n, ugi)) {
            return SFResourceConstants.aag(0.6f, f, n2);
        }
        if (ResourceTree.adz(n, ugm)) {
            return SFResourceConstants.aag(0.3f, f, n2);
        }
        if (ResourceTree.adz(n, ugt)) {
            return SFResourceConstants.aag(0.6f, f, n2);
        }
        if (ResourceTree.adz(n, ugu)) {
            return SFResourceConstants.aag(0.5f, f, n2);
        }
        if (ResourceTree.adz(n, ugv)) {
            return SFResourceConstants.aag(0.5f, f, n2);
        }
        if (ResourceTree.adz(n, ugy)) {
            return SFResourceConstants.aag(0.4f, f, n2);
        }
        return 0.0f;
    }

    public static final String bsl(int n) {
        String string = ResourceTree.dww(n);
        if (string == null) {
            nhv.aav(5, "SFResourceConstants", "getPrettyResourceName() Invalid resourcetype provided: " + n);
            return null;
        }
        if (string.length() <= 2) {
            return string;
        }
        if (string.contains(vhu)) {
            return string.substring(2, string.length());
        }
        return string;
    }

    public static final String aqc(String string) {
        njb njb2;
        if (string == null) {
            nhv.aav(5, "SFResourceConstants", "getPrettyResourceNameFromResourceName() ResourceName is null.");
            return string;
        }
        ngx ngx2 = ResourceTree.brf(string);
        if (ngx2 != null && ngx2 instanceof njb && (njb2 = (njb)ngx2).getNameUtterance() != null) {
            return njb2.getNameUtterance().fjh();
        }
        if (string.length() > 2 && string.contains(vhu)) {
            return string.substring(2, string.length());
        }
        return string;
    }

    public static final float bsm(int n) {
        if (n <= 0) {
            return -1.0f;
        }
        afu afu2 = (afu)SFResourceConstants.adv(n, 1088);
        if (afu2 == null) {
            return -1.0f;
        }
        return afu2.aom();
    }

    public static QuestMarkerTypes bsn(int n) {
        if (n == uqj) {
            return QuestMarkerTypes.RewardMarkerType;
        }
        if (n == uqk) {
            return QuestMarkerTypes.QuestTalkMarkerType;
        }
        if (n == uqg) {
            return QuestMarkerTypes.QuestDeliveryMarkerType;
        }
        if (n == uqi) {
            return QuestMarkerTypes.QuestKillMarkerType;
        }
        if (n == uql) {
            return QuestMarkerTypes.QuestUseSkillMarkerType;
        }
        if (n == uqh) {
            return QuestMarkerTypes.QuestGatherMarkerType;
        }
        if (n == uqm) {
            return QuestMarkerTypes.QuestSearchMarkerType;
        }
        return null;
    }

    public static final int bso(int n) {
        int n2 = SFResourceConstants.emu(n);
        if (n2 > 0) {
            n = n2;
        }
        if (ResourceTree.adz(n, uel)) {
            return uel;
        }
        if (ResourceTree.adz(n, uem)) {
            return uem;
        }
        if (ResourceTree.adz(n, uen)) {
            return uen;
        }
        if (ResourceTree.adz(n, ueo)) {
            return ueo;
        }
        if (ResourceTree.adz(n, uep)) {
            return uep;
        }
        if (ResourceTree.adz(n, ueq)) {
            return ueq;
        }
        nhv.aav(5, "SFResourceConstants", "getRaceResourceType() Resource '" + ResourceTree.dww(n) + "' is not a player race.");
        return -1;
    }

    public static final dem bsp(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFResourceConstants", "getResourceAttributeInfo() ResourceType is invalid.");
            return null;
        }
        return (dem)SFGamelogicInfo.scu().get(n);
    }

    public static final float bsq(int n) {
        njb njb2 = (njb)ResourceTree.dxj(n);
        if (njb2 == null) {
            nhv.aav(5, "SFResourceConstants", "getResourceBaseCost() ResourceType " + n + " is invalid.");
            return 0.0f;
        }
        return njb2.sjg();
    }

    public static final String aqd(String string) {
        assert (SFDarkfallConfig.bpmh == 12);
        if (string == null) {
            nhv.aav(5, "SFResourceConstants", "getResourceName() HarvestedDisplayName is null.");
            return null;
        }
        return (String)vif.get(string);
    }

    public static final int aqe(String string) {
        njb njb2;
        if (string == null) {
            nhv.aav(5, "SFResourceConstants", "getResourceTypeForMeshFileName() MeshFileName is null.");
            return -1;
        }
        if (string.toLowerCase().startsWith(vhg)) {
            string = string.substring(vhg.length() + 1);
        }
        if ((njb2 = ResourceTree.aca(ucs, string)) != null && ResourceTree.aag(njb2) == null) {
            njb njb3;
            if (coon.add(string.toLowerCase()) && (njb3 = ResourceTree.aca(ufd, string)) != null) {
                nhv.aav(4, "SFResourceConstants", "getResourceTypeForMeshFileName() '" + string + "' is the player body of '" + njb2.getName() + "' but '" + njb3.getName() + "' declares it too - resolving to the player race. Give the NPC its own mesh.");
            }
            return njb2.getType();
        }
        njb njb4 = ResourceTree.aca(ufd, string);
        if (njb4 != null) {
            return njb4.getType();
        }
        if (njb2 != null) {
            return njb2.getType();
        }
        njb4 = ResourceTree.aca(ucn, string);
        if (njb4 != null) {
            return njb4.getType();
        }
        nhv.aav(5, "SFResourceConstants", "getResourceTypeForMeshFileName() Could not find any matching resource for meshfilename '" + string + "'");
        return -1;
    }

    public static final nkh bsr(int n) {
        njb njb2 = (njb)ResourceTree.dxj(n);
        while (njb2 != null) {
            if (njb2.sjc() != null) {
                return njb2.sjc();
            }
            njb2 = (njb)ResourceTree.aai(njb2);
        }
        return null;
    }

    public static final doh bss(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFResourceConstants", "isDefaultWeapon() ResourceType is invalid.");
            return null;
        }
        doh doh2 = (doh)SFGamelogicInfo.sdj().get(n);
        if (doh2 != null) {
            return doh2;
        }
        int n2 = ResourceTree.dxi(n);
        return SFResourceConstants.bss(n2);
    }

    public static float bst(int n) {
        float f = 1.5f;
        String string = SFResourceConstants.bsc(n);
        Map map2 = afl.acb(string);
        if (map2 == null) {
            return f;
        }
        afk afk2 = (afk)map2.get("AttachPoint Character Eye Center");
        if (afk2 == null || (f = afk2.amy().y) <= 0.0f || f >= 10.0f) {
            // empty if block
        }
        return f;
    }

    public static float bsu(int n) {
        float f = 1.0f;
        String string = SFResourceConstants.bsc(n);
        Map map2 = afl.acb(string);
        if (map2 == null) {
            return f;
        }
        afk afk2 = (afk)map2.get("AttachPoint Character Chest Center");
        if (afk2 == null || (f = afk2.amy().y) <= 0.0f || f >= 10.0f) {
            // empty if block
        }
        return f;
    }

    public static float bcp(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFResourceConstants", "getUnitWeight() ResourceType is invalid.");
            return -1.0f;
        }
        afu afu2 = (afu)SFResourceConstants.adv(n, 1104);
        if (afu2 == null) {
            nhv.aav(5, "SFResourceConstants", "getUnitWeight() Weight attribute for '" + ResourceTree.dww(n) + "' was not found.");
            return -1.0f;
        }
        int n2 = SFResourceConstants.brr(n);
        if (n2 == 1) {
            return afu2.aom();
        }
        return afu2.aom() / (float)n2;
    }

    public static final float bsv(int n) {
        if (!SFResourceConstants.brg(n)) {
            nhv.aav(5, "SFResourceConstants", "getUnspawnTimer() This resourcestype can NOT be unspawned: '" + ResourceTree.dww(n) + "'");
            return 0.0f;
        }
        if (ResourceTree.adz(n, uco)) {
            return 5.0f;
        }
        if (ResourceTree.adz(n, utr)) {
            return 10.0f;
        }
        if (ResourceTree.adz(n, utq)) {
            return 120.0f;
        }
        if (ResourceTree.adz(n, uub)) {
            if (n == uwl) {
                return 5.0f;
            }
            if (n == uwx) {
                return 60.0f;
            }
            if (n == uwm || n == uwn || n == uwo || n == uwp || n == uwq || n == uwr || n == uws || n == uwy) {
                return 120.0f;
            }
            if (n == uwt || n == uwu || n == uwv) {
                return 180.0f;
            }
            if (n == uww) {
                return 300.0f;
            }
            nhv.aav(5, "SFResourceConstants", "getUnspawnTimer() Unknown shiptype: '" + ResourceTree.dww(n) + "'");
            return 60.0f;
        }
        nhv.aav(0, "SFResourceConstants", "getUnspawnTimer() Unknown resourcetype: '" + ResourceTree.dww(n) + "'");
        return 0.0f;
    }

    public static boolean bsw(int n) {
        if (n == uig) {
            return true;
        }
        if (n == uih) {
            return true;
        }
        if (n == uii) {
            return true;
        }
        if (n == uij) {
            return true;
        }
        if (n == uik) {
            return true;
        }
        if (n == uil) {
            return true;
        }
        if (n == uim) {
            return true;
        }
        if (n == uin) {
            return true;
        }
        if (n == uio) {
            return true;
        }
        if (n == uip) {
            return true;
        }
        return n == uiq;
    }

    public static boolean bsx(int n) {
        if (n == vgt) {
            return true;
        }
        if (n == vgu) {
            return true;
        }
        if (n == vgv) {
            return true;
        }
        if (ResourceTree.adz(n, vgw)) {
            return n != vhb;
        }
        if (n == vhc) {
            return true;
        }
        return n == vhd;
    }

    public static boolean bsy(int n) {
        if (n == vby || n == vbz) {
            return true;
        }
        if (n == vbu) {
            return true;
        }
        if (SFResourceConstants.bqu(n)) {
            return true;
        }
        if (SFResourceConstants.bqv(n)) {
            return true;
        }
        if (ResourceTree.adz(n, vbv)) {
            return true;
        }
        if (ResourceTree.adz(n, uxw)) {
            return true;
        }
        return ResourceTree.adz(n, vdo);
    }

    public static boolean bsz(int n) {
        if (n == vby || n == vbz) {
            return true;
        }
        if (n == vbu) {
            return true;
        }
        if (n == vbw) {
            return true;
        }
        return n == vbx;
    }

    public static boolean bta(int n) {
        return ResourceTree.adz(n, ulh);
    }

    public static boolean btb(int n) {
        if (ResourceTree.adz(n, ukt)) {
            return true;
        }
        return ResourceTree.adz(n, uku);
    }

    public static final boolean btc(int n) {
        return n == ujm;
    }

    public static final boolean btd(int n) {
        return n == uug || n == uuh || n == uui;
    }

    public static final boolean bte(int n) {
        return n == uuj || n == uuk || n == uul;
    }

    public static final boolean btf(int n) {
        return n == uug || n == uuh || n == uui || n == uum;
    }

    public static final int btg(int n) {
        if (n == uug) {
            return uuj;
        }
        if (n == uuh) {
            return uuk;
        }
        if (n == uui) {
            return uul;
        }
        assert (false);
        return uuk;
    }

    public static final boolean bth(int n) {
        if (ResourceTree.adz(n, uti)) {
            return true;
        }
        if (ResourceTree.adz(n, uco)) {
            return true;
        }
        if (ResourceTree.adz(n, ulv)) {
            return true;
        }
        return ResourceTree.adz(n, utw);
    }

    public static boolean bti(int n) {
        if (ResourceTree.adz(n, uti)) {
            return true;
        }
        if (ResourceTree.adz(n, ulv)) {
            return true;
        }
        return ResourceTree.adz(n, utw);
    }

    public static boolean btj(int n) {
        return ResourceTree.adz(n, uco);
    }

    public static boolean btk(int n) {
        return ResourceTree.adz(n, utq);
    }

    public static boolean btl(int n) {
        return ResourceTree.adz(n, utw);
    }

    public static double btm(int n) {
        if (ResourceTree.adz(n, uce)) {
            return 0.2;
        }
        if (SFResourceConstants.btj(n)) {
            return 0.5;
        }
        if (SFResourceConstants.bti(n)) {
            return 0.5;
        }
        if (ResourceTree.adz(n, ukc)) {
            return 2.0;
        }
        if (ResourceTree.adz(n, urw)) {
            return 1.0;
        }
        if (n == utj || ResourceTree.adz(n, uxj) || ResourceTree.adz(n, uzo)) {
            return 0.5;
        }
        if (n == vdg) {
            return 0.5;
        }
        if (ResourceTree.adz(n, ucs)) {
            return 0.5;
        }
        return 0.0;
    }

    public static boolean btn(int n) {
        boolean bl = false;
        if (ResourceTree.adz(n, urw)) {
            bl = true;
        } else if (n == uci) {
            bl = true;
        }
        return bl;
    }

    public static boolean bto(int n) {
        return n == umn || n == umo || n == ump;
    }

    public static boolean btp(int n) {
        return n == und || n == une || n == unf;
    }

    public static int btq(int n) {
        if (n == umn) {
            return und;
        }
        if (n == umo) {
            return une;
        }
        if (n == ump) {
            return unf;
        }
        return -1;
    }

    public static int btr(int n) {
        if (n == und) {
            return umn;
        }
        if (n == une) {
            return umo;
        }
        if (n == unf) {
            return ump;
        }
        return -1;
    }

    public static boolean bts(int n) {
        return n == una || n == unb || n == umz || n == unc;
    }

    public static boolean btt(int n) {
        return n == ums || n == umt || n == umq || n == umu;
    }

    public static boolean btu(int n) {
        return n == ums || n == umt;
    }

    public static boolean btv(int n) {
        return n == umq;
    }

    public static boolean btw(int n) {
        return n == ung || n == unh;
    }

    public static int btx(int n) {
        if (n == ums) {
            return ung;
        }
        if (n == umt) {
            return unh;
        }
        return -1;
    }

    public static int bty(int n) {
        if (n == ung) {
            return ums;
        }
        if (n == unh) {
            return umt;
        }
        return -1;
    }

    public static int btz(int n) {
        if (una == n) {
            return ums;
        }
        if (unb == n) {
            return umt;
        }
        if (umy == n) {
            return ump;
        }
        if (umx == n) {
            return umo;
        }
        if (umw == n) {
            return umn;
        }
        if (una == n) {
            return ums;
        }
        if (una == n) {
            return ums;
        }
        if (umz == n) {
            return umq;
        }
        if (unc == n) {
            return umu;
        }
        return -1;
    }

    public static boolean bua(int n) {
        if (SFResourceConstants.bto(n)) {
            return true;
        }
        if (SFResourceConstants.btu(n)) {
            return true;
        }
        return SFResourceConstants.btv(n);
    }

    public static boolean bub(int n) {
        if (SFResourceConstants.btp(n)) {
            return true;
        }
        return SFResourceConstants.btw(n);
    }

    public static boolean buc(int n) {
        return umu == n;
    }

    public static final boolean bud(int n) {
        if (n == utj) {
            return true;
        }
        if (ResourceTree.adz(n, uxj)) {
            return true;
        }
        if (ResourceTree.adz(n, vds)) {
            return true;
        }
        if (ResourceTree.adz(n, umm) && !ResourceTree.adz(n, umr)) {
            return true;
        }
        return ResourceTree.adz(n, uzo);
    }

    public static final boolean bue(int n) {
        return n == uqu || n == uqv || n == uqw || n == uqx || n == uqy;
    }

    public static final boolean buf(int n) {
        if (ResourceTree.adz(n, ugz)) {
            return true;
        }
        if (ResourceTree.adz(n, uha)) {
            return true;
        }
        if (ResourceTree.adz(n, uhb)) {
            return true;
        }
        if (ResourceTree.adz(n, uhc)) {
            return true;
        }
        if (ResourceTree.adz(n, uhd)) {
            return true;
        }
        if (ResourceTree.adz(n, uhe)) {
            return true;
        }
        if (ResourceTree.adz(n, uhf)) {
            return true;
        }
        if (ResourceTree.adz(n, uhg)) {
            return true;
        }
        if (ResourceTree.adz(n, uhh)) {
            return true;
        }
        return ResourceTree.adz(n, uhi);
    }

    public static final boolean bug(int n) {
        if (n == uqu) {
            return true;
        }
        if (n == uqv) {
            return true;
        }
        if (n == uqw) {
            return true;
        }
        if (n == uqx) {
            return true;
        }
        return n == uqy;
    }

    public static int buh(int n) {
        if (n == uqt) {
            return uqu;
        }
        if (n == url) {
            return uqv;
        }
        if (n == ura) {
            return uqw;
        }
        if (n == uqr) {
            return uqx;
        }
        if (n == urm) {
            return uqy;
        }
        return -1;
    }

    public static final boolean bui(int n) {
        return n == vbh || n == vbi || n == vbj || n == vbk || n == vbl || n == vbm;
    }

    public static final boolean buj(int n) {
        if (!ResourceTree.adz(n, ucs)) {
            return true;
        }
        if (ResourceTree.adz(n, uel)) {
            return !ResourceTree.adz(n, uer);
        }
        if (ResourceTree.adz(n, uem)) {
            return !ResourceTree.adz(n, uet);
        }
        if (ResourceTree.adz(n, uen)) {
            return !ResourceTree.adz(n, uev);
        }
        if (ResourceTree.adz(n, ueo)) {
            return !ResourceTree.adz(n, uex);
        }
        if (ResourceTree.adz(n, uep)) {
            return !ResourceTree.adz(n, uez);
        }
        if (ResourceTree.adz(n, ueq)) {
            return !ResourceTree.adz(n, ufb);
        }
        nhv.aav(5, "SFResourceConstants", "isMaleResource() Resource '" + ResourceTree.dww(n) + "' is not a player race.");
        assert (false);
        return false;
    }

    public static boolean aqf(String string) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        int n = sFListItemTree.arm(string);
        for (int n2 : viw) {
            if (!sFListItemTree.adz(n, n2)) continue;
            return true;
        }
        return false;
    }

    public static boolean aqg(String string) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        int n = sFListItemTree.arm(string);
        for (int n2 : viv) {
            if (!sFListItemTree.adz(n, n2)) continue;
            return false;
        }
        return true;
    }

    public static int aqh(String string) {
        int n;
        int n2 = 0;
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (sFListItemTree.adz(n = sFListItemTree.arm(string), udq)) {
            return 3;
        }
        if (sFListItemTree.adz(n, udr) || sFListItemTree.adz(n, uds) || sFListItemTree.adz(n, udt) || sFListItemTree.adz(n, udu)) {
            return 3;
        }
        if (SFResourceConstants.aqf(string)) {
            return 1;
        }
        if (SFResourceConstants.aqg(string)) {
            return 1;
        }
        return n2;
    }

    public static final boolean buk(int n) {
        return ResourceTree.adz(n, ucn);
    }

    public static final boolean bul(int n) {
        return SFResourceConstants.buk(n) || SFResourceConstants.buq(n);
    }

    public static final boolean bum(int n) {
        if (ResourceTree.adz(n, ulg)) {
            return true;
        }
        return ResourceTree.adz(n, ugs);
    }

    public static boolean bun(int n) {
        if (SFResourceConstants.bup(n)) {
            return false;
        }
        if (SFResourceConstants.erl(n)) {
            return false;
        }
        if (SFResourceConstants.fdk(n)) {
            return false;
        }
        if (n == ukv) {
            return false;
        }
        return !ResourceTree.adz(n, vfy);
    }

    public static final boolean fdk(int n) {
        if (n <= 0 || SFDarkfallConfig.sag()) {
            return false;
        }
        if (!ResourceTree.adz(n, uky)) {
            return false;
        }
        return cooo.fcy(n);
    }

    public static final boolean erl(int n) {
        if (n <= 0) {
            return false;
        }
        return n == ckrf || n == ckrg || n == ckrh || n == clke || n == clkf || n == conz || n == cood || SFResourceConstants.fdm(n);
    }

    public static final boolean erm(int n) {
        if (n <= 0) {
            return false;
        }
        return n == uec || n == ckrf;
    }

    public static final boolean fdl(int n) {
        if (n <= 0) {
            return false;
        }
        return n == cony;
    }

    public static final boolean ern(int n) {
        if (n <= 0) {
            return false;
        }
        return n == uby || n == ckrg;
    }

    public static final boolean ero(int n) {
        if (n <= 0) {
            return false;
        }
        return n == ubz || n == ckrh;
    }

    public static final boolean fdm(int n) {
        return n > 0 && (n == cooa || n == coob || n == cooc);
    }

    public static final boolean esv(int n) {
        if (n <= 0) {
            return false;
        }
        return n == clke || clkc > 0 && ResourceTree.adz(n, clkc);
    }

    public static final boolean esw(int n) {
        if (n <= 0) {
            return false;
        }
        return n == clkf || clkd > 0 && ResourceTree.adz(n, clkd);
    }

    public static final boolean fdn(int n) {
        if (n <= 0) {
            return false;
        }
        return n == conz || conj > 0 && ResourceTree.adz(n, conj);
    }

    public static boolean aaa(hsc hsc2) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        return !sFListItemTree.adz(hsc2.mjw().Type, ugx) && !sFListItemTree.adz(hsc2.mjw().Type, ujb) && !sFListItemTree.adz(hsc2.mjw().Type, uja) || hsc2.adl(1360) != null;
    }

    public static boolean buo(int n) {
        if (ResourceTree.adz(n, ugx)) {
            return true;
        }
        if (ResourceTree.adz(n, ujb)) {
            return true;
        }
        return ResourceTree.adz(n, uja);
    }

    public static final boolean bup(int n) {
        if (n <= 0) {
            return false;
        }
        if (n == van) {
            return true;
        }
        if (SFResourceConstants.buf(n)) {
            return true;
        }
        if (SFResourceConstants.bum(n)) {
            return true;
        }
        if (ResourceTree.adz(n, ujm)) {
            return true;
        }
        if (ResourceTree.adz(n, ull)) {
            return true;
        }
        return ResourceTree.adz(n, vgn);
    }

    public static final boolean buq(int n) {
        if (n <= 0) {
            return false;
        }
        if (ResourceTree.adz(n, ucs)) {
            return true;
        }
        return n == uci;
    }

    public static final boolean bur(int n) {
        return n == uma || n == umb || n == umc || n == umd;
    }

    public static final boolean bus(int n) {
        if (n <= 0) {
            return false;
        }
        return ResourceTree.adz(n, uti);
    }

    public static final boolean but(int n) {
        if (n <= 0) {
            return false;
        }
        if (ResourceTree.adz(n, utn)) {
            return true;
        }
        if (ResourceTree.adz(n, uxx)) {
            return true;
        }
        return ResourceTree.adz(n, urw);
    }

    public static final boolean esx(int n) {
        if (n <= 0) {
            return false;
        }
        if (SFResourceConstants.buu(n)) {
            return false;
        }
        if (SFResourceConstants.bsy(n) || ResourceTree.adz(n, ukp) || ResourceTree.adz(n, aybg)) {
            return false;
        }
        if (SFResourceConstants.bsr(n) != null) {
            return true;
        }
        if (SFResourceConstants.btm(n) > 0.0) {
            return true;
        }
        if (SFResourceConstants.bvk(n) || SFResourceConstants.bvl(n)) {
            return true;
        }
        return ResourceTree.adz(n, vdg);
    }

    public static final boolean fdo(int n) {
        if (n <= 0) {
            return false;
        }
        if (ResourceTree.adz(n, uce) || ResourceTree.adz(n, ukc)) {
            return true;
        }
        if (SFResourceConstants.btj(n) || SFResourceConstants.bti(n) && !ResourceTree.adz(n, utw)) {
            return true;
        }
        if (SFResourceConstants.bud(n) && !SFResourceConstants.bua(n) && !SFResourceConstants.bub(n)) {
            return true;
        }
        if (ResourceTree.adz(n, ucs) || ResourceTree.adz(n, usa) || ResourceTree.adz(n, veg) || ResourceTree.adz(n, ury) || ResourceTree.adz(n, urz)) {
            return true;
        }
        if (SFResourceConstants.efd(n)) {
            return true;
        }
        return ResourceTree.adz(n, usd);
    }

    public static void peu() {
    }

    public static final boolean buu(int n) {
        return ResourceTree.adz(n, ucs);
    }

    public static final boolean fdp(int n) {
        int n2;
        if (n <= 0 || vbt <= 0) {
            return false;
        }
        if (!ResourceTree.adz(n, vbt)) {
            return false;
        }
        int[] nArray = cooq;
        if (nArray == null) {
            nArray = new int[coop.length];
            for (n2 = 0; n2 < nArray.length; ++n2) {
                nArray[n2] = ResourceTree.arm(coop[n2]);
            }
            cooq = nArray;
        }
        for (n2 = 0; n2 < nArray.length; ++n2) {
            if (nArray[n2] <= 0 || !ResourceTree.adz(n, nArray[n2])) continue;
            return true;
        }
        return false;
    }

    public static final boolean act(int n, boolean bl) {
        if (n <= 0) {
            return false;
        }
        if (ulv > 0 && ResourceTree.adz(n, ulv) || SFResourceConstants.bti(n)) {
            return bl;
        }
        if (SFResourceConstants.fdp(n)) {
            return false;
        }
        int[] nArray = new int[]{ufd, uce, ujv, ukc, ulx, ulh, urw, vbt};
        for (int i = 0; i < nArray.length; ++i) {
            if (nArray[i] <= 0 || !ResourceTree.adz(n, nArray[i])) continue;
            return true;
        }
        if (SFResourceConstants.bud(n)) {
            return true;
        }
        return SFResourceConstants.btj(n) && !SFResourceConstants.bti(n);
    }

    public static final boolean buv(int n) {
        njb njb2 = (njb)ResourceTree.dxj(n);
        if (njb2 == null) {
            return false;
        }
        return njb2.fnz();
    }

    public static final boolean etg(int n) {
        int n2 = n;
        while (n2 > 0) {
            ngx ngx2 = ResourceTree.dxj(n2);
            if (ngx2 instanceof njb && ((njb)ngx2).whr()) {
                return true;
            }
            n2 = ResourceTree.dxi(n2);
        }
        return false;
    }

    public static float buw(int n) {
        float f = 0.5f;
        if (n >= 1) {
            f = 0.75f;
        }
        if (n >= 2) {
            f = 1.0f;
        }
        if (n >= 3) {
            f = 1.4f;
        }
        if (n >= 4) {
            f = 1.8f;
        }
        if (n >= 5) {
            f = 2.0f;
        }
        if (n >= 6) {
            f = 2.5f;
        }
        return f;
    }

    public static int bux(int n) {
        if (ResourceTree.adz(n, ukz)) {
            if (ResourceTree.adz(n, SFResourceConstants.apv("r_Veilron Chest Key"))) {
                return 1;
            }
            if (ResourceTree.adz(n, SFResourceConstants.apv("r_Neithal Chest Key"))) {
                return 1;
            }
            if (ResourceTree.adz(n, SFResourceConstants.apv("r_Leenspar Chest Key"))) {
                return 2;
            }
            if (ResourceTree.adz(n, SFResourceConstants.apv("r_Theyril Chest Key"))) {
                return 2;
            }
        } else if (ResourceTree.adz(n, ulz)) {
            if (ResourceTree.adz(n, SFResourceConstants.apv("r_Treasure Map Item"))) {
                return 1;
            }
            if (ResourceTree.adz(n, SFResourceConstants.apv("r_Large Treasure Map Item"))) {
                return 2;
            }
        } else {
            if (ResourceTree.adz(n, ubw)) {
                return 3;
            }
            if (ResourceTree.adz(n, ulr)) {
                if (SFResourceConstants.bsm(n) <= 1.0f) {
                    return 0;
                }
                if (SFResourceConstants.bsm(n) <= 2.0f) {
                    return 1;
                }
                if (SFResourceConstants.bsm(n) <= 3.0f) {
                    return 1;
                }
                if (SFResourceConstants.bsm(n) <= 4.0f) {
                    return 2;
                }
                if (SFResourceConstants.bsm(n) <= 5.0f) {
                    return 3;
                }
            } else if (ResourceTree.adz(n, SFResourceConstants.apv("r_Metal Ore"))) {
                if (ResourceTree.adz(n, SFResourceConstants.apv("r_Selentine Ore"))) {
                    return 1;
                }
                if (ResourceTree.adz(n, SFResourceConstants.apv("r_Veilron Ore"))) {
                    return 1;
                }
                if (ResourceTree.adz(n, SFResourceConstants.apv("r_Neithal Ore"))) {
                    return 1;
                }
                if (ResourceTree.adz(n, SFResourceConstants.apv("r_Leenspar Ore"))) {
                    return 2;
                }
                if (ResourceTree.adz(n, SFResourceConstants.apv("r_Theyril Ore"))) {
                    return 2;
                }
            } else {
                if (ResourceTree.adz(n, SFResourceConstants.apv("r_House Items"))) {
                    return 1;
                }
                if (ResourceTree.adz(n, SFResourceConstants.apv("r_House Building Items"))) {
                    return 1;
                }
            }
        }
        return 0;
    }

    public static int akd(float f) {
        int n = 0;
        if (f >= 0.0f) {
            n = 10;
        }
        if (f >= 10.0f) {
            n = 20;
        }
        if (f >= 20.0f) {
            n = 30;
        }
        if (f >= 30.0f) {
            n = 40;
        }
        if (f >= 40.0f) {
            n = 400;
        }
        if (f >= 50.0f) {
            n = 850;
        }
        if (f >= 60.0f) {
            n = 1150;
        }
        if (f == 65.0f) {
            n = 400;
        }
        if (f >= 70.0f) {
            n = 2500;
        }
        if (f >= 80.0f) {
            n = 4000;
        }
        return n;
    }

    public static int buy(int n) {
        if (n > 10000) {
            return uas;
        }
        if (n > 8000) {
            return 5;
        }
        if (n > 5000) {
            return 4;
        }
        if (n > 3500) {
            return 3;
        }
        if (n > 1000) {
            return 2;
        }
        if (n > 500) {
            return 1;
        }
        return 0;
    }

    public static int aba(int n, float f) {
        if (f > 0.5f) {
            float f2 = (f - 0.5f) / 2.5f + 1.0f;
            n = (int)((float)n * f2);
        } else {
            float f3 = f * 2.0f;
            n = (int)((float)n * f3);
        }
        return n;
    }

    public static final boolean buz(int n) {
        if (n <= 0) {
            return false;
        }
        if (ResourceTree.adz(n, ucs)) {
            return true;
        }
        if (SFResourceConstants.adu(n, 1328)) {
            return true;
        }
        return SFResourceConstants.bsr(n) != null;
    }

    public static final boolean bva(int n) {
        return !ResourceTree.adz(n, ujp);
    }

    public static final boolean bvb(int n) {
        if (SFResourceConstants.bvc(n)) {
            return true;
        }
        if (ResourceTree.adz(n, ujp)) {
            return true;
        }
        return ResourceTree.adz(n, ulg);
    }

    public static final boolean fdq(int n) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        return ujp > 0 && sFListItemTree != null && sFListItemTree.adz(n, ujp);
    }

    public static final boolean acu(int n, boolean bl) {
        return bl && !SFResourceConstants.fdq(n);
    }

    public static final boolean bvc(int n) {
        if (n <= 0) {
            return false;
        }
        return ResourceTree.adz(n, ulb);
    }

    public static final boolean ady(int n, int n2) {
        if (n <= 0) {
            return false;
        }
        if (n2 <= 0) {
            return false;
        }
        if (ResourceTree.adz(n, uco)) {
            return n2 == 352;
        }
        return !ResourceTree.adz(n, utx) && !ResourceTree.adz(n, uyy);
    }

    public static final boolean bvd(int n) {
        if (ResourceTree.adz(n, ujb)) {
            return true;
        }
        return ResourceTree.adz(n, uka);
    }

    public static final boolean bve(int n) {
        return ResourceTree.adz(n, ulr);
    }

    public static final boolean bvf(int n) {
        return ResourceTree.adz(n, ucw);
    }

    public static boolean egh(int n) {
        if (cdju > 0 && ResourceTree.adz(n, cdju)) {
            return true;
        }
        return cdjv > 0 && ResourceTree.adz(n, cdjv);
    }

    public static boolean eiu(int n) {
        if (n <= 0) {
            return false;
        }
        String string = ResourceTree.dww(n);
        return string != null && string.startsWith("r_gm_");
    }

    public static boolean egi(int n) {
        if (cdjv <= 0) {
            return false;
        }
        return ResourceTree.adz(n, cdjv);
    }

    public static final boolean aqi(String string) {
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

    public static final boolean bvg(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFResourceConstants", "needsPaperdollItemMap() ResourceType is invalid.");
            return false;
        }
        if (ResourceTree.adz(n, ucs)) {
            return true;
        }
        if (ResourceTree.adz(n, ufd)) {
            return true;
        }
        return SFResourceConstants.emu(n) > 0;
    }

    public static boolean adz(int n, int n2) {
        return ResourceTree.adz(n, n2);
    }

    public static boolean bvh(int n) {
        if (ResourceTree.adz(n, ujb)) {
            if (ResourceTree.adz(n, ujg)) {
                return true;
            }
            if (ResourceTree.adz(n, ujd)) {
                return true;
            }
            if (ResourceTree.adz(n, ujh)) {
                return true;
            }
            if (ResourceTree.adz(n, ujk)) {
                return true;
            }
        }
        return ResourceTree.adz(n, ujc);
    }

    private static final int aqj(String string) {
        if (string == null) {
            nhv.aav(5, "SFResourceConstants", "getResourceTypeFromInventoryFileName() FileName is null.");
            return -1;
        }
        if (!(string = string.toLowerCase()).startsWith(vhj)) {
            nhv.aav(5, "SFResourceConstants", "getResourceTypeFromInventoryFileName() FileName does not start with 'inv_'");
            return -1;
        }
        if (!string.endsWith(vhk)) {
            nhv.aav(5, "SFResourceConstants", "getResourceTypeFromInventoryFileName() FileName does not end with '.xml'");
            return -1;
        }
        String string2 = vhu + string.substring(vhj.length(), string.length() - vhk.length());
        return ResourceTree.arm(string2);
    }

    private static final SFColorRGBA[] aqk(String string) {
        if (string == null) {
            return new SFColorRGBA[0];
        }
        try {
            byte[] byArray = lqq.bev("bitmap/" + string);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
            lqm lqm2 = new lqm();
            lqm2.aaa(byteArrayInputStream);
            if (lqm2.qlq() != 24) {
                throw new InvalidObjectException("expected 24 bits per pixel");
            }
            if (lqm2.ovu() != 1) {
                throw new InvalidObjectException("expected 1 pixel height");
            }
            byteArrayInputStream.close();
            byte[] byArray2 = lqm2.qlr();
            SFColorRGBA[] sFColorRGBAArray = new SFColorRGBA[lqm2.ovt()];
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
            nhv.aav(5, "SFResourceConstants", "loadColorBitmap() SliderBitmap [" + string + "] not found. Color customization wil not work. Error: " + String.valueOf(exception));
            return new SFColorRGBA[]{SFColorRGBA.BRIGHT_WHITE};
        }
    }

    public static int aql(String string) {
        return ResourceTree.arm(string);
    }

    public static double bvi(int n) {
        if (n == vat) {
            return 10800.0;
        }
        if (n == vau) {
            return 21600.0;
        }
        return 0.0;
    }

    public static double bvj(int n) {
        if (n == vaw) {
            return 10800.0;
        }
        if (n == vax) {
            return 21600.0;
        }
        return 0.0;
    }

    public static boolean bvk(int n) {
        if (n == uvb || n == uvc || n == uvd) {
            return true;
        }
        if (n == uup || n == uuq || n == uur) {
            return true;
        }
        if (n == uuv || n == uuw || n == uux) {
            return true;
        }
        if (n == uus || n == uus || n == uuu) {
            return true;
        }
        if (n == uve || n == uvf || n == uvg) {
            return true;
        }
        return n == uuy || n == uuz || n == uva;
    }

    public static boolean bvl(int n) {
        if (n == uvt || n == uvu || n == uvv) {
            return true;
        }
        if (n == uvh || n == uvi || n == uvj) {
            return true;
        }
        if (n == uvn || n == uvo || n == uvp) {
            return true;
        }
        if (n == uvk || n == uvk || n == uvm) {
            return true;
        }
        if (n == uvw || n == uvx || n == uvy) {
            return true;
        }
        return n == uvq || n == uvr || n == uvs;
    }

    public static int aab(int n, SFRaceAlliance sFRaceAlliance) {
        return vig.aaa(n, sFRaceAlliance);
    }

    public static boolean ems(int n) {
        return cigk > 0 && ResourceTree.adz(n, cigk);
    }

    public static final boolean emt(int n) {
        return SFResourceConstants.buk(n) && !SFResourceConstants.ems(n) && !SFResourceConstants.egh(n);
    }

    public static final boolean euj(int n) {
        if (n <= 0) {
            return false;
        }
        return SFResourceConstants.ems(n) || SFResourceConstants.egh(n);
    }

    public static int emu(int n) {
        if (!SFResourceConstants.ems(n)) {
            return -1;
        }
        Integer n2 = n;
        Integer n3 = (Integer)cigl.get(n2);
        if (n3 != null) {
            return n3;
        }
        int n4 = SFResourceConstants.aqe(SFResourceConstants.bsc(n));
        if (n4 > 0 && !ResourceTree.adz(n4, ucs)) {
            n4 = -1;
        }
        if (n4 <= 0) {
            nhv.aav(5, "SFResourceConstants", "getCompanionBodyResourceType() Companion '" + ResourceTree.dww(n) + "' does not wear a player-race body - it will spawn undressed.");
        }
        cigl.put(n2, n4);
        return n4;
    }

    static {
        conq = 0;
        conr = 0;
        cons = 0;
        cont = 0;
        conu = 0;
        conv = 0;
        vhv = vhu.length();
        vib = null;
        vic = null;
        vid = ner.dwb(6);
        vie = ner.dwb(6);
        vif = ner.rzk();
        ResourceTree = SFGamelogicInfo.sby();
        vii = 0;
        vij = 1;
        vik = 2;
        vil = 3;
        vim = 4;
        vin = 5;
        vio = 6;
        vip = 7;
        viq = 8;
        vir = 9;
        vis = 10;
        vit = 11;
        viu = new deo[]{new deo(vii, "", 1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f), new deo(vij, "Ruined", 1.0f, 0.2f, 0.0f, 0.75f, 0.97f, 0.96f, 1.2f, 0.85f, 0.85f), new deo(vik, "Crude", 1.0f, 0.25f, 0.0f, 0.8f, 0.98f, 0.97f, 1.15f, 0.88f, 0.88f), new deo(vil, "Worn", 1.0f, 0.3f, 0.0f, 0.85f, 0.99f, 0.98f, 1.1f, 0.9f, 0.9f), new deo(vim, "Fine", 1.0f, 0.35f, 0.0f, 0.9f, 1.0f, 1.0f, 1.05f, 0.95f, 0.95f), new deo(vin, "Superior", 1.5f, 0.4f, 0.0f, 0.98f, 1.01f, 1.01f, 1.0f, 1.0f, 1.0f), new deo(vio, "Exceptional", 2.0f, 0.4f, 0.0f, 1.02f, 1.02f, 1.02f, 0.97f, 1.05f, 1.05f), new deo(vip, "Peerless", 3.0f, 0.45f, 0.0f, 1.04f, 1.03f, 1.05f, 0.95f, 1.1f, 1.1f), new deo(viq, "Immaculate", 5.0f, 0.75f, 0.0f, 1.08f, 1.04f, 1.05f, 0.9f, 1.15f, 1.15f), new deo(vir, "", 1.0f, 1.05f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.005f, 1.005f), new deo(vis, "Steelmaster", 1.0f, 1.05f, 0.1f, 1.0f, 1.0f, 1.0f, 1.0f, 1.005f, 1.005f), new deo(vit, "Oakmaster", 1.0f, 1.05f, 0.1f, 1.0f, 1.0f, 1.0f, 1.0f, 1.005f, 1.005f)};
        cklj = new String[]{"r_Dragon Fire", "r_Dragon Ice", "r_Devil", "r_Demon", "r_Kraken"};
        cklk = new String[]{"r_Siharo Darkbinder", "r_Chieftain Khalos", "r_Hellfire Juggernaught", "r_Fenris Alpha", "r_Hjor the Great", "r_Ironbark the Ancient", "r_Ironbeard Heavyfist", "r_Vlad Duskward", "r_Void Breaker", "r_Warlord Choppah", "r_Grand Tikoloshe"};
        coon = Collections.synchronizedSet(new HashSet());
        viv = new int[]{SFResourceConstants.apv("r_Ancient"), SFResourceConstants.apv("r_Baradron"), SFResourceConstants.apv("r_Behemoth"), SFResourceConstants.apv("r_Devil"), SFResourceConstants.apv("r_Demon"), SFResourceConstants.apv("r_Dragon Dark"), SFResourceConstants.apv("r_Dragon Fire"), SFResourceConstants.apv("r_Dragon Ice"), SFResourceConstants.apv("r_Elfwraith"), SFResourceConstants.apv("r_Eodrin"), SFResourceConstants.apv("r_Erodach"), SFResourceConstants.apv("r_Forest Golem"), SFResourceConstants.apv("r_Gardoroc"), SFResourceConstants.apv("r_Gargantua"), SFResourceConstants.apv("r_Gnoll Scourge"), SFResourceConstants.apv("r_Jotunn"), SFResourceConstants.apv("r_Kraken"), SFResourceConstants.apv("r_Leenspar Golem"), SFResourceConstants.apv("r_Minotaur King"), SFResourceConstants.apv("r_Neithal Golem"), SFResourceConstants.apv("r_Oak Sage"), SFResourceConstants.apv("r_Scorpion King"), SFResourceConstants.apv("r_Selentine Golem"), SFResourceConstants.apv("r_Snowclan Oracle"), SFResourceConstants.apv("r_Sun Exarch"), SFResourceConstants.apv("r_Theyril Golem"), SFResourceConstants.apv("r_Titan"), SFResourceConstants.apv("r_Veilron Golem"), SFResourceConstants.apv("r_Wildtribe Shaka")};
        viw = new int[]{SFResourceConstants.apv("r_beastman devastator"), SFResourceConstants.apv("r_Black Lord"), SFResourceConstants.apv("r_Blood Knight"), SFResourceConstants.apv("r_Bone Exarch"), SFResourceConstants.apv("r_Cairn Giant"), SFResourceConstants.apv("r_Celestial Greater"), SFResourceConstants.apv("r_Chosen of Khamset"), SFResourceConstants.apv("r_Deathless Mage"), SFResourceConstants.apv("r_Deathstalker Raptor"), SFResourceConstants.apv("r_Demon Queen"), SFResourceConstants.apv("r_Evil Eye"), SFResourceConstants.apv("r_Fire Giant"), SFResourceConstants.apv("r_Firescourge"), SFResourceConstants.apv("r_Frostjarl"), SFResourceConstants.apv("r_Gnoll Vilegaunt"), SFResourceConstants.apv("r_Gorra Dar"), SFResourceConstants.apv("r_Gray Ork Executioner"), SFResourceConstants.apv("r_Hand of Khamset"), SFResourceConstants.apv("r_Hill Giant Clobber"), SFResourceConstants.apv("r_Hooded One"), SFResourceConstants.apv("r_Icejarl"), SFResourceConstants.apv("r_Infernal Greater"), SFResourceConstants.apv("r_Lava Golem"), SFResourceConstants.apv("r_Menhir Sentinel"), SFResourceConstants.apv("r_Menhir Stoneguard"), SFResourceConstants.apv("r_Minotaur Brute"), SFResourceConstants.apv("r_Minotaur Hero"), SFResourceConstants.apv("r_Minotaur Shaman"), SFResourceConstants.apv("r_Moonbeast Ravager"), SFResourceConstants.apv("r_Mummy Greater"), SFResourceConstants.apv("r_Nalaed Elder"), SFResourceConstants.apv("r_Oathliege"), SFResourceConstants.apv("r_Obsidian Golem"), SFResourceConstants.apv("r_Raven Standard Officer"), SFResourceConstants.apv("r_Sandstone Golem"), SFResourceConstants.apv("r_Sasquatch"), SFResourceConstants.apv("r_Seidbound"), SFResourceConstants.apv("r_Shadow Knight"), SFResourceConstants.apv("r_Son of Ochran"), SFResourceConstants.apv("r_Svartdvergir Doombringer"), SFResourceConstants.apv("r_Thainlich"), SFResourceConstants.apv("r_Thainlord"), SFResourceConstants.apv("r_Treant"), SFResourceConstants.apv("r_Varangian Warthane"), SFResourceConstants.apv("r_Wildtribe Witch Doctor")};
        cooo = new rnc(new rni());
        coop = new String[]{"r_training dummy", "r_tall training dummy", "r_archery target", "r_mage totem", "r_mage totem tutorial", "r_generic interactive goblin shrine", "r_g12 statue for moonstaff", "r_h11 second guardian statue", "r_h11 third guardian statue", "r_h20 magic gravestone", "r_j18 statue for disease orb", "r_l15 marked gravestone", "r_p22 nithron scholar", "r_p22 shrine of dragons", "r_q11 durganons brazier", "r_U19 malevolent tree", "r_V11 shrine sadayel", "r_V15 shrine of memory", "r_V17 human statue", "r_x20 second guardian statue", "r_x20 third guardian statue"};
        uas = 6;
        cigl = ner.rzk();
    }
}

