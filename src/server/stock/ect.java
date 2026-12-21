// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class ect
extends esw {
    private static final String feO = "Do you want to forgive your killer?";
    private dav feP = null;
    private izn feQ = null;
    private int feR = 0;
    private SFGUID dt = null;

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
            case 13887: {
                this.a((iwd)sFMessageBase);
                break;
            }
            case 18180: {
                this.b((hzt)sFMessageBase);
                break;
            }
            case 23297: {
                this.a((dav)sFMessageBase);
                break;
            }
            case 23300: {
                this.a((izn)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFAlignmentDataHarvester: GUID=");
        stringBuilder.append(this.GUID);
        return stringBuilder.toString();
    }

    private void a(dav dav2) {
        if (dav2.cEG.equals(dav2.brk)) {
            this.aAC();
            return;
        }
        if (dav2.brg != null && dav2.brg.equals(dav2.brl)) {
            this.aAC();
            return;
        }
        if (dav2.ekX == 3) {
            if (dav2.ekY != null && dav2.ekY.equals(dav2.elb)) {
                this.aAC();
                return;
            }
            this.feP = dav2;
            this.aAD();
            return;
        }
        this.feP = dav2;
        bnv bnv2 = (bnv)this.MessageDelegator.a(23299, this.GUID, dav2.brk);
        this.MessageDelegator.w(bnv2);
    }

    private void a(izn izn2) {
        if (izn2.ano <= 0) {
            dkh.c(5, "SFAlignmentDataHarvester", "handleAlignmentDataResponse() ClientNodeID is invalid.");
            this.aAC();
            return;
        }
        this.feQ = izn2;
        if (this.feP.brg != null && this.feP.brl != null) {
            ako ako2 = (ako)this.MessageDelegator.a(13886, this.GUID, this.feP.brl);
            ako2.mP(true);
            ako2.L = this.feP.brg;
            this.MessageDelegator.w(ako2);
        } else {
            this.aAD();
        }
    }

    private void a(iwd iwd2) {
        SFClanPoliticsTypes sFClanPoliticsTypes = SFClanPoliticsTypes.getValueByOrdinal(iwd2.jjR);
        if (sFClanPoliticsTypes == null) {
            dkh.c(5, "SFAlignmentDataHarvester", "handleClanRelationToClanResponse() Invalid ClanPoliticsTypeOrdinal provided: " + iwd2.jjR);
            assert (false);
            this.aAC();
            return;
        }
        switch (sFClanPoliticsTypes) {
            case ALLIED: {
                this.aAC();
                break;
            }
            case ENEMY: 
            case PEACE_TREATY_ACCEPT: 
            case PEACE_TREATY_CANCEL: 
            case PEACE_TREATY_OFFER: 
            case PEACE_TREATY_REJECT: {
                this.aAC();
                break;
            }
            default: {
                this.aAD();
            }
        }
    }

    private void aAC() {
        this.MessageDelegator.bv(this.GUID);
        this.MessageDelegator.gA(this.GUID);
    }

    private void aAD() {
        switch (this.feP.ekX) {
            case 1: {
                this.aAE();
                break;
            }
            case 2: {
                this.aAF();
                break;
            }
            case 3: {
                this.aAG();
                break;
            }
            default: {
                dkh.c(5, "SFAlignmentDataHarvester", "calculateAlignmentModification() Invalid AlignmentCheckType provided: " + this.feP.ekX);
                assert (false);
                this.aAC();
            }
        }
    }

    private void aAE() {
        boolean bl2 = this.aB(this.feP.ela, this.feP.eld);
        boolean bl3 = false;
        if (this.feP.ekY != null && this.feP.elb != null && this.feP.ekY.equals(this.feP.elb)) {
            bl3 = true;
        }
        if (bl2) {
            if (!this.pU(this.feP.elc) && !this.feQ.iAe) {
                this.feR = -4;
                this.s(this.feP.cEG, this.feR);
            }
        } else if (!bl3) {
            // empty if block
        }
        this.aAC();
    }

    private void aAF() {
        boolean bl2;
        boolean bl3 = false;
        if (this.feP.ekY != null && this.feP.elb != null && this.feP.ekY.equals(this.feP.elb)) {
            bl3 = true;
        }
        if ((bl2 = this.aB(this.feP.ela, this.feP.eld)) && !this.pU(this.feP.elc) && !this.feQ.iAe) {
            this.feR = -8;
            this.aAH();
            return;
        }
        this.aAC();
    }

    private void aAG() {
        boolean bl2 = this.aB(this.feP.ela, this.feP.eld);
        if (bl2) {
            if (this.pU(this.feP.elc)) {
                int n2 = -1;
                this.s(this.feP.cEG, n2);
            }
        } else {
            int n3 = -1;
            this.s(this.feP.cEG, n3);
        }
        this.aAC();
    }

    private boolean pU(int n2) {
        return n2 < 0;
    }

    private boolean aB(int n2, int n3) {
        switch (n2) {
            case 1: {
                return n3 == 1;
            }
            case 2: 
            case 3: 
            case 5: {
                switch (n3) {
                    case 2: 
                    case 3: 
                    case 5: {
                        return true;
                    }
                }
                return false;
            }
            case 4: 
            case 6: {
                switch (n3) {
                    case 4: 
                    case 6: {
                        return true;
                    }
                }
                return false;
            }
        }
        dkh.c(5, "SFAlignmentDataHarvester", "isRaceAllies() Invalid KillerRace provided: " + n2);
        assert (false);
        return true;
    }

    private void s(SFGUID sFGUID, int n2) {
        ezw ezw2 = (ezw)this.MessageDelegator.a(23298, this.GUID, sFGUID);
        ezw2.fTh = n2;
        this.MessageDelegator.w(ezw2);
    }

    private void b(hzt hzt2) {
        if (hzt2.dAn == null) {
            dkh.c(5, "SFAlignmentDataHarvester", "handleConfirmationResponse() ConfirmationRespose is null.");
            return;
        }
        if (this.dt == null) {
            this.aAC();
            return;
        }
        this.cx(this.dt);
        this.dt = null;
        sk sk2 = hzt2.dAn;
        if (sk2 instanceof dyz) {
            int n2 = ((dyz)sk2).eKV;
            SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getForgivenessButtonType(n2);
            switch (sFConfirmationDialogConstants$ButtonTypes) {
                case ACCEPT: {
                    break;
                }
                case DECLINE: {
                    this.s(this.feP.cEG, this.feR);
                    break;
                }
                default: {
                    dkh.c(5, "SFAlignmentDataHarvester", "handleConfirmationResponse() Invalid buttontype provided: " + (Object)((Object)sFConfirmationDialogConstants$ButtonTypes));
                    break;
                }
            }
        } else if (sk2 instanceof klt) {
            this.s(this.feP.cEG, this.feR);
        } else {
            dkh.c(5, "SFAlignmentDataHarvester", "handleConfirmationResponse() Invalid response received: " + sk2);
            assert (false);
        }
        this.aAC();
    }

    private void a(dzr dzr2) {
        assert (this.dt == null);
        if (dzr2.dt == null) {
            dkh.c(5, "SFAlignmentDataHarvester", "handleTimerCreateResponse() TimerGUID is null. Timer could not be created.");
            return;
        }
        this.dt = dzr2.dt;
    }

    private void a(idt idt2) {
        assert (this.dt != null);
        if (idt2.dt == null) {
            dkh.c(5, "SFAlignmentDataHarvester", "handleTimerTimeoutMessage() TimerGUID is null.");
            return;
        }
        if (!this.dt.equals(idt2.dt)) {
            dkh.c(5, "SFAlignmentDataHarvester", "handleTimerTimeoutMessage() TimerGUID is not equal to Message.TimerGUID.");
            dkh.c(5, "SFAlignmentDataHarvester", "handleTimerTimeoutMessage() TimerGUID=" + this.dt + " Message.TimerGUID=" + idt2.dt);
            return;
        }
        this.dt = null;
        this.s(this.feP.cEG, this.feR);
    }

    private void H(double d2) {
        assert (d2 > 0.0);
        bbw bbw2 = (bbw)this.MessageDelegator.a(4353, this.GUID, this.MessageDelegator.getGUID());
        bbw2.bwt = 1;
        bbw2.bT = this.GUID;
        bbw2.StartTime = 0.0;
        bbw2.mN = d2;
        this.MessageDelegator.w(bbw2);
    }

    private void cx(SFGUID sFGUID) {
        assert (sFGUID != null);
        cju cju2 = (cju)this.MessageDelegator.a(4355, this.GUID, this.MessageDelegator.getGUID());
        cju2.bwt = 1;
        cju2.dt = sFGUID;
        cju2.dGW = false;
        this.MessageDelegator.w(cju2);
    }

    private void aAH() {
        double d2 = this.MessageDelegator.yx().TotalTime + 45.0;
        String[] stringArray = hnm.irq;
        aws aws2 = new aws(this.GUID, d2, feO, stringArray);
        aws2.Title = "";
        SFGUID sFGUID = bvd.f(bvd.cXc, this.feQ.ano, this.feP.brk.getObjectSpaceGUID());
        giv giv2 = (giv)this.MessageDelegator.a(18179, this.GUID, sFGUID);
        giv2.hpu = aws2;
        this.MessageDelegator.w(giv2);
        this.H(45.0);
    }
}

