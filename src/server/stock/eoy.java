// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.interaction.quest.server.SFQuestTextVariables;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;

public class eoy
extends afz {
    private static final String cZP = "#";
    private static final Pattern cZQ = Pattern.compile("\\#([a-zA-z]++)\\#");
    private Matcher cZR = null;
    private String eDb = null;
    private int edd = -1;
    private SFComplexQuestDefinitionNew fuz = null;
    private aem fuA = null;
    private String bxi = null;

    public eoy(iwb iwb2) {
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
        this.eDb = this.bIe().aQG();
        if (this.eDb == null || this.eDb.trim().equals("")) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        this.edd = hsj.bwE().hU(this.eDb);
        if (this.edd == -1) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        boolean bl3 = hsj.bwE().qq(this.edd);
        if (bl3) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        this.fuz = hsj.bwE().ql(this.edd);
        if (this.fuz == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        dlt dlt2 = (dlt)this.MessageDelegator.a(10264, this.getGUID(), this.bId().eNN.EC());
        dlt2.ok(10);
        dlt2.gB(this.fuz.Name);
        dlt2.jse = true;
        this.MessageDelegator.w(dlt2);
        gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), this.bId().eNN.EC());
        gmi2.jse = true;
        this.MessageDelegator.w(gmi2);
    }

    private void a(lhi lhi2) {
        if (lhi2.ljj == null || lhi2.ljj.length == 0) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_QUEST_IS_NOT_IN_ACTIVE_OR_COMPLETED_LIST, new String[0]));
            this.Dt();
            return;
        }
        int n2 = this.bId().eNN.EC().getObjectSpaceGUID();
        String string = "Select ComplexQuestStartText From player_active_quests Where GameID=" + bba + " And   WorldID=" + bbb + " And   CharacterID=" + n2 + " And   QuestID=" + this.edd;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string);
        this.MessageDelegator.b(bck2);
    }

    private void g(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        hiu[] hiuArray = hsy2.bxb();
        if (hsy2.getErrorCode() != 0) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            return;
        }
        this.bxi = hiuArray.length == 0 || hiuArray[0].bqM() == null || hiuArray[0].bqM().length != 1 || hiuArray[0].bqM()[0] == null ? this.fuz.QuestStartText : hiuArray[0].bqM()[0].toString();
        if (this.fuA != null) {
            this.d();
            this.Dt();
        }
    }

    private void a(aem aem2) {
        this.fuA = aem2;
        if (this.bxi != null) {
            this.d();
            this.Dt();
        }
    }

    @Override
    protected void d() {
        Object object;
        Object object2;
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.ActiveQuestDetailedTextHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.ActiveQuestDetailedTextHarvester.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        String string = "";
        int n2 = hsj.bvJ().getType(this.fuz.FactionAvatar);
        if (n2 > 0) {
            cex cex2;
            String string2;
            object2 = hsj.bvJ().getName(n2);
            object = hsj.bvJ().hv((String)object2);
            if (object instanceof cex && (string2 = (cex2 = (cex)object).Km()) != null) {
                string = string2.contains("//") ? string2.substring(string2.lastIndexOf("//") + 2, string2.length()) : string2;
                string = string.replace(".dds", "");
                string = string.replace(" ", "_").toLowerCase();
            }
        }
        object2 = this.Dv().b("Faction", false);
        object2.appendChild(this.Dv().b(this.eDb, "ComplexName", false));
        object2.appendChild(this.Dv().b(string, "IconFileName", false));
        node.appendChild((Node)object2);
        this.bxi = this.a(this.ik(this.bxi), this.fuA);
        object = this.Dv().b("Quest", false);
        object.appendChild(this.Dv().b(this.bxi, "ComplexStartText", false));
        node.appendChild((Node)object);
        node.appendChild(this.aFv());
    }

    private String ik(String string) {
        if (string == null) {
            return "";
        }
        String string2 = null;
        String string3 = null;
        String string4 = "";
        String string5 = "";
        int n2 = -1;
        int n3 = -1;
        if (string.contains("{$") && string.contains("}")) {
            while (string.contains("{$")) {
                n2 = string.indexOf("{$");
                n3 = string.indexOf("}");
                try {
                    string2 = string.substring(n2, n3 + 1);
                    string3 = string2.substring(2, string2.length() - 1);
                    assert (string3 != null);
                    for (int i2 = 0; i2 < string3.toCharArray().length; ++i2) {
                        if (!Character.isDigit(string3.toCharArray()[i2])) continue;
                        string4 = string4 + string3.toCharArray()[i2];
                    }
                    if (Integer.parseInt(string4) < 10) {
                        string5 = "0" + string4;
                        string3 = string3.replace(string4, string5);
                    }
                }
                catch (NullPointerException nullPointerException) {
                    return string;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    return string;
                }
                if (string3.trim().length() <= 0) continue;
                string3 = (String)hsj.bwC().get(string3.toLowerCase());
                if (string3 != null) {
                    string = string.replace(string2, string3);
                    continue;
                }
                string = string.replace(string2, "Unknown Area");
            }
        }
        return string;
    }

    private Node aFv() {
        boolean bl2 = false;
        boolean bl3 = false;
        Element element = this.Dv().b("Rewards", false);
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = hsj.bwE().ql(this.edd);
        if (sFComplexQuestDefinitionNew != null) {
            List list = sFComplexQuestDefinitionNew.getSimpleQuestDefinitions();
            for (SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew : list) {
                hir hir2 = sFSimpleQuestDefinitionNew.getRewards();
                int[] nArray = (int[])hir2.fGI;
                int[] nArray2 = (int[])hir2.fGJ;
                float[] fArray = (float[])hir2.fGK;
                assert (nArray.length == nArray2.length && nArray.length == fArray.length);
                for (int i2 = 0; i2 < nArray.length; ++i2) {
                    String string;
                    String string2;
                    Object object;
                    Element element2;
                    float f2 = fArray[i2];
                    if (f2 != 1.0f) {
                        bl2 = true;
                    }
                    if (bl2 && bl3) continue;
                    if (bl2 && !bl3) {
                        element2 = this.Dv().b("Reward", false);
                        cex cex2 = (cex)hsj.bvJ().pi(lft.laE);
                        if (cex2 != null) {
                            object = cex2.Km();
                            try {
                                if (object != null && ((String)object).contains("/") && ((String)object).contains(".dds")) {
                                    int n2 = ((String)object).lastIndexOf("/");
                                    object = ((String)object).substring(n2 + 1).replace(".dds", "");
                                }
                            }
                            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                                dkh.c(5, "SFPlayerJournalQuestFullDescriptionTextHarvester", "createRewardsNode() Icon File Name [" + (String)object + "] For Resource [" + lft.laE + "]");
                            }
                            if (object == null) {
                                object = "";
                            }
                            string2 = (string2 = lft.JB(lft.laE)) != null ? string2.replace("_", " ") : "Random Reward";
                            string = cex2.getDescription();
                            element2.appendChild(this.Dv().b(String.valueOf(i2), "ID", false));
                            element2.appendChild(this.Dv().b((String)object, "IconFileName", false));
                            element2.appendChild(this.Dv().b(string2, "Name", false));
                            element2.appendChild(this.Dv().b(string, "Description", false));
                            element2.appendChild(this.Dv().b(String.valueOf(1), "Quantity", false));
                            element.appendChild(element2);
                        }
                        bl3 = true;
                        continue;
                    }
                    element2 = this.Dv().b("Reward", false);
                    int n3 = nArray[i2];
                    object = (cex)hsj.bvJ().pi(n3);
                    if (object == null) continue;
                    string2 = ((cex)object).Km();
                    try {
                        if (string2 != null && string2.contains("/") && string2.contains(".dds")) {
                            int n4 = string2.lastIndexOf("/");
                            string2 = string2.substring(n4 + 1).replace(".dds", "");
                        }
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                        dkh.c(5, "SFPlayerJournalQuestFullDescriptionTextHarvester", "createRewardsNode() Icon File Name [" + string2 + "] For Resource [" + n3 + "]");
                    }
                    if (string2 == null) {
                        string2 = "";
                    }
                    string = (string = lft.JB(n3)) != null ? string.replace("_", " ") : "";
                    String string3 = ((fcv)object).getDescription();
                    element2.appendChild(this.Dv().b(String.valueOf(i2), "ID", false));
                    element2.appendChild(this.Dv().b(string2, "IconFileName", false));
                    element2.appendChild(this.Dv().b(string, "Name", false));
                    element2.appendChild(this.Dv().b(string3, "Description", false));
                    element2.appendChild(this.Dv().b(String.valueOf(nArray2[i2]), "Quantity", false));
                    element.appendChild(element2);
                }
            }
        }
        return element;
    }

    public String a(String string, aem aem2) {
        return this.b(string, aem2);
    }

    private String b(String string, aem aem2) {
        List list = this.eu(string);
        if (list.isEmpty()) {
            return string;
        }
        for (int i2 = 0; i2 < list.size(); ++i2) {
            String string2 = (String)list.get(i2);
            string = this.a(string2, string, aem2);
        }
        string = string.replaceAll(cZP, "");
        return string;
    }

    private String a(String string, String string2, aem aem2) {
        String string3 = igs.Cq(aem2.uw());
        SFQuestTextVariables sFQuestTextVariables = SFQuestTextVariables.getValueByString(string);
        assert (sFQuestTextVariables != null);
        switch (sFQuestTextVariables) {
            case PLAYER_NAME: {
                String string4 = aem2.us() + " " + aem2.ut();
                string2 = string2.replaceAll(string, string4);
                break;
            }
            case CHARACTER_RACE: {
                string2 = string2.replaceAll(string, string3);
                break;
            }
            case CLAN_NAME: {
                String string5 = aem2.oP();
                string2 = string2.replaceAll(string, string5);
                break;
            }
            case PLAYER_FIRST_NAME: {
                String string6 = aem2.us();
                string2 = string2.replaceAll(string, string6);
                break;
            }
            case PLAYER_LAST_NAME: {
                String string7 = aem2.ut();
                string2 = string2.replaceAll(string, string7);
                break;
            }
            case MAIN_TITLE: {
                String string8 = aem2.uv();
                string2 = string2.replaceAll(string, string8);
                break;
            }
            default: {
                string2 = string2.replace(string, "");
            }
        }
        return string2;
    }

    private List eu(String string) {
        ArrayList arrayList = kvs.cgy();
        this.cZR = cZQ.matcher(string);
        while (this.cZR.find()) {
            int n2 = this.cZR.groupCount();
            for (int i2 = 1; i2 <= n2; ++i2) {
                arrayList.add(this.cZR.group(i2));
            }
        }
        return arrayList;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 10265: {
                this.a((lhi)sFMessageBase);
                break;
            }
            case 12812: {
                this.a((aem)sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.g((ekn)sFMiddlewareMessage);
                break;
            }
        }
    }

    @Override
    protected void e() {
        this.eDb = null;
        this.edd = -1;
        this.fuz = null;
        this.fuA = null;
        this.bxi = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

