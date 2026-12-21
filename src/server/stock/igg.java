// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.SortedMap;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient$RandomAnimationTypes;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;
import spenefett.util.animation.SFAnimationQueue$QueueTypes;
import spenefett.util.animation.SFAnimationStateManipulator$AnimStateTypes;

public class igg
extends fr
implements gte {
    private static final boolean iPh = true;
    public boolean bX = false;
    public static boolean iPi = false;
    private final List iPj = new LinkedList();
    private List iPk = new LinkedList();
    protected ksm Sp = null;
    private static final int aGM = 4;
    private static final int aGN = 5;
    private String[] dSO = null;
    private Map iPl = null;
    private int iPm = 3;
    private boolean iPn = false;
    private cmy iPo = new cmy();
    private bbo iPp;
    private ijv irM = new ijv();
    private iyb iPq;
    private jny bwh;
    private igo iPr = new igo();
    private acx iPs;
    private dmi iPt = null;
    private final rz iPu = new rz();
    private final rz iPv = new rz();
    private SFGUID iPw = null;
    public static final String iPx = "normal_idle";
    private boolean iPy = false;
    private final List iPz = kvs.cgy();
    private final Map iPA = kvs.cgz();
    private final czc iPB = new czc(SFAnimationQueue$QueueTypes.PRIMARY);
    private final czc iPC = new czc(SFAnimationQueue$QueueTypes.PARTIAL);
    private final int iPD = 3;
    private int iPE = 3;
    private boolean iPF = true;
    private boolean iPG = false;
    private float iPH = 0.5f;
    private boolean iPI = false;
    private static final double iPJ = 12.0;
    private static final double iPK = 4.0;
    private double iPL = 0.0;
    private int[] iPM = byg.doM;
    private final Random iPN = new Random();
    private SFGameTime CurrentTime = new SFGameTime();
    public static float iPO = 0.05f;
    public static float iPP = 0.025f;
    private int iPQ = 65539;
    private emv iPR = null;
    private final fn[] iPS = new fn[4];
    private final long[] iPT = new long[4];
    private long iPU = 0L;
    private final List iPV = kvs.cgy();
    private boolean iPW = true;
    private boolean iPX = true;
    private static boolean iPY = true;
    private final Set iPZ = kvs.cgA();
    private final int iQa = hsj.bvJ().getType("r_Kraken");
    private boolean iQb;
    private boolean iQc;
    private static final int iQd = 10;
    private static final int iQe = 5;
    private lay iQf;
    private final Map iQg = kvs.cgz();
    private List iQh;
    private List iQi;

    public void a(ike ike2, boolean bl2) {
        if (bl2) {
            this.iPZ.add(ike2);
        } else {
            this.iPZ.remove(ike2);
        }
    }

    private void bA(int n2, int n3) {
        if (this.iPZ.isEmpty()) {
            return;
        }
        for (ike ike2 : this.iPZ) {
            ike2.bG(n2, n3);
        }
    }

    public igg(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        super(sFMeshObjectConstants$MeshTypes);
        switch (this.ckE) {
            case MESH_FOR_GROUNDED_MONSTER: 
            case MESH_FOR_LOCAL_CREATURE: 
            case MESH_FOR_MOUNT: 
            case MESH_FOR_PLAYER: 
            case MESH_FOR_WILDLIFE: {
                if (!hip.bqz() && !hip.bqA()) break;
                this.iPt = new dmi();
            }
        }
        this.iPp = new bbo();
    }

    public final ksm nV() {
        return this.Sp;
    }

    public final dmi bDL() {
        return this.iPt;
    }

    public final void bDM() {
        this.iPt = null;
    }

    public static final void lT(boolean bl2) {
        iPi = bl2;
    }

    public static final void lU(boolean bl2) {
        iPY = bl2;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            if (hip.bqy() || this.GUID.getNodeID() == 5) {
                this.iPW = false;
            }
            this.CurrentTime = this.MessageDelegator.yx();
            if (this.GUID.getNodeID() == 3 && !hip.iep) {
                this.bX = false;
                this.iPB.fa(false);
                this.iPC.fa(false);
            }
            this.bEg();
            super.initialize();
            assert (this.bwh != null) : "StateList is null!";
            if (this.iPG) {
                this.q(byg.ku(196820), true);
            }
            if (this.bX) {
                dkh.c(0, this.getClass().getSimpleName(), "initialize() : Object [" + this.ObjectDescriptionFilename + "], GUID " + this.GUID);
            }
            this.Initialized = true;
            this.bDN();
            dux dux2 = hsj.bvJ();
            if (dux2.isDescendant(this.ResourceType, lft.kYg) && this instanceof kzu) {
                this.iQb = true;
            }
            if (this.iPt != null) {
                float f2;
                if (dux2.isDescendant(this.ResourceType, lft.kYg)) {
                    this.iPt.fr(true);
                    f2 = lft.JJ(this.ResourceType);
                } else if (dux2.isDescendant(this.ResourceType, lft.kXZ)) {
                    this.iPt.fr(true);
                    f2 = lft.JJ(lft.kYQ);
                } else {
                    this.iPt.fr(false);
                    f2 = lft.JJ(this.ResourceType);
                }
                this.iPt.a(this.MessageDelegator, this.GUID, this.Jr(), f2);
                this.iPt.c(this.bwh);
                this.iPt.arm();
            }
        }
    }

    @Override
    public final boolean isServerObject() {
        return false;
    }

    private void bDN() {
        for (aad aad2 : this.iPk) {
            il il2;
            hb hb2 = this.bwh.FF(aad2.UL);
            if (hb2 == null) continue;
            if (aad2.abR) {
                il2 = (glv)this.MessageDelegator.a(7426, this.GUID, this.GUID);
                il2.hsu = aad2.UL;
                this.receiveMessage(il2);
                continue;
            }
            if (hb2.fq() != null && hb2.fq().length != 0) {
                il2 = (jgp)this.MessageDelegator.a(7425, this.GUID, this.GUID);
                ((jgp)il2).jzv = hb2.fq()[hb2.fq().length - 1];
                ((jgp)il2).abQ = 0.0f;
                if (!hb2.isPartial()) {
                    this.iPE = ((jgp)il2).jzv;
                }
                this.receiveMessage(il2);
                continue;
            }
            il2 = (jgp)this.MessageDelegator.a(7425, this.GUID, this.GUID);
            ((jgp)il2).jzv = aad2.UL;
            ((jgp)il2).abQ = aad2.abQ;
            this.receiveMessage(il2);
            if (hb2.isPartial()) continue;
            this.iPE = ((jgp)il2).jzv;
        }
        this.iPk = null;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        Object object;
        jth jth2;
        Object object2;
        if (this.iQb && this.acg != null) {
            if (this.acg instanceof dll) {
                this.iQc = true;
                this.bDO();
            }
            this.iQb = false;
        }
        if (this.iQf != null) {
            assert (this.iQc) : "Is not playerclient!";
            this.Z(sFGameTime);
        }
        if (this.iPt != null) {
            this.iPt.arn();
        }
        if (this.iPn) {
            this.bDQ();
        }
        if (!iPY && this.iPs.sW()) {
            this.iPs.sU();
        }
        super.doTick(sFGameTime);
        assert (this.bwh != null) : "Animation StateList can not be null!";
        assert (this.irM != null) : "Animation TransitionList can not be null!";
        this.CurrentTime = sFGameTime;
        this.bDU();
        if (!this.iPn) {
            this.bDT();
        } else if (this.jE && !this.iPy) {
            if (this.iPw == null) {
                this.bEe();
                this.bEd();
            }
            this.iPy = true;
        }
        if (!this.jE) {
            return;
        }
        if (this.iPj.size() > 0) {
            if (this.isScheduledForRemoval()) {
                dkh.c(3, "SFAnimatedMeshObjectClient", "doTick() ignoring delayed property updates, scheduled for removal");
                this.iPj.clear();
            } else if (this.jE) {
                object2 = this.iPj.iterator();
                while (object2.hasNext()) {
                    this.a(((kes)object2.next()).knI);
                }
                this.iPj.clear();
            } else {
                dkh.c(3, "SFAnimatedMeshObjectClient", "doTick() holding property updates, not assembled");
            }
        }
        if ((object2 = this.iPB.C(this.CurrentTime)) != null) {
            this.c((jth)object2);
        }
        if ((jth2 = this.iPC.C(this.CurrentTime)) != null) {
            this.c(jth2);
        }
        if (this.iPW) {
            Object object3;
            List list = this.iPu.f(sFGameTime);
            if (!list.isEmpty()) {
                object = list.iterator();
                while (object.hasNext()) {
                    object3 = (eyb)object.next();
                    this.a((eyb)object3, this.iPu);
                }
            }
            if (!(object = this.iPv.f(sFGameTime)).isEmpty()) {
                object3 = object.iterator();
                while (object3.hasNext()) {
                    eyb eyb2 = (eyb)object3.next();
                    this.a(eyb2, this.iPv);
                }
            }
        }
        if (this.iPL != 0.0) {
            if (this.iPL < sFGameTime.TotalTime) {
                this.bDS();
                int n2 = this.iPN.nextInt(this.iPM.length);
                object = this.a(this.iPM[n2], 1.0f, null);
                if (this.bX) {
                    dkh.c(0, this.getClass().getSimpleName(), "doTick() : Wanna start new random idle animation at index = " + n2 + ", with Animation StatedID = " + ((jth)object).lW);
                }
                this.iPB.a((jth)object);
            }
        } else if (this.iPI && this.iPr.iQE != null && this.iPr.iQE.fk() == 3) {
            this.bDS();
            this.iPL += 10.0;
        }
        this.bDP();
    }

    private void bDO() {
        if (!this.iQg.isEmpty()) {
            return;
        }
        int n2 = byg.kr(65566);
        Object object2 = new ArrayList<Integer>();
        object2.add(65973);
        this.iQg.put(n2, object2);
        n2 = byg.kr(65539);
        object2 = new ArrayList();
        object2.add(65972);
        this.iQg.put(n2, object2);
        n2 = byg.kr(65582);
        object2 = new ArrayList();
        object2.add(65974);
        this.iQg.put(n2, object2);
        n2 = byg.kr(65597);
        object2 = new ArrayList();
        object2.add(65975);
        this.iQg.put(n2, object2);
        this.iQh = kvs.cgy();
        for (Object object2 : this.iQg.keySet()) {
            this.iQh.add(object2);
        }
        this.iQi = kvs.cgy();
        Set set = kvs.cgA();
        for (List list : this.iQg.values()) {
            for (Integer n3 : list) {
                set.add(byg.kr(n3));
            }
        }
        this.iQi.addAll(set);
    }

    private void bDP() {
        if (this.iPR != null) {
            double d2 = this.iPR.qh();
            if (this.bX) {
                dkh.c(0, this.getClass().getSimpleName(), "doTick() :  Sending TrackBLENDRequest. Pri = " + this.iPR.aEQ() + ", Global StartTime = " + d2);
            }
            if (d2 < this.CurrentTime.TotalTime) {
                if (this.bX) {
                    dkh.c(5, this.getClass().getSimpleName(), "doTick() : Event StartTime is before GameTime! StartTime = " + d2 + ", GameTime TotalTime = " + this.CurrentTime.TotalTime);
                }
                this.iPR.t(this.CurrentTime.TotalTime + 0.01);
            }
            this.MessageDelegator.a(this.iPR);
            this.iPR = null;
        }
        SortedMap sortedMap = kvs.cgG();
        for (int i2 = 0; i2 < this.iPT.length; ++i2) {
            sortedMap.put(this.iPT[i2], i2);
        }
        for (Integer n2 : sortedMap.values()) {
            if (this.iPS[n2] == null) continue;
            this.MessageDelegator.a(this.iPS[n2]);
            if (this.bX) {
                dkh.c(0, this.getClass().getSimpleName(), "doTick() :  Sending TrackRequest for Track Nr [" + n2 + "]");
            }
            this.iPS[n2.intValue()] = null;
        }
    }

    private void bDQ() {
        int n2;
        int n3;
        if (this.iPV.isEmpty()) {
            return;
        }
        if (this.bX) {
            dkh.c(0, this.getClass().getSimpleName(), "simplifyMessageQueue() : Checking [" + this.iPV.size() + "] messages.");
        }
        if (this.iPV.size() > 2 && this.bX) {
            dkh.c(5, this.getClass().getSimpleName(), "simplifyMessageQueue() : omg size!!!");
        }
        int n4 = 0;
        int n5 = 0;
        int n6 = this.iPV.size();
        for (n3 = 0; n3 < n6; ++n3) {
            il il2 = (il)this.iPV.get(n3);
            if (this.bX) {
                dkh.c(0, this.getClass().getSimpleName(), "simplifyMessageQueue() : Found Message = " + il2);
            }
            if (!(il2 instanceof jgp)) continue;
            jgp jgp2 = (jgp)il2;
            int n7 = jgp2.jzv & 0xFFFF;
            hb hb2 = this.bwh.FF(n7);
            if (hb2 == null) {
                this.iPV.set(n3, null);
                continue;
            }
            if (hb2.isPartial()) {
                ++n5;
            } else {
                ++n4;
            }
            int n8 = this.iPV.size();
            for (int i2 = 0; i2 < n8; ++i2) {
                il il3 = (il)this.iPV.get(i2);
                if (!(il3 instanceof glv)) continue;
                glv glv2 = (glv)il3;
                int n9 = glv2.hsu & 0xFFFF;
                if (n9 != n7) continue;
                if (this.bX) {
                    dkh.c(0, this.getClass().getSimpleName(), "simplifyMessageQueue() : Canceling out Start/Stop for State = " + n7);
                }
                this.iPV.set(n3, null);
                this.iPV.set(i2, null);
            }
        }
        if ((n5 > 1 || n4 > 1) && this.bX) {
            dkh.c(0, this.getClass().getSimpleName(), "simplifyMessageQueue() : PartialAnims = " + n5 + ", PrimaryAnims = " + n4);
        }
        n3 = 0;
        n6 = 0;
        boolean bl2 = false;
        for (n2 = this.iPV.size() - 1; n2 >= 0; --n2) {
            il il4 = (il)this.iPV.get(n2);
            int n10 = -1;
            if (il4 instanceof jgp) {
                n10 = ((jgp)il4).jzv;
                hb hb3 = this.bwh.FF(n10);
                if (hb3 == null) {
                    dkh.c(5, this.getClass().getSimpleName(), "simplifyMessageQueue() : State is not mapped: [" + n10 + "]");
                    this.iPV.set(n2, null);
                    continue;
                }
                if (hb3.isPartial()) {
                    if (n6 != 0) {
                        if (this.bX) {
                            dkh.c(0, this.getClass().getSimpleName(), "simplifyMessageQueue() : Removed StartPartialState Message = " + hb3);
                        }
                        this.iPV.set(n2, null);
                        continue;
                    }
                    n6 = 1;
                    continue;
                }
                if (n3 != 0) {
                    if ((hb3.fk() & 0xFFFF) != 299) {
                        this.iPV.set(n2, null);
                        if (!this.bX) continue;
                        dkh.c(0, this.getClass().getSimpleName(), "simplifyMessageQueue() : Removed StartPrimaryState Message = " + hb3 + ", i = " + n2);
                        continue;
                    }
                    if (!this.bX) continue;
                    dkh.c(0, "SFAnimatedMeshObjectClient", "simplifyMessageQueue() Not removing Jump_end anim.. w00t, i = " + n2);
                    continue;
                }
                if ((hb3.fk() & 0xFFFF) != 299) {
                    n3 = 1;
                    continue;
                }
                if (!this.bX) continue;
                dkh.c(0, this.getClass().getSimpleName(), "simplifyMessageQueue() : JUMP END FOR THE WIN!!! MONKEYS!!!! State.getStateID() = " + hb3.fk() + ", SFAnimationStates.jump_end = " + 590123);
                continue;
            }
            if (!(il4 instanceof glv)) continue;
            if (bl2) {
                if (this.bX) {
                    dkh.c(0, this.getClass().getSimpleName(), "simplifyMessageQueue() : Removed StopMessage for " + (((glv)il4).hsu & 0xFFF));
                }
                this.iPV.set(n2, null);
                continue;
            }
            bl2 = true;
        }
        int n11 = this.iPV.size();
        for (n2 = 0; n2 < n11; ++n2) {
            il il5 = (il)this.iPV.get(n2);
            if (this.bX) {
                dkh.c(0, "SFAnimatedMeshObjectClient", "simplifyMessageQueue() Handling msg [" + n2 + "] of [" + n11 + "]");
            }
            if (il5 instanceof jgp) {
                this.b((jgp)il5);
                continue;
            }
            if (!(il5 instanceof glv)) continue;
            this.b((glv)il5);
        }
        this.iPV.clear();
    }

    @Override
    public final void d(SFVector3 sFVector3) {
        if (this.acg == null) {
            dkh.c(5, "SFAnimatedMeshObjectClient", "notifyPhysicsMotionStateUpdated() PhysicalObject is null for meshobject " + this.GUID);
            dkh.c(5, "SFAnimatedMeshObjectClient", "notifyPhysicsMotionStateUpdated() " + this.toString());
            return;
        }
        this.acg.d(sFVector3);
    }

    @Override
    public final void d(mq mq2) {
        if (this.acg == null) {
            dkh.c(5, "SFAnimatedMeshObjectClient", "notifyPhysicsMovementUpdated() PhysicalObject is null for meshobject " + this.GUID);
            dkh.c(5, "SFAnimatedMeshObjectClient", "notifyPhysicsMovementUpdated() " + this.toString());
            return;
        }
        this.acg.a(mq2);
    }

    @Override
    public final void a(azt azt2) {
        if (this.acg == null) {
            dkh.c(5, "SFAnimatedMeshObjectClient", "notifyPhysicsStateUpdated() PhysicalObject is null for meshobject " + this.GUID);
            dkh.c(5, "SFAnimatedMeshObjectClient", "notifyPhysicsStateUpdated() " + this.toString());
            return;
        }
        this.acg.a(azt2);
    }

    @Override
    public final void c(SFVector3 sFVector3, jei jei2) {
        assert (sFVector3 != null);
        assert (jei2 != null);
        this.Position = sFVector3;
        this.Rotation = jei2;
        if (this.acg != null) {
            this.acg.a(this.getPosition(), this.getRotation());
        }
    }

    @Override
    protected final void nX() {
        assert (this.GUID != null);
        assert (this.ckF == null);
        this.ckF = this.GUID;
        switch (this.ckE) {
            case FIRST_PERSON_HANDS: {
                this.NY();
                break;
            }
            case MESH_FOR_GROUNDED_MONSTER: 
            case MESH_FOR_LOCAL_CREATURE: 
            case MESH_FOR_MOUNT: 
            case MESH_FOR_PLAYER: 
            case MESH_FOR_WILDLIFE: 
            case GENERIC_ANIMATED_MESH: 
            case MESH_FOR_AQUATIC_MONSTER: 
            case MESH_FOR_FLYING_MONSTER: 
            case MESH_FOR_VENDOR: {
                this.bDR();
                break;
            }
            default: {
                dkh.c(5, "SFAnimatedMeshObjectClient", "assembleMeshObject() Unhandled meshtype found: " + (Object)((Object)this.ckE));
                return;
            }
        }
    }

    @Override
    protected void nY() {
        this.jE = true;
        switch (this.ckE) {
            case FIRST_PERSON_HANDS: 
            case MESH_FOR_VENDOR: {
                if (!hip.iep) break;
                this.Sp = new ksm(this);
                this.Sp.setGUID(this.MessageDelegator.DT());
                this.Sp.oc(true);
                this.MessageDelegator.a(this.Sp);
                this.Sp.Rw();
                break;
            }
            case GENERIC_ANIMATED_MESH: {
                this.Sp = new ksm(this);
                this.Sp.setGUID(this.MessageDelegator.DT());
                this.Sp.oc(true);
                this.MessageDelegator.a(this.Sp);
                this.Sp.Rw();
                break;
            }
            default: {
                dkh.c(5, "SFAnimatedMeshObjectClient", "configureMeshObject() Invalid meshtype provided: " + (Object)((Object)this.ckE));
                return;
            }
        }
    }

    private void NY() {
        assert (this.GUID != null);
        adf adf2 = (adf)this.MessageDelegator.eh(1);
        adf2.dh(1);
        if (this.ckF == null) {
            adf2.di(128);
        } else {
            adf2.di(64);
            adf2.c(this.ckF);
        }
        adf2.i(this.GUID);
        adf2.bt(this.FileName);
        adf2.aH(true);
        adf2.bD("");
        adf2.bC("");
        adf2.setPosition(this.Position);
        adf2.setRotation(this.Rotation);
        adf2.setObjectType(this.ResourceType);
        if (this.bX) {
            dkh.c(0, "SFAnimatedMeshObjectClient", "assembleResource() Sending ResourceAssembleRequest for object " + this.GUID + " EngineGUID=" + this.ckF);
            dkh.c(0, "SFAnimatedMeshObjectClient", "assembleResource() FileName='" + adf2.sg() + "'");
        }
        this.MessageDelegator.a(adf2);
    }

    private void bDR() {
        adf adf2 = (adf)this.MessageDelegator.eh(1);
        adf2.dh(1);
        adf2.di(4);
        adf2.c(this.ckF);
        adf2.i(this.GUID);
        adf2.bt(this.FileName);
        adf2.aH(true);
        adf2.bD("");
        adf2.bC("");
        adf2.setPosition(this.Position);
        adf2.setRotation(this.Rotation);
        adf2.setObjectType(this.ResourceType);
        if (this.bX) {
            dkh.c(0, "SFAnimatedMeshObjectClient", "assembleResourceAndFirstTimeMove() Sending ResourceAssembleRequest for object " + this.GUID + " EngineGUID=" + this.ckF);
            dkh.c(0, "SFAnimatedMeshObjectClient", "assembleResourceAndFirstTimeMove() FileName='" + adf2.sg() + "'");
            dkh.c(0, "SFAnimatedMeshObjectClient", "assembleResourceAndFirstTimeMove() Position=" + this.Position + " Rotation=" + this.Rotation);
        }
        this.MessageDelegator.a(adf2);
    }

    private void bDS() {
        this.iPL = this.MessageDelegator.yx().TotalTime + this.iPN.nextDouble() * 4.0 + 12.0;
    }

    private void bDT() {
        if (this.iPm > 0) {
            --this.iPm;
        } else {
            if (hip.iep) {
                this.bEf();
                this.lY(true);
            }
            this.bDV();
            this.iPn = true;
        }
    }

    private void bDU() {
        if (this.iPz.isEmpty()) {
            return;
        }
        Iterator iterator = this.iPz.iterator();
        while (iterator.hasNext()) {
            azn azn2 = (azn)iterator.next();
            if (!(this.CurrentTime.TotalTime > azn2.brB)) continue;
            iterator.remove();
        }
    }

    private void bDV() {
        int n2 = 0;
        hb hb2 = this.bwh.FF(this.iPE);
        if (hb2 == null) {
            hb2 = new hb();
            hb2.ae(3);
            hb2.setSetName(iPx);
        }
        this.iPr.iQE = hb2;
        this.iPr.iQG = this.CurrentTime.TotalTime;
        fyc fyc2 = null;
        this.iPo = new cmy();
        this.iPo.em(5);
        this.iPo.el(4);
        fyc2 = new fyc();
        fyc2.dI(hb2.getSetName());
        fyc2.U(2);
        fyc2.o(true);
        fyc2.W(0);
        fyc2.g(0.0);
        fyc2.B(1.0f);
        fyc2.C(1.0f);
        this.iPo.a(fyc2);
        n2 = 1559;
        this.b(fyc2, n2);
        fyc2 = new fyc();
        fyc2.U(1);
        fyc2.o(true);
        fyc2.W(2);
        fyc2.g(0.0);
        fyc2.B(1.0f);
        fyc2.C(1.0f);
        fyc2.dI(iPx);
        this.iPo.b(fyc2);
        n2 = 23;
        this.b(fyc2, n2);
        if (this.bwh == null) {
            this.bwh = new jny();
            this.bwh.setName("DEFAULT NAME FOR ANIMATION");
            this.bwh.aL("DEFAULT FILENAME FOR ANIMATION");
            this.bwh.e(hb2);
        }
        this.lV(true);
        this.lV(false);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        int n2 = sFMessageBase.caC();
        switch (n2) {
            case 7430: {
                this.a((gfd)sFMessageBase);
                break;
            }
            case 7425: {
                if (iPi) {
                    int n3 = ((jgp)sFMessageBase).jzv & 0xFFFF;
                    dkh.c(0, "SFAnimatedMeshObjectClient", "receiveMessage() : Got StartMsg:  [" + this.FileName + "], StateName = " + byg.ku(n3) + ", AnimationID=" + n3 + ", Duration  =" + ((jgp)sFMessageBase).abQ + " GUID = " + this.GUID);
                }
                this.iPV.add((jgp)sFMessageBase);
                this.bA(((jgp)sFMessageBase).jzv, n2);
                break;
            }
            case 13059: {
                this.b((ecw)sFMessageBase);
                break;
            }
            case 7426: {
                if (iPi) {
                    int n4 = ((glv)sFMessageBase).hsu & 0xFFFF;
                    dkh.c(0, "SFAnimatedMeshObjectClient", "receiveMessage() : Got StopAnimMsg:  [" + this.FileName + "] AnimationID=" + n4 + " StateName = " + byg.ku(n4) + " GUID = " + this.GUID);
                }
                this.iPV.add((glv)sFMessageBase);
                this.bA(((glv)sFMessageBase).hsu, n2);
                break;
            }
            case 7427: {
                assert (false) : "SFANIMATION_CONTROL_SETUP_MESSAGE in Invalid!";
                break;
            }
            case 7428: {
                this.a((ezb)sFMessageBase);
                break;
            }
            case 7429: {
                this.a((jjd)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(gfd gfd2) {
        if (gfd2.hhR < 0) {
            dkh.c(5, "SFAnimatedMeshObjectClient", "handleAnimationSubsetMeshChangeMessage() SubsetID is invalid.");
            return;
        }
        if (gfd2.hhT == null) {
            dkh.c(5, "SFAnimatedMeshObjectClient", "handleAnimationSubsetMeshChangeMessage() NewMeshName is null.");
            return;
        }
        if (!this.isReadyToRun()) {
            this.p(gfd2);
            return;
        }
        this.G(gfd2.hhR, gfd2.hhT);
    }

    private void G(int n2, String string) {
        assert (this.isReadyToRun());
        assert (this.ckF != null);
        assert (n2 >= 0);
        assert (string != null);
        lbw lbw2 = (lbw)this.MessageDelegator.ef(3591);
        lbw2.mP(true);
        lbw2.i(this.GUID);
        lbw2.c(this.ckF);
        lbw2.IO(1);
        lbw2.dK(n2);
        lbw2.rq(string);
        lbw2.oz(true);
        lbw2.mP(true);
        this.MessageDelegator.a(lbw2);
    }

    private void a(jjd jjd2) {
        switch (jjd2.bRN()) {
            case 2: {
                this.irM.b(jjd2.bRM());
                break;
            }
            case 4: {
                this.irM.c(jjd2.bRM());
                break;
            }
            case 8: {
                dkh.c(4, "spenefett.gamelogic.framework.object.worldobject.SFAnimatedMeshObjectClient", "handleAnimationTransitionModifyMessage() : Removing all Transitions for Animation " + this.GUID);
                this.irM.bFz();
                break;
            }
            default: {
                dkh.c(5, "spenefett.gamelogic.framework.object.worldobject.SFAnimatedMeshObjectClient", "handleAnimationTransitionModifyMessage() : Unhandled SFAnimationTransitionModifyMessage type [" + jjd2.bRN() + "]");
            }
        }
    }

    private void a(ezb ezb2) {
        if (ezb2.dM() == 65536) {
            this.bDW();
            return;
        }
        if (ezb2.dM() != 32768) {
            int n2;
            fyc fyc2 = null;
            List list = this.iPo.ahG();
            int n3 = list.size();
            for (n2 = 0; n2 < n3 && (fyc2 = (fyc)list.get(n2)).dN() != ezb2.dN(); ++n2) {
                fyc2 = null;
            }
            if (fyc2 != null) {
                n2 = ezb2.dM();
                if ((n2 & 1) != 0) {
                    fyc2.U(ezb2.dL());
                }
                if ((n2 & 0x10) != 0) {
                    fyc2.o(ezb2.dO());
                }
                if ((n2 & 8) != 0) {
                    fyc2.g(ezb2.dR());
                }
                if ((n2 & 2) != 0) {
                    fyc2.B(ezb2.dP());
                }
                if ((n2 & 4) != 0) {
                    fyc2.C(ezb2.dQ());
                }
                if ((n2 & 0x400) != 0) {
                    fyc2.dI(ezb2.getSetName());
                }
                fyc2.dI(iPx);
                this.b(fyc2, ezb2.dM());
            } else {
                dkh.c(5, "spenefett.gamelogic.framework.object.worldobject.SFAnimatedMeshObjectClient", "handleAnimationTrackMessage() : Found no track with TrackNumber[" + ezb2.dN() + "]");
            }
        }
    }

    private void bDW() {
        fyc fyc2 = null;
        List list = this.iPo.ahG();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            fyc2 = (fyc)list.get(i2);
            fyc2.g(0.0);
            this.b(fyc2, 8);
            if (!this.bX) continue;
            dkh.c(0, this.getClass().getSimpleName(), "Sending SFAnimationTrackRequest. NewTrackPosition = " + fyc2.dR());
        }
        this.bEd();
    }

    private void b(glv glv2) {
        this.Cg(glv2.hsu);
    }

    private void b(jgp jgp2) {
        hb hb2;
        int n2 = jgp2.jzv & 0xFFFF;
        if (this.iPI && n2 == 3) {
            this.bDS();
        } else {
            this.iPL = 0.0;
        }
        if (this.bX) {
            dkh.c(0, "SFAnimatedMeshObjectClient", "handleAnimationStartMessage()  [" + this.FileName + "] AnimationID=" + n2 + " StateName = " + byg.ku(n2) + ", AnimDuration  =" + jgp2.abQ + " GUID = " + this.GUID);
        }
        if ((hb2 = this.bwh.FF(n2)) == null) {
            String string = byg.ku(n2);
            dkh.c(5, this.getClass().getSimpleName(), "createAnimationStateController() : State With ID [" + byg.kr(n2) + "] and name [" + string + "] is null for animation [" + this.ObjectDescriptionFilename + "], with supertype = " + n2);
            return;
        }
        if (hip.bqE()) {
            String string = " ( " + this.jF + " ) " + byg.ku(jgp2.jzv);
            azl azl2 = new azl(string, 2.0);
            azl2.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(azl2);
        }
        float f2 = 1.0f;
        float f3 = jgp2.abQ;
        if (f3 > 0.0f) {
            if (f3 == 1.0f) {
                dkh.c(0, this.getClass().getSimpleName(), "handleAnimationStartMessage() : HEH");
            }
            f2 = hb2.fl() / f3;
            if (this.bX) {
                dkh.c(0, this.getClass().getSimpleName(), "handleAnimationStartMessage() : New Speed is: " + f2 + ", Length = " + f3);
            }
        }
        hb2.af(jgp2.jzv);
        jth jth2 = this.a(n2, f2, hb2);
        if (jth2 == null) {
            String string = "Could not create AnimationStateManipulator.";
            dkh.c(5, this.getClass().getSimpleName(), "handleAnimationStartMessage2() : " + string);
            return;
        }
        int[] nArray = hb2.fq();
        if (nArray != null && nArray.length > 0) {
            jth jth3;
            jth jth4 = null;
            if (hb2.isLooping()) {
                if (this.bX) {
                    dkh.c(0, this.getClass().getSimpleName(), "handleAnimationStartMessage() : Looping chained states *not implemented*. Looping last Animation in chain.");
                }
            } else {
                jth4 = this.a(this.iPr.iQE.fk(), 1.0f, this.iPr.iQE);
                jth4.amM = true;
            }
            this.iPB.b(jth2);
            this.c(jth2);
            this.iPB.amp();
            if (this.bX) {
                dkh.c(0, this.getClass().getSimpleName(), "handleAnimationStartMessage() : Found [" + nArray.length + "] states");
            }
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                if (this.bX) {
                    dkh.c(0, this.getClass().getSimpleName(), "handleAnimationStartMessage() : Adding ChainedState [" + byg.ku(nArray[i2]) + "]");
                }
                jth jth5 = this.a(nArray[i2], f2, null);
                jth5.amM = true;
                jth jth6 = null;
                jth6 = jth5.jQh == SFAnimationStateManipulator$AnimStateTypes.PARTIAL ? this.iPC.a(jth5, this.CurrentTime, this.iPr, this.bwh, this.irM) : this.iPB.a(jth5, this.CurrentTime, this.iPr, this.bwh, this.irM);
                if (jth6 == null) continue;
                dkh.c(5, this.getClass().getSimpleName(), "handleAnimationStartMessage() : Chained State [" + jth5 + "] was returned from queue!");
            }
            if (jth4 != null && (jth3 = this.iPB.a(jth4, this.MessageDelegator.yx(), this.iPr, this.bwh, this.irM)) != null) {
                dkh.c(5, this.getClass().getSimpleName(), "handleAnimationStartMessage() : Wtf.. got EndChainedState back!");
                assert (false);
            }
            return;
        }
        if (jth2.jQh != SFAnimationStateManipulator$AnimStateTypes.PARTIAL) {
            this.iPB.b(jth2);
            this.iPB.amp();
        }
        if (!(this.iPr.iQE == null || this.iPr.iQE.isLooping() || hb2.isPartial() || this.iPB.getQueueLength() >= 4 || this.iPr.iQE.fs())) {
            if (this.Cj(this.iPr.iQE.fk())) {
                if (this.bX) {
                    String string = byg.ku(n2);
                    String string2 = byg.ku(this.iPr.iQE.fk());
                }
                this.c(jth2);
            } else {
                Object object;
                if (this.bX) {
                    object = byg.ku(n2);
                    dkh.c(0, this.getClass().getSimpleName(), "handleAnimationStartMessage() : Queuing state With ID [" + byg.kr(n2) + "] and name [" + (String)object + "], StateController = " + jth2);
                }
                if ((object = this.iPB.a(jth2, this.MessageDelegator.yx(), this.iPr, this.bwh, this.irM)) != null) {
                    if (this.bX) {
                        dkh.c(3, this.getClass().getSimpleName(), "handleAnimationStartMessage() : State for Queue was returned! Playing now!");
                    }
                    this.c(jth2);
                }
            }
        } else {
            this.c(jth2);
        }
    }

    private void c(jth jth2) {
        Object object;
        Object object2;
        if (this.bX) {
            dkh.c(0, "SFAnimatedMeshObjectClient", "startAnimation() \n----------- *START* animation fiddling for Tick [" + this.CurrentTime.TickCount + "]--------GUID " + this.GUID + " --");
        }
        int n2 = jth2.lW;
        if (!this.iPn) {
            String string = byg.ku(n2);
            this.iPE = n2;
            dkh.c(4, "SFAnimatedMeshObjectClient", "startAnimation() Trying to Set new AnimationState [" + string + "] before AnimationObject has been setup!");
            return;
        }
        hb hb2 = this.bwh.FF(n2);
        if (hb2 == null) {
            String string = byg.ku(n2);
            dkh.c(5, "SFAnimatedMeshObjectClient", "startAnimation() State With ID [" + byg.kr(n2) + "] and name [" + string + "] is null for animation [" + this.ObjectDescriptionFilename + "], with supertype = " + n2);
            assert (false);
            return;
        }
        if (this.bX) {
            object2 = jth2.SetName;
            dkh.c(2, "SFAnimatedMeshObjectClient", "startAnimation() : [" + this.FileName + "] Controller ID = " + (jth2.lW & 0xFFFF) + ", State = " + byg.ku(jth2.lW) + ", Type = " + (Object)((Object)jth2.jQh) + "\n" + " StateController SetName  = " + (String)object2 + " ### \n" + " NewAnimation SetName     = " + hb2.getSetName() + "\n" + " CurrentStatus SetName    = " + this.iPr.iQE.getSetName() + "\n" + " CurrentMainTrack SetNane = " + ((fyc)this.iPo.ahG().get(0)).Lv());
            object = hb2.fq();
            if (!(((String)object2).equals(hb2.getSetName()) || object != null && ((Object)object).length != 0 || jth2.jQh == SFAnimationStateManipulator$AnimStateTypes.PARTIAL)) {
                dkh.c(4, this.getClass().getSimpleName(), "startAnimation() : ### ### ## #*-  Unequal Sets!  -*# ## ### ###");
            }
        }
        if (this.iPr.iQE == null) {
            object2 = "CurrentAnimationState is null! Something is seriously wrong.";
            dkh.c(5, "SFAnimatedMeshObjectClient", "startAnimation() " + (String)object2);
            assert (false) : object2;
            return;
        }
        if (this.iQc) {
            this.iQf = this.Ci(n2) ? new lay(this.CurrentTime.TotalTime, 10.0, 5.0) : null;
        }
        if (hb2.fv()) {
            if (jth2.jQh != SFAnimationStateManipulator$AnimStateTypes.COPY_PRIMARY_DISCARD_PARTIAL) {
                this.iPQ = jth2.lW;
                if (this.bX) {
                    dkh.c(3, "SFAnimatedMeshObjectClient", "startAnimation() New Fallback State = " + byg.ku(this.iPQ));
                }
            } else if (this.bX) {
                dkh.c(3, "SFAnimatedMeshObjectClient", "startAnimation() Keeping Fallback State = " + byg.ku(this.iPQ));
            }
        }
        if (this.bX) {
            dkh.c(0, "SFAnimatedMeshObjectClient", "startAnimation() CurrentStateID = " + this.iPr.iQE.fk() + ", StateController.StateID = " + jth2.lW);
        }
        if (this.iPr.iQE.fk() == (jth2.lW & 0xFFFF) && this.bX) {
            dkh.c(0, "SFAnimatedMeshObjectClient", "startAnimation() Same ANIM! StateController = " + jth2);
            dkh.c(0, "SFAnimatedMeshObjectClient", "startAnimation() ------------------------------------------");
        }
        if (jth2.jQh == SFAnimationStateManipulator$AnimStateTypes.PARTIAL) {
            this.iPC.amp();
        }
        object2 = this.d(jth2);
        if (!(jth2.jQj || jth2.amM && !jth2.me)) {
            this.a(jth2, (float)((hsb)object2).axw());
        }
        if (jth2.jQh != SFAnimationStateManipulator$AnimStateTypes.COPY_PRIMARY_DISCARD_PARTIAL && !this.iPz.isEmpty()) {
            this.bDX();
        }
        if (!this.iPz.isEmpty()) {
            this.iPz.clear();
        }
        if (jth2.jQh != SFAnimationStateManipulator$AnimStateTypes.COPY_PRIMARY_DISCARD_PARTIAL) {
            Object object3;
            object = null;
            object = hb2.isPartial() ? this.iPv : this.iPu;
            if (jth2.jQh == SFAnimationStateManipulator$AnimStateTypes.NEW_PRIMARY_DISCARD_PARTIAL) {
                this.a(this.iPv);
            }
            this.a((rz)object);
            List list = hb2.ft();
            if (this.iPW && list != null && !list.isEmpty() && jth2.Speed != 0.0f) {
                ((rz)object).mW();
                for (Object object4 : list) {
                    SFGameTime sFGameTime = this.MessageDelegator.yx();
                    if (this.bX) {
                        dkh.c(0, this.getClass().getSimpleName(), "startAnimation() : Playing Effect for [" + this.FileName + "], @time [" + sFGameTime.TotalTime + "], ID =" + object4);
                    }
                    object3 = new eyb((eyb)object4);
                    ((eyb)object3).setStartTime((float)(sFGameTime.TotalTime + (double)((eyb)object3).getStartTime()));
                    ((rz)object).b((eyb)object3);
                }
            }
            if (hip.iep && !jth2.me) {
                Object object4;
                String string = this.Cf(jth2.lW);
                object4 = new DecimalFormat("##");
                ((DecimalFormat)object4).setMinimumIntegerDigits(2);
                int n3 = 1;
                object3 = ((NumberFormat)object4).format(n3);
                String string2 = (String)string + (String)object3;
                if (lut.sm(string2)) {
                    dkh.c(0, "SFAnimatedMeshObjectClient", "startAnimation() AudioEffect Exists for state =" + byg.ku(jth2.lW) + ", Stop@Pos = " + jth2.me);
                    eyb eyb2 = new eyb();
                    eyb2.rV(lut.Q(string2));
                    this.a(eyb2, (rz)object);
                }
            }
        } else {
            this.a(this.iPv);
        }
        this.a((hsb)object2, jth2);
        if (this.bX) {
            dkh.c(0, ".", "\n----------- *END* animation fiddling for Tick [" + this.CurrentTime.TickCount + "]-------------------------------------------------------------------------");
        }
    }

    private String Cf(int n2) {
        String string = this.dX().toLowerCase();
        int n3 = string.lastIndexOf(".");
        string = string.substring(0, n3);
        String string2 = byg.ku(n2);
        String string3 = "se_animaudio:" + string + ":" + string2 + ":";
        return string3;
    }

    private void a(jth jth2, float f2) {
        int n2;
        jth jth3 = null;
        boolean bl2 = true;
        double d2 = 0.0;
        if (jth2.Speed != 0.0f) {
            d2 = jth2.Length - f2 * 2.0f;
        }
        if (d2 < 0.0) {
            d2 = 0.0;
        }
        if (this.bX) {
            dkh.c(0, this.getClass().getSimpleName(), "stopNonLoopingAnimation() : Length = " + d2 + ". Orig Length = " + jth2.Length + ", TransDur = " + f2);
        }
        if (jth2.me) {
            jth3 = this.a(jth2.lW, 1.0f, null);
            jth3.jQh = jth2.jQh == SFAnimationStateManipulator$AnimStateTypes.PARTIAL ? SFAnimationStateManipulator$AnimStateTypes.PARTIAL : SFAnimationStateManipulator$AnimStateTypes.PRIMARY;
            if (this.bX) {
                dkh.c(0, this.getClass().getSimpleName(), "stopNonLoopingAnimation() : Calculating Stop position and stopcontroller delay!");
            }
            jth3.Speed = 0.0f;
            d2 = jth2.jQk / jth2.iQI;
            jth3.lW = jth2.lW;
            jth3.jQj = true;
            bl2 = false;
            jth2.me = false;
        } else if (jth2.jQh == SFAnimationStateManipulator$AnimStateTypes.PRIMARY || jth2.jQh == SFAnimationStateManipulator$AnimStateTypes.NEW_PRIMARY_DISCARD_PARTIAL) {
            n2 = this.iPQ;
            bl2 = false;
            if (this.bX) {
                dkh.c(1, this.getClass().getSimpleName(), "stopNonLoopingAnimation() : CurrentState (" + byg.ku(this.iPr.iQE.fk()) + ") is not looping, so setting FallBackstate = " + byg.ku(this.iPQ));
            }
            if ((jth3 = this.a(n2, 1.0f, null)) != null) {
                jth3.jQh = SFAnimationStateManipulator$AnimStateTypes.PRIMARY;
            }
        } else if (jth2.jQh == SFAnimationStateManipulator$AnimStateTypes.PARTIAL && (jth3 = this.a(this.iPr.iQE.fk(), 1.0f, null)) != null) {
            jth3.jQh = SFAnimationStateManipulator$AnimStateTypes.COPY_PRIMARY_DISCARD_PARTIAL;
            jth3.lW = this.iPQ;
            if (this.bX) {
                dkh.c(0, "SFAnimatedMeshObjectClient", "stopNonLoopingAnimation() Stopping Partial. StateID form fallbackstate. = " + jth3.lW);
            }
        }
        if (jth3 == null) {
            if (jth2.jQh != SFAnimationStateManipulator$AnimStateTypes.COPY_PRIMARY_DISCARD_PARTIAL) assert (false) : "StateController is null and WRONG Type. WTF";
            n2 = this.iPr.iQE.fk();
            if (!this.iPr.iQE.isLooping()) {
                if (this.bX) {
                    dkh.c(5, this.getClass().getSimpleName(), "stopNonLoopingAnimation() : ******   *******   *****");
                    dkh.c(5, this.getClass().getSimpleName(), "stopNonLoopingAnimation() : *******   *******   ****");
                    dkh.c(5, this.getClass().getSimpleName(), "stopNonLoopingAnimation() :  *******   *******   ***");
                    dkh.c(5, this.getClass().getSimpleName(), "stopNonLoopingAnimation() :   *******   *******   **");
                    dkh.c(5, this.getClass().getSimpleName(), "stopNonLoopingAnimation() :    *******   *******   *");
                    dkh.c(5, this.getClass().getSimpleName(), "stopNonLoopingAnimation() : *   *******   *******   ");
                    dkh.c(5, this.getClass().getSimpleName(), "stopNonLoopingAnimation() : **   *******   *******  ");
                    dkh.c(5, this.getClass().getSimpleName(), "stopNonLoopingAnimation() : ***   *******   ******* ");
                    dkh.c(1, this.getClass().getSimpleName(), "stopNonLoopingAnimation() : CurrentState (" + byg.ku(this.iPr.iQE.fk()) + ") is not looping, so setting FallBackstate = " + byg.ku(this.iPQ));
                }
                n2 = this.iPQ;
            }
            jth3 = this.a(n2, 1.0f, null);
            jth3.jQh = SFAnimationStateManipulator$AnimStateTypes.PRIMARY;
        }
        jth3.jQi = this.CurrentTime.TotalTime + d2;
        jth3.amM = true;
        if (bl2) {
            jth3.me = false;
        }
        String string = byg.ku(jth3.lW);
        if (this.bX) {
            dkh.c(0, this.getClass().getSimpleName(), "stopNonLoopingAnimation() : StopControll for What! -> AnimState = " + string + ", MeshObject = " + this.jF + ".");
        }
        if (jth2.jQh == SFAnimationStateManipulator$AnimStateTypes.PARTIAL) {
            if (this.bX) {
                dkh.c(0, this.getClass().getSimpleName(), "stopNonLoopingAnimation() : Adding STOP State to Partial Queue: " + jth3);
            }
            this.iPC.amp();
            this.iPC.a(jth3);
        } else {
            if (this.bX) {
                dkh.c(0, this.getClass().getSimpleName(), "stopNonLoopingAnimation() : Adding STOP State to Primary Queue: " + jth3);
            }
            this.iPB.a(jth3);
        }
        if (this.bX) {
            dkh.c(0, "SFAnimatedMeshObjectClient", "stopNonLoopingAnimation() NON-looping State, so sent STOP message with StateID [" + byg.ku(jth3.lW) + "] from currentstate. CurrentTime = " + this.CurrentTime.TotalTime + ", AnimLength = " + jth2.Length + ", Type = " + (Object)((Object)jth3.jQh));
        }
    }

    private hsb d(jth jth2) {
        if (this.bX) {
            dkh.c(0, this.getClass().getSimpleName(), "getAnimationTransition() : Getting DEFAULT Transition!");
        }
        hsb hsb2 = hsb.buv();
        float f2 = jth2.Speed;
        if (f2 == 0.0f) {
            if (this.bX) {
                dkh.c(0, this.getClass().getSimpleName(), "getAnimationTransition() : OMG -> AnimationDuration was 0");
            }
            f2 = 1.0f;
        }
        float f3 = iPP;
        if (jth2.jQh == SFAnimationStateManipulator$AnimStateTypes.PRIMARY && this.iPr.iQE != null && !this.iPr.iQE.isPartial()) {
            f3 = iPO;
        }
        if (this.iQa == this.ResourceType) {
            f3 = 0.2f;
        }
        float f4 = jth2.Length;
        float f5 = jth2.Length * f3;
        float f6 = f4 - f5;
        if (f5 > 1.0f) {
            if (this.bX) {
                dkh.c(0, this.getClass().getSimpleName(), "getAnimationTransition() : TransitionDuration Too Large ( " + f5 + " ). Correcting!");
            }
            f5 = jth2.Length / 5.0f;
        }
        if (f5 < 0.05f) {
            if (this.bX) {
                dkh.c(0, this.getClass().getSimpleName(), "getAnimationTransition() : TransitionDuration Too Small ( " + f5 + " ). Correcting!");
            }
            f5 = 0.05f;
        }
        hsb2.ai(f5);
        if (this.bX) {
            dkh.c(0, "SFAnimatedMeshObjectClient", "getAnimationTransition() AnimDur= " + f4 + ", AnimDur-Trans=" + f6 + " , TransitionDur = " + f5);
        }
        return hsb2;
    }

    private jth a(int n2, float f2, hb hb2) {
        int n3 = n2 & 0xFFFF;
        if (hb2 == null && (hb2 = this.bwh.FF(n3)) == null) {
            String string = byg.ku(n3);
            dkh.c(5, this.getClass().getSimpleName(), "createAnimationStateController() : State With ID [" + byg.kr(n3) + "] and name [" + string + "] is null for animation [" + this.ObjectDescriptionFilename + "], with supertype = " + n2);
            return null;
        }
        jth jth2 = new jth();
        if (hb2.isPartial()) {
            jth2.jQh = SFAnimationStateManipulator$AnimStateTypes.PARTIAL;
        } else if (hb2.fn()) {
            jth2.jQh = SFAnimationStateManipulator$AnimStateTypes.NEW_PRIMARY_DISCARD_PARTIAL;
            if (this.bX) {
                dkh.c(0, "SFAnimatedMeshObjectClient", "createAnimationStateController() REMOVE PARTIAL! %%%%%%%%% \u00ef\u00bf\u00bd\u00ef\u00bf\u00bd\u00ef\u00bf\u00bd\u00ef\u00bf\u00bd\u00ef\u00bf\u00bd\u00ef\u00bf\u00bd\u00ef\u00bf\u00bd ######## !!!!!! \\\\\\\\ # ********");
            }
        } else {
            jth2.jQh = SFAnimationStateManipulator$AnimStateTypes.PRIMARY;
        }
        jth2.amM = hb2.isLooping();
        jth2.Speed = f2 * hb2.dP();
        jth2.lW = n3;
        jth2.SetName = this.d(hb2);
        jth2.mb = hb2.fp();
        jth2.jQk = hb2.fl() * hb2.fr();
        jth2.me = hb2.fs();
        jth2.Length = jth2.Speed == 0.0f ? 0.0f : hb2.fl() / jth2.Speed;
        jth2.iQI = f2;
        if (this.bX) {
            dkh.c(0, "SFAnimatedMeshObjectClient", "createAnimationStateController() Created StateController: " + jth2);
        }
        return jth2;
    }

    private void a(hsb hsb2, jth jth2) {
        List list = this.iPo.ahG();
        List list2 = this.iPo.ahH();
        assert (hsb2 != null) : "Null transition!";
        assert (jth2 != null) : "StateController is null.";
        assert (jth2.jQh != null) : "StateController.AnimStateType is null.";
        assert (list2.size() == 2) : "TheCurrentNonActiveTracks is not  2. NOT SUPPORTED!";
        assert (list.size() == 2) : "TheCurrentActiveTracks is not 2. NOT SUPPORTED!";
        fyc fyc2 = (fyc)list2.get(0);
        fyc fyc3 = (fyc)list2.get(1);
        fyc fyc4 = (fyc)list.get(0);
        fyc fyc5 = (fyc)list.get(1);
        float f2 = 0.0f;
        if (jth2.me) {
            f2 = jth2.jQk;
        }
        int n2 = 1554;
        boolean bl2 = byg.kv(jth2.lW);
        this.lW(bl2);
        switch (jth2.jQh) {
            case PARTIAL: 
            case COPY_PRIMARY_DISCARD_PARTIAL: {
                if (this.bX) {
                    dkh.c(0, this.getClass().getSimpleName(), "changeActiveAnimation() : MainTrack, copy OLD Primary. StateControllerType = " + (Object)((Object)jth2.jQh));
                }
                hb hb2 = this.iPr.iQE;
                if (!fyc4.Lv().equals(hb2.getSetName())) {
                    dkh.c(4, this.getClass().getSimpleName(), "changeActiveAnimation() : Prmary Track and State sets are not the same! TrackSet = " + fyc4.Lv() + ", StateSet = " + hb2.getSetName());
                }
                fyc2.dI(hb2.getSetName());
                fyc2.B(fyc4.dP());
                fyc2.ag(fyc4.fp());
                fyc2.uR(fyc4.dN());
                if (this.iPX) {
                    n2 |= 0x100;
                }
                this.b(fyc2, n2);
                break;
            }
            case PRIMARY: 
            case NEW_PRIMARY_DISCARD_PARTIAL: {
                if (this.bX) {
                    dkh.c(0, "SFAnimatedMeshObjectClient", "changeActiveAnimation() Setting new Primary Animation = " + jth2.SetName);
                }
                fyc2.g(f2);
                fyc2.dI(jth2.SetName);
                fyc2.B(jth2.Speed);
                if (fyc2.Lv().equals(this.iPr.iQE.getSetName()) && !jth2.me && jth2.amM) {
                    if (this.bX) {
                        dkh.c(0, "SFAnimatedMeshObjectClient", "changeActiveAnimation() Same anim.. relative Track!");
                    }
                    if (this.iPX) {
                        n2 |= 0x100;
                    }
                } else {
                    n2 |= 8;
                }
                this.b(fyc2, n2);
                this.iPr.iQE = this.bwh.FF(jth2.lW);
                this.iPr.iQG = this.CurrentTime.TotalTime;
                this.iPr.iQI = jth2.iQI;
                break;
            }
            default: {
                assert (false) : "Case not covered!";
                break;
            }
        }
        this.nu(fyc2.Lv());
        n2 = 1558;
        switch (jth2.jQh) {
            case COPY_PRIMARY_DISCARD_PARTIAL: 
            case NEW_PRIMARY_DISCARD_PARTIAL: {
                fyc3.o(false);
                if (this.bX) {
                    dkh.c(0, this.getClass().getSimpleName(), "changeActiveAnimation() : DISABLING Track [" + fyc3.dN() + "] @ " + this.CurrentTime);
                }
                this.b(fyc3, 16);
                this.a(hsb2, jth2.jQi);
                return;
            }
            case PRIMARY: {
                if (!fyc5.dO()) {
                    fyc3.o(false);
                    if (this.bX) {
                        dkh.c(0, this.getClass().getSimpleName(), "changeActiveAnimation() : DISABLING(2) Track [" + fyc3.dN() + "] @ " + this.CurrentTime);
                    }
                    this.b(fyc3, 16);
                    this.a(hsb2, jth2.jQi);
                    return;
                }
                if (this.bX) {
                    dkh.c(0, this.getClass().getSimpleName(), "changeActiveAnimation() : Copy old Partial track values.");
                }
                fyc3.uR(fyc5.dN());
                fyc3.dI(fyc5.Lv());
                fyc3.ag(fyc5.fp());
                fyc3.B(fyc5.dP());
                fyc3.o(true);
                if (this.iPX) {
                    n2 |= 0x100;
                }
                this.b(fyc3, n2);
                if (!this.bX) break;
                dkh.c(0, this.getClass().getSimpleName(), "changeActiveAnimation() : <>Keeping ExtraTrack Nr with SetName = " + fyc3.Lv() + "");
                break;
            }
            case PARTIAL: {
                if (this.bX) {
                    dkh.c(0, this.getClass().getSimpleName(), "changeActiveAnimation() : Setting new Partial AnimationSet = " + jth2.SetName);
                }
                n2 |= 8;
                fyc3.g(0.0);
                fyc3.dI(jth2.SetName);
                fyc3.B(jth2.Speed);
                fyc3.ag(jth2.mb);
                fyc3.o(true);
                if (this.bX) {
                    dkh.c(0, this.getClass().getSimpleName(), "changeActiveAnimation() : PartialTrack: Pure Partial");
                }
                this.b(fyc3, n2);
                this.iPr.iQF = this.bwh.FF(jth2.lW);
                this.iPr.iQH = this.CurrentTime.TotalTime;
                this.iPr.iQI = jth2.iQI;
                break;
            }
            default: {
                assert (false) : "Case not covered!";
                break;
            }
        }
        fyc5.o(false);
        this.a(hsb2, jth2.jQi);
    }

    private void a(hsb hsb2, double d2) {
        if (hsb2 != null) {
            double d3 = hsb2.axw();
            if (this.iPo.ahI()) {
                this.iPo.dF(0.0f);
                this.iPo.eC(false);
            } else {
                this.iPo.dF(1.0f);
                this.iPo.eC(true);
            }
            if (this.bX) {
                dkh.c(0, this.getClass().getSimpleName(), "doTrackPriorityBlend() : HightPri is active [" + this.iPo.ahI() + "], " + "NewGLobalWeighting is [" + this.iPo.ahK() + "] + AbsDelayTime = " + d2);
            }
            double d4 = 0.0;
            if (d2 != 0.0 && (d4 = d2 - this.CurrentTime.TotalTime - d3) < 0.0) {
                d4 = 0.0;
            }
            this.a(hsb2, this.iPo.ahK(), d4);
        } else assert (false) : "no transition!";
    }

    private String d(hb hb2) {
        String string = hb2.getSetName();
        if (!this.iPF) {
            return string;
        }
        List list = hb2.fo();
        if (list == null || list.isEmpty()) {
            return string;
        }
        int n2 = (int)(this.iPN.nextFloat() * (float)(list.size() + 1));
        if (n2 < list.size()) {
            string = (String)list.get(n2);
        }
        if (this.bX) {
            dkh.c(0, this.getClass().getSimpleName(), "getRandomAlternativeSet() : RanIndex = " + n2);
        }
        return string;
    }

    private void bDX() {
        emv emv2 = (emv)this.MessageDelegator.ef(3078);
        emv2.mP(true);
        emv2.i(this.GUID);
        emv2.c(this.GUID);
        emv2.qP(emv.fsA);
        emv2.t(this.CurrentTime.TotalTime);
        this.MessageDelegator.a(emv2);
        if (this.bX) {
            dkh.c(0, "SFAnimatedMeshObjectClient.removeActiveEvents()", "Removing Active Event. List has size = " + this.iPz.size() + ", ReqGUID = " + emv2.getGUID() + "\n\n");
        }
    }

    private void lV(boolean bl2) {
        fyc fyc2 = new fyc();
        fyc2.o(false);
        fyc2.g(0.0);
        fyc2.B(1.0f);
        fyc2.C(1.0f);
        fyc2.dI(iPx);
        int n2 = 0;
        n2 = bl2 ? 1 : 2;
        if (((fyc)this.iPo.ahH().get(0)).dL() == n2) {
            fyc2.U(2);
            fyc2.W(1);
            this.iPo.a(fyc2);
        } else {
            fyc2.U(1);
            fyc2.W(3);
            this.iPo.b(fyc2);
        }
        if (this.bX) {
            dkh.c(0, "SFAnimatedMeshObjectClient", "addExtraTrack() ### Adding Extra Track. New CurrentNonActiveTracks size= " + this.iPo.ahH().size() + ", TrackNr =" + fyc2.dN() + ", Pri=" + fyc2.dL());
        }
        int n3 = 16;
        this.b(fyc2, n3);
        n3 = 3;
        this.b(fyc2, n3);
    }

    private void Cg(int n2) {
        if (this.bX) {
            dkh.c(3, this.getClass().getSimpleName(), "stopSecondaryAnimation() : Stoping Animation ID = " + (n2 & 0xFFFF));
        }
        hb hb2 = this.iPr.iQE;
        hb hb3 = this.iPr.iQF;
        if (hb3 != null && (hb3.fk() & 0xFFFF) == (n2 & 0xFFFF)) {
            jth jth2 = this.iPB.C(this.CurrentTime);
            if (jth2 != null) {
                if (this.bX) {
                    dkh.c(0, this.getClass().getSimpleName(), "stopSecondaryAnimation() : Found pending Animation to use as StopAnim: " + jth2);
                }
                jth2.jQh = SFAnimationStateManipulator$AnimStateTypes.NEW_PRIMARY_DISCARD_PARTIAL;
                jth2.jQi = this.CurrentTime.TotalTime;
                this.iPB.a(jth2);
                return;
            }
            this.iPC.amp();
            if (this.bX) {
                dkh.c(0, this.getClass().getSimpleName(), "stopSecondaryAnimation() : Stopping PartialState = " + n2);
            }
            jth jth3 = this.a(this.iPr.iQE.fk(), 1.0f, null);
            jth3.jQi = this.CurrentTime.TotalTime;
            jth3.jQh = SFAnimationStateManipulator$AnimStateTypes.COPY_PRIMARY_DISCARD_PARTIAL;
            this.iPB.a(jth3);
        } else if ((hb2.fk() & 0xFFFF) == (n2 & 0xFFFF)) {
            if (this.bX) {
                dkh.c(0, this.getClass().getSimpleName(), "stopSecondaryAnimation() : Stopping Primary state (" + (n2 & 0xFFFF) + ") and going to FallbackState = " + (this.iPQ & 0xFFFF));
            }
            jth jth4 = this.a(this.iPQ, 1.0f, null);
            jth4.jQi = this.CurrentTime.TotalTime;
            jth4.jQh = SFAnimationStateManipulator$AnimStateTypes.PRIMARY;
            this.iPB.b(jth4);
            this.iPB.amp();
            this.iPC.amp();
            this.iPB.a(jth4);
        } else {
            dkh.c(4, this.getClass().getSimpleName(), "stopSecondaryAnimation() : AnimationID = " + n2 + ", Could not be stopped. Is neither current Primary or Partial state.");
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        int n2 = sFResponseBase.azW();
        switch (n2) {
            case 5121: {
                this.a((hui)sFResponseBase);
                break;
            }
            case 5122: {
                this.a((jey)sFResponseBase);
                break;
            }
            case 5123: {
                this.a((fl)sFResponseBase);
                break;
            }
            case 5124: {
                this.a((cpq)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void a(fl fl2) {
        double d2;
        emv emv2 = (emv)this.iPA.remove(fl2.gJ());
        if (emv2 != null && this.CurrentTime.TotalTime < (d2 = emv2.qh() + emv2.getDuration())) {
            azn azn2 = new azn(this, fl2.dJ(), d2, emv2.qh());
            this.iPz.add(azn2);
        }
        if (fl2.getResult() != 0) {
            String string = "EventResponse ERROR Result! Result = " + fl2.getResult();
            dkh.c(5, "SFAnimatedMeshObjectClient.handleAnimationTrackEventResponse()", string);
            assert (false) : string;
        }
    }

    private void a(hui hui2) {
        double[] dArray = hui2.bxq();
        int[] nArray = hui2.bxs();
        String[] stringArray = hui2.bxr();
        bfq bfq2 = null;
        for (int i2 = 0; i2 < hui2.bxp(); ++i2) {
            bfq2 = new bfq();
            bfq2.hq(i2);
            bfq2.dI(stringArray[i2]);
            bfq2.setDuration(dArray[i2]);
            bfq2.hr(nArray[i2]);
            this.iPp.b(bfq2);
        }
        List list = this.iPs.sX();
        for (cuh cuh2 : list) {
            if (this.iPp.ds(cuh2.Lv()) == null) assert (false) : "Animation Set: " + cuh2.Lv() + " does not exist!";
        }
        if (this.bX) {
            dkh.c(0, "spenefett.gamelogic.framework.object.worldobject.SFAnimatedMeshObjectClient", "handleAnimationSetInfoResponse() :  %%%%%%% %%%%% %%%% Got SetInfoRespose. NrOfSets=" + hui2.bxp());
        }
        if (hip.iep) {
            for (int i3 = 0; i3 < stringArray.length; ++i3) {
                this.nt(stringArray[i3]);
            }
        }
    }

    private void a(jey jey2) {
        String[] stringArray = jey2.aiK();
        if (stringArray != null) {
            if (this.dSO == null) {
                this.dSO = stringArray;
            } else {
                int n2;
                for (int i2 = 0; i2 < stringArray.length; ++i2) {
                }
                String[] stringArray2 = new String[stringArray.length + this.dSO.length];
                for (n2 = 0; n2 < this.dSO.length; ++n2) {
                    stringArray2[n2] = this.dSO[n2];
                }
                for (n2 = 0; n2 < stringArray.length; ++n2) {
                    stringArray2[this.dSO.length + n2] = stringArray[n2];
                }
                this.dSO = stringArray2;
            }
        }
    }

    private void a(cpq cpq2) {
        String[] stringArray;
        if (this.bX) {
            dkh.c(0, "SFAnimatedMeshObjectClient", "handleAnimationFramInfoResponse() TickNr[" + this.CurrentTime.TickCount + "], Got SFAnimationFrameInfoResponse.SFResult [" + cpq2.getResult() + ", NrOfFrames=" + cpq2.aiK().length);
        }
        if ((stringArray = cpq2.aiK()) != null) {
            if (this.iPl == null) {
                this.iPl = kvs.cgz();
            }
            this.iPl.put(cpq2.getSetName(), cpq2.aiK());
            if (this.bX) {
                dkh.c(0, this.getClass().getSimpleName(), "handleAnimationSetFrameInfoResponse() : Got Response for Set: " + cpq2.getSetName());
                for (int i2 = 0; i2 < stringArray.length; ++i2) {
                    System.out.print("FrameName: " + stringArray[i2] + ", ");
                }
                System.out.println();
            }
        }
    }

    public int zc() {
        return 4;
    }

    public int zd() {
        return 5;
    }

    public String[] aiK() {
        return this.dSO;
    }

    public List bDY() {
        return this.irM.bFA();
    }

    public ijv bDZ() {
        return this.irM;
    }

    public void a(ijv ijv2) {
        this.irM = ijv2;
    }

    public jny bEa() {
        return this.bwh;
    }

    public void d(jny jny2) {
        this.bwh = jny2;
    }

    public cmy bEb() {
        return this.iPo;
    }

    public bbo bEc() {
        return this.iPp;
    }

    @Override
    protected void b(enm enm2) {
        switch (enm2.tj) {
            case 5: {
                this.B(((cho)enm2).Value);
                break;
            }
            case 6: {
                if (this.isScheduledForRemoval()) {
                    dkh.c(3, "SFAnimatedMeshObjectClient", "handlePropertyUpdate() not dispatching update, scheduled for removal");
                    break;
                }
                this.iPj.add((kes)enm2);
                break;
            }
            default: {
                super.b(enm2);
            }
        }
    }

    protected final void a(aad[] aadArray) {
        jgp jgp2 = null;
        for (aad aad2 : aadArray) {
            if (this.bX) {
                dkh.c(0, "SFAnimatedMeshObjectClient", "handleAnimationData() AnimationState updated for " + this.GUID);
                dkh.c(0, "SFAnimatedMeshObjectClient", "handleAnimationData() " + aad2);
            }
            if (this.Initialized) {
                if (aad2.abR) {
                    if (this.bX) {
                        dkh.c(0, this.getClass().getSimpleName(), "handleAnimationData() : Is StopMsg for State = " + (aad2.UL & 0xFFFF) + ", StateName = " + byg.ku(aad2.UL));
                    }
                    glv glv2 = (glv)this.MessageDelegator.a(7426, this.GUID, this.GUID);
                    glv2.hsu = aad2.UL;
                    this.receiveMessage(glv2);
                    continue;
                }
                jgp2 = (jgp)this.MessageDelegator.a(7425, this.GUID, this.GUID);
                jgp2.jzv = aad2.UL;
                jgp2.abQ = aad2.abQ;
                this.receiveMessage(jgp2);
                continue;
            }
            this.iPk.add(aad2);
        }
    }

    @Override
    public void cleanUp() {
        this.a(this.iPu);
        this.a(this.iPv);
        if (this.iPw != null) {
            kxf kxf2 = (kxf)this.MessageDelegator.ef(3073);
            kxf2.mP(true);
            kxf2.It(128);
            kxf2.mw(this.iPw);
            kxf2.c(this.GUID);
            kxf2.i(this.GUID);
            kxf2.bQ(this.CurrentTime.TotalTime);
            kxf2.setActive(false);
            this.MessageDelegator.a(kxf2);
            this.iPw = null;
        } else {
            dkh.c(5, this.getClass().getSimpleName(), "Could not remove AutoTimer. GlobalTimerGUID is null!");
        }
        if (this.iPs != null) {
            this.iPs.cleanUp();
            this.iPs = null;
        }
        if (this.Sp != null) {
            this.MessageDelegator.bv(this.Sp.getGUID());
        }
        if (this.iPt != null) {
            this.iPt.clear();
        }
        this.iPZ.clear();
        super.cleanUp();
    }

    private void a(hsb hsb2, float f2, double d2) {
        if (hip.bqy()) {
            return;
        }
        if (d2 != 0.0 && this.bX) {
            dkh.c(0, this.getClass().getSimpleName(), "sendTrackBlendRequest() : ");
        }
        if (hsb2 != null) {
            double d3 = this.CurrentTime.TotalTime + hsb2.axx() + d2;
            if (this.bX) {
                dkh.c(0, this.getClass().getSimpleName(), "sendTrackBlendRequest() : Animation StartTime = " + d3 + ", TransDelay = " + hsb2.axx() + ", ExtraDelay = " + d2);
            }
            emv emv2 = (emv)this.MessageDelegator.ef(3078);
            emv2.mP(true);
            emv2.qP(emv.fsC);
            emv2.qO(hsb2.axv());
            emv2.setDuration(hsb2.axw());
            emv2.t(this.CurrentTime.TotalTime + hsb2.axx() + d2);
            emv2.ar(hsb2.axy());
            emv2.qQ(0);
            emv2.c(this.GUID);
            emv2.i(this.GUID);
            emv2.fH(f2);
            this.iPR = emv2;
            if (this.bX) {
                dkh.c(0, this.getClass().getSimpleName(), "sendTrackBlendRequest() : Sendt new TrackEventRequest.ReqType [" + emv2.aEL() + "], " + "TransType [" + emv2.aEK() + "], " + "Duration [" + emv2.getDuration() + "], " + "CurrentTime [" + this.CurrentTime.TotalTime + "], " + "GlobalStartTime [" + emv2.qh() + "], " + "LocalTime [" + emv2.aEO() + "], " + "TrackNr [" + emv2.aEM() + "], " + "GlobalWeight [" + emv2.aEQ() + "]");
            }
            if (emv2.aEL() != emv.fsA || emv2.aEL() != emv.fsB || emv2.aEL() != emv.fsz) {
                this.iPA.put(emv2.getGUID(), emv2);
            }
        } else {
            String string = "Could not send TrackEventRequest! TransitionData is null!";
            assert (false) : string;
            dkh.c(5, this.getClass().getSimpleName(), string);
        }
    }

    private void b(fyc fyc2, int n2) {
        fn fn2 = (fn)this.MessageDelegator.ef(3076);
        fn2.mP(true);
        fn2.V(n2);
        fn2.c(this.GUID);
        fn2.i(this.GUID);
        fn2.mP(true);
        fn2.U(fyc2.dL());
        fn2.Y(fyc2.fp());
        fn2.D(fyc2.dT());
        fn2.setSetName(fyc2.Lv().toLowerCase());
        fn2.o(fyc2.dO());
        fn2.W(fyc2.dN());
        fn2.X(fyc2.aYF());
        fn2.g(fyc2.dR());
        fn2.B(fyc2.dP());
        fn2.C(fyc2.dQ());
        if (this.iPS[fyc2.dN()] != null && this.bX) {
            dkh.c(5, this.getClass().getSimpleName(), "sendTrackRequest() : Number of Track Requests More than 1 -> " + fyc2.dN());
        }
        this.iPS[fyc2.dN()] = fn2;
        this.iPT[fyc2.dN()] = this.iPU++;
        assert (fn2.getSetName() != null) : "AnimationSetName is null!!!";
        assert (!fn2.getSetName().equals("")) : "AnimationSetName is null!!!";
        if (this.bX) {
            dkh.c(0, "", "Sending TrackRequest. TrackNr[" + fn2.dN() + "], " + "RequestType[" + fn2.dM() + "], " + "SetName[" + fn2.getSetName() + "], " + "Weighting [" + fn2.dQ() + "], " + "Pri [" + fn2.dL() + "], " + "Speed [" + fn2.dP() + "], " + "Enabled [" + fn2.dO() + "], Multiplier [" + fn2.dT() + "], " + "RelativeTrackNr [" + fn2.dS() + "], " + ", Position [" + fn2.dR() + "]");
        }
    }

    private void lW(boolean bl2) {
        fam fam2 = (fam)this.MessageDelegator.ef(3081);
        fam2.sn(bl2 ? 16 : 32);
        fam2.awP = false;
        fam2.jse = false;
        fam2.c(this.GUID);
        fam2.i(this.GUID);
        this.MessageDelegator.a(fam2);
    }

    private void bEd() {
        hbg hbg2 = (hbg)this.MessageDelegator.ef(3077);
        hbg2.mP(true);
        hbg2.yC(hbg.hRr);
        hbg2.aK(this.CurrentTime.TotalTime);
        hbg2.c(this.GUID);
        hbg2.i(this.GUID);
        hbg2.em(0);
        hbg2.el(0);
        this.MessageDelegator.a(hbg2);
        if (this.bX) {
            dkh.c(0, this.getClass().getSimpleName(), "Sending SFAnimationControlSetupRequest. GlobalTime=" + this.CurrentTime.TotalTime);
        }
    }

    private void bEe() {
        this.iPw = this.MessageDelegator.DT();
        kxf kxf2 = (kxf)this.MessageDelegator.ef(3073);
        kxf2.It(16);
        kxf2.mw(this.iPw);
        kxf2.c(this.GUID);
        kxf2.i(this.GUID);
        kxf2.bQ(this.CurrentTime.TotalTime);
        kxf2.setActive(true);
        kxf2.mP(true);
        this.MessageDelegator.a(kxf2);
        if (this.bX) {
            dkh.c(0, this.getClass().getSimpleName(), "Sending SFAnimationTimerRequest. GlobalTime=" + this.CurrentTime.TotalTime);
        }
    }

    private void lX(boolean bl2) {
        if (this.iPw != null) {
            kxf kxf2 = (kxf)this.MessageDelegator.ef(3073);
            kxf2.It(64);
            kxf2.mw(this.iPw);
            kxf2.c(this.GUID);
            kxf2.i(this.GUID);
            kxf2.bQ(this.CurrentTime.TotalTime);
            kxf2.mP(true);
            kxf2.setActive(bl2);
        }
    }

    private void bEf() {
        amk amk2 = (amk)this.MessageDelegator.ef(3074);
        amk2.mP(true);
        amk2.c(this.GUID);
        amk2.i(this.GUID);
        this.MessageDelegator.a(amk2);
    }

    private void nt(String string) {
        hpn hpn2 = (hpn)this.MessageDelegator.ef(3082);
        hpn2.mP(true);
        hpn2.c(this.GUID);
        hpn2.i(this.GUID);
        hpn2.setSetName(string.toLowerCase());
        this.MessageDelegator.a(hpn2);
    }

    private void lY(boolean bl2) {
        hes hes2 = (hes)this.MessageDelegator.ef(3075);
        hes2.mP(true);
        hes2.i(this.GUID);
        hes2.c(this.GUID);
        hes2.lf(bl2);
        this.MessageDelegator.a(hes2);
        if (this.bX) {
            dkh.c(0, "SFAnimatedMeshObjectClient.sendAnimationFrameInfoRequest()", "Sending TickNr[" + this.CurrentTime.TickCount + "], ");
        }
    }

    private void bEg() {
        if (this.iPs == null) {
            this.iPs = new acx();
        }
        this.iPs.c(this);
        this.iPs.setMessageDelegator(this.MessageDelegator);
        this.iPs.aP(this.GUID);
    }

    private void nu(String string) {
        if (!iPY) {
            return;
        }
        if (this.iPs != null) {
            boolean bl2 = this.iPs.bA(string = string.toLowerCase());
            if (bl2) {
                // empty if block
            }
            this.lX(!bl2);
        }
    }

    public void c(acx acx2) {
        if (this.iPs == null) {
            this.iPs = acx2;
        } else if (!hip.iep) {
            String string = "Cannot set DistanceTimerManager if it already has been set!";
            assert (false) : string;
            dkh.c(5, "SFAnimatedMeshObjectClient.setDistanceTimerManager()", string);
        } else {
            this.iPs.cleanUp();
            this.iPs = acx2;
        }
    }

    public acx bEh() {
        return this.iPs;
    }

    public void lZ(boolean bl2) {
        this.iPG = bl2;
        if (this.Initialized) {
            this.q(byg.ku(196820), true);
        }
    }

    private void q(String string, boolean bl2) {
        assert (this.Initialized);
        if (string == null || string.trim().equals("")) {
            dkh.c(5, "SFAnimatedMeshObjectClient", "setAnimationSetOverrideActive() AnimationSetName is invalid.");
            return;
        }
        if (!this.iPG) {
            return;
        }
        fam fam2 = (fam)this.MessageDelegator.ef(3081);
        fam2.mP(true);
        fam2.i(this.GUID);
        fam2.c(this.GUID);
        if (bl2) {
            fam2.sn(9);
            fam2.at(0.5);
        } else {
            fam2.sn(2);
        }
        fam2.dI(string);
        this.MessageDelegator.a(fam2);
    }

    public void bn(double d2) {
        assert (this.Initialized);
        if (!this.iPG) {
            return;
        }
        this.iPH = (float)(d2 *= 0.99);
        fam fam2 = (fam)this.MessageDelegator.ef(3081);
        fam2.mP(true);
        fam2.i(this.GUID);
        fam2.c(this.GUID);
        fam2.sn(8);
        fam2.at(d2);
        this.MessageDelegator.a(fam2);
    }

    public final iyb bEi() {
        return this.iPq;
    }

    public final void a(iyb iyb2) {
        this.iPq = iyb2;
    }

    public final Map bEj() {
        return this.iPl;
    }

    @Override
    public bdf Jw() {
        bdf bdf2 = pj.a(this.ckE);
        this.a(bdf2);
        return bdf2;
    }

    @Override
    protected void a(bdf bdf2) {
        super.a(bdf2);
        igg igg2 = (igg)bdf2;
        igg2.jF = this.jF;
        if (this.dSO != null) {
            igg2.dSO = (String[])this.dSO.clone();
        }
        igg2.iPl = null;
        try {
            if (this.iPo != null) {
                igg2.iPo = (cmy)this.iPo.clone();
            }
            if (this.iPp != null) {
                igg2.iPp = (bbo)this.iPp.clone();
            }
            if (this.irM != null) {
                igg2.irM = (ijv)this.irM.clone();
            }
            if (this.iPq != null) {
                igg2.iPq = (iyb)this.iPq.clone();
            }
            if (this.bwh != null) {
                igg2.bwh = (jny)this.bwh.clone();
            }
            if (this.iPr != null) {
                igg2.iPr = (igo)this.iPr.clone();
            }
            if (this.iPs != null) {
                igg2.iPs = (acx)this.iPs.clone();
            }
            if (this.iPt != null) {
                igg2.iPt = (dmi)this.iPt.clone();
            }
        }
        catch (CloneNotSupportedException cloneNotSupportedException) {
            dkh.c(5, "SFAnimatedMeshObjectClient", "copyValues() Could not copy values for '" + this.jF + "'");
            dkh.log("SFAnimatedMeshObjectClient", cloneNotSupportedException);
        }
        igg2.iPG = this.iPG;
        igg2.iPF = this.iPF;
    }

    public String getMeshXML() {
        return this.jF;
    }

    public igo bEk() {
        return this.iPr;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFAnimatedMeshObjectClient: GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" AnimationFileName='");
        stringBuilder.append(this.jF);
        stringBuilder.append("' Position=");
        stringBuilder.append(this.Position);
        return stringBuilder.toString();
    }

    public void a(boolean bl2, SFAnimatedMeshObjectClient$RandomAnimationTypes sFAnimatedMeshObjectClient$RandomAnimationTypes) {
        switch (sFAnimatedMeshObjectClient$RandomAnimationTypes) {
            case RANDOM_IDLES: {
                this.iPM = byg.doM;
                break;
            }
            case RANDOM_ACTION: {
                this.iPM = byg.doN;
                break;
            }
            case RANDOM_ATTACK: {
                this.iPM = byg.doO;
                break;
            }
            case RANDOM_RIDER: {
                this.iPM = byg.doP;
                break;
            }
            case RANDOM_DEATH: {
                this.iPM = byg.doR;
                break;
            }
            case RANDOM_MOUNT: {
                this.iPM = byg.doQ;
            }
        }
        this.iPI = bl2;
    }

    private void a(eyb eyb2, rz rz2) {
        int n2 = eyb2.aKq();
        SFVector3 sFVector3 = new SFVector3(this.Position);
        if (n2 <= 0) {
            dkh.c(5, this.getClass().getSimpleName(), "sendStartEffectMessage() : EffectType is invalid!");
            assert (false);
            return;
        }
        assert (bvd.cZb != null) : "SFComponentGUIDs.SpecialEffectManagerClientGUID is null!";
        SFGUID sFGUID = bvd.cZb;
        if (this.bX) {
            dkh.c(0, this.getClass().getSimpleName(), "sendStartEffectMessage() : Adding specialeffect '" + lut.N(n2) + "'");
            dkh.c(0, this.getClass().getSimpleName(), "sendStartEffectMessage() : Adding specialeffect '" + lut.N(n2) + "'");
            dkh.c(0, this.getClass().getSimpleName(), "sendStartEffectMessage() : Adding specialeffect '" + lut.N(n2) + "'");
            dkh.c(0, this.getClass().getSimpleName(), "sendStartEffectMessage() : ToGUID = " + sFGUID);
            dkh.c(0, this.getClass().getSimpleName(), "sendStartEffectMessage() : TargetObjectGUID = " + this.GUID);
        }
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.getGUID(), bvd.cZb);
        gmp2.setSpecialEffectType(n2);
        gmp2.setSourceObjectGUID(null);
        gmp2.setTargetObjectGUID(this.getGUID());
        gmp2.setTargetPosition(this.getPosition());
        gmp2.fL(this.MessageDelegator.bk(bvd.cZb));
        this.MessageDelegator.w(gmp2);
        rz2.a(new hrn(n2, gmp2.kl));
    }

    private void b(ecw ecw2) {
        assert (false);
        dkh.c(0, this.getClass().getSimpleName(), "handleSpecialEffectGUIDMessage() : Got SpecialEffectGUID = " + ecw2.kl);
    }

    private void a(rz rz2) {
        List list = rz2.mX();
        if (list.isEmpty()) {
            return;
        }
        for (hrn hrn2 : list) {
            SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)hsj.bvN().get(hrn2.fHH);
            if (sFSpecialEffect == null || sFSpecialEffect.getDuration() != -2.0) {
                if (!this.bX) continue;
                dkh.c(0, "SFAnimatedMeshObjectClient", "stopCurrentEffects() Infinite effect!");
                continue;
            }
            SFGUID sFGUID = null;
            sFGUID = bvd.cZb != null ? bvd.cZb : bvd.cZc;
            cvu cvu2 = (cvu)this.MessageDelegator.a(13058, this.GUID, sFGUID);
            cvu2.kl = hrn2.abu;
            cvu2.eer = 1;
            this.MessageDelegator.w(cvu2);
        }
        list.clear();
    }

    public float bEl() {
        return this.iPH;
    }

    public void hU(float f2) {
        this.iPH = f2;
    }

    public boolean bEm() {
        return this.iPG;
    }

    public boolean bEn() {
        return this.iPX;
    }

    public void ma(boolean bl2) {
        this.iPX = bl2;
    }

    public void Ch(int n2) {
        assert (n2 != 0);
        if (this.bX) {
            dkh.c(0, this.getClass().getSimpleName(), "setFallbackState() : Setting fallback state: " + byg.ku(n2));
        }
        this.iPQ = n2;
    }

    private void Z(SFGameTime sFGameTime) {
        if (this.iQf == null || !this.iQf.bs(sFGameTime.TotalTime)) {
            return;
        }
        if (this.acg == null) {
            return;
        }
        this.iQf.bt(sFGameTime.TotalTime);
        int n2 = this.iPr.iQE.fk();
        List list = (List)this.iQg.get(n2);
        if (list == null || list.isEmpty()) {
            String string = byg.ku(n2);
            return;
        }
        int n3 = -1;
        n3 = list.size() == 1 ? ((Integer)list.get(0)).intValue() : ((Integer)list.get(this.iPN.nextInt(list.size()))).intValue();
        eyq eyq2 = (eyq)this.MessageDelegator.a(16643, this.GUID, this.acg.getGUID());
        eyq2.UL = n3;
        this.MessageDelegator.w(eyq2);
    }

    private boolean Ci(int n2) {
        if (this.iQh == null) {
            return false;
        }
        return this.iQh.contains(n2);
    }

    private boolean Cj(int n2) {
        if (this.iQi == null) {
            return false;
        }
        return this.iQi.contains(n2);
    }
}

