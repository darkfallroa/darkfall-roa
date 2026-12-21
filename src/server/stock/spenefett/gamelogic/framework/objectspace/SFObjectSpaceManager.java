// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.objectspace;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.SFObjectLogicModuleManager;
import spenefett.gamelogic.framework.object.SFObject$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class SFObjectSpaceManager
extends lbc {
    private final boolean bX = false;
    private SFObjectLogicModuleManager aQ = null;
    private gqy aFo = new gqy();
    private jjv aFp = new jjv();
    private gmm aFq = new gmm();
    private tb aFr = new tb();
    private gvi aFs = new gvi();
    private lya aFt = new lya();
    private kve aFu = new kve();
    protected Map aFv = kvs.cgz();
    protected List aFw = kvs.cgy();
    private lp aFx = lp.hR();
    protected int aFy = 0;
    protected gzb aFz = null;
    protected kez aFA = null;
    protected SFGameTime aFB = null;
    private List aFC = kvs.cgy();
    private List aFD = kvs.cgy();
    private List aFE = kvs.cgy();
    private List aFF = kvs.cgy();
    private List aFG = kvs.cgy();
    private gcw aFH;
    private hkd aFI;
    private List aFJ = kvs.cgy();
    private bja aFK = null;
    private jcp aFL;
    private hga aFM;
    private cwu aFN;
    private ahc aFO;
    private cod aFP = null;
    private fno aFQ = null;
    private bod aFR = null;
    private cta aFS;
    private hul aFT;
    private kto aFU = null;
    private lg aFV = null;
    private cqh aFW = null;
    private lbo aFX;
    protected xo aFY;
    protected ibe aFZ = null;
    protected afy aGa = null;
    protected acm aGb = null;
    private List aGc = kvs.cgD();
    private gz aGd;
    private boolean aGe = false;
    private boolean vJ = true;
    private boolean aGf = false;

    public void doTick(SFGameTime sFGameTime) {
        this.yv();
        this.aFB = sFGameTime;
        this.yE();
        if (this.aGf || hip.bqD() && !hip.bqy()) {
            guv guv2 = null;
            for (int i2 = 0; i2 < this.aFw.size(); ++i2) {
                guv2 = (guv)this.aFw.get(i2);
                if (!guv2.isActive()) continue;
                guv2.doTick(sFGameTime);
            }
        } else {
            guv guv3 = (guv)this.aFv.get(bvd.cUM);
            if (guv3 != null) {
                guv3.doTick(sFGameTime);
            }
            for (int i3 = 0; i3 < this.aFw.size(); ++i3) {
                guv3 = (guv)this.aFw.get(i3);
                if (!guv3.isActive() || guv3 instanceof kjn) continue;
                guv3.doTick(sFGameTime);
            }
        }
        switch (hip.ieO) {
            case 2: 
            case 3: {
                break;
            }
            default: {
                this.yB();
            }
        }
        if (hip.bqy() || hip.bqA() || hip.bqE()) {
            this.yC();
        }
        this.yu();
    }

    protected void yu() {
        if (this.aFU != null) {
            this.aFU.cmA();
            this.aFS.cmA();
            if (this.aFW != null) {
                this.aFW.cmA();
            }
        }
    }

    protected void yv() {
        if (this.vJ) {
            String string;
            boolean bl2 = this.aGf = hip.ieO == 9;
            if (this.aFU != null && !this.aFU.isEmpty()) {
                string = "Requests in pipe for first time tick! NrOfReqs = " + this.aFU.cmB();
                assert (false) : string;
            }
            if (this.aFW != null && !this.aFW.isEmpty()) {
                string = "Render Requests in pipe for first time tick! NrOfReqs = " + this.aFW.cmB();
                assert (false) : string;
            }
            if (this.aFS != null && !this.aFS.isEmpty()) {
                string = "Resource Requests in pipe for first time tick! NrOfReqs = " + this.aFS.cmB();
                assert (false) : string;
            }
            this.vJ = false;
        }
    }

    public boolean px() {
        for (int i2 = 0; i2 < this.aFw.size(); ++i2) {
            guv guv2 = (guv)this.aFw.get(i2);
            if (guv2.isReadyToRun()) continue;
            return false;
        }
        return true;
    }

    public Map yw() {
        return this.aFv;
    }

    public SFGameTime yx() {
        return this.aFB;
    }

    public void k(SFGameTime sFGameTime) {
        if (this.aFB != null) {
            assert (false);
            return;
        }
        this.aFB = sFGameTime;
    }

    public kof br(SFGUID sFGUID) {
        kof kof2 = null;
        guv guv2 = this.bx(sFGUID);
        if (guv2 != null) {
            kof2 = guv2.br(sFGUID);
        }
        return kof2;
    }

    public void d(SFMessageBase sFMessageBase) {
        SFGUID sFGUID = sFMessageBase.alC();
        guv guv2 = this.bx(sFGUID);
        if (guv2 == null) {
            this.e(sFMessageBase);
        } else {
            guv2.B(sFMessageBase);
        }
    }

    public void b(SFMiddlewareMessage sFMiddlewareMessage) {
        this.d(sFMiddlewareMessage);
    }

    public void a(jad jad2) {
        if (jad2.GC() == null) assert (false) : "Cannot send Request Type[" + jad2.getRequestType() + "] ! Requesting ObjectGUID is NULL!!!";
        this.b(jad2);
    }

    public void a(fue fue2) {
        if (fue2.ada == null) assert (false) : "Cannot send AI Request Type[" + fue2.getClass().getSimpleName() + "] ! Requesting ObjectGUID is NULL.";
        this.b(fue2);
    }

    public void a(egv egv2) {
        if (egv2 instanceof adf) {
            String string = ((adf)egv2).sg();
            if ((string = string.toLowerCase()).contains("smallcube")) {
                return;
            }
        }
        this.b(egv2);
    }

    public void a(ayp ayp2) {
        this.b(ayp2);
    }

    protected void e(SFMessageBase sFMessageBase) {
        if (sFMessageBase == null) {
            assert (false);
            return;
        }
        if (sFMessageBase.alC().equalsObjectSpace(bvd.cXH)) {
            this.g(sFMessageBase);
            return;
        }
        if (sFMessageBase.alC().equalsObjectSpace(bvd.cUQ)) {
            this.a((jjp)sFMessageBase);
            return;
        }
        if (sFMessageBase.alC().equals(bvd.cVS)) {
            this.h(sFMessageBase);
            return;
        }
        if (hip.ief) {
            this.j(sFMessageBase);
            return;
        }
        if (hip.idW) {
            if (sFMessageBase.alC().getNodeID() == this.aFx.getNodeID()) {
                if (sFMessageBase.bMX()) {
                    this.a(2, sFMessageBase);
                }
                return;
            }
            this.i(sFMessageBase);
            return;
        }
        if (hip.iep && sFMessageBase.alC().equals(bvd.cUO) && sFMessageBase instanceof gky) {
            this.a((gky)sFMessageBase);
            return;
        }
    }

    private void a(int n2, SFMessageBase sFMessageBase) {
        lpv lpv2 = (lpv)this.a(11034, bvd.cUE, sFMessageBase.cC());
        lpv2.xH(n2);
        lpv2.LB(sFMessageBase.caC());
        if (sFMessageBase instanceof hbm) {
            lpv2.LC(((hbm)((Object)sFMessageBase)).ac());
        }
        lpv2.mU(sFMessageBase.cC());
        lpv2.mV(sFMessageBase.alC());
        this.d(lpv2);
    }

    public final SFMessageBase a(int n2, SFGUID sFGUID, SFGUID sFGUID2) {
        SFMessageBase sFMessageBase = this.aFr.bV(n2);
        if (sFMessageBase != null) {
            sFMessageBase.hD(sFGUID2);
            sFMessageBase.l(sFGUID);
        }
        return sFMessageBase;
    }

    public final SFMiddlewareMessage b(int n2, SFGUID sFGUID, SFGUID sFGUID2) {
        SFMiddlewareMessage sFMiddlewareMessage = this.aFu.Ik(n2);
        if (sFMiddlewareMessage != null) {
            sFMiddlewareMessage.l(sFGUID);
            sFMiddlewareMessage.hD(sFGUID2);
        }
        return sFMiddlewareMessage;
    }

    public final boolean f(SFMessageBase sFMessageBase) {
        if (sFMessageBase == null) {
            assert (false);
            return false;
        }
        if (sFMessageBase.alC() == null) {
            assert (false);
            return false;
        }
        guv guv2 = this.bx(sFMessageBase.alC());
        if (guv2 != null) {
            return guv2.f(sFMessageBase);
        }
        if (sFMessageBase.alC().getNodeID() == bvd.cSg && sFMessageBase instanceof qb) {
            this.aGc.add(sFMessageBase);
            return true;
        }
        this.e(sFMessageBase);
        return false;
    }

    public final boolean c(SFMiddlewareMessage sFMiddlewareMessage) {
        if (sFMiddlewareMessage == null) {
            String string = "Message was null";
            dkh.c(5, "SFObjectSpaceManager", "receiveMiddlewareMessageForObject() Message was null");
            assert (false) : "Message was null";
            return false;
        }
        if (sFMiddlewareMessage.alC() == null) {
            return false;
        }
        guv guv2 = this.bx(sFMiddlewareMessage.alC());
        if (guv2 != null) {
            return guv2.c(sFMiddlewareMessage);
        }
        return false;
    }

    public void b(SFResponseBase sFResponseBase) {
        if (sFResponseBase == null) {
            return;
        }
        SFGUID sFGUID = sFResponseBase.GC();
        if (sFGUID == null) {
            return;
        }
        if (sFResponseBase.GC().equalsObjectSpace(bvd.cXH)) {
            this.c(sFResponseBase);
            return;
        }
        guv guv2 = this.bx(sFGUID);
        if (guv2 == null) {
            String string = "Could not find OS for Response. RequestingObjectGUID = " + sFGUID + ", Response = " + sFResponseBase;
            return;
        }
        guv2.a(sFResponseBase, sFGUID);
    }

    public void b(SFAIResponseBase sFAIResponseBase) {
        if (sFAIResponseBase == null) {
            return;
        }
        if (sFAIResponseBase.ada == null) {
            return;
        }
        guv guv2 = this.bx(sFAIResponseBase.ada);
        if (guv2 != null) {
            guv2.b(sFAIResponseBase);
        }
    }

    public void b(SFRenderResponseBase sFRenderResponseBase) {
        if (sFRenderResponseBase.GC().equalsObjectSpace(bvd.cXH)) {
            this.c(sFRenderResponseBase);
            return;
        }
        SFGUID sFGUID = sFRenderResponseBase.GC();
        guv guv2 = this.bx(sFGUID);
        if (guv2 == null) {
            return;
        }
        guv2.a(sFRenderResponseBase, sFGUID);
    }

    public void b(SFResourceResponseBase sFResourceResponseBase) {
        if (sFResourceResponseBase == null) {
            return;
        }
        if (sFResourceResponseBase.GC() == null) {
            return;
        }
        SFGUID sFGUID = sFResourceResponseBase.GC();
        guv guv2 = this.bx(sFGUID);
        if (guv2 == null) {
            return;
        }
        if (sFResourceResponseBase.aFn() == 1) {
            guv2.a(sFResourceResponseBase, sFGUID);
            if (((exm)sFResourceResponseBase).getResult() != 0) {
                Object object;
                SFGUID sFGUID2 = ((exm)sFResourceResponseBase).aj();
                String string = null;
                if (sFGUID2 != null && (object = this.br(sFGUID2)) != null) {
                    string = ((kof)object).getObjectDescriptionFilename();
                }
                object = (bim)this.a(4098, bvd.cVT, bvd.cUO);
                ((bim)object).cL(true);
                ((bim)object).dQ("GUID " + sFGUID2 + "], ObjDesc [" + string + "], ErrorString =" + ((exm)sFResourceResponseBase).getErrorString());
                ((bim)object).dR("Error loading object " + sFGUID2);
                this.a((gky)object);
            }
        } else if (sFResourceResponseBase.aFn() == 5) {
            edr edr2 = (edr)sFResourceResponseBase;
            if (edr2.getResult() == 0) {
                ov[] ovArray = edr2.aAU();
                this.a(ovArray);
            }
        } else if (sFResourceResponseBase.aFn() == 6) {
            guv2.a(sFResourceResponseBase, sFGUID);
            if (((ll)sFResourceResponseBase).getResult() != 0) {
                // empty if block
            }
        } else {
            guv2.a(sFResourceResponseBase, sFGUID);
        }
    }

    private void a(ov[] ovArray) {
        for (int i2 = 0; i2 < ovArray.length; ++i2) {
            ov ov2 = ovArray[i2];
            if (act.agY.containsKey(ov2.lA())) continue;
            ArrayList arrayList = kvs.cgy();
            String[] stringArray = ov2.ly();
            for (int i3 = 0; i3 < stringArray.length; ++i3) {
                String string = stringArray[i3];
                fnu fnu2 = new fnu();
                fnu2.iB(string);
                fnu2.iS(true);
                arrayList.add(fnu2);
            }
            act.agY.put(ov2.lA(), arrayList);
        }
    }

    private void a(gky gky2) {
        if (!hip.iep) {
            return;
        }
        this.aQ.c(gky2);
    }

    public void a(kof kof2) {
        if (kof2 == null) {
            return;
        }
        if (kof2.getGUID() == null) {
            assert (false);
            return;
        }
        guv guv2 = this.bx(kof2.getGUID());
        if (guv2 != null) {
            boolean bl2 = this.a(guv2, kof2);
            if (!bl2) {
                return;
            }
            guv2.a(kof2);
        } else if (hip.bqA()) {
            this.bs(new SFGUID(kof2.getGUID().getNodeID(), kof2.getGUID().getObjectSpaceGUID(), 0));
            this.a(kof2);
        } else assert (false);
    }

    public void bs(SFGUID sFGUID) {
        if (sFGUID == null) {
            assert (false);
            return;
        }
        guv guv2 = new guv();
        guv2.setGUID(sFGUID);
        guv2.setActive(true);
        this.a(guv2);
    }

    public void a(guv guv2) {
        if (guv2 == null) {
            return;
        }
        if (guv2.getGUID() == null) {
            return;
        }
        if (this.kTG.ordinal() >= SFModuleBase$ModuleStates.MODULE_STATE_READY.ordinal()) {
            guv2.kQ(true);
        }
        if (this.aFv.containsKey(guv2.getGUID())) {
            String string = "Can not Add OS [" + guv2.getObjectDescriptionFilename() + "]. GUID " + guv2.getGUID() + " already exists!";
            bim bim2 = (bim)this.a(4098, bvd.cVT, bvd.cUO);
            bim2.cL(true);
            bim2.dQ(string);
            bim2.dR("Error Adding OS!");
            this.a(bim2);
        } else {
            if (hip.bqz() && guv2.getGUID().getNodeID() != bvd.cXH.getNodeID()) {
                dkh.c(5, "SFObjectSpaceManager", "addObjectSpace() GUID=" + guv2.getGUID());
                dkh.od(1);
            }
            guv2.k(this.aFB);
            guv2.a(this);
            this.b(guv2);
            guv2.initialize();
            this.aFv.put(guv2.getGUID(), guv2);
            this.aFw.add(guv2);
        }
    }

    public fro bt(SFGUID sFGUID) {
        return this.aFx.i(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID());
    }

    public guv bu(SFGUID sFGUID) {
        return this.bx(sFGUID);
    }

    public final kof ee(int n2) {
        return this.aFt.Ho(n2);
    }

    protected void b(guv guv2) {
        ArrayList arrayList = kvs.cgy();
        if ((this.aFy & 2) == 2) {
            arrayList.add(this.aFz);
        }
        if ((this.aFy & 1) == 1) {
            arrayList.add(new ato());
        }
        if ((this.aFy & 4) == 4) {
            arrayList.add(this.aFA);
        }
        if (arrayList.size() > 0) {
            guv2.a(arrayList.toArray(new arh[0]));
        } else {
            guv2.a(new arh[0]);
        }
    }

    public int bv(SFGUID sFGUID) {
        guv guv2 = this.bx(sFGUID);
        if (guv2 != null) {
            guv2.bv(sFGUID);
        }
        return 0;
    }

    public boolean bw(SFGUID sFGUID) {
        guv guv2 = this.bx(sFGUID);
        if (guv2 == null) {
            return false;
        }
        guv2.cleanUp();
        if (guv2.isCleanedUp() && this.aGe || !this.aGe) {
            this.aFv.remove(guv2.getGUID());
            this.aFw.remove(guv2);
            if (guv2.bky().size() > 0) {
                // empty if block
            }
            return true;
        }
        return false;
    }

    public boolean yy() {
        boolean bl2 = true;
        ArrayList arrayList = new ArrayList(this.aFw);
        Collections.copy(arrayList, this.aFw);
        for (guv guv2 : arrayList) {
            if (this.bw(guv2.getGUID())) continue;
            bl2 = false;
        }
        arrayList.clear();
        return bl2;
    }

    public void yz() {
        ArrayList arrayList = new ArrayList(this.aFw);
        Collections.copy(arrayList, this.aFw);
        for (guv guv2 : arrayList) {
            guv2.bkA();
        }
        arrayList.clear();
        this.aGe = true;
    }

    public boolean yA() {
        ArrayList arrayList = new ArrayList(this.aFw);
        Collections.copy(arrayList, this.aFw);
        for (guv guv2 : arrayList) {
            if (guv2.isCleanedUp()) continue;
            return false;
        }
        return true;
    }

    public guv bx(SFGUID sFGUID) {
        if (sFGUID == null) {
            assert (false) : "Provided GUID is null!";
            return null;
        }
        SFGUID sFGUID2 = sFGUID.getOSGUID();
        guv guv2 = (guv)this.aFv.get(sFGUID2);
        if (guv2 == null) {
            // empty if block
        }
        return guv2;
    }

    @Override
    public void b(kot kot2) {
        super.b(kot2);
        int n2 = kot2.fa();
        switch (n2) {
            case 216: {
                this.aGd = (gz)kot2;
                break;
            }
            case 7: {
                this.aFC.add(kot2);
                break;
            }
            case 21: {
                this.aFD.add(kot2);
                break;
            }
            case 12: {
                this.aFE.add(kot2);
                break;
            }
            case 22: {
                this.aFF.add(kot2);
                break;
            }
            case 218: {
                this.aFT = (hul)kot2;
                break;
            }
            case 50: {
                this.aFJ.add(kot2);
                break;
            }
            case 51: {
                this.aFJ.add(kot2);
                break;
            }
            case 217: {
                if (this.aFH != null) {
                    dkh.c(5, this.getClass().getSimpleName(), "addInPipe() : NativeToJavaSimplexMessagePipe is not null!");
                    assert (false);
                    return;
                }
                this.aFH = (gcw)kot2;
                break;
            }
            case 219: {
                if (this.aFI != null) {
                    dkh.c(5, this.getClass().getSimpleName(), "addInPipe() : NativeToJavaSimplexMiddlewareMessagePipe is not null!");
                    assert (false);
                    return;
                }
                this.aFI = (hkd)kot2;
                break;
            }
            case 27: {
                this.aFG.add(kot2);
                break;
            }
            case 220: {
                this.aFK = (bja)kot2;
                break;
            }
            case 38: {
                this.aFL = (jcp)kot2;
                break;
            }
            case 224: {
                this.aFO = (ahc)kot2;
                break;
            }
            case 225: {
                this.aFM = (hga)kot2;
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    @Override
    public void c(kot kot2) {
        super.c(kot2);
        int n2 = kot2.fa();
        switch (n2) {
            case 116: {
                assert (this.aFU == null) : "Cannot add more than one Request OUT pipe!";
                this.aFU = (kto)kot2;
                break;
            }
            case 123: {
                assert (this.aFS == null) : "Cannot add more than one ResourceRequest OUT pipe!";
                this.aFS = (cta)kot2;
                break;
            }
            case 12: {
                if (!kot2.cdH().equals(jtq.jQu)) break;
                assert (this.aFP == null) : "Cannot add more than one GUI out pipe!";
                this.aFP = (cod)kot2;
                break;
            }
            case 22: {
                if (!kot2.cdH().equals(jtq.jQx)) break;
                assert (this.aFQ == null) : "Cannot add more than one InputMessage out pipe to GUI!";
                this.aFQ = (fno)kot2;
                break;
            }
            case 30: {
                assert (this.aFR == null) : "Can not add more than one IOMessage out pipe to IOManager!";
                this.aFR = (bod)kot2;
                break;
            }
            case 117: {
                assert (this.aFY == null) : "Cannot add more than one JavaToNativeSimplexMessage OUT pipe!";
                this.aFY = (xo)kot2;
                break;
            }
            case 118: {
                assert (this.aFZ == null) : "Cannot add more than one JavaToNativeSimplexMiddlewareMessage OUT pipe!";
                this.aFZ = (ibe)kot2;
                break;
            }
            case 50: {
                assert (this.aGa == null) : "Can't add more than one OSMToOSMMessageOutPipe OUT pipe!";
                this.aGa = (afy)kot2;
                break;
            }
            case 51: {
                assert (this.aGb == null) : "Can't add more than one OSMToOSMMessageOutPipe2 OUT pipe!";
                this.aGb = (acm)kot2;
                break;
            }
            case 34: {
                assert (this.aFV == null) : "Cannot add more than one Simplex2DResponsePipe OUT pipe!";
                this.aFV = (lg)kot2;
                break;
            }
            case 125: {
                assert (this.aFW == null) : "Cannot add more than one PIPE_TYPE_CONTAINER_RENDER_REQUEST OUT pipe!";
                this.aFW = (cqh)kot2;
                break;
            }
            case 39: {
                this.aFX = (lbo)kot2;
                break;
            }
            case 129: {
                this.aFN = (cwu)kot2;
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    protected void g(SFMessageBase sFMessageBase) {
        if (hip.ikb) {
            assert (this.aFP != null) : "GUIMessageOutPipe is null. Can not add Message, Type[" + sFMessageBase.caC() + "] --> [" + sFMessageBase + "] to Pipe!";
            this.aFP.ac(sFMessageBase);
        }
    }

    protected void h(SFMessageBase sFMessageBase) {
        assert (this.aFQ != null) : "InputMessageOutPipe is null. Can not add to Pipe!";
        this.aFQ.ac(sFMessageBase);
    }

    protected void a(jjp jjp2) {
        assert (this.aFR != null) : "IOMessageOutPipe is null. Can not add to pipe!";
        this.aFR.ac(jjp2);
    }

    private void d(SFMiddlewareMessage sFMiddlewareMessage) {
        assert (this.aFZ != null) : "JavaToNativeMiddlewareMessageOutPipe is null. Can not add to Pipe!";
        this.aFZ.ac(sFMiddlewareMessage);
    }

    private void b(jad jad2) {
        assert (this.aFU != null) : "RequestOutPipe is null. Cannot add to Pipe!";
        this.aFU.ac(jad2);
    }

    private void b(fue fue2) {
        assert (this.aFN != null) : "JavaToNativeAIReRequestPipe is null. Cannot add to Pipe.";
        this.aFN.ac(fue2);
    }

    private void b(egv egv2) {
        assert (this.aFS != null) : "ResourceRequestOutPipe is null. Cannot add to Pipe!";
        this.aFS.ac(egv2);
    }

    private void b(ayp ayp2) {
        assert (this.aFW != null) : "RenderRequestOutPipe is null. Cannot add to Pipe!";
        this.aFW.ac(ayp2);
    }

    private void i(SFMessageBase sFMessageBase) {
        assert (this.aFY != null) : "JavaToNativeMessageOutPipe is null. Cannot add to Pipe!";
        this.aFY.ac(sFMessageBase);
    }

    private void c(SFResponseBase sFResponseBase) {
        assert (this.aFV != null) : "Simplex2DResponsePipe is null. Cannot add to Pipe!";
        this.aFV.ac((ny)sFResponseBase);
    }

    private void c(SFRenderResponseBase sFRenderResponseBase) {
        assert (this.aFX != null) : "Simplex2DResponsePipe is null. Cannot add to Pipe!";
        this.aFX.ac(sFRenderResponseBase);
    }

    protected void j(SFMessageBase sFMessageBase) {
        assert (hip.ief);
        assert (hip.ieh);
        assert (this.aGa != null);
        if (hip.iek) {
            cze cze2 = cze.ams();
            if (cze2.hasProxy(sFMessageBase)) {
                if (!cze2.tryConvert(0, sFMessageBase) && !hip.ieo) {
                    assert (false);
                    return;
                }
            } else if (this.aFr.bW(sFMessageBase.caC())) {
                // empty if block
            }
        }
        this.aGa.ac(sFMessageBase);
    }

    protected void k(SFMessageBase sFMessageBase) {
        assert (hip.ief);
        assert (hip.ieg);
        assert (this.aGb != null);
        if (hip.iek) {
            cze cze2 = cze.ams();
            if (cze2.hasProxy(sFMessageBase)) {
                if (!cze2.tryConvert(0, sFMessageBase) && !hip.ieo) {
                    assert (false);
                    return;
                }
            } else if (this.aFr.bW(sFMessageBase.caC())) {
                // empty if block
            }
        }
        this.aGb.ac(sFMessageBase);
    }

    public void yB() {
        if (!hip.iep) {
            if (this.aFY != null) {
                this.aFY.cmA();
            } else {
                dkh.c(5, this.getClass().getSimpleName(), "flushMessageOutPipes() : JavaToNativeMessageOutPipe is null");
                assert (this.aFY != null) : "JavaToNativeMessageOutPipe is null. Can't flush!";
            }
            if (this.aFZ != null) {
                this.aFZ.cmA();
            } else {
                dkh.c(5, this.getClass().getSimpleName(), "flushMessageOutPipes() : JavaToNativeMiddlewareMessageOutPipe is null.");
                assert (this.aFZ != null) : "JavaToNativeMiddlewareMessageOutPipe is null. Can't flush!";
            }
        }
    }

    protected void yC() {
        this.aFN.cmA();
    }

    private void yD() {
        if (!this.aGc.isEmpty()) {
            SFMessageBase sFMessageBase = (SFMessageBase)this.aGc.get(0);
            this.aGc.remove(0);
            this.f(sFMessageBase);
        }
    }

    protected void yE() {
        this.yD();
        this.yO();
        this.yS();
        this.yN();
        this.yT();
        this.yK();
        this.yL();
        this.yM();
        this.yI();
        this.yJ();
        this.yP();
        this.yF();
    }

    protected void yF() {
        this.yQ();
        this.yH();
        this.yG();
        if (hip.bqy() || hip.bqA() || hip.iep) {
            this.yR();
        }
    }

    private void yG() {
        if (this.aFK == null) {
            return;
        }
        SFRenderResponseBase[] sFRenderResponseBaseArray = this.aFK.Ob();
        if (sFRenderResponseBaseArray == null || sFRenderResponseBaseArray.length <= 0) {
            return;
        }
        for (SFRenderResponseBase sFRenderResponseBase : sFRenderResponseBaseArray) {
            if (sFRenderResponseBase == null) continue;
            this.b(sFRenderResponseBase);
        }
    }

    private void yH() {
        if (this.aFT == null) {
            return;
        }
        SFResourceResponseBase[] sFResourceResponseBaseArray = this.aFT.bxt();
        if (sFResourceResponseBaseArray == null || sFResourceResponseBaseArray.length <= 0) {
            return;
        }
        for (SFResourceResponseBase sFResourceResponseBase : sFResourceResponseBaseArray) {
            if (sFResourceResponseBase == null) continue;
            this.b(sFResourceResponseBase);
        }
    }

    protected void yI() {
        if (this.aFD.isEmpty()) {
            return;
        }
        cwt cwt2 = null;
        int n2 = this.aFD.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            cwt2 = (cwt)this.aFD.get(i2);
            while (!cwt2.isEmpty()) {
                jad jad2 = (jad)cwt2.getObject();
                if (jad2 == null) continue;
                this.a(jad2);
            }
        }
    }

    protected void yJ() {
        if (this.aFX == null || this.aFX.isEmpty()) {
            return;
        }
        while (!this.aFL.isEmpty()) {
            ayp ayp2 = (ayp)this.aFL.getObject();
            if (ayp2 == null) continue;
            this.a(ayp2);
        }
    }

    protected void yK() {
        if (this.aFF.isEmpty()) {
            return;
        }
        fno fno2 = null;
        for (int i2 = 0; i2 < this.aFF.size(); ++i2) {
            if (hip.bqE()) {
                fno2 = (fno)this.aFF.get(i2);
                int n2 = 0;
                while (!fno2.isEmpty()) {
                    SFMessageBase sFMessageBase = (SFMessageBase)fno2.getObject();
                    this.f(sFMessageBase);
                    ++n2;
                }
                if (n2 <= 5) continue;
            }
            fno2 = (fno)this.aFF.get(i2);
            while (!fno2.isEmpty()) {
                SFMessageBase sFMessageBase = (SFMessageBase)fno2.getObject();
                this.f(sFMessageBase);
            }
        }
    }

    protected void yL() {
        if (this.aFE.isEmpty()) {
            return;
        }
        cod cod2 = null;
        for (int i2 = 0; i2 < this.aFE.size(); ++i2) {
            cod2 = (cod)this.aFE.get(i2);
            while (!cod2.isEmpty()) {
                SFMessageBase sFMessageBase = (SFMessageBase)cod2.getObject();
                if (sFMessageBase == null) continue;
                this.f(sFMessageBase);
            }
        }
    }

    protected void yM() {
        if (this.aFJ.isEmpty()) {
            return;
        }
        afy afy2 = null;
        for (int i2 = 0; i2 < this.aFJ.size(); ++i2) {
            afy2 = (afy)this.aFJ.get(i2);
            while (!afy2.isEmpty()) {
                SFMessageBase sFMessageBase = (SFMessageBase)afy2.getObject();
                if (sFMessageBase == null) continue;
                this.f(sFMessageBase);
            }
        }
    }

    protected void yN() {
        if (this.aFH == null) {
            return;
        }
        SFMessageBase[] sFMessageBaseArray = this.aFH.bbk();
        if (sFMessageBaseArray != null && sFMessageBaseArray.length > 0) {
            for (SFMessageBase sFMessageBase : sFMessageBaseArray) {
                if (sFMessageBase == null) {
                    dkh.c(5, this.getClass().getSimpleName(), "readNativeMessagePipes() : Message is null. W00t.");
                    continue;
                }
                if (sFMessageBase.caC() == 11033 && hip.bqz()) {
                    brv brv2 = (brv)sFMessageBase;
                    if (brv2.bT.getNodeID() != bvd.cSg) {
                        brv2.bT = bvd.e(brv2.bT, bvd.cSg, hip.gQ.getObjectSpaceGUID());
                    }
                }
                this.f(sFMessageBase);
            }
        }
    }

    protected void yO() {
        if (this.aFM == null) {
            return;
        }
        Object[] objectArray = this.aFM.bpy();
        if (objectArray == null || objectArray.length <= 0) {
            return;
        }
        for (Object object : objectArray) {
            Object object2;
            if (object == null) {
                dkh.c(5, this.getClass().getSimpleName(), "readNativeErrorPipes() : ErrorObject is null!");
                continue;
            }
            SFGUID sFGUID = null;
            SFGUID sFGUID2 = null;
            if (object instanceof SFMessageBase) {
                object2 = (SFMessageBase)object;
                sFGUID = ((SFMessageBase)object2).cC();
                sFGUID2 = ((SFMessageBase)object2).alC();
            } else if (object instanceof dky) {
                object2 = (dky)object;
                sFGUID = ((dky)object2).eub;
                sFGUID2 = ((dky)object2).euc;
            } else if (object instanceof SFMiddlewareMessage) {
                object2 = (SFMiddlewareMessage)object;
                sFGUID = ((SFMiddlewareMessage)object2).cC();
                sFGUID2 = ((SFMiddlewareMessage)object2).alC();
            } else {
                assert (false) : "Unknown Object returned: " + object.getClass().getName();
                return;
            }
            object2 = this.br(sFGUID);
            if (object2 == null) {
                if (sFGUID2.getNodeID() >= 1024 && sFGUID2.getNodeID() <= 65500 || sFGUID2.getNodeID() >= 400 && sFGUID2.getNodeID() <= 499) continue;
                assert (false) : "NodeID is not Client! -> " + sFGUID2.getNodeID();
                return;
            }
            if (object instanceof dky) {
                this.c((SFMiddlewareMessage)object);
                continue;
            }
            dky dky2 = (dky)this.b(270, sFGUID2, sFGUID);
            dky2.eud = object.getClass().getName();
            dky2.eub = sFGUID;
            dky2.euc = sFGUID2;
            dky2.eue = 0;
            dky2.euf = object;
            this.c(dky2);
        }
    }

    protected void yP() {
        if (this.aFI == null) {
            return;
        }
        SFMiddlewareMessage[] sFMiddlewareMessageArray = this.aFI.brG();
        if (sFMiddlewareMessageArray != null && sFMiddlewareMessageArray.length > 0) {
            for (SFMiddlewareMessage sFMiddlewareMessage : sFMiddlewareMessageArray) {
                if (sFMiddlewareMessage == null) {
                    dkh.c(5, this.getClass().getSimpleName(), "readNativeMessagePipes() : Message is null. W00t.");
                    continue;
                }
                this.c(sFMiddlewareMessage);
            }
        }
    }

    protected void yQ() {
        if (this.aGd == null) {
            return;
        }
        SFResponseBase[] sFResponseBaseArray = this.aGd.fb();
        if (sFResponseBaseArray == null || sFResponseBaseArray.length <= 0) {
            return;
        }
        for (SFResponseBase sFResponseBase : sFResponseBaseArray) {
            if (sFResponseBase == null) continue;
            this.b(sFResponseBase);
        }
    }

    protected void yR() {
        if (this.aFO == null) {
            return;
        }
        SFAIResponseBase[] sFAIResponseBaseArray = this.aFO.vS();
        if (sFAIResponseBaseArray == null || sFAIResponseBaseArray.length <= 0) {
            return;
        }
        for (SFAIResponseBase sFAIResponseBase : sFAIResponseBaseArray) {
            if (sFAIResponseBase == null) continue;
            this.b(sFAIResponseBase);
        }
    }

    protected void yS() {
        if (this.aFG.isEmpty()) {
            return;
        }
        jyf jyf2 = null;
        for (int i2 = 0; i2 < this.aFG.size(); ++i2) {
            jyf2 = (jyf)this.aFG.get(i2);
            guv guv2 = null;
            while (!jyf2.isEmpty()) {
                guv2 = (guv)jyf2.getObject();
                this.a(guv2);
            }
        }
    }

    protected void yT() {
        if (this.aFC.isEmpty()) {
            return;
        }
        hhq hhq2 = null;
        for (int i2 = 0; i2 < this.aFC.size(); ++i2) {
            hhq2 = (hhq)this.aFC.get(i2);
            kof kof2 = null;
            while (!hhq2.isEmpty()) {
                kof2 = (kof)hhq2.getObject();
                this.a(kof2);
            }
        }
    }

    public jad ef(int n2) {
        jad jad2 = this.aFp.uk(n2);
        if (jad2 == null) {
            // empty if block
        }
        return jad2;
    }

    public ayp eg(int n2) {
        ayp ayp2 = this.aFq.wA(n2);
        if (ayp2 == null) {
            // empty if block
        }
        return ayp2;
    }

    public egv eh(int n2) {
        egv egv2 = this.aFo.xa(n2);
        if (egv2 == null) {
            // empty if block
        }
        return egv2;
    }

    public fue ei(int n2) {
        fue fue2 = this.aFs.xG(n2);
        if (fue2 == null) {
            // empty if block
        }
        return fue2;
    }

    protected void yU() {
        assert (this.aFU != null) : "RequestOutPipe is null. Cannot clear!";
    }

    public void ej(int n2) {
        this.aFy = n2;
    }

    public void a(gzb gzb2) {
        this.aFz = gzb2;
    }

    public void a(kez kez2) {
        this.aFA = kez2;
    }

    public void a(SFObjectLogicModuleManager sFObjectLogicModuleManager) {
        this.aQ = sFObjectLogicModuleManager;
    }

    @Override
    public void b(SFModuleBase$ModuleStates sFModuleBase$ModuleStates) {
        SFObject$States sFObject$States = null;
        switch (sFModuleBase$ModuleStates) {
            case MODULE_STATE_CONSTRUCTION: {
                sFObject$States = SFObject$States.INITIALIZED;
                break;
            }
            case MODULE_STATE_READY: {
                sFObject$States = SFObject$States.READY;
                break;
            }
            case MODULE_STATE_RUNNING: {
                sFObject$States = SFObject$States.RUNNING;
                break;
            }
            case MODULE_STATE_PREPARING_FOR_DESTRUCTION: {
                sFObject$States = SFObject$States.PREPARE_FOR_CLEANUP;
                break;
            }
            case MODULE_STATE_DESTRUCTION: {
                sFObject$States = SFObject$States.CLEANUP;
                this.yy();
                return;
            }
            default: {
                return;
            }
        }
        for (guv guv2 : this.aFw) {
            guv2.a(sFObject$States);
        }
        if (sFObject$States == SFObject$States.READY) {
            // empty if block
        }
        super.b(sFModuleBase$ModuleStates);
    }

    @Override
    public boolean a(SFModuleBase$ModuleStates sFModuleBase$ModuleStates) {
        SFObject$States sFObject$States = null;
        switch (sFModuleBase$ModuleStates) {
            case MODULE_STATE_READY: {
                sFObject$States = SFObject$States.READY;
                break;
            }
            case MODULE_STATE_RUNNING: {
                sFObject$States = SFObject$States.RUNNING;
                break;
            }
            case MODULE_STATE_PREPARING_FOR_DESTRUCTION: {
                sFObject$States = SFObject$States.PREPARE_FOR_CLEANUP;
                break;
            }
            case MODULE_STATE_DESTRUCTION: {
                sFObject$States = SFObject$States.CLEANUP;
                break;
            }
            default: {
                return true;
            }
        }
        for (guv guv2 : this.aFw) {
            if (guv2.b(sFObject$States)) continue;
            return false;
        }
        if (sFObject$States == SFObject$States.READY) {
            // empty if block
        }
        return true;
    }

    private boolean a(guv guv2, kof kof2) {
        if (!hip.iep) {
            return true;
        }
        boolean bl2 = false;
        String string = null;
        switch (guv2.bkB()) {
            case 13: {
                if (kof2 instanceof cwp) break;
                bl2 = true;
                string = "Can not Add Object to SpawnPoint ObjectSpace. Wrong type!";
                break;
            }
        }
        if (bl2) {
            bim bim2 = (bim)this.a(4098, bvd.cVT, bvd.cUO);
            bim2.cL(true);
            bim2.dQ(string);
            bim2.dR("Error Adding Object!");
            this.a(bim2);
            return false;
        }
        return true;
    }
}

