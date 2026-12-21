// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$Races;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.framework.object.clan.applicationmanager.SFPlayerApplicationCheckResult;
import spenefett.gamelogic.framework.warpgate.clan.SFWarpGateClanManager$ClanRequestType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class boa
extends cgf {
    private static final int lkw = 0;
    private static final int lkx = 1;
    private static final int lky = 2;
    private static final int cjvz = 3;
    private boolean lkz = false;
    private bnl lje = null;
    private List lla = ner.dwb(SFDarkfallConstants$Races.values().length - 1);
    private boolean llb = false;
    private boolean llc = false;
    private boolean lld = false;
    private boolean cmxa = false;
    private final List cmxb = ner.rzj();
    private int cmxc = 0;
    private final Map lle = ner.rzk();

    public boa(bnl bnl2) {
        this.lje = bnl2;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    public void ckp() {
        if (!this.isInitialized()) {
            assert (false);
            return;
        }
        this.ehi();
    }

    private void ehi() {
        String string = "SELECT AcceptMembers,AllowedRaces,AllowedAlignments FROM clan_info WHERE ClanGUID=" + this.lje.getGUID().getGUID() + " AND   WorldID=" + SFDarkfallConfig.abkx + " AND   GameID=" + SFDarkfallConfig.abkw;
        this.aac(string, 0, "Darkfall_Read");
    }

    private void aaa(nop[] nopArray) {
        if (nopArray.length == 0) {
            nhv.aav(5, this.getClass().getName(), "handleRestrictionsResponseMessage() No clan_info data for Clan " + String.valueOf(this.lje));
            this.lld = false;
            this.lla.clear();
            this.llb = false;
            this.llc = false;
            this.lkz = true;
            this.lje.aib(true);
            return;
        }
        noj[] nojArray = nopArray[0].sqn();
        if (nojArray == null || nojArray.length != 3 || nojArray[0] == null || nojArray[1] == null || nojArray[2] == null) {
            nhv.aav(5, this.getClass().getName(), "handleRestrictionsResponseMessage() Fields " + String.valueOf(nojArray));
            this.lje.aib(false);
            assert (false);
            return;
        }
        try {
            int n = Integer.parseInt(nojArray[0].toString());
            this.lld = n != 2;
            this.lla.clear();
            StringTokenizer stringTokenizer = new StringTokenizer(nojArray[1].toString(), ":");
            while (stringTokenizer.hasMoreTokens()) {
                String string = stringTokenizer.nextToken();
                int n2 = Integer.parseInt(string);
                boolean bl = SFDarkfallConstants.aak(n2);
                if (!bl) continue;
                this.lla.add(n2);
            }
            this.cfp(nojArray[2].toString());
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, this.getClass().getName(), "handleRestrictionsResponseMessage() Format Exception Fields " + String.valueOf(nojArray));
            this.lje.aib(false);
            assert (false);
            return;
        }
        this.lkz = true;
        this.lje.aib(true);
    }

    private void cfp(String string) {
        if (string == null) {
            return;
        }
        String[] stringArray = string.split(":");
        if (stringArray == null) {
            return;
        }
        if (stringArray.length > 1) {
            this.llb = true;
            this.llc = true;
            this.cmxa = true;
            return;
        }
        int n = Integer.parseInt(stringArray[0]);
        this.llb = SFDarkfallConstants.aan(n);
        this.llc = !SFDarkfallConstants.aan(n);
        this.cmxa = true;
    }

    private void vvm() {
        String string = "SELECT AllowedAlignments FROM clan_info WHERE ClanGUID=" + this.lje.getGUID().getGUID() + " AND   WorldID=" + SFDarkfallConfig.abkx + " AND   GameID=" + SFDarkfallConfig.abkw;
        ++this.cmxc;
        this.aac(string, 3, "Darkfall_Read");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void aaj(nop[] nopArray) {
        try {
            this.aak(nopArray);
        }
        finally {
            if (this.cmxc > 0) {
                --this.cmxc;
            }
            if (this.cmxa || this.cmxc == 0) {
                ArrayList arrayList = ner.rzj();
                arrayList.addAll(this.cmxb);
                this.cmxb.clear();
                for (ezm ezm2 : arrayList) {
                    this.aab(ezm2);
                }
            }
        }
    }

    private void aab(ezm ezm2) {
        ezn ezn2 = (ezn)this.MessageDelegator.aap(13916, this.getGUID(), ezm2.aej());
        this.MessageDelegator.aab(ezm2, ezn2);
        ezn2.agmt = true;
        this.MessageDelegator.abd(ezn2);
    }

    private void aak(nop[] nopArray) {
        if (nopArray == null || nopArray.length == 0) {
            nhv.aav(5, this.getClass().getName(), "handleAlignmentsResponseMessage() No clan_info data for Clan " + String.valueOf(this.lje));
            return;
        }
        noj[] nojArray = nopArray[0].sqn();
        if (nojArray == null || nojArray.length != 1 || nojArray[0] == null) {
            nhv.aav(5, this.getClass().getName(), "handleAlignmentsResponseMessage() Fields " + String.valueOf(nojArray));
            return;
        }
        try {
            this.cfp(nojArray[0].toString());
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, this.getClass().getName(), "handleAlignmentsResponseMessage() Format Exception Fields " + String.valueOf(nojArray));
        }
    }

    private void aax(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        assert (nohArray != null);
        nop[] nopArray = noo2.sql();
        assert (nopArray != null);
        int n = man2.qqw();
        switch (n) {
            case 0: {
                this.aaa(nopArray);
                break;
            }
            case 1: {
                this.aaa(nopArray, noo2.lrj());
                break;
            }
            case 2: {
                break;
            }
            case 3: {
                this.aaj(nopArray);
            }
        }
    }

    private void aaa(fcr fcr2) {
        fcs fcs2 = (fcs)this.MessageDelegator.aap(13950, this.GUID, fcr2.aej());
        fcs2.clt(fcr2.getRequestType());
        int[] nArray = new int[]{1};
        if (this.llb && this.llc) {
            nArray = new int[]{1, -1};
        } else if (this.llb) {
            nArray = new int[]{-1};
        }
        fcs2.abv(nArray);
        int[] nArray2 = new int[this.lla.size()];
        for (int i = 0; i < this.lla.size(); ++i) {
            nArray2[i] = (Integer)this.lla.get(i);
        }
        fcs2.abw(nArray2);
        fcs2.clu(this.lld ? 1 : 2);
        this.MessageDelegator.abd(fcs2);
    }

    private void aaa(ezm ezm2) {
        Object object;
        int n;
        SFGUID sFGUID = ezm2.agms;
        boolean bl = !this.lkz;
        bnv bnv2 = this.lje.aks(sFGUID);
        if (bnv2 == null) {
            return;
        }
        if (!bnv2.ayk().contains((Object)SFClanRole.PERSONNEL_MANAGER)) {
            return;
        }
        if (ezm2.qxs != null && ezm2.qxs.length > 0) {
            if (!bl && this.isLawful()) {
                SFRaceAlliance sFRaceAlliance = this.bbc();
                if (sFRaceAlliance == SFRaceAlliance.UNKNOWN) {
                    sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromRaceType(bnv2.axu());
                }
                if (sFRaceAlliance == SFRaceAlliance.UNKNOWN) {
                    sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromRaceType(ezm2.qxs[0]);
                }
                for (int i = 0; i < ezm2.qxs.length; ++i) {
                    if (sFRaceAlliance.containsRaceType(ezm2.qxs[i])) continue;
                    nhv.acz(this.getClass().getName(), "handleClanConfigurationUpdateMessage(): Attempted to set invalid allowed races for lawful clan " + this.lje.awc());
                    return;
                }
            }
            for (n = 0; n < ezm2.qxs.length; ++n) {
                if (SFDarkfallConstants.aak(ezm2.qxs[n])) continue;
                nhv.acz(this.getClass().getName(), "handleClanConfigurationUpdateMessage(): Attempted to set an invalid race for clan " + this.lje.awc());
                return;
            }
            this.lla.clear();
            for (n = 0; n < ezm2.qxs.length; ++n) {
                this.lla.add(ezm2.qxs[n]);
            }
        }
        this.lld = ezm2.aboj;
        this.lkz = true;
        int n2 = n = !this.cmxa ? 1 : 0;
        if (n != 0 || !this.cmxb.isEmpty()) {
            this.cmxb.add(ezm2);
        } else {
            this.aab(ezm2);
        }
        String string = this.lld ? String.valueOf(1) : String.valueOf(2);
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < this.lla.size(); ++i) {
            stringBuilder.append(this.lla.get(i));
            if (i == this.lla.size() - 1) break;
            stringBuilder.append(":");
        }
        String string2 = "'" + stringBuilder.toString() + "'";
        Object object2 = object = this.lla.isEmpty() ? "" : ",AllowedRaces=" + string2;
        if (this.lla.isEmpty()) {
            nhv.aav(3, this.getClass().getName(), "handleClanConfigurationUpdateMessage() Clan " + this.lje.awc() + " has no permitted races; leaving stored AllowedRaces untouched.");
        }
        String string3 = "Update clan_info Set AcceptMembers=" + string + (String)object + " Where WorldID=" + SFDarkfallConfig.abkx + " And GameID=" + SFDarkfallConfig.abkw + " And ClanGUID=" + this.lje.getGUID().getGUID();
        this.aac(string3, 2, "Darkfall_Read");
        if (n != 0) {
            this.vvm();
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aax((man)sFMiddlewareMessage);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 13949: {
                fcr fcr2 = (fcr)sFMessageBase;
                if (fcr2.getRequestType() != SFWarpGateClanManager$ClanRequestType.ClanConfiguration.ordinal()) break;
                this.aaa(fcr2);
                break;
            }
            case 13915: {
                this.aaa((ezm)sFMessageBase);
                break;
            }
            case 13919: {
                this.aaa((eym)sFMessageBase);
                break;
            }
            case 13925: {
                this.aaa((ezf)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            case 11034: {
                this.aac((gxy)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aac(String string, int n, String string2) {
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg(string2);
        mam2.blh(string);
        mam2.dmf(n);
        this.MessageDelegator.aab(mam2);
    }

    private void aaa(eym eym2) {
        eyn eyn2 = (eyn)this.MessageDelegator.aap(13920, this.getGUID(), eym2.aej());
        this.MessageDelegator.aab(eym2, eyn2);
        SFPlayerApplicationCheckResult sFPlayerApplicationCheckResult = this.aaa(eym2.dbz, eym2.pye, eym2.lgd);
        if (sFPlayerApplicationCheckResult != SFPlayerApplicationCheckResult.PLAYER_CAN_APPLY) {
            switch (sFPlayerApplicationCheckResult) {
                case SYSTEM_NOT_READY: {
                    nhv.aav(5, this.getClass().getName(), "checkIfPlayerCanApply() SYSTEM NOT READY!!! Configuration Loaded :" + this.lkz);
                    eyn2.agn = 10;
                    break;
                }
                case PLAYER_HAS_ANOTHER_ACTIVE_CHECK: {
                    eyn2.agn = 7;
                    break;
                }
                case CLAN_DOES_NOT_ACCEPT_APPLICATIONS: {
                    eyn2.agn = 8;
                    break;
                }
                case PLAYER_IS_BANNED: {
                    eyn2.agn = 6;
                    break;
                }
                case PLAYER_IN_KOS: {
                    eyn2.agn = 12;
                    break;
                }
                case PLAYER_RACE_NOT_ALLOWED: {
                    eyn2.agn = 3;
                    break;
                }
                case PLAYER_ALIGNMENT_TOO_LOW: {
                    eyn2.agn = 5;
                    break;
                }
                case PLAYER_ALIGNMENT_TOO_HIGH: {
                    eyn2.agn = 4;
                    break;
                }
                case PLAYER_ALREADY_A_MEMBER: {
                    eyn2.agn = 11;
                    break;
                }
                default: {
                    nhv.aav(5, this.getClass().getName(), "handleClanApplicationRequestMessage() Unknown Result : " + sFPlayerApplicationCheckResult.name());
                    eyn2.agn = 10;
                    assert (false);
                    break;
                }
            }
            this.MessageDelegator.abd(eyn2);
            return;
        }
        this.aab(eym2);
    }

    private void aaa(ezf ezf2) {
        ezg ezg2 = (ezg)this.MessageDelegator.aap(13926, this.lje.getGUID(), ezf2.aej());
        ezg2.dbz = ezf2.nsy;
        this.MessageDelegator.aab(ezf2, ezg2);
        SFGUID sFGUID = ezf2.stv;
        bnv bnv2 = this.lje.aks(sFGUID);
        if (bnv2 == null) {
            ezg2.agn = SFPlayerApplicationCheckResult.SOURCE_PLAYER_NOT_A_MEMBER.ordinal();
            return;
        }
        if (!bnv2.ayk().contains((Object)SFClanRole.PERSONNEL_MANAGER)) {
            ezg2.agn = SFPlayerApplicationCheckResult.SOURCE_PLAYER_NOT_ENOUGH_RANK.ordinal();
            return;
        }
        SFPlayerApplicationCheckResult sFPlayerApplicationCheckResult = this.aaa(ezf2.nsy, ezf2.agmk, ezf2.cgvk);
        ezg2.agn = sFPlayerApplicationCheckResult.ordinal();
        this.MessageDelegator.abd(ezg2);
    }

    private SFPlayerApplicationCheckResult aaa(SFGUID sFGUID, int n, int n2) {
        boolean bl;
        if (!this.lkz) {
            return SFPlayerApplicationCheckResult.SYSTEM_NOT_READY;
        }
        if (this.lle.containsKey(sFGUID)) {
            return SFPlayerApplicationCheckResult.PLAYER_HAS_ANOTHER_ACTIVE_CHECK;
        }
        if (!this.lld) {
            return SFPlayerApplicationCheckResult.CLAN_DOES_NOT_ACCEPT_APPLICATIONS;
        }
        if (this.lje.ako(sFGUID)) {
            return SFPlayerApplicationCheckResult.PLAYER_IS_BANNED;
        }
        if (this.lje.akp(sFGUID)) {
            return SFPlayerApplicationCheckResult.PLAYER_IN_KOS;
        }
        if (!this.lla.contains(n)) {
            return SFPlayerApplicationCheckResult.PLAYER_RACE_NOT_ALLOWED;
        }
        boolean bl2 = bl = !SFDarkfallAlignmentRules.eka(n2);
        if (!this.llb && bl) {
            return SFPlayerApplicationCheckResult.PLAYER_ALIGNMENT_TOO_LOW;
        }
        if (!this.llc && !bl) {
            return SFPlayerApplicationCheckResult.PLAYER_ALIGNMENT_TOO_HIGH;
        }
        if (this.lje.aks(sFGUID) != null) {
            return SFPlayerApplicationCheckResult.PLAYER_ALREADY_A_MEMBER;
        }
        return SFPlayerApplicationCheckResult.PLAYER_CAN_APPLY;
    }

    private void aab(eym eym2) {
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), eym2.dbz);
        ery2.acom = true;
        this.MessageDelegator.abd(ery2);
        this.lle.put(eym2.dbz, eym2);
    }

    private void aaa(erz erz2) {
        if (!this.lle.containsKey(erz2.aej())) {
            nhv.aav(5, this.getClass().getName(), "handleCharacterNamedPropertiesResponseMessage() There is not pending request for player " + String.valueOf(erz2.aej()));
            assert (false);
            return;
        }
        eym eym2 = (eym)this.lle.get(erz2.aej());
        if (erz2.auz() != null) {
            this.lle.remove(erz2.aej());
            nhv.aav(5, this.getClass().getName(), "handleCharacterNamedPropertiesResponseMessage() Player " + String.valueOf(erz2.aej()) + " is already a member in a clan.");
            eyn eyn2 = (eyn)this.MessageDelegator.aap(13920, this.getGUID(), eym2.aej());
            this.MessageDelegator.aab(eym2, eyn2);
            eyn2.agn = 11;
            this.MessageDelegator.abd(eyn2);
            return;
        }
        String string = "Call insertPlayerApplication(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.lje.getGUID().getGUID() + "," + erz2.aej().getObjectSpaceGUID() + ")";
        this.aac(string, 1, "Darkfall");
    }

    private void aaa(nop[] nopArray, int n) {
        if (n != 0) {
            nhv.aav(5, this.getClass().getName(), "handleApplicationInsertResponse() Application Failed.Error Code [" + n + "]");
            assert (false);
            return;
        }
        if (nopArray.length != 1 || nopArray[0] == null || nopArray[0].sqn() == null || nopArray[0].sqn().length != 2) {
            nhv.aav(5, this.getClass().getName(), "handleApplicationInsertResponse() Result Format Wrong [" + String.valueOf(nopArray[0].sqn()) + "]");
            assert (false);
            return;
        }
        try {
            int n2 = Integer.parseInt(nopArray[0].sqn()[0].toString());
            int n3 = Integer.parseInt(nopArray[0].sqn()[1].toString());
            SFGUID sFGUID = net.dwn(n3);
            eym eym2 = (eym)this.lle.get(sFGUID);
            if (eym2 == null) {
                nhv.aav(5, this.getClass().getName(), "handleApplicationInsertResponse() PSOGUID " + String.valueOf(sFGUID) + " Not In Request List.");
                assert (false);
                return;
            }
            eyn eyn2 = (eyn)this.MessageDelegator.aap(13920, this.getGUID(), eym2.aej());
            this.MessageDelegator.aab(eym2, eyn2);
            eyn2.agn = n2 == 1 ? 9 : 2;
            this.MessageDelegator.abd(eyn2);
            this.lle.remove(sFGUID);
            return;
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, this.getClass().getName(), "handleApplicationInsertResponse() Result Number Format Exceptions [" + String.valueOf(nopArray[0].sqn()) + "]");
            assert (false);
            return;
        }
    }

    private void aac(gxy gxy2) {
        if (gxy2.lpc() != 12812) {
            nhv.aav(5, this.getClass().getName(), "handleSystemMessageSendErrorMessage() Wrong MessageTag!!!");
            assert (false);
            return;
        }
        eym eym2 = (eym)this.lle.remove(gxy2.akcl);
        if (eym2 == null) {
            nhv.aav(5, this.getClass().getName(), "handleSystemMessageSendErrorMessage() There is no entry for player " + String.valueOf(gxy2.akcl));
            assert (false);
            return;
        }
        eyn eyn2 = (eyn)this.MessageDelegator.aap(13920, this.getGUID(), eym2.aej());
        this.MessageDelegator.aab(eym2, eyn2);
        eyn2.agn = 10;
        this.MessageDelegator.abd(eyn2);
    }

    public void ehj() {
    }

    public boolean isLawful() {
        return this.llc;
    }

    public SFRaceAlliance bbc() {
        if (!this.isLawful()) {
            return SFRaceAlliance.UNKNOWN;
        }
        if (this.lla.isEmpty()) {
            return SFRaceAlliance.UNKNOWN;
        }
        return SFRaceAlliance.getRaceAllianceFromRaceType((Integer)this.lla.get(0));
    }

    public int[] ehk() {
        int[] nArray = new int[this.lla.size()];
        for (int i = 0; i < this.lla.size(); ++i) {
            nArray[i] = (Integer)this.lla.get(i);
        }
        return nArray;
    }

    public boolean enr(int n) {
        return this.lla.contains(n);
    }
}

