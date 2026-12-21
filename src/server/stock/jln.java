// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$Races;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.applicationmanager.SFPlayerApplicationCheckResult;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class jln
extends esw {
    private static final int jJQ = 0;
    private static final int flB = 1;
    private boolean jJR = false;
    private asd jM = null;
    private List jJS = kvs.Il(SFDarkfallConstants$Races.values().length - 1);
    private boolean mq = false;
    private boolean mr = false;
    private boolean jJT = false;
    private final Map jJU = kvs.cgz();

    public jln(asd asd2) {
        this.jM = asd2;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    public void bSg() {
        if (!this.isInitialized()) {
            assert (false);
            return;
        }
        this.bSh();
    }

    private void bSh() {
        String string = "SELECT AcceptMembers,AllowedRaces,AllowedAlignments FROM clan_info WHERE ClanGUID=" + this.jM.getGUID().getGUID() + " AND   WorldID=" + hip.bbb + " AND   GameID=" + hip.bba;
        this.f(string, 0, "Darkfall_Read");
    }

    private void i(hiu[] hiuArray) {
        if (hiuArray.length == 0) {
            dkh.c(5, this.getClass().getName(), "handleRestrictionsResponseMessage() No clan_info data for Clan " + this.jM);
            this.jJT = false;
            this.jJS.clear();
            this.mq = false;
            this.mr = false;
            this.jJR = true;
            this.jM.bz(true);
            return;
        }
        czn[] cznArray = hiuArray[0].bqM();
        if (cznArray == null || cznArray.length != 3 || cznArray[0] == null || cznArray[1] == null || cznArray[2] == null) {
            dkh.c(5, this.getClass().getName(), "handleRestrictionsResponseMessage() Fields " + cznArray);
            this.jM.bz(false);
            assert (false);
            return;
        }
        try {
            int n2;
            String[] stringArray;
            int n3 = Integer.parseInt(cznArray[0].toString());
            this.jJT = n3 != 2;
            this.jJS.clear();
            StringTokenizer stringTokenizer = new StringTokenizer(cznArray[1].toString(), ":");
            while (stringTokenizer.hasMoreTokens()) {
                stringArray = stringTokenizer.nextToken();
                n2 = Integer.parseInt((String)stringArray);
                boolean bl2 = igs.Cp(n2);
                if (!bl2) continue;
                this.jJS.add(n2);
            }
            stringArray = cznArray[2].toString().split(":");
            if (stringArray != null) {
                if (stringArray.length > 1) {
                    this.mq = true;
                    this.mr = true;
                } else {
                    n2 = Integer.parseInt(stringArray[0]);
                    this.mq = igs.pU(n2);
                    this.mr = !igs.pU(n2);
                }
            }
        }
        catch (NumberFormatException numberFormatException) {
            dkh.c(5, this.getClass().getName(), "handleRestrictionsResponseMessage() Format Exception Fields " + cznArray);
            this.jM.bz(false);
            assert (false);
            return;
        }
        this.jJR = true;
        this.jM.bz(true);
    }

    private void b(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        lps[] lpsArray = hsy2.bxa();
        assert (lpsArray != null);
        hiu[] hiuArray = hsy2.bxb();
        assert (hiuArray != null);
        int n2 = ekn2.getContext();
        switch (n2) {
            case 0: {
                this.i(hiuArray);
                break;
            }
            case 1: {
                this.a(hiuArray, hsy2.getErrorCode());
            }
        }
    }

    private void a(hn hn2) {
        SFGUID sFGUID = hn2.mo;
        bxt bxt2 = this.jM.bQ(sFGUID);
        if (bxt2 == null) {
            return;
        }
        if (bxt2.YP().ordinal() < SFClanAccessLevelType.getRequiredRankToChangeConfiguration().ordinal()) {
            return;
        }
        if (hn2.mp != null && hn2.mp.length > 0) {
            this.jJS.clear();
            for (int i2 = 0; i2 < hn2.mp.length; ++i2) {
                this.jJS.add(hn2.mp[i2]);
            }
        }
        this.mq = hn2.mq;
        this.mr = hn2.mr;
        this.jJT = hn2.ms;
        this.jJR = true;
        gi gi2 = (gi)this.MessageDelegator.a(13916, this.getGUID(), hn2.cC());
        this.MessageDelegator.a(hn2, gi2);
        gi2.kO = true;
        this.MessageDelegator.w(gi2);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.b((ekn)sFMiddlewareMessage);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 13915: {
                this.a((hn)sFMessageBase);
                break;
            }
            case 13919: {
                this.a((gmh)sFMessageBase);
                break;
            }
            case 13925: {
                this.a((fiw)sFMessageBase);
                break;
            }
            case 12812: {
                this.a((aem)sFMessageBase);
                break;
            }
            case 11034: {
                this.a((lpv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void f(String string, int n2, String string2) {
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw(string2);
        bck2.dx(string);
        bck2.setContext(n2);
        this.MessageDelegator.b(bck2);
    }

    private void a(gmh gmh2) {
        dpv dpv2 = (dpv)this.MessageDelegator.a(13920, this.getGUID(), gmh2.cC());
        this.MessageDelegator.a(gmh2, dpv2);
        SFPlayerApplicationCheckResult sFPlayerApplicationCheckResult = this.i(gmh2.kT, gmh2.dCD, gmh2.kS);
        if (sFPlayerApplicationCheckResult != SFPlayerApplicationCheckResult.PLAYER_CAN_APPLY) {
            switch (sFPlayerApplicationCheckResult) {
                case SYSTEM_NOT_READY: {
                    dkh.c(5, this.getClass().getName(), "checkIfPlayerCanApply() SYSTEM NOT READY!!! Configuration Loaded :" + this.jJR);
                    dpv2.cW = 10;
                    break;
                }
                case PLAYER_HAS_ANOTHER_ACTIVE_CHECK: {
                    dpv2.cW = 7;
                    break;
                }
                case CLAN_DOES_NOT_ACCEPT_APPLICATIONS: {
                    dpv2.cW = 8;
                    break;
                }
                case PLAYER_IS_BANNED: {
                    dpv2.cW = 6;
                    break;
                }
                case PLAYER_IN_KOS: {
                    dpv2.cW = 12;
                    break;
                }
                case PLAYER_RACE_NOT_ALLOWED: {
                    dpv2.cW = 3;
                    break;
                }
                case PLAYER_ALIGNMENT_TOO_LOW: {
                    dpv2.cW = 5;
                    break;
                }
                case PLAYER_ALIGNMENT_TOO_HIGH: {
                    dpv2.cW = 4;
                    break;
                }
                case PLAYER_ALREADY_A_MEMBER: {
                    dpv2.cW = 11;
                    break;
                }
                default: {
                    dkh.c(5, this.getClass().getName(), "handleClanApplicationRequestMessage() Unknown Result : " + sFPlayerApplicationCheckResult.name());
                    dpv2.cW = 10;
                    assert (false);
                    break;
                }
            }
            this.MessageDelegator.w(dpv2);
            return;
        }
        this.b(gmh2);
    }

    private void a(fiw fiw2) {
        eul eul2 = (eul)this.MessageDelegator.a(13926, this.jM.getGUID(), fiw2.cC());
        eul2.kT = fiw2.alV;
        this.MessageDelegator.a(fiw2, eul2);
        SFGUID sFGUID = fiw2.cT;
        bxt bxt2 = this.jM.bQ(sFGUID);
        if (bxt2 == null) {
            eul2.cW = SFPlayerApplicationCheckResult.SOURCE_PLAYER_NOT_A_MEMBER.ordinal();
            return;
        }
        if (!bxt2.YP().canHandleRecruits()) {
            eul2.cW = SFPlayerApplicationCheckResult.SOURCE_PLAYER_NOT_ENOUGH_RANK.ordinal();
            return;
        }
        SFPlayerApplicationCheckResult sFPlayerApplicationCheckResult = this.i(fiw2.alV, fiw2.geF, fiw2.frG);
        eul2.cW = sFPlayerApplicationCheckResult.ordinal();
        this.MessageDelegator.w(eul2);
    }

    private SFPlayerApplicationCheckResult i(SFGUID sFGUID, int n2, int n3) {
        boolean bl2;
        if (!this.jJR) {
            return SFPlayerApplicationCheckResult.SYSTEM_NOT_READY;
        }
        if (this.jJU.containsKey(sFGUID)) {
            return SFPlayerApplicationCheckResult.PLAYER_HAS_ANOTHER_ACTIVE_CHECK;
        }
        if (!this.jJT) {
            return SFPlayerApplicationCheckResult.CLAN_DOES_NOT_ACCEPT_APPLICATIONS;
        }
        if (this.jM.aS(sFGUID)) {
            return SFPlayerApplicationCheckResult.PLAYER_IS_BANNED;
        }
        if (this.jM.bN(sFGUID)) {
            return SFPlayerApplicationCheckResult.PLAYER_IN_KOS;
        }
        if (!this.jJS.contains(n2)) {
            return SFPlayerApplicationCheckResult.PLAYER_RACE_NOT_ALLOWED;
        }
        boolean bl3 = bl2 = n3 < 0;
        if (!this.mq && bl2) {
            return SFPlayerApplicationCheckResult.PLAYER_ALIGNMENT_TOO_LOW;
        }
        if (!this.mr && !bl2) {
            return SFPlayerApplicationCheckResult.PLAYER_ALIGNMENT_TOO_HIGH;
        }
        if (this.jM.bQ(sFGUID) != null) {
            return SFPlayerApplicationCheckResult.PLAYER_ALREADY_A_MEMBER;
        }
        return SFPlayerApplicationCheckResult.PLAYER_CAN_APPLY;
    }

    private void b(gmh gmh2) {
        gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), gmh2.kT);
        gmi2.jse = true;
        this.MessageDelegator.w(gmi2);
        this.jJU.put(gmh2.kT, gmh2);
    }

    private void a(aem aem2) {
        if (!this.jJU.containsKey(aem2.cC())) {
            dkh.c(5, this.getClass().getName(), "handleCharacterNamedPropertiesResponseMessage() There is not pending request for player " + aem2.cC());
            assert (false);
            return;
        }
        gmh gmh2 = (gmh)this.jJU.get(aem2.cC());
        if (aem2.nu() != null) {
            this.jJU.remove(aem2.cC());
            dkh.c(5, this.getClass().getName(), "handleCharacterNamedPropertiesResponseMessage() Player " + aem2.cC() + " is already a member in a clan.");
            dpv dpv2 = (dpv)this.MessageDelegator.a(13920, this.getGUID(), gmh2.cC());
            this.MessageDelegator.a(gmh2, dpv2);
            dpv2.cW = 11;
            this.MessageDelegator.w(dpv2);
            return;
        }
        String string = "Call insertPlayerApplication(" + hip.bba + "," + hip.bbb + "," + this.jM.getGUID().getGUID() + "," + aem2.cC().getObjectSpaceGUID() + ")";
        this.f(string, 1, "Darkfall");
    }

    private void a(hiu[] hiuArray, int n2) {
        if (n2 != 0) {
            dkh.c(5, this.getClass().getName(), "handleApplicationInsertResponse() Application Failed.Error Code [" + n2 + "]");
            assert (false);
            return;
        }
        if (hiuArray.length != 1 || hiuArray[0] == null || hiuArray[0].bqM() == null || hiuArray[0].bqM().length != 2) {
            dkh.c(5, this.getClass().getName(), "handleApplicationInsertResponse() Result Format Wrong [" + hiuArray[0].bqM() + "]");
            assert (false);
            return;
        }
        try {
            int n3 = Integer.parseInt(hiuArray[0].bqM()[0].toString());
            int n4 = Integer.parseInt(hiuArray[0].bqM()[1].toString());
            SFGUID sFGUID = bvd.jH(n4);
            gmh gmh2 = (gmh)this.jJU.get(sFGUID);
            if (gmh2 == null) {
                dkh.c(5, this.getClass().getName(), "handleApplicationInsertResponse() PSOGUID " + sFGUID + " Not In Request List.");
                assert (false);
                return;
            }
            dpv dpv2 = (dpv)this.MessageDelegator.a(13920, this.getGUID(), gmh2.cC());
            this.MessageDelegator.a(gmh2, dpv2);
            dpv2.cW = n3 == 1 ? 9 : 2;
            this.MessageDelegator.w(dpv2);
            this.jJU.remove(sFGUID);
            return;
        }
        catch (NumberFormatException numberFormatException) {
            dkh.c(5, this.getClass().getName(), "handleApplicationInsertResponse() Result Number Format Exceptions [" + hiuArray[0].bqM() + "]");
            assert (false);
            return;
        }
    }

    private void a(lpv lpv2) {
        if (lpv2.cpb() != 12811) {
            dkh.c(5, this.getClass().getName(), "handleSystemMessageSendErrorMessage() Wrong MessageTag!!!");
            assert (false);
            return;
        }
        gmh gmh2 = (gmh)this.jJU.remove(lpv2.lqR);
        if (gmh2 == null) {
            dkh.c(5, this.getClass().getName(), "handleSystemMessageSendErrorMessage() There is no entry for player " + lpv2.lqR);
            assert (false);
            return;
        }
        dpv dpv2 = (dpv)this.MessageDelegator.a(13920, this.getGUID(), gmh2.cC());
        this.MessageDelegator.a(gmh2, dpv2);
        dpv2.cW = 10;
        this.MessageDelegator.w(dpv2);
    }

    public void ee() {
    }
}

