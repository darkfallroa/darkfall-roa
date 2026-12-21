// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.util.SFSkillController;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public abstract class loa
extends kor {
    private SFActiveSkill.SkillStates loG = null;
    private SFSkillConstants.BlockingTypes hTj = null;
    private SFSkillConstants.ReportTypes loH = null;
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
    private lfn[] dfScarabSelection;

    public final SFActiveSkill.SkillStates cnO() {
        return this.loG;
    }

    public final SFSkillConstants.BlockingTypes cnP() {
        return this.hTj;
    }

    public final void b(SFSkillConstants.BlockingTypes blockingTypes) {
        this.hTj = blockingTypes;
    }

    public final SFSkillConstants.ReportTypes cnQ() {
        return this.loH;
    }

    public final void a(SFSkillConstants.ReportTypes reportTypes) {
        this.loH = reportTypes;
    }

    public final int getFunctionType() {
        return this.bt;
    }

    public final void pA(int n) {
        this.bt = n;
    }

    public final float cnR() {
        return this.loI;
    }

    public final void kc(float f) {
        this.loI = f;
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
            for (int i = 0; i < cyuArray.length; ++i) {
                if (!(cyuArray[i] instanceof kbu)) continue;
                ((kbu)cyuArray[i]).bn((kor)this);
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
        int n = this.loK.length;
        for (int i = 0; i < n; ++i) {
            this.loK[i].n(this);
        }
    }

    public final lfn[] cnT() {
        return this.dMO;
    }

    public final void b(lfn[] lfnArray) {
        assert (lfnArray != null);
        assert (this.dMO == null);
        this.dMO = lfnArray;
        int n = this.dMO.length;
        for (int i = 0; i < n; ++i) {
            this.dMO[i].n(this);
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
        this.b(SFSkillConstants.SkillPartTypes.SKILLPART_SKILL_FAILED);
    }

    public void initialize() {
        super.initialize();
        if (this.iGL) {
            if (this.loL != null) {
                dkh.c((int)5, (String)"SFActiveSkill", (String)("initialize() Subskill '" + this.getName() + "' should not have a skillcontroller."));
                assert (false);
            }
        } else if (this.loL == null) {
            dkh.c((int)5, (String)"SFActiveSkill", (String)("initialize() Skill '" + this.getName() + "' is missing a skillcontroller."));
            assert (false);
        }
        this.loG = SFActiveSkill.SkillStates.IDLE;
    }

    public final boolean isEnabled() {
        if (DfExperience.retired(this)) {
            return false;
        }
        this.refresh();
        return this.Enabled;
    }

    public final boolean coa() {
        switch (bpu.cKI[this.loH.ordinal()]) {
            case 1: 
            case 2: {
                return true;
            }
        }
        return false;
    }

    public final boolean cob() {
        switch (bpu.cKI[this.loH.ordinal()]) {
            case 2: {
                return true;
            }
        }
        return false;
    }

    public final boolean coc() {
        return this.loG != SFActiveSkill.SkillStates.IDLE;
    }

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

    public final void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (this.loG != SFActiveSkill.SkillStates.IDLE) {
            this.col();
        }
    }

    public void a(kcf kcf2, boolean bl) {
        gty gty2;
        int n;
        int n2;
        super.a(kcf2, bl);
        if (!bl && knm.kBO) {
            return;
        }
        if (this.loK != null) {
            n2 = this.loK.length;
            for (n = 0; n < n2; ++n) {
                if (!(this.loK[n] instanceof gty) || !lft.Ku((gty2 = (gty)this.loK[n]).br())) continue;
                gty2.bjx();
            }
        }
        if (this.dMO != null) {
            n2 = this.dMO.length;
            for (n = 0; n < n2; ++n) {
                if (!(this.dMO[n] instanceof gty) || !lft.Ku((gty2 = (gty)this.dMO[n]).br())) continue;
                gty2.bjx();
            }
        }
    }

    public final String jK() {
        return super.jK() + " SessionID=" + this.hQ;
    }

    protected void a(kor kor2) {
        int n;
        int n2;
        lfn[] lfnArray;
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
            lfnArray = new lfn[this.dMO.length];
            n2 = this.dMO.length;
            for (n = 0; n < n2; ++n) {
                lfnArray[n] = this.dMO[n].ckX();
            }
            loa2.b(lfnArray);
        }
        if (this.loL != null) {
            loa2.b(this.loL.bpx());
        }
        if (this.loM != null) {
            lfnArray = new hda[this.loM.length];
            n2 = lfnArray.length;
            for (n = 0; n < n2; ++n) {
                lfnArray[n] = this.loM[n].box();
            }
            loa2.a((hda[])lfnArray);
        }
    }

    private void dfScarabReset_ce() {
        int n;
        int n2;
        if (arc.fe(this.SkillType)) {
            // empty if block
        }
        this.loG = SFActiveSkill.SkillStates.IDLE;
        this.loP = false;
        this.loN.reset();
        this.loO = null;
        this.hQ = 0;
        this.loQ = 0.0f;
        this.aNn = false;
        if (this.loK != null) {
            n2 = this.loK.length;
            for (n = 0; n < n2; ++n) {
                this.loK[n].reset();
            }
        }
        if (this.dfActiveScarabConstraints() != null) {
            n2 = this.dfActiveScarabConstraints().length;
            for (n = 0; n < n2; ++n) {
                this.dfActiveScarabConstraints()[n].reset();
            }
        }
        if (this.loM != null) {
            n2 = this.loM.length;
            for (n = 0; n < n2; ++n) {
                assert (this.loM[n] != null);
                if (this.loM[n] instanceof bdk) {
                    ((bdk)this.loM[n]).cm(false);
                }
                if (!this.loM[n].bov()) continue;
                if (this.loM[n].Ic() != null) {
                    this.a(this.loM[n].Ic(), this.loM[n].bos(), false);
                } else {
                    dkh.c((int)5, (String)"SFActiveSkill", (String)("resetSkill() SkillTimer is created but TimerGUID is null in skill '" + this.getName() + "'"));
                    dkh.c((int)5, (String)"SFActiveSkill", (String)("resetSkill() " + this.loM[n]));
                }
                this.loM[n].reset();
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
        return bvd.d((int)this.GUID.getNodeID(), (SFGUID)sFGUID);
    }

    protected void Ne() {
    }

    protected final void cod() {
        if (this.dfActiveScarabConstraints() == null || knm.kCc) {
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
        int n = this.dfActiveScarabConstraints().length;
        for (int i = 0; i < n; ++i) {
            if (!(this.dfActiveScarabConstraints()[i] instanceof aek)) continue;
            ((aek)this.dfActiveScarabConstraints()[i]).P();
        }
    }

    private void cog() {
        int n;
        boolean bl = lgv.d((beo)((Object)this.HM.bWI()));
        if (!bl) {
            this.cof();
            return;
        }
        int n2 = 0;
        int n3 = this.dfActiveScarabConstraints().length;
        for (n = 0; n < n3; ++n) {
            gty gty2;
            if (!(this.dfActiveScarabConstraints()[n] instanceof gty) || (gty2 = (gty)this.dfActiveScarabConstraints()[n]).bjw() == null || !lft.Kv(gty2.br())) continue;
            ++n2;
        }
        if (n2 == 0) {
            this.cof();
            return;
        }
        n = (int)(lbh.ckg().nextFloat() * (float)n2);
        n3 = 0;
        int n4 = this.dfActiveScarabConstraints().length;
        for (int i = 0; i < n4; ++i) {
            if (!(this.dfActiveScarabConstraints()[i] instanceof aek)) continue;
            if (this.dfActiveScarabConstraints()[i] instanceof gty) {
                gty gty3 = (gty)this.dfActiveScarabConstraints()[i];
                if (gty3.bjw() == null) continue;
                if (lft.Kv(gty3.br())) {
                    if (n3 == n) {
                        gty3.bjz();
                    } else {
                        gty3.P();
                    }
                    ++n3;
                    continue;
                }
            }
            ((aek)this.dfActiveScarabConstraints()[i]).P();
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
        int n = this.HM.bWI().atA().fmA;
        if (n <= 0) {
            return false;
        }
        return Xl.isDescendant(this.SkillType, n);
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
        int n = imm2.fmA;
        if (Xl.isDescendant(this.SkillType, arc.aRQ)) {
            if (Xl.isDescendant(this.SkillType, arc.aRO)) {
                return keb2.bXK() == 2;
            }
            if (Xl.isDescendant(this.SkillType, arc.aUc)) {
                return keb2.bXY();
            }
            if (keb2.bXY()) {
                return Xl.isDescendant(this.SkillType, n);
            }
            if (Xl.isDescendant(this.SkillType, n)) {
                return true;
            }
            int n2 = lji.a((int)n, (SFSkillConstants.RelationTypes)SFSkillConstants.RelationTypes.SPECIAL_ATTACKS_SKILL);
            if (n2 <= 0) {
                return false;
            }
            return Xl.isDescendant(this.SkillType, n2);
        }
        if (Xl.isDescendant(this.SkillType, arc.aRE)) {
            if (Xl.isDescendant(this.SkillType, n)) {
                return true;
            }
            int n3 = lji.a((int)n, (SFSkillConstants.RelationTypes)SFSkillConstants.RelationTypes.SPECIAL_ATTACKS_SKILL);
            if (n3 <= 0) {
                return false;
            }
            return Xl.isDescendant(this.SkillType, n3);
        }
        if (Xl.isDescendant(this.SkillType, arc.aRY)) {
            return true;
        }
        if (Xl.isDescendant(this.SkillType, arc.aRR)) {
            return SFInventoryConstants.WeaponTypes.isNaturalWeapon((SFInventoryConstants.WeaponTypes)imm2.bGh());
        }
        return false;
    }

    private void refresh() {
        boolean bl = this.coh();
        if (bl != this.Enabled) {
            this.Enabled = bl;
        }
    }

    public final boolean coi() {
        assert (this.loG != null);
        return this.loG == SFActiveSkill.SkillStates.IDLE;
    }

    public final boolean coj() {
        assert (this.loG != null);
        switch (bpu.aFd[this.loG.ordinal()]) {
            case 1: {
                return false;
            }
            case 2: 
            case 3: 
            case 4: {
                return true;
            }
            case 5: 
            case 6: {
                assert (this.loL != null);
                return this.loL.hWJ == SFSkillController.ControllerOperationTypes.CONTROLLER_OPERATION_START_CHARGING ? this.loL.hWK == SFSkillController.ControllerOperationTypes.CONTROLLER_OPERATION_STOP_SKILL : this.loL.hWJ == SFSkillController.ControllerOperationTypes.CONTROLLER_OPERATION_START_SKILL && this.loL.hWK == SFSkillController.ControllerOperationTypes.CONTROLLER_OPERATION_STOP_SKILL;
            }
        }
        return false;
    }

    public final boolean cok() {
        assert (this.loG != null);
        return this.loG == SFActiveSkill.SkillStates.PERFORMING;
    }

    public abstract boolean aIG();

    public final void col() {
        if (this.loG == SFActiveSkill.SkillStates.IDLE) {
            return;
        }
        if (this.loG == SFActiveSkill.SkillStates.PERFORMING) {
            this.pb(false);
        } else {
            this.com();
        }
    }

    public final void b(es es2) {
        SFActiveSkill.SkillStates skillStates;
        if (DfBowDraw.defer(this, es2)) {
            return;
        }
        if (es2.SkillType <= 0) {
            dkh.c((int)5, (String)"SFActiveSkill", (String)"handleStateChangeMessage() SkillType is invalid.");
            return;
        }
        if (es2.hQ <= 0) {
            dkh.c((int)5, (String)"SFActiveSkill", (String)"handleStateChangeMessage() SessionID is invalid.");
            return;
        }
        if (es2.hR < 0) {
            dkh.c((int)5, (String)"SFActiveSkill", (String)"handleStateChangeMessage() SkillState is invalid.");
            return;
        }
        if (this.loP) {
            this.loP = false;
        }
        if ((skillStates = SFActiveSkill.SkillStates.getSkillState((int)es2.hR)) == null) {
            dkh.c((int)5, (String)"SFActiveSkill", (String)("handleStateChangeMessage() Invalid skillstate provided: " + es2.hR));
            return;
        }
        if (es2.hS) {
            if (es2.Position == null) {
                dkh.c((int)5, (String)"SFActiveSkill", (String)"handleStateChangeMessage() Position is null.");
                return;
            }
            if (es2.Rotation == null) {
                dkh.c((int)5, (String)"SFActiveSkill", (String)"handleStateChangeMessage() Rotation is null.");
                return;
            }
            if (es2.hT <= 0.0) {
                dkh.c((int)5, (String)"SFActiveSkill", (String)"handleStateChangeMessage() Time is invalid.");
                return;
            }
            if (es2.hR != SFActiveSkill.SkillStates.PERFORMING.ordinal()) {
                dkh.c((int)5, (String)"SFActiveSkill", (String)"handleStateChangeMessage() ViewData should only be provided when entering state PERFORMING.");
                return;
            }
            this.loN.hS = true;
            this.loN.brV = es2.Position;
            this.loN.brW = es2.Rotation;
            this.loN.hT = es2.hT;
        }
        block0 : switch (bpu.aFd[this.loG.ordinal()]) {
            case 2: {
                switch (bpu.aFd[skillStates.ordinal()]) {
                    case 5: {
                        this.a(SFActiveSkill.SkillStates.PRE_ATTACK, false);
                        break block0;
                    }
                    case 6: {
                        this.hG(false);
                        this.a(SFActiveSkill.SkillStates.PERFORMING, false);
                        break block0;
                    }
                }
                this.c(this.cnO(), skillStates);
                return;
            }
            case 3: {
                switch (bpu.aFd[skillStates.ordinal()]) {
                    case 5: {
                        this.a(SFActiveSkill.SkillStates.PRE_ATTACK, false);
                        break block0;
                    }
                    case 6: {
                        this.hG(false);
                        this.a(SFActiveSkill.SkillStates.PERFORMING, false);
                        break block0;
                    }
                }
                this.c(this.cnO(), skillStates);
                return;
            }
            case 5: {
                switch (bpu.aFd[skillStates.ordinal()]) {
                    case 6: {
                        this.a(SFActiveSkill.SkillStates.PERFORMING, false);
                        break block0;
                    }
                }
                this.c(this.cnO(), skillStates);
                return;
            }
            case 6: {
                switch (bpu.aFd[skillStates.ordinal()]) {
                    case 1: {
                        this.a(SFActiveSkill.SkillStates.POST_ATTACK, false);
                        break block0;
                    }
                    case 4: {
                        this.a(SFActiveSkill.SkillStates.POST_ATTACK, false);
                        break block0;
                    }
                }
                this.c(this.cnO(), skillStates);
                return;
            }
            case 4: {
                if (!this.cdE()) break;
                dkh.c((int)5, (String)"SFActiveSkill", (String)("handleStateChangeMessage() ServerSkill '" + this.getName() + "' received message in unhandled state."));
                dkh.c((int)5, (String)"SFActiveSkill", (String)("handleStateChangeMessage() CurrentState='" + this.loG + "' NewState=" + skillStates));
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFActiveSkill", (String)("handleStateChangeMessage() Skill '" + this.getName() + "' received message in unhandled state."));
                dkh.c((int)5, (String)"SFActiveSkill", (String)("handleStateChangeMessage() CurrentState='" + this.loG + "' NewState=" + skillStates));
                return;
            }
        }
    }

    public final void e(cgs cgs2) {
        assert (this.Initialized);
        assert (this.loG == SFActiveSkill.SkillStates.IDLE);
        assert (this.loL != null);
        assert (!this.iGL);
        if (cgs2 != null) {
            if ((cgs2.ConfigType & 1) > 0) {
                if (cgs2.aYJ == null) {
                    dkh.c((int)5, (String)"SFActiveSkill", (String)"startSkill() ActiveDirections array is null.");
                    return;
                }
                this.loN.aYJ = cgs2.aYJ;
            }
            if ((cgs2.ConfigType & 2) > 0) {
                this.loN.dDN = cgs2.dDN;
            }
            if ((cgs2.ConfigType & 4) > 0) {
                if (cgs2.TargetObjectGUID == null) {
                    dkh.c((int)5, (String)"SFActiveSkill", (String)"startSkill() TargetObjectGUID is null.");
                    return;
                }
                this.loN.TargetObjectGUID = this.cdE() ? (cgs2.TargetObjectGUID.equals((Object)bvd.cVR) ? cgs2.TargetObjectGUID : this.gE(cgs2.TargetObjectGUID)) : cgs2.TargetObjectGUID;
                if ((cgs2.ConfigType & 8) > 0) {
                    if (cgs2.IU == null) {
                        dkh.c((int)5, (String)"SFActiveSkill", (String)"startSkill() TargetMeshObjectGUID is null.");
                        return;
                    }
                    if (cgs2.TargetPosition == null) {
                        dkh.c((int)5, (String)"SFActiveSkill", (String)"startSkill() TargetPosition is null.");
                        return;
                    }
                    this.loN.IU = this.cdE() ? this.gE(cgs2.IU) : cgs2.IU;
                    this.loN.TargetResourceType = cgs2.TargetResourceType;
                    this.loN.TargetPosition = cgs2.TargetPosition;
                }
            }
            if ((cgs2.ConfigType & 0x10) > 0) {
                if (cgs2.dBD <= 0) {
                    dkh.c((int)5, (String)"SFActiveSkill", (String)"startSkill() CraftingResourceType is invalid.");
                    return;
                }
                if (cgs2.dBE < 0 || cgs2.dBE > 100) {
                    dkh.c((int)5, (String)"SFActiveSkill", (String)"startSkill() CraftingRestartCount is invalid.");
                    return;
                }
                this.loN.dBD = cgs2.dBD;
                this.loN.dBE = cgs2.dBE;
            }
            if ((cgs2.ConfigType & 0x20) > 0) {
                if (cgs2.Position == null) {
                    dkh.c((int)5, (String)"SFActiveSkill", (String)"startSkill() Position is null.");
                    return;
                }
                if (cgs2.Rotation == null) {
                    dkh.c((int)5, (String)"SFActiveSkill", (String)"startSkill() Rotation is null.");
                    return;
                }
                if (cgs2.hT <= 0.0) {
                    dkh.c((int)5, (String)"SFActiveSkill", (String)"startSkill() Time is invalid.");
                    return;
                }
                this.loN.hS = true;
                this.loN.brV = cgs2.Position;
                this.loN.brW = cgs2.Rotation;
                this.loN.hT = cgs2.hT;
            }
            if ((cgs2.ConfigType & 0x40) > 0) {
                if (cgs2.aGP == null) {
                    dkh.c((int)5, (String)"SFActiveSkill", (String)"startSkill() FlyingStates array is null.");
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
        if (this.hTj != SFSkillConstants.BlockingTypes.BLOCK_NOTHING) {
            this.HM.a(this.SkillType, this.hTj);
        }
        this.a(cgs2);
        switch (bpu.bio[this.loL.hWJ.ordinal()]) {
            case 1: {
                this.a(SFActiveSkill.SkillStates.CHARGING, false);
                break;
            }
            case 2: {
                this.a(SFActiveSkill.SkillStates.PRE_ATTACK, false);
                break;
            }
            default: {
                return;
            }
        }
    }

    public void a(aow aow2) {
        assert (this.Initialized);
        assert (this.loG != SFActiveSkill.SkillStates.IDLE);
        block0 : switch (bpu.aFd[this.cnO().ordinal()]) {
            case 2: {
                switch (bpu.bio[this.loL.hWK.ordinal()]) {
                    case 3: {
                        break block0;
                    }
                    case 2: {
                        if (aow2 != null && aow2.aNm) {
                            this.col();
                            return;
                        }
                        if (this.loQ == 1.0f) {
                            this.b(SFActiveSkill.SkillStates.PRE_ATTACK);
                            return;
                        }
                        jvp jvp2 = (jvp)this.loL;
                        this.loQ = this.HM.bWR().kL();
                        if (this.loQ < jvp2.jSM) {
                            if (jvp2.jSN) {
                                this.com();
                                break block0;
                            }
                            this.b(SFActiveSkill.SkillStates.AWAITING_CHARGINGTIMER_TIMEOUT);
                            return;
                        }
                        this.b(SFActiveSkill.SkillStates.PRE_ATTACK);
                        break block0;
                    }
                    case 4: {
                        this.com();
                        break block0;
                    }
                }
                return;
            }
            case 3: {
                if (this.loL.hWK != SFSkillController.ControllerOperationTypes.CONTROLLER_OPERATION_START_SKILL) {
                    // empty if block
                }
                if (aow2 != null && aow2.aNm) {
                    this.col();
                    break;
                }
                this.b(SFActiveSkill.SkillStates.PRE_ATTACK);
                break;
            }
            case 6: {
                this.jZ();
                break;
            }
            case 4: {
                break;
            }
            default: {
                this.com();
            }
        }
    }

    public final void c(kfh kfh2) {
        assert (this.Initialized);
        assert (this.loG == SFActiveSkill.SkillStates.PERFORMING);
        if (kfh2 == null) {
            return;
        }
        if (kfh2.ConfigType <= 0) {
            return;
        }
        boolean bl = false;
        if ((kfh2.ConfigType & 1) > 0) {
            if (kfh2.aYJ == null) {
                return;
            }
            if (this.loN.i(kfh2.aYJ)) {
                this.loN.aYJ = kfh2.aYJ;
                bl = true;
            }
        }
        if ((kfh2.ConfigType & 2) > 0 && this.loN.dDN != kfh2.dDN) {
            this.loN.dDN = kfh2.dDN;
            bl = true;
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
        if (bl) {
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

    protected final void pb(boolean bl) {
        assert (this.loG == SFActiveSkill.SkillStates.PERFORMING);
        this.Ei();
        this.a(SFActiveSkill.SkillStates.POST_ATTACK, bl);
    }

    protected void gf(int n) {
    }

    private void com() {
        switch (bpu.aFd[this.loG.ordinal()]) {
            case 2: 
            case 3: 
            case 7: {
                hda hda2 = this.k(SFSkillConstants.SkillPartTypes.SKILLPART_CHARGING);
                if (hda2 == null) break;
                assert (!hda2.bov());
                assert (hda2.Ic() == null);
                this.hG(true);
                break;
            }
            case 5: {
                bdk bdk2 = (bdk)this.k(SFSkillConstants.SkillPartTypes.SKILLPART_ATTACK);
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
            case 4: {
                bdk bdk3 = (bdk)this.k(SFSkillConstants.SkillPartTypes.SKILLPART_ATTACK);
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
                dkh.c((int)5, (String)"SFActiveSkill", (String)("stopRunningSkill() Stopping skill '" + this.getName() + "' in unhandled state: " + this.coo()));
                assert (false);
                break;
            }
        }
        this.a(SFActiveSkill.SkillStates.IDLE, false);
    }

    public final void con() {
        assert (this.loG != null);
        assert (this.loG != SFActiveSkill.SkillStates.IDLE);
        assert (!this.cdE());
        if (this.loG != SFActiveSkill.SkillStates.PRE_ATTACK) {
            dkh.c((int)5, (String)"SFActiveSkill", (String)("performStateChange() Skill '" + this.getName() + "' is in invalid state: " + this.loG));
            return;
        }
        bdk bdk2 = (bdk)this.k(SFSkillConstants.SkillPartTypes.SKILLPART_ATTACK);
        if (bdk2 == null) {
            dkh.c((int)5, (String)"SFActiveSkill", (String)("performStateChange() No attack skilltimer found in skill '" + this.getName() + "'"));
            assert (false);
        } else if (bdk2.bov()) {
            if (!bdk2.JG()) {
                assert (bdk2.Ic() != null);
                this.a(bdk2.Ic(), bdk2.bos(), false);
                bdk2.reset();
            }
        } else {
            dkh.c((int)5, (String)"SFActiveSkill", (String)("performStateChange() Attack skilltimer is not created for skill '" + this.getName() + "'"));
        }
        this.b(SFActiveSkill.SkillStates.PERFORMING);
    }

    protected final void b(SFActiveSkill.SkillStates skillStates) {
        this.a(skillStates, true);
    }

    protected final void a(SFActiveSkill.SkillStates skillStates, boolean bl) {
        assert (this.loG != null);
        assert (skillStates != null);
        if (this.loG == skillStates) {
            dkh.c((int)5, (String)"SFActiveSkill", (String)("enterState() Skill='" + this.getName() + "' is already in new state."));
            dkh.c((int)5, (String)"SFActiveSkill", (String)("enterState() ServerSkill=" + this.cdE() + " CurrentState=" + this.loG + " NewState=" + skillStates));
            return;
        }
        if (this.cdE()) {
            // empty if block
        }
        if (bl && this.a(this.loG, skillStates)) {
            this.loP = true;
            return;
        }
        block0 : switch (bpu.aFd[this.loG.ordinal()]) {
            case 1: {
                switch (bpu.aFd[skillStates.ordinal()]) {
                    case 2: {
                        this.pe(bl);
                        break block0;
                    }
                    case 5: {
                        this.pf(bl);
                        break block0;
                    }
                    case 6: {
                        this.fc(bl);
                        break block0;
                    }
                }
                this.c(this.loG, skillStates);
                return;
            }
            case 2: {
                switch (bpu.aFd[skillStates.ordinal()]) {
                    case 1: {
                        this.l(bl, false);
                        break block0;
                    }
                    case 7: {
                        this.pc(bl);
                        break block0;
                    }
                    case 3: {
                        this.pd(bl);
                        break block0;
                    }
                    case 5: {
                        this.pf(bl);
                        break block0;
                    }
                    case 6: {
                        this.fc(bl);
                        break block0;
                    }
                }
                this.c(this.loG, skillStates);
                return;
            }
            case 7: {
                switch (bpu.aFd[skillStates.ordinal()]) {
                    case 1: {
                        this.l(bl, false);
                        break block0;
                    }
                    case 5: {
                        this.pf(bl);
                        break block0;
                    }
                    case 6: {
                        this.fc(bl);
                        break block0;
                    }
                }
                this.c(this.loG, skillStates);
                return;
            }
            case 3: {
                switch (bpu.aFd[skillStates.ordinal()]) {
                    case 1: {
                        this.l(bl, false);
                        break block0;
                    }
                    case 5: {
                        this.pf(bl);
                        break block0;
                    }
                    case 6: {
                        this.fc(bl);
                        break block0;
                    }
                }
                this.c(this.loG, skillStates);
                return;
            }
            case 5: {
                switch (bpu.aFd[skillStates.ordinal()]) {
                    case 1: {
                        this.l(bl, false);
                        break block0;
                    }
                    case 6: {
                        this.fc(bl);
                        break block0;
                    }
                }
                this.c(this.loG, skillStates);
                return;
            }
            case 6: {
                switch (bpu.aFd[skillStates.ordinal()]) {
                    case 1: {
                        this.l(bl, true);
                        break block0;
                    }
                    case 4: {
                        this.fd(bl);
                        break block0;
                    }
                }
                this.c(this.loG, skillStates);
                return;
            }
            case 4: {
                switch (bpu.aFd[skillStates.ordinal()]) {
                    case 1: {
                        this.l(bl, true);
                        break block0;
                    }
                }
                this.c(this.loG, skillStates);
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

    protected void b(SFActiveSkill.SkillStates skillStates, SFActiveSkill.SkillStates skillStates2) {
    }

    protected final void c(SFActiveSkill.SkillStates skillStates) {
        assert (skillStates != null);
        if (this.cdE()) {
            // empty if block
        }
        this.b(this.loG, skillStates);
        this.loG = skillStates;
    }

    protected abstract boolean a(SFActiveSkill.SkillStates var1, SFActiveSkill.SkillStates var2);

    protected void hG(boolean bl) {
        assert (this.loL instanceof jvp);
        this.a(SFSkillConstants.SkillPartTypes.SKILLPART_CHARGING, true);
        this.HM.bWR().kM();
    }

    protected void aII() {
    }

    protected void aIJ() {
    }

    private void pc(boolean bl) {
        this.c(SFActiveSkill.SkillStates.AWAITING_CHARGINGTIMER_TIMEOUT);
    }

    private void pd(boolean bl) {
        this.c(SFActiveSkill.SkillStates.AWAITING_STOP_MESSAGE);
    }

    private void pe(boolean bl) {
        assert (this.loL instanceof jvp);
        this.c(SFActiveSkill.SkillStates.CHARGING);
        double d = this.i(SFSkillConstants.SkillPartTypes.SKILLPART_CHARGING);
        if (d <= 0.0) {
            this.com();
            return;
        }
        if (knm.kBR) {
            d = 0.5;
        }
        jvp jvp2 = (jvp)this.loL;
        this.HM.bWR().a(this, d, jvp2.jSM, jvp2.HR);
        this.b(SFSkillConstants.SkillPartTypes.SKILLPART_CHARGING);
    }

    private void l(boolean bl, boolean bl2) {
        lzs lzs2;
        bl2 = DfRoa64StatDrinks.restart(bl2, this);
        this.c(SFActiveSkill.SkillStates.IDLE);
        this.aIM();
        if (this.hTj != SFSkillConstants.BlockingTypes.BLOCK_NOTHING) {
            this.HM.b(this.SkillType, this.hTj);
        }
        if (bl2 && !this.aNn && (lzs2 = (lzs)this.k(SFSkillConstants.SkillPartTypes.SKILLPART_BLOCKING_RESTART)) != null) {
            double d = this.b((hda)lzs2);
            if (d <= 0.0) {
                dkh.c((int)5, (String)"SFActiveSkill", (String)("enterStateIdle() TimerLength is invalid for restart blockingtimer for skill '" + this.getName() + "'"));
            } else {
                if (knm.kBV) {
                    d = 0.5;
                }
                this.HM.a(this.SkillType, d, this.SkillType);
            }
            if (lzs2.emb != SFSkillConstants.BlockingGroupTypes.BLOCK_ONLY_SELF) {
                d = djw.c((kor)this, lzs2.lEu);
                if (d <= 0.0) {
                    dkh.c((int)5, (String)"SFActiveSkill", (String)("enterStateIdle() BlockingGroupTimerLength is invalid for restart blockingtimer for skill '" + this.getName() + "'"));
                } else {
                    if (knm.kBV) {
                        d = 0.5;
                    }
                    this.HM.a(this.SkillType, d, lzs2.emb, true);
                }
            }
        }
        this.ce();
        if (!this.cdE()) {
            this.atT().cjE().li(this.SkillType);
        }
    }

    protected void fc(boolean bl) {
        this.c(SFActiveSkill.SkillStates.PERFORMING);
        this.cod();
        this.b(SFSkillConstants.SkillPartTypes.SKILLPART_PERFORMING);
        this.Ne();
        this.a(SFActiveSkill.SkillStates.POST_ATTACK, bl);
    }

    protected void fd(boolean bl) {
        if (this.JG()) {
            bdk bdk2 = (bdk)this.k(SFSkillConstants.SkillPartTypes.SKILLPART_ATTACK);
            if (bdk2.JH()) {
                this.a(SFActiveSkill.SkillStates.IDLE, bl);
            } else {
                this.c(SFActiveSkill.SkillStates.POST_ATTACK);
                this.b(SFSkillConstants.SkillPartTypes.SKILLPART_POST_ATTACK);
            }
        } else {
            this.a(SFActiveSkill.SkillStates.IDLE, bl);
        }
    }

    private void pf(boolean bl) {
        Object object;
        bdk bdk2;
        if (this.loL instanceof jvp) {
            this.hG(false);
            if (!this.cot()) {
                this.aIL();
                this.a(SFActiveSkill.SkillStates.IDLE, false);
                return;
            }
        }
        if ((bdk2 = (bdk)this.k(SFSkillConstants.SkillPartTypes.SKILLPART_ATTACK)) == null) {
            this.a(SFActiveSkill.SkillStates.PERFORMING, bl);
            return;
        }
        assert (!bdk2.bov());
        assert (!bdk2.JH());
        assert (bdk2.Ic() == null);
        this.c(SFActiveSkill.SkillStates.PRE_ATTACK);
        this.b(SFSkillConstants.SkillPartTypes.SKILLPART_PRE_ATTACK);
        float f = 0.0f;
        if (bdk2 instanceof xx) {
            if (this.HM.bWI().atw()) {
                object = (xx)bdk2;
                assert (object.qe() > 0);
                f = djw.c((kor)this, object.qe());
            } else {
                f = this.b((hda)bdk2);
            }
        } else {
            f = this.b((hda)bdk2);
        }
        if (f <= 0.0f) {
            this.com();
            return;
        }
        if (this instanceof evf && ((evf)((Object)(object = (evf)this))).aIF() != null) {
            this.atT().cjF().a(((evf)((Object)object)).aIF(), this.SkillType, f);
        }
        bdk2.aL((double)f);
        this.b(bdk2.bos(), f, bdk2.bou());
    }

    private void c(SFActiveSkill.SkillStates skillStates, SFActiveSkill.SkillStates skillStates2) {
        assert (skillStates != null);
        assert (skillStates2 != null);
    }

    private boolean JG() {
        bdk bdk2 = (bdk)this.k(SFSkillConstants.SkillPartTypes.SKILLPART_ATTACK);
        if (bdk2 == null) {
            return false;
        }
        return bdk2.JG();
    }

    public float er(float f) {
        assert (this.cdE());
        return 0.0f;
    }

    public final double h(SFSkillConstants.SkillPartTypes skillPartTypes) {
        assert (this.Initialized);
        if (skillPartTypes == null) {
            return 0.0;
        }
        if (this.iGL) {
            if (skillPartTypes != SFSkillConstants.SkillPartTypes.SKILLPART_PERFORMING) {
                return 0.0;
            }
            if (this instanceof caj) {
                return ((caj)this).aaJ();
            }
            return this.loI;
        }
        switch (bpu.kh[skillPartTypes.ordinal()]) {
            case 1: {
                return -2.0;
            }
            case 2: {
                hda hda2 = this.k(SFSkillConstants.SkillPartTypes.SKILLPART_PERFORMING);
                if (hda2 == null) {
                    if (this instanceof drk) {
                        return this.HG(((drk)((Object)this)).aaE());
                    }
                    return this.loI;
                }
                if (hda2.boy()) {
                    return -2.0;
                }
                return this.b(hda2);
            }
            case 3: 
            case 4: 
            case 5: {
                return this.loI;
            }
        }
        return 0.0;
    }

    public final void b(SFSkillConstants.SkillPartTypes skillPartTypes) {
        if (this.loJ != null) {
            this.loJ.b(skillPartTypes);
        }
    }

    public final void a(SFSkillConstants.SkillPartTypes skillPartTypes, oe oe2) {
        if (this.loJ != null) {
            this.loJ.a(skillPartTypes, oe2);
        }
    }

    public final void a(SFSkillConstants.SkillPartTypes skillPartTypes, boolean bl) {
        if (this.loJ != null) {
            this.loJ.a(skillPartTypes, bl);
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

    public final float i(SFSkillConstants.SkillPartTypes skillPartTypes) {
        assert (this.Initialized);
        if (skillPartTypes == null) {
            return 0.0f;
        }
        hda hda2 = this.k(skillPartTypes);
        if (hda2 == null) {
            return 0.0f;
        }
        return this.b(hda2);
    }

    public final boolean cop() {
        hda hda2 = this.k(SFSkillConstants.SkillPartTypes.SKILLPART_PERFORMING);
        if (hda2 == null) {
            return false;
        }
        return hda2.boy();
    }

    public final boolean j(SFSkillConstants.SkillPartTypes skillPartTypes) {
        if (skillPartTypes == null) {
            return false;
        }
        return this.k(skillPartTypes) != null;
    }

    public final hda k(SFSkillConstants.SkillPartTypes skillPartTypes) {
        if (this.loM == null) {
            return null;
        }
        int n = this.loM.length;
        for (int i = 0; i < n; ++i) {
            if (this.loM[i] == null || this.loM[i].alW() != skillPartTypes) continue;
            return this.loM[i];
        }
        return null;
    }

    protected final float coq() {
        return this.i(SFSkillConstants.SkillPartTypes.SKILLPART_PERFORMING);
    }

    protected final boolean cor() {
        return this.k(SFSkillConstants.SkillPartTypes.SKILLPART_PERFORMING) != null;
    }

    protected final hda a(SFSkillConstants.SkillPartTypes skillPartTypes, SFGUID sFGUID) {
        assert (skillPartTypes != null);
        assert (sFGUID != null);
        hda hda2 = this.k(skillPartTypes);
        if (hda2 == null) {
            return null;
        }
        if (!hda2.Ic().equals((Object)sFGUID)) {
            return null;
        }
        return hda2;
    }

    private void a(dzr dzr2) {
        if (dzr2.dt == null) {
            dkh.c((int)5, (String)"SFActiveSkill", (String)("handleTimerCreateResponse() TimerGUID is null in state '" + this.coo() + "'"));
            return;
        }
        switch (bpu.aFd[this.loG.ordinal()]) {
            case 5: {
                this.b(SFSkillConstants.SkillPartTypes.SKILLPART_ATTACK, dzr2.dt);
                break;
            }
            case 6: {
                this.b(SFSkillConstants.SkillPartTypes.SKILLPART_PERFORMING, dzr2.dt);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFActiveSkill", (String)("handleTimerCreateResponse() Skill '" + this.getName() + "' received timerGUID in invalid state: " + this.loG));
                assert (false);
                return;
            }
        }
    }

    protected void a(idt idt2) {
        if (idt2.dt == null) {
            dkh.c((int)5, (String)"SFActiveSkill", (String)("handleTimerTimeoutMessage() TimerGUID is null in state '" + this.coo() + "'"));
            return;
        }
        switch (bpu.aFd[this.loG.ordinal()]) {
            case 5: {
                bdk bdk2 = (bdk)this.a(SFSkillConstants.SkillPartTypes.SKILLPART_ATTACK, idt2.dt);
                if (bdk2 == null) {
                    dkh.c((int)5, (String)"SFActiveSkill", (String)"handleTimerTimeoutMessage() No matching attack skilltimer found.");
                    return;
                }
                assert (bdk2.bov());
                bdk2.reset();
                if (this.aIK()) {
                    dkh.c((int)5, (String)"SFActiveSkill", (String)"handleTimerTimeoutMessage() ????????????????");
                    break;
                }
                if (bdk2.JG() && this.cdE()) {
                    bdk2.cm(true);
                    break;
                }
                this.b(SFActiveSkill.SkillStates.PERFORMING);
                break;
            }
            case 4: {
                bdk bdk3 = (bdk)this.a(SFSkillConstants.SkillPartTypes.SKILLPART_ATTACK, idt2.dt);
                if (bdk3 == null) {
                    dkh.c((int)5, (String)"SFActiveSkill", (String)"handleTimerTimeoutMessage() No matching attack skilltimer found.");
                    return;
                }
                assert (bdk3.bov());
                bdk3.reset();
                this.b(SFActiveSkill.SkillStates.IDLE);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFActiveSkill", (String)("handleTimerTimeoutMessage() Skill '" + this.getName() + "' received message in invalid state: '" + this.coo() + "'"));
                assert (false);
                return;
            }
        }
    }

    private void b(SFSkillConstants.SkillPartTypes skillPartTypes, SFGUID sFGUID) {
        assert (skillPartTypes != null);
        assert (sFGUID != null);
        hda hda2 = this.k(skillPartTypes);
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
        int n;
        int n2;
        this.dfSelectScarab();
        if (knm.kCc) {
            return true;
        }
        if (this.loK != null) {
            n2 = this.loK.length;
            for (n = 0; n < n2; ++n) {
                if (!this.loK[n].cla() || this.loK[n].clb()) continue;
                if (this.cdE()) {
                    // empty if block
                }
                this.HM.a(this.cdz(), false, this.loK[n]);
                return false;
            }
        }
        if (this.dfActiveScarabConstraints() != null) {
            n2 = this.dfActiveScarabConstraints().length;
            for (n = 0; n < n2; ++n) {
                if (!this.dfActiveScarabConstraints()[n].cla() || this.dfActiveScarabConstraints()[n].clb()) continue;
                if (this.cdE()) {
                    // empty if block
                }
                this.HM.a(this.cdz(), false, this.dfActiveScarabConstraints()[n]);
                return false;
            }
        }
        return true;
    }

    protected final boolean cot() {
        int n;
        int n2;
        this.dfSelectScarab();
        if (knm.kCc) {
            return true;
        }
        if (this.loK != null) {
            n2 = this.loK.length;
            for (n = 0; n < n2; ++n) {
                if (!this.loK[n].ckZ() || this.loK[n].clb()) continue;
                if (this.cdE()) {
                    // empty if block
                }
                this.HM.a(this.cdz(), true, this.loK[n]);
                return false;
            }
        }
        if (this.dfActiveScarabConstraints() != null) {
            n2 = this.dfActiveScarabConstraints().length;
            for (n = 0; n < n2; ++n) {
                if (!this.dfActiveScarabConstraints()[n].ckZ() || this.dfActiveScarabConstraints()[n].clb()) continue;
                if (this.cdE()) {
                    // empty if block
                }
                this.HM.a(this.cdz(), true, this.dfActiveScarabConstraints()[n]);
                return false;
            }
        }
        return true;
    }

    protected final lfn cou() {
        int n;
        int n2;
        if (this.loK != null) {
            n2 = this.loK.length;
            for (n = 0; n < n2; ++n) {
                if (this.loK[n].Ch() == null) continue;
                return this.loK[n];
            }
        }
        if (this.dfActiveScarabConstraints() != null) {
            n2 = this.dfActiveScarabConstraints().length;
            for (n = 0; n < n2; ++n) {
                if (this.dfActiveScarabConstraints()[n].Ch() == null) continue;
                return this.dfActiveScarabConstraints()[n];
            }
        }
        return null;
    }

    protected void aIL() {
    }

    private void dfScarabReset_cov() {
        int n;
        int n2;
        if (this.loK != null) {
            n2 = this.loK.length;
            for (n = 0; n < n2; ++n) {
                if (!this.loK[n].ckZ()) continue;
                this.loK[n].reset();
            }
        }
        if (this.dfActiveScarabConstraints() != null) {
            n2 = this.dfActiveScarabConstraints().length;
            for (n = 0; n < n2; ++n) {
                if (!this.dfActiveScarabConstraints()[n].ckZ()) continue;
                this.dfActiveScarabConstraints()[n].reset();
            }
        }
    }

    public final void kd(float f) {
        assert (this.loL instanceof jvp);
        assert (f >= 0.0f);
        assert (f <= 1.0f);
        if (this.cdE()) {
            // empty if block
        }
        if (f < 0.0f) {
            dkh.c((int)5, (String)"SFActiveSkill", (String)("notifyChargingMovementSensorTriggered() CurrentChargingProgress is invalid for skill " + this.toString()));
            dkh.c((int)5, (String)"SFActiveSkill", (String)("notifyChargingMovementSensorTriggered() CurrentChargingProgress=" + f));
            f = 0.0f;
        } else if (f > 1.0f) {
            dkh.c((int)5, (String)"SFActiveSkill", (String)("notifyChargingMovementSensorTriggered() CurrentChargingProgress is invalid for skill " + this.toString()));
            dkh.c((int)5, (String)"SFActiveSkill", (String)("notifyChargingMovementSensorTriggered() CurrentChargingProgress=" + f));
            f = 1.0f;
        }
        this.loQ = f;
        switch (bpu.aFd[this.loG.ordinal()]) {
            case 2: {
                jvp jvp2 = (jvp)this.loL;
                assert (jvp2.jSN);
                if (f < jvp2.jSM) {
                    if (this.cdE()) {
                        ((fgx)this).a(this.hQ, true, false);
                    }
                    this.com();
                    break;
                }
                this.b(SFActiveSkill.SkillStates.PRE_ATTACK);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFActiveSkill", (String)("notifyChargingMovementSensorTriggered() Skill '" + this.getName() + "' is in invalid state: '" + this.loG.name() + "'"));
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
        switch (bpu.aFd[this.loG.ordinal()]) {
            case 2: {
                jvp jvp2 = (jvp)this.loL;
                if (jvp2.jSO) {
                    this.b(SFActiveSkill.SkillStates.PRE_ATTACK);
                    break;
                }
                this.b(SFActiveSkill.SkillStates.AWAITING_STOP_MESSAGE);
                break;
            }
            case 7: {
                this.b(SFActiveSkill.SkillStates.PRE_ATTACK);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFActiveSkill", (String)("notifyChargingTimerTimedOut() Skill '" + this.getName() + "' is in invalid state: '" + this.loG.name() + "'"));
                assert (false);
                return;
            }
        }
    }

    public final void h(oe oe2) {
        assert (this.iGL);
        if (this.loG != SFActiveSkill.SkillStates.IDLE) {
            return;
        }
        if (oe2 == null) {
            return;
        }
        this.loO = oe2;
        this.a(SFSkillConstants.SkillPartTypes.SKILLPART_PERFORMING, this.loO);
        this.ZO();
    }

    public final void pg(boolean bl) {
        assert (this.iGL);
        if (this.loG != SFActiveSkill.SkillStates.IDLE) {
            return;
        }
        this.a(SFSkillConstants.SkillPartTypes.SKILLPART_PERFORMING, true);
        if (bl) {
            this.ZQ();
        } else {
            this.ZP();
        }
    }

    public final void i(oe oe2) {
        assert (this.iGL);
        if (this.loG != SFActiveSkill.SkillStates.IDLE) {
            return;
        }
        if (oe2 == null) {
            return;
        }
        this.loO = oe2;
        this.a(SFSkillConstants.SkillPartTypes.SKILLPART_PERFORMING, oe2);
        this.Ne();
    }

    public final void d(cyu cyu2) {
        assert (cyu2 != null);
        assert (cyu2.alX() != null);
        if (this.HM.bWI() == null) {
            return;
        }
        if (cyu2.alX() == SFSkillConstants.TargetObjectTypes.TARGETOBJECT_FIRSTPERSON_HANDS) {
            if (this.HM instanceof lai) {
                float f = 0.0f;
                ((lai)this.HM).a(cyu2, f);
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
            this.MessageDelegator.x((SFMessageBase)jgp2);
        } else {
            this.MessageDelegator.d((SFMessageBase)jgp2);
        }
        if (cyu2.alZ()) {
            assert (this.cdE());
            SFGUID sFGUID2 = this.atU().boz();
            jgp2 = (jgp)this.MessageDelegator.a(7425, this.GUID, sFGUID2);
            jgp2.jzv = cyu2.oG();
            this.MessageDelegator.d((SFMessageBase)jgp2);
        }
    }

    public final void e(cyu cyu2) {
        assert (cyu2 != null);
        assert (cyu2.alX() != null);
        assert (cyu2.alX() != SFSkillConstants.TargetObjectTypes.TARGETOBJECT_MOUNT);
        if (this.HM.bWI() == null) {
            return;
        }
        if (cyu2.alX() == SFSkillConstants.TargetObjectTypes.TARGETOBJECT_FIRSTPERSON_HANDS) {
            if (this.HM instanceof lai) {
                ((lai)this.HM).b(cyu2);
            }
            return;
        }
        switch (bpu.cKJ[cyu2.alY().ordinal()]) {
            case 1: 
            case 2: {
                SFGUID sFGUID = this.HM.c(cyu2.alX());
                if (sFGUID == null) {
                    return;
                }
                glv glv2 = (glv)this.MessageDelegator.a(7426, this.GUID, sFGUID);
                glv2.hsu = cyu2.oG();
                this.MessageDelegator.x((SFMessageBase)glv2);
                break;
            }
            default: {
                return;
            }
        }
    }

    public final void b(int n, double d, int n2) {
        assert (d > 0.0) : this.getName();
        bbw bbw2 = (bbw)this.MessageDelegator.a(4353, this.GUID, this.MessageDelegator.getGUID());
        bbw2.bwt = n;
        bbw2.bT = this.GUID;
        bbw2.StartTime = 0.0;
        bbw2.mN = d;
        bbw2.bwu = n2;
        this.MessageDelegator.x((SFMessageBase)bbw2);
    }

    protected final void a(SFGUID sFGUID, int n, boolean bl) {
        cju cju2 = (cju)this.MessageDelegator.a(4355, this.GUID, this.MessageDelegator.getGUID());
        cju2.bwt = n;
        cju2.dt = sFGUID;
        cju2.dGW = bl;
        this.MessageDelegator.x((SFMessageBase)cju2);
    }

    protected void ce() {
        this.dfScarabReset_ce();
        this.dfScarabSelection = null;
    }

    private void cov() {
        this.dfScarabReset_cov();
        this.dfScarabSelection = null;
    }

    private void dfSelectScarab() {
        if (this.dfScarabSelection == null) {
            this.dfScarabSelection = DfPrismaticScarab.select(this, this.dMO);
        }
    }

    private lfn[] dfActiveScarabConstraints() {
        lfn[] lfnArray = this.dfScarabSelection;
        if (this.dfScarabSelection == null) {
            lfnArray = this.dMO;
        }
        return lfnArray;
    }
}

