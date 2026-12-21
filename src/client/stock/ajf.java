// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class ajf
extends cgf {
    private final aiq ech;
    private static final int eci = 1;
    private static final int ecj = 2;
    private static final int eck = 4;
    private static final int ecl = 8;
    private static final int ecm = 0;
    private final String ecn = "player_friend_list";
    private final String eco = "player_friend_requests";
    private final List ecp = ner.rzj();
    private final List ecq = ner.rzj();
    private final Map ecr = ner.rzk();
    private final Map ecs = ner.rzk();
    private final Map ect = ner.rzk();
    private final Map ecu = ner.rzk();
    private final Map ecv = ner.rzk();
    private final Map ecw = ner.rzk();
    private final Map ecx = ner.rzk();
    private final Map ecy = ner.rzk();
    private final Map ecz = ner.rzk();
    private final Map eda = ner.rzk();
    private final Map edb = ner.rzk();
    private final Map edc = ner.rzk();
    private final Map edd = ner.rzk();
    private final Map ede = ner.rzk();
    private int edf = 0;
    private int edg = 0;
    private boolean edh = true;
    private boolean edi = false;
    private int dah = 8;

    public ajf(aiq aiq2) {
        this.ech = aiq2;
    }

    public void ado(boolean bl) {
        this.edi = bl;
        this.edh = true;
        if (this.edi) {
            List list = this.ech.azu();
            if (list != null && !list.isEmpty()) {
                for (SFGUID sFGUID : list) {
                    this.ecp.add(sFGUID.getObjectSpaceGUID());
                }
            }
            this.bdi();
            return;
        }
        this.ahg(1);
        this.ecs.clear();
        this.ect.clear();
        this.ecp.clear();
        this.ecq.clear();
        this.edf = 0;
        this.edg = 0;
        this.edh = true;
    }

    private void bdi() {
        int n = this.ech.getGUID().getObjectSpaceGUID();
        String string = "Select Count(CharacterID) As OtherPendingRequests From player_friend_requests Where GameID=" + SFDarkfallConfig.abkw + " And   WorldID=" + SFDarkfallConfig.abkx + " And   CharacterID=" + n + " Union Select Count(SenderCharacterID) As PlayerPendingRequests From player_friend_requests Where GameID=" + SFDarkfallConfig.abkw + " And   WorldID=" + SFDarkfallConfig.abkx + " And   SenderCharacterID=" + n;
        this.aaa(string, 2, "Darkfall_Read");
        String string2 = "Select  FriendCharacterID  From  player_friend_list Where CharacterID =   " + n + " And   GameID      =   " + SFDarkfallConfig.abkw + " And   WorldID     =   " + SFDarkfallConfig.abkx + " And FriendCharacterID In (Select CharacterID From login_characters Where GameID = " + SFDarkfallConfig.abkw + " And WorldID = " + SFDarkfallConfig.abkx + " And Enabled <> 2)";
        this.aaa(string2, 1, "Darkfall_Read");
    }

    private void aaa(String string, int n, String string2) {
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg(string2);
        mam2.dmf(n);
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    private void aal(man man2) {
        noo noo2 = man2.qrc();
        if (noo2 == null) {
            nhv.aav(5, "SFPlayerSocialServerManager handleFriendsRequestsResponse() ", "SQL Result NULL");
            assert (false);
            return;
        }
        nop[] nopArray = noo2.sql();
        if (nopArray == null || nopArray.length != 2) {
            return;
        }
        noj[] nojArray = nopArray[0].sqn();
        if (nojArray == null || nojArray.length != 1) {
            return;
        }
        noj[] nojArray2 = nopArray[1].sqn();
        if (nojArray2 == null || nojArray2.length != 1) {
            return;
        }
        try {
            this.edg = Integer.parseInt(nojArray[0].toString());
            this.edf = Integer.parseInt(nojArray2[0].toString());
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFPlayerSocialServerManager handleFriendsRequestsResponse() Other :", nojArray[0].toString() + "  Source: " + nojArray2[0].toString());
        }
    }

    private void aam(man man2) {
        int n = man2.qqw();
        noo noo2 = man2.qrc();
        if (noo2 == null) {
            nhv.aav(5, "SFPlayerSocialServerManager handleInsertFriendRequestResponse() ", "Query failed. Result NULL. Context :" + n);
            assert (false);
            return;
        }
        int n2 = man2.qrc().lrj();
        if (n2 != 0) {
            nhv.aav(5, "SFPlayerSocialServerManager handleInsertFriendRequestResponse() ", "Query failed. Error Code :" + n2 + " Context :" + n);
            assert (false);
            return;
        }
        nop[] nopArray = noo2.sql();
        if (nopArray == null || nopArray.length == 0) {
            assert (false);
            return;
        }
        noj[] nojArray = nopArray[0].sqn();
        if (nojArray == null || nojArray.length != 1) {
            assert (false);
            return;
        }
        int n3 = -1;
        String string = nojArray[0].toString();
        try {
            n3 = Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFPlayerSocialServerManager handleInsertFriendRequestResponse() field :", nojArray[0].toString());
        }
        if (!this.ahf(n3)) {
            nhv.aav(5, "SFPlayerSocialServerManager handleInsertFriendRequestResponse()", " Unknown return code :" + n3);
            assert (false);
            return;
        }
        nhz nhz2 = (nhz)this.ecu.remove(n);
        if (nhz2 == null || nhz2.getFirst() == null || nhz2.shb() == null) {
            return;
        }
        ere ere2 = (ere)nhz2.getFirst();
        String string2 = ere2.FirstName + " " + ere2.LastName;
        switch (n3) {
            case 100: {
                this.ech.aaa(string2, SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_FRIEND_REQUEST_ALREADY_PENDING);
                break;
            }
            case 200: {
                this.ech.aaa(string2, SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_FRIEND_REQUEST_SUCCESS);
                break;
            }
            case 500: {
                this.ech.aaa(string2, SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_FRIEND_REQUEST_ALREADY_FRIENDS);
                break;
            }
            case 600: {
                this.ech.aaa(string2, SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_FRIEND_REQUEST_ALREADY_PENDING_FROM_TARGET);
                break;
            }
            case 700: {
                this.ech.aaa(string2, SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_FRIEND_REQUEST_TARGET_IN_IGNORE_LIST);
                break;
            }
            case 300: {
                SFGUID sFGUID = (SFGUID)nhz2.shb();
                SFGUID sFGUID2 = this.ech.getGUID();
                erl erl2 = (erl)this.MessageDelegator.aap(12833, this.GUID, sFGUID);
                erl2.cjk(3);
                erl2.akn(this.ech.awb());
                erl2.avt(sFGUID2);
                this.MessageDelegator.abd(erl2);
                this.ech.aaa(string2, SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_FRIEND_REQUEST_SUCCESS);
                erl erl3 = (erl)this.MessageDelegator.aap(12833, this.GUID, sFGUID2);
                erl3.cjk(2);
                erl3.akn(string2);
                erl3.avt(sFGUID2);
                this.MessageDelegator.abd(erl3);
                break;
            }
        }
    }

    private boolean ahf(int n) {
        switch (n) {
            case 100: 
            case 200: 
            case 300: 
            case 400: 
            case 500: 
            case 600: 
            case 700: {
                return true;
            }
        }
        return false;
    }

    private void aan(man man2) {
        noo noo2 = man2.qrc();
        if (noo2 == null) {
            nhv.aav(5, "SFPlayerSocialServerManager handleFriendsListQueryResponse() ", "SQL Result NULL");
            assert (false);
            this.bdk();
            return;
        }
        nop[] nopArray = noo2.sql();
        if (nopArray == null || nopArray.length == 0) {
            this.bdk();
            return;
        }
        noh[] nohArray = noo2.sqk();
        if (nohArray == null || nohArray.length == 0) {
            this.bdk();
            return;
        }
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            if (nohArray.length != nojArray.length) {
                assert (false);
                this.bdk();
                return;
            }
            for (int j = 0; j < nojArray.length; ++j) {
                try {
                    switch (j) {
                        case 0: {
                            int n = Integer.parseInt(nojArray[j].toString());
                            this.ecp.add(n);
                            break;
                        }
                    }
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    nhv.aav(5, "SFPlayerSocialServerManager handleFriendsListQueryResponse() CharacterID :", nohArray[j].getName() + "  Value: " + nojArray[j].toString());
                }
            }
        }
        this.bdk();
    }

    private void aaa(erz erz2) {
        int n = erz2.hqo();
        boolean bl = this.ecp.remove((Object)n);
        if (!bl) {
            nhv.aav(5, "SFPlayerSocialServerManager handleFriendsListQueryResponse() ", "There is no entry for Tag :" + n);
            Iterator iterator = this.ecp.iterator();
            while (iterator.hasNext()) {
                int n2 = (Integer)iterator.next();
                nhv.aav(5, "SFPlayerSocialServerManager handleFriendsListQueryResponse() ", "Stored CharacterID :" + n2);
            }
            assert (false);
            this.edh = false;
            return;
        }
        this.ecq.add(erz2);
        if (!this.ecp.isEmpty()) {
            return;
        }
        this.bdj();
    }

    private void bdj() {
        if (this.edh) {
            erv erv22;
            SFGUID[] sFGUIDArray = new SFGUID[this.ecq.size()];
            String[] stringArray = new String[this.ecq.size()];
            boolean[] blArray = new boolean[this.ecq.size()];
            boolean[] blArray2 = new boolean[this.ecq.size()];
            int n = 0;
            for (erv erv22 : this.ecq) {
                sFGUIDArray[n] = erv22.aej();
                stringArray[n] = ((erz)erv22).avw() + " " + ((erz)erv22).avy();
                blArray[n] = ((erz)erv22).bla();
                boolean bl = blArray2[n] = !this.ech.ado(erv22.aej());
                if (this.ech.ado(erv22.aej())) {
                    this.ecr.put(erv22.aej(), ((erz)erv22).avw() + " " + ((erz)erv22).avy());
                } else if (((erz)erv22).bla()) {
                    this.ecs.put(erv22.aej(), erv22);
                    erl erl2 = (erl)this.MessageDelegator.aap(12833, this.getGUID(), erv22.aej());
                    erl2.cjk(0);
                    erl2.akn(this.ech.avw() + " " + this.ech.avy());
                    erl2.avt(this.ech.getGUID());
                    erl2.acom = true;
                    this.MessageDelegator.abd(erl2);
                } else {
                    this.ect.put(erv22.aej(), erv22);
                }
                ++n;
            }
            SFGUID sFGUID = new SFGUID(this.ech.axt(), net.bpex.getObjectSpaceGUID(), net.bpex.getObjectGUID());
            erv22 = (erh)this.MessageDelegator.aap(12834, this.getGUID(), sFGUID);
            ((erh)erv22).acom = true;
            ((erh)erv22).aaw(stringArray);
            ((erh)erv22).aam(sFGUIDArray);
            ((erh)erv22).aah(blArray);
            ((erh)erv22).aai(blArray2);
            ((erh)erv22).cjj(this.edg);
            ((erh)erv22).cji(this.edf);
            this.MessageDelegator.abd(erv22);
            this.edh = false;
        } else {
            for (erz erz2 : this.ecq) {
                SFGUID sFGUID = erz2.aej();
                String string = erz2.avw() + " " + erz2.avy();
                int n = erz2.bla() ? 0 : 1;
                this.aaa(sFGUID, string, n, false);
                if (erz2.bla()) {
                    this.ecs.put(sFGUID, erz2);
                    continue;
                }
                this.ect.put(sFGUID, erz2);
            }
        }
        this.ecq.clear();
    }

    private void aaa(ere ere2) {
        if (ere2 == null) {
            return;
        }
        if (ere2.FirstName != null && ere2.FirstName.startsWith("$ACT$")) {
            this.aab(ere2);
            return;
        }
        if (ere2.FirstName == null || ere2.FirstName.isEmpty()) {
            return;
        }
        if (ere2.LastName == null || ere2.LastName.isEmpty()) {
            return;
        }
        String string = (ere2.FirstName.trim() + " " + ere2.LastName.trim()).trim();
        int n = this.dah++;
        this.ecu.put(n, new nhz(ere2, null));
        this.aad(n, string);
    }

    private void aab(ere ere2) {
        int n;
        String string = ere2.FirstName;
        String[] stringArray = string.split("\\$", -1);
        if (stringArray.length < 4) {
            nhv.aav(5, "SFPlayerSocialServerManager", "dispatchMagicPrefixAction() malformed FirstName: " + string);
            return;
        }
        String string2 = stringArray[2];
        try {
            n = Integer.parseInt(stringArray[3]);
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFPlayerSocialServerManager", "dispatchMagicPrefixAction() bad target id: " + stringArray[3]);
            return;
        }
        String string3 = ere2.LastName == null ? "" : ere2.LastName;
        String[] stringArray2 = ajf.adg(string3);
        String string4 = stringArray2[0];
        String string5 = stringArray2[1];
        if ("ACCEPT".equals(string2)) {
            this.aab(n, string4, string5);
        } else if ("REJECT".equals(string2)) {
            this.aac(n, string4, string5);
        } else if ("CANCEL".equals(string2)) {
            this.aad(n, string4, string5);
        } else if ("IGNORE".equals(string2)) {
            this.aae(n, string4, string5);
        } else if ("LIST".equals(string2)) {
            if (this.ech != null && this.ech.getGUID() != null) {
                this.aeg(this.ech.getGUID());
            }
        } else {
            nhv.aav(5, "SFPlayerSocialServerManager", "dispatchMagicPrefixAction() unknown action: " + string2);
        }
    }

    private void aaa(erp erp2) {
        if (erp2 == null) {
            return;
        }
        if (erp2.FirstName == null || erp2.FirstName.isEmpty()) {
            return;
        }
        if (erp2.LastName == null || erp2.LastName.isEmpty()) {
            return;
        }
        String string = (erp2.FirstName.trim() + " " + erp2.LastName.trim()).trim();
        if (string.isEmpty()) {
            return;
        }
        int n = this.dah++;
        this.ecw.put(n, new nhz(erp2, null));
        this.aad(n, string);
    }

    private void aaa(erd erd2) {
        if (erd2 == null) {
            return;
        }
        if (erd2.abwe <= 0) {
            nhv.aav(5, "SFPlayerSocialServerManager", "handleFriendAcceptRequestMessage() invalid TargetCharacterID.");
            return;
        }
        String string = erd2.FirstName == null ? "" : erd2.FirstName.trim();
        String string2 = erd2.LastName == null ? "" : erd2.LastName.trim();
        this.aab(erd2.abwe, string, string2);
    }

    private void aaa(ero ero2) {
        if (ero2 == null) {
            return;
        }
        if (ero2.abwe <= 0) {
            nhv.aav(5, "SFPlayerSocialServerManager", "handleFriendRejectRequestMessage() invalid TargetCharacterID.");
            return;
        }
        String string = ero2.FirstName == null ? "" : ero2.FirstName.trim();
        String string2 = ero2.LastName == null ? "" : ero2.LastName.trim();
        this.aac(ero2.abwe, string, string2);
    }

    private void aaa(erg erg2) {
        if (erg2 == null) {
            return;
        }
        if (erg2.abwe <= 0) {
            nhv.aav(5, "SFPlayerSocialServerManager", "handleFriendCancelOutgoingRequestMessage() invalid TargetCharacterID.");
            return;
        }
        String string = erg2.FirstName == null ? "" : erg2.FirstName.trim();
        String string2 = erg2.LastName == null ? "" : erg2.LastName.trim();
        this.aad(erg2.abwe, string, string2);
    }

    private void aaa(erk erk2) {
        if (erk2 == null) {
            return;
        }
        if (erk2.abwe <= 0) {
            nhv.aav(5, "SFPlayerSocialServerManager", "handleFriendIgnoreRequestMessage() invalid TargetCharacterID.");
            return;
        }
        String string = erk2.FirstName == null ? "" : erk2.FirstName.trim();
        String string2 = erk2.LastName == null ? "" : erk2.LastName.trim();
        this.aae(erk2.abwe, string, string2);
    }

    private void aaa(erm erm2) {
        if (erm2 == null) {
            return;
        }
        if (this.ech == null || this.ech.getGUID() == null) {
            nhv.aav(5, "SFPlayerSocialServerManager", "handleFriendPendingRequestsListRequestMessage() PSO null, ignoring.");
            return;
        }
        nhv.aav(3, "SFPlayerSocialServerManager", "handleFriendPendingRequestsListRequestMessage() received, PSO=" + String.valueOf(this.ech.getGUID()));
        this.aeg(this.ech.getGUID());
    }

    private void aaa(erf erf2) {
        if (erf2 == null) {
            return;
        }
        if (erf2.FirstName == null || erf2.FirstName.trim().isEmpty()) {
            return;
        }
        if (erf2.LastName == null || erf2.LastName.trim().isEmpty()) {
            return;
        }
        String string = (erf2.FirstName.trim() + " " + erf2.LastName.trim()).trim();
        if (string.isEmpty()) {
            return;
        }
        int n = this.dah++;
        this.ecx.put(n, erf2);
        this.aad(n, string);
    }

    private void aaa(erq erq2) {
        if (erq2 == null) {
            return;
        }
        if (erq2.FirstName == null || erq2.FirstName.trim().isEmpty()) {
            return;
        }
        if (erq2.LastName == null || erq2.LastName.trim().isEmpty()) {
            return;
        }
        String string = (erq2.FirstName.trim() + " " + erq2.LastName.trim()).trim();
        if (string.isEmpty()) {
            return;
        }
        int n = this.dah++;
        this.ecy.put(n, erq2);
        this.aad(n, string);
    }

    private void aad(int n, String string) {
        assert (n > 0);
        assert (string != null);
        gdz gdz2 = (gdz)this.MessageDelegator.aap(5639, this.GUID, net.aagg);
        gdz2.nhn = n;
        gdz2.aai = string;
        this.MessageDelegator.abd(gdz2);
    }

    private void aaa(gdz gdz2) {
        if (gdz2.nhn == -1) {
            return;
        }
        nhz nhz2 = (nhz)this.ecw.get(gdz2.nhn);
        if (nhz2 != null && nhz2.getFirst() != null) {
            this.aaa(gdz2, nhz2);
            return;
        }
        erf erf2 = (erf)this.ecx.get(gdz2.nhn);
        if (erf2 != null) {
            this.aab(gdz2);
            return;
        }
        erq erq2 = (erq)this.ecy.get(gdz2.nhn);
        if (erq2 != null) {
            this.aac(gdz2);
            return;
        }
        nhz nhz3 = (nhz)this.ecu.get(gdz2.nhn);
        if (nhz3 == null || nhz3.getFirst() == null) {
            return;
        }
        if (gdz2.dbz == null) {
            this.ech.aaa(gdz2.aai, SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_FRIEND_REQUEST_PLAYER_NOT_FOUND);
            try {
                erl erl2;
                if (this.ech != null && this.ech.getGUID() != null && (erl2 = (erl)this.MessageDelegator.aap(12833, this.GUID, this.ech.getGUID())) != null) {
                    erl2.cjk(17);
                    erl2.akn(gdz2.aai == null ? "" : gdz2.aai);
                    erl2.avt(this.ech.getGUID());
                    this.MessageDelegator.abd(erl2);
                }
            }
            catch (Throwable throwable) {
                nhv.aav(5, "SFPlayerSocialServerManager", "handleObjectInfoNameLookupMessage() failed to dispatch NOT_FOUND info-message: " + throwable.getMessage());
            }
            this.ecu.remove(gdz2.nhn);
            return;
        }
        nhz3.abv(gdz2.dbz);
        int n = this.ech.getGUID().getObjectSpaceGUID();
        int n2 = gdz2.dbz.getObjectSpaceGUID();
        String string = "Call insertFriendRequest(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + n2 + "," + n + ")";
        this.aaa(string, gdz2.nhn, "Darkfall");
    }

    private void aaa(gdz gdz2, nhz nhz2) {
        if (gdz2 == null || nhz2 == null) {
            return;
        }
        if (gdz2.dbz == null) {
            this.ecw.remove(gdz2.nhn);
            if (this.ech != null) {
                this.ech.aaa(gdz2.aai, SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_FRIEND_REQUEST_PLAYER_NOT_FOUND);
            }
            return;
        }
        if (this.ech == null || this.ech.getGUID() == null) {
            this.ecw.remove(gdz2.nhn);
            return;
        }
        nhz2.abv(gdz2.dbz);
        int n = this.ech.getGUID().getObjectSpaceGUID();
        int n2 = gdz2.dbz.getObjectSpaceGUID();
        String string = "Call deleteFriend(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + n + "," + n2 + ")";
        this.aaa(string, gdz2.nhn, "Darkfall");
    }

    private void aab(gdz gdz2) {
        if (gdz2 == null) {
            return;
        }
        erf erf2 = (erf)this.ecx.remove(gdz2.nhn);
        if (erf2 == null) {
            return;
        }
        if (this.ech == null || this.ech.getGUID() == null) {
            return;
        }
        if (gdz2.dbz == null) {
            if (this.ech != null) {
                this.ech.aaa(gdz2.aai, SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_FRIEND_REQUEST_PLAYER_NOT_FOUND);
            }
            return;
        }
        SFGUID sFGUID = this.ech.getGUID();
        SFGUID sFGUID2 = gdz2.dbz;
        String string = ((erf2.FirstName == null ? "" : erf2.FirstName) + " " + (erf2.LastName == null ? "" : erf2.LastName)).trim();
        try {
            esn esn2 = (esn)this.MessageDelegator.aap(12827, this.GUID, sFGUID);
            if (esn2 != null) {
                esn2.afyn = new SFGUID[]{sFGUID2};
                esn2.afym = new String[]{string};
                esn2.aft = 0;
                esn2.acom = true;
                this.MessageDelegator.abd(esn2);
            }
        }
        catch (Throwable throwable) {
            nhv.aav(5, "SFPlayerSocialServerManager", "handleObjectInfoNameLookupForBlock() failed to fire SetIgnorePlayerState: " + throwable.getMessage());
        }
        this.aaa(sFGUID, 6, string, sFGUID2);
    }

    private void aac(gdz gdz2) {
        if (gdz2 == null) {
            return;
        }
        erq erq2 = (erq)this.ecy.remove(gdz2.nhn);
        if (erq2 == null) {
            return;
        }
        if (this.ech == null || this.ech.getGUID() == null) {
            return;
        }
        if (gdz2.dbz == null) {
            if (this.ech != null) {
                this.ech.aaa(gdz2.aai, SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_FRIEND_REQUEST_PLAYER_NOT_FOUND);
            }
            return;
        }
        SFGUID sFGUID = this.ech.getGUID();
        SFGUID sFGUID2 = gdz2.dbz;
        String string = ((erq2.FirstName == null ? "" : erq2.FirstName) + " " + (erq2.LastName == null ? "" : erq2.LastName)).trim();
        try {
            esn esn2 = (esn)this.MessageDelegator.aap(12827, this.GUID, sFGUID);
            if (esn2 != null) {
                esn2.afyn = new SFGUID[]{sFGUID2};
                esn2.afym = new String[]{string};
                esn2.aft = 1;
                esn2.acom = true;
                this.MessageDelegator.abd(esn2);
            }
        }
        catch (Throwable throwable) {
            nhv.aav(5, "SFPlayerSocialServerManager", "handleObjectInfoNameLookupForUnblock() failed to fire SetIgnorePlayerState: " + throwable.getMessage());
        }
        this.aaa(sFGUID, 12, string, sFGUID2);
        this.aah(sFGUID2, string);
    }

    private void aah(SFGUID sFGUID, String string) {
        if (this.ech == null || sFGUID == null) {
            return;
        }
        int n = this.ech.getGUID().getObjectSpaceGUID();
        int n2 = sFGUID.getObjectSpaceGUID();
        int n3 = this.dah++;
        this.ecv.put(n3, new nhz(sFGUID, string));
        String string2 = "Select 1 From player_friend_list Where GameID=" + SFDarkfallConfig.abkw + " And   WorldID=" + SFDarkfallConfig.abkx + " And   CharacterID=" + n + " And   FriendCharacterID=" + n2;
        this.aaa(string2, n3, "Darkfall_Read");
    }

    private void aaa(int n, man man2) {
        nhz nhz2 = (nhz)this.ecv.remove(n);
        if (nhz2 == null) {
            return;
        }
        SFGUID sFGUID = (SFGUID)nhz2.getFirst();
        String string = (String)nhz2.shb();
        if (sFGUID == null || string == null) {
            return;
        }
        noo noo2 = man2.qrc();
        if (noo2 == null) {
            return;
        }
        nop[] nopArray = noo2.sql();
        if (nopArray == null || nopArray.length == 0) {
            return;
        }
        int n2 = sFGUID.equals(this.ech.getGUID()) ? 0 : 1;
        this.aaa(sFGUID, string, n2, false);
    }

    private void aaa(String string, SFGUID sFGUID, boolean bl) {
        if (string == null || string.isEmpty()) {
            return;
        }
        if (this.ech == null) {
            return;
        }
        SFGUID sFGUID2 = net.acu(net.bpdb, this.ech.axt());
        eve eve2 = (eve)this.MessageDelegator.aap(2325, sFGUID2, net.bozb);
        if (eve2 == null) {
            return;
        }
        eve2.agdq = new bil();
        eve2.agdq.deo = string;
        eve2.agdq.dbz = sFGUID;
        eve2.agdq.fnw = "";
        if (bl) {
            eve2.aft = 1;
            eve2.agdq.jrc = 15;
        } else {
            eve2.aft = 2;
        }
        this.MessageDelegator.abc(eve2);
    }

    private void aab(int n, String string, String string2) {
        if (n <= 0) {
            return;
        }
        if (this.ech == null || this.ech.getGUID() == null) {
            return;
        }
        int n2 = this.ech.getGUID().getObjectSpaceGUID();
        int n3 = this.dah++;
        this.ecz.put(n3, new ajg(n, string, string2));
        String string3 = "Call insertFriend(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + n2 + "," + n + ")";
        this.aaa(string3, n3, "Darkfall");
    }

    private void aac(int n, String string, String string2) {
        if (n <= 0) {
            return;
        }
        if (this.ech == null || this.ech.getGUID() == null) {
            return;
        }
        int n2 = this.ech.getGUID().getObjectSpaceGUID();
        int n3 = this.dah++;
        this.eda.put(n3, new ajg(n, string, string2));
        String string3 = "Call deleteFriendRequest(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + n2 + "," + n + ")";
        this.aaa(string3, n3, "Darkfall");
    }

    private void aad(int n, String string, String string2) {
        if (n <= 0) {
            return;
        }
        if (this.ech == null || this.ech.getGUID() == null) {
            return;
        }
        int n2 = this.ech.getGUID().getObjectSpaceGUID();
        int n3 = this.dah++;
        this.edb.put(n3, new ajg(n, string, string2));
        String string3 = "Call deleteMyFriendRequest(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + n2 + "," + n + ")";
        this.aaa(string3, n3, "Darkfall");
    }

    private void aae(int n, String string, String string2) {
        if (n <= 0) {
            return;
        }
        if (this.ech == null || this.ech.getGUID() == null) {
            return;
        }
        int n2 = this.ech.getGUID().getObjectSpaceGUID();
        int n3 = this.dah++;
        this.edc.put(n3, new ajg(n, string, string2));
        String string3 = "Call deleteFriendRequest(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + n2 + "," + n + ")";
        this.aaa(string3, n3, "Darkfall");
    }

    private void aeg(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        if (this.ech == null || this.ech.getGUID() == null) {
            return;
        }
        int n = this.ech.getGUID().getObjectSpaceGUID();
        int n2 = this.dah++;
        this.edd.put(n2, sFGUID);
        String string = "login_characters";
        String string2 = "player_friend_requests";
        String string3 = "Select 0 As Direction, login_characters.CharacterID, login_characters.FirstName, login_characters.LastName From player_friend_requests Inner Join login_characters   On player_friend_requests.SenderCharacterID = login_characters.CharacterID  And player_friend_requests.WorldID           = login_characters.WorldID  And player_friend_requests.GameID            = login_characters.GameID Where player_friend_requests.GameID      = " + SFDarkfallConfig.abkw + "   And player_friend_requests.WorldID     = " + SFDarkfallConfig.abkx + "   And player_friend_requests.CharacterID = " + n + " Union All Select 1 As Direction, login_characters.CharacterID, login_characters.FirstName, login_characters.LastName From player_friend_requests Inner Join login_characters   On player_friend_requests.CharacterID = login_characters.CharacterID  And player_friend_requests.WorldID     = login_characters.WorldID  And player_friend_requests.GameID     = login_characters.GameID Where player_friend_requests.GameID            = " + SFDarkfallConfig.abkw + "   And player_friend_requests.WorldID           = " + SFDarkfallConfig.abkx + "   And player_friend_requests.SenderCharacterID = " + n;
        this.aaa(string3, n2, "Darkfall_Read");
    }

    private int aaa(man man2, String string) {
        if (man2 == null) {
            return Integer.MIN_VALUE;
        }
        noo noo2 = man2.qrc();
        if (noo2 == null) {
            nhv.aav(5, "SFPlayerSocialServerManager " + string, "Query result NULL.");
            return Integer.MIN_VALUE;
        }
        if (noo2.lrj() != 0) {
            nhv.aav(5, "SFPlayerSocialServerManager " + string, "Query failed. Error :" + noo2.lrj());
            return Integer.MIN_VALUE;
        }
        nop[] nopArray = noo2.sql();
        if (nopArray == null || nopArray.length == 0) {
            return Integer.MIN_VALUE;
        }
        noj[] nojArray = nopArray[0].sqn();
        if (nojArray == null || nojArray.length != 1 || nojArray[0] == null) {
            return Integer.MIN_VALUE;
        }
        try {
            return Integer.parseInt(nojArray[0].toString());
        }
        catch (NumberFormatException numberFormatException) {
            return Integer.MIN_VALUE;
        }
    }

    private void aaa(SFGUID sFGUID, int n, String string, SFGUID sFGUID2) {
        if (sFGUID == null) {
            return;
        }
        try {
            erl erl2 = (erl)this.MessageDelegator.aap(12833, this.GUID, sFGUID);
            if (erl2 != null) {
                erl2.cjk(n);
                erl2.akn(string == null ? "" : string);
                erl2.avt(sFGUID2);
                this.MessageDelegator.abd(erl2);
            }
        }
        catch (Throwable throwable) {
            nhv.aav(5, "SFPlayerSocialServerManager", "dispatchFriendInfo() failed: " + throwable.getMessage());
        }
    }

    private void aao(man man2) {
        int n = man2.qqw();
        ajg ajg2 = (ajg)this.ecz.remove(n);
        if (ajg2 == null) {
            return;
        }
        int n2 = this.aaa(man2, "handleAcceptInsertFriendResponse()");
        if (n2 != 300) {
            return;
        }
        if (this.ech == null || this.ech.getGUID() == null) {
            return;
        }
        SFGUID sFGUID = this.ech.getGUID();
        SFGUID sFGUID2 = net.dwn(ajg2.edk);
        String string = this.ech.awb() == null ? "" : this.ech.awb();
        String string2 = ajg2.bdl();
        this.aaa(sFGUID2, 11, string, sFGUID);
        this.aaa(sFGUID, 10, string2, sFGUID2);
    }

    private void aap(man man2) {
        int n = man2.qqw();
        ajg ajg2 = (ajg)this.eda.remove(n);
        if (ajg2 == null) {
            return;
        }
        int n2 = this.aaa(man2, "handleRejectDeleteRequestResponse()");
        if (n2 != 300) {
            return;
        }
        if (this.ech == null || this.ech.getGUID() == null) {
            return;
        }
        SFGUID sFGUID = this.ech.getGUID();
        SFGUID sFGUID2 = net.dwn(ajg2.edk);
        String string = this.ech.awb() == null ? "" : this.ech.awb();
        String string2 = ajg2.bdl();
        this.aaa(sFGUID2, 5, string, sFGUID);
        this.aaa(sFGUID, 4, string2, sFGUID2);
    }

    private void aaq(man man2) {
        int n = man2.qqw();
        ajg ajg2 = (ajg)this.edb.remove(n);
        if (ajg2 == null) {
            return;
        }
        int n2 = this.aaa(man2, "handleCancelDeleteMyRequestResponse()");
        if (n2 != 300) {
            return;
        }
        if (this.ech == null || this.ech.getGUID() == null) {
            return;
        }
        SFGUID sFGUID = this.ech.getGUID();
        SFGUID sFGUID2 = net.dwn(ajg2.edk);
        String string = this.ech.awb() == null ? "" : this.ech.awb();
        String string2 = ajg2.bdl();
        this.aaa(sFGUID2, 15, string, sFGUID);
        this.aaa(sFGUID, 14, string2, sFGUID2);
    }

    private void aar(man man2) {
        int n = man2.qqw();
        ajg ajg2 = (ajg)this.edc.remove(n);
        if (ajg2 == null) {
            return;
        }
        int n2 = this.aaa(man2, "handleIgnoreDeleteRequestResponse()");
        if (n2 != 300) {
            return;
        }
        if (this.ech == null || this.ech.getGUID() == null) {
            return;
        }
        SFGUID sFGUID = this.ech.getGUID();
        SFGUID sFGUID2 = net.dwn(ajg2.edk);
        String string = this.ech.awb() == null ? "" : this.ech.awb();
        String string2 = ajg2.bdl();
        try {
            esn esn2 = (esn)this.MessageDelegator.aap(12827, this.GUID, sFGUID);
            if (esn2 != null) {
                esn2.afyn = new SFGUID[]{sFGUID2};
                esn2.afym = new String[]{string2};
                esn2.aft = 0;
                esn2.acom = true;
                this.MessageDelegator.abd(esn2);
            }
        }
        catch (Throwable throwable) {
            nhv.aav(5, "SFPlayerSocialServerManager", "handleIgnoreDeleteRequestResponse() failed to fire SetIgnorePlayerState: " + throwable.getMessage());
        }
        this.aaa(sFGUID, 6, string2, sFGUID2);
    }

    private void aas(man man2) {
        Object object;
        int n = man2.qqw();
        SFGUID sFGUID = (SFGUID)this.edd.remove(n);
        if (sFGUID == null) {
            return;
        }
        noo noo2 = man2.qrc();
        if (noo2 == null || noo2.lrj() != 0) {
            nhv.aav(5, "SFPlayerSocialServerManager", "handlePendingRequestsListResponse() SQL error or null result.");
            this.aaa(sFGUID, new int[0], new String[0], new String[0], new int[0], new String[0], new String[0]);
            return;
        }
        nop[] nopArray = noo2.sql();
        if (nopArray == null || nopArray.length == 0) {
            this.aaa(sFGUID, new int[0], new String[0], new String[0], new int[0], new String[0], new String[0]);
            return;
        }
        noh[] nohArray = noo2.sqk();
        int n2 = -1;
        int n3 = -1;
        int n4 = -1;
        int n5 = -1;
        if (nohArray != null) {
            for (int i = 0; i < nohArray.length; ++i) {
                object = nohArray[i].getName();
                if (object == null) continue;
                if (((String)object).equalsIgnoreCase("Direction")) {
                    n2 = i;
                    continue;
                }
                if (((String)object).equalsIgnoreCase("CharacterID")) {
                    n3 = i;
                    continue;
                }
                if (((String)object).equalsIgnoreCase("FirstName")) {
                    n4 = i;
                    continue;
                }
                if (!((String)object).equalsIgnoreCase("LastName")) continue;
                n5 = i;
            }
        }
        if (n2 < 0 || n3 < 0 || n4 < 0 || n5 < 0) {
            nhv.aav(5, "SFPlayerSocialServerManager", "handlePendingRequestsListResponse() missing expected SQL columns.");
            this.aaa(sFGUID, new int[0], new String[0], new String[0], new int[0], new String[0], new String[0]);
            return;
        }
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        object = new ArrayList();
        ArrayList<String> arrayList2 = new ArrayList<String>();
        ArrayList<Integer> arrayList3 = new ArrayList<Integer>();
        ArrayList<String> arrayList4 = new ArrayList<String>();
        ArrayList<String> arrayList5 = new ArrayList<String>();
        for (int i = 0; i < nopArray.length; ++i) {
            int n6;
            noj[] nojArray = nopArray[i].sqn();
            if (nojArray == null || nojArray.length <= (n6 = Math.max(Math.max(n2, n3), Math.max(n4, n5))) || nojArray[n2] == null || nojArray[n3] == null) continue;
            try {
                String string;
                int n7 = Integer.parseInt(nojArray[n2].toString());
                int n8 = Integer.parseInt(nojArray[n3].toString());
                String string2 = nojArray[n4] == null ? "" : nojArray[n4].toString();
                String string3 = string = nojArray[n5] == null ? "" : nojArray[n5].toString();
                if (n7 == 0) {
                    arrayList.add(n8);
                    ((ArrayList)object).add(string2);
                    arrayList2.add(string);
                    continue;
                }
                arrayList3.add(n8);
                arrayList4.add(string2);
                arrayList5.add(string);
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFPlayerSocialServerManager", "handlePendingRequestsListResponse() bad row.");
            }
        }
        this.aaa(sFGUID, ajf.aaa(arrayList), ((ArrayList)object).toArray(new String[((ArrayList)object).size()]), arrayList2.toArray(new String[arrayList2.size()]), ajf.aaa(arrayList3), arrayList4.toArray(new String[arrayList4.size()]), arrayList5.toArray(new String[arrayList5.size()]));
    }

    private static int[] aaa(ArrayList arrayList) {
        int[] nArray = new int[arrayList.size()];
        for (int i = 0; i < nArray.length; ++i) {
            nArray[i] = (Integer)arrayList.get(i);
        }
        return nArray;
    }

    private void aaa(SFGUID sFGUID, int[] nArray, String[] stringArray, String[] stringArray2, int[] nArray2, String[] stringArray3, String[] stringArray4) {
        if (sFGUID == null) {
            return;
        }
        if (this.ech == null) {
            return;
        }
        SFGUID sFGUID2 = new SFGUID(this.ech.axt(), net.bpex.getObjectSpaceGUID(), net.bpex.getObjectGUID());
        nhv.aav(3, "SFPlayerSocialServerManager", "sendPendingListResponse() routedTo=" + String.valueOf(sFGUID2) + " inc=" + (nArray == null ? -1 : nArray.length) + " out=" + (nArray2 == null ? -1 : nArray2.length));
        try {
            ern ern2 = (ern)this.MessageDelegator.aap(12853, this.GUID, sFGUID2);
            if (ern2 != null) {
                ern2.afwy = nArray;
                ern2.afwz = stringArray;
                ern2.afxa = stringArray2;
                ern2.afxb = nArray2;
                ern2.afxc = stringArray3;
                ern2.afxd = stringArray4;
                this.MessageDelegator.abd(ern2);
                nhv.aav(3, "SFPlayerSocialServerManager", "sendPendingListResponse() dispatched OK");
            } else {
                nhv.aav(5, "SFPlayerSocialServerManager", "sendPendingListResponse() requestMessage returned null!");
            }
        }
        catch (Throwable throwable) {
            nhv.aav(5, "SFPlayerSocialServerManager", "sendPendingListResponse() failed: " + throwable.getMessage());
        }
    }

    private void aaa(eri eri2) {
        if (eri2 == null) {
            return;
        }
        if (this.ech == null || this.ech.getGUID() == null) {
            nhv.aav(5, "SFPlayerSocialServerManager", "handleFriendDetailsListRequestMessage() PSO null, ignoring.");
            return;
        }
        nhv.aav(3, "SFPlayerSocialServerManager", "handleFriendDetailsListRequestMessage() received, PSO=" + String.valueOf(this.ech.getGUID()));
        this.aeh(this.ech.getGUID());
    }

    private void aeh(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        if (this.ech == null || this.ech.getGUID() == null) {
            return;
        }
        int n = this.ech.getGUID().getObjectSpaceGUID();
        int n2 = this.dah++;
        this.ede.put(n2, sFGUID);
        String string = "player_friend_list";
        String string2 = "login_characters";
        String string3 = "Select player_friend_list.FriendCharacterID, login_characters.Race, login_characters.Gender From player_friend_list Inner Join login_characters   On player_friend_list.FriendCharacterID = login_characters.CharacterID  And player_friend_list.WorldID           = login_characters.WorldID  And player_friend_list.GameID            = login_characters.GameID Where player_friend_list.CharacterID = " + n + "   And player_friend_list.GameID      = " + SFDarkfallConfig.abkw + "   And player_friend_list.WorldID     = " + SFDarkfallConfig.abkx;
        this.aaa(string3, n2, "Darkfall_Read");
    }

    private void aat(man man2) {
        Object object;
        if (man2 == null) {
            return;
        }
        int n = man2.qqw();
        SFGUID sFGUID = (SFGUID)this.ede.remove(n);
        if (sFGUID == null) {
            return;
        }
        noo noo2 = man2.qrc();
        if (noo2 == null || noo2.lrj() != 0) {
            nhv.aav(5, "SFPlayerSocialServerManager", "handleFriendDetailsListResponse() SQL error or null result.");
            this.aaa(sFGUID, new int[0], new int[0], new int[0]);
            return;
        }
        nop[] nopArray = noo2.sql();
        if (nopArray == null || nopArray.length == 0) {
            this.aaa(sFGUID, new int[0], new int[0], new int[0]);
            return;
        }
        noh[] nohArray = noo2.sqk();
        int n2 = -1;
        int n3 = -1;
        int n4 = -1;
        if (nohArray != null) {
            for (int i = 0; i < nohArray.length; ++i) {
                if (nohArray[i] == null || (object = nohArray[i].getName()) == null) continue;
                if (((String)object).equalsIgnoreCase("FriendCharacterID")) {
                    n2 = i;
                    continue;
                }
                if (((String)object).equalsIgnoreCase("Race")) {
                    n3 = i;
                    continue;
                }
                if (!((String)object).equalsIgnoreCase("Gender")) continue;
                n4 = i;
            }
        }
        if (n2 < 0 || n3 < 0 || n4 < 0) {
            nhv.aav(5, "SFPlayerSocialServerManager", "handleFriendDetailsListResponse() missing expected SQL columns.");
            this.aaa(sFGUID, new int[0], new int[0], new int[0]);
            return;
        }
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        object = new ArrayList();
        ArrayList<Integer> arrayList2 = new ArrayList<Integer>();
        for (int i = 0; i < nopArray.length; ++i) {
            int n5;
            noj[] nojArray;
            if (nopArray[i] == null || (nojArray = nopArray[i].sqn()) == null || nojArray.length <= (n5 = Math.max(n2, Math.max(n3, n4))) || nojArray[n2] == null || nojArray[n3] == null || nojArray[n4] == null) continue;
            try {
                int n6 = Integer.parseInt(nojArray[n2].toString());
                int n7 = Integer.parseInt(nojArray[n3].toString());
                int n8 = Integer.parseInt(nojArray[n4].toString());
                if (n6 <= 0) continue;
                arrayList.add(n6);
                ((ArrayList)object).add(n7);
                arrayList2.add(n8);
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFPlayerSocialServerManager", "handleFriendDetailsListResponse() bad row.");
            }
        }
        this.aaa(sFGUID, ajf.aaa(arrayList), ajf.aaa((ArrayList)object), ajf.aaa(arrayList2));
    }

    private void aaa(SFGUID sFGUID, int[] nArray, int[] nArray2, int[] nArray3) {
        if (sFGUID == null) {
            return;
        }
        if (this.ech == null) {
            return;
        }
        SFGUID sFGUID2 = new SFGUID(this.ech.axt(), net.bpex.getObjectSpaceGUID(), net.bpex.getObjectGUID());
        nhv.aav(3, "SFPlayerSocialServerManager", "sendFriendDetailsListResponse() routedTo=" + String.valueOf(sFGUID2) + " count=" + (nArray == null ? -1 : nArray.length));
        try {
            erj erj2 = (erj)this.MessageDelegator.aap(12857, this.GUID, sFGUID2);
            if (erj2 != null) {
                erj2.afvs = nArray;
                erj2.afvt = nArray2;
                erj2.afvu = nArray3;
                this.MessageDelegator.abd(erj2);
                nhv.aav(3, "SFPlayerSocialServerManager", "sendFriendDetailsListResponse() dispatched OK");
            } else {
                nhv.aav(5, "SFPlayerSocialServerManager", "sendFriendDetailsListResponse() requestMessage returned null!");
            }
        }
        catch (Throwable throwable) {
            nhv.aav(5, "SFPlayerSocialServerManager", "sendFriendDetailsListResponse() failed: " + throwable.getMessage());
        }
    }

    private static String[] adg(String string) {
        if (string == null) {
            return new String[]{"", ""};
        }
        String string2 = string.trim();
        if (string2.length() == 0) {
            return new String[]{"", ""};
        }
        int n = string2.indexOf(32);
        if (n <= 0 || n >= string2.length() - 1) {
            return new String[]{string2, ""};
        }
        return new String[]{string2.substring(0, n).trim(), string2.substring(n + 1).trim()};
    }

    private void aaa(erl erl2) {
        int n = erl2.krk();
        String string = erl2.awb();
        SFGUID sFGUID = erl2.boo();
        switch (n) {
            case 18: {
                if (this.ech != null && this.ech.getGUID() != null) {
                    this.aeg(this.ech.getGUID());
                }
                return;
            }
            case 19: {
                if (sFGUID == null) {
                    return;
                }
                int n2 = sFGUID.getObjectSpaceGUID();
                String[] stringArray = ajf.adg(string);
                this.aab(n2, stringArray[0], stringArray[1]);
                return;
            }
            case 20: {
                if (sFGUID == null) {
                    return;
                }
                int n3 = sFGUID.getObjectSpaceGUID();
                String[] stringArray = ajf.adg(string);
                this.aac(n3, stringArray[0], stringArray[1]);
                return;
            }
            case 21: {
                if (sFGUID == null) {
                    return;
                }
                int n4 = sFGUID.getObjectSpaceGUID();
                String[] stringArray = ajf.adg(string);
                this.aad(n4, stringArray[0], stringArray[1]);
                return;
            }
            case 22: {
                if (sFGUID == null) {
                    return;
                }
                int n5 = sFGUID.getObjectSpaceGUID();
                String[] stringArray = ajf.adg(string);
                this.aae(n5, stringArray[0], stringArray[1]);
                return;
            }
            case 0: {
                erz erz2 = (erz)this.ect.remove(sFGUID);
                if (erz2 == null) {
                    nhv.aav(5, "SFPlayerSocialServerManager handleCharacterFriendInformationMessage() ", "There is no entry in offline map for player :" + string);
                    return;
                }
                this.ecs.put(sFGUID, erz2);
                this.aaa(sFGUID, string, n, false);
                break;
            }
            case 1: {
                erz erz3 = (erz)this.ecs.remove(sFGUID);
                if (erz3 == null) {
                    nhv.aav(5, "SFPlayerSocialServerManager handleCharacterFriendInformationMessage() ", "There is no entry in online map for player :" + string);
                    return;
                }
                this.ect.put(sFGUID, erz3);
                this.aaa(sFGUID, string, n, false);
                break;
            }
            case 5: 
            case 7: {
                --this.edf;
                assert (this.edf >= 0);
                this.aaa(sFGUID, string, n, true);
                break;
            }
            case 3: {
                ++this.edg;
                assert (this.edg >= 0);
                this.aaa(sFGUID, string, n, true);
                break;
            }
            case 9: {
                erz erz4 = (erz)this.ect.remove(sFGUID);
                if (erz4 == null && (erz4 = (erz)this.ecs.remove(sFGUID)) == null) {
                    nhv.aav(5, "SFPlayerSocialServerManager handleCharacterFriendInformationMessage() ", "There is no entry in online map for player :" + string + ". Info Type :" + n);
                    assert (false);
                    return;
                }
                this.aaa(sFGUID, string, n, false);
                break;
            }
            case 11: {
                this.ecp.add(sFGUID.getObjectSpaceGUID());
                this.bdk();
                --this.edf;
                assert (this.edf >= 0);
                this.aaa(sFGUID, string, n, true);
                break;
            }
            case 4: 
            case 6: {
                --this.edg;
                assert (this.edg >= 0);
                this.aaa(sFGUID, string, n, true);
                break;
            }
            case 14: {
                --this.edf;
                assert (this.edf >= 0);
                this.aaa(sFGUID, string, n, true);
                break;
            }
            case 15: {
                --this.edg;
                assert (this.edg >= 0);
                this.aaa(sFGUID, string, n, true);
                break;
            }
            case 2: {
                ++this.edf;
                assert (this.edf >= 0);
                this.aaa(sFGUID, string, n, true);
                break;
            }
            case 8: {
                erz erz5 = (erz)this.ect.remove(sFGUID);
                if (erz5 == null && (erz5 = (erz)this.ecs.remove(sFGUID)) == null) {
                    nhv.aav(5, "SFPlayerSocialServerManager handleCharacterFriendInformationMessage() ", "There is no entry in online map for player :" + string + ". Info Type :" + n);
                    assert (false);
                    return;
                }
                this.aaa(sFGUID, string, n, false);
                break;
            }
            case 10: {
                this.ecp.add(sFGUID.getObjectSpaceGUID());
                this.bdk();
                --this.edg;
                assert (this.edg >= 0);
                this.aaa(sFGUID, string, n, true);
                break;
            }
            case 13: {
                this.aaa(sFGUID, string, n, false);
            }
        }
    }

    public void aac(SFGUID sFGUID, String string, boolean bl) {
        if (bl) {
            --this.edg;
            assert (this.edg >= 0);
        }
        this.aaa(sFGUID, string, 6, bl);
        this.ecr.put(sFGUID, string);
    }

    public void aei(SFGUID sFGUID) {
        String string = (String)this.ecr.remove(sFGUID);
        if (string == null) {
            nhv.aav(5, "SFPlayerSocialServerManager removeIgnoredPlayer() ", "There is no entry for player " + String.valueOf(sFGUID));
            assert (false);
            return;
        }
        this.aaa(sFGUID, string, 12, false);
    }

    private void ahg(int n) {
        if (this.ecs.isEmpty()) {
            return;
        }
        for (SFGUID sFGUID : this.ecs.keySet()) {
            erl erl2 = (erl)this.MessageDelegator.aap(12833, this.getGUID(), sFGUID);
            erl2.cjk(n);
            erl2.akn(this.ech.awb());
            erl2.acom = true;
            erl2.avt(this.ech.getGUID());
            this.MessageDelegator.abd(erl2);
        }
    }

    private void aaa(SFGUID sFGUID, String string, int n, boolean bl) {
        if (!this.ech.avm()) {
            SFGUID sFGUID2 = new SFGUID(this.ech.axt(), net.bpex.getObjectSpaceGUID(), net.bpex.getObjectGUID());
            erl erl2 = (erl)this.MessageDelegator.aap(12833, this.getGUID(), sFGUID2);
            erl2.cjk(n);
            erl2.akn(string);
            erl2.avt(sFGUID);
            erl2.cjl(this.edg);
            erl2.cjm(this.edf);
            erl2.acom = true;
            erl2.avr(bl);
            this.MessageDelegator.abd(erl2);
        }
    }

    private void bdk() {
        if (!this.ecp.isEmpty()) {
            for (Integer n : this.ecp) {
                SFGUID sFGUID = net.dwn(n);
                ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), sFGUID);
                ery2.acom = true;
                ery2.nhn = n;
                this.MessageDelegator.abd(ery2);
            }
            return;
        }
        this.edh = false;
        SFGUID sFGUID = new SFGUID(this.ech.axt(), net.bpex.getObjectSpaceGUID(), net.bpex.getObjectGUID());
        erl erl2 = (erl)this.MessageDelegator.aap(12833, this.getGUID(), sFGUID);
        erl2.acom = true;
        erl2.cjk(16);
        erl2.cjl(this.edg);
        erl2.avt(this.ech.getGUID());
        erl2.akn(this.ech.awb());
        erl2.cjm(this.edf);
        this.MessageDelegator.abd(erl2);
    }

    private void ahh(int n) {
        String string = "SELECT FirstName, LastName, CharacterID FROM login_characters WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND CharacterID=" + n;
        this.aaa(string, 8, "Darkfall_Read");
    }

    private void aau(man man2) {
        noj[] nojArray;
        nop[] nopArray;
        noo noo2 = man2.qrc();
        if (noo2 != null && (nopArray = noo2.sql()) != null && nopArray.length > 0 && (nojArray = nopArray[0].sqn()) != null && nojArray.length >= 3) {
            try {
                String string = nojArray[0].toString();
                String string2 = nojArray[1].toString();
                int n = Integer.parseInt(nojArray[2].toString());
                SFGUID sFGUID = net.dwn(n);
                erz erz2 = (erz)this.MessageDelegator.aap(12813, sFGUID, this.ech.getGUID());
                erz2.blt(n);
                erz2.acw(string == null ? "" : string);
                erz2.acx(string2 == null ? "" : string2);
                erz2.aid(false);
                this.ecq.add(erz2);
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFPlayerSocialServerManager", "handleOfflineFriendNameResponse() bad CharacterID field: " + numberFormatException.getMessage());
            }
        }
        if (this.ecp.isEmpty()) {
            this.bdj();
        }
    }

    private void aac(gxy gxy2) {
        int n = gxy2.akci;
        int n2 = gxy2.ahrv;
        int n3 = gxy2.akcj;
        SFGUID sFGUID = gxy2.akcl;
        switch (n) {
            case 12833: {
                nhv.aav(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "SFCHARACTER_FRIEND_INFORMATION_MESSAGE Failed");
                nhv.aav(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "Error Message  :" + gxy.cuf(n2));
                nhv.aav(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "MessageTag :" + n3);
                nhv.aav(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "ToGUID     :" + String.valueOf(sFGUID));
                break;
            }
            case 12812: {
                nhv.aav(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "SFCHARACTER_NAMED_PROPERTIES_REQUEST_MESSAGE Failed");
                nhv.aav(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "Error Message  :" + gxy.cuf(n2));
                nhv.aav(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "MessageTag :" + n3);
                nhv.aav(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "ToGUID     :" + String.valueOf(sFGUID));
                if (!this.ecp.remove((Object)n3)) break;
                this.ahh(n3);
                break;
            }
            case 12834: {
                nhv.aav(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "SFCHARACTER_FRIEND_CONNECTION_STATUS_MESSAGE Failed");
                nhv.aav(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "Error Message  :" + gxy.cuf(n2));
                nhv.aav(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "MessageTag :" + n3);
                nhv.aav(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "ToGUID     :" + String.valueOf(sFGUID));
                break;
            }
            default: {
                nhv.aav(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "FailedMessageType :" + n);
                nhv.aav(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "ErrorType         :" + n2);
                nhv.aav(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "MessageTag        :" + n3);
                nhv.aav(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "ToGUID            :" + String.valueOf(sFGUID));
            }
        }
    }

    private void aab(lzy lzy2) {
        String string = lzy2.biuk;
        SFGUID sFGUID = lzy2.acon;
        nhv.aav(5, "SFPlayerSocialServerManager handleMiddlewareDeliveryErrorMessage() ", "MessageClassName :" + string);
        nhv.aav(5, "SFPlayerSocialServerManager handleMiddlewareDeliveryErrorMessage() ", "ToGUID           :" + String.valueOf(sFGUID));
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.aac((gxy)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            case 12833: {
                this.aaa((erl)sFMessageBase);
                break;
            }
            case 12835: {
                this.aaa((ere)sFMessageBase);
                break;
            }
            case 12847: {
                this.aaa((erp)sFMessageBase);
                break;
            }
            case 12848: {
                this.aaa((erd)sFMessageBase);
                break;
            }
            case 12849: {
                this.aaa((ero)sFMessageBase);
                break;
            }
            case 12850: {
                this.aaa((erg)sFMessageBase);
                break;
            }
            case 12851: {
                this.aaa((erk)sFMessageBase);
                break;
            }
            case 12852: {
                this.aaa((erm)sFMessageBase);
                break;
            }
            case 12856: {
                this.aaa((eri)sFMessageBase);
                break;
            }
            case 12854: {
                this.aaa((erf)sFMessageBase);
                break;
            }
            case 12855: {
                this.aaa((erq)sFMessageBase);
                break;
            }
            case 5639: {
                this.aaa((gdz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aad((man)sFMiddlewareMessage);
                break;
            }
            case 270: {
                this.aab((lzy)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void aad(man man2) {
        int n = man2.qqw();
        switch (n) {
            case 1: {
                this.aan(man2);
                break;
            }
            case 2: {
                this.aal(man2);
                break;
            }
            case 8: {
                this.aau(man2);
                break;
            }
            default: {
                nhz nhz2 = (nhz)this.ecu.get(n);
                if (nhz2 != null && nhz2.getFirst() != null && nhz2.shb() != null) {
                    this.aam(man2);
                    break;
                }
                nhz nhz3 = (nhz)this.ecw.get(n);
                if (nhz3 != null && nhz3.getFirst() != null && nhz3.shb() != null) {
                    this.aav(man2);
                    break;
                }
                if (this.ecz.containsKey(n)) {
                    this.aao(man2);
                    break;
                }
                if (this.eda.containsKey(n)) {
                    this.aap(man2);
                    break;
                }
                if (this.edb.containsKey(n)) {
                    this.aaq(man2);
                    break;
                }
                if (this.edc.containsKey(n)) {
                    this.aar(man2);
                    break;
                }
                if (this.edd.containsKey(n)) {
                    this.aas(man2);
                    break;
                }
                if (this.ede.containsKey(n)) {
                    this.aat(man2);
                    break;
                }
                if (!this.ecv.containsKey(n)) break;
                this.aaa(n, man2);
            }
        }
    }

    private void aav(man man2) {
        erl erl2;
        if (man2 == null) {
            return;
        }
        int n = man2.qqw();
        nhz nhz2 = (nhz)this.ecw.remove(n);
        if (nhz2 == null || nhz2.getFirst() == null || nhz2.shb() == null) {
            return;
        }
        erp erp2 = (erp)nhz2.getFirst();
        SFGUID sFGUID = (SFGUID)nhz2.shb();
        String string = erp2.FirstName == null ? "" : erp2.FirstName;
        String string2 = erp2.LastName == null ? "" : erp2.LastName;
        String string3 = (string + " " + string2).trim();
        noo noo2 = man2.qrc();
        if (noo2 == null) {
            nhv.aav(5, "SFPlayerSocialServerManager handleDeleteFriendResponse() ", "Query failed. Result NULL. Context :" + n);
            return;
        }
        int n2 = noo2.lrj();
        if (n2 != 0) {
            nhv.aav(5, "SFPlayerSocialServerManager handleDeleteFriendResponse() ", "Query failed. Error Code :" + n2 + " Context :" + n);
            return;
        }
        nop[] nopArray = noo2.sql();
        if (nopArray == null || nopArray.length == 0) {
            return;
        }
        noj[] nojArray = nopArray[0].sqn();
        if (nojArray == null || nojArray.length != 1 || nojArray[0] == null) {
            return;
        }
        int n3 = -1;
        String string4 = nojArray[0].toString();
        try {
            n3 = Integer.parseInt(string4);
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFPlayerSocialServerManager handleDeleteFriendResponse() field :", string4);
            return;
        }
        if (n3 != 300 && n3 != 400) {
            nhv.aav(5, "SFPlayerSocialServerManager handleDeleteFriendResponse() ", "Unexpected return code :" + n3 + " context :" + n);
            return;
        }
        if (this.ech == null || this.ech.getGUID() == null) {
            nhv.aav(5, "SFPlayerSocialServerManager", "handleDeleteFriendResponse() PSO is null after SUCCESSFUL deleteFriend; cannot notify.");
            return;
        }
        SFGUID sFGUID2 = this.ech.getGUID();
        String string5 = this.ech.awb();
        if (n3 == 300) {
            try {
                erl2 = (erl)this.MessageDelegator.aap(12833, this.GUID, sFGUID);
                if (erl2 != null) {
                    erl2.cjk(9);
                    erl2.akn(string5 == null ? "" : string5);
                    erl2.avt(sFGUID2);
                    this.MessageDelegator.abd(erl2);
                }
            }
            catch (Throwable throwable) {
                nhv.aav(5, "SFPlayerSocialServerManager", "handleDeleteFriendResponse() failed to dispatch target notification: " + throwable.getMessage());
            }
        }
        try {
            erl2 = (erl)this.MessageDelegator.aap(12833, this.GUID, sFGUID2);
            if (erl2 != null) {
                erl2.cjk(8);
                erl2.akn(string3);
                erl2.avt(sFGUID);
                this.MessageDelegator.abd(erl2);
            }
        }
        catch (Throwable throwable) {
            nhv.aav(5, "SFPlayerSocialServerManager", "handleDeleteFriendResponse() failed to dispatch source notification: " + throwable.getMessage());
        }
    }
}

