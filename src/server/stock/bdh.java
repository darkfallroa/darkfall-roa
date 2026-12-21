// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.Filters$TimeFilters;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;

public class bdh
extends afz {
    public bdh(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Element element;
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.HighScoreFactionCategoriesHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT Harvester :" + SFWebGateJournalRequest.HighScoreFactionCategoriesHarvester.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        Element element2 = this.Dv().b("PostData", false);
        element2.appendChild(this.Dv().b(String.valueOf(SFWebGateJournalRequest.HighScoreFactionHumanHarvester.ordinal()), "PostLoad", false));
        node.appendChild(element2);
        Element element3 = this.Dv().b("Highscore", false);
        node.appendChild(element3);
        int n2 = 0;
        List list = SFWebGateJournalRequest.HighScoreFactionCategoriesHarvester.getChildren();
        for (SFWebGateJournalRequest sFWebGateJournalRequest : list) {
            element = this.Dv().b("HighscoreData", false);
            element.appendChild(this.Dv().b(sFWebGateJournalRequest.getName(), "Name", false));
            element.appendChild(this.Dv().b(sFWebGateJournalRequest.getName().toLowerCase().replace(" ", "_"), "IconFileName", false));
            element.appendChild(this.Dv().b(String.valueOf(sFWebGateJournalRequest.ordinal()), "Index", false));
            element.appendChild(this.Dv().b(String.valueOf(n2), "Sort", false));
            element3.appendChild(element);
            ++n2;
        }
        Element element4 = this.Dv().b("StatsGridLiveFilter", false);
        for (int i2 = 0; i2 < Filters$TimeFilters.values().length; ++i2) {
            element = this.Dv().b("TimeFilter", false);
            element.appendChild(this.Dv().b(String.valueOf(Filters$TimeFilters.values()[i2].ordinal()), "Index", false));
            element.appendChild(this.Dv().b(Filters$TimeFilters.values()[i2].getNameForControlPointsHighscore(), "Name", false));
            if (i2 == Filters$TimeFilters.Day.ordinal()) {
                element.appendChild(this.Dv().b(Boolean.TRUE.toString(), "Selected", false));
            }
            element4.appendChild(element);
        }
        node.appendChild(element4);
    }

    @Override
    protected void e() {
        this.MessageDelegator.bv(this.getGUID());
    }
}

