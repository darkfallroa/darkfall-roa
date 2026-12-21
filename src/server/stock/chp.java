// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.party.SFPartyQuestOfferResults;
import spenefett.gamelogic.message.quest.SFQuestAcceptVerifyResults;
import spenefett.util.SFGUID;

public class chp
extends esw {
    private TreeMap dEJ;
    private hys dEK;
    private jcc dEL = null;
    private boolean dEM = false;
    private final Map dEN = kvs.cgz();
    private int dEO = 0;
    private final List dEP = kvs.cgy();
    private final Map dEQ = kvs.cgz();

    public void a(btd btd2) {
        Object object;
        SFGUID sFGUID = btd2.cC();
        jcc jcc2 = (jcc)this.dEJ.get(sFGUID);
        if (jcc2 == null) {
            jdg jdg2 = (jdg)this.MessageDelegator.a(19734, this.getGUID(), btd2.cC());
            jdg2.aM(SFPartyQuestOfferResults.YOU_ARE_NOT_A_MEMBER_IN_A_PARTY.ordinal());
            this.MessageDelegator.a(btd2, jdg2);
            this.MessageDelegator.w(jdg2);
            return;
        }
        if (this.dEJ.size() == 0 || this.dEJ.size() == 1 && this.dEJ.containsKey(sFGUID)) {
            jdg jdg3 = (jdg)this.MessageDelegator.a(19734, this.getGUID(), btd2.cC());
            jdg3.aM(SFPartyQuestOfferResults.YOUR_PARTY_DOES_NOT_HAVE_ANY_MEMBERS.ordinal());
            this.MessageDelegator.a(btd2, jdg3);
            this.MessageDelegator.w(jdg3);
            return;
        }
        if (this.dEM) {
            jdg jdg4 = (jdg)this.MessageDelegator.a(19734, this.getGUID(), btd2.cC());
            jdg4.aM(SFPartyQuestOfferResults.ALREADY_A_PENDING_QUEST_OFFER_IN_PARTY.ordinal());
            this.MessageDelegator.a(btd2, jdg4);
            this.MessageDelegator.w(jdg4);
            return;
        }
        Map map2 = kvs.cgz();
        int[] nArray = btd2.cPL;
        SFGUID[] sFGUIDArray = btd2.cPM;
        if (nArray == null || sFGUIDArray == null) {
            dkh.c(5, "SFPartyQuestOfferManager", "handlePartyOfferQuestsRequestMessage() THIS CAN NOT HAPPEN.");
            return;
        }
        for (int i2 = 0; i2 < sFGUIDArray.length; ++i2) {
            SFGUID sFGUID2 = sFGUIDArray[i2];
            int n2 = nArray[i2];
            if (sFGUID2 == null) {
                dkh.c(5, "SFPartyQuestOfferManager", "handlePartyOfferQuestsRequestMessage() VendorGUID == NULL from player " + sFGUID);
                continue;
            }
            if (map2.containsKey(sFGUID2)) {
                ((List)map2.get(sFGUID2)).add(n2);
                continue;
            }
            object = kvs.cgy();
            object.add(n2);
            map2.put(sFGUID2, object);
        }
        ArrayList arrayList = kvs.Il(sFGUIDArray.length);
        for (int i3 = 0; i3 < sFGUIDArray.length; ++i3) {
            SFGUID sFGUID3 = sFGUIDArray[i3];
            if (sFGUID3 == null || arrayList.contains(sFGUID3)) continue;
            arrayList.add(sFGUID3);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.dEM = true;
        this.dEL = jcc2;
        for (SFGUID sFGUID4 : this.dEJ.keySet()) {
            object = (jcc)this.dEJ.get(sFGUID4);
            if (sFGUID4.equals(sFGUID)) continue;
            for (int i4 = 0; i4 < arrayList.size(); ++i4) {
                SFGUID sFGUID5 = (SFGUID)arrayList.get(i4);
                ipz ipz2 = (ipz)this.MessageDelegator.a(11787, this.getGUID(), sFGUID5);
                ipz2.j(this.dEO);
                ipz2.jdL = sFGUID4;
                ipz2.jdK = true;
                ipz2.mu = ((jcc)object).cD();
                ipz2.mv = sFGUID4;
                ipz2.jse = true;
                this.MessageDelegator.w(ipz2);
                this.dEN.put(this.dEO, new gms(object, map2));
                ++this.dEO;
            }
        }
    }

    private void b(bif bif2) {
        ffu[] ffuArray;
        int n2 = bif2.ac();
        gms gms2 = (gms)this.dEN.remove(n2);
        if (gms2 == null) {
            dkh.c(5, "SFPartyQuestOfferManager", "handleInteractionPersonalizedQuestListResponseMessage() Request With MessageTag [" + n2 + "] Does not Exist");
            if (this.dEN.isEmpty() && this.dEP.isEmpty() && this.dEQ.isEmpty()) {
                dkh.c(5, "SFPartyQuestOfferManager", "handleInteractionPersonalizedQuestListResponseMessage() There Is No Pending Quest Offers.UnLock");
                this.dEM = false;
                this.dEL = null;
            }
            return;
        }
        jcc jcc2 = (jcc)gms2.fGI;
        Map map2 = (Map)gms2.fGJ;
        SFGUID sFGUID = bif2.cC();
        List list = (List)map2.get(sFGUID);
        if (list == null || list.size() == 0) {
            if (this.dEN.isEmpty() && this.dEP.isEmpty() && this.dEQ.isEmpty()) {
                dkh.c(5, "SFPartyQuestOfferManager", "handleInteractionPersonalizedQuestListResponseMessage() Response from unknown vendor");
                this.dEM = false;
                this.dEL = null;
            }
            return;
        }
        int[] nArray = bif2.ctT;
        int[] nArray2 = bif2.ctU;
        if (nArray != null && nArray2 != null && nArray.length == nArray2.length) {
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                int n3 = nArray[i2];
                if (!list.contains(n3)) continue;
                int n4 = nArray2[i2];
                assert (SFQuestAcceptVerifyResults.isValidOrdinal(n4));
                SFQuestAcceptVerifyResults sFQuestAcceptVerifyResults = SFQuestAcceptVerifyResults.getValueByOrdinal(n4);
                switch (sFQuestAcceptVerifyResults) {
                    case PLAYER_ALREAD_GETTING_A_QUEST: {
                        n4 = SFPartyQuestOfferResults.PLAYER_ALREAD_GETTING_A_QUEST.ordinal();
                        break;
                    }
                    case QUEST_ALREADY_SOLVED: {
                        n4 = SFPartyQuestOfferResults.TARGET_PLAYER_QUEST_IS_ALREADY_SOLVED.ordinal();
                        break;
                    }
                    case QUEST_ALREADY_ACTIVE: {
                        n4 = SFPartyQuestOfferResults.TARGET_PLAYER_QUEST_IS_ALREADY_ACTIVE.ordinal();
                        break;
                    }
                    case PLAYER_DOES_NOT_MEET_REQUIREMENT_ALIGNMENT: 
                    case PLAYER_DOES_NOT_MEET_REQUIREMENT_GLORY_POINTS: 
                    case PLAYER_DOES_NOT_MEET_REQUIREMENT_PREQUISITE_QUESTS: 
                    case PLAYER_DOES_NOT_MEET_REQUIREMENT_SKILLS: 
                    case PLAYER_DOES_NOT_MEET_REQUIREMENT_RACE: 
                    case PLAYER_DOES_NOT_MEET_REQUIREMENTS: {
                        n4 = SFPartyQuestOfferResults.TARGET_PLAYER_DOES_NOT_MEET_REQS.ordinal();
                        break;
                    }
                    case MAX_ACTIVE_QUESTS_REACHED: {
                        n4 = SFPartyQuestOfferResults.TARGET_PLAYER_HAS_MAX_ACTIVE_QUESTS.ordinal();
                        break;
                    }
                    case PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE: {
                        n4 = SFPartyQuestOfferResults.TARGET_PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE.ordinal();
                        break;
                    }
                    case PLAYER_ALREADY_HAVE_A_TIME_LIMIT_QUEST_ACTIVE: {
                        n4 = SFPartyQuestOfferResults.TARGET_PLAYER_ALREADY_HAVE_A_TIME_LIMIT_QUEST_ACTIVE.ordinal();
                        break;
                    }
                    case QUEST_NEEDS_MORE_SOLVED_FACTION_QUESTS: {
                        n4 = SFPartyQuestOfferResults.TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_FACTION_QUESTS.ordinal();
                        break;
                    }
                    case QUEST_NEEDS_MORE_SOLVED_QUESTS: {
                        n4 = SFPartyQuestOfferResults.TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_QUESTS.ordinal();
                        break;
                    }
                    case PLAYER_HAS_ALREADY_A_TRAINING_QUEST: {
                        n4 = SFPartyQuestOfferResults.TARGET_PLAYER_HAS_ALREADY_A_TRAINING_QUEST.ordinal();
                        break;
                    }
                    case PLAYER_HAS_ALREADY_SOLVED_A_TRAINING_QUEST_FROM_OTHER_TILE: {
                        n4 = SFPartyQuestOfferResults.TARGET_PLAYER_HAS_ALREADY_SOLVED_A_TRAINING_QUEST_FROM_OTHER_TILE.ordinal();
                        break;
                    }
                    case QUEST_TIME_WINDOW_AVAILABILITY_ACTIVE: {
                        n4 = SFPartyQuestOfferResults.TARGET_QUEST_TIME_WINDOW_AVAILABILITY_ACTIVE.ordinal();
                        break;
                    }
                    default: {
                        n4 = SFPartyQuestOfferResults.TARGET_PLAYER_DOES_NOT_MEET_REQS.ordinal();
                    }
                }
                if (this.dEL == null) {
                    dkh.c(5, "SFPartyQuestOfferManager", "handleInteractionPersonalizedQuestListResponseMessage() SourceMember == null");
                    dkh.c(5, "SFPartyQuestOfferManager", "handleInteractionPersonalizedQuestListResponseMessage() PartyQuestOffered = " + this.dEM);
                    if (this.dEN.isEmpty() && this.dEP.isEmpty() && this.dEQ.isEmpty()) {
                        this.dEM = false;
                    }
                    return;
                }
                jdg jdg2 = (jdg)this.MessageDelegator.a(19734, this.getGUID(), this.dEL.YO());
                jdg2.aM(n4);
                jdg2.j(bif2.ac());
                jdg2.edd = n3;
                jdg2.kV = jcc2.us();
                jdg2.kW = jcc2.ut();
                this.MessageDelegator.w(jdg2);
            }
        }
        if ((ffuArray = bif2.ctV) == null || ffuArray.length == 0) {
            if (this.dEN.isEmpty() && this.dEP.isEmpty() && this.dEQ.isEmpty()) {
                this.dEM = false;
                this.dEL = null;
            }
            return;
        }
        Map map3 = kvs.cgz();
        for (ffu ffu2 : ffuArray) {
            int n5 = ffu2.getGUID().getObjectGUID();
            if (!list.contains(n5)) continue;
            map3.put(n5, ffu2);
        }
        if (!map3.isEmpty()) {
            this.a(jcc2, sFGUID, map3);
            return;
        }
        if (this.dEN.isEmpty() && this.dEP.isEmpty() && this.dEQ.isEmpty()) {
            this.dEM = false;
            this.dEL = null;
        }
    }

    private void a(jcc jcc2, SFGUID sFGUID, Map map2) {
        block2: {
            Map map3 = (Map)this.dEQ.get(jcc2);
            if (map3 != null) {
                map3.put(sFGUID, map2);
            } else {
                map3 = kvs.cgz();
                map3.put(sFGUID, map2);
                this.dEQ.put(jcc2, map3);
            }
            Iterator iterator = map2.entrySet().iterator();
            if (!iterator.hasNext()) break block2;
            Map.Entry entry = iterator.next();
            ffu ffu2 = (ffu)entry.getValue();
            this.a(jcc2, sFGUID, ffu2);
        }
    }

    private void a(jcc jcc2, SFGUID sFGUID, ffu ffu2) {
        if (this.dEL == null) {
            dkh.c(5, "SFPartyQuestOfferManager", "sendQuestOfferToPlayer() SourceMember == null");
            dkh.c(5, "SFPartyQuestOfferManager", "sendQuestOfferToPlayer() PartyQuestOffered = " + this.dEM);
            if (this.dEN.isEmpty() && this.dEP.isEmpty() && this.dEQ.isEmpty()) {
                this.dEM = false;
            }
            return;
        }
        this.dEP.add(jcc2.YO());
        SFGUID sFGUID2 = ffu2.getGUID();
        String string = ffu2.aOv() != null ? ffu2.aOv().h() : "";
        String string2 = ffu2.aOu() != null ? ffu2.aOu().h() : "";
        String string3 = this.dEL.ut();
        String string4 = this.dEL.us();
        String string5 = jcc2.ut();
        String string6 = jcc2.us();
        egb egb2 = (egb)this.MessageDelegator.a(19735, this.getGUID(), jcc2.YO());
        egb2.ComplexQuestGUID = sFGUID2;
        egb2.kW = string3;
        egb2.kV = string4;
        egb2.eDc = this.dEL.YO();
        egb2.fjh = sFGUID;
        egb2.fji = string;
        egb2.eDb = string2;
        egb2.UY = this.dEK.getGUID();
        egb2.jse = true;
        this.MessageDelegator.w(egb2);
    }

    private void a(dsx dsx2) {
        Object object;
        Iterator iterator;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        SFGUID sFGUID = dsx2.cC();
        if (!this.dEP.remove(sFGUID)) {
            if (this.dEN.isEmpty() && this.dEP.isEmpty() && this.dEQ.isEmpty()) {
                this.dEM = false;
                this.dEL = null;
            }
            return;
        }
        if (this.dEL == null) {
            dkh.c(5, "SFPartyQuestOfferManager", "handlePartyOfferQuestToPlayerResponseMessage() SourceMember == null");
            dkh.c(5, "SFPartyQuestOfferManager", "handlePartyOfferQuestToPlayerResponseMessage() PartyQuestOffered = " + this.dEM);
            if (this.dEN.isEmpty() && this.dEP.isEmpty() && this.dEQ.isEmpty()) {
                this.dEM = false;
            }
            return;
        }
        String string = dsx2.eDb;
        int n2 = hsj.bwE().hU(string);
        assert (n2 != -1);
        boolean bl2 = false;
        Iterator iterator2 = this.dEQ.entrySet().iterator();
        while (iterator2.hasNext()) {
            Map.Entry entry = iterator2.next();
            jcc object6 = (jcc)entry.getKey();
            if (object6.YO().equals(sFGUID)) {
                object5 = (Map)entry.getValue();
                object4 = object5.entrySet().iterator();
                while (object4.hasNext()) {
                    Map.Entry entry2 = object4.next();
                    Map map2 = (Map)entry2.getValue();
                    object3 = map2.entrySet().iterator();
                    while (object3.hasNext()) {
                        object2 = object3.next();
                        iterator = (Integer)object2.getKey();
                        if ((Integer)((Object)iterator) != n2) continue;
                        object3.remove();
                        object = (jdg)this.MessageDelegator.a(19734, this.getGUID(), this.dEL.YO());
                        ((jdg)object).aM(dsx2.cW);
                        this.MessageDelegator.a(dsx2, (SFMessageBase)object);
                        ((jdg)object).edd = hsj.bwE().hU(dsx2.eDb);
                        ((jdg)object).kV = dsx2.eDe;
                        ((jdg)object).kW = dsx2.eDd;
                        this.MessageDelegator.w((SFMessageBase)object);
                        if (map2.isEmpty()) {
                            object4.remove();
                            if (object5.isEmpty()) {
                                iterator2.remove();
                            }
                        }
                        bl2 = true;
                        break;
                    }
                    if (!bl2) continue;
                    break;
                }
            }
            if (!bl2) continue;
            break;
        }
        if (this.dEN.isEmpty() && this.dEP.isEmpty() && this.dEQ.isEmpty()) {
            this.dEM = false;
            this.dEL = null;
        } else {
            for (Map.Entry entry : this.dEQ.entrySet()) {
                object5 = (jcc)entry.getKey();
                if (!((jcc)object5).YO().equals(sFGUID)) continue;
                object4 = (Map)entry.getValue();
                for (Map.Entry entry3 : object4.entrySet()) {
                    object3 = (SFGUID)entry3.getKey();
                    object2 = (Map)entry3.getValue();
                    iterator = object2.entrySet().iterator();
                    if (!iterator.hasNext()) continue;
                    object = (Map.Entry)iterator.next();
                    this.a((jcc)object5, (SFGUID)object3, (ffu)object.getValue());
                    return;
                }
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.e((lpv)sFMessageBase);
                break;
            }
            case 11788: {
                this.b((bif)sFMessageBase);
                break;
            }
            case 19736: {
                this.a((dsx)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void e(lpv lpv2) {
        int n2 = lpv2.lqO;
        switch (n2) {
            case 11787: {
                int n3 = lpv2.lqP;
                gms gms2 = (gms)this.dEN.remove(n3);
                if (gms2 == null) {
                    dkh.c(5, "SFPartyQuestOfferManager", "handleSystemMessageErrorMessage() Request With MessageTag [" + n3 + "] Does not Exist");
                }
                if (!this.dEN.isEmpty() || !this.dEP.isEmpty() || !this.dEQ.isEmpty()) break;
                dkh.c(5, "SFPartyQuestOfferManager", "handleSystemMessageErrorMessage() There Is No Pending Quest Offers.UnLock");
                this.dEM = false;
                this.dEL = null;
                break;
            }
            case 19735: {
                SFGUID sFGUID = lpv2.cpd();
                if (!this.dEP.remove(sFGUID)) {
                    dkh.c(5, "SFPartyQuestOfferManager", "handleSystemMessageErrorMessage() Quest Offer To Player [" + sFGUID + "] Does not Exist");
                }
                if (!this.dEN.isEmpty() || !this.dEP.isEmpty() || !this.dEQ.isEmpty()) break;
                dkh.c(5, "SFPartyQuestOfferManager", "handleSystemMessageErrorMessage() There Is No Pending Quest Offers.UnLock");
                this.dEM = false;
                this.dEL = null;
            }
        }
    }

    public void a(TreeMap treeMap) {
        this.dEJ = treeMap;
    }

    public void a(hys hys2) {
        this.dEK = hys2;
    }
}

