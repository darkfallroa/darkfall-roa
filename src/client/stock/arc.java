// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class arc
extends cgf {
    private static final String gci = "SFQuestPersistenceJournalAdapter";
    private final aqw gcj;
    private final cay gck = new cay();
    private final Map gcl = ner.rzk();
    private final Map gcm = ner.rzk();
    private final Map gcn = ner.rzk();
    private final Map gco = ner.rzk();
    private SFGUID dbz;
    private SFGUID gcp;
    public static final String cmcs = "quest_progress_guard_break";

    public arc(aqw aqw2) {
        this.gcj = aqw2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 10272: {
                gls gls2 = (gls)sFMessageBase;
                if (this.aaa(gls2)) {
                    this.aab(gls2);
                    break;
                }
                this.aac(gls2);
                break;
            }
            case 10265: {
                this.aaa((gmd)sFMessageBase);
                break;
            }
            case 10245: {
                this.aaa((gml)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            case 10270: {
                this.aaa((glx)sFMessageBase);
                break;
            }
            default: {
                nhv.acv(gci, String.format("Unhandled message type: " + sFMessageBase.kor(), new Object[0]));
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private boolean aaa(gls gls2) {
        switch (gls2.ljy()) {
            case 0: 
            case 1: 
            case 5: {
                return false;
            }
            case 2: 
            case 3: 
            case 4: {
                return true;
            }
        }
        return true;
    }

    private void aab(gls gls2) {
        int n = gls2.hqo();
        this.gcl.put(n, gls2);
        this.akd(n);
    }

    private void aac(gls gls2) {
        switch (gls2.ljy()) {
            case 0: {
                this.aad(gls2);
                return;
            }
            case 1: {
                this.aae(gls2);
                return;
            }
            case 2: {
                this.aaf(gls2);
                return;
            }
            case 3: {
                this.aag(gls2);
                return;
            }
            case 4: {
                this.aah(gls2);
                return;
            }
            case 5: {
                this.aai(gls2);
                return;
            }
        }
        nhv.acz(gci, String.format("Unhandled client request of sub type: %d", gls2.ljy()));
    }

    public void aad(gls gls2) {
        gmc gmc2 = this.abg(8, gls2.hqo());
        gmc2.blt(gls2.hqo());
        this.gcj.receiveMessage(gmc2);
    }

    public void aae(gls gls2) {
        gmc gmc2 = this.abg(9, gls2.hqo());
        gmc2.blt(gls2.hqo());
        this.gcj.receiveMessage(gmc2);
    }

    private void aaf(gls gls2) {
        String string = gls2.ljz();
        gmc gmc2 = this.abg(7, gls2.hqo());
        gmc2.avz(string);
        this.gcj.receiveMessage(gmc2);
    }

    private void aag(gls gls2) {
        String string = gls2.ljz();
        int n = gls2.lka();
        glw glw2 = (glw)this.MessageDelegator.aap(10269, this.getGUID(), this.gcj.getGUID());
        glw2.afxe = n;
        glw2.afxf = 20;
        glw2.ajia = string;
        this.gco.put(glw2.hqo(), glw2);
        this.gcj.receiveMessage(glw2);
    }

    private void aah(gls gls2) {
        int n = gls2.lkb();
        if (SFGamelogicInfo.sec().cgh(n)) {
            return;
        }
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n);
        if (sFComplexQuestDefinitionNew == null) {
            return;
        }
        gmc gmc2 = this.abg(10, gls2.hqo());
        gmc2.awa(sFComplexQuestDefinitionNew.Name);
        this.MessageDelegator.abd(gmc2);
    }

    private void aai(gls gls2) {
        int n = gls2.lkb();
        if (SFGamelogicInfo.sec().cgh(n)) {
            return;
        }
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n);
        if (sFComplexQuestDefinitionNew == null) {
            return;
        }
        int n2 = gls2.lkc();
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n2);
        if (sFSimpleQuestDefinitionNew == null) {
            return;
        }
        gmk gmk2 = (gmk)this.MessageDelegator.aap(10244, this.getGUID(), this.dbz);
        gmk2.csm(3);
        gmk2.ayf(sFSimpleQuestDefinitionNew.SurvivalMode);
        gmk2.csn(n);
        gmk2.cso(n2);
        this.MessageDelegator.abd(gmk2);
    }

    private void aaa(gmd gmd2) {
        gmc gmc2 = (gmc)this.gcn.remove(gmd2.hqo());
        if (gmc2 == null) {
            nhv.acz(gci, String.format("handleQuestInfoResponseMessage: Received a response with message tag %d, but stored request with that tag was not found!", gmd2.hqo()));
            return;
        }
        switch (gmc2.lkw()) {
            case 8: {
                this.aac(gmc2, gmd2);
                break;
            }
            case 9: {
                this.aad(gmc2, gmd2);
                break;
            }
            case 7: {
                this.aae(gmc2, gmd2);
                break;
            }
            case 10: {
                this.aaf(gmc2, gmd2);
                break;
            }
            default: {
                nhv.acz(gci, String.format("handleQuestInfoResponseMessage: Unhandled info request type %d", gmc2.lkw()));
            }
        }
    }

    private void aac(gmc gmc2, gmd gmd2) {
        glt glt2 = this.ake(0);
        glt2.abz(gmd2.ajjt);
        this.MessageDelegator.abd(glt2);
    }

    private void aad(gmc gmc2, gmd gmd2) {
        glt glt2 = this.ake(1);
        glt2.aca(gmd2.ajjt);
        this.MessageDelegator.abd(glt2);
    }

    private void aaa(glx glx2) {
        glw glw2 = (glw)this.gco.remove(glx2.hqo());
        if (glw2 == null) {
            return;
        }
        String string = glw2.ajia;
        car car2 = (car)this.gcm.remove(glx2.hqo());
        int[] nArray = glx2.ajit;
        int n = nArray == null ? 0 : glx2.ajis;
        glt glt2 = this.ake(3);
        glt2.avz(string);
        glt2.csb(nArray == null ? 0 : nArray.length);
        glt2.crz(n);
        Integer n2 = (Integer)SFGamelogicInfo.sep().get(string);
        glt2.csa(n2);
        if (nArray != null) {
            glt2.aaa(this.aaa(nArray, car2));
        }
        this.MessageDelegator.abd(glt2);
    }

    private arg[] aaa(int[] nArray, car car2) {
        ArrayList arrayList = ner.rzj();
        for (int n : nArray) {
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew;
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n);
            if (sFComplexQuestDefinitionNew == null || (sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(sFComplexQuestDefinitionNew.SubQuestIDs.length - 1)) == null) continue;
            arg arg2 = new arg();
            arg2.gcr = n;
            arg2.gcs = sFComplexQuestDefinitionNew.Name;
            arg2.gdh = this.gck.aaa(sFSimpleQuestDefinitionNew.QuestDiaryText, car2);
            arrayList.add(arg2);
        }
        return arrayList.toArray(new arg[arrayList.size()]);
    }

    private void aae(gmc gmc2, gmd gmd2) {
        int n;
        String string = gmc2.ljz();
        car car2 = (car)this.gcm.remove(gmd2.hqo());
        glt glt2 = this.ake(2);
        glt2.avz(string);
        if (!gmd2.lkz()) {
            n = 0;
        } else {
            n = gmd2.ajjs;
            glt2.aaa(this.aaa(gmd2, car2));
        }
        glt2.crz(n);
        Integer n2 = (Integer)SFGamelogicInfo.sep().get(string);
        glt2.csa(n2 == null ? 0 : n2);
        this.MessageDelegator.abd(glt2);
    }

    /*
     * WARNING - void declaration
     */
    private are[] aaa(gmd gmd2, car car2) {
        int[] nArray = gmd2.ajjo;
        int[] nArray2 = gmd2.ajjp;
        String[] stringArray = gmd2.ajjq;
        if (nArray.length != nArray2.length || nArray.length != stringArray.length) {
            return null;
        }
        nit[] nitArray = gmd2.ajjr;
        are are2 = null;
        ArrayList arrayList = ner.rzj();
        for (int i = 0; i < nArray.length; ++i) {
            void object;
            int n;
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew;
            int n2 = nArray[i];
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n2);
            if (sFComplexQuestDefinitionNew == null || (sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n = nArray2[i])) == null) continue;
            are2 = new are();
            are2.gcw = this.aaa(sFSimpleQuestDefinitionNew);
            are2.cmct = sFSimpleQuestDefinitionNew.CraftingQuest;
            are2.HotbarSlot = sFSimpleQuestDefinitionNew.HotbarSlot;
            are2.cmcu = this.aar(sFSimpleQuestDefinitionNew);
            are2.SkillType = arc.aas(sFSimpleQuestDefinitionNew);
            if (are2.gcw) {
                if (nitArray != null) {
                    boolean bl;
                    boolean bl2 = false;
                    nit[] nitArray2 = nitArray;
                    int n3 = nitArray2.length;
                    for (int j = 0; j < n3; ++j) {
                        nit nit2 = nitArray2[j];
                        if (nit2.ajkl != n2) continue;
                        are2.gcx = nit2.ResourceTypes;
                        are2.gcy = nit2.btny;
                        if (are2.gcx.length != 0) {
                            bl = true;
                            break;
                        }
                        are2.gcz = true;
                        break;
                    }
                    if (!bl) {
                        are2.gcz = true;
                    }
                } else {
                    are2.gcz = true;
                }
            } else if (sFSimpleQuestDefinitionNew.OverrideTextProgression && arc.aaa(sFSimpleQuestDefinitionNew.Type) && nitArray != null) {
                for (nit nit3 : nitArray) {
                    if (nit3.ajkl != n2) continue;
                    are2.gcx = nit3.ResourceTypes;
                    are2.gcy = nit3.btny;
                    break;
                }
                if (arc.aaa(are2, sFSimpleQuestDefinitionNew, sFComplexQuestDefinitionNew.isHighscoreEnabled())) {
                    are2.gcz = true;
                }
            }
            String string = sFComplexQuestDefinitionNew.TileLocation;
            if (string != null && SFGamelogicInfo.sdw().containsKey(string.toLowerCase())) {
                String string2 = (String)SFGamelogicInfo.sdw().get(string.toLowerCase());
            }
            are2.gcr = sFComplexQuestDefinitionNew.ID;
            are2.gcs = sFComplexQuestDefinitionNew.Name;
            are2.gcu = this.gck.aaa(sFSimpleQuestDefinitionNew.QuestStartText, car2);
            are2.aah = object != null ? object : "";
            are2.gct = stringArray[i];
            are2.gcv = n;
            are2.gdc = this.aaa(n, sFComplexQuestDefinitionNew, car2);
            this.aaa(are2, sFSimpleQuestDefinitionNew, sFComplexQuestDefinitionNew.isHighscoreEnabled(), car2);
            qdm qdm2 = this.aac(sFComplexQuestDefinitionNew);
            are2.gde = qdm2.ResourceTypes;
            are2.gdf = qdm2.ahtg;
            are2.MeditationPoints = qdm2.MeditationPoints;
            are2.gdg = qdm2.gdg;
            arrayList.add(are2);
        }
        return arrayList.toArray(new are[arrayList.size()]);
    }

    private int aar(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        String string = sFSimpleQuestDefinitionNew.HotbarResourceName;
        if (string == null || string.trim().length() == 0) {
            return 0;
        }
        int n = SFGamelogicInfo.sbz().arm(string);
        if (n > 0) {
            return n;
        }
        int n2 = SFGamelogicInfo.sby().arm(string);
        if (n2 > 0) {
            return n2;
        }
        nhv.acz(gci, "resolveHotbarPlacementType() " + sFSimpleQuestDefinitionNew.Name + " names [" + string + "], which is neither a skill nor a resource");
        return 0;
    }

    private static int aas(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        if (sFSimpleQuestDefinitionNew.Type != SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST || sFSimpleQuestDefinitionNew.SkillName == null || sFSimpleQuestDefinitionNew.SkillName.trim().length() == 0) {
            return 0;
        }
        int n = SFGamelogicInfo.sbz().arm(sFSimpleQuestDefinitionNew.SkillName.trim());
        return n > 0 ? n : 0;
    }

    private cbk[] aaa(int n, SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, car car2) {
        if (n == 0) {
            return new cbk[0];
        }
        ArrayList arrayList = ner.rzj();
        for (int i = 0; i < n; ++i) {
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(i);
            if (sFSimpleQuestDefinitionNew == null) continue;
            arrayList.add(this.gck.aaa(sFSimpleQuestDefinitionNew.QuestDiaryText, car2));
        }
        return arrayList.toArray(new cbk[arrayList.size()]);
    }

    private void aaa(are are2, SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, boolean bl, car car2) {
        int n;
        if (sFSimpleQuestDefinitionNew.OverrideTextProgression || are2.gcz || !are2.gcw) {
            are2.gda = are2.gcz ? 100.0f : -1.0f;
            String string = sFSimpleQuestDefinitionNew.ShortDescription;
            if (are2.gcz && sFSimpleQuestDefinitionNew.QuestFinishedText != null && !sFSimpleQuestDefinitionNew.QuestFinishedText.trim().isEmpty()) {
                string = sFSimpleQuestDefinitionNew.QuestFinishedText;
            }
            are2.gdb = new cbk[]{this.gck.aaa(string, car2)};
            return;
        }
        int n2 = 0;
        int n3 = 0;
        ArrayList arrayList = ner.rzj();
        int[] nArray = are2.gcx;
        int[] nArray2 = are2.gcy;
        for (n = 0; n < nArray2.length; ++n) {
            cbk cbk2;
            int n4 = nArray[n];
            int n5 = bl ? sFSimpleQuestDefinitionNew.getResourceTypeLeastRequiredQuantity() : sFSimpleQuestDefinitionNew.getResourceTypeRequiredQuantity(n4);
            int n6 = nArray2[n];
            if (!bl && n6 > n5) {
                n6 = n5;
            }
            n3 += n6;
            n2 += n5;
            nlg nlg2 = SFResourceConstants.brs(n4);
            cbk cbk3 = cbk2 = n4 == SFResourceConstants.conx && n4 > 0 ? arc.aat(cmcs, n6, n5) : this.aaa(sFSimpleQuestDefinitionNew.Type, n6, n5, nlg2, sFSimpleQuestDefinitionNew.SkillName, sFSimpleQuestDefinitionNew.UseSkillMessage);
            if (cbk2 == null) continue;
            arrayList.add(cbk2);
        }
        if (nArray2.length != 0) {
            if (n2 == 0) {
                nhv.acz(gci, "addProgressToActiveQuest() Target Counter == 0.Something is fucked up in persistence.");
            }
            if (n2 == 0) {
                n2 = 100;
            }
            if ((n = n3 * 100 / n2) >= 100) {
                are2.gda = 100.0f;
                are2.gdb = !bl ? new cbk[]{this.gck.aaa(sFSimpleQuestDefinitionNew.QuestFinishedText, car2)} : arrayList.toArray(new cbk[arrayList.size()]);
            } else {
                are2.gda = n;
                are2.gdb = arrayList.toArray(new cbk[arrayList.size()]);
            }
        }
    }

    private static cbk aat(String string, int n, int n2) {
        if (!SFSimpleQuestDefinitionNew.hasAuthoredLine(string)) {
            return null;
        }
        String string2 = string.replace("#", "%1");
        nlg[] nlgArray = new nlg[]{new nls(n), new nls(n2)};
        return new cbk(new nmd(string2, nlgArray));
    }

    private cbk aaa(SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes, int n, int n2, nlg nlg2, String string, String string2) {
        cbk cbk2 = arc.aat(string2, n, n2);
        if (cbk2 != null) {
            return cbk2;
        }
        switch (sFQuestDefinition$QuestTypes) {
            case KILL_QUEST: {
                nlg[] nlgArray = new nlg[]{new nls(n), new nls(n2), nlg2};
                return new cbk(new nmd(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_TARGET_KILLED.toString(), nlgArray));
            }
            case GATHER_QUEST: {
                nlg[] nlgArray = new nlg[]{new nls(n), new nls(n2), nlg2};
                return new cbk(new nmd(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_OBJECT_GATHERED.toString(), nlgArray));
            }
            case CREATE_OBJECT_QUEST: {
                nlg[] nlgArray = new nlg[]{new nls(n), new nls(n2), nlg2};
                return new cbk(new nmd(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_OBJECT_CREATED.toString(), nlgArray));
            }
            case USE_SKILL_ON_OBJECT_QUEST: {
                int n3 = SFSkillConstants.aqr(string);
                nlg[] nlgArray = new nlg[]{SFSkillConstants.bwp(n3), new nls(n), nlg2};
                return new cbk(new nmd(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_USED_SKILL_ON_TARGETS.toString(), nlgArray));
            }
        }
        return null;
    }

    private void aaf(gmc gmc2, gmd gmd2) {
        car car2 = (car)this.gcm.remove(gmd2.hqo());
        if (gmd2.ajju == null || gmd2.ajju.length == 0) {
            return;
        }
        int n = SFGamelogicInfo.sec().ast(gmc2.lkx());
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n);
        arf arf2 = new arf();
        arf2.gdd = this.gck.aaa(sFComplexQuestDefinitionNew.QuestStartText, car2);
        arf2.gcs = sFComplexQuestDefinitionNew.Name;
        arf2.gcr = n;
        this.aaa(arf2, sFComplexQuestDefinitionNew);
        glt glt2 = this.ake(4);
        glt2.aaa(arf2);
        this.MessageDelegator.abd(glt2);
    }

    private void aaa(arf arf2, SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew) {
        qdm qdm2 = this.aac(sFComplexQuestDefinitionNew);
        arf2.gde = qdm2.ResourceTypes;
        arf2.gdf = qdm2.ahtg;
        arf2.MeditationPoints = qdm2.MeditationPoints;
        arf2.gdg = qdm2.gdg;
    }

    private qdm aac(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew) {
        Object object2;
        qdm qdm2 = new qdm();
        List list = sFComplexQuestDefinitionNew.getSimpleQuestDefinitions();
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        int n = 0;
        for (Object object2 : list) {
            nlc nlc2 = ((SFSimpleQuestDefinitionNew)object2).getRewards();
            int[] nArray = (int[])nlc2.bszv;
            int[] nArray2 = (int[])nlc2.bszw;
            float[] fArray = (float[])nlc2.bszx;
            for (int i = 0; i < nArray.length; ++i) {
                if (fArray[i] != 1.0f) {
                    qdm2.gdg = true;
                    continue;
                }
                arrayList.add(nArray[i]);
                arrayList2.add(nArray2[i]);
            }
            n += ((SFSimpleQuestDefinitionNew)object2).MeditationPoints;
        }
        if (qdm2.gdg) {
            arrayList.add(SFResourceConstants.ulm);
            arrayList2.add(1);
        }
        Object object3 = new int[arrayList.size()];
        object2 = new int[arrayList2.size()];
        for (int i = 0; i < ((Object)object3).length; ++i) {
            object3[i] = (Integer)arrayList.get(i);
            object2[i] = (Integer)arrayList2.get(i);
        }
        qdm2.ResourceTypes = (int[])object3;
        qdm2.ahtg = (int[])object2;
        qdm2.MeditationPoints = n;
        return qdm2;
    }

    private void aaa(gml gml2) {
        glt glt2 = this.ake(5);
        glt2.ayd(gml2.agpg);
        glt2.csc(gml2.gcr);
        this.MessageDelegator.abd(glt2);
    }

    private gmc abg(int n, int n2) {
        gmc gmc2 = this.abh(n, n2);
        this.gcn.put(gmc2.hqo(), gmc2);
        return gmc2;
    }

    private gmc abh(int n, int n2) {
        gmc gmc2 = (gmc)this.MessageDelegator.aap(10264, this.getGUID(), this.gcj.getGUID());
        gmc2.csj(n);
        gmc2.blt(n2);
        return gmc2;
    }

    private void akd(int n) {
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), this.dbz);
        ery2.blt(n);
        this.MessageDelegator.abd(ery2);
    }

    private void aaa(erz erz2) {
        int n = erz2.hqo();
        gls gls2 = (gls)this.gcl.remove(n);
        this.gcm.put(n, new car(erz2));
        this.aac(gls2);
    }

    private glt ake(int n) {
        glt glt2 = (glt)this.MessageDelegator.aap(10273, this.GUID, this.gcp);
        glt2.cru(n);
        glt2.bfa(this.bwu());
        return glt2;
    }

    public void wmh() {
        this.evg(-1);
    }

    public void evg(int n) {
        if (this.gcj.bte() == null || this.gcj.bte().axt() == 0) {
            return;
        }
        glt glt2 = (glt)this.MessageDelegator.aap(10273, this.getGUID(), this.bwu());
        glt2.cru(6);
        glt2.csc(n);
        this.MessageDelegator.abd(glt2);
    }

    private SFGUID bwu() {
        return new SFGUID(this.gcj.bte().axt(), net.bpct.getObjectSpaceGUID(), net.bpct.getObjectGUID());
    }

    private static boolean aaa(SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes) {
        return sFQuestDefinition$QuestTypes == SFQuestDefinition$QuestTypes.KILL_QUEST || sFQuestDefinition$QuestTypes == SFQuestDefinition$QuestTypes.GATHER_QUEST || sFQuestDefinition$QuestTypes == SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST || sFQuestDefinition$QuestTypes == SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST;
    }

    private static boolean aaa(are are2, SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, boolean bl) {
        int[] nArray = are2.gcx;
        int[] nArray2 = are2.gcy;
        if (nArray == null || nArray2 == null || nArray2.length == 0 || nArray.length != nArray2.length) {
            return false;
        }
        for (int i = 0; i < nArray2.length; ++i) {
            int n;
            int n2 = n = bl ? sFSimpleQuestDefinitionNew.getResourceTypeLeastRequiredQuantity() : sFSimpleQuestDefinitionNew.getResourceTypeRequiredQuantity(nArray[i]);
            if (nArray2[i] >= n) continue;
            return false;
        }
        return true;
    }

    private boolean aaa(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        if (sFSimpleQuestDefinitionNew.OverrideTextProgression) {
            return false;
        }
        SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes = sFSimpleQuestDefinitionNew.Type;
        if (sFQuestDefinition$QuestTypes == SFQuestDefinition$QuestTypes.KILL_QUEST) {
            return true;
        }
        if (sFQuestDefinition$QuestTypes == SFQuestDefinition$QuestTypes.GATHER_QUEST) {
            return true;
        }
        if (sFQuestDefinition$QuestTypes == SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST) {
            return true;
        }
        return sFQuestDefinition$QuestTypes == SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.dbz = this.gcj.bte().getGUID();
    }
}

