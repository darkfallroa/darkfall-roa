// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGamelogicInfo;

public class ehx
extends ehj {
    private static final int acfd = 0;
    private static final int acfe = 1;
    private Map edr = ner.rzk();
    private Map acff = ner.rzk();

    public ehx(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        if (this.aayr == null || this.aayr.trim().equals("")) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        int n = this.knu().abob.kle().getObjectSpaceGUID();
        String string = "player_crafting_overview";
        String string2 = " And SkillName='s_" + this.aayr + "'";
        String string3 = "SELECT  ResourceName,Sum(Quantity) From player_crafting_overview Where GameID=" + abkw + " And   WorldID=" + abkx + " And   CharacterID=" + n + string2 + " Group By ResourceName";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string3);
        this.MessageDelegator.aab(mam2);
    }

    private void aak(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        this.lfu = nopArray.length;
        String string = null;
        int n = 0;
        for (int i = 0; i < nopArray.length; ++i) {
            Object[] objectArray = nopArray[i].sqn();
            assert (nohArray.length == objectArray.length);
            try {
                block7: for (int j = 0; j < objectArray.length; ++j) {
                    switch (j) {
                        case 0: {
                            string = objectArray[j].toString();
                            continue block7;
                        }
                        case 1: {
                            n = Float.valueOf(objectArray[j].toString()).intValue();
                        }
                    }
                }
                this.edr.put(string, n);
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFPlayerJournalCraftingOverviewHarvester", "receiveMiddlewareMessage() Invalid Entry " + Arrays.toString(objectArray));
            }
        }
        this.kod();
        this.kls();
        this.kjz();
    }

    private void kod() {
        for (Map.Entry entry : this.edr.entrySet()) {
            String string = (String)entry.getKey();
            int n = SFGamelogicInfo.sby().arm(string);
            int n2 = SFGamelogicInfo.sby().dxi(n);
            String string2 = SFGamelogicInfo.sby().dww(n2);
            if (string2 == null) {
                nhv.aav(5, "SFPlayerJournalCraftingOverviewHarvester", "sortItemsByGroups() ResourceName " + string + " ParentResourceName==NULL.");
                assert (false);
                continue;
            }
            if (this.acff.containsKey(string2)) {
                ((List)this.acff.get(string2)).add(new nhz(string, (Integer)entry.getValue()));
                continue;
            }
            ArrayList arrayList = ner.rzj();
            arrayList.add(new nhz(string, (Integer)entry.getValue()));
            this.acff.put(string2, arrayList);
        }
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateJournalRequest.CreationOverviewHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester:" + SFWebGateJournalRequest.CreationOverviewHarvester.getName();
            return;
        }
        this.kka().aaa(document, this.kkb(), this.knu().abob.klf(), null, this.acdo, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element = this.kka().aal("PostData", false);
        element.appendChild(this.kka().aac(String.valueOf(SFWebGateJournalRequest.CreationDetailsHarvester.ordinal()), "PostLoad", false));
        node.appendChild(element);
        int n = 0;
        Element element2 = this.kka().aal("Groups", false);
        node.appendChild(element2);
        for (Map.Entry entry : this.acff.entrySet()) {
            Element element3 = this.kka().aal("Group", false);
            element2.appendChild(element3);
            String string = (String)entry.getKey();
            int n2 = SFGamelogicInfo.sby().arm(string);
            String string2 = SFResourceConstants.bsl(n2);
            string2 = string2 != null ? string2.replace("_", " ") : "";
            String string3 = SFResourceConstants.aqc(string);
            string3 = string3 == null ? "" : (this.aayr == null || !this.aayr.toLowerCase().contains("woodcutting") && !this.aayr.toLowerCase().contains("construction") ? string3.toLowerCase().replace(" ", "_") : (string.toLowerCase().contains("materials") ? (this.aayr.toLowerCase().contains("woodcutting") ? "woodcutting" : (this.aayr.toLowerCase().contains("construction") ? "construction" : string3.toLowerCase().replace(" ", "_"))) : string3.toLowerCase().replace(" ", "_")));
            int n3 = n++;
            element3.appendChild(this.kka().aac(String.valueOf(n3), "Index", false));
            element3.appendChild(this.kka().aac(string2, "Name", false));
            element3.appendChild(this.kka().aac(string3, "IconFileName", false));
            Element element4 = this.kka().aal("CraftingGridFilters", false);
            element3.appendChild(element4);
            List list = (List)entry.getValue();
            for (int i = 0; i < list.size(); ++i) {
                Element element5 = this.kka().aal("CraftingGridFilter", false);
                element4.appendChild(element5);
                nhz nhz2 = (nhz)list.get(i);
                String string4 = (String)nhz2.getFirst();
                int n4 = (Integer)nhz2.shb();
                int n5 = SFGamelogicInfo.sby().arm(string4);
                njb njb2 = (njb)SFGamelogicInfo.sby().dxj(n5);
                String string5 = SFResourceConstants.brt(n5);
                String string6 = njb2.sav();
                try {
                    if (string6 != null && string6.contains("/")) {
                        int n6 = njb2.sav().lastIndexOf("/");
                        string6 = string6.substring(n6 + 1).replace(".dds", "");
                    }
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    nhv.aav(5, "SFPlayerJournalCraftingOverviewHarvester", "createXMLStructure() Icon File Name [" + string6 + "] For Resource [" + string4 + "]");
                }
                string4 = string4.toLowerCase().replace(" ", "_");
                element5.appendChild(this.kka().aac(String.valueOf(n), "Index", false));
                element5.appendChild(this.kka().aac(string5, "Name", false));
                element5.appendChild(this.kka().aac(SFResourceConstants.aqc(string4), "ResourceName", false));
                element5.appendChild(this.kka().aac(String.valueOf(n4), "Quantity", false));
                element5.appendChild(this.kka().aac(string6, "IconFileName", false));
                ++n;
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aak((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void kiy() {
        this.edr = null;
        this.acff = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

