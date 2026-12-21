// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

import spenefett.gamelogic.darkfall.SFDarkfallConstants$PvpFlag;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.pvemastery.SFPveMasteryConfig;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingGroupTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$RelationTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ReportTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetObjectTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillController;
import spenefett.gamelogic.framework.object.skill.util.SFSkillController$ControllerOperationTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillTimer;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public abstract class SFActiveSkill
extends dhf {
    private SFActiveSkill$SkillStates vub = null;
    private boolean copf = false;
    private SFSkillConstants$BlockingTypes vuc = null;
    private SFSkillConstants$ReportTypes vud = null;
    private int hig = 0;
    private boolean vue = false;
    private float vuf = 0.0f;
    private djh vug = null;
    private axn[] vuh = null;
    protected axn[] vui = null;
    protected SFSkillController vuj = null;
    private SFSkillTimer[] vuk = null;
    protected dml vul = new dml();
    protected dnq vum = null;
    private int[] cljz = new int[0];
    protected int hjo = 0;
    protected boolean vun = false;
    protected boolean vuo = false;
    private long copg = 0L;
    protected float vup = 0.0f;
    private boolean Enabled;
    private int vuq = -1;
    private float vur = 0.0f;
    private long vus = 0L;

    public final void xfs() {
        this.copg = System.currentTimeMillis();
    }

    public final long xft() {
        return this.copg;
    }

    public final boolean xfu() {
        return this.vub == SFActiveSkill$SkillStates.CHARGING || this.vub == SFActiveSkill$SkillStates.AWAITING_CHARGINGTIMER_TIMEOUT || this.vub == SFActiveSkill$SkillStates.AWAITING_STOP_MESSAGE;
    }

    public final double xfv() {
        try {
            SFSkillTimer sFSkillTimer = this.aae(SFSkillConstants$SkillPartTypes.SKILLPART_BLOCKING_RESTART);
            if (sFSkillTimer == null || sFSkillTimer.jag() <= 0) {
                return 0.0;
            }
            return this.aaa(sFSkillTimer);
        }
        catch (RuntimeException runtimeException) {
            return 0.0;
        }
    }

    public final SFActiveSkill$SkillStates ilr() {
        return this.vub;
    }

    public boolean ils() {
        return this.vue;
    }

    public void aqp(boolean bl) {
        this.vue = bl;
    }

    public final SFSkillConstants$BlockingTypes ilt() {
        return this.vuc;
    }

    public final void aaa(SFSkillConstants$BlockingTypes sFSkillConstants$BlockingTypes) {
        this.vuc = sFSkillConstants$BlockingTypes;
    }

    public final SFSkillConstants$ReportTypes ilu() {
        return this.vud;
    }

    public final void aaa(SFSkillConstants$ReportTypes sFSkillConstants$ReportTypes) {
        this.vud = sFSkillConstants$ReportTypes;
    }

    public final int ilv() {
        return this.hig;
    }

    public final void bwa(int n) {
        this.hig = n;
    }

    public final float ilw() {
        return this.vuf;
    }

    public final void ako(float f) {
        this.vuf = f;
    }

    public final dmd[] ilx() {
        if (this.vug != null) {
            return this.vug.iud();
        }
        return null;
    }

    public final void aaa(dmd[] dmdArray) {
        if (this.vug == null) {
            this.vug = new djh(this);
        }
        if (dmdArray != null) {
            for (int i = 0; i < dmdArray.length; ++i) {
                if (!(dmdArray[i] instanceof dme)) continue;
                ((dme)dmdArray[i]).afb(this);
            }
        }
        this.vug.aab(dmdArray);
    }

    public final axn[] ily() {
        return this.vuh;
    }

    public final void aaa(axn[] axnArray) {
        assert (axnArray != null);
        assert (this.vuh == null);
        this.vuh = axnArray;
        int n = this.vuh.length;
        for (int i = 0; i < n; ++i) {
            this.vuh[i].aaa(this);
        }
    }

    public final axn[] ilz() {
        return this.vui;
    }

    public final void aab(axn[] axnArray) {
        assert (axnArray != null);
        assert (this.vui == null);
        this.vui = axnArray;
        int n = this.vui.length;
        for (int i = 0; i < n; ++i) {
            this.vui[i].aaa(this);
        }
    }

    public final SFSkillController ima() {
        return this.vuj;
    }

    public final void aaa(SFSkillController sFSkillController) {
        this.vuj = sFSkillController;
    }

    public final SFSkillTimer[] imb() {
        return this.vuk;
    }

    public final void aaa(SFSkillTimer[] sFSkillTimerArray) {
        this.vuk = sFSkillTimerArray;
    }

    public final dnp[] imc() {
        if (this.vug != null) {
            return this.vug.iue();
        }
        return null;
    }

    public final void aaa(dnp[] dnpArray) {
        if (this.vug == null) {
            this.vug = new djh(this);
        }
        this.vug.aab(dnpArray);
    }

    public final dml imd() {
        return this.vul;
    }

    public final int[] wfw() {
        return (int[])(this.vum == null ? this.cljz : this.vum.cljz).clone();
    }

    public final dnp aaa(dnp dnp2, dnq dnq2) {
        int[] nArray = dnq2 == null ? (this.vum == null ? this.cljz : this.vum.cljz) : dnq2.cljz;
        int n = rct.aad(nArray, dnp2.getSpecialEffectType());
        if (n == dnp2.getSpecialEffectType()) {
            return dnp2;
        }
        dnp dnp3 = dnp2.jas();
        dnp3.setSpecialEffectType(n);
        return dnp3;
    }

    public final dnq ime() {
        return this.vum;
    }

    public final int ciu() {
        return this.hjo;
    }

    public final float imf() {
        return this.vup;
    }

    public final djd img() {
        return this.rcs.isy().hbf();
    }

    public final djf imh() {
        return this.rcs.isy().hbg();
    }

    public final void imi() {
        if (this.imj()) {
            this.rcs.aal(this);
        }
        this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_SKILL_FAILED);
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.vwm) {
            if (this.vuj != null) {
                nhv.aav(5, "SFActiveSkill", "initialize() Subskill '" + this.ioq() + "' should not have a skillcontroller.");
                assert (false);
            }
        } else if (this.vuj == null) {
            nhv.aav(5, "SFActiveSkill", "initialize() Skill '" + this.ioq() + "' is missing a skillcontroller.");
            assert (false);
        }
        this.vub = SFActiveSkill$SkillStates.IDLE;
    }

    @Override
    public final boolean isEnabled() {
        this.imx();
        return this.Enabled;
    }

    public final boolean imj() {
        switch (this.vud) {
            case REPORT_SKILL_FAILURE: 
            case REPORT_SKILL_FAILURE_AND_SUCCESS: {
                return true;
            }
        }
        return false;
    }

    public final boolean imk() {
        switch (this.vud) {
            case REPORT_SKILL_FAILURE_AND_SUCCESS: {
                return true;
            }
        }
        return false;
    }

    public final boolean iml() {
        return this.vub != SFActiveSkill$SkillStates.IDLE;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 4354: {
                this.aaa((hbn)sFMessageBase);
                break;
            }
            case 4357: {
                this.aaa((hbt)sFMessageBase);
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
        if (this.vub != SFActiveSkill$SkillStates.IDLE) {
            this.inc();
        }
    }

    @Override
    public void aaa(diz diz2, boolean bl) {
        aym aym2;
        int n;
        int n2;
        super.aaa(diz2, bl);
        if (!bl && ddt.txe) {
            return;
        }
        if (this.vuh != null) {
            n2 = this.vuh.length;
            for (n = 0; n < n2; ++n) {
                if (!(this.vuh[n] instanceof aym) || !SFResourceConstants.bvb((aym2 = (aym)this.vuh[n]).cgd())) continue;
                aym2.cgj();
            }
        }
        if (this.vui != null) {
            n2 = this.vui.length;
            for (n = 0; n < n2; ++n) {
                if (!(this.vui[n] instanceof aym) || !SFResourceConstants.bvb((aym2 = (aym)this.vui[n]).cgd())) continue;
                aym2.cgj();
            }
        }
    }

    @Override
    public final String fdv() {
        return super.fdv() + " SessionID=" + this.hjo;
    }

    @Override
    public void aae(dhf dhf2) {
        int n;
        int n2;
        Object[] objectArray;
        super.aae(dhf2);
        SFActiveSkill sFActiveSkill = (SFActiveSkill)dhf2;
        sFActiveSkill.aaa(this.vuc);
        sFActiveSkill.aaa(this.vud);
        sFActiveSkill.bwa(this.hig);
        sFActiveSkill.ako(this.vuf);
        if (this.vug != null) {
            this.vug.aan(sFActiveSkill);
        }
        if (this.vui != null) {
            objectArray = new axn[this.vui.length];
            n2 = this.vui.length;
            for (n = 0; n < n2; ++n) {
                objectArray[n] = this.vui[n].cep();
            }
            sFActiveSkill.aab((axn[])objectArray);
        }
        if (this.vuj != null) {
            sFActiveSkill.aaa(this.vuj.izw());
        }
        if (this.vuk != null) {
            objectArray = new SFSkillTimer[this.vuk.length];
            n2 = objectArray.length;
            for (n = 0; n < n2; ++n) {
                objectArray[n] = this.vuk[n].jal();
            }
            sFActiveSkill.aaa((SFSkillTimer[])objectArray);
        }
    }

    public void imm() {
        int n;
        int n2;
        if (SFSkillConstants.bwz(this.SkillType)) {
            // empty if block
        }
        this.vub = SFActiveSkill$SkillStates.IDLE;
        this.vun = false;
        this.vul.reset();
        this.vum = null;
        this.cljz = new int[0];
        this.hjo = 0;
        this.vup = 0.0f;
        this.vuo = false;
        if (this.vuh != null) {
            n2 = this.vuh.length;
            for (n = 0; n < n2; ++n) {
                this.vuh[n].reset();
            }
        }
        if (this.vui != null) {
            n2 = this.vui.length;
            for (n = 0; n < n2; ++n) {
                this.vui[n].reset();
            }
        }
        if (this.vuk != null) {
            n2 = this.vuk.length;
            for (n = 0; n < n2; ++n) {
                assert (this.vuk[n] != null);
                if (this.vuk[n] instanceof dnm) {
                    ((dnm)this.vuk[n]).arv(false);
                }
                if (!this.vuk[n].jai()) continue;
                if (this.vuk[n].jaj() != null) {
                    this.aab(this.vuk[n].jaj(), this.vuk[n].jaf(), false);
                } else {
                    nhv.aav(5, "SFActiveSkill", "resetSkill() SkillTimer is created but TimerGUID is null in skill '" + this.ioq() + "'");
                    nhv.aav(5, "SFActiveSkill", "resetSkill() " + String.valueOf(this.vuk[n]));
                }
                this.vuk[n].jan();
            }
        }
    }

    protected void imn() {
    }

    protected boolean imo() {
        return false;
    }

    protected final SFGUID bat(SFGUID sFGUID) {
        assert (this.ioy());
        return net.abd(this.GUID.getNodeID(), sFGUID);
    }

    protected void imp() {
    }

    protected final void imq() {
        if (this.vui == null || ddt.txs) {
            return;
        }
        if (kps.adz(this.SkillType, SFSkillConstants.wdl) && this.rcs.isy() instanceof cux) {
            this.imv();
        } else {
            this.imu();
        }
    }

    protected void imr() {
    }

    protected void ims() {
    }

    protected int imt() {
        if (kps.adz(this.SkillType, SFSkillConstants.way)) {
            return this.rcs.isy().haf().wyn;
        }
        if (kps.adz(this.SkillType, SFSkillConstants.wdl)) {
            return this.rcs.isy().haf().wyn;
        }
        return this.SkillType;
    }

    private void imu() {
        int n = this.vui.length;
        for (int i = 0; i < n; ++i) {
            if (!(this.vui[i] instanceof axp)) continue;
            ((axp)((Object)this.vui[i])).cdy();
        }
    }

    private void imv() {
        int n;
        boolean bl = this.xfw();
        if (!bl) {
            this.imu();
            return;
        }
        int n2 = 0;
        int n3 = this.vui.length;
        for (n = 0; n < n3; ++n) {
            aym aym2;
            if (!(this.vui[n] instanceof aym) || (aym2 = (aym)this.vui[n]).cgg() == null || !SFResourceConstants.bvc(aym2.cgd())) continue;
            ++n2;
        }
        if (n2 == 0) {
            this.imu();
            return;
        }
        n = (int)(niu.six().siy() * (float)n2);
        n3 = 0;
        int n4 = this.vui.length;
        for (int i = 0; i < n4; ++i) {
            if (!(this.vui[i] instanceof axp)) continue;
            if (this.vui[i] instanceof aym) {
                aym aym3 = (aym)this.vui[i];
                if (aym3.cgg() == null) continue;
                if (SFResourceConstants.bvc(aym3.cgd())) {
                    if (n3 == n) {
                        aym3.cgm();
                    } else {
                        aym3.cdy();
                    }
                    ++n3;
                    continue;
                }
            }
            ((axp)((Object)this.vui[i])).cdy();
        }
    }

    private boolean xfw() {
        aiq aiq2 = ((cux)this.rcs.isy()).bes();
        if (aiq2 == null) {
            return false;
        }
        int n = aiq2.erb(6);
        return rpg.aaa(n, rpg.cpko);
    }

    private boolean imw() {
        assert (this.Initialized);
        cnw cnw2 = this.rcs.isy().hah().goy();
        if (!cnw2.fnf()) {
            return false;
        }
        if (rno.feb(this.SkillType)) {
            int n = rno.aos(this.SkillType, this.rcs.isy().haf().wyn);
            dhf dhf2 = n > 0 ? this.rcs.bzj(n) : null;
            return dhf2 instanceof SFActiveSkill && ((SFActiveSkill)dhf2).imw();
        }
        if (kps.adz(this.SkillType, SFSkillConstants.way)) {
            if (cnw2.gno() != 2) {
                return false;
            }
            if (cnw2.goe() && kps.adz(this.SkillType, SFSkillConstants.wha)) {
                return this.aaj(cnw2);
            }
            return this.aal(cnw2);
        }
        if (kps.adz(this.SkillType, SFSkillConstants.wdl)) {
            if (cnw2.gno() != 3) {
                return false;
            }
            if (cnw2.goi()) {
                return false;
            }
            return this.aak(cnw2);
        }
        if (kps.adz(this.SkillType, SFSkillConstants.wdc)) {
            if (kps.adz(this.SkillType, SFSkillConstants.wea)) {
                return true;
            }
            return !cnw2.goi();
        }
        if (kps.adz(this.SkillType, SFSkillConstants.wde)) {
            return true;
        }
        if (kps.adz(this.SkillType, SFSkillConstants.wdm)) {
            return !cnw2.goi();
        }
        if (kps.adz(this.SkillType, SFSkillConstants.wdg)) {
            return true;
        }
        if (kps.adz(this.SkillType, SFSkillConstants.wdi)) {
            return true;
        }
        if (kps.adz(this.SkillType, SFSkillConstants.wdb)) {
            if (cnw2.gno() != 2) {
                return false;
            }
            doi doi2 = this.rcs.isy().haf();
            if (doi2.gdu <= 0) {
                return false;
            }
            assert (doi2.wyn > 0);
            assert (doi2.xui > 0);
            return doi2.jbw();
        }
        if (SFSkillConstants.copv > 0 && this.SkillType == SFSkillConstants.copv) {
            if (cnw2.gno() != 2) {
                return false;
            }
            doi doi3 = this.rcs.isy().haf();
            return doi3.gdu > 0 && doi3.jbw();
        }
        if (kps.adz(this.SkillType, SFSkillConstants.cigm)) {
            if (this.rcs.isy().dpd()) {
                return true;
            }
            int n = qsz.ekz(this.SkillType);
            if (n == 0) {
                return true;
            }
            afx afx2 = this.rcs.isy().gvx().adi(4103);
            if (afx2 == null || afx2.aop() != n) {
                return false;
            }
            return this.fdr(n);
        }
        return false;
    }

    private boolean aaj(cnw cnw2) {
        cog cog2;
        if (cnw2.gnl() == 1) {
            return true;
        }
        return this.rcs.isy() instanceof cuu && (cog2 = (cog)this.rcs.isy().hah()).gps().glu();
    }

    private boolean aak(cnw cnw2) {
        assert (cnw2 != null);
        if (cnw2.gnn() == 4) {
            return false;
        }
        int n = this.rcs.isy().haf().wyn;
        if (n <= 0) {
            return false;
        }
        return kps.adz(this.SkillType, n);
    }

    private boolean aal(cnw cnw2) {
        assert (cnw2 != null);
        doi doi2 = this.rcs.isy().haf();
        if (doi2.gdu <= 0) {
            return false;
        }
        assert (doi2.wyn > 0);
        assert (doi2.xui > 0);
        if (kps.adz(this.SkillType, SFSkillConstants.wan)) {
            return doi2.jbw();
        }
        if (kps.adz(this.SkillType, SFSkillConstants.wao)) {
            return doi2.jbw();
        }
        if (!kps.adz(this.SkillType, doi2.xui)) {
            return false;
        }
        if (!doi2.jbo()) {
            return false;
        }
        int n = doi2.wyn;
        if (kps.adz(this.SkillType, SFSkillConstants.wap)) {
            if (kps.adz(this.SkillType, SFSkillConstants.wan)) {
                return cnw2.gno() == 2;
            }
            if (kps.adz(this.SkillType, SFSkillConstants.wha)) {
                return cnw2.goe();
            }
            if (cnw2.goe()) {
                return kps.adz(this.SkillType, n);
            }
            if (kps.adz(this.SkillType, n)) {
                return true;
            }
            int n2 = dho.aaa(n, SFSkillConstants$RelationTypes.SPECIAL_ATTACKS_SKILL);
            if (n2 <= 0) {
                return false;
            }
            return kps.adz(this.SkillType, n2);
        }
        if (kps.adz(this.SkillType, SFSkillConstants.wad)) {
            if (kps.adz(this.SkillType, n)) {
                return true;
            }
            int n3 = dho.aaa(n, SFSkillConstants$RelationTypes.SPECIAL_ATTACKS_SKILL);
            if (n3 <= 0) {
                return false;
            }
            return kps.adz(this.SkillType, n3);
        }
        if (kps.adz(this.SkillType, SFSkillConstants.wax)) {
            return true;
        }
        if (kps.adz(this.SkillType, SFSkillConstants.waq)) {
            return SFInventoryConstants$WeaponTypes.isNaturalWeapon(doi2.jbr());
        }
        return false;
    }

    private boolean fdr(int n) {
        String[] stringArray = qsz.fau(n);
        int[] nArray = qsz.faw(n);
        int n2 = 0;
        for (int i = 0; i < stringArray.length && i < nArray.length; ++i) {
            if (kps.arm(stringArray[i]) != this.SkillType) continue;
            n2 = nArray[i];
            break;
        }
        if (n2 <= 1) {
            return true;
        }
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        afx afx2 = this.rcs.isy().gvx().adi(qsz.elg(n));
        if (sFPveMasteryConfig == null || afx2 == null) {
            return true;
        }
        return sFPveMasteryConfig.getLevelForMp(afx2.aop()) >= n2;
    }

    private void imx() {
        boolean bl = this.imw();
        if (bl != this.Enabled) {
            this.Enabled = bl;
        }
    }

    public final boolean imy() {
        assert (this.vub != null);
        return this.vub == SFActiveSkill$SkillStates.IDLE;
    }

    public final boolean imz() {
        assert (this.vub != null);
        switch (this.vub.ordinal()) {
            case 0: {
                return false;
            }
            case 1: 
            case 3: 
            case 6: {
                return true;
            }
            case 4: 
            case 5: {
                assert (this.vuj != null);
                return this.vuj.xqg == SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_START_CHARGING ? this.vuj.xqh == SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_STOP_SKILL : this.vuj.xqg == SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_START_SKILL && this.vuj.xqh == SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_STOP_SKILL;
            }
        }
        return false;
    }

    public final boolean ina() {
        assert (this.vub != null);
        return this.vub == SFActiveSkill$SkillStates.PERFORMING;
    }

    public abstract boolean inb();

    public final void inc() {
        if (this.vub == SFActiveSkill$SkillStates.IDLE) {
            return;
        }
        if (this.vub == SFActiveSkill$SkillStates.PERFORMING) {
            this.aqq(false);
        } else {
            this.ini();
        }
    }

    public final void xfx() {
        if (this.vub == SFActiveSkill$SkillStates.IDLE) {
            return;
        }
        this.vuo = true;
        this.inc();
    }

    public final void ind() {
        if (this.vub != SFActiveSkill$SkillStates.PRE_ATTACK && this.vub != SFActiveSkill$SkillStates.PERFORMING) {
            return;
        }
        if (this.inr()) {
            return;
        }
        if (this.vub == SFActiveSkill$SkillStates.PERFORMING) {
            this.aqq(false);
        } else {
            this.ini();
        }
    }

    public final void aaa(gri gri2) {
        SFActiveSkill$SkillStates sFActiveSkill$SkillStates;
        if (gri2.SkillType <= 0) {
            nhv.aav(5, "SFActiveSkill", "handleStateChangeMessage() SkillType is invalid.");
            return;
        }
        if (gri2.hjo <= 0) {
            nhv.aav(5, "SFActiveSkill", "handleStateChangeMessage() SessionID is invalid.");
            return;
        }
        if (gri2.ajrx < 0) {
            nhv.aav(5, "SFActiveSkill", "handleStateChangeMessage() SkillState is invalid.");
            return;
        }
        if (this.vun) {
            this.vun = false;
        }
        if ((sFActiveSkill$SkillStates = SFActiveSkill$SkillStates.getSkillState(gri2.ajrx)) == null) {
            nhv.aav(5, "SFActiveSkill", "handleStateChangeMessage() Invalid skillstate provided: " + gri2.ajrx);
            return;
        }
        if (gri2.xoo) {
            if (gri2.Position == null) {
                nhv.aav(5, "SFActiveSkill", "handleStateChangeMessage() Position is null.");
                return;
            }
            if (gri2.Rotation == null) {
                nhv.aav(5, "SFActiveSkill", "handleStateChangeMessage() Rotation is null.");
                return;
            }
            if (gri2.dbh <= 0.0) {
                nhv.aav(5, "SFActiveSkill", "handleStateChangeMessage() Time is invalid.");
                return;
            }
            if (gri2.ajrx != SFActiveSkill$SkillStates.PERFORMING.ordinal()) {
                nhv.aav(5, "SFActiveSkill", "handleStateChangeMessage() ViewData should only be provided when entering state PERFORMING.");
                return;
            }
            this.vul.xoo = true;
            this.vul.nev = gri2.Position;
            this.vul.nex = gri2.Rotation;
            this.vul.dbh = gri2.dbh;
        }
        block0 : switch (this.vub.ordinal()) {
            case 1: {
                switch (sFActiveSkill$SkillStates.ordinal()) {
                    case 4: {
                        this.aaa(SFActiveSkill$SkillStates.PRE_ATTACK, false);
                        break block0;
                    }
                    case 5: {
                        this.aqr(false);
                        this.aaa(SFActiveSkill$SkillStates.PERFORMING, false);
                        break block0;
                    }
                }
                this.aac(this.ilr(), sFActiveSkill$SkillStates);
                return;
            }
            case 3: {
                switch (sFActiveSkill$SkillStates.ordinal()) {
                    case 4: {
                        this.aaa(SFActiveSkill$SkillStates.PRE_ATTACK, false);
                        break block0;
                    }
                    case 5: {
                        this.aqr(false);
                        this.aaa(SFActiveSkill$SkillStates.PERFORMING, false);
                        break block0;
                    }
                }
                this.aac(this.ilr(), sFActiveSkill$SkillStates);
                return;
            }
            case 4: {
                switch (sFActiveSkill$SkillStates.ordinal()) {
                    case 5: {
                        this.aaa(SFActiveSkill$SkillStates.PERFORMING, false);
                        break block0;
                    }
                }
                this.aac(this.ilr(), sFActiveSkill$SkillStates);
                return;
            }
            case 5: {
                switch (sFActiveSkill$SkillStates.ordinal()) {
                    case 0: {
                        this.aaa(SFActiveSkill$SkillStates.POST_ATTACK, false);
                        if (this.SkillType != SFSkillConstants.wdz) break block0;
                        this.ioa();
                        break block0;
                    }
                    case 6: {
                        this.aaa(SFActiveSkill$SkillStates.POST_ATTACK, false);
                        break block0;
                    }
                    default: {
                        this.aac(this.ilr(), sFActiveSkill$SkillStates);
                        return;
                    }
                }
            }
            case 6: {
                if (!this.ioy()) break;
                nhv.aav(5, "SFActiveSkill", "handleStateChangeMessage() ServerSkill '" + this.ioq() + "' received message in unhandled state.");
                nhv.aav(5, "SFActiveSkill", "handleStateChangeMessage() CurrentState='" + String.valueOf((Object)this.vub) + "' NewState=" + String.valueOf((Object)sFActiveSkill$SkillStates));
                break;
            }
            default: {
                nhv.aav(5, "SFActiveSkill", "handleStateChangeMessage() Skill '" + this.ioq() + "' received message in unhandled state.");
                nhv.aav(5, "SFActiveSkill", "handleStateChangeMessage() CurrentState='" + String.valueOf((Object)this.vub) + "' NewState=" + String.valueOf((Object)sFActiveSkill$SkillStates));
                return;
            }
        }
    }

    public final void aaa(grh grh2) {
        if (grh2 == null) {
            return;
        }
        this.aqp(true);
        if (this.ioy()) {
            assert (grh2 != null) : this.toString();
            this.hjo = grh2.hjo;
        } else {
            this.hjo = this.rcs.itg();
        }
        this.aab(SFActiveSkill$SkillStates.PRE_ATTACK);
        this.vul.xop = true;
        this.vul.nex = grh2.Rotation;
        this.vul.nev = grh2.TargetPosition;
        this.vul.TargetPosition = grh2.TargetPosition;
        this.vul.TargetObjectGUID = grh2.TargetObjectGUID;
        this.vul.TargetResourceType = grh2.TargetResourceType;
        this.vul.njt = grh2.njt;
        this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_PRE_ATTACK);
        this.imp();
    }

    public final void aab(grh grh2) {
        Object object;
        this.cljz = new int[0];
        if (this.rcs.isy() instanceof cux) {
            object = (cux)this.rcs.isy();
            if (((cux)object).bes() != null) {
                this.cljz = ((cux)object).bes().wfs().est(this.SkillType);
            }
        } else if (!this.rcs.isy().gvu() && this.rcs.isy().dph()) {
            this.cljz = rcq.est(this.SkillType);
        }
        assert (this.Initialized);
        assert (this.vub == SFActiveSkill$SkillStates.IDLE);
        assert (this.vuj != null);
        assert (!this.vwm);
        if (grh2 != null) {
            if (!this.ioy() && this.SkillType == SFSkillConstants.wdz) {
                object = SFGuiManagerDarkfall.aoff.mkz();
                if (!((SFGuiDarkfall)object).anux.myn()) {
                    this.bau(this.rcs.isy().gwd());
                }
            }
            if ((grh2.ConfigType & 1) > 0) {
                if (grh2.qjl == null) {
                    nhv.aav(5, "SFActiveSkill", "startSkill() ActiveDirections array is null.");
                    return;
                }
                this.vul.qjl = grh2.qjl;
            }
            if ((grh2.ConfigType & 0x100) > 0) {
                this.vul.xoi = grh2.xoi;
            }
            if ((grh2.ConfigType & 2) > 0) {
                this.vul.xoj = grh2.xoj;
            }
            if ((grh2.ConfigType & 4) > 0) {
                if (grh2.TargetObjectGUID == null) {
                    nhv.aav(5, "SFActiveSkill", "startSkill() TargetObjectGUID is null.");
                    return;
                }
                this.vul.TargetObjectGUID = this.ioy() ? (grh2.TargetObjectGUID.equals(net.boys) ? grh2.TargetObjectGUID : this.bat(grh2.TargetObjectGUID)) : grh2.TargetObjectGUID;
                if ((grh2.ConfigType & 8) > 0) {
                    if (grh2.njt == null) {
                        nhv.aav(5, "SFActiveSkill", "startSkill() -config extra targetinfo- TargetMeshObjectGUID is null.");
                        return;
                    }
                    if (grh2.TargetPosition == null) {
                        nhv.aav(5, "SFActiveSkill", "startSkill() TargetPosition is null.");
                        return;
                    }
                    this.vul.njt = this.ioy() ? this.bat(grh2.njt) : grh2.njt;
                    this.vul.TargetResourceType = grh2.TargetResourceType;
                    this.vul.TargetPosition = grh2.TargetPosition;
                }
            }
            if ((grh2.ConfigType & 0x10) > 0) {
                if (grh2.xep <= 0) {
                    nhv.aav(5, "SFActiveSkill", "startSkill() CraftingResourceType is invalid.");
                    return;
                }
                if (grh2.xeq < 0 || rne.fda(grh2.xeq) > 100) {
                    nhv.aav(5, "SFActiveSkill", "startSkill() CraftingRestartCount is invalid.");
                    return;
                }
                this.vul.xep = grh2.xep;
                this.vul.xeq = rne.fda(grh2.xeq);
                this.vul.cory = rne.fdb(grh2.xeq);
                if ((grh2.ConfigType & 0x400) > 0) {
                    this.vul.corj = grh2.corj;
                }
            }
            if ((grh2.ConfigType & 0x20) > 0) {
                if (grh2.Position == null) {
                    nhv.aav(5, "SFActiveSkill", "startSkill() Position is null.");
                    return;
                }
                if (grh2.Rotation == null) {
                    nhv.aav(5, "SFActiveSkill", "startSkill() Rotation is null.");
                    return;
                }
                if (grh2.dbh <= 0.0) {
                    nhv.aav(5, "SFActiveSkill", "startSkill() Time is invalid.");
                    return;
                }
                this.vul.xoo = true;
                this.vul.nev = grh2.Position;
                this.vul.nex = grh2.Rotation;
                this.vul.dbh = grh2.dbh;
            }
            if ((grh2.ConfigType & 0x40) > 0) {
                if (grh2.mfo == null) {
                    nhv.aav(5, "SFActiveSkill", "startSkill() FlyingStates array is null.");
                    return;
                }
                this.vul.mfo = grh2.mfo;
            }
            if ((grh2.ConfigType & 0x80) > 0) {
                if (grh2.xok == null) {
                    nhv.aav(5, "SFActiveSkill", "startSkill() InteractionObjectGUID is null.");
                    return;
                }
                this.vul.xok = this.ioy() ? (grh2.xok.equals(net.boys) ? grh2.xok : this.bat(grh2.xok)) : grh2.xok;
            }
            if ((grh2.ConfigType & 0x200) > 0) {
                if (grh2.xol == null || grh2.xom == null || grh2.xon == null) {
                    nhv.aav(5, "SFActiveSkill", "startSkill() dye-batch arrays are null.");
                    return;
                }
                int n = grh2.xol.length;
                if (grh2.xom.length != n || grh2.xon.length != n) {
                    nhv.aav(5, "SFActiveSkill", "startSkill() dye-batch arrays length mismatch.");
                    return;
                }
                SFGUID[] sFGUIDArray = new SFGUID[n];
                SFGUID[] sFGUIDArray2 = new SFGUID[n];
                for (int i = 0; i < n; ++i) {
                    if (grh2.xol[i] == null || grh2.xom[i] == null) {
                        nhv.aav(5, "SFActiveSkill", "startSkill() dye-batch GUID is null.");
                        return;
                    }
                    if (this.ioy()) {
                        sFGUIDArray[i] = this.bat(grh2.xol[i]);
                        sFGUIDArray2[i] = this.bat(grh2.xom[i]);
                        continue;
                    }
                    sFGUIDArray[i] = grh2.xol[i];
                    sFGUIDArray2[i] = grh2.xom[i];
                }
                this.vul.xol = sFGUIDArray;
                this.vul.xom = sFGUIDArray2;
                this.vul.xon = grh2.xon;
            }
        }
        if (!this.ins()) {
            this.vul.reset();
            this.aac(grh2);
            this.iny();
            return;
        }
        assert (this.hjo == 0) : this.toString();
        if (this.ioy()) {
            assert (grh2 != null) : this.toString();
            this.hjo = grh2.hjo;
        } else {
            this.hjo = this.rcs.itg();
        }
        if (SFSkillConstants.bwz(this.SkillType)) {
            // empty if block
        }
        if (this.vuc != SFSkillConstants$BlockingTypes.BLOCK_NOTHING) {
            this.rcs.aaa(this.SkillType, this.vuc);
        }
        this.aad(grh2);
        switch (this.vuj.xqg) {
            case CONTROLLER_OPERATION_START_CHARGING: {
                this.aaa(SFActiveSkill$SkillStates.CHARGING, false);
                break;
            }
            case CONTROLLER_OPERATION_START_SKILL: {
                this.aaa(SFActiveSkill$SkillStates.PRE_ATTACK, false);
                break;
            }
            default: {
                return;
            }
        }
    }

    public void ine() {
        this.aaa(SFActiveSkill$SkillStates.CHARGING, false);
    }

    public void aaa(grj grj2) {
        assert (this.Initialized);
        assert (this.vub != SFActiveSkill$SkillStates.IDLE);
        block0 : switch (this.ilr().ordinal()) {
            case 1: {
                switch (this.vuj.xqh) {
                    case CONTROLLER_OPERATION_IGNORE: {
                        break block0;
                    }
                    case CONTROLLER_OPERATION_START_SKILL: {
                        if (grj2 != null && grj2.ajrz) {
                            this.inc();
                            return;
                        }
                        if (this.vup == 1.0f) {
                            this.aaa(SFActiveSkill$SkillStates.PRE_ATTACK);
                            return;
                        }
                        dne dne2 = (dne)this.vuj;
                        this.vup = this.rcs.itq().isu();
                        if (this.vup < dne2.xql) {
                            if (dne2.xqm) {
                                this.ini();
                                break block0;
                            }
                            this.aaa(SFActiveSkill$SkillStates.AWAITING_CHARGINGTIMER_TIMEOUT);
                            return;
                        }
                        this.aaa(SFActiveSkill$SkillStates.PRE_ATTACK);
                        break block0;
                    }
                    case CONTROLLER_OPERATION_STOP_SKILL: {
                        this.ini();
                        break block0;
                    }
                }
                return;
            }
            case 3: {
                if (this.vuj.xqh != SFSkillController$ControllerOperationTypes.CONTROLLER_OPERATION_START_SKILL) {
                    // empty if block
                }
                if (grj2 != null && grj2.ajrz) {
                    this.inc();
                    break;
                }
                this.aaa(SFActiveSkill$SkillStates.PRE_ATTACK);
                break;
            }
            case 5: {
                this.inh();
                break;
            }
            case 6: {
                break;
            }
            default: {
                this.ini();
            }
        }
    }

    public final void aaa(grl grl2) {
        assert (this.Initialized);
        assert (this.vub == SFActiveSkill$SkillStates.PERFORMING);
        if (grl2 == null) {
            return;
        }
        if (grl2.ConfigType <= 0) {
            return;
        }
        boolean bl = false;
        if ((grl2.ConfigType & 1) > 0) {
            if (grl2.qjl == null) {
                return;
            }
            if (this.vul.aag(grl2.qjl)) {
                this.vul.qjl = grl2.qjl;
                bl = true;
            }
        }
        if ((grl2.ConfigType & 2) > 0 && this.vul.xoj != grl2.xoj) {
            this.vul.xoj = grl2.xoj;
            bl = true;
            if (this.vul.xoj) {
                // empty if block
            }
        }
        if ((grl2.ConfigType & 0x40) > 0) {
            if (grl2.mfo == null) {
                return;
            }
            this.vul.mfo = grl2.mfo;
        }
        if (bl) {
            this.aab(grl2);
            this.bwb(grl2.ConfigType);
        }
    }

    public void aac(grh grh2) {
    }

    public void aad(grh grh2) {
        this.rcs.isy().aah(this);
    }

    public void inf() {
        if (this.aod() == SFSkillConstants.vxu && this.ioy()) {
            float f = dhk.aad((dhf)this, 2063);
            aiq aiq2 = this.imh().isy().bes();
            if (aiq2 != null) {
                aiq2.aaf((long)f);
                aiq2.aae(this.MessageDelegator.kbz().getTimeInMillis());
            }
        }
    }

    public void ing() {
    }

    protected void aab(grl grl2) {
    }

    protected final void inh() {
        this.aqq(true);
    }

    protected final void aqq(boolean bl) {
        assert (this.vub == SFActiveSkill$SkillStates.PERFORMING);
        this.ing();
        this.aaa(SFActiveSkill$SkillStates.POST_ATTACK, bl);
    }

    protected void bwb(int n) {
    }

    private void ini() {
        switch (this.vub.ordinal()) {
            case 1: 
            case 2: 
            case 3: {
                SFSkillTimer sFSkillTimer = this.aae(SFSkillConstants$SkillPartTypes.SKILLPART_CHARGING);
                if (sFSkillTimer == null) break;
                assert (!sFSkillTimer.jai());
                assert (sFSkillTimer.jaj() == null);
                this.aqr(true);
                break;
            }
            case 4: {
                dnm dnm2 = (dnm)this.aae(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK);
                if (dnm2 != null) {
                    if (dnm2.jai()) {
                        assert (dnm2.jaj() != null);
                        this.aab(dnm2.jaj(), dnm2.jaf(), false);
                        dnm2.jan();
                    } else assert (dnm2.jaj() == null);
                }
                this.inm();
                break;
            }
            case 6: {
                dnm dnm3 = (dnm)this.aae(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK);
                if (dnm3 != null) {
                    if (dnm3.jai()) {
                        assert (dnm3.jaj() != null);
                        this.aab(dnm3.jaj(), dnm3.jaf(), false);
                        dnm3.jan();
                    } else assert (dnm3.jaj() == null);
                }
                this.inl();
                break;
            }
            default: {
                nhv.aav(5, "SFActiveSkill", "stopRunningSkill() Stopping skill '" + this.ioq() + "' in unhandled state: " + this.ink());
                assert (false);
                break;
            }
        }
        this.aaa(SFActiveSkill$SkillStates.IDLE, false);
    }

    public final void inj() {
        assert (this.vub != null);
        assert (this.vub != SFActiveSkill$SkillStates.IDLE);
        assert (!this.ioy());
        if (this.vub != SFActiveSkill$SkillStates.PRE_ATTACK) {
            nhv.aav(5, "SFActiveSkill", "performStateChange() Skill '" + this.ioq() + "' is in invalid state: " + String.valueOf((Object)this.vub));
            return;
        }
        dnm dnm2 = (dnm)this.aae(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK);
        if (dnm2 == null) {
            nhv.aav(5, "SFActiveSkill", "performStateChange() No attack skilltimer found in skill '" + this.ioq() + "'");
            assert (false);
        } else if (dnm2.jai()) {
            if (!dnm2.inn()) {
                assert (dnm2.jaj() != null);
                this.aab(dnm2.jaj(), dnm2.jaf(), false);
                dnm2.jan();
            }
        } else {
            nhv.aav(5, "SFActiveSkill", "performStateChange() Attack skilltimer is not created for skill '" + this.ioq() + "'");
        }
        this.aaa(SFActiveSkill$SkillStates.PERFORMING);
    }

    protected final void aaa(SFActiveSkill$SkillStates sFActiveSkill$SkillStates) {
        this.aaa(sFActiveSkill$SkillStates, true);
    }

    protected final void aaa(SFActiveSkill$SkillStates sFActiveSkill$SkillStates, boolean bl) {
        assert (this.vub != null);
        assert (sFActiveSkill$SkillStates != null);
        if (this.vub == sFActiveSkill$SkillStates) {
            nhv.aav(5, "SFActiveSkill", "enterState() Skill='" + this.ioq() + "' is already in new state.");
            nhv.aav(5, "SFActiveSkill", "enterState() ServerSkill=" + this.ioy() + " CurrentState=" + String.valueOf((Object)this.vub) + " NewState=" + String.valueOf((Object)sFActiveSkill$SkillStates));
            return;
        }
        if (this.ioy()) {
            // empty if block
        }
        if (bl && this.aab(this.vub, sFActiveSkill$SkillStates)) {
            this.vun = true;
            return;
        }
        block0 : switch (this.vub.ordinal()) {
            case 0: {
                switch (sFActiveSkill$SkillStates.ordinal()) {
                    case 1: {
                        this.aqu(bl);
                        break block0;
                    }
                    case 4: {
                        this.aqx(bl);
                        break block0;
                    }
                    case 5: {
                        this.aqv(bl);
                        break block0;
                    }
                }
                this.aac(this.vub, sFActiveSkill$SkillStates);
                return;
            }
            case 1: {
                switch (sFActiveSkill$SkillStates.ordinal()) {
                    case 0: {
                        this.aak(bl, false);
                        break block0;
                    }
                    case 2: {
                        this.aqs(bl);
                        break block0;
                    }
                    case 3: {
                        this.aqt(bl);
                        break block0;
                    }
                    case 4: {
                        this.aqx(bl);
                        break block0;
                    }
                    case 5: {
                        this.aqv(bl);
                        break block0;
                    }
                }
                this.aac(this.vub, sFActiveSkill$SkillStates);
                return;
            }
            case 2: {
                switch (sFActiveSkill$SkillStates.ordinal()) {
                    case 0: {
                        this.aak(bl, false);
                        break block0;
                    }
                    case 1: {
                        this.aab(SFActiveSkill$SkillStates.CHARGING);
                        break block0;
                    }
                    case 4: {
                        this.aqx(bl);
                        break block0;
                    }
                    case 5: {
                        this.aqv(bl);
                        break block0;
                    }
                }
                this.aac(this.vub, sFActiveSkill$SkillStates);
                return;
            }
            case 3: {
                switch (sFActiveSkill$SkillStates.ordinal()) {
                    case 0: {
                        this.aak(bl, false);
                        break block0;
                    }
                    case 4: {
                        this.aqx(bl);
                        break block0;
                    }
                    case 5: {
                        this.aqv(bl);
                        break block0;
                    }
                }
                this.aac(this.vub, sFActiveSkill$SkillStates);
                return;
            }
            case 4: {
                switch (sFActiveSkill$SkillStates.ordinal()) {
                    case 0: {
                        this.aak(bl, false);
                        break block0;
                    }
                    case 5: {
                        this.aqv(bl);
                        break block0;
                    }
                }
                this.aac(this.vub, sFActiveSkill$SkillStates);
                return;
            }
            case 5: {
                switch (sFActiveSkill$SkillStates.ordinal()) {
                    case 0: {
                        this.aak(bl, true);
                        break block0;
                    }
                    case 6: {
                        this.aqw(bl);
                        break block0;
                    }
                }
                this.aac(this.vub, sFActiveSkill$SkillStates);
                return;
            }
            case 6: {
                switch (sFActiveSkill$SkillStates.ordinal()) {
                    case 0: {
                        this.aak(bl, true);
                        break block0;
                    }
                }
                this.aac(this.vub, sFActiveSkill$SkillStates);
                return;
            }
            default: {
                return;
            }
        }
    }

    protected final String ink() {
        return this.vub.name();
    }

    protected void aaa(SFActiveSkill$SkillStates sFActiveSkill$SkillStates, SFActiveSkill$SkillStates sFActiveSkill$SkillStates2) {
    }

    protected final void aab(SFActiveSkill$SkillStates sFActiveSkill$SkillStates) {
        assert (sFActiveSkill$SkillStates != null);
        if (this.ioy()) {
            // empty if block
        }
        this.aaa(this.vub, sFActiveSkill$SkillStates);
        this.vub = sFActiveSkill$SkillStates;
        this.aae(sFActiveSkill$SkillStates);
    }

    private void aae(SFActiveSkill$SkillStates sFActiveSkill$SkillStates) {
        try {
            SFGameTime sFGameTime;
            if (!this.ioy() || this.rcs == null) {
                return;
            }
            css css2 = this.rcs.isy();
            if (!(css2 instanceof ctn)) {
                return;
            }
            if (sFActiveSkill$SkillStates == SFActiveSkill$SkillStates.AWAITING_CHARGINGTIMER_TIMEOUT || sFActiveSkill$SkillStates == SFActiveSkill$SkillStates.AWAITING_STOP_MESSAGE) {
                return;
            }
            if (sFActiveSkill$SkillStates != SFActiveSkill$SkillStates.CHARGING && !this.copf) {
                return;
            }
            float f = 0.0f;
            if (sFActiveSkill$SkillStates == SFActiveSkill$SkillStates.CHARGING) {
                f = this.aac(SFSkillConstants$SkillPartTypes.SKILLPART_CHARGING);
                if (f <= 0.0f) {
                    return;
                }
                if (ddt.txh) {
                    f = 0.5f;
                }
            }
            if (css2.gvx().acw(12912)) {
                css2.gvx().aam(12912, f > 0.0f ? this.aod() : 0);
            }
            css2.gvx().aac(12880, f);
            float f2 = 0.0f;
            if (f > 0.0f && (sFGameTime = this.MessageDelegator.fcs()) != null) {
                f2 = (float)(sFGameTime.TotalTime + (double)f);
            }
            css2.gvx().aac(12896, f2);
            this.copf = f > 0.0f;
        }
        catch (Throwable throwable) {
            nhv.aav(5, "SFActiveSkill", "updateMonsterChargeAttribute() failed: " + String.valueOf(throwable));
        }
    }

    protected abstract boolean aab(SFActiveSkill$SkillStates var1, SFActiveSkill$SkillStates var2);

    public void aqr(boolean bl) {
        assert (this.vuj instanceof dne);
        this.aaa(SFSkillConstants$SkillPartTypes.SKILLPART_CHARGING, true);
        this.rcs.itq().isv();
    }

    public void inl() {
    }

    public void inm() {
    }

    private void aqs(boolean bl) {
        this.aab(SFActiveSkill$SkillStates.AWAITING_CHARGINGTIMER_TIMEOUT);
    }

    private void aqt(boolean bl) {
        this.aab(SFActiveSkill$SkillStates.AWAITING_STOP_MESSAGE);
    }

    private void aqu(boolean bl) {
        assert (this.vuj instanceof dne);
        this.aab(SFActiveSkill$SkillStates.CHARGING);
        double d = this.aac(SFSkillConstants$SkillPartTypes.SKILLPART_CHARGING);
        if (d <= 0.0) {
            this.ini();
            return;
        }
        if (ddt.txh) {
            d = 0.5;
        }
        dne dne2 = (dne)this.vuj;
        this.rcs.itq().aaa(this, d, dne2.xql, dne2.xcd);
        this.amu(d);
        this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_CHARGING);
    }

    protected void amu(double d) {
    }

    private void aak(boolean bl, boolean bl2) {
        dno dno2;
        this.aab(SFActiveSkill$SkillStates.IDLE);
        this.inf();
        if (this.vuc != SFSkillConstants$BlockingTypes.BLOCK_NOTHING) {
            this.rcs.aab(this.SkillType, this.vuc);
        }
        if (bl2 && !this.vuo && (dno2 = (dno)this.aae(SFSkillConstants$SkillPartTypes.SKILLPART_BLOCKING_RESTART)) != null) {
            double d = this.aaa(dno2);
            if (d <= 0.0) {
                nhv.aav(5, "SFActiveSkill", "enterStateIdle() TimerLength is invalid for restart blockingtimer for skill '" + this.ioq() + "'");
            } else {
                if (ddt.txl) {
                    d = 0.5;
                }
                this.rcs.aac(this.SkillType, d, this.SkillType);
                if (dno2.xaw.ordinal() != SFSkillConstants$BlockingGroupTypes.BLOCK_ONLY_SELF.ordinal()) {
                    d = dhk.aad((dhf)this, dno2.xsj);
                    if (d <= 0.0) {
                        nhv.aav(5, "SFActiveSkill", "enterStateIdle() BlockingGroupTimerLength is invalid for restart blockingtimer for skill '" + this.ioq() + "'");
                    } else {
                        if (ddt.txl) {
                            d = 0.5;
                        }
                        this.rcs.aaa(this.SkillType, d, dno2.xaw, true);
                    }
                }
            }
            if (dno2.xaw.ordinal() != SFSkillConstants$BlockingGroupTypes.BLOCK_ONLY_SELF.ordinal()) {
                d = dhk.aad((dhf)this, dno2.xsj);
                if (d <= 0.0) {
                    nhv.aav(5, "SFActiveSkill", "enterStateIdle() BlockingGroupTimerLength is invalid for restart blockingtimer for skill '" + this.ioq() + "'");
                } else {
                    if (ddt.txl) {
                        d = 0.5;
                    }
                    this.rcs.aaa(this.SkillType, d, dno2.xaw, true);
                }
            }
        }
        this.imm();
        if (!this.ioy()) {
            this.img().itu().cai(this.SkillType);
        }
    }

    public void aqv(boolean bl) {
        this.aab(SFActiveSkill$SkillStates.PERFORMING);
        this.imq();
        this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
        this.imp();
        this.aaa(SFActiveSkill$SkillStates.POST_ATTACK, bl);
    }

    public void aqw(boolean bl) {
        if (this.inn()) {
            dnm dnm2 = (dnm)this.aae(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK);
            if (dnm2.jap()) {
                this.aaa(SFActiveSkill$SkillStates.IDLE, bl);
            } else {
                this.aab(SFActiveSkill$SkillStates.POST_ATTACK);
                this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_POST_ATTACK);
            }
        } else {
            this.aaa(SFActiveSkill$SkillStates.IDLE, bl);
        }
    }

    private void aqx(boolean bl) {
        Object object;
        dnm dnm2;
        if (this.vuj instanceof dne) {
            this.aqr(false);
            if (!this.ins()) {
                this.inx();
                this.aaa(SFActiveSkill$SkillStates.IDLE, false);
                return;
            }
        }
        if ((dnm2 = (dnm)this.aae(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK)) == null) {
            this.aaa(SFActiveSkill$SkillStates.PERFORMING, bl);
            return;
        }
        assert (!dnm2.jai());
        assert (!dnm2.jap());
        assert (dnm2.jaj() == null);
        this.aab(SFActiveSkill$SkillStates.PRE_ATTACK);
        this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_PRE_ATTACK);
        float f = 0.0f;
        if (dnm2 instanceof dnn) {
            if (this.rcs.isy().haa()) {
                object = (dnn)dnm2;
                assert (((dnn)object).jaq() > 0);
                f = dhk.aad((dhf)this, ((dnn)object).jaq());
            } else {
                f = this.aaa(dnm2);
            }
        } else {
            f = this.aaa(dnm2);
        }
        if (f <= 0.0f) {
            this.ini();
            return;
        }
        if (this instanceof dhs && ((dhs)(object = (dhs)this)).iqx() != null) {
            this.img().itv().aaa(((dhs)object).iqx(), this.SkillType, f);
        }
        dnm2.afh(f);
        if (dnm2.jag() == 1291) {
            f = (float)((double)f * 0.8);
        }
        this.aaa(dnm2.jaf(), f, dnm2.jah());
    }

    private void aac(SFActiveSkill$SkillStates sFActiveSkill$SkillStates, SFActiveSkill$SkillStates sFActiveSkill$SkillStates2) {
        assert (sFActiveSkill$SkillStates != null);
        assert (sFActiveSkill$SkillStates2 != null);
    }

    private boolean inn() {
        dnm dnm2 = (dnm)this.aae(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK);
        if (dnm2 == null) {
            return false;
        }
        return dnm2.inn();
    }

    public final float vla() {
        return this.vum != null ? this.vum.Power : this.ioo();
    }

    public float akp(float f) {
        assert (this.ioy());
        return 0.0f;
    }

    public final double aaa(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        assert (this.Initialized);
        if (sFSkillConstants$SkillPartTypes == null) {
            return 0.0;
        }
        if (this.vwm) {
            if (sFSkillConstants$SkillPartTypes != SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING) {
                return 0.0;
            }
            if (this instanceof dle) {
                return ((dle)this).arl(this.ils());
            }
            return this.vuf;
        }
        switch (sFSkillConstants$SkillPartTypes) {
            case SKILLPART_CHARGING: {
                return -2.0;
            }
            case SKILLPART_PERFORMING: {
                SFSkillTimer sFSkillTimer = this.aae(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
                if (sFSkillTimer == null) {
                    if (this instanceof djz) {
                        return this.bwi(((djz)this).ivx());
                    }
                    return this.vuf;
                }
                if (sFSkillTimer.jam()) {
                    return -2.0;
                }
                return this.aaa(sFSkillTimer);
            }
            case SKILLPART_TARGETOBJECT_ANY_FOUND: 
            case SKILLPART_TARGETOBJECT_PHYSICALOBJECT_FOUND: 
            case SKILLPART_TARGETOBJECT_NOT_FOUND: {
                return this.vuf;
            }
        }
        return 0.0;
    }

    public final void aab(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        if (this.vug != null) {
            this.vug.aaf(sFSkillConstants$SkillPartTypes);
        }
    }

    public final void aaa(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes, dnq dnq2) {
        if (this.vug != null) {
            this.vug.aab(sFSkillConstants$SkillPartTypes, dnq2);
        }
    }

    public final void aaa(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes, boolean bl) {
        if (this.vug != null) {
            this.vug.aab(sFSkillConstants$SkillPartTypes, bl);
        }
    }

    public final float aaa(SFSkillTimer sFSkillTimer) {
        assert (sFSkillTimer != null);
        assert (sFSkillTimer.jag() > 0);
        if (sFSkillTimer.cdz()) {
            return dhk.aad((dhf)this, sFSkillTimer.jag());
        }
        this.img().isz().hap().gzu();
        return dhk.aac((dhf)this, sFSkillTimer.jag());
    }

    public final float aac(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        assert (this.Initialized);
        if (sFSkillConstants$SkillPartTypes == null) {
            return 0.0f;
        }
        SFSkillTimer sFSkillTimer = this.aae(sFSkillConstants$SkillPartTypes);
        if (sFSkillTimer == null) {
            return 0.0f;
        }
        return this.aaa(sFSkillTimer);
    }

    public final boolean ino() {
        SFSkillTimer sFSkillTimer = this.aae(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
        if (sFSkillTimer == null) {
            return false;
        }
        return sFSkillTimer.jam();
    }

    public final boolean aad(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        if (sFSkillConstants$SkillPartTypes == null) {
            return false;
        }
        return this.aae(sFSkillConstants$SkillPartTypes) != null;
    }

    public final SFSkillTimer aae(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        if (this.vuk == null) {
            return null;
        }
        int n = this.vuk.length;
        for (int i = 0; i < n; ++i) {
            if (this.vuk[i] == null || this.vuk[i].iyq() != sFSkillConstants$SkillPartTypes) continue;
            return this.vuk[i];
        }
        return null;
    }

    protected final float inp() {
        return this.aac(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
    }

    protected final boolean inq() {
        return this.aae(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING) != null;
    }

    protected final SFSkillTimer aaa(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes, SFGUID sFGUID) {
        assert (sFSkillConstants$SkillPartTypes != null);
        assert (sFGUID != null);
        SFSkillTimer sFSkillTimer = this.aae(sFSkillConstants$SkillPartTypes);
        if (sFSkillTimer == null) {
            return null;
        }
        if (!sFSkillTimer.jaj().equals(sFGUID)) {
            return null;
        }
        return sFSkillTimer;
    }

    private void aaa(hbn hbn2) {
        if (hbn2.evk == null) {
            nhv.aav(5, "SFActiveSkill", "handleTimerCreateResponse() TimerGUID is null in state '" + this.ink() + "'");
            return;
        }
        switch (this.vub.ordinal()) {
            case 4: {
                this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK, hbn2.evk);
                break;
            }
            case 5: {
                this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING, hbn2.evk);
                break;
            }
            default: {
                nhv.aav(5, "SFActiveSkill", "handleTimerCreateResponse() Skill '" + this.ioq() + "' received timerGUID in invalid state: " + String.valueOf((Object)this.vub));
                assert (false);
                return;
            }
        }
    }

    public void aaa(hbt hbt2) {
        if (hbt2.evk == null) {
            nhv.aav(5, "SFActiveSkill", "handleTimerTimeoutMessage() TimerGUID is null in state '" + this.ink() + "'");
            return;
        }
        switch (this.vub.ordinal()) {
            case 4: {
                dnm dnm2 = (dnm)this.aaa(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK, hbt2.evk);
                if (dnm2 == null) {
                    nhv.aav(5, "SFActiveSkill", "handleTimerTimeoutMessage() No matching attack skilltimer found.");
                    return;
                }
                assert (dnm2.jai());
                dnm2.jan();
                if (this.imo()) {
                    nhv.aav(5, "SFActiveSkill", "handleTimerTimeoutMessage() ????????????????");
                    break;
                }
                if (dnm2.inn() && this.ioy()) {
                    dnm2.arv(true);
                    break;
                }
                this.aaa(SFActiveSkill$SkillStates.PERFORMING);
                break;
            }
            case 6: {
                dnm dnm3 = (dnm)this.aaa(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK, hbt2.evk);
                if (dnm3 == null) {
                    nhv.aav(5, "SFActiveSkill", "handleTimerTimeoutMessage() No matching attack skilltimer found.");
                    return;
                }
                assert (dnm3.jai());
                dnm3.jan();
                this.aaa(SFActiveSkill$SkillStates.IDLE);
                break;
            }
            default: {
                nhv.aav(5, "SFActiveSkill", "handleTimerTimeoutMessage() Skill '" + this.ioq() + "' received message in invalid state: '" + this.ink() + "'");
                assert (false);
                return;
            }
        }
    }

    private void aab(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes, SFGUID sFGUID) {
        assert (sFSkillConstants$SkillPartTypes != null);
        assert (sFGUID != null);
        SFSkillTimer sFSkillTimer = this.aae(sFSkillConstants$SkillPartTypes);
        if (sFSkillTimer == null) {
            return;
        }
        if (sFSkillTimer.jaj() != null) {
            return;
        }
        assert (sFSkillTimer.jai());
        sFSkillTimer.bbw(sFGUID);
    }

    protected final boolean inr() {
        int n;
        int n2;
        if (ddt.txs) {
            return true;
        }
        if (this.vuh != null) {
            n2 = this.vuh.length;
            for (n = 0; n < n2; ++n) {
                if (!this.vuh[n].ces() || this.vuh[n].cet()) continue;
                if (this.ioy()) {
                    // empty if block
                }
                this.rcs.aaa(this.ios(), false, this.vuh[n]);
                return false;
            }
        }
        if (this.vui != null) {
            n2 = this.vui.length;
            for (n = 0; n < n2; ++n) {
                if (!this.vui[n].ces() || this.vui[n].cet()) continue;
                if (this.ioy()) {
                    // empty if block
                }
                this.rcs.aaa(this.ios(), false, this.vui[n]);
                return false;
            }
        }
        return true;
    }

    protected final boolean ins() {
        int n;
        int n2;
        if (ddt.txs) {
            return true;
        }
        if (this.vuh != null) {
            n2 = this.vuh.length;
            for (n = 0; n < n2; ++n) {
                if (!this.vuh[n].cer() || this.vuh[n].cet()) continue;
                if (this.ioy()) {
                    // empty if block
                }
                this.rcs.aaa(this.ios(), true, this.vuh[n]);
                return false;
            }
        }
        if (this.vui != null) {
            if (this.SkillType == SFSkillConstants.vxu && this.rcs != null && this.rcs.isy() != null && this.rcs.isy().ayu() == SFDarkfallConstants$PvpFlag.red.ordinal()) {
                this.rcs.ith();
                return false;
            }
            n2 = this.vui.length;
            for (n = 0; n < n2; ++n) {
                if (this.SkillType == SFSkillConstants.vxu && this.vui[n] instanceof ayp) {
                    if (!this.ioy()) continue;
                    aiq aiq2 = this.imh().isy().bes();
                    if (aiq2 != null) {
                        int n3;
                        this.vuq = ((dkj)this).iwt();
                        ((ayp)this.vui[n]).akx(this.vuq);
                        if (this.vuq <= 0 || (n3 = aiq2.ayy()) > 0) continue;
                    }
                }
                if (!this.vui[n].cer() || this.vui[n].cet()) continue;
                if (this.ioy()) {
                    // empty if block
                }
                this.rcs.aaa(this.ios(), true, this.vui[n]);
                return false;
            }
        }
        return true;
    }

    public float inu() {
        return this.vur;
    }

    public void akq(float f) {
        this.vur = f;
        long l = (int)this.vur * 1000;
        this.vus = System.currentTimeMillis() + l;
    }

    public float inv() {
        return (this.vus - System.currentTimeMillis()) / 1000L;
    }

    protected final axn inw() {
        int n;
        int n2;
        if (this.vuh != null) {
            n2 = this.vuh.length;
            for (n = 0; n < n2; ++n) {
                if (this.vuh[n].cen() == null) continue;
                return this.vuh[n];
            }
        }
        if (this.vui != null) {
            n2 = this.vui.length;
            for (n = 0; n < n2; ++n) {
                if (this.vui[n].cen() == null) continue;
                return this.vui[n];
            }
        }
        return null;
    }

    protected void inx() {
    }

    private void iny() {
        int n;
        int n2;
        if (this.vuh != null) {
            n2 = this.vuh.length;
            for (n = 0; n < n2; ++n) {
                if (!this.vuh[n].cer()) continue;
                this.vuh[n].reset();
            }
        }
        if (this.vui != null) {
            n2 = this.vui.length;
            for (n = 0; n < n2; ++n) {
                if (!this.vui[n].cer()) continue;
                this.vui[n].reset();
            }
        }
    }

    public final void akr(float f) {
        assert (this.vuj instanceof dne);
        assert (f >= 0.0f);
        assert (f <= 1.0f);
        if (this.ioy()) {
            // empty if block
        }
        if (f < 0.0f) {
            nhv.aav(5, "SFActiveSkill", "notifyChargingMovementSensorTriggered() CurrentChargingProgress is invalid for skill " + this.toString());
            nhv.aav(5, "SFActiveSkill", "notifyChargingMovementSensorTriggered() CurrentChargingProgress=" + f);
            f = 0.0f;
        } else if (f > 1.0f) {
            nhv.aav(5, "SFActiveSkill", "notifyChargingMovementSensorTriggered() CurrentChargingProgress is invalid for skill " + this.toString());
            nhv.aav(5, "SFActiveSkill", "notifyChargingMovementSensorTriggered() CurrentChargingProgress=" + f);
            f = 1.0f;
        }
        this.vup = f;
        switch (this.vub.ordinal()) {
            case 1: {
                dne dne2 = (dne)this.vuj;
                assert (dne2.xqm);
                if (f < dne2.xql) {
                    if (this.ioy()) {
                        ((djq)this).aab(this.hjo, true, false);
                    }
                    this.ini();
                    break;
                }
                this.aaa(SFActiveSkill$SkillStates.PRE_ATTACK);
                break;
            }
            default: {
                nhv.aav(5, "SFActiveSkill", "notifyChargingMovementSensorTriggered() Skill '" + this.ioq() + "' is in invalid state: '" + this.vub.name() + "'");
                assert (false);
                return;
            }
        }
    }

    public final void inz() {
        assert (this.vuj instanceof dne);
        if (this.ioy()) {
            // empty if block
        }
        this.vup = 1.0f;
        switch (this.vub.ordinal()) {
            case 1: {
                dne dne2 = (dne)this.vuj;
                if (dne2.xqn) {
                    this.aaa(SFActiveSkill$SkillStates.PRE_ATTACK);
                    break;
                }
                this.aaa(SFActiveSkill$SkillStates.AWAITING_STOP_MESSAGE);
                break;
            }
            case 2: {
                this.aaa(SFActiveSkill$SkillStates.PRE_ATTACK);
                break;
            }
            default: {
                nhv.aav(5, "SFActiveSkill", "notifyChargingTimerTimedOut() Skill '" + this.ioq() + "' is in invalid state: '" + this.vub.name() + "'");
                assert (false);
                return;
            }
        }
    }

    public final void aaa(dnq dnq2) {
        assert (this.vwm);
        if (this.vub != SFActiveSkill$SkillStates.IDLE) {
            return;
        }
        if (dnq2 == null) {
            return;
        }
        this.vum = dnq2;
        this.aaa(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING, this.vum);
        this.imn();
    }

    public final void aqy(boolean bl) {
        assert (this.vwm);
        if (this.vub != SFActiveSkill$SkillStates.IDLE) {
            return;
        }
        this.aaa(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING, true);
        if (bl) {
            this.ims();
        } else {
            this.imr();
        }
    }

    public final void aab(dnq dnq2) {
        assert (this.vwm);
        if (this.vub != SFActiveSkill$SkillStates.IDLE) {
            return;
        }
        if (dnq2 == null) {
            return;
        }
        this.vum = dnq2;
        this.aaa(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING, dnq2);
        this.imp();
    }

    public final void aab(dmd dmd2) {
        assert (dmd2 != null);
        assert (dmd2.iyr() != null);
        if (this.rcs.isy() == null) {
            return;
        }
        if (dmd2.iyr() == SFSkillConstants$TargetObjectTypes.TARGETOBJECT_FIRSTPERSON_HANDS) {
            if (this.rcs instanceof djd) {
                float f = 0.0f;
                ((djd)this.rcs).aaa(dmd2, f);
            }
            return;
        }
        SFGUID sFGUID = this.rcs.aab(dmd2.iyr());
        if (sFGUID == null) {
            return;
        }
        enh enh2 = (enh)this.MessageDelegator.aap(7425, this.GUID, sFGUID);
        enh2.pou = this.fds(dmd2.gmb());
        if (enh2.ess().equalsObjectSpace(this.GUID)) {
            this.MessageDelegator.abf(enh2);
        } else {
            this.MessageDelegator.abc(enh2);
        }
        if (dmd2.iyt()) {
            assert (this.ioy());
            SFGUID sFGUID2 = this.imh().ity();
            enh2 = (enh)this.MessageDelegator.aap(7425, this.GUID, sFGUID2);
            enh2.pou = this.fds(dmd2.gmb());
            this.MessageDelegator.abc(enh2);
        }
    }

    private int fds(int n) {
        if (n != 459134) {
            return n;
        }
        return n;
    }

    public final void aac(dmd dmd2) {
        assert (dmd2 != null);
        assert (dmd2.iyr() != null);
        assert (dmd2.iyr() != SFSkillConstants$TargetObjectTypes.TARGETOBJECT_MOUNT);
        if (this.rcs.isy() == null) {
            return;
        }
        if (dmd2.iyr() == SFSkillConstants$TargetObjectTypes.TARGETOBJECT_FIRSTPERSON_HANDS) {
            if (this.rcs instanceof djd) {
                ((djd)this.rcs).aaa(dmd2);
            }
            return;
        }
        switch (dmd2.iys()) {
            case STOP_PARTIAL_ANIMATION: 
            case STOP_PRIMARY_ANIMATION: {
                SFGUID sFGUID = this.rcs.aab(dmd2.iyr());
                if (sFGUID == null) {
                    return;
                }
                eni eni2 = (eni)this.MessageDelegator.aap(7426, this.GUID, sFGUID);
                eni2.afpz = dmd2.gmb();
                this.MessageDelegator.abf(eni2);
                break;
            }
            default: {
                return;
            }
        }
    }

    public final void aaa(int n, double d, int n2) {
        assert (d > 0.0) : this.ioq();
        if (this.ioy()) {
            d *= 0.8;
        }
        hbm hbm2 = (hbm)this.MessageDelegator.aap(4353, this.GUID, this.MessageDelegator.getGUID());
        hbm2.xsa = n;
        hbm2.eer = this.GUID;
        hbm2.StartTime = 0.0;
        hbm2.shd = d;
        hbm2.xsc = n2;
        this.MessageDelegator.abf(hbm2);
    }

    public final void aab(int n, double d, int n2) {
        assert (d > 0.0) : this.ioq();
        hbm hbm2 = (hbm)this.MessageDelegator.aap(4353, this.GUID, this.MessageDelegator.getGUID());
        hbm2.xsa = n;
        hbm2.eer = this.GUID;
        hbm2.StartTime = 0.0;
        hbm2.shd = d;
        hbm2.xsc = n2;
        this.MessageDelegator.abf(hbm2);
    }

    protected final void aab(SFGUID sFGUID, int n, boolean bl) {
        hbr hbr2 = (hbr)this.MessageDelegator.aap(4355, this.GUID, this.MessageDelegator.getGUID());
        hbr2.xsa = n;
        hbr2.evk = sFGUID;
        hbr2.akgb = bl;
        this.MessageDelegator.abf(hbr2);
    }

    private void bau(SFGUID sFGUID) {
        mkj mkj2 = (mkj)this.MessageDelegator.aae(3329);
        mkj2.drg(256);
        mkj2.blu(this.GUID);
        mkj2.ahm(sFGUID);
        this.MessageDelegator.aaa(mkj2);
    }

    private void ioa() {
        mkj mkj2 = (mkj)this.MessageDelegator.aae(3329);
        mkj2.drg(512);
        mkj2.blu(this.GUID);
        mkj2.ahm(this.ioi().isz().gwd());
        this.MessageDelegator.aaa(mkj2);
    }

    public boolean iob() {
        return false;
    }

    public boolean ioc() {
        cux cux2;
        cjc cjc2;
        cuu cuu2;
        if (this.ioy() && (cuu2 = this.ioi().isz()) != null && cuu2 instanceof cux && (cjc2 = (cux2 = (cux)cuu2).gdz()) != null && cjc2 instanceof cjt) {
            String string;
            dmd dmd2;
            cjt cjt2 = (cjt)cjc2;
            int n = cjt2.gdh();
            String string2 = nnk.dzk(n);
            dmd[] dmdArray = this.ilx();
            if (dmdArray != null && dmdArray.length > 0 && (dmd2 = dmdArray[0]) != null && (string = this.ilx()[0].iyx()) != null && !string.equalsIgnoreCase(string2)) {
                return false;
            }
        }
        return true;
    }
}

