// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class idl
extends esw
implements lct {
    private Map YT = kvs.cgz();
    private Map YU = kvs.cgz();
    private Map YV = kvs.cgz();
    private int YW = 0;
    private int YX = 0;
    private List iLb = kvs.cgy();
    private List eEa = kvs.cgy();
    private gez iLc = null;
    private List iLd = kvs.cgy();
    private boolean cKd = false;

    private void a(heu heu2) {
        if (heu2 == null) {
            return;
        }
        heu2.hD(bvd.cXO);
        this.MessageDelegator.w(heu2);
    }

    private void a(gez gez2) {
        Object object;
        SFGUID[] sFGUIDArray = gez2.bcA();
        String[] stringArray = gez2.bcB();
        boolean[] blArray = gez2.bcC();
        boolean[] blArray2 = gez2.bcF();
        if (sFGUIDArray == null || sFGUIDArray.length == 0 || stringArray == null || stringArray.length == 0 || blArray == null || blArray.length == 0 || sFGUIDArray.length != stringArray.length || stringArray.length != blArray.length) {
            assert (false);
            return;
        }
        for (int i2 = 0; i2 < sFGUIDArray.length; ++i2) {
            Object object2 = sFGUIDArray[i2];
            object = stringArray[i2];
            boolean bl2 = blArray[i2];
            boolean bl3 = blArray2[i2];
            if (bl3) {
                if (bl2) {
                    this.YU.put(object2, object);
                    continue;
                }
                this.YV.put(object2, object);
                continue;
            }
            this.YT.put(object2, object);
        }
        this.YW = gez2.bcD();
        this.YX = gez2.bcE();
        for (Object object2 : this.YU.values()) {
            object = new lns((String)object2);
            heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
            heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_FRIEND_ONLINE);
            heu2.aKO = new lns[]{object};
            this.MessageDelegator.w(heu2);
        }
        this.b(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_FRIEND_PENDING_REQUESTS, this.YW);
        this.b(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_FRIEND_PENDING_REQUESTS, this.YX);
    }

    private void a(gyy gyy2) {
        if (gyy2.yc() == null || gyy2.kQ() == null) {
            dkh.c(5, "SFPlayerSocialClientManager", "handleCharacterFriendInformationMessage() Invalid parameters");
            assert (false);
            return;
        }
        SFGUID sFGUID = gyy2.yc();
        String string = gyy2.kQ();
        int n2 = gyy2.dx();
        switch (n2) {
            case 1: {
                Object object;
                boolean bl2 = this.iLd.remove(sFGUID);
                if (!bl2 && (object = (String)this.YU.remove(sFGUID)) == null) {
                    dkh.c(5, "SFPlayerSocialClientManager", "handleCharacterFriendInformationMessage() There is no entry in online map for player :" + sFGUID);
                    assert (false);
                    return;
                }
                this.YV.put(sFGUID, string);
                object = new lns(string);
                heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
                heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_FRIEND_OFFLINE);
                heu2.aKO = new lns[]{object};
                this.MessageDelegator.w(heu2);
                break;
            }
            case 0: {
                Object object;
                boolean bl3 = this.iLd.remove(sFGUID);
                if (!bl3 && (object = (String)this.YV.remove(sFGUID)) == null) {
                    dkh.c(5, "SFPlayerSocialClientManager", "handleCharacterFriendInformationMessage() There is no entry in offline map for player :" + sFGUID);
                    assert (false);
                    return;
                }
                this.YU.put(sFGUID, string);
                object = new lns(string);
                heu heu3 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
                heu3.a(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_FRIEND_ONLINE);
                heu3.aKO = new lns[]{object};
                this.MessageDelegator.w(heu3);
                break;
            }
            case 2: {
                if (!gyy2.bml()) break;
                this.YW = gyy2.bmk();
                assert (this.YW >= 0);
                this.b(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_FRIEND_PENDING_REQUESTS, this.YX);
                this.b(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_FRIEND_PENDING_REQUESTS, this.YW);
                break;
            }
            case 3: {
                lns lns2 = new lns(String.valueOf(string));
                heu heu4 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
                heu4.a(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_FRIEND_REQUEST_MADE);
                heu4.aKO = new lns[]{lns2};
                this.MessageDelegator.w(heu4);
                if (!gyy2.bml()) break;
                this.YX = gyy2.bmj();
                assert (this.YX >= 0);
                this.b(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_FRIEND_PENDING_REQUESTS, this.YW);
                this.b(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_FRIEND_PENDING_REQUESTS, this.YX);
                break;
            }
            case 5: 
            case 7: {
                SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.MONGO_FROM_BONGO;
                if (n2 == 7) {
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_IGNORED_PLAYER_ADDED;
                } else if (n2 == 5) {
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_FRIEND_REQUEST_REJECTED;
                }
                lns lns3 = new lns(String.valueOf(string));
                heu heu5 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
                heu5.a(sFChatConstants$ChatNotificationType);
                heu5.aKO = new lns[]{lns3};
                this.MessageDelegator.w(heu5);
                if (!gyy2.bml()) break;
                this.YW = gyy2.bmk();
                assert (this.YW >= 0);
                this.b(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_FRIEND_PENDING_REQUESTS, this.YW);
                this.b(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_FRIEND_PENDING_REQUESTS, this.YX);
                break;
            }
            case 6: {
                this.YT.put(sFGUID, string);
                SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_IGNORED_PLAYER_ADDED;
                lns lns4 = new lns(String.valueOf(string));
                heu heu6 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
                heu6.a(sFChatConstants$ChatNotificationType);
                heu6.aKO = new lns[]{lns4};
                this.MessageDelegator.w(heu6);
                if (!gyy2.bml()) break;
                this.YX = gyy2.bmj();
                assert (this.YX >= 0);
                this.b(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_FRIEND_PENDING_REQUESTS, this.YX);
                this.b(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_FRIEND_PENDING_REQUESTS, this.YW);
                break;
            }
            case 4: {
                SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_FRIEND_REQUEST_REJECTED;
                lns lns5 = new lns(String.valueOf(string));
                heu heu7 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
                heu7.a(sFChatConstants$ChatNotificationType);
                heu7.aKO = new lns[]{lns5};
                this.MessageDelegator.w(heu7);
                if (!gyy2.bml()) break;
                this.YX = gyy2.bmj();
                assert (this.YX >= 0);
                this.b(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_FRIEND_PENDING_REQUESTS, this.YX);
                this.b(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_FRIEND_PENDING_REQUESTS, this.YW);
                break;
            }
            case 14: {
                if (gyy2.bml()) {
                    --this.YW;
                    assert (this.YW >= 0);
                    this.b(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_FRIEND_PENDING_REQUESTS, this.YW);
                }
                SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_REQUEST_TO_PLAYER_DELETED;
                lns lns6 = new lns(String.valueOf(string));
                heu heu8 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
                heu8.a(sFChatConstants$ChatNotificationType);
                heu8.aKO = new lns[]{lns6};
                this.MessageDelegator.w(heu8);
                break;
            }
            case 15: {
                if (gyy2.bml()) {
                    --this.YX;
                    assert (this.YX >= 0);
                    this.b(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_FRIEND_PENDING_REQUESTS, this.YX);
                }
                SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_REQUEST_FROM_PLAYER_DELETED;
                lns lns7 = new lns(String.valueOf(string));
                heu heu9 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
                heu9.a(sFChatConstants$ChatNotificationType);
                heu9.aKO = new lns[]{lns7};
                this.MessageDelegator.w(heu9);
                break;
            }
            case 11: {
                this.iLd.add(sFGUID);
                lns lns8 = new lns(String.valueOf(string));
                heu heu10 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
                heu10.a(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_FRIENDSHIP_ADDED);
                heu10.aKO = new lns[]{lns8};
                this.MessageDelegator.w(heu10);
                if (!gyy2.bml()) break;
                this.YW = gyy2.bmk();
                assert (this.YW >= 0);
                this.b(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_FRIEND_PENDING_REQUESTS, this.YW);
                this.b(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_FRIEND_PENDING_REQUESTS, this.YX);
                break;
            }
            case 10: {
                this.iLd.add(sFGUID);
                lns lns9 = new lns(String.valueOf(string));
                heu heu11 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
                heu11.a(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_FRIENDSHIP_ADDED);
                heu11.aKO = new lns[]{lns9};
                this.MessageDelegator.w(heu11);
                if (!gyy2.bml()) break;
                this.YX = gyy2.bmj();
                assert (this.YX >= 0);
                this.b(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_FRIEND_PENDING_REQUESTS, this.YX);
                this.b(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_FRIEND_PENDING_REQUESTS, this.YW);
                break;
            }
            case 9: {
                String string2 = (String)this.YU.remove(sFGUID);
                if (string2 == null && (string2 = (String)this.YV.remove(sFGUID)) == null) {
                    dkh.c(5, "SFPlayerSocialClientManager", "handleCharacterFriendInformationMessage() There is no entry in offline map for player :" + sFGUID + ". InfoType :" + n2);
                    assert (false);
                    return;
                }
                lns lns10 = new lns(String.valueOf(string));
                heu heu12 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
                heu12.a(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_FRIENDSHIP_REMOVED);
                heu12.aKO = new lns[]{lns10};
                this.MessageDelegator.w(heu12);
                break;
            }
            case 8: {
                String string3 = (String)this.YU.remove(sFGUID);
                if (string3 == null && (string3 = (String)this.YV.remove(sFGUID)) == null) {
                    dkh.c(5, "SFPlayerSocialClientManager", "handleCharacterFriendInformationMessage() There is no entry in offline map for player :" + sFGUID + ". InfoType :" + n2);
                    assert (false);
                    return;
                }
                lns lns11 = new lns(String.valueOf(string));
                heu heu13 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
                heu13.a(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_FRIENDSHIP_REMOVED);
                heu13.aKO = new lns[]{lns11};
                this.MessageDelegator.w(heu13);
                break;
            }
            case 12: {
                String string4 = (String)this.YT.remove(sFGUID);
                if (string4 == null) {
                    dkh.c(5, "SFPlayerSocialClientManager", "handleCharacterFriendInformationMessage() There is no entry in offline map for player :" + sFGUID + ". InfoType :" + n2);
                    assert (false);
                    return;
                }
                lns lns12 = new lns(String.valueOf(string));
                heu heu14 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
                heu14.a(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_IGNORED_PLAYER_REMOVED);
                heu14.aKO = new lns[]{lns12};
                this.MessageDelegator.w(heu14);
                break;
            }
            case 13: {
                lns lns13 = new lns(String.valueOf(string));
                heu heu15 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
                heu15.a(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_IGNORED_PLAYER_REMOVED);
                heu15.aKO = new lns[]{lns13};
                this.MessageDelegator.w(heu15);
                break;
            }
            case 16: {
                this.YX = gyy2.bmj();
                this.YW = gyy2.bmk();
                assert (this.YX >= 0);
                assert (this.YW >= 0);
                this.b(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_FRIEND_PENDING_REQUESTS, this.YX);
                this.b(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_FRIEND_PENDING_REQUESTS, this.YW);
            }
        }
    }

    private void b(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, int n2) {
        if (n2 > 0) {
            lns lns2 = new lns(String.valueOf(n2));
            heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
            heu2.a(sFChatConstants$ChatNotificationType);
            heu2.aKO = new lns[]{lns2};
            this.MessageDelegator.w(heu2);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!hip.icS) {
            this.cKd = false;
            return;
        }
        if (!this.cKd) {
            this.cKd = true;
            if (!this.eEa.isEmpty()) {
                for (SFMessageBase sFMessageBase : this.eEa) {
                    sFMessageBase.hD(bvd.cXO);
                    this.MessageDelegator.w(sFMessageBase);
                }
            }
            if (this.iLc != null) {
                this.a(this.iLc);
            }
            if (!this.iLb.isEmpty()) {
                for (SFMessageBase sFMessageBase : this.iLb) {
                    this.a((gyy)sFMessageBase);
                }
            }
            this.iLc = null;
            this.eEa.clear();
            this.iLb.clear();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 2305: {
                if (!hip.icS) {
                    dkh.c(5, "SFPlayerSocialClientManager", "receiveMessage() GUI is not ready. Store the chat message.");
                    this.eEa.add((heu)sFMessageBase);
                    return;
                }
                this.a((heu)sFMessageBase);
                break;
            }
            case 12833: {
                if (!hip.icS) {
                    dkh.c(5, "SFPlayerSocialClientManager", "receiveMessage() GUI is not ready. Store the status message.");
                    this.iLc = (gez)sFMessageBase;
                    return;
                }
                this.a((gez)sFMessageBase);
                break;
            }
            case 12832: {
                if (!hip.icS) {
                    dkh.c(5, "SFPlayerSocialClientManager", "receiveMessage() GUI is not ready. Store the Information message.");
                    this.iLb.add((gyy)sFMessageBase);
                    return;
                }
                this.a((gyy)sFMessageBase);
            }
        }
    }
}

