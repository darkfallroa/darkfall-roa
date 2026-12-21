// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.gamelogic.framework.webgate.Filters$QuestFilters;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class iii
extends afz {
    private int[] iSU = null;
    private String evy = null;
    private Filters$QuestFilters iSV = Filters$QuestFilters.Active;
    private int iSW = 0;
    private final List fhg = kvs.cgy();

    public iii(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        boolean bl2 = this.bId().eNN.bpg();
        if (!bl2) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        this.evy = this.bIe().bxS();
        if (this.evy == null || !hsj.bwN().containsKey(this.evy)) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        this.iSV = Filters$QuestFilters.getValueByOrdinal(this.bIe().boO());
        switch (this.iSV) {
            case Active: {
                dlt dlt2 = (dlt)this.MessageDelegator.a(10264, this.getGUID(), this.bId().eNN.EC());
                dlt2.mP(true);
                dlt2.ok(7);
                dlt2.gC(this.evy);
                this.MessageDelegator.w(dlt2);
                break;
            }
            case Solved: {
                iqz iqz2 = (iqz)this.MessageDelegator.a(10269, this.getGUID(), this.bId().eNN.EC());
                iqz2.SU = this.tK;
                iqz2.SV = 20;
                iqz2.evy = this.evy;
                iqz2.mP(true);
                this.MessageDelegator.w(iqz2);
                break;
            }
        }
    }

    private void a(ltt ltt2) {
        this.iSU = ltt2.lup;
        if (this.iSU != null) {
            this.tP = this.iSU.length;
            this.tQ = ltt2.luo;
            this.iSW = ltt2.luo;
        } else {
            this.tP = 0;
            this.tQ = 0;
            this.iSW = 0;
        }
        this.d();
        this.Dt();
    }

    private void a(lhi lhi2) {
        this.iSW = lhi2.ljh;
        if (lhi2.ljd != null && lhi2.ljd.length != 0 && lhi2.lje != null && lhi2.ljf != null) {
            this.b(lhi2);
        } else {
            this.tP = 0;
            this.tQ = 0;
            this.iSW = 0;
        }
        this.d();
        this.Dt();
    }

    private void b(lhi lhi2) {
        int[] nArray = lhi2.ljd;
        int[] nArray2 = lhi2.lje;
        String[] stringArray = lhi2.ljf;
        if (nArray.length != nArray2.length || nArray.length != stringArray.length) {
            return;
        }
        la[] laArray = lhi2.ljg;
        cvr cvr2 = null;
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            String string;
            int n2 = nArray[i2];
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = hsj.bwE().ql(n2);
            if (sFComplexQuestDefinitionNew == null) {
                assert (false) : " ComplexQuestID " + n2 + " For Player " + this.bId().eNN.EC();
                continue;
            }
            int n3 = nArray2[i2];
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n3);
            if (sFSimpleQuestDefinitionNew == null) {
                assert (false) : " ComplexQuestID " + n2 + " For Player " + this.bId().eNN.EC() + " For current sub " + n3;
                continue;
            }
            String string2 = stringArray[i2];
            cvr2 = new cvr(this);
            boolean bl2 = cvr2.edh = sFSimpleQuestDefinitionNew.Type == SFQuestDefinition$QuestTypes.KILL_QUEST || sFSimpleQuestDefinitionNew.Type == SFQuestDefinition$QuestTypes.GATHER_QUEST || sFSimpleQuestDefinitionNew.Type == SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST || sFSimpleQuestDefinitionNew.Type == SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST;
            if (cvr2.edh) {
                if (laArray != null) {
                    boolean bl3 = false;
                    for (la la2 : laArray) {
                        if (la2.rk != n2) continue;
                        cvr2.mA = la2.ResourceTypes;
                        cvr2.mB = la2.rl;
                        if (cvr2.mA.length != 0) {
                            bl3 = true;
                            break;
                        }
                        cvr2.edi = true;
                        break;
                    }
                    if (!bl3) {
                        cvr2.edi = true;
                    }
                } else {
                    cvr2.edi = true;
                }
            }
            if ((string = sFComplexQuestDefinitionNew.TileLocation) != null && hsj.bwC().containsKey(string.toLowerCase())) {
                string = (String)hsj.bwC().get(string.toLowerCase());
            }
            cvr2.edd = sFComplexQuestDefinitionNew.ID;
            cvr2.ede = sFComplexQuestDefinitionNew.Name;
            cvr2.edf = sFSimpleQuestDefinitionNew.QuestStartText;
            cvr2.aCn = string != null ? string : "";
            cvr2.ph = string2;
            cvr2.edg = n3;
            this.fhg.add(cvr2);
        }
    }

    @Override
    protected void d() {
        Object object;
        Object object2;
        Comparable comparable;
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.QuestsDiaryDetailsHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.QuestsDiaryDetailsHarvester.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms("RefID", this.bIe().boR()));
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element = this.Dv().b("PostData", false);
        element.appendChild(this.Dv().b(String.valueOf(SFWebGateJournalRequest.ActiveQuestDetailedTextHarvester.ordinal()), "PostView", false));
        node.appendChild(element);
        Object object3 = "";
        int n2 = hsj.bvJ().getType("r_" + this.evy);
        if (n2 > 0) {
            String string = hsj.bvJ().getName(n2);
            comparable = hsj.bvJ().hv(string);
            if (comparable instanceof cex) {
                object2 = (cex)comparable;
                object = ((cex)object2).Km();
                if (object != null) {
                    object3 = ((String)object).contains("//") ? ((String)object).substring(((String)object).lastIndexOf("//") + 2, ((String)object).length()) : object;
                }
                object3 = ((String)object3).replace(".dds", "");
                object3 = ((String)object3).replace(" ", "_").toLowerCase();
            }
        }
        float f2 = 0.0f;
        comparable = (Integer)hsj.bwN().get(this.evy);
        f2 = comparable != null ? (float)this.iSW * 100.0f / ((Integer)comparable).floatValue() : 100.0f;
        object2 = this.Dv().b("Faction", false);
        object2.appendChild(this.Dv().b(this.evy, "FactionName", false));
        object2.appendChild(this.Dv().b((String)object3, "IconFileName", false));
        object2.appendChild(this.Dv().b(String.valueOf(f2) + "%", "ProgressBar", false));
        object2.appendChild(this.Dv().b(this.iSW + "/" + comparable, "ProgressStatus", false));
        node.appendChild((Node)object2);
        object = this.Dv().b("Quests", false);
        Element element2 = this.Dv().b("CompletedQuests", false);
        node.appendChild(element2);
        node.appendChild((Node)object);
        if (this.iSV == Filters$QuestFilters.Solved) {
            this.a((Element)object);
            node.appendChild(this.Dv().b("TriggerResult", "PluginCase", false));
        } else {
            this.b((Element)object, element2);
            node.appendChild(this.Dv().b("TriggerActive", "PluginCase", false));
            boolean bl2 = this.bId().eNN.bpg();
            SFGUID sFGUID = this.bId().eNN.EC();
            String string = this.bId().eNN.bpi().kw(sFGUID);
            hee hee2 = this.bId().eNN.bpi().ph(string);
            if (bl2 || hee2 != null) {
                node.appendChild(this.Dv().b("RemoveQuest", "TriggerRemove", false));
                element.appendChild(this.Dv().b(String.valueOf(SFWebGateJournalRequest.CancelActiveQuestAction.ordinal()), "PostRemove", false));
            }
        }
    }

    private void a(Element element) {
        if (this.iSU != null) {
            for (int n2 : this.iSU) {
                SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = hsj.bwE().ql(n2);
                if (sFComplexQuestDefinitionNew == null) continue;
                Element element2 = this.Dv().b("Quest", false);
                element.appendChild(element2);
                String string = sFComplexQuestDefinitionNew.Name;
                SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(sFComplexQuestDefinitionNew.SubQuestIDs.length - 1);
                String string2 = sFSimpleQuestDefinitionNew.QuestDiaryText;
                element2.appendChild(this.Dv().b(string, "ComplexName", false));
                element2.appendChild(this.Dv().b(string2, "SimpleDescription", false));
                element2.appendChild(this.Dv().b(String.valueOf(n2), "QuestID", false));
                element.appendChild(element2);
            }
        }
    }

    private void b(Element element, Element element2) {
        for (cvr cvr2 : this.fhg) {
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew;
            Object object;
            Element element3 = this.Dv().b("Quest", false);
            element3.appendChild(this.Dv().b(cvr2.ede, "ComplexName", false));
            element3.appendChild(this.Dv().b(cvr2.edf, "SimpleDescription", false));
            element3.appendChild(this.Dv().b(cvr2.ph, "VendorName", false));
            element3.appendChild(this.Dv().b(cvr2.aCn, "TileName", false));
            element3.appendChild(this.Dv().b(String.valueOf(cvr2.edd), "QuestID", false));
            element3.appendChild(this.Dv().b(String.valueOf(cvr2.edg), "Index", false));
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = hsj.bwE().ql(cvr2.edd);
            if (sFComplexQuestDefinitionNew == null) continue;
            if (cvr2.edg != 0) {
                int n2;
                for (int i2 = n2 = cvr2.edg - 1; i2 >= 0; --i2) {
                    SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew2 = sFComplexQuestDefinitionNew.getQuestDefinition(i2);
                    if (sFSimpleQuestDefinitionNew2 == null) continue;
                    String string = sFSimpleQuestDefinitionNew2.QuestDiaryText;
                    object = this.Dv().b("CompletedQuest", false);
                    object.appendChild(this.Dv().b(string, "Text", false));
                    object.appendChild(this.Dv().b(String.valueOf(cvr2.edd), "Index", false));
                    object.appendChild(this.Dv().b(String.valueOf(i2), "Sort", false));
                    element2.appendChild((Node)object);
                }
            }
            if ((sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(cvr2.edg)) == null) continue;
            Element element4 = this.Dv().b("ProgressMsg", false);
            element3.appendChild(element4);
            if (cvr2.edh && !sFSimpleQuestDefinitionNew.OverrideTextProgression) {
                if (cvr2.edi) {
                    element3.appendChild(this.Dv().b("100%", "Progress", false));
                    element4.appendChild(this.Dv().b(sFSimpleQuestDefinitionNew.QuestFinishedText, "ProgressMsgNode", false));
                } else {
                    int n3;
                    int n4;
                    int n5 = 0;
                    int n6 = 0;
                    object = "";
                    ArrayList arrayList = kvs.cgy();
                    int[] nArray = cvr2.mA;
                    int[] nArray2 = cvr2.mB;
                    block8: for (n4 = 0; n4 < nArray2.length; ++n4) {
                        n3 = nArray[n4];
                        int n7 = !sFComplexQuestDefinitionNew.isHighscoreEnabled() ? sFSimpleQuestDefinitionNew.getResourceTypeRequiredQuantity(n3) : sFSimpleQuestDefinitionNew.getResourceTypeLeastRequiredQuantity();
                        int n8 = nArray2[n4];
                        if (!sFComplexQuestDefinitionNew.isHighscoreEnabled() && n8 > n7) {
                            n8 = n7;
                        }
                        n6 += n8;
                        n5 += n7;
                        String string = lft.Jn(n3);
                        switch (sFSimpleQuestDefinitionNew.Type) {
                            case KILL_QUEST: {
                                object = "You have killed " + n8 + "/" + n7 + " " + string;
                                arrayList.add(object);
                                continue block8;
                            }
                            case GATHER_QUEST: {
                                object = "You have gathered " + n8 + "/" + n7 + " " + string;
                                arrayList.add(object);
                                continue block8;
                            }
                            case CREATE_OBJECT_QUEST: {
                                object = "You have created " + n8 + "/" + n7 + " " + string;
                                arrayList.add(object);
                                continue block8;
                            }
                            case USE_SKILL_ON_OBJECT_QUEST: {
                                object = "You have used " + sFSimpleQuestDefinitionNew.SkillName.replace("s_", "") + " " + n8 + " times on " + string;
                                arrayList.add(object);
                                continue block8;
                            }
                        }
                    }
                    if (nArray2.length != 0) {
                        if (n5 == 0) {
                            dkh.c(5, "SFPlayerJournalQuestDiaryDetailsHarvester", "createActiveQuestXMLStructure()  Target Counter == 0.Something is fucked up in persistency.");
                            assert (false);
                        }
                        if (n5 == 0) {
                            n5 = 100;
                        }
                        if ((n4 = n6 * 100 / n5) >= 100) {
                            element3.appendChild(this.Dv().b("100%", "Progress", false));
                            if (!sFComplexQuestDefinitionNew.isHighscoreEnabled()) {
                                element4.appendChild(this.Dv().b(sFSimpleQuestDefinitionNew.QuestFinishedText, "ProgressMsgNode", false));
                            } else {
                                for (n3 = 0; n3 < arrayList.size(); ++n3) {
                                    element4.appendChild(this.Dv().b((String)arrayList.get(n3), "ProgressMsgNode", false));
                                }
                            }
                        } else {
                            element3.appendChild(this.Dv().b(String.valueOf(n4) + "%", "Progress", false));
                            for (n3 = 0; n3 < arrayList.size(); ++n3) {
                                element4.appendChild(this.Dv().b((String)arrayList.get(n3), "ProgressMsgNode", false));
                            }
                        }
                    }
                }
            } else {
                element3.appendChild(this.Dv().b("~", "Progress", false));
                element4.appendChild(this.Dv().b(sFSimpleQuestDefinitionNew.ShortDescription, "ProgressMsgNode", false));
            }
            element.appendChild(element3);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.Dt();
                break;
            }
            case 10270: {
                this.a((ltt)sFMessageBase);
                break;
            }
            case 10265: {
                this.a((lhi)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void e() {
        this.iSU = null;
        this.evy = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

