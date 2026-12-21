// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Point;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFMinimapGeneratorConfig;
import spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFMinimapGeneratorWorker;
import spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFScatterToolWorker;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFPoint;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;
import spenefett.worldbuilder.SFWorldbuilderGlobals$WorldbuilderModes;
import spenefett.worldbuilder.managers.SFWorldbuilderActionManager;

public class aev
extends cgf
implements cgj {
    List bag = ner.rzj();
    private double bah = 0.7853981633974483;
    private double bai = 0.3141592653589793;
    private double baj = 0.0;
    private int bak = 0;
    private int bal = 4;
    protected boolean bam = false;
    protected boolean ban = false;
    protected boolean bao = false;
    protected boolean bap = false;
    protected boolean baq = false;
    protected boolean bar = false;
    private double bas = 0.0;
    private SFGameTime CurrentTime = null;
    private float bat = 0.2f;
    private int bau = 0;
    private boolean bav = false;
    private boolean baw = false;
    private boolean bax = false;
    private boolean bay = false;
    private boolean baz = false;
    private boolean bba = false;
    private boolean bbb = false;
    boolean aih = true;
    private final float bbc = 0.2f;
    private float bbd = 0.2f;
    private boolean bbe = true;
    private final float bbf = 750.0f;
    private boolean bbg = false;
    private boolean bbh = false;
    private boolean bbi = false;
    private boolean bbj = false;
    private float bbk = 0.0f;
    private float bbl = 0.0f;
    private float bbm = 0.0f;
    private float bbn = 0.0f;
    private float bbo = 0.0f;
    private float bbp = 10.0f;
    private boolean bbq = false;
    private SFGUID bbr = null;
    private dpv Camera = null;
    protected boolean bbs = true;
    private boolean bbt = false;
    private int bbu = 0;
    private int bbv = 0;
    protected final String[] bbw = new String[]{"Active Axis: [X] ", "Active Axis: [Y] ", "Active Axis: [Z] "};
    private int bbx = 1;
    private boolean iwx = false;
    private double iwy = 0.0;
    private static final double oqc = 0.35;
    private static final double oqg = 0.11;
    private int bby = 0;
    private int bbz = 1;
    private int bca = 2;
    private boolean piv = true;
    private float pog = 1.0f;
    private String bcb = "[SHIFT]";
    private String bcc = "[CTRL]";
    private boolean bcd = false;
    private boolean bce = true;
    private SFGUID bcf = null;
    private SFGUID bcg = null;
    private SFGUID bch = null;
    private String bci = null;
    private boolean bcj = false;
    private boolean bck = false;
    private boolean bcl = false;
    private boolean bcm = false;
    private boolean bcn = false;
    private boolean bco = false;
    private boolean bcp = false;
    private SFWorldbuilderActionManager aiq = null;
    private dvz bcq;
    private boolean bcr = false;
    private int bcs = 0;
    private int bct = 3;
    private List bcu = ner.rzj();
    private boolean bcv = false;
    private int bcw = 10;
    private int bcx = 5;
    private int bcy = 0;
    private int bcz = 4;
    private String bda = null;
    private String bdb = null;
    private String bdc = null;
    protected SFGUID bdd = null;
    protected SFGUID bde = null;
    protected SFGUID bdf = null;
    protected SFGUID bdg = null;
    protected SFGUID bdh = null;
    protected SFGUID bdi = null;
    protected boolean bdj = true;
    protected boolean bdk = true;
    protected boolean bdl = true;
    protected boolean bdm = true;
    protected boolean bdn = true;
    protected SFGUID FontGUID = null;
    private SFVector3 apq = null;
    private SFVector3 bdo = null;
    private SFVector3 bdp = null;
    private SFVector3 bdq = null;
    private String bdr = "ShaderSelected.xml";
    private final Map qsf = new HashMap();
    private String bds = "ShaderSelected.xml";
    private String bdt = "shaderselectededit.xml";
    private boolean bdu;
    private boolean bdv = true;
    private Point bdw = new Point();
    private boolean bdx;
    private SFGUID bdy;
    private SFGUID bdz;
    private SFGUID bea;
    private SFGUID beb;
    private float bec = 200.0f;
    private String bed;
    private boolean bee = false;
    private boolean bef = true;
    private SFScatterToolWorker beg;
    private SFWorldbuilderGlobals$WorldbuilderModes beh = SFWorldbuilderGlobals$WorldbuilderModes.CAMERA_CONTROL;
    private boolean bei;
    private boolean bej = false;
    private boolean bek = false;
    private Map bel = ner.rzk();
    private hhb bem = null;
    private nvh ben = null;
    private Integer beo = null;
    private Integer bep = null;
    private int beq = 0;
    private pyw ber = null;
    private String bes = null;
    private DecimalFormat bet = new DecimalFormat("###.####");
    List beu = ner.rzj();
    int bev = 0;
    public static final int qsg = 0;
    public static final int qsk = 1;
    public static final int rts = 2;
    int vnp = 0;
    SFGUID bew = null;
    private SFGUID[] bex = new SFGUID[3];
    nsk bey = null;
    boolean bez = false;
    int bfa = -1;
    boolean bfb = false;
    SFVector2 bfc = null;
    SFVector2 bfd = null;
    SFVector3 bfe = null;
    float bff = 0.0f;
    boolean bfg = true;
    private final nvi vnq = new aez(this);

    public aev() {
        this.bet.setMinimumIntegerDigits(3);
        this.bet.setMinimumFractionDigits(5);
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.Initialized = true;
            if (this.ObserverObjects != null && !this.ObserverObjects.isEmpty()) {
                this.bbr = (SFGUID)this.ObserverObjects.get(0);
                nhv.aav(1, "[SFWorldBuilderLogic]", "Got CameraGUID: " + String.valueOf(this.bbr));
            }
            pyo.uhv().aaa(this);
            this.ben = new nvh(this.MessageDelegator, this.GUID);
            this.alk();
            if (SFWorldbuilderGlobals.bvvr != null) {
                SFWorldbuilderGlobals.bvvr.aaa(new aew(this));
                SFWorldbuilderGlobals.bvvr.aaa(new aex(this));
            }
        }
    }

    public nvh ajq() {
        return this.ben;
    }

    @Override
    public void addRelation(dyr dyr2) {
        if (dyr2.getRelationType() == 1025) {
            this.bbr = dyr2.ccc();
            this.ajv();
        }
    }

    @Override
    public void setMessageDelegator(ekm ekm2) {
        this.MessageDelegator = ekm2;
    }

    public SFGUID ajr() {
        return this.bbr;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.CurrentTime = sFGameTime;
        if (this.aih) {
            this.aih = false;
            this.ajv();
            this.akj();
            this.ajs();
            this.createFont();
            this.bcq = new dvz();
            this.bcq.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.bcq);
            mfe mfe2 = (mfe)this.MessageDelegator.cfr(9);
            mfe2.blu(this.getGUID());
            mfe2.dng(1);
            mfe2.bka(this.bee);
            this.MessageDelegator.aab(mfe2);
        }
        this.alm();
        this.aln();
        if (this.beu.size() > 0) {
            if (sFGameTime.TickCount - this.bev > 1 && this.beu.size() > 0) {
                this.aay((SFGUID)this.beu.get(0));
                this.beu.remove(0);
                this.bev = sFGameTime.TickCount;
            }
            return;
        }
        if (this.vnp != 0) {
            if (sFGameTime.TickCount - this.bev <= 1) {
                return;
            }
            int n = this.vnp;
            this.vnp = 0;
            if (n == 1) {
                this.alq();
            } else if (n == 2) {
                this.alr();
            }
        }
        if (SFWorldbuilderGlobals.bvwl == SFWorldbuilderGlobals$WorldbuilderModes.PAINT_VEGETATION && this.beg == null) {
            this.ala();
        }
        if (this.bei) {
            if (this.beg != null) {
                this.MessageDelegator.aoi(this.beg.getGUID());
                this.beg = null;
            }
            this.bei = false;
        }
        if (!this.bcu.isEmpty()) {
            if (!this.bcv) {
                this.bcv = true;
            } else {
                while (!this.bcu.isEmpty()) {
                    nhv.aav(0, "spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFWorldbuilderLogic", "doTick() : Sending AsynchronousMessage at tick [" + this.CurrentTime.TickCount + "]");
                    this.MessageDelegator.abd((SFMessageBase)this.bcu.remove(0));
                }
                this.bcv = false;
            }
        }
        this.ajy();
        if (this.bdu) {
            pwx.cbru.uft();
        }
        this.aju();
        this.akm();
        this.ako();
        this.aaz(false);
        this.akp();
        this.akn();
        if (!this.bdx) {
            this.ajw();
        }
        if (SFWorldbuilderGlobals.bvwl == SFWorldbuilderGlobals$WorldbuilderModes.ATTACHPOINT_EDIT && this.bbs) {
            if (SFWorldbuilderGlobals.bvxt != null && SFWorldbuilderGlobals.bvxu != null) {
                this.aaa(sFGameTime, false);
            }
        } else if (SFWorldbuilderGlobals.zvd != null && this.bbs) {
            this.aao(sFGameTime);
        } else {
            this.aan(sFGameTime);
        }
        if (this.Camera != null) {
            this.bdo = this.apq;
            this.bdp = this.bdq;
            SFWorldbuilderGlobals.bvxf = new SFVector3(this.Camera.getPosition());
            SFWorldbuilderGlobals.bvxg = new SFVector3(this.Camera.cob());
            this.apq = new SFVector3(SFWorldbuilderGlobals.bvxf);
            this.bdq = new SFVector3(SFWorldbuilderGlobals.bvxg);
        }
        this.bcf = SFWorldbuilderGlobals.zvd;
        this.bcg = SFWorldbuilderGlobals.bvwm;
        this.bch = SFWorldbuilderGlobals.bvwn;
        this.bci = this.bda;
        if (this.bcr) {
            --this.bcs;
            if (this.bcs == 0) {
                this.bcq.bdu(SFWorldbuilderGlobals.zvd);
                this.bcr = false;
            }
        }
        if (SFWorldbuilderGlobals.zvd != null && this.bbs && this.bcq.jvv() != 1) {
            this.bcq.cfh(1);
        }
        this.alo();
        if (SFWorldbuilderGlobals.bvwl == SFWorldbuilderGlobals$WorldbuilderModes.TERRAIN_EDIT_MESH) {
            this.alp();
        }
    }

    private void ajs() {
        mev mev2 = new mev();
        mev2.blt(SFGUID.DUMMY_GUID);
        mev2.blu(SFGUID.DUMMY_GUID);
        mev2.dnb(2);
        mev2.bjr(false);
        this.MessageDelegator.aab(mev2);
        mfc mfc2 = new mfc();
        mfc2.blt(SFGUID.DUMMY_GUID);
        mfc2.blu(this.getGUID());
        mfc2.dne(512);
        mfc2.avm(0.0f);
        this.MessageDelegator.aab(mfc2);
    }

    public String ajt() {
        SFObject sFObject;
        String string = null;
        string = "[" + SFWorldbuilderGlobals.bvwl.name() + "]";
        string = string + this.bbw[this.bbx];
        if (this.bam) {
            string = string + this.bcb;
        }
        if (this.ban) {
            string = string + this.bcc;
        }
        string = string + (SFWorldbuilderGlobals.cyoi ? " | NUMPAD: SNAP TOOL" : " | numpad: rotate");
        string = string + " | MoveSpeed [" + this.bbd + "]";
        string = string + " | Step [" + this.bbd * this.pog * (this.ban ? 0.05f : 1.0f) + "] (cycle " + this.pog + "x, mod " + this.fqf() + "x)";
        if (this.bew != null && SFGUID.equal(SFWorldbuilderGlobals.zvd, this.bew) && (sFObject = ((dxg)this.MessageDelegator).aad(this.bew)) instanceof bps) {
            string = string + " | MultiSel [" + ((bps)sFObject).esm().size() + " objects]";
        }
        return string;
    }

    private void aju() {
        if (this.bau == 1 || this.bau == 3 || this.bau == 4) {
            this.ajz();
        } else if (this.bau == 2) {
            this.aka();
        }
        this.bau = 0;
    }

    private void ajv() {
        if (this.bbr != null) {
            this.Camera = (dpv)this.MessageDelegator.aad(this.bbr);
            if (this.Camera == null) {
                nhv.aav(5, this.getClass().getName(), "Could not find CameraObject !");
            } else {
                net.bbr = this.bbr;
            }
        }
    }

    private void ajw() {
        if (this.Camera != null) {
            net.bbr = this.Camera.getGUID();
            dpw dpw2 = new dpw();
            dpw2.setGUID(this.MessageDelegator.kbu());
            dpw2.setPosition(new SFVector3(this.Camera.getPosition()));
            dpw2.setRotation(this.Camera.getRotation());
            this.MessageDelegator.aaa(dpw2);
            this.bdx = true;
        }
    }

    public void aaa(hhb hhb2) {
        SFGUID sFGUID = null;
        sFGUID = net.bpfw != null ? net.bpfw : net.bpfx;
        int n = 8;
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, sFGUID);
        gsk2.setDuration(hhb2.lvs());
        gsk2.adm(hhb2.lvw());
        if (hhb2.lvu() != null) {
            gsk2.adl(hhb2.lvu());
            n |= 2;
        }
        if (hhb2.getSourceRotation() != null) {
            gsk2.setSourceRotation(hhb2.getSourceRotation());
            n |= 4;
        }
        if (hhb2.lvx() != null) {
            gsk2.setSourceObjectGUID(hhb2.lvx());
            n |= 1;
        }
        gsk2.setSpecialEffectType(hhb2.lvt());
        gsk2.setTargetObjectGUID(hhb2.jzr());
        gsk2.ctm(n);
        gsk2.ayt(true);
        this.MessageDelegator.abd(gsk2);
        this.bem = hhb2;
    }

    private void aaa(gse gse2) {
        if (this.bem == null) {
            return;
        }
        if (!this.bem.lvr()) {
            return;
        }
        if (gse2.MainObjectGUID != null) {
            mov mov2 = (mov)this.MessageDelegator.aae(2308);
            mov2.blu(this.GUID);
            mov2.ayg(true);
            mov2.bjk(true);
            mov2.bnq(true);
            mov2.setPosition(this.bem.lvw());
            mov2.setRotation(this.bem.getSourceRotation());
            SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 1.0f);
            mov2.setStartDirection(sFVector3);
            mov2.abt(1000.0f);
            mov2.aik(60.0f);
            mov2.axl(this.bem.getVelocity());
            mov2.anw((float)this.MessageDelegator.fcs().TotalTime);
            mov2.bnm(false);
            mov2.bno(false);
            mov2.aad(new SFGUID[0]);
            mov2.bnn(true);
            mov2.ahm(gse2.MainObjectGUID);
            mov2.bbw(gse2.MainObjectGUID);
            this.MessageDelegator.aaa(mov2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        int n = sFMessageBase.kor();
        switch (n) {
            case 13059: {
                this.aaa((gse)sFMessageBase);
                break;
            }
            case 2839: {
                this.aaa((ftg)sFMessageBase);
                break;
            }
            case 2838: {
                this.aaa((fth)sFMessageBase);
                break;
            }
            case 4097: {
                nhv.aav(0, this.getClass().getName(), "Got WorldbuilderControlMessage!");
                this.aab((hge)sFMessageBase);
                break;
            }
            case 11527: {
                this.aaa((fyh)sFMessageBase);
                break;
            }
            case 3330: {
                this.aaa((fhq)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fhq fhq2) {
        if (SFWorldbuilderGlobals.bvwn != null) {
            mht mht2 = (mht)this.MessageDelegator.aae(2820);
            mht2.cnf(mht.ahld);
            mht2.aaj(fhq2.laf());
            mht2.ahm(fhq2.bsf());
            mht2.blu(this.GUID);
            this.MessageDelegator.aaa(mht2);
        }
    }

    private void aaa(fyh fyh2) {
        nhv.aav(0, "SFWorldbuilderLogic", "handleLoadedObjectMessage() Got it!");
        Object object = fyh2.aink;
        if (object instanceof SFObject) {
            ((SFObject)object).setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa((SFObject)object);
        } else {
            nhv.aav(5, "SFWorldbuilderLogic", "handleLoadedObjectMessage() ObjectType [" + object.getClass().getName() + "] not supported!! Must be a child of the SFObjetc superclass");
            assert (false);
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (this.ben.aaf(sFResponseBase)) {
            return;
        }
        switch (sFResponseBase.roa()) {
            case 4866: {
                this.handleLineContainmentResponse((mrn)sFResponseBase);
                break;
            }
            case 4868: {
                this.aaa((mrq)sFResponseBase);
                break;
            }
            case 5379: {
                this.aaa((msl)sFResponseBase);
                break;
            }
            default: {
                nhv.aav(5, this.getClass().getName(), "receiveResponse() : Received unknown ResponseType = " + sFResponseBase.roa());
            }
        }
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        nhv.aav(0, "SFWorldbuilderLogic", "receiveResourceResponse() GOT ONE!");
        if (sFResourceResponseBase.rnu() == 8) {
            if (((mqi)sFResourceResponseBase).rnr() != 0) {
                nhv.aav(5, "SFWorldbuilderLogic", "receiveResourceResponse() ERROR loading Tile " + ((mqi)sFResourceResponseBase).rnq() + " !!");
                return;
            }
        } else if (sFResourceResponseBase.rnu() == 13) {
            mqm mqm2 = (mqm)sFResourceResponseBase;
            ops.byfo.aaa(mqm2.bmuh, mqm2);
            this.aco(mqm2.bmuh + 1);
            return;
        }
        super.receiveResourceResponse(sFResourceResponseBase);
    }

    private void aaa(mrq mrq2) {
        SFWorldbuilderGlobals.bvxw.add(mrq2);
        if (mrq2.kph() != 0) {
            nhv.aav(4, this.getClass().getSimpleName(), "receiveResponse() : ErrorCode for RayContainmentResponse = " + mrq2.kph());
            return;
        }
        for (int i = 0; i < mrq2.roi().length; ++i) {
            if (!mrq2.roi()[i]) continue;
            SFVector3 sFVector3 = mrq2.roj()[i];
            this.aag(sFVector3.y);
            this.bec = sFVector3.y;
        }
    }

    private SFGUID aax(SFGUID sFGUID) {
        SFGUID sFGUID2 = new SFGUID(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID(), 0);
        dxg dxg2 = ((dxg)this.MessageDelegator).kbs().beo(sFGUID2);
        for (SFObject sFObject : dxg2.kbr()) {
            bps bps2;
            if (!(sFObject instanceof bps) || !(bps2 = (bps)sFObject).aoh(sFGUID)) continue;
            return bps2.getGUID();
        }
        return null;
    }

    private void ajx() {
        bps bps2 = this.ajy();
        SFObjectSpaceManager sFObjectSpaceManager = ((dxg)this.MessageDelegator).kbs();
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
        int n = 0;
        SFVector3 sFVector32 = null;
        for (SFObject sFObject : bps2.esm()) {
            if (!(sFObject instanceof bbj)) continue;
            bbj bbj2 = (bbj)((Object)sFObject);
            sFVector3.add(bbj2.getPosition());
            ++n;
        }
        if (n > 0) {
            sFVector3.multiply(1.0f / (float)n);
        }
        if (sFVector32 == null) {
            sFVector32 = new SFVector3(0.0f, 0.0f, 0.0f);
        }
        bps2.aam(sFVector3, sFVector32);
        duw duw2 = (duw)sFObjectSpaceManager.aad(this.bcq.jvu());
        duw2.aam(sFVector3, sFVector32);
        bps2.esq();
    }

    public void aay(SFGUID sFGUID) {
        Object object;
        SFGUID sFGUID2 = this.abc(sFGUID);
        if (!sFGUID2.equals(this.ajy().getGUID())) {
            sFGUID = sFGUID2;
        }
        SFGUID sFGUID3 = SFWorldbuilderGlobals.zvd;
        bps bps2 = this.ajy();
        if (SFGUID.equal(sFGUID3, sFGUID)) {
            return;
        }
        SFObjectSpaceManager sFObjectSpaceManager = ((dxg)this.MessageDelegator).kbs();
        if (!sFGUID3.equals(bps2.getGUID())) {
            this.abb(bps2.getGUID());
        }
        pyo.uhv().uhw();
        if (!sFGUID3.equals(bps2.getGUID())) {
            object = sFObjectSpaceManager.aad(sFGUID3);
            if (object == null) {
                nhv.aav(5, this.getClass().getName(), "addObjectToMultiSelection() : Object with guid " + String.valueOf(sFGUID3) + " has been removed ");
                return;
            }
            bps2.aaa((SFObject)object);
        }
        bps2.esr();
        if (bps2.aoh(sFGUID)) {
            bps2.aoi(sFGUID);
            this.aaa(sFGUID, "ShaderDefault.xml", true);
            if (bps2.esm().size() == 1) {
                object = ((SFObject)bps2.esm().get(0)).getGUID();
                bps2.aoi((SFGUID)object);
                this.abb((SFGUID)object);
            } else {
                this.ajx();
                object = sFObjectSpaceManager.aad(sFGUID);
                if (object == null) {
                    nhv.aav(5, this.getClass().getName(), "addObjectToMultiSelection() : object with guid " + String.valueOf(sFGUID) + " is null");
                    return;
                }
                if (object instanceof duw) {
                    duw duw2 = (duw)object;
                    duw2.aam(duw2.getPosition(), duw2.getRotation().shq());
                }
            }
        } else {
            object = sFObjectSpaceManager.aad(sFGUID);
            if (object == null) {
                nhv.aav(5, this.getClass().getName(), "addObjectToMultiSelection() : object with guid  " + String.valueOf(sFGUID) + " does not exist ");
                return;
            }
            bps2.aaa((SFObject)object);
            this.ajx();
            this.aaa(bps2.getGUID(), this.bdr, false);
        }
    }

    public void ajg(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        if (this.beu.isEmpty()) {
            this.bev = this.MessageDelegator.fcs().TickCount;
        }
        this.beu.add(sFGUID);
    }

    public void bbg() {
        this.beu.clear();
        this.vnp = 0;
    }

    public void ayx(int n) {
        if (this.beu.isEmpty()) {
            if (n == 1) {
                this.alq();
            } else if (n == 2) {
                this.alr();
            }
            return;
        }
        this.vnp = n;
    }

    private void handleLineContainmentResponse(mrn mrn2) {
        Integer n = (Integer)this.bel.get(mrn2.qvs());
        if (n != null) {
            this.bel.remove(mrn2.qvs());
        }
        SFGUID[] sFGUIDArray = mrn2.ajev;
        float[] fArray = mrn2.bldl;
        if (sFGUIDArray == null) {
            nhv.aav(4, this.getClass().getName(), "Didnt hit? Result [" + mrn2.kph() + "] , GUIDs is null!");
            return;
        }
        if (sFGUIDArray.length == 0) {
            if (SFWorldbuilderGlobals.bvwl == SFWorldbuilderGlobals$WorldbuilderModes.OBJECT_CONTROL && n == 1 && !this.baq) {
                this.abb(null);
            }
            nhv.aav(4, this.getClass().getName(), "Didnt hit? Result [" + mrn2.kph() + "] , Nr OF Objects [" + sFGUIDArray.length + "]");
            return;
        }
        if (n == 5) {
            if (mrn2.aghs.length > 0 && this.bes != null) {
                String[] stringArray = this.bes.split("\n");
                for (int i = 0; i < stringArray.length; ++i) {
                    String string = stringArray[i];
                    hge hge2 = (hge)this.MessageDelegator.aap(4097, this.GUID, this.GUID);
                    hge2.cvj(1);
                    hge2.setFileName(string.toLowerCase());
                    hge2.setPosition(mrn2.aghs[0]);
                    this.aiq.receiveMessage(hge2);
                }
                this.bes = null;
            }
            return;
        }
        if (SFWorldbuilderGlobals.bvwl == SFWorldbuilderGlobals$WorldbuilderModes.PAINT_VEGETATION) {
            if (n == 3) {
                this.aab(mrn2);
            }
        } else if (SFWorldbuilderGlobals.bvwl == SFWorldbuilderGlobals$WorldbuilderModes.PAINT_OBJECT) {
            if (n == 3) {
                this.aaa(mrn2);
            }
        } else if (SFWorldbuilderGlobals.bvwl == SFWorldbuilderGlobals$WorldbuilderModes.OBJECT_CONTROL) {
            if (n == 1) {
                SFObjectSpaceManager sFObjectSpaceManager;
                SFObject sFObject;
                if (this.bar && osn.bypo != null && osn.bypo.isVisible()) {
                    if (mrn2.aghs.length > 0) {
                        SFVector3 sFVector3 = mrn2.aghs[0];
                        osn.bypo.aaa(false, sFVector3);
                    }
                    return;
                }
                SFGUID sFGUID = sFGUIDArray[0];
                if (mrn2.aghs != null && mrn2.aghs.length > 0) {
                    SFWorldbuilderGlobals.cyoj = new SFVector3(mrn2.aghs[0]);
                    SFWorldbuilderGlobals.cyok = sFGUID;
                }
                if ((sFObject = (sFObjectSpaceManager = ((dxg)this.MessageDelegator).kbs()).aad(sFGUID)) != null) {
                    if (sFObject.getObjectDescriptionFilename().toLowerCase().contains("terrain_")) {
                        if (!this.baq) {
                            this.abb(null);
                        }
                        return;
                    }
                    if (sFObject instanceof dwa || sFObject instanceof dwb) {
                        return;
                    }
                }
                if (pvh.bnt(sFGUID.getOSGUID())) {
                    return;
                }
                nhv.aav(0, this.getClass().getName(), "Recieved LineContainment Response. Hit Object: " + String.valueOf(SFWorldbuilderGlobals.zvd) + " (" + String.valueOf(sFGUIDArray[0]) + "), Distance: " + fArray[0] + ".");
                if (SFWorldbuilderGlobals.bvwt || SFWorldbuilderGlobals.bvwm != null && SFWorldbuilderGlobals.bvwm.equalsObjectSpace(sFGUID)) {
                    SFGUID sFGUID2 = SFWorldbuilderGlobals.syg();
                    boolean bl = false;
                    if (!this.baq || sFGUID2 == null) {
                        bl = this.abb(sFGUID);
                    } else if (!sFGUID.equals(sFGUID2)) {
                        this.aay(sFGUID);
                        bl = true;
                    }
                    if (bl) {
                        this.aaz(sFGUID);
                    }
                    if (bl && SFWorldbuilderGlobals.bvwd) {
                        this.bev = this.MessageDelegator.fcs().TickCount;
                        this.beu.clear();
                        SFGUID sFGUID3 = (SFGUID)SFWorldbuilderGlobals.bvyx.get(sFGUID);
                        if (sFGUID3 != null) {
                            List list = (List)SFWorldbuilderGlobals.bvyw.get(sFGUID3);
                            for (SFGUID sFGUID4 : list) {
                                if (sFGUID4.equals(sFGUID)) continue;
                                this.beu.add(sFGUID4);
                            }
                            return;
                        }
                    }
                } else {
                    nhv.aav(0, this.getClass().getName(), "Selected GUID[" + String.valueOf(sFGUID) + "] is not in active OS, or ActiveObjectSpaceGUID [" + String.valueOf(SFWorldbuilderGlobals.bvwm) + "] is null");
                }
            }
        } else {
            nhv.aav(5, this.getClass().getName(), "handleLineContainmentRsponse() Invalid worldbuilder mode ");
        }
    }

    private void aaz(SFGUID sFGUID) {
        SFObject sFObject;
        if (sFGUID == null) {
            return;
        }
        if (nvt.ysv() != null) {
            nvt.ysv().byg(sFGUID);
        }
        if ((sFObject = this.MessageDelegator.kbw().kbs().aad(sFGUID)) == null) {
            return;
        }
        if (sFObject.getObjectType() == 144 && oto.byrp != null) {
            dwu dwu2 = (dwu)sFObject;
            oto.byrp.aab(dwu2);
        }
    }

    private void aaa(mrn mrn2) {
        SFGUID sFGUID = this.bcq.jvu();
        if (SFWorldbuilderGlobals.zvd == null) {
            return;
        }
        SFVector3 sFVector3 = this.aac(mrn2);
        if (sFVector3 == null) {
            return;
        }
        if (!this.bej) {
            pyo.uhv().acy(SFWorldbuilderGlobals.zvd, this.bcq.jvu());
            this.bej = true;
        }
        if (SFWorldbuilderGlobals.zvd != null && sFGUID != null) {
            gda gda2 = (gda)this.MessageDelegator.aap(1025, this.GUID, sFGUID);
            gda2.cqj(8);
            gda2.setPosition(sFVector3);
            gda2.setRotation(new nir());
            gda2.axs(true);
            this.MessageDelegator.abc(gda2);
        }
    }

    private void aab(mrn mrn2) {
        SFVector3 sFVector3 = this.aac(mrn2);
        if (sFVector3 == null) {
            return;
        }
        if (this.beg != null) {
            this.beg.setPosition(sFVector3);
        }
    }

    private SFVector3 aac(mrn mrn2) {
        SFGUID sFGUID = null;
        SFGUID[] sFGUIDArray = mrn2.ajev;
        int n = 0;
        for (SFGUID sFGUID2 : sFGUIDArray) {
            SFObject sFObject = ((dxg)this.MessageDelegator).kbs().aad(sFGUID2);
            if (sFObject instanceof duw && sFObject.getObjectDescriptionFilename().contains("terrain_")) {
                sFGUID = sFGUID2;
                break;
            }
            ++n;
        }
        if (SFWorldbuilderGlobals.bvwl != SFWorldbuilderGlobals$WorldbuilderModes.PAINT_VEGETATION) {
            n = 0;
            float f = 1000000.0f;
            int n2 = -1;
            for (float f2 : mrn2.bldl) {
                SFGUID sFGUID3 = this.abc(sFGUIDArray[n]);
                if ((f2 < f || n2 == -1) && !sFGUID3.equals(SFWorldbuilderGlobals.zvd)) {
                    f = f2;
                    n2 = n;
                }
                ++n;
            }
            if (n2 == -1) {
                return null;
            }
            n = n2;
            sFGUID = sFGUIDArray[n2];
        }
        if (sFGUID == null) {
            nhv.aav(4, "SFWorldbuilderLogic", "processHitResponseAsVegetationPaint() Terrain not in GUID list. Size = " + mrn2.ajev.length);
            return null;
        }
        SFWorldbuilderGlobals.bvwn = sFGUID;
        if (this.beg != null) {
            this.beg.aaw(sFGUID);
        }
        SFVector3 sFVector3 = mrn2.aghs[n];
        return sFVector3;
    }

    private boolean aba(SFGUID sFGUID) {
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(sFGUID);
        if (sFObject == null) {
            return false;
        }
        return sFObject.getObjectType() != 142;
    }

    private void aab(SFGUID sFGUID) {
        if (sFGUID != null) {
            SFGUID sFGUID2 = this.aiq.acy(sFGUID, 2);
            if (sFGUID2 != null && !sFGUID2.equals(sFGUID)) {
                this.bcq.bdu(null);
                gdg gdg2 = (gdg)this.MessageDelegator.aap(1027, this.GUID, sFGUID2);
                gdg2.cqn(gdg.aiux);
                gdg2.ahm(sFGUID);
                this.bcu.add(gdg2);
                this.abb(sFGUID2);
            } else if (this.aiq.acy(sFGUID, 1) == null) {
                bps bps2 = this.ajy();
                if (bps2.getGUID().equals(sFGUID)) {
                    for (SFObject sFObject : bps2.esm()) {
                        gdg gdg3 = (gdg)this.MessageDelegator.aap(1027, this.GUID, sFObject.getGUID());
                        gdg3.cqn(gdg.aiux);
                        gdg3.ahm(sFObject.getGUID());
                        if (!this.aba(sFObject.getGUID())) continue;
                        this.bcu.add(gdg3);
                    }
                    this.bcq.bdu(null);
                    this.abb(null);
                } else {
                    this.bcq.bdu(null);
                    gdg gdg4 = (gdg)this.MessageDelegator.aap(1027, this.GUID, sFGUID);
                    gdg4.cqn(gdg.aiux);
                    gdg4.ahm(sFGUID);
                    if (this.aba(sFGUID)) {
                        this.bcu.add(gdg4);
                        this.abb(null);
                        pyo.uhv().bnw(sFGUID);
                    }
                }
            }
            pyo.uhv().bnv(sFGUID);
        } else {
            nhv.brk("Selected Object is NULL!");
        }
    }

    public bps ajy() {
        SFObject sFObject;
        if (this.aiq == null) {
            return null;
        }
        dxg dxg2 = (dxg)this.MessageDelegator;
        bps bps2 = null;
        if (this.bew != null && (sFObject = dxg2.aad(this.bew)) != null && sFObject instanceof bps) {
            bps2 = (bps)sFObject;
        }
        if (bps2 == null) {
            bps2 = this.aiq.boa(dxg2.getGUID());
            this.bew = bps2.getGUID();
            bps2.aiy(true);
        }
        return bps2;
    }

    public void aax(boolean bl) {
        this.bdr = bl ? this.bdt : this.bds;
        this.aaa(SFWorldbuilderGlobals.zvd, this.bdr, false);
    }

    public boolean abb(SFGUID sFGUID) {
        Object object;
        if (sFGUID != null) {
            object = ((dxg)this.MessageDelegator).kbs().aad(sFGUID);
            if (object == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "setSelectedObject() : Found no Object for GUID " + String.valueOf(sFGUID) + " !");
            } else if (((SFObject)object).getObjectDescriptionFilename().toLowerCase().contains("terrain_")) {
                nhv.aav(0, this.getClass().getSimpleName(), "setSelectedObject() : Not Selecting Terrain object (" + ((SFObject)object).getObjectDescriptionFilename() + ")");
                this.abb(null);
                return false;
            }
        }
        this.bdr = this.aiq.acx(sFGUID, 2) || this.aiq.acy(sFGUID, 2) != null ? this.bdt : this.bds;
        object = this.abc(sFGUID);
        SFGUID sFGUID2 = SFWorldbuilderGlobals.zvd;
        bps bps2 = this.ajy();
        if (SFGUID.equal(sFGUID2, bps2.getGUID())) {
            if (!SFGUID.equal((SFGUID)object, bps2.getGUID())) {
                pyo.uhv().uhw();
                this.aaa(bps2.getGUID(), "shaderdefault.xml", true);
                while (bps2.esm().size() > 0) {
                    bps2.aoi(((SFObject)bps2.esm().get(0)).getGUID());
                }
                bps2.esr();
            } else {
                return false;
            }
        }
        pyo.uhv().bnx(SFWorldbuilderGlobals.zvd);
        SFWorldbuilderGlobals.zvd = object;
        this.aaz((SFGUID)object);
        this.aki();
        return true;
    }

    private SFGUID abc(SFGUID sFGUID) {
        SFGUID sFGUID2 = null;
        SFGUID sFGUID3 = sFGUID;
        do {
            sFGUID2 = sFGUID3;
        } while ((sFGUID3 = this.aiq.acy(sFGUID3, 1)) != null);
        return sFGUID2;
    }

    private void ajz() {
        Point point = new Point(this.bbu, this.bbv);
        mhp mhp2 = (mhp)this.MessageDelegator.aae(2818);
        mhp2.bme(true);
        mhp2.bmf(false);
        mhp2.cnd(point.x);
        mhp2.cne(point.y);
        if (SFWorldbuilderGlobals.bvwl == SFWorldbuilderGlobals$WorldbuilderModes.PAINT_VEGETATION || SFWorldbuilderGlobals.bvwl == SFWorldbuilderGlobals$WorldbuilderModes.PAINT_OBJECT) {
            mhp2.setLength(2250.0f);
        } else {
            mhp2.setLength(750.0f);
        }
        mhp2.blu(this.GUID);
        mhp2.dpl(0);
        if (SFWorldbuilderGlobals.bvwl == SFWorldbuilderGlobals$WorldbuilderModes.PAINT_VEGETATION || SFWorldbuilderGlobals.bvwl == SFWorldbuilderGlobals$WorldbuilderModes.PAINT_OBJECT) {
            mhp2.dpn(2);
        } else {
            mhp2.dpn(1);
        }
        mhp2.dpo(1);
        mhp2.bksc = true;
        this.MessageDelegator.aaa(mhp2);
        this.bel.put(mhp2.getGUID(), this.bau);
    }

    private void aka() {
        if (SFWorldbuilderGlobals.zvd != null) {
            Point point = new Point(this.bbu, this.bbv);
            if (point.x < 0 || point.y < 0) {
                String string = "CursorPos invalid!";
                nhv.aav(5, this.getClass().getName(), "sendModifyMeshMaterialRequest() : " + string);
                return;
            }
            if (this.bdw.equals(point)) {
                return;
            }
            this.bdw = new Point(point);
            String string = SFWorldbuilderGlobals.bvwp;
            mni mni2 = (mni)this.MessageDelegator.aae(3590);
            mni2.blu(this.GUID);
            mni2.setTextureName(string);
            mni2.cnd(point.x);
            mni2.cne(point.y);
            mni2.ahm(SFWorldbuilderGlobals.zvd);
            mni2.dtm(1);
            mni2.dtl(0);
            this.MessageDelegator.aaa(mni2);
            nhv.aav(0, this.getClass().getName(), "sendModifyMeshMaterialRequest() : Sent SFModifyMeshMaterialRequest for Texture[" + string + "] at Point = " + String.valueOf(point) + ", SelectedObject = " + String.valueOf(SFWorldbuilderGlobals.zvd));
        }
    }

    private void aab(hge hge2) {
        if (hge2.lrz() == 17) {
            mlb mlb2 = (mlb)this.MessageDelegator.aae(769);
            mlb2.bim(hge2.lsb());
            mlb2.bin(hge2.bsf());
            mlb2.blu(hge2.lsb());
            mlb2.axs(this.MessageDelegator.azx(hge2.lsb()));
            this.MessageDelegator.aaa(mlb2);
            nhv.aav(0, this.getClass().getName(), "Sent REL REQQQQQQQQQQQQQQQQQQQQQ");
        } else if (this.aiq != null) {
            this.aiq.receiveMessage(hge2);
        }
    }

    private void aaa(ftg ftg2) {
        if (this.ber != null) {
            this.ban = false;
            if (!this.ber.aab(ftg2)) {
                this.MessageDelegator.aoi(this.ber.getGUID());
                this.ber = null;
            }
        }
        pwy[] pwyArray = ftg2.ldy();
        pwy pwy22 = null;
        int n = 0;
        block87: for (pwy pwy22 : pwyArray) {
            if (pwy22 == null) {
                nhv.aav(4, "spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFWorldbuilderLogic", "handleKeyInput() : Got a NULL keyEvent!");
                return;
            }
            n = pwy22.getScanCode();
            if (pwy22.ugd()) {
                switch (n) {
                    case 17: 
                    case 200: {
                        this.bay = true;
                        break;
                    }
                    case 31: 
                    case 208: {
                        this.baz = true;
                        break;
                    }
                    case 30: 
                    case 203: {
                        this.baw = true;
                        break;
                    }
                    case 32: 
                    case 205: {
                        this.bax = true;
                        break;
                    }
                    case 78: 
                    case 209: {
                        this.bba = true;
                        break;
                    }
                    case 201: {
                        this.bbb = true;
                        break;
                    }
                    case 211: {
                        if (this.ban) {
                            this.aky();
                            break;
                        }
                        this.aab(SFWorldbuilderGlobals.zvd);
                        break;
                    }
                    case 23: {
                        if (this.bbq) {
                            this.bbq = false;
                            break;
                        }
                        this.bbq = true;
                        break;
                    }
                    case 20: {
                        this.bep = this.bbu;
                        break;
                    }
                    case 19: {
                        this.beo = this.bbu;
                        this.bar = true;
                        break;
                    }
                    case 28: 
                    case 46: 
                    case 156: {
                        if (SFWorldbuilderGlobals.bvwl != SFWorldbuilderGlobals$WorldbuilderModes.CAMERA_CONTROL) {
                            nhv.brk("Camera Control Activated!");
                            this.abb(null);
                            SFWorldbuilderGlobals.bvwl = SFWorldbuilderGlobals$WorldbuilderModes.CAMERA_CONTROL;
                            break;
                        }
                        nhv.brk("Object Control Activated!");
                        SFWorldbuilderGlobals.bvwl = SFWorldbuilderGlobals$WorldbuilderModes.OBJECT_CONTROL;
                        break;
                    }
                    case 39: {
                        this.ake();
                        break;
                    }
                    case 57: {
                        if (SFWorldbuilderGlobals.bvwl == SFWorldbuilderGlobals$WorldbuilderModes.PAINT_VEGETATION) {
                            nhv.aav(0, this.getClass().getSimpleName(), "handleKeyInput() Paint stuff");
                        }
                        if (this.beg != null) {
                            this.beg.aip();
                        }
                        this.baq = true;
                        break;
                    }
                    case 25: {
                        if (this.Camera == null) break;
                        SFVector3 sFVector3 = this.Camera.getPosition();
                        SFVector3 sFVector32 = this.Camera.getRotation().shq();
                        String string = "Position: [" + sFVector3.x + "," + sFVector3.y + "," + sFVector3.z + "] Rotation: [" + sFVector32.x + "," + sFVector32.y + "," + sFVector32.z + "]  <SFVector3 X=\"" + sFVector3.x + "\" Y=\"" + sFVector3.y + "\" Z=\"" + sFVector3.z + "\"/>";
                        nhv.brk(string);
                        hga hga2 = (hga)this.MessageDelegator.aap(4125, this.GUID, net.bowf);
                        hga2.aknk = string;
                        this.MessageDelegator.abd(hga2);
                        break;
                    }
                    case 45: {
                        this.bbx = this.bby;
                        break;
                    }
                    case 21: {
                        if (this.ban) break;
                        this.bbx = this.bbz;
                        break;
                    }
                    case 44: {
                        if (this.ban) {
                            if (this.beg == null) break;
                            this.beg.aiy();
                            break;
                        }
                        this.bbx = this.bca;
                        break;
                    }
                    case 52: {
                        this.piv = !this.piv;
                        nhv.aav(2, this.getClass().getName(), "Object movement is now " + (this.piv ? "WORLD-relative" : "CAMERA-relative"));
                        break;
                    }
                    case 53: {
                        this.pog = this.pog > 0.75f ? 0.5f : (this.pog > 0.375f ? 0.25f : (this.pog > 0.175f ? 0.1f : (this.pog > 0.075f ? 0.05f : (this.pog > 0.025f ? 0.01f : 1.0f))));
                        nhv.aav(2, this.getClass().getName(), "Movement precision now " + this.pog + "x");
                        break;
                    }
                    case 26: {
                        this.asq(-this.gup());
                        break;
                    }
                    case 27: {
                        this.asq(this.gup());
                        break;
                    }
                    case 69: {
                        if (!this.bay) {
                            this.bay = true;
                            break;
                        }
                        this.bay = false;
                        break;
                    }
                    case 56: 
                    case 184: {
                        if (SFWorldbuilderGlobals.bvwl != SFWorldbuilderGlobals$WorldbuilderModes.PAINT_OBJECT) {
                            this.beh = SFWorldbuilderGlobals.bvwl;
                            if (SFWorldbuilderGlobals.bvwl == SFWorldbuilderGlobals$WorldbuilderModes.OBJECT_CONTROL) {
                                SFWorldbuilderGlobals.bvwl = SFWorldbuilderGlobals$WorldbuilderModes.PAINT_OBJECT;
                            }
                        }
                        this.bao = true;
                        break;
                    }
                    case 42: 
                    case 54: {
                        if (this.ber != null) break;
                        if (this.bfa != -1 && !this.bam) {
                            this.bfb = true;
                        }
                        this.bam = true;
                        break;
                    }
                    case 29: 
                    case 157: {
                        this.ban = true;
                        break;
                    }
                    case 16: {
                        this.bbd = 0.001f;
                        break;
                    }
                    case 2: {
                        this.bbd = 0.01f;
                        break;
                    }
                    case 3: {
                        this.bbd = 0.04f;
                        break;
                    }
                    case 4: {
                        this.bbd = 0.08f;
                        break;
                    }
                    case 5: {
                        this.bbd = 0.2f;
                        break;
                    }
                    case 6: {
                        this.bbd = 0.6f;
                        break;
                    }
                    case 7: {
                        this.bbd = 1.2f;
                        break;
                    }
                    case 8: {
                        this.bbd = 1.4f;
                        break;
                    }
                    case 9: {
                        this.bbd = 1.6f;
                        break;
                    }
                    case 10: {
                        this.bbd = 1.8000001f;
                        break;
                    }
                    case 11: {
                        this.bbd = 2.0f;
                        break;
                    }
                    case 24: {
                        this.bbd = 12.0f;
                        break;
                    }
                    case 51: {
                        this.bbe = !this.bbe;
                        nhv.aav(2, "[!]", "Super speed is now [" + this.bbe + "]");
                        break;
                    }
                    case 12: 
                    case 74: {
                        sog.yts();
                        break;
                    }
                    case 55: 
                    case 71: 
                    case 72: 
                    case 73: 
                    case 75: 
                    case 76: 
                    case 77: 
                    case 79: 
                    case 80: 
                    case 81: 
                    case 82: 
                    case 181: {
                        if (SFWorldbuilderGlobals.cyoi && sog.fsq(n)) break;
                        this.blh(n);
                        break;
                    }
                    case 59: {
                        this.bdn = !this.bdn;
                        this.akm();
                        break;
                    }
                    case 60: {
                        if (this.bdv) {
                            this.bdv = false;
                            break;
                        }
                        this.bdv = true;
                        break;
                    }
                    case 61: {
                        this.aaj(1920, 1080);
                        break;
                    }
                    case 62: {
                        this.aaj(1280, 1375);
                        break;
                    }
                    case 63: {
                        this.ali();
                        break;
                    }
                    case 64: {
                        this.akc();
                        break;
                    }
                    case 65: {
                        this.akb();
                        break;
                    }
                    case 66: {
                        this.bez = !this.bez;
                        this.bfa = -1;
                        if (this.bez) break;
                        this.bfb = false;
                        this.all();
                        break;
                    }
                    case 67: {
                        this.abq("wb_img");
                        break;
                    }
                    case 68: {
                        SFWorldbuilderGlobals.bvwl = SFWorldbuilderGlobals$WorldbuilderModes.PAINT_VEGETATION;
                        break;
                    }
                    case 87: {
                        if (this.ban) {
                            if (this.ber != null) break;
                            this.ber = new pyw();
                            this.ber.setGUID(this.MessageDelegator.kbu());
                            this.MessageDelegator.aaa(this.ber);
                            break;
                        }
                        SFWorldbuilderGlobals.bvwl = SFWorldbuilderGlobals$WorldbuilderModes.PAINT_OBJECT;
                        break;
                    }
                    case 88: {
                        if (SFWorldbuilderGlobals.bvwl == SFWorldbuilderGlobals$WorldbuilderModes.ATTACHPOINT_EDIT) {
                            if (SFWorldbuilderGlobals.bvxt == null || SFWorldbuilderGlobals.bvxu == null) break;
                            this.aaa(null, true);
                            break;
                        }
                        if (!this.ban) break;
                        this.akx();
                        break;
                    }
                    case 34: {
                        if (this.bam) break;
                        if (this.ban) {
                            this.aay(false);
                            break;
                        }
                        this.aay(true);
                        break;
                    }
                    case 41: {
                        int n2 = this.ajy().esm().size();
                        if (this.ban) {
                            this.alr();
                            nhv.aav(2, this.getClass().getName(), "Ungrouped " + n2 + " object(s).");
                            break;
                        }
                        if (n2 < 2) {
                            nhv.aav(2, this.getClass().getName(), "Nothing to group. Ctrl-click a second object first - in the world, or in the object space list, which reaches props that cannot be clicked.");
                            break;
                        }
                        this.alq();
                        nhv.aav(2, this.getClass().getName(), "Grouped " + n2 + " objects.");
                        break;
                    }
                    case 49: {
                        this.akq();
                        break;
                    }
                    case 36: {
                        if (SFWorldbuilderGlobals.bvxi) {
                            this.akd();
                            break;
                        }
                        this.akh();
                        break;
                    }
                    case 37: {
                        if (!SFWorldbuilderGlobals.bvxi) break;
                        this.alf();
                        break;
                    }
                    case 38: {
                        if (this.ban) {
                            if (!SFWorldbuilderGlobals.bvxi) break;
                            this.alg();
                            break;
                        }
                        this.bfg = !this.bfg;
                        this.aaz(true);
                        break;
                    }
                    case 35: {
                        if (!SFWorldbuilderGlobals.bvxi) break;
                        this.ald();
                        break;
                    }
                    case 18: {
                        break;
                    }
                }
            }
            if (pwy22.uge()) {
                switch (n) {
                    case 17: 
                    case 200: {
                        this.bay = true;
                        break;
                    }
                    case 31: 
                    case 208: {
                        this.baz = true;
                        break;
                    }
                    case 30: 
                    case 203: {
                        this.baw = true;
                        break;
                    }
                    case 32: 
                    case 205: {
                        this.bax = true;
                        break;
                    }
                    case 78: 
                    case 209: {
                        this.bba = true;
                        break;
                    }
                    case 201: {
                        this.bbb = true;
                        break;
                    }
                }
            }
            if (!pwy22.ugc()) continue;
            switch (n) {
                case 19: {
                    this.bar = false;
                    this.beo = null;
                    continue block87;
                }
                case 20: {
                    this.bep = null;
                    continue block87;
                }
                case 57: {
                    this.baq = false;
                    continue block87;
                }
                case 36: {
                    continue block87;
                }
                case 37: {
                    continue block87;
                }
                case 38: {
                    continue block87;
                }
                case 17: 
                case 200: {
                    this.bay = false;
                    continue block87;
                }
                case 31: 
                case 208: {
                    this.baz = false;
                    continue block87;
                }
                case 30: 
                case 203: {
                    this.baw = false;
                    continue block87;
                }
                case 32: 
                case 205: {
                    this.bax = false;
                    continue block87;
                }
                case 78: 
                case 209: {
                    this.bba = false;
                    continue block87;
                }
                case 201: {
                    this.bbb = false;
                    continue block87;
                }
                case 42: 
                case 54: {
                    this.bcp = false;
                    this.bam = false;
                    this.bfb = false;
                    continue block87;
                }
                case 29: 
                case 157: {
                    this.ban = false;
                    continue block87;
                }
                case 56: 
                case 184: {
                    SFWorldbuilderGlobals.bvwl = this.beh;
                    this.bao = false;
                    continue block87;
                }
            }
        }
    }

    private void akb() {
        SFWorldbuilderGlobals.bvyu = !SFWorldbuilderGlobals.bvyu;
    }

    private void akc() {
        this.bee = !this.bee;
        mfe mfe2 = (mfe)this.MessageDelegator.cfr(9);
        mfe2.blu(this.getGUID());
        mfe2.dng(1);
        mfe2.bka(this.bee);
        this.MessageDelegator.aab(mfe2);
    }

    private void akd() {
        SFMinimapGeneratorConfig sFMinimapGeneratorConfig = null;
        try {
            sFMinimapGeneratorConfig = pxn.ugr();
        }
        catch (acf acf2) {
            nhv.aav(5, "SFWorldbuilderLogic", "startMiniMapScreenWorker() Error Loading Minimap Generator Config. !");
            acf2.printStackTrace();
            return;
        }
        nhv.aav(0, "SFWorldbuilderLogic", "startMiniMapScreenWorker() Going to generate [" + sFMinimapGeneratorConfig.MinimapsToGenerate.length + "] minimaps!");
        SFMinimapGeneratorWorker sFMinimapGeneratorWorker = new SFMinimapGeneratorWorker();
        sFMinimapGeneratorWorker.aab(sFMinimapGeneratorConfig.MinimapsToGenerate);
        sFMinimapGeneratorWorker.aas(sFMinimapGeneratorConfig.TakeISOScreens);
        sFMinimapGeneratorWorker.aat(sFMinimapGeneratorConfig.TakeWireframScreens);
        sFMinimapGeneratorWorker.aau(sFMinimapGeneratorConfig.OnlyTerrain);
        sFMinimapGeneratorWorker.ach(sFMinimapGeneratorConfig.Size);
        sFMinimapGeneratorWorker.aav(sFMinimapGeneratorConfig.LoadNeighbours);
        sFMinimapGeneratorWorker.setGUID(this.MessageDelegator.kbu());
        sFMinimapGeneratorWorker.aaw(sFMinimapGeneratorConfig.ReplaceWaterShaders);
        this.MessageDelegator.aaa(sFMinimapGeneratorWorker);
    }

    private void ake() {
        gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.GUID, this.GUID);
        gsm2.ajtn = 2;
        this.MessageDelegator.abd(gsm2);
    }

    private void aaa(fth fth2) {
        SFObject sFObject;
        float f;
        Object object;
        float f2;
        int n = fth2.lee();
        int n2 = fth2.lec();
        int n3 = fth2.led();
        float f3 = fth2.leb();
        if (f3 != 0.0f) {
            if (SFWorldbuilderGlobals.bvwl == SFWorldbuilderGlobals$WorldbuilderModes.PAINT_VEGETATION && this.ban) {
                nhv.aav(0, this.getClass().getName(), "MouseZMove = " + f3);
                if (this.beg != null && (f2 = this.beg.getRadius() + f3 / 40.0f) > 2.0f) {
                    this.beg.setRadius(f2);
                }
            } else {
                this.bbd += -f3 / SFWorldbuilderGlobals.bvwz;
                if (this.bbd < 0.0f) {
                    this.bbd = 0.0f;
                }
            }
        }
        if ((n & 2) == 2) {
            if (this.bbs) {
                this.bdu = true;
                this.bbs = false;
                SFWorldbuilderGlobals.bbs = false;
            } else {
                this.bbs = true;
                SFWorldbuilderGlobals.bbs = true;
                this.bdu = false;
            }
        }
        if ((n2 & 1) == 1) {
            this.bav = true;
        }
        if ((n3 & 1) == 1) {
            this.bej = false;
            this.bav = false;
        }
        if (this.bav && (SFWorldbuilderGlobals.bvwl == SFWorldbuilderGlobals$WorldbuilderModes.PAINT_VEGETATION || SFWorldbuilderGlobals.bvwl == SFWorldbuilderGlobals$WorldbuilderModes.PAINT_OBJECT)) {
            this.bau = 3;
        }
        if ((n & 1) == 1 && this.bbs) {
            nhv.aav(0, "spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFWorldbuilderLogic", "handleMouseMsg() : YOOO");
            if (this.bas != 0.0 && this.bas + (double)this.bat <= this.CurrentTime.TotalTime) {
                this.bas = 0.0;
            }
            if (SFWorldbuilderGlobals.bvwl == SFWorldbuilderGlobals$WorldbuilderModes.OBJECT_CONTROL) {
                this.bau = 1;
            } else if (SFWorldbuilderGlobals.bvwl == SFWorldbuilderGlobals$WorldbuilderModes.TERRAIN_EDIT) {
                this.bau = 2;
            }
            double d = this.bas = this.CurrentTime == null ? 0.0 : this.CurrentTime.TotalTime;
        }
        if ((n2 & 1) != 0 && this.bfa != -1 && SFWorldbuilderGlobals.zvd != null) {
            pyo.uhv().acy(SFWorldbuilderGlobals.zvd, this.bcq.jvu());
            this.bau = 0;
            this.bfb = true;
        }
        if ((n3 & 1) != 0 && this.bfb) {
            this.bau = 0;
            this.bfb = false;
        }
        f2 = fth2.ldz();
        float f4 = fth2.lea();
        if (!this.bbs) {
            this.bbm += f4;
            this.bbn += f2;
        } else {
            object = pwx.cbru.ufu();
            this.bbu = ((SFPoint)object).X;
            this.bbv = ((SFPoint)object).Y;
            if ((n2 != 0 || n3 != 0 || n != 0) && this.Camera != null) {
                this.Camera.cct(((SFPoint)object).X);
                this.Camera.ccu(((SFPoint)object).Y);
            }
        }
        if (this.beo != null) {
            object = ovg.tsg();
            if (object != null) {
                f = (float)(this.bbu - this.beo) / 10.0f;
                ((ovg)object).setRadius(((ovg)object).getRadius() + f);
            }
            this.beo = this.bbu;
        }
        if (this.bep != null) {
            object = ovg.tsg();
            if (object != null) {
                f = (float)(this.bbu - this.bep) / 500.0f;
                ((ovg)object).anp(((ovg)object).jff() + f);
            }
            this.bep = this.bbu;
        }
        if (this.baq && SFWorldbuilderGlobals.zvd != null && (sFObject = ((dxg)(object = (dxg)this.MessageDelegator)).kbs().aad(SFWorldbuilderGlobals.zvd)) != null && sFObject.getObjectType() == 144) {
            dwu dwu2 = (dwu)sFObject;
            float f5 = dwu2.jzf().fus();
            dwu2.jzf().ahu(f5 += (float)(this.bbu - this.beq) / 120.0f);
            if (dwu2.jzf().getRollOffType() == 0) {
                dwu2.jzf().setMaxRadius(f5 * 4.0f);
            }
            dwu2.jzd();
            if (oto.byrp != null) {
                oto.byrp.trl();
            }
        }
        this.beq = this.bbu;
    }

    private void blh(int n) {
        switch (n) {
            case 76: {
                this.akf();
                break;
            }
            case 72: {
                this.aac(0.0);
                break;
            }
            case 73: {
                this.aac(0.7853981633974483);
                break;
            }
            case 77: {
                this.aac(1.5707963267948966);
                break;
            }
            case 81: {
                this.aac(2.356194490192345);
                break;
            }
            case 80: {
                this.aac(Math.PI);
                break;
            }
            case 79: {
                this.aac(3.9269908169872414);
                break;
            }
            case 75: {
                this.aac(4.71238898038469);
                break;
            }
            case 71: {
                this.aac(5.497787143782138);
                break;
            }
        }
    }

    private void akf() {
        SFGUID sFGUID;
        if (SFWorldbuilderGlobals.zvd != null && (sFGUID = this.bcq.jvu()) != null) {
            gda gda2 = (gda)this.MessageDelegator.aap(1025, this.GUID, sFGUID);
            gda2.cqj(32);
            gda2.cql(1);
            this.MessageDelegator.abc(gda2);
            this.bbh = false;
            this.bbg = false;
        }
    }

    private void aac(double d) {
    }

    private void aan(SFGameTime sFGameTime) {
        if (this.Camera != null) {
            float f = 0.0f;
            float f2 = 0.0f;
            float f3 = 0.0f;
            int n = 0;
            int n2 = 0;
            int n3 = 0;
            if (this.baw) {
                n2 = -1;
            } else if (this.bax) {
                n2 = 1;
            }
            if (this.baz) {
                n = -1;
            } else if (this.bay) {
                n = 1;
            }
            if (this.bba) {
                n3 = -1;
            } else if (this.bbb) {
                n3 = 1;
            }
            if (!(n == 0 && n2 == 0 && n3 == 0 || this.bbt)) {
                float f4 = this.bbd;
                f4 = this.bbe ? (f4 *= SFDarkfallConfig.bpkm) : (f4 *= SFDarkfallConfig.bpkl);
                this.bbh = true;
                f = f4 * (float)n * (float)sFGameTime.FrameTime;
                f2 = f4 * (float)n2 * (float)sFGameTime.FrameTime;
                f3 = f4 * (float)n3 * (float)sFGameTime.FrameTime;
            }
            SFVector3 sFVector3 = this.aaa(new SFVector3(this.bbm, this.bbn, this.bbo), false, false);
            if (this.bbg || this.bbh) {
                if (this.bbq) {
                    sFVector3.x = -sFVector3.x;
                }
                sFVector3.z = 0.0f;
                SFVector3 sFVector32 = this.Camera.getRotation().shq();
                sFVector32.add(sFVector3);
                sFVector32.x = nhd.aax(sFVector32.x, -1.5607964f, 1.5607964f);
                nir nir2 = new nir(sFVector32);
                this.Camera.setRotation(nir2);
                this.Camera.aal(f, f2, f3);
            }
            this.bbh = false;
            this.bbg = false;
            this.bbk = 0.0f;
            this.bbl = 0.0f;
            this.bbm = 0.0f;
            this.bbn = 0.0f;
            this.bbo = 0.0f;
            if (this.bcd) {
                this.akr();
            }
        } else {
            nhv.aav(5, this.getClass().getName(), "CameraObject is null!");
        }
    }

    private void aaa(SFGameTime sFGameTime, boolean bl) {
        Object object;
        assert (SFWorldbuilderGlobals.bvwl == SFWorldbuilderGlobals$WorldbuilderModes.ATTACHPOINT_EDIT);
        assert (SFWorldbuilderGlobals.bvxt != null);
        assert (SFWorldbuilderGlobals.bvxu != null);
        assert (SFWorldbuilderGlobals.bvxv != null);
        afk afk2 = SFWorldbuilderGlobals.bvxt;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        if (sFGameTime != null && !bl) {
            object = new SFVector3(this.Camera.jho());
            sFVector3 = this.aaa((SFVector3)object, sFGameTime);
            sFVector32 = new SFVector3(0.0f, 0.0f, 0.0f);
        } else if (bl) {
            this.bbh = true;
        }
        if (this.bbg || this.bbh) {
            Object object2;
            object = this.bcq.jvu();
            if (this.bbq) {
                this.bbm = -this.bbm;
            }
            SFVector3 sFVector33 = afk2.getRotation();
            SFVector3 sFVector34 = afk2.amy();
            if (bl) {
                sFVector33.set(new SFVector3());
                object2 = this.Camera.getPosition();
                ((SFVector3)object2).subtract(SFWorldbuilderGlobals.bvxv);
                sFVector34.set((SFVector3)object2);
            } else {
                sFVector33.add(sFVector32);
                sFVector34.add(sFVector3);
            }
            if (SFWorldbuilderGlobals.zvd != null && object != null) {
                if (afk2.amw() == 0) {
                    object2 = (mlc)this.MessageDelegator.aae(775);
                    ((mlc)object2).csq(4);
                    ((mlc)object2).abr(sFVector33);
                    ((mlc)object2).abq(sFVector34);
                    ((mlc)object2).aby(afk2.amx());
                    ((mlk)object2).bim(SFGUID.DUMMY_GUID);
                    ((mlk)object2).bin(SFGUID.DUMMY_GUID);
                    ((mlk)object2).axs(SFWorldbuilderGlobals.bvxu);
                    ((mfr)object2).blu(this.GUID);
                    ((mlc)object2).setScale(new SFVector3(1.0f, 1.0f, 1.0f));
                    this.MessageDelegator.aaa((mfr)object2);
                    nhv.aav(0, this.getClass().getName(), "doRelationModification() : modify anim2mesh. AttachpointTrans = " + String.valueOf(sFVector34) + ", rot = " + String.valueOf(sFVector33));
                } else if (afk2.amw() == 1) {
                    object2 = (mlh)this.MessageDelegator.aae(778);
                    ((mlh)object2).blzl = 384;
                    ((mlh)object2).DeltaRot = new nir(sFVector33);
                    ((mlh)object2).DeltaPos = sFVector34;
                    ((mlh)object2).qqb = SFGUID.DUMMY_GUID;
                    ((mlh)object2).qqc = SFGUID.DUMMY_GUID;
                    ((mlh)object2).RelationGUID = SFWorldbuilderGlobals.bvxu;
                    ((mlh)object2).afs = this.GUID;
                    this.MessageDelegator.aaa((mfr)object2);
                    nhv.aav(0, this.getClass().getName(), "doRelationModification() : modify mesh2mesh. AttachpointTrans = " + String.valueOf(sFVector34) + ", rot = " + String.valueOf(sFVector33));
                } else assert (false);
            } else {
                nhv.aav(0, this.getClass().getName(), "Cannot modify Relation. SelectedObject = null or SelGUID is null!");
            }
        }
        this.bbh = false;
        this.bbg = false;
        this.bbk = 0.0f;
        this.bbl = 0.0f;
        this.bbm = 0.0f;
        this.bbn = 0.0f;
        this.bbo = 0.0f;
    }

    private void aao(SFGameTime sFGameTime) {
        if (SFWorldbuilderGlobals.zvd != null && this.aiq != null) {
            Object object;
            Object object2;
            if (!this.akg()) {
                return;
            }
            SFGUID sFGUID = this.aiq.acy(SFWorldbuilderGlobals.zvd, 2);
            if (sFGUID != null && (object2 = ((SFObjectSpaceManager)(object = ((dxg)this.MessageDelegator).kbs())).aad(sFGUID)) instanceof bpv) {
                this.abd(sFGUID);
                return;
            }
            if (this.aiq.acx(SFWorldbuilderGlobals.zvd, 2)) {
                return;
            }
            object = this.piv ? new SFVector3(0.0f, 0.0f, 1.0f) : new SFVector3(this.Camera.jho());
            object2 = this.aab((SFVector3)object, sFGameTime);
            SFVector3 sFVector3 = null;
            sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
            boolean bl = false;
            if (this.bbh && !this.bbj) {
                bl = true;
            }
            if (this.bbg && !this.bbi) {
                bl = true;
            }
            this.bbj = this.bbh;
            this.bbi = this.bbg;
            if (bl) {
                pyo.uhv().acy(SFWorldbuilderGlobals.zvd, this.bcq.jvu());
            }
            if (this.bbg || this.bbh) {
                SFMessageBase sFMessageBase;
                SFGUID sFGUID2 = this.bcq.jvu();
                if (this.bam && !this.bbg && !this.bcp && bl && SFWorldbuilderGlobals.zvd != null && this.aiq != null) {
                    nhv.aav(0, "spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFWorldbuilderLogic", "doObjectMovement() : Making a copy of: " + String.valueOf(SFWorldbuilderGlobals.zvd));
                    sFMessageBase = (hgi)this.MessageDelegator.aap(4101, this.GUID, net.bowf);
                    ((hgi)sFMessageBase).cvn(4);
                    ((hge)sFMessageBase).ahm(SFWorldbuilderGlobals.zvd);
                    this.aiq.receiveMessage(sFMessageBase);
                    this.bcp = true;
                }
                if (this.bbq) {
                    this.bbm = -this.bbm;
                }
                if (SFWorldbuilderGlobals.zvd != null && sFGUID2 != null) {
                    sFMessageBase = (gda)this.MessageDelegator.aap(1025, this.GUID, sFGUID2);
                    ((gda)sFMessageBase).cqj(2);
                    ((gda)sFMessageBase).setPosition((SFVector3)object2);
                    ((gda)sFMessageBase).setRotation(new nir(sFVector3));
                    this.MessageDelegator.abc(sFMessageBase);
                } else {
                    nhv.aav(0, this.getClass().getName(), "Cannot move object. SelectedObject = null or SelGUID is null!");
                }
            }
            this.bbh = false;
            this.bbg = false;
            this.bbk = 0.0f;
            this.bbl = 0.0f;
            this.bbm = 0.0f;
            this.bbn = 0.0f;
            this.bbo = 0.0f;
        }
    }

    private boolean akg() {
        SFObject sFObject = ((dxg)this.MessageDelegator).kbs().aad(SFWorldbuilderGlobals.zvd);
        if (sFObject != null && sFObject.getObjectType() == 24) {
            this.bbh = false;
            this.bbg = false;
            this.bbk = 0.0f;
            this.bbl = 0.0f;
            this.bbm = 0.0f;
            this.bbn = 0.0f;
            this.bbo = 0.0f;
            return false;
        }
        return true;
    }

    private void abd(SFGUID sFGUID) {
        if (sFGUID != null && SFWorldbuilderGlobals.zvd != null && !sFGUID.equals(SFWorldbuilderGlobals.zvd)) {
            SFVector3 sFVector3 = this.Camera.cob();
            this.aar(sFVector3);
            int n = 0;
            int n2 = 0;
            int n3 = 0;
            if (this.bak > this.bal) {
                if (this.bcm) {
                    n = -1;
                    n2 = 0;
                    n3 = 0;
                }
                if (this.bck) {
                    n = 1;
                    n2 = 0;
                    n3 = 0;
                }
                if (this.bcl) {
                    n3 = -1;
                    n2 = 0;
                    n = 0;
                } else if (this.bcj) {
                    n3 = 1;
                    n2 = 0;
                    n = 0;
                }
                if (this.bba) {
                    n2 = -1;
                    n = 0;
                    n3 = 0;
                } else if (this.bbb) {
                    n2 = 1;
                    n = 0;
                    n3 = 0;
                }
                this.bak = 0;
            } else {
                ++this.bak;
            }
            SFVector3 sFVector32 = new SFVector3(0.0f, 0.0f, 0.0f);
            if (n != 0 || n2 != 0 || n3 != 0 || this.bbg) {
                if (this.bbq) {
                    this.bbm = -this.bbm;
                }
                fdt fdt2 = (fdt)this.MessageDelegator.aap(9474, this.GUID, sFGUID);
                if (this.bam && !this.bbg && !this.bcp) {
                    fdt2.clz(4);
                    this.bcp = true;
                } else {
                    fdt2.clz(3);
                }
                fdt2.bgv(SFWorldbuilderGlobals.zvd);
                fdt2.aah(new ngl(n, n2, n3));
                fdt2.setRotation(sFVector32);
                this.MessageDelegator.abd(fdt2);
            }
        }
        this.bbg = false;
        this.bbk = 0.0f;
        this.bbl = 0.0f;
        this.bbm = 0.0f;
        this.bbn = 0.0f;
        this.bbo = 0.0f;
    }

    private SFVector3 aaa(SFVector3 sFVector3, SFGameTime sFGameTime) {
        SFVector3 sFVector32 = new SFVector3();
        float f = this.bbk;
        float f2 = this.bbl;
        this.bcj = this.bay;
        this.bck = this.bax;
        this.bcl = this.baz;
        this.bcm = this.baw;
        this.bcn = this.bba;
        this.bco = this.bbb;
        float f3 = this.bbd * (float)sFGameTime.FrameTime * this.pog * this.fqf();
        f3 = this.bbe ? (f3 *= SFDarkfallConfig.bpkm) : (f3 *= SFDarkfallConfig.bpkl);
        if (this.bcm && !this.bck) {
            sFVector32 = sFVector3;
            nir nir2 = new nir(0.0f, 1.5707964f, 0.0f);
            nsk nsk2 = new nsk(nir2);
            sFVector32 = nsk2.akl(sFVector3);
            sFVector32.y = 0.0f;
            this.bbh = true;
            sFVector32.scale(f3);
        } else if (this.bck && !this.bcm) {
            sFVector32 = sFVector3;
            nir nir3 = new nir(0.0f, -1.5707964f, 0.0f);
            nsk nsk3 = new nsk(nir3);
            sFVector32 = nsk3.akl(sFVector3);
            sFVector32.y = 0.0f;
            sFVector32.scale(f3);
            this.bbh = true;
        }
        if (this.bcl & !this.bcj) {
            sFVector32 = sFVector3;
            sFVector32.scale(-1.0f);
            sFVector32.scale(f3);
            sFVector32.y = 0.0f;
            this.bbh = true;
        } else if (this.bcj && !this.bcl) {
            sFVector32 = sFVector3;
            sFVector32.scale(f3);
            sFVector32.y = 0.0f;
            this.bbh = true;
        }
        if (this.bcn) {
            sFVector32.x = 0.0f;
            sFVector32.y = -f3 * (float)sFGameTime.FrameTime * 20.0f;
            sFVector32.z = 0.0f;
            this.bbh = true;
        } else if (this.bco) {
            sFVector32.x = 0.0f;
            sFVector32.y = f3 * (float)sFGameTime.FrameTime * 20.0f;
            sFVector32.z = 0.0f;
            this.bbh = true;
        }
        return sFVector32;
    }

    private SFVector3 aab(SFVector3 sFVector3, SFGameTime sFGameTime) {
        double d;
        SFVector3 sFVector32 = new SFVector3(0.0f, 0.0f, 0.0f);
        int n = -1;
        float f = 0.0f;
        if (this.bay && !this.baz) {
            n = 2;
            f = 1.0f;
        } else if (this.baz && !this.bay) {
            n = 2;
            f = -1.0f;
        } else if (this.bax && !this.baw) {
            n = 0;
            f = 1.0f;
        } else if (this.baw && !this.bax) {
            n = 0;
            f = -1.0f;
        } else if (this.bbb) {
            n = 1;
            f = 1.0f;
        } else if (this.bba) {
            n = 1;
            f = -1.0f;
        }
        if (n < 0) {
            this.iwx = false;
            return sFVector32;
        }
        double d2 = d = sFGameTime == null ? 0.0 : sFGameTime.TotalTime;
        if (!this.iwx) {
            this.iwx = true;
            this.iwy = d + 0.35;
        } else if (d >= this.iwy) {
            this.iwy = d + 0.11;
        } else {
            return sFVector32;
        }
        float f2 = this.ban ? 0.05f : 1.0f;
        float f3 = this.bbd * this.pog * f2;
        if (f3 <= 0.0f) {
            return sFVector32;
        }
        if (!this.piv && n != 1) {
            SFVector3 sFVector33 = new SFVector3(sFVector3.x, 0.0f, sFVector3.z);
            float f4 = (float)Math.sqrt(sFVector33.x * sFVector33.x + sFVector33.z * sFVector33.z);
            if (f4 < 1.0E-4f) {
                return sFVector32;
            }
            sFVector33.x /= f4;
            sFVector33.z /= f4;
            if (n == 0) {
                float f5 = sFVector33.x;
                sFVector33.x = -sFVector33.z;
                sFVector33.z = f5;
            }
            sFVector32.x = sFVector33.x * f3 * f;
            sFVector32.z = sFVector33.z * f3 * f;
            this.bbh = true;
            return sFVector32;
        }
        float f6 = f3 * f;
        if (n == 0) {
            sFVector32.x = f6;
        } else if (n == 1) {
            sFVector32.y = f6;
        } else {
            sFVector32.z = f6;
        }
        this.bbh = true;
        return sFVector32;
    }

    private void aar(SFVector3 sFVector3) {
        boolean bl = false;
        float f = sFVector3.getY();
        if (f < 0.0f) {
            bl = true;
            f = -f;
        }
        float f2 = f % ((float)Math.PI * 2);
        if (bl) {
            f2 = -f2 + (float)Math.PI * 2;
        }
        if (f2 > 0.7853982f && f2 < 2.3561945f) {
            this.bcj = this.baw;
            this.bck = this.bay;
            this.bcl = this.bax;
            this.bcm = this.baz;
        } else if (f2 > 2.3561945f && f2 < 3.9269907f) {
            this.bcj = this.baz;
            this.bck = this.baw;
            this.bcl = this.bay;
            this.bcm = this.bax;
        } else if (f2 > 3.9269907f && f2 < 5.497787f) {
            this.bcj = this.bax;
            this.bck = this.baz;
            this.bcl = this.baw;
            this.bcm = this.bay;
        } else {
            this.bcj = this.bay;
            this.bck = this.bax;
            this.bcl = this.baz;
            this.bcm = this.baw;
        }
    }

    private SFVector3 aaa(SFVector3 sFVector3, boolean bl, boolean bl2) {
        if (sFVector3.x != 0.0f || sFVector3.y != 0.0f || sFVector3.z != 0.0f) {
            sFVector3.z = sFVector3.x;
            if (bl2) {
                sFVector3.x = this.aaf(sFVector3.x);
                sFVector3.y = this.aaf(sFVector3.y);
                sFVector3.z = this.aaf(sFVector3.z);
            }
            if (bl) {
                if (this.bfb) {
                    float f = sFVector3.x;
                    if (f != 0.0f) {
                        SFVector3 sFVector32 = this.bfe.createCopy();
                        sFVector32.normalize();
                        nir nir2 = new nir();
                        nir2.aap(sFVector32, f);
                        sFVector3 = nir2.shq();
                        this.bbg = true;
                    }
                } else if (this.bbx == this.bby && sFVector3.x != 0.0f) {
                    sFVector3.y = 0.0f;
                    sFVector3.z = 0.0f;
                    this.bbg = true;
                } else if (this.bbx == this.bbz && sFVector3.y != 0.0f) {
                    sFVector3.x = 0.0f;
                    sFVector3.z = 0.0f;
                    this.bbg = true;
                } else if (this.bbx == this.bca && sFVector3.z != 0.0f) {
                    sFVector3.x = 0.0f;
                    sFVector3.y = 0.0f;
                    this.bbg = true;
                }
            } else if (this.bbm != 0.0f || this.bbn != 0.0f || this.bbo != 0.0f) {
                this.bbg = true;
            }
        }
        this.bbm = 0.0f;
        this.bbn = 0.0f;
        this.bbo = 0.0f;
        return sFVector3;
    }

    private float aaf(float f) {
        if (this.baj + (double)f > this.bai) {
            f = (float)this.bah;
            this.baj = 0.0;
        } else if (this.baj + (double)f < -this.bai) {
            f = -((float)this.bah);
            this.baj = 0.0;
        } else {
            this.baj += (double)f;
            f = 0.0f;
        }
        return f;
    }

    private void akh() {
        SFWorldbuilderGlobals.bvwn = SFWorldbuilderGlobals.zvd;
        nhv.aav(0, this.getClass().getName(), "Selected HeightObject is: " + String.valueOf(SFWorldbuilderGlobals.bvwn));
    }

    public void aki() {
        Object object;
        this.abe(this.bcf);
        if (SFWorldbuilderGlobals.zvd != null && (object = ((dxg)this.MessageDelegator).kbs().aad(SFWorldbuilderGlobals.zvd)) != null && !(object instanceof SFAnimatedMeshObjectClient)) {
            this.aaa(SFWorldbuilderGlobals.zvd, this.bdr, false);
        }
        if ((object = this.bcq.jvu()) != null && (SFWorldbuilderGlobals.zvd != null && !((SFGUID)object).equals(SFWorldbuilderGlobals.zvd) || SFWorldbuilderGlobals.zvd == null)) {
            this.bcr = true;
            this.bcs = this.bct;
            this.bcq.bdu(null);
        }
        this.bcf = SFWorldbuilderGlobals.zvd;
    }

    private void abe(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        this.bda = null;
        SFObject sFObject = ((dxg)this.MessageDelegator).kbs().aad(sFGUID);
        if (sFObject == null) {
            return;
        }
        if (sFObject.isCleanedUp()) {
            nhv.aav(0, this.getClass().getName(), "unSelectObject() : SelectedObject is already cleanedUp. Obj: [" + String.valueOf(sFObject) + "]");
            return;
        }
        if (sFObject instanceof SFAnimatedMeshObjectClient) {
            return;
        }
        this.aaa(sFGUID, "ShaderDefault.xml", true);
    }

    public void aac(SFVector3 sFVector3, nir nir2) {
        nhv.aav(0, this.getClass().getName(), "Setting CamPos: " + String.valueOf(sFVector3) + ", And CamRot = " + String.valueOf(nir2));
        equ equ2 = (equ)this.MessageDelegator.aap(2049, this.GUID, this.Camera.getGUID());
        equ2.cjg(12);
        equ2.setRotation(nir2);
        equ2.setPosition(sFVector3);
        this.MessageDelegator.abg(equ2);
    }

    private void akj() {
        dvt dvt2 = new dvt();
        dvt2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(dvt2);
    }

    private void edx() {
        if (SFWorldbuilderGlobals.bvwn != null) {
            return;
        }
        try {
            Map map2 = ((dxg)this.MessageDelegator).kbs().aby();
            for (dxg dxg2 : map2.values()) {
                for (SFObject sFObject : dxg2.kbr()) {
                    String string;
                    String string2;
                    if (!(sFObject instanceof duw) || (string2 = ((duw)sFObject).getObjectDescriptionFilename()) == null || !(string = string2.toLowerCase()).startsWith("terrain/") || string.indexOf("waterplain") >= 0) continue;
                    SFWorldbuilderGlobals.bvwn = sFObject.getGUID();
                    nhv.aav(0, this.getClass().getName(), "resolveHeightObjectIfUnset() : using terrain [" + string2 + "] GUID " + String.valueOf(sFObject.getGUID()));
                    return;
                }
            }
            nhv.aav(0, this.getClass().getName(), "resolveHeightObjectIfUnset() : no terrain object found");
        }
        catch (Exception exception) {
            nhv.aav(4, this.getClass().getName(), "resolveHeightObjectIfUnset() : " + String.valueOf(exception));
        }
    }

    public void aay(boolean bl) {
        this.edx();
        if (SFWorldbuilderGlobals.bvwn != null && SFWorldbuilderGlobals.zvd != null) {
            nhv.aav(0, this.getClass().getName(), "Sent SFRayObjectContainmentMessage");
            fhq fhq2 = new fhq();
            fhq2.cnf(mht.ahld);
            if (bl) {
                fhq2.bfa(this.bcq.jvu());
            } else {
                nhv.aav(0, this.getClass().getName(), "sendHeightInformationMessage() : SelectedObject");
                fhq2.bfa(SFWorldbuilderGlobals.zvd);
            }
            fhq2.aal(this.GUID);
            fhq2.ahm(SFWorldbuilderGlobals.bvwn);
            this.MessageDelegator.abd(fhq2);
        } else {
            nhv.aav(5, this.getClass().getName(), "Cannot align Object[" + String.valueOf(SFWorldbuilderGlobals.zvd) + "] to Height Obj [" + String.valueOf(SFWorldbuilderGlobals.bvwn));
        }
    }

    private void createFont() {
        SFWorldbuilderGlobals.bvwq = this.FontGUID = this.MessageDelegator.kbu();
        mlo mlo2 = (mlo)this.MessageDelegator.aae(261);
        mlo2.drx(1);
        mlo2.setFontPitch(0);
        mlo2.setFontWeight(400);
        mlo2.setFontSize(this.bcw);
        mlo2.setTheFont("Verdana");
        mlo2.setVisible(true);
        mlo2.ahm(this.FontGUID);
        mlo2.blu(this.GUID);
        mlo2.setZPos(10.0f);
        this.MessageDelegator.aaa(mlo2);
    }

    private void akk() {
        mlt mlt2 = (mlt)this.MessageDelegator.aae(258);
        mlt2.ahm(this.MessageDelegator.kbu());
        mlt2.blu(this.GUID);
        mlt2.bas(this.FontGUID);
        mlt2.setColor(new SFColorRGBA(0.5f, 1.0f, 0.5f, 1.0f));
        mlt2.setPosition(new SFVector2(10.0f, 90.0f));
        mlt2.bnc(true);
        mlt2.dsb(600);
        mlt2.dsc(2);
        mlt2.setVisible(true);
        mlt2.setZPos(1.0f);
        mlt2.dsd(1);
        mlt2.aqo("I AM THE KING OF METAL!");
        this.MessageDelegator.aaa(mlt2);
        nhv.aav(0, "spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFWorldbuilderLogic", "createScroll() : Created!");
    }

    private void akl() {
        mit mit2 = (mit)this.MessageDelegator.aae(1034);
        mit2.dqg(1);
        mit2.ahm(this.MessageDelegator.kbu());
        mit2.blu(this.GUID);
        mit2.bmj(false);
        mit2.setPosition(new SFVector3(this.Camera.getPosition()));
        mit2.setRotation(new SFVector3());
        mit2.bmk(true);
        mit2.setScale(2.0f);
        mit2.setTexture("Backpack_example.jpg");
        this.MessageDelegator.aaa(mit2);
        nhv.aav(0, "spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFWorldbuilderLogic", "createBillBoard() : Created!");
    }

    private void akm() {
        String string = SFDarkfallConfig.ajh(this.Camera.getPosition());
        SFDarkfallConfig.ajm(this.Camera.getPosition());
        this.bed = string != null ? string : "*invalid tile position*";
        if (this.apq != null && this.bdq != null && this.bdv) {
            if (this.bde == null) {
                int n = 0;
                SFVector2 sFVector2 = new SFVector2(this.bcy, this.bcx + this.bcw * n + this.bcz * n);
                this.bde = this.MessageDelegator.kbu();
                dha dha2 = new dha();
                dha2.setGUID(this.bde);
                dha2.setColor(SFColorRGBA.BRIGHT_WHITE);
                dha2.bas(this.FontGUID);
                String string2 = "Tile =" + this.bed + ", CamPos: " + this.apq.toString() + " " + SFDarkfallConfig.ajo(this.apq);
                dha2.aqo(string2);
                dha2.setRectStop(new SFVector2(1024.0f, 50.0f));
                dha2.setPosition(sFVector2);
                dha2.setDisplayMethod(1);
                dha2.setVisible(true);
                dha2.setZ(10.0f);
                this.MessageDelegator.aaa(dha2);
            } else if (this.apq != this.bdo || this.bdq != this.bdp || this.bdn != this.bdj) {
                this.bdj = this.bdn;
                gqa gqa2 = (gqa)this.MessageDelegator.aap(257, this.GUID, this.bde);
                gqa2.csy(34);
                gqa2.setRectStop(new SFVector2(200.0f, 200.0f));
                gqa2.setVisible(this.bdn);
                String string3 = "Tile =" + this.bed + ", Loc: " + SFDarkfallConfig.ajo(this.apq) + " CamPos: " + this.apq.toString();
                gqa2.setText(string3);
                this.MessageDelegator.abd(gqa2);
            }
        }
    }

    private void akn() {
        if (SFWorldbuilderGlobals.bvyv < 0.0) {
            return;
        }
        double d = SFWorldbuilderGlobals.bvyv;
        double d2 = ((double)System.currentTimeMillis() - d) / 1000.0;
        String string = this.bet.format(d2);
        if (this.bdd == null) {
            int n = 7;
            SFVector2 sFVector2 = new SFVector2(this.bcy, this.bcx + this.bcw * n + this.bcz * n);
            this.bdd = this.MessageDelegator.kbu();
            dha dha2 = new dha();
            dha2.setGUID(this.bdd);
            dha2.setColor(SFColorRGBA.BRIGHT_WHITE);
            dha2.bas(this.FontGUID);
            dha2.aqo(string);
            dha2.setRectStop(new SFVector2(1024.0f, 50.0f));
            dha2.setPosition(sFVector2);
            dha2.setDisplayMethod(1);
            dha2.setVisible(true);
            dha2.setZ(10.0f);
            this.MessageDelegator.aaa(dha2);
        } else if (this.bdn) {
            gqa gqa2 = (gqa)this.MessageDelegator.aap(257, this.GUID, this.bdd);
            gqa2.csy(34);
            gqa2.setRectStop(new SFVector2(200.0f, 200.0f));
            gqa2.setVisible(this.bdn);
            gqa2.setText(string);
            this.MessageDelegator.abd(gqa2);
        }
    }

    private void ako() {
        if (this.bdv) {
            String string = "Object: " + this.bda;
            if (SFWorldbuilderGlobals.zvd != null) {
                string = string + " " + String.valueOf(SFWorldbuilderGlobals.zvd);
            }
            if (this.bdf == null) {
                int n = 1;
                SFVector2 sFVector2 = new SFVector2(this.bcy, this.bcx + this.bcw * n + this.bcz * n);
                this.bdf = this.MessageDelegator.kbu();
                dha dha2 = new dha();
                dha2.setGUID(this.bdf);
                dha2.setColor(new SFColorRGBA(0.3f, 1.0f, 0.3f, 1.0f));
                dha2.bas(this.FontGUID);
                dha2.aqo(string);
                dha2.setPosition(sFVector2);
                dha2.setDisplayMethod(1);
                dha2.setVisible(true);
                dha2.setZ(10.0f);
                this.MessageDelegator.aaa(dha2);
            } else if (this.bcf != SFWorldbuilderGlobals.zvd || this.bdn != this.bdk || this.bda == null || this.bci == null || !this.bda.equals(this.bci)) {
                this.bdk = this.bdn;
                gqa gqa2 = (gqa)this.MessageDelegator.aap(257, this.GUID, this.bdf);
                gqa2.csy(34);
                gqa2.setVisible(this.bdn);
                gqa2.setText(string);
                this.MessageDelegator.abd(gqa2);
            }
        }
    }

    private void aaz(boolean bl) {
        if (this.bdv) {
            String string = "SelectedObjectSpace: " + String.valueOf(SFWorldbuilderGlobals.bvwm);
            string = this.bfg ? string + " Local Axis System" : string + " World Axis System";
            if (this.bdg == null) {
                int n = 2;
                SFVector2 sFVector2 = new SFVector2(this.bcy, this.bcx + this.bcw * n + this.bcz * n);
                this.bdg = this.MessageDelegator.kbu();
                dha dha2 = new dha();
                dha2.setGUID(this.bdg);
                dha2.setColor(SFColorRGBA.BRIGHT_WHITE);
                dha2.bas(this.FontGUID);
                dha2.aqo(string);
                dha2.setPosition(sFVector2);
                dha2.setDisplayMethod(1);
                dha2.setVisible(true);
                dha2.setZ(10.0f);
                this.MessageDelegator.aaa(dha2);
            } else if (this.bcg != SFWorldbuilderGlobals.bvwm || this.bdn != this.bdl || bl) {
                this.bdl = this.bdn;
                gqa gqa2 = (gqa)this.MessageDelegator.aap(257, this.GUID, this.bdg);
                gqa2.csy(34);
                gqa2.setVisible(this.bdn);
                gqa2.setText(string);
                this.MessageDelegator.abd(gqa2);
            }
        }
    }

    private void akp() {
        if (this.bdv) {
            String string = "HeightObject: " + String.valueOf(SFWorldbuilderGlobals.bvwn);
            if (this.bdh == null) {
                int n = 3;
                SFVector2 sFVector2 = new SFVector2(this.bcy, this.bcx + this.bcw * n + this.bcz * n);
                this.bdh = this.MessageDelegator.kbu();
                dha dha2 = new dha();
                dha2.setGUID(this.bdh);
                dha2.setColor(new SFColorRGBA(0.3f, 0.3f, 0.8f, 1.0f));
                dha2.bas(this.FontGUID);
                dha2.aqo(string);
                dha2.setPosition(sFVector2);
                dha2.setDisplayMethod(1);
                dha2.setVisible(true);
                dha2.setZ(10.0f);
                this.MessageDelegator.aaa(dha2);
            } else if (this.bch != SFWorldbuilderGlobals.bvwn || this.bdn != this.bdm) {
                this.bdm = this.bdn;
                gqa gqa2 = (gqa)this.MessageDelegator.aap(257, this.GUID, this.bdh);
                gqa2.csy(34);
                gqa2.setVisible(this.bdn);
                gqa2.setText(string);
                this.MessageDelegator.abd(gqa2);
            }
        }
    }

    private void akq() {
        nhv.aav(0, this.getClass().getName(), "setCameraLookNorth() : LOOK NORTH Pressed!");
        equ equ2 = (equ)this.MessageDelegator.aap(2049, this.GUID, this.Camera.getGUID());
        equ2.cjg(8);
        equ2.setRotation(new nir(new SFVector3()));
        equ2.setPosition(this.Camera.getPosition());
        this.MessageDelegator.abg(equ2);
    }

    private void akr() {
        if (SFWorldbuilderGlobals.bvwn != null) {
            mht mht2 = (mht)this.MessageDelegator.aae(2820);
            mht2.cnf(mht.ahld);
            mht2.aaj(new SFVector3[]{new SFVector3(this.Camera.getPosition())});
            mht2.ahm(SFWorldbuilderGlobals.bvwn);
            mht2.blu(this.GUID);
            this.MessageDelegator.aaa(mht2);
        } else {
            nhv.aav(5, this.getClass().getName(), "Cannot align Object[" + String.valueOf(SFWorldbuilderGlobals.zvd) + "] to Height Obj [" + String.valueOf(SFWorldbuilderGlobals.bvwn));
        }
    }

    private void aag(float f) {
        if (this.bce) {
            float f2;
            SFVector3 sFVector3 = this.Camera.getPosition();
            sFVector3.y = f2 = f + 1.8f;
            this.Camera.setPosition(sFVector3);
            this.bce = false;
        } else {
            this.bce = true;
        }
    }

    public void aaa(SFGUID sFGUID, String string, boolean bl) {
        int n;
        dza dza2;
        Object object;
        if (!SFWorldbuilderGlobals.bvww) {
            return;
        }
        dxg dxg2 = (dxg)this.MessageDelegator;
        SFObject sFObject = dxg2.kbs().aad(sFGUID);
        if (sFObject instanceof bps) {
            bps bps2 = (bps)sFObject;
            for (SFObject sFObject2 : bps2.esm()) {
                this.aaa(sFObject2.getGUID(), string, bl);
            }
            return;
        }
        boolean bl2 = true;
        SFObject sFObject3 = dxg2.kbs().aad(sFGUID);
        if (sFObject3 instanceof duw) {
            object = (duw)sFObject3;
            dza2 = ((duw)object).jrd();
            if (dza2 == null) {
                ((duw)object).receiveMessage(this.MessageDelegator.aap(6914, this.GUID, sFGUID));
            } else {
                for (n = 0; n < dza2.kfd().length; ++n) {
                    if (dza2.kfd()[n].kfb() == dza2.kfd()[0].kfb()) continue;
                    bl2 = false;
                    break;
                }
            }
        }
        if (bl) {
            object = (Boolean)this.qsf.remove(sFGUID);
            if (object != null) {
                bl2 = (Boolean)object;
            }
        } else {
            boolean bl3 = false;
            if (sFObject3 instanceof duw && (dza2 = ((duw)sFObject3).jrd()) != null && dza2.kfd().length > 0) {
                bl3 = true;
                for (n = 0; n < dza2.kfd().length; ++n) {
                    String string2 = dza2.kfd()[n].gtz();
                    if (string2 != null && string2.equalsIgnoreCase(this.bdr)) continue;
                    bl3 = false;
                    break;
                }
            }
            this.qsf.put(sFGUID, bl3 ? false : bl2);
        }
        gqb gqb2 = (gqb)this.MessageDelegator.aap(6913, net.bowf, sFGUID);
        gqb2.bfa(sFGUID);
        gqb2.aal(net.bowf);
        gqb2.ctb(gqb.ajpd | gqb.ajph);
        gqb2.setShaderName(string);
        gqb2.bgu(0);
        gqb2.cgq(1);
        gqb2.ayl(bl);
        gqb2.ayk(bl ? bl2 : true);
        this.MessageDelegator.abg(gqb2);
    }

    public String aks() {
        return this.bda;
    }

    public void abv(String string) {
        this.bda = string;
    }

    public String akt() {
        return this.bdb;
    }

    public void abw(String string) {
        this.bdb = string;
    }

    public String aku() {
        return this.bdc;
    }

    public void abx(String string) {
        this.bdc = string;
    }

    public SFWorldbuilderActionManager akv() {
        return this.aiq;
    }

    public void aaa(SFWorldbuilderActionManager sFWorldbuilderActionManager) {
        this.aiq = sFWorldbuilderActionManager;
    }

    private void akw() {
        mhy mhy2 = (mhy)this.MessageDelegator.aae(1804);
        mhy2.dpu(1);
        mhy2.blu(this.GUID);
        mhy2.bmg(this.GUID);
        mhy2.blv("nomap");
        mhy2.ack(new SFColorRGBA(0.0f, 0.0f, 0.0f));
        mhy2.acl(SFColorRGBA.BRIGHT_WHITE);
        mhy2.awq(0.0f);
        mhy2.aws(0.0f);
        mhy2.awr(0.0f);
        this.MessageDelegator.aaa(mhy2);
        nhv.aav(0, "spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFWorldbuilderLogic", "sendEnvironmentGlobalHazeRequest() : Sent sendEnvironmentGlobalHazeRequest");
    }

    private float fqf() {
        if (this.ban) {
            return 0.05f;
        }
        if (this.bam) {
            return 0.25f;
        }
        return 1.0f;
    }

    private float gup() {
        if (this.ban) {
            return 5.0f;
        }
        if (this.bam) {
            return 15.0f;
        }
        return 45.0f;
    }

    private void asq(float f) {
        SFGUID sFGUID = this.bcq.jvu();
        if (SFWorldbuilderGlobals.zvd == null || sFGUID == null) {
            nhv.aav(0, this.getClass().getName(), "rotateSelectedObjectOnActiveAxis() : no selected object");
            return;
        }
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
        if (this.bbx == this.bby) {
            sFVector3.setX(1.0f);
        } else if (this.bbx == this.bbz) {
            sFVector3.setY(1.0f);
        } else {
            sFVector3.setZ(1.0f);
        }
        gda gda2 = (gda)this.MessageDelegator.aap(1025, this.GUID, sFGUID);
        gda2.cqj(64);
        gda2.setPosition(new SFVector3(0.0f, 0.0f, 0.0f));
        gda2.setRotation(new nir(sFVector3, (float)Math.toRadians(f)));
        this.MessageDelegator.abc(gda2);
        nhv.aav(0, this.getClass().getName(), "rotateSelectedObjectOnActiveAxis() : axis=" + this.bbx + " degrees=" + f);
    }

    private void akx() {
        SFGUID sFGUID;
        if (SFWorldbuilderGlobals.zvd != null && this.aiq != null) {
            sFGUID = this.aiq.acy(SFWorldbuilderGlobals.zvd, 2);
            if (sFGUID != null) {
                return;
            }
            if (this.aiq.acx(SFWorldbuilderGlobals.zvd, 2)) {
                return;
            }
        }
        sFGUID = this.bcq.jvu();
        if (SFWorldbuilderGlobals.zvd != null && sFGUID != null) {
            gda gda2 = (gda)this.MessageDelegator.aap(1025, this.GUID, sFGUID);
            gda2.cqj(8);
            gda2.setPosition(this.Camera.getPosition());
            gda2.setRotation(new nir(0.0f, 0.0f, 0.0f, 1.0f));
            this.MessageDelegator.abc(gda2);
        } else {
            nhv.aav(0, this.getClass().getName(), "no selected object");
        }
    }

    private void aky() {
        if (SFWorldbuilderGlobals.zvd != null) {
            SFGUID sFGUID = SFWorldbuilderGlobals.zvd;
            this.abb(null);
            fds fds2 = (fds)this.MessageDelegator.aap(9476, this.GUID, sFGUID);
            fds2.cly(1);
            this.MessageDelegator.abd(fds2);
        }
    }

    private void abq(String string) {
        nhv.aav(0, this.getClass().getName(), "sendRenderRequest() : Taking scr");
        mfd mfd2 = new mfd();
        mfd2.setType(2);
        mfd2.blt(SFGUID.DUMMY_GUID);
        mfd2.blu(SFGUID.DUMMY_GUID);
        mfd2.blr(string);
        mfd2.blq(SFDarkfallConfig.bprh + "/screenshots/");
        this.MessageDelegator.aab(mfd2);
    }

    public void akz() {
        if (this.beg != null) {
            this.bei = true;
        }
        SFWorldbuilderGlobals.bvwl = SFWorldbuilderGlobals$WorldbuilderModes.OBJECT_CONTROL;
    }

    public void ala() {
        if (SFWorldbuilderGlobals.bvwn == null) {
            nhv.aav(4, this.getClass().getSimpleName(), "createScatterToolLogic() No HeightObject");
            return;
        }
        if (this.beg == null) {
            this.beg = new SFScatterToolWorker();
            this.beg.setGUID(this.MessageDelegator.kbu());
            this.beg.aaw(SFWorldbuilderGlobals.bvwn);
            this.beg.setPosition(this.Camera.getPosition());
            this.MessageDelegator.aaa(this.beg);
        } else {
            this.beg.aaw(SFWorldbuilderGlobals.bvwn);
            this.beg.setPosition(this.Camera.getPosition());
        }
    }

    private void alb() {
        if (SFWorldbuilderGlobals.zvd != null) {
            mnj mnj2 = (mnj)this.MessageDelegator.aae(3589);
            mnj2.aab(new nmh(1.0f, 1.0f, 1.0f, 1.0f));
            mnj2.abu(0.5f);
            mnj2.alc(0);
            mnj2.dto(0);
            mnj2.ahm(SFWorldbuilderGlobals.zvd);
            mnj2.blu(SFWorldbuilderGlobals.zvd);
            mnj2.dtn(3);
            this.MessageDelegator.aaa(mnj2);
        }
    }

    void aak(int n, int n2) {
        if (n < 128) {
            n = 128;
        }
        if (n2 < 128) {
            n2 = 128;
        }
        SFDarkfallConfig.bpja = n;
        SFDarkfallConfig.bpjb = n2;
        mer mer2 = (mer)this.MessageDelegator.cfr(3);
        mer2.blu(this.getGUID());
        mer2.dmu(16);
        mer2.dmv(SFDarkfallConfig.bpja);
        mer2.dmw(SFDarkfallConfig.bpjb);
        mer2.bjn(true);
        this.MessageDelegator.aab(mer2);
    }

    private void aaj(int n, int n2) {
        this.aak(n, n2);
        if (SFWorldbuilderGlobals.bvvr != null) {
            SFWorldbuilderGlobals.bvvr.aag();
        }
    }

    public dvz alc() {
        return this.bcq;
    }

    public void ald() {
        if (this.beb != null) {
            this.MessageDelegator.aoi(this.beb);
            this.beb = null;
        } else {
            this.beb = this.MessageDelegator.kbu();
            dvu dvu2 = new dvu();
            dvu2.setGUID(this.beb);
            this.MessageDelegator.aaa(dvu2);
        }
    }

    public void ale() {
        if (this.bea != null) {
            this.MessageDelegator.aoi(this.bea);
            this.bea = null;
        } else {
            this.bea = this.MessageDelegator.kbu();
            dvr dvr2 = new dvr();
            dvr2.setGUID(this.bea);
            this.MessageDelegator.aaa(dvr2);
        }
    }

    private void alf() {
        if (this.bdy != null) {
            this.MessageDelegator.aoi(this.bdy);
            this.bdy = null;
        } else {
            this.bdy = this.MessageDelegator.kbu();
            dvv dvv2 = new dvv();
            dvv2.setGUID(this.bdy);
            this.MessageDelegator.aaa(dvv2);
        }
    }

    private void alg() {
        if (this.bdz != null) {
            this.MessageDelegator.aoi(this.bdz);
            this.bdz = null;
        } else {
            this.bdz = this.MessageDelegator.kbu();
            dvw dvw2 = new dvw();
            dvw2.setGUID(this.bdz);
            this.MessageDelegator.aaa(dvw2);
        }
    }

    private void alh() {
        ArrayList arrayList = ner.rzj();
        SFVector3 sFVector3 = this.Camera.getPosition();
        arrayList.add(new SFVector3(sFVector3));
        SFVector3 sFVector32 = new SFVector3(sFVector3);
        sFVector32.add(new SFVector3(100.0f, 20.0f, 0.0f));
        SFVector3 sFVector33 = new SFVector3(sFVector3);
        sFVector33.add(new SFVector3(50.0f, 0.0f, 100.0f));
        SFVector3 sFVector34 = new SFVector3(sFVector3);
        sFVector34.add(new SFVector3(0.0f, 0.0f, -200.0f));
        arrayList.add(sFVector32);
        arrayList.add(sFVector33);
        arrayList.add(sFVector34);
        nnq nnq2 = new nnq();
        nnq2.aad(arrayList);
        nnr nnr2 = new nnr();
        nnr2.setGUID(this.MessageDelegator.kbu());
        nnr2.aaa(nnq2);
        this.MessageDelegator.aaa(nnr2);
    }

    private void abf(SFGUID sFGUID) {
        mkm mkm2 = (mkm)this.MessageDelegator.aae(3343);
        mkm2.drh(1);
        mkm2.ahm(sFGUID);
        mkm2.blu(this.GUID);
        mkm2.getGUID();
    }

    private void ali() {
        this.bef = !this.bef;
        mfg mfg2 = new mfg();
        mfg2.blt(this.MessageDelegator.kbu());
        mfg2.dnm(512);
        mfg2.bln(this.bef);
        mfg2.blu(this.GUID);
        this.MessageDelegator.aab(mfg2);
    }

    private void aaa(msl msl2) {
        nhv.aav(0, this.getClass().getSimpleName(), "handlePhysicsObjectInfoResponse() : Got Response: " + String.valueOf(msl2));
    }

    public SFScatterToolWorker alj() {
        return this.beg;
    }

    public void alk() {
        SFColorRGBA[] sFColorRGBAArray = new SFColorRGBA[]{new SFColorRGBA(1.0f, 0.0f, 0.0f, 1.0f), new SFColorRGBA(0.0f, 0.0f, 1.0f, 1.0f), new SFColorRGBA(0.0f, 1.0f, 0.0f, 1.0f)};
        for (int i = 0; i < 3; ++i) {
            mlq mlq2 = (mlq)this.MessageDelegator.aae(264);
            mlq2.ayg(false);
            mlq2.bmcn = 1;
            mlq2.qsc = new SFVector2(1.0f, 1.0f);
            mlq2.vty = new SFVector2(0.0f, 0.0f);
            mlq2.bmco = new SFVector2[2];
            mlq2.bmco[0] = new SFVector2(0.0f, 0.0f);
            mlq2.bmco[1] = new SFVector2(0.0f, 0.0f);
            mlq2.bjk(false);
            mlq2.blu(this.GUID);
            mlq2.Color = sFColorRGBAArray[i];
            this.bex[i] = this.MessageDelegator.kbu();
            mlq2.ahm(this.bex[i]);
            this.ben.aaa(mlq2);
        }
    }

    private void all() {
        for (int i = 0; i < 3; ++i) {
            mlq mlq2 = (mlq)this.MessageDelegator.aae(264);
            mlq2.bmcn = 2;
            mlq2.bmco = new SFVector2[2];
            mlq2.bmco[0] = new SFVector2();
            mlq2.bmco[1] = new SFVector2();
            mlq2.blu(this.GUID);
            mlq2.bjk(false);
            mlq2.ahm(this.bex[i]);
            this.ben.aaa(mlq2);
        }
    }

    public void alm() {
        mgz mgz2 = (mgz)this.MessageDelegator.aae(2050);
        mgz2.bjk(false);
        mgz2.bgk(this.Camera.jst());
        mgz2.blu(this.GUID);
        mgz2.dpf(1);
        aey aey2 = new aey(this);
        this.ben.aaa(mgz2, aey2, null);
    }

    public void aln() {
        if (!this.bez) {
            return;
        }
        if (this.bex[0] == null) {
            return;
        }
        if (SFWorldbuilderGlobals.zvd == null) {
            this.all();
            return;
        }
        SFColorRGBA[] sFColorRGBAArray = new SFColorRGBA[]{new SFColorRGBA(1.0f, 0.0f, 0.0f, 1.0f), new SFColorRGBA(0.0f, 0.0f, 1.0f, 1.0f), new SFColorRGBA(0.0f, 1.0f, 0.0f, 1.0f)};
        float f = (float)this.bbu / (float)SFDarkfallConfig.bpja;
        float f2 = (float)this.bbv / (float)SFDarkfallConfig.bpjb;
        f2 = 1.0f - f2;
        f *= 2.0f;
        f2 *= 2.0f;
        f -= 1.0f;
        f2 -= 1.0f;
        dxg dxg2 = (dxg)this.MessageDelegator;
        SFGUID sFGUID = this.bcq.jvu();
        if (sFGUID == null) {
            return;
        }
        duw duw2 = (duw)dxg2.kbs().aad(sFGUID);
        SFVector3 sFVector3 = duw2.getPosition();
        SFVector3 sFVector32 = this.bey.akm(sFVector3);
        if (sFVector32.z < 0.0f || sFVector32.z > 1.0f) {
            this.all();
            return;
        }
        nir nir2 = duw2.getRotation();
        SFVector3 sFVector33 = this.Camera.getRotation().akc(new SFVector3(1.0f, 0.0f, 0.0f));
        sFVector33.add(sFVector3);
        SFVector3 sFVector34 = this.bey.akm(sFVector33);
        sFVector34.subtract(sFVector32);
        float f3 = 1.0f / (float)Math.sqrt(sFVector34.x * sFVector34.x + sFVector34.y * sFVector34.y);
        int n = -1;
        for (int i = 0; i < 3; ++i) {
            SFVector3 sFVector35 = null;
            sFVector35 = i == 0 ? new SFVector3(0.4f * f3, 0.0f, 0.0f) : (i == 1 ? new SFVector3(0.0f, 0.4f * f3, 0.0f) : new SFVector3(0.0f, 0.0f, 0.4f * f3));
            if (this.bfg) {
                sFVector35 = nir2.akc(sFVector35);
            }
            SFVector3 sFVector36 = sFVector35.createCopy();
            sFVector36.add(sFVector3);
            SFVector3 sFVector37 = this.bey.akm(sFVector36);
            SFVector3 sFVector38 = sFVector37.createCopy();
            sFVector38.subtract(sFVector32);
            sFVector38.z = 0.0f;
            SFVector3 sFVector39 = sFVector38.createCopy();
            sFVector39.z += 0.1f;
            SFVector3 sFVector310 = SFVector3.cross(sFVector38, sFVector39);
            sFVector310.normalize();
            float f4 = -sFVector310.x * sFVector32.x - sFVector310.y * sFVector32.y - sFVector310.z * sFVector32.z;
            float f5 = sFVector310.x * f + sFVector310.y * f2 + f4;
            float f6 = f - sFVector32.x;
            float f7 = f2 - sFVector32.y;
            float f8 = f6 * sFVector38.x + f7 * sFVector38.y;
            float f9 = sFVector38.length();
            f8 /= f9;
            if ((double)Math.abs(f5) < 0.04 && f8 >= 0.0f && f8 <= f9) {
                n = i;
                if (!this.bfb) {
                    this.bfc = new SFVector2(sFVector32.x, sFVector32.y);
                    this.bfd = new SFVector2(sFVector38.x, sFVector38.y);
                    this.bfe = sFVector35.createCopy();
                    this.bff = f8;
                }
            }
            mlq mlq2 = (mlq)this.MessageDelegator.aae(264);
            mlq2.bmcn = 2;
            mlq2.bmco = new SFVector2[14];
            mlq2.bmco[0] = new SFVector2(sFVector32.x, sFVector32.y);
            mlq2.bmco[1] = new SFVector2(sFVector37.x, sFVector37.y);
            SFVector3 sFVector311 = sFVector310.createCopy();
            sFVector311.multiply(0.05f);
            sFVector311.add(sFVector37);
            SFVector3 sFVector312 = sFVector38.createCopy();
            sFVector312.multiply(-0.3f);
            sFVector311.add(sFVector312);
            SFVector3 sFVector313 = sFVector310.createCopy();
            sFVector313.multiply(-0.05f);
            sFVector313.add(sFVector37);
            sFVector313.add(sFVector312);
            mlq2.bmco[2] = new SFVector2(sFVector311.x, sFVector311.y);
            mlq2.bmco[3] = new SFVector2(sFVector37.x, sFVector37.y);
            mlq2.bmco[4] = new SFVector2(sFVector313.x, sFVector313.y);
            mlq2.bmco[5] = new SFVector2(sFVector37.x, sFVector37.y);
            mlq2.bmco[6] = new SFVector2(sFVector32.x, sFVector32.y);
            for (int j = 0; j < 7; ++j) {
                SFVector2 sFVector2 = new SFVector2(sFVector310.x, sFVector310.y);
                sFVector2.x = (float)((double)sFVector2.x * 0.005);
                sFVector2.y = (float)((double)sFVector2.y * 0.005);
                SFVector2 sFVector22 = mlq2.bmco[j];
                mlq2.bmco[j + 7] = new SFVector2(sFVector2.x, sFVector2.y);
                mlq2.bmco[j + 7].add(sFVector22);
                sFVector22.x -= sFVector2.x;
                sFVector22.y -= sFVector2.y;
            }
            mlq2.ahm(this.bex[i]);
            mlq2.blu(this.GUID);
            mlq2.bjk(false);
            this.ben.aaa(mlq2);
        }
        if (n != this.bfa && !this.bfb) {
            if (this.bfa != -1) {
                mlq mlq3 = (mlq)this.MessageDelegator.aae(264);
                mlq3.Color = sFColorRGBAArray[this.bfa];
                mlq3.bmcn = 16;
                mlq3.ahm(this.bex[this.bfa]);
                mlq3.blu(this.GUID);
                mlq3.bjk(false);
                this.ben.aaa(mlq3);
            }
            if (n != -1) {
                mlq mlq4 = (mlq)this.MessageDelegator.aae(264);
                mlq4.Color = new SFColorRGBA(1.0f, 1.0f, 0.0f, 1.0f);
                mlq4.bmcn = 16;
                mlq4.ahm(this.bex[n]);
                mlq4.blu(this.GUID);
                mlq4.bjk(false);
                this.ben.aaa(mlq4);
            }
            this.bfa = n;
        }
    }

    private void alo() {
        if (!this.bez) {
            return;
        }
        if (!this.bfb) {
            return;
        }
        if (this.bam) {
            return;
        }
        float f = (float)this.bbu / (float)SFDarkfallConfig.bpja;
        float f2 = (float)this.bbv / (float)SFDarkfallConfig.bpjb;
        f2 = 1.0f - f2;
        f *= 2.0f;
        f2 *= 2.0f;
        float f3 = (f -= 1.0f) - this.bfc.x;
        float f4 = (f2 -= 1.0f) - this.bfc.y;
        float f5 = f3 * this.bfd.x + f4 * this.bfd.y;
        float f6 = this.bfd.length();
        float f7 = (f5 /= f6) - this.bff;
        this.bff = f5;
        SFVector3 sFVector3 = this.bfe.createCopy();
        sFVector3.multiply(f7 / f6);
        SFGUID sFGUID = this.bcq.jvu();
        if (SFWorldbuilderGlobals.zvd != null && sFGUID != null) {
            gda gda2 = (gda)this.MessageDelegator.aap(1025, this.GUID, sFGUID);
            gda2.cqj(2);
            gda2.setPosition(sFVector3);
            gda2.setRotation(new nir());
            this.MessageDelegator.abc(gda2);
        }
    }

    private void alp() {
        moj moj2 = (moj)this.MessageDelegator.aae(4098);
        moj2.yqa = this.bbu;
        moj2.yqb = this.bbv;
        moj2.bmph = this.bav;
        moj2.bmpi = this.ban;
        moj2.bmpj = this.bao;
        moj2.blu(this.GUID);
        this.ben.aaa(moj2, this.vnq, null);
    }

    public void alq() {
        bps bps2 = this.ajy();
        SFGUID sFGUID = null;
        for (int i = 0; i < bps2.esm().size(); ++i) {
            List list;
            SFObject sFObject = (SFObject)bps2.esm().get(i);
            if (i == 0 && (list = (List)SFWorldbuilderGlobals.bvyw.get(sFGUID = sFObject.getGUID())) != null) {
                for (SFGUID sFGUID2 : list) {
                    SFWorldbuilderGlobals.bvyx.remove(sFGUID2);
                }
                SFWorldbuilderGlobals.bvyw.remove(sFGUID);
            }
            SFWorldbuilderGlobals.bvyx.put(sFObject.getGUID(), sFGUID);
        }
        SFWorldbuilderGlobals.syh();
    }

    public void alr() {
        bps bps2 = this.ajy();
        for (SFObject sFObject : bps2.esm()) {
            SFWorldbuilderGlobals.bvyx.remove(sFObject.getGUID());
        }
        SFWorldbuilderGlobals.syh();
    }

    public void aco(int n) {
        if (ops.byfo == null) {
            return;
        }
        if (n == ops.byfo.byfn.size()) {
            ops.byfo.tpl();
            return;
        }
        while (ops.byfo.ecz(n)) {
            if (++n != ops.byfo.byfn.size()) continue;
            ops.byfo.tpl();
            return;
        }
        mpo mpo2 = (mpo)this.MessageDelegator.aag(27);
        mpo2.qno = ops.byfo.ecy(n);
        mpo2.bmuh = n;
        mpo2.blu(this.GUID);
        this.MessageDelegator.aaa(mpo2);
    }

    public void aab(String string, int n, int n2) {
        this.bbu = n;
        this.bbv = n2;
        this.bau = 5;
        this.bes = string;
        this.ajz();
    }
}

