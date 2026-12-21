// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.webgate.SFWebGateRequestOwner;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;

public class ejs
extends ehj {
    public ejs(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        this.kka().aaa(String.valueOf(this.fin()), SFWebGateRequestOwner.JOURNAL.Value, this.kkb(), this.kkc(), this.knu().abob.klf());
        SFWebGateJournalRequest sFWebGateJournalRequest = SFWebGateJournalRequest.Root;
        List list = sFWebGateJournalRequest.getChildren();
        if (list != null) {
            for (int i = 0; i < list.size(); ++i) {
                this.aaa((SFWebGateJournalRequest)((Object)list.get(i)));
            }
        }
    }

    private void aaa(SFWebGateJournalRequest sFWebGateJournalRequest) {
        List list = sFWebGateJournalRequest.getChildren();
        if (list != null) {
            Element element = this.kka().aal("Menu", true);
            if (sFWebGateJournalRequest.toString().contains(SFWebGateJournalRequest.QuestsParent.getName())) {
                element.setAttribute("Index".toLowerCase(), String.valueOf(2));
            }
            if (sFWebGateJournalRequest.toString().contains(SFWebGateJournalRequest.MeditationParent.getName())) {
                element.setAttribute("Index".toLowerCase(), String.valueOf(3));
            }
            if (sFWebGateJournalRequest.toString().contains(SFWebGateJournalRequest.NotesParent.getName())) {
                element.setAttribute("Index".toLowerCase(), String.valueOf(4));
            }
            if (sFWebGateJournalRequest.toString().contains(SFWebGateJournalRequest.FightsParent.getName())) {
                element.setAttribute("Index".toLowerCase(), String.valueOf(0));
            }
            if (sFWebGateJournalRequest.toString().contains(SFWebGateJournalRequest.FriendsParent.getName())) {
                element.setAttribute("Index".toLowerCase(), String.valueOf(1));
            }
            if (sFWebGateJournalRequest.toString().contains(SFWebGateJournalRequest.PlayerStatisticsParent.getName())) {
                element.setAttribute("Index".toLowerCase(), String.valueOf(5));
            }
            if (sFWebGateJournalRequest.toString().contains(SFWebGateJournalRequest.GlobalStatisticsParent.getName())) {
                element.setAttribute("Index".toLowerCase(), String.valueOf(6));
            }
            if (sFWebGateJournalRequest.toString().contains(SFWebGateJournalRequest.HouseParent.getName())) {
                element.setAttribute("Index".toLowerCase(), String.valueOf(7));
            }
            Element element2 = this.kka().aac(sFWebGateJournalRequest.toString(), "MenuParent", false);
            element.appendChild(element2);
            for (int i = 0; i < list.size(); ++i) {
                SFWebGateJournalRequest sFWebGateJournalRequest2 = (SFWebGateJournalRequest)((Object)list.get(i));
                Element element3 = this.kka().aal("MenuItem", false);
                element3.appendChild(this.kka().aac(sFWebGateJournalRequest2.getDisplayName(), "MenuItemName", false));
                element3.appendChild(this.kka().aac(String.valueOf(sFWebGateJournalRequest2.ordinal()), "MenuItemID", false));
                element.appendChild(element3);
            }
        }
    }

    @Override
    protected void kiy() {
        this.MessageDelegator.aoi(this.getGUID());
    }
}

