// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.webgate.SFWebGateRequestOwner;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;

public class dvr
extends afz {
    public dvr(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        this.Dv().a(String.valueOf(this.Du()), SFWebGateRequestOwner.JOURNAL.Value, this.Dw(), this.Dx(), this.bId().eNN.amk());
        SFWebGateJournalRequest sFWebGateJournalRequest = SFWebGateJournalRequest.Root;
        List list = sFWebGateJournalRequest.getChildren();
        if (list != null) {
            for (int i2 = 0; i2 < list.size(); ++i2) {
                this.a((SFWebGateJournalRequest)((Object)list.get(i2)));
            }
        }
    }

    private void a(SFWebGateJournalRequest sFWebGateJournalRequest) {
        List list = sFWebGateJournalRequest.getChildren();
        if (list != null) {
            Element element = this.Dv().b("Menu", true);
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
            Element element2 = this.Dv().b(sFWebGateJournalRequest.toString(), "MenuParent", false);
            element.appendChild(element2);
            for (int i2 = 0; i2 < list.size(); ++i2) {
                SFWebGateJournalRequest sFWebGateJournalRequest2 = (SFWebGateJournalRequest)((Object)list.get(i2));
                Element element3 = this.Dv().b("MenuItem", false);
                element3.appendChild(this.Dv().b(sFWebGateJournalRequest2.getDisplayName(), "MenuItemName", false));
                element3.appendChild(this.Dv().b(String.valueOf(sFWebGateJournalRequest2.ordinal()), "MenuItemID", false));
                element.appendChild(element3);
            }
        }
    }

    @Override
    protected void e() {
        this.MessageDelegator.bv(this.getGUID());
    }
}

