// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.chat.SFChatEntryConfig;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class gmc {
    private final jis gT;
    private final jfz hsE = new jfz();
    private Map hsF = kvs.cgz();
    private Map hsG = kvs.cgz();
    private Map hsH = kvs.cgz();
    private int jV = 1;

    public gmc(jis jis2) {
        this.gT = jis2;
    }

    public jfz bfH() {
        return this.hsE;
    }

    public void b(hzt hzt2) {
        if (hzt2.dAn == null) {
            return;
        }
        SFGUID sFGUID = hzt2.dAn.NS;
        hir hir2 = (hir)this.hsF.remove(sFGUID);
        if (hir2 == null) {
            if (this.hsE.jyJ && this.hsF.isEmpty() && this.hsG.isEmpty()) {
                this.hsE.jyJ = false;
            }
            return;
        }
        SFGUID sFGUID2 = (SFGUID)hir2.getFirst();
        SFGUID sFGUID3 = (SFGUID)hir2.bfS();
        if (this.gT.bQR() == null) {
            this.k(12, sFGUID2);
            return;
        }
        if (this.gT.bQR().Kx() == null) {
            this.k(12, sFGUID2);
            return;
        }
        if (this.gT.bQR().Kx().KB()) {
            this.k(12, sFGUID2);
            return;
        }
        sk sk2 = hzt2.dAn;
        if (sk2 instanceof dyz) {
            int n2 = ((dyz)sk2).eKV;
            SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getPartyInviteButtonType(n2);
            if (sFConfirmationDialogConstants$ButtonTypes == null) {
                dkh.c(5, "SFPlayerPartyManager", "handleConfirmationResponse() Buttontype==null");
                sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.DECLINE;
            }
            switch (sFConfirmationDialogConstants$ButtonTypes) {
                case ACCEPT: {
                    if (this.hsE.bfI()) {
                        this.gT.a((fsj)null, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_ALREADY_A_MEMBER);
                        this.k(9, sFGUID2);
                        return;
                    }
                    if (this.hsE.isLocked()) {
                        this.gT.a((fsj)null, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_ALREADY_A_MEMBER);
                        this.k(9, sFGUID2);
                        if (this.hsF.isEmpty()) {
                            this.hsE.jyJ = true;
                        }
                        return;
                    }
                    this.hsE.jyJ = true;
                    cfy cfy2 = (cfy)this.gT.getMessageDelegator().a(17925, this.gT.getGUID(), sFGUID3);
                    cfy2.jse = true;
                    cfy2.dCC = sFGUID2;
                    cfy2.gQ = this.gT.cD();
                    cfy2.kV = this.gT.us();
                    cfy2.kW = this.gT.ut();
                    cfy2.dCD = this.gT.uw();
                    cfy2.dCE = this.gT.uy();
                    cfy2.kS = this.gT.getAlignment();
                    cfy2.ano = this.gT.uD();
                    cfy2.Uj = this.gT.uv();
                    this.gT.getMessageDelegator().w(cfy2);
                    this.hsG.put(sFGUID3, sFGUID2);
                    break;
                }
                case IGNORE: {
                    this.gT.c(sFGUID2, (String)hir2.fGK, false);
                    this.k(6, sFGUID2);
                    break;
                }
                case DECLINE: {
                    this.k(4, sFGUID2);
                    break;
                }
                default: {
                    this.k(3, sFGUID2);
                    break;
                }
            }
        } else if (sk2 instanceof klt) {
            this.k(3, sFGUID2);
        } else {
            this.k(3, sFGUID2);
            return;
        }
    }

    public void i(lpv lpv2) {
        switch (lpv2.lqO) {
            case 17925: {
                SFGUID sFGUID = (SFGUID)this.hsG.remove(lpv2.cpd());
                if (sFGUID == null) {
                    return;
                }
                this.k(10, sFGUID);
                this.hsE.jyJ = false;
                break;
            }
            default: {
                return;
            }
        }
    }

    public void a(bxm bxm2) {
        boolean bl2 = false;
        if (this.gT.bQR() == null) {
            dkh.c(5, "SFPlayerPartyManager", "handlePartyMessage(): " + bxm2 + ": CharacterObject is null");
        } else if (this.gT.bQR().Kx() == null) {
            dkh.c(5, "SFPlayerPartyManager", "handlePartyMessage(): " + bxm2 + ": SessionObjectPlayer is null");
        } else {
            bl2 = this.gT.bQR().Kx().KB();
        }
        switch (bxm2.caC()) {
            case 17921: {
                if (bl2) {
                    gwm gwm2 = (gwm)this.gT.getMessageDelegator().a(17922, this.gT.getGUID(), bxm2.cC());
                    this.gT.getMessageDelegator().a(bxm2, gwm2);
                    gwm2.hLn = 3;
                    gwm2.UY = bvd.cVR;
                    this.gT.getMessageDelegator().d(gwm2);
                    return;
                }
                this.a((gin)bxm2);
                break;
            }
            case 17922: {
                gwm gwm3 = (gwm)bxm2;
                if (bl2) {
                    bxm bxm3;
                    this.hsE.jyL = false;
                    if (gwm3.hLn == 0) {
                        bxm3 = (hwb)this.gT.getMessageDelegator().a(17943, this.gT.getGUID(), gwm3.UY);
                        bxm3.jse = true;
                        this.gT.getMessageDelegator().w(bxm3);
                    }
                    bxm3 = (gwm)this.gT.getMessageDelegator().a(17922, this.gT.getGUID(), bxm2.cC());
                    this.gT.getMessageDelegator().a(bxm2, bxm3);
                    ((gwm)bxm3).hLn = 3;
                    ((gwm)bxm3).UY = this.hsE.GUID;
                    this.gT.getMessageDelegator().d(bxm3);
                    return;
                }
                this.a(gwm3);
                break;
            }
            case 17938: {
                if (bl2) {
                    ebz ebz2 = (ebz)this.gT.getMessageDelegator().a(17939, this.gT.getGUID(), bxm2.cC());
                    ebz2.cW = 1;
                    this.gT.getMessageDelegator().w(ebz2);
                    return;
                }
                this.a((fga)bxm2);
                break;
            }
            case 17939: {
                if (bl2) {
                    // empty if block
                }
                this.a((ebz)bxm2);
                break;
            }
            case 17931: {
                if (bl2) {
                    dkh.c(5, "SFPlayerPartyManager", "handlePartyMessage() SFPARTY_CLIENT_INVITATION_REQUEST_MESSAGE : Player is playing as a monster.");
                    ldk ldk2 = (ldk)this.gT.getMessageDelegator().a(17932, this.gT.getGUID(), bxm2.cC());
                    ldk2.cW = 1;
                    this.gT.getMessageDelegator().w(ldk2);
                    return;
                }
                this.a((fzr)bxm2);
                break;
            }
            case 17923: {
                if (bl2) {
                    SFGUID sFGUID = ((we)bxm2).UX;
                    this.k(12, sFGUID);
                    return;
                }
                this.a((we)bxm2);
                break;
            }
            case 17926: {
                if (bl2) {
                    assert (false) : "CAN NOT HAPPEN";
                    return;
                }
                this.a((cfe)bxm2);
                break;
            }
            case 17924: {
                if (bl2) {
                    assert (false) : "BIG PROBLEM MAMA";
                    return;
                }
                this.a((kwj)bxm2);
                break;
            }
            case 17930: {
                if (bl2) {
                    assert (false) : "This can not happen??";
                    return;
                }
                this.a((dgs)bxm2);
                break;
            }
            case 17949: {
                if (bl2) {
                    dkh.c(5, "SFPlayerPartyManager", "handlePartyMessage() SFPARTY_INVITE_MEMBER_BY_NAME_MESSAGE : Player is playing as a monster.");
                    return;
                }
                this.a((ixl)bxm2);
                break;
            }
            default: {
                return;
            }
        }
    }

    public boolean bfI() {
        return this.hsE.bfI();
    }

    public boolean hV(SFGUID sFGUID) {
        return this.hsE.hV(sFGUID);
    }

    public boolean hW(SFGUID sFGUID) {
        return this.hsF.containsKey(sFGUID);
    }

    public void bfJ() {
        if (!this.hsE.bfI()) {
            if (this.hsE.isLocked()) {
                this.hsE.jyI = true;
            }
            return;
        }
        foi foi2 = (foi)this.gT.getMessageDelegator().a(17927, this.gT.getGUID(), this.hsE.GUID);
        this.gT.getMessageDelegator().w(foi2);
        this.hsE.reset();
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 5639: {
                this.a((lh)sFMessageBase);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void a(lh lh2) {
        if (lh2.bu == -1) {
            return;
        }
        ixl ixl2 = (ixl)this.hsH.remove(lh2.bu);
        if (ixl2 == null) {
            return;
        }
        if (lh2.kT == null) {
            fsj fsj2 = new fsj((ixl2.FirstName.trim() + " " + ixl2.LastName.trim()).trim());
            this.gT.a(fsj2, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_PLAYER_NOT_FOUND);
            return;
        }
        fzr fzr2 = (fzr)this.gT.getMessageDelegator().a(17931, this.gT.getGUID(), this.gT.getGUID());
        fzr2.UX = this.gT.getGUID();
        fzr2.hbq = lh2.kT;
        this.a((bxm)fzr2);
    }

    private void a(fzr fzr2) {
        if (!this.hsE.bfI()) {
            ldk ldk2 = (ldk)this.gT.getMessageDelegator().a(17932, this.gT.getGUID(), fzr2.cC());
            ldk2.cW = 1;
            this.gT.getMessageDelegator().w(ldk2);
            return;
        }
        if (this.hsE.jyM.contains(fzr2.hbq)) {
            ldk ldk3 = (ldk)this.gT.getMessageDelegator().a(17932, this.gT.getGUID(), fzr2.cC());
            ldk3.cW = 4;
            this.gT.getMessageDelegator().w(ldk3);
            return;
        }
        int n2 = this.hsE.jyM.size();
        int n3 = this.hsE.eqK;
        int n4 = this.hsE.eqJ;
        if (n3 >= n4) {
            ldk ldk4 = (ldk)this.gT.getMessageDelegator().a(17932, this.gT.getGUID(), fzr2.cC());
            ldk4.cW = 2;
            this.gT.getMessageDelegator().w(ldk4);
            return;
        }
        if (n2 + n3 >= n4) {
            ldk ldk5 = (ldk)this.gT.getMessageDelegator().a(17932, this.gT.getGUID(), fzr2.cC());
            ldk5.cW = 3;
            this.gT.getMessageDelegator().w(ldk5);
            return;
        }
        this.hsE.jyM.add(fzr2.hbq);
        we we2 = (we)this.gT.getMessageDelegator().a(17923, this.gT.getGUID(), fzr2.hbq);
        we2.UX = fzr2.UX;
        we2.UY = this.hsE.GUID;
        we2.Ui = this.gT.us() + " " + this.gT.ut();
        we2.Uj = this.gT.uv();
        this.gT.getMessageDelegator().w(we2);
    }

    private void a(gin gin2) {
        if (!this.gT.bQJ()) {
            return;
        }
        SFGUID sFGUID = this.hsE.GUID;
        if (sFGUID != null) {
            gwm gwm2 = (gwm)this.gT.getMessageDelegator().a(17922, this.gT.getGUID(), gin2.cC());
            this.gT.getMessageDelegator().a(gin2, gwm2);
            gwm2.hLn = 2;
            gwm2.UY = sFGUID;
            this.gT.getMessageDelegator().d(gwm2);
            return;
        }
        if (this.hsE.isLocked()) {
            gwm gwm3 = (gwm)this.gT.getMessageDelegator().a(17922, this.gT.getGUID(), gin2.cC());
            this.gT.getMessageDelegator().a(gin2, gwm3);
            gwm3.hLn = 1;
            gwm3.UY = bvd.cVR;
            this.gT.getMessageDelegator().d(gwm3);
            return;
        }
        if (this.gT.IM()) {
            gwm gwm4 = (gwm)this.gT.getMessageDelegator().a(17922, this.gT.getGUID(), gin2.cC());
            this.gT.getMessageDelegator().a(gin2, gwm4);
            gwm4.hLn = 4;
            gwm4.UY = bvd.cVR;
            this.gT.getMessageDelegator().d(gwm4);
            return;
        }
        this.hsE.jyK = true;
        if (gin2.cC().equalsObjectSpace(this.gT.getGUID())) {
            this.hsE.jyL = true;
        }
        SFGUID sFGUID2 = bvd.i(bvd.cZe, this.gT.getGUID().getNodeID());
        gin2.l(this.gT.getGUID());
        gin2.hD(sFGUID2);
        gin2.dCC = this.gT.getGUID();
        gin2.gQ = this.gT.cD();
        gin2.kV = this.gT.us();
        gin2.kW = this.gT.ut();
        gin2.kS = this.gT.getAlignment();
        gin2.dCD = this.gT.uw();
        gin2.dCE = this.gT.uy();
        gin2.Uj = this.gT.uv();
        gin2.ano = this.gT.uD();
        this.gT.getMessageDelegator().w(gin2);
    }

    private void a(gwm gwm2) {
        if (gwm2.hLn == 0) {
            // empty if block
        }
        if (this.hsE.jyL) {
            this.hsE.jyL = false;
            this.gT.bQR().Kv().receiveMessage(gwm2);
        }
    }

    private void a(ixl ixl2) {
        if (ixl2.FirstName == null) {
            return;
        }
        if (ixl2.LastName == null) {
            return;
        }
        String string = (ixl2.FirstName.trim() + " " + ixl2.LastName.trim()).trim();
        if (!this.bfI()) {
            this.gT.a((fsj)null, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_NOT_A_MEMBER_IN_A_PARTY);
            return;
        }
        int n2 = this.jV++;
        this.hsH.put(n2, ixl2);
        if (hip.bqA()) {
            lh lh2 = (lh)this.gT.getMessageDelegator().a(5639, this.gT.getGUID(), this.gT.getGUID());
            lh2.bu = n2;
            lh2.kT = this.gT.kQ().equals(string) ? this.gT.getGUID() : null;
            this.receiveMessage(lh2);
            return;
        }
        this.y(n2, string);
    }

    private void a(we we2) {
        SFGUID sFGUID = we2.UX;
        int n2 = 0;
        if (!this.gT.bQJ()) {
            n2 = 2;
        } else if (this.gT.kU(sFGUID)) {
            n2 = 8;
        } else if (sFGUID.equals(this.gT.getGUID())) {
            n2 = 1;
        } else if (this.hsE.bfI()) {
            n2 = 7;
        } else if (this.hsE.isLocked()) {
            n2 = 11;
        }
        if (n2 > 0) {
            this.k(n2, sFGUID);
            return;
        }
        fsj fsj2 = new fsj(we2.Ui);
        fsj fsj3 = new fsj(we2.Uj);
        hbe[] hbeArray = new hbe[]{fsj3, fsj2};
        fuo fuo2 = new fuo();
        SFChatEntryConfig sFChatEntryConfig = fuo2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_INVITATION, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_INVITATION.ordinal());
        hbe hbe2 = null;
        hbe2 = sFChatEntryConfig == null ? fuo2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_INVITATION, -1, hbeArray) : fuo2.a(sFChatEntryConfig, hbeArray);
        double d2 = this.gT.getMessageDelegator().yx().TotalTime + 20.0;
        String[] stringArray = hnm.irr;
        String string = hbe2.h();
        SFGUID sFGUID2 = bvd.cXc;
        SFGUID sFGUID3 = bvd.f(bvd.cXc, this.gT.uD(), this.gT.getGUID().getObjectSpaceGUID());
        SFGUID sFGUID4 = this.gT.getMessageDelegator().DT();
        aws aws2 = new aws(sFGUID4, d2, string, stringArray);
        giv giv2 = (giv)this.gT.getMessageDelegator().a(18179, this.gT.getGUID(), sFGUID3);
        giv2.hpu = aws2;
        this.gT.getMessageDelegator().w(giv2);
        this.hsF.put(sFGUID4, new hir(sFGUID, we2.UY, fsj2.h()));
    }

    private void a(kwj kwj2) {
        int n2 = kwj2.eDT;
        if (!this.hsE.jyM.remove(kwj2.cC())) {
            return;
        }
        fsj fsj2 = new fsj(kwj2.Ui);
        switch (n2) {
            case 1: {
                this.gT.a((fsj)null, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_INVITED_YOURSELF);
                break;
            }
            case 2: {
                this.gT.a(fsj2, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_PLAYER_NOT_LOGGED_IN);
                break;
            }
            case 3: {
                this.gT.a(fsj2, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_DID_NOT_RESPOND);
                break;
            }
            case 4: {
                this.gT.a(fsj2, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_DECLINED_INVITATION);
                break;
            }
            case 5: {
                this.gT.a(fsj2, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_ACCEPTED_INVITATION);
                break;
            }
            case 6: {
                this.gT.a(fsj2, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_ADDED_IN_INGORE_LIST);
                break;
            }
            case 7: {
                this.gT.a(fsj2, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_TARGET_PLAYER_ALREADY_IN_A_PARTY);
                break;
            }
            case 8: {
                this.gT.a(fsj2, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_IN_INGORE_LIST);
                break;
            }
            case 9: {
                this.gT.a(fsj2, SFChatConstants$ChatNotificationType.NOTIFICATION_ACCEPTED_ANOTHER_INVITATION);
                break;
            }
            case 10: {
                this.gT.a((fsj)null, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_WAS_REMOVED);
                break;
            }
            case 11: {
                this.gT.a(fsj2, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_PLAYER_BECOMING_A_MEMBER);
                break;
            }
            case 12: {
                this.gT.a(fsj2, SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_PLAYER_CAN_NOT_BE_A_PARTY_MEMBER);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void a(cfe cfe2) {
        SFGUID sFGUID = (SFGUID)this.hsG.remove(cfe2.cC());
        if (sFGUID == null) {
            return;
        }
        switch (cfe2.cW) {
            case 1: {
                this.k(7, sFGUID);
                break;
            }
            case 3: {
                this.k(5, sFGUID);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void a(fga fga2) {
        SFGUID sFGUID = this.hsE.GUID;
        if (sFGUID == null) {
            ebz ebz2 = (ebz)this.gT.getMessageDelegator().a(17939, this.gT.getGUID(), fga2.cC());
            ebz2.cW = 1;
            this.gT.getMessageDelegator().w(ebz2);
            return;
        }
        if (this.hsE.isLocked()) {
            ebz ebz3 = (ebz)this.gT.getMessageDelegator().a(17939, this.gT.getGUID(), fga2.cC());
            ebz3.cW = 3;
            this.gT.getMessageDelegator().w(ebz3);
            return;
        }
        fga2.l(this.gT.getGUID());
        fga2.hD(sFGUID);
        fga2.Ui = this.gT.kQ();
        fga2.Uj = this.gT.uv();
        this.gT.getMessageDelegator().w(fga2);
    }

    private void a(ebz ebz2) {
        switch (ebz2.cW) {
            case 2: {
                this.hsE.reset();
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

    private void a(dgs dgs2) {
        if (this.hsE.GUID == null) {
            this.hsE.GUID = dgs2.UY;
            if (this.hsE.jyJ) {
                this.hsE.jyJ = false;
            } else if (this.hsE.jyK) {
                this.hsE.jyK = false;
            } else if (!this.gT.bQJ()) {
                // empty if block
            }
            if (!this.hsF.isEmpty()) {
                // empty if block
            }
        } else if (!this.hsE.GUID.equals(dgs2.UY)) {
            return;
        }
        this.hsE.eqK = dgs2.eqK;
        this.hsE.eqJ = dgs2.eqJ;
    }

    private void y(int n2, String string) {
        assert (n2 > 0);
        assert (string != null);
        lh lh2 = (lh)this.gT.getMessageDelegator().a(5639, this.gT.getGUID(), bvd.cWf);
        lh2.bu = n2;
        lh2.rH = string;
        this.gT.getMessageDelegator().w(lh2);
    }

    private void k(int n2, SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (n2 > 0);
        kwj kwj2 = (kwj)this.gT.getMessageDelegator().a(17924, this.gT.getGUID(), sFGUID);
        kwj2.eDT = n2;
        kwj2.Ui = this.gT.kQ();
        kwj2.Uj = this.gT.uv();
        kwj2.kNg = sFGUID;
        this.gT.getMessageDelegator().w(kwj2);
    }
}

