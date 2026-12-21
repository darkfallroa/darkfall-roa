// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.gamelogic.framework.webgate.journal.harvester.SFPlayerJournalDestructionHarvester$StructureTypes;
import spenefett.middlewaremessage.SFMiddlewareMessage;

public class jjg
extends afz {
    private String jCW = null;
    private String jCX = null;
    private String jCY = null;
    private String jCZ = null;
    private static final int jDa = 0;
    private static final int jDb = 1;
    private static final int jDc = 2;
    private static final int jDd = 3;

    public jjg(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        int n2 = this.bId().eNN.EC().getObjectSpaceGUID();
        String string = "'" + hsj.bvJ().getName(lft.leB) + "'";
        String string2 = "'" + hsj.bvJ().getName(lft.lcS) + "'";
        String string3 = "'" + hsj.bvJ().getName(lft.lcY) + "'";
        String string4 = "'" + hsj.bvJ().getName(lft.ldi) + "'";
        String string5 = "Select (Select count(ResourceName) From player_destroyed_resource_history Where ParentResourceName=" + string + " And GameID=" + bba + " And WorldID=" + bbb + " And CharacterID=" + n2 + ") AS  City_Structures," + "(Select count(ResourceName) From " + "player_destroyed_resource_history" + " Where ParentResourceName=" + string2 + " And GameID=" + bba + " And WorldID=" + bbb + " And CharacterID=" + n2 + ") AS  Cannons," + "(Select count(ResourceName) From " + "player_destroyed_resource_history" + " Where ParentResourceName=" + string3 + " And GameID=" + bba + " And WorldID=" + bbb + " And CharacterID=" + n2 + ") AS  WarHulks," + "(Select count(ResourceName) From " + "player_destroyed_resource_history" + " Where ParentResourceName=" + string4 + " And GameID=" + bba + " And WorldID=" + bbb + " And CharacterID=" + n2 + ") AS  Ships";
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string5);
        this.MessageDelegator.b(bck2);
    }

    private void a(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        this.tP = hiuArray.length;
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            czn[] cznArray = hiuArray[i2].bqM();
            assert (lpsArray.length == cznArray.length);
            block7: for (int i3 = 0; i3 < cznArray.length; ++i3) {
                switch (i3) {
                    case 0: {
                        this.jCW = cznArray[i3].toString();
                        continue block7;
                    }
                    case 1: {
                        this.jCX = cznArray[i3].toString();
                        continue block7;
                    }
                    case 2: {
                        this.jCY = cznArray[i3].toString();
                        continue block7;
                    }
                    case 3: {
                        this.jCZ = cznArray[i3].toString();
                    }
                }
            }
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.DestructionHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.DestructionHarvester.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        Element element = this.Dv().b("PostData", false);
        element.appendChild(this.Dv().b(String.valueOf(SFWebGateJournalRequest.DestructionDetaisHarvester.ordinal()), "PostLoad", false));
        node.appendChild(element);
        Element element2 = this.Dv().b("Entries", false);
        Element element3 = this.Dv().b("Entry", false);
        element3.appendChild(this.Dv().b(SFPlayerJournalDestructionHarvester$StructureTypes.City_Buildings.getName(), "Name", false));
        element3.appendChild(this.Dv().b(SFPlayerJournalDestructionHarvester$StructureTypes.City_Buildings.getFakeIDName(), "ID", false));
        element3.appendChild(this.Dv().b(this.jCW, "Quantity", false));
        Element element4 = this.Dv().b("Entry", false);
        element4.appendChild(this.Dv().b(SFPlayerJournalDestructionHarvester$StructureTypes.Cannons.getName(), "Name", false));
        element4.appendChild(this.Dv().b(SFPlayerJournalDestructionHarvester$StructureTypes.Cannons.getFakeIDName(), "ID", false));
        element4.appendChild(this.Dv().b(this.jCX, "Quantity", false));
        Element element5 = this.Dv().b("Entry", false);
        element5.appendChild(this.Dv().b(SFPlayerJournalDestructionHarvester$StructureTypes.War_Hulks.getName(), "Name", false));
        element5.appendChild(this.Dv().b(SFPlayerJournalDestructionHarvester$StructureTypes.War_Hulks.getFakeIDName(), "ID", false));
        element5.appendChild(this.Dv().b(this.jCY, "Quantity", false));
        Element element6 = this.Dv().b("Entry", false);
        element6.appendChild(this.Dv().b(SFPlayerJournalDestructionHarvester$StructureTypes.Ships.getName(), "Name", false));
        element6.appendChild(this.Dv().b(SFPlayerJournalDestructionHarvester$StructureTypes.Ships.getFakeIDName(), "ID", false));
        element6.appendChild(this.Dv().b(this.jCZ, "Quantity", false));
        element2.appendChild(element3);
        element2.appendChild(element4);
        element2.appendChild(element5);
        element2.appendChild(element6);
        node.appendChild(element2);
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
        this.jCW = null;
        this.jCX = null;
        this.jCY = null;
        this.jCZ = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

