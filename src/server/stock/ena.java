// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.webgate.SFWebGateRequestOwner;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.framework.webgate.external.SFWebGateExternalRequest;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;

public class ena
extends lec {
    private final hee eNN;

    public ena(jci jci2, hee hee2) {
        super(jci2);
        this.eNN = hee2;
        this.bbc = false;
    }

    @Override
    public void b() {
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        this.Dv().a(String.valueOf(SFWebGateExternalRequest.Sections.ordinal()), SFWebGateRequestOwner.EXTERNAL_BROWSER.Value, this.Dw(), this.Dx(), this.eNN.amk());
        this.Dv().bh("Browser/Sections/Sections");
        Element element = this.Dv().b("Section", true);
        element.appendChild(this.Dv().b("Journal", "ControlName", false));
        element.appendChild(this.Dv().b(SFWebGateRequestOwner.JOURNAL.Value, "RequestOwner", false));
        String string = String.valueOf(SFWebGateJournalRequest.StartPageHarvester.getRequestType());
        element.appendChild(this.Dv().b(string, "Action", false));
        element = this.Dv().b("Section", true);
        element.appendChild(this.Dv().b("Clan", "ControlName", false));
        element.appendChild(this.Dv().b(SFWebGateRequestOwner.CLAN.Value, "RequestOwner", false));
        string = String.valueOf(SFWebGateClanRequest.StartPageHarvester.ordinal());
        element.appendChild(this.Dv().b(string, "Action", false));
    }

    @Override
    protected void e() {
        this.MessageDelegator.bv(this.getGUID());
    }
}

