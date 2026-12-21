// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.framework.object.ai.internalmessage.SFAIInternalMessage$SFAIInternalMessageTypes;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAILinkedSpawnpointsGroup$InoperativeReason;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAILinkedSpawnpointsGroup$LinkType;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint$NavMeshState;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint$SFAISpawnSensor;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint$SFAISpawnTimer;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint$SFAISpawnpointStatData;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpointLimiter$SFAISpawnpointLimiterCounter;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$SFAINavMeshType;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget$SFAITargetPriority;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget$SFAITargetType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class eal
extends esw
implements lct,
lkl,
xk {
    private static boolean fbj = false;
    private static final float fbk = 1.35f;
    private static final int fbl = 0;
    private static final int fbm = 1;
    private SFVector3 fbn;
    private int fbo;
    private final dnm fbp = new dnm(this);
    private final jyg[] fbq = new jyg[2];
    private final dpo fbr = new dpo(this);
    private final lwi fbs = new lwi(2.0);
    private qk fbt;
    private eqw fbu;
    private final TreeSet fbv = kvs.cgK();
    private Map fbw = kvs.cgz();
    private SFAISpawnpoint$NavMeshState fbx = SFAISpawnpoint$NavMeshState.MISSING;
    private final Map fby = kvs.cgz();
    private int fbz = 0;
    private int fbA = 1;
    private boolean fbB = true;
    private final Map fbC = kvs.cgz();
    private final Map fbD = new LinkedHashMap(16, 0.75f, false);
    private final Map fbE = kvs.cgz();
    private double fbF;
    private SFGUID ab;
    private SFGUID aHs;
    private SFAISpawnpoint$SFAISpawnSensor fbG = SFAISpawnpoint$SFAISpawnSensor.UNREGISTERED;
    private boolean fbH;
    private final Map fbI = kvs.d(SFAISpawnpoint$SFAISpawnpointStatData.class);
    private hko fbJ;
    private final cir nj = new cir();
    private final Map fbK = new LinkedHashMap(16, 0.75f, false);
    private final LinkedHashSet fbL = new LinkedHashSet();
    private Object[] fbM;
    protected Map fbN;
    protected SFGameTime fbO;
    double fbP = hpf.f(90.0, 150.0);
    double fbQ = hpf.f(25.0, 30.0);
    private boolean fbR;

    public eal() {
        this.ObjectType = 53;
        for (int i2 = 0; i2 < this.fbq.length; ++i2) {
            this.fbq[i2] = new jyg(this);
        }
    }

    public void a(SFGUID sFGUID, double d2) {
        kfz kfz2 = (kfz)this.fbK.get(this.fbD.get(sFGUID));
        if (kfz2 == null) {
            return;
        }
        if (this.fbE.containsKey(kfz2.yc())) {
            return;
        }
        bxj bxj2 = new bxj(this.fbF * 86400.0, d2);
        this.fbE.put(kfz2.yc(), bxj2);
    }

    public void l(kfz kfz2) {
        if (!this.fbK.containsKey(kfz2.cp())) {
            this.fbK.put(kfz2.cp(), kfz2);
        }
        this.fbD.put(kfz2.DI(), kfz2.cp());
    }

    @Override
    public void cleanUp() {
        if (this.fbN != null) {
            for (gyh gyh2 : this.fbN.values()) {
                if (!gyh2.blO()) continue;
                gyh2.blM().sr("Spawnpoint's cleaning up");
            }
            this.fbN.clear();
        }
        this.gB(false);
        this.azl();
        this.azk();
        this.fbD.clear();
        this.fbK.clear();
        this.fbL.clear();
        this.fbv.clear();
        this.fbC.clear();
        this.fbE.clear();
        this.fbw.clear();
        super.cleanUp();
    }

    public SFVector3 ayz() {
        jyg jyg2 = this.fbq[this.fbz];
        if (jyg2.jVw == null || jyg2.jVw.length == 0 || jyg2.jVt == null) {
            return this.fbr.Position;
        }
        int n2 = jyg2.jVt[jyg2.jVu];
        jyg2.jVu = (jyg2.jVu + 1) % jyg2.jVw.length;
        for (int i2 = 0; i2 < jyg2.jVw.length - 1; ++i2) {
            boolean bl2;
            int n3 = (jyg2.jVu + i2) % jyg2.jVw.length;
            if (n2 > 0 && jyg2.jVt[n3] >= n2 || (bl2 = this.aA(jyg2.jVw[n3])) != this.fbp.ewT) continue;
            jyg2.jVu = n3;
            break;
        }
        int n4 = jyg2.jVu;
        jyg2.jVt[n4] = jyg2.jVt[n4] + 1;
        return jyg2.jVw[jyg2.jVu];
    }

    public SFVector3 m(kfz kfz2) {
        if (kfz2 == null) {
            return this.ayz();
        }
        SFVector3 sFVector3 = kfz2.getPosition();
        float f2 = kfz2.bZC();
        jyg jyg2 = this.fbq[this.fbz];
        if (jyg2.jVw == null || jyg2.jVw.length == 0) {
            return this.fbr.Position;
        }
        int n2 = jyg2.jVw.length;
        for (int i2 = 0; i2 < 2; ++i2) {
            int n3;
            int n4 = 0;
            for (n3 = 0; n3 < n2; ++n3) {
                jyg2.jVv[n3] = 0;
                float f3 = sFVector3.distanceLength(jyg2.jVw[n3]);
                if (f3 < 16.0f || f3 > 40.0f || i2 == 0 && (double)xp.a(sFVector3, f2, jyg2.jVw[n3]) > 1.0471975511965976) continue;
                jyg2.jVv[n3] = ++n4;
            }
            if (n4 < 8) continue;
            n3 = 1 + hpf.zV(n4);
            for (int i3 = 0; i3 < jyg2.jVw.length; ++i3) {
                if (jyg2.jVv[i3] != n3) continue;
                return jyg2.jVw[i3];
            }
        }
        return jyg2.jVw[hpf.zV(n2)];
    }

    @Override
    public void b(bzm bzm2) {
        double d2 = bzm2.ZS();
        if (d2 <= 0.0) {
            this.c(bzm2);
        } else {
            bzm2.Q(this.fbO.TotalTime + d2);
            this.fbv.add(bzm2);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.fbO = sFGameTime;
        if (this.fbs.cl(this.fbO.TotalTime)) {
            this.ayX();
        }
        this.ayW();
        if (!this.ayT()) {
            return;
        }
        boolean bl2 = this.ayV();
        if (!this.ayU()) {
            return;
        }
        if (glo.wx(this.fbr.eze)) {
            bl2 = false;
        }
        this.azb();
        this.azm();
        Iterator iterator = this.fbN.entrySet().iterator();
        for (int i2 = 0; i2 < this.fbr.eze; ++i2) {
            if (!iterator.hasNext()) {
                this.azn();
                continue;
            }
            Map.Entry entry = iterator.next();
            gyh gyh2 = (gyh)entry.getValue();
            if (gyh2.blM() == null) {
                if (!bl2) continue;
                this.a(gyh2);
                continue;
            }
            if (gyh2.blM().isTerminated()) {
                this.fS(gyh2.blM().ctk());
                boolean bl3 = gyh2.blM().cub();
                if (bl3) {
                    gyh2.aF(0.0);
                } else {
                    double d2 = this.fbO.TotalTime + (double)this.fbr.eza * 60.0;
                    double d3 = this.fbO.TotalTime + (double)this.fbr.eyZ * 60.0;
                    if (d2 < this.fbp.ewW && d3 > this.fbp.ewW) {
                        gyh2.aF(this.fbp.ewW + hpf.btR());
                    } else {
                        gyh2.yg((int)hpf.f(this.fbr.eza, this.fbr.eyZ) * 60);
                        gyh2.aG(this.fbO.TotalTime);
                    }
                    this.fbp.ewW = gyh2.blN();
                }
                gyh2.a(null);
                this.fbo = --this.fbo >= 0 ? this.fbo : 0;
                continue;
            }
            gyh2.blM().ag(this.fbO);
            this.fbp.ewT = false;
        }
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (this.getClass() != object.getClass()) {
            return false;
        }
        eal eal2 = (eal)object;
        if (this.fbr.Name == null ? eal2.fbr.Name != null : !this.fbr.Name.equals(eal2.fbr.Name)) {
            return false;
        }
        if (this.fbr.Position == null ? eal2.fbr.Position != null : !this.fbr.Position.equals(eal2.fbr.Position)) {
            return false;
        }
        return !(this.GUID == null ? eal2.GUID != null : !this.GUID.equals(eal2.GUID));
    }

    public Collection ayA() {
        return this.fbK.values();
    }

    public eqw ayB() {
        return this.fbu;
    }

    @Override
    public SFVector3 pk() {
        return this.fbn;
    }

    public final float ayC() {
        return this.fbr.eyZ;
    }

    public final float ayD() {
        return this.fbr.eza;
    }

    public int ayE() {
        return this.fbr.ezb;
    }

    public int ayF() {
        return this.fbr.ezb;
    }

    public final Map ayG() {
        return this.fbw;
    }

    @Override
    public final String getName() {
        return this.fbr.Name.toLowerCase();
    }

    public final String ayH() {
        return this.fbr.ezd.toLowerCase();
    }

    public SFAINavMeshGenerator$SFAINavMeshType ayI() {
        return this.fbr.MT;
    }

    public Collection ayJ() {
        ArrayList arrayList = kvs.cgy();
        for (kfz kfz2 : this.fbK.values()) {
            if (kfz2.bZZ()) continue;
            arrayList.add(kfz2);
        }
        return arrayList;
    }

    public int ayK() {
        return this.fbo;
    }

    @Override
    public final SFVector3 getPosition() {
        return this.fbr.Position;
    }

    public final float getRadius() {
        return this.fbr.Radius;
    }

    public final double ayL() {
        return this.fbF == 0.0 ? 0.1 : this.fbF;
    }

    public lzi fN(SFGUID sFGUID) {
        if (!this.fbN.containsKey(sFGUID)) {
            return null;
        }
        return ((gyh)this.fbN.get(sFGUID)).blM();
    }

    public final SFGUID ayM() {
        return this.aHs;
    }

    public kfz fO(SFGUID sFGUID) {
        if (this.fbK.containsKey(sFGUID)) {
            return (kfz)this.fbK.get(sFGUID);
        }
        if (this.fbD.containsKey(sFGUID)) {
            return (kfz)this.fbK.get(this.fbD.get(sFGUID));
        }
        return null;
    }

    public SFGameTime ayN() {
        return this.fbO;
    }

    public cxo n(kfz kfz2) {
        if (kfz2 == null) {
            return null;
        }
        if (!kfz2.bbg()) {
            return null;
        }
        if (this.fbJ == null) {
            return null;
        }
        return this.fbJ.jb(kfz2.DI());
    }

    public Object[] ayO() {
        return this.fbM;
    }

    public boolean o(kfz kfz2) {
        return this.fO(kfz2.cp()) != null;
    }

    @Override
    public void initialize() {
        this.fbr.eze = this.fbr.ezb;
        this.azg();
        this.fbN = kvs.Im(this.fbr.eze);
        float f2 = hpf.c(this.fbr.MT);
        assert (f2 >= 0.0f);
        this.fbr.Radius = this.fbr.Radius > f2 ? f2 : this.fbr.Radius;
        this.fbt = dxo.hF(this.fbr.Name);
        if (this.fbt != null) {
            this.fbt.a(this, SFAILinkedSpawnpointsGroup$InoperativeReason.DEFAULT);
        } else {
            this.azj();
        }
        this.fbx = SFAISpawnpoint$NavMeshState.REQUEST_LOAD;
        this.fbJ = (hko)this.MessageDelegator.aKm().bkz().br(bvd.cXd);
        if (this.fbJ == null) {
            // empty if block
        }
        this.gB(true);
        if (hpf.iua) {
            ewp ewp2 = (ewp)this.MessageDelegator.ei(9);
            ewp2.fFY = "path_names.txt";
            ewp2.fFZ = "path_sizes.txt";
            ewp2.ada = this.GUID;
            this.MessageDelegator.a(ewp2);
            hpf.iua = false;
        }
        if (!ie.fF().isInitialized()) {
            ie.fF().setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(ie.fF());
        }
        super.initialize();
    }

    public final boolean ayP() {
        return this.fbt != null;
    }

    public boolean fP(SFGUID sFGUID) {
        return this.fbE.containsKey(sFGUID);
    }

    @Override
    public boolean pj() {
        return this.fbB;
    }

    public boolean p(kfz kfz2) {
        return kfz2 != null && kfz2.bZZ() && this.fbN.get(kfz2.cp()) != null;
    }

    public boolean ayQ() {
        return this.fbH;
    }

    public boolean ayR() {
        return this.fbz == 1;
    }

    public void a(boolean bl2, SFGUID sFGUID, String string, String string2) {
        SFGUID sFGUID2;
        if (sFGUID == null) {
            return;
        }
        if (string == null) {
            return;
        }
        bm bm2 = (bm)this.MessageDelegator.a(11075, this.GUID, bvd.cXA);
        SFGUID[] sFGUIDArray = new SFGUID[1];
        String[] stringArray = new String[1];
        String[] stringArray2 = new String[1];
        String[] stringArray3 = new String[1];
        sFGUIDArray[0] = sFGUID2 = sFGUID;
        stringArray[0] = string;
        stringArray2[0] = "AI" + sFGUID2.getNodeID() + sFGUID2.getObjectSpaceGUID() + sFGUID2.getObjectGUID();
        stringArray3[0] = string2;
        bm2.cr = bl2;
        bm2.cs = sFGUIDArray;
        bm2.ct = stringArray;
        bm2.cu = stringArray2;
        bm2.cv = stringArray3;
        bm2.Type = 1;
        this.MessageDelegator.w(bm2);
    }

    public void gB(boolean bl2) {
        bm bm2 = (bm)this.MessageDelegator.a(11075, this.GUID, bvd.cXA);
        SFGUID[] sFGUIDArray = new SFGUID[1];
        String[] stringArray = new String[1];
        String[] stringArray2 = new String[1];
        String[] stringArray3 = new String[1];
        sFGUIDArray[0] = this.GUID;
        stringArray[0] = "Spawnpoint";
        stringArray2[0] = "SPAWN" + this.GUID.getNodeID() + this.GUID.getObjectSpaceGUID() + this.GUID.getObjectGUID();
        stringArray3[0] = "" + this.fbr.Radius;
        bm2.cr = bl2;
        bm2.cs = sFGUIDArray;
        bm2.ct = stringArray;
        bm2.cv = stringArray3;
        bm2.cu = stringArray2;
        bm2.Type = 2;
        this.MessageDelegator.w(bm2);
        if (!bl2) {
            return;
        }
        alf alf2 = (alf)this.MessageDelegator.a(11077, this.GUID, bvd.cXA);
        alf2.Position = this.fbr.Position;
        this.MessageDelegator.w(alf2);
    }

    public void a(SFAISpawnpoint$NavMeshState sFAISpawnpoint$NavMeshState) {
        this.fbx = sFAISpawnpoint$NavMeshState;
    }

    public void a(kfz kfz2, SFGUID sFGUID, float f2) {
        if (kfz2 == null) {
            return;
        }
        if (sFGUID == null) {
            return;
        }
        kfz kfz3 = this.fO(sFGUID);
        if (kfz3 == null || !kfz3.bZZ()) {
            return;
        }
        gyh gyh2 = (gyh)this.fbN.get(kfz3.cp());
        if (gyh2 == null) {
            return;
        }
        lzi lzi2 = gyh2.blM();
        if (lzi2 != null) {
            lzi2.a(kfz2, f2);
        }
    }

    public void a(kfz kfz2, SFGUID sFGUID) {
        if (kfz2 == null) {
            return;
        }
        if (sFGUID == null) {
            return;
        }
        kfz kfz3 = this.fO(sFGUID);
        if (kfz3 == null || !kfz3.bZZ()) {
            return;
        }
        gyh gyh2 = (gyh)this.fbN.get(kfz3.cp());
        if (gyh2 == null) {
            return;
        }
        lzi lzi2 = gyh2.blM();
        if (lzi2 != null) {
            lzi2.y(kfz2);
        }
    }

    @Override
    public void receiveAIResponse(SFAIResponseBase sFAIResponseBase) {
        switch (sFAIResponseBase.apS()) {
            case 5: {
                this.a((cso)sFAIResponseBase);
                break;
            }
            case 6: {
                this.a((hei)sFAIResponseBase);
                break;
            }
            case 1: {
                dvg dvg2 = (dvg)sFAIResponseBase;
                this.a((SFGUID)this.fbC.remove(dvg2.pt), dvg2.cW, dvg2.egz, dvg2.egy, dvg2.egA);
                break;
            }
            case 2: {
                cxz cxz2 = (cxz)sFAIResponseBase;
                this.a((SFGUID)this.fbC.remove(cxz2.pt), cxz2.cW, cxz2.egz, cxz2.egy, cxz2.egA);
                break;
            }
            case 4: {
                hns hns2 = (hns)sFAIResponseBase;
                this.a((SFGUID)this.fbC.remove(hns2.pt), hns2.cW, hns2.irU, hns2.dxd);
                break;
            }
            case 3: {
                this.a((gnc)sFAIResponseBase);
                break;
            }
            default: {
                super.receiveAIResponse(sFAIResponseBase);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 13331: {
                this.a((ieq)sFMessageBase);
                break;
            }
            case 13325: {
                break;
            }
            case 11080: {
                this.a((ils)sFMessageBase);
                break;
            }
            case 13319: {
                this.a((hca)sFMessageBase);
                break;
            }
            case 13321: {
                this.a((dqp)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.getResult() != 0) {
            return;
        }
        int n2 = sFResponseBase.azW();
        switch (n2) {
            case 512: {
                this.ab = ((fwe)sFResponseBase).Jr();
                break;
            }
            case 532: {
                this.a((kqf)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public boolean d(SFGUID sFGUID, SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return false;
        }
        if (this.fbx == SFAISpawnpoint$NavMeshState.LOCK_AND_LOAD) {
            hwl hwl2 = (hwl)this.MessageDelegator.ei(1);
            hwl2.ada = this.GUID;
            hwl2.cLE = this.fbq[this.fbz].ID;
            hwl2.dxd = sFVector3;
            this.fbC.put(hwl2.GUID, sFGUID);
            this.MessageDelegator.a(hwl2);
            return true;
        }
        return false;
    }

    public boolean a(SFVector3 sFVector3, SFGUID sFGUID, SFVector3 sFVector32, boolean bl2) {
        if (sFVector3 == null) {
            return false;
        }
        if (sFVector32 == null) {
            return false;
        }
        if (this.fbx == SFAISpawnpoint$NavMeshState.LOCK_AND_LOAD) {
            bqq bqq2 = (bqq)this.MessageDelegator.ei(4);
            bqq2.ada = this.GUID;
            bqq2.cLE = this.fbq[this.fbz].ID;
            bqq2.cLC = sFVector32;
            bqq2.cLF = sFVector3;
            bqq2.cLB = bl2;
            this.fbC.put(bqq2.GUID, sFGUID);
            this.MessageDelegator.a(bqq2);
            return true;
        }
        return false;
    }

    public boolean a(SFGUID sFGUID, SFVector3 sFVector3, boolean bl2) {
        if (sFVector3 == null) {
            return false;
        }
        if (this.fbx == SFAISpawnpoint$NavMeshState.LOCK_AND_LOAD) {
            gdi gdi2 = (gdi)this.MessageDelegator.ei(5);
            gdi2.ada = this.GUID;
            gdi2.cLE = this.fbq[this.fbz].ID;
            gdi2.cLC = sFVector3;
            gdi2.hfF = bl2;
            this.fbC.put(gdi2.GUID, sFGUID);
            this.MessageDelegator.a(gdi2);
            return true;
        }
        return false;
    }

    public void a(eqw eqw2) {
        this.fbu = eqw2;
    }

    public final void fq(float f2) {
        this.fbr.eyZ = f2;
    }

    public final void fr(float f2) {
        this.fbr.eza = f2;
    }

    public void pH(int n2) {
        this.fbr.ezb = n2;
    }

    public void pI(int n2) {
        this.fbr.ezb = n2;
    }

    public final void k(Map map2) {
        this.fbw = map2;
    }

    public final void setName(String string) {
        this.fbr.Name = string.toLowerCase();
        this.fbR = this.fbr.Name.contains("dungeon");
    }

    public final void hI(String string) {
        this.fbr.ezd = string.toLowerCase();
    }

    public void b(SFAINavMeshGenerator$SFAINavMeshType sFAINavMeshGenerator$SFAINavMeshType) {
        this.fbr.MT = sFAINavMeshGenerator$SFAINavMeshType;
    }

    @Override
    public void a(qk qk2, boolean bl2) {
        if (this.fbt != qk2) {
            return;
        }
        this.fbB = bl2;
        if (this.fbB) {
            this.azj();
        } else {
            this.azl();
        }
    }

    public final void setPosition(SFVector3 sFVector3) {
        this.fbr.Position = sFVector3;
        if (this.fbr.Position != null) {
            this.fbn = this.fbr.Position.createCopy();
        }
    }

    public final void setRadius(float f2) {
        this.fbr.Radius = f2;
    }

    public final void an(double d2) {
        this.fbF = d2 <= 0.0 ? 0.1 : d2;
    }

    public final void fQ(SFGUID sFGUID) {
        this.aHs = sFGUID;
    }

    public void ao(double d2) {
        if (this.fbH) {
            return;
        }
        this.fbH = true;
        SFAISpawnpoint$SFAISpawnTimer sFAISpawnpoint$SFAISpawnTimer = SFAISpawnpoint$SFAISpawnTimer.GLOBAL_SPECIAL_DELAY;
        this.nj.a(this.fbO.TotalTime + d2, (Object)sFAISpawnpoint$SFAISpawnTimer);
    }

    public final void T(Object[] objectArray) {
        this.fbM = objectArray;
    }

    @Override
    public String toString() {
        return String.format("Spawnpoint: %s at %s with radius [%f]", this.fbr.Name, this.fbr.Position, Float.valueOf(this.fbr.Radius));
    }

    public boolean fR(SFGUID sFGUID) {
        SFGUID sFGUID2 = null;
        for (Map.Entry entry : this.fbN.entrySet()) {
            if (!((gyh)entry.getValue()).blO() || !SFGUID.equal(((gyh)entry.getValue()).blM().ctk(), sFGUID)) continue;
            sFGUID2 = (SFGUID)entry.getKey();
            break;
        }
        if (sFGUID2 == null) {
            return false;
        }
        this.fbN.put(sFGUID, this.fbN.remove(sFGUID2));
        return true;
    }

    private void a(SFAISpawnpoint$SFAISpawnpointStatData sFAISpawnpoint$SFAISpawnpointStatData) {
        Integer n2 = (Integer)this.fbI.get((Object)sFAISpawnpoint$SFAISpawnpointStatData);
        n2 = n2 == null ? Integer.valueOf(1) : Integer.valueOf(n2 + 1);
        this.fbI.put(sFAISpawnpoint$SFAISpawnpointStatData, n2);
    }

    private boolean ayS() {
        int n2 = 0;
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
        for (Map.Entry entry : this.fbN.entrySet()) {
            SFVector3 sFVector32;
            lzi lzi2 = ((gyh)entry.getValue()).blM();
            if (lzi2 == null || (sFVector32 = lzi2.getPosition()) == null) continue;
            ++n2;
            sFVector3.add(sFVector32);
        }
        if (n2 < 1) {
            return false;
        }
        sFVector3.multiply(1.0f / (float)n2);
        float f2 = sFVector3.distanceLength(this.fbr.Position);
        return f2 < 0.9f * this.fbr.Radius;
    }

    private boolean ayT() {
        switch (this.fbx) {
            case AWAITING_CREATION: 
            case LOADING: 
            case UNLOADED: 
            case MISSING: 
            case LOADED: {
                return false;
            }
            case LOCK_AND_LOAD: {
                break;
            }
            case NOT_AVAILABLE: {
                this.selfDestruct();
                this.MessageDelegator.gA(this.GUID);
                return false;
            }
            case REQUEST_LOAD: {
                this.aze();
                return false;
            }
            default: {
                return false;
            }
        }
        return !lwc.lzA;
    }

    private boolean ayU() {
        switch (this.fbG) {
            case REGISTERED: {
                return true;
            }
            case UNREGISTERED: 
            case WAITING_REG: 
            case WAITING_UNREG: {
                return false;
            }
        }
        return false;
    }

    private boolean ayV() {
        if (this.fbt != null && !this.fbB && Math.random() < 0.1 && !this.fbt.a(this)) {
            this.fbt.b(this);
            int n2 = this.aza();
            if (n2 > -1) {
                this.fbz = 1;
                this.fbq[this.fbz].ID = n2;
                this.a(n2, 50.0f, this.fbt.mg());
                this.fbx = SFAISpawnpoint$NavMeshState.LOADED;
                SFAISpawnpoint$SFAISpawnTimer sFAISpawnpoint$SFAISpawnTimer = SFAISpawnpoint$SFAISpawnTimer.UPDATE_SPAWN;
                this.nj.a(this.fbO.TotalTime + 4.0, (Object)sFAISpawnpoint$SFAISpawnTimer);
            }
            return false;
        }
        if (!this.fbB) {
            return false;
        }
        if (this.ayR() && this.ayS()) {
            this.gC(false);
            this.fbp.ewU = -1.0;
            this.fbz = 0;
            return false;
        }
        boolean bl2 = this.azh();
        boolean bl3 = this.azi();
        if (!bl2) {
            this.fbp.ewU = this.fbO.TotalTime;
        }
        if (!bl3) {
            this.fbp.ewV = this.fbO.TotalTime;
        }
        if (this.fbt == null && this.fbp.ewU < 0.0 && this.fbp.ewV < 0.0) {
            return false;
        }
        if (this.fbt != null && this.fbp.ewU < 0.0) {
            this.fbp.ewU = this.fbO.TotalTime - this.fbP / 2.0;
        }
        boolean bl4 = false;
        SFAILinkedSpawnpointsGroup$InoperativeReason sFAILinkedSpawnpointsGroup$InoperativeReason = SFAILinkedSpawnpointsGroup$InoperativeReason.INVALID;
        if (bl2) {
            bl4 = true;
        }
        if (this.fbp.ewU < 0.0 || this.fbO.TotalTime - this.fbp.ewU > this.fbP) {
            bl4 = true;
            sFAILinkedSpawnpointsGroup$InoperativeReason = SFAILinkedSpawnpointsGroup$InoperativeReason.NOPLAYERS;
        }
        if (hpf.iue || this.ayR()) {
            bl4 = false;
            sFAILinkedSpawnpointsGroup$InoperativeReason = SFAILinkedSpawnpointsGroup$InoperativeReason.INVALID;
        }
        if (this.fbt != null && this.fbp.ewV >= 0.0 && this.fbO.TotalTime - this.fbp.ewV > this.fbQ) {
            if (this.ayR()) {
                bl4 = true;
                sFAILinkedSpawnpointsGroup$InoperativeReason = SFAILinkedSpawnpointsGroup$InoperativeReason.DEFAULT;
            } else if (hpf.btS() < 0.6f) {
                this.fbp.ewV = -1.0;
            } else {
                bl4 = true;
                sFAILinkedSpawnpointsGroup$InoperativeReason = SFAILinkedSpawnpointsGroup$InoperativeReason.NOSPAWNS;
            }
        }
        if (hpf.iud) {
            bl4 = true;
            sFAILinkedSpawnpointsGroup$InoperativeReason = SFAILinkedSpawnpointsGroup$InoperativeReason.DEFAULT;
        }
        if (sFAILinkedSpawnpointsGroup$InoperativeReason != SFAILinkedSpawnpointsGroup$InoperativeReason.INVALID) {
            this.a(sFAILinkedSpawnpointsGroup$InoperativeReason);
        }
        return !bl4;
    }

    private void ayW() {
        SFAISpawnpoint$SFAISpawnTimer sFAISpawnpoint$SFAISpawnTimer = (SFAISpawnpoint$SFAISpawnTimer)((Object)this.nj.V(this.fbO.TotalTime));
        if (sFAISpawnpoint$SFAISpawnTimer == null) {
            return;
        }
        switch (sFAISpawnpoint$SFAISpawnTimer) {
            case UPDATE_SPAWN: {
                this.gC(true);
                break;
            }
            case GLOBAL_SPECIAL_DELAY: {
                this.fbH = false;
            }
        }
    }

    private boolean aA(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return false;
        }
        if (this.fbK == null) {
            return false;
        }
        Collection collection = this.fbK.values();
        for (kfz kfz2 : collection) {
            float f2;
            if (!kfz2.bbg() || (double)SFVector3.distance(kfz2.getPosition(), sFVector3) > 40.0 || !((double)(f2 = xp.a(kfz2.getPosition(), kfz2.bZC(), sFVector3)) < 0.7853981633974483)) continue;
            return true;
        }
        return false;
    }

    private void c(bzm bzm2) {
        SFGUID sFGUID = bzm2.ZV();
        if (sFGUID.equals(this.GUID)) {
            this.d(bzm2);
        } else if (sFGUID.equals(bzm.dqQ)) {
            for (gyh gyh2 : this.fbN.values()) {
                SFGUID sFGUID2;
                lzi lzi2;
                if (gyh2 == null || !gyh2.blO() || (lzi2 = gyh2.blM()).isTerminated() || (sFGUID2 = bzm2.ZW()).equals(lzi2.ctk())) continue;
                if (lzi2.ctZ()) {
                    lzi2.d(bzm2);
                    continue;
                }
                bzm bzm3 = new bzm(sFGUID2, lzi2.ctk(), bzm2.ZU());
                bzm3.Q(2.0);
                bzm3.D(bzm2.ZT());
                bzm3.eU("Monster " + lzi2 + " not tracked");
                this.b(bzm3);
            }
        } else {
            gyh gyh3 = (gyh)this.fbN.get(sFGUID);
            if (gyh3 == null || !gyh3.blO()) {
                return;
            }
            lzi lzi3 = gyh3.blM();
            if (lzi3.isTerminated()) {
                return;
            }
            if (lzi3.ctZ()) {
                lzi3.d(bzm2);
            } else {
                this.a(bzm2, 2.0, "Monster " + lzi3 + " not tracked");
            }
        }
    }

    private void a(SFAILinkedSpawnpointsGroup$InoperativeReason sFAILinkedSpawnpointsGroup$InoperativeReason) {
        if (sFAILinkedSpawnpointsGroup$InoperativeReason == SFAILinkedSpawnpointsGroup$InoperativeReason.INVALID) {
            return;
        }
        for (Object object : this.fbN.values()) {
            lzi lzi2 = ((gyh)object).blM();
            if (lzi2 == null || !lzi2.sr("Spawnpoint is stopping the spawning business")) continue;
            ((gyh)object).a(null);
            ((gyh)object).aF(0.0);
        }
        this.fbo = 0;
        this.a(SFAISpawnpoint$SFAISpawnpointStatData.ACTIVATIONS);
        this.fbp.ewU = -1.0;
        this.fbp.ewV = -1.0;
        this.fbp.ewT = true;
        this.fbz = 0;
        if (this.fbt != null) {
            this.fbt.a(this, sFAILinkedSpawnpointsGroup$InoperativeReason);
            for (Object object : this.fbK.values()) {
                ((kfz)object).terminate();
            }
            this.fbK.clear();
            this.fbD.clear();
        }
    }

    private void ayX() {
        double d2 = this.fbO.TotalTime;
        while (!this.fbv.isEmpty() && ((bzm)this.fbv.first()).ZS() < d2) {
            bzm bzm2 = (bzm)this.fbv.pollFirst();
            assert (bzm2.ZS() > 0.0);
            this.c(bzm2);
        }
    }

    private SFGUID ayY() {
        SFGUID sFGUID;
        if (this.fbA == Integer.MAX_VALUE) {
            assert (this.fbN.size() != Integer.MAX_VALUE);
            this.fbA = 1;
        }
        if (this.fbN.containsKey(sFGUID = new SFGUID(this.fbA++))) {
            this.ayY();
        }
        return sFGUID;
    }

    private String ayZ() {
        assert (this.fbw.size() > 0) : "Nothing to spawn";
        String string = "";
        int n2 = 0;
        int n3 = hpf.btV();
        for (Map.Entry entry : this.fbw.entrySet()) {
            if (n3 >= (n2 += ((Integer)entry.getValue()).intValue())) continue;
            string = (String)entry.getKey();
            break;
        }
        return string;
    }

    private int aza() {
        if (this.ayR()) {
            return -1;
        }
        if (!this.fbB) {
            return -1;
        }
        if (this.fbt == null) {
            return -1;
        }
        if (this.fbt.mh() != SFAILinkedSpawnpointsGroup$InoperativeReason.NOSPAWNS) {
            return -1;
        }
        for (Map.Entry entry : this.fby.entrySet()) {
            if (!((String)entry.getValue()).contains(this.fbt.ml())) continue;
            return (Integer)entry.getKey();
        }
        return -1;
    }

    private void azb() {
        if (hpf.iuc && !fbj) {
            fbj = true;
        } else if (!hpf.iuc && fbj) {
            fbj = false;
            this.fbE.clear();
        }
    }

    private void azc() {
        this.fbr.ezd = "nm_" + this.fbr.Name;
        rr rr2 = rr.a(this.fbr.Position, this.fbr.Radius, this.fbr.MT, this.fbr.ezd);
        rr2.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(rr2);
        lwc.a(rr2, this);
    }

    private void a(gnc gnc2) {
        SFVector3[] sFVector3Array = gnc2.hup;
        if (sFVector3Array.length == 0) {
            // empty if block
        }
        ArrayList<SFVector3> arrayList = new ArrayList<SFVector3>(40);
        for (SFVector3 sFVector3 : sFVector3Array) {
            if (sFVector3 == null) continue;
            arrayList.add(sFVector3);
        }
        if (arrayList.isEmpty()) {
            // empty if block
        }
        jyg jyg2 = this.fbq[this.fbz];
        jyg2.jVw = arrayList.toArray(new SFVector3[arrayList.size()]);
        if (jyg2.jVw.length > 0) {
            jyg2.jVt = new int[jyg2.jVw.length];
            jyg2.jVv = new int[jyg2.jVw.length];
        }
        float f2 = Float.MAX_VALUE;
        if (this.fbz == 0) {
            for (SFVector3 sFVector3 : jyg2.jVw) {
                float f3 = SFVector3.distanceSquared(this.fbr.Position, sFVector3);
                if (!(f3 < f2)) continue;
                f2 = f3;
                this.fbn = sFVector3.createCopy();
            }
        }
        this.fbx = SFAISpawnpoint$NavMeshState.LOCK_AND_LOAD;
    }

    private void a(cso cso2) {
        boolean bl2 = this.azf().equalsIgnoreCase(cso2.FileName);
        if (cso2.cW < 0) {
            if (bl2) {
                this.fbx = SFAISpawnpoint$NavMeshState.NOT_AVAILABLE;
            }
        } else {
            assert (cso2.cLE >= 0);
            if (bl2) {
                this.fbq[0].ID = cso2.cLE;
                this.a(cso2.cLE, this.fbr.Radius, this.fbr.Position);
                this.fbx = SFAISpawnpoint$NavMeshState.LOADED;
                if (this.fbr.MT == SFAINavMeshGenerator$SFAINavMeshType.AIR || this.fbr.MT == SFAINavMeshGenerator$SFAINavMeshType.UNDERWATER) {
                    this.fbu = new eqw(this.fbr.ezd);
                    if (this.fbu == null || !this.fbu.isLoaded()) {
                        this.selfDestruct();
                        this.MessageDelegator.gA(this.GUID);
                    }
                }
            } else {
                this.fby.put(cso2.cLE, cso2.FileName);
            }
        }
    }

    private void a(SFGUID[] sFGUIDArray, int[] nArray, SFVector3[] sFVector3Array) {
        assert (nArray != null && sFVector3Array != null && nArray.length == sFVector3Array.length && nArray.length == sFGUIDArray.length);
        for (int i2 = 0; i2 < sFGUIDArray.length; ++i2) {
            SFAIMonsterTarget$SFAITargetPriority sFAIMonsterTarget$SFAITargetPriority;
            SFAIMonsterTarget$SFAITargetType sFAIMonsterTarget$SFAITargetType;
            kfz kfz2;
            SFGUID sFGUID;
            int n2;
            block19: {
                Set set;
                block21: {
                    block20: {
                        block18: {
                            n2 = nArray[i2];
                            if (n2 <= 0) continue;
                            sFGUID = sFGUIDArray[i2];
                            if (hip.bqA() && (sFGUID.getObjectSpaceGUID() != 5000 ? sFGUIDArray[i2].getNodeID() != 7000 : sFGUID.getNodeID() == 3) || (kfz2 = (kfz)this.fbK.get(sFGUID)) != null) continue;
                            set = kvs.cgA();
                            fcv fcv2 = hsj.bvJ().pi(n2);
                            do {
                                if ((fcv2 = hsj.bvJ().f(fcv2)) == null) continue;
                                set.add(fcv2.getType());
                            } while (fcv2 != null);
                            sFAIMonsterTarget$SFAITargetType = null;
                            sFAIMonsterTarget$SFAITargetPriority = null;
                            if (!set.contains(lft.kYg)) break block18;
                            sFAIMonsterTarget$SFAITargetType = SFAIMonsterTarget$SFAITargetType.PLAYER;
                            sFAIMonsterTarget$SFAITargetPriority = SFAIMonsterTarget$SFAITargetPriority.HIGH;
                            break block19;
                        }
                        if (!set.contains(lft.kYk)) break block20;
                        sFAIMonsterTarget$SFAITargetType = SFAIMonsterTarget$SFAITargetType.WILDLIFE;
                        sFAIMonsterTarget$SFAITargetPriority = SFAIMonsterTarget$SFAITargetPriority.LOWEST;
                        break block19;
                    }
                    if (!set.contains(lft.kYd)) break block21;
                    sFAIMonsterTarget$SFAITargetType = this.fbN.containsKey(sFGUID) ? SFAIMonsterTarget$SFAITargetType.SPAWN : SFAIMonsterTarget$SFAITargetType.MONSTER;
                    switch (sFAIMonsterTarget$SFAITargetType) {
                        case MONSTER: {
                            sFAIMonsterTarget$SFAITargetPriority = SFAIMonsterTarget$SFAITargetPriority.LOW;
                            break block19;
                        }
                        case SPAWN: {
                            sFAIMonsterTarget$SFAITargetPriority = SFAIMonsterTarget$SFAITargetPriority.NORMAL;
                            break block19;
                        }
                        default: {
                            assert (false) : "Target type " + (Object)((Object)sFAIMonsterTarget$SFAITargetType) + " for monster " + lft.JB(n2) + " is wrong!";
                            break block19;
                        }
                    }
                }
                if (set.contains(lft.kYe)) {
                    sFAIMonsterTarget$SFAITargetType = SFAIMonsterTarget$SFAITargetType.MOUNT;
                    sFAIMonsterTarget$SFAITargetPriority = SFAIMonsterTarget$SFAITargetPriority.HIGH;
                } else if (set.contains(lft.lcZ)) {
                    sFAIMonsterTarget$SFAITargetType = SFAIMonsterTarget$SFAITargetType.VEHICLE_FUN;
                    sFAIMonsterTarget$SFAITargetPriority = SFAIMonsterTarget$SFAITargetPriority.HIGHEST;
                } else if (set.contains(lft.lcY)) {
                    sFAIMonsterTarget$SFAITargetType = SFAIMonsterTarget$SFAITargetType.VEHICLE_WAR;
                    sFAIMonsterTarget$SFAITargetPriority = SFAIMonsterTarget$SFAITargetPriority.HIGHEST;
                } else if (set.contains(lft.ldc) && hsj.bvJ().getName(n2).endsWith("Base")) {
                    sFAIMonsterTarget$SFAITargetType = SFAIMonsterTarget$SFAITargetType.ARTILLERY;
                    sFAIMonsterTarget$SFAITargetPriority = SFAIMonsterTarget$SFAITargetPriority.HIGHEST;
                } else if (set.contains(lft.ldi)) {
                    sFAIMonsterTarget$SFAITargetType = SFAIMonsterTarget$SFAITargetType.SHIP;
                    sFAIMonsterTarget$SFAITargetPriority = SFAIMonsterTarget$SFAITargetPriority.HIGHEST;
                } else {
                    if (!set.contains(lft.kYm)) continue;
                    this.fbL.add(sFGUID);
                    continue;
                }
            }
            kfz2 = new kfz(this, sFGUID, sFVector3Array[i2], n2, sFAIMonsterTarget$SFAITargetType, sFAIMonsterTarget$SFAITargetPriority);
            kfz2.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(kfz2);
            this.fbK.put(sFGUID, kfz2);
        }
    }

    public int azd() {
        return this.fbL.size();
    }

    private void a(SFGUID sFGUID, int n2, int n3, int n4, SFVector2[] sFVector2Array) {
        SFAIInternalMessage$SFAIInternalMessageTypes sFAIInternalMessage$SFAIInternalMessageTypes = null;
        SFVector2[] sFVector2Array2 = null;
        if (n2 < 0) {
            sFAIInternalMessage$SFAIInternalMessageTypes = SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_NAVMESH;
        } else if (n3 < 0) {
            sFAIInternalMessage$SFAIInternalMessageTypes = SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_SOURCE;
        } else if (n4 < 0) {
            sFAIInternalMessage$SFAIInternalMessageTypes = SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_DESTINATION;
        } else {
            int n5 = sFVector2Array.length;
            if (n5 == 0) {
                sFAIInternalMessage$SFAIInternalMessageTypes = SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_CONNECTION;
            } else {
                sFAIInternalMessage$SFAIInternalMessageTypes = SFAIInternalMessage$SFAIInternalMessageTypes.PATH_READY;
                sFVector2Array2 = sFVector2Array;
            }
        }
        bzm bzm2 = new bzm(this.GUID, sFGUID, sFAIInternalMessage$SFAIInternalMessageTypes);
        bzm2.D(sFVector2Array2);
        this.c(bzm2);
    }

    private void a(SFGUID sFGUID, int n2, boolean bl2, SFVector3 sFVector3) {
        SFAIInternalMessage$SFAIInternalMessageTypes sFAIInternalMessage$SFAIInternalMessageTypes = null;
        sFAIInternalMessage$SFAIInternalMessageTypes = n2 < 0 || !bl2 ? SFAIInternalMessage$SFAIInternalMessageTypes.POINT_OUTSIDE_NAVMESH : SFAIInternalMessage$SFAIInternalMessageTypes.POINT_INSIDE_NAVMESH;
        bzm bzm2 = new bzm(this.GUID, sFGUID, sFAIInternalMessage$SFAIInternalMessageTypes);
        bzm2.D(sFVector3);
        this.c(bzm2);
    }

    private void a(hca hca2) {
        if (!hca2.hSR) {
            this.fbG = SFAISpawnpoint$SFAISpawnSensor.UNREGISTERED;
            this.a(SFAILinkedSpawnpointsGroup$InoperativeReason.GAMELOGIC_PROBLEM);
            return;
        }
        this.fbG = SFAISpawnpoint$SFAISpawnSensor.REGISTERED;
    }

    private void a(dqp dqp2) {
        if (!dqp2.eAc) {
            this.fbG = SFAISpawnpoint$SFAISpawnSensor.REGISTERED;
            return;
        }
        this.fbG = SFAISpawnpoint$SFAISpawnSensor.UNREGISTERED;
    }

    private void a(ieq ieq2) {
        if (!ieq2.epd) {
            return;
        }
    }

    private void a(kqf kqf2) {
        SFGUID[] sFGUIDArray = kqf2.kGC;
        int[] nArray = kqf2.egv;
        SFVector3[] sFVector3Array = kqf2.kGD;
        SFGUID[] sFGUIDArray2 = kqf2.kGE;
        if (sFGUIDArray2 != null && sFGUIDArray2.length > 0) {
            this.h(sFGUIDArray2);
        }
        if (sFGUIDArray != null && sFGUIDArray.length > 0) {
            this.a(sFGUIDArray, nArray, sFVector3Array);
        }
    }

    private void a(ils ils2) {
        Object object22;
        int n2 = 0;
        ArrayList<SFGUID> arrayList = ils2.iVC ? new ArrayList<SFGUID>() : null;
        String[] stringArray = ils2.iVD ? new String[this.fbw.size()] : null;
        int[] nArray = ils2.iVD ? new int[this.fbw.size()] : null;
        for (Object object22 : this.fbK.values()) {
            if (!((kfz)object22).bbg()) continue;
            ++n2;
            if (arrayList == null) continue;
            arrayList.add(((kfz)object22).yc());
        }
        if (stringArray != null) {
            int n3 = 0;
            for (Map.Entry object3 : this.fbw.entrySet()) {
                stringArray[n3] = (String)object3.getKey();
                nArray[n3] = (Integer)object3.getValue();
                ++n3;
            }
        }
        fdd fdd2 = (fdd)this.MessageDelegator.a(11081, this.GUID, ils2.cC());
        fdd2.fXk = knc.fXk;
        fdd2.fXl = n2;
        fdd2.aCu = arrayList != null ? arrayList.toArray(new SFGUID[arrayList.size()]) : null;
        fdd2.fXh = this.fbr.ezb;
        fdd2.fXi = stringArray;
        fdd2.fXj = nArray;
        object22 = new int[SFAISpawnpoint$SFAISpawnpointStatData.Values.size()];
        for (SFAISpawnpoint$SFAISpawnpointStatData sFAISpawnpoint$SFAISpawnpointStatData : SFAISpawnpoint$SFAISpawnpointStatData.Values) {
            Integer n3 = (Integer)this.fbI.get((Object)sFAISpawnpoint$SFAISpawnpointStatData);
            object22[SFAISpawnpoint$SFAISpawnpointStatData.getOrdinal((SFAISpawnpoint$SFAISpawnpointStatData)sFAISpawnpoint$SFAISpawnpointStatData)] = n3 == null ? 0 : n3;
        }
        fdd2.fXm = (int[])object22;
        this.MessageDelegator.w(fdd2);
    }

    private void a(hei hei2) {
        for (int i2 = 0; i2 < this.fbq.length; ++i2) {
            if (hei2.cLE != this.fbq[i2].ID) continue;
            this.fbq[i2].ID = -1;
        }
        this.fby.remove(hei2.cLE);
        this.fbx = SFAISpawnpoint$NavMeshState.UNLOADED;
    }

    private void aze() {
        if (this.fbx != SFAISpawnpoint$NavMeshState.REQUEST_LOAD) {
            return;
        }
        if (this.fbq[0].ID >= 0) {
            return;
        }
        this.hJ(this.azf());
        if (this.fbt != null && this.fbt.mj() == SFAILinkedSpawnpointsGroup$LinkType.USESTRIP) {
            for (String string : this.fbt.mi()) {
                String string2 = string.substring(0, string.indexOf(46));
                if (string2.equals(this.fbr.Name)) continue;
                this.hJ("snm_" + string2 + "_" + this.fbr.Name);
                this.hJ("snm_" + this.fbr.Name + "_" + string2);
            }
        }
        this.fbx = SFAISpawnpoint$NavMeshState.LOADING;
    }

    private void hJ(String string) {
        hbt hbt2 = (hbt)this.MessageDelegator.ei(7);
        hbt2.ada = this.GUID;
        hbt2.FileName = string;
        hbt2.hRB = false;
        hbt2.hRC = -1;
        this.MessageDelegator.a(hbt2);
    }

    private String azf() {
        return this.fbr.ezd == null ? "nm_" + this.fbr.Name : this.fbr.ezd;
    }

    private void azg() {
        Iterator iterator = this.fbw.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            int n2 = hsj.bvJ().getType((String)entry.getKey());
            auo auo2 = (auo)hsj.bwl().get(n2);
            if (auo2 != null && auo2.isValid()) continue;
            iterator.remove();
        }
        if (this.fbw.size() == 0) {
            this.azk();
            this.selfDestruct();
            this.MessageDelegator.gA(this.GUID);
        }
    }

    private boolean azh() {
        for (kfz kfz2 : this.fbK.values()) {
            if (!kfz2.bbg()) continue;
            return false;
        }
        return true;
    }

    private boolean azi() {
        for (kfz kfz2 : this.fbK.values()) {
            if (!kfz2.bZZ()) continue;
            return false;
        }
        return true;
    }

    private void d(bzm bzm2) {
        switch (bzm2.ZU()) {
            case CREATE_GRAPHPATH: {
                this.azc();
                break;
            }
        }
    }

    private void a(bzm bzm2, double d2, String string) {
        bzm bzm3 = new bzm(bzm2.ZW(), bzm2.ZV(), bzm2.ZU());
        bzm3.Q(d2);
        bzm3.D(bzm2.ZT());
        bzm3.eU(string);
        this.b(bzm3);
    }

    private void azj() {
        if (this.fbG == SFAISpawnpoint$SFAISpawnSensor.REGISTERED) {
            return;
        }
        if (this.fbG == SFAISpawnpoint$SFAISpawnSensor.WAITING_REG) {
            return;
        }
        if (this.fbG == SFAISpawnpoint$SFAISpawnSensor.WAITING_UNREG) {
            return;
        }
        assert (this.fbr.Radius > 0.0f);
        assert (this.fbr.Position != null);
        krs krs2 = (krs)this.MessageDelegator.a(13318, this.GUID, bvd.cUN);
        krs2.aHs = this.GUID;
        krs2.Position = this.fbr.Position.createCopy();
        krs2.bvF = this.fbr.Radius * 1.35f;
        this.MessageDelegator.w(krs2);
        this.ab = this.MessageDelegator.DT();
        fkv fkv2 = (fkv)this.MessageDelegator.ef(534);
        fkv2.wE = true;
        fkv2.wD = true;
        fkv2.wF = false;
        fkv2.ada = this.GUID;
        fkv2.awP = false;
        fkv2.V = false;
        fkv2.ab = this.ab;
        fkv2.wA = 0;
        fkv2.wB = 0.0f;
        fkv2.wC = this.fbr.Radius * 1.35f;
        fkv2.ggh = this.fbr.Position.createCopy();
        fkv2.aa = true;
        this.MessageDelegator.a(fkv2);
        this.fbG = SFAISpawnpoint$SFAISpawnSensor.WAITING_REG;
    }

    private void h(SFGUID[] sFGUIDArray) {
        for (SFGUID sFGUID : sFGUIDArray) {
            gyh gyh2;
            if (this.fbL.contains(sFGUID)) {
                this.fbL.remove(sFGUID);
                continue;
            }
            kfz kfz2 = (kfz)this.fbK.get(sFGUID);
            if (kfz2 == null) continue;
            if (kfz2.bZZ() && (gyh2 = (gyh)this.fbN.get(sFGUID)) != null && gyh2.blO()) {
                gyh2.blM().sr("Monster's out of sensor area");
            }
            this.fbK.remove(sFGUID);
            this.fbD.remove(kfz2.DI());
            if (kfz2.bbg() && kfz2.bZV()) {
                this.a(SFAISpawnpoint$SFAISpawnpointStatData.PLAYERS_DEATHS);
            }
            kfz2.terminate();
        }
    }

    private void fS(SFGUID sFGUID) {
        kfz kfz2 = (kfz)this.fbK.get(sFGUID);
        if (kfz2 != null) {
            this.fbK.remove(sFGUID);
            this.fbD.remove(kfz2.DI());
            if (kfz2.bZF() < 0.3f) {
                this.a(SFAISpawnpoint$SFAISpawnpointStatData.MOBS_DEATH);
            }
            kfz2.terminate();
        }
    }

    private void a(int n2, float f2, SFVector3 sFVector3) {
        dki dki2 = (dki)this.MessageDelegator.ei(6);
        dki2.Position = sFVector3;
        dki2.Radius = f2;
        dki2.etD = 100;
        dki2.etE = n2;
        dki2.ada = this.GUID;
        this.MessageDelegator.a(dki2);
    }

    private void a(gyh gyh2) {
        Object object;
        if (!gyh2.aE(this.fbO.TotalTime)) {
            return;
        }
        String string = this.ayZ();
        if ("".equals(string)) {
            return;
        }
        int n2 = hsj.bvJ().getType(string);
        if (!this.fbR && (object = (auo)hsj.bwl().get(n2)) != null && !((auo)object).b(this.fbO.getDayPeriod())) {
            return;
        }
        object = new lzi(string, this);
        gyh2.a((lzi)object);
        this.fbo = ++this.fbo > this.fbr.ezb ? this.fbr.ezb : this.fbo;
        glo.a(SFAISpawnpointLimiter$SFAISpawnpointLimiterCounter.COUNT_UP);
    }

    private void gC(boolean bl2) {
        float f2 = this.fbr.Radius * 1.35f;
        SFVector3 sFVector3 = this.fbr.Position.createCopy();
        if (bl2) {
            sFVector3 = SFVector3.add(this.fbt.mf(), this.fbr.Position);
            sFVector3.multiply(0.5f);
            f2 = 42.426407f + SFVector3.distance(this.fbt.mf(), this.fbr.Position) / 2.0f;
        }
        hwa hwa2 = (hwa)this.MessageDelegator.a(13330, this.GUID, bvd.cUN);
        hwa2.aHs = this.GUID;
        hwa2.Position = sFVector3;
        hwa2.bvF = f2;
        this.MessageDelegator.w(hwa2);
        jlc jlc2 = (jlc)this.MessageDelegator.ef(541);
        jlc2.ab = this.ab;
        jlc2.ada = this.GUID;
        jlc2.gmY = sFVector3.createCopy();
        jlc2.jse = false;
        jlc2.awP = false;
        jlc2.V = false;
        jlc2.aa = true;
        jlc2.V = false;
        this.MessageDelegator.a(jlc2);
        hqy hqy2 = (hqy)this.MessageDelegator.ef(540);
        hqy2.ab = this.ab;
        hqy2.ada = this.GUID;
        hqy2.V = false;
        hqy2.jse = false;
        hqy2.awP = false;
        hqy2.InnerRadius = hqy2.OuterRadius = f2;
        hqy2.hKF = 2015168;
        hqy2.hKE = 2015168;
        this.MessageDelegator.a(hqy2);
    }

    private void azk() {
        this.pJ(this.fbq[0].ID);
        for (Integer n2 : this.fby.keySet()) {
            this.pJ(n2);
        }
    }

    private void pJ(int n2) {
        if (n2 < 0) {
            return;
        }
        gqj gqj2 = (gqj)this.MessageDelegator.ei(8);
        gqj2.ada = this.GUID;
        gqj2.cLE = n2;
        this.fbx = SFAISpawnpoint$NavMeshState.UNLOADED;
        this.MessageDelegator.a(gqj2);
    }

    private void azl() {
        if (this.fbG == SFAISpawnpoint$SFAISpawnSensor.UNREGISTERED) {
            return;
        }
        if (this.fbG == SFAISpawnpoint$SFAISpawnSensor.WAITING_UNREG) {
            return;
        }
        if (this.fbG == SFAISpawnpoint$SFAISpawnSensor.WAITING_REG) {
            return;
        }
        amd amd2 = (amd)this.MessageDelegator.a(13320, this.GUID, bvd.cUN);
        amd2.aHs = this.GUID;
        this.MessageDelegator.w(amd2);
        agc agc2 = (agc)this.MessageDelegator.ef(535);
        agc2.ey(false);
        agc2.i(this.GUID);
        agc2.a(this.ab);
        this.MessageDelegator.a(agc2);
        this.MessageDelegator.gA(this.ab);
        this.ab = null;
        this.fbG = SFAISpawnpoint$SFAISpawnSensor.WAITING_UNREG;
    }

    private void azm() {
        if (this.fbE.size() <= 0) {
            return;
        }
        Iterator iterator = this.fbE.entrySet().iterator();
        while (iterator.hasNext()) {
            SFGUID sFGUID = (SFGUID)iterator.next().getKey();
            bxj bxj2 = (bxj)this.fbE.get(sFGUID);
            if (bxj2.ddQ > this.fbO.TotalTime - bxj2.StartTime) {
                return;
            }
            iterator.remove();
        }
    }

    protected gyh azn() {
        gyh gyh2 = new gyh((int)(hpf.f(this.fbr.eza, this.fbr.eyZ) * 60.0));
        gyh2.aF(this.fbO.TotalTime + 2.0);
        return this.fbN.put(this.ayY(), gyh2);
    }

    void a(SFVector3 sFVector3, SFVector3 sFVector32, boolean bl2, SFColorRGBA sFColorRGBA) {
        hnc hnc2 = (hnc)this.MessageDelegator.ef(1031);
        hnc2.mP(false);
        hnc2.ey(false);
        hnc2.b(false);
        hnc2.i(this.GUID);
        hnc2.c(this.MessageDelegator.DT());
        hnc2.setLineWidth(0.004f);
        hnc2.setConstantSize(false);
        hnc2.setGlobalColor(sFColorRGBA);
        hnc2.setPosition(sFVector3);
        hnc2.setRotation(new jei());
        hnc2.setTextureName("");
        hnc2.setHasTexture(false);
        hnc2.setTransformPoints(true);
        SFVector3 sFVector33 = new SFVector3(sFVector32);
        sFVector33.subtract(sFVector3);
        SFVector3 sFVector34 = new SFVector3();
        sFVector34.normalize();
        SFVector3[] sFVector3Array = new SFVector3[]{sFVector34, sFVector33};
        if (bl2) {
            hnc2.g(sFVector3Array);
            hnc2.zQ(1);
            this.MessageDelegator.a(hnc2);
        } else {
            hnc2.g(sFVector3Array);
            hnc2.zQ(8);
            this.MessageDelegator.a(hnc2);
        }
    }

    void aB(SFVector3 sFVector3) {
        ayr ayr2 = (ayr)this.MessageDelegator.ef(1033);
        ayr2.i(this.MessageDelegator.DT());
        ayr2.ey(false);
        ayr2.mP(false);
        ayr2.b(false);
        ayr2.gz(1);
        ayr2.c(this.MessageDelegator.DT());
        ayr2.setRadius(0.5f);
        ayr2.gB(5);
        ayr2.gA(5);
        ayr2.setPosition(sFVector3);
        ayr2.setRotation(new SFVector3());
        this.MessageDelegator.a(ayr2);
    }
}

