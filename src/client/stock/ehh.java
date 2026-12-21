// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.webgate.SFWebGateRequestOwner;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.framework.webgate.external.SFWebGateExternalRequest;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;

public class ehh
extends egx {
    private final ebx acdk;

    public ehh(ehb ehb2, ebx ebx2) {
        super(ehb2);
        this.acdk = ebx2;
        this.abky = false;
    }

    @Override
    public void eck() {
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        this.kka().aaa(String.valueOf(SFWebGateExternalRequest.Sections.ordinal()), SFWebGateRequestOwner.EXTERNAL_BROWSER.Value, this.kkb(), this.kkc(), this.acdk.klf());
        this.kka().aua("Browser/Sections/Sections");
        Element element = this.kka().aal("Section", true);
        element.appendChild(this.kka().aac("Journal", "ControlName", false));
        element.appendChild(this.kka().aac(SFWebGateRequestOwner.JOURNAL.Value, "RequestOwner", false));
        String string = String.valueOf(SFWebGateJournalRequest.StartPageHarvester.getRequestType());
        element.appendChild(this.kka().aac(string, "Action", false));
        element = this.kka().aal("Section", true);
        element.appendChild(this.kka().aac("Clan", "ControlName", false));
        element.appendChild(this.kka().aac(SFWebGateRequestOwner.CLAN.Value, "RequestOwner", false));
        string = String.valueOf(SFWebGateClanRequest.StartPageHarvester.ordinal());
        element.appendChild(this.kka().aac(string, "Action", false));
    }

    @Override
    protected void kiy() {
        this.MessageDelegator.aoi(this.getGUID());
    }
}

