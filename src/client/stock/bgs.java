// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.alignment.SFAlignmentSideState;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo$TileRating;

public class bgs
extends cgf {
    private SFGUID anb;
    private SFGUID anm;
    private SFAlignmentSideState jjs = SFAlignmentSideState.PENDING;
    private SFAlignmentSideState cldl = SFAlignmentSideState.PENDING;
    private boolean cldm = false;
    private adi jjt;
    private bgq jju;

    public void aaa(SFGUID sFGUID, SFGUID sFGUID2, int n, SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating, bgq bgq2) {
        this.jju = bgq2;
        this.jjt = new adi();
        this.jjt.abf(n);
        this.jjt.aab(sFGamelogicInfo$TileRating);
        this.anb = sFGUID;
        this.anm = sFGUID2;
        if (this.anm == null) {
            nhv.acv("SFAlignmentContextHarvester", "sendIllegalResponseAndRetireMe: No owner, nothing to check here");
            this.dqm();
            return;
        }
        this.jjt.aag(this.anb);
        this.btc(this.anb);
        this.jjt.aah(this.anm);
        this.btc(this.anm);
    }

    private void btc(SFGUID sFGUID) {
        SFMessageBase sFMessageBase = this.MessageDelegator.aap(23299, this.getGUID(), sFGUID);
        sFMessageBase.avf(true);
        this.MessageDelegator.abd(sFMessageBase);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 23300: {
                this.aac((emd)sFMessageBase);
                break;
            }
            case 13887: {
                this.aab((fcm)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aac(emd emd2) {
        if (!emd2.aej().equals(this.anb) && !emd2.aej().equals(this.anm)) {
            nhv.acy("SFAlignmentContextHarvester", "handleCharacterNamedPropertiesMessage() FromGUID does not match owner or cause");
            return;
        }
        if (emd2.aej().equals(this.anb)) {
            this.jjs = SFAlignmentSideState.ANSWERED;
            this.jjt.aaa(emd2);
            if (this.jjt.adf() == null) {
                this.jjt.aab(SFGamelogicInfo$TileRating.valueByOrdinal(emd2.afol));
            }
            nhv.acv("SFAlignmentContextHarvester", "handleCharacterNamedPropertiesMessage() Got answer from cause");
        }
        if (emd2.aej().equals(this.anm)) {
            this.cldl = SFAlignmentSideState.ANSWERED;
            this.jjt.aab(emd2);
            nhv.acv("SFAlignmentContextHarvester", "handleCharacterNamedPropertiesMessage() Got answer from owner");
        }
        if (!SFAlignmentSideState.isSettled(this.jjs, this.cldl)) {
            nhv.acv("SFAlignmentContextHarvester", "handleCharacterNamedPropertiesMessage() Haven't received info from both players yet");
            return;
        }
        this.wel();
    }

    private void wel() {
        if (SFAlignmentSideState.isErrorOutcome(this.jjs, this.cldl)) {
            if (this.jjs == SFAlignmentSideState.UNREACHABLE) {
                this.jjt.aah(true);
            }
            this.dqm();
            return;
        }
        this.dqn();
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        if (gxy2.lpb() == 23299) {
            this.btd(gxy2.lpe());
            return;
        }
        if (gxy2.lpb() == 13886) {
            nhv.acv("SFAlignmentContextHarvester", "handleSystemMessageSendingErrorMessage() Clan " + String.valueOf(gxy2.lpe()) + " is gone; resolving as an error.");
            this.dqm();
            return;
        }
        super.handleSystemMessageSendingErrorMessage(gxy2);
    }

    private void btd(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.acz("SFAlignmentContextHarvester", "markSideUnreachable() Delivery failure carried no FailedToGUID; treating both sides as unreachable.");
            this.jjs = SFAlignmentSideState.UNREACHABLE;
            this.cldl = SFAlignmentSideState.UNREACHABLE;
            this.wel();
            return;
        }
        if (sFGUID.equals(this.anb)) {
            this.jjs = SFAlignmentSideState.UNREACHABLE;
            nhv.acv("SFAlignmentContextHarvester", "markSideUnreachable() Offender PSO " + String.valueOf(sFGUID) + " is not resident.");
        }
        if (sFGUID.equals(this.anm)) {
            this.cldl = SFAlignmentSideState.UNREACHABLE;
            nhv.acv("SFAlignmentContextHarvester", "markSideUnreachable() Victim PSO " + String.valueOf(sFGUID) + " is not resident.");
        }
        if (!sFGUID.equals(this.anb) && !sFGUID.equals(this.anm)) {
            nhv.acz("SFAlignmentContextHarvester", "markSideUnreachable() Delivery failure for " + String.valueOf(sFGUID) + " matches neither offender nor victim; treating both sides as unreachable.");
            this.jjs = SFAlignmentSideState.UNREACHABLE;
            this.cldl = SFAlignmentSideState.UNREACHABLE;
            this.wel();
            return;
        }
        if (!SFAlignmentSideState.isSettled(this.jjs, this.cldl)) {
            return;
        }
        this.wel();
    }

    private void aab(fcm fcm2) {
        SFClanPoliticsTypes sFClanPoliticsTypes = SFClanPoliticsTypes.getValueByOrdinal(fcm2.agrp);
        if (sFClanPoliticsTypes == null) {
            nhv.acz("SFAlignmentContextHarvester", "handleClanRelationToClanResponse() Invalid ClanPoliticsOrdinal");
            this.dqm();
            return;
        }
        this.jjt.aab(sFClanPoliticsTypes);
        this.dqn();
    }

    private void dqm() {
        if (this.cldm) {
            return;
        }
        this.jjt.aaj(true);
        this.dqn();
    }

    private void dqn() {
        if (this.cldm) {
            return;
        }
        this.cldm = true;
        this.jju.aaj(this.jjt);
        this.bkz();
    }

    private void bkz() {
        this.MessageDelegator.aoi(this.GUID);
        this.MessageDelegator.bel(this.GUID);
    }
}

