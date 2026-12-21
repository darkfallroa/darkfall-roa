// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.clientcontrol.regions.SFFactionRegion;
import spenefett.gamelogic.framework.clientcontrol.regions.SFRegion;
import spenefett.gamelogic.framework.clientcontrol.regions.SFRegionTilesConfig;
import spenefett.gamelogic.framework.object.level.SFLevelMapMarker;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.structure.SFStructureStatus;
import spenefett.gamelogic.framework.object.territory.SFTerritoryGlyphDef;
import spenefett.gamelogic.framework.object.territory.SFTerritoryHoldingDef;
import spenefett.gamelogic.framework.object.territory.SFTerritoryMapConfig;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage$OPERATION;
import spenefett.gui.darkfall.IObserverForMarkers;
import spenefett.gui.darkfall.IObserverForMarkers$Type;
import spenefett.gui.darkfall.SFDocumentOptionsMap;
import spenefett.gui.darkfall.SFDocumentOptionsMap$MarkerDisplayStyle;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.SFComponent$ClipToParentEnum;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDimension;
import spenefett.util.SFDirection1D;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFGamelogicInfo$TileRating;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public abstract class irm
extends laz {
    protected static final List arqb = Collections.unmodifiableList(Arrays.asList(new irz("MarkersSpawnVeryEasy", hry.aocp), new irz("MarkersSpawnEasy", hry.aocq), new irz("MarkersSpawnMedium", hry.aocr), new irz("MarkersSpawnHard", hry.aocs), new irz("MarkersSpawnVeryHard", hry.aoct), new irz("MarkersSpawnBoss", hry.aocu), new irz("MarkersSpawnDungeon", hry.aocv), new irz("MarkersSpawnChampion", hry.aocw), new irz("MarkersPortals", hry.aocx), new irz("MarkersDungeons", hry.aocy), new irz("MarkersQuest", hry.aocz), new irz("MarkersBindstone", hry.aoda), new irz("MarkersGreaterstone", hry.aodb), new irz("MarkersChaosstone", hry.aodc), new irz("MarkersAnnotation", hry.aodd), new irz("MarkersConquest", hry.aode), new irz("MarkersPartyPlayer", hry.aodf), new irz("MarkersPartyWaypoint", hry.aodg), new irz("MarkersVendor", hry.aodh), new irz("MarkersNpcCity", hry.aodj), new irz("MarkersPlayerCity", hry.aodk), new irz("MarkersFactionPlayerCity", hry.aodl), new irz("MarkersCity", hry.aodi), new irz("MarkersClanMembers", hry.aodm), new irz("MarkersHousing", hry.aodn), new irz("MarkersControlPoints", hry.aodo), new irz("MarkersFortress", hry.aodq), new irz("MarkersTradeRoute", hry.aodp), new irz("MarkersPlayers", hry.aodr), new irz("MarkersSiegestone", hry.aods), new irz("MarkersPlayerDeployedObjects", hry.aodt), new irz("MarkersFunFlags", hry.aodu), new irz("MarkersEnchantmentStation", hry.aodv), new irz("MarkersLaboratory", hry.aodw), new irz("MarkersAnvil", hry.aodx), new irz("MarkersOven", hry.aody), new irz("MarkersSmelter", hry.aodz), new irz("MarkersWorkbench", hry.aoea), new irz("MarkersBank", hry.aoeb), new irz("MarkersKeyChests", hry.crkg), new irz("MarkersWildernessBanks", hry.crkh), new irz("MarkersChaosstone", hry.aodc)));
    protected static final List arqc = Collections.unmodifiableList(Arrays.asList("OverlaysTileRating", "OverlaysClanRegions", "OverlaysPolitical", "OverlaysRoads"));
    private static final lbb arqd = new lbb(nkh.btxu, SFColorRGBA.COLORSHIFT_NEUTRAL);
    private final Map arqe = new HashMap();
    private final SFVector2 arqf;
    private final SFVector2 arqg;
    protected final SFVector2 arqh;
    private final SFDocumentOptionsMap arqi;
    private final Map arqj = new HashMap();
    private final ndk arqk = new irn(this);
    private final ndk arql = new irr(this);
    private final float arqm = 10.0f;
    SFVector3 arqn = new SFVector3();
    private final ndq arqo = new irs(this);
    private final IObserverForMarkers arqp = new irt(this);
    private final ndk arqq = new iru(this);
    private final ndk arqr = new irv(this);
    boolean Initialized;
    private float ctts = -1.0f;
    private boolean arqs = true;
    private ndc arqt;
    private boolean arqu = true;
    private boolean arqv;
    private float Scale;
    private List arqw = ner.rzj();
    private List arqx = ner.rzj();
    private List arqy = ner.rzj();
    private List arqz = ner.rzj();
    private igy arra;
    private SFVector3 arrb;
    private SFPoint arrc;
    private final SFComponentText arrd;
    private boolean arre = false;
    private static final SFSize arrf = new SFSize(32, 32);
    private kvo[][] arrg;
    private kvo[][] arrh;
    private kvo[][] arri;
    private static final SFColorRGBA arrj = new SFColorRGBA(0.25f, 0.95f, 0.4f, 0.48f);
    private static final SFColorRGBA arrk = new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.0f);
    private static final SFColorRGBA cttt = new SFColorRGBA(0.02f, 0.02f, 0.02f, 0.94f);
    private final boolean[][] cttu;
    private int cttv;
    private int cttw;
    private int cttx;
    private int ctty;
    private static final SFColorRGBA arrl = new SFColorRGBA(0.92f, 0.94f, 0.95f, 0.55f);
    private static final SFColorRGBA arrm = new SFColorRGBA(0.25f, 0.6f, 0.25f, 0.55f);
    private static final SFColorRGBA arrn = new SFColorRGBA(0.95f, 0.82f, 0.45f, 0.55f);
    private static final SFColorRGBA arro = new SFColorRGBA(0.7f, 0.38f, 0.22f, 0.55f);
    private static final SFColorRGBA arrp = new SFColorRGBA(0.55f, 0.25f, 0.7f, 0.6f);
    private static final SFColorRGBA arrq = new SFColorRGBA(0.25f, 0.5f, 0.85f, 0.55f);
    private static final SFColorRGBA arrr = new SFColorRGBA(0.85f, 0.55f, 0.55f, 0.5f);
    private static final SFColorRGBA arrs = new SFColorRGBA(0.72f, 0.5f, 0.72f, 0.5f);
    private static final SFColorRGBA arrt = new SFColorRGBA(0.6f, 0.55f, 0.75f, 0.5f);
    private static final SFColorRGBA arru = new SFColorRGBA(0.78f, 0.42f, 0.5f, 0.5f);
    private static final SFColorRGBA arrv = new SFColorRGBA(0.65f, 0.5f, 0.48f, 0.5f);
    private static final SFColorRGBA arrw = new SFColorRGBA(0.88f, 0.45f, 0.4f, 0.5f);
    private boolean arrx;
    private kvo[][] cdrj;
    private final List cdrk;
    private boolean cdrl;
    private kvo[][] cttz;
    private boolean ctua;
    private boolean ctub;
    private static final String ctuc = "texture/dds/gui/map/roads/roads_tiles.xml";
    private static final String ctud = "gui/map/roads/";
    private static Set ctue;
    private static final float cdrm = 0.7f;
    private static final SFColorRGBA[] cdrn;
    private static final SFColorRGBA cdro;
    private static final SFColorRGBA cdrp;
    private static final SFColorRGBA cdrq;
    private static final float cdrr = 0.65f;
    private static final SFSize cdrs;
    private static final SFColorRGBA cdrt;
    private static final SFColorRGBA cdru;
    private static final SFColorRGBA clvk;
    private static final long clvl = 700L;
    private static final SFColorRGBA clvm;
    private static final SFColorRGBA clvn;
    private static final float ctuf = 0.55f;
    private static final SFColorRGBA cdrv;
    private static final SFColorRGBA cdrw;
    private static final SFColorRGBA cdrx;
    private static final SFColorRGBA cdry;
    private static final SFColorRGBA cdrz;
    private static final int cdsa = 0;
    private static final float[] cdsb;
    private static final int[] cdsc;
    private static final int[] cdsd;
    private final nkh cdse;
    private static final SFColorRGBA cdsf;
    private static final SFColorRGBA cdsg;
    private static final float cdsh = 2.5f;
    private static final float cdsi = 1.67f;
    private static final int cdsj = 24;
    private static final float cdsk = 0.3f;
    private huc cefw;
    private SFPoint ctug;
    private static final int ctuh = 4;
    private final List cdsl;
    private qct[] cdsm;
    private boolean cdsn;
    private int cdso;
    private List cdsp;
    private List cdsq;
    private int cdsr;
    private final List cdss;
    private final Map ctui;
    private final List ctuj;
    private boolean ctuk;
    private static final SFColorRGBA ctul;
    private static final SFColorRGBA ctum;
    private int[] cdst;
    private int[] cdsu;
    private final List cdsv;
    private final List ciay;
    private final List ciaz;
    private final List cdsw;
    private int cdsx;
    private boolean cdsy;
    private final List ctun;
    private final List ctuo;
    private final ndk cdsz;
    private final ndk cdta;
    private SFSize ctup;
    private kvo[][] ctuq;
    private final nkh arry;
    private final nkh arrz;
    private final nkh arsa;
    private final nkh ctur;
    private Map ctus;
    private static final float ctut = 2.0f;
    private boolean ctuu;
    private static final float ctuv = 2.5f;
    private boolean ctuw;
    private final Map ctux;
    private static Object ctuy;
    private static final String[] ctuz;
    private static Object ctva;
    private static boolean ctvb;
    private static final List ctvc;
    private static List ctvd;
    private static final String ctve = "r_Marker ";
    private static final String ctvf = "r_Marker Wilderness Bank";
    private static final int ctvg = 330000;
    private static final String ctvh = "gui//mapindicator//mm_marker_village_platform.dds";
    private static Object ctvi;
    private static final Map arsb;
    private SFPoint ctvj;
    private String ctvk;
    private int ctvl;
    private SFVector3 ctvm;
    private List arsc;
    private boolean arsd;
    private static final int ctvn = 50;
    private String ctvo;
    private String arse;
    private double arsf;
    private Map arsg;
    private static final int cjjt = 6;
    private static final int cjju = 64;
    private static final SFColorRGBA cjjv;
    private final nkh cjjw;
    private final List cjjx;
    private final ndk cjjy;

    static nkh aaa(kbr kbr2, ndc ndc2, SFPoint sFPoint) {
        nkh nkh2 = (nkh)ndc2.ajm(sFPoint.Y, sFPoint.X);
        if (kbr2 instanceof SFGuiDarkfall) {
            return rvp.aaa(((SFGuiDarkfall)kbr2).annr).aaq(nkh2);
        }
        return nkh2;
    }

    private static SFColorRGBA[] bgy(float f) {
        float[][] fArray = rpk.cpkx;
        SFColorRGBA[] sFColorRGBAArray = new SFColorRGBA[fArray.length];
        for (int i = 0; i < fArray.length; ++i) {
            sFColorRGBAArray[i] = new SFColorRGBA(fArray[i][0], fArray[i][1], fArray[i][2], f);
        }
        return sFColorRGBAArray;
    }

    private static int[] usg() {
        return new int[]{SFResourceConstants.uoj, SFResourceConstants.uok, SFResourceConstants.uom, SFResourceConstants.uon};
    }

    private static int[] wgc() {
        return new int[]{SFResourceConstants.uom, SFResourceConstants.uon};
    }

    private static boolean aaa(huc huc2, int[] nArray) {
        if (huc2 == null || huc2.aonn == null) {
            return false;
        }
        for (int i = 0; i < nArray.length; ++i) {
            if (!SFGamelogicInfo.sby().adz(huc2.aonn.Type, nArray[i])) continue;
            return true;
        }
        return false;
    }

    private huc act(SFPoint sFPoint) {
        if (sFPoint == null) {
            return null;
        }
        int[] nArray = irm.wgc();
        for (Map.Entry entry : this.arqe.entrySet()) {
            isg isg2;
            huc huc2 = (huc)entry.getKey();
            if (huc2 == null || huc2.aonm == null || !irm.aaa(huc2, nArray) || (isg2 = (isg)entry.getValue()) == null || !isg2.abl(isg2.aaa((SFComponent)this, sFPoint))) continue;
            return huc2;
        }
        return null;
    }

    @Override
    public void lyq() {
        super.lyq();
        this.cefw = this.act(this.ovk());
        this.ctug = this.abj(this.ovk());
    }

    @Override
    public void lxz() {
        super.lxz();
        huc huc2 = this.cefw;
        this.cefw = null;
        if (huc2 == null) {
            return;
        }
        SFPoint sFPoint = this.abj(this.ovk());
        if (this.ctug == null || Math.abs(sFPoint.X - this.ctug.X) > 4 || Math.abs(sFPoint.Y - this.ctug.Y) > 4) {
            return;
        }
        huc huc3 = this.act(this.ovk());
        if (huc3 != huc2) {
            return;
        }
        qsp qsp2 = this.njp().chmt;
        if (qsp2 != null) {
            qsp2.btg(huc3.aonm);
        }
    }

    void wih() {
        qcv qcv2;
        boolean bl;
        boolean bl2 = bl = !this.ciay.isEmpty();
        if (!bl && (qcv2 = this.njp().cdri) != null && qcv2.usx()) {
            for (int i = 0; i < 1024; ++i) {
                if (qcv2.ehb(i) != 1) continue;
                bl = true;
                break;
            }
        }
        if (!bl && !this.ctui.isEmpty()) {
            bl = true;
        }
        if (!bl && this.cdsy && (qcv2 = this.njp().cdri) != null) {
            this.aac(qcv2);
        }
        this.bte(bl);
    }

    public irm(SFGuiDarkfall sFGuiDarkfall, String string, SFVector2 sFVector2, SFVector2 sFVector22, float f, ndc ndc2, boolean bl, SFDocumentOptionsMap sFDocumentOptionsMap, boolean bl2) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, SFSize.btwg, arqd);
        this.arrg = new kvo[irm.arrf.W][irm.arrf.H];
        this.arrh = new kvo[irm.arrf.W][irm.arrf.H];
        this.arri = new kvo[irm.arrf.W][irm.arrf.H];
        this.cdrj = new kvo[irm.arrf.W][irm.arrf.H];
        this.cdrk = new ArrayList();
        this.cttz = new kvo[irm.arrf.W][irm.arrf.H];
        this.cdse = new nkh(0, 0, 48, 48, "gui/border/hotbar/hotbar_tile_glow.dds", true, true);
        this.cefw = null;
        this.ctug = null;
        this.cdsl = new ArrayList();
        this.cdsm = null;
        this.cdsn = true;
        this.cdso = -1;
        this.cdsp = Collections.emptyList();
        this.cdsq = Collections.emptyList();
        this.cdsr = -1;
        this.cdss = new ArrayList();
        this.ctui = new HashMap();
        this.ctuj = new ArrayList();
        this.ctuk = false;
        this.cdst = null;
        this.cdsu = null;
        this.cdsv = new ArrayList();
        this.ciay = new ArrayList();
        this.ciaz = new ArrayList();
        this.cdsw = new ArrayList();
        this.cdsx = -1;
        this.cdsy = false;
        this.ctun = new ArrayList();
        this.ctuo = new ArrayList();
        this.cdsz = new irw(this);
        this.cdta = new irx(this);
        this.ctup = null;
        this.ctuq = new kvo[irm.arrf.W][irm.arrf.H];
        this.arry = new nkh(256, 256, "gui/map/tile_overlay_lawless.dds", true, true);
        this.arrz = new nkh(256, 256, "gui/map/tile_overlay_newbie.dds", true, true);
        this.arsa = new nkh(256, 256, "gui/map/tile_overlay_lawful.dds", true, true);
        this.ctur = new nkh(256, 256, "gui/map/tile_overlay_political.dds", true, true);
        this.ctus = null;
        this.ctuu = false;
        this.ctuw = false;
        this.ctux = new HashMap();
        this.ctvk = "";
        this.ctvl = -1;
        this.arsc = ner.rzj();
        this.arsd = false;
        this.ctvo = "";
        this.arse = "";
        this.arsf = this.njo().ante.nih();
        this.arsg = new HashMap();
        this.cjjw = new nkh(SFPoint.ZERO, new SFSize(36, 36), "gui/village/circle_center.dds", true, true);
        this.cjjx = ner.rzj();
        this.cjjy = new say(this);
        this.arqf = new SFVector2(sFVector2);
        this.arqg = new SFVector2(sFVector22);
        this.arqh = new SFVector2(sFVector22.x - sFVector2.x, sFVector22.y - sFVector2.y);
        this.arqs = bl;
        this.arqi = sFDocumentOptionsMap;
        this.arqt = ndc2;
        this.arqv = bl2;
        this.arrd = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, this.njo().awzf, "");
        this.aal(this.arrd);
        this.Scale = f;
        this.cttu = this.yfb();
        this.nka();
        this.aak(this.nkc());
        this.yfj();
    }

    private boolean[][] yfb() {
        SFClientStateInfo sFClientStateInfo = SFClientStateInfo.kaj();
        if (sFClientStateInfo == null || !sFClientStateInfo.xqy()) {
            return null;
        }
        boolean[][] blArray = null;
        for (String string : sFClientStateInfo.xqx().split(",")) {
            ngk ngk2 = SFDarkfallConfig.cry(string.trim());
            if (ngk2 == null || ngk2.qdc() < 0 || ngk2.qdc() >= irm.arrf.W || ngk2.qdd() < 0 || ngk2.qdd() >= irm.arrf.H) continue;
            if (blArray == null) {
                blArray = new boolean[irm.arrf.W][irm.arrf.H];
                this.cttv = this.cttw = ngk2.qdc();
                this.cttx = this.ctty = ngk2.qdd();
            }
            blArray[ngk2.qdc()][ngk2.qdd()] = true;
            this.cttv = Math.min(this.cttv, ngk2.qdc());
            this.cttw = Math.max(this.cttw, ngk2.qdc());
            this.cttx = Math.min(this.cttx, ngk2.qdd());
            this.ctty = Math.max(this.ctty, ngk2.qdd());
        }
        return blArray;
    }

    private boolean yfc() {
        return this.cttu != null;
    }

    private boolean anp(SFVector3 sFVector3) {
        if (!this.yfc() || sFVector3 == null) {
            return true;
        }
        ngk ngk2 = SFDarkfallConfig.ajg(sFVector3);
        return ngk2 != null && ngk2.qdc() >= 0 && ngk2.qdc() < irm.arrf.W && ngk2.qdd() >= 0 && ngk2.qdd() < irm.arrf.H && this.cttu[ngk2.qdc()][ngk2.qdd()];
    }

    public final void abk(SFSize sFSize) {
        this.ctup = sFSize;
    }

    @Override
    protected int aaa(SFDimension sFDimension, SFDirection1D sFDirection1D, int n) {
        int n2 = super.aaa(sFDimension, sFDirection1D, n);
        if (!this.yfc() || this.ctup == null) {
            return n2;
        }
        SFSize sFSize = this.nkc();
        boolean bl = sFDimension == SFDimension.HORIZONTAL;
        int n3 = (bl ? sFSize.W : sFSize.H) / 32;
        int n4 = (bl ? this.cttv : this.cttx) * n3;
        int n5 = ((bl ? this.cttw : this.ctty) + 1) * n3;
        int n6 = bl ? this.ctup.W : this.ctup.H;
        int n7 = Math.max(0, (bl ? sFSize.W : sFSize.H) - n6 / 2);
        int n8 = Math.min(n7, Math.max(0, n4 - n6 / 2));
        int n9 = Math.max(n8, Math.min(n7, n5 - n6 / 2));
        return Math.max(n8, Math.min(n9, n2));
    }

    private void bco(boolean bl) {
        SFColorRGBA sFColorRGBA = new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.5f);
        SFSize sFSize = this.nkc();
        SFSize sFSize2 = new SFSize(sFSize.W / 32, sFSize.H / 32);
        int n = Math.round(this.arqh.x / (float)irm.arrf.W);
        int n2 = Math.round(this.arqh.y / (float)irm.arrf.H);
        for (int i = 0; i < irm.arrf.W; ++i) {
            for (int j = 0; j < irm.arrf.H; ++j) {
                float f = (float)(i * n) + this.arqf.x;
                float f2 = -((float)(j * n2) + this.arqf.y);
                SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = SFGamelogicInfo.ajq(new SFVector3(f, 0.0f, f2));
                kvo kvo2 = new kvo(this.axfv, null, new SFPoint(-500, -500), sFSize2, this.aag(sFGamelogicInfo$TileRating));
                kvo2.abw(sFColorRGBA);
                this.arrg[i][j] = kvo2;
                this.aal(kvo2);
                kvo2.ovy();
                if (!bl) continue;
                this.njr();
            }
        }
        this.nix();
    }

    private void nis() {
        for (int i = 0; i < irm.arrf.W; ++i) {
            for (int j = 0; j < irm.arrf.H; ++j) {
                if (this.arrg[i][j] != null) {
                    this.arrg[i][j].ous();
                }
                this.arrg[i][j] = null;
            }
        }
    }

    private static Set yfd() {
        if (ctue != null) {
            return ctue;
        }
        HashSet<String> hashSet = new HashSet<String>();
        Document document = lrq.bfx(ctuc);
        if (document == null) {
            nhv.aav(4, "SFComponentMapWorkspace", "no road map manifest texture/dds/gui/map/roads/roads_tiles.xml - roads overlay empty");
        } else {
            NodeList nodeList = document.getElementsByTagName("Tile");
            for (int i = 0; i < nodeList.getLength(); ++i) {
                String string = ((Element)nodeList.item(i)).getAttribute("Name");
                if (string == null || string.length() <= 0) continue;
                hashSet.add(string.toLowerCase());
            }
        }
        ctue = hashSet;
        return hashSet;
    }

    private static String ara(int n, int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        char c = (char)(97 + n % 26);
        for (int i = 0; i <= n / 26; ++i) {
            stringBuilder.append(c);
        }
        stringBuilder.append((char)(48 + (n2 + 1) / 10));
        stringBuilder.append((char)(48 + (n2 + 1) % 10));
        return stringBuilder.toString();
    }

    private void yfe() {
        if (this.ctub) {
            return;
        }
        this.ctub = true;
        Set set2 = irm.yfd();
        SFSize sFSize = this.nkc();
        SFSize sFSize2 = new SFSize(sFSize.W / 32, sFSize.H / 32);
        for (int i = 0; i < irm.arrf.W; ++i) {
            for (int j = 0; j < irm.arrf.H; ++j) {
                kvo kvo2;
                String string = irm.ara(i, j);
                if (!set2.contains(string)) continue;
                this.cttz[i][j] = kvo2 = new kvo(this.axfv, null, new SFPoint(-500, -500), sFSize2, this.cpw(string));
                this.aal(kvo2);
                kvo2.ovy();
            }
        }
        this.aaa(this.arrg);
        this.aaa(this.arri);
        this.aaa(this.cdrj);
        this.njr();
        this.yfi();
    }

    private void aaa(kvo[][] kvoArray) {
        for (int i = 0; i < irm.arrf.W; ++i) {
            for (int j = 0; j < irm.arrf.H; ++j) {
                if (kvoArray[i][j] == null) continue;
                kvoArray[i][j].ovy();
            }
        }
    }

    private void yff() {
        for (int i = 0; i < irm.arrf.W; ++i) {
            for (int j = 0; j < irm.arrf.H; ++j) {
                if (this.cttz[i][j] != null) {
                    this.cttz[i][j].ous();
                }
                this.cttz[i][j] = null;
            }
        }
        this.ctub = false;
    }

    private int yfg() {
        return this.arqt.pbg() * 512;
    }

    private nkh cpw(String string) {
        int n = this.yfg();
        int n2 = n / irm.arrf.W;
        return new nkh(n2, n2, ctud + n + "/" + string + ".dds", true, true);
    }

    private void yfh() {
        if (!this.ctub) {
            return;
        }
        for (int i = 0; i < irm.arrf.W; ++i) {
            for (int j = 0; j < irm.arrf.H; ++j) {
                if (this.cttz[i][j] == null) continue;
                this.cttz[i][j].aag(this.cpw(irm.ara(i, j)));
            }
        }
    }

    private void yfi() {
        this.aab(this.cttz);
    }

    private void nit() {
        if (this.arrh[0][0] != null) {
            return;
        }
        SFSize sFSize = this.nkc();
        SFSize sFSize2 = new SFSize(sFSize.W / 32, sFSize.H / 32);
        for (int i = 0; i < irm.arrf.W; ++i) {
            for (int j = 0; j < irm.arrf.H; ++j) {
                kvo kvo2 = new kvo(this.axfv, null, new SFPoint(-500, -500), sFSize2, this.arsa);
                kvo2.abw(arrk);
                this.arrh[i][j] = kvo2;
                this.aal(kvo2);
            }
        }
        this.niw();
    }

    private void niu() {
        for (int i = 0; i < irm.arrf.W; ++i) {
            for (int j = 0; j < irm.arrf.H; ++j) {
                if (this.arrh[i][j] != null) {
                    this.arrh[i][j].ous();
                }
                this.arrh[i][j] = null;
            }
        }
    }

    private boolean niv() {
        return this instanceof ise;
    }

    private void niw() {
        if (!this.niv()) {
            return;
        }
        this.aab(this.arrh);
    }

    private void yfj() {
        if (!this.yfc() || !this.niv() || this.ctuq[0][0] != null) {
            return;
        }
        SFSize sFSize = this.nkc();
        SFSize sFSize2 = new SFSize(sFSize.W / 32, sFSize.H / 32);
        for (int i = 0; i < irm.arrf.W; ++i) {
            for (int j = 0; j < irm.arrf.H; ++j) {
                boolean bl = this.cttu[i][j];
                kvo kvo2 = new kvo(this.axfv, null, new SFPoint(-500, -500), sFSize2, this.arsa);
                kvo2.abw(bl ? arrk : cttt);
                this.ctuq[i][j] = kvo2;
                this.aal(kvo2);
            }
        }
        this.aab(this.ctuq);
    }

    private void yfk() {
        if (this.ctuq[0][0] == null) {
            return;
        }
        this.aab(this.ctuq);
    }

    private void aab(kvo[][] kvoArray) {
        float f;
        SFSize sFSize = this.nkc();
        float f2 = (float)sFSize.W / 32.0f;
        int n = sFSize.W / 32;
        float f3 = f = f2 - (float)n;
        int n2 = 0;
        for (int i = 0; i < irm.arrf.W; ++i) {
            int n3 = n;
            if (f3 >= 1.0f) {
                f3 -= 1.0f;
                ++n3;
            }
            if (i == irm.arrf.W - 1) {
                ++n3;
            }
            int n4 = 0;
            float f4 = f;
            for (int j = 0; j < irm.arrf.H; ++j) {
                int n5 = n;
                if (f4 >= 1.0f) {
                    f4 -= 1.0f;
                    ++n5;
                }
                if (j == irm.arrf.H - 1) {
                    ++n5;
                }
                if (kvoArray[j][i] != null) {
                    kvoArray[j][i].ahm(n5, n3);
                    kvoArray[j][i].ahl(n4, n2);
                }
                f4 += f;
                n4 += n5;
            }
            f3 += f;
            n2 += n3;
        }
    }

    private void nix() {
        float f;
        SFSize sFSize = this.nkc();
        float f2 = (float)sFSize.W / 32.0f;
        int n = sFSize.W / 32;
        float f3 = f = f2 - (float)n;
        int n2 = 0;
        for (int i = 0; i < irm.arrf.W; ++i) {
            int n3 = n;
            if (f3 >= 1.0f) {
                f3 -= 1.0f;
                ++n3;
            }
            if (i == irm.arrf.W - 1) {
                ++n3;
            }
            int n4 = 0;
            float f4 = f;
            for (int j = 0; j < irm.arrf.H; ++j) {
                int n5 = n;
                if (f4 >= 1.0f) {
                    f4 -= 1.0f;
                    ++n5;
                }
                if (j == irm.arrf.H - 1) {
                    ++n5;
                }
                if (this.arrg[j][i] != null) {
                    this.arrg[j][i].ahm(n5, n3);
                    this.arrg[j][i].ahl(n4, n2);
                }
                f4 += f;
                n4 += n5;
            }
            f3 += f;
            n2 += n3;
        }
    }

    private nkh aag(SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating) {
        if (sFGamelogicInfo$TileRating.isLawless()) {
            return this.arry;
        }
        if (sFGamelogicInfo$TileRating.isBlueZone()) {
            return this.arrz;
        }
        return this.arsa;
    }

    private void niy() {
        if (this.arri[0][0] != null) {
            return;
        }
        SFColorRGBA sFColorRGBA = new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.0f);
        SFSize sFSize = this.nkc();
        SFSize sFSize2 = new SFSize(sFSize.W / 32, sFSize.H / 32);
        int n = Math.round(this.arqh.x / (float)irm.arrf.W);
        int n2 = Math.round(this.arqh.y / (float)irm.arrf.H);
        SFRegionTilesConfig sFRegionTilesConfig = SFGamelogicInfo.sew();
        for (int i = 0; i < irm.arrf.W; ++i) {
            for (int j = 0; j < irm.arrf.H; ++j) {
                Object object;
                float f = (float)(i * n) + this.arqf.x;
                float f2 = -((float)(j * n2) + this.arqf.y);
                ngk ngk2 = SFDarkfallConfig.ajg(new SFVector3(f, 0.0f, f2));
                String string = null;
                SFRegion sFRegion = null;
                SFFactionRegion sFFactionRegion = null;
                if (ngk2 != null && (string = SFDarkfallConfig.aag(ngk2)) != null && (sFRegion = sFRegionTilesConfig.getClanRegionForTile((String)(object = string.toLowerCase()))) == null) {
                    sFFactionRegion = sFRegionTilesConfig.getFactionRegionForTile((String)object);
                }
                object = sFColorRGBA;
                if (sFRegion != null) {
                    object = this.aaa(sFRegion);
                } else if (sFFactionRegion != null) {
                    object = this.aaa(sFFactionRegion);
                }
                kvo kvo2 = new kvo(this.axfv, null, new SFPoint(-500, -500), sFSize2, this.ctur);
                kvo2.abw((SFColorRGBA)object);
                this.arri[i][j] = kvo2;
                this.aal(kvo2);
                kvo2.ovy();
                this.njr();
            }
        }
        this.nja();
    }

    private void niz() {
        for (int i = 0; i < irm.arrf.W; ++i) {
            for (int j = 0; j < irm.arrf.H; ++j) {
                if (this.arri[i][j] != null) {
                    this.arri[i][j].ous();
                }
                this.arri[i][j] = null;
            }
        }
    }

    private void nja() {
        float f;
        SFSize sFSize = this.nkc();
        float f2 = (float)sFSize.W / 32.0f;
        int n = sFSize.W / 32;
        float f3 = f = f2 - (float)n;
        int n2 = 0;
        for (int i = 0; i < irm.arrf.W; ++i) {
            int n3 = n;
            if (f3 >= 1.0f) {
                f3 -= 1.0f;
                ++n3;
            }
            if (i == irm.arrf.W - 1) {
                ++n3;
            }
            int n4 = 0;
            float f4 = f;
            for (int j = 0; j < irm.arrf.H; ++j) {
                int n5 = n;
                if (f4 >= 1.0f) {
                    f4 -= 1.0f;
                    ++n5;
                }
                if (j == irm.arrf.H - 1) {
                    ++n5;
                }
                if (this.arri[j][i] != null) {
                    this.arri[j][i].ahm(n5, n3);
                    this.arri[j][i].ahl(n4, n2);
                }
                f4 += f;
                n4 += n5;
            }
            f3 += f;
            n2 += n3;
        }
    }

    private boolean ush() {
        return this instanceof ise;
    }

    private void usi() {
        if (!this.ush()) {
            return;
        }
        if (this.cdrj[0][0] != null) {
            return;
        }
        SFSize sFSize = this.nkc();
        SFSize sFSize2 = new SFSize(sFSize.W / 32, sFSize.H / 32);
        this.usk();
        for (int i = 0; i < irm.arrf.W; ++i) {
            for (int j = 0; j < irm.arrf.H; ++j) {
                kvo kvo2 = new kvo(this.axfv, null, new SFPoint(-500, -500), sFSize2, this.ctur);
                kvo2.abw(cdrp);
                this.cdrj[i][j] = kvo2;
                this.aal(kvo2);
                kvo2.ovy();
                this.njr();
            }
        }
        this.uss();
        this.usu();
    }

    private void usj() {
        this.ctun.clear();
        this.ctuo.clear();
        for (int i = 0; i < irm.arrf.W; ++i) {
            for (int j = 0; j < irm.arrf.H; ++j) {
                if (this.cdrj[i][j] != null) {
                    this.cdrj[i][j].ous();
                }
                this.cdrj[i][j] = null;
            }
        }
        this.usp();
        this.usq();
    }

    private void usk() {
        SFTerritoryMapConfig sFTerritoryMapConfig = SFGamelogicInfo.utf();
        if (sFTerritoryMapConfig == null) {
            return;
        }
        this.cdsq = qda.aae(sFTerritoryMapConfig);
        this.cdsp = qda.ahj(this.cdsq);
        for (qdd qdd2 : qda.aad(sFTerritoryMapConfig)) {
            if (qdd2.cduu) {
                this.aaa(qdd2.cduv, (float)qdd2.cduw + 1.0f, qdd2.cdux, 0.0f, 0, cdrx);
                continue;
            }
            this.aaa((float)qdd2.cduv + 1.0f, qdd2.cduw, 0.0f, qdd2.cdux, 0, cdrx);
        }
    }

    @Override
    public void lxy() {
        super.lxy();
        this.usl();
    }

    private void usl() {
        float f;
        if (!this.cdrl || !this.ush() || this.cdsp.isEmpty() || this.cdst == null || this.cdsu == null) {
            this.egx(-1);
            return;
        }
        SFPoint sFPoint = this.ovk();
        float f2 = irm.aah(sFPoint.X, this.cdst);
        int n = qda.aaa(this.cdsp, f2, f = irm.aah(sFPoint.Y, this.cdsu), 0.3f);
        this.egx(n < 0 ? -1 : ((qde)this.cdsp.get((int)n)).cdva);
    }

    private void egx(int n) {
        if (n == this.cdsr) {
            return;
        }
        this.usn();
        this.cdsr = n;
        if (n < 0) {
            return;
        }
        this.usm();
        for (int i = 0; i < this.cdsq.size(); ++i) {
            qct qct2;
            if (((qde)this.cdsq.get((int)i)).cdva != n) continue;
            qct qct3 = qct2 = this.cdsm != null && i < this.cdsm.length ? this.cdsm[i] : null;
            if (qct2 == null) continue;
            this.aaa(qct2, 2.5f, cdsf);
            this.aaa(qct2, 1.67f, cdsg);
        }
        this.uso();
    }

    private void usm() {
        Object object;
        int[] nArray;
        if (!this.cdsn && this.cdsm != null && this.cdsm.length == this.cdsq.size()) {
            return;
        }
        this.cdsn = false;
        int n = this.cdsq.size();
        this.cdsm = new qct[n];
        if (n == 0) {
            return;
        }
        ArrayList<huc> arrayList = new ArrayList<huc>();
        jpb jpb2 = this.njp().aogj;
        if (jpb2 != null) {
            nArray = irm.usg();
            block0: for (huc huc2 : jpb2.olo()) {
                if (huc2 == null || huc2.aonn == null) continue;
                for (int i = 0; i < nArray.length; ++i) {
                    if (!SFGamelogicInfo.sby().adz(huc2.aonn.Type, nArray[i])) continue;
                    arrayList.add(huc2);
                    continue block0;
                }
            }
        }
        nArray = new int[arrayList.size()];
        Object object2 = new float[arrayList.size()];
        for (int i = 0; i < arrayList.size(); ++i) {
            SFVector2 sFVector2 = ((huc)arrayList.get(i)).mnr();
            object = SFDarkfallConfig.ajg(new SFVector3(sFVector2.x, 0.0f, sFVector2.y));
            if (object == null) {
                nArray[i] = -1;
                continue;
            }
            nArray[i] = qci.akr(((ngk)object).qdc(), ((ngk)object).qdd());
            SFVector2 sFVector22 = this.aks(((ngk)object).qdc(), ((ngk)object).qdd());
            float f = sFVector2.x - sFVector22.x;
            float f2 = sFVector2.y - sFVector22.y;
            object2[i] = f * f + f2 * f2;
        }
        int[] nArray2 = new int[n];
        for (int i = 0; i < n; ++i) {
            object = (qde)this.cdsq.get(i);
            nArray2[i] = qci.akr(((qde)object).cdvb, ((qde)object).cdvc);
        }
        int[] nArray3 = qda.aaa(nArray2, nArray, (float[])object2);
        int n2 = 0;
        for (int i = 0; i < n; ++i) {
            Object object3;
            if (nArray3[i] >= 0) {
                object3 = (huc)arrayList.get(nArray3[i]);
                this.cdsm[i] = new qct(new SFVector2(((huc)object3).mnr()), irm.aab((huc)object3), true);
                continue;
            }
            object3 = (qde)this.cdsq.get(i);
            this.cdsm[i] = new qct(this.aks(((qde)object3).cdvb, ((qde)object3).cdvc), 24, false);
            ++n2;
        }
    }

    private static int aab(huc huc2) {
        SFSize sFSize;
        SFSize sFSize2 = sFSize = huc2.aonn == null || huc2.aonn.fja() == null ? null : huc2.aonn.fja().btxx;
        if (sFSize == null) {
            return 24;
        }
        SFVector2 sFVector2 = huc2.mnt();
        float f = sFVector2 == null || sFVector2.x <= 0.0f ? 1.0f : sFVector2.x;
        float f2 = sFVector2 == null || sFVector2.y <= 0.0f ? 1.0f : sFVector2.y;
        int n = Math.round(Math.max((float)sFSize.W * f, (float)sFSize.H * f2));
        return n > 0 ? n : 24;
    }

    private SFVector2 aks(int n, int n2) {
        int n3 = Math.round(this.arqh.x / (float)irm.arrf.W);
        int n4 = Math.round(this.arqh.y / (float)irm.arrf.H);
        float f = ((float)n + 0.5f) * (float)n3 + this.arqf.x;
        float f2 = -(((float)n2 + 0.5f) * (float)n4 + this.arqf.y);
        return new SFVector2(f, f2);
    }

    private void aaa(qct qct2, float f, SFColorRGBA sFColorRGBA) {
        this.cdss.add(this.aab(qct2, f, sFColorRGBA));
    }

    private qcs aab(qct qct2, float f, SFColorRGBA sFColorRGBA) {
        kvo kvo2 = new kvo(this.axfv, null, new SFPoint(-500, -500), new SFSize(1, 1), this.cdse);
        kvo2.abw(sFColorRGBA);
        this.aal(kvo2);
        int n = Math.max(1, Math.round((float)qct2.cdtt * f));
        return new qcs(kvo2, qct2.cdts, n);
    }

    private void usn() {
        for (qcs qcs2 : this.cdss) {
            qcs2.cdtp.ous();
        }
        this.cdss.clear();
    }

    private void uso() {
        this.aja(this.cdss);
    }

    private void aja(List list) {
        for (qcs qcs2 : list) {
            SFPoint sFPoint = this.aak(qcs2.cdtq);
            int n = qcs2.cdtr / 2;
            qcs2.cdtp.ahm(qcs2.cdtr, qcs2.cdtr);
            qcs2.cdtp.ahl(sFPoint.X - n, sFPoint.Y - n);
        }
    }

    void yfl() {
        HashMap<Integer, SFStructureStatus> hashMap = new HashMap<Integer, SFStructureStatus>();
        qcv qcv2 = this.njp().cdri;
        if (qcv2 != null && qcv2.ymv()) {
            for (int i = 0; i < 1024; ++i) {
                SFStructureStatus sFStructureStatus;
                sgs sgs2 = qcv2.fqi(i);
                if (sgs2 == null || !rhd.aac(sFStructureStatus = rhd.ewn(sgs2.cvme)) && !rhd.aad(sFStructureStatus)) continue;
                hashMap.put(i, sFStructureStatus);
            }
        }
        if (!hashMap.equals(this.ctui)) {
            this.ctui.clear();
            this.ctui.putAll(hashMap);
            this.ctuk = true;
        }
        this.yfm();
    }

    private void yfm() {
        Object object;
        if (!this.ctuk) {
            return;
        }
        this.ctuk = false;
        this.yfn();
        if (!this.yfp() || this.ctui.isEmpty()) {
            return;
        }
        HashMap<Object, huc> hashMap = new HashMap<Object, huc>();
        jpb jpb2 = this.njp().aogj;
        if (jpb2 != null) {
            for (huc object2 : jpb2.olo()) {
                ngk ngk2;
                if (!this.aaf(object2) || object2.getWorldPosition() == null || (ngk2 = SFDarkfallConfig.ajg(object2.getWorldPosition())) == null || !this.ctui.containsKey(object = Integer.valueOf(qci.akr(ngk2.qdc(), ngk2.qdd()))) || hashMap.containsKey(object)) continue;
                hashMap.put(object, object2);
            }
        }
        for (Map.Entry entry : this.ctui.entrySet()) {
            if (!rhd.aad((SFStructureStatus)((Object)entry.getValue()))) continue;
            int n = (Integer)entry.getKey();
            object = (huc)hashMap.get(entry.getKey());
            qct qct2 = object != null ? new qct(new SFVector2(((huc)object).mnr()), irm.aab((huc)object), true) : new qct(this.aks(n % 32, n / 32), 24, false);
            this.ctuj.add(this.aab(qct2, 2.5f, ctul));
            this.ctuj.add(this.aab(qct2, 1.67f, ctum));
        }
        this.aja(this.ctuj);
    }

    private void yfn() {
        for (qcs qcs2 : this.ctuj) {
            qcs2.cdtp.ous();
        }
        this.ctuj.clear();
    }

    private void yfo() {
        this.aja(this.ctuj);
    }

    private boolean yfp() {
        return this instanceof ise;
    }

    private static float aah(int n, int[] nArray) {
        int n2 = nArray.length - 1;
        if (n <= nArray[0]) {
            return 0.0f;
        }
        if (n >= nArray[n2]) {
            return n2;
        }
        for (int i = 0; i < n2; ++i) {
            if (n >= nArray[i + 1]) continue;
            int n3 = nArray[i + 1] - nArray[i];
            if (n3 <= 0) {
                return i;
            }
            return (float)i + (float)(n - nArray[i]) / (float)n3;
        }
        return n2;
    }

    private void aaa(float f, float f2, float f3, float f4, int n, SFColorRGBA sFColorRGBA) {
        kvo kvo2 = new kvo(this.axfv, null, new SFPoint(-500, -500), new SFSize(1, 1), this.arsa);
        kvo2.abw(sFColorRGBA);
        this.aal(kvo2);
        kvo2.ovy();
        this.njr();
        this.cdsl.add(new qcr(kvo2, f, f2, f3, f4, n));
    }

    private void usp() {
        for (qcr qcr2 : this.cdsl) {
            qcr2.cdtj.ous();
        }
        this.cdsl.clear();
        this.egx(-1);
        this.cdsp = Collections.emptyList();
        this.cdsq = Collections.emptyList();
        this.cdst = null;
        this.cdsu = null;
        this.cdsm = null;
        this.cdsn = true;
    }

    private void usq() {
        for (Object object : this.cdrk) {
            ((qcu)object).cdtv.ous();
        }
        this.cdrk.clear();
        for (Object object : this.cdsv) {
            ((SFComponent)object).ous();
        }
        this.cdsv.clear();
        this.cdsw.clear();
        for (Object object : this.ciay) {
            ((SFComponent)object).ous();
        }
        this.ciay.clear();
        this.ciaz.clear();
        this.wih();
    }

    private void bte(boolean bl) {
        if (bl == this.cdsy) {
            return;
        }
        this.cdsy = bl;
        this.axfv.axkj.rym().aaa(bl, this.cdsz);
    }

    private void aac(qcv qcv2) {
        int n;
        if (!qcv2.usx()) {
            return;
        }
        if (this.arqe.isEmpty() && this.ciay.isEmpty()) {
            return;
        }
        long l = 700L;
        float f = (float)(System.currentTimeMillis() % 700L) / 700.0f;
        float f2 = 0.5f - 0.5f * (float)Math.cos((double)f * 2.0 * Math.PI);
        SFColorRGBA sFColorRGBA = irm.aab(clvm, clvn, f2);
        int n2 = Math.min(this.ctun.size(), this.ctuo.size());
        for (n = 0; n < n2; ++n) {
            SFColorRGBA sFColorRGBA2 = (SFColorRGBA)this.ctuo.get(n);
            SFColorRGBA object = irm.aab(sFColorRGBA2, cdrq, f2 * 0.55f);
            ((kvo)this.ctun.get(n)).abw(new SFColorRGBA(object.r, object.g, object.b, sFColorRGBA2.a));
        }
        n = Math.min(this.ciay.size(), this.ciaz.size());
        for (int i = 0; i < n; ++i) {
            if (((qxm)this.ciaz.get((int)i)).cict != 1) continue;
            ((kyo)this.ciay.get(i)).aaa(sFColorRGBA, cdrw);
        }
        for (Map.Entry entry : this.arqe.entrySet()) {
            huc huc2 = (huc)entry.getKey();
            isg isg2 = (isg)entry.getValue();
            if (huc2 == null || isg2 == null) continue;
            boolean bl = false;
            if (this.aag(huc2)) {
                var14_17 = SFDarkfallConfig.ajg(huc2.getWorldPosition());
                var15_18 = var14_17 == null ? -1 : qci.akr(var14_17.qdc(), var14_17.qdd());
                bl = var15_18 >= 0 && qcv2.ehb(var15_18) == 1;
            } else if (!this.ctui.isEmpty() && this.aaf(huc2) && huc2.getWorldPosition() != null) {
                var14_17 = SFDarkfallConfig.ajg(huc2.getWorldPosition());
                var15_18 = var14_17 == null ? -1 : qci.akr(var14_17.qdc(), var14_17.qdd());
                bl = var15_18 >= 0 && rhd.aac((SFStructureStatus)((Object)this.ctui.get(var15_18)));
            }
            isg2.aaa(bl, sFColorRGBA);
        }
    }

    private Map yfq() {
        if (this.ctus != null) {
            return this.ctus;
        }
        this.ctus = new HashMap();
        SFTerritoryMapConfig sFTerritoryMapConfig = SFGamelogicInfo.utf();
        if (sFTerritoryMapConfig == null) {
            return this.ctus;
        }
        for (SFTerritoryHoldingDef sFTerritoryHoldingDef : sFTerritoryMapConfig.getAllHoldings()) {
            int[] nArray;
            if (sFTerritoryHoldingDef == null || sFTerritoryHoldingDef.Tile == null || (nArray = SFTerritoryMapConfig.gridFromTileCode(sFTerritoryHoldingDef.Tile)) == null) continue;
            this.ctus.put(qci.akr(nArray[0], nArray[1]), sFTerritoryHoldingDef);
        }
        return this.ctus;
    }

    private SFTerritoryHoldingDef aae(huc huc2) {
        if (huc2 == null) {
            return null;
        }
        ngk ngk2 = SFDarkfallConfig.ajg(huc2.getWorldPosition());
        if (ngk2 == null) {
            return null;
        }
        return (SFTerritoryHoldingDef)this.yfq().get(qci.akr(ngk2.qdc(), ngk2.qdd()));
    }

    private boolean aaf(huc huc2) {
        if (huc2 == null || huc2.aonn == null) {
            return false;
        }
        if (SFGamelogicInfo.sby() == null) {
            return false;
        }
        return SFGamelogicInfo.sby().adz(huc2.aonn.Type, SFResourceConstants.uol);
    }

    private boolean aag(huc huc2) {
        if (huc2 == null || huc2.aonn == null) {
            return false;
        }
        if (SFGamelogicInfo.sby() == null) {
            return false;
        }
        return SFGamelogicInfo.sby().adz(huc2.aonn.Type, SFResourceConstants.upv);
    }

    private void aab(huc huc2, List list) {
        nhi nhi2;
        int n;
        if (!this.aaf(huc2)) {
            return;
        }
        qcv qcv2 = this.njp().cdri;
        if (qcv2 == null || !qcv2.ymv()) {
            return;
        }
        ngk ngk2 = SFDarkfallConfig.ajg(huc2.getWorldPosition());
        if (ngk2 == null) {
            return;
        }
        sgs sgs2 = qcv2.fqi(qci.akr(ngk2.qdc(), ngk2.qdd()));
        if (sgs2 == null) {
            return;
        }
        SFStructureStatus sFStructureStatus = SFStructureStatus.fromOrdinal(sgs2.cvme);
        nlg nlg2 = irm.aah(sFStructureStatus);
        if (nlg2 != null) {
            list.add(new kdu(this.njo().axba, nlg2.fjh()));
        }
        if (sgs2.utb() && (n = sgs2.cvmf - qcv2.usy()) > 0 && (nhi2 = irm.aai(sFStructureStatus)) != null) {
            list.add(new kdu(this.njo().axba, nhi2.aad(new nly(sFStructureStatus.isFactionSiege() ? rhc.emn(n) : SFGameTime.getFormattedTimeRemainingFromSeconds(n))).fjh()));
        }
        if (sgs2.cvmg > 0) {
            list.add(new kdu(this.njo().axba, nfb.cxtw.aad(new nly(Integer.toString(sgs2.cvmh)), new nly(Integer.toString(sgs2.cvmg))).fjh()));
        }
    }

    private static nlg aah(SFStructureStatus sFStructureStatus) {
        switch (sFStructureStatus) {
            case FACTION_BIND_STONE_INVULNERABLE: {
                return nfb.cxtp;
            }
            case FACTION_BIND_STONE_SHIELDED: {
                return nfb.cxtq;
            }
            case FACTION_BIND_STONE_COUNTING_DOWN: {
                return nfb.cxtr;
            }
            case FACTION_BIND_STONE_VULNERABLE: {
                return nfb.cxts;
            }
            case FACTION_SIEGE_DECLARED: 
            case FACTION_SIEGE_PREPARATION: 
            case FACTION_SIEGE_ACTIVE: {
                return new nmc(rhd.aae(sFStructureStatus));
            }
        }
        return null;
    }

    private static nhi aai(SFStructureStatus sFStructureStatus) {
        switch (sFStructureStatus) {
            case FACTION_BIND_STONE_INVULNERABLE: {
                return nfb.cxtt;
            }
            case FACTION_BIND_STONE_SHIELDED: {
                return nfb.cxtu;
            }
            case FACTION_BIND_STONE_VULNERABLE: {
                return nfb.cxtu;
            }
            case FACTION_BIND_STONE_COUNTING_DOWN: {
                return nfb.cxtv;
            }
            case FACTION_SIEGE_DECLARED: 
            case FACTION_SIEGE_PREPARATION: 
            case FACTION_SIEGE_ACTIVE: {
                return new nhl(rhd.aaf(sFStructureStatus), 1);
            }
        }
        return null;
    }

    private void aaa(SFTerritoryGlyphDef sFTerritoryGlyphDef, List list) {
        rbz rbz2 = this.njp().aogc.wep();
        if (rbz2 == null || rbz2.cpkh.isEmpty() || sFTerritoryGlyphDef.TileCode == null) {
            return;
        }
        int[] nArray = SFTerritoryMapConfig.gridFromTileCode(sFTerritoryGlyphDef.TileCode);
        if (nArray == null) {
            return;
        }
        Integer n = (Integer)rbz2.cpkh.get(qci.akr(nArray[0], nArray[1]));
        if (n == null) {
            return;
        }
        int n2 = n - this.njp().aogc.yll();
        list.add(n2 <= 0 ? new kdu(this.njo().axbd, nfb.cxxy.fjh()) : new kdu(this.njo().axba, nfb.cxxx.aad(new nly(qcx.ehd(n2))).fjh()));
    }

    private void aaa(huc huc2, List list) {
        if (!this.aag(huc2)) {
            return;
        }
        SFTerritoryMapConfig sFTerritoryMapConfig = SFGamelogicInfo.utf();
        qcv qcv2 = this.njp().cdri;
        if (sFTerritoryMapConfig == null || qcv2 == null) {
            return;
        }
        ngk ngk2 = SFDarkfallConfig.ajg(huc2.getWorldPosition());
        if (ngk2 == null) {
            return;
        }
        String string = SFDarkfallConfig.aag(ngk2);
        SFTerritoryGlyphDef sFTerritoryGlyphDef = sFTerritoryMapConfig.getGlyphByTileCode(sFTerritoryMapConfig.getOwningGlyphForTileID(string));
        if (sFTerritoryGlyphDef == null) {
            return;
        }
        list.add(new kdu(this.njo().axba, (sFTerritoryGlyphDef.isLawful() ? nfb.clwh : nfb.clwi).fjh()));
        this.aaa(sFTerritoryGlyphDef, list);
        if (!qcv2.usx()) {
            return;
        }
        int n = qci.akr(ngk2.qdc(), ngk2.qdd());
        if (n < 0) {
            return;
        }
        String string2 = qcx.aab(qcv2.ehb(n));
        if (string2 == null) {
            return;
        }
        int n2 = qcv2.ehc(n) - qcv2.usy();
        if (n2 < 0) {
            n2 = 0;
        }
        String string3 = qcv2.fqk(n);
        Object object = string2.toUpperCase() + " (" + qcx.ehd(n2) + ")";
        if (string3 != null && string3.length() > 0) {
            object = nfb.cxtx.aad(new nly((String)object), new nly(string3)).fjh();
        }
        list.add(new kdu(this.njo().axbd, (String)object));
    }

    private static SFColorRGBA aab(SFColorRGBA sFColorRGBA, SFColorRGBA sFColorRGBA2, float f) {
        return new SFColorRGBA(sFColorRGBA.r + (sFColorRGBA2.r - sFColorRGBA.r) * f, sFColorRGBA.g + (sFColorRGBA2.g - sFColorRGBA.g) * f, sFColorRGBA.b + (sFColorRGBA2.b - sFColorRGBA.b) * f, sFColorRGBA.a + (sFColorRGBA2.a - sFColorRGBA.a) * f);
    }

    void usr() {
        int n;
        qcv qcv2 = this.njp().cdri;
        if (qcv2 == null) {
            return;
        }
        this.yfm();
        this.aac(qcv2);
        if (this.cdrk.isEmpty() && this.cdsv.isEmpty() && this.ciay.isEmpty()) {
            return;
        }
        int n2 = qcv2.usy();
        if (n2 == this.cdsx) {
            return;
        }
        this.cdsx = n2;
        for (qcu qcu2 : this.cdrk) {
            if (!qcu2.cdtw.utb()) continue;
            qcu2.cdtv.bdy(qcu2.cdtw.ehe(n2));
        }
        int n3 = Math.min(this.cdsv.size(), this.cdsw.size());
        for (n = 0; n < n3; ++n) {
            qdf qdf2 = (qdf)this.cdsw.get(n);
            if (!qdf2.utb()) continue;
            ((kyo)this.cdsv.get(n)).bdy(qdf2.ehe(n2));
        }
        n = Math.min(this.ciay.size(), this.ciaz.size());
        for (int i = 0; i < n; ++i) {
            ((kyo)this.ciay.get(i)).bdy(((qxm)this.ciaz.get(i)).ehe(n2));
        }
    }

    private void uss() {
        float f;
        if (!this.ush()) {
            return;
        }
        SFSize sFSize = this.nkc();
        float f2 = (float)sFSize.W / 32.0f;
        int n = sFSize.W / 32;
        float f3 = f = f2 - (float)n;
        int n2 = 0;
        for (int i = 0; i < irm.arrf.H; ++i) {
            int n3 = n;
            if (f3 >= 1.0f) {
                f3 -= 1.0f;
                ++n3;
            }
            if (i == irm.arrf.H - 1) {
                ++n3;
            }
            int n4 = 0;
            float f4 = f;
            for (int j = 0; j < irm.arrf.W; ++j) {
                int n5 = n;
                if (f4 >= 1.0f) {
                    f4 -= 1.0f;
                    ++n5;
                }
                if (j == irm.arrf.W - 1) {
                    ++n5;
                }
                if (this.cdrj[j][i] != null) {
                    this.cdrj[j][i].ahm(n5, n3);
                    this.cdrj[j][i].ahl(n4, n2);
                }
                f4 += f;
                n4 += n5;
            }
            f3 += f;
            n2 += n3;
        }
        this.ust();
        this.uso();
        this.usv();
    }

    private int[] akt(int n, int n2) {
        int n3 = n / 32;
        float f = (float)n / 32.0f - (float)n3;
        int[] nArray = new int[n2 + 1];
        float f2 = f;
        int n4 = 0;
        for (int i = 0; i < n2; ++i) {
            nArray[i] = n4;
            int n5 = n3;
            if (f2 >= 1.0f) {
                f2 -= 1.0f;
                ++n5;
            }
            if (i == n2 - 1) {
                ++n5;
            }
            f2 += f;
            n4 += n5;
        }
        nArray[n2] = n4;
        return nArray;
    }

    private void ust() {
        if (this.cdsl.isEmpty()) {
            this.cdst = null;
            this.cdsu = null;
            return;
        }
        SFSize sFSize = this.nkc();
        int[] nArray = this.akt(sFSize.W, irm.arrf.W);
        int[] nArray2 = this.akt(sFSize.W, irm.arrf.H);
        float f = (float)sFSize.W / (float)irm.arrf.W;
        this.cdst = nArray;
        this.cdsu = nArray2;
        for (qcr qcr2 : this.cdsl) {
            int n = irm.aaa(qcr2.cdtk, nArray);
            int n2 = irm.aaa(qcr2.cdtk + qcr2.cdtm, nArray);
            int n3 = irm.aaa(qcr2.cdtl, nArray2);
            int n4 = irm.aaa(qcr2.cdtl + qcr2.cdtn, nArray2);
            int n5 = n2 - n;
            int n6 = n4 - n3;
            int n7 = irm.abn(qcr2.cdto, f);
            if (n5 < n7) {
                n -= (n7 - n5) / 2;
                n5 = n7;
            }
            if (n6 < n7) {
                n3 -= (n7 - n6) / 2;
                n6 = n7;
            }
            qcr2.cdtj.ahm(n5, n6);
            qcr2.cdtj.ahl(n, n3);
        }
    }

    private static int aaa(float f, int[] nArray) {
        int n = nArray.length - 1;
        if (f <= 0.0f) {
            return nArray[0];
        }
        if (f >= (float)n) {
            return nArray[n];
        }
        int n2 = (int)f;
        float f2 = f - (float)n2;
        if (n2 >= n) {
            return nArray[n];
        }
        return Math.round((float)nArray[n2] + f2 * (float)(nArray[n2 + 1] - nArray[n2]));
    }

    private static int abn(int n, float f) {
        if (n < 0 || n >= cdsb.length) {
            return 1;
        }
        int n2 = Math.round(f * cdsb[n]);
        if (n2 < cdsc[n]) {
            n2 = cdsc[n];
        }
        if (n2 > cdsd[n]) {
            n2 = cdsd[n];
        }
        return n2;
    }

    void usu() {
        if (!this.cdrl || !this.ush()) {
            return;
        }
        qcv qcv2 = this.njp().cdri;
        boolean bl = qcv2 != null && qcv2.usx();
        int n = Math.round(this.arqh.x / (float)irm.arrf.W);
        int n2 = Math.round(this.arqh.y / (float)irm.arrf.H);
        this.ctun.clear();
        this.ctuo.clear();
        for (int i = 0; i < irm.arrf.W; ++i) {
            for (int j = 0; j < irm.arrf.H; ++j) {
                int n3;
                if (this.cdrj[i][j] == null) continue;
                SFColorRGBA sFColorRGBA = cdrp;
                boolean bl2 = false;
                if (bl && (n3 = this.aba(i, j, n, n2)) >= 0) {
                    sFColorRGBA = irm.aab(qcv2.egz(n3), qcv2.ehb(n3));
                    bl2 = qcv2.ehb(n3) == 1;
                }
                this.cdrj[i][j].abw(sFColorRGBA);
                if (!bl2) continue;
                this.ctun.add(this.cdrj[i][j]);
                this.ctuo.add(sFColorRGBA);
            }
        }
        this.aaa(bl ? qcv2 : null);
    }

    private int aba(int n, int n2, int n3, int n4) {
        float f = (float)(n * n3) + this.arqf.x;
        float f2 = -((float)(n2 * n4) + this.arqf.y);
        ngk ngk2 = SFDarkfallConfig.ajg(new SFVector3(f, 0.0f, f2));
        if (ngk2 == null) {
            return -1;
        }
        return qci.akr(ngk2.qdc(), ngk2.qdd());
    }

    private static SFColorRGBA aab(int n, byte by) {
        SFColorRGBA sFColorRGBA = n < 0 || n >= cdrn.length ? cdro : cdrn[n];
        if (by != 2) {
            return sFColorRGBA;
        }
        return irm.aaa(sFColorRGBA, 0.65f);
    }

    private static SFColorRGBA aaa(SFColorRGBA sFColorRGBA, float f) {
        float f2 = 0.299f * sFColorRGBA.r + 0.587f * sFColorRGBA.g + 0.114f * sFColorRGBA.b;
        return new SFColorRGBA(sFColorRGBA.r + (f2 - sFColorRGBA.r) * f, sFColorRGBA.g + (f2 - sFColorRGBA.g) * f, sFColorRGBA.b + (f2 - sFColorRGBA.b) * f, sFColorRGBA.a);
    }

    private void aaa(qcv qcv2) {
        this.usq();
        this.aab(qcv2);
        if (qcv2 == null) {
            return;
        }
        int n = qcv2.usy();
        for (qcz qcz2 : qcv2.usz()) {
            kyo kyo2 = new kyo(this.njo(), null, SFPoint.ZERO, cdrs, this.njo().awvb, qcz2.ehe(n));
            kyo2.aaa(SFComponent$ClipToParentEnum.INHERIT);
            this.aal(kyo2);
            kyo2.aaa(irm.aaf(qcz2.cduj), cdrw);
            this.cdrk.add(new qcu(kyo2, qcz2));
        }
        this.cdsx = n;
        this.wih();
        this.usv();
    }

    private static SFColorRGBA aaa(byte by) {
        if (by == 1) {
            return cdru;
        }
        if (by == 2) {
            return cdrv;
        }
        return cdrt;
    }

    private static SFColorRGBA aaf(byte by) {
        if (by == 2) {
            return cdrv;
        }
        return cdrt;
    }

    private void aab(qcv qcv2) {
        SFTerritoryMapConfig sFTerritoryMapConfig = SFGamelogicInfo.utf();
        if (sFTerritoryMapConfig == null) {
            return;
        }
        String[] stringArray = null;
        if (qcv2 != null && qcv2.usx()) {
            stringArray = new String[1024];
            for (int i = 0; i < stringArray.length; ++i) {
                stringArray[i] = qcv2.egy(i);
            }
        }
        byte[] byArray = null;
        int[] nArray = null;
        int n = 0;
        if (qcv2 != null && qcv2.usx()) {
            byArray = new byte[1024];
            nArray = new int[1024];
            for (int i = 0; i < byArray.length; ++i) {
                byArray[i] = qcv2.ehb(i);
                nArray[i] = qcv2.ehc(i);
            }
            n = qcv2.usy();
        }
        for (qdf qdf2 : qda.aaa(sFTerritoryMapConfig, stringArray, byArray, nArray)) {
            kyo kyo2 = new kyo(this.njo(), null, SFPoint.ZERO, cdrs, this.njo().awvb, qdf2.ehe(n));
            kyo2.aaa(SFComponent$ClipToParentEnum.INHERIT);
            this.aal(kyo2);
            kyo2.aaa(qdf2.cees == 0 ? cdry : irm.aaa(qdf2.cees), cdrz);
            this.cdsv.add(kyo2);
            this.cdsw.add(qdf2);
        }
        this.aaa(sFTerritoryMapConfig, byArray, nArray, n);
    }

    private void aaa(SFTerritoryMapConfig sFTerritoryMapConfig, byte[] byArray, int[] nArray, int n) {
        if (sFTerritoryMapConfig == null || byArray == null) {
            return;
        }
        for (qxm qxm2 : qda.aaa(sFTerritoryMapConfig, byArray, nArray, this.njp().cdri)) {
            kyo kyo2 = new kyo(this.njo(), null, SFPoint.ZERO, cdrs, this.njo().awvb, qxm2.ehe(n));
            kyo2.aaa(SFComponent$ClipToParentEnum.INHERIT);
            this.aal(kyo2);
            kyo2.aaa(irm.aaa(qxm2.cict), cdrw);
            this.ciay.add(kyo2);
            this.ciaz.add(qxm2);
        }
    }

    private void usv() {
        int n;
        int n2;
        int n3;
        Object object2;
        if (this.cdrk.isEmpty() && this.cdsv.isEmpty()) {
            return;
        }
        SFSize sFSize = this.nkc();
        float f = (float)sFSize.W / (float)irm.arrf.W;
        float f2 = (float)sFSize.H / (float)irm.arrf.H;
        for (Object object2 : this.cdrk) {
            n3 = Math.round(((qcu)object2).cdtw.cdul * f);
            n2 = Math.round(((qcu)object2).cdtw.cdum * f2);
            ((qcu)object2).cdtv.ahl(n3 - irm.cdrs.W / 2, n2 - irm.cdrs.H / 2);
        }
        for (n = 0; n < this.cdsv.size(); ++n) {
            object2 = (qdf)this.cdsw.get(n);
            n3 = Math.round(((qdf)object2).cdvi * f);
            n2 = Math.round(((qdf)object2).cdvj * f2);
            ((kyo)this.cdsv.get(n)).ahl(n3 - irm.cdrs.W / 2, n2 - irm.cdrs.H / 2);
        }
        for (n = 0; n < this.ciay.size(); ++n) {
            object2 = (qxm)this.ciaz.get(n);
            n3 = Math.round(((float)((qxm)object2).cicr + 0.5f) * f);
            n2 = Math.round(((float)((qxm)object2).cics + 1.0f) * f2);
            ((kyo)this.ciay.get(n)).ahl(n3 - irm.cdrs.W / 2, n2 - irm.cdrs.H / 2);
        }
    }

    private void aaa(SFVector3 sFVector3, ngk ngk2, List list) {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        if (ngk2 == null) {
            return;
        }
        SFGuiDarkfall sFGuiDarkfall = this.njo();
        if (this.arqv && (object4 = SFGamelogicInfo.ajq(sFVector3)) != null) {
            if (((SFGamelogicInfo$TileRating)((Object)object4)).isLawless()) {
                object3 = sFGuiDarkfall.axbh;
                object2 = nfb.cxsp;
                object = nfb.cxsq;
            } else if (((SFGamelogicInfo$TileRating)((Object)object4)).isBlueZone()) {
                object3 = sFGuiDarkfall.axbi;
                object2 = nfb.cxsj;
                object = nfb.cxsk;
            } else if (((SFGamelogicInfo$TileRating)((Object)object4)).isLawful()) {
                object3 = sFGuiDarkfall.axbg;
                object2 = nfb.cxsl;
                object = nfb.cxsm;
            } else {
                object3 = sFGuiDarkfall.axbg;
                object2 = nfb.cxsn;
                object = nfb.cxso;
            }
            list.add(new kdu(sFGuiDarkfall.axbt, " "));
            list.add(new kdu(sFGuiDarkfall.cfuh, nfb.cxqw.fjh()));
            list.add(new kdu((kdv)object3, ((nlg)object2).fjh()));
            list.add(new kdu(sFGuiDarkfall.cfun, ((nlg)object).fjh()));
        }
        if (this.arrx) {
            object4 = SFDarkfallConfig.aag(ngk2);
            object3 = null;
            if (object4 != null) {
                object2 = SFGamelogicInfo.sew();
                SFRegion sFRegion = ((SFRegionTilesConfig)object2).getClanRegionForTile((String)(object = ((String)object4).toLowerCase()));
                if (sFRegion != null) {
                    object3 = sFRegion.getConfigKey();
                } else {
                    SFFactionRegion sFFactionRegion = ((SFRegionTilesConfig)object2).getFactionRegionForTile((String)object);
                    if (sFFactionRegion != null) {
                        object3 = sFFactionRegion.getConfigKey();
                    }
                }
            }
            if (object3 != null) {
                list.add(new kdu(sFGuiDarkfall.axbt, " "));
                list.add(new kdu(sFGuiDarkfall.cfuh, nfb.cxqx.fjh()));
                list.add(new kdu(sFGuiDarkfall.cfuo, new nmc("map_region_" + ((String)object3).toLowerCase()).fjh()));
                list.add(new kdu(sFGuiDarkfall.cfun, nfb.cxsr.fjh()));
            }
        }
        if (this.cdrl && this.ush()) {
            object4 = this.njp().cdri;
            int n = qci.akr(ngk2.qdc(), ngk2.qdd());
            if (object4 != null && ((qcv)object4).usx() && n >= 0) {
                list.add(new kdu(sFGuiDarkfall.axbt, " "));
                list.add(new kdu(sFGuiDarkfall.cfuh, nfb.cxqz.fjh()));
                object2 = ((qcv)object4).egy(n);
                if (object2 == null || ((String)object2).length() == 0) {
                    list.add(new kdu(sFGuiDarkfall.cfuo, nfb.cxst.fjh()));
                } else {
                    list.add(new kdu(this.foj(((qcv)object4).egz(n)), (String)object2));
                    list.add(new kdu(sFGuiDarkfall.cfuo, nfb.cxrl.aad(new nly(Integer.toString(((qcv)object4).fqh(n))), new nly(Integer.toString(((qcv)object4).eha(n)))).fjh()));
                    list.add(new kdu(sFGuiDarkfall.cfuo, irm.aaa(nfb.cxrn, ((qcv)object4).eha(n), 1.0f)));
                    list.add(new kdu(sFGuiDarkfall.cfuo, irm.aab(nfb.cxrp, ((qcv)object4).eha(n), 1.0f)));
                    this.aaa(sFVector3, ((qcv)object4).fqh(n), ((qcv)object4).eha(n), list);
                }
                byte by = ((qcv)object4).ehb(n);
                if (by == 1) {
                    list.add(new kdu(sFGuiDarkfall.axbh, nfb.cxsu.fjh()));
                } else if (by == 2) {
                    list.add(new kdu(sFGuiDarkfall.axbi, nfb.cxsv.fjh()));
                }
            }
        }
    }

    private void aaa(SFVector3 sFVector3, int n, int n2, List list) {
        nmc nmc2;
        kdv kdv2;
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = SFGamelogicInfo.ajq(sFVector3);
        if (sFGamelogicInfo$TileRating == null || n <= 0 && n2 <= 0) {
            return;
        }
        SFGuiDarkfall sFGuiDarkfall = this.njo();
        if (sFGamelogicInfo$TileRating.isBlueZone()) {
            kdv2 = sFGuiDarkfall.axbi;
            nmc2 = nfb.cxsj;
        } else if (sFGamelogicInfo$TileRating.isRedZone()) {
            kdv2 = sFGuiDarkfall.axbh;
            nmc2 = nfb.cxsp;
        } else {
            kdv2 = sFGuiDarkfall.axbg;
            nmc2 = nfb.cxsl;
        }
        float f = qbx.aak(sFGamelogicInfo$TileRating);
        list.add(new kdu(kdv2, nfb.cxrm.aad(new nly(Integer.toString(qbx.acb(n, f))), new nly(Integer.toString(qbx.acb(n2, f))), nmc2, new nly(Integer.toString(Math.round(f * 100.0f)))).fjh()));
        if (n2 > 0) {
            list.add(new kdu(kdv2, irm.aaa(nfb.cxro, n2, f)));
            list.add(new kdu(kdv2, irm.aab(nfb.cxrq, n2, f)));
        }
    }

    private static String aaa(nhl nhl2, int n, float f) {
        return nhl2.aad(new nly(Integer.toString(qbx.aak(4, n, f))), new nly(Integer.toString(qbx.aak(5, n, f))), new nly(Integer.toString(qbx.aak(6, n, f)))).fjh();
    }

    private static String aab(nhl nhl2, int n, float f) {
        return nhl2.aad(new nly(Integer.toString(qbx.aak(7, n, f)))).fjh();
    }

    private kdv foj(int n) {
        SFGuiDarkfall sFGuiDarkfall = this.njo();
        if (n == qci.egs(SFRaceAlliance.ALFAR.ordinal())) {
            return sFGuiDarkfall.cwfg;
        }
        if (n == qci.egs(SFRaceAlliance.HUMAN.ordinal())) {
            return sFGuiDarkfall.cwfh;
        }
        if (n == qci.egs(SFRaceAlliance.WOLF.ordinal())) {
            return sFGuiDarkfall.cwfi;
        }
        return sFGuiDarkfall.cfuo;
    }

    private SFColorRGBA aaa(SFRegion sFRegion) {
        switch (sFRegion) {
            case NIFLHEIM: {
                return arrl;
            }
            case YSSAM: {
                return arrm;
            }
            case RUBAIYAT: {
                return arrn;
            }
            case CAIRN: {
                return arro;
            }
            case CENTER: {
                return arrp;
            }
            case SEA: {
                return arrq;
            }
        }
        return null;
    }

    private SFColorRGBA aaa(SFFactionRegion sFFactionRegion) {
        switch (sFFactionRegion) {
            case HUMANLANDS: {
                return arrr;
            }
            case ALFARLANDS: {
                return arrs;
            }
            case ELFLANDS: {
                return arrt;
            }
            case MAHIRIMLANDS: {
                return arru;
            }
            case DWARFLANDS: {
                return arrv;
            }
            case ORCLANDS: {
                return arrw;
            }
        }
        return null;
    }

    public final float njb() {
        return this.Scale;
    }

    public final boolean ata(float f) {
        if (nfu.abs(f, this.Scale)) {
            return false;
        }
        this.Scale = f;
        this.nhq();
        return true;
    }

    public final boolean aac(ndc ndc2) {
        if (ndc2 == this.arqt) {
            return false;
        }
        this.arqt = ndc2;
        this.yfh();
        this.aak(this.nkc());
        return true;
    }

    public final boolean njc() {
        return this.arqs;
    }

    final boolean aab(int n, SFVector2 sFVector2) {
        for (huc huc2 : this.arqe.keySet()) {
            if (huc2.aonn.Type != n || !huc2.mnr().equals(sFVector2)) continue;
            return true;
        }
        return false;
    }

    private static boolean aah(huc huc2) {
        if (huc2 == null || huc2.aonn == null) {
            return false;
        }
        int n = huc2.aonn.Type;
        return n == SFResourceConstants.uow || n == SFResourceConstants.uov;
    }

    private static boolean aab(huc huc2, int[] nArray) {
        return !irm.aah(huc2) && irm.aaa(huc2, nArray);
    }

    private static huc aaa(huc huc2, Collection collection) {
        SFVector2 sFVector2 = huc2.mnr();
        if (sFVector2 == null) {
            return null;
        }
        for (huc huc3 : collection) {
            if (huc3 == huc2 || huc3 == null || huc3.mnr() == null || !(sFVector2.distanceLength(huc3.mnr()) <= 2.0f)) continue;
            return huc3;
        }
        return null;
    }

    private boolean aai(huc huc2) {
        if (!irm.aah(huc2)) {
            return false;
        }
        SFVector2 sFVector2 = huc2.mnr();
        if (sFVector2 == null) {
            return false;
        }
        int[] nArray = irm.usg();
        for (huc huc3 : this.arqe.keySet()) {
            if (huc3 == null || huc3.mnr() == null || !(sFVector2.distanceLength(huc3.mnr()) <= 2.0f) || !irm.aab(huc3, nArray)) continue;
            return true;
        }
        return false;
    }

    private void yfr() {
        Object object4;
        Object object22;
        jpb jpb2 = this.njp().aogj;
        if (jpb2 == null) {
            return;
        }
        ArrayList<huc> arrayList = new ArrayList<huc>();
        for (Object object22 : jpb2.olo()) {
            if (!irm.aah((huc)object22)) continue;
            arrayList.add((huc)object22);
        }
        if (arrayList.isEmpty() && !this.ctuu) {
            return;
        }
        Object object3 = irm.usg();
        object22 = new ArrayList();
        for (Object object4 : this.arqe.keySet()) {
            if (!irm.aab((huc)object4, (int[])object3)) continue;
            object22.add(object4);
        }
        boolean bl = false;
        object4 = object22.iterator();
        while (object4.hasNext()) {
            huc huc2 = (huc)object4.next();
            huc huc3 = irm.aaa(huc2, arrayList);
            ((isg)this.arqe.get(huc2)).aar(huc3 == null ? null : huc3.aonn.fja());
            bl |= huc3 != null;
        }
        this.ctuu = bl;
        object4 = this.nju();
        for (huc huc3 : arrayList) {
            boolean bl2 = irm.aaa(huc3, (Collection)object22) != null;
            isg isg2 = (isg)this.arqe.get(huc3);
            if (bl2 && isg2 != null) {
                this.arqe.remove(huc3);
                isg2.ous();
                continue;
            }
            if (bl2 || isg2 != null || this.aaa(huc3, (SFVector2)object4)) continue;
            isg isg3 = new isg(this.njo(), null, huc3, this.arqs);
            this.aal(isg3);
            this.arqe.put(huc3, isg3);
            isg3.bcr(this.aaa(huc3, this.aao(huc3)));
        }
    }

    private static boolean aaj(huc huc2) {
        if (huc2 == null || huc2.aonn == null) {
            return false;
        }
        int n = huc2.aonn.Type;
        return n == SFResourceConstants.uqe || n == SFResourceConstants.uqb || n == SFResourceConstants.uqc || n == SFResourceConstants.uqd || n == SFResourceConstants.uqa || n == SFResourceConstants.upz || n == SFResourceConstants.uqf;
    }

    private static boolean aak(huc huc2) {
        if (huc2 == null || huc2.aonn == null || huc2.aonk) {
            return false;
        }
        int n = huc2.aonn.Type;
        return huc2.aonn.aab(hry.aocz) && n != SFResourceConstants.cebo && n != SFResourceConstants.cebp;
    }

    private huc aal(huc huc2) {
        SFVector2 sFVector2 = huc2.mnr();
        if (sFVector2 == null) {
            return null;
        }
        huc huc3 = null;
        float f = 2.5f;
        for (huc huc4 : this.arqe.keySet()) {
            float f2;
            if (!irm.aaj(huc4) || huc4.mnr() == null || !((f2 = sFVector2.distanceLength(huc4.mnr())) <= f)) continue;
            huc3 = huc4;
            f = f2;
        }
        return huc3;
    }

    private boolean aam(huc huc2) {
        return irm.aak(huc2) && this.aao(huc2) != SFDocumentOptionsMap$MarkerDisplayStyle.None && this.aal(huc2) != null;
    }

    private void yfs() {
        Object object22;
        jpb jpb2 = this.njp().aogj;
        if (jpb2 == null) {
            return;
        }
        ArrayList<huc> arrayList = new ArrayList<huc>();
        for (Object object22 : jpb2.olo()) {
            if (!irm.aak((huc)object22)) continue;
            arrayList.add((huc)object22);
        }
        if (arrayList.isEmpty() && !this.ctuw) {
            return;
        }
        HashSet hashSet = new HashSet();
        object22 = this.nju();
        boolean bl = false;
        for (huc object3 : arrayList) {
            boolean entry = this.aao(object3) != SFDocumentOptionsMap$MarkerDisplayStyle.None;
            huc bl4 = entry ? this.aal(object3) : null;
            isg isg2 = (isg)this.arqe.get(object3);
            this.aaa(object3, bl4, isg2 != null, entry);
            if (bl4 != null) {
                hashSet.add(bl4);
                if (isg2 == null) continue;
                this.arqe.remove(object3);
                isg2.ous();
                continue;
            }
            if (isg2 != null || this.aaa(object3, (SFVector2)object22)) continue;
            isg isg3 = new isg(this.njo(), null, object3, this.arqs);
            this.aal(isg3);
            this.arqe.put(object3, isg3);
            isg3.bcr(this.aaa(object3, this.aao(object3)));
            bl = true;
        }
        boolean bl3 = false;
        for (Map.Entry entry : this.arqe.entrySet()) {
            if (!irm.aaj((huc)entry.getKey())) continue;
            boolean bl2 = hashSet.contains(entry.getKey());
            ((isg)entry.getValue()).bzg(bl2);
            bl3 |= bl2;
        }
        this.ctuw = bl3;
        this.ctux.keySet().retainAll(arrayList);
        if (bl) {
            this.uvf();
        }
    }

    private void aaa(huc huc2, huc huc3, boolean bl, boolean bl2) {
        int n = 0;
        for (huc huc4 : this.arqe.keySet()) {
            if (!irm.aaj(huc4)) continue;
            ++n;
        }
        String string = (String)(huc3 == null ? "unpaired" : "paired with " + huc3.mnl().fjh()) + ", quest marker " + (bl ? "drawn" : "not drawn") + (bl2 ? "" : ", quest markers filtered") + ", " + n + " station(s) on the map";
        if (string.equals(this.ctux.get(huc2))) {
            return;
        }
        this.ctux.put(huc2, string);
        nhv.aav(3, this.getClass().getSimpleName(), "reconcileQuestStationMarkers() '" + huc2.mnl().fjh() + "' (quest " + huc2.aigi + ") at " + String.valueOf(huc2.mnr()) + ": " + (String)string);
    }

    private boolean aar(SFVector2 sFVector2) {
        for (huc huc2 : this.arqe.keySet()) {
            String string;
            int n = huc2.aonn.Type;
            if (n == SFResourceConstants.cebo || n == SFResourceConstants.cebp || n == SFResourceConstants.cebq || (string = huc2.mnl() == null ? null : huc2.mnl().fjh()) == null || string.trim().length() == 0 || !huc2.mnr().equals(sFVector2) || this.aao(huc2) == SFDocumentOptionsMap$MarkerDisplayStyle.IconOnly) continue;
            return true;
        }
        return false;
    }

    private boolean aaa(huc huc2, SFDocumentOptionsMap$MarkerDisplayStyle sFDocumentOptionsMap$MarkerDisplayStyle) {
        if (sFDocumentOptionsMap$MarkerDisplayStyle == SFDocumentOptionsMap$MarkerDisplayStyle.IconOnly && !this.aap(huc2)) {
            return true;
        }
        int n = huc2.aonn.Type;
        if (n == SFResourceConstants.cebo || n == SFResourceConstants.cebp) {
            return this.aar(huc2.mnr());
        }
        return false;
    }

    private void uvf() {
        for (Map.Entry object : this.arqe.entrySet()) {
            int n = ((huc)object.getKey()).aonn.Type;
            if (n != SFResourceConstants.cebo && n != SFResourceConstants.cebp) continue;
            ((isg)object.getValue()).uvg();
            ((isg)object.getValue()).bcr(this.aaa((huc)object.getKey(), this.aao((huc)object.getKey())));
        }
        for (int i = 0; i < 2; ++i) {
            for (Map.Entry entry : this.arqe.entrySet()) {
                int n;
                boolean bl;
                huc huc2 = (huc)entry.getKey();
                if (!huc2.aonn.aab(hry.aocz) || (bl = (n = huc2.aonn.Type) == SFResourceConstants.cebo || n == SFResourceConstants.cebp) != (i == 1)) continue;
                ((isg)entry.getValue()).ovx();
            }
        }
    }

    public final void bcp(boolean bl) {
        if (bl == this.arqu) {
            return;
        }
        this.arqu = bl;
        if (this.arqu) {
            this.njn();
        }
    }

    public final float atb(float f) {
        SFSize sFSize = this.ovl();
        assert (sFSize.W == sFSize.H);
        assert (this.arqh.x == this.arqh.y);
        float f2 = (float)sFSize.W / this.arqh.x;
        return f / f2;
    }

    public final int atc(float f) {
        SFSize sFSize = this.ovl();
        assert (sFSize.W == sFSize.H);
        assert (this.arqh.x == this.arqh.y);
        float f2 = (float)sFSize.W / this.arqh.x;
        return (int)(f * f2);
    }

    public final SFVector2 aas(SFPoint sFPoint) {
        assert (sFPoint.X >= 0) : sFPoint.X;
        assert (sFPoint.X < this.ovt()) : sFPoint.X;
        assert (sFPoint.Y >= 0) : sFPoint.Y;
        assert (sFPoint.Y < this.ovu()) : sFPoint.Y;
        float f = this.atb(sFPoint.X);
        float f2 = this.atb(sFPoint.Y);
        f2 += this.arqf.y;
        f2 = -f2;
        SFVector2 sFVector2 = new SFVector2(f += this.arqf.x, f2);
        assert (irm.aao(sFVector2.x, this.arqf.x, this.arqg.x)) : sFVector2.x;
        assert (irm.aao(sFVector2.y, this.arqf.y, this.arqg.y)) : sFVector2.y;
        return sFVector2;
    }

    public final SFPoint aak(SFVector2 sFVector2) {
        assert (irm.aao(sFVector2.x, this.arqf.x, this.arqg.x)) : sFVector2.x;
        assert (irm.aao(sFVector2.y, this.arqf.y, this.arqg.y)) : sFVector2.y;
        float f = sFVector2.x;
        float f2 = sFVector2.y;
        f2 = -f2;
        SFPoint sFPoint = new SFPoint(this.atc(f -= this.arqf.x), this.atc(f2 -= this.arqf.y));
        assert (sFPoint.X >= 0) : sFPoint.X;
        assert (sFPoint.X <= this.ovt()) : sFPoint.X;
        assert (sFPoint.Y >= 0) : sFPoint.Y;
        assert (sFPoint.Y <= this.ovu()) : sFPoint.Y;
        return sFPoint;
    }

    public final void njd() {
        this.nho();
    }

    public final void nje() {
        this.nhp();
    }

    public final void yft() {
        if (!this.Initialized) {
            return;
        }
        if (Math.abs(this.yfz() - this.ctts) < 5.0f) {
            return;
        }
        this.njt();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
        if (this.arqv) {
            this.bco(false);
        }
        if (this.arrx) {
            this.niy();
        }
        if (this.cdrl) {
            this.usi();
        }
        if (this.ctua) {
            this.yfe();
        }
        if (this.niv()) {
            this.nit();
            this.bbg(this.njo().ante.nig());
        }
        this.njt();
        this.yfu();
        this.yfv();
        this.yfw();
        if (this.arqu) {
            this.nkd();
        }
        this.msh();
        this.usu();
        this.yfl();
        this.wih();
    }

    private void yfu() {
        boolean bl;
        jpb jpb2 = this.njp().aogj;
        boolean bl2 = rep.wmo();
        boolean bl3 = bl = ctuy != null && ctuy == jpb2;
        if (bl == bl2) {
            return;
        }
        ctuy = bl2 ? jpb2 : null;
        int n = 0;
        for (Map.Entry entry : SFDarkfallConstants.cchb.entrySet()) {
            SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.njp().bcar.btqa.atl(2571);
            sFGuiMarkerRequestMessage.bfa(net.bpct);
            sFGuiMarkerRequestMessage.lkt = new SFGUID(0, 0, 300000 + n);
            ++n;
            if (!bl2) {
                sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.DELETE;
                this.njp().bcar.btqb.aah(sFGuiMarkerRequestMessage);
                continue;
            }
            sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.CREATE;
            sFGuiMarkerRequestMessage.ahxs = new nly("Departure Arch (one-way)");
            sFGuiMarkerRequestMessage.ResourceType = SFResourceConstants.upr;
            sFGuiMarkerRequestMessage.ahxt = new SFVector3((SFVector3)entry.getValue());
            sFGuiMarkerRequestMessage.Rotation = 0.0f;
            sFGuiMarkerRequestMessage.qsc = new SFVector2(1.0f, 1.0f);
            this.njp().bcar.btqb.aah(sFGuiMarkerRequestMessage);
        }
    }

    private void yfv() {
        Object object;
        jpb jpb2 = this.njp().aogj;
        boolean bl = rep.wmo();
        if (ctva == jpb2 && ctvb == bl) {
            return;
        }
        if (ctva == jpb2) {
            for (Object object2 : ctvc) {
                object = (SFGuiMarkerRequestMessage)this.njp().bcar.btqa.atl(2571);
                ((SFMessageBase)object).bfa(net.bpct);
                ((SFGuiMarkerRequestMessage)object).lkt = object2;
                ((SFGuiMarkerRequestMessage)object).ahxr = SFGuiMarkerRequestMessage$OPERATION.DELETE;
                this.njp().bcar.btqb.aah(object);
            }
        }
        ctvc.clear();
        ctva = jpb2;
        ctvb = bl;
        for (Object object2 : irm.yfx()) {
            int n;
            object = ((SFLevelMapMarker)object2).getResourceName();
            SFVector3 sFVector3 = ((SFLevelMapMarker)object2).getPosition();
            if (object == null || sFVector3 == null || ((SFLevelMapMarker)object2).getGUID() == null || !((String)object).startsWith(ctve) || rep.alh(sFVector3) || (n = SFResourceConstants.cej((String)object)) <= 0) continue;
            nlg nlg2 = ((String)object).equals(ctvf) ? nfb.brrn : new nmc("r_" + ((String)object).substring(ctve.length()));
            if (sFVector3.y < -1000.0f) {
                nlg2 = nfb.cxti.aad(nlg2);
            }
            SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.njp().bcar.btqa.atl(2571);
            sFGuiMarkerRequestMessage.bfa(net.bpct);
            sFGuiMarkerRequestMessage.lkt = ((SFLevelMapMarker)object2).getGUID();
            sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.CREATE;
            sFGuiMarkerRequestMessage.ahxs = new nly(nlg2.fjh());
            sFGuiMarkerRequestMessage.ResourceType = n;
            sFGuiMarkerRequestMessage.ahxt = new SFVector3(sFVector3);
            sFGuiMarkerRequestMessage.Rotation = 0.0f;
            sFGuiMarkerRequestMessage.qsc = new SFVector2(1.0f, 1.0f);
            this.njp().bcar.btqb.aah(sFGuiMarkerRequestMessage);
            ctvc.add(sFGuiMarkerRequestMessage.lkt);
        }
    }

    private void yfw() {
        jpb jpb2 = this.njp().aogj;
        if (ctvi == jpb2) {
            return;
        }
        ctvi = jpb2;
        SFTerritoryMapConfig sFTerritoryMapConfig = SFGamelogicInfo.utf();
        if (sFTerritoryMapConfig == null || SFResourceConstants.uou <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList(sFTerritoryMapConfig.getAllGlyphs());
        Collections.sort(arrayList, new iry(this));
        int n = 0;
        for (SFTerritoryGlyphDef sFTerritoryGlyphDef : arrayList) {
            rpn rpn2 = sFTerritoryGlyphDef.getRuneSite();
            if (!sFTerritoryGlyphDef.isRuneConquest() || rpn2 == null) continue;
            for (int i = 0; i < 3; ++i) {
                SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.njp().bcar.btqa.atl(2571);
                sFGuiMarkerRequestMessage.bfa(net.bpct);
                sFGuiMarkerRequestMessage.lkt = new SFGUID(0, 0, 330000 + n);
                ++n;
                sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.CREATE;
                sFGuiMarkerRequestMessage.ahxs = new nly(rql.cpxi.aad(new nly(String.valueOf(rpn.fia(i)))).fjh());
                sFGuiMarkerRequestMessage.ResourceType = SFResourceConstants.uou;
                sFGuiMarkerRequestMessage.Texture = new nkh(16, 16, ctvh);
                sFGuiMarkerRequestMessage.ahxt = new SFVector3(rpn2.fib(i), rpn2.fic(i), rpn2.fid(i));
                sFGuiMarkerRequestMessage.Rotation = 0.0f;
                sFGuiMarkerRequestMessage.qsc = new SFVector2(1.0f, 1.0f);
                this.njp().bcar.btqb.aah(sFGuiMarkerRequestMessage);
            }
        }
    }

    private static List yfx() {
        if (ctvd == null) {
            ctvd = new ArrayList();
            for (String string : ctuz) {
                String string2 = "xml-files/gamelogicinfo/" + string;
                try {
                    for (List list : new luk().bif(string2).values()) {
                        ctvd.addAll(list);
                    }
                }
                catch (acn acn2) {
                    nhv.aav(5, "SFComponentMapWorkspace", "getWorldProps() could not parse " + string2 + ": " + acn2.getMessage());
                }
            }
        }
        return ctvd;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        this.bte(false);
        super.cne();
        this.Initialized = false;
        this.nis();
        this.niz();
        this.usj();
        this.yfn();
        this.yff();
        this.niu();
        this.vtb();
        this.arqe.clear();
        this.arqj.clear();
        this.arsg.clear();
        this.njj();
    }

    @Override
    public void lzw() {
        assert (this.Initialized);
        super.lzw();
        if (this.arqu) {
            this.nkb();
            this.njz();
        }
    }

    @Override
    public void lzj() {
        ndk[] ndkArray;
        String[] stringArray;
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        arrayList.addAll(this.arqw);
        arrayList2.addAll(this.arqx);
        if (!this.arqy.isEmpty() && !this.arqz.isEmpty()) {
            arrayList.addAll(0, this.arqy);
            arrayList2.addAll(0, this.arqz);
        }
        this.aal(arrayList, arrayList2);
        if (SFDarkfallConfig.dep.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal() && this.arrc != null) {
            stringArray = this.aas(this.arrc);
            ndkArray = new SFVector3(stringArray.x, 0.0f, stringArray.y);
            ngk ngk2 = SFDarkfallConfig.ajg((SFVector3)ndkArray);
            nkl nkl2 = SFGamelogicInfo.aai(ngk2);
            String string = SFDarkfallConfig.aag(ngk2).toLowerCase();
            arrayList.add(nfb.brsc.aad(new nly(nkl2.getDisplayName())).fjh());
            arrayList2.add(new iro(this, string));
            String string2 = "[" + (int)ndkArray.x + ", " + (int)ndkArray.y + ", " + (int)ndkArray.z + "]";
            arrayList.add(nfb.brsd.fjh());
            arrayList2.add(new irp(this, string2));
        }
        this.aam(arrayList, arrayList2);
        stringArray = new String[arrayList.size()];
        stringArray = arrayList.toArray(stringArray);
        ndkArray = new ndk[arrayList2.size()];
        ndkArray = arrayList2.toArray(ndkArray);
        this.axfv.aaa(stringArray, ndkArray);
        super.lzj();
    }

    private void aal(List list, List list2) {
        jpo jpo2 = this.njp().aogl;
        if (jpo2 == null || !jpo2.omu() || this.arrc == null) {
            return;
        }
        SFVector2 sFVector2 = this.aas(this.arrc);
        list.add(nfb.cxul.fjh());
        list2.add(new irq(this, sFVector2));
        if (jpo2.ymm()) {
            list.add(nfb.cxum.fjh());
            list2.add(new qcp(this));
        }
        if (jpo2.vgz() && jpo2.yme()) {
            list.add(nfb.cxun.fjh());
            list2.add(new qcq(this, sFVector2));
            list.add(nfb.cxuo.fjh());
            list2.add(new qwc(this));
        }
    }

    protected void aam(List list, List list2) {
    }

    @Override
    public void lyr() {
        this.arqy.clear();
        this.arqz.clear();
        this.njh();
        this.njk();
        super.lyr();
    }

    @Override
    public void muh() {
        super.muh();
        this.njj();
        this.egx(-1);
    }

    @Override
    public void njf() {
        super.njf();
        this.njj();
    }

    @Override
    public void lzu() {
        assert (this.Initialized);
        LinkedList linkedList = new LinkedList();
        this.ado(linkedList);
        nkh nkh2 = null;
        this.axfv.aaa(nkh2, linkedList);
    }

    @Override
    public void mpr() {
        assert (this.Initialized);
        super.mpr();
        if (this.arqu) {
            this.nkd();
        }
    }

    @Override
    public void mum() {
        assert (this.Initialized);
        super.mum();
        if (this.arqu) {
            this.nkd();
        }
    }

    @Override
    protected int aaa(SFDimension sFDimension, int n) {
        return 0;
    }

    protected void nho() {
    }

    protected void nhp() {
    }

    private static final Map njg() {
        HashMap<hry, nhl> hashMap = new HashMap<hry, nhl>();
        hashMap.put(hry.aocp, nfb.brjd);
        hashMap.put(hry.aocq, nfb.brjd);
        hashMap.put(hry.aocr, nfb.brjd);
        hashMap.put(hry.aocs, nfb.brjd);
        hashMap.put(hry.aoct, nfb.brjd);
        hashMap.put(hry.aocu, nfb.brjd);
        hashMap.put(hry.aocx, nfb.brje);
        hashMap.put(hry.aocy, nfb.brjf);
        hashMap.put(hry.aocz, nfb.brjg);
        hashMap.put(hry.aoda, nfb.brjh);
        hashMap.put(hry.aodb, nfb.brji);
        hashMap.put(hry.aodc, nfb.brjj);
        hashMap.put(hry.aodd, nfb.brjk);
        hashMap.put(hry.aode, nfb.brjl);
        hashMap.put(hry.aodf, nfb.brjm);
        hashMap.put(hry.aodg, nfb.brjn);
        hashMap.put(hry.aodh, nfb.brjo);
        hashMap.put(hry.aodi, nfb.brjp);
        hashMap.put(hry.aodm, nfb.brjq);
        hashMap.put(hry.aodn, nfb.brjr);
        hashMap.put(hry.aodo, nfb.brjs);
        hashMap.put(hry.aodp, nfb.brjt);
        hashMap.put(hry.aodq, nfb.brju);
        hashMap.put(hry.aodr, nfb.brjv);
        hashMap.put(hry.aods, nfb.brjw);
        hashMap.put(hry.aodt, nfb.brjx);
        hashMap.put(hry.aodu, nfb.brjy);
        hashMap.put(hry.aodv, nfb.brjz);
        hashMap.put(hry.aodw, nfb.brka);
        hashMap.put(hry.aodx, nfb.brkb);
        hashMap.put(hry.aody, nfb.brkc);
        hashMap.put(hry.aodz, nfb.brkd);
        hashMap.put(hry.aoea, nfb.brke);
        hashMap.put(hry.aoeb, nfb.brkf);
        hashMap.put(hry.crkg, nfb.cxsw);
        hashMap.put(hry.crkh, nfb.cxsx);
        hashMap.put(hry.aodc, nfb.brjj);
        return hashMap;
    }

    protected void njh() {
        SFVector3 sFVector3;
        this.arrc = this.ovk();
        SFVector2 sFVector2 = this.aas(this.arrc);
        this.arrb = sFVector3 = new SFVector3(sFVector2.x, 0.0f, sFVector2.y);
    }

    public void acv(SFPoint sFPoint) {
        this.ctvj = sFPoint;
        this.ctvk = "";
        this.ctvl = -1;
        this.nkh();
    }

    public void aaa(int n, String string, SFVector3 sFVector3, SFPoint sFPoint) {
        this.ctvj = sFPoint;
        this.ctvk = string == null ? "" : string;
        this.ctvl = n;
        this.ctvm = sFVector3;
        this.ngh();
    }

    public void ngh() {
        SFRectangle sFRectangle = this.ovw();
        if (this.arrc == null && this.ctvj == null) {
            return;
        }
        if (this.ctvj != null) {
            sFRectangle.setLocation(this.ctvj);
        } else {
            sFRectangle.setLocation(this.arrc);
            sFRectangle = this.axfv.ozp().aaa((SFComponent)this, sFRectangle);
        }
        this.arra = new igy(this.njo(), null, sFRectangle.getLocation().newSubtracted(new SFPoint(150, 0)), new SFSize(300, 20), new nly(this.ctvk), this.arqk, this.njo().awzq);
        this.axfv.aaa("annotation edit modality", (SFComponent)this.arra);
        this.arra.owt();
        this.bcl(true);
    }

    private void bcl(boolean bl) {
        this.arra.oux().aaa(bl, this.arql);
        this.arrd.bew(bl);
    }

    void nji() {
        assert (this.arra != null);
        this.ngx();
        this.ngw();
    }

    void ngv() {
        assert (this.arra != null);
        this.bcl(false);
        this.arrc = null;
        this.arrb = null;
        this.arra = null;
        this.ctvj = null;
        this.ctvk = "";
        this.ctvl = -1;
        this.ctvm = null;
    }

    private void ngx() {
        String string = this.arra.mzq().replace('\"', '\'').trim();
        if (string.equals("")) {
            return;
        }
        if (this.ctvl >= 0 && this.ctvm != null) {
            if (string.equals(this.ctvk)) {
                return;
            }
            ruj.ada(this.ctvl, false);
            this.njo().mfz().aad("annotation_add_at_position \"" + string + "\" " + this.ctvm.toString(), null, "");
            this.njo().mfz().aad("annotation_remove " + this.ctvl, null, "");
            return;
        }
        if (this.arre) {
            this.njo().mfz().aad("annotation_add_at_position \"" + string + "\" " + this.arrb.toString(), null, "");
        } else {
            this.njo().mfz().aad("annotation_add \"" + string + "\"", null, "");
        }
    }

    private void ngw() {
        assert (this.arra != null);
        this.axfv.aav(this.arra);
        assert (this.arra == null);
    }

    private void njj() {
        if (this.arsc != null && !this.arsc.isEmpty()) {
            Iterator iterator = this.arsc.iterator();
            while (iterator.hasNext()) {
                SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.njp().bcar.btqa.atl(2571);
                sFGuiMarkerRequestMessage.bfa(net.bpct);
                sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.DELETE;
                sFGuiMarkerRequestMessage.lkt = (SFGUID)iterator.next();
                this.njp().bcar.btqb.aah(sFGuiMarkerRequestMessage);
                iterator.remove();
            }
        }
    }

    public final void ajb(List list) {
        this.ado(list);
    }

    protected void ado(List list) {
        this.njj();
        SFPoint sFPoint = this.ovk();
        assert (this.own());
        Object object = this.aas(sFPoint);
        SFVector3 sFVector3 = new SFVector3(((SFVector2)object).x, 0.0f, ((SFVector2)object).y);
        object = SFDarkfallConfig.ajg(sFVector3);
        Object object2 = SFGamelogicInfo.aai((ngk)object);
        nly nly2 = new nly(((nkl)object2).getDisplayName());
        list.add(new kdu(this.njo().axbn, nfb.brjb.aad(nly2).fjh()));
        list.add(new kdu(this.njo().axba, this.anq(sFVector3)));
        object2 = this.njp().aofz.obb();
        ((SFVector3)object2).y = sFVector3.y;
        float f = sFVector3.distanceLength((SFVector3)object2);
        Object object3 = new nlk(f);
        object3 = nfb.brjc.aad(new nlg[]{object3});
        list.add(new kdu(this.njo().axba, ((nlg)object3).fjh()));
        this.aaa(sFVector3, (ngk)object, list);
        if (SFDarkfallConfig.dep.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
            list.add(new kdu(this.njo().axbu, nfb.brsh.aad(new nly(sFVector3.toString())).fjh()));
            object2 = SFDarkfallConfig.aag((ngk)object);
            list.add(new kdu(this.njo().axbu, nfb.brsi.aad(new nly((String)object2)).fjh()));
        }
        for (huc huc2 : this.arqe.keySet()) {
            Object object5;
            Object object6;
            Object object7;
            SFPoint sFPoint2;
            object3 = (isg)this.arqe.get(huc2);
            if (!((SFComponent)object3).abl(sFPoint2 = ((SFComponent)object3).aaa((SFComponent)this, sFPoint))) continue;
            list.add(new kdu(this.njo().axba, "\r\n"));
            if (huc2.fzy() != null && (object7 = huc2.fzy()[0]) != null) {
                object6 = SFGamelogicInfo.ajs((SFVector3)object7);
                object5 = (SFGuiMarkerRequestMessage)this.njp().bcar.btqa.atl(2571);
                ((SFMessageBase)object5).bfa(net.bpct);
                ((SFGuiMarkerRequestMessage)object5).ahxr = SFGuiMarkerRequestMessage$OPERATION.CREATE;
                ((SFGuiMarkerRequestMessage)object5).lkt = new SFGUID(huc2.aonm.getNodeID(), huc2.aonm.getObjectSpaceGUID(), huc2.aonm.getObjectGUID() + 1);
                ((SFGuiMarkerRequestMessage)object5).ahxs = new nly(nfb.brsg.aad(new nly((String)object6)).fjh());
                ((SFGuiMarkerRequestMessage)object5).ResourceType = SFResourceConstants.upr;
                ((SFGuiMarkerRequestMessage)object5).ahxt = object7;
                ((SFGuiMarkerRequestMessage)object5).Rotation = 0.0f;
                ((SFGuiMarkerRequestMessage)object5).qsc = new SFVector2(1.0f, 1.0f);
                this.arsc.add(((SFGuiMarkerRequestMessage)object5).lkt);
                this.njp().bcar.btqb.aah(object5);
            }
            if (huc2.mno() != null) {
                object7 = new nmc(nfb.brrp.fjh());
                object6 = null;
                for (object5 = huc2.aonn; object6 == null && object5 != null; object5 = ((hry)object5).mjo()) {
                    object6 = (nhi)arsb.get(object5);
                }
                if (object6 != null) {
                    object7 = ((nhi)object6).aad(new nlg[]{object7});
                }
                list.add(new kdu(this.njo().axbn, ((nlg)object7).fjh()));
                object5 = this.act(huc2.mno());
                for (String string : huc2.mno()) {
                    object7 = new nmc(" - " + string + " (" + huc2.gac() + ")" + this.cpx(string));
                    object6 = null;
                    for (hry hry2 = huc2.aonn; object6 == null && hry2 != null; hry2 = hry2.mjo()) {
                        object6 = (nhi)arsb.get(hry2);
                    }
                    if (object6 != null) {
                        object7 = ((nhi)object6).aad(new nlg[]{object7});
                    }
                    list.add(new kdu(this.njo().axbn, ((nlg)object7).fjh()));
                    this.aaa(string, (Set)object5, list);
                }
                if (!object5.isEmpty()) {
                    this.aaa(nfb.cyfq.fjh(), irm.abo((Collection)object5), this.njo().axba, list);
                }
            } else {
                object7 = new nmc(huc2.mnu());
                object6 = null;
                for (object5 = huc2.aonn; object6 == null && object5 != null; object5 = ((hry)object5).mjo()) {
                    object6 = (nhi)arsb.get(object5);
                }
                if (object6 != null) {
                    object7 = ((nhi)object6).aad(new nlg[]{object7});
                }
                list.add(new kdu(this.njo().axbn, ((nlg)object7).fjh()));
                if (huc2.mnw() != null) {
                    object7 = new nmc(nfb.brsf.aad(huc2.mnw()).fjh());
                    list.add(new kdu(this.njo().axbn, ((nlg)object7).fjh()));
                }
                this.aaa(huc2, list);
                this.aab(huc2, list);
            }
            if (huc2.mnn() != null) {
                for (nlg nlg2 : huc2.mnn()) {
                    if (nlg2 == null) continue;
                    list.add(new kdu(this.njo().axba, nlg2.fjh()));
                }
            }
            object7 = huc2.mnr();
            sFVector3 = new SFVector3(((SFVector2)object7).x, 0.0f, ((SFVector2)object7).y);
            list.add(new kdu(this.njo().axba, this.anq(sFVector3)));
            object6 = this.njp().aofz.obb();
            ((SFVector3)object6).y = sFVector3.y;
            float f2 = sFVector3.distanceLength((SFVector3)object6);
            nlk nlk2 = new nlk(f2);
            nlg object42 = nfb.brjc.aad(nlk2);
            list.add(new kdu(this.njo().axba, object42.fjh()));
            if (!irm.aaa(huc2, irm.wgc())) continue;
            list.add(new kdu(this.njo().axbd, nfb.cllw.fjh()));
        }
    }

    private Set act(String[] stringArray) {
        HashSet<Integer> hashSet = null;
        int n2 = 0;
        sfv sfv2 = this.njp().crkk;
        if (sfv2 != null && stringArray != null) {
            for (String string : stringArray) {
                Set set2 = irm.ajc(sfv2.cqs(string));
                if (set2.isEmpty()) continue;
                ++n2;
                if (hashSet == null) {
                    hashSet = new HashSet<Integer>(set2);
                    continue;
                }
                hashSet.retainAll(set2);
            }
        }
        if (hashSet == null || n2 < 2) {
            return new HashSet();
        }
        hashSet.removeIf(n -> sfv.fqb(n));
        return hashSet;
    }

    private static Set ajc(List list) {
        HashSet hashSet = new HashSet();
        for (sfx sfx2 : list) {
            hashSet.addAll(sfx2.cvii);
        }
        return hashSet;
    }

    private static List abo(Collection collection) {
        TreeSet<String> treeSet = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
        for (Integer n : collection) {
            treeSet.add(sfv.fqa(n));
        }
        return new ArrayList(treeSet);
    }

    private String cpx(String string) {
        sfv sfv2 = this.njp().crkk;
        if (sfv2 == null) {
            return "";
        }
        int n = 0;
        for (sfx sfx2 : sfv2.cqs(string)) {
            n += sfx2.cvif;
        }
        if (n <= 0) {
            return "";
        }
        return "   " + (n == 1 ? nfb.cyfp.fjh() : nfb.cyfo.aad(new nly(String.valueOf(n))).fjh());
    }

    private void aaa(String string, Set set2, List list) {
        sfv sfv2 = this.njp().crkk;
        if (sfv2 == null) {
            return;
        }
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        ArrayList<Integer> arrayList2 = new ArrayList<Integer>();
        for (Integer n : irm.ajc(sfv2.cqs(string))) {
            if (sfv.fqb(n)) {
                arrayList2.add(n);
                continue;
            }
            if (set2.contains(n)) continue;
            arrayList.add(n);
        }
        if (!arrayList.isEmpty()) {
            this.aaa("", irm.abo(arrayList), this.njo().axba, list);
        }
        if (!arrayList2.isEmpty()) {
            this.aaa("", irm.abo(arrayList2), this.njo().axbd, list);
        }
    }

    private void aaa(String string, List list, kdv kdv2, List list2) {
        String string2 = "     ";
        String string3 = string2 + (String)(string.isEmpty() ? "" : string + " ");
        StringBuilder stringBuilder = new StringBuilder(string3);
        String string4 = string2 + (string.isEmpty() ? "" : " ".repeat(string.length() + 1));
        boolean bl = true;
        for (int i = 0; i < list.size(); ++i) {
            String string5 = (String)list.get(i) + (i < list.size() - 1 ? "," : "");
            if (!bl && stringBuilder.length() + 1 + string5.length() > 50 + string2.length()) {
                list2.add(new kdu(kdv2, stringBuilder.toString()));
                stringBuilder = new StringBuilder(string4);
                bl = true;
            }
            stringBuilder.append(bl ? "" : " ").append(string5);
            bl = false;
        }
        if (!bl) {
            list2.add(new kdu(kdv2, stringBuilder.toString()));
        }
    }

    private void yfy() {
        sfv sfv2 = this.njp().crkk;
        if (sfv2 == null) {
            return;
        }
        for (huc huc2 : this.arqe.keySet()) {
            isg isg2;
            if (huc2.mno() == null || !(isg2 = (isg)this.arqe.get(huc2)).abl(isg2.aaa((SFComponent)this, this.arrc))) continue;
            for (String string : huc2.mno()) {
                for (sfx sfx2 : sfv2.cqs(string)) {
                    this.arqy.add(nfb.cyfr.aad(new nly(sfx2.displayName())).fjh());
                    this.arqz.add(new sau(this, sfx2));
                }
            }
        }
    }

    private void njk() {
        this.yfy();
        for (huc huc2 : this.arqe.keySet()) {
            SFPoint sFPoint;
            isg isg2;
            if (!huc2.aonk || !(isg2 = (isg)this.arqe.get(huc2)).abl(sFPoint = isg2.aaa((SFComponent)this, this.arrc))) continue;
            nlg nlg2 = huc2.mnl();
            nhi nhi2 = null;
            for (hry hry2 = huc2.aonn; nhi2 == null && hry2 != null; hry2 = hry2.mjo()) {
                nhi2 = (nhi)arsb.get(hry2);
            }
            if (nhi2 != null) {
                nlg2 = nhi2.aad(nlg2);
            }
            this.arqy.add(0, nfb.brse.aad(nlg2).fjh());
            this.arqz.add(0, new sav(this, huc2));
        }
    }

    void czm(int n) {
        ruj.ada(n, false);
        this.njo().mfz().aad("annotation_remove " + n, null, "");
    }

    protected float yfz() {
        return Float.MAX_VALUE;
    }

    protected void nhq() {
        this.aak(this.nkc());
    }

    protected void njl() {
        this.njx();
    }

    protected void njm() {
        this.njt();
        this.njq();
    }

    protected void njn() {
        this.nkb();
        this.nkd();
        this.njz();
        this.ygc();
    }

    protected final void bcq(boolean bl) {
        bl = true;
        if (bl == this.arqs) {
            return;
        }
        this.arqs = bl;
        this.njl();
    }

    protected final SFGuiDarkfall njo() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall njp() {
        return this.njo().mfz();
    }

    private String anq(SFVector3 sFVector3) {
        boolean bl = false;
        npu npu2 = (npu)this.arqi.btz("AdvancedCoordinates");
        if (npu2 != null) {
            bl = npu2.sse();
        }
        return bl ? new nlj(sFVector3).fjh() : new smu(sFVector3).fjh();
    }

    private void njq() {
        for (String string : arqc) {
            npu npu2 = (npu)this.arqi.btz(string);
            if (npu2 == null) continue;
            boolean bl = npu2.sse();
            if (string.equals("OverlaysTileRating")) {
                if (this.arqv == bl) continue;
                this.arqv = bl;
                if (this.arqv) {
                    this.bco(true);
                    this.cbi("OverlaysClanRegions");
                    this.cbi("OverlaysPolitical");
                    continue;
                }
                this.nis();
                continue;
            }
            if (string.equals("OverlaysClanRegions")) {
                if (this.arrx == bl) continue;
                this.arrx = bl;
                if (this.arrx) {
                    this.niy();
                    this.cbi("OverlaysTileRating");
                    this.cbi("OverlaysPolitical");
                    continue;
                }
                this.niz();
                continue;
            }
            if (string.equals("OverlaysPolitical")) {
                if (this.cdrl == bl) continue;
                this.cdrl = bl;
                if (this.cdrl) {
                    this.usi();
                    this.cbi("OverlaysTileRating");
                    this.cbi("OverlaysClanRegions");
                    continue;
                }
                this.usj();
                continue;
            }
            if (!string.equals("OverlaysRoads") || this.ctua == bl) continue;
            this.ctua = bl;
            if (this.ctua) {
                this.yfe();
                continue;
            }
            this.yff();
        }
    }

    private void cbi(String string) {
        npu npu2 = (npu)this.arqi.btz(string);
        if (npu2 != null && npu2.sse()) {
            npu2.bqe(false);
        }
    }

    private void njr() {
        for (isa isa2 : this.arqj.values()) {
            isa2.ovy();
        }
    }

    private Set njs() {
        return new HashSet(this.njp().aogj.olo());
    }

    void njt() {
        Object object;
        this.ctts = this.yfz();
        Set set2 = this.njs();
        Iterator<Object> iterator = set2.iterator();
        while (iterator.hasNext()) {
            huc object22 = (huc)iterator.next();
            if (!this.aaa(object22, this.nju())) continue;
            iterator.remove();
        }
        iterator = this.arqe.keySet().iterator();
        while (iterator.hasNext()) {
            huc huc2 = (huc)iterator.next();
            if (set2.contains(huc2)) continue;
            object = (isg)this.arqe.get(huc2);
            ((SFComponent)object).ous();
            iterator.remove();
        }
        for (huc huc3 : set2) {
            object = (isg)this.arqe.get(huc3);
            if (object != null) continue;
            object = new isg(this.njo(), null, huc3, this.arqs);
            this.aal((SFComponent)object);
            this.arqe.put(huc3, object);
        }
        for (Map.Entry entry : this.arqe.entrySet()) {
            object = (huc)entry.getKey();
            SFDocumentOptionsMap$MarkerDisplayStyle sFDocumentOptionsMap$MarkerDisplayStyle = this.aao((huc)object);
            isg isg2 = (isg)entry.getValue();
            isg2.bcr(this.aaa((huc)object, sFDocumentOptionsMap$MarkerDisplayStyle));
        }
        this.uvf();
        this.yfr();
        this.yfs();
        this.ygc();
    }

    protected boolean yga() {
        return false;
    }

    protected final Collection ygb() {
        return this.arqe.values();
    }

    final void ygc() {
        this.ygd();
    }

    protected void ygd() {
    }

    private boolean aaa(huc huc2, SFVector2 sFVector2) {
        if (!this.anp(huc2.getWorldPosition())) {
            return true;
        }
        if (irm.aan(huc2)) {
            return true;
        }
        if (huc2.aonk && ruj.flg(huc2.aonl)) {
            return true;
        }
        if (huc2.aonn.aac(hry.aodf) && this.aao(huc2) != SFDocumentOptionsMap$MarkerDisplayStyle.None) {
            return false;
        }
        Boolean bl = (Boolean)this.arsg.get(huc2.aonm);
        if (bl != null && !bl.booleanValue()) {
            return true;
        }
        if (this.aam(huc2)) {
            return true;
        }
        if (this.aap(huc2)) {
            return false;
        }
        float f = sFVector2.distanceLength(huc2.mnr());
        if (f > this.yfz()) {
            return true;
        }
        if (SFGamelogicInfo.sby().adz(huc2.aonn.Type, SFResourceConstants.upg) && (double)f > this.arsf) {
            return true;
        }
        if (this.aao(huc2) == SFDocumentOptionsMap$MarkerDisplayStyle.None) {
            return true;
        }
        return this.aai(huc2);
    }

    private static boolean aan(huc huc2) {
        if (huc2 == null) {
            return false;
        }
        hry hry2 = huc2.aonn;
        if (hry2 != null && (hry2.aac(hry.aodf) || hry2.aac(hry.aodg) || hry2.aac(hry.aodm) || hry2.aac(hry.aodr) || hry2.aac(hry.aodd))) {
            return false;
        }
        return rep.alh(huc2.getWorldPosition());
    }

    final void aac(IObserverForMarkers$Type iObserverForMarkers$Type, huc huc2) {
        this.cdsn = true;
        if (!this.ctui.isEmpty() && this.aaf(huc2)) {
            this.ctuk = true;
        }
        switch (iObserverForMarkers$Type) {
            case Created: {
                if (this.arqe.get(huc2) != null) {
                    this.aac(IObserverForMarkers$Type.Updated, huc2);
                    return;
                }
                SFDocumentOptionsMap$MarkerDisplayStyle sFDocumentOptionsMap$MarkerDisplayStyle = this.aao(huc2);
                if (sFDocumentOptionsMap$MarkerDisplayStyle == SFDocumentOptionsMap$MarkerDisplayStyle.None && !this.aap(huc2) || this.aai(huc2) || this.aaa(huc2, this.nju())) break;
                isg isg2 = new isg(this.njo(), null, huc2, this.arqs);
                this.aal(isg2);
                this.arqe.put(huc2, isg2);
                isg2.bcr(this.aaa(huc2, sFDocumentOptionsMap$MarkerDisplayStyle));
                break;
            }
            case Deleted: {
                isg isg3 = (isg)this.arqe.remove(huc2);
                if (isg3 == null) break;
                isg3.ous();
                break;
            }
            case Updated: {
                SFDocumentOptionsMap$MarkerDisplayStyle sFDocumentOptionsMap$MarkerDisplayStyle = this.aao(huc2);
                isg isg4 = (isg)this.arqe.get(huc2);
                if (isg4 == null) {
                    if ((sFDocumentOptionsMap$MarkerDisplayStyle != SFDocumentOptionsMap$MarkerDisplayStyle.None || this.aap(huc2)) && !this.aaa(huc2, this.nju())) {
                        this.aac(IObserverForMarkers$Type.Created, huc2);
                    }
                    return;
                }
                isg4.bcr(this.aaa(huc2, sFDocumentOptionsMap$MarkerDisplayStyle));
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        this.uvf();
        if (irm.aah(huc2) || irm.aaa(huc2, irm.usg())) {
            this.yfr();
        }
        if (irm.aaj(huc2) || irm.aak(huc2)) {
            this.yfs();
        }
        this.ygc();
    }

    private SFVector2 nju() {
        SFVector3 sFVector3 = this.njp().aofz.obb();
        return new SFVector2(sFVector3.x, sFVector3.z);
    }

    private static boolean aao(float f, float f2, float f3) {
        return f2 <= f && f <= f3 || f3 <= f && f <= f2;
    }

    private SFDocumentOptionsMap$MarkerDisplayStyle aao(huc huc2) {
        if (huc2 != null && rpn.bwz(huc2.aonm)) {
            return (SFDocumentOptionsMap$MarkerDisplayStyle)this.arqi.ayz("MarkersChaosstone").sss();
        }
        return this.aad(huc2.aonn);
    }

    private SFDocumentOptionsMap$MarkerDisplayStyle aad(SFGuiItemClass sFGuiItemClass) {
        if (this instanceof isb && sFGuiItemClass.Type == SFResourceConstants.cebq) {
            return SFDocumentOptionsMap$MarkerDisplayStyle.None;
        }
        for (irz irz2 : arqb) {
            if (!sFGuiItemClass.aab(irz2.artc)) continue;
            if (irz2.artc == hry.aocx) {
                return this instanceof isb ? SFDocumentOptionsMap$MarkerDisplayStyle.None : SFDocumentOptionsMap$MarkerDisplayStyle.IconAndLabel;
            }
            return (SFDocumentOptionsMap$MarkerDisplayStyle)this.arqi.ayz(irz2.artb).sss();
        }
        assert (false);
        return null;
    }

    private boolean aap(huc huc2) {
        if (this instanceof isb) {
            return false;
        }
        if (this.ctvo.length() == 0) {
            return false;
        }
        Boolean bl = (Boolean)this.arsg.get(huc2.aonm);
        if (bl == null) {
            bl = huc2.azd(this.ctvo);
            this.arsg.put(huc2.aonm, bl);
        }
        return bl;
    }

    void njv() {
        String string = this.njo().ante.nig();
        if (string == null || this instanceof isb) {
            string = "";
        }
        this.arse = string;
        this.ctvo = string.trim().toLowerCase();
        this.arsf = this.njo().ante.nih();
        this.bbk(this.arse);
        this.bbg(this.arse);
        this.njw();
    }

    private void bbg(String string) {
        if (!this.niv()) {
            return;
        }
        String string2 = string == null ? "" : string.trim();
        ngk ngk2 = irm.bbh(string2);
        Set set2 = irm.bbi(string2);
        this.aas(set2);
        if (this instanceof ise) {
            this.aaa(ngk2, set2);
        }
    }

    private static ngk bbh(String string) {
        if (string.length() < 2) {
            return null;
        }
        try {
            String string2 = string.toUpperCase();
            ngk ngk2 = SFDarkfallConfig.bqq(string2);
            if (ngk2 == null) {
                return null;
            }
            int n = ngk2.qdd();
            if (n < 1 || n > SFDarkfallConfig.bpkf.H) {
                return null;
            }
            int n2 = ngk2.qdc();
            if (n2 < 0 || n2 >= SFDarkfallConfig.bpkf.W) {
                return null;
            }
            ngk ngk3 = new ngk(n2, n - 1);
            String string3 = SFDarkfallConfig.aag(ngk3);
            if ("out_of_bounds".equals(string3)) {
                return null;
            }
            String string4 = SFDarkfallConfig.bqaz[n2];
            if (!string2.startsWith(string4.toUpperCase())) {
                return null;
            }
            return ngk3;
        }
        catch (RuntimeException runtimeException) {
            return null;
        }
    }

    private static Set bbi(String string) {
        Map map2;
        HashSet<ngk> hashSet = new HashSet<ngk>();
        if (string.length() == 0) {
            return hashSet;
        }
        String string2 = string.toLowerCase();
        ngk ngk2 = irm.bbh(string);
        if (ngk2 != null) {
            hashSet.add(ngk2);
        }
        if ((map2 = SFGamelogicInfo.sdw()) == null) {
            return hashSet;
        }
        for (Map.Entry entry : map2.entrySet()) {
            ngk ngk3;
            String string3 = (String)entry.getValue();
            if (string3 == null || !string3.toLowerCase().contains(string2) || (ngk3 = irm.bbj((String)entry.getKey())) == null) continue;
            hashSet.add(ngk3);
        }
        return hashSet;
    }

    private static ngk bbj(String string) {
        if (string == null || string.length() < 2) {
            return null;
        }
        return irm.bbh(string.toUpperCase());
    }

    private void aas(Set set2) {
        if (!this.niv()) {
            return;
        }
        for (int i = 0; i < irm.arrf.W; ++i) {
            for (int j = 0; j < irm.arrf.H; ++j) {
                if (this.arrh[i][j] == null) continue;
                ngk ngk2 = new ngk(i, j);
                boolean bl = set2 != null && set2.contains(ngk2);
                this.arrh[i][j].abw(bl ? arrj : arrk);
            }
        }
    }

    private void aaa(ngk ngk2, Set set2) {
        if (set2 == null || set2.isEmpty()) {
            return;
        }
        try {
            SFVector2 sFVector2;
            if (ngk2 != null) {
                sFVector2 = irm.aac(ngk2);
            } else if (set2.size() == 1) {
                sFVector2 = irm.aac((ngk)set2.iterator().next());
            } else {
                return;
            }
            for (kay kay2 = this.ovj(); kay2 != null; kay2 = kay2.ovj()) {
                if (!(kay2 instanceof irh)) continue;
                ((irh)kay2).aaj(sFVector2);
                return;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static SFVector2 aac(ngk ngk2) {
        SFVector3 sFVector3 = SFDarkfallConfig.aae(ngk2);
        float f = SFDarkfallConfig.bpkg.x * 0.5f;
        float f2 = SFDarkfallConfig.bpkg.z * 0.5f;
        return new SFVector2(sFVector3.x + f, sFVector3.z - f2);
    }

    private void bbk(String string) {
        string = string.trim().toLowerCase();
        Set set2 = this.njs();
        this.arsg = new HashMap();
        for (huc huc2 : set2) {
            if (string.equals("")) {
                this.arsg.put(huc2.aonm, true);
                continue;
            }
            boolean bl = huc2.azd(string);
            this.arsg.put(huc2.aonm, bl);
        }
    }

    void njw() {
        this.nka();
        this.njy();
    }

    private void njx() {
        for (Map.Entry entry : this.arqe.entrySet()) {
            ((isg)entry.getValue()).nkn();
        }
    }

    private void njy() {
        for (Map.Entry entry : this.arqe.entrySet()) {
            ((isg)entry.getValue()).nko();
        }
    }

    private void njz() {
        for (Map.Entry entry : this.arqe.entrySet()) {
            ((isg)entry.getValue()).nkp();
        }
    }

    private void nka() {
        this.njm();
    }

    private void nkb() {
        SFSize sFSize = this.nkf();
        SFVector2 sFVector2 = this.wbr();
        for (isa isa2 : nle.aaa(this.oxp(), isa.class)) {
            isa2.aaj(isa2.artd.X * sFSize.W, isa2.artd.Y * sFSize.H, sFSize.W, sFSize.H);
            isa2.abi(sFVector2.x, sFVector2.y);
        }
        if (this.arqv) {
            this.nix();
        }
        if (this.arrx) {
            this.nja();
        }
        if (this.cdrl) {
            this.uss();
        }
        this.yfo();
        if (this.ctub) {
            this.yfi();
        }
        if (this.niv()) {
            this.niw();
        }
        this.yfk();
    }

    private SFSize nkc() {
        SFSize sFSize = this.nkf();
        return new SFSize(sFSize.W * this.arqt.pbg(), sFSize.H * this.arqt.getRowCount());
    }

    private void nkd() {
        SFRectangle sFRectangle = this.ows();
        this.yfu();
        this.yfv();
        this.yfw();
        this.aaa(sFRectangle, this.arqt);
        this.aad(sFRectangle);
        this.nke();
    }

    private void aaa(SFRectangle sFRectangle, ndc ndc2) {
        ArrayList<isa> arrayList = null;
        for (isa isa2 : nle.aaa(this.oxp(), isa.class)) {
            if (isa2.arte == ndc2 && sFRectangle.intersects(isa2.ovv()) && isa2.ctwf == irm.aaa(this.axfv, ndc2, isa2.artd)) continue;
            if (arrayList == null) {
                arrayList = new ArrayList<isa>();
            }
            arrayList.add(isa2);
        }
        if (arrayList != null) {
            for (isa isa2 : arrayList) {
                Object v = this.arqj.remove(isa2.artd);
                assert (v == isa2);
                isa2.ous();
            }
        }
    }

    private void aad(SFRectangle sFRectangle) {
        SFSize sFSize = this.nkf();
        SFVector2 sFVector2 = this.wbr();
        int n = sFRectangle.X / sFSize.W;
        int n2 = sFRectangle.Y / sFSize.H;
        int n3 = (sFRectangle.X + sFRectangle.W) / sFSize.W;
        int n4 = (sFRectangle.Y + sFRectangle.H) / sFSize.H;
        int n5 = n2 * sFSize.W;
        for (int i = n2; i <= n4; ++i) {
            int n6 = n * sFSize.W;
            for (int j = n; j <= n3; ++j) {
                SFPoint sFPoint;
                isa isa2;
                if (sFRectangle.intersects(n6, n5, sFSize.W, sFSize.H) && (isa2 = (isa)this.arqj.get(sFPoint = new SFPoint(j, i))) == null) {
                    isa2 = new isa(this.axfv, n6, n5, sFSize, this.arqt, sFPoint, sFVector2);
                    this.aal(isa2);
                    isa2.ovy();
                    this.arqj.put(sFPoint, isa2);
                }
                n6 += sFSize.W;
            }
            n5 += sFSize.H;
        }
    }

    protected final void nke() {
        for (SFComponent sFComponent : this.oxp()) {
            if (!(sFComponent instanceof isa)) continue;
            isa isa2 = (isa)sFComponent;
            SFColorRGBA sFColorRGBA = this.aat(isa2.artd);
            if (sFColorRGBA == null) {
                sFColorRGBA = SFColorRGBA.COLORSHIFT_NEUTRAL;
            }
            isa2.abw(sFColorRGBA);
        }
    }

    protected SFColorRGBA aat(SFPoint sFPoint) {
        return null;
    }

    private SFSize nkf() {
        SFSize sFSize = ((nkh)this.arqt.ajm((int)0, (int)0)).btxx;
        return new SFSize(Math.max(1, Math.round((float)sFSize.W * this.Scale)), Math.max(1, Math.round((float)sFSize.H * this.Scale)));
    }

    private SFVector2 wbr() {
        SFSize sFSize = ((nkh)this.arqt.ajm((int)0, (int)0)).btxx;
        SFSize sFSize2 = this.nkf();
        return new SFVector2((float)sFSize2.W / (float)sFSize.W, (float)sFSize2.H / (float)sFSize.H);
    }

    protected final boolean nkg() {
        return this.arqu;
    }

    private void msh() {
        this.arqw.add(nfb.brsa.fjh());
        this.arqw.add(nfb.brsb.fjh());
        this.arqx.add(new saw(this));
        this.arqx.add(new sax(this));
    }

    public void nkh() {
        this.ngh();
        this.arre = false;
    }

    void nki() {
        this.ngh();
        this.arre = true;
    }

    private void bal(boolean bl) {
        this.njp().aogj.oln().aaa(bl, this.arqp);
        this.njp().aofz.oeu().aaa(bl, this.arqo);
        this.njp().cdri.usw().aaa(bl, this.cdta);
        this.arqi.sqw().aaa(bl, this.arqr);
        ruj.crmz.aaa(bl, this.arqr);
        this.njo().ante.ose().aaa(bl, this.arqq);
        this.axfv.axkj.rym().aaa(bl, this.cjjy);
    }

    void vta() {
        int n;
        if (qwd.isEmpty() && this.cjjx.isEmpty()) {
            return;
        }
        List list = qwd.vtc();
        int n2 = 0;
        for (n = 0; n < list.size() && n2 < 64; ++n) {
            SFVector3 sFVector3;
            cjc cjc2 = (cjc)list.get(n);
            if (cjc2 == null || (sFVector3 = cjc2.gaw()) == null) continue;
            kvo kvo2 = this.eoy(n2);
            if (kvo2 == null) break;
            SFPoint sFPoint = this.aak(new SFVector2(sFVector3.x, sFVector3.z));
            kvo2.ahl(sFPoint.X - 3, sFPoint.Y - 3);
            kvo2.bew(false);
            ++n2;
        }
        for (n = n2; n < this.cjjx.size(); ++n) {
            ((kvo)this.cjjx.get(n)).bew(true);
        }
    }

    private kvo eoy(int n) {
        if (n < this.cjjx.size()) {
            return (kvo)this.cjjx.get(n);
        }
        kvo kvo2 = new kvo(this.axfv, null, SFPoint.ZERO, new SFSize(6, 6), this.cjjw);
        kvo2.abw(cjjv);
        kvo2.bew(true);
        this.aal(kvo2);
        this.cjjx.add(kvo2);
        return kvo2;
    }

    private void vtb() {
        for (int i = 0; i < this.cjjx.size(); ++i) {
            ((kvo)this.cjjx.get(i)).ous();
        }
        this.cjjx.clear();
    }

    static {
        cdrn = irm.bgy(0.7f);
        cdro = new SFColorRGBA(0.62f, 0.62f, 0.62f, 0.3f);
        cdrp = new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.0f);
        cdrq = new SFColorRGBA(1.0f, 0.1f, 0.1f, 0.7f);
        cdrs = new SFSize(200, 36);
        cdrt = new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f);
        cdru = new SFColorRGBA(1.0f, 0.45f, 0.45f, 1.0f);
        clvk = new SFColorRGBA(1.0f, 0.92f, 0.92f, 1.0f);
        clvm = new SFColorRGBA(1.0f, 0.32f, 0.32f, 1.0f);
        clvn = new SFColorRGBA(1.0f, 0.97f, 0.97f, 1.0f);
        cdrv = new SFColorRGBA(0.75f, 0.85f, 1.0f, 1.0f);
        cdrw = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.9f);
        cdrx = new SFColorRGBA(0.04f, 0.04f, 0.05f, 0.62f);
        cdry = new SFColorRGBA(0.66f, 0.66f, 0.68f, 0.8f);
        cdrz = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.55f);
        cdsb = new float[]{0.058f};
        cdsc = new int[]{1};
        cdsd = new int[]{2};
        cdsf = new SFColorRGBA(0.02f, 0.02f, 0.04f, 0.3f);
        cdsg = new SFColorRGBA(0.3f, 1.0f, 0.65f, 0.42f);
        ctul = new SFColorRGBA(0.02f, 0.02f, 0.04f, 0.3f);
        ctum = new SFColorRGBA(1.0f, 0.2f, 0.12f, 0.55f);
        ctuy = null;
        ctuz = new String[]{"key_chest_markers.xml", "wilderness_bank_markers.xml"};
        ctva = null;
        ctvb = false;
        ctvc = new ArrayList();
        ctvd = null;
        ctvi = null;
        arsb = irm.njg();
        cjjv = new SFColorRGBA(0.95f, 0.25f, 0.2f, 0.85f);
    }
}

