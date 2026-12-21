// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.alignment.SFAlignmentInteractionType;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class rfh
extends cgf
implements bgq {
    private static final int cmjo = 1;
    private static final int cmjp = 2;
    private final rfi cmjq;
    private final int cmjr;
    private int cmjs = 0;
    private boolean cmjt = false;
    private SFClanPoliticsTypes cmju = null;
    private SFClanPoliticsTypes cmjv = null;
    private boolean cmjw = false;

    public rfh(rfi rfi2, int n) {
        this.cmjq = rfi2;
        this.cmjr = n;
    }

    public void adp(SFGUID sFGUID, SFGUID sFGUID2) {
        bgs bgs2 = new bgs();
        SFGUID sFGUID3 = this.MessageDelegator.kbu();
        if (sFGUID3 != null) {
            bgs2.setGUID(sFGUID3);
            this.MessageDelegator.aaa(bgs2);
        }
        if (bgs2.getMessageDelegator() == null) {
            nhv.acz("SFAllyKillJudge", "judge() Could not add the context harvester; not an ally.");
            this.bwb(false);
            return;
        }
        bgs2.aaa(sFGUID, sFGUID2, SFAlignmentInteractionType.NONE.ordinal(), null, this);
    }

    @Override
    public void aaj(adi adi2) {
        if (adi2.adq() || !adi2.adn()) {
            this.bwb(false);
            return;
        }
        if (adi2.adm()) {
            this.bwb(true);
            return;
        }
        this.aan(adi2.adh(), adi2.adg(), 1);
        this.aan(adi2.adg(), adi2.adh(), 2);
    }

    private void aan(SFGUID sFGUID, SFGUID sFGUID2, int n) {
        ++this.cmjs;
        fcl fcl2 = (fcl)this.MessageDelegator.aap(13886, this.GUID, sFGUID);
        fcl2.avf(true);
        fcl2.esz = sFGUID2;
        fcl2.nhn = n;
        this.MessageDelegator.abd(fcl2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.kor() == 13887) {
            this.aac((fcm)sFMessageBase);
            return;
        }
        super.receiveMessage(sFMessageBase);
    }

    private void aac(fcm fcm2) {
        SFClanPoliticsTypes sFClanPoliticsTypes;
        int n = fcm2.agrp;
        SFClanPoliticsTypes sFClanPoliticsTypes2 = sFClanPoliticsTypes = n >= 0 && n < SFClanPoliticsTypes.values().length ? SFClanPoliticsTypes.getValueByOrdinal(n) : null;
        if (fcm2.nhn == 1) {
            this.cmju = sFClanPoliticsTypes;
        } else if (fcm2.nhn == 2) {
            this.cmjv = sFClanPoliticsTypes;
        } else {
            nhv.acz("SFAllyKillJudge", "handleStanceResponse() Unknown message tag " + fcm2.nhn);
        }
        this.wox();
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        if (gxy2.lpb() == 13886) {
            nhv.acv("SFAllyKillJudge", "handleSystemMessageSendingErrorMessage() Clan " + String.valueOf(gxy2.lpe()) + " is gone; not an ally.");
            this.cmjt = true;
            this.wox();
            return;
        }
        super.handleSystemMessageSendingErrorMessage(gxy2);
    }

    private void wox() {
        if (this.cmjs > 0) {
            --this.cmjs;
        }
        if (this.cmjs > 0) {
            return;
        }
        this.bwb(!this.cmjt && this.cmju == SFClanPoliticsTypes.ALLIED && this.cmjv == SFClanPoliticsTypes.ALLIED);
    }

    private void bwb(boolean bl) {
        if (this.cmjw) {
            return;
        }
        this.cmjw = true;
        this.cmjq.ack(this.cmjr, bl);
        this.MessageDelegator.aoi(this.GUID);
    }
}

