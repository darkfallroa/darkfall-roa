// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Date;
import java.util.List;
import java.util.Set;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public final class rqb
extends cgf
implements rrs {
    private static final String cpqm = "SFRuneClanDirectory";
    private final rpy cpqn;

    public rqb(double d) {
        this.cpqn = new rpy(d);
    }

    public void aal(SFGUID sFGUID, double d) {
        if (sFGUID == null || sFGUID.equals(SFGUID.DUMMY_GUID)) {
            return;
        }
        this.cpqn.aak(sFGUID, d);
        this.ank(d);
    }

    public void aej(double d) {
        List list = this.cpqn.ani(d);
        if (!list.isEmpty()) {
            nhv.acv(cpqm, "tick() no answer within 10.0 s from " + String.valueOf(list));
        }
        this.cpqn.anj(d);
        this.ank(d);
    }

    public boolean bxe(SFGUID sFGUID) {
        return this.cpqn.bxe(sFGUID);
    }

    @Override
    public Set bxg(SFGUID sFGUID) {
        return this.cpqn.bxg(sFGUID);
    }

    @Override
    public boolean bxf(SFGUID sFGUID) {
        return this.cpqn.bxf(sFGUID);
    }

    @Override
    public String bxh(SFGUID sFGUID) {
        return this.cpqn.bxh(sFGUID);
    }

    @Override
    public boolean bxk(SFGUID sFGUID) {
        return this.cpqn.aaa(sFGUID, new Date());
    }

    private void ank(double d) {
        if (this.MessageDelegator == null) {
            return;
        }
        for (SFGUID sFGUID : this.cpqn.anh(d)) {
            int n;
            int n2 = this.cpqn.aac(sFGUID, 1, d);
            if (n2 > 0) {
                fce fce2 = (fce)this.MessageDelegator.aap(13929, this.GUID, sFGUID);
                fce2.agqt = true;
                fce2.agqs = new int[]{SFClanPoliticsTypes.ALLIED.ordinal()};
                fce2.acom = true;
                fce2.nhn = n2;
                this.MessageDelegator.abd(fce2);
            }
            if ((n = this.cpqn.aac(sFGUID, 2, d)) <= 0) continue;
            fag fag2 = (fag)this.MessageDelegator.aap(13825, this.GUID, sFGUID);
            fag2.blt(n);
            fag2.acom = true;
            this.MessageDelegator.abd(fag2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 13930: {
                fcf fcf2 = (fcf)sFMessageBase;
                if (this.cpqn.aaa(fcf2.hqo(), fcf2.aghw) != null) break;
                nhv.acv(cpqm, "late or unknown ally list, tag " + fcf2.hqo());
                break;
            }
            case 13826: {
                fah fah2 = (fah)sFMessageBase;
                if (this.cpqn.aaa(fah2.hqo(), fah2.awc(), fah2.efj(), fah2.efk()) != null) break;
                nhv.acv(cpqm, "late or unknown clan info, tag " + fah2.hqo());
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        int n = gxy2.lpb();
        if (n != 13929 && n != 13825) {
            nhv.acv(cpqm, "undelivered message: " + String.valueOf(gxy2));
            return;
        }
        if (gxy2.lpa() == 1) {
            SFGUID sFGUID = this.cpqn.fis(gxy2.lpc());
            if (sFGUID == null) {
                sFGUID = gxy2.lpe();
            }
            if (this.cpqn.abv(gxy2.lpc(), gxy2.lpe())) {
                nhv.aav(4, cpqm, "clan " + String.valueOf(sFGUID) + " is gone (not found 2 rounds in a row)");
            } else {
                nhv.acv(cpqm, "clan " + String.valueOf(sFGUID) + " not found (" + this.cpqn.bxj(sFGUID) + " round(s))");
            }
            return;
        }
        SFGUID sFGUID = this.cpqn.fir(gxy2.lpc());
        nhv.acv(cpqm, "clan " + String.valueOf(sFGUID) + " unreachable (" + gxy.cuf(gxy2.lpa()) + "); keeping its cached lists");
    }

    @Override
    public String toString() {
        return "SFRuneClanDirectory[" + String.valueOf(this.cpqn) + "]";
    }
}

