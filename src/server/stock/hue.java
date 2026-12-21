// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.SFWebGateRequestOwner;
import spenefett.gamelogic.framework.webgate.external.SFWebGateExternalRequest;

public class hue
extends lec {
    private boolean izW = true;

    public hue(jci jci2) {
        super(jci2);
        this.bbc = false;
    }

    @Override
    public void b() {
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        this.Dv().a(String.valueOf(SFWebGateExternalRequest.ChallengeRequest.ordinal()), SFWebGateRequestOwner.EXTERNAL_BROWSER.Value, this.Dw(), this.Dx(), null);
        if (this.izW) {
            this.Dv().bh("Browser/Login/Login");
        } else {
            this.bbc = true;
            this.Dv().b("ObjectData", true);
            Node node = this.Dv().oT();
            if (node != null) {
                node.appendChild(this.Dv().b("true", "Logout", false));
            }
        }
    }

    @Override
    protected void e() {
        this.MessageDelegator.bv(this.getGUID());
    }

    public void lB(boolean bl2) {
        this.izW = bl2;
    }
}

