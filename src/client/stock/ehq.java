// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.interaction.quest.utils.SFAchievementInfo;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGamelogicInfo;

public class ehq
extends ehj {
    private int fyz = -1;
    private int[] acef = null;
    private long aceg = -1L;

    public ehq(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        glq glq2 = (glq)this.MessageDelegator.aap(10267, this.getGUID(), this.knu().abob.kle());
        glq2.clt(2);
        this.MessageDelegator.abd(glq2);
    }

    private void aaa(glr glr2) {
        this.fyz = glr2.buo();
        this.acef = glr2.ljw();
        this.aceg = glr2.ljx();
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        Document document = (Document)ebs.abko.get(SFWebGateJournalRequest.AchievementsHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.AchievementsHarvester.getName();
            return;
        }
        this.kka().aaa(document, this.kkb(), this.knu().abob.klf(), null, this.acdo, new nhz[0]);
        Node node = this.kka().klo();
        Element element = this.kka().aal("Groups", false);
        node.appendChild(element);
        ArrayList arrayList = ner.rzj();
        arrayList.addAll(SFGamelogicInfo.sem().values());
        ArrayList arrayList2 = ner.rzj();
        int n = -1;
        for (int i = 0; i < arrayList.size(); ++i) {
            object4 = (SFAchievementInfo)arrayList.get(i);
            object3 = ((SFAchievementInfo)object4).getResourceName();
            int n2 = SFGamelogicInfo.sby().arm((String)object3);
            int n3 = SFGamelogicInfo.sby().dxi(n2);
            if (n3 == -1) {
                assert (false);
                continue;
            }
            object2 = SFGamelogicInfo.sby().dww(n3).replace("r_", "").replace("Titles", "").trim();
            if (arrayList2.contains(object2)) continue;
            arrayList2.add(object2);
            n = arrayList2.indexOf(object2);
            object = this.kka().aal("Group", false);
            object.appendChild(this.kka().aac((String)object2, "Name", false));
            object.appendChild(this.kka().aac(String.valueOf(n), "ID", false));
            element.appendChild((Node)object);
        }
        if (this.acef != null && this.acef.length > 0) {
            Element element2 = this.kka().aal("PostData", false);
            element2.appendChild(this.kka().aac(String.valueOf(SFWebGateJournalRequest.AchievementActionHandler.ordinal()), "PostSave", false));
            node.appendChild(element2);
            if (this.aceg > 0L) {
                node.appendChild(this.kka().aac("TriggerResult", "PluginCase", false));
            } else {
                node.appendChild(this.kka().aac("TriggerAdd", "PluginCase", false));
            }
            if (this.fyz != -1 && (object4 = SFGamelogicInfo.sby().dww(this.fyz)) != null) {
                object3 = (njb)SFGamelogicInfo.sby().dxj(this.fyz);
                SFAchievementInfo sFAchievementInfo = (SFAchievementInfo)SFGamelogicInfo.sem().get(object4);
                if (sFAchievementInfo != null) {
                    String string;
                    String string2 = string = ((njb)object3).sav() != null ? ((njb)object3).sav() : "ErrorIcon";
                    if (string != null && string.length() > 0) {
                        int n4 = ((njb)object3).sav().lastIndexOf("/");
                        if (n4 != -1) {
                            string = string.substring(n4 + 1);
                        }
                        string = string.replace(".dds", "");
                    }
                    object2 = this.kka().aal("CurrentAchieve", false);
                    object2.appendChild(this.kka().aac(String.valueOf(this.fyz), "ID", false));
                    object2.appendChild(this.kka().aac(sFAchievementInfo.getDisplayName(), "Name", false));
                    object2.appendChild(this.kka().aac(string, "IconFileName", false));
                    node.appendChild((Node)object2);
                    node.appendChild(this.kka().aac("RemoveQuestAchieve", "TriggerRemove", false));
                }
            }
            if (this.aceg > 0L) {
                node.appendChild(this.kka().aac(String.valueOf(this.aceg / 1000L), "TimeData", false));
            }
            object4 = this.kka().aal("Achieves", false);
            node.appendChild((Node)object4);
            for (int i = 0; i < this.acef.length; ++i) {
                int n5;
                String string;
                int n6 = this.acef[i];
                if (n6 == -1) {
                    nhv.aav(5, this.getClass().getName(), "createXMLStructure() ResourceType Invalid");
                    assert (false);
                    continue;
                }
                String string3 = SFGamelogicInfo.sby().dww(n6);
                object2 = (njb)SFGamelogicInfo.sby().dxj(n6);
                if (object2 == null) {
                    nhv.aav(5, this.getClass().getName(), "createXMLStructure() AchieveItem for " + string3 + " NULL");
                    assert (false);
                    continue;
                }
                object = (SFAchievementInfo)SFGamelogicInfo.sem().get(string3);
                if (object == null) {
                    nhv.aav(5, this.getClass().getName(), "createXMLStructure() AchievementInfo for " + string3 + " NULL");
                    assert (false);
                    continue;
                }
                String string4 = string = ((njb)object2).sav() != null ? ((njb)object2).sav() : "ErrorIcon";
                if (string != null && string.length() > 0) {
                    n5 = ((njb)object2).sav().lastIndexOf("/");
                    if (n5 != -1) {
                        string = string.substring(n5 + 1);
                    }
                    string = string.replace(".dds", "");
                }
                if ((n5 = SFGamelogicInfo.sby().dxi(n6)) == -1) {
                    assert (false);
                    continue;
                }
                String string5 = SFGamelogicInfo.sby().dww(n5).replace("r_", "").replace("Titles", "").trim();
                n = arrayList2.indexOf(string5);
                Element element3 = this.kka().aal("Achieve", false);
                element3.appendChild(this.kka().aac(String.valueOf(n), "GroupID", false));
                element3.appendChild(this.kka().aac(String.valueOf(n6), "ID", false));
                element3.appendChild(this.kka().aac(((SFAchievementInfo)object).getDisplayName(), "Name", false));
                element3.appendChild(this.kka().aac(((ngx)object2).getDescription(), "Description", false));
                element3.appendChild(this.kka().aac(string, "IconFileName", false));
                object4.appendChild(element3);
            }
        } else {
            node.appendChild(this.kka().aac("TriggerResult", "PluginCase", false));
        }
    }

    @Override
    protected void kiy() {
        this.acef = null;
        this.MessageDelegator.aoi(this.getGUID());
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.kjz();
                break;
            }
            case 10268: {
                this.aaa((glr)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }
}

