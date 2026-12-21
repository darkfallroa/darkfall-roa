// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate.journal.harvester;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.gamelogic.framework.webgate.journal.harvester.SFPlayerJournalDestructionHarvester$StructureTypes;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGamelogicInfo;

public class SFPlayerJournalDestructionHarvester
extends ehj {
    private String acfp = null;
    private String acfq = null;
    private String acfr = null;
    private String acfs = null;
    private static final int acft = 0;
    private static final int acfu = 1;
    private static final int acfv = 2;
    private static final int acfw = 3;

    public SFPlayerJournalDestructionHarvester(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        int n = this.knu().abob.kle().getObjectSpaceGUID();
        String string = "'" + SFGamelogicInfo.sby().dww(SFResourceConstants.uxx) + "'";
        String string2 = "'" + SFGamelogicInfo.sby().dww(SFResourceConstants.uti) + "'";
        String string3 = "'" + SFGamelogicInfo.sby().dww(SFResourceConstants.utq) + "'";
        String string4 = "'" + SFGamelogicInfo.sby().dww(SFResourceConstants.uub) + "'";
        String string5 = "Select (Select count(ResourceName) From player_destroyed_resource_history Where ParentResourceName=" + string + " And GameID=" + abkw + " And WorldID=" + abkx + " And CharacterID=" + n + ") AS  City_Structures,(Select count(ResourceName) From player_destroyed_resource_history Where ParentResourceName=" + string2 + " And GameID=" + abkw + " And WorldID=" + abkx + " And CharacterID=" + n + ") AS  Cannons,(Select count(ResourceName) From player_destroyed_resource_history Where ParentResourceName=" + string3 + " And GameID=" + abkw + " And WorldID=" + abkx + " And CharacterID=" + n + ") AS  WarHulks,(Select count(ResourceName) From player_destroyed_resource_history Where ParentResourceName=" + string4 + " And GameID=" + abkw + " And WorldID=" + abkx + " And CharacterID=" + n + ") AS  Ships";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string5);
        this.MessageDelegator.aab(mam2);
    }

    private void aak(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        this.lfu = nopArray.length;
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            assert (nohArray.length == nojArray.length);
            block7: for (int j = 0; j < nojArray.length; ++j) {
                switch (j) {
                    case 0: {
                        this.acfp = nojArray[j].toString();
                        continue block7;
                    }
                    case 1: {
                        this.acfq = nojArray[j].toString();
                        continue block7;
                    }
                    case 2: {
                        this.acfr = nojArray[j].toString();
                        continue block7;
                    }
                    case 3: {
                        this.acfs = nojArray[j].toString();
                    }
                }
            }
        }
        this.kls();
        this.kjz();
    }

    @Override
    public void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateJournalRequest.DestructionHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.DestructionHarvester.getName();
            return;
        }
        this.kka().aaa(document, this.kkb(), this.knu().abob.klf(), null, this.acdo, new nhz[0]);
        Node node = this.kka().klo();
        Element element = this.kka().aal("PostData", false);
        element.appendChild(this.kka().aac(String.valueOf(SFWebGateJournalRequest.DestructionDetaisHarvester.ordinal()), "PostLoad", false));
        node.appendChild(element);
        Element element2 = this.kka().aal("Entries", false);
        Element element3 = this.kka().aal("Entry", false);
        element3.appendChild(this.kka().aac(SFPlayerJournalDestructionHarvester$StructureTypes.City_Buildings.getName(), "Name", false));
        element3.appendChild(this.kka().aac(SFPlayerJournalDestructionHarvester$StructureTypes.City_Buildings.getFakeIDName(), "ID", false));
        element3.appendChild(this.kka().aac(this.acfp, "Quantity", false));
        Element element4 = this.kka().aal("Entry", false);
        element4.appendChild(this.kka().aac(SFPlayerJournalDestructionHarvester$StructureTypes.Cannons.getName(), "Name", false));
        element4.appendChild(this.kka().aac(SFPlayerJournalDestructionHarvester$StructureTypes.Cannons.getFakeIDName(), "ID", false));
        element4.appendChild(this.kka().aac(this.acfq, "Quantity", false));
        Element element5 = this.kka().aal("Entry", false);
        element5.appendChild(this.kka().aac(SFPlayerJournalDestructionHarvester$StructureTypes.War_Hulks.getName(), "Name", false));
        element5.appendChild(this.kka().aac(SFPlayerJournalDestructionHarvester$StructureTypes.War_Hulks.getFakeIDName(), "ID", false));
        element5.appendChild(this.kka().aac(this.acfr, "Quantity", false));
        Element element6 = this.kka().aal("Entry", false);
        element6.appendChild(this.kka().aac(SFPlayerJournalDestructionHarvester$StructureTypes.Ships.getName(), "Name", false));
        element6.appendChild(this.kka().aac(SFPlayerJournalDestructionHarvester$StructureTypes.Ships.getFakeIDName(), "ID", false));
        element6.appendChild(this.kka().aac(this.acfs, "Quantity", false));
        element2.appendChild(element3);
        element2.appendChild(element4);
        element2.appendChild(element5);
        element2.appendChild(element6);
        node.appendChild(element2);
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
    public void kiy() {
        this.acfp = null;
        this.acfq = null;
        this.acfr = null;
        this.acfs = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

