// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules$PlayerPartyAlignmentCheckResult;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.chat.SFChatEntryConfig;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class aja {
    private final aiq ebj;
    private final aqr ebk = new aqr();
    private Map dpw = ner.rzk();
    private Map ebl = ner.rzk();
    private Map ebm = ner.rzk();
    private Map ebn = ner.rzk();
    private Map anyd = ner.rzk();
    private Map cigh = ner.rzk();
    private SFGUID cigi = null;
    private Map aojb = ner.rzk();
    private Set aojh = ner.rzl();
    private gfq ebo = null;
    private final Set cigj = new HashSet();
    private int dah = 1;

    private void btw(SFGUID sFGUID) {
        SFGUID sFGUID2 = net.aal(net.nlu, this.ebj.axt(), this.ebj.getGUID().getObjectSpaceGUID());
        for (SFGUID sFGUID3 : new ArrayList(this.dpw.keySet())) {
            if (sFGUID3.equals(sFGUID) || !this.cigj.add(sFGUID3)) continue;
            ffb ffb2 = (ffb)this.ebj.getMessageDelegator().aap(18182, sFGUID3, sFGUID2);
            this.ebj.getMessageDelegator().abd(ffb2);
        }
    }

    public aja(aiq aiq2) {
        this.ebj = aiq2;
    }

    public aqr bdc() {
        return this.ebk;
    }

    public void aab(ffd ffd2) {
        if (ffd2.ahcs == null) {
            return;
        }
        SFGUID sFGUID = ffd2.ahcs.mfc;
        nlc nlc2 = (nlc)this.aojb.remove(sFGUID);
        if (nlc2 != null) {
            this.aaa(ffd2, nlc2);
            return;
        }
        nlc nlc3 = (nlc)this.dpw.remove(sFGUID);
        boolean bl = this.cigj.remove(sFGUID);
        if (nlc3 == null) {
            if (this.ebk.fxq && this.dpw.isEmpty() && this.ebl.isEmpty()) {
                this.ebk.fxq = false;
            }
            return;
        }
        SFGUID sFGUID2 = (SFGUID)nlc3.getFirst();
        SFGUID sFGUID3 = (SFGUID)nlc3.shb();
        if (this.ebj.axi() == null) {
            this.aad(12, sFGUID2);
            return;
        }
        if (this.ebj.axi().hgs() == null) {
            this.aad(12, sFGUID2);
            return;
        }
        if (this.ebj.axi().hgs().bek()) {
            this.aad(12, sFGUID2);
            return;
        }
        bpz bpz2 = ffd2.ahcs;
        if (bpz2 instanceof bqa) {
            int n = ((bqa)bpz2).mfe;
            SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getPartyInviteButtonType(n);
            if (sFConfirmationDialogConstants$ButtonTypes == null) {
                nhv.aav(5, "SFPlayerPartyManager", "handleConfirmationResponse() Buttontype==null");
                sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.Decline;
            }
            switch (sFConfirmationDialogConstants$ButtonTypes) {
                case Accept: {
                    if (this.aec(sFGUID3)) {
                        nhv.acv("SFPlayerPartyManager", "handleConfirmationResponse() You can not accept more than one invitation from the same party.");
                        this.ebj.aaa((nmc)null, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_ALREADY_A_MEMBER);
                        this.aad(9, sFGUID2);
                        return;
                    }
                    if (this.ebk.bdd()) {
                        this.btw(sFGUID);
                        this.aab(sFGUID2, sFGUID3);
                    } else if (this.ebk.btd()) {
                        this.ebj.aaa((nmc)null, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_ALREADY_A_MEMBER);
                        this.aad(9, sFGUID2);
                        if (this.dpw.isEmpty()) {
                            this.ebk.fxq = true;
                        }
                        return;
                    }
                    this.btw(sFGUID);
                    this.ebk.fxq = true;
                    gft gft2 = (gft)this.ebj.getMessageDelegator().aap(17925, this.ebj.getGUID(), sFGUID3);
                    gft2.acom = true;
                    gft2.qsp = sFGUID2;
                    gft2.aom = this.ebj.aek();
                    gft2.dqz = this.ebj.avw();
                    gft2.dra = this.ebj.avy();
                    gft2.pye = this.ebj.axu();
                    gft2.aglh = this.ebj.axw();
                    gft2.dak = this.ebj.aqf();
                    gft2.dcl = this.ebj.axt();
                    gft2.ajal = this.ebj.aws();
                    this.ebj.getMessageDelegator().abd(gft2);
                    this.ebl.put(sFGUID3, sFGUID2);
                    break;
                }
                case Ignore: {
                    this.ebj.aab(sFGUID2, (String)nlc3.bszx, false);
                    this.aad(6, sFGUID2);
                    break;
                }
                case Decline: {
                    this.aad(4, sFGUID2);
                    break;
                }
                default: {
                    this.aad(3, sFGUID2);
                    break;
                }
            }
        } else if (bpz2 instanceof bqb && bl) {
            this.aad(9, sFGUID2);
        } else if (bpz2 instanceof bqb) {
            this.aad(3, sFGUID2);
        } else {
            this.aad(3, sFGUID2);
            return;
        }
    }

    public void aad(gxy gxy2) {
        switch (gxy2.akci) {
            case 17925: {
                SFGUID sFGUID = (SFGUID)this.ebl.remove(gxy2.lpe());
                if (sFGUID == null) {
                    return;
                }
                this.aad(10, sFGUID);
                this.ebk.fxq = false;
                break;
            }
            case 17972: {
                if (this.cigi == null || !this.cigi.equals(gxy2.lpe())) break;
                this.cigi = null;
                this.ebj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_APPLICATION_CLOSED);
                break;
            }
            default: {
                return;
            }
        }
    }

    public void aaa(gga gga2) {
        boolean bl = false;
        if (this.ebj.axi() == null) {
            nhv.aav(5, "SFPlayerPartyManager", "handlePartyMessage(): " + String.valueOf(gga2) + ": CharacterObject is null");
        } else if (this.ebj.axi().hgs() == null) {
            nhv.aav(5, "SFPlayerPartyManager", "handlePartyMessage(): " + String.valueOf(gga2) + ": SessionObjectPlayer is null");
        } else {
            bl = this.ebj.axi().hgs().bek();
        }
        switch (gga2.kor()) {
            case 17921: {
                if (bl) {
                    gfo gfo2 = (gfo)this.ebj.getMessageDelegator().aap(17922, this.ebj.getGUID(), gga2.aej());
                    this.ebj.getMessageDelegator().aab(gga2, gfo2);
                    gfo2.ajar = 3;
                    gfo2.jik = net.boys;
                    this.ebj.getMessageDelegator().abc(gfo2);
                    return;
                }
                this.aaa((gfn)gga2);
                break;
            }
            case 17922: {
                gfo gfo3 = (gfo)gga2;
                if (bl) {
                    gga gga3;
                    this.ebk.fxs = false;
                    if (gfo3.ajar == 0) {
                        gga3 = (gfv)this.ebj.getMessageDelegator().aap(17943, this.ebj.getGUID(), gfo3.jik);
                        gga3.acom = true;
                        this.ebj.getMessageDelegator().abd(gga3);
                    }
                    gga3 = (gfo)this.ebj.getMessageDelegator().aap(17922, this.ebj.getGUID(), gga2.aej());
                    this.ebj.getMessageDelegator().aab(gga2, gga3);
                    ((gfo)gga3).ajar = 3;
                    ((gfo)gga3).jik = this.ebk.GUID;
                    this.ebj.getMessageDelegator().abc(gga3);
                    return;
                }
                this.aaa(gfo3);
                break;
            }
            case 17938: {
                if (bl) {
                    ggi ggi2 = (ggi)this.ebj.getMessageDelegator().aap(17939, this.ebj.getGUID(), gga2.aej());
                    ggi2.agn = 1;
                    this.ebj.getMessageDelegator().abd(ggi2);
                    return;
                }
                this.aab((ggh)gga2);
                break;
            }
            case 17939: {
                if (bl) {
                    // empty if block
                }
                this.aaa((ggi)gga2);
                break;
            }
            case 17931: {
                if (bl) {
                    nhv.aav(5, "SFPlayerPartyManager", "handlePartyMessage() SFPARTY_CLIENT_INVITATION_REQUEST_MESSAGE : Player is playing as a monster.");
                    gfj gfj2 = (gfj)this.ebj.getMessageDelegator().aap(17932, this.ebj.getGUID(), gga2.aej());
                    gfj2.agn = 1;
                    this.ebj.getMessageDelegator().abd(gfj2);
                    return;
                }
                this.aaa((gfi)gga2);
                break;
            }
            case 17923: {
                if (bl) {
                    SFGUID sFGUID = ((gfr)gga2).aizz;
                    this.aad(12, sFGUID);
                    return;
                }
                this.aaa((gfr)gga2);
                break;
            }
            case 17926: {
                if (bl) {
                    assert (false) : "CAN NOT HAPPEN";
                    return;
                }
                this.aaa((gfu)gga2);
                break;
            }
            case 17924: {
                if (bl) {
                    assert (false) : "BIG PROBLEM MAMA";
                    return;
                }
                this.aaa((gfs)gga2);
                break;
            }
            case 17930: {
                if (bl) {
                    assert (false) : "This can not happen??";
                    return;
                }
                this.aaa((ggk)gga2);
                break;
            }
            case 17949: {
                if (bl) {
                    nhv.aav(5, "SFPlayerPartyManager", "handlePartyMessage() SFPARTY_INVITE_MEMBER_BY_NAME_MESSAGE : Player is playing as a monster.");
                    return;
                }
                this.aaa((gfq)gga2);
                break;
            }
            case 17952: {
                if (bl) {
                    nhv.aav(5, "SFPlayerPartyManager", "handlePartyMessage() SFPARTY_MERGE_REQUEST_MESSAGE : Player is playing as a monster");
                    return;
                }
                this.aaa((gfz)gga2);
                break;
            }
            case 17958: {
                this.aaa((qpg)gga2);
                break;
            }
            case 17961: {
                this.aaa((qpe)gga2);
                break;
            }
            case 17962: {
                this.aaa((qpd)gga2);
                break;
            }
            case 17963: {
                this.aaa((qpf)gga2);
                break;
            }
            case 17965: {
                this.aaa((qpm)gga2);
                break;
            }
            case 17972: {
                this.aaa((rsn)gga2);
                break;
            }
            case 17974: {
                this.aaa((rss)gga2);
                break;
            }
            case 17976: {
                this.aab((rsq)gga2);
                break;
            }
            case 17977: {
                this.aaa((rsr)gga2);
                break;
            }
            case 17967: {
                this.aaa((raf)gga2);
                break;
            }
            case 17953: {
                this.aaa((qpb)gga2);
                break;
            }
            default: {
                return;
            }
        }
    }

    public boolean bdd() {
        return this.ebk.bdd();
    }

    public boolean aec(SFGUID sFGUID) {
        return this.ebk.aec(sFGUID);
    }

    public boolean aed(SFGUID sFGUID) {
        return this.dpw.containsKey(sFGUID) || this.aojb.containsKey(sFGUID);
    }

    public void bde() {
        if (!this.bdd()) {
            return;
        }
        SFDarkfallAlignmentRules$PlayerPartyAlignmentCheckResult sFDarkfallAlignmentRules$PlayerPartyAlignmentCheckResult = SFDarkfallAlignmentRules.aaa(this.ebk.fxx, this.ebj.isLawful());
        if (sFDarkfallAlignmentRules$PlayerPartyAlignmentCheckResult == SFDarkfallAlignmentRules$PlayerPartyAlignmentCheckResult.OK) {
            return;
        }
        this.bdf();
        switch (sFDarkfallAlignmentRules$PlayerPartyAlignmentCheckResult) {
            case LAWFUL_PLAYER_IN_LAWLESS_PARTY: {
                this.ebj.aac(SFChatConstants$ChatNotificationType.LAWFUL_PLAYER_IN_LAWLESS_PARTY);
                break;
            }
            case LAWLESS_PLAYER_IN_LAWFUL_PARTY: {
                this.ebj.aac(SFChatConstants$ChatNotificationType.LAWLESS_PLAYER_IN_LAWFUL_PARTY);
            }
        }
    }

    public void bdf() {
        this.bfq(false);
        if (!this.ebk.bdd()) {
            if (this.ebk.btd()) {
                this.ebk.fxp = true;
            }
            return;
        }
        ggj ggj2 = (ggj)this.ebj.getMessageDelegator().aap(17927, this.ebj.getGUID(), this.ebk.GUID);
        this.ebj.getMessageDelegator().abd(ggj2);
        this.ebk.reset();
        this.aee(null);
    }

    private void aaa(qpg qpg2) {
        if (!this.ebk.bdd()) {
            return;
        }
        String string = this.ebj.avw();
        String string2 = this.ebj.avy();
        String string3 = ((string != null ? string : "") + " " + (string2 != null ? string2 : "")).trim();
        qpg qpg3 = (qpg)this.ebj.getMessageDelegator().aap(17958, this.ebj.getGUID(), this.ebk.GUID);
        qpg3.cgxl = qpg2.cgxl;
        qpg3.cgxm = this.ebj.aek();
        qpg3.cgxn = string3;
        qpg3.axzb = qpg2.axzb;
        qpg3.gjm = qpg2.gjm;
        this.ebj.getMessageDelegator().abd(qpg3);
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 5639: {
                this.aaa((gdz)sFMessageBase);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(gdz gdz2) {
        if (gdz2.nhn == -1) {
            return;
        }
        rsn rsn2 = (rsn)this.cigh.remove(gdz2.nhn);
        if (rsn2 != null) {
            this.aaa(rsn2, gdz2.dbz);
            return;
        }
        gfq gfq2 = (gfq)this.ebm.remove(gdz2.nhn);
        if (gfq2 == null) {
            // empty if block
        }
        ggh ggh2 = (ggh)this.ebn.remove(gdz2.nhn);
        qpe qpe2 = (qpe)this.anyd.remove(gdz2.nhn);
        if (gfq2 == null && ggh2 == null && qpe2 == null) {
            return;
        }
        if (gfq2 != null) {
            if (gdz2.dbz == null) {
                nmc nmc2 = new nmc((gfq2.FirstName.trim() + " " + gfq2.LastName.trim()).trim());
                this.ebj.aaa(nmc2, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_PLAYER_NOT_FOUND);
                return;
            }
            gfi gfi2 = (gfi)this.ebj.getMessageDelegator().aap(17931, this.ebj.getGUID(), this.ebj.getGUID());
            gfi2.aizz = this.ebj.getGUID();
            gfi2.ajaa = gdz2.dbz;
            this.aaa((gga)gfi2);
        } else if (ggh2 != null) {
            if (gdz2.dbz == null) {
                nmc nmc3 = new nmc(ggh2.ljs);
                this.ebj.aaa(nmc3, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_PLAYER_NOT_FOUND);
                return;
            }
            SFGUID sFGUID = this.ebk.vek();
            if (sFGUID == null) {
                this.ebj.aaa(new nmc(gdz2.aai), SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_NOT_FOUNDER);
                return;
            }
            if (sFGUID.getObjectSpaceGUID() != this.ebj.getGUID().getObjectSpaceGUID()) {
                this.ebj.aaa(new nmc(gdz2.aai), SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_NOT_FOUNDER);
                return;
            }
            ggh2.ajca = false;
            this.aaa(ggh2, gdz2.dbz, gdz2.aai);
        } else if (qpe2 != null) {
            if (gdz2.dbz == null) {
                nmc nmc4 = new nmc((qpe2.FirstName.trim() + " " + qpe2.LastName.trim()).trim());
                this.ebj.aaa(nmc4, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_PLAYER_NOT_FOUND);
                return;
            }
            if (gdz2.dbz.equals(this.ebj.getGUID())) {
                this.ebj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_INVITED_YOURSELF);
                return;
            }
            qpd qpd2 = (qpd)this.ebj.getMessageDelegator().aap(17962, this.ebj.getGUID(), gdz2.dbz);
            qpd2.agms = this.ebj.getGUID();
            qpd2.cgxc = this.ebk.GUID;
            qpd2.cgxd = this.ebj.awb();
            qpd2.cqxe = (this.ebk.fxw == null ? SFRaceAlliance.UNKNOWN : this.ebk.fxw).ordinal();
            qpd2.cqxf = this.ebk.fxx;
            this.ebj.getMessageDelegator().abd(qpd2);
            this.aojh.add(gdz2.dbz);
        }
    }

    private void aaa(gfi gfi2) {
        if (!this.ebk.bdd()) {
            gfj gfj2 = (gfj)this.ebj.getMessageDelegator().aap(17932, this.ebj.getGUID(), gfi2.aej());
            gfj2.agn = 1;
            this.ebj.getMessageDelegator().abd(gfj2);
            return;
        }
        if (this.ebk.fxt.contains(gfi2.ajaa)) {
            gfj gfj3 = (gfj)this.ebj.getMessageDelegator().aap(17932, this.ebj.getGUID(), gfi2.aej());
            gfj3.agn = 4;
            this.ebj.getMessageDelegator().abd(gfj3);
            return;
        }
        int n = this.ebk.fxt.size();
        int n2 = this.ebk.fxn;
        int n3 = this.ebk.fxo;
        if (n2 >= n3) {
            gfj gfj4 = (gfj)this.ebj.getMessageDelegator().aap(17932, this.ebj.getGUID(), gfi2.aej());
            gfj4.agn = 2;
            this.ebj.getMessageDelegator().abd(gfj4);
            return;
        }
        if (n + n2 >= n3) {
            gfj gfj5 = (gfj)this.ebj.getMessageDelegator().aap(17932, this.ebj.getGUID(), gfi2.aej());
            gfj5.agn = 3;
            this.ebj.getMessageDelegator().abd(gfj5);
            return;
        }
        this.ebk.fxt.add(gfi2.ajaa);
        gfr gfr2 = (gfr)this.ebj.getMessageDelegator().aap(17923, this.ebj.getGUID(), gfi2.ajaa);
        gfr2.aizz = gfi2.aizz;
        gfr2.jik = this.ebk.GUID;
        gfr2.ljs = this.ebj.avw() + " " + this.ebj.avy();
        gfr2.ajal = this.ebj.aws();
        gfr2.ajab = gfi2.ajab;
        gfr2.qtn = this.ebj.bbc().ordinal();
        gfr2.fxx = this.ebk.fxx;
        this.ebj.getMessageDelegator().abd(gfr2);
    }

    private void aaa(gfn gfn2) {
        if (!this.ebj.awu()) {
            return;
        }
        SFGUID sFGUID = this.ebk.GUID;
        if (sFGUID != null) {
            gfo gfo2 = (gfo)this.ebj.getMessageDelegator().aap(17922, this.ebj.getGUID(), gfn2.aej());
            this.ebj.getMessageDelegator().aab(gfn2, gfo2);
            gfo2.ajar = 2;
            gfo2.jik = sFGUID;
            this.ebj.getMessageDelegator().abc(gfo2);
            return;
        }
        if (this.ebk.btd()) {
            nhv.aav(0, "SFPlayerPartyManager", "handlePartyCreateRequest() LockedAfterAcceptingInvitation: " + this.ebk.fxq);
            nhv.aav(0, "SFPlayerPartyManager", "handlePartyCreateRequest() LockedWhileCreatingParty: " + this.ebk.fxr);
            gfo gfo3 = (gfo)this.ebj.getMessageDelegator().aap(17922, this.ebj.getGUID(), gfn2.aej());
            this.ebj.getMessageDelegator().aab(gfn2, gfo3);
            gfo3.ajar = 1;
            gfo3.jik = net.boys;
            this.ebj.getMessageDelegator().abc(gfo3);
            return;
        }
        this.ebk.fxr = true;
        if (gfn2.aej().equalsObjectSpace(this.ebj.getGUID())) {
            this.ebk.fxs = true;
        }
        SFGUID sFGUID2 = net.acu(net.avjk, this.ebj.getGUID().getNodeID());
        gfn2.aal(this.ebj.getGUID());
        gfn2.bfa(sFGUID2);
        gfn2.qsp = this.ebj.getGUID();
        gfn2.aom = this.ebj.aek();
        gfn2.dqz = this.ebj.avw();
        gfn2.dra = this.ebj.avy();
        gfn2.dak = this.ebj.aqf();
        gfn2.fxx = SFDarkfallAlignmentRules.eka(this.ebj.ayu());
        gfn2.pye = this.ebj.axu();
        gfn2.aglh = this.ebj.axw();
        gfn2.ajal = this.ebj.aws();
        gfn2.dcl = this.ebj.axt();
        gfn2.qtn = this.ebj.bbc().ordinal();
        gfn2.fxx = this.ebj.isLawful();
        this.ebj.getMessageDelegator().abd(gfn2);
    }

    private void aaa(gfo gfo2) {
        if (gfo2.ajar == 0) {
            this.ebk.fxu = this.ebj.getGUID();
            this.ebk.fxv.add(this.ebj.getGUID());
        }
        if (this.ebk.fxs) {
            this.ebk.fxs = false;
            this.ebj.axi().hgr().receiveMessage(gfo2);
        }
    }

    private void aaa(gfq gfq2) {
        if (gfq2.FirstName == null) {
            return;
        }
        if (gfq2.LastName == null) {
            return;
        }
        String string = (gfq2.FirstName.trim() + " " + gfq2.LastName.trim()).trim();
        if (!this.bdd()) {
            this.ebo = gfq2;
            gfn gfn2 = (gfn)this.ebj.getMessageDelegator().aap(17921, net.bpdm, this.ebj.getGUID());
            gfn2.avf(true);
            gfn2.aom = this.ebj.getGUID();
            gfn2.qsp = this.ebj.getGUID();
            gfn2.qtn = this.ebj.bbc().ordinal();
            gfn2.fxx = SFDarkfallAlignmentRules.eka(this.ebj.ayu());
            this.aaa(gfn2);
            return;
        }
        int n = this.dah++;
        this.ebm.put(n, gfq2);
        if (SFDarkfallConfig.sah()) {
            gdz gdz2 = (gdz)this.ebj.getMessageDelegator().aap(5639, this.ebj.getGUID(), this.ebj.getGUID());
            gdz2.nhn = n;
            gdz2.dbz = this.ebj.awb().equals(string) ? this.ebj.getGUID() : null;
            this.receiveMessage(gdz2);
            return;
        }
        this.aad(n, string);
    }

    private void aaa(ggh ggh2) {
        if (ggh2.ljs == null) {
            return;
        }
        String string = ggh2.ljs.toString();
        if (!this.bdd()) {
            return;
        }
        int n = this.dah++;
        this.ebn.put(n, ggh2);
        if (SFDarkfallConfig.sah()) {
            gdz gdz2 = (gdz)this.ebj.getMessageDelegator().aap(5639, this.ebj.getGUID(), this.ebj.getGUID());
            gdz2.nhn = n;
            gdz2.dbz = this.ebj.awb().equals(string) ? this.ebj.getGUID() : null;
            this.receiveMessage(gdz2);
            return;
        }
        this.aad(n, string);
    }

    private void aaa(qpe qpe2) {
        if (qpe2.FirstName == null || qpe2.LastName == null) {
            return;
        }
        if (!this.bdd()) {
            this.ebj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_YOU_ARE_NOT_A_MEMBER_IN_A_PARTY);
            return;
        }
        String string = (qpe2.FirstName.trim() + " " + qpe2.LastName.trim()).trim();
        if (this.ebj.awb().equals(string)) {
            this.ebj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_INVITED_YOURSELF);
            return;
        }
        int n = this.dah++;
        this.anyd.put(n, qpe2);
        if (SFDarkfallConfig.sah()) {
            gdz gdz2 = (gdz)this.ebj.getMessageDelegator().aap(5639, this.ebj.getGUID(), this.ebj.getGUID());
            gdz2.nhn = n;
            gdz2.dbz = this.ebj.awb().equals(string) ? this.ebj.getGUID() : null;
            this.receiveMessage(gdz2);
            return;
        }
        this.aad(n, string);
    }

    private void aaa(qpd qpd2) {
        if (qpd2.agms == null || qpd2.cgxc == null) {
            return;
        }
        if (!this.wkk()) {
            this.aaa(qpd2.agms, false, null, null, 0);
            return;
        }
        String string = qpd2.cgxd == null ? "" : qpd2.cgxd;
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = this.aci(qpd2.cqxe, qpd2.cqxf);
        if (sFChatConstants$ChatNotificationType != null) {
            this.ebj.aaa(new nmc(string), sFChatConstants$ChatNotificationType);
            this.aac(qpd2.agms, sFChatConstants$ChatNotificationType);
            return;
        }
        String string2 = (string.length() == 0 ? "A party" : string) + " wants to link your party with theirs.";
        double d = this.ebj.getMessageDelegator().fcs().TotalTime + 20.0;
        String[] stringArray = SFConfirmationDialogConstants.mes;
        SFGUID sFGUID = net.aal(net.nlu, this.ebj.axt(), this.ebj.getGUID().getObjectSpaceGUID());
        SFGUID sFGUID2 = this.ebj.getMessageDelegator().kbu();
        bpy bpy2 = new bpy(sFGUID2, d, string2, stringArray);
        ffc ffc2 = (ffc)this.ebj.getMessageDelegator().aap(18179, this.ebj.getGUID(), sFGUID);
        ffc2.ahcr = bpy2;
        this.ebj.getMessageDelegator().abd(ffc2);
        this.aojb.put(sFGUID2, new nlc(qpd2.agms, qpd2.cgxc, string));
    }

    private void aaa(ffd ffd2, nlc nlc2) {
        SFGUID sFGUID = (SFGUID)nlc2.getFirst();
        bpz bpz2 = ffd2.ahcs;
        boolean bl = false;
        if (bpz2 instanceof bqa) {
            int n = ((bqa)bpz2).mfe;
            SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getGenericAcceptDeclineButtonType(n);
            boolean bl2 = bl = sFConfirmationDialogConstants$ButtonTypes == SFConfirmationDialogConstants$ButtonTypes.Accept;
        }
        if (!bl) {
            this.aaa(sFGUID, false, null, null, 0);
            return;
        }
        if (!this.wkk()) {
            this.aaa(sFGUID, false, null, null, 0);
            return;
        }
        this.aaa(sFGUID, true, this.ebk.GUID, this.ebj.awb(), this.ebk.fxn);
    }

    private void aaa(SFGUID sFGUID, boolean bl, SFGUID sFGUID2, String string, int n) {
        qpf qpf2 = (qpf)this.ebj.getMessageDelegator().aap(17963, this.ebj.getGUID(), sFGUID);
        qpf2.sji = bl;
        qpf2.cgxe = sFGUID2;
        qpf2.cgxf = string == null ? "" : string;
        qpf2.cgxg = n;
        qpf2.cgxh = this.ebj.getGUID();
        qpf2.cqxg = -1;
        this.ebj.getMessageDelegator().abd(qpf2);
    }

    private void aac(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        qpf qpf2 = (qpf)this.ebj.getMessageDelegator().aap(17963, this.ebj.getGUID(), sFGUID);
        qpf2.sji = false;
        qpf2.cgxe = null;
        qpf2.cgxf = this.ebj.awb();
        qpf2.cgxg = 0;
        qpf2.cgxh = this.ebj.getGUID();
        qpf2.cqxg = sFChatConstants$ChatNotificationType.ordinal();
        this.ebj.getMessageDelegator().abd(qpf2);
    }

    private SFChatConstants$ChatNotificationType aci(int n, boolean bl) {
        if (bl != this.ebk.fxx) {
            return SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_LINK_LAWFUL_LAWLESS;
        }
        if (!bl) {
            return null;
        }
        SFRaceAlliance sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromOrdinal(n);
        SFRaceAlliance sFRaceAlliance2 = this.ebk.fxw;
        if (sFRaceAlliance == null || sFRaceAlliance2 == null || !sFRaceAlliance2.isAlliedToRaceAlliance(sFRaceAlliance)) {
            return SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_LINK_ENEMY_FACTION;
        }
        return null;
    }

    private boolean wkk() {
        return this.bdd() && rlh.adv(this.ebk.aoji, this.ebj.getGUID());
    }

    private void aaa(qpf qpf2) {
        SFGUID sFGUID = qpf2.aej();
        if (!this.aojh.remove(sFGUID)) {
            return;
        }
        if (!qpf2.sji) {
            SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_DECLINED_INVITATION;
            if (qpf2.cqxg >= 0 && qpf2.cqxg < SFChatConstants$ChatNotificationType.values().length) {
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.values()[qpf2.cqxg];
            }
            this.ebj.aaa(new nmc(qpf2.cgxf), sFChatConstants$ChatNotificationType);
            return;
        }
        if (!this.wkk()) {
            return;
        }
        this.ebj.aaa(new nmc(qpf2.cgxf), SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_ACCEPTED_INVITATION);
        qpf qpf3 = (qpf)this.ebj.getMessageDelegator().aap(17963, this.ebj.getGUID(), this.ebk.GUID);
        qpf3.sji = true;
        qpf3.stv = this.ebj.getGUID();
        qpf3.cgxe = qpf2.cgxe;
        qpf3.cgxf = qpf2.cgxf == null ? "" : qpf2.cgxf;
        qpf3.cgxg = qpf2.cgxg;
        qpf3.cgxh = qpf2.cgxh;
        this.ebj.getMessageDelegator().abd(qpf3);
    }

    private void aaa(qpm qpm2) {
        if (!this.bdd()) {
            this.ebj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_YOU_ARE_NOT_A_MEMBER_IN_A_PARTY);
            return;
        }
        qpm2.aal(this.ebj.getGUID());
        qpm2.bfa(this.ebk.GUID);
        qpm2.stv = this.ebj.getGUID();
        this.ebj.getMessageDelegator().abd(qpm2);
    }

    private void aaa(gfr gfr2) {
        SFChatEntryConfig sFChatEntryConfig;
        SFChatEntryConfig sFChatEntryConfig2;
        nlg[] nlgArray;
        Object object;
        SFGUID sFGUID = gfr2.aizz;
        int n = 0;
        boolean bl = false;
        if (gfr2.ajab) {
            this.aab(gfr2);
            return;
        }
        if (!this.ebj.awu()) {
            n = 2;
        } else if (this.ebj.ado(sFGUID)) {
            n = 8;
        } else if (sFGUID.equals(this.ebj.getGUID())) {
            n = 1;
        } else if (this.ebk.bdd()) {
            if (this.aec(gfr2.jik)) {
                n = 7;
            }
            if (rlh.adu(this.ebk.vek(), this.ebj.getGUID())) {
                if (this.ebk.fxn + gfr2.ajas > 15) {
                    n = 13;
                }
                bl = true;
            }
        } else if (this.ebk.btd()) {
            n = 11;
        }
        if (!gfs.cra(n)) {
            object = bl ? this.ebk.fxw : this.ebj.bbc();
            boolean bl2 = bl ? this.ebk.fxx : SFDarkfallAlignmentRules.eka(this.ebj.ayu());
            nlgArray = SFRaceAlliance.getRaceAllianceFromOrdinal(gfr2.qtn);
            boolean bl3 = gfr2.fxx;
            n = SFRaceAlliance.validatePartyInvitation((SFRaceAlliance)nlgArray, bl3, (SFRaceAlliance)((Object)object), bl2, bl);
        }
        if (gfs.cra(n)) {
            nhv.acv("SFPlayerPartyManager", "handlePartyInviteMemberRequest() Invitation was rejected. Result=" + n);
            this.aad(n, sFGUID);
            return;
        }
        object = new nmc(gfr2.ljs);
        nmc nmc2 = new nmc(gfr2.ajal);
        nlgArray = new nlg[]{nmc2, object};
        bko bko2 = new bko();
        nlg nlg2 = null;
        nlg2 = bl ? ((sFChatEntryConfig2 = bko2.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_MERGE_INVITATION, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_MERGE_INVITATION.ordinal())) == null ? bko2.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_MERGE_INVITATION, -1, nlgArray) : bko2.aaa(sFChatEntryConfig2, nlgArray)) : ((sFChatEntryConfig = bko2.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_INVITATION, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_INVITATION.ordinal())) == null ? bko2.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_INVITATION, -1, nlgArray) : bko2.aaa(sFChatEntryConfig, nlgArray));
        double d = this.ebj.getMessageDelegator().fcs().TotalTime + 20.0;
        String[] stringArray = SFConfirmationDialogConstants.med;
        String string = nlg2.fjh();
        SFGUID sFGUID2 = net.nlu;
        SFGUID sFGUID3 = net.aal(net.nlu, this.ebj.axt(), this.ebj.getGUID().getObjectSpaceGUID());
        SFGUID sFGUID4 = this.ebj.getMessageDelegator().kbu();
        bpy bpy2 = new bpy(sFGUID4, d, string, stringArray);
        ffc ffc2 = (ffc)this.ebj.getMessageDelegator().aap(18179, this.ebj.getGUID(), sFGUID3);
        ffc2.ahcr = bpy2;
        this.ebj.getMessageDelegator().abd(ffc2);
        this.dpw.put(sFGUID4, new nlc(sFGUID, gfr2.jik, ((nmc)object).fjh()));
    }

    private void aab(gfr gfr2) {
        this.ebk.fxq = true;
        gft gft2 = (gft)this.ebj.getMessageDelegator().aap(17925, this.ebj.getGUID(), gfr2.jik);
        gft2.acom = true;
        gft2.qsp = gfr2.aizz;
        gft2.aom = this.ebj.aek();
        gft2.dqz = this.ebj.avw();
        gft2.dra = this.ebj.avy();
        gft2.pye = this.ebj.axu();
        gft2.aglh = this.ebj.axw();
        gft2.dak = this.ebj.aqf();
        gft2.dcl = this.ebj.axt();
        gft2.ajal = this.ebj.aws();
        this.ebj.getMessageDelegator().abd(gft2);
        this.ebl.put(gfr2.jik, gfr2.aizz);
    }

    private void aaa(gfs gfs2) {
        int n = gfs2.agop;
        if (!this.ebk.fxt.remove(gfs2.aej())) {
            return;
        }
        nmc nmc2 = new nmc(gfs2.ljs);
        switch (n) {
            case 1: {
                this.ebj.aaa((nmc)null, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_INVITED_YOURSELF);
                break;
            }
            case 2: {
                this.ebj.aaa(nmc2, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_PLAYER_NOT_LOGGED_IN);
                break;
            }
            case 3: {
                this.ebj.aaa(nmc2, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_DID_NOT_RESPOND);
                break;
            }
            case 4: {
                this.ebj.aaa(nmc2, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_DECLINED_INVITATION);
                break;
            }
            case 5: {
                this.ebj.aaa(nmc2, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_ACCEPTED_INVITATION);
                if (this.ebk.fxv.contains(gfs2.aej())) break;
                this.ebk.fxv.add(gfs2.aej());
                break;
            }
            case 6: {
                this.ebj.aaa(nmc2, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_ADDED_IN_INGORE_LIST);
                break;
            }
            case 7: {
                this.ebj.aaa(nmc2, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_TARGET_PLAYER_ALREADY_IN_A_PARTY);
                break;
            }
            case 8: {
                this.ebj.aaa(nmc2, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_IN_INGORE_LIST);
                break;
            }
            case 9: {
                this.ebj.aaa(nmc2, SFChatConstants$ChatNotificationType.NOTIFICATION_ACCEPTED_ANOTHER_INVITATION);
                break;
            }
            case 10: {
                this.ebj.aaa((nmc)null, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_WAS_REMOVED);
                break;
            }
            case 11: {
                this.ebj.aaa(nmc2, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_PLAYER_BECOMING_A_MEMBER);
                break;
            }
            case 12: {
                this.ebj.aaa(nmc2, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_PLAYER_CAN_NOT_BE_A_PARTY_MEMBER);
                break;
            }
            case 14: {
                this.ebj.aaa(nmc2, SFChatConstants$ChatNotificationType.PLAYER_IS_LAWFUL_CANNOT_JOIN_LAWLESS_PARTY);
                break;
            }
            case 15: {
                this.ebj.aaa(nmc2, SFChatConstants$ChatNotificationType.PLAYER_IS_OUTLAW_CANNOT_JOIN_LAWFUL_PARTY);
                break;
            }
            case 16: {
                this.ebj.aaa(nmc2, SFChatConstants$ChatNotificationType.PLAYER_IS_ENEMY_CANNOT_JOIN_LAWFUL_PARTY);
                break;
            }
            case 17: {
                this.ebj.aaa(nmc2, SFChatConstants$ChatNotificationType.CANNOT_MERGE_LAWFUL_AND_LAWLESS_PARTIES);
                break;
            }
            case 18: {
                this.ebj.aaa(nmc2, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_INVITEE_PARTY_FULL);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(rsn rsn2) {
        if (aja.acn(rsn2) && !aja.eun(rsn2.ajyf)) {
            return;
        }
        switch (rsn2.ajyf) {
            case 1: {
                this.aab(rsn2);
                break;
            }
            case 2: {
                if (this.cigi == null) {
                    this.ebj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_APPLICATION_NONE);
                    break;
                }
                this.bfq(true);
                break;
            }
            case 3: 
            case 4: {
                this.aaf(rsn2);
                break;
            }
            case 5: {
                this.aae(rsn2);
                break;
            }
            case 11: {
                this.aad(rsn2);
                break;
            }
            case 10: {
                this.aag(rsn2);
                break;
            }
        }
    }

    private void aab(rsn rsn2) {
        if (rsn2.FirstName == null || rsn2.LastName == null) {
            return;
        }
        if (this.ebk.bdd() || this.ebk.btd()) {
            this.ebj.aaa((nmc)null, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_ALREADY_A_MEMBER);
            return;
        }
        String string = (rsn2.FirstName.trim() + " " + rsn2.LastName.trim()).trim();
        if (this.ebj.awb().equals(string)) {
            this.ebj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_INVITED_YOURSELF);
            return;
        }
        int n = this.dah++;
        this.cigh.put(n, rsn2);
        if (SFDarkfallConfig.sah()) {
            gdz gdz2 = (gdz)this.ebj.getMessageDelegator().aap(5639, this.ebj.getGUID(), this.ebj.getGUID());
            gdz2.nhn = n;
            gdz2.dbz = null;
            this.receiveMessage(gdz2);
            return;
        }
        this.aad(n, string);
    }

    private void aaa(rsn rsn2, SFGUID sFGUID) {
        String string = (rsn2.FirstName.trim() + " " + rsn2.LastName.trim()).trim();
        if (sFGUID == null) {
            this.ebj.aaa(new nmc(string), SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_PLAYER_NOT_FOUND);
            return;
        }
        this.bfq(false);
        rsn rsn3 = (rsn)this.ebj.getMessageDelegator().aap(17972, this.ebj.getGUID(), sFGUID);
        rsn3.ajyf = 5;
        rsn3.FirstName = rsn2.FirstName;
        rsn3.LastName = rsn2.LastName;
        this.aac(rsn3);
        this.ebj.getMessageDelegator().abd(rsn3);
    }

    private void aac(rsn rsn2) {
        rsn2.cqwg = this.ebj.getGUID();
        rsn2.cqwh = this.ebj.aek();
        rsn2.cqwi = this.ebj.awb();
        SFRaceAlliance sFRaceAlliance = this.ebj.bbc();
        rsn2.cqwj = sFRaceAlliance == null ? 0 : sFRaceAlliance.ordinal();
        rsn2.cqwk = SFDarkfallAlignmentRules.eka(this.ebj.ayu());
        rsn2.cqwl = this.ebj.vin() == null ? 0 : this.ebj.vin().vjk();
    }

    private void aad(rsn rsn2) {
        if (rsn2.jik == null) {
            return;
        }
        if (this.ebk.bdd() || this.ebk.btd()) {
            this.ebj.aaa((nmc)null, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_ALREADY_A_MEMBER);
            return;
        }
        this.bfq(false);
        rsn rsn3 = (rsn)this.ebj.getMessageDelegator().aap(17972, this.ebj.getGUID(), rsn2.jik);
        rsn3.ajyf = 6;
        this.aac(rsn3);
        rsn3.acom = true;
        this.ebj.getMessageDelegator().abd(rsn3);
    }

    private static boolean eun(int n) {
        return n == 1 || n == 2 || n == 3 || n == 4 || n == 11;
    }

    private static boolean acn(SFMessageBase sFMessageBase) {
        SFGUID sFGUID = sFMessageBase.aej();
        return sFGUID == null || sFGUID.getNodeID() < 0 || sFGUID.getNodeID() > 1023;
    }

    private void aaa(rss rss2) {
        if (!aja.acn(rss2) || !this.bdd()) {
            return;
        }
        rss rss3 = (rss)this.ebj.getMessageDelegator().aap(17974, this.ebj.getGUID(), this.ebk.GUID);
        rss3.cqxb = rss2.cqxb;
        rss3.cnra = rss2.cnra;
        rss3.cnrb = rss2.cnrb;
        rss3.Description = rss2.Description;
        this.ebj.getMessageDelegator().abd(rss3);
    }

    private void aab(rsq rsq2) {
        if (!aja.acn(rsq2) || this.bdd()) {
            return;
        }
        rsq rsq3 = (rsq)this.ebj.getMessageDelegator().aap(17976, this.ebj.getGUID(), net.cxhv);
        rsq3.bntp = rsq2.bntp;
        rsq3.cnra = rsq2.cnra;
        rsq3.cnrb = rsq2.cnrb;
        rsq3.atqs = rsq2.atqs;
        rsq3.cqws = rsq2.cqws;
        SFRaceAlliance sFRaceAlliance = this.ebj.bbc();
        rsq3.cqwt = sFRaceAlliance == null ? 0 : sFRaceAlliance.ordinal();
        rsq3.cqwu = SFDarkfallAlignmentRules.eka(this.ebj.ayu());
        rsq3.cqwv = this.cigi;
        rsq3.cqww = this.ebj.getGUID();
        this.ebj.getMessageDelegator().abc(rsq3);
    }

    private void aaa(rsr rsr2) {
        if (aja.acn(rsr2)) {
            return;
        }
        SFGUID sFGUID = net.aal(net.bpct, this.ebj.axt(), this.ebj.getGUID().getObjectSpaceGUID());
        rsr2.bfa(sFGUID);
        rsr2.aal(this.ebj.getGUID());
        this.ebj.getMessageDelegator().abd(rsr2);
    }

    private void aae(rsn rsn2) {
        if (rsn2.cqwg == null) {
            return;
        }
        if (!this.bdd()) {
            rsn rsn3 = (rsn)this.ebj.getMessageDelegator().aap(17972, this.ebj.getGUID(), rsn2.cqwg);
            rsn3.ajyf = 10;
            rsn3.agn = 2;
            rsn3.cezd = this.ebj.awb();
            this.ebj.getMessageDelegator().abd(rsn3);
            return;
        }
        rsn rsn4 = (rsn)rsn2.clone();
        rsn4.ajyf = 6;
        rsn4.aal(this.ebj.getGUID());
        rsn4.bfa(this.ebk.GUID);
        this.ebj.getMessageDelegator().abd(rsn4);
    }

    private void aaf(rsn rsn2) {
        if (rsn2.FirstName == null || rsn2.LastName == null) {
            return;
        }
        if (!this.bdd()) {
            this.ebj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_YOU_ARE_NOT_A_MEMBER_IN_A_PARTY);
            return;
        }
        rsn rsn3 = (rsn)this.ebj.getMessageDelegator().aap(17972, this.ebj.getGUID(), this.ebk.GUID);
        rsn3.ajyf = rsn2.ajyf == 3 ? 8 : 9;
        rsn3.FirstName = rsn2.FirstName;
        rsn3.LastName = rsn2.LastName;
        this.ebj.getMessageDelegator().abd(rsn3);
    }

    private void aag(rsn rsn2) {
        nmc nmc2 = new nmc(rsn2.cezd == null ? "" : rsn2.cezd);
        switch (rsn2.agn) {
            case 1: {
                this.cigi = rsn2.jik;
                this.ebj.aaa(nmc2, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_APPLICATION_SENT);
                break;
            }
            case 2: {
                this.ebj.aaa(nmc2, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_APPLICATION_NO_PARTY);
                break;
            }
            case 3: {
                this.ebj.aaa((nmc)null, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_JOIN_PARTY_FULL);
                break;
            }
            case 4: {
                this.ebj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_APPLICATION_NOT_ELIGIBLE);
                break;
            }
            case 5: {
                this.ebj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_APPLICATION_TOO_MANY);
                break;
            }
            case 7: {
                this.btx(rsn2.jik);
                this.ebj.aaa(nmc2, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_APPLICATION_DECLINED);
                break;
            }
            case 8: {
                this.btx(rsn2.jik);
                this.ebj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_APPLICATION_CLOSED);
                break;
            }
            case 6: {
                this.btx(rsn2.jik);
                this.aaa(rsn2, nmc2);
                break;
            }
            case 11: {
                this.ebj.aaa(new nmc(rsn2.cqwi == null ? "" : rsn2.cqwi), SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_APPLICATION_RECEIVED);
                break;
            }
            case 9: 
            case 10: {
                String string = ((rsn2.FirstName == null ? "" : rsn2.FirstName.trim()) + " " + (rsn2.LastName == null ? "" : rsn2.LastName.trim())).trim();
                this.ebj.aaa(new nmc(string), rsn2.agn == 9 ? SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_APPLICATION_NOT_FOUND : SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_INVITEE_PARTY_FULL);
                break;
            }
        }
    }

    private void aaa(rsn rsn2, nmc nmc2) {
        if (rsn2.jik == null || rsn2.cqwm == null) {
            return;
        }
        if (this.ebk.bdd() || this.ebk.btd()) {
            this.ebj.aaa((nmc)null, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_ALREADY_A_MEMBER);
            return;
        }
        SFRaceAlliance sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromOrdinal(rsn2.cqwj);
        SFRaceAlliance sFRaceAlliance2 = this.ebj.bbc();
        boolean bl = SFDarkfallAlignmentRules.eka(this.ebj.ayu());
        if (sFRaceAlliance == null || sFRaceAlliance2 == null || gfs.cra(SFRaceAlliance.validatePartyInvitation(sFRaceAlliance, rsn2.cqwk, sFRaceAlliance2, bl, false))) {
            this.ebj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_APPLICATION_NOT_ELIGIBLE);
            return;
        }
        this.ebj.aaa(nmc2, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_APPLICATION_ACCEPTED);
        this.btw(null);
        this.ebk.fxq = true;
        gft gft2 = (gft)this.ebj.getMessageDelegator().aap(17925, this.ebj.getGUID(), rsn2.jik);
        gft2.acom = true;
        gft2.qsp = rsn2.cqwm;
        gft2.aom = this.ebj.aek();
        gft2.dqz = this.ebj.avw();
        gft2.dra = this.ebj.avy();
        gft2.pye = this.ebj.axu();
        gft2.aglh = this.ebj.axw();
        gft2.dak = this.ebj.aqf();
        gft2.dcl = this.ebj.axt();
        gft2.ajal = this.ebj.aws();
        this.ebj.getMessageDelegator().abd(gft2);
        this.ebl.put(rsn2.jik, rsn2.cqwm);
    }

    private void btx(SFGUID sFGUID) {
        if (this.cigi != null && this.cigi.equals(sFGUID)) {
            this.cigi = null;
        }
    }

    private void bfq(boolean bl) {
        if (this.cigi == null) {
            return;
        }
        rsn rsn2 = (rsn)this.ebj.getMessageDelegator().aap(17972, this.ebj.getGUID(), this.cigi);
        rsn2.ajyf = 7;
        rsn2.cqwg = this.ebj.getGUID();
        this.ebj.getMessageDelegator().abd(rsn2);
        this.cigi = null;
        if (bl) {
            this.ebj.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_APPLICATION_CANCELLED);
        }
    }

    private void wkl() {
        if (this.ebk.bdd() || !this.ebl.isEmpty()) {
            return;
        }
        this.ebk.fxq = false;
        this.ebk.fxp = false;
    }

    private void aaa(gfu gfu2) {
        SFGUID sFGUID = (SFGUID)this.ebl.remove(gfu2.aej());
        if (sFGUID == null) {
            return;
        }
        if (gfu2.agn != 3) {
            this.wkl();
        }
        switch (gfu2.agn) {
            case 1: {
                this.aad(7, sFGUID);
                break;
            }
            case 4: {
                this.ebj.aaa((nmc)null, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_JOIN_PARTY_FULL);
                this.aad(18, sFGUID);
                break;
            }
            case 3: {
                this.aad(5, sFGUID);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(gfz gfz2) {
        this.ebk.reset();
        this.aee(null);
        if (gfz2.ajbt == null) {
            return;
        }
        if (gfz2.jik == null) {
            return;
        }
        SFGUID sFGUID = gfz2.ajbt;
        SFGUID sFGUID2 = gfz2.jik;
        if (this.ebk.btd()) {
            this.ebj.aaa((nmc)null, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_ALREADY_A_MEMBER);
            this.aad(9, sFGUID);
            if (this.dpw.isEmpty()) {
                this.ebk.fxq = true;
            }
            return;
        }
        this.ebk.fxq = true;
        gft gft2 = (gft)this.ebj.getMessageDelegator().aap(17925, this.ebj.getGUID(), sFGUID2);
        gft2.acom = true;
        gft2.qsp = sFGUID;
        gft2.aom = this.ebj.aek();
        gft2.dqz = this.ebj.avw();
        gft2.dra = this.ebj.avy();
        gft2.pye = this.ebj.axu();
        gft2.aglh = this.ebj.axw();
        gft2.dak = this.ebj.aqf();
        gft2.dcl = this.ebj.axt();
        gft2.ajal = this.ebj.aws();
        this.ebj.getMessageDelegator().abd(gft2);
        this.ebl.put(sFGUID2, sFGUID);
    }

    private void aab(SFGUID sFGUID, SFGUID sFGUID2) {
        gfz gfz2 = (gfz)this.ebj.getMessageDelegator().aap(17952, this.ebj.getGUID(), this.ebk.GUID);
        gfz2.ajbt = sFGUID;
        gfz2.jik = sFGUID2;
        this.ebj.getMessageDelegator().abd(gfz2);
    }

    private void aab(ggh ggh2) {
        SFGUID sFGUID = this.ebk.GUID;
        if (sFGUID == null) {
            ggi ggi2 = (ggi)this.ebj.getMessageDelegator().aap(17939, this.ebj.getGUID(), ggh2.aej());
            ggi2.agn = 1;
            this.ebj.getMessageDelegator().abd(ggi2);
            return;
        }
        if (ggh2.ajca) {
            this.aaa(ggh2);
            return;
        }
        if (this.ebk.btd()) {
            ggi ggi3 = (ggi)this.ebj.getMessageDelegator().aap(17939, this.ebj.getGUID(), ggh2.aej());
            ggi3.agn = 3;
            this.ebj.getMessageDelegator().abd(ggi3);
            return;
        }
        ggh2.aal(this.ebj.getGUID());
        ggh2.bfa(sFGUID);
        ggh2.ljs = this.ebj.awb();
        ggh2.ajal = this.ebj.aws();
        this.ebj.getMessageDelegator().abd(ggh2);
    }

    private void aaa(ggh ggh2, SFGUID sFGUID, String string) {
        SFGUID sFGUID2 = this.ebk.GUID;
        if (sFGUID2 == null) {
            ggi ggi2 = (ggi)this.ebj.getMessageDelegator().aap(17939, this.ebj.getGUID(), ggh2.aej());
            ggi2.agn = 1;
            this.ebj.getMessageDelegator().abd(ggi2);
            return;
        }
        ggh2.aal(sFGUID);
        ggh2.bfa(sFGUID2);
        ggh2.ljs = string;
        this.ebj.getMessageDelegator().abd(ggh2);
    }

    private void aaa(ggi ggi2) {
        switch (ggi2.agn) {
            case 2: {
                this.ebk.ahn(this.ebj.getGUID());
                this.ebk.reset();
                this.aee(null);
                break;
            }
            case 1: {
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(qpb qpb2) {
        if (qpb2.apef == null) {
            return;
        }
        if (this.ebk.GUID == null || !this.ebk.GUID.equals(qpb2.aej())) {
            return;
        }
        this.ebk.aoji = qpb2.apef;
    }

    private void aaa(raf raf2) {
        if (this.ebk.GUID == null || !this.ebk.GUID.equals(raf2.aej())) {
            return;
        }
        this.ebj.aaa(raf2.ckpk, raf2.anq, raf2.ajvo, raf2.ajvz, raf2.ckpl, raf2.ckpm);
    }

    private void aaa(ggk ggk2) {
        if (this.ebk.GUID == null) {
            this.ebk.GUID = ggk2.jik;
            this.aee(this.ebk.GUID);
            this.bfq(false);
            if (this.ebk.fxq) {
                this.ebk.fxq = false;
                if (this.ebk.fxp) {
                    this.ebk.fxp = false;
                    this.bdf();
                }
            } else if (this.ebk.fxr) {
                this.ebk.fxr = false;
            } else if (!this.ebj.awu()) {
                // empty if block
            }
            if (!this.dpw.isEmpty()) {
                // empty if block
            }
        } else if (!this.ebk.GUID.equals(ggk2.jik)) {
            return;
        }
        this.ebk.fxn = ggk2.fxn;
        this.ebk.fxo = ggk2.fxo;
        this.ebk.fxw = SFRaceAlliance.getRaceAllianceFromOrdinal(ggk2.qtn);
        this.ebk.fxx = ggk2.fxx;
        if (this.ebo != null) {
            this.aaa(this.ebo);
            this.ebo = null;
        }
    }

    private void aad(int n, String string) {
        assert (n > 0);
        assert (string != null);
        gdz gdz2 = (gdz)this.ebj.getMessageDelegator().aap(5639, this.ebj.getGUID(), net.aagg);
        gdz2.nhn = n;
        gdz2.aai = string;
        this.ebj.getMessageDelegator().abd(gdz2);
    }

    private void aad(int n, SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (n > 0);
        gfs gfs2 = (gfs)this.ebj.getMessageDelegator().aap(17924, this.ebj.getGUID(), sFGUID);
        gfs2.agop = n;
        gfs2.ljs = this.ebj.awb();
        gfs2.ajal = this.ebj.aws();
        gfs2.ajbl = sFGUID;
        this.ebj.getMessageDelegator().abd(gfs2);
    }

    private void aee(SFGUID sFGUID) {
        if (this.ebj == null) {
            nhv.acz("SFPlayerPartyManager", "updatePsoPartyGuidAttribute() Null PSO");
            return;
        }
        if (this.ebj.axp() == null) {
            nhv.acz("SFPlayerPartyManager", "updatePsoPartyGuidAttribute() Null attribute manager");
            return;
        }
        afw afw2 = (afw)this.ebj.axp().acx(9844);
        if (afw2 == null) {
            nhv.acz("SFPlayerPartyManager", "updatePsoPartyGuidAttribute() Null party attribute");
            return;
        }
        afw2.abk(sFGUID);
    }

    public boolean bdg() {
        return !this.ebk.fxx;
    }
}

