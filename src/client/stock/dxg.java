// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.SFObject$States;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class dxg
extends SFObject
implements ekm {
    protected boolean Active = true;
    protected boolean yug = false;
    protected boolean aafp = false;
    protected int aafq = 0;
    protected nga aafr;
    private int cqnb = 0;
    protected SFObjectSpaceManager aic = null;
    protected eaw aafs = null;
    protected dxq aaft = null;
    protected HashMap aafu = (HashMap)ner.rzk();
    private final HashMap aafv = (HashMap)ner.rzk();
    private final HashSet aafw = (HashSet)ner.rzl();
    protected IdentityHashMap aafx = new IdentityHashMap();
    private final ArrayList aafy = ner.rzj();
    private ArrayList aafz = ner.rzj();
    private ArrayList aaga = ner.rzj();
    protected dxe[] aagb = null;
    protected bvw njg = null;
    protected SFGameTime CurrentTime;
    protected ArrayList aagc = ner.rzj();
    protected ArrayList aagd = ner.rzj();
    protected boolean aage = false;
    private final boolean aagf = false;
    private SFGUID aagg = null;
    private boolean aagh = false;
    private dyu aagi = null;
    private alg aagj = null;
    private dyf aagk = null;
    private final int aagl = 2;
    private boolean aagm;
    private boolean aagn;
    private alg dfl = null;
    private boolean aago = false;
    private boolean aagp = false;
    private static final int aagq = 300000;
    private final int aagr = nhd.ajw(0, 300000);
    private boolean azgq = false;

    public dxg() {
        this.ObjectType = 61;
    }

    @Override
    public void initialize() {
        if (this.Initialized) {
            String string = "Already Initialized!";
            assert (false) : "Already Initialized!";
            return;
        }
        if (this.GUID == null) {
            String string = "GUID is null!";
            assert (false) : "GUID is null!";
            return;
        }
        if (this.aic == null) {
            String string = "ObjectSpaceManager is null!";
            assert (false) : "ObjectSpaceManager is null!";
            return;
        }
        if (this.CurrentTime == null) {
            String string = "CurrentTime is null! Something is wrong.";
            assert (false) : "CurrentTime is null! Something is wrong.";
            return;
        }
        if (this.aafr == null) {
            this.aafr = this.aic.ben(this.GUID);
        }
        this.Initialized = true;
        this.njg = new bvw();
        this.njg.setGUID(new SFGUID(this.GUID.getNodeID(), this.GUID.getObjectSpaceGUID(), 1036601));
        this.aaa(this.njg);
        this.aafs = new eaw();
        this.aafs.setGUID(new SFGUID(this.GUID.getNodeID(), this.GUID.getObjectSpaceGUID(), 1036602));
        this.aaa(this.aafs);
        this.aaft = new dxq(this);
        this.aaa(SFObject$States.INITIALIZED);
        this.aago = SFDarkfallConfig.sam();
        this.aagp = SFDarkfallConfig.sai();
    }

    private final void kbc() {
        if (!this.azgq) {
            this.azgq = true;
            nhv.aav(0, this.getClass().getSimpleName(), "doTick1() DIAGNOSTIC : GUID=" + String.valueOf(this.GUID) + ", CurrentObjectState=" + String.valueOf((Object)this.CurrentObjectState) + ", AutomaticStateChanges=" + this.aagh + ", ObjectSpaceManager ModuleState=" + String.valueOf(this.aic != null ? this.aic.qro() : "null"));
        }
        if (this.CurrentObjectState != SFObject$States.RUNNING && this.aagh) {
            if (this.CurrentObjectState == SFObject$States.INITIALIZED) {
                if (this.aad(SFObject$States.READY)) {
                    this.aaa(SFObject$States.READY);
                }
            } else if (this.CurrentObjectState == SFObject$States.READY && this.aad(SFObject$States.RUNNING)) {
                this.aaa(SFObject$States.RUNNING);
            }
        }
    }

    private final void kbd() {
        if (!this.aagd.isEmpty()) {
            int n = this.aagd.size();
            for (int i = 0; i < n; ++i) {
                this.aaa((cgj)this.aagd.get(i));
            }
            this.aagd.clear();
        }
    }

    private final void kbe() {
        this.aage = true;
        if (this.aago) {
            this.acj(this.CurrentTime);
        } else if (!this.aafz.isEmpty()) {
            ArrayList arrayList = this.aaga;
            this.aaga = this.aafz;
            this.aafz = arrayList;
        }
    }

    private final void kbf() {
        if (!this.aafw.isEmpty()) {
            for (SFGUID sFGUID : this.aafw) {
                List list = (List)this.aafv.remove(sFGUID);
                if (list == null) continue;
                for (SFMessageBase sFMessageBase : list) {
                    this.abi(sFMessageBase);
                }
            }
            this.aafw.clear();
        }
        if (!this.aaga.isEmpty()) {
            int n = this.aaga.size();
            for (int i = 0; i < n; ++i) {
                this.abi((SFMessageBase)this.aaga.get(i));
            }
            this.aaga.clear();
        }
    }

    private final void kbg() {
        if (!this.aafy.isEmpty()) {
            int n = this.aafy.size();
            for (int i = 0; i < n; ++i) {
                cgj cgj2 = (cgj)this.aafy.get(i);
                if (!cgj2.isActive()) continue;
                cgj2.doTick(this.CurrentTime);
            }
        }
    }

    private final void kbh() {
        this.aaft.doTick(this.CurrentTime);
        this.aafs.doTick(this.CurrentTime);
    }

    private final void kbi() {
        dyu dyu2 = this.kbn();
        if (dyu2 != null) {
            dyu2.doTick(this.CurrentTime);
        }
    }

    private final void kbj() {
        this.aage = false;
        if (!this.aagc.isEmpty()) {
            int n = this.aagc.size();
            for (int i = 0; i < n; ++i) {
                this.aoi((SFGUID)this.aagc.get(i));
            }
            this.aagc.clear();
        }
    }

    public void doTick(SFGameTime sFGameTime) {
        this.CurrentTime = sFGameTime;
        this.kbc();
        this.kbd();
        this.kbe();
        this.kbf();
        this.kbg();
        this.kbh();
        this.kbi();
        this.kbj();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void acj(SFGameTime sFGameTime) {
        dxg dxg2 = this;
        synchronized (dxg2) {
            ArrayList arrayList = this.aaga;
            this.aaga = this.aafz;
            this.aafz = arrayList;
            if (!this.aafz.isEmpty()) {
                int n = 0;
                for (SFMessageBase sFMessageBase : this.aafz) {
                    ++n;
                }
                assert (false);
                this.aafz.clear();
            }
        }
    }

    public void aaa(SFObject$States sFObject$States) {
        if (sFObject$States == null) {
            assert (false);
            return;
        }
        switch (sFObject$States) {
            case UNINITIALIZED: {
                break;
            }
            case INITIALIZED: {
                break;
            }
            case READY: {
                break;
            }
            case RUNNING: {
                if (this.CurrentObjectState != SFObject$States.READY) break;
                if (this.isReadyToRun()) {
                    this.CurrentObjectState = sFObject$States;
                    this.kbl();
                    break;
                }
                return;
            }
            case PREPARE_FOR_CLEANUP: {
                this.aagh = false;
                this.kbt();
                this.ScheduledForRemoval = true;
                break;
            }
            case CLEANUP: {
                this.cleanUp();
                break;
            }
            default: {
                assert (false) : "Unknown state type!";
                break;
            }
        }
        this.CurrentObjectState = sFObject$States;
    }

    public boolean aad(SFObject$States sFObject$States) {
        switch (sFObject$States) {
            case UNINITIALIZED: {
                break;
            }
            case INITIALIZED: {
                break;
            }
            case LOAD: {
                break;
            }
            case READY: {
                break;
            }
            case RUNNING: {
                return this.isReadyToRun();
            }
            case PREPARE_FOR_CLEANUP: {
                break;
            }
            case CLEANUP: {
                return this.isCleanedUp();
            }
        }
        return true;
    }

    @Override
    public SFObject$States kbk() {
        return this.CurrentObjectState;
    }

    @Override
    public boolean isReadyToRun() {
        for (SFObject sFObject : this.aafu.values()) {
            if (sFObject.isReadyToRun()) continue;
            nhv.aav(0, this.getClass().getSimpleName(), "isReadyToRun() : Object not ready. Class = " + sFObject.getClass().getName() + ", GUID = " + String.valueOf(sFObject.getGUID()) + ", toString() = " + String.valueOf(sFObject) + ", Total objects = " + this.aafu.size());
            return false;
        }
        return true;
    }

    private void kbl() {
        if (this.aagg != null) {
            fia fia2 = (fia)this.aap(8711, this.GUID, this.aagg);
            fia2.cmp(1);
            fia2.avi(this.ObjectDescriptionFilename);
            this.abd(fia2);
        }
    }

    private void kbm() {
        this.aagi = null;
        this.aagj = null;
        this.aagk = null;
        if (this.aagb == null) {
            return;
        }
        for (dxe dxe2 : this.aagb) {
            if (dxe2 instanceof dyu) {
                this.aagi = (dyu)dxe2;
                continue;
            }
            if (dxe2 instanceof alg) {
                this.aagj = (alg)dxe2;
                continue;
            }
            if (!(dxe2 instanceof dyf)) continue;
            this.aagk = (dyf)dxe2;
        }
    }

    public void aaa(dxe dxe2) {
        if (dxe2 == null) {
            return;
        }
        if (this.aagb != null) {
            for (int i = 0; i < this.aagb.length; ++i) {
                if (this.aagb[i] != dxe2) continue;
                return;
            }
        }
        if (this.aagb == null) {
            this.aagb = new dxe[1];
            this.aagb[0] = dxe2;
        } else {
            dxe[] dxeArray = new dxe[this.aagb.length + 1];
            for (int i = 0; i < this.aagb.length; ++i) {
                dxeArray[i] = this.aagb[i];
            }
            dxeArray[this.aagb.length] = dxe2;
            this.aagb = dxeArray;
        }
        dxe2.aab(this);
        this.kbm();
    }

    public void aaa(dxe[] dxeArray) {
        this.aagb = dxeArray;
        for (int i = 0; i < this.aagb.length; ++i) {
            this.aagb[i].aab(this);
        }
        this.kbm();
    }

    public dyu kbn() {
        return this.aagi;
    }

    public alg kbo() {
        return this.aagj;
    }

    public dyf kbp() {
        return this.aagk;
    }

    public List kbq() {
        List list = null;
        dyu dyu2 = this.kbn();
        if (dyu2 != null) {
            list = dyu2.kbq();
        }
        return list;
    }

    public Collection kbr() {
        return this.aafu.values();
    }

    public int beh(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFObjectSpace", "getObjectTypeForGUID() ObjectGUID is null.");
            return -1;
        }
        SFObject sFObject = this.aad(sFGUID);
        if (sFObject == null) {
            nhv.aav(5, "SFObjectSpace", "getObjectTypeForGUID() Object " + String.valueOf(sFGUID) + " was not found.");
            return -1;
        }
        return sFObject.getObjectType();
    }

    public int bei(SFGUID sFGUID) {
        int n = -1;
        SFObject sFObject = (SFObject)this.aafu.get(sFGUID);
        if (sFObject != null && sFObject instanceof SFPhysicalObject) {
            n = ((SFPhysicalObject)sFObject).getResourceType();
        }
        return n;
    }

    @Override
    public SFObject aad(SFGUID sFGUID) {
        SFObject sFObject = this.bek(sFGUID);
        return sFObject;
    }

    public SFObjectSpaceManager kbs() {
        return this.aic;
    }

    public void aab(SFObjectSpaceManager sFObjectSpaceManager) {
        this.aic = sFObjectSpaceManager;
    }

    @Override
    public void abc(SFMessageBase sFMessageBase) {
        SFMessageBase sFMessageBase2 = this.abl(sFMessageBase);
        if (sFMessageBase2 != null) {
            this.aic.abc(sFMessageBase2);
        }
    }

    @Override
    public void abd(SFMessageBase sFMessageBase) {
        if (this.abj(sFMessageBase)) {
            this.abg(sFMessageBase);
        } else {
            this.abc(sFMessageBase);
        }
    }

    @Override
    public void aab(SFMiddlewareMessage sFMiddlewareMessage) {
        SFMiddlewareMessage sFMiddlewareMessage2 = this.aad(sFMiddlewareMessage);
        if (sFMiddlewareMessage2 != null) {
            this.aic.aab(sFMiddlewareMessage2);
        }
    }

    @Override
    public final void aaa(abr abr2) {
        this.aic.aaa(abr2);
    }

    @Override
    public final void aaa(mfr mfr2) {
        this.aic.aaa(mfr2);
    }

    @Override
    public final void aaa(mpu mpu2) {
        this.aic.aaa(mpu2);
    }

    @Override
    public final void aab(mez mez2) {
        this.aic.aab(mez2);
    }

    @Override
    public mpu aag(int n) {
        return this.aic.aag(n);
    }

    @Override
    public final mfr aae(int n) {
        return this.aic.aae(n);
    }

    @Override
    public mez cfr(int n) {
        return this.aic.cfr(n);
    }

    @Override
    public abr cfs(int n) {
        return this.aic.cfs(n);
    }

    @Override
    public SFMessageBase aap(int n, SFGUID sFGUID, SFGUID sFGUID2) {
        return this.aic.aar(n, sFGUID, sFGUID2);
    }

    @Override
    public SFMiddlewareMessage aaq(int n, SFGUID sFGUID, SFGUID sFGUID2) {
        return this.aic.aas(n, sFGUID, sFGUID2);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void abe(SFMessageBase sFMessageBase) {
        if (this.aagp && sFMessageBase.ess().equals(net.boyy)) {
            if (this.dfl == null) {
                this.dfl = (alg)this.aad(net.boyy);
            }
            if (this.dfl != null) {
                this.dfl.receiveMessage(sFMessageBase);
                return;
            }
        }
        if (this.aago) {
            dxg dxg2 = this;
            synchronized (dxg2) {
                this.aafz.add(sFMessageBase);
            }
        } else {
            this.aafz.add(sFMessageBase);
        }
    }

    @Override
    public boolean abf(SFMessageBase sFMessageBase) {
        SFMessageBase sFMessageBase2 = this.abl(sFMessageBase);
        if (sFMessageBase2 != null) {
            if (sFMessageBase.ess().equalsObjectSpace(this.GUID)) {
                this.abi(sFMessageBase2);
            } else {
                nhv.aav(5, "SFObjectSpace", "sendLocalSynchronousMessage() Can't send syncnhronous messages to NON-LOCAL GUIDs. " + String.valueOf(sFMessageBase));
                assert (false);
            }
        }
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void abg(SFMessageBase sFMessageBase) {
        SFMessageBase sFMessageBase2 = this.abl(sFMessageBase);
        if (sFMessageBase2 != null) {
            if (sFMessageBase2.ess().equalsObjectSpace(this.GUID)) {
                if (this.aago) {
                    dxg dxg2 = this;
                    synchronized (dxg2) {
                        this.aafz.add(sFMessageBase2);
                    }
                } else {
                    this.aafz.add(sFMessageBase2);
                }
            } else {
                this.aic.abc(sFMessageBase2);
            }
        }
    }

    public final void bej(SFGUID sFGUID) {
        ArrayList arrayList = ner.dwb(5);
        this.aafv.put(sFGUID, arrayList);
    }

    private boolean abh(SFMessageBase sFMessageBase) {
        if (sFMessageBase.kor() != 11033) {
            return false;
        }
        List list = (List)this.aafv.get(sFMessageBase.ess());
        if (list == null) {
            return false;
        }
        list.add(sFMessageBase);
        if (this.bek(sFMessageBase.ess()) != null) {
            nhv.aav(5, "SFObjectSpace", "handleBlockedMessage(): Still blocked but object exists: " + String.valueOf(sFMessageBase.ess()));
        }
        return true;
    }

    public final void abf(SFGUID sFGUID, boolean bl) {
        if (bl) {
            List list = (List)this.aafv.remove(sFGUID);
            if (list == null) {
                return;
            }
        } else if (this.aafv.containsKey(sFGUID)) {
            this.aafw.add(sFGUID);
        }
    }

    public boolean abi(SFMessageBase sFMessageBase) {
        assert (sFMessageBase != null) : "receiveMessageForObject() : Message is null!";
        if (this.aafp) {
            return false;
        }
        SFMessageBase sFMessageBase2 = this.abk(sFMessageBase);
        if (sFMessageBase2 != null) {
            if (this.abh(sFMessageBase2)) {
                return true;
            }
            SFObject sFObject = this.bek(sFMessageBase.ess());
            if (sFObject != null && sFObject instanceof cgf) {
                try {
                    ((cgf)sFObject).receiveMessage(sFMessageBase2);
                }
                catch (RuntimeException runtimeException) {
                    nhv.aav(5, "SFObjectSpace", "receiveMessageForObject() the handler threw, message DROPPED and the node kept alive: " + String.valueOf(runtimeException));
                    nhv.aav(5, "SFObjectSpace", "receiveMessageForObject() receiver " + sFObject.getClass().getName() + " " + String.valueOf(sFObject.getGUID()));
                    nhv.aav(5, "SFObjectSpace", "receiveMessageForObject() message " + String.valueOf(sFMessageBase2));
                    StackTraceElement[] stackTraceElementArray = runtimeException.getStackTrace();
                    for (int i = 0; i < stackTraceElementArray.length && i < 24; ++i) {
                        nhv.aav(5, "SFObjectSpace", "    at " + String.valueOf(stackTraceElementArray[i]));
                    }
                }
                return true;
            }
            if (sFObject != null && sFMessageBase.kor() == 27905) {
                ggw ggw2 = (ggw)this.aap(27906, sFMessageBase.ess(), sFMessageBase.aej());
                this.aab(sFMessageBase, ggw2);
                ggw2.aap(sFObject);
                this.abd(ggw2);
                return true;
            }
            if (sFMessageBase.kos()) {
                this.aaa(1, sFMessageBase);
            }
        } else if (sFMessageBase.kos()) {
            this.aaa(4, sFMessageBase);
        }
        return false;
    }

    private void aaa(int n, SFMessageBase sFMessageBase) {
        gxy gxy2 = (gxy)this.aap(11034, this.GUID, sFMessageBase.aej());
        gxy2.cuc(n);
        gxy2.cud(sFMessageBase.kor());
        if (sFMessageBase instanceof ekp) {
            gxy2.cue(((ekp)((Object)sFMessageBase)).hqo());
        }
        gxy2.bjc(sFMessageBase.aej());
        gxy2.bjd(sFMessageBase.ess());
        this.abd(gxy2);
    }

    public boolean aac(SFMiddlewareMessage sFMiddlewareMessage) {
        if (this.aafp) {
            return false;
        }
        if (sFMiddlewareMessage == null) {
            nhv.aav(5, "SFObjectSpace", "receiveMiddlewareMessageForObject() Message is null.");
            return false;
        }
        SFGUID sFGUID = sFMiddlewareMessage.ess();
        SFObject sFObject = this.bek(sFGUID);
        if (sFObject != null && sFObject instanceof cgf) {
            ((cgf)sFObject).receiveMiddlewareMessage(sFMiddlewareMessage);
            return true;
        }
        return false;
    }

    public void aaa(SFResponseBase sFResponseBase, SFGUID sFGUID) {
        SFObject sFObject;
        if (!this.aafp && (sFObject = this.bek(sFGUID)) != null) {
            ((cgf)sFObject).receiveResponse(sFResponseBase);
        }
    }

    public void aab(SFAIResponseBase sFAIResponseBase) {
        SFObject sFObject;
        if (!this.aafp && (sFObject = this.bek(sFAIResponseBase.afs)) != null) {
            ((cgf)sFObject).receiveAIResponse(sFAIResponseBase);
        }
    }

    public void aaa(SFRenderResponseBase sFRenderResponseBase, SFGUID sFGUID) {
        SFObject sFObject;
        if (!this.aafp && (sFObject = this.bek(sFGUID)) != null) {
            ((cgf)sFObject).receiveRenderResponse(sFRenderResponseBase);
        }
    }

    public void aaa(SFResourceResponseBase sFResourceResponseBase, SFGUID sFGUID) {
        SFObject sFObject;
        if (!this.aafp && (sFObject = this.bek(sFGUID)) != null) {
            ((cgf)sFObject).receiveResourceResponse(sFResourceResponseBase);
        }
    }

    public void aal(SFObject sFObject) {
        this.aafu.put(sFObject.getGUID(), sFObject);
    }

    private final void aaa(cgj cgj2) {
        this.aafx.put(cgj2, this.aafy.size());
        this.aafy.add(cgj2);
    }

    private final void aab(cgj cgj2) {
        int n;
        Integer n2 = (Integer)this.aafx.remove(cgj2);
        if (n2 == null) {
            if (!SFDarkfallConfig.yrj()) {
                nhv.aav(5, "SFObjectSpace", "removeRunnableLogicObject(): Attempted to remove a non-existant runnable object: " + String.valueOf(cgj2));
            }
            return;
        }
        int n3 = n2;
        if (n3 == (n = this.aafy.size() - 1)) {
            this.aafy.remove(n3);
        } else {
            cgj cgj3 = (cgj)this.aafy.remove(n);
            this.aafy.set(n3, cgj3);
            this.aafx.put(cgj3, n3);
        }
    }

    @Override
    public void aaa(SFObject sFObject) {
        SFGUID sFGUID;
        if (this.yug) {
            return;
        }
        if (sFObject == null) {
            assert (false);
            return;
        }
        if (!this.aago) {
            // empty if block
        }
        if ((sFGUID = sFObject.getGUID()) == null) {
            if (++this.cqnb == 1 || this.cqnb % 1000 == 0) {
                nhv.acz("SFObjectSpace", "addObject() NewObject has a null GUID - not added (" + this.cqnb + " so far). Class: " + sFObject.getClass().getName() + ", OS object type: " + this.ObjectType + ", OS filename: " + this.ObjectDescriptionFilename + ", GUIDs in use: " + this.aafr.sbm());
            }
            return;
        }
        if (sFGUID.equalsObjectSpace(this.GUID)) {
            int n;
            Object object;
            if (this.aafu.containsKey(sFGUID)) {
                object = (cgf)this.aad(sFGUID);
                nhv.aav(5, "SFObjectSpace", "addObject() Object " + String.valueOf(sFGUID) + " ALREADY EXISTS.");
                nhv.aav(5, "SFObjectSpace", "addObject() Existing: " + String.valueOf(object));
                nhv.aav(5, "SFObjectSpace", "addObject() New: " + String.valueOf(sFObject));
                if (!this.aago) {
                    return;
                }
            }
            object = null;
            for (n = 0; n < this.aagb.length; ++n) {
                object = this.aagb[n];
                if (object.aab(sFObject)) continue;
                return;
            }
            if (sFObject instanceof cgf) {
                ((cgf)sFObject).setMessageDelegator(this);
            }
            this.aafu.put(sFObject.getGUID(), sFObject);
            if (sFObject instanceof cgj) {
                if (this.aage) {
                    this.aagd.add((cgj)((Object)sFObject));
                } else {
                    this.aaa((cgj)((Object)sFObject));
                }
            }
            sFObject.initialize();
            this.abf(sFObject.getGUID(), false);
            for (n = 0; n < this.aagb.length; ++n) {
                this.aagb[n].aac(sFObject);
            }
            this.azw(sFObject.getGUID());
        } else {
            this.aic.aaa(sFObject);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public int aoi(SFGUID sFGUID) {
        if (sFGUID == null) return 0;
        if (this.yug) return 0;
        if (!sFGUID.equalsObjectSpace(this.GUID)) {
            nhv.aav(5, "SFObjectSpace", "removeObject() Trying to remove object " + String.valueOf(sFGUID) + " from wrong OS " + String.valueOf(this.GUID));
            return 0;
        }
        if (this.aage) {
            this.aagc.add(sFGUID);
            return 0;
        }
        SFObject sFObject = this.bek(sFGUID);
        if (sFObject == null) return -1;
        return this.aaj(sFObject);
    }

    public int aaj(SFObject sFObject) {
        if (sFObject == null || this.yug) {
            return 0;
        }
        if (this.aage) {
            this.aagc.add(sFObject.getGUID());
            return 0;
        }
        dxe dxe22 = null;
        for (dxe dxe22 : this.aagb) {
            if (dxe22.aae(sFObject) || this.ScheduledForRemoval) continue;
            return -1;
        }
        if (!this.ScheduledForRemoval) {
            sFObject.setScheduledForRemoval();
        }
        if (!sFObject.isCleanedUp()) {
            sFObject.cleanUp();
        }
        if (sFObject instanceof cgj) {
            this.aab((cgj)((Object)sFObject));
        }
        if (this.aafu.remove(sFObject.getGUID()) == null) {
            // empty if block
        }
        this.aafr.bna(sFObject.getGUID());
        int n = this.aagb.length;
        for (int i = 0; i < n; ++i) {
            this.aagb[i].aad(sFObject);
        }
        if (this.aagm && !this.aagn && this.aafu.size() <= 2) {
            this.aagn = true;
            this.aic.bep(this.GUID);
        }
        return 0;
    }

    protected SFObject bek(SFGUID sFGUID) {
        return (SFObject)this.aafu.get(sFGUID);
    }

    public void setActive(boolean bl) {
        this.Active = bl;
    }

    public boolean isActive() {
        return this.Active;
    }

    @Override
    public SFObject cft(int n) {
        return this.aic.cfv(n);
    }

    protected boolean abj(SFMessageBase sFMessageBase) {
        if (sFMessageBase == null || sFMessageBase.ess() == null) {
            return false;
        }
        return sFMessageBase.ess().equalsObjectSpace(this.GUID);
    }

    private SFMessageBase abk(SFMessageBase sFMessageBase) {
        assert (sFMessageBase != null) : "Message is null!";
        assert (sFMessageBase.ess() != null) : sFMessageBase;
        switch (sFMessageBase.kor()) {
            case 2838: 
            case 2839: 
            case 3329: {
                return sFMessageBase;
            }
        }
        if (sFMessageBase.ess().equals(this.GUID)) {
            return this.abm(sFMessageBase);
        }
        SFMessageBase sFMessageBase2 = sFMessageBase;
        for (int i = 0; i < this.aagb.length; ++i) {
            sFMessageBase2 = this.aagb[i].aaf(sFMessageBase);
            if (sFMessageBase2 != null) continue;
            return null;
        }
        return sFMessageBase2;
    }

    private SFMessageBase abl(SFMessageBase sFMessageBase) {
        if (sFMessageBase.ess() == null) {
            return null;
        }
        switch (sFMessageBase.kor()) {
            case 2838: 
            case 2839: 
            case 3329: {
                return sFMessageBase;
            }
        }
        if (sFMessageBase.ess().equals(this.GUID)) {
            return this.abm(sFMessageBase);
        }
        SFMessageBase sFMessageBase2 = sFMessageBase;
        for (int i = 0; i < this.aagb.length; ++i) {
            sFMessageBase2 = this.aagb[i].aag(sFMessageBase);
            if (sFMessageBase2 != null) continue;
            return null;
        }
        return sFMessageBase2;
    }

    private SFMiddlewareMessage aad(SFMiddlewareMessage sFMiddlewareMessage) {
        return sFMiddlewareMessage;
    }

    public SFMessageBase abm(SFMessageBase sFMessageBase) {
        block0 : switch (sFMessageBase.kov()) {
            case 512: {
                switch (sFMessageBase.kor()) {
                    case 513: {
                        this.aaa((goy)sFMessageBase);
                        break block0;
                    }
                }
                nhv.aav(5, "SFObjectSpace", "handleAPIMessage() Unhandled sensormessage received: " + sFMessageBase.getClass().getName());
                break;
            }
            case 768: {
                if (sFMessageBase.ess().equals(this.GUID)) {
                    dyu dyu2 = this.kbn();
                    if (dyu2 != null) {
                        return dyu2.aac((gnk)sFMessageBase);
                    }
                    nhv.aav(5, "SFObjectSpace", "handleAPIMessage() RelationMessage received but no relation filter added.");
                    return null;
                }
                return sFMessageBase;
            }
            case 4352: {
                this.aafs.receiveMessage(sFMessageBase);
                break;
            }
            case 9216: {
                this.njg.receiveMessage(sFMessageBase);
                break;
            }
            case 11008: {
                if (sFMessageBase.kor() == 11039) {
                    this.aaa((gye)sFMessageBase);
                    break;
                }
                this.abi(sFMessageBase);
                break;
            }
            case 12288: {
                if (sFMessageBase.kor() == 12292) {
                    this.aaft.aaa((gep)sFMessageBase);
                    return null;
                }
                if (sFMessageBase.kor() == 12293) {
                    this.aaft.aaa((gev)sFMessageBase);
                    return null;
                }
                return sFMessageBase;
            }
            case 13568: {
                dyf dyf2 = this.kbp();
                if (dyf2 != null) {
                    dyf2.receiveMessage(sFMessageBase);
                    break;
                }
                nhv.aav(5, "SFObjectSpace", "handleAPIMessage() PermissionMessage received but no permission filter added.");
                break;
            }
            case 3840: {
                return sFMessageBase;
            }
            default: {
                nhv.aav(5, "SFObjectSpace", "handleAPIMessage() Undefined API message received: " + sFMessageBase.kor());
            }
        }
        return null;
    }

    private void aaa(goy goy2) {
        if (goy2.ajnd < 0) {
            nhv.aav(5, "SFObjectSpace", "handleSensorCreateRequest() SensorType is invalid.");
            return;
        }
        if (goy2.vpn == null) {
            nhv.aav(5, "SFObjectSpace", "handleSensorCreateRequest() ObjectToSenseGUID is null.");
            return;
        }
        dfo dfo2 = dfp.bvt(goy2.ajnd);
        if (dfo2 == null) {
            nhv.aav(5, "SFObjectSpace", "handleSensorCreateRequest() Sensor could not be created.");
            return;
        }
        dfo2.setGUID(this.kbu());
        dfo2.bae(goy2.aej());
        dfo2.baf(goy2.vpn);
        this.aaa(dfo2);
    }

    private void aaa(gye gye2) {
        int n = gye2.lpf();
        if ((n & 1) != 0) {
            this.Active = gye2.isActive();
        }
        if ((n & 2) != 0) {
            this.yug = gye2.btd();
        }
    }

    @Override
    public void cleanUp() {
        HashMap hashMap = null;
        hashMap = (HashMap)this.aafu.clone();
        SFObject sFObject2 = null;
        for (SFObject sFObject2 : hashMap.values()) {
            this.aaj(sFObject2);
        }
        this.aafr.sbl();
        this.Active = false;
        this.yug = true;
        this.aafp = true;
    }

    public void kbt() {
        if (this.ScheduledForRemoval) {
            return;
        }
        HashMap hashMap = null;
        hashMap = (HashMap)this.aafu.clone();
        SFObject sFObject2 = null;
        for (SFObject sFObject2 : hashMap.values()) {
            sFObject2.setScheduledForRemoval();
        }
    }

    @Override
    public boolean isCleanedUp() {
        if (this.aafu.isEmpty()) {
            return true;
        }
        HashMap hashMap = null;
        hashMap = (HashMap)this.aafu.clone();
        SFObject sFObject2 = null;
        for (SFObject sFObject2 : hashMap.values()) {
            if (sFObject2.isCleanedUp()) continue;
            return false;
        }
        return true;
    }

    @Override
    public SFGUID kbu() {
        SFGUID sFGUID = this.aafr.azx(this.GUID);
        this.kbx();
        return sFGUID;
    }

    @Override
    public SFGUID kbv() {
        return this.aafr.kbv();
    }

    @Override
    public SFGUID azx(SFGUID sFGUID) {
        SFGUID sFGUID2 = this.aafr.azx(sFGUID);
        this.kbx();
        return sFGUID2;
    }

    @Override
    public void bel(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFObjectSpace", "releaseGUID() GUID is null.");
            return;
        }
        if (!this.GUID.equalsObjectSpace(sFGUID)) {
            return;
        }
        if (this.aafu.containsKey(sFGUID)) {
            if (!SFDarkfallConfig.yrj()) {
                nhv.aav(5, "SFObjectSpace", "releaseGUID() An object with GUID " + String.valueOf(sFGUID) + " still exists.");
            }
            return;
        }
        this.aafr.bna(sFGUID);
    }

    @Override
    public dxg kbw() {
        return this;
    }

    private void azw(SFGUID sFGUID) {
        this.aafr.azw(sFGUID);
    }

    private void kbx() {
        if (!net.bmq(this.GUID)) {
            return;
        }
        if (this.aafr == null || this.aafr.sbm() < 5000) {
            return;
        }
        if (!nfz.sbf()) {
            return;
        }
        this.kby();
    }

    private void kby() {
        Object object;
        Object object2;
        long l = System.currentTimeMillis();
        int n = this.GUID.getObjectSpaceGUID();
        List list = nfz.sbg();
        HashMap<SFGUID, String> hashMap = new HashMap<SFGUID, String>();
        HashMap<Object, Integer> hashMap2 = new HashMap<Object, Integer>();
        int n2 = 0;
        int n3 = 0;
        for (Map.Entry entry : list) {
            if (((SFGUID)entry.getKey()).getObjectSpaceGUID() != n) continue;
            ++n2;
            hashMap.put((SFGUID)entry.getKey(), (String)entry.getValue());
            if (this.aad((SFGUID)entry.getKey()) != null) continue;
            object = (Integer)hashMap2.get(object2 = (String)entry.getValue());
            hashMap2.put(object2, object == null ? Integer.valueOf(1) : Integer.valueOf((Integer)object + 1));
            ++n3;
        }
        ArrayList arrayList = new ArrayList(hashMap2.entrySet());
        Collections.sort(arrayList, new dxh(this));
        nhv.acz("SFObjectSpace", "dumpLeakedGuidsByClass() OS=" + String.valueOf(this.GUID) + ", UsedGUIDs=" + this.aafr.sbm() + ", tracked here=" + n2 + " (of " + list.size() + " across all SFX OSes), leaked (no live object)=" + n3 + ". Top classes:");
        object2 = arrayList.iterator();
        for (int i = 0; object2.hasNext() && i < 25; ++i) {
            object = (Map.Entry)object2.next();
            nhv.acz("SFObjectSpace", (String)object.getKey() + ": " + String.valueOf(object.getValue()) + " unreleased GUIDs");
        }
        this.aaa(l, hashMap);
    }

    private void aaa(long l, HashMap hashMap) {
        List list = nfz.sbh();
        if (list.isEmpty()) {
            nhv.acz("SFObjectSpace", "dumpStuckRemoves() OS=" + String.valueOf(this.GUID) + ": no outstanding SFObjectRemoveMessage removes.");
            return;
        }
        int n = this.GUID.getObjectSpaceGUID();
        HashMap<String, Integer> hashMap2 = new HashMap<String, Integer>();
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        long l2 = 0L;
        for (Map.Entry entry : list) {
            Integer n5;
            String string;
            if (((SFGUID)entry.getKey()).getObjectSpaceGUID() != n) continue;
            ++n2;
            long l3 = l - (Long)entry.getValue();
            if (l3 < 10000L) continue;
            ++n3;
            if (l3 > l2) {
                l2 = l3;
            }
            if (this.aad((SFGUID)entry.getKey()) != null) {
                ++n4;
            }
            if ((string = (String)hashMap.get(entry.getKey())) == null) {
                string = "(class not recorded)";
            }
            hashMap2.put(string, (n5 = (Integer)hashMap2.get(string)) == null ? Integer.valueOf(1) : Integer.valueOf(n5 + 1));
        }
        nhv.acz("SFObjectSpace", "dumpStuckRemoves() OS=" + String.valueOf(this.GUID) + ", pending remove-requests=" + n2 + ", stuck (>10s)=" + n3 + ", of which still live in OS=" + n4 + ", oldest=" + l2 / 1000L + "s. Top stuck classes:");
        ArrayList arrayList = new ArrayList(hashMap2.entrySet());
        Collections.sort(arrayList, new dxi(this));
        Iterator iterator = arrayList.iterator();
        for (int i = 0; iterator.hasNext() && i < 15; ++i) {
            Map.Entry entry = (Map.Entry)iterator.next();
            nhv.acz("SFObjectSpace", (String)entry.getKey() + ": " + String.valueOf(entry.getValue()) + " stuck removes");
        }
    }

    public boolean btd() {
        return this.yug;
    }

    public void aus(boolean bl) {
        this.yug = bl;
    }

    @Override
    public SFGameTime fcs() {
        return this.CurrentTime;
    }

    public void ack(SFGameTime sFGameTime) {
        this.CurrentTime = sFGameTime;
    }

    @Override
    public GregorianCalendar kbz() {
        return new GregorianCalendar();
    }

    public int kca() {
        return this.aafq;
    }

    public void cfu(int n) {
        this.aafq = n;
    }

    public final void aaa(nga nga2) {
        if (this.aafr == null) {
            this.aafr = nga2;
        } else {
            nhv.aav(5, this.getClass().getSimpleName(), "setGUIDServer() : GUIDServer already set!");
        }
    }

    public String toString() {
        return "OS GUID = " + this.GUID.toString() + ", OSDesc = " + this.ObjectDescriptionFilename;
    }

    public final boolean kcb() {
        return this.aafp;
    }

    public final void aut(boolean bl) {
        this.aafp = bl;
    }

    @Override
    public void aab(SFMessageBase sFMessageBase, SFMessageBase sFMessageBase2) {
        if (sFMessageBase instanceof ekp && sFMessageBase2 instanceof ekp) {
            ((ekp)((Object)sFMessageBase2)).blt(((ekp)((Object)sFMessageBase)).hqo());
        }
    }

    public SFObject$States kcc() {
        return this.CurrentObjectState;
    }

    public void bem(SFGUID sFGUID) {
        this.aagg = sFGUID;
    }

    public boolean kcd() {
        return this.aagh;
    }

    public void auu(boolean bl) {
        this.aagh = bl;
    }

    public void kce() {
    }

    public boolean kcf() {
        return this.aagm;
    }

    public void auv(boolean bl) {
        this.aagm = bl;
    }

    public nga kcg() {
        return this.aafr;
    }
}

