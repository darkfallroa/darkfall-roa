// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.internalmessage.SFAIInternalMessage$SFAIInternalMessageTypes;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget$SFAISoundModifier;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget$SFAITargetPriority;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget$SFAITargetType;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget$SFAIWeaponWieldedType;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class kfz
extends esw
implements ike,
Comparable {
    public static final float kpN = 300.0f;
    public static final float kpO = 700.0f;
    public static final float kpP = 1000.0f;
    private static final int kpQ = nc.k(352, 2);
    private static final int kpR = nc.k(384, 2);
    private static final int kpS = nc.k(400, 2);
    private int kS;
    private boolean kpT;
    private int[] kpU;
    private boolean hpq;
    private float kpV;
    private float kpW = 0.5f;
    private boolean kpX;
    private lof[] kpY;
    private int[] kpZ;
    private float kqa;
    private String bhj;
    private final int kqb;
    private float Ld;
    private float aLo;
    private float kqc;
    private final float kqd;
    private final float kqe;
    private boolean kqf;
    private boolean kqg;
    private SFGUID kqh;
    private boolean kqi;
    private SFGUID gr;
    private float aLr;
    private float aLs;
    private float kqj;
    private igg kqk;
    private final SFGUID bp;
    private boolean kql;
    private final SFVector3 gmX = new SFVector3();
    private double dHm;
    private boolean kqm;
    private boolean kqn;
    private final SFVector3 Position = new SFVector3();
    private final SFVector2 kqo = new SFVector2();
    private final SFAIMonsterTarget$SFAITargetPriority kqp;
    private SFGUID kT;
    private String bhi;
    private final int ResourceType;
    private final jei Rotation = new jei();
    private SFGUID gq;
    private SFAIMonsterTarget$SFAISoundModifier kqq = SFAIMonsterTarget$SFAISoundModifier.NORMAL;
    private float aLp;
    private float aLq;
    private float kqr;
    private final SFAIMonsterTarget$SFAITargetType kqs;
    private eal kqt;
    private final kew kqu = new kew(this, 15);
    private SFAIMonsterTarget$SFAIWeaponWieldedType kqv = SFAIMonsterTarget$SFAIWeaponWieldedType.NONE;
    private SFGUID bcr;
    private boolean kqw;
    private double kqx;
    private float UR;
    private float kqy;
    private float kqz;
    private String DisplayName;
    private boolean kqA;

    public float bZx() {
        return this.UR;
    }

    public String getDisplayName() {
        return this.DisplayName;
    }

    public kfz(eal eal2, SFGUID sFGUID, SFVector3 sFVector3, int n2, SFAIMonsterTarget$SFAITargetType sFAIMonsterTarget$SFAITargetType, SFAIMonsterTarget$SFAITargetPriority sFAIMonsterTarget$SFAITargetPriority) {
        assert (sFGUID != null);
        this.kqt = eal2;
        this.bp = sFGUID;
        this.ResourceType = n2;
        this.kqb = hsj.bvJ().ph(hsj.bvJ().ph(this.ResourceType));
        this.Position.copyFrom(sFVector3);
        this.kqm = false;
        this.kqs = sFAIMonsterTarget$SFAITargetType;
        this.kqp = sFAIMonsterTarget$SFAITargetPriority;
        this.kqx = 0.0;
        this.kqn = false;
        switch (this.kqs) {
            case ARTILLERY: 
            case MONSTER: 
            case MOUNT: 
            case SHIP: 
            case SPAWN: 
            case VEHICLE_WAR: 
            case VEHICLE_FUN: 
            case WILDLIFE: {
                this.kT = bvd.dO(this.bp);
                break;
            }
            case PLAYER: {
                this.cak();
                this.kT = bvd.k(this.bp, bvd.jE(this.bp.getObjectSpaceGUID()));
                break;
            }
            default: {
                assert (false) : "Unrecognised Type " + (Object)((Object)this.kqs);
                break;
            }
        }
        if (hip.bqA()) {
            this.kT = new SFGUID(3, this.kT.getObjectSpaceGUID(), this.kT.getObjectGUID());
        }
        this.kqd = lft.JK(n2);
        this.kqe = lft.JJ(n2);
    }

    public boolean bZy() {
        return this.hpq;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.kqk = null;
        this.kqt = null;
        this.bcr = null;
        this.kqh = null;
        this.gq = null;
        this.gr = null;
        this.kT = null;
        if (this.kpY != null) {
            for (int i2 = 0; i2 < this.kpY.length; ++i2) {
                this.kpY[i2] = null;
            }
        }
        this.kpY = null;
    }

    public int u(kfz kfz2) {
        if (this.equals(kfz2)) {
            return 0;
        }
        return this.GUID.compareTo(kfz2.GUID);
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
        kfz kfz2 = (kfz)object;
        return !(this.bp == null ? kfz2.bp != null : !this.bp.equals(kfz2.bp));
    }

    public int getAlignment() {
        return this.kS;
    }

    public float bZz() {
        return this.kpV;
    }

    public float bZA() {
        return this.kpW;
    }

    public lof[] bZB() {
        return this.kpY;
    }

    public float bZC() {
        return this.kqa;
    }

    public String bZD() {
        return this.bhj;
    }

    public float Fi() {
        return this.Ld;
    }

    public float bZE() {
        return this.aLo;
    }

    public float bZF() {
        return this.kqc;
    }

    public float bZG() {
        return this.kpX ? this.kqd * 0.5f : this.kqd;
    }

    public float bZH() {
        return this.kpX ? this.kqe * 0.5f : this.kqe;
    }

    public float bZI() {
        return this.aLr;
    }

    public float bZJ() {
        return this.aLs;
    }

    public float bZK() {
        return this.kqj;
    }

    public SFGUID cp() {
        return this.bp;
    }

    public float bZL() {
        if (this.bbg()) {
            return this.kqq.getNoiseModifierValue();
        }
        return 1.0f;
    }

    public SFVector3 bZM() {
        return this.gmX;
    }

    public SFGUID DI() {
        return this.gr;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public SFVector2 bZN() {
        return this.kqo;
    }

    public int getPriority() {
        if (this.KO() && !this.kqn) {
            return SFAIMonsterTarget$SFAITargetPriority.LOW.getPriorityValue();
        }
        return this.kqp.getPriorityValue();
    }

    public SFGUID yc() {
        return this.kT;
    }

    public String aRk() {
        return this.bhi;
    }

    public int br() {
        return this.ResourceType;
    }

    public jei getRotation() {
        return this.Rotation;
    }

    public SFGUID bZO() {
        return this.gq;
    }

    public float bZP() {
        return this.aLp;
    }

    public float bZQ() {
        return this.aLq;
    }

    public float bZR() {
        return this.kqr;
    }

    public SFVector3 getVelocity() {
        if (this.kqt == null) {
            return SFVector3.ZERO;
        }
        if (this.kqt.ayN() == null) {
            return SFVector3.ZERO;
        }
        return this.kqu.bF(this.kqt.ayN().TotalTime);
    }

    @Override
    public void initialize() {
        super.initialize();
        iuv iuv2 = (iuv)this.MessageDelegator.a(11044, this.GUID, bvd.cUN);
        iuv2.bp = this.bp;
        this.MessageDelegator.w(iuv2);
        ado ado2 = (ado)this.MessageDelegator.ef(3354);
        ado2.ada = this.GUID;
        ado2.aki = 1;
        ado2.bT = this.bp;
        this.MessageDelegator.a(ado2);
        ivs ivs2 = (ivs)this.MessageDelegator.ef(3343);
        ivs2.ada = this.GUID;
        ivs2.bT = this.bp;
        ivs2.DY(2);
        this.MessageDelegator.a(ivs2);
        kof kof2 = this.MessageDelegator.aKm().bkz().br(this.bp);
        if (kof2 instanceof igg) {
            this.kqk = (igg)this.MessageDelegator.aKm().bkz().br(this.bp);
            this.kqk.a(this, true);
        }
        if (this.kqs == SFAIMonsterTarget$SFAITargetType.SPAWN) {
            this.kqt.a(true, this.GUID, hsj.bvJ().getName(this.ResourceType), hsj.bvJ().getName(this.kqb));
        }
    }

    public boolean bZS() {
        if (this.bZT()) {
            return true;
        }
        if (this.bZY()) {
            return true;
        }
        if (this.cab()) {
            return true;
        }
        return this.cac();
    }

    public boolean bZT() {
        return this.kqs == SFAIMonsterTarget$SFAITargetType.ARTILLERY;
    }

    public boolean bZU() {
        return this.kpX;
    }

    public boolean bZV() {
        if (this.kqs == SFAIMonsterTarget$SFAITargetType.PLAYER && this.kql) {
            return true;
        }
        return this.kqf || this.kqA;
    }

    public boolean Xa() {
        return this.kqs == SFAIMonsterTarget$SFAITargetType.PLAYER && this.kql;
    }

    public boolean bZW() {
        return this.kqg;
    }

    public boolean KL() {
        return this.kqs == SFAIMonsterTarget$SFAITargetType.MONSTER;
    }

    public boolean KO() {
        return this.kqs == SFAIMonsterTarget$SFAITargetType.MOUNT;
    }

    public boolean bbc() {
        return this.kqs == SFAIMonsterTarget$SFAITargetType.WILDLIFE;
    }

    public boolean bZX() {
        return this.kqm;
    }

    public boolean bbg() {
        return this.kqs == SFAIMonsterTarget$SFAITargetType.PLAYER;
    }

    public boolean px() {
        return this.kqw && this.kpT && this.kqi;
    }

    public boolean bZY() {
        return this.kqs == SFAIMonsterTarget$SFAITargetType.SHIP;
    }

    public boolean bZZ() {
        return this.kqs == SFAIMonsterTarget$SFAITargetType.SPAWN;
    }

    public boolean caa() {
        return this.kpY != null && this.kpY.length != 0;
    }

    public boolean cab() {
        return this.kqs == SFAIMonsterTarget$SFAITargetType.VEHICLE_WAR;
    }

    public boolean cac() {
        return this.kqs == SFAIMonsterTarget$SFAITargetType.VEHICLE_FUN;
    }

    public boolean cad() {
        return this.kqv == SFAIMonsterTarget$SFAIWeaponWieldedType.MAGIC;
    }

    public boolean cae() {
        return this.kqv == SFAIMonsterTarget$SFAIWeaponWieldedType.MELEE;
    }

    public boolean caf() {
        return this.kqv == SFAIMonsterTarget$SFAIWeaponWieldedType.RANGE;
    }

    public boolean cag() {
        return this.kqv == SFAIMonsterTarget$SFAIWeaponWieldedType.THROW;
    }

    @Override
    public void bG(int n2, int n3) {
        this.kql = false;
        int n4 = n2 & 0xFFFF0000;
        switch (n4) {
            case 65536: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.VERY_SILENT;
                this.kqg = false;
                this.kpX = false;
                break;
            }
            case 131072: {
                this.kpX = true;
                this.kqg = false;
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.EXTREMELY_SILENT;
                break;
            }
            case 524288: {
                this.kpX = true;
                this.kqg = false;
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.VERY_SILENT;
                break;
            }
            case 196608: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.SILENT;
                this.kpX = false;
                this.kqg = false;
                break;
            }
            case 262144: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.EXTREMELY_NOISY;
                this.kql = true;
                this.kpX = false;
                break;
            }
            case 327680: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.NOISY;
                this.kql = true;
                this.kpX = false;
                break;
            }
            case 393216: 
            case 0x160000: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.VERY_SILENT;
                break;
            }
            case 458752: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.NORMAL;
                break;
            }
            case 0x170000: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.NOISY;
                this.kql = true;
                this.kpX = false;
                break;
            }
            case 589824: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.NOISY;
                this.kqg = false;
                this.kpX = false;
                break;
            }
            case 655360: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.SILENT;
                break;
            }
            case 720896: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.NOISY;
                this.kpX = false;
                this.kqg = false;
                break;
            }
            case 0x150000: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.QUIET;
                this.kpX = false;
                this.kqg = true;
                break;
            }
            case 786432: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.NOISY;
                this.kpX = false;
                this.kqg = true;
                break;
            }
            case 851968: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.EXTREMELY_NOISY;
                this.kql = true;
                this.kpX = false;
                this.kqg = false;
                break;
            }
            case 917504: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.EXTREMELY_NOISY;
                this.kql = true;
                this.kpX = false;
                this.kqg = false;
                break;
            }
            case 983040: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.QUIET;
                this.kpX = false;
                this.kqg = false;
                break;
            }
            case 0x100000: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.NOISY;
                this.kpX = false;
                this.kqg = false;
                break;
            }
            case 0x110000: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.SILENT;
                this.kpX = false;
                this.kqg = false;
                break;
            }
            case 0x120000: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.SILENT;
                break;
            }
            case 0x130000: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.ACTION;
                break;
            }
            case 0x140000: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.VERY_SILENT;
                this.kqg = false;
                this.kpX = false;
                break;
            }
            case 0x1000000: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.ACTION;
                if (this.kqv == SFAIMonsterTarget$SFAIWeaponWieldedType.MELEE) break;
                this.kqv = SFAIMonsterTarget$SFAIWeaponWieldedType.MELEE;
                break;
            }
            case 0xD000000: {
                if (n2 == 218103931) {
                    switch (n3) {
                        case 7425: {
                            this.kqm = true;
                            break;
                        }
                        case 7426: {
                            this.kqm = false;
                        }
                    }
                    break;
                }
                this.kqm = false;
                break;
            }
            case 0x2000000: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.ACTION;
                if (this.kqv == SFAIMonsterTarget$SFAIWeaponWieldedType.MAGIC) break;
                this.kqv = SFAIMonsterTarget$SFAIWeaponWieldedType.MAGIC;
                break;
            }
            case 0x3000000: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.ACTION;
                if (this.kqv == SFAIMonsterTarget$SFAIWeaponWieldedType.RANGE) break;
                this.kqv = SFAIMonsterTarget$SFAIWeaponWieldedType.RANGE;
                break;
            }
            case 0xA000000: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.NORMAL;
                if (this.kqv == SFAIMonsterTarget$SFAIWeaponWieldedType.RANGE) break;
                this.kqv = SFAIMonsterTarget$SFAIWeaponWieldedType.RANGE;
                break;
            }
            case 0xB000000: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.SILENT;
                if (this.kqv == SFAIMonsterTarget$SFAIWeaponWieldedType.RANGE) break;
                this.kqv = SFAIMonsterTarget$SFAIWeaponWieldedType.RANGE;
                break;
            }
            case 0x4000000: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.NORMAL;
                if (this.kqv == SFAIMonsterTarget$SFAIWeaponWieldedType.THROW) break;
                this.kqv = SFAIMonsterTarget$SFAIWeaponWieldedType.THROW;
                break;
            }
            case 0x5000000: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.SILENT;
                break;
            }
            case 0x6000000: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.NOISY;
                break;
            }
            case 0x7000000: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.SILENT;
                break;
            }
            case 0x8000000: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.SILENT;
                break;
            }
            case 0x9000000: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.VERY_NOISY;
                this.kql = true;
                this.kpX = false;
                this.kqg = false;
                break;
            }
            case 0xC000000: {
                this.kqq = SFAIMonsterTarget$SFAISoundModifier.ACTION;
            }
        }
    }

    public void ja(float f2) {
        this.kqa = f2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        int n2 = sFMessageBase.caC();
        switch (n2) {
            case 11076: {
                this.a((gdg)sFMessageBase);
                break;
            }
            case 8195: {
                this.a((cqa)sFMessageBase);
                break;
            }
            case 8196: {
                this.a((bii)sFMessageBase);
                break;
            }
            case 8197: {
                this.a((jbs)sFMessageBase);
                break;
            }
            case 11045: {
                this.a((ccg)sFMessageBase);
                break;
            }
            case 12548: {
                this.a((kpu)sFMessageBase);
                break;
            }
            case 5636: {
                this.a((apm)sFMessageBase);
                break;
            }
            case 20739: {
                this.a((eje)sFMessageBase);
                break;
            }
            case 12291: {
                this.a((ghz)sFMessageBase);
                break;
            }
            case 23561: {
                this.b((kur)sFMessageBase);
                break;
            }
            case 23554: {
                this.a((edc)sFMessageBase);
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
            case 5386: {
                this.a((lpc)sFResponseBase);
                break;
            }
            case 5379: {
                this.a((gij)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public void terminate() {
        SFMessageBase sFMessageBase;
        this.kqf = true;
        if (this.bcr != null) {
            sFMessageBase = (cik)this.MessageDelegator.a(8194, this.GUID, this.gr);
            sFMessageBase.bcr = this.bcr;
            this.MessageDelegator.w(sFMessageBase);
        }
        if (this.kqh != null) {
            sFMessageBase = (knj)this.MessageDelegator.a(12547, this.GUID, this.gq);
            ((knj)sFMessageBase).NP = this.GUID;
            this.MessageDelegator.w(sFMessageBase);
            hpk hpk2 = (hpk)this.MessageDelegator.a(23556, this.GUID, this.gr);
            this.MessageDelegator.w(hpk2);
            if (this.kqs == SFAIMonsterTarget$SFAITargetType.SPAWN) {
                csd csd2 = (csd)this.MessageDelegator.a(12290, this.GUID, this.gr);
                csd2.bsq = SFPhysicalObject$Aspects.ASPECT_MODIFIERINFO_LIST.ordinal();
                this.MessageDelegator.w(csd2);
            } else {
                cyp cyp2 = (cyp)this.MessageDelegator.a(16386, this.GUID, this.gr);
                cyp2.bsq = 1;
                this.MessageDelegator.w(cyp2);
            }
        }
        if (this.kqs == SFAIMonsterTarget$SFAITargetType.SPAWN) {
            this.kqt.a(false, this.GUID, hsj.bvJ().getName(this.ResourceType), hsj.bvJ().getName(this.kqb));
        }
        if (this.kqk != null) {
            this.kqk.a(this, false);
        }
        this.selfDestruct();
        this.MessageDelegator.gA(this.GUID);
    }

    @Override
    public String toString() {
        return null;
    }

    public void cO(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return;
        }
        this.gmX.copyFrom(this.Position);
        this.Position.copyFrom(sFVector3);
        this.kqo.x = this.Position.x;
        this.kqo.y = this.Position.z;
    }

    private void a(int n2, dsy dsy2) {
        if (n2 <= 0) {
            return;
        }
        if (dsy2 == null) {
            return;
        }
        if (dsy2.getValue() == null) {
            return;
        }
        block0 : switch (n2) {
            case 1: 
            case 2: {
                switch (dsy2.getType()) {
                    case 1328: {
                        if (this.KO()) {
                            this.kqn = false;
                            if (dsy2.getValue().toString().contains("(")) {
                                this.kqn = true;
                            }
                        }
                        if (!this.bZZ()) break block0;
                        this.DisplayName = dsy2.getValue().toString();
                        break;
                    }
                    case 352: {
                        this.Ld = ((Float)dsy2.getValue()).floatValue();
                        if (!(this.aLo > 0.0f)) break block0;
                        this.kqc = this.Ld / this.aLo;
                        break;
                    }
                    case 384: {
                        this.aLr = ((Float)dsy2.getValue()).floatValue();
                        if (!(this.aLs > 0.0f)) break block0;
                        this.kqj = this.aLr / this.aLs;
                        break;
                    }
                    case 400: {
                        this.aLp = ((Float)dsy2.getValue()).floatValue();
                        if (!(this.aLq > 0.0f)) break block0;
                        this.kqr = this.aLp / this.aLq;
                        break;
                    }
                    case 208: {
                        this.UR = ((Float)dsy2.getValue()).floatValue();
                        break;
                    }
                    case 160: {
                        this.kqy = ((Float)dsy2.getValue()).floatValue();
                        break;
                    }
                    case 176: {
                        this.kqz = ((Float)dsy2.getValue()).floatValue();
                        break;
                    }
                    case 1488: {
                        this.gmX.copyFrom(this.Position);
                        this.Position.copyFrom(((dph)dsy2.getValue()).Position);
                        this.kqo.x = this.Position.x;
                        this.kqo.y = this.Position.z;
                        if (!this.gmX.equalsEpsilon(this.Position)) {
                            SFVector3 sFVector3 = ((dph)dsy2.getValue()).Vt;
                            double d2 = this.kqt.ayN().TotalTime;
                            if (hip.bqy()) {
                                double d3 = d2 - this.dHm;
                                if (hkv.d(d3, 0.0)) {
                                    sFVector3 = new SFVector3();
                                } else {
                                    sFVector3 = SFVector3.subtract(this.Position, this.gmX);
                                    sFVector3.multiply((float)(1.0 / d3));
                                }
                                this.dHm = d2;
                            }
                            this.kqu.c(sFVector3 == null ? new SFVector3() : sFVector3, d2);
                        }
                        this.Rotation.O(((dph)dsy2.getValue()).Rotation);
                        this.kqa = this.Rotation.bPc();
                        break;
                    }
                    case 1296: {
                        this.kS = (Integer)dsy2.getValue();
                        break;
                    }
                    case 816: {
                        this.kpV = ((Float)dsy2.getValue()).floatValue();
                        break;
                    }
                    case 1344: {
                        this.kqA = (Boolean)dsy2.getValue();
                        break;
                    }
                    default: {
                        if (dsy2.getType() == kpQ) {
                            this.aLo = ((Float)dsy2.getValue()).floatValue();
                            if (!(this.Ld > 0.0f)) break block0;
                            this.kqc = this.Ld / this.aLo;
                            break;
                        }
                        if (dsy2.getType() == kpR) {
                            this.aLs = ((Float)dsy2.getValue()).floatValue();
                            if (!(this.aLr > 0.0f)) break block0;
                            this.kqj = this.aLr / this.aLs;
                            break;
                        }
                        if (dsy2.getType() != kpS) break block0;
                        this.aLq = ((Float)dsy2.getValue()).floatValue();
                        if (!(this.aLp > 0.0f)) break block0;
                        this.kqr = this.aLp / this.aLq;
                        break;
                    }
                }
                break;
            }
            default: {
                assert (false) : "Invalid EventType provided: " + n2;
                break;
            }
        }
    }

    public float cah() {
        return this.kqy;
    }

    public float cai() {
        return this.kqz;
    }

    private void a(cqa cqa2) {
        if (cqa2.aGI <= 0) {
            return;
        }
        if (cqa2.dF == null) {
            return;
        }
        if (!this.bcr.equals(cqa2.cC())) {
            return;
        }
        this.a(cqa2.aGI, cqa2.dF);
    }

    private void a(bii bii2) {
        dsy[] dsyArray;
        if (bii2.jZ == null) {
            return;
        }
        if (!this.bcr.equals(bii2.cC())) {
            return;
        }
        for (dsy dsy2 : dsyArray = bii2.jZ) {
            this.a(1, dsy2);
        }
        this.kpT = true;
        this.kqw = true;
    }

    private void a(edc edc2) {
        this.kqf = edc2.aLj != 1;
    }

    public boolean caj() {
        return this.kqt.ayN().TotalTime < this.kqx;
    }

    private void a(kpu kpu2) {
        assert (kpu2 != null);
        kcj kcj2 = kpu2.kGu;
        if (kcj2 == null) {
            assert (false);
            return;
        }
        SFGUID sFGUID = kcj2.IW;
        if (this.gq.equals(sFGUID)) {
            return;
        }
        if (!this.gq.equals(kcj2.TargetObjectGUID)) {
            return;
        }
        int n2 = kcj2.Type;
        switch (n2) {
            case 8: {
                this.kqx = this.kqt.ayN().TotalTime + 60.0 * (0.5 + 0.5 * Math.random());
                break;
            }
            case 2: 
            case 3: {
                if (this.kqs == SFAIMonsterTarget$SFAITargetType.SPAWN) {
                    bzm bzm2 = new bzm(this.bp, this.bp, SFAIInternalMessage$SFAIInternalMessageTypes.EVENT_OCCURED);
                    bzm2.D(kcj2);
                    this.kqt.b(bzm2);
                    break;
                }
                SFGUID sFGUID2 = bvd.i(sFGUID, this.GUID.getNodeID());
                this.kqt.a(this, sFGUID2, -((fsm)kcj2).Magnitude);
                break;
            }
            case 5: 
            case 6: 
            case 7: {
                SFGUID sFGUID3 = bvd.i(sFGUID, this.GUID.getNodeID());
                this.kqt.a(this, sFGUID3);
                this.kqf = true;
                break;
            }
            case 9: {
                this.kqf = false;
                break;
            }
        }
    }

    private void b(kur kur2) {
        this.kpY = kur2.kLg;
    }

    private void a(apm apm2) {
        if (this.kqh != null) {
            this.gr = apm2.aau;
            this.gq = new SFGUID(bvd.jC(this.gr.getObjectSpaceGUID()), this.gr.getObjectSpaceGUID(), this.gr.getObjectGUID());
            this.kqt.l(this);
            this.cal();
        }
    }

    private void a(ghz ghz2) {
        gqo gqo2 = (gqo)this.MessageDelegator.a(23560, this.GUID, this.gr);
        this.MessageDelegator.w(gqo2);
    }

    private void a(eje eje2) {
        int n2 = eje2.fmz;
        switch (n2) {
            case 0: {
                this.kqv = SFAIMonsterTarget$SFAIWeaponWieldedType.NONE;
                break;
            }
            default: {
                if (hsj.bvJ().isDescendant(n2, lft.kZm) || hsj.bvJ().isDescendant(n2, lft.kZo)) {
                    this.kqv = SFAIMonsterTarget$SFAIWeaponWieldedType.MAGIC;
                    break;
                }
                if (hsj.bvJ().isDescendant(n2, lft.kZp) || hsj.bvJ().isDescendant(n2, lft.kZn)) {
                    this.kqv = SFAIMonsterTarget$SFAIWeaponWieldedType.MELEE;
                    break;
                }
                if (hsj.bvJ().isDescendant(n2, lft.kZq) || hsj.bvJ().isDescendant(n2, lft.kZf)) {
                    this.kqv = SFAIMonsterTarget$SFAIWeaponWieldedType.RANGE;
                    break;
                }
                if (hsj.bvJ().isDescendant(n2, lft.kZv)) {
                    this.kqv = SFAIMonsterTarget$SFAIWeaponWieldedType.THROW;
                    break;
                }
                if (!hsj.bvJ().isDescendant(n2, lft.lcr)) break;
                this.kqv = SFAIMonsterTarget$SFAIWeaponWieldedType.MELEE;
            }
        }
    }

    private void a(lpc lpc2) {
        switch (lpc2.lqf) {
            case 2: 
            case 11: {
                fhy[] fhyArray;
                float f2 = Float.MAX_VALUE;
                fhy fhy2 = null;
                for (fhy fhy3 : fhyArray = lpc2.jQK) {
                    float f3 = fhy3.Center.y;
                    if (!(f3 < f2)) continue;
                    fhy2 = fhy3;
                    f2 = f3;
                }
                assert (fhy2 != null);
                this.kpW = fhy2.Radius;
            }
        }
    }

    private void a(gij gij2) {
        this.hpq = gij2.beN();
    }

    private void a(ccg ccg2) {
        SFGUID sFGUID;
        if (!ccg2.bp.equals(this.bp)) {
            return;
        }
        this.kqh = sFGUID = bvd.j(this.bp, ccg2.lf);
        ggn ggn2 = (ggn)this.MessageDelegator.a(5635, this.GUID, this.bp);
        ggn2.wb(1);
        ggn2.hkm = true;
        this.MessageDelegator.w(ggn2);
    }

    private void a(jbs jbs2) {
        if (jbs2.juD == 1) {
            // empty if block
        }
    }

    private void cak() {
        String[] stringArray = lft.JB(this.ResourceType).split(" ");
        this.bhi = stringArray[0];
        this.bhj = stringArray[1];
    }

    private void cal() {
        int[] nArray;
        int[] nArray2;
        assert (this.bcr == null) : "The voices.... the voices in my head! Make them stop!";
        if (this.kqs == SFAIMonsterTarget$SFAITargetType.SPAWN) {
            nArray2 = new int[]{2, 5, 6, 7, 9, 3, 8};
            nArray = new int[]{352, kpQ, 384, kpR, 400, kpS, 1488, 816, 208, 160, 176, 1328};
        } else {
            nArray2 = new int[]{5, 6, 7, 9, 2, 8};
            nArray = new int[]{352, 1328, kpQ, 384, kpR, 400, kpS, 1488, 1344};
        }
        this.kpZ = nArray2;
        this.kpU = nArray;
        this.bcr = this.MessageDelegator.DT();
        fdm fdm2 = new fdm();
        fdm2.setGUID(this.bcr);
        fdm2.gI(this.GUID);
        fdm2.x(this.kpU);
        ebv ebv2 = (ebv)this.MessageDelegator.a(8193, this.GUID, this.gr);
        ebv2.fdJ = fdm2;
        this.MessageDelegator.w(ebv2);
        sg sg2 = (sg)this.MessageDelegator.a(12545, this.GUID, this.gq);
        sg2.NP = this.GUID;
        sg2.NQ = this.kpZ;
        this.MessageDelegator.w(sg2);
        ijo ijo2 = (ijo)this.MessageDelegator.a(23555, this.GUID, this.gr);
        this.MessageDelegator.w(ijo2);
        this.kqi = true;
        if (this.kqs == SFAIMonsterTarget$SFAITargetType.SPAWN) {
            baj baj2 = (baj)this.MessageDelegator.a(12289, this.GUID, this.gr);
            baj2.bsq = SFPhysicalObject$Aspects.ASPECT_MODIFIERINFO_LIST.ordinal();
            baj2.iW = 255;
            this.MessageDelegator.w(baj2);
        } else {
            ive ive2 = (ive)this.MessageDelegator.a(16385, this.GUID, this.gr);
            ive2.bsq = 1;
            this.MessageDelegator.w(ive2);
        }
    }

    void a(gdg gdg2) {
        alf alf2 = (alf)this.MessageDelegator.a(11077, this.GUID, gdg2.cC());
        this.MessageDelegator.a(gdg2, alf2);
        alf2.Position = this.Position;
        this.MessageDelegator.w(alf2);
    }
}

