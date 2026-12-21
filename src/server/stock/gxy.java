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

public class gxy
extends afz {
    private static final int aeS = 0;
    private static final int m = 1;
    private List hNj = kvs.cgy();

    public gxy(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        int n2 = this.bId().eNN.EC().getObjectSpaceGUID();
        String string = "player_crafting_overview";
        String string2 = "Select SkillName,sum(Quantity) As CraftedItems From player_crafting_overview Where GameID=" + bba + " And   WorldID=" + bbb + " And   CharacterID=" + n2 + " group by SkillName";
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string2);
        this.MessageDelegator.b(bck2);
    }

    private void a(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        this.tP = hiuArray.length;
        gms gms2 = null;
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            czn[] cznArray = hiuArray[i2].bqM();
            assert (lpsArray.length == cznArray.length);
            gms2 = new gms();
            block5: for (int i3 = 0; i3 < cznArray.length; ++i3) {
                switch (i3) {
                    case 0: {
                        gms2.fGI = cznArray[i3].toString();
                        continue block5;
                    }
                    case 1: {
                        gms2.fGJ = Float.valueOf(cznArray[i3].toString()).intValue();
                    }
                }
            }
            this.hNj.add(gms2);
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.CreationHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester : " + SFWebGateJournalRequest.CreationHarvester.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        Element element = this.Dv().b("PostData", false);
        element.appendChild(this.Dv().b(String.valueOf(SFWebGateJournalRequest.CreationOverviewHarvester.ordinal()), "PostLoad", false));
        node.appendChild(element);
        Element element2 = this.Dv().b("Entries", true);
        for (gms gms2 : this.hNj) {
            Element element3 = this.Dv().b("Entry", false);
            element3.appendChild(this.Dv().b(((String)gms2.fGI).replace("s_", "").replace(" ", "_").toLowerCase(), "ID", false));
            element3.appendChild(this.Dv().b(((String)gms2.fGI).replace("s_", ""), "Skill", false));
            element3.appendChild(this.Dv().b(String.valueOf(gms2.fGJ), "Quantity", false));
            element2.appendChild(element3);
        }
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
        this.hNj = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

