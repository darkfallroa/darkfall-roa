// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingGroupTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$RelationTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ReportTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetObjectTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillController$ControllerOperationTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public abstract class loa
extends kor {
    private SFActiveSkill$SkillStates loG = null;
    private SFSkillConstants$BlockingTypes hTj = null;
    private SFSkillConstants$ReportTypes loH = null;
    private int bt = 0;
    private float loI = 0.0f;
    private dql loJ = null;
    private lfn[] loK = null;
    protected lfn[] dMO = null;
    protected hfv loL = null;
    private hda[] loM = null;
    protected lca loN = new lca();
    protected oe loO = null;
    protected int hQ = 0;
    protected boolean loP = false;
    protected boolean aNn = false;
    protected float loQ = 0.0f;
    private boolean Enabled;

    public final SFActiveSkill$SkillStates cnO() {
        return this.loG;
    }

    public final SFSkillConstants$BlockingTypes cnP() {
        return this.hTj;
    }

    public final void b(SFSkillConstants$BlockingTypes sFSkillConstants$BlockingTypes) {
        this.hTj = sFSkillConstants$BlockingTypes;
    }

    public final SFSkillConstants$ReportTypes cnQ() {
        return this.loH;
    }

    public final void a(SFSkillConstants$ReportTypes sFSkillConstants$ReportTypes) {
        this.loH = sFSkillConstants$ReportTypes;
    }

    public final int getFunctionType() {
        return this.bt;
    }

    public final void pA(int n2) {
        this.bt = n2;
    }

    public final float cnR() {
        return this.loI;
    }

    public final void kc(float f2) {
        this.loI = f2;
    }

    public final cyu[] asL() {
        if (this.loJ != null) {
            return this.loJ.asL();
        }
        return null;
    }

    public final void a(cyu[] cyuArray) {
        if (this.loJ == null) {
            this.loJ = new dql(this);
        }
        if (cyuArray != null) {
            for (int i2 = 0; i2 < cyuArray.length; ++i2) {
                if (!(cyuArray[i2] instanceof kbu)) continue;
                ((kbu)cyuArray[i2]).bn(this);
            }
        }
        this.loJ.a(cyuArray);
    }

    public final lfn[] cnS() {
        return this.loK;
    }

    public final void a(lfn[] lfnArray) {
        assert (lfnArray != null);
        assert (this.loK == null);
        this.loK = lfnArray;
        int n2 = this.loK.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.loK[i2].n(this);
        }
    }

    public final lfn[] cnT() {
        return this.dMO;
    }

    public final void b(lfn[] lfnArray) {
        assert (lfnArray != null);
        assert (this.dMO == null);
        this.dMO = lfnArray;
        int n2 = this.dMO.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.dMO[i2].n(this);
        }
    }

    public final hfv cnU() {
        return this.loL;
    }

    public final void b(hfv hfv2) {
        this.loL = hfv2;
    }

    public final hda[] cnV() {
        return this.loM;
    }

    public final void a(hda[] hdaArray) {
        this.loM = hdaArray;
    }

    public final epi[] asM() {
        if (this.loJ != null) {
            return this.loJ.asM();
        }
        return null;
    }

    public final void a(epi[] epiArray) {
        if (this.loJ == null) {
            this.loJ = new dql(this);
        }
        this.loJ.a(epiArray);
    }

    public final lca cnW() {
        return this.loN;
    }

    public final oe cnX() {
        return this.loO;
    }

    public final int BO() {
        return this.hQ;
    }

    public final float cnY() {
        return this.loQ;
    }

    public final lai atT() {
        return this.HM.bWI().atT();
    }

    public final hdb atU() {
        return this.HM.bWI().atU();
    }

    public final void cnZ() {
        if (this.coa()) {
            this.HM.l(this);
        }
        this.b(SFSkillConstants$SkillPartTypes.SKILLPART_SKILL_FAILED);
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.iGL) {
            if (this.loL != null) {
                dkh.c(5, "SFActiveSkill", "initialize() Subskill '" + this.getName() + "' should not have a skillcontroller.");
                assert (false);
            }
        } else if (this.loL == null) {
            dkh.c(5, "SFActiveSkill", "initialize() Skill '" + this.getName() + "' is missing a skillcontroller.");
            assert (false);
        }
        this.loG = SFActiveSkill$SkillStates.IDLE;
    }

    @Override
    public final boolean isEnabled() {
        this.refresh();
        return this.Enabled;
    }

    public final boolean coa() {
        switch (this.loH) {
            case REPORT_SKILL_FAILURE: 
            case REPORT_SKILL_FAILURE_AND_SUCCESS: {
                return true;
            }
        }
        return false;
    }

    public final boolean cob() {
        switch (this.loH) {
            case REPORT_SKILL_FAILURE_AND_SUCCESS: {
                return true;
            }
        }
        return false;
    }

    public final boolean coc() {
        return this.loG != SFActiveSkill$SkillStates.IDLE;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 4354: {
                this.a((dzr)sFMessageBase);
                break;
            }
            case 4357: {
                this.a((idt)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public final void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (this.loG != SFActiveSkill$SkillStates.IDLE) {
            this.col();
        }
    }

    @Override
    public void a(kcf kcf2, boolean bl2) {
        gty gty2;
        int n2;
        int n3;
        super.a(kcf2, bl2);
        if (!bl2 && knm.kBO) {
            return;
        }
        if (this.loK != null) {
            n3 = this.loK.length;
            for (n2 = 0; n2 < n3; ++n2) {
                if (!(this.loK[n2] instanceof gty) || !lft.Ku((gty2 = (gty)this.loK[n2]).br())) continue;
                gty2.bjx();
            }
        }
        if (this.dMO != null) {
            n3 = this.dMO.length;
            for (n2 = 0; n2 < n3; ++n2) {
                if (!(this.dMO[n2] instanceof gty) || !lft.Ku((gty2 = (gty)this.dMO[n2]).br())) continue;
                gty2.bjx();
            }
        }
    }

    @Override
    public final String jK() {
        return super.jK() + " SessionID=" + this.hQ;
    }

    @Override
    protected void a(kor kor2) {
        int n2;
        int n3;
        Object[] objectArray;
        super.a(kor2);
        loa loa2 = (loa)kor2;
        loa2.b(this.hTj);
        loa2.a(this.loH);
        loa2.pA(this.bt);
        loa2.kc(this.loI);
        if (this.loJ != null) {
            this.loJ.f(loa2);
        }
        if (this.dMO != null) {
            objectArray = new lfn[this.dMO.length];
            n3 = this.dMO.length;
            for (n2 = 0; n2 < n3; ++n2) {
                objectArray[n2] = this.dMO[n2].ckX();
            }
            loa2.b((lfn[])objectArray);
        }
        if (this.loL != null) {
            loa2.b(this.loL.bpx());
        }
        if (this.loM != null) {
            objectArray = new hda[this.loM.length];
            n3 = objectArray.length;
            for (n2 = 0; n2 < n3; ++n2) {
                objectArray[n2] = this.loM[n2].box();
            }
            loa2.a((hda[])objectArray);
        }
    }

    protected void ce() {
        int n2;
        int n3;
        if (arc.fe(this.SkillType)) {
            // empty if block
        }
        this.loG = SFActiveSkill$SkillStates.IDLE;
        this.loP = false;
        this.loN.reset();
        this.loO = null;
        this.hQ = 0;
        this.loQ = 0.0f;
        this.aNn = false;
        if (this.loK != null) {
            n3 = this.loK.length;
            for (n2 = 0; n2 < n3; ++n2) {
                this.loK[n2].reset();
            }
        }
        if (this.dMO != null) {
            n3 = this.dMO.length;
            for (n2 = 0; n2 < n3; ++n2) {
                this.dMO[n2].reset();
            }
        }
        if (this.loM != null) {
            n3 = this.loM.length;
            for (n2 = 0; n2 < n3; ++n2) {
                assert (this.loM[n2] != null);
                if (this.loM[n2] instanceof bdk) {
                    ((bdk)this.loM[n2]).cm(false);
                }
                if (!this.loM[n2].bov()) continue;
                if (this.loM[n2].Ic() != null) {
                    this.a(this.loM[n2].Ic(), this.loM[n2].bos(), false);
                } else {
                    dkh.c(5, "SFActiveSkill", "resetSkill() SkillTimer is created but TimerGUID is null in skill '" + this.getName() + "'");
                    dkh.c(5, "SFActiveSkill", "resetSkill() " + this.loM[n2]);
                }
                this.loM[n2].reset();
            }
        }
    }

    protected void ZO() {
    }

    protected boolean aIK() {
        return false;
    }

    protected final SFGUID gE(SFGUID sFGUID) {
        assert (this.cdE());
        return bvd.d(this.GUID.getNodeID(), sFGUID);
    }

    protected void Ne() {
    }

    protected final void cod() {
        if (this.dMO == null || knm.kCc) {
            return;
        }
        if (Xl.isDescendant(this.SkillType, arc.aSL) && this.HM.bWI() instanceof beo) {
            this.cog();
        } else {
            this.cof();
        }
    }

    protected void ZP() {
    }

    protected void ZQ() {
    }

    protected int coe() {
        if (Xl.isDescendant(this.SkillType, arc.aRZ)) {
            return this.HM.bWI().atA().fmA;
        }
        if (Xl.isDescendant(this.SkillType, arc.aSL)) {
            return this.HM.bWI().atA().fmA;
        }
        return this.SkillType;
    }

    private void cof() {
        int n2 = this.dMO.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!(this.dMO[i2] instanceof aek)) continue;
            ((aek)((Object)this.dMO[i2])).P();
        }
    }

    private void cog() {
        int n2;
        boolean bl2 = lgv.d((beo)this.HM.bWI());
        if (!bl2) {
            this.cof();
            return;
        }
        int n3 = 0;
        int n4 = this.dMO.length;
        for (n2 = 0; n2 < n4; ++n2) {
            gty gty2;
            if (!(this.dMO[n2] instanceof gty) || (gty2 = (gty)this.dMO[n2]).bjw() == null || !lft.Kv(gty2.br())) continue;
            ++n3;
        }
        if (n3 == 0) {
            this.cof();
            return;
        }
        n2 = (int)(lbh.ckg().nextFloat() * (float)n3);
        n4 = 0;
        int n5 = this.dMO.length;
        for (int i2 = 0; i2 < n5; ++i2) {
            if (!(this.dMO[i2] instanceof aek)) continue;
            if (this.dMO[i2] instanceof gty) {
                gty gty3 = (gty)this.dMO[i2];
                if (gty3.bjw() == null) continue;
                if (lft.Kv(gty3.br())) {
                    if (n4 == n2) {
                        gty3.bjz();
                    } else {
                        gty3.P();
                    }
                    ++n4;
                    continue;
                }
            }
            ((aek)((Object)this.dMO[i2])).P();
        }
    }

    private boolean coh() {
        assert (this.Initialized);
        keb keb2 = this.HM.bWI().iH().LI();
        if (!keb2.isAlive()) {
            return false;
        }
        if (Xl.isDescendant(this.SkillType, arc.aRZ)) {
            if (keb2.bXK() != 2) {
                return false;
            }
            if (keb2.bXY() && Xl.isDescendant(this.SkillType, arc.aUc)) {
                return this.k(keb2);
            }
            return this.m(keb2);
        }
        if (Xl.isDescendant(this.SkillType, arc.aSL)) {
            if (keb2.bXK() != 3) {
                return false;
            }
            if (keb2.bYc()) {
                return false;
            }
            return this.l(keb2);
        }
        if (Xl.isDescendant(this.SkillType, arc.aSD)) {
            if (Xl.isDescendant(this.SkillType, arc.aSU)) {
                return true;
            }
            return !keb2.bYc();
        }
        if (Xl.isDescendant(this.SkillType, arc.aSE)) {
            return true;
        }
        if (Xl.isDescendant(this.SkillType, arc.aSG)) {
            return true;
        }
        if (Xl.isDescendant(this.SkillType, arc.aSI)) {
            return true;
        }
        if (Xl.isDescendant(this.SkillType, arc.aSC)) {
            if (keb2.bXK() != 2) {
                return false;
            }
            imm imm2 = this.HM.bWI().atA();
            if (imm2.ahJ <= 0) {
                return false;
            }
            assert (imm2.fmA > 0);
            assert (imm2.iXf > 0);
            return imm2.EU();
        }
        return false;
    }

    private boolean k(keb keb2) {
        lyl lyl2;
        if (keb2.aYG() == 1) {
            return true;
        }
        return this.HM.bWI() instanceof knc && (lyl2 = (lyl)this.HM.bWI().iH()).csc().bdt();
    }

    private boolean l(keb keb2) {
        assert (keb2 != null);
        if (keb2.bXJ() == 4) {
            return false;
        }
        int n2 = this.HM.bWI().atA().fmA;
        if (n2 <= 0) {
            return false;
        }
        return Xl.isDescendant(this.SkillType, n2);
    }

    private boolean m(keb keb2) {
        assert (keb2 != null);
        imm imm2 = this.HM.bWI().atA();
        if (imm2.ahJ <= 0) {
            return false;
        }
        assert (imm2.fmA > 0);
        assert (imm2.iXf > 0);
        if (Xl.isDescendant(this.SkillType, arc.aRO)) {
            return imm2.EU();
        }
        if (Xl.isDescendant(this.SkillType, arc.aRP)) {
            return imm2.EU();
        }
        if (!Xl.isDescendant(this.SkillType, imm2.iXf)) {
            return false;
        }
        if (!imm2.bGd()) {
            return false;
        }
        int n2 = imm2.fmA;
        if (Xl.isDescendant(this.SkillType, arc.aRQ)) {
            if (Xl.isDescendant(this.SkillType, arc.aRO)) {
                return keb2.bXK() == 2;
            }
            if (Xl.isDescendant(this.SkillType, arc.aUc)) {
                return keb2.bXY();
            }
            if (keb2.bXY()) {
                return Xl.isDescendant(this.SkillType, n2);
            }
            if (Xl.isDescendant(this.SkillType, n2)) {
                return true;
            }
            int n3 = lji.a(n2, SFSkillConstants$RelationTypes.SPECIAL_ATTACKS_SKILL);
            if (n3 <= 0) {
                return false;
            }
            return Xl.isDescendant(this.SkillType, n3);
        }
        if (Xl.isDescendant(this.SkillType, arc.aRE)) {
            if (Xl.isDescendant(this.SkillType, n2)) {
                return true;
            }
            int n4 = lji.a(n2, SFSkillConstants$RelationTypes.SPECIAL_ATTACKS_SKILL);
            if (n4 <= 0) {
                return false;
            }
            return Xl.isDescendant(this.SkillType, n4);
        }
        if (Xl.isDescendant(this.SkillType, arc.aRY)) {
            return true;
        }
        if (Xl.isDescendant(this.SkillType, arc.aRR)) {
            return SFInventoryConstants$WeaponTypes.isNaturalWeapon(imm2.bGh());
        }
        return false;
    }

    private void refresh() {
        boolean bl2 = this.coh();
        if (bl2 != this.Enabled) {
            this.Enabled = bl2;
        }
    }

    public final boolean coi() {
        assert (this.loG != null);
        return this.loG == SFActiveSkill$SkillStates.IDLE;
    }

    public final boolean coj() {
        assert (this.loG != null);
        switch (this.loG) {
            case IDLE: {
                return false;
            }
            case CHARGING: 
            case AWAITING_STOP_MESSAGE: 
            case POST_ATTACK: {
                return true;
            }
            case PRE_ATTACK: 
            case PERFORMING: {
                assert (this.loL != null);
                return this.loL.hWJ == SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_START_CHARGING ? this.loL.hWK == SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_STOP_SKILL : this.loL.hWJ == SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_START_SKILL && this.loL.hWK == SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_STOP_SKILL;
            }
        }
        return false;
    }

    public final boolean cok() {
        assert (this.loG != null);
        return this.loG == SFActiveSkill$SkillStates.PERFORMING;
    }

    public abstract boolean aIG();

    public final void col() {
        if (this.loG == SFActiveSkill$SkillStates.IDLE) {
            return;
        }
        if (this.loG == SFActiveSkill$SkillStates.PERFORMING) {
            this.pb(false);
        } else {
            this.com();
        }
    }

    public final void b(es es2) {
        SFActiveSkill$SkillStates sFActiveSkill$SkillStates;
        if (es2.SkillType <= 0) {
            dkh.c(5, "SFActiveSkill", "handleStateChangeMessage() SkillType is invalid.");
            return;
        }
        if (es2.hQ <= 0) {
            dkh.c(5, "SFActiveSkill", "handleStateChangeMessage() SessionID is invalid.");
            return;
        }
        if (es2.hR < 0) {
            dkh.c(5, "SFActiveSkill", "handleStateChangeMessage() SkillState is invalid.");
            return;
        }
        if (this.loP) {
            this.loP = false;
        }
        if ((sFActiveSkill$SkillStates = SFActiveSkill$SkillStates.getSkillState(es2.hR)) == null) {
            dkh.c(5, "SFActiveSkill", "handleStateChangeMessage() Invalid skillstate provided: " + es2.hR);
            return;
        }
        if (es2.hS) {
            if (es2.Position == null) {
                dkh.c(5, "SFActiveSkill", "handleStateChangeMessage() Position is null.");
                return;
            }
            if (es2.Rotation == null) {
                dkh.c(5, "SFActiveSkill", "handleStateChangeMessage() Rotation is null.");
                return;
            }
            if (es2.hT <= 0.0) {
                dkh.c(5, "SFActiveSkill", "handleStateChangeMessage() Time is invalid.");
                return;
            }
            if (es2.hR != SFActiveSkill$SkillStates.PERFORMING.ordinal()) {
                dkh.c(5, "SFActiveSkill", "handleStateChangeMessage() ViewData should only be provided when entering state PERFORMING.");
                return;
            }
            this.loN.hS = true;
            this.loN.brV = es2.Position;
            this.loN.brW = es2.Rotation;
            this.loN.hT = es2.hT;
        }
        block0 : switch (this.loG) {
            case CHARGING: {
                switch (sFActiveSkill$SkillStates) {
                    case PRE_ATTACK: {
                        this.a(SFActiveSkill$SkillStates.PRE_ATTACK, false);
                        break block0;
                    }
                    case PERFORMING: {
                        this.hG(false);
                        this.a(SFActiveSkill$SkillStates.PERFORMING, false);
                        break block0;
                    }
                }
                this.c(this.cnO(), sFActiveSkill$SkillStates);
                return;
            }
            case AWAITING_STOP_MESSAGE: {
                switch (sFActiveSkill$SkillStates) {
                    case PRE_ATTACK: {
                        this.a(SFActiveSkill$SkillStates.PRE_ATTACK, false);
                        break block0;
                    }
                    case PERFORMING: {
                        this.hG(false);
                        this.a(SFActiveSkill$SkillStates.PERFORMING, false);
                        break block0;
                    }
                }
                this.c(this.cnO(), sFActiveSkill$SkillStates);
                return;
            }
            case PRE_ATTACK: {
                switch (sFActiveSkill$SkillStates) {
                    case PERFORMING: {
                        this.a(SFActiveSkill$SkillStates.PERFORMING, false);
                        break block0;
                    }
                }
                this.c(this.cnO(), sFActiveSkill$SkillStates);
                return;
            }
            case PERFORMING: {
                switch (sFActiveSkill$SkillStates) {
                    case IDLE: {
                        this.a(SFActiveSkill$SkillStates.POST_ATTACK, false);
                        break block0;
                    }
                    case POST_ATTACK: {
                        this.a(SFActiveSkill$SkillStates.POST_ATTACK, false);
                        break block0;
                    }
                }
                this.c(this.cnO(), sFActiveSkill$SkillStates);
                return;
            }
            case POST_ATTACK: {
                if (!this.cdE()) break;
                dkh.c(5, "SFActiveSkill", "handleStateChangeMessage() ServerSkill '" + this.getName() + "' received message in unhandled state.");
                dkh.c(5, "SFActiveSkill", "handleStateChangeMessage() CurrentState='" + (Object)((Object)this.loG) + "' NewState=" + (Object)((Object)sFActiveSkill$SkillStates));
                break;
            }
            default: {
                dkh.c(5, "SFActiveSkill", "handleStateChangeMessage() Skill '" + this.getName() + "' received message in unhandled state.");
                dkh.c(5, "SFActiveSkill", "handleStateChangeMessage() CurrentState='" + (Object)((Object)this.loG) + "' NewState=" + (Object)((Object)sFActiveSkill$SkillStates));
                return;
            }
        }
    }

    public final void e(cgs cgs2) {
        assert (this.Initialized);
        assert (this.loG == SFActiveSkill$SkillStates.IDLE);
        assert (this.loL != null);
        assert (!this.iGL);
        if (cgs2 != null) {
            if ((cgs2.ConfigType & 1) > 0) {
                if (cgs2.aYJ == null) {
                    dkh.c(5, "SFActiveSkill", "startSkill() ActiveDirections array is null.");
                    return;
                }
                this.loN.aYJ = cgs2.aYJ;
            }
            if ((cgs2.ConfigType & 2) > 0) {
                this.loN.dDN = cgs2.dDN;
            }
            if ((cgs2.ConfigType & 4) > 0) {
                if (cgs2.TargetObjectGUID == null) {
                    dkh.c(5, "SFActiveSkill", "startSkill() TargetObjectGUID is null.");
                    return;
                }
                this.loN.TargetObjectGUID = this.cdE() ? (cgs2.TargetObjectGUID.equals(bvd.cVR) ? cgs2.TargetObjectGUID : this.gE(cgs2.TargetObjectGUID)) : cgs2.TargetObjectGUID;
                if ((cgs2.ConfigType & 8) > 0) {
                    if (cgs2.IU == null) {
                        dkh.c(5, "SFActiveSkill", "startSkill() TargetMeshObjectGUID is null.");
                        return;
                    }
                    if (cgs2.TargetPosition == null) {
                        dkh.c(5, "SFActiveSkill", "startSkill() TargetPosition is null.");
                        return;
                    }
                    this.loN.IU = this.cdE() ? this.gE(cgs2.IU) : cgs2.IU;
                    this.loN.TargetResourceType = cgs2.TargetResourceType;
                    this.loN.TargetPosition = cgs2.TargetPosition;
                }
            }
            if ((cgs2.ConfigType & 0x10) > 0) {
                if (cgs2.dBD <= 0) {
                    dkh.c(5, "SFActiveSkill", "startSkill() CraftingResourceType is invalid.");
                    return;
                }
                if (cgs2.dBE < 0 || cgs2.dBE > 100) {
                    dkh.c(5, "SFActiveSkill", "startSkill() CraftingRestartCount is invalid.");
                    return;
                }
                this.loN.dBD = cgs2.dBD;
                this.loN.dBE = cgs2.dBE;
            }
            if ((cgs2.ConfigType & 0x20) > 0) {
                if (cgs2.Position == null) {
                    dkh.c(5, "SFActiveSkill", "startSkill() Position is null.");
                    return;
                }
                if (cgs2.Rotation == null) {
                    dkh.c(5, "SFActiveSkill", "startSkill() Rotation is null.");
                    return;
                }
                if (cgs2.hT <= 0.0) {
                    dkh.c(5, "SFActiveSkill", "startSkill() Time is invalid.");
                    return;
                }
                this.loN.hS = true;
                this.loN.brV = cgs2.Position;
                this.loN.brW = cgs2.Rotation;
                this.loN.hT = cgs2.hT;
            }
            if ((cgs2.ConfigType & 0x40) > 0) {
                if (cgs2.aGP == null) {
                    dkh.c(5, "SFActiveSkill", "startSkill() FlyingStates array is null.");
                    return;
                }
                this.loN.aGP = cgs2.aGP;
            }
        }
        if (!this.cot()) {
            this.loN.reset();
            this.c(cgs2);
            this.cov();
            return;
        }
        assert (this.hQ == 0) : this.toString();
        if (this.cdE()) {
            assert (cgs2 != null) : this.toString();
            this.hQ = cgs2.hQ;
        } else {
            this.hQ = this.HM.BO();
        }
        if (arc.fe(this.SkillType)) {
            // empty if block
        }
        if (this.hTj != SFSkillConstants$BlockingTypes.BLOCK_NOTHING) {
            this.HM.a(this.SkillType, this.hTj);
        }
        this.a(cgs2);
        switch (this.loL.hWJ) {
            case CONTROLLER_OPERATION_START_CHARGING: {
                this.a(SFActiveSkill$SkillStates.CHARGING, false);
                break;
            }
            case CONTROLLER_OPERATION_START_SKILL: {
                this.a(SFActiveSkill$SkillStates.PRE_ATTACK, false);
                break;
            }
            default: {
                return;
            }
        }
    }

    public void a(aow aow2) {
        assert (this.Initialized);
        assert (this.loG != SFActiveSkill$SkillStates.IDLE);
        block0 : switch (this.cnO()) {
            case CHARGING: {
                switch (this.loL.hWK) {
                    case CONTROLLER_OPERATION_IGNORE: {
                        break block0;
                    }
                    case CONTROLLER_OPERATION_START_SKILL: {
                        if (aow2 != null && aow2.aNm) {
                            this.col();
                            return;
                        }
                        if (this.loQ == 1.0f) {
                            this.b(SFActiveSkill$SkillStates.PRE_ATTACK);
                            return;
                        }
                        jvp jvp2 = (jvp)this.loL;
                        this.loQ = this.HM.bWR().kL();
                        if (this.loQ < jvp2.jSM) {
                            if (jvp2.jSN) {
                                this.com();
                                break block0;
                            }
                            this.b(SFActiveSkill$SkillStates.AWAITING_CHARGINGTIMER_TIMEOUT);
                            return;
                        }
                        this.b(SFActiveSkill$SkillStates.PRE_ATTACK);
                        break block0;
                    }
                    case CONTROLLER_OPERATION_STOP_SKILL: {
                        this.com();
                        break block0;
                    }
                }
                return;
            }
            case AWAITING_STOP_MESSAGE: {
                if (this.loL.hWK != SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_START_SKILL) {
                    // empty if block
                }
                if (aow2 != null && aow2.aNm) {
                    this.col();
                    break;
                }
                this.b(SFActiveSkill$SkillStates.PRE_ATTACK);
                break;
            }
            case PERFORMING: {
                this.jZ();
                break;
            }
            case POST_ATTACK: {
                break;
            }
            default: {
                this.com();
            }
        }
    }

    public final void c(kfh kfh2) {
        assert (this.Initialized);
        assert (this.loG == SFActiveSkill$SkillStates.PERFORMING);
        if (kfh2 == null) {
            return;
        }
        if (kfh2.ConfigType <= 0) {
            return;
        }
        boolean bl2 = false;
        if ((kfh2.ConfigType & 1) > 0) {
            if (kfh2.aYJ == null) {
                return;
            }
            if (this.loN.i(kfh2.aYJ)) {
                this.loN.aYJ = kfh2.aYJ;
                bl2 = true;
            }
        }
        if ((kfh2.ConfigType & 2) > 0 && this.loN.dDN != kfh2.dDN) {
            this.loN.dDN = kfh2.dDN;
            bl2 = true;
            if (this.loN.dDN) {
                // empty if block
            }
        }
        if ((kfh2.ConfigType & 0x40) > 0) {
            if (kfh2.aGP == null) {
                return;
            }
            this.loN.aGP = kfh2.aGP;
        }
        if (bl2) {
            this.a(kfh2);
            this.gf(kfh2.ConfigType);
        }
    }

    protected void c(cgs cgs2) {
    }

    protected void a(cgs cgs2) {
        this.HM.bWI().d(this);
    }

    protected void aIM() {
    }

    protected void Ei() {
    }

    protected void a(kfh kfh2) {
    }

    protected final void jZ() {
        this.pb(true);
    }

    protected final void pb(boolean bl2) {
        assert (this.loG == SFActiveSkill$SkillStates.PERFORMING);
        this.Ei();
        this.a(SFActiveSkill$SkillStates.POST_ATTACK, bl2);
    }

    protected void gf(int n2) {
    }

    private void com() {
        switch (this.loG) {
            case CHARGING: 
            case AWAITING_STOP_MESSAGE: 
            case AWAITING_CHARGINGTIMER_TIMEOUT: {
                hda hda2 = this.k(SFSkillConstants$SkillPartTypes.SKILLPART_CHARGING);
                if (hda2 == null) break;
                assert (!hda2.bov());
                assert (hda2.Ic() == null);
                this.hG(true);
                break;
            }
            case PRE_ATTACK: {
                bdk bdk2 = (bdk)this.k(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK);
                if (bdk2 != null) {
                    if (bdk2.bov()) {
                        assert (bdk2.Ic() != null);
                        this.a(bdk2.Ic(), bdk2.bos(), false);
                        bdk2.reset();
                    } else assert (bdk2.Ic() == null);
                }
                this.aIJ();
                break;
            }
            case POST_ATTACK: {
                bdk bdk3 = (bdk)this.k(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK);
                if (bdk3 != null) {
                    if (bdk3.bov()) {
                        assert (bdk3.Ic() != null);
                        this.a(bdk3.Ic(), bdk3.bos(), false);
                        bdk3.reset();
                    } else assert (bdk3.Ic() == null);
                }
                this.aII();
                break;
            }
            default: {
                dkh.c(5, "SFActiveSkill", "stopRunningSkill() Stopping skill '" + this.getName() + "' in unhandled state: " + this.coo());
                assert (false);
                break;
            }
        }
        this.a(SFActiveSkill$SkillStates.IDLE, false);
    }

    public final void con() {
        assert (this.loG != null);
        assert (this.loG != SFActiveSkill$SkillStates.IDLE);
        assert (!this.cdE());
        if (this.loG != SFActiveSkill$SkillStates.PRE_ATTACK) {
            dkh.c(5, "SFActiveSkill", "performStateChange() Skill '" + this.getName() + "' is in invalid state: " + (Object)((Object)this.loG));
            return;
        }
        bdk bdk2 = (bdk)this.k(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK);
        if (bdk2 == null) {
            dkh.c(5, "SFActiveSkill", "performStateChange() No attack skilltimer found in skill '" + this.getName() + "'");
            assert (false);
        } else if (bdk2.bov()) {
            if (!bdk2.JG()) {
                assert (bdk2.Ic() != null);
                this.a(bdk2.Ic(), bdk2.bos(), false);
                bdk2.reset();
            }
        } else {
            dkh.c(5, "SFActiveSkill", "performStateChange() Attack skilltimer is not created for skill '" + this.getName() + "'");
        }
        this.b(SFActiveSkill$SkillStates.PERFORMING);
    }

    protected final void b(SFActiveSkill$SkillStates sFActiveSkill$SkillStates) {
        this.a(sFActiveSkill$SkillStates, true);
    }

    protected final void a(SFActiveSkill$SkillStates sFActiveSkill$SkillStates, boolean bl2) {
        assert (this.loG != null);
        assert (sFActiveSkill$SkillStates != null);
        if (this.loG == sFActiveSkill$SkillStates) {
            dkh.c(5, "SFActiveSkill", "enterState() Skill='" + this.getName() + "' is already in new state.");
            dkh.c(5, "SFActiveSkill", "enterState() ServerSkill=" + this.cdE() + " CurrentState=" + (Object)((Object)this.loG) + " NewState=" + (Object)((Object)sFActiveSkill$SkillStates));
            return;
        }
        if (this.cdE()) {
            // empty if block
        }
        if (bl2 && this.a(this.loG, sFActiveSkill$SkillStates)) {
            this.loP = true;
            return;
        }
        block0 : switch (this.loG) {
            case IDLE: {
                switch (sFActiveSkill$SkillStates) {
                    case CHARGING: {
                        this.pe(bl2);
                        break block0;
                    }
                    case PRE_ATTACK: {
                        this.pf(bl2);
                        break block0;
                    }
                    case PERFORMING: {
                        this.fc(bl2);
                        break block0;
                    }
                }
                this.c(this.loG, sFActiveSkill$SkillStates);
                return;
            }
            case CHARGING: {
                switch (sFActiveSkill$SkillStates) {
                    case IDLE: {
                        this.l(bl2, false);
                        break block0;
                    }
                    case AWAITING_CHARGINGTIMER_TIMEOUT: {
                        this.pc(bl2);
                        break block0;
                    }
                    case AWAITING_STOP_MESSAGE: {
                        this.pd(bl2);
                        break block0;
                    }
                    case PRE_ATTACK: {
                        this.pf(bl2);
                        break block0;
                    }
                    case PERFORMING: {
                        this.fc(bl2);
                        break block0;
                    }
                }
                this.c(this.loG, sFActiveSkill$SkillStates);
                return;
            }
            case AWAITING_CHARGINGTIMER_TIMEOUT: {
                switch (sFActiveSkill$SkillStates) {
                    case IDLE: {
                        this.l(bl2, false);
                        break block0;
                    }
                    case PRE_ATTACK: {
                        this.pf(bl2);
                        break block0;
                    }
                    case PERFORMING: {
                        this.fc(bl2);
                        break block0;
                    }
                }
                this.c(this.loG, sFActiveSkill$SkillStates);
                return;
            }
            case AWAITING_STOP_MESSAGE: {
                switch (sFActiveSkill$SkillStates) {
                    case IDLE: {
                        this.l(bl2, false);
                        break block0;
                    }
                    case PRE_ATTACK: {
                        this.pf(bl2);
                        break block0;
                    }
                    case PERFORMING: {
                        this.fc(bl2);
                        break block0;
                    }
                }
                this.c(this.loG, sFActiveSkill$SkillStates);
                return;
            }
            case PRE_ATTACK: {
                switch (sFActiveSkill$SkillStates) {
                    case IDLE: {
                        this.l(bl2, false);
                        break block0;
                    }
                    case PERFORMING: {
                        this.fc(bl2);
                        break block0;
                    }
                }
                this.c(this.loG, sFActiveSkill$SkillStates);
                return;
            }
            case PERFORMING: {
                switch (sFActiveSkill$SkillStates) {
                    case IDLE: {
                        this.l(bl2, true);
                        break block0;
                    }
                    case POST_ATTACK: {
                        this.fd(bl2);
                        break block0;
                    }
                }
                this.c(this.loG, sFActiveSkill$SkillStates);
                return;
            }
            case POST_ATTACK: {
                switch (sFActiveSkill$SkillStates) {
                    case IDLE: {
                        this.l(bl2, true);
                        break block0;
                    }
                }
                this.c(this.loG, sFActiveSkill$SkillStates);
                return;
            }
            default: {
                return;
            }
        }
    }

    protected final String coo() {
        return this.loG.name();
    }

    protected void b(SFActiveSkill$SkillStates sFActiveSkill$SkillStates, SFActiveSkill$SkillStates sFActiveSkill$SkillStates2) {
    }

    protected final void c(SFActiveSkill$SkillStates sFActiveSkill$SkillStates) {
        assert (sFActiveSkill$SkillStates != null);
        if (this.cdE()) {
            // empty if block
        }
        this.b(this.loG, sFActiveSkill$SkillStates);
        this.loG = sFActiveSkill$SkillStates;
    }

    protected abstract boolean a(SFActiveSkill$SkillStates var1, SFActiveSkill$SkillStates var2);

    protected void hG(boolean bl2) {
        assert (this.loL instanceof jvp);
        this.a(SFSkillConstants$SkillPartTypes.SKILLPART_CHARGING, true);
        this.HM.bWR().kM();
    }

    protected void aII() {
    }

    protected void aIJ() {
    }

    private void pc(boolean bl2) {
        this.c(SFActiveSkill$SkillStates.AWAITING_CHARGINGTIMER_TIMEOUT);
    }

    private void pd(boolean bl2) {
        this.c(SFActiveSkill$SkillStates.AWAITING_STOP_MESSAGE);
    }

    private void pe(boolean bl2) {
        assert (this.loL instanceof jvp);
        this.c(SFActiveSkill$SkillStates.CHARGING);
        double d2 = this.i(SFSkillConstants$SkillPartTypes.SKILLPART_CHARGING);
        if (d2 <= 0.0) {
            this.com();
            return;
        }
        if (knm.kBR) {
            d2 = 0.5;
        }
        jvp jvp2 = (jvp)this.loL;
        this.HM.bWR().a(this, d2, jvp2.jSM, jvp2.HR);
        this.b(SFSkillConstants$SkillPartTypes.SKILLPART_CHARGING);
    }

    private void l(boolean bl2, boolean bl3) {
        lzs lzs2;
        this.c(SFActiveSkill$SkillStates.IDLE);
        this.aIM();
        if (this.hTj != SFSkillConstants$BlockingTypes.BLOCK_NOTHING) {
            this.HM.b(this.SkillType, this.hTj);
        }
        if (bl3 && !this.aNn && (lzs2 = (lzs)this.k(SFSkillConstants$SkillPartTypes.SKILLPART_BLOCKING_RESTART)) != null) {
            double d2 = this.b(lzs2);
            if (d2 <= 0.0) {
                dkh.c(5, "SFActiveSkill", "enterStateIdle() TimerLength is invalid for restart blockingtimer for skill '" + this.getName() + "'");
            } else {
                if (knm.kBV) {
                    d2 = 0.5;
                }
                this.HM.a(this.SkillType, d2, this.SkillType);
            }
            if (lzs2.emb != SFSkillConstants$BlockingGroupTypes.BLOCK_ONLY_SELF) {
                d2 = djw.c((kor)this, lzs2.lEu);
                if (d2 <= 0.0) {
                    dkh.c(5, "SFActiveSkill", "enterStateIdle() BlockingGroupTimerLength is invalid for restart blockingtimer for skill '" + this.getName() + "'");
                } else {
                    if (knm.kBV) {
                        d2 = 0.5;
                    }
                    this.HM.a(this.SkillType, d2, lzs2.emb, true);
                }
            }
        }
        this.ce();
        if (!this.cdE()) {
            this.atT().cjE().li(this.SkillType);
        }
    }

    protected void fc(boolean bl2) {
        this.c(SFActiveSkill$SkillStates.PERFORMING);
        this.cod();
        this.b(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
        this.Ne();
        this.a(SFActiveSkill$SkillStates.POST_ATTACK, bl2);
    }

    protected void fd(boolean bl2) {
        if (this.JG()) {
            bdk bdk2 = (bdk)this.k(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK);
            if (bdk2.JH()) {
                this.a(SFActiveSkill$SkillStates.IDLE, bl2);
            } else {
                this.c(SFActiveSkill$SkillStates.POST_ATTACK);
                this.b(SFSkillConstants$SkillPartTypes.SKILLPART_POST_ATTACK);
            }
        } else {
            this.a(SFActiveSkill$SkillStates.IDLE, bl2);
        }
    }

    private void pf(boolean bl2) {
        Object object;
        bdk bdk2;
        if (this.loL instanceof jvp) {
            this.hG(false);
            if (!this.cot()) {
                this.aIL();
                this.a(SFActiveSkill$SkillStates.IDLE, false);
                return;
            }
        }
        if ((bdk2 = (bdk)this.k(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK)) == null) {
            this.a(SFActiveSkill$SkillStates.PERFORMING, bl2);
            return;
        }
        assert (!bdk2.bov());
        assert (!bdk2.JH());
        assert (bdk2.Ic() == null);
        this.c(SFActiveSkill$SkillStates.PRE_ATTACK);
        this.b(SFSkillConstants$SkillPartTypes.SKILLPART_PRE_ATTACK);
        float f2 = 0.0f;
        if (bdk2 instanceof xx) {
            if (this.HM.bWI().atw()) {
                object = (xx)bdk2;
                assert (((xx)object).qe() > 0);
                f2 = djw.c((kor)this, ((xx)object).qe());
            } else {
                f2 = this.b(bdk2);
            }
        } else {
            f2 = this.b(bdk2);
        }
        if (f2 <= 0.0f) {
            this.com();
            return;
        }
        if (this instanceof evf && ((evf)(object = (evf)this)).aIF() != null) {
            this.atT().cjF().a(((evf)object).aIF(), this.SkillType, f2);
        }
        bdk2.aL(f2);
        this.b(bdk2.bos(), f2, bdk2.bou());
    }

    private void c(SFActiveSkill$SkillStates sFActiveSkill$SkillStates, SFActiveSkill$SkillStates sFActiveSkill$SkillStates2) {
        assert (sFActiveSkill$SkillStates != null);
        assert (sFActiveSkill$SkillStates2 != null);
    }

    private boolean JG() {
        bdk bdk2 = (bdk)this.k(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK);
        if (bdk2 == null) {
            return false;
        }
        return bdk2.JG();
    }

    public float er(float f2) {
        assert (this.cdE());
        return 0.0f;
    }

    public final double h(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        assert (this.Initialized);
        if (sFSkillConstants$SkillPartTypes == null) {
            return 0.0;
        }
        if (this.iGL) {
            if (sFSkillConstants$SkillPartTypes != SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING) {
                return 0.0;
            }
            if (this instanceof caj) {
                return ((caj)this).aaJ();
            }
            return this.loI;
        }
        switch (sFSkillConstants$SkillPartTypes) {
            case SKILLPART_CHARGING: {
                return -2.0;
            }
            case SKILLPART_PERFORMING: {
                hda hda2 = this.k(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
                if (hda2 == null) {
                    if (this instanceof drk) {
                        return this.HG(((drk)this).aaE());
                    }
                    return this.loI;
                }
                if (hda2.boy()) {
                    return -2.0;
                }
                return this.b(hda2);
            }
            case SKILLPART_TARGETOBJECT_ANY_FOUND: 
            case SKILLPART_TARGETOBJECT_PHYSICALOBJECT_FOUND: 
            case SKILLPART_TARGETOBJECT_NOT_FOUND: {
                return this.loI;
            }
        }
        return 0.0;
    }

    public final void b(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        if (this.loJ != null) {
            this.loJ.b(sFSkillConstants$SkillPartTypes);
        }
    }

    public final void a(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes, oe oe2) {
        if (this.loJ != null) {
            this.loJ.a(sFSkillConstants$SkillPartTypes, oe2);
        }
    }

    public final void a(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes, boolean bl2) {
        if (this.loJ != null) {
            this.loJ.a(sFSkillConstants$SkillPartTypes, bl2);
        }
    }

    public final float b(hda hda2) {
        assert (hda2 != null);
        assert (hda2.bot() > 0);
        if (hda2.aHw()) {
            return djw.c((kor)this, hda2.bot());
        }
        return djw.b((kor)this, hda2.bot());
    }

    public final float i(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        assert (this.Initialized);
        if (sFSkillConstants$SkillPartTypes == null) {
            return 0.0f;
        }
        hda hda2 = this.k(sFSkillConstants$SkillPartTypes);
        if (hda2 == null) {
            return 0.0f;
        }
        return this.b(hda2);
    }

    public final boolean cop() {
        hda hda2 = this.k(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
        if (hda2 == null) {
            return false;
        }
        return hda2.boy();
    }

    public final boolean j(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        if (sFSkillConstants$SkillPartTypes == null) {
            return false;
        }
        return this.k(sFSkillConstants$SkillPartTypes) != null;
    }

    public final hda k(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        if (this.loM == null) {
            return null;
        }
        int n2 = this.loM.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.loM[i2] == null || this.loM[i2].alW() != sFSkillConstants$SkillPartTypes) continue;
            return this.loM[i2];
        }
        return null;
    }

    protected final float coq() {
        return this.i(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
    }

    protected final boolean cor() {
        return this.k(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING) != null;
    }

    protected final hda a(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes, SFGUID sFGUID) {
        assert (sFSkillConstants$SkillPartTypes != null);
        assert (sFGUID != null);
        hda hda2 = this.k(sFSkillConstants$SkillPartTypes);
        if (hda2 == null) {
            return null;
        }
        if (!hda2.Ic().equals(sFGUID)) {
            return null;
        }
        return hda2;
    }

    private void a(dzr dzr2) {
        if (dzr2.dt == null) {
            dkh.c(5, "SFActiveSkill", "handleTimerCreateResponse() TimerGUID is null in state '" + this.coo() + "'");
            return;
        }
        switch (this.loG) {
            case PRE_ATTACK: {
                this.b(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK, dzr2.dt);
                break;
            }
            case PERFORMING: {
                this.b(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING, dzr2.dt);
                break;
            }
            default: {
                dkh.c(5, "SFActiveSkill", "handleTimerCreateResponse() Skill '" + this.getName() + "' received timerGUID in invalid state: " + (Object)((Object)this.loG));
                assert (false);
                return;
            }
        }
    }

    protected void a(idt idt2) {
        if (idt2.dt == null) {
            dkh.c(5, "SFActiveSkill", "handleTimerTimeoutMessage() TimerGUID is null in state '" + this.coo() + "'");
            return;
        }
        switch (this.loG) {
            case PRE_ATTACK: {
                bdk bdk2 = (bdk)this.a(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK, idt2.dt);
                if (bdk2 == null) {
                    dkh.c(5, "SFActiveSkill", "handleTimerTimeoutMessage() No matching attack skilltimer found.");
                    return;
                }
                assert (bdk2.bov());
                bdk2.reset();
                if (this.aIK()) {
                    dkh.c(5, "SFActiveSkill", "handleTimerTimeoutMessage() ????????????????");
                    break;
                }
                if (bdk2.JG() && this.cdE()) {
                    bdk2.cm(true);
                    break;
                }
                this.b(SFActiveSkill$SkillStates.PERFORMING);
                break;
            }
            case POST_ATTACK: {
                bdk bdk3 = (bdk)this.a(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK, idt2.dt);
                if (bdk3 == null) {
                    dkh.c(5, "SFActiveSkill", "handleTimerTimeoutMessage() No matching attack skilltimer found.");
                    return;
                }
                assert (bdk3.bov());
                bdk3.reset();
                this.b(SFActiveSkill$SkillStates.IDLE);
                break;
            }
            default: {
                dkh.c(5, "SFActiveSkill", "handleTimerTimeoutMessage() Skill '" + this.getName() + "' received message in invalid state: '" + this.coo() + "'");
                assert (false);
                return;
            }
        }
    }

    private void b(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes, SFGUID sFGUID) {
        assert (sFSkillConstants$SkillPartTypes != null);
        assert (sFGUID != null);
        hda hda2 = this.k(sFSkillConstants$SkillPartTypes);
        if (hda2 == null) {
            return;
        }
        if (hda2.Ic() != null) {
            return;
        }
        assert (hda2.bov());
        hda2.cy(sFGUID);
    }

    protected final boolean cos() {
        int n2;
        int n3;
        if (knm.kCc) {
            return true;
        }
        if (this.loK != null) {
            n3 = this.loK.length;
            for (n2 = 0; n2 < n3; ++n2) {
                if (!this.loK[n2].cla() || this.loK[n2].clb()) continue;
                if (this.cdE()) {
                    // empty if block
                }
                this.HM.a(this.cdz(), false, this.loK[n2]);
                return false;
            }
        }
        if (this.dMO != null) {
            n3 = this.dMO.length;
            for (n2 = 0; n2 < n3; ++n2) {
                if (!this.dMO[n2].cla() || this.dMO[n2].clb()) continue;
                if (this.cdE()) {
                    // empty if block
                }
                this.HM.a(this.cdz(), false, this.dMO[n2]);
                return false;
            }
        }
        return true;
    }

    protected final boolean cot() {
        int n2;
        int n3;
        if (knm.kCc) {
            return true;
        }
        if (this.loK != null) {
            n3 = this.loK.length;
            for (n2 = 0; n2 < n3; ++n2) {
                if (!this.loK[n2].ckZ() || this.loK[n2].clb()) continue;
                if (this.cdE()) {
                    // empty if block
                }
                this.HM.a(this.cdz(), true, this.loK[n2]);
                return false;
            }
        }
        if (this.dMO != null) {
            n3 = this.dMO.length;
            for (n2 = 0; n2 < n3; ++n2) {
                if (!this.dMO[n2].ckZ() || this.dMO[n2].clb()) continue;
                if (this.cdE()) {
                    // empty if block
                }
                this.HM.a(this.cdz(), true, this.dMO[n2]);
                return false;
            }
        }
        return true;
    }

    protected final lfn cou() {
        int n2;
        int n3;
        if (this.loK != null) {
            n3 = this.loK.length;
            for (n2 = 0; n2 < n3; ++n2) {
                if (this.loK[n2].Ch() == null) continue;
                return this.loK[n2];
            }
        }
        if (this.dMO != null) {
            n3 = this.dMO.length;
            for (n2 = 0; n2 < n3; ++n2) {
                if (this.dMO[n2].Ch() == null) continue;
                return this.dMO[n2];
            }
        }
        return null;
    }

    protected void aIL() {
    }

    private void cov() {
        int n2;
        int n3;
        if (this.loK != null) {
            n3 = this.loK.length;
            for (n2 = 0; n2 < n3; ++n2) {
                if (!this.loK[n2].ckZ()) continue;
                this.loK[n2].reset();
            }
        }
        if (this.dMO != null) {
            n3 = this.dMO.length;
            for (n2 = 0; n2 < n3; ++n2) {
                if (!this.dMO[n2].ckZ()) continue;
                this.dMO[n2].reset();
            }
        }
    }

    public final void kd(float f2) {
        assert (this.loL instanceof jvp);
        assert (f2 >= 0.0f);
        assert (f2 <= 1.0f);
        if (this.cdE()) {
            // empty if block
        }
        if (f2 < 0.0f) {
            dkh.c(5, "SFActiveSkill", "notifyChargingMovementSensorTriggered() CurrentChargingProgress is invalid for skill " + this.toString());
            dkh.c(5, "SFActiveSkill", "notifyChargingMovementSensorTriggered() CurrentChargingProgress=" + f2);
            f2 = 0.0f;
        } else if (f2 > 1.0f) {
            dkh.c(5, "SFActiveSkill", "notifyChargingMovementSensorTriggered() CurrentChargingProgress is invalid for skill " + this.toString());
            dkh.c(5, "SFActiveSkill", "notifyChargingMovementSensorTriggered() CurrentChargingProgress=" + f2);
            f2 = 1.0f;
        }
        this.loQ = f2;
        switch (this.loG) {
            case CHARGING: {
                jvp jvp2 = (jvp)this.loL;
                assert (jvp2.jSN);
                if (f2 < jvp2.jSM) {
                    if (this.cdE()) {
                        ((fgx)this).a(this.hQ, true, false);
                    }
                    this.com();
                    break;
                }
                this.b(SFActiveSkill$SkillStates.PRE_ATTACK);
                break;
            }
            default: {
                dkh.c(5, "SFActiveSkill", "notifyChargingMovementSensorTriggered() Skill '" + this.getName() + "' is in invalid state: '" + this.loG.name() + "'");
                assert (false);
                return;
            }
        }
    }

    public final void cow() {
        assert (this.loL instanceof jvp);
        if (this.cdE()) {
            // empty if block
        }
        this.loQ = 1.0f;
        switch (this.loG) {
            case CHARGING: {
                jvp jvp2 = (jvp)this.loL;
                if (jvp2.jSO) {
                    this.b(SFActiveSkill$SkillStates.PRE_ATTACK);
                    break;
                }
                this.b(SFActiveSkill$SkillStates.AWAITING_STOP_MESSAGE);
                break;
            }
            case AWAITING_CHARGINGTIMER_TIMEOUT: {
                this.b(SFActiveSkill$SkillStates.PRE_ATTACK);
                break;
            }
            default: {
                dkh.c(5, "SFActiveSkill", "notifyChargingTimerTimedOut() Skill '" + this.getName() + "' is in invalid state: '" + this.loG.name() + "'");
                assert (false);
                return;
            }
        }
    }

    public final void h(oe oe2) {
        assert (this.iGL);
        if (this.loG != SFActiveSkill$SkillStates.IDLE) {
            return;
        }
        if (oe2 == null) {
            return;
        }
        this.loO = oe2;
        this.a(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING, this.loO);
        this.ZO();
    }

    public final void pg(boolean bl2) {
        assert (this.iGL);
        if (this.loG != SFActiveSkill$SkillStates.IDLE) {
            return;
        }
        this.a(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING, true);
        if (bl2) {
            this.ZQ();
        } else {
            this.ZP();
        }
    }

    public final void i(oe oe2) {
        assert (this.iGL);
        if (this.loG != SFActiveSkill$SkillStates.IDLE) {
            return;
        }
        if (oe2 == null) {
            return;
        }
        this.loO = oe2;
        this.a(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING, oe2);
        this.Ne();
    }

    public final void d(cyu cyu2) {
        assert (cyu2 != null);
        assert (cyu2.alX() != null);
        if (this.HM.bWI() == null) {
            return;
        }
        if (cyu2.alX() == SFSkillConstants$TargetObjectTypes.TARGETOBJECT_FIRSTPERSON_HANDS) {
            if (this.HM instanceof lai) {
                float f2 = 0.0f;
                ((lai)this.HM).a(cyu2, f2);
            }
            return;
        }
        SFGUID sFGUID = this.HM.c(cyu2.alX());
        if (sFGUID == null) {
            return;
        }
        jgp jgp2 = (jgp)this.MessageDelegator.a(7425, this.GUID, sFGUID);
        jgp2.jzv = cyu2.oG();
        if (jgp2.alC().equalsObjectSpace(this.GUID)) {
            this.MessageDelegator.x(jgp2);
        } else {
            this.MessageDelegator.d(jgp2);
        }
        if (cyu2.alZ()) {
            assert (this.cdE());
            SFGUID sFGUID2 = this.atU().boz();
            jgp2 = (jgp)this.MessageDelegator.a(7425, this.GUID, sFGUID2);
            jgp2.jzv = cyu2.oG();
            this.MessageDelegator.d(jgp2);
        }
    }

    public final void e(cyu cyu2) {
        assert (cyu2 != null);
        assert (cyu2.alX() != null);
        assert (cyu2.alX() != SFSkillConstants$TargetObjectTypes.TARGETOBJECT_MOUNT);
        if (this.HM.bWI() == null) {
            return;
        }
        if (cyu2.alX() == SFSkillConstants$TargetObjectTypes.TARGETOBJECT_FIRSTPERSON_HANDS) {
            if (this.HM instanceof lai) {
                ((lai)this.HM).b(cyu2);
            }
            return;
        }
        switch (cyu2.alY()) {
            case STOP_PARTIAL_ANIMATION: 
            case STOP_PRIMARY_ANIMATION: {
                SFGUID sFGUID = this.HM.c(cyu2.alX());
                if (sFGUID == null) {
                    return;
                }
                glv glv2 = (glv)this.MessageDelegator.a(7426, this.GUID, sFGUID);
                glv2.hsu = cyu2.oG();
                this.MessageDelegator.x(glv2);
                break;
            }
            default: {
                return;
            }
        }
    }

    public final void b(int n2, double d2, int n3) {
        assert (d2 > 0.0) : this.getName();
        bbw bbw2 = (bbw)this.MessageDelegator.a(4353, this.GUID, this.MessageDelegator.getGUID());
        bbw2.bwt = n2;
        bbw2.bT = this.GUID;
        bbw2.StartTime = 0.0;
        bbw2.mN = d2;
        bbw2.bwu = n3;
        this.MessageDelegator.x(bbw2);
    }

    protected final void a(SFGUID sFGUID, int n2, boolean bl2) {
        cju cju2 = (cju)this.MessageDelegator.a(4355, this.GUID, this.MessageDelegator.getGUID());
        cju2.bwt = n2;
        cju2.dt = sFGUID;
        cju2.dGW = bl2;
        this.MessageDelegator.x(cju2);
    }
}

