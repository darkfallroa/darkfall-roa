// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Point;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFMinimapGeneratorConfig;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFPoint;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals$WorldbuilderModes;

public class bkm
extends esw
implements lct {
    List cxH = kvs.cgy();
    private double cxI = 0.7853981633974483;
    private double cxJ = 0.3141592653589793;
    private double cxK = 0.0;
    private int cxL = 0;
    private int cxM = 4;
    protected boolean cxN = false;
    protected boolean cxO = false;
    protected boolean cxP = false;
    protected boolean cxQ = false;
    protected boolean cxR = false;
    protected boolean cxS = false;
    private double cxT = 0.0;
    private SFGameTime CurrentTime = null;
    private float cxU = 0.2f;
    private int cxV = 0;
    private boolean cxW = false;
    private boolean cxX = false;
    private boolean cxY = false;
    private boolean cxZ = false;
    private boolean cya = false;
    private boolean cyb = false;
    private boolean cyc = false;
    boolean vJ = true;
    private final float cyd = 0.2f;
    private float cye = 0.2f;
    private boolean cyf = true;
    private final float cyg = 750.0f;
    private boolean cyh = false;
    private boolean blb = false;
    private boolean cyi = false;
    private boolean cyj = false;
    private float cyk = 0.0f;
    private float cyl = 0.0f;
    private float cym = 0.0f;
    private float cyn = 0.0f;
    private float cyo = 0.0f;
    private float cyp = 10.0f;
    private boolean cyq = false;
    private SFGUID cyr = null;
    private gqz Camera = null;
    protected boolean agX = true;
    private boolean cys = false;
    private int cyt = 0;
    private int cyu = 0;
    protected final String[] cyv = new String[]{"Active Axis: [X] ", "Active Axis: [Y] ", "Active Axis: [Z] "};
    private int cyw = 1;
    private int cyx = 0;
    private int cyy = 1;
    private int cyz = 2;
    private String cyA = "[SHIFT]";
    private String cyB = "[CTRL]";
    private boolean cyC = false;
    private boolean cyD = true;
    private SFGUID cyE = null;
    private SFGUID cyF = null;
    private SFGUID cyG = null;
    private String cyH = null;
    private boolean cyI = false;
    private boolean cyJ = false;
    private boolean cyK = false;
    private boolean cyL = false;
    private boolean cyM = false;
    private boolean cyN = false;
    private boolean cyO = false;
    private ecl cyP = null;
    private gxk cyQ;
    private boolean cyR = false;
    private int cyS = 0;
    private int cyT = 3;
    private List cyU = kvs.cgy();
    private boolean cyV = false;
    private int cyW = 10;
    private int cyX = 5;
    private int cyY = 0;
    private int cyZ = 4;
    private String cza = null;
    private String czb = null;
    private String czc = null;
    protected SFGUID czd = null;
    protected SFGUID cze = null;
    protected SFGUID czf = null;
    protected SFGUID czg = null;
    protected SFGUID czh = null;
    protected SFGUID czi = null;
    protected boolean czj = true;
    protected boolean czk = true;
    protected boolean czl = true;
    protected boolean czm = true;
    protected boolean czn = true;
    protected SFGUID FontGUID = null;
    private SFVector3 ajg = null;
    private SFVector3 czo = null;
    private SFVector3 czp = null;
    private SFVector3 czq = null;
    private String czr = "ShaderSelected.xml";
    private String czs = "ShaderSelected.xml";
    private String czt = "shaderselectededit.xml";
    private boolean czu;
    private boolean czv = true;
    private Point czw = new Point();
    private boolean czx;
    private SFGUID czy;
    private SFGUID czz;
    private SFGUID czA;
    private SFGUID czB;
    private float czC = 200.0f;
    private String czD;
    private boolean czE = false;
    private boolean czF = true;
    private epl czG;
    private SFWorldbuilderGlobals$WorldbuilderModes czH = SFWorldbuilderGlobals$WorldbuilderModes.CAMERA_CONTROL;
    private boolean czI;
    private boolean czJ = false;
    private boolean czK = false;
    private Map czL = kvs.cgz();
    private lip czM = null;
    private cln czN = null;
    private Integer czO = null;
    private Integer czP = null;
    private int czQ = 0;
    private aix czR = null;
    private String czS = null;
    private DecimalFormat csJ = new DecimalFormat("###.####");
    List czT = kvs.cgy();
    int czU = 0;
    SFGUID czV = null;
    private SFGUID[] czW = new SFGUID[3];
    eii czX = null;
    boolean czY = false;
    int czZ = -1;
    boolean cAa = false;
    SFVector2 cAb = null;
    SFVector2 cAc = null;
    SFVector3 cAd = null;
    float cAe = 0.0f;
    boolean cAf = true;

    public bkm() {
        this.csJ.setMinimumIntegerDigits(3);
        this.csJ.setMinimumFractionDigits(5);
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.Initialized = true;
            if (this.ObserverObjects != null && !this.ObserverObjects.isEmpty()) {
                this.cyr = (SFGUID)this.ObserverObjects.get(0);
                dkh.c(1, "[SFWorldBuilderLogic]", "Got CameraGUID: " + this.cyr);
            }
            lvd.crd().a(this);
            this.czN = new cln(this.MessageDelegator, this.GUID);
            this.Qc();
            if (act.afX != null) {
                act.afX.a(new dgz(this));
                act.afX.a(new dha(this));
            }
        }
    }

    public cln Pj() {
        return this.czN;
    }

    @Override
    public void addRelation(abg abg2) {
        if (abg2.getRelationType() == 1025) {
            this.cyr = abg2.rH();
            this.ru();
        }
    }

    @Override
    public void setMessageDelegator(exv exv2) {
        this.MessageDelegator = exv2;
    }

    public SFGUID Pk() {
        return this.cyr;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.CurrentTime = sFGameTime;
        if (this.vJ) {
            this.vJ = false;
            this.ru();
            this.PB();
            this.Pl();
            this.createFont();
            this.cyQ = new gxk();
            this.cyQ.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.cyQ);
            ghm ghm2 = (ghm)this.MessageDelegator.eg(9);
            ghm2.i(this.getGUID());
            ghm2.wf(1);
            ghm2.it(this.czE);
            this.MessageDelegator.a(ghm2);
        }
        this.Qe();
        this.Qf();
        if (this.czT.size() > 0) {
            if (sFGameTime.TickCount - this.czU > 1 && this.czT.size() > 0) {
                this.cZ((SFGUID)this.czT.get(0));
                this.czT.remove(0);
                this.czU = sFGameTime.TickCount;
            }
            return;
        }
        if (act.agq == SFWorldbuilderGlobals$WorldbuilderModes.PAINT_VEGETATION && this.czG == null) {
            this.PS();
        }
        if (this.czI) {
            if (this.czG != null) {
                this.MessageDelegator.bv(this.czG.getGUID());
                this.czG = null;
            }
            this.czI = false;
        }
        if (!this.cyU.isEmpty()) {
            if (!this.cyV) {
                this.cyV = true;
            } else {
                while (!this.cyU.isEmpty()) {
                    dkh.c(0, "spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFWorldbuilderLogic", "doTick() : Sending AsynchronousMessage at tick [" + this.CurrentTime.TickCount + "]");
                    this.MessageDelegator.w((SFMessageBase)this.cyU.remove(0));
                }
                this.cyV = false;
            }
        }
        this.Pq();
        if (this.czu) {
            cjo.dGQ.cvB();
        }
        this.Pn();
        this.PE();
        this.PG();
        this.cX(false);
        this.PH();
        this.PF();
        if (!this.czx) {
            this.Po();
        }
        if (act.agq == SFWorldbuilderGlobals$WorldbuilderModes.ATTACHPOINT_EDIT && this.agX) {
            if (act.aha != null && act.ahb != null) {
                this.a(sFGameTime, false);
            }
        } else if (act.agr != null && this.agX) {
            this.p(sFGameTime);
        } else {
            this.o(sFGameTime);
        }
        if (this.Camera != null) {
            this.czo = this.ajg;
            this.czp = this.czq;
            act.agL = new SFVector3(this.Camera.getPosition());
            act.agM = new SFVector3(this.Camera.uX());
            this.ajg = new SFVector3(act.agL);
            this.czq = new SFVector3(act.agM);
        }
        this.cyE = act.agr;
        this.cyF = act.ags;
        this.cyG = act.agt;
        this.cyH = this.cza;
        if (this.cyR) {
            --this.cyS;
            if (this.cyS == 0) {
                this.cyQ.dD(act.agr);
                this.cyR = false;
            }
        }
        if (act.agr != null && this.agX) {
            if (this.cxN && this.cyQ.blq() != 2) {
                this.cyQ.xZ(2);
            } else if (!this.cxN && this.cyQ.blq() != 1) {
                this.cyQ.xZ(1);
            }
            if (!this.czu && this.cxN && this.cyQ.blq() == 2) {
                cjo.dGQ.cvB();
            }
        }
        this.Qg();
        if (act.agq == SFWorldbuilderGlobals$WorldbuilderModes.TERRAIN_EDIT_MESH) {
            this.Qh();
        }
    }

    private void Pl() {
        kim kim2 = new kim();
        kim2.y(SFGUID.DUMMY_GUID);
        kim2.i(SFGUID.DUMMY_GUID);
        kim2.Hm(2);
        kim2.nL(false);
        this.MessageDelegator.a(kim2);
        cvl cvl2 = new cvl();
        cvl2.y(SFGUID.DUMMY_GUID);
        cvl2.i(this.getGUID());
        cvl2.mx(512);
        cvl2.ec(0.0f);
        this.MessageDelegator.a(cvl2);
    }

    public String Pm() {
        String string = null;
        string = "[" + act.agq.name() + "]";
        string = string + this.cyv[this.cyw];
        if (this.cxN) {
            string = string + this.cyA;
        }
        if (this.cxO) {
            string = string + this.cyB;
        }
        string = string + " | MoveSpeed [" + this.cye + "]";
        return string;
    }

    private void Pn() {
        if (this.cxV == 1 || this.cxV == 3 || this.cxV == 4) {
            this.Pr();
        } else if (this.cxV == 2) {
            this.Ps();
        }
        this.cxV = 0;
    }

    private void ru() {
        if (this.cyr != null) {
            this.Camera = (gqz)this.MessageDelegator.br(this.cyr);
            if (this.Camera == null) {
                dkh.c(5, this.getClass().getName(), "Could not find CameraObject !");
            } else {
                bvd.cyr = this.cyr;
            }
        }
    }

    private void Po() {
        if (this.Camera != null) {
            bvd.cyr = this.Camera.getGUID();
            ezy ezy2 = new ezy();
            ezy2.setGUID(this.MessageDelegator.DT());
            ezy2.setPosition(new SFVector3(this.Camera.getPosition()));
            ezy2.setRotation(this.Camera.getRotation());
            this.MessageDelegator.a(ezy2);
            this.czx = true;
        }
    }

    public void a(lip lip2) {
        SFGUID sFGUID = null;
        sFGUID = bvd.cZb != null ? bvd.cZb : bvd.cZc;
        int n2 = 8;
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, sFGUID);
        gmp2.setDuration(lip2.getDuration());
        gmp2.setTargetPosition(lip2.getTargetPosition());
        if (lip2.getSourcePosition() != null) {
            gmp2.setSourcePosition(lip2.getSourcePosition());
            n2 |= 2;
        }
        if (lip2.getSourceRotation() != null) {
            gmp2.setSourceRotation(lip2.getSourceRotation());
            n2 |= 4;
        }
        if (lip2.cmd() != null) {
            gmp2.setSourceObjectGUID(lip2.cmd());
            n2 |= 1;
        }
        gmp2.setSpecialEffectType(lip2.es());
        gmp2.setTargetObjectGUID(lip2.et());
        gmp2.wC(n2);
        gmp2.ku(true);
        this.MessageDelegator.w(gmp2);
        this.czM = lip2;
    }

    private void a(ecw ecw2) {
        if (this.czM == null) {
            return;
        }
        if (!this.czM.cmc()) {
            return;
        }
        if (ecw2.MainObjectGUID != null) {
            jdj jdj2 = (jdj)this.MessageDelegator.ef(2308);
            jdj2.i(this.GUID);
            jdj2.b(true);
            jdj2.ey(true);
            jdj2.nE(true);
            jdj2.setPosition(this.czM.getTargetPosition());
            jdj2.setRotation(this.czM.getSourceRotation());
            SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 1.0f);
            jdj2.setStartDirection(sFVector3);
            jdj2.p(1000.0f);
            jdj2.q(60.0f);
            jdj2.iE(this.czM.getVelocity());
            jdj2.r((float)this.MessageDelegator.yx().TotalTime);
            jdj2.f(false);
            jdj2.i(false);
            jdj2.a(new SFGUID[0]);
            jdj2.g(true);
            jdj2.c(ecw2.MainObjectGUID);
            jdj2.cy(ecw2.MainObjectGUID);
            this.MessageDelegator.a(jdj2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        int n2 = sFMessageBase.caC();
        switch (n2) {
            case 13059: {
                this.a((ecw)sFMessageBase);
                break;
            }
            case 2839: {
                this.b((cms)sFMessageBase);
                break;
            }
            case 2838: {
                this.a((fg)sFMessageBase);
                break;
            }
            case 4097: {
                dkh.c(0, this.getClass().getName(), "Got WorldbuilderControlMessage!");
                this.b((gky)sFMessageBase);
                break;
            }
            case 11527: {
                this.b((fmo)sFMessageBase);
                break;
            }
            case 3330: {
                this.a((iln)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(iln iln2) {
        if (act.agt != null) {
            dkg dkg2 = (dkg)this.MessageDelegator.ef(2820);
            dkg2.ob(dkg.ets);
            dkg2.d(iln2.bFW());
            dkg2.c(iln2.aj());
            dkg2.i(this.GUID);
            this.MessageDelegator.a(dkg2);
        }
    }

    private void b(fmo fmo2) {
        dkh.c(0, "SFWorldbuilderLogic", "handleLoadedObjectMessage() Got it!");
        Object object = fmo2.ghI;
        if (object instanceof kof) {
            ((kof)object).setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a((kof)object);
        } else {
            dkh.c(5, "SFWorldbuilderLogic", "handleLoadedObjectMessage() ObjectType [" + object.getClass().getName() + "] not supported!! Must be a child of the SFObjetc superclass");
            assert (false);
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (this.czN.d(sFResponseBase)) {
            return;
        }
        switch (sFResponseBase.azW()) {
            case 4866: {
                this.handleLineContainmentResponse((bpi)sFResponseBase);
                break;
            }
            case 4868: {
                this.a((bwu)sFResponseBase);
                break;
            }
            case 5379: {
                this.a((gij)sFResponseBase);
                break;
            }
            default: {
                dkh.c(5, this.getClass().getName(), "receiveResponse() : Received unknown ResponseType = " + sFResponseBase.azW());
            }
        }
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        dkh.c(0, "SFWorldbuilderLogic", "receiveResourceResponse() GOT ONE!");
        if (sFResourceResponseBase.aFn() == 8) {
            if (((csa)sFResourceResponseBase).getResult() != 0) {
                dkh.c(5, "SFWorldbuilderLogic", "receiveResourceResponse() ERROR loading Tile " + ((csa)sFResourceResponseBase).ajk() + " !!");
                return;
            }
        } else if (sFResourceResponseBase.aFn() == 13) {
            ejz ejz2 = (ejz)sFResourceResponseBase;
            gxw.hNc.a(ejz2.fpP, ejz2);
            this.ik(ejz2.fpP + 1);
            return;
        }
        super.receiveResourceResponse(sFResourceResponseBase);
    }

    private void a(bwu bwu2) {
        act.ahd.add(bwu2);
        if (bwu2.getResult() != 0) {
            dkh.c(4, this.getClass().getSimpleName(), "receiveResponse() : ErrorCode for RayContainmentResponse = " + bwu2.getResult());
            return;
        }
        for (int i2 = 0; i2 < bwu2.Yl().length; ++i2) {
            if (!bwu2.Yl()[i2]) continue;
            SFVector3 sFVector3 = bwu2.Ym()[i2];
            this.cO(sFVector3.y);
            this.czC = sFVector3.y;
        }
    }

    private SFGUID cY(SFGUID sFGUID) {
        SFGUID sFGUID2 = new SFGUID(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID(), 0);
        guv guv2 = ((guv)this.MessageDelegator).bkz().bu(sFGUID2);
        for (kof kof2 : guv2.bky()) {
            gqn gqn2;
            if (!(kof2 instanceof gqn) || !(gqn2 = (gqn)kof2).ic(sFGUID)) continue;
            return gqn2.getGUID();
        }
        return null;
    }

    private void Pp() {
        gqn gqn2 = this.Pq();
        SFObjectSpaceManager sFObjectSpaceManager = ((guv)this.MessageDelegator).bkz();
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
        int n2 = 0;
        SFVector3 sFVector32 = null;
        for (kof kof2 : gqn2.bih()) {
            if (!(kof2 instanceof bnz)) continue;
            bnz bnz2 = (bnz)((Object)kof2);
            sFVector3.add(bnz2.getPosition());
            ++n2;
        }
        if (n2 > 0) {
            sFVector3.multiply(1.0f / (float)n2);
        }
        if (sFVector32 == null) {
            sFVector32 = new SFVector3(0.0f, 0.0f, 0.0f);
        }
        gqn2.i(sFVector3, sFVector32);
        izh izh2 = (izh)sFObjectSpaceManager.br(this.cyQ.blp());
        izh2.i(sFVector3, sFVector32);
        gqn2.bil();
    }

    public void cZ(SFGUID sFGUID) {
        Object object;
        SFGUID sFGUID2 = this.de(sFGUID);
        if (!sFGUID2.equals(this.Pq().getGUID())) {
            sFGUID = sFGUID2;
        }
        SFGUID sFGUID3 = act.agr;
        gqn gqn2 = this.Pq();
        if (SFGUID.equal(sFGUID3, sFGUID)) {
            return;
        }
        SFObjectSpaceManager sFObjectSpaceManager = ((guv)this.MessageDelegator).bkz();
        if (!sFGUID3.equals(gqn2.getGUID())) {
            this.dd(gqn2.getGUID());
        }
        lvd.crd().cre();
        if (!sFGUID3.equals(gqn2.getGUID())) {
            object = sFObjectSpaceManager.br(sFGUID3);
            if (object == null) {
                dkh.c(5, this.getClass().getName(), "addObjectToMultiSelection() : Object with guid " + sFGUID3 + " has been removed ");
                return;
            }
            gqn2.a((kof)object);
        }
        gqn2.bim();
        if (gqn2.ic(sFGUID)) {
            gqn2.bv(sFGUID);
            this.b(sFGUID, "ShaderDefault.xml", true);
            if (gqn2.bih().size() == 1) {
                object = ((kof)gqn2.bih().get(0)).getGUID();
                gqn2.bv((SFGUID)object);
                this.dd((SFGUID)object);
            } else {
                this.Pp();
                object = sFObjectSpaceManager.br(sFGUID);
                if (object == null) {
                    dkh.c(5, this.getClass().getName(), "addObjectToMultiSelection() : object with guid " + sFGUID + " is null");
                    return;
                }
                if (object instanceof izh) {
                    izh izh2 = (izh)object;
                    izh2.i(izh2.getPosition(), izh2.getRotation().bPb());
                }
            }
        } else {
            object = sFObjectSpaceManager.br(sFGUID);
            if (object == null) {
                dkh.c(5, this.getClass().getName(), "addObjectToMultiSelection() : object with guid  " + sFGUID + " does not exist ");
                return;
            }
            gqn2.a((kof)object);
            this.Pp();
            this.b(gqn2.getGUID(), this.czr, false);
        }
    }

    private void handleLineContainmentResponse(bpi bpi2) {
        Integer n2 = (Integer)this.czL.get(bpi2.gJ());
        if (n2 != null) {
            this.czL.remove(bpi2.gJ());
        }
        SFGUID[] sFGUIDArray = bpi2.cKp;
        float[] fArray = bpi2.cKr;
        if (sFGUIDArray == null) {
            dkh.c(4, this.getClass().getName(), "Didnt hit? Result [" + bpi2.getResult() + "] , GUIDs is null!");
            return;
        }
        if (sFGUIDArray.length == 0) {
            if (act.agq == SFWorldbuilderGlobals$WorldbuilderModes.OBJECT_CONTROL && n2 == 1 && !this.cxR) {
                this.dd(null);
            }
            dkh.c(4, this.getClass().getName(), "Didnt hit? Result [" + bpi2.getResult() + "] , Nr OF Objects [" + sFGUIDArray.length + "]");
            return;
        }
        if (n2 == 5) {
            if (bpi2.cKs.length > 0 && this.czS != null) {
                String[] stringArray = this.czS.split("\n");
                for (int i2 = 0; i2 < stringArray.length; ++i2) {
                    String string = stringArray[i2];
                    gky gky2 = (gky)this.MessageDelegator.a(4097, this.GUID, this.GUID);
                    gky2.wu(1);
                    gky2.setFileName(string.toLowerCase());
                    gky2.setPosition(bpi2.cKs[0]);
                    this.cyP.receiveMessage(gky2);
                }
                this.czS = null;
            }
            return;
        }
        if (act.agq == SFWorldbuilderGlobals$WorldbuilderModes.PAINT_VEGETATION) {
            if (n2 == 3) {
                this.c(bpi2);
            }
        } else if (act.agq == SFWorldbuilderGlobals$WorldbuilderModes.PAINT_OBJECT) {
            if (n2 == 3) {
                this.b(bpi2);
            }
        } else if (act.agq == SFWorldbuilderGlobals$WorldbuilderModes.OBJECT_CONTROL) {
            if (n2 == 1) {
                if (this.cxS && iav.iIh != null && iav.iIh.isVisible()) {
                    if (bpi2.cKs.length > 0) {
                        SFVector3 sFVector3 = bpi2.cKs[0];
                        iav.iIh.a(false, sFVector3);
                    }
                    return;
                }
                SFGUID sFGUID = sFGUIDArray[0];
                SFObjectSpaceManager sFObjectSpaceManager = ((guv)this.MessageDelegator).bkz();
                kof kof2 = sFObjectSpaceManager.br(sFGUID);
                if (kof2 != null) {
                    if (kof2.getObjectDescriptionFilename().toLowerCase().contains("terrain_")) {
                        if (!this.cxR) {
                            this.dd(null);
                        }
                        return;
                    }
                    if (kof2 instanceof hgd || kof2 instanceof isp) {
                        return;
                    }
                }
                if (zv.aA(sFGUID.getOSGUID())) {
                    return;
                }
                dkh.c(0, this.getClass().getName(), "Recieved LineContainment Response. Hit Object: " + act.agr + " (" + sFGUIDArray[0] + "), Distance: " + fArray[0] + ".");
                if (act.agz || act.ags != null && act.ags.equalsObjectSpace(sFGUID)) {
                    SFGUID sFGUID2 = act.sS();
                    boolean bl2 = false;
                    if (!this.cxR || sFGUID2 == null) {
                        bl2 = this.dd(sFGUID);
                    } else if (!sFGUID.equals(sFGUID2)) {
                        this.cZ(sFGUID);
                        bl2 = true;
                    }
                    if (bl2) {
                        this.da(sFGUID);
                    }
                    if (bl2 && act.agi) {
                        this.czU = this.MessageDelegator.yx().TickCount;
                        this.czT.clear();
                        SFGUID sFGUID3 = (SFGUID)act.ahE.get(sFGUID);
                        if (sFGUID3 != null) {
                            List list = (List)act.ahD.get(sFGUID3);
                            for (SFGUID sFGUID4 : list) {
                                if (sFGUID4.equals(sFGUID)) continue;
                                this.czT.add(sFGUID4);
                            }
                            return;
                        }
                    }
                } else {
                    dkh.c(0, this.getClass().getName(), "Selected GUID[" + sFGUID + "] is not in active OS, or ActiveObjectSpaceGUID [" + act.ags + "] is null");
                }
            }
        } else {
            dkh.c(5, this.getClass().getName(), "handleLineContainmentRsponse() Invalid worldbuilder mode ");
        }
    }

    private void da(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        kof kof2 = this.MessageDelegator.aKm().bkz().br(sFGUID);
        if (kof2 == null) {
            return;
        }
        if (kof2.getObjectType() == 144 && ims.iXQ != null) {
            ibx ibx2 = (ibx)kof2;
            ims.iXQ.c(ibx2);
        }
    }

    private void b(bpi bpi2) {
        SFGUID sFGUID = this.cyQ.blp();
        if (act.agr == null) {
            return;
        }
        SFVector3 sFVector3 = this.d(bpi2);
        if (sFVector3 == null) {
            return;
        }
        if (!this.czJ) {
            lvd.crd().ab(act.agr, this.cyQ.blp());
            this.czJ = true;
        }
        if (act.agr != null && sFGUID != null) {
            enl enl2 = (enl)this.MessageDelegator.a(1025, this.GUID, sFGUID);
            enl2.qT(8);
            enl2.setPosition(sFVector3);
            enl2.setRotation(new jei());
            enl2.hr(true);
            this.MessageDelegator.d(enl2);
        }
    }

    private void c(bpi bpi2) {
        SFVector3 sFVector3 = this.d(bpi2);
        if (sFVector3 == null) {
            return;
        }
        if (this.czG != null) {
            this.czG.setPosition(sFVector3);
        }
    }

    private SFVector3 d(bpi bpi2) {
        SFGUID sFGUID = null;
        SFGUID[] sFGUIDArray = bpi2.cKp;
        int n2 = 0;
        for (SFGUID sFGUID2 : sFGUIDArray) {
            kof kof2 = ((guv)this.MessageDelegator).bkz().br(sFGUID2);
            if (kof2 instanceof izh && kof2.getObjectDescriptionFilename().contains("terrain_")) {
                sFGUID = sFGUID2;
                break;
            }
            ++n2;
        }
        if (act.agq != SFWorldbuilderGlobals$WorldbuilderModes.PAINT_VEGETATION) {
            n2 = 0;
            float f2 = 1000000.0f;
            int n3 = -1;
            for (float f3 : bpi2.cKr) {
                SFGUID sFGUID3 = this.de(sFGUIDArray[n2]);
                if ((f3 < f2 || n3 == -1) && !sFGUID3.equals(act.agr)) {
                    f2 = f3;
                    n3 = n2;
                }
                ++n2;
            }
            if (n3 == -1) {
                return null;
            }
            n2 = n3;
            sFGUID = sFGUIDArray[n3];
        }
        if (sFGUID == null) {
            dkh.c(4, "SFWorldbuilderLogic", "processHitResponseAsVegetationPaint() Terrain not in GUID list. Size = " + bpi2.cKp.length);
            return null;
        }
        act.agt = sFGUID;
        if (this.czG != null) {
            this.czG.gl(sFGUID);
        }
        SFVector3 sFVector3 = bpi2.cKs[n2];
        return sFVector3;
    }

    private boolean db(SFGUID sFGUID) {
        kof kof2 = this.MessageDelegator.aKm().bkz().br(sFGUID);
        if (kof2 == null) {
            return false;
        }
        return kof2.getObjectType() != 142;
    }

    private void dc(SFGUID sFGUID) {
        if (sFGUID != null) {
            SFGUID sFGUID2 = this.cyP.r(sFGUID, 2);
            if (sFGUID2 != null && !sFGUID2.equals(sFGUID)) {
                this.cyQ.dD(null);
                aon aon2 = (aon)this.MessageDelegator.a(1027, this.GUID, sFGUID2);
                aon2.eE(aon.aMj);
                aon2.c(sFGUID);
                this.cyU.add(aon2);
                this.dd(sFGUID2);
            } else if (this.cyP.r(sFGUID, 1) == null) {
                gqn gqn2 = this.Pq();
                if (gqn2.getGUID().equals(sFGUID)) {
                    for (kof kof2 : gqn2.bih()) {
                        aon aon3 = (aon)this.MessageDelegator.a(1027, this.GUID, kof2.getGUID());
                        aon3.eE(aon.aMj);
                        aon3.c(kof2.getGUID());
                        if (!this.db(kof2.getGUID())) continue;
                        this.cyU.add(aon3);
                    }
                    this.cyQ.dD(null);
                    this.dd(null);
                } else {
                    this.cyQ.dD(null);
                    aon aon4 = (aon)this.MessageDelegator.a(1027, this.GUID, sFGUID);
                    aon4.eE(aon.aMj);
                    aon4.c(sFGUID);
                    if (this.db(sFGUID)) {
                        this.cyU.add(aon4);
                        this.dd(null);
                        lvd.crd().mY(sFGUID);
                    }
                }
            }
            lvd.crd().mX(sFGUID);
        } else {
            dkh.print("Selected Object is NULL!");
        }
    }

    public gqn Pq() {
        kof kof2;
        if (this.cyP == null) {
            return null;
        }
        guv guv2 = (guv)this.MessageDelegator;
        gqn gqn2 = null;
        if (this.czV != null && (kof2 = guv2.br(this.czV)) != null && kof2 instanceof gqn) {
            gqn2 = (gqn)kof2;
        }
        if (gqn2 == null) {
            gqn2 = this.cyP.fW(guv2.getGUID());
            this.czV = gqn2.getGUID();
            gqn2.kH(true);
        }
        return gqn2;
    }

    public void cV(boolean bl2) {
        this.czr = bl2 ? this.czt : this.czs;
        this.b(act.agr, this.czr, false);
    }

    public boolean dd(SFGUID sFGUID) {
        Object object;
        if (sFGUID != null) {
            object = ((guv)this.MessageDelegator).bkz().br(sFGUID);
            if (object == null) {
                dkh.c(5, this.getClass().getSimpleName(), "setSelectedObject() : Found no Object for GUID " + sFGUID + " !");
            } else if (((kof)object).getObjectDescriptionFilename().toLowerCase().contains("terrain_")) {
                dkh.c(0, this.getClass().getSimpleName(), "setSelectedObject() : Not Selecting Terrain object (" + ((kof)object).getObjectDescriptionFilename() + ")");
                this.dd(null);
                return false;
            }
        }
        this.czr = this.cyP.q(sFGUID, 2) || this.cyP.r(sFGUID, 2) != null ? this.czt : this.czs;
        object = this.de(sFGUID);
        SFGUID sFGUID2 = act.agr;
        gqn gqn2 = this.Pq();
        if (SFGUID.equal(sFGUID2, gqn2.getGUID())) {
            if (!SFGUID.equal((SFGUID)object, gqn2.getGUID())) {
                lvd.crd().cre();
                this.b(gqn2.getGUID(), "shaderdefault.xml", true);
                while (gqn2.bih().size() > 0) {
                    gqn2.bv(((kof)gqn2.bih().get(0)).getGUID());
                }
                gqn2.bim();
            } else {
                return false;
            }
        }
        lvd.crd().mZ(act.agr);
        act.agr = object;
        this.da((SFGUID)object);
        this.PA();
        return true;
    }

    private SFGUID de(SFGUID sFGUID) {
        SFGUID sFGUID2 = null;
        SFGUID sFGUID3 = sFGUID;
        do {
            sFGUID2 = sFGUID3;
        } while ((sFGUID3 = this.cyP.r(sFGUID3, 1)) != null);
        return sFGUID2;
    }

    private void Pr() {
        Point point = new Point(this.cyt, this.cyu);
        dho dho2 = (dho)this.MessageDelegator.ef(2818);
        dho2.fk(true);
        dho2.fl(false);
        dho2.nT(point.x);
        dho2.nU(point.y);
        if (act.agq == SFWorldbuilderGlobals$WorldbuilderModes.PAINT_VEGETATION || act.agq == SFWorldbuilderGlobals$WorldbuilderModes.PAINT_OBJECT) {
            dho2.setLength(2250.0f);
        } else {
            dho2.setLength(750.0f);
        }
        dho2.i(this.GUID);
        dho2.vp(0);
        if (act.agq == SFWorldbuilderGlobals$WorldbuilderModes.PAINT_VEGETATION || act.agq == SFWorldbuilderGlobals$WorldbuilderModes.PAINT_OBJECT) {
            dho2.nR(2);
        } else {
            dho2.nR(1);
        }
        dho2.nS(1);
        dho2.erT = true;
        this.MessageDelegator.a(dho2);
        this.czL.put(dho2.getGUID(), this.cxV);
    }

    private void Ps() {
        if (act.agr != null) {
            Point point = new Point(this.cyt, this.cyu);
            if (point.x < 0 || point.y < 0) {
                String string = "CursorPos invalid!";
                dkh.c(5, this.getClass().getName(), "sendModifyMeshMaterialRequest() : " + string);
                return;
            }
            if (this.czw.equals(point)) {
                return;
            }
            this.czw = new Point(point);
            String string = act.agv;
            gwb gwb2 = (gwb)this.MessageDelegator.ef(3590);
            gwb2.i(this.GUID);
            gwb2.setTextureName(string);
            gwb2.nT(point.x);
            gwb2.nU(point.y);
            gwb2.c(act.agr);
            gwb2.xM(1);
            gwb2.xL(0);
            this.MessageDelegator.a(gwb2);
            dkh.c(0, this.getClass().getName(), "sendModifyMeshMaterialRequest() : Sent SFModifyMeshMaterialRequest for Texture[" + string + "] at Point = " + point + ", SelectedObject = " + act.agr);
        }
    }

    private void b(gky gky2) {
        if (gky2.bfo() == 17) {
            cmv cmv2 = (cmv)this.MessageDelegator.ef(769);
            cmv2.bh(gky2.bfq());
            cmv2.bi(gky2.aj());
            cmv2.i(gky2.bfq());
            cmv2.G(this.MessageDelegator.bk(gky2.bfq()));
            this.MessageDelegator.a(cmv2);
            dkh.c(0, this.getClass().getName(), "Sent REL REQQQQQQQQQQQQQQQQQQQQQ");
        } else if (this.cyP != null) {
            this.cyP.receiveMessage(gky2);
        }
    }

    private void b(cms cms2) {
        if (this.czR != null) {
            this.cxO = false;
            if (!this.czR.a(cms2)) {
                this.MessageDelegator.bv(this.czR.getGUID());
                this.czR = null;
            }
        }
        ffh[] ffhArray = cms2.ahy();
        ffh ffh22 = null;
        int n2 = 0;
        block92: for (ffh ffh22 : ffhArray) {
            if (ffh22 == null) {
                dkh.c(4, "spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFWorldbuilderLogic", "handleKeyInput() : Got a NULL keyEvent!");
                return;
            }
            n2 = ffh22.getScanCode();
            if (ffh22.aOm()) {
                switch (n2) {
                    case 200: {
                        this.cxZ = true;
                        break;
                    }
                    case 208: {
                        this.cya = true;
                        break;
                    }
                    case 203: {
                        this.cxX = true;
                        break;
                    }
                    case 205: {
                        this.cxY = true;
                        break;
                    }
                    case 78: {
                        this.cyb = true;
                        break;
                    }
                    case 74: {
                        this.cyc = true;
                        break;
                    }
                    case 211: {
                        if (this.cxO) {
                            this.PQ();
                            break;
                        }
                        this.dc(act.agr);
                        break;
                    }
                    case 23: {
                        if (this.cyq) {
                            this.cyq = false;
                            break;
                        }
                        this.cyq = true;
                        break;
                    }
                    case 20: {
                        this.czP = this.cyt;
                        break;
                    }
                    case 19: {
                        this.czO = this.cyt;
                        this.cxS = true;
                        break;
                    }
                    case 30: {
                        this.cxQ = true;
                        break;
                    }
                    case 28: 
                    case 46: 
                    case 156: {
                        if (act.agq != SFWorldbuilderGlobals$WorldbuilderModes.CAMERA_CONTROL) {
                            dkh.print("Camera Control Activated!");
                            this.dd(null);
                            act.agq = SFWorldbuilderGlobals$WorldbuilderModes.CAMERA_CONTROL;
                            break;
                        }
                        dkh.print("Object Control Activated!");
                        act.agq = SFWorldbuilderGlobals$WorldbuilderModes.OBJECT_CONTROL;
                        break;
                    }
                    case 32: {
                        this.Pw();
                        break;
                    }
                    case 57: {
                        if (act.agq == SFWorldbuilderGlobals$WorldbuilderModes.PAINT_VEGETATION) {
                            dkh.c(0, this.getClass().getSimpleName(), "handleKeyInput() Paint stuff");
                        }
                        if (this.czG != null) {
                            this.czG.aFF();
                        }
                        this.cxR = true;
                        break;
                    }
                    case 25: {
                        if (this.Camera == null) break;
                        SFVector3 sFVector3 = this.Camera.getPosition();
                        SFVector3 sFVector32 = this.Camera.getRotation().bPb();
                        String string = "Position: [" + sFVector3.x + "," + sFVector3.y + "," + sFVector3.z + "] Rotation: [" + sFVector32.x + "," + sFVector32.y + "," + sFVector32.z + "]  <SFVector3 X=\"" + sFVector3.x + "\" Y=\"" + sFVector3.y + "\" Z=\"" + sFVector3.z + "\"/>";
                        dkh.print(string);
                        kap kap2 = (kap)this.MessageDelegator.a(4125, this.GUID, bvd.cUO);
                        kap2.jXW = string;
                        this.MessageDelegator.w(kap2);
                        break;
                    }
                    case 45: {
                        this.cyw = this.cyx;
                        break;
                    }
                    case 21: {
                        if (this.cxO) break;
                        this.cyw = this.cyy;
                        break;
                    }
                    case 44: {
                        if (this.cxO) {
                            if (this.czG == null) break;
                            this.czG.aFI();
                            break;
                        }
                        this.cyw = this.cyz;
                        break;
                    }
                    case 69: {
                        if (!this.cxZ) {
                            this.cxZ = true;
                            break;
                        }
                        this.cxZ = false;
                        break;
                    }
                    case 56: 
                    case 184: {
                        if (act.agq != SFWorldbuilderGlobals$WorldbuilderModes.PAINT_OBJECT) {
                            this.czH = act.agq;
                            if (act.agq == SFWorldbuilderGlobals$WorldbuilderModes.OBJECT_CONTROL) {
                                act.agq = SFWorldbuilderGlobals$WorldbuilderModes.PAINT_OBJECT;
                            }
                        }
                        this.cxP = true;
                        break;
                    }
                    case 42: 
                    case 54: {
                        if (this.czR != null) break;
                        if (this.czZ != -1 && !this.cxN) {
                            this.cAa = true;
                        }
                        this.cxN = true;
                        break;
                    }
                    case 29: 
                    case 157: {
                        this.cxO = true;
                        break;
                    }
                    case 16: {
                        this.cye = 0.001f;
                        break;
                    }
                    case 2: {
                        this.cye = 0.01f;
                        break;
                    }
                    case 3: {
                        this.cye = 0.04f;
                        break;
                    }
                    case 4: {
                        this.cye = 0.08f;
                        break;
                    }
                    case 5: {
                        this.cye = 0.2f;
                        break;
                    }
                    case 6: {
                        this.cye = 0.6f;
                        break;
                    }
                    case 7: {
                        this.cye = 1.2f;
                        break;
                    }
                    case 8: {
                        this.cye = 1.4f;
                        break;
                    }
                    case 9: {
                        this.cye = 1.6f;
                        break;
                    }
                    case 10: {
                        this.cye = 1.8000001f;
                        break;
                    }
                    case 11: {
                        this.cye = 2.0f;
                        break;
                    }
                    case 24: {
                        this.cye = 12.0f;
                        break;
                    }
                    case 31: {
                        this.cyf = !this.cyf;
                        dkh.c(2, "[!]", "Super speed is now [" + this.cyf + "]");
                        break;
                    }
                    case 76: {
                        this.Px();
                        break;
                    }
                    case 72: {
                        this.M(0.0);
                        break;
                    }
                    case 73: {
                        this.M(0.7853981633974483);
                        break;
                    }
                    case 77: {
                        this.M(1.5707963267948966);
                        break;
                    }
                    case 81: {
                        this.M(2.356194490192345);
                        break;
                    }
                    case 80: {
                        this.M(Math.PI);
                        break;
                    }
                    case 79: {
                        this.M(3.9269908169872414);
                        break;
                    }
                    case 75: {
                        this.M(4.71238898038469);
                        break;
                    }
                    case 71: {
                        this.M(5.497787143782138);
                        break;
                    }
                    case 59: {
                        this.czn = !this.czn;
                        this.PE();
                        break;
                    }
                    case 60: {
                        if (this.czv) {
                            this.czv = false;
                            break;
                        }
                        this.czv = true;
                        break;
                    }
                    case 61: {
                        this.s(1280, 720);
                        break;
                    }
                    case 62: {
                        this.s(1024, 768);
                        break;
                    }
                    case 63: {
                        this.Qa();
                        break;
                    }
                    case 64: {
                        this.Pu();
                        break;
                    }
                    case 65: {
                        this.Pt();
                        break;
                    }
                    case 66: {
                        this.czY = !this.czY;
                        this.czZ = -1;
                        if (this.czY) break;
                        this.cAa = false;
                        this.Qd();
                        break;
                    }
                    case 67: {
                        this.bV("wb_img");
                        break;
                    }
                    case 68: {
                        act.agq = SFWorldbuilderGlobals$WorldbuilderModes.PAINT_VEGETATION;
                        break;
                    }
                    case 87: {
                        if (this.cxO) {
                            if (this.czR != null) break;
                            this.czR = new aix();
                            this.czR.setGUID(this.MessageDelegator.DT());
                            this.MessageDelegator.a(this.czR);
                            break;
                        }
                        act.agq = SFWorldbuilderGlobals$WorldbuilderModes.PAINT_OBJECT;
                        break;
                    }
                    case 88: {
                        if (act.agq == SFWorldbuilderGlobals$WorldbuilderModes.ATTACHPOINT_EDIT) {
                            if (act.aha == null || act.ahb == null) break;
                            this.a(null, true);
                            break;
                        }
                        if (!this.cxO) break;
                        this.PP();
                        break;
                    }
                    case 17: {
                        this.Pz();
                        break;
                    }
                    case 34: {
                        if (this.cxN) break;
                        if (this.cxO) {
                            this.cW(false);
                            break;
                        }
                        this.cW(true);
                        break;
                    }
                    case 49: {
                        this.PI();
                        break;
                    }
                    case 36: {
                        if (!act.agO) break;
                        this.Pv();
                        break;
                    }
                    case 37: {
                        if (!act.agO) break;
                        this.PX();
                        break;
                    }
                    case 38: {
                        if (this.cxO) {
                            if (!act.agO) break;
                            this.PY();
                            break;
                        }
                        this.cAf = !this.cAf;
                        this.cX(true);
                        break;
                    }
                    case 35: {
                        if (!act.agO) break;
                        this.PV();
                        break;
                    }
                    case 18: {
                        break;
                    }
                }
            }
            if (ffh22.aOn()) {
                switch (n2) {
                    case 200: {
                        this.cxZ = true;
                        break;
                    }
                    case 208: {
                        this.cya = true;
                        break;
                    }
                    case 203: {
                        this.cxX = true;
                        break;
                    }
                    case 205: {
                        this.cxY = true;
                        break;
                    }
                    case 78: {
                        this.cyb = true;
                        break;
                    }
                    case 74: {
                        this.cyc = true;
                        break;
                    }
                }
            }
            if (!ffh22.aOl()) continue;
            switch (n2) {
                case 30: {
                    this.cxQ = false;
                    continue block92;
                }
                case 19: {
                    this.cxS = false;
                    this.czO = null;
                    continue block92;
                }
                case 20: {
                    this.czP = null;
                    continue block92;
                }
                case 57: {
                    this.cxR = false;
                    continue block92;
                }
                case 36: {
                    continue block92;
                }
                case 37: {
                    continue block92;
                }
                case 38: {
                    continue block92;
                }
                case 200: {
                    this.cxZ = false;
                    continue block92;
                }
                case 208: {
                    this.cya = false;
                    continue block92;
                }
                case 203: {
                    this.cxX = false;
                    continue block92;
                }
                case 205: {
                    this.cxY = false;
                    continue block92;
                }
                case 78: {
                    this.cyb = false;
                    continue block92;
                }
                case 74: {
                    this.cyc = false;
                    continue block92;
                }
                case 42: 
                case 54: {
                    this.cyO = false;
                    this.cxN = false;
                    this.cAa = false;
                    continue block92;
                }
                case 29: 
                case 157: {
                    this.cxO = false;
                    continue block92;
                }
                case 56: 
                case 184: {
                    act.agq = this.czH;
                    this.cxP = false;
                    continue block92;
                }
            }
        }
    }

    private void Pt() {
        act.ahB = !act.ahB;
    }

    private void Pu() {
        this.czE = !this.czE;
        ghm ghm2 = (ghm)this.MessageDelegator.eg(9);
        ghm2.i(this.getGUID());
        ghm2.wf(1);
        ghm2.it(this.czE);
        this.MessageDelegator.a(ghm2);
    }

    private void Pv() {
        SFMinimapGeneratorConfig sFMinimapGeneratorConfig = null;
        try {
            sFMinimapGeneratorConfig = jnh.bSF();
        }
        catch (iyg iyg2) {
            dkh.c(5, "SFWorldbuilderLogic", "startMiniMapScreenWorker() Error Loading Minimap Generator Config. !");
            iyg2.printStackTrace();
            return;
        }
        dkh.c(0, "SFWorldbuilderLogic", "startMiniMapScreenWorker() Going to generate [" + sFMinimapGeneratorConfig.MinimapsToGenerate.length + "] minimaps!");
        agp agp2 = new agp();
        agp2.e(sFMinimapGeneratorConfig.MinimapsToGenerate);
        agp2.aU(sFMinimapGeneratorConfig.TakeISOScreens);
        agp2.aV(sFMinimapGeneratorConfig.TakeWireframScreens);
        agp2.aW(sFMinimapGeneratorConfig.OnlyTerrain);
        agp2.dH(sFMinimapGeneratorConfig.Size);
        agp2.aX(sFMinimapGeneratorConfig.LoadNeighbours);
        agp2.setGUID(this.MessageDelegator.DT());
        agp2.aY(sFMinimapGeneratorConfig.ReplaceWaterShaders);
        this.MessageDelegator.a(agp2);
    }

    private void Pw() {
        cvu cvu2 = (cvu)this.MessageDelegator.a(13058, this.GUID, this.GUID);
        cvu2.eer = 2;
        this.MessageDelegator.w(cvu2);
    }

    private void a(fg fg2) {
        kof kof2;
        float f2;
        Object object;
        float f3;
        int n2 = fg2.dw();
        int n3 = fg2.du();
        int n4 = fg2.dv();
        float f4 = fg2.dt();
        if (f4 != 0.0f) {
            if (act.agq == SFWorldbuilderGlobals$WorldbuilderModes.PAINT_VEGETATION && this.cxO) {
                dkh.c(0, this.getClass().getName(), "MouseZMove = " + f4);
                if (this.czG != null && (f3 = this.czG.getRadius() + f4 / 40.0f) > 2.0f) {
                    this.czG.setRadius(f3);
                }
            } else {
                this.cye += -f4 / act.agF;
                if (this.cye < 0.0f) {
                    this.cye = 0.0f;
                }
            }
        }
        if ((n2 & 2) == 2) {
            if (this.agX) {
                this.czu = true;
                this.agX = false;
                act.agX = false;
            } else {
                this.agX = true;
                act.agX = true;
                this.czu = false;
            }
        }
        if ((n3 & 1) == 1) {
            this.cxW = true;
        }
        if ((n4 & 1) == 1) {
            this.czJ = false;
            this.cxW = false;
        }
        if (this.cxW && act.agq == SFWorldbuilderGlobals$WorldbuilderModes.PAINT_VEGETATION || this.cxW && act.agq == SFWorldbuilderGlobals$WorldbuilderModes.PAINT_OBJECT && this.agX) {
            this.cxV = 3;
        }
        if ((n2 & 1) == 1 && this.agX) {
            dkh.c(0, "spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFWorldbuilderLogic", "handleMouseMsg() : YOOO");
            if (this.cxT != 0.0 && this.cxT + (double)this.cxU <= this.CurrentTime.TotalTime) {
                this.cxT = 0.0;
            }
            if (act.agq == SFWorldbuilderGlobals$WorldbuilderModes.OBJECT_CONTROL) {
                this.cxV = 1;
            } else if (act.agq == SFWorldbuilderGlobals$WorldbuilderModes.TERRAIN_EDIT) {
                this.cxV = 2;
            }
            double d2 = this.cxT = this.CurrentTime == null ? 0.0 : this.CurrentTime.TotalTime;
        }
        if ((n3 & 1) != 0 && this.czZ != -1 && act.agr != null) {
            lvd.crd().ab(act.agr, this.cyQ.blp());
            this.cxV = 0;
            this.cAa = true;
        }
        if ((n4 & 1) != 0 && this.cAa) {
            this.cxV = 0;
            this.cAa = false;
        }
        f3 = fg2.dr();
        float f5 = fg2.ds();
        if (!this.agX) {
            this.cym += f5;
            this.cyn += f3;
        } else {
            object = cjo.dGQ.aFW();
            this.cyt = ((SFPoint)object).X;
            this.cyu = ((SFPoint)object).Y;
            if (this.cxN && act.agr != null) {
                this.cym += f5;
                this.cyn += f3;
            } else if (this.cxO && act.agr != null) {
                this.cyl += f5 * 10.0f;
                this.cyk += f3 * 10.0f;
            }
            if ((n3 != 0 || n4 != 0 || n2 != 0) && this.Camera != null) {
                this.Camera.xb(((SFPoint)object).X);
                this.Camera.xc(((SFPoint)object).Y);
            }
        }
        if (this.czO != null) {
            object = bnn.Tr();
            if (object != null) {
                f2 = (float)(this.cyt - this.czO) / 10.0f;
                ((bnn)object).setRadius(((bnn)object).getRadius() + f2);
            }
            this.czO = this.cyt;
        }
        if (this.czP != null) {
            object = bnn.Tr();
            if (object != null) {
                f2 = (float)(this.cyt - this.czP) / 500.0f;
                ((bnn)object).an(((bnn)object).oL() + f2);
            }
            this.czP = this.cyt;
        }
        if (this.cxR && act.agr != null && (kof2 = ((guv)(object = (guv)this.MessageDelegator)).bkz().br(act.agr)) != null && kof2.getObjectType() == 144) {
            ibx ibx2 = (ibx)kof2;
            float f6 = ibx2.bAV().MZ();
            ibx2.bAV().co(f6 += (float)(this.cyt - this.czQ) / 120.0f);
            if (ibx2.bAV().getRollOffType() == 0) {
                ibx2.bAV().setMaxRadius(f6 * 4.0f);
            }
            ibx2.bAT();
            if (ims.iXQ != null) {
                ims.iXQ.bGu();
            }
        }
        this.czQ = this.cyt;
    }

    private void Px() {
        SFGUID sFGUID;
        if (act.agr != null && (sFGUID = this.cyQ.blp()) != null) {
            enl enl2 = (enl)this.MessageDelegator.a(1025, this.GUID, sFGUID);
            enl2.qT(32);
            enl2.qV(1);
            this.MessageDelegator.d(enl2);
            this.blb = false;
            this.cyh = false;
        }
    }

    private void M(double d2) {
    }

    private void o(SFGameTime sFGameTime) {
        if (this.Camera != null) {
            float f2 = 0.0f;
            float f3 = 0.0f;
            float f4 = 0.0f;
            int n2 = 0;
            int n3 = 0;
            int n4 = 0;
            if (this.cxX) {
                n3 = -1;
            } else if (this.cxY) {
                n3 = 1;
            }
            if (this.cya) {
                n2 = -1;
            } else if (this.cxZ) {
                n2 = 1;
            }
            if (this.cyb) {
                n4 = -1;
            } else if (this.cyc) {
                n4 = 1;
            }
            if (!(n2 == 0 && n3 == 0 && n4 == 0 || this.cys)) {
                float f5 = this.cye;
                f5 = this.cyf ? (f5 *= hip.idT) : (f5 *= hip.idS);
                this.blb = true;
                f2 = f5 * (float)n2 * (float)sFGameTime.FrameTime;
                f3 = f5 * (float)n3 * (float)sFGameTime.FrameTime;
                f4 = f5 * (float)n4 * (float)sFGameTime.FrameTime;
            }
            SFVector3 sFVector3 = this.a(new SFVector3(this.cym, this.cyn, this.cyo), false, false);
            if (this.cyh || this.blb) {
                if (this.cyq) {
                    sFVector3.x = -sFVector3.x;
                }
                sFVector3.z = 0.0f;
                SFVector3 sFVector32 = this.Camera.getRotation().bPb();
                sFVector32.add(sFVector3);
                sFVector32.x = izc.r(sFVector32.x, -1.5607964f, 1.5607964f);
                jei jei2 = new jei(sFVector32);
                this.Camera.setRotation(jei2);
                this.Camera.m(f2, f3, f4);
            }
            this.blb = false;
            this.cyh = false;
            this.cyk = 0.0f;
            this.cyl = 0.0f;
            this.cym = 0.0f;
            this.cyn = 0.0f;
            this.cyo = 0.0f;
            if (this.cyC) {
                this.PJ();
            }
        } else {
            dkh.c(5, this.getClass().getName(), "CameraObject is null!");
        }
    }

    private void a(SFGameTime sFGameTime, boolean bl2) {
        Object object;
        assert (act.agq == SFWorldbuilderGlobals$WorldbuilderModes.ATTACHPOINT_EDIT);
        assert (act.aha != null);
        assert (act.ahb != null);
        assert (act.ahc != null);
        dqc dqc2 = act.aha;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        if (sFGameTime != null && !bl2) {
            object = new SFVector3(this.Camera.am());
            sFVector3 = this.a((SFVector3)object, sFGameTime);
            sFVector32 = this.cxN ? this.a(new SFVector3(this.cym, this.cyn, this.cyo), true, false) : new SFVector3(0.0f, 0.0f, 0.0f);
        } else if (bl2) {
            this.blb = true;
        }
        if (this.cyh || this.blb) {
            Object object2;
            object = this.cyQ.blp();
            if (this.cyq) {
                this.cym = -this.cym;
            }
            SFVector3 sFVector33 = dqc2.getRotation();
            SFVector3 sFVector34 = dqc2.kD();
            if (bl2) {
                sFVector33.set(new SFVector3());
                object2 = this.Camera.getPosition();
                ((SFVector3)object2).subtract(act.ahc);
                sFVector34.set((SFVector3)object2);
            } else {
                sFVector33.add(sFVector32);
                sFVector34.add(sFVector3);
            }
            if (act.agr != null && object != null) {
                if (dqc2.ou() == 0) {
                    object2 = (hgf)this.MessageDelegator.ef(775);
                    ((hgf)object2).ze(4);
                    ((hgf)object2).bU(sFVector33);
                    ((hgf)object2).bT(sFVector34);
                    ((hgf)object2).bd(dqc2.oo());
                    ((age)object2).bh(SFGUID.DUMMY_GUID);
                    ((age)object2).bi(SFGUID.DUMMY_GUID);
                    ((age)object2).G(act.ahb);
                    ((jad)object2).i(this.GUID);
                    ((hgf)object2).setScale(new SFVector3(1.0f, 1.0f, 1.0f));
                    this.MessageDelegator.a((jad)object2);
                    dkh.c(0, this.getClass().getName(), "doRelationModification() : modify anim2mesh. AttachpointTrans = " + sFVector34 + ", rot = " + sFVector33);
                } else if (dqc2.ou() == 1) {
                    object2 = (clc)this.MessageDelegator.ef(778);
                    ((clc)object2).dIO = 384;
                    ((clc)object2).DeltaRot = new jei(sFVector33);
                    ((clc)object2).DeltaPos = sFVector34;
                    ((clc)object2).amv = SFGUID.DUMMY_GUID;
                    ((clc)object2).amw = SFGUID.DUMMY_GUID;
                    ((clc)object2).RelationGUID = act.ahb;
                    ((clc)object2).ada = this.GUID;
                    this.MessageDelegator.a((jad)object2);
                    dkh.c(0, this.getClass().getName(), "doRelationModification() : modify mesh2mesh. AttachpointTrans = " + sFVector34 + ", rot = " + sFVector33);
                } else assert (false);
            } else {
                dkh.c(0, this.getClass().getName(), "Cannot modify Relation. SelectedObject = null or SelGUID is null!");
            }
        }
        this.blb = false;
        this.cyh = false;
        this.cyk = 0.0f;
        this.cyl = 0.0f;
        this.cym = 0.0f;
        this.cyn = 0.0f;
        this.cyo = 0.0f;
    }

    private void p(SFGameTime sFGameTime) {
        if (act.agr != null && this.cyP != null) {
            Object object;
            Object object2;
            if (!this.Py()) {
                return;
            }
            SFGUID sFGUID = this.cyP.r(act.agr, 2);
            if (sFGUID != null && (object2 = ((SFObjectSpaceManager)(object = ((guv)this.MessageDelegator).bkz())).br(sFGUID)) instanceof jxm) {
                this.df(sFGUID);
                return;
            }
            if (this.cyP.q(act.agr, 2)) {
                return;
            }
            object = new SFVector3(this.Camera.am());
            object2 = this.a((SFVector3)object, sFGameTime);
            SFVector3 sFVector3 = null;
            sFVector3 = this.cxN && this.cxO ? this.a(new SFVector3(this.cym, this.cyn, this.cyo), true, true) : (this.cxN ? this.a(new SFVector3(this.cym, this.cyn, this.cyo), true, false) : new SFVector3(0.0f, 0.0f, 0.0f));
            boolean bl2 = false;
            if (this.blb && !this.cyj) {
                bl2 = true;
            }
            if (this.cyh && !this.cyi) {
                bl2 = true;
            }
            this.cyj = this.blb;
            this.cyi = this.cyh;
            if (bl2) {
                lvd.crd().ab(act.agr, this.cyQ.blp());
            }
            if (this.cyh || this.blb) {
                SFMessageBase sFMessageBase;
                SFGUID sFGUID2 = this.cyQ.blp();
                if (this.cxN && !this.cyh && !this.cyO && bl2 && act.agr != null && this.cyP != null) {
                    dkh.c(0, "spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFWorldbuilderLogic", "doObjectMovement() : Making a copy of: " + act.agr);
                    sFMessageBase = (lzc)this.MessageDelegator.a(4101, this.GUID, bvd.cUO);
                    ((lzc)sFMessageBase).Me(4);
                    ((gky)sFMessageBase).c(act.agr);
                    this.cyP.receiveMessage(sFMessageBase);
                    this.cyO = true;
                }
                if (this.cyq) {
                    this.cym = -this.cym;
                }
                if (act.agr != null && sFGUID2 != null) {
                    sFMessageBase = (enl)this.MessageDelegator.a(1025, this.GUID, sFGUID2);
                    ((enl)sFMessageBase).qT(2);
                    ((enl)sFMessageBase).setPosition((SFVector3)object2);
                    ((enl)sFMessageBase).setRotation(new jei(sFVector3));
                    this.MessageDelegator.d(sFMessageBase);
                } else {
                    dkh.c(0, this.getClass().getName(), "Cannot move object. SelectedObject = null or SelGUID is null!");
                }
            }
            this.blb = false;
            this.cyh = false;
            this.cyk = 0.0f;
            this.cyl = 0.0f;
            this.cym = 0.0f;
            this.cyn = 0.0f;
            this.cyo = 0.0f;
        }
    }

    private boolean Py() {
        kof kof2 = ((guv)this.MessageDelegator).bkz().br(act.agr);
        if (kof2 != null && kof2.getObjectType() == 24) {
            this.blb = false;
            this.cyh = false;
            this.cyk = 0.0f;
            this.cyl = 0.0f;
            this.cym = 0.0f;
            this.cyn = 0.0f;
            this.cyo = 0.0f;
            return false;
        }
        return true;
    }

    private void df(SFGUID sFGUID) {
        if (sFGUID != null && act.agr != null && !sFGUID.equals(act.agr)) {
            SFVector3 sFVector3 = this.Camera.uX();
            this.X(sFVector3);
            int n2 = 0;
            int n3 = 0;
            int n4 = 0;
            if (this.cxL > this.cxM) {
                if (this.cyL) {
                    n2 = -1;
                    n3 = 0;
                    n4 = 0;
                }
                if (this.cyJ) {
                    n2 = 1;
                    n3 = 0;
                    n4 = 0;
                }
                if (this.cyK) {
                    n4 = -1;
                    n3 = 0;
                    n2 = 0;
                } else if (this.cyI) {
                    n4 = 1;
                    n3 = 0;
                    n2 = 0;
                }
                if (this.cyb) {
                    n3 = -1;
                    n2 = 0;
                    n4 = 0;
                } else if (this.cyc) {
                    n3 = 1;
                    n2 = 0;
                    n4 = 0;
                }
                this.cxL = 0;
            } else {
                ++this.cxL;
            }
            SFVector3 sFVector32 = null;
            sFVector32 = this.cxN ? this.a(new SFVector3(this.cym, this.cyn, this.cyo), true, true) : new SFVector3(0.0f, 0.0f, 0.0f);
            if (n2 != 0 || n3 != 0 || n4 != 0 || this.cyh) {
                if (this.cyq) {
                    this.cym = -this.cym;
                }
                ehc ehc2 = (ehc)this.MessageDelegator.a(9474, this.GUID, sFGUID);
                if (this.cxN && !this.cyh && !this.cyO) {
                    ehc2.qu(4);
                    this.cyO = true;
                } else {
                    ehc2.qu(3);
                }
                ehc2.gc(act.agr);
                ehc2.c(new n(n2, n3, n4));
                ehc2.setRotation(sFVector32);
                this.MessageDelegator.w(ehc2);
            }
        }
        this.cyh = false;
        this.cyk = 0.0f;
        this.cyl = 0.0f;
        this.cym = 0.0f;
        this.cyn = 0.0f;
        this.cyo = 0.0f;
    }

    private SFVector3 a(SFVector3 sFVector3, SFGameTime sFGameTime) {
        SFVector3 sFVector32 = new SFVector3();
        float f2 = this.cyk;
        float f3 = this.cyl;
        if (this.cxO) {
            this.cyI = false;
            this.cyJ = false;
            this.cyK = false;
            this.cyL = false;
            if (f2 != 0.0f || f3 != 0.0f) {
                sFVector32.x = 0.0f;
                sFVector32.y = -this.cyl * (float)sFGameTime.FrameTime * this.cyp;
                sFVector32.z = 0.0f;
                this.cym = 0.0f;
                this.cyn = 0.0f;
                this.cyo = 0.0f;
                this.blb = true;
            }
            return sFVector32;
        }
        this.cyI = this.cxZ;
        this.cyJ = this.cxY;
        this.cyK = this.cya;
        this.cyL = this.cxX;
        this.cyM = this.cyb;
        this.cyN = this.cyc;
        float f4 = this.cye * (float)sFGameTime.FrameTime;
        f4 = this.cyf ? (f4 *= hip.idT) : (f4 *= hip.idS);
        if (this.cyL && !this.cyJ) {
            sFVector32 = sFVector3;
            jei jei2 = new jei(0.0f, 1.5707964f, 0.0f);
            eii eii2 = new eii(jei2);
            sFVector32 = eii2.aK(sFVector3);
            sFVector32.y = 0.0f;
            this.blb = true;
            sFVector32.scale(f4);
        } else if (this.cyJ && !this.cyL) {
            sFVector32 = sFVector3;
            jei jei3 = new jei(0.0f, -1.5707964f, 0.0f);
            eii eii3 = new eii(jei3);
            sFVector32 = eii3.aK(sFVector3);
            sFVector32.y = 0.0f;
            sFVector32.scale(f4);
            this.blb = true;
        }
        if (this.cyK & !this.cyI) {
            sFVector32 = sFVector3;
            sFVector32.scale(-1.0f);
            sFVector32.scale(f4);
            sFVector32.y = 0.0f;
            this.blb = true;
        } else if (this.cyI && !this.cyK) {
            sFVector32 = sFVector3;
            sFVector32.scale(f4);
            sFVector32.y = 0.0f;
            this.blb = true;
        }
        if (this.cyM) {
            sFVector32.x = 0.0f;
            sFVector32.y = -f4 * (float)sFGameTime.FrameTime * 20.0f;
            sFVector32.z = 0.0f;
            this.blb = true;
        } else if (this.cyN) {
            sFVector32.x = 0.0f;
            sFVector32.y = f4 * (float)sFGameTime.FrameTime * 20.0f;
            sFVector32.z = 0.0f;
            this.blb = true;
        }
        return sFVector32;
    }

    private void X(SFVector3 sFVector3) {
        boolean bl2 = false;
        float f2 = sFVector3.getY();
        if (f2 < 0.0f) {
            bl2 = true;
            f2 = -f2;
        }
        float f3 = f2 % ((float)Math.PI * 2);
        if (bl2) {
            f3 = -f3 + (float)Math.PI * 2;
        }
        if (f3 > 0.7853982f && f3 < 2.3561945f) {
            this.cyI = this.cxX;
            this.cyJ = this.cxZ;
            this.cyK = this.cxY;
            this.cyL = this.cya;
        } else if (f3 > 2.3561945f && f3 < 3.9269907f) {
            this.cyI = this.cya;
            this.cyJ = this.cxX;
            this.cyK = this.cxZ;
            this.cyL = this.cxY;
        } else if (f3 > 3.9269907f && f3 < 5.497787f) {
            this.cyI = this.cxY;
            this.cyJ = this.cya;
            this.cyK = this.cxX;
            this.cyL = this.cxZ;
        } else {
            this.cyI = this.cxZ;
            this.cyJ = this.cxY;
            this.cyK = this.cya;
            this.cyL = this.cxX;
        }
    }

    private SFVector3 a(SFVector3 sFVector3, boolean bl2, boolean bl3) {
        if (sFVector3.x != 0.0f || sFVector3.y != 0.0f || sFVector3.z != 0.0f) {
            sFVector3.z = sFVector3.x;
            if (bl3) {
                sFVector3.x = this.cN(sFVector3.x);
                sFVector3.y = this.cN(sFVector3.y);
                sFVector3.z = this.cN(sFVector3.z);
            }
            if (bl2) {
                if (this.cAa) {
                    float f2 = sFVector3.x;
                    if (f2 != 0.0f) {
                        SFVector3 sFVector32 = this.cAd.createCopy();
                        sFVector32.normalize();
                        jei jei2 = new jei();
                        jei2.i(sFVector32, f2);
                        sFVector3 = jei2.bPb();
                        this.cyh = true;
                    }
                } else if (this.cyw == this.cyx && sFVector3.x != 0.0f) {
                    sFVector3.y = 0.0f;
                    sFVector3.z = 0.0f;
                    this.cyh = true;
                } else if (this.cyw == this.cyy && sFVector3.y != 0.0f) {
                    sFVector3.x = 0.0f;
                    sFVector3.z = 0.0f;
                    this.cyh = true;
                } else if (this.cyw == this.cyz && sFVector3.z != 0.0f) {
                    sFVector3.x = 0.0f;
                    sFVector3.y = 0.0f;
                    this.cyh = true;
                }
            } else if (this.cym != 0.0f || this.cyn != 0.0f || this.cyo != 0.0f) {
                this.cyh = true;
            }
        }
        this.cym = 0.0f;
        this.cyn = 0.0f;
        this.cyo = 0.0f;
        return sFVector3;
    }

    private float cN(float f2) {
        if (this.cxK + (double)f2 > this.cxJ) {
            f2 = (float)this.cxI;
            this.cxK = 0.0;
        } else if (this.cxK + (double)f2 < -this.cxJ) {
            f2 = -((float)this.cxI);
            this.cxK = 0.0;
        } else {
            this.cxK += (double)f2;
            f2 = 0.0f;
        }
        return f2;
    }

    private void Pz() {
        act.agt = act.agr;
        dkh.c(0, this.getClass().getName(), "Selected HeightObject is: " + act.agt);
    }

    public void PA() {
        Object object;
        this.dg(this.cyE);
        if (act.agr != null && (object = ((guv)this.MessageDelegator).bkz().br(act.agr)) != null && !(object instanceof igg)) {
            this.b(act.agr, this.czr, false);
        }
        if ((object = this.cyQ.blp()) != null && (act.agr != null && !((SFGUID)object).equals(act.agr) || act.agr == null)) {
            this.cyR = true;
            this.cyS = this.cyT;
            this.cyQ.dD(null);
        }
        this.cyE = act.agr;
    }

    private void dg(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        this.cza = null;
        kof kof2 = ((guv)this.MessageDelegator).bkz().br(sFGUID);
        if (kof2 == null) {
            return;
        }
        if (kof2.isCleanedUp()) {
            dkh.c(0, this.getClass().getName(), "unSelectObject() : SelectedObject is already cleanedUp. Obj: [" + kof2 + "]");
            return;
        }
        if (kof2 instanceof igg) {
            return;
        }
        this.b(sFGUID, "ShaderDefault.xml", true);
    }

    public void l(SFVector3 sFVector3, jei jei2) {
        dkh.c(0, this.getClass().getName(), "Setting CamPos: " + sFVector3 + ", And CamRot = " + jei2);
        aka aka2 = (aka)this.MessageDelegator.a(2049, this.GUID, this.Camera.getGUID());
        aka2.dZ(12);
        aka2.setRotation(jei2);
        aka2.setPosition(sFVector3);
        this.MessageDelegator.y(aka2);
    }

    private void PB() {
        kgy kgy2 = new kgy();
        kgy2.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(kgy2);
    }

    public void cW(boolean bl2) {
        if (act.agt != null && act.agr != null) {
            dkh.c(0, this.getClass().getName(), "Sent SFRayObjectContainmentMessage");
            iln iln2 = new iln();
            iln2.ob(dkg.ets);
            if (bl2) {
                iln2.hD(this.cyQ.blp());
            } else {
                dkh.c(0, this.getClass().getName(), "sendHeightInformationMessage() : SelectedObject");
                iln2.hD(act.agr);
            }
            iln2.l(this.GUID);
            iln2.c(act.agt);
            this.MessageDelegator.w(iln2);
        } else {
            dkh.c(5, this.getClass().getName(), "Cannot align Object[" + act.agr + "] to Height Obj [" + act.agt + "");
        }
    }

    private void createFont() {
        act.agw = this.FontGUID = this.MessageDelegator.DT();
        ieg ieg2 = (ieg)this.MessageDelegator.ef(261);
        ieg2.BM(1);
        ieg2.setFontPitch(0);
        ieg2.setFontWeight(400);
        ieg2.setFontSize(this.cyW);
        ieg2.setTheFont("Verdana");
        ieg2.setVisible(true);
        ieg2.c(this.FontGUID);
        ieg2.i(this.GUID);
        ieg2.setZPos(10.0f);
        this.MessageDelegator.a(ieg2);
    }

    private void PC() {
        hgg hgg2 = (hgg)this.MessageDelegator.ef(258);
        hgg2.c(this.MessageDelegator.DT());
        hgg2.i(this.GUID);
        hgg2.cw(this.FontGUID);
        hgg2.setColor(new SFColorRGBA(0.5f, 1.0f, 0.5f, 1.0f));
        hgg2.setPosition(new SFVector2(10.0f, 90.0f));
        hgg2.lg(true);
        hgg2.zf(600);
        hgg2.zg(2);
        hgg2.setVisible(true);
        hgg2.setZPos(1.0f);
        hgg2.zh(1);
        hgg2.lC("I AM THE KING OF METAL!");
        this.MessageDelegator.a(hgg2);
        dkh.c(0, "spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFWorldbuilderLogic", "createScroll() : Created!");
    }

    private void PD() {
        eke eke2 = (eke)this.MessageDelegator.ef(1034);
        eke2.qz(1);
        eke2.c(this.MessageDelegator.DT());
        eke2.i(this.GUID);
        eke2.gX(false);
        eke2.setPosition(new SFVector3(this.Camera.getPosition()));
        eke2.setRotation(new SFVector3());
        eke2.gY(true);
        eke2.setScale(2.0f);
        eke2.setTexture("Backpack_example.jpg");
        this.MessageDelegator.a(eke2);
        dkh.c(0, "spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFWorldbuilderLogic", "createBillBoard() : Created!");
    }

    private void PE() {
        String string = hip.bY(this.Camera.getPosition());
        this.czD = string != null ? string : "*invalid tile position*";
        if (this.ajg != null && this.czq != null && this.czv) {
            if (this.cze == null) {
                int n2 = 0;
                SFVector2 sFVector2 = new SFVector2(this.cyY, this.cyX + this.cyW * n2 + this.cyZ * n2);
                this.cze = this.MessageDelegator.DT();
                iuc iuc2 = new iuc();
                iuc2.setGUID(this.cze);
                iuc2.setColor(SFColorRGBA.BRIGHT_WHITE);
                iuc2.cw(this.FontGUID);
                String string2 = "Tile =" + this.czD + ", CamPos: " + this.ajg.toString();
                iuc2.lC(string2);
                iuc2.setRectStop(new SFVector2(1024.0f, 50.0f));
                iuc2.setPosition(sFVector2);
                iuc2.setDisplayMethod(1);
                iuc2.setVisible(true);
                iuc2.setZ(10.0f);
                this.MessageDelegator.a(iuc2);
            } else if (this.ajg != this.czo || this.czq != this.czp || this.czn != this.czj) {
                this.czj = this.czn;
                bal bal2 = (bal)this.MessageDelegator.a(257, this.GUID, this.cze);
                bal2.gG(34);
                bal2.setRectStop(new SFVector2(200.0f, 200.0f));
                bal2.setVisible(this.czn);
                String string3 = "Tile =" + this.czD + ", CamPos: " + this.ajg.toString();
                bal2.setText(string3);
                this.MessageDelegator.w(bal2);
            }
        }
    }

    private void PF() {
        if (act.ahC < 0.0) {
            return;
        }
        double d2 = act.ahC;
        double d3 = ((double)System.currentTimeMillis() - d2) / 1000.0;
        String string = this.csJ.format(d3);
        if (this.czd == null) {
            int n2 = 7;
            SFVector2 sFVector2 = new SFVector2(this.cyY, this.cyX + this.cyW * n2 + this.cyZ * n2);
            this.czd = this.MessageDelegator.DT();
            iuc iuc2 = new iuc();
            iuc2.setGUID(this.czd);
            iuc2.setColor(SFColorRGBA.BRIGHT_WHITE);
            iuc2.cw(this.FontGUID);
            iuc2.lC(string);
            iuc2.setRectStop(new SFVector2(1024.0f, 50.0f));
            iuc2.setPosition(sFVector2);
            iuc2.setDisplayMethod(1);
            iuc2.setVisible(true);
            iuc2.setZ(10.0f);
            this.MessageDelegator.a(iuc2);
        } else if (this.czn) {
            bal bal2 = (bal)this.MessageDelegator.a(257, this.GUID, this.czd);
            bal2.gG(34);
            bal2.setRectStop(new SFVector2(200.0f, 200.0f));
            bal2.setVisible(this.czn);
            bal2.setText(string);
            this.MessageDelegator.w(bal2);
        }
    }

    private void PG() {
        if (this.czv) {
            String string = "Object: " + this.cza;
            if (act.agr != null) {
                string = string + " " + act.agr;
            }
            if (this.czf == null) {
                int n2 = 1;
                SFVector2 sFVector2 = new SFVector2(this.cyY, this.cyX + this.cyW * n2 + this.cyZ * n2);
                this.czf = this.MessageDelegator.DT();
                iuc iuc2 = new iuc();
                iuc2.setGUID(this.czf);
                iuc2.setColor(new SFColorRGBA(0.3f, 1.0f, 0.3f, 1.0f));
                iuc2.cw(this.FontGUID);
                iuc2.lC(string);
                iuc2.setPosition(sFVector2);
                iuc2.setDisplayMethod(1);
                iuc2.setVisible(true);
                iuc2.setZ(10.0f);
                this.MessageDelegator.a(iuc2);
            } else if (this.cyE != act.agr || this.czn != this.czk || this.cza == null || this.cyH == null || !this.cza.equals(this.cyH)) {
                this.czk = this.czn;
                bal bal2 = (bal)this.MessageDelegator.a(257, this.GUID, this.czf);
                bal2.gG(34);
                bal2.setVisible(this.czn);
                bal2.setText(string);
                this.MessageDelegator.w(bal2);
            }
        }
    }

    private void cX(boolean bl2) {
        if (this.czv) {
            String string = "SelectedObjectSpace: " + act.ags;
            string = this.cAf ? string + " Local Axis System" : string + " World Axis System";
            if (this.czg == null) {
                int n2 = 2;
                SFVector2 sFVector2 = new SFVector2(this.cyY, this.cyX + this.cyW * n2 + this.cyZ * n2);
                this.czg = this.MessageDelegator.DT();
                iuc iuc2 = new iuc();
                iuc2.setGUID(this.czg);
                iuc2.setColor(SFColorRGBA.BRIGHT_WHITE);
                iuc2.cw(this.FontGUID);
                iuc2.lC(string);
                iuc2.setPosition(sFVector2);
                iuc2.setDisplayMethod(1);
                iuc2.setVisible(true);
                iuc2.setZ(10.0f);
                this.MessageDelegator.a(iuc2);
            } else if (this.cyF != act.ags || this.czn != this.czl || bl2) {
                this.czl = this.czn;
                bal bal2 = (bal)this.MessageDelegator.a(257, this.GUID, this.czg);
                bal2.gG(34);
                bal2.setVisible(this.czn);
                bal2.setText(string);
                this.MessageDelegator.w(bal2);
            }
        }
    }

    private void PH() {
        if (this.czv) {
            String string = "HeightObject: " + act.agt;
            if (this.czh == null) {
                int n2 = 3;
                SFVector2 sFVector2 = new SFVector2(this.cyY, this.cyX + this.cyW * n2 + this.cyZ * n2);
                this.czh = this.MessageDelegator.DT();
                iuc iuc2 = new iuc();
                iuc2.setGUID(this.czh);
                iuc2.setColor(new SFColorRGBA(0.3f, 0.3f, 0.8f, 1.0f));
                iuc2.cw(this.FontGUID);
                iuc2.lC(string);
                iuc2.setPosition(sFVector2);
                iuc2.setDisplayMethod(1);
                iuc2.setVisible(true);
                iuc2.setZ(10.0f);
                this.MessageDelegator.a(iuc2);
            } else if (this.cyG != act.agt || this.czn != this.czm) {
                this.czm = this.czn;
                bal bal2 = (bal)this.MessageDelegator.a(257, this.GUID, this.czh);
                bal2.gG(34);
                bal2.setVisible(this.czn);
                bal2.setText(string);
                this.MessageDelegator.w(bal2);
            }
        }
    }

    private void PI() {
        dkh.c(0, this.getClass().getName(), "setCameraLookNorth() : LOOK NORTH Pressed!");
        aka aka2 = (aka)this.MessageDelegator.a(2049, this.GUID, this.Camera.getGUID());
        aka2.dZ(8);
        aka2.setRotation(new jei(new SFVector3()));
        aka2.setPosition(this.Camera.getPosition());
        this.MessageDelegator.y(aka2);
    }

    private void PJ() {
        if (act.agt != null) {
            dkg dkg2 = (dkg)this.MessageDelegator.ef(2820);
            dkg2.ob(dkg.ets);
            dkg2.d(new SFVector3[]{new SFVector3(this.Camera.getPosition())});
            dkg2.c(act.agt);
            dkg2.i(this.GUID);
            this.MessageDelegator.a(dkg2);
        } else {
            dkh.c(5, this.getClass().getName(), "Cannot align Object[" + act.agr + "] to Height Obj [" + act.agt + "");
        }
    }

    private void cO(float f2) {
        if (this.cyD) {
            float f3;
            SFVector3 sFVector3 = this.Camera.getPosition();
            sFVector3.y = f3 = f2 + 1.8f;
            this.Camera.setPosition(sFVector3);
            this.cyD = false;
        } else {
            this.cyD = true;
        }
    }

    public void b(SFGUID sFGUID, String string, boolean bl2) {
        Object object;
        if (!act.agC) {
            return;
        }
        guv guv2 = (guv)this.MessageDelegator;
        kof kof2 = guv2.bkz().br(sFGUID);
        if (kof2 instanceof gqn) {
            gqn gqn2 = (gqn)kof2;
            for (kof kof3 : gqn2.bih()) {
                this.b(kof3.getGUID(), string, bl2);
            }
            return;
        }
        boolean bl3 = true;
        kof kof4 = guv2.bkz().br(sFGUID);
        if (kof4 instanceof izh) {
            object = (izh)kof4;
            jqc jqc2 = ((izh)object).bLU();
            if (jqc2 == null) {
                ((izh)object).receiveMessage(this.MessageDelegator.a(6914, this.GUID, sFGUID));
            } else {
                for (int i2 = 0; i2 < jqc2.bTw().length; ++i2) {
                    if (jqc2.bTw()[i2].wd() == jqc2.bTw()[0].wd()) continue;
                    bl3 = false;
                    break;
                }
            }
        }
        object = (ahp)this.MessageDelegator.a(6913, bvd.cUO, sFGUID);
        ((SFMessageBase)object).hD(sFGUID);
        ((SFMessageBase)object).l(bvd.cUO);
        ((ahp)object).dJ(ahp.axx | ahp.axB);
        ((ahp)object).setShaderName(string);
        ((ahp)object).p(0);
        ((ahp)object).dL(1);
        ((ahp)object).ba(bl2);
        ((ahp)object).aZ(bl2 ? bl3 : true);
        this.MessageDelegator.y((SFMessageBase)object);
    }

    public String PK() {
        return this.cza;
    }

    public void dY(String string) {
        this.cza = string;
    }

    public String PL() {
        return this.czb;
    }

    public void dZ(String string) {
        this.czb = string;
    }

    public String PM() {
        return this.czc;
    }

    public void ea(String string) {
        this.czc = string;
    }

    public ecl PN() {
        return this.cyP;
    }

    public void a(ecl ecl2) {
        this.cyP = ecl2;
    }

    private void PO() {
        dmd dmd2 = (dmd)this.MessageDelegator.ef(1804);
        dmd2.ol(1);
        dmd2.i(this.GUID);
        dmd2.nf(this.GUID);
        dmd2.gF("nomap");
        dmd2.F(new SFColorRGBA(0.0f, 0.0f, 0.0f));
        dmd2.G(SFColorRGBA.BRIGHT_WHITE);
        dmd2.eV(0.0f);
        dmd2.eX(0.0f);
        dmd2.eW(0.0f);
        this.MessageDelegator.a(dmd2);
        dkh.c(0, "spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFWorldbuilderLogic", "sendEnvironmentGlobalHazeRequest() : Sent sendEnvironmentGlobalHazeRequest");
    }

    private void PP() {
        SFGUID sFGUID;
        if (act.agr != null && this.cyP != null) {
            sFGUID = this.cyP.r(act.agr, 2);
            if (sFGUID != null) {
                return;
            }
            if (this.cyP.q(act.agr, 2)) {
                return;
            }
        }
        sFGUID = this.cyQ.blp();
        if (act.agr != null && sFGUID != null) {
            enl enl2 = (enl)this.MessageDelegator.a(1025, this.GUID, sFGUID);
            enl2.qT(8);
            enl2.setPosition(this.Camera.getPosition());
            enl2.setRotation(new jei(0.0f, 0.0f, 0.0f, 1.0f));
            this.MessageDelegator.d(enl2);
        } else {
            dkh.c(0, this.getClass().getName(), "no selected object");
        }
    }

    private void PQ() {
        if (act.agr != null) {
            SFGUID sFGUID = act.agr;
            this.dd(null);
            hdk hdk2 = (hdk)this.MessageDelegator.a(9476, this.GUID, sFGUID);
            hdk2.yZ(1);
            this.MessageDelegator.w(hdk2);
        }
    }

    private void bV(String string) {
        dkh.c(0, this.getClass().getName(), "sendRenderRequest() : Taking scr");
        amn amn2 = new amn();
        amn2.setType(2);
        amn2.y(SFGUID.DUMMY_GUID);
        amn2.i(SFGUID.DUMMY_GUID);
        amn2.setPrefix(string);
        amn2.setDirectory(hip.igT + "/" + "screenshots/");
        this.MessageDelegator.a(amn2);
    }

    public void PR() {
        if (this.czG != null) {
            this.czI = true;
        }
        act.agq = SFWorldbuilderGlobals$WorldbuilderModes.OBJECT_CONTROL;
    }

    public void PS() {
        if (act.agt == null) {
            dkh.c(4, this.getClass().getSimpleName(), "createScatterToolLogic() No HeightObject");
            return;
        }
        if (this.czG == null) {
            this.czG = new epl();
            this.czG.setGUID(this.MessageDelegator.DT());
            this.czG.gl(act.agt);
            this.czG.setPosition(this.Camera.getPosition());
            this.MessageDelegator.a(this.czG);
        } else {
            this.czG.gl(act.agt);
            this.czG.setPosition(this.Camera.getPosition());
        }
    }

    private void PT() {
        if (act.agr != null) {
            li li2 = (li)this.MessageDelegator.ef(3589);
            li2.b(new lkp(1.0f, 1.0f, 1.0f, 1.0f));
            li2.setPower(0.5f);
            li2.dK(0);
            li2.aL(0);
            li2.c(act.agr);
            li2.i(act.agr);
            li2.aK(3);
            this.MessageDelegator.a(li2);
        }
    }

    private void R(int n2, int n3) {
        if (n2 < 128) {
            n2 = 128;
        }
        if (n3 < 128) {
            n3 = 128;
        }
        hip.idk = n2;
        hip.idl = n3;
        dur dur2 = (dur)this.MessageDelegator.eg(3);
        dur2.i(this.getGUID());
        dur2.oX(64);
        dur2.oY(hip.idk);
        dur2.oZ(hip.idl);
        dur2.gr(true);
        this.MessageDelegator.a(dur2);
    }

    private void s(int n2, int n3) {
        this.R(n2, n3);
        if (act.afX != null) {
            act.afX.oa();
        }
    }

    public gxk PU() {
        return this.cyQ;
    }

    public void PV() {
        if (this.czB != null) {
            this.MessageDelegator.bv(this.czB);
            this.czB = null;
        } else {
            this.czB = this.MessageDelegator.DT();
            ehb ehb2 = new ehb();
            ehb2.setGUID(this.czB);
            this.MessageDelegator.a(ehb2);
        }
    }

    public void PW() {
        if (this.czA != null) {
            this.MessageDelegator.bv(this.czA);
            this.czA = null;
        } else {
            this.czA = this.MessageDelegator.DT();
            ayd ayd2 = new ayd();
            ayd2.setGUID(this.czA);
            this.MessageDelegator.a(ayd2);
        }
    }

    private void PX() {
        if (this.czy != null) {
            this.MessageDelegator.bv(this.czy);
            this.czy = null;
        } else {
            this.czy = this.MessageDelegator.DT();
            iua iua2 = new iua();
            iua2.setGUID(this.czy);
            this.MessageDelegator.a(iua2);
        }
    }

    private void PY() {
        if (this.czz != null) {
            this.MessageDelegator.bv(this.czz);
            this.czz = null;
        } else {
            this.czz = this.MessageDelegator.DT();
            ead ead2 = new ead();
            ead2.setGUID(this.czz);
            this.MessageDelegator.a(ead2);
        }
    }

    private void PZ() {
        ArrayList arrayList = kvs.cgy();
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
        lk lk2 = new lk();
        lk2.j(arrayList);
        els els2 = new els();
        els2.setGUID(this.MessageDelegator.DT());
        els2.a(lk2);
        this.MessageDelegator.a(els2);
    }

    private void dh(SFGUID sFGUID) {
        ivs ivs2 = (ivs)this.MessageDelegator.ef(3343);
        ivs2.DY(1);
        ivs2.c(sFGUID);
        ivs2.i(this.GUID);
        ivs2.getGUID();
    }

    private void Qa() {
        this.czF = !this.czF;
        fbx fbx2 = new fbx();
        fbx2.y(this.MessageDelegator.DT());
        fbx2.ss(512);
        fbx2.ir(this.czF);
        fbx2.i(this.GUID);
        this.MessageDelegator.a(fbx2);
    }

    private void a(gij gij2) {
        dkh.c(0, this.getClass().getSimpleName(), "handlePhysicsObjectInfoResponse() : Got Response: " + gij2);
    }

    public epl Qb() {
        return this.czG;
    }

    public void Qc() {
        SFColorRGBA[] sFColorRGBAArray = new SFColorRGBA[]{new SFColorRGBA(1.0f, 0.0f, 0.0f, 1.0f), new SFColorRGBA(0.0f, 0.0f, 1.0f, 1.0f), new SFColorRGBA(0.0f, 1.0f, 0.0f, 1.0f)};
        for (int i2 = 0; i2 < 3; ++i2) {
            dmu dmu2 = (dmu)this.MessageDelegator.ef(264);
            dmu2.b(false);
            dmu2.ewu = 1;
            dmu2.auR = new SFVector2(1.0f, 1.0f);
            dmu2.bsI = new SFVector2(0.0f, 0.0f);
            dmu2.ewv = new SFVector2[2];
            dmu2.ewv[0] = new SFVector2(0.0f, 0.0f);
            dmu2.ewv[1] = new SFVector2(0.0f, 0.0f);
            dmu2.ey(false);
            dmu2.i(this.GUID);
            dmu2.Color = sFColorRGBAArray[i2];
            this.czW[i2] = this.MessageDelegator.DT();
            dmu2.c(this.czW[i2]);
            this.czN.a(dmu2);
        }
    }

    private void Qd() {
        for (int i2 = 0; i2 < 3; ++i2) {
            dmu dmu2 = (dmu)this.MessageDelegator.ef(264);
            dmu2.ewu = 2;
            dmu2.ewv = new SFVector2[2];
            dmu2.ewv[0] = new SFVector2();
            dmu2.ewv[1] = new SFVector2();
            dmu2.i(this.GUID);
            dmu2.ey(false);
            dmu2.c(this.czW[i2]);
            this.czN.a(dmu2);
        }
    }

    public void Qe() {
        kfx kfx2 = (kfx)this.MessageDelegator.ef(2050);
        kfx2.ey(false);
        kfx2.ba(this.Camera.Jr());
        kfx2.i(this.GUID);
        kfx2.Hf(1);
        dhb dhb2 = new dhb(this);
        this.czN.a(kfx2, dhb2, null);
    }

    public void Qf() {
        if (!this.czY) {
            return;
        }
        if (this.czW[0] == null) {
            return;
        }
        if (act.agr == null) {
            this.Qd();
            return;
        }
        SFColorRGBA[] sFColorRGBAArray = new SFColorRGBA[]{new SFColorRGBA(1.0f, 0.0f, 0.0f, 1.0f), new SFColorRGBA(0.0f, 0.0f, 1.0f, 1.0f), new SFColorRGBA(0.0f, 1.0f, 0.0f, 1.0f)};
        float f2 = (float)this.cyt / (float)hip.idk;
        float f3 = (float)this.cyu / (float)hip.idl;
        f3 = 1.0f - f3;
        f2 *= 2.0f;
        f3 *= 2.0f;
        f2 -= 1.0f;
        f3 -= 1.0f;
        guv guv2 = (guv)this.MessageDelegator;
        SFGUID sFGUID = this.cyQ.blp();
        if (sFGUID == null) {
            return;
        }
        izh izh2 = (izh)guv2.bkz().br(sFGUID);
        SFVector3 sFVector3 = izh2.getPosition();
        SFVector3 sFVector32 = this.czX.aL(sFVector3);
        if (sFVector32.z < 0.0f || sFVector32.z > 1.0f) {
            this.Qd();
            return;
        }
        jei jei2 = izh2.getRotation();
        SFVector3 sFVector33 = this.Camera.getRotation().cx(new SFVector3(1.0f, 0.0f, 0.0f));
        sFVector33.add(sFVector3);
        SFVector3 sFVector34 = this.czX.aL(sFVector33);
        sFVector34.subtract(sFVector32);
        float f4 = 1.0f / (float)Math.sqrt(sFVector34.x * sFVector34.x + sFVector34.y * sFVector34.y);
        int n2 = -1;
        for (int i2 = 0; i2 < 3; ++i2) {
            SFVector3 sFVector35 = null;
            sFVector35 = i2 == 0 ? new SFVector3(0.4f * f4, 0.0f, 0.0f) : (i2 == 1 ? new SFVector3(0.0f, 0.4f * f4, 0.0f) : new SFVector3(0.0f, 0.0f, 0.4f * f4));
            if (this.cAf) {
                sFVector35 = jei2.cx(sFVector35);
            }
            SFVector3 sFVector36 = sFVector35.createCopy();
            sFVector36.add(sFVector3);
            SFVector3 sFVector37 = this.czX.aL(sFVector36);
            SFVector3 sFVector38 = sFVector37.createCopy();
            sFVector38.subtract(sFVector32);
            sFVector38.z = 0.0f;
            SFVector3 sFVector39 = sFVector38.createCopy();
            sFVector39.z += 0.1f;
            SFVector3 sFVector310 = SFVector3.cross(sFVector38, sFVector39);
            sFVector310.normalize();
            float f5 = -sFVector310.x * sFVector32.x - sFVector310.y * sFVector32.y - sFVector310.z * sFVector32.z;
            float f6 = sFVector310.x * f2 + sFVector310.y * f3 + f5;
            float f7 = f2 - sFVector32.x;
            float f8 = f3 - sFVector32.y;
            float f9 = f7 * sFVector38.x + f8 * sFVector38.y;
            float f10 = sFVector38.length();
            f9 /= f10;
            if ((double)Math.abs(f6) < 0.04 && f9 >= 0.0f && f9 <= f10) {
                n2 = i2;
                if (!this.cAa) {
                    this.cAb = new SFVector2(sFVector32.x, sFVector32.y);
                    this.cAc = new SFVector2(sFVector38.x, sFVector38.y);
                    this.cAd = sFVector35.createCopy();
                    this.cAe = f9;
                }
            }
            dmu dmu2 = (dmu)this.MessageDelegator.ef(264);
            dmu2.ewu = 2;
            dmu2.ewv = new SFVector2[14];
            dmu2.ewv[0] = new SFVector2(sFVector32.x, sFVector32.y);
            dmu2.ewv[1] = new SFVector2(sFVector37.x, sFVector37.y);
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
            dmu2.ewv[2] = new SFVector2(sFVector311.x, sFVector311.y);
            dmu2.ewv[3] = new SFVector2(sFVector37.x, sFVector37.y);
            dmu2.ewv[4] = new SFVector2(sFVector313.x, sFVector313.y);
            dmu2.ewv[5] = new SFVector2(sFVector37.x, sFVector37.y);
            dmu2.ewv[6] = new SFVector2(sFVector32.x, sFVector32.y);
            for (int i3 = 0; i3 < 7; ++i3) {
                SFVector2 sFVector2 = new SFVector2(sFVector310.x, sFVector310.y);
                sFVector2.x = (float)((double)sFVector2.x * 0.005);
                sFVector2.y = (float)((double)sFVector2.y * 0.005);
                SFVector2 sFVector22 = dmu2.ewv[i3];
                dmu2.ewv[i3 + 7] = new SFVector2(sFVector2.x, sFVector2.y);
                dmu2.ewv[i3 + 7].add(sFVector22);
                sFVector22.x -= sFVector2.x;
                sFVector22.y -= sFVector2.y;
            }
            dmu2.c(this.czW[i2]);
            dmu2.i(this.GUID);
            dmu2.ey(false);
            this.czN.a(dmu2);
        }
        if (n2 != this.czZ && !this.cAa) {
            if (this.czZ != -1) {
                dmu dmu3 = (dmu)this.MessageDelegator.ef(264);
                dmu3.Color = sFColorRGBAArray[this.czZ];
                dmu3.ewu = 16;
                dmu3.c(this.czW[this.czZ]);
                dmu3.i(this.GUID);
                dmu3.ey(false);
                this.czN.a(dmu3);
            }
            if (n2 != -1) {
                dmu dmu4 = (dmu)this.MessageDelegator.ef(264);
                dmu4.Color = new SFColorRGBA(1.0f, 1.0f, 0.0f, 1.0f);
                dmu4.ewu = 16;
                dmu4.c(this.czW[n2]);
                dmu4.i(this.GUID);
                dmu4.ey(false);
                this.czN.a(dmu4);
            }
            this.czZ = n2;
        }
    }

    private void Qg() {
        if (!this.czY) {
            return;
        }
        if (!this.cAa) {
            return;
        }
        if (this.cxN) {
            return;
        }
        float f2 = (float)this.cyt / (float)hip.idk;
        float f3 = (float)this.cyu / (float)hip.idl;
        f3 = 1.0f - f3;
        f2 *= 2.0f;
        f3 *= 2.0f;
        float f4 = (f2 -= 1.0f) - this.cAb.x;
        float f5 = (f3 -= 1.0f) - this.cAb.y;
        float f6 = f4 * this.cAc.x + f5 * this.cAc.y;
        float f7 = this.cAc.length();
        float f8 = (f6 /= f7) - this.cAe;
        this.cAe = f6;
        SFVector3 sFVector3 = this.cAd.createCopy();
        sFVector3.multiply(f8 / f7);
        SFGUID sFGUID = this.cyQ.blp();
        if (act.agr != null && sFGUID != null) {
            enl enl2 = (enl)this.MessageDelegator.a(1025, this.GUID, sFGUID);
            enl2.qT(2);
            enl2.setPosition(sFVector3);
            enl2.setRotation(new jei());
            this.MessageDelegator.d(enl2);
        }
    }

    private void Qh() {
        ekv ekv2 = (ekv)this.MessageDelegator.ef(4098);
        ekv2.aIK = this.cyt;
        ekv2.aIL = this.cyu;
        ekv2.fqy = this.cxW;
        ekv2.fqz = this.cxO;
        ekv2.fqA = this.cxP;
        ekv2.i(this.GUID);
        dhc dhc2 = new dhc(this);
        this.czN.a(ekv2, dhc2, null);
    }

    public void Qi() {
        gqn gqn2 = this.Pq();
        SFGUID sFGUID = null;
        for (int i2 = 0; i2 < gqn2.bih().size(); ++i2) {
            List list;
            kof kof2 = (kof)gqn2.bih().get(i2);
            if (i2 == 0 && (list = (List)act.ahD.get(sFGUID = kof2.getGUID())) != null) {
                for (SFGUID sFGUID2 : list) {
                    act.ahE.remove(sFGUID2);
                }
                act.ahD.remove(sFGUID);
            }
            act.ahE.put(kof2.getGUID(), sFGUID);
        }
        act.sT();
    }

    public void Qj() {
        gqn gqn2 = this.Pq();
        for (kof kof2 : gqn2.bih()) {
            act.ahE.remove(kof2.getGUID());
        }
        act.sT();
    }

    public void ik(int n2) {
        if (gxw.hNc == null) {
            return;
        }
        if (n2 == gxw.hNc.hNb.size()) {
            gxw.hNc.blG();
            return;
        }
        while (gxw.hNc.ye(n2)) {
            if (++n2 != gxw.hNc.hNb.size()) continue;
            gxw.hNc.blG();
            return;
        }
        hjr hjr2 = (hjr)this.MessageDelegator.eh(27);
        hjr2.ev = gxw.hNc.yd(n2);
        hjr2.fpP = n2;
        hjr2.i(this.GUID);
        this.MessageDelegator.a(hjr2);
    }

    public void c(String string, int n2, int n3) {
        this.cyt = n2;
        this.cyu = n3;
        this.cxV = 5;
        this.czS = string;
        this.Pr();
    }

    static /* synthetic */ void a(bkm bkm2, int n2, int n3) {
        bkm2.R(n2, n3);
    }
}

