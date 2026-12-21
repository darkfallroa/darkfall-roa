// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.util.target;

import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.ai.internalmessage.SFAIInternalMessage;
import spenefett.gamelogic.framework.object.ai.internalmessage.SFAIInternalMessage$SFAIInternalMessageTypes;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget$SFAISoundModifier;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget$SFAITargetPriority;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget$SFAITargetType;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget$SFAIWeaponWieldedType;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class SFAIMonsterTarget
extends cgf
implements cjl,
Comparable {
    public static final float jgk = 300.0f;
    public static final float jgl = 700.0f;
    public static final float jgm = 1000.0f;
    private static final int jgn = SFAttributeTypes.aan(352, 2);
    private static final int jgo = SFAttributeTypes.aan(384, 2);
    private static final int jgp = SFAttributeTypes.aan(400, 2);
    private int dak;
    private boolean jgq;
    private int[] jgr;
    private boolean jgs;
    private float jgt;
    private float jgu = 0.5f;
    private boolean jgv;
    private bab[] jgw;
    private int[] jgx;
    private float jgy;
    private String jgz;
    private final int jha;
    private float jhb;
    private float jhc;
    private float jhd;
    private final float jhe;
    private final float jhf;
    private boolean jhg;
    private boolean jhh;
    private SFGUID jhi;
    private boolean jhj;
    private SFGUID ijg;
    private float jhk;
    private float jhl;
    private float jhm;
    private SFAnimatedMeshObjectClient jhn;
    private final SFGUID jho;
    private boolean jhp;
    private SFAIMonsterTarget ckjm;
    private final SFVector3 jhq = new SFVector3();
    private double inf;
    private boolean jhr;
    private boolean jhs;
    private final SFVector3 jht = new SFVector3();
    private final SFVector2 jhu = new SFVector2();
    private final SFAIMonsterTarget$SFAITargetPriority jhv;
    private SFGUID dbz;
    private String jhw;
    private final int jhx;
    private final nir jhy = new nir();
    private SFGUID ijf;
    private double ckjn = -1.0;
    private boolean ckjo;
    private double cmjl = -1.0;
    private String cmjm = "";
    private SFAIMonsterTarget$SFAISoundModifier jhz = SFAIMonsterTarget$SFAISoundModifier.NORMAL;
    private float jia;
    private float jib;
    private float jic;
    private final SFAIMonsterTarget$SFAITargetType jid;
    private SFAISpawnpoint jie;
    private final bgm jif = new bgm(this, 15);
    private SFAIMonsterTarget$SFAIWeaponWieldedType jig = SFAIMonsterTarget$SFAIWeaponWieldedType.NONE;
    private SFGUID jih;
    private boolean dvk;
    private double jii;
    private float jij;
    private SFGUID jik;
    private float jil;
    private float jim;
    private String DisplayName;
    private boolean jin;
    private boolean jio;

    public float doc() {
        return this.jij;
    }

    public String getDisplayName() {
        return this.DisplayName;
    }

    public SFGUID azj() {
        return this.jik;
    }

    public SFAIMonsterTarget(SFAISpawnpoint sFAISpawnpoint, SFGUID sFGUID, SFVector3 sFVector3, int n, SFAIMonsterTarget$SFAITargetType sFAIMonsterTarget$SFAITargetType, SFAIMonsterTarget$SFAITargetPriority sFAIMonsterTarget$SFAITargetPriority) {
        assert (sFGUID != null);
        this.jie = sFAISpawnpoint;
        this.jho = sFGUID;
        this.jhx = n;
        this.jha = SFGamelogicInfo.sby().dxi(SFGamelogicInfo.sby().dxi(this.jhx));
        this.jht.copyFrom(sFVector3);
        this.jhr = false;
        this.jid = sFAIMonsterTarget$SFAITargetType;
        this.jhv = sFAIMonsterTarget$SFAITargetPriority;
        this.jii = 0.0;
        this.jhs = false;
        switch (this.jid.ordinal()) {
            case 0: 
            case 1: 
            case 2: 
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: {
                this.dbz = net.bmt(this.jho);
                break;
            }
            case 3: {
                this.dpu();
                this.dbz = net.acw(this.jho, net.dwk(this.jho.getObjectSpaceGUID()));
                break;
            }
            default: {
                assert (false) : "Unrecognised Type " + String.valueOf((Object)this.jid);
                break;
            }
        }
        if (SFDarkfallConfig.sah()) {
            this.dbz = new SFGUID(3, this.dbz.getObjectSpaceGUID(), this.dbz.getObjectGUID());
        }
        this.jhe = SFResourceConstants.bsu(n);
        this.jhf = SFResourceConstants.bst(n);
        this.jik = null;
    }

    public boolean dod() {
        return this.jgs;
    }

    @Override
    public void cleanUp() {
        if (this.jih != null) {
            this.MessageDelegator.bel(this.jih);
        }
        super.cleanUp();
        this.jhn = null;
        this.jie = null;
        this.ckjm = null;
        this.jih = null;
        this.jhi = null;
        this.ijf = null;
        this.ijg = null;
        this.dbz = null;
        if (this.jgw != null) {
            for (int i = 0; i < this.jgw.length; ++i) {
                this.jgw[i] = null;
            }
        }
        this.jgw = null;
    }

    public int abc(SFAIMonsterTarget sFAIMonsterTarget) {
        if (this.equals(sFAIMonsterTarget)) {
            return 0;
        }
        return this.GUID.compareTo(sFAIMonsterTarget.GUID);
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
        SFAIMonsterTarget sFAIMonsterTarget = (SFAIMonsterTarget)object;
        return !(this.jho == null ? sFAIMonsterTarget.jho != null : !this.jho.equals(sFAIMonsterTarget.jho));
    }

    public int aqf() {
        return this.dak;
    }

    public float doe() {
        return this.jgt;
    }

    public float dof() {
        return this.jgu;
    }

    public bab[] dog() {
        return this.jgw;
    }

    public float cta() {
        return this.jgy;
    }

    public String doh() {
        return this.jgz;
    }

    public float cto() {
        return this.jhb;
    }

    public float ctn() {
        return this.jhc;
    }

    public float doi() {
        return this.jhd;
    }

    public float doj() {
        return this.jgv ? this.jhe * 0.5f : this.jhe;
    }

    public float dok() {
        return this.jgv ? this.jhf * 0.5f : this.jhf;
    }

    public float dol() {
        return this.jhk;
    }

    public float dom() {
        return this.jhl;
    }

    public float don() {
        return this.jhm;
    }

    public SFGUID cwn() {
        return this.jho;
    }

    public float doo() {
        if (this.dph()) {
            return this.jhz.getNoiseModifierValue();
        }
        return 1.0f;
    }

    public SFVector3 ctj() {
        return this.jhq;
    }

    public SFGUID dop() {
        return this.ijg;
    }

    public SFVector3 getPosition() {
        return this.jht;
    }

    public SFVector2 ctm() {
        return this.jhu;
    }

    public int doq() {
        if (this.dpe() && !this.jhs) {
            return SFAIMonsterTarget$SFAITargetPriority.LOW.getPriorityValue();
        }
        return this.jhv.getPriorityValue();
    }

    public SFGUID boo() {
        return this.dbz;
    }

    public String dor() {
        return this.jhw;
    }

    public int getResourceType() {
        return this.jhx;
    }

    public nir getRotation() {
        return this.jhy;
    }

    public SFGUID dos() {
        return this.ijf;
    }

    public float dot() {
        return this.jia;
    }

    public float dou() {
        return this.jib;
    }

    public float dov() {
        return this.jic;
    }

    public SFVector3 getVelocity() {
        if (this.jie == null) {
            return SFVector3.ZERO;
        }
        if (this.jie.ctu() == null) {
            return SFVector3.ZERO;
        }
        return this.jif.acq(this.jie.ctu().TotalTime);
    }

    @Override
    public void initialize() {
        super.initialize();
        gyp gyp2 = (gyp)this.MessageDelegator.aap(11044, this.GUID, net.bowe);
        gyp2.dho = this.jho;
        this.MessageDelegator.abd(gyp2);
        mke mke2 = (mke)this.MessageDelegator.aae(3354);
        mke2.afs = this.GUID;
        mke2.blmu = 1;
        mke2.eer = this.jho;
        this.MessageDelegator.aaa(mke2);
        mkm mkm2 = (mkm)this.MessageDelegator.aae(3343);
        mkm2.afs = this.GUID;
        mkm2.eer = this.jho;
        mkm2.drh(2);
        this.MessageDelegator.aaa(mkm2);
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(this.jho);
        if (sFObject instanceof SFAnimatedMeshObjectClient) {
            this.jhn = (SFAnimatedMeshObjectClient)this.MessageDelegator.kbw().kbs().aad(this.jho);
            this.jhn.aaa(this, true);
        }
        if (this.jid == SFAIMonsterTarget$SFAITargetType.SPAWN) {
            this.jie.aaa(true, this.GUID, SFGamelogicInfo.sby().dww(this.jhx), SFGamelogicInfo.sby().dww(this.jha));
        }
        if (this.dph()) {
            this.ajw(this.dbz);
        }
    }

    public boolean dow() {
        if (this.dox()) {
            return true;
        }
        if (this.dpi()) {
            return true;
        }
        if (this.dpl()) {
            return true;
        }
        return this.dpm();
    }

    public boolean dox() {
        return this.jid == SFAIMonsterTarget$SFAITargetType.ARTILLERY;
    }

    public boolean doy() {
        return this.jgv;
    }

    public boolean doz() {
        if (this.jid == SFAIMonsterTarget$SFAITargetType.PLAYER && (this.jhp || this.ckjm != null)) {
            return true;
        }
        return this.jhg || this.jin;
    }

    public boolean dpa() {
        return this.jio;
    }

    public boolean dpb() {
        return this.jid == SFAIMonsterTarget$SFAITargetType.PLAYER && (this.jhp || this.ckjm != null);
    }

    public String amc(double d) {
        return "ignored=" + this.jhg + (String)(this.jhg ? "(" + this.cmjm + ")" : "") + " invulnerable=" + this.jin + " hp=" + this.jhb + " riderAttached=" + this.jhs + " pollSent=" + (this.ckjn < 0.0 ? "never" : String.format("%.1fs ago", d - this.ckjn)) + " awaiting=" + this.ckjo + " answered=" + (this.cmjl < 0.0 ? "never" : String.format("%.1fs ago", d - this.cmjl)) + " pos=" + String.valueOf(this.jht);
    }

    public SFAIMonsterTarget vle() {
        if (this.jid != SFAIMonsterTarget$SFAITargetType.PLAYER) {
            return null;
        }
        return this.ckjm;
    }

    private void eqg(int n) {
        if (this.jid != SFAIMonsterTarget$SFAITargetType.PLAYER) {
            return;
        }
        if (this.jhp) {
            if (this.ckjm == null && this.jie != null) {
                this.ckjm = this.jie.aaq(this.jht, SFAIConstants.cfou);
            }
            return;
        }
        switch (n) {
            case 65536: 
            case 131072: 
            case 196608: 
            case 393216: 
            case 524288: 
            case 589824: 
            case 720896: 
            case 786432: 
            case 983040: 
            case 0x100000: 
            case 0x150000: 
            case 0x160000: {
                this.ckjm = null;
                break;
            }
        }
    }

    public boolean dpc() {
        return this.jhh;
    }

    public boolean dpd() {
        return this.jid == SFAIMonsterTarget$SFAITargetType.MONSTER;
    }

    public boolean dpe() {
        return this.jid == SFAIMonsterTarget$SFAITargetType.MOUNT;
    }

    public boolean dpf() {
        return this.jid == SFAIMonsterTarget$SFAITargetType.WILDLIFE;
    }

    public boolean dpg() {
        return this.jhr;
    }

    public boolean dph() {
        return this.jid == SFAIMonsterTarget$SFAITargetType.PLAYER;
    }

    public boolean cqx() {
        return this.dvk && this.jgq && this.jhj;
    }

    public String vvu() {
        return "wiretapped=" + this.dvk + " attributes=" + this.jgq + " listening=" + this.jhj;
    }

    public boolean dpi() {
        return this.jid == SFAIMonsterTarget$SFAITargetType.SHIP;
    }

    public boolean dpj() {
        return this.jid == SFAIMonsterTarget$SFAITargetType.SPAWN;
    }

    public boolean dpk() {
        return this.jgw != null && this.jgw.length != 0;
    }

    public boolean dpl() {
        return this.jid == SFAIMonsterTarget$SFAITargetType.VEHICLE_WAR;
    }

    public boolean dpm() {
        return this.jid == SFAIMonsterTarget$SFAITargetType.VEHICLE_FUN;
    }

    public boolean dpn() {
        return this.jig == SFAIMonsterTarget$SFAIWeaponWieldedType.MAGIC;
    }

    public boolean dpo() {
        return this.jig == SFAIMonsterTarget$SFAIWeaponWieldedType.MELEE;
    }

    public boolean dpp() {
        return this.jig == SFAIMonsterTarget$SFAIWeaponWieldedType.RANGE;
    }

    public boolean dpq() {
        return this.jig == SFAIMonsterTarget$SFAIWeaponWieldedType.THROW;
    }

    @Override
    public void abu(int n, int n2) {
        this.jhp = false;
        int n3 = n & 0xFFFF0000;
        switch (n3) {
            case 65536: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.VERY_SILENT;
                this.jhh = false;
                this.jgv = false;
                break;
            }
            case 131072: {
                this.jgv = true;
                this.jhh = false;
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.EXTREMELY_SILENT;
                break;
            }
            case 524288: {
                this.jgv = true;
                this.jhh = false;
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.VERY_SILENT;
                break;
            }
            case 196608: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.SILENT;
                this.jgv = false;
                this.jhh = false;
                break;
            }
            case 262144: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.EXTREMELY_NOISY;
                this.jhp = true;
                this.jgv = false;
                break;
            }
            case 327680: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.NOISY;
                this.jhp = true;
                this.jgv = false;
                break;
            }
            case 393216: 
            case 0x160000: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.VERY_SILENT;
                break;
            }
            case 458752: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.NORMAL;
                break;
            }
            case 0x170000: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.NOISY;
                this.jhp = true;
                this.jgv = false;
                break;
            }
            case 589824: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.NOISY;
                this.jhh = false;
                this.jgv = false;
                break;
            }
            case 655360: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.SILENT;
                break;
            }
            case 720896: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.NOISY;
                this.jgv = false;
                this.jhh = false;
                break;
            }
            case 0x150000: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.QUIET;
                this.jgv = false;
                this.jhh = true;
                break;
            }
            case 786432: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.NOISY;
                this.jgv = false;
                this.jhh = true;
                break;
            }
            case 851968: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.EXTREMELY_NOISY;
                this.jhp = true;
                this.jgv = false;
                this.jhh = false;
                break;
            }
            case 917504: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.EXTREMELY_NOISY;
                this.jhp = true;
                this.jgv = false;
                this.jhh = false;
                break;
            }
            case 983040: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.QUIET;
                this.jgv = false;
                this.jhh = false;
                break;
            }
            case 0x100000: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.NOISY;
                this.jgv = false;
                this.jhh = false;
                break;
            }
            case 0x110000: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.SILENT;
                this.jgv = false;
                this.jhh = false;
                break;
            }
            case 0x120000: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.SILENT;
                break;
            }
            case 0x130000: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.ACTION;
                break;
            }
            case 0x140000: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.VERY_SILENT;
                this.jhh = false;
                this.jgv = false;
                break;
            }
            case 0x1000000: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.ACTION;
                if (this.jig == SFAIMonsterTarget$SFAIWeaponWieldedType.MELEE) break;
                this.jig = SFAIMonsterTarget$SFAIWeaponWieldedType.MELEE;
                break;
            }
            case 0xD000000: {
                if (n == 218103931) {
                    switch (n2) {
                        case 7425: {
                            this.jhr = true;
                            break;
                        }
                        case 7426: {
                            this.jhr = false;
                        }
                    }
                    break;
                }
                this.jhr = false;
                break;
            }
            case 0x2000000: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.ACTION;
                if (this.jig == SFAIMonsterTarget$SFAIWeaponWieldedType.MAGIC) break;
                this.jig = SFAIMonsterTarget$SFAIWeaponWieldedType.MAGIC;
                break;
            }
            case 0x3000000: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.ACTION;
                if (this.jig == SFAIMonsterTarget$SFAIWeaponWieldedType.RANGE) break;
                this.jig = SFAIMonsterTarget$SFAIWeaponWieldedType.RANGE;
                break;
            }
            case 0xA000000: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.NORMAL;
                if (this.jig == SFAIMonsterTarget$SFAIWeaponWieldedType.RANGE) break;
                this.jig = SFAIMonsterTarget$SFAIWeaponWieldedType.RANGE;
                break;
            }
            case 0xB000000: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.SILENT;
                if (this.jig == SFAIMonsterTarget$SFAIWeaponWieldedType.RANGE) break;
                this.jig = SFAIMonsterTarget$SFAIWeaponWieldedType.RANGE;
                break;
            }
            case 0x4000000: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.NORMAL;
                if (this.jig == SFAIMonsterTarget$SFAIWeaponWieldedType.THROW) break;
                this.jig = SFAIMonsterTarget$SFAIWeaponWieldedType.THROW;
                break;
            }
            case 0x5000000: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.SILENT;
                break;
            }
            case 0x6000000: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.NOISY;
                break;
            }
            case 0x7000000: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.SILENT;
                break;
            }
            case 0x8000000: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.SILENT;
                break;
            }
            case 0x9000000: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.VERY_NOISY;
                this.jhp = true;
                this.jgv = false;
                this.jhh = false;
                break;
            }
            case 0xC000000: {
                this.jhz = SFAIMonsterTarget$SFAISoundModifier.ACTION;
            }
        }
        this.eqg(n3);
    }

    public void afg(float f) {
        this.jgy = f;
    }

    public void ajw(SFGUID sFGUID) {
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.GUID, sFGUID);
        this.MessageDelegator.abd(ery2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        int n = sFMessageBase.kor();
        switch (n) {
            case 11076: {
                this.aaa((gvs)sFMessageBase);
                break;
            }
            case 11077: {
                this.aaa((gvt)sFMessageBase);
                break;
            }
            case 8195: {
                this.aab((hfq)sFMessageBase);
                break;
            }
            case 8196: {
                this.aab((hfr)sFMessageBase);
                break;
            }
            case 8197: {
                this.aaa((hfw)sFMessageBase);
                break;
            }
            case 11045: {
                this.aaa((gyq)sFMessageBase);
                break;
            }
            case 12548: {
                this.aaa((fme)sFMessageBase);
                break;
            }
            case 5636: {
                this.aab((gdw)sFMessageBase);
                break;
            }
            case 20739: {
                this.aaa((gfa)sFMessageBase);
                break;
            }
            case 12291: {
                this.aaa((ges)sFMessageBase);
                break;
            }
            case 23561: {
                this.aaa((fjg)sFMessageBase);
                break;
            }
            case 23554: {
                this.aaa((fix)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.kph() != 0) {
            return;
        }
        int n = sFResponseBase.roa();
        switch (n) {
            case 5386: {
                this.aaa((msg)sFResponseBase);
                break;
            }
            case 5379: {
                this.aaa((msl)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public void cww() {
        SFMessageBase sFMessageBase;
        this.jhg = true;
        this.cmjm = "terminated";
        if (this.jih != null) {
            sFMessageBase = (hfs)this.MessageDelegator.aap(8194, this.GUID, this.ijg);
            sFMessageBase.jih = this.jih;
            this.MessageDelegator.abd(sFMessageBase);
        }
        if (this.jhi != null) {
            sFMessageBase = (fmf)this.MessageDelegator.aap(12547, this.GUID, this.ijf);
            ((fmf)sFMessageBase).ahsc = this.GUID;
            this.MessageDelegator.abd(sFMessageBase);
            fiz fiz2 = (fiz)this.MessageDelegator.aap(23556, this.GUID, this.ijg);
            this.MessageDelegator.abd(fiz2);
            if (this.jid == SFAIMonsterTarget$SFAITargetType.SPAWN) {
                geu geu2 = (geu)this.MessageDelegator.aap(12290, this.GUID, this.ijg);
                geu2.aiph = SFPhysicalObject$Aspects.ASPECT_MODIFIERINFO_LIST.ordinal();
                this.MessageDelegator.abd(geu2);
            } else {
                fzd fzd2 = (fzd)this.MessageDelegator.aap(16386, this.GUID, this.ijg);
                fzd2.aiph = 1;
                this.MessageDelegator.abd(fzd2);
            }
        }
        if (this.jid == SFAIMonsterTarget$SFAITargetType.SPAWN) {
            this.jie.aaa(false, this.GUID, SFGamelogicInfo.sby().dww(this.jhx), SFGamelogicInfo.sby().dww(this.jha));
        }
        if (this.jhn != null) {
            this.jhn.aaa(this, false);
        }
        this.selfDestruct();
        this.MessageDelegator.bel(this.GUID);
    }

    @Override
    public String toString() {
        return null;
    }

    public void acd(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return;
        }
        this.jhq.copyFrom(this.jht);
        this.jht.copyFrom(sFVector3);
        this.jhu.x = this.jht.x;
        this.jhu.y = this.jht.z;
    }

    public void alq(double d) {
        if (!this.dpe() || this.ijf == null || this.MessageDelegator == null) {
            return;
        }
        if (this.ckjo && d - this.ckjn < (double)SFAIConstants.ciic) {
            return;
        }
        if (d - this.ckjn < (double)SFAIConstants.cgyu) {
            return;
        }
        this.ckjn = d;
        this.ckjo = true;
        gvs gvs2 = (gvs)this.MessageDelegator.aap(11076, this.GUID, this.ijf);
        gvs2.acom = true;
        this.MessageDelegator.abd(gvs2);
    }

    private void aaa(gvt gvt2) {
        SFVector3 sFVector3;
        this.ckjo = false;
        if (this.jie != null && this.jie.ctu() != null) {
            this.cmjl = this.jie.ctu().TotalTime;
        }
        if (gvt2 == null || gvt2.Position == null || this.jht == null) {
            return;
        }
        this.jhq.copyFrom(this.jht);
        this.jht.copyFrom(gvt2.Position);
        this.jhu.x = this.jht.x;
        this.jhu.y = this.jht.z;
        if (this.jhq.equalsEpsilon(this.jht)) {
            return;
        }
        double d = this.jie.ctu().TotalTime;
        double d2 = d - this.inf;
        if (nfi.aak(d2, 0.0)) {
            sFVector3 = new SFVector3();
        } else {
            sFVector3 = SFVector3.subtract(this.jht, this.jhq);
            sFVector3.multiply((float)(1.0 / d2));
        }
        this.inf = d;
        this.jif.aab(sFVector3, d);
    }

    private void aac(int n, afm afm2) {
        if (n <= 0) {
            return;
        }
        if (afm2 == null) {
            return;
        }
        if (afm2.anl() == null) {
            return;
        }
        block0 : switch (n) {
            case 1: 
            case 2: {
                switch (afm2.getType()) {
                    case 1328: {
                        if (this.dpe()) {
                            this.jhs = false;
                            if (afm2.anl().toString().contains("(")) {
                                this.jhs = true;
                            }
                        }
                        if (!this.dpj()) break block0;
                        this.DisplayName = afm2.anl().toString();
                        break;
                    }
                    case 352: {
                        this.jhb = ((Float)afm2.anl()).floatValue();
                        if (!(this.jhc > 0.0f)) break block0;
                        this.jhd = this.jhb / this.jhc;
                        break;
                    }
                    case 384: {
                        this.jhk = ((Float)afm2.anl()).floatValue();
                        if (!(this.jhl > 0.0f)) break block0;
                        this.jhm = this.jhk / this.jhl;
                        break;
                    }
                    case 400: {
                        this.jia = ((Float)afm2.anl()).floatValue();
                        if (!(this.jib > 0.0f)) break block0;
                        this.jic = this.jia / this.jib;
                        break;
                    }
                    case 4102: {
                        this.jio = ((afs)afm2).aoa();
                        break;
                    }
                    case 11104: {
                        break;
                    }
                    case 208: {
                        this.jij = ((Float)afm2.anl()).floatValue();
                        break;
                    }
                    case 160: {
                        this.jil = ((Float)afm2.anl()).floatValue();
                        break;
                    }
                    case 176: {
                        this.jim = ((Float)afm2.anl()).floatValue();
                        break;
                    }
                    case 1488: {
                        this.jhq.copyFrom(this.jht);
                        this.jht.copyFrom(((age)afm2.anl()).Position);
                        this.jhu.x = this.jht.x;
                        this.jhu.y = this.jht.z;
                        if (!this.jhq.equalsEpsilon(this.jht)) {
                            SFVector3 sFVector3 = ((age)afm2.anl()).cyx;
                            double d = this.jie.ctu().TotalTime;
                            if (SFDarkfallConfig.saf()) {
                                double d2 = d - this.inf;
                                if (nfi.aak(d2, 0.0)) {
                                    sFVector3 = new SFVector3();
                                } else {
                                    sFVector3 = SFVector3.subtract(this.jht, this.jhq);
                                    sFVector3.multiply((float)(1.0 / d2));
                                }
                                this.inf = d;
                            }
                            this.jif.aab(sFVector3 == null ? new SFVector3() : sFVector3, d);
                        }
                        this.jhy.acm(((age)afm2.anl()).Rotation);
                        this.jgy = this.jhy.shr();
                        break;
                    }
                    case 1296: {
                        this.dak = (Integer)afm2.anl();
                        break;
                    }
                    case 816: {
                        this.jgt = ((Float)afm2.anl()).floatValue();
                        break;
                    }
                    case 1344: {
                        this.jin = (Boolean)afm2.anl();
                        break;
                    }
                    default: {
                        if (afm2.getType() == jgn) {
                            this.jhc = ((Float)afm2.anl()).floatValue();
                            if (!(this.jhb > 0.0f)) break block0;
                            this.jhd = this.jhb / this.jhc;
                            break;
                        }
                        if (afm2.getType() == jgo) {
                            this.jhl = ((Float)afm2.anl()).floatValue();
                            if (!(this.jhk > 0.0f)) break block0;
                            this.jhm = this.jhk / this.jhl;
                            break;
                        }
                        if (afm2.getType() != jgp) break block0;
                        this.jib = ((Float)afm2.anl()).floatValue();
                        if (!(this.jia > 0.0f)) break block0;
                        this.jic = this.jia / this.jib;
                        break;
                    }
                }
                break;
            }
            default: {
                assert (false) : "Invalid EventType provided: " + n;
                break;
            }
        }
    }

    public float dpr() {
        return this.jil;
    }

    public float dps() {
        return this.jim;
    }

    private void aab(hfq hfq2) {
        if (hfq2.goz <= 0) {
            return;
        }
        if (hfq2.gqd == null) {
            return;
        }
        if (this.jih == null) {
            SFAIConstants.jaj.bro("handleAttributeChangedMessage() Null WiretapGUID. CleanedUp=" + this.CleanedUp);
            return;
        }
        if (!this.jih.equals(hfq2.aej())) {
            return;
        }
        this.aac(hfq2.goz, hfq2.gqd);
    }

    private void aab(hfr hfr2) {
        afm[] afmArray;
        if (hfr2.caq == null) {
            return;
        }
        if (this.jih == null) {
            SFAIConstants.jaj.bro("handleAttributeValueMessage() Null WiretapGUID. CleanedUp=" + this.CleanedUp);
            return;
        }
        if (!this.jih.equals(hfr2.aej())) {
            return;
        }
        for (afm afm2 : afmArray = hfr2.caq) {
            this.aac(1, afm2);
        }
        this.jgq = true;
        this.dvk = true;
    }

    private void aaa(fix fix2) {
        this.jhg = fix2.haw != 1;
        this.cmjm = "lifeMode " + fix2.haw;
    }

    public boolean dpt() {
        return this.jie.ctu().TotalTime < this.jii;
    }

    private void aaa(fme fme2) {
        assert (fme2 != null);
        bse bse2 = fme2.ahsd;
        if (bse2 == null) {
            assert (false);
            return;
        }
        SFGUID sFGUID = bse2.hjk;
        if (this.ijf.equals(sFGUID)) {
            return;
        }
        if (!this.ijf.equals(bse2.TargetObjectGUID)) {
            return;
        }
        int n = bse2.Type;
        switch (n) {
            case 8: {
                this.jii = this.jie.ctu().TotalTime + 60.0 * (0.5 + 0.5 * Math.random());
                if (!SFAIConstants.cdyo) break;
                int n2 = SFDarkfallConfig.sah() ? 1024 : this.GUID.getNodeID();
                SFGUID sFGUID2 = net.acu(bse2.hjk, n2);
                this.jie.ada(this.cwn(), sFGUID2);
                break;
            }
            case 4: {
                int n3 = SFDarkfallConfig.sah() ? 1024 : this.GUID.getNodeID();
                SFGUID sFGUID3 = net.acu(bse2.hjk, n3);
                SFAIMonsterTarget sFAIMonsterTarget = this.jie.ajq(sFGUID3);
                if (!this.dph() || sFAIMonsterTarget == null || !sFAIMonsterTarget.dph()) break;
                float f = 0.0f;
                if (bse2 instanceof bsc) {
                    f = Math.abs(((bsc)bse2).Magnitude);
                }
                if (this.ctn() - this.cto() < 10.0f) {
                    f = 0.0f;
                }
                if (f > 0.0f && this.jie.cti() > 0) {
                    this.jie.aad(sFAIMonsterTarget.cwn(), f);
                }
                if (!SFAIConstants.cdyo || !(f > 0.0f)) break;
                this.jie.aaa(this, sFAIMonsterTarget, f);
                break;
            }
            case 2: 
            case 3: {
                if (this.jid == SFAIMonsterTarget$SFAITargetType.SPAWN) {
                    SFAIInternalMessage sFAIInternalMessage = new SFAIInternalMessage(this.jho, this.jho, SFAIInternalMessage$SFAIInternalMessageTypes.EVENT_OCCURED);
                    sFAIInternalMessage.aag(bse2);
                    this.jie.aab(sFAIInternalMessage);
                    break;
                }
                SFGUID sFGUID4 = net.acu(sFGUID, this.GUID.getNodeID());
                this.jie.aaa(this, sFGUID4, -((bsc)bse2).Magnitude);
                break;
            }
            case 5: 
            case 6: 
            case 7: {
                SFGUID sFGUID5 = net.acu(sFGUID, this.GUID.getNodeID());
                this.jie.aaa(this, sFGUID5, bse2);
                this.jhg = true;
                this.cmjm = bsf.amb(bse2.Type);
                break;
            }
            case 9: {
                this.jhg = false;
                this.cmjm = "revived";
                break;
            }
        }
    }

    private void aaa(fjg fjg2) {
        this.jgw = fjg2.ahna;
    }

    private void aab(gdw gdw2) {
        if (this.jhi != null) {
            this.ijg = gdw2.nla;
            this.ijf = new SFGUID(net.dwi(this.ijg.getObjectSpaceGUID()), this.ijg.getObjectSpaceGUID(), this.ijg.getObjectGUID());
            this.jie.aax(this);
            this.dpv();
        }
    }

    private void aaa(ges ges2) {
        fjf fjf2 = (fjf)this.MessageDelegator.aap(23560, this.GUID, this.ijg);
        this.MessageDelegator.abd(fjf2);
    }

    private void aaa(gfa gfa2) {
        int n = gfa2.wym;
        switch (n) {
            case 0: {
                this.jig = SFAIMonsterTarget$SFAIWeaponWieldedType.NONE;
                break;
            }
            default: {
                if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugn) || SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugp)) {
                    this.jig = SFAIMonsterTarget$SFAIWeaponWieldedType.MAGIC;
                    break;
                }
                if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugq) || SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugo)) {
                    this.jig = SFAIMonsterTarget$SFAIWeaponWieldedType.MELEE;
                    break;
                }
                if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugr) || SFGamelogicInfo.sby().adz(n, SFResourceConstants.uge)) {
                    this.jig = SFAIMonsterTarget$SFAIWeaponWieldedType.RANGE;
                    break;
                }
                if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugw)) {
                    this.jig = SFAIMonsterTarget$SFAIWeaponWieldedType.THROW;
                    break;
                }
                if (!SFGamelogicInfo.sby().adz(n, SFResourceConstants.urk)) break;
                this.jig = SFAIMonsterTarget$SFAIWeaponWieldedType.MELEE;
            }
        }
    }

    private void aaa(msg msg2) {
        switch (msg2.bnec) {
            case 2: 
            case 11: {
                njv[] njvArray;
                float f = Float.MAX_VALUE;
                njv njv2 = null;
                for (njv njv3 : njvArray = msg2.bmhb) {
                    float f2 = njv3.Center.y;
                    if (!(f2 < f)) continue;
                    njv2 = njv3;
                    f = f2;
                }
                assert (njv2 != null);
                this.jgu = njv2.Radius;
            }
        }
    }

    private void aaa(msl msl2) {
        this.jgs = msl2.rou();
    }

    private void aaa(gyq gyq2) {
        SFGUID sFGUID;
        if (!gyq2.dho.equals(this.jho)) {
            return;
        }
        this.jhi = sFGUID = net.acv(this.jho, gyq2.adp);
        gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.GUID, this.jho);
        gdv2.cqr(1);
        gdv2.aiwr = true;
        this.MessageDelegator.abd(gdv2);
    }

    private void aaa(hfw hfw2) {
        if (hfw2.akmy == 1) {
            // empty if block
        }
    }

    private void dpu() {
        String[] stringArray = SFResourceConstants.bsl(this.jhx).split(" ");
        this.jhw = stringArray[0];
        this.jgz = stringArray[1];
    }

    private void dpv() {
        int[] nArray;
        int[] nArray2;
        assert (this.jih == null) : "The voices.... the voices in my head! Make them stop!";
        if (this.jid == SFAIMonsterTarget$SFAITargetType.SPAWN) {
            nArray2 = new int[]{2, 5, 6, 7, 9, 3, 8, 4};
            nArray = new int[]{352, jgn, 384, jgo, 400, jgp, 1488, 816, 208, 160, 176, 1328};
        } else {
            nArray2 = new int[]{5, 6, 7, 9, 2, 8, 4};
            nArray = new int[]{352, jgn, 384, jgo, 400, jgp, 1328, 1488, 1344, 4102, 11104};
        }
        this.jgx = nArray2;
        this.jgr = nArray;
        this.jih = this.MessageDelegator.kbu();
        dun dun2 = new dun();
        dun2.setGUID(this.jih);
        dun2.bdd(this.GUID);
        dun2.abi(this.jgr);
        hfo hfo2 = (hfo)this.MessageDelegator.aap(8193, this.GUID, this.ijg);
        hfo2.akmv = dun2;
        this.MessageDelegator.abd(hfo2);
        fmb fmb2 = (fmb)this.MessageDelegator.aap(12545, this.GUID, this.ijf);
        fmb2.ahsc = this.GUID;
        fmb2.msu = this.jgx;
        this.MessageDelegator.abd(fmb2);
        fiy fiy2 = (fiy)this.MessageDelegator.aap(23555, this.GUID, this.ijg);
        this.MessageDelegator.abd(fiy2);
        this.jhj = true;
        if (this.jid == SFAIMonsterTarget$SFAITargetType.SPAWN) {
            geo geo2 = (geo)this.MessageDelegator.aap(12289, this.GUID, this.ijg);
            geo2.aiph = SFPhysicalObject$Aspects.ASPECT_MODIFIERINFO_LIST.ordinal();
            geo2.pnz = 255;
            this.MessageDelegator.abd(geo2);
        } else {
            fza fza2 = (fza)this.MessageDelegator.aap(16385, this.GUID, this.ijg);
            fza2.aiph = 1;
            this.MessageDelegator.abd(fza2);
        }
    }

    void aaa(gvs gvs2) {
        gvt gvt2 = (gvt)this.MessageDelegator.aap(11077, this.GUID, gvs2.aej());
        this.MessageDelegator.aab(gvs2, gvt2);
        gvt2.Position = this.jht;
        this.MessageDelegator.abd(gvt2);
    }

    void aaa(erz erz2) {
        this.jik = erz2.azj();
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.abc((SFAIMonsterTarget)object);
    }
}

