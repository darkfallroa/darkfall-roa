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

public class dyr
extends mh {
    private SFGUID eKK = null;
    private List cKG = null;

    public dyr(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        this.eKK = this.bMN().eKK;
        if (this.L == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        if (this.eKK == null || !this.eKK.equals(this.L)) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.Dt();
            return;
        }
        this.cN(this.bMN().coM);
    }

    private void cN(int n2) {
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(n2);
        if (!sFClanAccessLevelType.canSeeOptions()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        SFWebGateClanRequest sFWebGateClanRequest = SFWebGateClanRequest.OptionsHarvester;
        this.cKG = sFWebGateClanRequest.getChildren(sFClanAccessLevelType);
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.OptionsHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.OptionsHarvester.getName();
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        Element element = this.Dv().b("PostData", false);
        for (int i2 = 0; i2 < this.cKG.size(); ++i2) {
            SFWebGateClanRequest sFWebGateClanRequest = (SFWebGateClanRequest)((Object)this.cKG.get(i2));
            int n3 = sFWebGateClanRequest.ordinal();
            element.appendChild(this.Dv().b(String.valueOf(n3), "PostSubmit", false));
        }
        node.appendChild(this.Dv().b(this.bMN().eNL, "ClanName", false));
        node.appendChild(element);
    }

    @Override
    protected void e() {
        this.cKG = null;
        this.eKK = null;
        this.L = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

