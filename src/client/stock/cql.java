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
import spenefett.util.SFGamelogicInfo;

public class cql
extends cgf {
    private TreeMap qsx;
    private cqn qsy;
    private cqi qsz = null;
    private boolean qta = false;
    private final Map qtb = ner.rzk();
    private int qtc = 0;
    private final List qtd = ner.rzj();
    private final Map qte = ner.rzk();

    public void aaa(gge gge2) {
        Object object;
        SFGUID sFGUID = gge2.aej();
        cqi cqi2 = (cqi)this.qsx.get(sFGUID);
        if (cqi2 == null) {
            ggf ggf2 = (ggf)this.MessageDelegator.aap(19734, this.getGUID(), gge2.aej());
            ggf2.cib(SFPartyQuestOfferResults.YOU_ARE_NOT_A_MEMBER_IN_A_PARTY.ordinal());
            this.MessageDelegator.aab(gge2, ggf2);
            this.MessageDelegator.abd(ggf2);
            return;
        }
        if (this.qsx.size() == 0 || this.qsx.size() == 1 && this.qsx.containsKey(sFGUID)) {
            ggf ggf3 = (ggf)this.MessageDelegator.aap(19734, this.getGUID(), gge2.aej());
            ggf3.cib(SFPartyQuestOfferResults.YOUR_PARTY_DOES_NOT_HAVE_ANY_MEMBERS.ordinal());
            this.MessageDelegator.aab(gge2, ggf3);
            this.MessageDelegator.abd(ggf3);
            return;
        }
        if (this.qta) {
            ggf ggf4 = (ggf)this.MessageDelegator.aap(19734, this.getGUID(), gge2.aej());
            ggf4.cib(SFPartyQuestOfferResults.ALREADY_A_PENDING_QUEST_OFFER_IN_PARTY.ordinal());
            this.MessageDelegator.aab(gge2, ggf4);
            this.MessageDelegator.abd(ggf4);
            return;
        }
        Map map2 = ner.rzk();
        int[] nArray = gge2.ajby;
        SFGUID[] sFGUIDArray = gge2.ajbz;
        if (nArray == null || sFGUIDArray == null) {
            nhv.aav(5, "SFPartyQuestOfferManager", "handlePartyOfferQuestsRequestMessage() THIS CAN NOT HAPPEN.");
            return;
        }
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            SFGUID sFGUID2 = sFGUIDArray[i];
            int n = nArray[i];
            if (sFGUID2 == null) {
                nhv.aav(5, "SFPartyQuestOfferManager", "handlePartyOfferQuestsRequestMessage() VendorGUID == NULL from player " + String.valueOf(sFGUID));
                continue;
            }
            if (map2.containsKey(sFGUID2)) {
                ((List)map2.get(sFGUID2)).add(n);
                continue;
            }
            object = ner.rzj();
            object.add(n);
            map2.put(sFGUID2, object);
        }
        ArrayList arrayList = ner.dwb(sFGUIDArray.length);
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            SFGUID sFGUID3 = sFGUIDArray[i];
            if (sFGUID3 == null || arrayList.contains(sFGUID3)) continue;
            arrayList.add(sFGUID3);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.qta = true;
        this.qsz = cqi2;
        for (SFGUID sFGUID4 : this.qsx.keySet()) {
            object = (cqi)this.qsx.get(sFGUID4);
            if (sFGUID4.equals(sFGUID)) continue;
            for (int i = 0; i < arrayList.size(); ++i) {
                SFGUID sFGUID5 = (SFGUID)arrayList.get(i);
                fuh fuh2 = (fuh)this.MessageDelegator.aap(11787, this.getGUID(), sFGUID5);
                fuh2.blt(this.qtc);
                fuh2.aigb = sFGUID4;
                fuh2.aiga = true;
                fuh2.den = ((cqi)object).aek();
                fuh2.eeq = sFGUID4;
                fuh2.acom = true;
                this.MessageDelegator.abd(fuh2);
                this.qtb.put(this.qtc, new nhz(object, map2));
                ++this.qtc;
            }
        }
    }

    private void aab(fui fui2) {
        cbi[] cbiArray;
        int n = fui2.hqo();
        nhz nhz2 = (nhz)this.qtb.remove(n);
        if (nhz2 == null) {
            nhv.aav(5, "SFPartyQuestOfferManager", "handleInteractionPersonalizedQuestListResponseMessage() Request With MessageTag [" + n + "] Does not Exist");
            if (this.qtb.isEmpty() && this.qtd.isEmpty() && this.qte.isEmpty()) {
                nhv.aav(5, "SFPartyQuestOfferManager", "handleInteractionPersonalizedQuestListResponseMessage() There Is No Pending Quest Offers.UnLock");
                this.qta = false;
                this.qsz = null;
            }
            return;
        }
        cqi cqi2 = (cqi)nhz2.bszv;
        Map map2 = (Map)nhz2.bszw;
        SFGUID sFGUID = fui2.aej();
        List list = (List)map2.get(sFGUID);
        if (list == null || list.size() == 0) {
            if (this.qtb.isEmpty() && this.qtd.isEmpty() && this.qte.isEmpty()) {
                nhv.aav(5, "SFPartyQuestOfferManager", "handleInteractionPersonalizedQuestListResponseMessage() Response from unknown vendor");
                this.qta = false;
                this.qsz = null;
            }
            return;
        }
        int[] nArray = fui2.aigc;
        int[] nArray2 = fui2.aigd;
        if (nArray != null && nArray2 != null && nArray.length == nArray2.length) {
            for (int i = 0; i < nArray.length; ++i) {
                int n2 = nArray[i];
                if (!list.contains(n2)) continue;
                int n3 = nArray2[i];
                assert (SFQuestAcceptVerifyResults.isValidOrdinal(n3));
                SFQuestAcceptVerifyResults sFQuestAcceptVerifyResults = SFQuestAcceptVerifyResults.getValueByOrdinal(n3);
                switch (sFQuestAcceptVerifyResults) {
                    case PLAYER_ALREAD_GETTING_A_QUEST: {
                        n3 = SFPartyQuestOfferResults.PLAYER_ALREAD_GETTING_A_QUEST.ordinal();
                        break;
                    }
                    case QUEST_ALREADY_SOLVED: {
                        n3 = SFPartyQuestOfferResults.TARGET_PLAYER_QUEST_IS_ALREADY_SOLVED.ordinal();
                        break;
                    }
                    case QUEST_ALREADY_ACTIVE: {
                        n3 = SFPartyQuestOfferResults.TARGET_PLAYER_QUEST_IS_ALREADY_ACTIVE.ordinal();
                        break;
                    }
                    case PLAYER_DOES_NOT_MEET_REQUIREMENT_ALIGNMENT: 
                    case PLAYER_DOES_NOT_MEET_REQUIREMENT_GLORY_POINTS: 
                    case PLAYER_DOES_NOT_MEET_REQUIREMENT_PREQUISITE_QUESTS: 
                    case PLAYER_DOES_NOT_MEET_REQUIREMENT_SKILLS: 
                    case PLAYER_DOES_NOT_MEET_REQUIREMENT_RACE: 
                    case PLAYER_DOES_NOT_MEET_REQUIREMENTS: {
                        n3 = SFPartyQuestOfferResults.TARGET_PLAYER_DOES_NOT_MEET_REQS.ordinal();
                        break;
                    }
                    case MAX_ACTIVE_QUESTS_REACHED: {
                        n3 = SFPartyQuestOfferResults.TARGET_PLAYER_HAS_MAX_ACTIVE_QUESTS.ordinal();
                        break;
                    }
                    case PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE: {
                        n3 = SFPartyQuestOfferResults.TARGET_PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE.ordinal();
                        break;
                    }
                    case PLAYER_ALREADY_HAVE_A_TIME_LIMIT_QUEST_ACTIVE: {
                        n3 = SFPartyQuestOfferResults.TARGET_PLAYER_ALREADY_HAVE_A_TIME_LIMIT_QUEST_ACTIVE.ordinal();
                        break;
                    }
                    case QUEST_NEEDS_MORE_SOLVED_FACTION_QUESTS: {
                        n3 = SFPartyQuestOfferResults.TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_FACTION_QUESTS.ordinal();
                        break;
                    }
                    case QUEST_NEEDS_MORE_SOLVED_QUESTS: {
                        n3 = SFPartyQuestOfferResults.TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_QUESTS.ordinal();
                        break;
                    }
                    case PLAYER_HAS_ALREADY_A_TRAINING_QUEST: {
                        n3 = SFPartyQuestOfferResults.TARGET_PLAYER_HAS_ALREADY_A_TRAINING_QUEST.ordinal();
                        break;
                    }
                    case PLAYER_HAS_ALREADY_SOLVED_A_TRAINING_QUEST_FROM_OTHER_TILE: {
                        n3 = SFPartyQuestOfferResults.TARGET_PLAYER_HAS_ALREADY_SOLVED_A_TRAINING_QUEST_FROM_OTHER_TILE.ordinal();
                        break;
                    }
                    case QUEST_TIME_WINDOW_AVAILABILITY_ACTIVE: {
                        n3 = SFPartyQuestOfferResults.TARGET_QUEST_TIME_WINDOW_AVAILABILITY_ACTIVE.ordinal();
                        break;
                    }
                    default: {
                        n3 = SFPartyQuestOfferResults.TARGET_PLAYER_DOES_NOT_MEET_REQS.ordinal();
                    }
                }
                if (this.qsz == null) {
                    nhv.aav(5, "SFPartyQuestOfferManager", "handleInteractionPersonalizedQuestListResponseMessage() SourceMember == null");
                    nhv.aav(5, "SFPartyQuestOfferManager", "handleInteractionPersonalizedQuestListResponseMessage() PartyQuestOffered = " + this.qta);
                    if (this.qtb.isEmpty() && this.qtd.isEmpty() && this.qte.isEmpty()) {
                        this.qta = false;
                    }
                    return;
                }
                ggf ggf2 = (ggf)this.MessageDelegator.aap(19734, this.getGUID(), this.qsz.ego());
                ggf2.cib(n3);
                ggf2.blt(fui2.hqo());
                ggf2.aigi = n2;
                ggf2.dqz = cqi2.avw();
                ggf2.dra = cqi2.avy();
                this.MessageDelegator.abd(ggf2);
            }
        }
        if ((cbiArray = fui2.aige) == null || cbiArray.length == 0) {
            if (this.qtb.isEmpty() && this.qtd.isEmpty() && this.qte.isEmpty()) {
                this.qta = false;
                this.qsz = null;
            }
            return;
        }
        Map map3 = ner.rzk();
        for (cbi cbi2 : cbiArray) {
            int n4 = cbi2.getGUID().getObjectGUID();
            if (!list.contains(n4)) continue;
            map3.put(n4, cbi2);
        }
        if (!map3.isEmpty()) {
            this.aaa(cqi2, sFGUID, map3);
            return;
        }
        if (this.qtb.isEmpty() && this.qtd.isEmpty() && this.qte.isEmpty()) {
            this.qta = false;
            this.qsz = null;
        }
    }

    private void aaa(cqi cqi2, SFGUID sFGUID, Map map2) {
        block2: {
            Map map3 = (Map)this.qte.get(cqi2);
            if (map3 != null) {
                map3.put(sFGUID, map2);
            } else {
                map3 = ner.rzk();
                map3.put(sFGUID, map2);
                this.qte.put(cqi2, map3);
            }
            Iterator iterator = map2.entrySet().iterator();
            if (!iterator.hasNext()) break block2;
            Map.Entry entry = iterator.next();
            cbi cbi2 = (cbi)entry.getValue();
            this.aaa(cqi2, sFGUID, cbi2);
        }
    }

    private void aaa(cqi cqi2, SFGUID sFGUID, cbi cbi2) {
        if (this.qsz == null) {
            nhv.aav(5, "SFPartyQuestOfferManager", "sendQuestOfferToPlayer() SourceMember == null");
            nhv.aav(5, "SFPartyQuestOfferManager", "sendQuestOfferToPlayer() PartyQuestOffered = " + this.qta);
            if (this.qtb.isEmpty() && this.qtd.isEmpty() && this.qte.isEmpty()) {
                this.qta = false;
            }
            return;
        }
        this.qtd.add(cqi2.ego());
        SFGUID sFGUID2 = cbi2.getGUID();
        String string = cbi2.fix() != null ? cbi2.fix().fjh() : "";
        String string2 = cbi2.fiw() != null ? cbi2.fiw().fjh() : "";
        String string3 = this.qsz.avy();
        String string4 = this.qsz.avw();
        String string5 = cqi2.avy();
        String string6 = cqi2.avw();
        ggc ggc2 = (ggc)this.MessageDelegator.aap(19735, this.getGUID(), cqi2.ego());
        ggc2.ComplexQuestGUID = sFGUID2;
        ggc2.dra = string3;
        ggc2.dqz = string4;
        ggc2.ajbt = this.qsz.ego();
        ggc2.ajbu = sFGUID;
        ggc2.ajbv = string;
        ggc2.ajai = string2;
        ggc2.jik = this.qsy.getGUID();
        ggc2.acom = true;
        this.MessageDelegator.abd(ggc2);
    }

    private void aaa(ggd ggd2) {
        Object object;
        Iterator iterator;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        SFGUID sFGUID = ggd2.aej();
        if (!this.qtd.remove(sFGUID)) {
            if (this.qtb.isEmpty() && this.qtd.isEmpty() && this.qte.isEmpty()) {
                this.qta = false;
                this.qsz = null;
            }
            return;
        }
        if (this.qsz == null) {
            nhv.aav(5, "SFPartyQuestOfferManager", "handlePartyOfferQuestToPlayerResponseMessage() SourceMember == null");
            nhv.aav(5, "SFPartyQuestOfferManager", "handlePartyOfferQuestToPlayerResponseMessage() PartyQuestOffered = " + this.qta);
            if (this.qtb.isEmpty() && this.qtd.isEmpty() && this.qte.isEmpty()) {
                this.qta = false;
            }
            return;
        }
        String string = ggd2.ajai;
        int n = SFGamelogicInfo.sec().ast(string);
        assert (n != -1);
        boolean bl = false;
        Iterator iterator2 = this.qte.entrySet().iterator();
        while (iterator2.hasNext()) {
            Map.Entry entry = iterator2.next();
            cqi object6 = (cqi)entry.getKey();
            if (object6.ego().equals(sFGUID)) {
                object5 = (Map)entry.getValue();
                object4 = object5.entrySet().iterator();
                while (object4.hasNext()) {
                    Map.Entry entry2 = object4.next();
                    Map map2 = (Map)entry2.getValue();
                    object3 = map2.entrySet().iterator();
                    while (object3.hasNext()) {
                        object2 = object3.next();
                        iterator = (Integer)object2.getKey();
                        if ((Integer)((Object)iterator) != n) continue;
                        object3.remove();
                        object = (ggf)this.MessageDelegator.aap(19734, this.getGUID(), this.qsz.ego());
                        ((ggf)object).cib(ggd2.agn);
                        this.MessageDelegator.aab(ggd2, (SFMessageBase)object);
                        ((ggf)object).aigi = SFGamelogicInfo.sec().ast(ggd2.ajai);
                        ((ggf)object).dqz = ggd2.ajbx;
                        ((ggf)object).dra = ggd2.ajbw;
                        this.MessageDelegator.abd((SFMessageBase)object);
                        if (map2.isEmpty()) {
                            object4.remove();
                            if (object5.isEmpty()) {
                                iterator2.remove();
                            }
                        }
                        bl = true;
                        break;
                    }
                    if (!bl) continue;
                    break;
                }
            }
            if (!bl) continue;
            break;
        }
        if (this.qtb.isEmpty() && this.qtd.isEmpty() && this.qte.isEmpty()) {
            this.qta = false;
            this.qsz = null;
        } else {
            for (Map.Entry entry : this.qte.entrySet()) {
                object5 = (cqi)entry.getKey();
                if (!((cqi)object5).ego().equals(sFGUID)) continue;
                object4 = (Map)entry.getValue();
                for (Map.Entry entry3 : object4.entrySet()) {
                    object3 = (SFGUID)entry3.getKey();
                    object2 = (Map)entry3.getValue();
                    iterator = object2.entrySet().iterator();
                    if (!iterator.hasNext()) continue;
                    object = (Map.Entry)iterator.next();
                    this.aaa((cqi)object5, (SFGUID)object3, (cbi)object.getValue());
                    return;
                }
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.aaj((gxy)sFMessageBase);
                break;
            }
            case 11788: {
                this.aab((fui)sFMessageBase);
                break;
            }
            case 19736: {
                this.aaa((ggd)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaj(gxy gxy2) {
        int n = gxy2.akci;
        switch (n) {
            case 11787: {
                int n2 = gxy2.akcj;
                nhz nhz2 = (nhz)this.qtb.remove(n2);
                if (nhz2 == null) {
                    nhv.aav(5, "SFPartyQuestOfferManager", "handleSystemMessageErrorMessage() Request With MessageTag [" + n2 + "] Does not Exist");
                }
                if (!this.qtb.isEmpty() || !this.qtd.isEmpty() || !this.qte.isEmpty()) break;
                nhv.aav(5, "SFPartyQuestOfferManager", "handleSystemMessageErrorMessage() There Is No Pending Quest Offers.UnLock");
                this.qta = false;
                this.qsz = null;
                break;
            }
            case 19735: {
                SFGUID sFGUID = gxy2.lpe();
                if (!this.qtd.remove(sFGUID)) {
                    nhv.aav(5, "SFPartyQuestOfferManager", "handleSystemMessageErrorMessage() Quest Offer To Player [" + String.valueOf(sFGUID) + "] Does not Exist");
                }
                if (!this.qtb.isEmpty() || !this.qtd.isEmpty() || !this.qte.isEmpty()) break;
                nhv.aav(5, "SFPartyQuestOfferManager", "handleSystemMessageErrorMessage() There Is No Pending Quest Offers.UnLock");
                this.qta = false;
                this.qsz = null;
            }
        }
    }

    public void aaa(TreeMap treeMap) {
        this.qsx = treeMap;
    }

    public void aab(cqn cqn2) {
        this.qsy = cqn2;
    }
}

