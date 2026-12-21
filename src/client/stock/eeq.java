// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.util.SFGUID;

public class eeq
extends ecb {
    private SFGUID abny = null;
    private List abnr = null;

    public eeq(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        this.abny = this.klx().abny;
        if (this.esz == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        if (this.abny == null || !this.abny.equals(this.esz)) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.kjz();
            return;
        }
        this.chq(this.klx().abnz);
    }

    private void chq(int n) {
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(n);
        if (!sFClanAccessLevelType.canSeeOptions()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        SFWebGateClanRequest sFWebGateClanRequest = SFWebGateClanRequest.OptionsHarvester;
        this.abnr = sFWebGateClanRequest.getChildren(sFClanAccessLevelType);
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.OptionsHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.OptionsHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        Element element = this.kka().aal("PostData", false);
        for (int i = 0; i < this.abnr.size(); ++i) {
            SFWebGateClanRequest sFWebGateClanRequest = (SFWebGateClanRequest)((Object)this.abnr.get(i));
            int n2 = sFWebGateClanRequest.ordinal();
            element.appendChild(this.kka().aac(String.valueOf(n2), "PostSubmit", false));
        }
        node.appendChild(this.kka().aac(this.klx().dqc, "ClanName", false));
        node.appendChild(element);
    }

    @Override
    protected void kiy() {
        this.abnr = null;
        this.abny = null;
        this.esz = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

