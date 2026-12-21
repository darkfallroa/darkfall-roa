// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.framework.object.SFObject$States;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class guv
extends kof
implements exv {
    protected boolean Active = true;
    protected boolean bhw = false;
    protected boolean hJi = false;
    protected int hJj = 0;
    protected fro fVR;
    protected SFObjectSpaceManager gcl = null;
    protected jau hJk = null;
    protected elh hJl = null;
    protected HashMap hJm = (HashMap)kvs.cgz();
    private final HashMap hJn = (HashMap)kvs.cgz();
    private final HashSet hJo = (HashSet)kvs.cgA();
    protected IdentityHashMap hJp = new IdentityHashMap();
    private final ArrayList hJq = kvs.cgy();
    private ArrayList hJr = kvs.cgy();
    private ArrayList hJs = kvs.cgy();
    protected arh[] hJt = null;
    protected bgm fuC = null;
    protected SFGameTime CurrentTime;
    protected ArrayList hJu = kvs.cgy();
    protected ArrayList hJv = kvs.cgy();
    protected boolean hJw = false;
    private final boolean bX = false;
    private SFGUID cWf = null;
    private boolean hJx = false;
    private ato hJy = null;
    private kez hJz = null;
    private gzb hJA = null;
    private final int hJB = 2;
    private boolean hJC;
    private boolean hJD;
    private kez aFA = null;
    private boolean hJE = false;
    private boolean hJF = false;
    private static final int hJG = 300000;
    private final int hJH = izc.bJ(0, 300000);

    public guv() {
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
        if (this.gcl == null) {
            String string = "ObjectSpaceManager is null!";
            assert (false) : "ObjectSpaceManager is null!";
            return;
        }
        if (this.CurrentTime == null) {
            String string = "CurrentTime is null! Something is wrong.";
            assert (false) : "CurrentTime is null! Something is wrong.";
            return;
        }
        if (this.fVR == null) {
            this.fVR = this.gcl.bt(this.GUID);
        }
        this.Initialized = true;
        this.fuC = new bgm();
        this.fuC.setGUID(new SFGUID(this.GUID.getNodeID(), this.GUID.getObjectSpaceGUID(), 1036601));
        this.a(this.fuC);
        this.hJk = new jau();
        this.hJk.setGUID(new SFGUID(this.GUID.getNodeID(), this.GUID.getObjectSpaceGUID(), 1036602));
        this.a(this.hJk);
        this.hJl = new elh(this);
        this.a(SFObject$States.INITIALIZED);
        this.hJE = hip.bqE();
        this.hJF = hip.bqB();
    }

    private final void bkl() {
        if (this.CurrentObjectState != SFObject$States.RUNNING && this.hJx) {
            if (this.CurrentObjectState == SFObject$States.INITIALIZED) {
                if (this.b(SFObject$States.READY)) {
                    this.a(SFObject$States.READY);
                }
            } else if (this.CurrentObjectState == SFObject$States.READY && this.b(SFObject$States.RUNNING)) {
                this.a(SFObject$States.RUNNING);
            }
        }
    }

    private final void bkm() {
        if (!this.hJv.isEmpty()) {
            int n2 = this.hJv.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                this.a((lct)this.hJv.get(i2));
            }
            this.hJv.clear();
        }
    }

    private final void bkn() {
        this.hJw = true;
        if (this.hJE) {
            this.T(this.CurrentTime);
        } else if (!this.hJr.isEmpty()) {
            ArrayList arrayList = this.hJs;
            this.hJs = this.hJr;
            this.hJr = arrayList;
        }
    }

    private final void bko() {
        if (!this.hJo.isEmpty()) {
            for (SFGUID sFGUID : this.hJo) {
                List list = (List)this.hJn.remove(sFGUID);
                if (list == null) continue;
                for (SFMessageBase sFMessageBase : list) {
                    this.f(sFMessageBase);
                }
            }
            this.hJo.clear();
        }
        if (!this.hJs.isEmpty()) {
            int n2 = this.hJs.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                this.f((SFMessageBase)this.hJs.get(i2));
            }
            this.hJs.clear();
        }
    }

    private final void bkp() {
        if (!this.hJq.isEmpty()) {
            int n2 = this.hJq.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                lct lct2 = (lct)this.hJq.get(i2);
                if (!lct2.isActive()) continue;
                lct2.doTick(this.CurrentTime);
            }
        }
    }

    private final void bkq() {
        this.hJl.doTick(this.CurrentTime);
        this.hJk.doTick(this.CurrentTime);
    }

    private final void bkr() {
        ato ato2 = this.bkv();
        if (ato2 != null) {
            ato2.doTick(this.CurrentTime);
        }
    }

    private final void bks() {
        this.hJw = false;
        if (!this.hJu.isEmpty()) {
            int n2 = this.hJu.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                this.bv((SFGUID)this.hJu.get(i2));
            }
            this.hJu.clear();
        }
    }

    public void doTick(SFGameTime sFGameTime) {
        this.CurrentTime = sFGameTime;
        this.bkl();
        this.bkm();
        this.bkn();
        this.bko();
        this.bkp();
        this.bkq();
        this.bkr();
        this.bks();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void T(SFGameTime sFGameTime) {
        guv guv2 = this;
        synchronized (guv2) {
            ArrayList arrayList = this.hJs;
            this.hJs = this.hJr;
            this.hJr = arrayList;
            if (!this.hJr.isEmpty()) {
                int n2 = 0;
                for (SFMessageBase sFMessageBase : this.hJr) {
                    ++n2;
                }
                assert (false);
                this.hJr.clear();
            }
        }
    }

    public void a(SFObject$States sFObject$States) {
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
                    this.bkt();
                    break;
                }
                return;
            }
            case PREPARE_FOR_CLEANUP: {
                this.hJx = false;
                this.bkA();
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

    public boolean b(SFObject$States sFObject$States) {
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
    public SFObject$States aKn() {
        return this.CurrentObjectState;
    }

    @Override
    public boolean isReadyToRun() {
        for (kof kof2 : this.hJm.values()) {
            if (kof2.isReadyToRun()) continue;
            return false;
        }
        return true;
    }

    private void bkt() {
        if (this.cWf != null) {
            cwm cwm2 = (cwm)this.a(8711, this.GUID, this.cWf);
            cwm2.mG(1);
            cwm2.ge(this.ObjectDescriptionFilename);
            this.w(cwm2);
        }
    }

    private void bku() {
        this.hJy = null;
        this.hJz = null;
        this.hJA = null;
        if (this.hJt == null) {
            return;
        }
        for (arh arh2 : this.hJt) {
            if (arh2 instanceof ato) {
                this.hJy = (ato)arh2;
                continue;
            }
            if (arh2 instanceof kez) {
                this.hJz = (kez)arh2;
                continue;
            }
            if (!(arh2 instanceof gzb)) continue;
            this.hJA = (gzb)arh2;
        }
    }

    public void a(arh arh2) {
        if (this.hJt == null) {
            this.hJt = new arh[1];
            this.hJt[0] = arh2;
        } else {
            arh[] arhArray = new arh[this.hJt.length + 1];
            for (int i2 = 0; i2 < this.hJt.length; ++i2) {
                arhArray[i2] = this.hJt[i2];
            }
            arhArray[this.hJt.length] = arh2;
            this.hJt = arhArray;
        }
        arh2.c(this);
        this.bku();
    }

    public void a(arh[] arhArray) {
        this.hJt = arhArray;
        for (int i2 = 0; i2 < this.hJt.length; ++i2) {
            this.hJt[i2].c(this);
        }
        this.bku();
    }

    public ato bkv() {
        return this.hJy;
    }

    public kez bkw() {
        return this.hJz;
    }

    public gzb bkx() {
        return this.hJA;
    }

    public List DU() {
        List list = null;
        ato ato2 = this.bkv();
        if (ato2 != null) {
            list = ato2.DU();
        }
        return list;
    }

    public Collection bky() {
        return this.hJm.values();
    }

    public int il(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c(5, "SFObjectSpace", "getObjectTypeForGUID() ObjectGUID is null.");
            return -1;
        }
        kof kof2 = this.br(sFGUID);
        if (kof2 == null) {
            dkh.c(5, "SFObjectSpace", "getObjectTypeForGUID() Object " + sFGUID + " was not found.");
            return -1;
        }
        return kof2.getObjectType();
    }

    public int im(SFGUID sFGUID) {
        int n2 = -1;
        kof kof2 = (kof)this.hJm.get(sFGUID);
        if (kof2 != null && kof2 instanceof gcu) {
            n2 = ((gcu)kof2).br();
        }
        return n2;
    }

    @Override
    public kof br(SFGUID sFGUID) {
        kof kof2 = this.io(sFGUID);
        return kof2;
    }

    public SFObjectSpaceManager bkz() {
        return this.gcl;
    }

    public void a(SFObjectSpaceManager sFObjectSpaceManager) {
        this.gcl = sFObjectSpaceManager;
    }

    @Override
    public void d(SFMessageBase sFMessageBase) {
        SFMessageBase sFMessageBase2 = this.s(sFMessageBase);
        if (sFMessageBase2 != null) {
            this.gcl.d(sFMessageBase2);
        }
    }

    @Override
    public void w(SFMessageBase sFMessageBase) {
        if (this.D(sFMessageBase)) {
            this.y(sFMessageBase);
        } else {
            this.d(sFMessageBase);
        }
    }

    @Override
    public void b(SFMiddlewareMessage sFMiddlewareMessage) {
        SFMiddlewareMessage sFMiddlewareMessage2 = this.e(sFMiddlewareMessage);
        if (sFMiddlewareMessage2 != null) {
            this.gcl.b(sFMiddlewareMessage2);
        }
    }

    @Override
    public final void a(fue fue2) {
        this.gcl.a(fue2);
    }

    @Override
    public final void a(jad jad2) {
        this.gcl.a(jad2);
    }

    @Override
    public final void a(egv egv2) {
        this.gcl.a(egv2);
    }

    @Override
    public final void a(ayp ayp2) {
        this.gcl.a(ayp2);
    }

    @Override
    public egv eh(int n2) {
        return this.gcl.eh(n2);
    }

    @Override
    public final jad ef(int n2) {
        return this.gcl.ef(n2);
    }

    @Override
    public ayp eg(int n2) {
        return this.gcl.eg(n2);
    }

    @Override
    public fue ei(int n2) {
        return this.gcl.ei(n2);
    }

    @Override
    public SFMessageBase a(int n2, SFGUID sFGUID, SFGUID sFGUID2) {
        return this.gcl.a(n2, sFGUID, sFGUID2);
    }

    @Override
    public SFMiddlewareMessage b(int n2, SFGUID sFGUID, SFGUID sFGUID2) {
        return this.gcl.b(n2, sFGUID, sFGUID2);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void B(SFMessageBase sFMessageBase) {
        if (this.hJF && sFMessageBase.alC().equals(bvd.cVY)) {
            if (this.aFA == null) {
                this.aFA = (kez)this.br(bvd.cVY);
            }
            if (this.aFA != null) {
                this.aFA.receiveMessage(sFMessageBase);
                return;
            }
        }
        if (this.hJE) {
            guv guv2 = this;
            synchronized (guv2) {
                this.hJr.add(sFMessageBase);
            }
        } else {
            this.hJr.add(sFMessageBase);
        }
    }

    @Override
    public boolean x(SFMessageBase sFMessageBase) {
        SFMessageBase sFMessageBase2 = this.s(sFMessageBase);
        if (sFMessageBase2 != null) {
            if (sFMessageBase.alC().equalsObjectSpace(this.GUID)) {
                this.f(sFMessageBase2);
            } else {
                dkh.c(5, "SFObjectSpace", "sendLocalSynchronousMessage() Can't send syncnhronous messages to NON-LOCAL GUIDs. " + sFMessageBase);
                assert (false);
            }
        }
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void y(SFMessageBase sFMessageBase) {
        SFMessageBase sFMessageBase2 = this.s(sFMessageBase);
        if (sFMessageBase2 != null) {
            if (sFMessageBase2.alC().equalsObjectSpace(this.GUID)) {
                if (this.hJE) {
                    guv guv2 = this;
                    synchronized (guv2) {
                        this.hJr.add(sFMessageBase2);
                    }
                } else {
                    this.hJr.add(sFMessageBase2);
                }
            } else {
                this.gcl.d(sFMessageBase2);
            }
        }
    }

    public final void in(SFGUID sFGUID) {
        ArrayList arrayList = kvs.Il(5);
        this.hJn.put(sFGUID, arrayList);
    }

    private boolean C(SFMessageBase sFMessageBase) {
        if (sFMessageBase.caC() != 11033) {
            return false;
        }
        List list = (List)this.hJn.get(sFMessageBase.alC());
        if (list == null) {
            return false;
        }
        list.add(sFMessageBase);
        if (this.io(sFMessageBase.alC()) != null) {
            dkh.c(5, "SFObjectSpace", "handleBlockedMessage(): Still blocked but object exists: " + sFMessageBase.alC());
        }
        return true;
    }

    public final void p(SFGUID sFGUID, boolean bl2) {
        if (bl2) {
            List list = (List)this.hJn.remove(sFGUID);
            if (list == null) {
                return;
            }
        } else if (this.hJn.containsKey(sFGUID)) {
            this.hJo.add(sFGUID);
        }
    }

    public boolean f(SFMessageBase sFMessageBase) {
        assert (sFMessageBase != null) : "receiveMessageForObject() : Message is null!";
        if (this.hJi) {
            return false;
        }
        SFMessageBase sFMessageBase2 = this.r(sFMessageBase);
        if (sFMessageBase2 != null) {
            if (this.C(sFMessageBase2)) {
                return true;
            }
            kof kof2 = this.io(sFMessageBase.alC());
            if (kof2 != null && kof2 instanceof esw) {
                ((esw)kof2).receiveMessage(sFMessageBase2);
                return true;
            }
            if (sFMessageBase.bMX()) {
                this.a(1, sFMessageBase);
            }
        } else if (sFMessageBase.bMX()) {
            this.a(4, sFMessageBase);
        }
        return false;
    }

    private void a(int n2, SFMessageBase sFMessageBase) {
        lpv lpv2 = (lpv)this.a(11034, this.GUID, sFMessageBase.cC());
        lpv2.xH(n2);
        lpv2.LB(sFMessageBase.caC());
        if (sFMessageBase instanceof hbm) {
            lpv2.LC(((hbm)((Object)sFMessageBase)).ac());
        }
        lpv2.mU(sFMessageBase.cC());
        lpv2.mV(sFMessageBase.alC());
        this.w(lpv2);
    }

    public boolean c(SFMiddlewareMessage sFMiddlewareMessage) {
        if (this.hJi) {
            return false;
        }
        if (sFMiddlewareMessage == null) {
            dkh.c(5, "SFObjectSpace", "receiveMiddlewareMessageForObject() Message is null.");
            return false;
        }
        SFGUID sFGUID = sFMiddlewareMessage.alC();
        kof kof2 = this.io(sFGUID);
        if (kof2 != null && kof2 instanceof esw) {
            ((esw)kof2).receiveMiddlewareMessage(sFMiddlewareMessage);
            return true;
        }
        return false;
    }

    public void a(SFResponseBase sFResponseBase, SFGUID sFGUID) {
        kof kof2;
        if (!this.hJi && (kof2 = this.io(sFGUID)) != null) {
            ((esw)kof2).receiveResponse(sFResponseBase);
        }
    }

    public void b(SFAIResponseBase sFAIResponseBase) {
        kof kof2;
        if (!this.hJi && (kof2 = this.io(sFAIResponseBase.ada)) != null) {
            ((esw)kof2).receiveAIResponse(sFAIResponseBase);
        }
    }

    public void a(SFRenderResponseBase sFRenderResponseBase, SFGUID sFGUID) {
        kof kof2;
        if (!this.hJi && (kof2 = this.io(sFGUID)) != null) {
            ((esw)kof2).receiveRenderResponse(sFRenderResponseBase);
        }
    }

    public void a(SFResourceResponseBase sFResourceResponseBase, SFGUID sFGUID) {
        kof kof2;
        if (!this.hJi && (kof2 = this.io(sFGUID)) != null) {
            ((esw)kof2).receiveResourceResponse(sFResourceResponseBase);
        }
    }

    public void x(kof kof2) {
        this.hJm.put(kof2.getGUID(), kof2);
    }

    private final void a(lct lct2) {
        this.hJp.put(lct2, this.hJq.size());
        this.hJq.add(lct2);
    }

    private final void b(lct lct2) {
        int n2;
        Integer n3 = (Integer)this.hJp.remove(lct2);
        if (n3 == null) {
            dkh.c(5, "SFObjectSpace", "removeRunnableLogicObject(): Attempted to remove a non-existant runnable object: " + lct2);
            return;
        }
        int n4 = n3;
        if (n4 == (n2 = this.hJq.size() - 1)) {
            this.hJq.remove(n4);
        } else {
            lct lct3 = (lct)this.hJq.remove(n2);
            this.hJq.set(n4, lct3);
            this.hJp.put(lct3, n4);
        }
    }

    @Override
    public void a(kof kof2) {
        SFGUID sFGUID;
        if (this.bhw) {
            return;
        }
        if (kof2 == null) {
            assert (false);
            return;
        }
        if (!this.hJE) {
            // empty if block
        }
        if ((sFGUID = kof2.getGUID()).equalsObjectSpace(this.GUID)) {
            int n2;
            Object object;
            if (this.hJm.containsKey(sFGUID)) {
                object = (esw)this.br(sFGUID);
                dkh.c(5, "SFObjectSpace", "addObject() Object " + sFGUID + " ALREADY EXISTS.");
                dkh.c(5, "SFObjectSpace", "addObject() Existing: " + object);
                dkh.c(5, "SFObjectSpace", "addObject() New: " + kof2);
                if (!this.hJE) {
                    return;
                }
            }
            object = null;
            for (n2 = 0; n2 < this.hJt.length; ++n2) {
                object = this.hJt[n2];
                if (object.b(kof2)) continue;
                return;
            }
            if (kof2 instanceof esw) {
                ((esw)kof2).setMessageDelegator(this);
            }
            this.hJm.put(kof2.getGUID(), kof2);
            if (kof2 instanceof lct) {
                if (this.hJw) {
                    this.hJv.add((lct)((Object)kof2));
                } else {
                    this.a((lct)((Object)kof2));
                }
            }
            kof2.initialize();
            this.p(kof2.getGUID(), false);
            for (n2 = 0; n2 < this.hJt.length; ++n2) {
                this.hJt[n2].c(kof2);
            }
        } else {
            this.gcl.a(kof2);
        }
        this.ho(kof2.getGUID());
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public int bv(SFGUID sFGUID) {
        if (sFGUID == null) return 0;
        if (this.bhw) return 0;
        if (!sFGUID.equalsObjectSpace(this.GUID)) {
            dkh.c(5, "SFObjectSpace", "removeObject() Trying to remove object " + sFGUID + " from wrong OS " + this.GUID);
            return 0;
        }
        if (this.hJw) {
            this.hJu.add(sFGUID);
            return 0;
        }
        kof kof2 = this.io(sFGUID);
        if (kof2 == null) return -1;
        return this.y(kof2);
    }

    public int y(kof kof2) {
        if (kof2 == null || this.bhw) {
            return 0;
        }
        if (this.hJw) {
            this.hJu.add(kof2.getGUID());
            return 0;
        }
        arh arh22 = null;
        for (arh arh22 : this.hJt) {
            if (arh22.e(kof2) || this.ScheduledForRemoval) continue;
            return -1;
        }
        if (!this.ScheduledForRemoval) {
            kof2.setScheduledForRemoval();
        }
        if (!kof2.isCleanedUp()) {
            kof2.cleanUp();
        }
        if (kof2 instanceof lct) {
            this.b((lct)((Object)kof2));
        }
        if (this.hJm.remove(kof2.getGUID()) == null) {
            // empty if block
        }
        this.fVR.hp(kof2.getGUID());
        int n2 = this.hJt.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.hJt[i2].d(kof2);
        }
        if (this.hJC && !this.hJD && this.hJm.size() <= 2) {
            this.hJD = true;
            this.gcl.bw(this.GUID);
        }
        return 0;
    }

    protected kof io(SFGUID sFGUID) {
        return (kof)this.hJm.get(sFGUID);
    }

    public void setActive(boolean bl2) {
        this.Active = bl2;
    }

    public boolean isActive() {
        return this.Active;
    }

    @Override
    public kof ee(int n2) {
        return this.gcl.ee(n2);
    }

    protected boolean D(SFMessageBase sFMessageBase) {
        if (sFMessageBase == null || sFMessageBase.alC() == null) {
            return false;
        }
        return sFMessageBase.alC().equalsObjectSpace(this.GUID);
    }

    private SFMessageBase r(SFMessageBase sFMessageBase) {
        assert (sFMessageBase != null) : "Message is null!";
        assert (sFMessageBase.alC() != null) : sFMessageBase;
        switch (sFMessageBase.caC()) {
            case 2838: 
            case 2839: 
            case 3329: {
                return sFMessageBase;
            }
        }
        if (sFMessageBase.alC().equals(this.GUID)) {
            return this.E(sFMessageBase);
        }
        SFMessageBase sFMessageBase2 = sFMessageBase;
        for (int i2 = 0; i2 < this.hJt.length; ++i2) {
            sFMessageBase2 = this.hJt[i2].l(sFMessageBase);
            if (sFMessageBase2 != null) continue;
            return null;
        }
        return sFMessageBase2;
    }

    private SFMessageBase s(SFMessageBase sFMessageBase) {
        if (sFMessageBase.alC() == null) {
            return null;
        }
        switch (sFMessageBase.caC()) {
            case 2838: 
            case 2839: 
            case 3329: {
                return sFMessageBase;
            }
        }
        if (sFMessageBase.alC().equals(this.GUID)) {
            return this.E(sFMessageBase);
        }
        SFMessageBase sFMessageBase2 = sFMessageBase;
        for (int i2 = 0; i2 < this.hJt.length; ++i2) {
            sFMessageBase2 = this.hJt[i2].m(sFMessageBase);
            if (sFMessageBase2 != null) continue;
            return null;
        }
        return sFMessageBase2;
    }

    private SFMiddlewareMessage e(SFMiddlewareMessage sFMiddlewareMessage) {
        return sFMiddlewareMessage;
    }

    protected SFMessageBase E(SFMessageBase sFMessageBase) {
        block0 : switch (sFMessageBase.caF()) {
            case 512: {
                switch (sFMessageBase.caC()) {
                    case 513: {
                        this.a((jkg)sFMessageBase);
                        break block0;
                    }
                }
                dkh.c(5, "SFObjectSpace", "handleAPIMessage() Unhandled sensormessage received: " + sFMessageBase.getClass().getName());
                break;
            }
            case 768: {
                if (sFMessageBase.alC().equals(this.GUID)) {
                    ato ato2 = this.bkv();
                    if (ato2 != null) {
                        return ato2.a((blv)sFMessageBase);
                    }
                    dkh.c(5, "SFObjectSpace", "handleAPIMessage() RelationMessage received but no relation filter added.");
                    return null;
                }
                return sFMessageBase;
            }
            case 4352: {
                this.hJk.receiveMessage(sFMessageBase);
                break;
            }
            case 9216: {
                this.fuC.receiveMessage(sFMessageBase);
                break;
            }
            case 11008: {
                if (sFMessageBase.caC() == 11039) {
                    this.a((crx)sFMessageBase);
                    break;
                }
                this.f(sFMessageBase);
                break;
            }
            case 12288: {
                if (sFMessageBase.caC() == 12292) {
                    this.hJl.a((kz)sFMessageBase);
                    return null;
                }
                if (sFMessageBase.caC() == 12293) {
                    this.hJl.a((hki)sFMessageBase);
                    return null;
                }
                return sFMessageBase;
            }
            case 13568: {
                gzb gzb2 = this.bkx();
                if (gzb2 != null) {
                    gzb2.receiveMessage(sFMessageBase);
                    break;
                }
                dkh.c(5, "SFObjectSpace", "handleAPIMessage() PermissionMessage received but no permission filter added.");
                break;
            }
            case 3840: {
                return sFMessageBase;
            }
            default: {
                dkh.c(5, "SFObjectSpace", "handleAPIMessage() Undefined API message received: " + sFMessageBase.caC());
            }
        }
        return null;
    }

    private void a(jkg jkg2) {
        if (jkg2.awO < 0) {
            dkh.c(5, "SFObjectSpace", "handleSensorCreateRequest() SensorType is invalid.");
            return;
        }
        if (jkg2.dE == null) {
            dkh.c(5, "SFObjectSpace", "handleSensorCreateRequest() ObjectToSenseGUID is null.");
            return;
        }
        cm cm2 = lvh.LS(jkg2.awO);
        if (cm2 == null) {
            dkh.c(5, "SFObjectSpace", "handleSensorCreateRequest() Sensor could not be created.");
            return;
        }
        cm2.setGUID(this.DT());
        cm2.g(jkg2.cC());
        cm2.h(jkg2.dE);
        this.a(cm2);
    }

    private void a(crx crx2) {
        int n2 = crx2.ajf();
        if ((n2 & 1) != 0) {
            this.Active = crx2.isActive();
        }
        if ((n2 & 2) != 0) {
            this.bhw = crx2.isLocked();
        }
    }

    @Override
    public void cleanUp() {
        HashMap hashMap = null;
        hashMap = (HashMap)this.hJm.clone();
        kof kof22 = null;
        for (kof kof22 : hashMap.values()) {
            this.y(kof22);
        }
        this.fVR.aVT();
        this.Active = false;
        this.bhw = true;
        this.hJi = true;
    }

    public void bkA() {
        if (this.ScheduledForRemoval) {
            return;
        }
        HashMap hashMap = null;
        hashMap = (HashMap)this.hJm.clone();
        kof kof22 = null;
        for (kof kof22 : hashMap.values()) {
            kof22.setScheduledForRemoval();
        }
    }

    @Override
    public boolean isCleanedUp() {
        if (this.hJm.isEmpty()) {
            return true;
        }
        HashMap hashMap = null;
        hashMap = (HashMap)this.hJm.clone();
        kof kof22 = null;
        for (kof kof22 : hashMap.values()) {
            if (kof22.isCleanedUp()) continue;
            return false;
        }
        return true;
    }

    @Override
    public SFGUID DT() {
        return this.fVR.bk(this.GUID);
    }

    @Override
    public SFGUID aKl() {
        return this.fVR.aKl();
    }

    @Override
    public SFGUID bk(SFGUID sFGUID) {
        return this.fVR.bk(sFGUID);
    }

    @Override
    public void gA(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c(5, "SFObjectSpace", "releaseGUID() GUID is null.");
            return;
        }
        if (!this.GUID.equalsObjectSpace(sFGUID)) {
            return;
        }
        if (this.hJm.containsKey(sFGUID)) {
            dkh.c(5, "SFObjectSpace", "releaseGUID() An object with GUID " + sFGUID + " still exists.");
            return;
        }
        this.fVR.hp(sFGUID);
    }

    @Override
    public guv aKm() {
        return this;
    }

    private void ho(SFGUID sFGUID) {
        this.fVR.ho(sFGUID);
    }

    public boolean isLocked() {
        return this.bhw;
    }

    public void eO(boolean bl2) {
        this.bhw = bl2;
    }

    @Override
    public SFGameTime yx() {
        return this.CurrentTime;
    }

    public void k(SFGameTime sFGameTime) {
        this.CurrentTime = sFGameTime;
    }

    @Override
    public GregorianCalendar aKo() {
        return new GregorianCalendar();
    }

    public int bkB() {
        return this.hJj;
    }

    public void xF(int n2) {
        this.hJj = n2;
    }

    public final void a(fro fro2) {
        if (this.fVR == null) {
            this.fVR = fro2;
        } else {
            dkh.c(5, this.getClass().getSimpleName(), "setGUIDServer() : GUIDServer already set!");
        }
    }

    public String toString() {
        return "OS GUID = " + this.GUID.toString() + ", OSDesc = " + this.ObjectDescriptionFilename;
    }

    public final boolean bkC() {
        return this.hJi;
    }

    public final void kP(boolean bl2) {
        this.hJi = bl2;
    }

    @Override
    public void a(SFMessageBase sFMessageBase, SFMessageBase sFMessageBase2) {
        if (sFMessageBase instanceof hbm && sFMessageBase2 instanceof hbm) {
            ((hbm)((Object)sFMessageBase2)).j(((hbm)((Object)sFMessageBase)).ac());
        }
    }

    public SFObject$States bkD() {
        return this.CurrentObjectState;
    }

    public void ip(SFGUID sFGUID) {
        this.cWf = sFGUID;
    }

    public boolean bkE() {
        return this.hJx;
    }

    public void kQ(boolean bl2) {
        this.hJx = bl2;
    }

    public void bkF() {
    }

    public boolean bkG() {
        return this.hJC;
    }

    public void kR(boolean bl2) {
        this.hJC = bl2;
    }

    public fro bkH() {
        return this.fVR;
    }
}

