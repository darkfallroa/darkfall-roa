// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.interaction.quest.utils.QuestMarkerTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class cam
extends cgf {
    private final cbv nxx;
    private Map nxy = null;
    private final Map nxz = ner.rzt();
    private cap nya = null;
    private caq nyb = null;
    private cao nyc = null;
    private final Map nyd = ner.rzk();
    private final Map nye = ner.rzk();
    private int nyf = 0;
    private final Map nyg = ner.rzk();

    public cam(cbv cbv2) {
        this.nxx = cbv2;
    }

    public String aaa(cae cae2) {
        assert (cae2 != null);
        if (cae2 != null) {
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.nxy.get(cae2.fhb());
            assert (sFComplexQuestDefinitionNew != null);
            if (sFComplexQuestDefinitionNew != null) {
                SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(cae2.fgy());
                assert (sFSimpleQuestDefinitionNew != null);
                if (sFSimpleQuestDefinitionNew != null && sFSimpleQuestDefinitionNew.QuestEndNpcName != null) {
                    return sFSimpleQuestDefinitionNew.QuestEndNpcName;
                }
            }
        }
        return "";
    }

    public void aaa(cae cae2, SFGUID sFGUID, SFGUID sFGUID2, String string, boolean bl, int n) {
        if (this.abj(cae2.fgz(), cae2.fhb())) {
            return;
        }
        nhz nhz2 = new nhz(cae2, sFGUID2);
        this.nxz.put(cae2.fgw(), nhz2);
        this.aaa(cae2, sFGUID, string, n);
        this.aaa(cae2, bl);
    }

    public boolean adr(SFGUID sFGUID, SFGUID sFGUID2) {
        SFGUID sFGUID3 = null;
        for (Map.Entry entry : this.nxz.entrySet()) {
            cae cae2 = (cae)((nhz)entry.getValue()).getFirst();
            if (cae2 == null || !cae2.fhb().equals(sFGUID2) || !cae2.fgz().equals(sFGUID)) continue;
            sFGUID3 = (SFGUID)entry.getKey();
            break;
        }
        if (sFGUID3 == null) {
            return false;
        }
        this.nxz.remove(sFGUID3);
        this.nyg.remove(sFGUID3);
        return true;
    }

    public boolean abj(SFGUID sFGUID, SFGUID sFGUID2) {
        for (nhz nhz2 : this.nxz.values()) {
            cae cae2 = (cae)nhz2.getFirst();
            SFGUID sFGUID3 = cae2.fhb();
            SFGUID sFGUID4 = cae2.fgz();
            if (!sFGUID3.equals(sFGUID2) || !sFGUID4.equals(sFGUID)) continue;
            return true;
        }
        return false;
    }

    private void aaa(cae cae2, boolean bl) {
        caj caj2 = cae2.azu(cae2.fgy());
        if (caj2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "sendQuestInfoToPO() Quest For Questnumber: " + cae2.fgy() + " Is NULL!!");
            assert (false);
            return;
        }
        SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes = SFQuestDefinition$QuestTypes.getValueByOrdinal(caj2.fhk());
        SFGUID sFGUID = caj2.fhv();
        switch (sFQuestDefinition$QuestTypes) {
            case TALK_QUEST: {
                if (sFGUID == null) {
                    nhv.aav(5, "SFActiveQuestManager", "sendQuestInfoToPO() Target Vendor GUID is NULL for Quest :" + caj2.fhc());
                    assert (false);
                    return;
                }
                this.aaa(cae2, sFGUID, false);
                caj2.akf(true);
                List list = this.aaa(cae2, QuestMarkerTypes.QuestTalkMarkerType.ordinal());
                if (list != null && !list.isEmpty()) {
                    this.aaa((dyj)list.get(0), cae2);
                }
                this.aal(cae2);
                cae2.ajx(false);
                return;
            }
            case DELIVERY_QUEST: {
                List list;
                if (sFGUID == null) {
                    nhv.aav(5, "SFActiveQuestManager", "sendQuestInfoToPO() Target Vendor GUID is NULL for Quest :" + caj2.fhc());
                    assert (false);
                    return;
                }
                this.aaa(cae2, sFGUID, false);
                caj2.akf(true);
                if (!cae2.fhi()) {
                    this.aab(cae2);
                }
                if ((list = this.aaa(cae2, QuestMarkerTypes.QuestDeliveryMarkerType.ordinal())) != null && !list.isEmpty()) {
                    this.aaa((dyj)list.get(0), cae2);
                }
                this.aal(cae2);
                cae2.ajx(false);
                return;
            }
            case CREATE_OBJECT_QUEST: {
                if (bl) {
                    this.aaf(cae2);
                } else {
                    if (sFGUID == null) {
                        nhv.aav(5, "SFActiveQuestManager", "sendQuestInfoToPO() Target Vendor GUID is NULL for Quest :" + caj2.fhc());
                        assert (false);
                        return;
                    }
                    this.aaa(cae2, sFGUID, true);
                    caj2.akf(true);
                }
                List list = this.aaj(cae2);
                if (list != null) {
                    for (int i = 0; i < list.size(); ++i) {
                        this.aaa((dyj)list.get(i), cae2);
                    }
                }
                cae2.ajx(false);
                return;
            }
            case GATHER_QUEST: {
                assert (sFGUID != null);
                this.aae(cae2);
                List list = this.aaj(cae2);
                if (list != null) {
                    for (int i = 0; i < list.size(); ++i) {
                        this.aaa((dyj)list.get(i), cae2);
                    }
                }
                cae2.ajx(false);
                return;
            }
            case KILL_QUEST: {
                if (bl) {
                    this.aac(cae2);
                    List list = this.aaj(cae2);
                    if (list != null) {
                        for (int i = 0; i < list.size(); ++i) {
                            this.aaa((dyj)list.get(i), cae2);
                        }
                    }
                } else {
                    if (sFGUID == null) {
                        nhv.aav(5, "SFActiveQuestManager", "sendQuestInfoToPO() Target Vendor GUID is NULL for Quest :" + caj2.fhc());
                        assert (false);
                        return;
                    }
                    this.aaa(cae2, sFGUID, true);
                    caj2.akf(true);
                }
                cae2.ajx(false);
                return;
            }
            case USE_SKILL_ON_OBJECT_QUEST: {
                if (bl) {
                    this.aad(cae2);
                    List list = this.aaj(cae2);
                    if (list != null) {
                        for (int i = 0; i < list.size(); ++i) {
                            this.aaa((dyj)list.get(i), cae2);
                        }
                    }
                } else {
                    if (sFGUID == null) {
                        nhv.aav(5, "SFActiveQuestManager", "sendQuestInfoToPO() Target Vendor GUID is NULL for Quest :" + caj2.fhc());
                        assert (false);
                        return;
                    }
                    this.aaa(cae2, sFGUID, true);
                    caj2.akf(true);
                }
                cae2.ajx(false);
                return;
            }
        }
        assert (false) : "Unknown questtype " + caj2.getClass().getName();
    }

    private void aab(cae cae2) {
        if (cae2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "createDeliveryQuestItems() Complex Quest is NULL");
            assert (false);
            return;
        }
        caj caj2 = cae2.azu(cae2.fgy());
        if (caj2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "createDeliveryQuestItems() CurrentSimpleQuest for Number " + cae2.fgy() + " is NULL");
            assert (false);
            return;
        }
        if (caj2.fhk() == SFQuestDefinition$QuestTypes.DELIVERY_QUEST.ordinal()) {
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.nxy.get(cae2.fhb());
            if (sFComplexQuestDefinitionNew == null) {
                nhv.aav(5, "SFActiveQuestManager", "createDeliveryQuestItems() Complex Quest Definition For GUID " + String.valueOf(cae2.fhb()) + " is NULL!!");
                assert (false);
                return;
            }
            if (this.aaa((cag)caj2, sFComplexQuestDefinitionNew)) {
                return;
            }
            this.nya.aaa(cae2, sFComplexQuestDefinitionNew);
        }
    }

    private boolean aaa(cag cag2, SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew) {
        int[] nArray = cag2.fhp();
        if (nArray == null || nArray.length == 0) {
            return false;
        }
        int[] nArray2 = (int[])sFComplexQuestDefinitionNew.getStartRewards().bszv;
        if (nArray2 == null || nArray2.length == 0) {
            return false;
        }
        for (int n : nArray) {
            boolean bl = false;
            for (int n2 : nArray2) {
                if (n2 != n) continue;
                bl = true;
                break;
            }
            if (bl) continue;
            return false;
        }
        return true;
    }

    private void aac(cae cae2) {
        if (cae2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "registerKillQuestTargets() Complex Quest is NULL");
            assert (false);
            return;
        }
        caj caj2 = cae2.azu(cae2.fgy());
        if (caj2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "registerKillQuestTargets() CurrentSimpleQuest for Number " + cae2.fgy() + " is NULL");
            assert (false);
            return;
        }
        if (caj2.fhk() == SFQuestDefinition$QuestTypes.KILL_QUEST.ordinal()) {
            cai cai2 = (cai)caj2;
            Map map2 = cai2.fhs();
            Iterator iterator = map2.keySet().iterator();
            while (iterator.hasNext()) {
                int n = (Integer)iterator.next();
                gme gme2 = (gme)this.MessageDelegator.aap(10248, this.getGUID(), cae2.fgz());
                gme2.csk(n);
                gme2.arp(cae2.fgw());
                gme2.bii(cae2.fha());
                gme2.csd(1);
                this.MessageDelegator.abd(gme2);
            }
        }
    }

    private void aad(cae cae2) {
        if (cae2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "registerUseSkillOnObjectItems() Complex Quest is NULL");
            assert (false);
            return;
        }
        caj caj2 = cae2.azu(cae2.fgy());
        if (caj2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "registerUseSkillOnObjectItems() CurrentSimpleQuest for Number " + cae2.fgy() + " is NULL");
            assert (false);
            return;
        }
        if (caj2.fhk() == SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST.ordinal()) {
            cal cal2 = (cal)caj2;
            int n = cal2.getSkillResourceType();
            int n2 = cal2.fie();
            assert (n > 0);
            assert (n2 > 0);
            gmr gmr2 = (gmr)this.MessageDelegator.aap(10252, this.getGUID(), cae2.fgz());
            gmr2.bai(n);
            gmr2.baj(n2);
            gmr2.bii(cae2.fha());
            gmr2.arp(cae2.fgw());
            gmr2.csd(1);
            this.MessageDelegator.abd(gmr2);
        }
    }

    private void aae(cae cae2) {
        if (cae2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "registerGatheringObjects() Complex Quest is NULL");
            assert (false);
            return;
        }
        caj caj2 = cae2.azu(cae2.fgy());
        if (caj2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "registerGatheringObjects() Complex Quest for Number " + cae2.fgy() + " is NULL");
            assert (false);
            return;
        }
        if (caj2.fhk() == SFQuestDefinition$QuestTypes.GATHER_QUEST.ordinal()) {
            cah cah2 = (cah)caj2;
            Iterator iterator = cah2.fhq().keySet().iterator();
            while (iterator.hasNext()) {
                int n = (Integer)iterator.next();
                assert (n != -1);
                gma gma2 = (gma)this.MessageDelegator.aap(10254, this.getGUID(), cae2.fgz());
                gma2.csd(1);
                gma2.csg(n);
                gma2.bii(cae2.fha());
                gma2.arp(cae2.fgw());
                gma2.aye(cae2.fhi());
                this.MessageDelegator.abd(gma2);
            }
        }
    }

    private void aaf(cae cae2) {
        if (cae2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "registerObjectsForCreation() Complex Quest is NULL");
            assert (false);
            return;
        }
        caj caj2 = cae2.azu(cae2.fgy());
        if (caj2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "registerObjectsForCreation() CurrentSimpleQuest for number " + cae2.fgy() + " is NULL");
            assert (false);
            return;
        }
        if (caj2.fhk() == SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST.ordinal()) {
            caf caf2 = (caf)caj2;
            Iterator iterator = caf2.fhl().keySet().iterator();
            while (iterator.hasNext()) {
                int n = (Integer)iterator.next();
                assert (n > 0);
                glu glu2 = (glu)this.MessageDelegator.aap(10256, this.getGUID(), cae2.fgz());
                glu2.cse(n);
                glu2.bii(cae2.fha());
                glu2.arp(cae2.fgw());
                glu2.csd(1);
                this.MessageDelegator.abd(glu2);
            }
        }
    }

    public void aaa(cae cae2, cah cah2) {
        if (cae2 == null || cah2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "unregisterGatheringObjectTargets() ComplexQuest or GatherQuest is NULL");
            return;
        }
        Iterator iterator = cah2.fhq().keySet().iterator();
        while (iterator.hasNext()) {
            int n = (Integer)iterator.next();
            gma gma2 = (gma)this.MessageDelegator.aap(10254, this.getGUID(), cae2.fgz());
            gma2.csd(2);
            gma2.csg(n);
            gma2.bii(cae2.fha());
            gma2.arp(cae2.fgw());
            this.MessageDelegator.abd(gma2);
        }
    }

    public void aaa(cae cae2, caf caf2) {
        if (cae2 == null || caf2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "unregisterCreatedObjectTargets() ComplexQuest or CreateQuest is NULL");
            return;
        }
        Iterator iterator = caf2.fhl().keySet().iterator();
        while (iterator.hasNext()) {
            int n = (Integer)iterator.next();
            glu glu2 = (glu)this.MessageDelegator.aap(10256, this.getGUID(), cae2.fgz());
            glu2.csd(2);
            glu2.cse(n);
            glu2.bii(cae2.fha());
            glu2.arp(cae2.fgw());
            this.MessageDelegator.abd(glu2);
        }
    }

    public void aaa(cae cae2, SFGUID sFGUID, int[] nArray, int[] nArray2, gmp gmp2) {
        this.nyb.aac(cae2, sFGUID, nArray, nArray2, gmp2);
    }

    public void aab(cae cae2, SFGUID sFGUID, int[] nArray, int[] nArray2, gmp gmp2) {
        this.nyc.aac(cae2, sFGUID, nArray, nArray2, gmp2);
    }

    public void aqs(SFGUID sFGUID) {
        nhz nhz2 = (nhz)this.nxz.get(sFGUID);
        if (nhz2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "setActiveQuestSolved() No active quest with guid " + String.valueOf(sFGUID));
            assert (false);
            return;
        }
        cae cae2 = (cae)nhz2.getFirst();
        if (cae2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "setActiveQuestSolved() Pair null for quest with guid " + String.valueOf(sFGUID));
            assert (false);
            return;
        }
        caj caj2 = cae2.azu(cae2.fgy());
        if (caj2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "setActiveQuestSolved() No simple quest for quest guid " + String.valueOf(sFGUID) + " with index :" + cae2.fgy());
            assert (false);
            return;
        }
        caj2.akd(true);
    }

    public void abk(SFGUID sFGUID, SFGUID sFGUID2) {
        nhz nhz2 = (nhz)this.nxz.get(sFGUID);
        if (nhz2 == null) {
            assert (false);
            return;
        }
        cae cae2 = (cae)nhz2.getFirst();
        if (cae2 == null) {
            assert (false);
            return;
        }
        this.nya.aae(cae2, sFGUID2);
    }

    private void aaa(cae cae2, SFGUID sFGUID, String string, int n) {
        if (cae2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "sendSetQuestStateToActiveMessage() Complex Quest NULL.");
            assert (false);
            return;
        }
        caj caj2 = cae2.azu(cae2.fgy());
        if (caj2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "sendSetQuestStateToActiveMessage() No simple quest for quest guid " + String.valueOf(cae2.fhb()) + " with index :" + cae2.fgy());
            assert (false);
            return;
        }
        boolean bl = caj2.fhk() == SFQuestDefinition$QuestTypes.KILL_QUEST.ordinal() && caj2.fia();
        int n2 = cae2.fhb().getObjectGUID();
        SFGUID sFGUID2 = cae2.fgw();
        gmk gmk2 = (gmk)this.MessageDelegator.aap(10244, this.getGUID(), cae2.fgz());
        gmk2.csn(n2);
        gmk2.bij(sFGUID2);
        gmk2.bik(sFGUID);
        gmk2.ayf(bl);
        gmk2.alg(string);
        gmk2.csm(0);
        gmk2.cso(n);
        this.MessageDelegator.abd(gmk2);
    }

    public void aaa(cae cae2, SFGUID sFGUID) {
        if (cae2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "moveQuestFromActiveToSolved() Complex Quest NULL.");
            assert (false);
            return;
        }
        caj caj2 = cae2.azu(cae2.fgy());
        if (caj2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "moveQuestFromActiveToSolved() No simple quest for quest guid " + String.valueOf(cae2.fhb()) + " with index :" + cae2.fgy());
            assert (false);
            return;
        }
        boolean bl = caj2.fhk() == SFQuestDefinition$QuestTypes.KILL_QUEST.ordinal() && caj2.fia();
        int n = cae2.fhb().getObjectGUID();
        SFGUID sFGUID2 = cae2.fgw();
        gmk gmk2 = (gmk)this.MessageDelegator.aap(10244, this.getGUID(), cae2.fgz());
        gmk2.csn(n);
        gmk2.bik(sFGUID);
        gmk2.bij(sFGUID2);
        gmk2.ayf(bl);
        gmk2.csm(1);
        this.MessageDelegator.abd(gmk2);
    }

    public void aab(cae cae2, SFGUID sFGUID) {
        if (cae2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "moveQuestFromActiveToFailed() Complex Quest NULL.");
            assert (false);
            return;
        }
        caj caj2 = cae2.azu(cae2.fgy());
        if (caj2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "moveQuestFromActiveToFailed() No simple quest for quest guid " + String.valueOf(cae2.fhb()) + " with index :" + cae2.fgy());
            assert (false);
            return;
        }
        boolean bl = caj2.fhk() == SFQuestDefinition$QuestTypes.KILL_QUEST.ordinal() && caj2.fia();
        int n = cae2.fhb().getObjectGUID();
        SFGUID sFGUID2 = cae2.fgw();
        gmk gmk2 = (gmk)this.MessageDelegator.aap(10244, this.getGUID(), cae2.fgz());
        gmk2.csn(n);
        gmk2.bik(sFGUID);
        gmk2.bij(sFGUID2);
        gmk2.ayf(bl);
        gmk2.csm(2);
        this.MessageDelegator.abd(gmk2);
    }

    public void aac(cae cae2, SFGUID sFGUID) {
        if (cae2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "removeActiveQuest() Complex Quest NULL.");
            assert (false);
            return;
        }
        caj caj2 = cae2.azu(cae2.fgy());
        if (caj2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "removeActiveQuest() No simple quest for quest guid " + String.valueOf(cae2.fhb()) + " with index :" + cae2.fgy());
            assert (false);
            return;
        }
        boolean bl = caj2.fhk() == SFQuestDefinition$QuestTypes.KILL_QUEST.ordinal() && caj2.fia();
        int n = cae2.fhb().getObjectGUID();
        SFGUID sFGUID2 = cae2.fgw();
        gmk gmk2 = (gmk)this.MessageDelegator.aap(10244, this.getGUID(), cae2.fgz());
        gmk2.csn(n);
        gmk2.bik(sFGUID);
        gmk2.bij(sFGUID2);
        gmk2.ayf(bl);
        gmk2.csm(4);
        this.MessageDelegator.abd(gmk2);
    }

    public void aak(int n, SFGUID sFGUID, SFGUID sFGUID2) {
        gmk gmk2 = (gmk)this.MessageDelegator.aap(10244, this.getGUID(), sFGUID2);
        gmk2.csn(n);
        gmk2.bik(sFGUID);
        gmk2.csm(5);
        this.MessageDelegator.abd(gmk2);
    }

    public void aal(int n, SFGUID sFGUID, SFGUID sFGUID2) {
        gmk gmk2 = (gmk)this.MessageDelegator.aap(10244, this.getGUID(), sFGUID2);
        gmk2.csn(n);
        gmk2.bik(sFGUID);
        gmk2.csm(6);
        this.MessageDelegator.abd(gmk2);
    }

    public void aaa(cae cae2, SFGUID sFGUID, String string, SFGUID sFGUID2) {
        if (cae2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "sendSetComplexQuestActiveIndexMessage() Complex Quest NULL.");
            assert (false);
            return;
        }
        caj caj2 = cae2.azu(cae2.fgy());
        if (caj2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "sendSetComplexQuestActiveIndexMessage() No simple quest for quest guid " + String.valueOf(cae2.fhb()) + " with index :" + cae2.fgy());
            assert (false);
            return;
        }
        boolean bl = caj2.fhk() == SFQuestDefinition$QuestTypes.KILL_QUEST.ordinal() && caj2.fia();
        gmj gmj2 = (gmj)this.MessageDelegator.aap(10260, this.getGUID(), sFGUID2);
        gmj2.aigi = cae2.fhb().getObjectGUID();
        gmj2.ajjy = cae2.fgy();
        gmj2.gct = string;
        gmj2.ajjz = bl;
        gmj2.ajjx = sFGUID;
        gmj2.ComplexQuestGUID = cae2.fgw();
        this.MessageDelegator.abd(gmj2);
    }

    public void aag(cae cae2) {
        this.aaa(cae2, true);
    }

    public void abl(SFGUID sFGUID, SFGUID sFGUID2) {
        nhz nhz2 = (nhz)this.nxz.remove(sFGUID);
        if (nhz2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "deregisterComplexQuest() There is no entry in Active Map For ComplexQuestGUID " + String.valueOf(sFGUID) + " For PlayerGUID " + String.valueOf(sFGUID2));
            return;
        }
        cae cae2 = (cae)nhz2.getFirst();
        if (cae2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "deregisterComplexQuest() ERROR Quest for ComplexQuestGUID " + String.valueOf(sFGUID) + " for PlayerGUID " + String.valueOf(sFGUID2) + " is NULL");
            return;
        }
    }

    public void aqt(SFGUID sFGUID) {
        nhz nhz2 = (nhz)this.nxz.get(sFGUID);
        if (nhz2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "removeCurrentSubQuestAnnotations() There is no Active Quest With GUID " + String.valueOf(sFGUID));
            return;
        }
        cae cae2 = (cae)nhz2.getFirst();
        if (cae2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "removeCurrentSubQuestAnnotations() Active Quest With GUID " + String.valueOf(sFGUID) + " is NULL!!!");
            return;
        }
        this.aai(cae2);
    }

    private void aaa(dyj dyj2, cae cae2) {
        if (!dyj2.Visible) {
            return;
        }
        SFGUID sFGUID = cae2.fhb();
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.nxy.get(sFGUID);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(cae2.fgy());
        assert (dyj2.Caption != null);
        assert (dyj2.Position != null);
        if (dyj2.Caption != null && dyj2.Position != null && dyj2.Type != -1 && dyj2.Type != 0) {
            enm enm2 = (enm)this.MessageDelegator.aap(22785, this.getGUID(), cae2.fgz());
            enm2.Position = dyj2.Position;
            enm2.ResourceType = SFResourceConstants.bsb(dyj2.Type);
            enm2.gnq = dyj2.Caption;
            enm2.gnr = false;
            enm2.aigi = cae2.fhb().getObjectGUID();
            enm2.nhn = this.nyf;
            this.MessageDelegator.abd(enm2);
            this.nye.put(this.nyf, new nhz(sFSimpleQuestDefinitionNew.ID, cae2.fhb().getObjectGUID()));
            ++this.nyf;
        }
    }

    private void aah(cae cae2) {
        if (cae2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "removeTargetRewardSubQuestAnnotation() Complex Quest NULL.");
            assert (false);
            return;
        }
        SFGUID sFGUID = cae2.fhb();
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.nxy.get(sFGUID);
        if (sFComplexQuestDefinitionNew == null) {
            nhv.aav(5, "SFActiveQuestManager", "removeTargetRewardSubQuestAnnotation() ComplexQuestDef NULL.");
            assert (false);
            return;
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(cae2.fgy());
        if (sFComplexQuestDefinitionNew == null) {
            nhv.aav(5, "SFActiveQuestManager", "removeTargetRewardSubQuestAnnotation() SimpleDef NULL.");
            assert (false);
            return;
        }
        if (!this.nyd.isEmpty()) {
            for (SFGUID sFGUID2 : this.nyd.keySet()) {
                Map map2 = (Map)this.nyd.get(sFGUID2);
                if (map2 == null || map2.isEmpty()) continue;
                for (Integer n : map2.keySet()) {
                    nlc nlc2 = (nlc)map2.get(n);
                    int n2 = (Integer)nlc2.getFirst();
                    int n3 = (Integer)nlc2.slw();
                    int n4 = (Integer)nlc2.shb();
                    QuestMarkerTypes questMarkerTypes = SFResourceConstants.bsn(n4);
                    if (!sFGUID2.equals(cae2.fgz()) || n2 != sFSimpleQuestDefinitionNew.ID || n3 != cae2.fhb().getObjectGUID() || questMarkerTypes != QuestMarkerTypes.RewardMarkerType) continue;
                    this.aaa(n, n2, n3, sFGUID2);
                    return;
                }
            }
        }
    }

    private void aaa(int n, int n2, int n3, SFGUID sFGUID) {
        enq enq2 = (enq)this.MessageDelegator.aap(22786, this.getGUID(), sFGUID);
        enq2.afrk = n;
        enq2.nhn = this.nyf;
        this.MessageDelegator.abd(enq2);
        this.nye.put(this.nyf, new nhz(n2, n3));
        ++this.nyf;
    }

    private void aai(cae cae2) {
        if (this.nyd.isEmpty()) {
            return;
        }
        if (cae2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "removeAnnotationsFromMap() Complex Quest NULL.");
            assert (false);
            return;
        }
        SFGUID sFGUID = cae2.fhb();
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.nxy.get(sFGUID);
        if (sFComplexQuestDefinitionNew == null) {
            nhv.aav(5, "SFActiveQuestManager", "removeAnnotationsFromMap() ComplexQuestDef For ComplexQDefGUID " + String.valueOf(sFGUID) + " is NULL!!!");
            return;
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(cae2.fgy());
        if (sFSimpleQuestDefinitionNew == null) {
            nhv.aav(5, "SFActiveQuestManager", "removeAnnotationsFromMap() SimpleDef For Number " + cae2.fgy() + " And for ComplexQDefGUID " + String.valueOf(sFGUID) + " is NULL!!!");
            return;
        }
        for (Map.Entry entry : this.nyd.entrySet()) {
            SFGUID sFGUID2 = (SFGUID)entry.getKey();
            Map map2 = (Map)entry.getValue();
            for (Map.Entry entry2 : map2.entrySet()) {
                boolean bl;
                Integer n = (Integer)entry2.getKey();
                nlc nlc2 = (nlc)entry2.getValue();
                int n2 = (Integer)nlc2.getFirst();
                int n3 = (Integer)nlc2.slw();
                int n4 = (Integer)nlc2.shb();
                QuestMarkerTypes questMarkerTypes = SFResourceConstants.bsn(n4);
                boolean bl2 = questMarkerTypes == QuestMarkerTypes.RewardMarkerType;
                boolean bl3 = n3 == cae2.fhb().getObjectGUID();
                boolean bl4 = bl = n2 == sFSimpleQuestDefinitionNew.ID;
                boolean bl5 = sFGUID2.equals(cae2.fgz());
                if (!bl5 || !bl || !bl3 || bl2) continue;
                this.aaa(n, n2, n3, sFGUID2);
            }
        }
    }

    private void aaa(enr enr2) {
        SFGUID sFGUID = enr2.aej();
        int n = enr2.ago;
        int n2 = enr2.nhn;
        if (!this.nye.containsKey(n2)) {
            nhv.aav(5, "SFActiveQuestManager", "handleAnnotationResponseMessage MessageTag [" + n2 + "] Unknown");
            return;
        }
        nhz nhz2 = (nhz)this.nye.remove(n2);
        int n3 = (Integer)nhz2.bszv;
        int n4 = (Integer)nhz2.bszw;
        switch (n) {
            case 2: {
                if (this.nyd.containsKey(sFGUID)) {
                    ((Map)this.nyd.get(sFGUID)).put(enr2.dsi[0].ID, new nlc(n3, enr2.dsi[0].ResourceType, n4));
                } else {
                    Map map2 = ner.rzk();
                    map2.put(enr2.dsi[0].ID, new nlc(n3, enr2.dsi[0].ResourceType, n4));
                    this.nyd.put(enr2.aej(), map2);
                }
                return;
            }
            case 4: {
                nhv.aav(5, "SFActiveQuestManager", "handleAnnotationResponseMessage Add Annotation [" + n2 + "] Failed");
                return;
            }
            case 3: {
                if (!this.nyd.isEmpty()) {
                    Map map3 = (Map)this.nyd.get(sFGUID);
                    map3.remove(enr2.dsi[0].ID);
                    if (map3.isEmpty()) {
                        this.nyd.remove(sFGUID);
                    }
                }
                return;
            }
            case 5: {
                if (n == 5) {
                    nhv.aav(5, "SFActiveQuestManager", "handleAnnotationResponseMessage Remove Annotation [" + n2 + "] Failed");
                    return;
                }
                return;
            }
        }
        nhv.aav(5, "SFActiveQuestManager", "handleAnnotationResponseMessage Unknown Response Type [" + n + "]");
        assert (false) : "Unknown Response Type [" + n + "]";
    }

    private List aaa(cae cae2, int n) {
        if (cae2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "findAppropriateMarker() Complex Quest NULL.");
            assert (false);
            return null;
        }
        if (!QuestMarkerTypes.isValidOrdinal(n)) {
            nhv.aav(5, "SFActiveQuestManager", "findAppropriateMarker Invalid Marker Type [" + n + "]");
            return null;
        }
        SFGUID sFGUID = cae2.fhb();
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.nxy.get(sFGUID);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(cae2.fgy());
        return sFSimpleQuestDefinitionNew.getMarkers(n);
    }

    private void aal(cae cae2) {
        List list = this.aaj(cae2);
        if (list == null) {
            return;
        }
        for (int i = 0; i < list.size(); ++i) {
            this.aaa((dyj)list.get(i), cae2);
        }
    }

    private List aaj(cae cae2) {
        if (cae2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "findMarkers() Complex Quest NULL.");
            assert (false);
            return null;
        }
        SFGUID sFGUID = cae2.fhb();
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.nxy.get(sFGUID);
        if (sFComplexQuestDefinitionNew == null) {
            nhv.aav(5, "SFActiveQuestManager", "findMarkers() ComplexQuestDef NULL.");
            assert (false);
            return null;
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(cae2.fgy());
        if (sFSimpleQuestDefinitionNew == null) {
            nhv.aav(5, "SFActiveQuestManager", "findMarkers() SimpleDef NULL.");
            assert (false);
            return null;
        }
        return sFSimpleQuestDefinitionNew.getNonTargetVendorMarkers();
    }

    public boolean aaa(gmp gmp2) {
        SFGUID sFGUID = gmp2.llf();
        SFGUID sFGUID2 = gmp2.fio();
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        if (this.nyg.containsKey(sFGUID2)) {
            return false;
        }
        nhz nhz2 = (nhz)this.nxz.get(sFGUID2);
        if (nhz2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "verifyTargetQuestMessage() Quest :" + String.valueOf(sFGUID2) + " For target vendor : " + String.valueOf(sFGUID) + " Its not an ACTIVE QUEST!!!");
            assert (false);
            return false;
        }
        cae cae2 = (cae)nhz2.getFirst();
        if (cae2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "verifyTargetQuestMessage() COULD NOT FIND QUEST IN THE ACTIVE QUESTS. CAN NOT HAPPEN");
            assert (false);
            return false;
        }
        caj caj2 = cae2.azu(cae2.fgy());
        if (caj2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "verifyTargetQuestMessage() Quest For Number " + cae2.fgy() + " is NULL!!!!");
            assert (false);
            return false;
        }
        if (caj2.fhz()) {
            nhv.aav(5, "SFActiveQuestManager", "verifyTargetQuestMessage() This Quest is already solved!");
            return false;
        }
        SFGUID sFGUID3 = caj2.fhv();
        if (sFGUID3 == null) {
            nhv.aav(5, "SFActiveQuestManager", "verifyTargetQuestMessage() TargetQuestVendorGUID " + String.valueOf(sFGUID3) + " is NULL!!!");
            assert (false);
            return false;
        }
        if (!sFGUID3.equals(sFGUID)) {
            return false;
        }
        assert (SFQuestDefinition$QuestTypes.isValidOrdinal(caj2.fhk())) : "Can not happen.Update Code";
        SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes = SFQuestDefinition$QuestTypes.getValueByOrdinal(caj2.fhk());
        switch (sFQuestDefinition$QuestTypes) {
            case TALK_QUEST: 
            case DELIVERY_QUEST: {
                return true;
            }
            case KILL_QUEST: {
                cai cai2 = (cai)caj2;
                if (!cai2.fhu()) {
                    nhv.aav(5, "SFActiveQuestManager", "verifyTargetQuestMessage() Got a target verify for kill, but it wasn't finished");
                    return false;
                }
                return true;
            }
            case USE_SKILL_ON_OBJECT_QUEST: {
                cal cal2 = (cal)caj2;
                if (!cal2.fid()) {
                    nhv.aav(5, "SFActiveQuestManager", "verifyTargetQuestMessage() Got a Use Object Verify Message, but it wasn't finished");
                    return false;
                }
                return true;
            }
            case GATHER_QUEST: {
                cah cah2 = (cah)caj2;
                if (!cah2.fhm()) {
                    nhv.aav(5, "SFActiveQuestManager", "verifyTargetQuestMessage() Got a Gather Object Verify Message, but it wasn't finished");
                    return false;
                }
                return true;
            }
            case CREATE_OBJECT_QUEST: {
                caf caf2 = (caf)caj2;
                if (!caf2.fhm()) {
                    nhv.aav(5, "SFActiveQuestManager", "verifyTargetQuestMessage() Got a Create Object Verify Message, but it wasn't finished");
                    return false;
                }
                return true;
            }
        }
        nhv.aav(5, "SFActiveQuestManager", "verifyTargetQuestMessage() Unknown quest type! UPDATE CODE");
        assert (false);
        return true;
    }

    public void abm(SFGUID sFGUID, SFGUID sFGUID2) {
        this.nyg.put(sFGUID, sFGUID2);
    }

    public void aqu(SFGUID sFGUID) {
        SFGUID sFGUID2 = (SFGUID)this.nyg.remove(sFGUID);
        if (sFGUID2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "removeQuestFromVerificationProcess QuestGUID : " + String.valueOf(sFGUID) + " was not in verification process list");
        }
    }

    public boolean abi(SFGUID sFGUID, int n) {
        assert (sFGUID != null);
        nhz nhz2 = (nhz)this.nxz.get(sFGUID);
        if (nhz2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "verifyQuestMessage() No Entry For QuestGUID [" + String.valueOf(sFGUID) + "]");
            assert (false);
            return false;
        }
        cae cae2 = (cae)nhz2.getFirst();
        if (cae2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "verifyQuestMessage() COULD NOT FIND QUEST IN THE ACTIVE QUESTS. CAN NOT HAPPEN");
            assert (false);
            return false;
        }
        caj caj2 = cae2.azu(cae2.fgy());
        if (caj2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "verifyQuestMessage() QuestNumber [" + cae2.fgy() + "] In Complex Quest [" + cae2.fhc() + "] Doesn't Exist");
            assert (false);
            return false;
        }
        if (caj2.fhz()) {
            nhv.aav(5, "SFActiveQuestManager", "verifyQuestMessage() This Quest is already solved!");
            return false;
        }
        return true;
    }

    public boolean aqv(SFGUID sFGUID) {
        nhz nhz2 = (nhz)this.nxz.get(sFGUID);
        if (nhz2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "isLastQuest() COULD NOT FIND QUEST IN THE ACTIVE QUESTS. CAN NOT HAPPEN");
            assert (false);
            return true;
        }
        cae cae2 = (cae)nhz2.getFirst();
        if (cae2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "isLastQuest() Complex Quest NULL.");
            assert (false);
            return false;
        }
        int n = cae2.fgy();
        return ++n >= cae2.fgv();
    }

    public boolean aqw(SFGUID sFGUID) {
        nhz nhz2 = (nhz)this.nxz.get(sFGUID);
        if (nhz2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "advanceQuest() COULD NOT FIND QUEST IN THE ACTIVE QUESTS. CAN NOT HAPPEN");
            assert (false);
            return true;
        }
        cae cae2 = (cae)nhz2.getFirst();
        if (cae2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "advanceQuest() COULD NOT FIND QUEST IN THE ACTIVE QUESTS. CAN NOT HAPPEN");
            assert (false);
            return false;
        }
        int n = cae2.fgy();
        if (++n >= cae2.fgv()) {
            return false;
        }
        cae2.azt(n);
        return true;
    }

    public cae aqx(SFGUID sFGUID) {
        nhz nhz2 = (nhz)this.nxz.get(sFGUID);
        if (nhz2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "getComplexQuest() No Entry For QuestGUID " + String.valueOf(sFGUID));
            assert (false);
            return null;
        }
        cae cae2 = (cae)nhz2.getFirst();
        return cae2;
    }

    public void aaa(cae cae2, SFGUID sFGUID, boolean bl) {
        Object object;
        if (cae2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "registerTheTargetVendor() ComplexQuest is NULL");
            assert (false);
            return;
        }
        SFGUID sFGUID2 = cae2.fha();
        gmo gmo2 = (gmo)this.MessageDelegator.aap(10243, this.getGUID(), cae2.fgz());
        gmo2.bii(sFGUID2);
        gmo2.arp(cae2.fgw());
        gmo2.bil(sFGUID);
        gmo2.csd(1);
        this.MessageDelegator.abd(gmo2);
        if (!this.aam(cae2)) {
            object = (qei)this.MessageDelegator.aap(10274, this.getGUID(), cae2.fgz());
            ((qei)object).bjl(sFGUID);
            ((qei)object).ajd(true);
            this.MessageDelegator.abd((SFMessageBase)object);
        }
        if (bl) {
            object = this.aaa(cae2, QuestMarkerTypes.RewardMarkerType.ordinal());
            if (object == null) {
                nhv.aav(5, "SFActiveQuestManager", "registerTheTargetVendor() Target Reward Marker Doesn't EXIST!!!!!");
                return;
            }
            if (object.isEmpty()) {
                nhv.aav(5, "SFActiveQuestManager", "registerTheTargetVendor() Target Reward Marker Doesn't EXIST. List is empty");
                return;
            }
            this.aaa((dyj)object.get(0), cae2);
        }
    }

    private boolean aam(cae cae2) {
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.nxy.get(cae2.fhb());
        if (sFComplexQuestDefinitionNew == null) {
            return false;
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(cae2.fgy());
        return sFSimpleQuestDefinitionNew != null && sFSimpleQuestDefinitionNew.HideTurnInIcon;
    }

    public void aad(cae cae2, SFGUID sFGUID) {
        if (cae2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "unregisterTheTargetVendor() ComplexQuest is NULL");
            assert (false);
            return;
        }
        SFGUID sFGUID2 = cae2.fha();
        gmo gmo2 = (gmo)this.MessageDelegator.aap(10243, this.getGUID(), cae2.fgz());
        gmo2.bii(sFGUID2);
        gmo2.arp(cae2.fgw());
        gmo2.bil(sFGUID);
        gmo2.csd(2);
        this.MessageDelegator.abd(gmo2);
        qei qei2 = (qei)this.MessageDelegator.aap(10274, this.getGUID(), cae2.fgz());
        qei2.bjl(sFGUID);
        qei2.ajd(false);
        this.MessageDelegator.abd(qei2);
        this.aah(cae2);
    }

    public void aaa(caj caj2, cae cae2, SFGUID sFGUID) {
        Map map2;
        if (cae2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "cleanComplexQuestInfoFromSystem() ComplexQuest is NULL");
            assert (false);
            return;
        }
        if (caj2 == null) {
            nhv.aav(5, "SFActiveQuestManager", "cleanComplexQuestInfoFromSystem() CurrentActiveQuest is NULL");
            assert (false);
            return;
        }
        SFGUID sFGUID2 = cae2.fgw();
        SFGUID sFGUID3 = cae2.fgz();
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.nxy.get(cae2.fhb());
        Map map3 = map2 = sFComplexQuestDefinitionNew == null ? new HashMap() : sFComplexQuestDefinitionNew.getStartRewardCargo(cae2.fgy());
        if (map2.isEmpty()) {
            if (caj2.fhk() == SFQuestDefinition$QuestTypes.DELIVERY_QUEST.ordinal()) {
                this.abk(sFGUID2, sFGUID);
            }
        } else {
            Cloneable cloneable;
            int[] nArray;
            LinkedHashMap<Integer, Integer> linkedHashMap = new LinkedHashMap<Integer, Integer>(map2);
            int[] nArray2 = nArray = caj2 instanceof cag ? ((cag)caj2).fhp() : null;
            if (nArray != null) {
                cloneable = new HashMap();
                for (int n : nArray) {
                    Integer n2 = (Integer)cloneable.get(n);
                    cloneable.put(n, n2 == null ? 1 : n2 + 1);
                }
                for (Map.Entry entry : cloneable.entrySet()) {
                    Integer n = (Integer)linkedHashMap.get(entry.getKey());
                    if (n != null && n >= (Integer)entry.getValue()) continue;
                    linkedHashMap.put((Integer)entry.getKey(), (Integer)entry.getValue());
                }
            }
            cloneable = new ArrayList();
            Object object = linkedHashMap.entrySet().iterator();
            while (object.hasNext()) {
                Map.Entry entry = (Map.Entry)object.next();
                for (int i = 0; i < (Integer)entry.getValue(); ++i) {
                    cloneable.add((Integer)entry.getKey());
                }
            }
            this.nya.aaa(cae2, (Collection)((Object)cloneable), true);
        }
        if (caj2.fib()) {
            this.aad(cae2, caj2.fhv());
        }
        this.aqt(sFGUID2);
        this.abl(sFGUID2, sFGUID3);
        this.aqu(sFGUID2);
    }

    public void bqy(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        for (nhz nhz2 : this.nxz.values()) {
            SFGUID sFGUID2;
            caj caj2;
            cae cae2 = nhz2 == null ? null : (cae)nhz2.bszv;
            if (cae2 == null || !sFGUID.equals(cae2.fgz()) || (caj2 = cae2.azu(cae2.fgy())) == null || !caj2.fib() || this.aam(cae2) || (sFGUID2 = caj2.fhv()) == null) continue;
            qei qei2 = (qei)this.MessageDelegator.aap(10274, this.getGUID(), sFGUID);
            qei2.bjl(sFGUID2);
            qei2.ajd(true);
            this.MessageDelegator.abd(qei2);
        }
    }

    public void aqy(SFGUID sFGUID) {
        Map map2 = (Map)this.nyd.remove(sFGUID);
        if (map2 == null) {
            return;
        }
        ArrayList arrayList = ner.rzj();
        for (Integer n : map2.keySet()) {
            nlc nlc2 = (nlc)map2.get(n);
            if (arrayList.contains(nlc2.bszv)) continue;
            int n2 = (Integer)nlc2.bszx;
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n2);
            if (sFComplexQuestDefinitionNew == null) continue;
            SFGUID sFGUID2 = sFComplexQuestDefinitionNew.getQuestDefinitionGuid();
            Iterator iterator = this.nxz.values().iterator();
            boolean bl = false;
            block9: while (iterator.hasNext() && !bl) {
                nhz nhz2 = (nhz)iterator.next();
                cae cae2 = (cae)nhz2.bszv;
                if (!cae2.fhb().equals(sFGUID2) || !sFGUID.equals(cae2.fgz())) continue;
                arrayList.add((Integer)nlc2.bszv);
                bl = true;
                List list = null;
                caj caj2 = cae2.azu(cae2.fgy());
                int n3 = caj2.fhk();
                assert (SFQuestDefinition$QuestTypes.isValidOrdinal(n3));
                switch (SFQuestDefinition$QuestTypes.getValueByOrdinal(n3)) {
                    case TALK_QUEST: {
                        list = this.aaa(cae2, QuestMarkerTypes.QuestTalkMarkerType.ordinal());
                        if (list != null && !list.isEmpty()) {
                            this.aaa((dyj)list.get(0), cae2);
                        }
                        this.aal(cae2);
                        break;
                    }
                    case DELIVERY_QUEST: {
                        list = this.aaa(cae2, QuestMarkerTypes.QuestDeliveryMarkerType.ordinal());
                        if (list != null && !list.isEmpty()) {
                            this.aaa((dyj)list.get(0), cae2);
                        }
                        this.aal(cae2);
                        break;
                    }
                    case KILL_QUEST: {
                        int n4;
                        if (!caj2.fib()) {
                            list = this.aaj(cae2);
                            if (list == null) break;
                            for (n4 = 0; n4 < list.size(); ++n4) {
                                this.aaa((dyj)list.get(n4), cae2);
                            }
                            continue block9;
                        }
                        list = this.aaa(cae2, QuestMarkerTypes.RewardMarkerType.ordinal());
                        if (list == null) break;
                        this.aaa((dyj)list.get(0), cae2);
                        break;
                    }
                    case USE_SKILL_ON_OBJECT_QUEST: {
                        int n4;
                        if (!caj2.fib()) {
                            list = this.aaj(cae2);
                            if (list == null) break;
                            for (n4 = 0; n4 < list.size(); ++n4) {
                                this.aaa((dyj)list.get(n4), cae2);
                            }
                            continue block9;
                        }
                        list = this.aaa(cae2, QuestMarkerTypes.RewardMarkerType.ordinal());
                        if (list == null) break;
                        this.aaa((dyj)list.get(0), cae2);
                        break;
                    }
                    case GATHER_QUEST: {
                        int n4;
                        if (!caj2.fib()) {
                            list = this.aaj(cae2);
                            if (list == null) break;
                            for (n4 = 0; n4 < list.size(); ++n4) {
                                this.aaa((dyj)list.get(n4), cae2);
                            }
                            continue block9;
                        }
                        list = this.aaa(cae2, QuestMarkerTypes.RewardMarkerType.ordinal());
                        if (list == null) break;
                        this.aaa((dyj)list.get(0), cae2);
                        break;
                    }
                    case CREATE_OBJECT_QUEST: {
                        if (!caj2.fib() || (list = this.aaa(cae2, QuestMarkerTypes.RewardMarkerType.ordinal())) == null) break;
                        this.aaa((dyj)list.get(0), cae2);
                        break;
                    }
                }
            }
        }
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            this.nyb = new caq(this, this.nxx);
            this.nyc = new cao(this, this.nxx);
            this.nya = new cap(this);
            this.nyb.setGUID(this.MessageDelegator.kbu());
            this.nya.setGUID(this.MessageDelegator.kbu());
            this.nyc.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.nya);
            this.MessageDelegator.aaa(this.nyb);
            this.MessageDelegator.aaa(this.nyc);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 22788: {
                this.aaa((enr)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    public Map fif() {
        return this.nxz;
    }

    public void aam(Map map2) {
        this.nxy = map2;
    }

    @Override
    public void setScheduledForRemoval() {
        this.MessageDelegator.aoi(this.nya.getGUID());
        this.MessageDelegator.aoi(this.nyb.getGUID());
        this.MessageDelegator.aoi(this.nyc.getGUID());
    }
}

