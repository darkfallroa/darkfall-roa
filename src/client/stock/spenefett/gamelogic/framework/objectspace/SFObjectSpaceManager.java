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
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.SFObject$States;
import spenefett.gamelogic.framework.objectspace.SFSystemObjectSpace;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class SFObjectSpaceManager
extends mav {
    private final boolean aagu = false;
    private SFObjectLogicModuleManager adk = null;
    private mpv aagv = new mpv();
    private mfq aagw = new mfq();
    private mfa aagx = new mfa();
    private ekn juf = new ekn();
    private abs aagy = new abs();
    private bbh aagz = new bbh();
    private mad aaha = new mad();
    protected Map aahb = ner.rzk();
    protected List aahc = ner.rzj();
    private ngb aahd = ngb.sbn();
    protected int aahe = 0;
    protected dyf aahf = null;
    protected alg dfl = null;
    protected SFGameTime aahg = null;
    private List aahh = ner.rzj();
    private List aahi = ner.rzj();
    private List aahj = ner.rzj();
    private List aahk = ner.rzj();
    private List aahl = ner.rzj();
    private mdq aahm;
    private mdr aahn;
    private List aaho = ner.rzj();
    private mds aahp = null;
    private mec aahq;
    private mdo aahr;
    private mde aahs;
    private mdn aaht;
    private meg aahu = null;
    private mef aahv = null;
    private mee aahw = null;
    private mdc aahx;
    private mdl aahy;
    private mdj aahz = null;
    private mdz aaia = null;
    private mdi aaib = null;
    private med aaic;
    protected mdg aaid;
    protected mdh aaie = null;
    protected meh aaif = null;
    protected mei aaig = null;
    private List pzd = ner.rzo();
    private mdt aaih;
    private boolean aaii = false;
    private boolean aih = true;
    private boolean aaij = false;

    public void doTick(SFGameTime sFGameTime) {
        this.kci();
        this.aahg = sFGameTime;
        this.abk();
        if (this.aaij || SFDarkfallConfig.sal() && !SFDarkfallConfig.saf()) {
            dxg dxg2 = null;
            for (int i = 0; i < this.aahc.size(); ++i) {
                dxg2 = (dxg)this.aahc.get(i);
                if (!dxg2.isActive()) continue;
                dxg2.doTick(sFGameTime);
            }
        } else {
            dxg dxg3 = (dxg)this.aahb.get(net.bowd);
            if (dxg3 != null) {
                dxg3.doTick(sFGameTime);
            }
            for (int i = 0; i < this.aahc.size(); ++i) {
                dxg3 = (dxg)this.aahc.get(i);
                if (!dxg3.isActive() || dxg3 instanceof SFSystemObjectSpace) continue;
                dxg3.doTick(sFGameTime);
            }
        }
        switch (SFDarkfallConfig.bpmh) {
            case 2: 
            case 3: {
                break;
            }
            default: {
                this.kcm();
            }
        }
        if (SFDarkfallConfig.saf() || SFDarkfallConfig.sah() || SFDarkfallConfig.sam()) {
            this.kcn();
        }
        this.kch();
    }

    protected void kch() {
        if (this.aahz != null) {
            this.aahz.qti();
            this.aahx.qti();
            if (this.aaib != null) {
                this.aaib.qti();
            }
        }
    }

    protected void kci() {
        if (this.aih) {
            String string;
            boolean bl = this.aaij = SFDarkfallConfig.bpmh == 9;
            if (this.aahz != null && !this.aahz.isEmpty()) {
                string = "Requests in pipe for first time tick! NrOfReqs = " + this.aahz.qtj();
                assert (false) : string;
            }
            if (this.aaib != null && !this.aaib.isEmpty()) {
                string = "Render Requests in pipe for first time tick! NrOfReqs = " + this.aaib.qtj();
                assert (false) : string;
            }
            if (this.aahx != null && !this.aahx.isEmpty()) {
                string = "Resource Requests in pipe for first time tick! NrOfReqs = " + this.aahx.qtj();
                assert (false) : string;
            }
            this.aih = false;
        }
    }

    public boolean cqx() {
        for (int i = 0; i < this.aahc.size(); ++i) {
            dxg dxg2 = (dxg)this.aahc.get(i);
            if (dxg2.isReadyToRun()) continue;
            return false;
        }
        return true;
    }

    public Map aby() {
        return this.aahb;
    }

    public SFGameTime fcs() {
        return this.aahg;
    }

    public void ack(SFGameTime sFGameTime) {
        if (this.aahg != null) {
            assert (false);
            return;
        }
        this.aahg = sFGameTime;
    }

    public SFObject aad(SFGUID sFGUID) {
        SFObject sFObject = null;
        dxg dxg2 = this.beq(sFGUID);
        if (dxg2 != null) {
            sFObject = dxg2.aad(sFGUID);
        }
        return sFObject;
    }

    public void abc(SFMessageBase sFMessageBase) {
        SFGUID sFGUID = sFMessageBase.ess();
        dxg dxg2 = this.beq(sFGUID);
        if (dxg2 == null) {
            this.abn(sFMessageBase);
        } else {
            dxg2.abe(sFMessageBase);
        }
    }

    public void aab(SFMiddlewareMessage sFMiddlewareMessage) {
        this.aaf(sFMiddlewareMessage);
    }

    public void aaa(mfr mfr2) {
        if (mfr2.qvt() == null) assert (false) : "Cannot send Request Type[" + mfr2.getRequestType() + "] ! Requesting ObjectGUID is NULL!!!";
        this.aac(mfr2);
    }

    public void aaa(abr abr2) {
        if (abr2.afs == null) assert (false) : "Cannot send AI Request Type[" + abr2.getClass().getSimpleName() + "] ! Requesting ObjectGUID is NULL.";
        this.aab(abr2);
    }

    public void aaa(mpu mpu2) {
        if (mpu2 instanceof mpd) {
            String string = ((mpd)mpu2).rmn();
            if ((string = string.toLowerCase()).contains("smallcube")) {
                return;
            }
        }
        this.aab(mpu2);
    }

    public void aab(mez mez2) {
        this.aac(mez2);
    }

    protected void abn(SFMessageBase sFMessageBase) {
        if (sFMessageBase == null) {
            assert (false);
            return;
        }
        if (sFMessageBase.ess().equalsObjectSpace(net.bpct)) {
            this.abp(sFMessageBase);
            return;
        }
        if (sFMessageBase.ess().equalsObjectSpace(net.bowh)) {
            this.aab((fya)sFMessageBase);
            return;
        }
        if (sFMessageBase.ess().equals(net.boyt)) {
            this.abq(sFMessageBase);
            return;
        }
        if (SFDarkfallConfig.bpky) {
            this.abs(sFMessageBase);
            return;
        }
        if (SFDarkfallConfig.bpkp) {
            if (sFMessageBase.ess().getNodeID() == this.aahd.sbr()) {
                if (sFMessageBase.kos()) {
                    this.aaa(2, sFMessageBase);
                }
                return;
            }
            this.abr(sFMessageBase);
            return;
        }
        if (SFDarkfallConfig.bpli && sFMessageBase.ess().equals(net.bowf) && sFMessageBase instanceof hge) {
            this.aac((hge)sFMessageBase);
            return;
        }
    }

    private void aaa(int n, SFMessageBase sFMessageBase) {
        gxy gxy2 = (gxy)this.aar(11034, net.bovv, sFMessageBase.aej());
        gxy2.cuc(n);
        gxy2.cud(sFMessageBase.kor());
        if (sFMessageBase instanceof ekp) {
            gxy2.cue(((ekp)((Object)sFMessageBase)).hqo());
        }
        gxy2.bjc(sFMessageBase.aej());
        gxy2.bjd(sFMessageBase.ess());
        this.abc(gxy2);
    }

    public final SFMessageBase aar(int n, SFGUID sFGUID, SFGUID sFGUID2) {
        SFMessageBase sFMessageBase = this.juf.chs(n);
        if (sFMessageBase != null) {
            sFMessageBase.bfa(sFGUID2);
            sFMessageBase.aal(sFGUID);
        }
        return sFMessageBase;
    }

    public final SFMiddlewareMessage aas(int n, SFGUID sFGUID, SFGUID sFGUID2) {
        SFMiddlewareMessage sFMiddlewareMessage = this.aaha.dme(n);
        if (sFMiddlewareMessage != null) {
            sFMiddlewareMessage.aal(sFGUID);
            sFMiddlewareMessage.bfa(sFGUID2);
        }
        return sFMiddlewareMessage;
    }

    public final boolean abo(SFMessageBase sFMessageBase) {
        if (sFMessageBase == null) {
            assert (false);
            return false;
        }
        if (sFMessageBase.ess() == null) {
            assert (false);
            return false;
        }
        dxg dxg2 = this.beq(sFMessageBase.ess());
        if (dxg2 != null) {
            return dxg2.abi(sFMessageBase);
        }
        if (sFMessageBase.ess().getNodeID() == net.boqm && sFMessageBase instanceof gwt) {
            this.pzd.add(sFMessageBase);
            return true;
        }
        this.abn(sFMessageBase);
        return false;
    }

    public final boolean aae(SFMiddlewareMessage sFMiddlewareMessage) {
        if (sFMiddlewareMessage == null) {
            String string = "Message was null";
            nhv.aav(5, "SFObjectSpaceManager", "receiveMiddlewareMessageForObject() Message was null");
            assert (false) : "Message was null";
            return false;
        }
        if (sFMiddlewareMessage.ess() == null) {
            return false;
        }
        dxg dxg2 = this.beq(sFMiddlewareMessage.ess());
        if (dxg2 != null) {
            return dxg2.aac(sFMiddlewareMessage);
        }
        return false;
    }

    public void aab(SFResponseBase sFResponseBase) {
        if (sFResponseBase == null) {
            return;
        }
        SFGUID sFGUID = sFResponseBase.qvt();
        if (sFGUID == null) {
            return;
        }
        if (sFResponseBase.qvt().equalsObjectSpace(net.bpct)) {
            this.aac(sFResponseBase);
            return;
        }
        dxg dxg2 = this.beq(sFGUID);
        if (dxg2 == null) {
            String string = "Could not find OS for Response. RequestingObjectGUID = " + String.valueOf(sFGUID) + ", Response = " + String.valueOf(sFResponseBase);
            return;
        }
        dxg2.aaa(sFResponseBase, sFGUID);
    }

    public void aab(SFAIResponseBase sFAIResponseBase) {
        if (sFAIResponseBase == null) {
            return;
        }
        if (sFAIResponseBase.afs == null) {
            return;
        }
        dxg dxg2 = this.beq(sFAIResponseBase.afs);
        if (dxg2 != null) {
            dxg2.aab(sFAIResponseBase);
        }
    }

    public void aab(SFRenderResponseBase sFRenderResponseBase) {
        if (sFRenderResponseBase.qzi().equalsObjectSpace(net.bpct)) {
            this.aac(sFRenderResponseBase);
            return;
        }
        SFGUID sFGUID = sFRenderResponseBase.qzi();
        dxg dxg2 = this.beq(sFGUID);
        if (dxg2 == null) {
            return;
        }
        dxg2.aaa(sFRenderResponseBase, sFGUID);
    }

    public void aab(SFResourceResponseBase sFResourceResponseBase) {
        if (sFResourceResponseBase == null) {
            return;
        }
        if (sFResourceResponseBase.qvt() == null) {
            return;
        }
        SFGUID sFGUID = sFResourceResponseBase.qvt();
        dxg dxg2 = this.beq(sFGUID);
        if (dxg2 == null) {
            return;
        }
        if (sFResourceResponseBase.rnu() == 1) {
            dxg2.aaa(sFResourceResponseBase, sFGUID);
            if (((mqd)sFResourceResponseBase).kph() != 0) {
                Object object;
                SFGUID sFGUID2 = ((mqd)sFResourceResponseBase).bsf();
                String string = null;
                if (sFGUID2 != null && (object = this.aad(sFGUID2)) != null) {
                    string = ((SFObject)object).getObjectDescriptionFilename();
                }
                object = (hhc)this.aar(4098, net.boyu, net.bowf);
                ((hhc)object).bak(true);
                ((hhc)object).ayd("GUID " + String.valueOf(sFGUID2) + "], ObjDesc [" + string + "], ErrorString =" + ((mqd)sFResourceResponseBase).ezv());
                ((hhc)object).aye("Error loading object " + String.valueOf(sFGUID2));
                this.aac((hge)object);
            }
        } else if (sFResourceResponseBase.rnu() == 5) {
            mqo mqo2 = (mqo)sFResourceResponseBase;
            if (mqo2.kph() == 0) {
                nmp[] nmpArray = mqo2.rnv();
                this.aaa(nmpArray);
            }
        } else if (sFResourceResponseBase.rnu() == 6) {
            dxg2.aaa(sFResourceResponseBase, sFGUID);
            if (((mqf)sFResourceResponseBase).kph() != 0) {
                // empty if block
            }
        } else {
            dxg2.aaa(sFResourceResponseBase, sFGUID);
        }
    }

    private void aaa(nmp[] nmpArray) {
        for (int i = 0; i < nmpArray.length; ++i) {
            nmp nmp2 = nmpArray[i];
            if (SFWorldbuilderGlobals.bvxr.containsKey(nmp2.smr())) continue;
            ArrayList arrayList = ner.rzj();
            String[] stringArray = nmp2.sjq();
            for (int j = 0; j < stringArray.length; ++j) {
                String string = stringArray[j];
                nee nee2 = new nee();
                nee2.bqi(string);
                nee2.boy(true);
                arrayList.add(nee2);
            }
            SFWorldbuilderGlobals.bvxr.put(nmp2.smr(), arrayList);
        }
    }

    private void aac(hge hge2) {
        if (!SFDarkfallConfig.bpli) {
            return;
        }
        this.adk.aaa(hge2);
    }

    public void aaa(SFObject sFObject) {
        if (sFObject == null) {
            return;
        }
        if (sFObject.getGUID() == null) {
            assert (false) : "SFObjectSpaceManager (NewObject.getGUID() == null) = " + sFObject.getClass().getName();
            return;
        }
        dxg dxg2 = this.beq(sFObject.getGUID());
        if (dxg2 != null) {
            boolean bl = this.aaa(dxg2, sFObject);
            if (!bl) {
                return;
            }
            dxg2.aaa(sFObject);
        } else if (SFDarkfallConfig.sah()) {
            this.aaa(new SFGUID(sFObject.getGUID().getNodeID(), sFObject.getGUID().getObjectSpaceGUID(), 0));
            this.aaa(sFObject);
        } else assert (false) : "SFObjectSpaceManager no object space (TmpOS != null) = " + sFObject.getClass().getName();
    }

    public void aaa(SFGUID sFGUID) {
        if (sFGUID == null) {
            assert (false);
            return;
        }
        dxg dxg2 = new dxg();
        dxg2.setGUID(sFGUID);
        dxg2.setActive(true);
        this.aac(dxg2);
    }

    public void aac(dxg dxg2) {
        if (dxg2 == null) {
            return;
        }
        if (dxg2.getGUID() == null) {
            return;
        }
        if (this.biyx.ordinal() >= SFModuleBase$ModuleStates.MODULE_STATE_READY.ordinal()) {
            dxg2.auu(true);
        }
        if (this.aahb.containsKey(dxg2.getGUID())) {
            String string = "Can not Add OS [" + dxg2.getObjectDescriptionFilename() + "]. GUID " + String.valueOf(dxg2.getGUID()) + " already exists!";
            hhc hhc2 = (hhc)this.aar(4098, net.boyu, net.bowf);
            hhc2.bak(true);
            hhc2.ayd(string);
            hhc2.aye("Error Adding OS!");
            this.aac(hhc2);
        } else {
            if (SFDarkfallConfig.sag() && dxg2.getGUID().getNodeID() != net.bpct.getNodeID()) {
                nhv.aav(5, "SFObjectSpaceManager", "addObjectSpace() GUID=" + String.valueOf(dxg2.getGUID()));
                nhv.dxp(1);
            }
            dxg2.ack(this.aahg);
            dxg2.aab(this);
            this.aad(dxg2);
            dxg2.initialize();
            this.aahb.put(dxg2.getGUID(), dxg2);
            this.aahc.add(dxg2);
        }
    }

    public nga ben(SFGUID sFGUID) {
        return this.aahd.ajt(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID());
    }

    public dxg beo(SFGUID sFGUID) {
        return this.beq(sFGUID);
    }

    public final SFObject cfv(int n) {
        return this.aagz.aqp(n);
    }

    protected void aad(dxg dxg2) {
        ArrayList arrayList = ner.rzj();
        if ((this.aahe & 2) == 2) {
            arrayList.add(this.aahf);
        }
        if ((this.aahe & 1) == 1) {
            arrayList.add(new dyu());
        }
        if ((this.aahe & 4) == 4) {
            arrayList.add(this.dfl);
        }
        if (arrayList.size() > 0) {
            dxg2.aaa(arrayList.toArray(new dxe[0]));
        } else {
            dxg2.aaa(new dxe[0]);
        }
    }

    public int aoi(SFGUID sFGUID) {
        dxg dxg2 = this.beq(sFGUID);
        if (dxg2 != null) {
            dxg2.aoi(sFGUID);
        }
        return 0;
    }

    public boolean bep(SFGUID sFGUID) {
        dxg dxg2 = this.beq(sFGUID);
        if (dxg2 == null) {
            return false;
        }
        dxg2.cleanUp();
        if (dxg2.isCleanedUp() && this.aaii || !this.aaii) {
            this.aahb.remove(dxg2.getGUID());
            this.aahc.remove(dxg2);
            if (dxg2.kbr().size() > 0) {
                // empty if block
            }
            return true;
        }
        return false;
    }

    public boolean kcj() {
        boolean bl = true;
        ArrayList arrayList = new ArrayList(this.aahc);
        Collections.copy(arrayList, this.aahc);
        for (dxg dxg2 : arrayList) {
            if (this.bep(dxg2.getGUID())) continue;
            bl = false;
        }
        arrayList.clear();
        return bl;
    }

    public void kck() {
        ArrayList arrayList = new ArrayList(this.aahc);
        Collections.copy(arrayList, this.aahc);
        for (dxg dxg2 : arrayList) {
            dxg2.kbt();
        }
        arrayList.clear();
        this.aaii = true;
    }

    public boolean kcl() {
        ArrayList arrayList = new ArrayList(this.aahc);
        Collections.copy(arrayList, this.aahc);
        for (dxg dxg2 : arrayList) {
            if (dxg2.isCleanedUp()) continue;
            return false;
        }
        return true;
    }

    public dxg beq(SFGUID sFGUID) {
        if (sFGUID == null) {
            assert (false) : "Provided GUID is null!";
            return null;
        }
        SFGUID sFGUID2 = sFGUID.getOSGUID();
        dxg dxg2 = (dxg)this.aahb.get(sFGUID2);
        if (dxg2 == null) {
            // empty if block
        }
        return dxg2;
    }

    @Override
    public void aaa(mcz mcz2) {
        super.aaa(mcz2);
        int n = mcz2.qtc();
        switch (n) {
            case 216: {
                this.aaih = (mdt)mcz2;
                break;
            }
            case 7: {
                this.aahh.add(mcz2);
                break;
            }
            case 21: {
                this.aahi.add(mcz2);
                break;
            }
            case 12: {
                this.aahj.add(mcz2);
                break;
            }
            case 22: {
                this.aahk.add(mcz2);
                break;
            }
            case 218: {
                this.aahy = (mdl)mcz2;
                break;
            }
            case 50: {
                this.aaho.add(mcz2);
                break;
            }
            case 51: {
                this.aaho.add(mcz2);
                break;
            }
            case 217: {
                if (this.aahm != null) {
                    nhv.aav(5, this.getClass().getSimpleName(), "addInPipe() : NativeToJavaSimplexMessagePipe is not null!");
                    assert (false);
                    return;
                }
                this.aahm = (mdq)mcz2;
                break;
            }
            case 219: {
                if (this.aahn != null) {
                    nhv.aav(5, this.getClass().getSimpleName(), "addInPipe() : NativeToJavaSimplexMiddlewareMessagePipe is not null!");
                    assert (false);
                    return;
                }
                this.aahn = (mdr)mcz2;
                break;
            }
            case 27: {
                this.aahl.add(mcz2);
                break;
            }
            case 220: {
                this.aahp = (mds)mcz2;
                break;
            }
            case 38: {
                this.aahq = (mec)mcz2;
                break;
            }
            case 224: {
                this.aaht = (mdn)mcz2;
                break;
            }
            case 225: {
                this.aahr = (mdo)mcz2;
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    @Override
    public void aab(mcz mcz2) {
        super.aab(mcz2);
        int n = mcz2.qtc();
        switch (n) {
            case 116: {
                assert (this.aahz == null) : "Cannot add more than one Request OUT pipe!";
                this.aahz = (mdj)mcz2;
                break;
            }
            case 123: {
                assert (this.aahx == null) : "Cannot add more than one ResourceRequest OUT pipe!";
                this.aahx = (mdc)mcz2;
                break;
            }
            case 12: {
                if (!mcz2.qtg().equals(max.bizg)) break;
                assert (this.aahu == null) : "Cannot add more than one GUI out pipe!";
                this.aahu = (meg)mcz2;
                break;
            }
            case 22: {
                if (!mcz2.qtg().equals(max.bizj)) break;
                assert (this.aahv == null) : "Cannot add more than one InputMessage out pipe to GUI!";
                this.aahv = (mef)mcz2;
                break;
            }
            case 30: {
                assert (this.aahw == null) : "Can not add more than one IOMessage out pipe to IOManager!";
                this.aahw = (mee)mcz2;
                break;
            }
            case 117: {
                assert (this.aaid == null) : "Cannot add more than one JavaToNativeSimplexMessage OUT pipe!";
                this.aaid = (mdg)mcz2;
                break;
            }
            case 118: {
                assert (this.aaie == null) : "Cannot add more than one JavaToNativeSimplexMiddlewareMessage OUT pipe!";
                this.aaie = (mdh)mcz2;
                break;
            }
            case 50: {
                assert (this.aaif == null) : "Can't add more than one OSMToOSMMessageOutPipe OUT pipe!";
                this.aaif = (meh)mcz2;
                break;
            }
            case 51: {
                assert (this.aaig == null) : "Can't add more than one OSMToOSMMessageOutPipe2 OUT pipe!";
                this.aaig = (mei)mcz2;
                break;
            }
            case 34: {
                assert (this.aaia == null) : "Cannot add more than one Simplex2DResponsePipe OUT pipe!";
                this.aaia = (mdz)mcz2;
                break;
            }
            case 125: {
                assert (this.aaib == null) : "Cannot add more than one PIPE_TYPE_CONTAINER_RENDER_REQUEST OUT pipe!";
                this.aaib = (mdi)mcz2;
                break;
            }
            case 39: {
                this.aaic = (med)mcz2;
                break;
            }
            case 129: {
                this.aahs = (mde)mcz2;
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    protected void abp(SFMessageBase sFMessageBase) {
        if (SFDarkfallConfig.bpye) {
            assert (this.aahu != null) : "GUIMessageOutPipe is null. Can not add Message, Type[" + sFMessageBase.kor() + "] --> [" + String.valueOf(sFMessageBase) + "] to Pipe!";
            this.aahu.abn(sFMessageBase);
        }
    }

    protected void abq(SFMessageBase sFMessageBase) {
        assert (this.aahv != null) : "InputMessageOutPipe is null. Can not add to Pipe!";
        this.aahv.abn(sFMessageBase);
    }

    protected void aab(fya fya2) {
        assert (this.aahw != null) : "IOMessageOutPipe is null. Can not add to pipe!";
        this.aahw.abn(fya2);
    }

    private void aaf(SFMiddlewareMessage sFMiddlewareMessage) {
        assert (this.aaie != null) : "JavaToNativeMiddlewareMessageOutPipe is null. Can not add to Pipe!";
        this.aaie.aak(sFMiddlewareMessage);
    }

    private void aac(mfr mfr2) {
        assert (this.aahz != null) : "RequestOutPipe is null. Cannot add to Pipe!";
        this.aahz.aak(mfr2);
    }

    private void aab(abr abr2) {
        assert (this.aahs != null) : "JavaToNativeAIReRequestPipe is null. Cannot add to Pipe.";
        this.aahs.aak(abr2);
    }

    private void aab(mpu mpu2) {
        assert (this.aahx != null) : "ResourceRequestOutPipe is null. Cannot add to Pipe!";
        this.aahx.aak(mpu2);
    }

    private void aac(mez mez2) {
        assert (this.aaib != null) : "RenderRequestOutPipe is null. Cannot add to Pipe!";
        this.aaib.aak(mez2);
    }

    private void abr(SFMessageBase sFMessageBase) {
        assert (this.aaid != null) : "JavaToNativeMessageOutPipe is null. Cannot add to Pipe!";
        this.aaid.aak(sFMessageBase);
    }

    private void aac(SFResponseBase sFResponseBase) {
        assert (this.aaia != null) : "Simplex2DResponsePipe is null. Cannot add to Pipe!";
        this.aaia.abn((mqs)sFResponseBase);
    }

    private void aac(SFRenderResponseBase sFRenderResponseBase) {
        assert (this.aaic != null) : "Simplex2DResponsePipe is null. Cannot add to Pipe!";
        this.aaic.abn(sFRenderResponseBase);
    }

    protected void abs(SFMessageBase sFMessageBase) {
        assert (SFDarkfallConfig.bpky);
        assert (SFDarkfallConfig.bpla);
        assert (this.aaif != null);
        if (SFDarkfallConfig.bpld) {
            nsf nsf2 = nsf.sum();
            if (nsf2.hasProxy(sFMessageBase)) {
                if (!nsf2.tryConvert(0, sFMessageBase) && !SFDarkfallConfig.bplh) {
                    assert (false);
                    return;
                }
            } else if (this.juf.cht(sFMessageBase.kor())) {
                // empty if block
            }
        }
        this.aaif.abn(sFMessageBase);
    }

    protected void abt(SFMessageBase sFMessageBase) {
        assert (SFDarkfallConfig.bpky);
        assert (SFDarkfallConfig.bpkz);
        assert (this.aaig != null);
        if (SFDarkfallConfig.bpld) {
            nsf nsf2 = nsf.sum();
            if (nsf2.hasProxy(sFMessageBase)) {
                if (!nsf2.tryConvert(0, sFMessageBase) && !SFDarkfallConfig.bplh) {
                    assert (false);
                    return;
                }
            } else if (this.juf.cht(sFMessageBase.kor())) {
                // empty if block
            }
        }
        this.aaig.abn(sFMessageBase);
    }

    public void kcm() {
        if (!SFDarkfallConfig.bpli) {
            if (this.aaid != null) {
                this.aaid.qti();
            } else {
                nhv.aav(5, this.getClass().getSimpleName(), "flushMessageOutPipes() : JavaToNativeMessageOutPipe is null");
                assert (this.aaid != null) : "JavaToNativeMessageOutPipe is null. Can't flush!";
            }
            if (this.aaie != null) {
                this.aaie.qti();
            } else {
                nhv.aav(5, this.getClass().getSimpleName(), "flushMessageOutPipes() : JavaToNativeMiddlewareMessageOutPipe is null.");
                assert (this.aaie != null) : "JavaToNativeMiddlewareMessageOutPipe is null. Can't flush!";
            }
        }
    }

    protected void kcn() {
        this.aahs.qti();
    }

    private void giv() {
        if (!this.pzd.isEmpty()) {
            SFMessageBase sFMessageBase = (SFMessageBase)this.pzd.get(0);
            this.pzd.remove(0);
            this.abo(sFMessageBase);
        }
    }

    protected void abk() {
        this.giv();
        this.kcx();
        this.kdb();
        this.kcw();
        this.kdc();
        this.kct();
        this.kcu();
        this.kcv();
        this.kcr();
        this.kcs();
        this.kcy();
        this.kco();
    }

    protected void kco() {
        this.kcz();
        this.kcq();
        this.kcp();
        if (SFDarkfallConfig.saf() || SFDarkfallConfig.sah() || SFDarkfallConfig.bpli) {
            this.kda();
        }
    }

    private void kcp() {
        if (this.aahp == null) {
            return;
        }
        SFRenderResponseBase[] sFRenderResponseBaseArray = this.aahp.qtq();
        if (sFRenderResponseBaseArray == null || sFRenderResponseBaseArray.length <= 0) {
            return;
        }
        for (SFRenderResponseBase sFRenderResponseBase : sFRenderResponseBaseArray) {
            if (sFRenderResponseBase == null) continue;
            this.aab(sFRenderResponseBase);
        }
    }

    private void kcq() {
        if (this.aahy == null) {
            return;
        }
        SFResourceResponseBase[] sFResourceResponseBaseArray = this.aahy.qtk();
        if (sFResourceResponseBaseArray == null || sFResourceResponseBaseArray.length <= 0) {
            return;
        }
        for (SFResourceResponseBase sFResourceResponseBase : sFResourceResponseBaseArray) {
            if (sFResourceResponseBase == null) continue;
            this.aab(sFResourceResponseBase);
        }
    }

    protected void kcr() {
        if (this.aahi.isEmpty()) {
            return;
        }
        mdy mdy2 = null;
        int n = this.aahi.size();
        for (int i = 0; i < n; ++i) {
            mdy2 = (mdy)this.aahi.get(i);
            while (!mdy2.isEmpty()) {
                mfr mfr2 = (mfr)mdy2.qtt();
                if (mfr2 == null) continue;
                this.aaa(mfr2);
            }
        }
    }

    protected void kcs() {
        if (this.aaic == null || this.aaic.isEmpty()) {
            return;
        }
        while (!this.aahq.isEmpty()) {
            mez mez2 = (mez)this.aahq.qtt();
            if (mez2 == null) continue;
            this.aab(mez2);
        }
    }

    protected void kct() {
        if (this.aahk.isEmpty()) {
            return;
        }
        mef mef2 = null;
        for (int i = 0; i < this.aahk.size(); ++i) {
            if (SFDarkfallConfig.sam()) {
                mef2 = (mef)this.aahk.get(i);
                int n = 0;
                while (!mef2.isEmpty()) {
                    SFMessageBase sFMessageBase = (SFMessageBase)mef2.qtt();
                    if (sFMessageBase == null) continue;
                    this.abo(sFMessageBase);
                    ++n;
                }
                if (n <= 5) continue;
            }
            mef2 = (mef)this.aahk.get(i);
            while (!mef2.isEmpty()) {
                SFMessageBase sFMessageBase = (SFMessageBase)mef2.qtt();
                if (sFMessageBase == null) continue;
                this.abo(sFMessageBase);
            }
        }
    }

    protected void kcu() {
        if (this.aahj.isEmpty()) {
            return;
        }
        meg meg2 = null;
        for (int i = 0; i < this.aahj.size(); ++i) {
            meg2 = (meg)this.aahj.get(i);
            while (!meg2.isEmpty()) {
                SFMessageBase sFMessageBase = (SFMessageBase)meg2.qtt();
                if (sFMessageBase == null) continue;
                this.abo(sFMessageBase);
            }
        }
    }

    protected void kcv() {
        if (this.aaho.isEmpty()) {
            return;
        }
        meh meh2 = null;
        for (int i = 0; i < this.aaho.size(); ++i) {
            meh2 = (meh)this.aaho.get(i);
            while (!meh2.isEmpty()) {
                SFMessageBase sFMessageBase = (SFMessageBase)meh2.qtt();
                if (sFMessageBase == null) continue;
                this.abo(sFMessageBase);
            }
        }
    }

    protected void kcw() {
        if (this.aahm == null) {
            return;
        }
        SFMessageBase[] sFMessageBaseArray = this.aahm.qto();
        if (sFMessageBaseArray != null && sFMessageBaseArray.length > 0) {
            for (SFMessageBase sFMessageBase : sFMessageBaseArray) {
                if (sFMessageBase == null) {
                    nhv.aav(5, this.getClass().getSimpleName(), "readNativeMessagePipes() : Message is null. W00t.");
                    continue;
                }
                if (sFMessageBase.kor() == 11033 && SFDarkfallConfig.sag()) {
                    gze gze2 = (gze)sFMessageBase;
                    if (gze2.eer.getNodeID() != net.boqm) {
                        gze2.eer = net.aak(gze2.eer, net.boqm, SFDarkfallConfig.aom.getObjectSpaceGUID());
                    }
                }
                this.abo(sFMessageBase);
            }
        }
    }

    protected void kcx() {
        if (this.aahr == null) {
            return;
        }
        Object[] objectArray = this.aahr.qtm();
        if (objectArray == null || objectArray.length <= 0) {
            return;
        }
        for (Object object : objectArray) {
            Object object2;
            if (object == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "readNativeErrorPipes() : ErrorObject is null!");
                continue;
            }
            SFGUID sFGUID = null;
            SFGUID sFGUID2 = null;
            if (object instanceof SFMessageBase) {
                object2 = (SFMessageBase)object;
                sFGUID = ((SFMessageBase)object2).aej();
                sFGUID2 = ((SFMessageBase)object2).ess();
            } else if (object instanceof lzy) {
                object2 = (lzy)object;
                sFGUID = ((lzy)object2).nvz;
                sFGUID2 = ((lzy)object2).acon;
            } else if (object instanceof SFMiddlewareMessage) {
                object2 = (SFMiddlewareMessage)object;
                sFGUID = ((SFMiddlewareMessage)object2).aej();
                sFGUID2 = ((SFMiddlewareMessage)object2).ess();
            } else {
                assert (false) : "Unknown Object returned: " + object.getClass().getName();
                return;
            }
            object2 = this.aad(sFGUID);
            if (object2 == null) {
                if (sFGUID2.getNodeID() >= 1024 && sFGUID2.getNodeID() <= 65500 || sFGUID2.getNodeID() >= 400 && sFGUID2.getNodeID() <= 499) continue;
                assert (false) : "NodeID is not Client! -> " + sFGUID2.getNodeID();
                return;
            }
            if (object instanceof lzy) {
                this.aae((SFMiddlewareMessage)object);
                continue;
            }
            lzy lzy2 = (lzy)this.aas(270, sFGUID2, sFGUID);
            lzy2.biuk = object.getClass().getName();
            lzy2.nvz = sFGUID;
            lzy2.acon = sFGUID2;
            lzy2.biul = 0;
            lzy2.bium = object;
            this.aae(lzy2);
        }
    }

    protected void kcy() {
        if (this.aahn == null) {
            return;
        }
        SFMiddlewareMessage[] sFMiddlewareMessageArray = this.aahn.qtp();
        if (sFMiddlewareMessageArray != null && sFMiddlewareMessageArray.length > 0) {
            for (SFMiddlewareMessage sFMiddlewareMessage : sFMiddlewareMessageArray) {
                if (sFMiddlewareMessage == null) {
                    nhv.aav(5, this.getClass().getSimpleName(), "readNativeMessagePipes() : Message is null. W00t.");
                    continue;
                }
                this.aae(sFMiddlewareMessage);
            }
        }
    }

    protected void kcz() {
        if (this.aaih == null) {
            return;
        }
        SFResponseBase[] sFResponseBaseArray = this.aaih.qtr();
        if (sFResponseBaseArray == null || sFResponseBaseArray.length <= 0) {
            return;
        }
        for (SFResponseBase sFResponseBase : sFResponseBaseArray) {
            if (sFResponseBase == null) continue;
            this.aab(sFResponseBase);
        }
    }

    protected void kda() {
        if (this.aaht == null) {
            return;
        }
        SFAIResponseBase[] sFAIResponseBaseArray = this.aaht.qtl();
        if (sFAIResponseBaseArray == null || sFAIResponseBaseArray.length <= 0) {
            return;
        }
        for (SFAIResponseBase sFAIResponseBase : sFAIResponseBaseArray) {
            if (sFAIResponseBase == null) continue;
            this.aab(sFAIResponseBase);
        }
    }

    protected void kdb() {
        if (this.aahl.isEmpty()) {
            return;
        }
        mek mek2 = null;
        for (int i = 0; i < this.aahl.size(); ++i) {
            mek2 = (mek)this.aahl.get(i);
            dxg dxg2 = null;
            while (!mek2.isEmpty()) {
                dxg2 = (dxg)mek2.qtt();
                this.aac(dxg2);
            }
        }
    }

    protected void kdc() {
        if (this.aahh.isEmpty()) {
            return;
        }
        meb meb2 = null;
        for (int i = 0; i < this.aahh.size(); ++i) {
            meb2 = (meb)this.aahh.get(i);
            SFObject sFObject = null;
            while (!meb2.isEmpty()) {
                sFObject = (SFObject)meb2.qtt();
                this.aaa(sFObject);
            }
        }
    }

    public mfr aae(int n) {
        mfr mfr2 = this.aagw.atj(n);
        if (mfr2 == null) {
            // empty if block
        }
        return mfr2;
    }

    public mez cfr(int n) {
        mez mez2 = this.aagx.dnd(n);
        if (mez2 == null) {
            // empty if block
        }
        return mez2;
    }

    public mpu aag(int n) {
        mpu mpu2 = this.aagv.duh(n);
        if (mpu2 == null) {
            // empty if block
        }
        return mpu2;
    }

    public abr cfs(int n) {
        abr abr2 = this.aagy.aad(n);
        if (abr2 == null) {
            // empty if block
        }
        return abr2;
    }

    protected void kdd() {
        assert (this.aahz != null) : "RequestOutPipe is null. Cannot clear!";
    }

    public void cfw(int n) {
        this.aahe = n;
    }

    public void aaa(dyf dyf2) {
        this.aahf = dyf2;
    }

    public void aaa(alg alg2) {
        this.dfl = alg2;
    }

    public void aaa(SFObjectLogicModuleManager sFObjectLogicModuleManager) {
        this.adk = sFObjectLogicModuleManager;
    }

    @Override
    public void aab(SFModuleBase$ModuleStates sFModuleBase$ModuleStates) {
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
                this.kcj();
                return;
            }
            default: {
                return;
            }
        }
        for (dxg dxg2 : this.aahc) {
            dxg2.aaa(sFObject$States);
        }
        if (sFObject$States == SFObject$States.READY) {
            // empty if block
        }
        super.aab(sFModuleBase$ModuleStates);
    }

    @Override
    public boolean aaa(SFModuleBase$ModuleStates sFModuleBase$ModuleStates) {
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
        for (dxg dxg2 : this.aahc) {
            if (dxg2.aad(sFObject$States)) continue;
            return false;
        }
        if (sFObject$States == SFObject$States.READY) {
            // empty if block
        }
        return true;
    }

    private boolean aaa(dxg dxg2, SFObject sFObject) {
        if (!SFDarkfallConfig.bpli) {
            return true;
        }
        boolean bl = false;
        String string = null;
        switch (dxg2.kca()) {
            case 13: {
                if (sFObject instanceof dwv) break;
                bl = true;
                string = "Can not Add Object to SpawnPoint ObjectSpace. Wrong type!";
                break;
            }
        }
        if (bl) {
            hhc hhc2 = (hhc)this.aar(4098, net.boyu, net.bowf);
            hhc2.bak(true);
            hhc2.ayd(string);
            hhc2.aye("Error Adding Object!");
            this.aac(hhc2);
            return false;
        }
        return true;
    }
}

