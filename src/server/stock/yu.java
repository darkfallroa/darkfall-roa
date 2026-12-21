// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class yu
extends esw {
    private final jis gT;
    private static final int YM = 0;
    private static final int YN = 1;
    private static final int gU = 0;
    private final String YO = "player_friend_list";
    private final String YP = "player_friend_requests";
    private final List YR = kvs.cgy();
    private final List YS = kvs.cgy();
    private final Map YT = kvs.cgz();
    private final Map YU = kvs.cgz();
    private final Map YV = kvs.cgz();
    private int YW = 0;
    private int YX = 0;
    private boolean YY = true;
    private boolean YQ = false;

    public yu(jis jis2) {
        this.gT = jis2;
    }

    public void as(boolean bl2) {
        this.YQ = bl2;
        this.YY = true;
        if (this.YQ) {
            List list = this.gT.bRu();
            if (list != null && !list.isEmpty()) {
                for (SFGUID sFGUID : list) {
                    this.YR.add(sFGUID.getObjectSpaceGUID());
                }
            }
            this.qu();
            return;
        }
        this.cI(1);
        this.YU.clear();
        this.YV.clear();
        this.YR.clear();
        this.YS.clear();
        this.YW = 0;
        this.YX = 0;
        this.YY = true;
    }

    private void qu() {
        int n2 = this.gT.getGUID().getObjectSpaceGUID();
        String string = "Select Count(CharacterID) As OtherPendingRequests From player_friend_requests Where GameID=" + hip.bba + " And   WorldID=" + hip.bbb + " And   CharacterID=" + n2 + " Union " + "Select Count(SenderCharacterID) As PlayerPendingRequests From " + "player_friend_requests" + " Where GameID=" + hip.bba + " And   WorldID=" + hip.bbb + " And   SenderCharacterID=" + n2;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string);
        bck2.setContext(1);
        this.MessageDelegator.b(bck2);
        String string2 = "Select  FriendCharacterID  From  player_friend_list Where CharacterID =   " + n2 + " And   GameID      =   " + hip.bba + " And   WorldID     =   " + hip.bbb;
        bck bck3 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck3.dw("Darkfall_Read");
        bck3.dx(string2);
        bck3.setContext(0);
        this.MessageDelegator.b(bck3);
    }

    private void d(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        if (hsy2 == null) {
            dkh.c(5, "SFPlayerSocialServerManager handleFriendsRequestsResponse() ", "SQL Result NULL");
            assert (false);
            return;
        }
        hiu[] hiuArray = hsy2.bxb();
        if (hiuArray == null || hiuArray.length != 2) {
            return;
        }
        czn[] cznArray = hiuArray[0].bqM();
        if (cznArray == null || cznArray.length != 1) {
            return;
        }
        czn[] cznArray2 = hiuArray[1].bqM();
        if (cznArray2 == null || cznArray2.length != 1) {
            return;
        }
        try {
            this.YX = Integer.parseInt(cznArray[0].toString());
            this.YW = Integer.parseInt(cznArray2[0].toString());
        }
        catch (NumberFormatException numberFormatException) {
            dkh.c(5, "SFPlayerSocialServerManager handleFriendsRequestsResponse() Other :", cznArray[0].toString() + "  Source: " + cznArray2[0].toString());
        }
    }

    private void e(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        if (hsy2 == null) {
            dkh.c(5, "SFPlayerSocialServerManager handleFriendsListQueryResponse() ", "SQL Result NULL");
            assert (false);
            this.qv();
            return;
        }
        hiu[] hiuArray = hsy2.bxb();
        if (hiuArray == null || hiuArray.length == 0) {
            this.qv();
            return;
        }
        lps[] lpsArray = hsy2.bxa();
        if (lpsArray == null || lpsArray.length == 0) {
            this.qv();
            return;
        }
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            czn[] cznArray = hiuArray[i2].bqM();
            if (lpsArray.length != cznArray.length) {
                assert (false);
                this.qv();
                return;
            }
            for (int i3 = 0; i3 < cznArray.length; ++i3) {
                try {
                    switch (i3) {
                        case 0: {
                            int n2 = Integer.parseInt(cznArray[i3].toString());
                            this.YR.add(n2);
                            break;
                        }
                    }
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    dkh.c(5, "SFPlayerSocialServerManager handleFriendsListQueryResponse() CharacterID :", lpsArray[i3].getName() + "  Value: " + cznArray[i3].toString());
                }
            }
        }
        this.qv();
    }

    private void a(aem aem2) {
        int n2 = aem2.ac();
        boolean bl2 = this.YR.remove((Object)n2);
        if (!bl2) {
            dkh.c(5, "SFPlayerSocialServerManager handleFriendsListQueryResponse() ", "There is no entry for Tag :" + n2);
            Iterator iterator = this.YR.iterator();
            while (iterator.hasNext()) {
                int n3 = (Integer)iterator.next();
                dkh.c(5, "SFPlayerSocialServerManager handleFriendsListQueryResponse() ", "Stored CharacterID :" + n3);
            }
            assert (false);
            this.YY = false;
            return;
        }
        this.YS.add(aem2);
        if (!this.YR.isEmpty()) {
            return;
        }
        if (this.YY) {
            fhc fhc22;
            SFGUID[] sFGUIDArray = new SFGUID[this.YS.size()];
            String[] stringArray = new String[this.YS.size()];
            boolean[] blArray = new boolean[this.YS.size()];
            boolean[] blArray2 = new boolean[this.YS.size()];
            int n4 = 0;
            for (fhc fhc22 : this.YS) {
                sFGUIDArray[n4] = fhc22.cC();
                stringArray[n4] = ((aem)fhc22).us() + " " + ((aem)fhc22).ut();
                blArray[n4] = ((aem)fhc22).uC();
                boolean bl3 = blArray2[n4] = !this.gT.kU(fhc22.cC());
                if (this.gT.kU(fhc22.cC())) {
                    this.YT.put(fhc22.cC(), ((aem)fhc22).us() + " " + ((aem)fhc22).ut());
                } else if (((aem)fhc22).uC()) {
                    this.YU.put(fhc22.cC(), fhc22);
                    gyy gyy2 = (gyy)this.MessageDelegator.a(12832, this.getGUID(), fhc22.cC());
                    gyy2.R(0);
                    gyy2.al(this.gT.us() + " " + this.gT.ut());
                    gyy2.bq(this.gT.getGUID());
                    gyy2.jse = true;
                    this.MessageDelegator.w(gyy2);
                } else {
                    this.YV.put(fhc22.cC(), fhc22);
                }
                ++n4;
            }
            SFGUID sFGUID = new SFGUID(this.gT.uD(), bvd.cYF.getObjectSpaceGUID(), bvd.cYF.getObjectGUID());
            fhc22 = (gez)this.MessageDelegator.a(12833, this.getGUID(), sFGUID);
            ((gez)fhc22).jse = true;
            ((gez)fhc22).q(stringArray);
            ((gez)fhc22).j(sFGUIDArray);
            ((gez)fhc22).g(blArray);
            ((gez)fhc22).h(blArray2);
            ((gez)fhc22).vN(this.YX);
            ((gez)fhc22).vM(this.YW);
            this.MessageDelegator.w(fhc22);
            this.YY = false;
        } else {
            for (aem aem3 : this.YS) {
                SFGUID sFGUID = aem3.cC();
                String string = aem3.us() + " " + aem3.ut();
                int n5 = aem3.uC() ? 0 : 1;
                this.a(sFGUID, string, n5, false);
                if (aem3.uC()) {
                    this.YU.put(sFGUID, aem3);
                    continue;
                }
                this.YV.put(sFGUID, aem3);
            }
        }
        this.YS.clear();
    }

    private void a(gyy gyy2) {
        int n2 = gyy2.dx();
        String string = gyy2.kQ();
        SFGUID sFGUID = gyy2.yc();
        switch (n2) {
            case 0: {
                aem aem2 = (aem)this.YV.remove(sFGUID);
                if (aem2 == null) {
                    dkh.c(5, "SFPlayerSocialServerManager handleCharacterFriendInformationMessage() ", "There is no entry in offline map for player :" + string);
                    return;
                }
                this.YU.put(sFGUID, aem2);
                this.a(sFGUID, string, n2, false);
                break;
            }
            case 1: {
                aem aem3 = (aem)this.YU.remove(sFGUID);
                if (aem3 == null) {
                    dkh.c(5, "SFPlayerSocialServerManager handleCharacterFriendInformationMessage() ", "There is no entry in online map for player :" + string);
                    return;
                }
                this.YV.put(sFGUID, aem3);
                this.a(sFGUID, string, n2, false);
                break;
            }
            case 5: 
            case 7: {
                --this.YW;
                assert (this.YW >= 0);
                this.a(sFGUID, string, n2, true);
                break;
            }
            case 3: {
                ++this.YX;
                assert (this.YX >= 0);
                this.a(sFGUID, string, n2, true);
                break;
            }
            case 9: {
                aem aem4 = (aem)this.YV.remove(sFGUID);
                if (aem4 == null && (aem4 = (aem)this.YU.remove(sFGUID)) == null) {
                    dkh.c(5, "SFPlayerSocialServerManager handleCharacterFriendInformationMessage() ", "There is no entry in online map for player :" + string + ". Info Type :" + n2);
                    assert (false);
                    return;
                }
                this.a(sFGUID, string, n2, false);
                break;
            }
            case 11: {
                this.YR.add(sFGUID.getObjectSpaceGUID());
                this.qv();
                --this.YW;
                assert (this.YW >= 0);
                this.a(sFGUID, string, n2, true);
                break;
            }
            case 4: 
            case 6: {
                --this.YX;
                assert (this.YX >= 0);
                this.a(sFGUID, string, n2, true);
                break;
            }
            case 14: {
                --this.YW;
                assert (this.YW >= 0);
                this.a(sFGUID, string, n2, true);
                break;
            }
            case 15: {
                --this.YX;
                assert (this.YX >= 0);
                this.a(sFGUID, string, n2, true);
                break;
            }
            case 2: {
                ++this.YW;
                assert (this.YW >= 0);
                this.a(sFGUID, string, n2, true);
                break;
            }
            case 8: {
                aem aem5 = (aem)this.YV.remove(sFGUID);
                if (aem5 == null && (aem5 = (aem)this.YU.remove(sFGUID)) == null) {
                    dkh.c(5, "SFPlayerSocialServerManager handleCharacterFriendInformationMessage() ", "There is no entry in online map for player :" + string + ". Info Type :" + n2);
                    assert (false);
                    return;
                }
                this.a(sFGUID, string, n2, false);
                break;
            }
            case 10: {
                this.YR.add(sFGUID.getObjectSpaceGUID());
                this.qv();
                --this.YX;
                assert (this.YX >= 0);
                this.a(sFGUID, string, n2, true);
                break;
            }
            case 13: {
                this.a(sFGUID, string, n2, false);
            }
        }
    }

    public void a(SFGUID sFGUID, String string, boolean bl2) {
        if (bl2) {
            --this.YX;
            assert (this.YX >= 0);
        }
        this.a(sFGUID, string, 6, bl2);
        this.YT.put(sFGUID, string);
    }

    public void az(SFGUID sFGUID) {
        String string = (String)this.YT.remove(sFGUID);
        if (string == null) {
            dkh.c(5, "SFPlayerSocialServerManager removeIgnoredPlayer() ", "There is no entry for player " + sFGUID);
            assert (false);
            return;
        }
        gyy gyy2 = (gyy)this.MessageDelegator.a(12832, this.getGUID(), sFGUID);
        gyy2.R(13);
        gyy2.al(this.gT.kQ());
        gyy2.jse = true;
        gyy2.bq(this.gT.getGUID());
        this.MessageDelegator.w(gyy2);
        this.a(sFGUID, string, 12, false);
    }

    private void cI(int n2) {
        if (this.YU.isEmpty()) {
            return;
        }
        for (SFGUID sFGUID : this.YU.keySet()) {
            gyy gyy2 = (gyy)this.MessageDelegator.a(12832, this.getGUID(), sFGUID);
            gyy2.R(n2);
            gyy2.al(this.gT.kQ());
            gyy2.jse = true;
            gyy2.bq(this.gT.getGUID());
            this.MessageDelegator.w(gyy2);
        }
    }

    private void a(SFGUID sFGUID, String string, int n2, boolean bl2) {
        if (!this.gT.bQE()) {
            SFGUID sFGUID2 = new SFGUID(this.gT.uD(), bvd.cYF.getObjectSpaceGUID(), bvd.cYF.getObjectGUID());
            gyy gyy2 = (gyy)this.MessageDelegator.a(12832, this.getGUID(), sFGUID2);
            gyy2.R(n2);
            gyy2.al(string);
            gyy2.bq(sFGUID);
            gyy2.yi(this.YX);
            gyy2.yj(this.YW);
            gyy2.jse = true;
            gyy2.kX(bl2);
            this.MessageDelegator.w(gyy2);
        }
    }

    private void qv() {
        if (!this.YR.isEmpty()) {
            for (Integer n2 : this.YR) {
                SFGUID sFGUID = bvd.jH(n2);
                gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), sFGUID);
                gmi2.jse = true;
                gmi2.bu = n2;
                this.MessageDelegator.w(gmi2);
            }
            return;
        }
        this.YY = false;
        SFGUID sFGUID = new SFGUID(this.gT.uD(), bvd.cYF.getObjectSpaceGUID(), bvd.cYF.getObjectGUID());
        gyy gyy2 = (gyy)this.MessageDelegator.a(12832, this.getGUID(), sFGUID);
        gyy2.jse = true;
        gyy2.R(16);
        gyy2.yi(this.YX);
        gyy2.bq(this.gT.getGUID());
        gyy2.al(this.gT.kQ());
        gyy2.yj(this.YW);
        this.MessageDelegator.w(gyy2);
    }

    private void a(lpv lpv2) {
        int n2 = lpv2.lqO;
        int n3 = lpv2.aXI;
        int n4 = lpv2.lqP;
        SFGUID sFGUID = lpv2.lqR;
        switch (n2) {
            case 12832: {
                dkh.c(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "SFCHARACTER_FRIEND_INFORMATION_MESSAGE Failed");
                dkh.c(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "Error Message  :" + lpv.LD(n3));
                dkh.c(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "MessageTag :" + n4);
                dkh.c(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "ToGUID     :" + sFGUID);
                break;
            }
            case 12811: {
                dkh.c(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "SFCHARACTER_NAMED_PROPERTIES_REQUEST_MESSAGE Failed");
                dkh.c(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "Error Message  :" + lpv.LD(n3));
                dkh.c(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "MessageTag :" + n4);
                dkh.c(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "ToGUID     :" + sFGUID);
                break;
            }
            case 12833: {
                dkh.c(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "SFCHARACTER_FRIEND_CONNECTION_STATUS_MESSAGE Failed");
                dkh.c(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "Error Message  :" + lpv.LD(n3));
                dkh.c(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "MessageTag :" + n4);
                dkh.c(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "ToGUID     :" + sFGUID);
                break;
            }
            default: {
                dkh.c(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "FailedMessageType :" + n2);
                dkh.c(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "ErrorType         :" + n3);
                dkh.c(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "MessageTag        :" + n4);
                dkh.c(5, "SFPlayerSocialServerManager handleSystemMessageSendErrorMessage() ", "ToGUID            :" + sFGUID);
            }
        }
    }

    private void a(dky dky2) {
        String string = dky2.eud;
        SFGUID sFGUID = dky2.euc;
        dkh.c(5, "SFPlayerSocialServerManager handleMiddlewareDeliveryErrorMessage() ", "MessageClassName :" + string);
        dkh.c(5, "SFPlayerSocialServerManager handleMiddlewareDeliveryErrorMessage() ", "ToGUID           :" + sFGUID);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.a((lpv)sFMessageBase);
                break;
            }
            case 12812: {
                this.a((aem)sFMessageBase);
                break;
            }
            case 12832: {
                this.a((gyy)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.f((ekn)sFMiddlewareMessage);
                break;
            }
            case 270: {
                this.a((dky)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void f(ekn ekn2) {
        int n2 = ekn2.getContext();
        switch (n2) {
            case 0: {
                this.e(ekn2);
                break;
            }
            case 1: {
                this.d(ekn2);
            }
        }
    }
}

