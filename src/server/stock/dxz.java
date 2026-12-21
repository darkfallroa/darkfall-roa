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
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.middlewaremessage.SFMiddlewareMessage;

public class dxz
extends afz {
    private static final int abI = 0;
    private static final int eKa = 1;
    private Map cRm = kvs.cgz();
    private Map eKb = kvs.cgz();

    public dxz(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        if (this.tM == null || this.tM.trim().equals("")) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        int n2 = this.bId().eNN.EC().getObjectSpaceGUID();
        String string = "player_crafting_overview";
        String string2 = " And SkillName='s_" + this.tM + "'";
        String string3 = "SELECT  ResourceName,Sum(Quantity) From player_crafting_overview Where GameID=" + bba + " And   WorldID=" + bbb + " And   CharacterID=" + n2 + string2 + " Group By ResourceName";
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string3);
        this.MessageDelegator.b(bck2);
    }

    private void a(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        this.tP = hiuArray.length;
        String string = null;
        int n2 = 0;
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            Object[] objectArray = hiuArray[i2].bqM();
            assert (lpsArray.length == objectArray.length);
            try {
                block7: for (int i3 = 0; i3 < objectArray.length; ++i3) {
                    switch (i3) {
                        case 0: {
                            string = objectArray[i3].toString();
                            continue block7;
                        }
                        case 1: {
                            n2 = Float.valueOf(objectArray[i3].toString()).intValue();
                        }
                    }
                }
                this.cRm.put(string, n2);
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                dkh.c(5, "SFPlayerJournalCraftingOverviewHarvester", "receiveMiddlewareMessage() Invalid Entry " + Arrays.toString(objectArray));
            }
        }
        this.axE();
        this.d();
        this.Dt();
    }

    private void axE() {
        for (Map.Entry entry : this.cRm.entrySet()) {
            String string = (String)entry.getKey();
            int n2 = hsj.bvJ().getType(string);
            int n3 = hsj.bvJ().ph(n2);
            String string2 = hsj.bvJ().getName(n3);
            if (string2 == null) {
                dkh.c(5, "SFPlayerJournalCraftingOverviewHarvester", "sortItemsByGroups() ResourceName " + string + " ParentResourceName==NULL.");
                assert (false);
                continue;
            }
            if (this.eKb.containsKey(string2)) {
                ((List)this.eKb.get(string2)).add(new gms(string, entry.getValue()));
                continue;
            }
            ArrayList arrayList = kvs.cgy();
            arrayList.add(new gms(string, entry.getValue()));
            this.eKb.put(string2, arrayList);
        }
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.CreationOverviewHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester:" + SFWebGateJournalRequest.CreationOverviewHarvester.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element = this.Dv().b("PostData", false);
        element.appendChild(this.Dv().b(String.valueOf(SFWebGateJournalRequest.CreationDetailsHarvester.ordinal()), "PostLoad", false));
        node.appendChild(element);
        int n2 = 0;
        Element element2 = this.Dv().b("Groups", false);
        node.appendChild(element2);
        for (Map.Entry entry : this.eKb.entrySet()) {
            Element element3 = this.Dv().b("Group", false);
            element2.appendChild(element3);
            String string = (String)entry.getKey();
            int n3 = hsj.bvJ().getType(string);
            String string2 = lft.JB(n3);
            string2 = string2 != null ? string2.replace("_", " ") : "";
            String string3 = lft.rx(string);
            string3 = string3 == null ? "" : (this.tM == null || !this.tM.toLowerCase().contains("woodcutting") && !this.tM.toLowerCase().contains("construction") ? string3.toLowerCase().replace(" ", "_") : (string.toLowerCase().contains("materials") ? (this.tM.toLowerCase().contains("woodcutting") ? "woodcutting" : (this.tM.toLowerCase().contains("construction") ? "construction" : string3.toLowerCase().replace(" ", "_"))) : string3.toLowerCase().replace(" ", "_")));
            int n4 = n2++;
            element3.appendChild(this.Dv().b(String.valueOf(n4), "Index", false));
            element3.appendChild(this.Dv().b(string2, "Name", false));
            element3.appendChild(this.Dv().b(string3, "IconFileName", false));
            Element element4 = this.Dv().b("CraftingGridFilters", false);
            element3.appendChild(element4);
            List list = (List)entry.getValue();
            for (int i2 = 0; i2 < list.size(); ++i2) {
                Element element5 = this.Dv().b("CraftingGridFilter", false);
                element4.appendChild(element5);
                gms gms2 = (gms)list.get(i2);
                String string4 = (String)gms2.getFirst();
                int n5 = (Integer)gms2.bfS();
                int n6 = hsj.bvJ().getType(string4);
                cex cex2 = (cex)hsj.bvJ().pi(n6);
                String string5 = lft.Jn(n6);
                String string6 = cex2.Km();
                try {
                    if (string6 != null && string6.contains("/")) {
                        int n7 = cex2.Km().lastIndexOf("/");
                        string6 = string6.substring(n7 + 1).replace(".dds", "");
                    }
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    dkh.c(5, "SFPlayerJournalCraftingOverviewHarvester", "createXMLStructure() Icon File Name [" + string6 + "] For Resource [" + string4 + "]");
                }
                string4 = string4.toLowerCase().replace(" ", "_");
                element5.appendChild(this.Dv().b(String.valueOf(n2), "Index", false));
                element5.appendChild(this.Dv().b(string5, "Name", false));
                element5.appendChild(this.Dv().b(lft.rx(string4), "ResourceName", false));
                element5.appendChild(this.Dv().b(String.valueOf(n5), "Quantity", false));
                element5.appendChild(this.Dv().b(string6, "IconFileName", false));
                ++n2;
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.a((ekn)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void e() {
        this.cRm = null;
        this.eKb = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

