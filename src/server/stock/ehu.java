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

public class ehu
extends afz {
    private int fmS = -1;
    private int[] fmT = null;
    private long fmU = -1L;

    public ehu(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        jvf jvf2 = (jvf)this.MessageDelegator.a(10267, this.getGUID(), this.bId().eNN.EC());
        jvf2.cd(2);
        this.MessageDelegator.w(jvf2);
    }

    private void a(ivb ivb2) {
        this.fmS = ivb2.aPY();
        this.fmT = ivb2.bKx();
        this.fmU = ivb2.bKy();
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.AchievementsHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.AchievementsHarvester.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        Element element = this.Dv().b("Groups", false);
        node.appendChild(element);
        ArrayList arrayList = kvs.cgy();
        arrayList.addAll(hsj.bwL().values());
        ArrayList arrayList2 = kvs.cgy();
        int n2 = -1;
        for (int i2 = 0; i2 < arrayList.size(); ++i2) {
            object4 = (SFAchievementInfo)arrayList.get(i2);
            object3 = ((SFAchievementInfo)object4).getResourceName();
            int n3 = hsj.bvJ().getType((String)object3);
            int n4 = hsj.bvJ().ph(n3);
            if (n4 == -1) {
                assert (false);
                continue;
            }
            object2 = hsj.bvJ().getName(n4).replace("r_", "").replace("Titles", "").trim();
            if (arrayList2.contains(object2)) continue;
            arrayList2.add(object2);
            n2 = arrayList2.indexOf(object2);
            object = this.Dv().b("Group", false);
            object.appendChild(this.Dv().b((String)object2, "Name", false));
            object.appendChild(this.Dv().b(String.valueOf(n2), "ID", false));
            element.appendChild((Node)object);
        }
        if (this.fmT != null && this.fmT.length > 0) {
            Element element2 = this.Dv().b("PostData", false);
            element2.appendChild(this.Dv().b(String.valueOf(SFWebGateJournalRequest.AchievementActionHandler.ordinal()), "PostSave", false));
            node.appendChild(element2);
            if (this.fmU > 0L) {
                node.appendChild(this.Dv().b("TriggerResult", "PluginCase", false));
            } else {
                node.appendChild(this.Dv().b("TriggerAdd", "PluginCase", false));
            }
            if (this.fmS != -1 && (object4 = hsj.bvJ().getName(this.fmS)) != null) {
                object3 = (cex)hsj.bvJ().pi(this.fmS);
                SFAchievementInfo sFAchievementInfo = (SFAchievementInfo)hsj.bwL().get(object4);
                if (sFAchievementInfo != null) {
                    String string;
                    String string2 = string = ((cex)object3).Km() != null ? ((cex)object3).Km() : "ErrorIcon";
                    if (string != null && string.length() > 0) {
                        int n5 = ((cex)object3).Km().lastIndexOf("/");
                        if (n5 != -1) {
                            string = string.substring(n5 + 1);
                        }
                        string = string.replace(".dds", "");
                    }
                    object2 = this.Dv().b("CurrentAchieve", false);
                    object2.appendChild(this.Dv().b(String.valueOf(this.fmS), "ID", false));
                    object2.appendChild(this.Dv().b(sFAchievementInfo.getDisplayName(), "Name", false));
                    object2.appendChild(this.Dv().b(string, "IconFileName", false));
                    node.appendChild((Node)object2);
                    node.appendChild(this.Dv().b("RemoveQuestAchieve", "TriggerRemove", false));
                }
            }
            if (this.fmU > 0L) {
                node.appendChild(this.Dv().b(String.valueOf(this.fmU / 1000L), "TimeData", false));
            }
            object4 = this.Dv().b("Achieves", false);
            node.appendChild((Node)object4);
            for (int i3 = 0; i3 < this.fmT.length; ++i3) {
                int n6;
                String string;
                int n7 = this.fmT[i3];
                if (n7 == -1) {
                    dkh.c(5, this.getClass().getName(), "createXMLStructure() ResourceType Invalid");
                    assert (false);
                    continue;
                }
                String string3 = hsj.bvJ().getName(n7);
                object2 = (cex)hsj.bvJ().pi(n7);
                if (object2 == null) {
                    dkh.c(5, this.getClass().getName(), "createXMLStructure() AchieveItem for " + string3 + " NULL");
                    assert (false);
                    continue;
                }
                object = (SFAchievementInfo)hsj.bwL().get(string3);
                if (object == null) {
                    dkh.c(5, this.getClass().getName(), "createXMLStructure() AchievementInfo for " + string3 + " NULL");
                    assert (false);
                    continue;
                }
                String string4 = string = ((cex)object2).Km() != null ? ((cex)object2).Km() : "ErrorIcon";
                if (string != null && string.length() > 0) {
                    n6 = ((cex)object2).Km().lastIndexOf("/");
                    if (n6 != -1) {
                        string = string.substring(n6 + 1);
                    }
                    string = string.replace(".dds", "");
                }
                if ((n6 = hsj.bvJ().ph(n7)) == -1) {
                    assert (false);
                    continue;
                }
                String string5 = hsj.bvJ().getName(n6).replace("r_", "").replace("Titles", "").trim();
                n2 = arrayList2.indexOf(string5);
                Element element3 = this.Dv().b("Achieve", false);
                element3.appendChild(this.Dv().b(String.valueOf(n2), "GroupID", false));
                element3.appendChild(this.Dv().b(String.valueOf(n7), "ID", false));
                element3.appendChild(this.Dv().b(((SFAchievementInfo)object).getDisplayName(), "Name", false));
                element3.appendChild(this.Dv().b(((fcv)object2).getDescription(), "Description", false));
                element3.appendChild(this.Dv().b(string, "IconFileName", false));
                object4.appendChild(element3);
            }
        } else {
            node.appendChild(this.Dv().b("TriggerResult", "PluginCase", false));
        }
    }

    @Override
    protected void e() {
        this.fmT = null;
        this.MessageDelegator.bv(this.getGUID());
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.Dt();
                break;
            }
            case 10268: {
                this.a((ivb)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }
}

