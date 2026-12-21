// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$BankTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class als
extends aqs {
    protected boolean eun = false;
    private boolean euo = false;
    private static final float eup = 20.0f;
    private static final float euq = 20.0f;
    private static final int eur = 10;
    private SFGUID eus = null;
    private SFVector3 eut = null;
    private String euu = null;
    private SFVector3 euv = null;
    private int euw = -1;
    private boolean eux = false;
    private SFVector3 esl = null;
    private static final int euy = 1;
    private static final int euz = 2;
    private static final int eva = 3;
    private alv evb = null;
    private alt evc = null;
    private fri evd = null;
    private fsb eve = null;
    private bgw evf = null;
    private static final int evg = 1;
    private static final int evh = 2;

    public als(aiq aiq2) {
        super(aiq2);
    }

    public boolean bjh() {
        return this.eus != null && !this.eux;
    }

    public boolean bji() {
        return this.eus != null;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 5636: {
                this.aaa((gdw)sFMessageBase);
                break;
            }
            case 11034: {
                this.aab((gxy)sFMessageBase);
                break;
            }
            case 23815: {
                this.aaa((fqz)sFMessageBase);
                break;
            }
            case 23819: {
                this.aaa((fsi)sFMessageBase);
                break;
            }
            case 23822: {
                this.aaa((fqv)sFMessageBase);
                break;
            }
            case 23824: {
                this.aaa((frq)sFMessageBase);
                break;
            }
            case 23836: {
                this.aaa((fsc)sFMessageBase);
                break;
            }
            case 23835: {
                this.aaa((fsb)sFMessageBase);
                break;
            }
            case 23833: {
                this.aaa((fre)sFMessageBase);
                break;
            }
            case 23832: {
                this.aaa((fsa)sFMessageBase);
                break;
            }
            case 23839: {
                this.aaa((frc)sFMessageBase);
                break;
            }
            case 23841: {
                this.aaa((fri)sFMessageBase);
                break;
            }
            case 23842: {
                this.aaa((frj)sFMessageBase);
                break;
            }
            case 23827: {
                this.aaa((fse)sFMessageBase);
                break;
            }
            case 23828: {
                this.aaa((fsd)sFMessageBase);
                break;
            }
            case 23816: {
                this.aaa((frg)sFMessageBase);
                break;
            }
            case 22788: {
                this.aaa((enr)sFMessageBase);
                break;
            }
            case 23846: {
                this.aaa((frb)sFMessageBase);
                break;
            }
            case 23849: {
                this.aaa((frl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 4866: {
                this.handleLineContainmentResponse((mrn)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public void aae(SFVector3 sFVector3, nir nir2) {
        if (this.fxz.bas()) {
            this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_IS_TRIAL_ACCOUNT_CAN_NOT_OWN_HOUSE, new nlg[]{null});
            return;
        }
        if (this.bjh()) {
            this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_PLAYER_ALREADY_OWN, new nlg[]{null});
            return;
        }
        if (this.eun) {
            return;
        }
        this.eun = true;
        this.aad(sFVector3, nir2);
    }

    public void aac(int n, SFVector3 sFVector3) {
        if (this.fxz.aww()) {
            return;
        }
        boolean bl = this.bjh();
        if (!bl && n == SFResourceConstants.vdj) {
            boolean bl2 = bl = this.eus != null;
        }
        if (!bl) {
            this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_PLAYER_DOES_NOT_OWN, new nlg[]{null});
            return;
        }
        if (this.euo) {
            this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_CURRENTLY_UPGRADING, new nlg[]{null});
            return;
        }
        SFVector3 sFVector32 = new SFVector3(sFVector3);
        sFVector32.subtract(this.eut);
        float f = sFVector32.length();
        if (f > 20.0f) {
            this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_PLAYER_TOO_FAR_AWAY_FOR_UPGRADE, new nlg[]{null});
            return;
        }
        assert (this.eus != null);
        this.euo = true;
        fsh fsh2 = (fsh)this.MessageDelegator.aap(23818, this.getGUID(), this.eus);
        fsh2.aibz = n;
        fsh2.dcl = this.fxz.axt();
        fsh2.acom = true;
        fsh2.mvx = this.fxz.getGUID();
        fsh2.blt(10);
        this.MessageDelegator.abd(fsh2);
    }

    private void aaa(fsi fsi2) {
        this.euo = false;
        switch (fsi2.agn) {
            case 0: {
                this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_UNKNOWN_ERROR, new nlg[]{null});
                break;
            }
            case 7: {
                this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_UPGRADE_ALREADY_IN_PROCESS, new nlg[]{null});
                break;
            }
            case 1: {
                this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_COULD_NOT_GET_REQUIRED_BUILDABLE, new nlg[]{null});
                break;
            }
            case 2: {
                this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_SAME_UPGRADE_EXISTS, new nlg[]{null});
                break;
            }
            case 3: {
                this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_UPGRADE_NOT_AVAILABLE, new nlg[]{null});
                break;
            }
            case 9: {
                this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_DOOR_NOT_AVAILABLE, new nlg[]{null});
                break;
            }
            case 4: {
                this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_PLAYER_NOT_OWNER, new nlg[]{null});
                break;
            }
            case 5: {
                this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_PRE_REQS_NOT_SATISFIED, new nlg[]{null});
                break;
            }
            case 6: {
                this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_PLAYER_NOT_ACCEPT_REPLACEMENT, new nlg[]{null});
                break;
            }
            case 8: {
                this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_UPGRADE_SUCCESSFULLY_INSTALLED, new nlg[]{null});
                break;
            }
            default: {
                assert (false) : "Unknown result";
                break;
            }
        }
    }

    private void aad(SFVector3 sFVector3, nir nir2) {
        this.esl = sFVector3;
        SFVector3 sFVector32 = new SFVector3(0.0f, 0.0f, 1.0f);
        SFVector3 sFVector33 = nir.aaa(nir2, sFVector32);
        sFVector33.normalize();
        mhp mhp2 = (mhp)this.MessageDelegator.aae(2818);
        mhp2.bme(true);
        mhp2.bmf(false);
        mhp2.afs = this.GUID;
        mhp2.bkqx = 0;
        mhp2.dpn(2);
        mhp2.dpo(2);
        mhp2.afs(sFVector3);
        mhp2.agl(sFVector33);
        mhp2.setLength(20.0f);
        this.MessageDelegator.aaa(mhp2);
    }

    private void handleLineContainmentResponse(mrn mrn2) {
        if (this.esl == null) {
            this.eun = false;
            return;
        }
        float f = Float.MAX_VALUE;
        int n = -1;
        if (mrn2.ResourceTypes != null && mrn2.ResourceTypes.length > 0) {
            for (int i = 0; i < mrn2.ResourceTypes.length; ++i) {
                float f2;
                if (!SFGamelogicInfo.sby().adz(mrn2.ResourceTypes[i], SFResourceConstants.vdg) || SFGUID.RESERVED_GUID.equals(mrn2.bncs[i]) || SFDarkfallConfig.sah() && !SFDarkfallConfig.dwp(mrn2.bncs[i].getNodeID()) || !((f2 = mrn2.bldl[i]) < f)) continue;
                f = f2;
                n = i;
            }
        }
        if (n < 0) {
            this.eun = false;
            return;
        }
        if (mrn2.bncs == null || mrn2.bncs.length <= n || mrn2.bncs[n] == null) {
            this.eun = false;
            return;
        }
        this.ago(mrn2.bncs[n]);
    }

    private final void ago(SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (!sFGUID.equals(this.GUID));
        gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.GUID, sFGUID);
        gdv2.avf(true);
        gdv2.cqr(1);
        this.MessageDelegator.abd(gdv2);
    }

    private void aaa(gdw gdw2) {
        if (gdw2.nla == null) {
            this.eun = false;
            return;
        }
        fqy fqy2 = (fqy)this.MessageDelegator.aap(23814, this.getGUID(), gdw2.nla);
        fqy2.mvx = this.fxz.getGUID();
        fqy2.dqz = this.fxz.avw();
        fqy2.dra = this.fxz.avy();
        fqy2.acom = true;
        this.MessageDelegator.abd(fqy2);
    }

    private void aaa(fqz fqz2) {
        this.eun = false;
        switch (fqz2.agn) {
            case 1: {
                this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_NO_DEED_IN_BACKPACK, new nlg[]{null});
                break;
            }
            case 2: 
            case 3: {
                this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_ALREDY_CLAIMED, new nlg[]{null});
                break;
            }
            case 0: 
            case 4: {
                this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_UNKNOWN_ERROR, new nlg[]{null});
                break;
            }
            case 5: {
                this.aab(fqz2);
                break;
            }
            default: {
                assert (false) : "Update code for error handling";
                break;
            }
        }
    }

    private void aab(fqz fqz2) {
        assert (fqz2.eus != null);
        assert (fqz2.eut != null);
        assert (fqz2.euv != null);
        assert (fqz2.euw > 0);
        if (this.eus != null) {
            assert (this.eux);
            fsb fsb2 = (fsb)this.MessageDelegator.aap(23835, this.getGUID(), this.eus);
            fsb2.aias = this.fxz.getGUID();
            fsb2.blt(1);
            this.MessageDelegator.abd(fsb2);
        }
        this.eus = fqz2.eus;
        this.abc(fqz2.eut);
        this.euv = fqz2.euv;
        this.euw = fqz2.euw;
        this.eux = false;
        this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_CLAIM_SUCCESSFUL, new nlg[]{null});
        this.bjp();
    }

    private void aab(gxy gxy2) {
        this.eun = false;
        this.euo = false;
    }

    private void aaa(fqv fqv2) {
        if (!this.bji()) {
            return;
        }
        if (fqv2.acko == null) {
            return;
        }
        if (!fqv2.acko.equals(this.eus)) {
            return;
        }
        fqv2.bfa(this.eus);
        fqv2.aal(this.fxz.getGUID());
        this.MessageDelegator.abd(fqv2);
    }

    public void aaa(SFGUID sFGUID, SFPlayerAccessLevelType sFPlayerAccessLevelType) {
        frp frp2 = (frp)this.MessageDelegator.aap(23823, this.getGUID(), sFGUID);
        frp2.dqz = this.fxz.avw();
        frp2.dra = this.fxz.avy();
        frp2.mvx = this.fxz.getGUID();
        frp2.afxm = sFPlayerAccessLevelType.ordinal();
        this.MessageDelegator.abd(frp2);
    }

    private void aaa(frq frq2) {
        switch (frq2.agn) {
            case 5: {
                this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_NOT_PLAYER_OWNED, new nlg[]{null});
                break;
            }
            case 1: {
                this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_NO_TAX_TO_PAY, new nlg[]{null});
                break;
            }
            case 4: {
                this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_HOT_A_HOUSE, new nlg[]{null});
                break;
            }
            case 2: {
                this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_NOT_ENOUGH_GOLD_IN_BACKPACK, new nmc(Integer.toString(frq2.Amount)));
                break;
            }
            case 3: {
                this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TAXES_PAID_OK, new nmc(Integer.toString(frq2.Amount)));
                break;
            }
            case 6: {
                this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TAXES_CAN_ONLY_BE_PAID_BY_TENANT_OR_OWNER);
                break;
            }
        }
    }

    public void agp(SFGUID sFGUID) {
        if (!this.bjh()) {
            return;
        }
        if (this.evc == null) {
            this.evc = new alt(this);
            this.evc.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.evc);
        }
        this.evc.agp(sFGUID);
    }

    public void bjj() {
        fri fri2 = (fri)this.MessageDelegator.aap(23841, this.getGUID(), this.bjm());
        fri2.acko = this.bjm();
        fri2.ahzr = this.fxz.getGUID();
        fri2.ahzt = this.fxz.avw();
        fri2.ahzu = this.fxz.avy();
        fri2.ahzs = this.fxz.getGUID();
        this.MessageDelegator.abd(fri2);
    }

    public void agq(SFGUID sFGUID) {
        if (!this.bjh()) {
            return;
        }
        if (this.evb == null) {
            this.evb = new alv(this);
            this.evb.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.evb);
        }
        this.evb.agq(sFGUID);
    }

    private void aaa(fsc fsc2) {
        if (fsc2.hqo() == 1) {
            assert (fsc2.agn == 2);
            return;
        }
        if (fsc2.hqo() == 2) {
            assert (fsc2.agn == 2);
            return;
        }
        if (fsc2.hqo() == 3) {
            assert (this.eve != null);
            fsc fsc3 = (fsc)this.MessageDelegator.aap(23836, this.getGUID(), this.eve.aej());
            this.MessageDelegator.aab(this.eve, fsc3);
            fsc3.agn = fsc2.agn;
            this.MessageDelegator.abd(fsc3);
            if (fsc2.agn == 2) {
                this.bjk();
                this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_SUCCESSFULLY_LEFT, new nlg[]{null});
            }
            this.eve = null;
        }
    }

    private void aaa(fsb fsb2) {
        if (this.eve != null) {
            fsc fsc2 = (fsc)this.MessageDelegator.aap(23836, this.getGUID(), fsb2.aej());
            this.MessageDelegator.aab(fsb2, fsc2);
            fsc2.agn = 3;
            this.MessageDelegator.abd(fsc2);
            return;
        }
        if (this.eus == null) {
            fsc fsc3 = (fsc)this.MessageDelegator.aap(23836, this.getGUID(), fsb2.aej());
            this.MessageDelegator.aab(fsb2, fsc3);
            fsc3.agn = 1;
            this.MessageDelegator.abd(fsc3);
            return;
        }
        if (!this.eux) {
            fsc fsc4 = (fsc)this.MessageDelegator.aap(23836, this.getGUID(), fsb2.aej());
            this.MessageDelegator.aab(fsb2, fsc4);
            fsc4.agn = 1;
            this.MessageDelegator.abd(fsc4);
            return;
        }
        this.eve = fsb2;
        fsb fsb3 = (fsb)this.MessageDelegator.aap(23835, this.getGUID(), this.eus);
        fsb3.aias = this.fxz.getGUID();
        fsb3.blt(3);
        this.MessageDelegator.abd(fsb3);
    }

    protected void agr(SFGUID sFGUID) {
        if (this.bji()) {
            return;
        }
        if (this.eun) {
            return;
        }
        frz frz2 = (frz)this.MessageDelegator.aap(23831, this.getGUID(), sFGUID);
        frz2.aibe = this.fxz.avw();
        frz2.aibf = this.fxz.avy();
        frz2.aias = this.fxz.getGUID();
        this.MessageDelegator.abd(frz2);
    }

    private void aaa(fre fre2) {
        if (this.bji() || this.eun) {
            frf frf2 = (frf)this.MessageDelegator.aap(23834, this.getGUID(), fre2.aej());
            this.MessageDelegator.aab(fre2, frf2);
            frf2.agn = 1;
            this.MessageDelegator.abd(frf2);
            return;
        }
        if (!this.fxz.awu()) {
            frf frf3 = (frf)this.MessageDelegator.aap(23834, this.getGUID(), fre2.aej());
            this.MessageDelegator.aab(fre2, frf3);
            frf3.agn = 2;
            this.MessageDelegator.abd(frf3);
            return;
        }
        if (this.evc == null) {
            this.evc = new alt(this);
            this.evc.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.evc);
        }
        this.evc.aaa(fre2);
    }

    private void aaa(fsa fsa2) {
        if (fsa2.agn == 2) {
            this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_FULL, new nlg[]{null});
            return;
        }
        if (fsa2.agn == 3) {
            this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_NOT_OWNED, new nlg[]{null});
            return;
        }
        if (fsa2.agn == 4) {
            this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_ALREADY_A_TENANT, new nlg[]{null});
            return;
        }
        if (fsa2.agn != 1) {
            this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_UNKNOWN_ERROR, new nlg[]{null});
            return;
        }
        assert (fsa2.eus != null);
        assert (fsa2.eut != null);
        assert (fsa2.euw > 0);
        assert (fsa2.euv != null);
        if (this.bji()) {
            assert (false);
            fsb fsb2 = (fsb)this.MessageDelegator.aap(23835, this.getGUID(), fsa2.eus);
            fsb2.aias = this.fxz.getGUID();
            fsb2.blt(2);
            this.MessageDelegator.abd(fsb2);
            return;
        }
        this.eus = fsa2.eus;
        this.abc(fsa2.eut);
        this.euv = fsa2.euv;
        this.euw = fsa2.euw;
        this.eux = true;
        this.bjp();
        this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_SUCCESSFULLY_BECAME_A_TENANT, new nmc(this.euu));
    }

    private void aaa(frc frc2) {
        frd frd2 = (frd)this.MessageDelegator.aap(23840, this.fxz.getGUID(), frc2.aej());
        this.MessageDelegator.aab(frc2, frd2);
        frd2.acko = this.eus;
        frd2.eut = this.eut;
        frd2.euu = this.euu;
        frd2.euw = this.euw;
        frd2.eux = this.eux;
        frd2.dqz = this.fxz.avw();
        frd2.dra = this.fxz.avy();
        this.MessageDelegator.abd(frd2);
    }

    private void aaa(fri fri2) {
        if (this.bjh() || this.eun) {
            if (this.eun) {
                // empty if block
            }
            frj frj2 = (frj)this.MessageDelegator.aap(23842, this.getGUID(), fri2.aej());
            this.MessageDelegator.aab(fri2, frj2);
            frj2.agn = 1;
            this.MessageDelegator.abd(frj2);
            return;
        }
        if (this.fxz.bas()) {
            frj frj3 = (frj)this.MessageDelegator.aap(23842, this.getGUID(), fri2.aej());
            this.MessageDelegator.aab(fri2, frj3);
            frj3.agn = 4;
            this.MessageDelegator.abd(frj3);
            return;
        }
        this.eun = true;
        this.evd = fri2;
        fri fri3 = (fri)this.MessageDelegator.aap(23841, this.getGUID(), fri2.acko);
        fri3.acko = fri2.acko;
        fri3.ahzr = fri2.ahzr;
        fri3.ahzt = this.fxz.avw();
        fri3.ahzu = this.fxz.avy();
        fri3.ahzs = this.fxz.getGUID();
        this.MessageDelegator.abd(fri3);
    }

    private void aaa(frj frj2) {
        assert (this.evd != null);
        this.MessageDelegator.aab(this.evd, frj2);
        frj2.bfa(this.evd.aej());
        this.MessageDelegator.abd(frj2);
        this.evd = null;
        this.eun = false;
        if (frj2.agn != 5) {
            return;
        }
        if (this.eus != null && !this.eus.equals(frj2.eus)) {
            assert (this.eux);
            fsb fsb2 = (fsb)this.MessageDelegator.aap(23835, this.getGUID(), this.eus);
            fsb2.aias = this.fxz.getGUID();
            fsb2.blt(1);
            this.MessageDelegator.abd(fsb2);
        }
        this.eus = frj2.eus;
        this.abc(frj2.eut);
        this.euv = frj2.euv;
        this.euw = frj2.euw;
        this.eux = false;
        this.bjp();
        this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_SUCCESSFUL_PLAYER_TRANSFER, new nmc(this.euu));
    }

    private void aaa(fse fse2) {
        assert (this.bjh());
        assert (this.eus.equals(fse2.acko));
        if (this.euu == null) {
            this.euu = "Unknown";
        }
        switch (fse2.agoz) {
            case 1: {
                this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_LOST_DUE_TO_NO_TAX_PAYMENT, new nmc(this.euu));
                break;
            }
            case 2: {
                this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_LOST_DUE_TO_TRANSFER, new nmc(this.euu));
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        this.bjk();
    }

    private void aaa(fsd fsd2) {
        assert (this.eux);
        assert (this.bji());
        if (this.euu == null) {
            this.euu = "Unknown";
        }
        switch (fsd2.agoz) {
            case 1: {
                this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_LOST_DUE_TO_NO_TAX_PAYMENT, new nmc(this.euu));
                break;
            }
            case 2: {
                this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_LOST_DUE_TO_TRANSFER, new nmc(this.euu));
                break;
            }
            case 3: {
                this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_LOST_DUE_TO_KICKED_BY_PLAYER, new nmc(this.euu));
                break;
            }
            case 4: {
                this.fxz.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_LOST_DUE_TO_UPGRADE_REMOVED, new nmc(this.euu));
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        this.bjk();
    }

    private void aaa(frg frg2) {
        frh frh2 = (frh)this.MessageDelegator.aap(23817, this.getGUID(), frg2.aej());
        this.MessageDelegator.aab(frg2, frh2);
        frh2.dqz = this.fxz.avw();
        frh2.dra = this.fxz.avy();
        frh2.mvx = this.fxz.getGUID();
        if (!frg2.ahzm) {
            if (this.bjh()) {
                if (this.aln(frg2.eut)) {
                    this.eus = frg2.eus;
                    this.abc(frg2.eut);
                    this.euv = frg2.euv;
                    this.euw = frg2.euw;
                    this.eux = false;
                    frh2.agn = 1;
                    this.MessageDelegator.abd(frh2);
                    return;
                }
                frh2.agn = 2;
                this.MessageDelegator.abd(frh2);
                return;
            }
            if (this.eus != null) {
                assert (false) : "Already owning a house?";
                assert (this.eux);
                fsb fsb2 = (fsb)this.MessageDelegator.aap(23835, this.getGUID(), this.eus);
                fsb2.aias = this.fxz.getGUID();
                fsb2.blt(1);
                this.MessageDelegator.abd(fsb2);
            }
            this.eus = frg2.eus;
            this.abc(frg2.eut);
            this.euv = frg2.euv;
            this.euw = frg2.euw;
            this.eux = false;
            frh2.agn = 1;
            this.MessageDelegator.abd(frh2);
        } else {
            if (this.bjh()) {
                frh2.agn = 2;
                this.MessageDelegator.abd(frh2);
                return;
            }
            if (this.eus != null) {
                assert (false) : "Already a tenant";
                assert (this.eux);
                frh2.agn = 3;
                this.MessageDelegator.abd(frh2);
                return;
            }
            this.eus = frg2.eus;
            this.abc(frg2.eut);
            this.euv = frg2.euv;
            this.euw = frg2.euw;
            this.eux = true;
            frh2.agn = 1;
            this.MessageDelegator.abd(frh2);
        }
    }

    private void bjk() {
        this.eus = null;
        this.abc(null);
        this.euv = null;
        this.euw = -1;
        this.eux = false;
        this.bjq();
        if (this.bte().axi() != null && this.bte().axi().hgr() != null) {
            this.bte().axi().hgr().aaa(SFSessionConstants$BankTypes.PLAYER_HOUSE_BANK);
        }
    }

    public final SFVector3 bjl() {
        return this.euv;
    }

    public final void abb(SFVector3 sFVector3) {
        this.euv = sFVector3;
    }

    public final SFGUID bjm() {
        return this.eus;
    }

    public final SFVector3 bjn() {
        return this.eut;
    }

    public final void abc(SFVector3 sFVector3) {
        this.eut = sFVector3;
        if (this.eut != null) {
            ngk ngk2 = SFDarkfallConfig.ajg(this.eut);
            this.euu = SFDarkfallConfig.aag(ngk2);
            this.euu = (String)SFGamelogicInfo.sdw().get(this.euu.toLowerCase());
        }
    }

    private boolean aln(SFVector3 sFVector3) {
        if (this.eut == null || sFVector3 == null) {
            return false;
        }
        SFVector3 sFVector32 = new SFVector3(sFVector3);
        sFVector32.subtract(this.eut);
        return sFVector32.length() < 1.0f;
    }

    public final String bjo() {
        return this.euu;
    }

    private void bjp() {
        if (!this.fxz.awu()) {
            return;
        }
        if (this.eus == null || this.eut == null) {
            return;
        }
        if (this.MessageDelegator == null) {
            return;
        }
        this.bjq();
        assert (this.MessageDelegator != null) : "MessageDelegator is null!. GUID = " + String.valueOf(this.GUID);
        assert (this.fxz != null);
        enm enm2 = (enm)this.MessageDelegator.aap(22785, this.getGUID(), this.fxz.getGUID());
        enm2.Position = this.eut;
        enm2.gnq = this.euu;
        enm2.ResourceType = SFResourceConstants.ved;
        enm2.gnr = false;
        enm2.nhn = 1;
        this.fxz.receiveMessage(enm2);
    }

    private void bjq() {
        if (this.evf == null) {
            return;
        }
        enq enq2 = (enq)this.MessageDelegator.aap(22786, this.getGUID(), this.fxz.getGUID());
        enq2.afrk = this.evf.ID;
        enq2.nhn = 2;
        this.fxz.receiveMessage(enq2);
        this.evf = null;
    }

    private void aaa(enr enr2) {
        if (enr2.hqo() == 2) {
            if (enr2.ago != 3) {
                return;
            }
            return;
        }
        if (enr2.hqo() == 1) {
            this.bjq();
            if (enr2.ago != 2) {
                assert (false);
                return;
            }
            if (enr2.dsi == null) {
                nhv.aav(5, "SFPlayerHousePersistenceInfo", "handleAnnotationResponseMessage() Annotations == null");
                assert (false);
                return;
            }
            if (enr2.dsi.length != 1) {
                nhv.aav(5, "SFPlayerHousePersistenceInfo", "handleAnnotationResponseMessage() Annotations.length != 1: " + enr2.dsi.length);
                assert (false);
                return;
            }
            this.evf = enr2.dsi[0];
            return;
        }
        assert (false);
    }

    public void bjr() {
        this.evf = null;
    }

    public void bjs() {
        this.bjp();
    }

    private void bjt() {
    }

    public void bju() {
        if (this.eus == null) {
            this.bjt();
            return;
        }
        if (this.MessageDelegator == null) {
            this.bjt();
            return;
        }
        fra fra2 = (fra)this.MessageDelegator.aap(23845, this.getGUID(), this.eus);
        fra2.mvx = this.fxz.getGUID();
        this.MessageDelegator.abd(fra2);
    }

    private void aaa(frb frb2) {
        switch (frb2.agn) {
            case 1: {
                break;
            }
            case 2: {
                break;
            }
            case 3: {
                break;
            }
        }
        this.bjt();
    }

    private void aaa(frl frl2) {
        this.bte().agy(frl2.ldl());
        frm frm2 = (frm)this.MessageDelegator.aap(23850, this.getGUID(), frl2.aej());
        frm2.axd(true);
        this.MessageDelegator.abd(frm2);
    }
}

