// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class cij
extends cgf
implements cgj {
    private Map ecr = ner.rzk();
    private Map ecs = ner.rzk();
    private Map ect = ner.rzk();
    private int edf = 0;
    private int edg = 0;
    private final LinkedHashMap phs = new LinkedHashMap();
    private final LinkedHashMap pht = new LinkedHashMap();
    private final LinkedHashMap phu = new LinkedHashMap();
    private final LinkedHashMap phv = new LinkedHashMap();
    private List phw = ner.rzj();
    private List phx = ner.rzj();
    private erh phy = null;
    private List phz = ner.rzj();
    private boolean pei = false;
    private static cij pia;
    private final nfo pib = new nfo();
    private final nfr pic = new nfr();
    private final nfo pid = new nfo();
    private final nfo pie = new nfo();
    private final Map pif = ner.rzk();

    public static cij fys() {
        return pia;
    }

    public nfo fyt() {
        return this.pib;
    }

    public nfr fyu() {
        return this.pic;
    }

    public nfo fyv() {
        return this.pid;
    }

    public nfo fyw() {
        return this.pie;
    }

    public cik bdz(int n) {
        return (cik)this.pif.get(n);
    }

    public cik avf(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        return (cik)this.pif.get(sFGUID.getObjectSpaceGUID());
    }

    public Map fyx() {
        return new LinkedHashMap(this.ecs);
    }

    public Map fyy() {
        return new LinkedHashMap(this.ect);
    }

    private String aad(Map map2, String string) {
        if (map2 == null || string == null) {
            return null;
        }
        Iterator iterator = map2.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            if (entry.getValue() == null || !((String)entry.getValue()).equalsIgnoreCase(string)) continue;
            iterator.remove();
            return (String)entry.getValue();
        }
        return null;
    }

    public Map fyz() {
        return new LinkedHashMap(this.ecr);
    }

    public LinkedHashMap fza() {
        return new LinkedHashMap(this.phs);
    }

    public LinkedHashMap fzb() {
        return new LinkedHashMap(this.pht);
    }

    public int fzc() {
        return this.edf;
    }

    public int fzd() {
        return this.edg;
    }

    public cij() {
        pia = this;
    }

    private void aaa(erj erj2) {
        if (erj2 == null) {
            return;
        }
        int[] nArray = erj2.afvs;
        int[] nArray2 = erj2.afvt;
        int[] nArray3 = erj2.afvu;
        int n = nArray == null ? 0 : nArray.length;
        int n2 = nArray2 == null ? 0 : nArray2.length;
        int n3 = nArray3 == null ? 0 : nArray3.length;
        int n4 = Math.min(n, Math.min(n2, n3));
        nhv.aav(3, "SFPlayerSocialClientManager", "handleFriendDetailsListResponseMessage() ids=" + n + " races=" + n2 + " genders=" + n3 + " applied=" + n4);
        this.pif.clear();
        for (int i = 0; i < n4; ++i) {
            int n5 = nArray[i];
            if (n5 <= 0) continue;
            this.pif.put(n5, new cik(nArray2[i], nArray3[i]));
        }
        this.pie.say();
    }

    private void aaa(euj euj2) {
        if (euj2 == null) {
            return;
        }
        euj2.bfa(net.bpdb);
        this.MessageDelegator.abd(euj2);
    }

    private void aaa(erh erh2) {
        Object object;
        SFGUID[] sFGUIDArray = erh2.krg();
        String[] stringArray = erh2.krh();
        boolean[] blArray = erh2.kri();
        boolean[] blArray2 = erh2.krj();
        if (sFGUIDArray == null || sFGUIDArray.length == 0 || stringArray == null || stringArray.length == 0 || blArray == null || blArray.length == 0 || sFGUIDArray.length != stringArray.length || stringArray.length != blArray.length) {
            assert (false);
            return;
        }
        nhv.aav(3, "SFPlayerSocialClientManager", "ConnectionStatusMessage with " + sFGUIDArray.length + " entries");
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            Object object2 = sFGUIDArray[i];
            object = stringArray[i];
            boolean bl = blArray[i];
            boolean bl2 = blArray2[i];
            nhv.aav(3, "SFPlayerSocialClientManager", "  entry[" + i + "] " + String.valueOf(object2) + " name=" + (String)object + " connected=" + bl + " isFriend=" + bl2);
            if (bl2) {
                if (bl) {
                    this.ecs.put(object2, object);
                    continue;
                }
                this.ect.put(object2, object);
                continue;
            }
            this.ecr.put(object2, object);
        }
        this.edf = erh2.fzc();
        this.edg = erh2.fzd();
        for (Object object2 : this.ecs.values()) {
            object = new nly((String)object2);
            euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
            euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_FRIEND_ONLINE);
            euj2.agbe = new nly[]{object};
            this.MessageDelegator.abd(euj2);
        }
        this.aab(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_FRIEND_PENDING_REQUESTS, this.edf);
        this.aab(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_FRIEND_PENDING_REQUESTS, this.edg);
        this.pib.say();
    }

    private void aaa(erl erl2) {
        int n = erl2.krk();
        switch (n) {
            case 23: {
                SFGUID sFGUID = erl2.boo();
                if (sFGUID != null) {
                    this.phu.put(sFGUID.getObjectSpaceGUID(), erl2.awb() == null ? "" : erl2.awb());
                }
                return;
            }
            case 24: {
                SFGUID sFGUID = erl2.boo();
                if (sFGUID != null) {
                    this.phv.put(sFGUID.getObjectSpaceGUID(), erl2.awb() == null ? "" : erl2.awb());
                }
                return;
            }
            case 25: {
                this.fze();
                return;
            }
        }
        if (erl2.boo() == null || erl2.awb() == null) {
            nhv.aav(5, "SFPlayerSocialClientManager", "handleCharacterFriendInformationMessage() Invalid parameters");
            assert (false);
            return;
        }
        SFGUID sFGUID = erl2.boo();
        String string = erl2.awb();
        int n2 = erl2.krk();
        switch (n2) {
            case 23: {
                if (sFGUID != null) {
                    this.phu.put(sFGUID.getObjectSpaceGUID(), string == null ? "" : string);
                }
                return;
            }
            case 24: {
                if (sFGUID != null) {
                    this.phv.put(sFGUID.getObjectSpaceGUID(), string == null ? "" : string);
                }
                return;
            }
            case 25: {
                this.fze();
                return;
            }
            case 1: {
                this.phz.remove(sFGUID);
                this.ecs.remove(sFGUID);
                this.ect.put(sFGUID, string);
                nly nly2 = new nly(string);
                euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
                euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_FRIEND_OFFLINE);
                euj2.agbe = new nly[]{nly2};
                this.MessageDelegator.abd(euj2);
                break;
            }
            case 0: {
                this.phz.remove(sFGUID);
                this.ect.remove(sFGUID);
                this.ecs.put(sFGUID, string);
                nly nly3 = new nly(string);
                euj euj3 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
                euj3.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_FRIEND_ONLINE);
                euj3.agbe = new nly[]{nly3};
                this.MessageDelegator.abd(euj3);
                break;
            }
            case 2: {
                if (erl2.krn()) {
                    this.edf = erl2.krm();
                    assert (this.edf >= 0);
                    this.aab(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_FRIEND_PENDING_REQUESTS, this.edg);
                    this.aab(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_FRIEND_PENDING_REQUESTS, this.edf);
                }
                this.pic.abt(new cii(true, string));
                break;
            }
            case 17: {
                this.pic.abt(new cii(false, string));
                break;
            }
            case 3: {
                nly nly4 = new nly(String.valueOf(string));
                euj euj4 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
                euj4.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_FRIEND_REQUEST_MADE);
                euj4.agbe = new nly[]{nly4};
                this.MessageDelegator.abd(euj4);
                if (!erl2.krn()) break;
                this.edg = erl2.krl();
                assert (this.edg >= 0);
                this.aab(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_FRIEND_PENDING_REQUESTS, this.edf);
                this.aab(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_FRIEND_PENDING_REQUESTS, this.edg);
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
                nly nly5 = new nly(String.valueOf(string));
                euj euj5 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
                euj5.aaf(sFChatConstants$ChatNotificationType);
                euj5.agbe = new nly[]{nly5};
                this.MessageDelegator.abd(euj5);
                if (!erl2.krn()) break;
                this.edf = erl2.krm();
                assert (this.edf >= 0);
                this.aab(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_FRIEND_PENDING_REQUESTS, this.edf);
                this.aab(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_FRIEND_PENDING_REQUESTS, this.edg);
                break;
            }
            case 6: {
                this.ecr.put(sFGUID, string);
                this.ecs.remove(sFGUID);
                this.ect.remove(sFGUID);
                SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_IGNORED_PLAYER_ADDED;
                nly nly6 = new nly(String.valueOf(string));
                euj euj6 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
                euj6.aaf(sFChatConstants$ChatNotificationType);
                euj6.agbe = new nly[]{nly6};
                this.MessageDelegator.abd(euj6);
                if (!erl2.krn()) break;
                this.edg = erl2.krl();
                assert (this.edg >= 0);
                this.aab(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_FRIEND_PENDING_REQUESTS, this.edg);
                this.aab(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_FRIEND_PENDING_REQUESTS, this.edf);
                break;
            }
            case 4: {
                SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_FRIEND_REQUEST_REJECTED;
                nly nly7 = new nly(String.valueOf(string));
                euj euj7 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
                euj7.aaf(sFChatConstants$ChatNotificationType);
                euj7.agbe = new nly[]{nly7};
                this.MessageDelegator.abd(euj7);
                if (!erl2.krn()) break;
                this.edg = erl2.krl();
                assert (this.edg >= 0);
                this.aab(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_FRIEND_PENDING_REQUESTS, this.edg);
                this.aab(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_FRIEND_PENDING_REQUESTS, this.edf);
                break;
            }
            case 14: {
                if (erl2.krn()) {
                    --this.edf;
                    assert (this.edf >= 0);
                    this.aab(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_FRIEND_PENDING_REQUESTS, this.edf);
                }
                SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_REQUEST_TO_PLAYER_DELETED;
                nly nly8 = new nly(String.valueOf(string));
                euj euj8 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
                euj8.aaf(sFChatConstants$ChatNotificationType);
                euj8.agbe = new nly[]{nly8};
                this.MessageDelegator.abd(euj8);
                break;
            }
            case 15: {
                if (erl2.krn()) {
                    --this.edg;
                    assert (this.edg >= 0);
                    this.aab(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_FRIEND_PENDING_REQUESTS, this.edg);
                }
                SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_REQUEST_FROM_PLAYER_DELETED;
                nly nly9 = new nly(String.valueOf(string));
                euj euj9 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
                euj9.aaf(sFChatConstants$ChatNotificationType);
                euj9.agbe = new nly[]{nly9};
                this.MessageDelegator.abd(euj9);
                break;
            }
            case 11: {
                this.phz.add(sFGUID);
                if (!this.ecs.containsKey(sFGUID)) {
                    this.ect.put(sFGUID, string == null ? "" : string);
                }
                nly nly10 = new nly(String.valueOf(string));
                euj euj10 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
                euj10.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_FRIENDSHIP_ADDED);
                euj10.agbe = new nly[]{nly10};
                this.MessageDelegator.abd(euj10);
                if (!erl2.krn()) break;
                this.edf = erl2.krm();
                assert (this.edf >= 0);
                this.aab(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_FRIEND_PENDING_REQUESTS, this.edf);
                this.aab(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_FRIEND_PENDING_REQUESTS, this.edg);
                break;
            }
            case 10: {
                this.phz.add(sFGUID);
                if (!this.ecs.containsKey(sFGUID)) {
                    this.ect.put(sFGUID, string == null ? "" : string);
                }
                nly nly11 = new nly(String.valueOf(string));
                euj euj11 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
                euj11.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_FRIENDSHIP_ADDED);
                euj11.agbe = new nly[]{nly11};
                this.MessageDelegator.abd(euj11);
                if (!erl2.krn()) break;
                this.edg = erl2.krl();
                assert (this.edg >= 0);
                this.aab(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_FRIEND_PENDING_REQUESTS, this.edg);
                this.aab(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_FRIEND_PENDING_REQUESTS, this.edf);
                break;
            }
            case 9: {
                String string2 = (String)this.ecs.remove(sFGUID);
                if (string2 == null && (string2 = (String)this.ect.remove(sFGUID)) == null) {
                    nhv.aav(5, "SFPlayerSocialClientManager", "handleCharacterFriendInformationMessage() There is no entry in offline map for player :" + String.valueOf(sFGUID) + ". InfoType :" + n2);
                    assert (false);
                    return;
                }
                nly nly12 = new nly(String.valueOf(string));
                euj euj12 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
                euj12.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_FRIENDSHIP_REMOVED);
                euj12.agbe = new nly[]{nly12};
                this.MessageDelegator.abd(euj12);
                break;
            }
            case 8: {
                String string3 = (String)this.ecs.remove(sFGUID);
                if (string3 == null) {
                    string3 = (String)this.ect.remove(sFGUID);
                }
                if (string3 == null && string != null && (string3 = this.aad(this.ecs, string)) == null) {
                    string3 = this.aad(this.ect, string);
                }
                if (string3 == null) {
                    nhv.aav(5, "SFPlayerSocialClientManager", "handleCharacterFriendInformationMessage() There is no entry in offline map for player :" + String.valueOf(sFGUID) + ". InfoType :" + n2);
                }
                nly nly13 = new nly(String.valueOf(string));
                euj euj13 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
                euj13.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_FRIENDSHIP_REMOVED);
                euj13.agbe = new nly[]{nly13};
                this.MessageDelegator.abd(euj13);
                break;
            }
            case 12: {
                String string4 = (String)this.ecr.remove(sFGUID);
                if (string4 == null) {
                    nhv.aav(5, "SFPlayerSocialClientManager", "handleCharacterFriendInformationMessage() There is no entry in offline map for player :" + String.valueOf(sFGUID) + ". InfoType :" + n2);
                    assert (false);
                    return;
                }
                nly nly14 = new nly(String.valueOf(string));
                euj euj14 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
                euj14.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_IGNORED_PLAYER_REMOVED);
                euj14.agbe = new nly[]{nly14};
                this.MessageDelegator.abd(euj14);
                break;
            }
            case 13: {
                nly nly15 = new nly(String.valueOf(string));
                euj euj15 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
                euj15.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_IGNORED_PLAYER_REMOVED);
                euj15.agbe = new nly[]{nly15};
                this.MessageDelegator.abd(euj15);
                break;
            }
            case 16: {
                this.edg = erl2.krl();
                this.edf = erl2.krm();
                assert (this.edg >= 0);
                assert (this.edf >= 0);
                this.aab(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_OTHER_FRIEND_PENDING_REQUESTS, this.edg);
                this.aab(SFChatConstants$ChatNotificationType.NOTIFICATION_SOCIAL_SOURCE_FRIEND_PENDING_REQUESTS, this.edf);
            }
        }
        this.aaa(n2, cij.avg(sFGUID), string);
        this.pib.say();
    }

    private void aaa(int n, Integer n2, String string) {
        if (n2 == null) {
            return;
        }
        boolean bl = false;
        switch (n) {
            case 3: {
                if (this.phs.containsKey(n2)) break;
                this.phs.put(n2, string == null ? "" : string);
                bl = true;
                break;
            }
            case 2: {
                if (this.pht.containsKey(n2)) break;
                this.pht.put(n2, string == null ? "" : string);
                bl = true;
                break;
            }
            case 4: 
            case 6: 
            case 10: 
            case 15: {
                if (this.phs.remove(n2) == null) break;
                bl = true;
                break;
            }
            case 5: 
            case 11: 
            case 14: {
                if (this.pht.remove(n2) == null) break;
                bl = true;
                break;
            }
        }
        if (bl) {
            this.pid.say();
        }
    }

    private void fze() {
        this.phs.clear();
        this.phs.putAll(this.phu);
        this.phu.clear();
        this.pht.clear();
        this.pht.putAll(this.phv);
        this.phv.clear();
        this.pid.say();
    }

    private static Integer avg(SFGUID sFGUID) {
        return sFGUID == null ? null : Integer.valueOf(sFGUID.getObjectSpaceGUID());
    }

    private void aab(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, int n) {
        if (n > 0) {
            nly nly2 = new nly(String.valueOf(n));
            euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
            euj2.aaf(sFChatConstants$ChatNotificationType);
            euj2.agbe = new nly[]{nly2};
            this.MessageDelegator.abd(euj2);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!SFDarkfallConfig.bpii) {
            this.pei = false;
            return;
        }
        if (!this.pei) {
            this.pei = true;
            if (!this.phx.isEmpty()) {
                for (SFMessageBase sFMessageBase : this.phx) {
                    sFMessageBase.bfa(net.bpdb);
                    this.MessageDelegator.abd(sFMessageBase);
                }
            }
            if (this.phy != null) {
                this.aaa(this.phy);
            }
            if (!this.phw.isEmpty()) {
                for (SFMessageBase sFMessageBase : this.phw) {
                    this.aaa((erl)sFMessageBase);
                }
            }
            this.phy = null;
            this.phx.clear();
            this.phw.clear();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 2305: {
                if (!SFDarkfallConfig.bpii) {
                    nhv.aav(5, "SFPlayerSocialClientManager", "receiveMessage() GUI is not ready. Store the chat message.");
                    this.phx.add((euj)sFMessageBase);
                    return;
                }
                this.aaa((euj)sFMessageBase);
                break;
            }
            case 12834: {
                if (!SFDarkfallConfig.bpii) {
                    nhv.aav(5, "SFPlayerSocialClientManager", "receiveMessage() GUI is not ready. Store the status message.");
                    this.phy = (erh)sFMessageBase;
                    return;
                }
                this.aaa((erh)sFMessageBase);
                break;
            }
            case 12833: {
                if (!SFDarkfallConfig.bpii) {
                    nhv.aav(5, "SFPlayerSocialClientManager", "receiveMessage() GUI is not ready. Store the Information message.");
                    this.phw.add((erl)sFMessageBase);
                    return;
                }
                this.aaa((erl)sFMessageBase);
                break;
            }
            case 12853: {
                this.aaa((ern)sFMessageBase);
                break;
            }
            case 12857: {
                this.aaa((erj)sFMessageBase);
            }
        }
    }

    private void aaa(ern ern2) {
        Object object;
        Object object2;
        if (ern2 == null) {
            nhv.aav(5, "SFPlayerSocialClientManager", "handleCharacterFriendPendingRequestsListResponseMessage() null message");
            return;
        }
        nhv.aav(3, "SFPlayerSocialClientManager", "handleCharacterFriendPendingRequestsListResponseMessage() inc=" + (ern2.afwy == null ? -1 : ern2.afwy.length) + " out=" + (ern2.afxb == null ? -1 : ern2.afxb.length));
        this.phs.clear();
        int[] nArray = ern2.afwy;
        String[] stringArray = ern2.afwz;
        String[] stringArray2 = ern2.afxa;
        if (nArray != null) {
            for (int i = 0; i < nArray.length; ++i) {
                if (nArray[i] <= 0) continue;
                object2 = stringArray != null && i < stringArray.length && stringArray[i] != null ? stringArray[i] : "";
                object = stringArray2 != null && i < stringArray2.length && stringArray2[i] != null ? stringArray2[i] : "";
                String string = ((String)object2 + " " + (String)object).trim();
                this.phs.put(nArray[i], string);
            }
        }
        this.pht.clear();
        int[] nArray2 = ern2.afxb;
        object2 = ern2.afxc;
        object = ern2.afxd;
        if (nArray2 != null) {
            for (int i = 0; i < nArray2.length; ++i) {
                if (nArray2[i] <= 0) continue;
                String string = object2 != null && i < ((String[])object2).length && object2[i] != null ? object2[i] : "";
                String string2 = object != null && i < ((String[])object).length && object[i] != null ? object[i] : "";
                String string3 = (string + " " + string2).trim();
                this.pht.put(nArray2[i], string3);
            }
        }
        this.pid.say();
    }
}

