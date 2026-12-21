// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.middlewaremessage.SFMiddlewareMessage;

public class ehw
extends ehj {
    private static final int acez = 0;
    private static final int acfa = 1;
    private List acfb = ner.rzj();

    public ehw(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        int n = this.knu().abob.kle().getObjectSpaceGUID();
        String string = "player_crafting_overview";
        String string2 = "Select SkillName,sum(Quantity) As CraftedItems From player_crafting_overview Where GameID=" + abkw + " And   WorldID=" + abkx + " And   CharacterID=" + n + " group by SkillName";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string2);
        this.MessageDelegator.aab(mam2);
    }

    private void aak(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        this.lfu = nopArray.length;
        nhz nhz2 = null;
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            assert (nohArray.length == nojArray.length);
            nhz2 = new nhz();
            block5: for (int j = 0; j < nojArray.length; ++j) {
                switch (j) {
                    case 0: {
                        nhz2.bszv = nojArray[j].toString();
                        continue block5;
                    }
                    case 1: {
                        nhz2.bszw = Float.valueOf(nojArray[j].toString()).intValue();
                    }
                }
            }
            this.acfb.add(nhz2);
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateJournalRequest.CreationHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester : " + SFWebGateJournalRequest.CreationHarvester.getName();
            return;
        }
        this.kka().aaa(document, this.kkb(), this.knu().abob.klf(), null, this.acdo, new nhz[0]);
        Node node = this.kka().klo();
        Element element = this.kka().aal("PostData", false);
        element.appendChild(this.kka().aac(String.valueOf(SFWebGateJournalRequest.CreationOverviewHarvester.ordinal()), "PostLoad", false));
        node.appendChild(element);
        Element element2 = this.kka().aal("Entries", true);
        for (nhz nhz2 : this.acfb) {
            Element element3 = this.kka().aal("Entry", false);
            element3.appendChild(this.kka().aac(((String)nhz2.bszv).replace("s_", "").replace(" ", "_").toLowerCase(), "ID", false));
            element3.appendChild(this.kka().aac(((String)nhz2.bszv).replace("s_", ""), "Skill", false));
            element3.appendChild(this.kka().aac(String.valueOf(nhz2.bszw), "Quantity", false));
            element2.appendChild(element3);
        }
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
    protected void kiy() {
        this.acfb = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

