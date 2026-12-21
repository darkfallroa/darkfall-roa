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

public class eih
extends ehj {
    public eih(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Element element;
        Document document = (Document)ebs.abko.get(SFWebGateJournalRequest.HighScoreFactionCategoriesHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT Harvester :" + SFWebGateJournalRequest.HighScoreFactionCategoriesHarvester.getName();
            return;
        }
        this.kka().aaa(document, this.kkb(), this.knu().abob.klf(), null, this.acdo, new nhz[0]);
        Node node = this.kka().klo();
        Element element2 = this.kka().aal("PostData", false);
        element2.appendChild(this.kka().aac(String.valueOf(SFWebGateJournalRequest.HighScoreFactionHumanHarvester.ordinal()), "PostLoad", false));
        node.appendChild(element2);
        Element element3 = this.kka().aal("Highscore", false);
        node.appendChild(element3);
        int n = 0;
        List list = SFWebGateJournalRequest.HighScoreFactionCategoriesHarvester.getChildren();
        for (SFWebGateJournalRequest sFWebGateJournalRequest : list) {
            element = this.kka().aal("HighscoreData", false);
            element.appendChild(this.kka().aac(sFWebGateJournalRequest.getName(), "Name", false));
            element.appendChild(this.kka().aac(sFWebGateJournalRequest.getName().toLowerCase().replace(" ", "_"), "IconFileName", false));
            element.appendChild(this.kka().aac(String.valueOf(sFWebGateJournalRequest.ordinal()), "Index", false));
            element.appendChild(this.kka().aac(String.valueOf(n), "Sort", false));
            element3.appendChild(element);
            ++n;
        }
        Element element4 = this.kka().aal("StatsGridLiveFilter", false);
        for (int i = 0; i < Filters$TimeFilters.values().length; ++i) {
            element = this.kka().aal("TimeFilter", false);
            element.appendChild(this.kka().aac(String.valueOf(Filters$TimeFilters.values()[i].ordinal()), "Index", false));
            element.appendChild(this.kka().aac(Filters$TimeFilters.values()[i].getNameForControlPointsHighscore(), "Name", false));
            if (i == Filters$TimeFilters.Day.ordinal()) {
                element.appendChild(this.kka().aac(Boolean.TRUE.toString(), "Selected", false));
            }
            element4.appendChild(element);
        }
        node.appendChild(element4);
    }

    @Override
    protected void kiy() {
        this.MessageDelegator.aoi(this.getGUID());
    }
}

