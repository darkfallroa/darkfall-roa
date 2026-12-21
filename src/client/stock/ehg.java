// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.SFWebGateRequestOwner;
import spenefett.gamelogic.framework.webgate.external.SFWebGateExternalRequest;

public class ehg
extends egx {
    private boolean acdj = true;

    public ehg(ehb ehb2) {
        super(ehb2);
        this.abky = false;
    }

    @Override
    public void eck() {
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        this.kka().aaa(String.valueOf(SFWebGateExternalRequest.ChallengeRequest.ordinal()), SFWebGateRequestOwner.EXTERNAL_BROWSER.Value, this.kkb(), this.kkc(), null);
        if (this.acdj) {
            this.kka().aua("Browser/Login/Login");
        } else {
            this.abky = true;
            this.kka().aal("ObjectData", true);
            Node node = this.kka().klo();
            if (node != null) {
                node.appendChild(this.kka().aac("true", "Logout", false));
            }
        }
    }

    @Override
    protected void kiy() {
        this.MessageDelegator.aoi(this.getGUID());
    }

    public void avd(boolean bl) {
        this.acdj = bl;
    }
}

