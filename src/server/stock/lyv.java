// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;

public class lyv
extends hgx {
    public lyv(dzx dzx2) {
        super(dzx2);
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.GetClansForPoliticsHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.GetClansForPoliticsHarvester.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element = this.Dv().b("Clans", false);
        for (aem aem2 : this.hXl.keySet()) {
            iiy iiy2 = (iiy)this.hXl.get(aem2);
            Element element2 = this.Dv().b("Clan", false);
            element.appendChild(element2);
            element2.appendChild(this.Dv().b(iiy2.nu(), false));
            element2.appendChild(this.Dv().b(iiy2.oP(), "ClanName", false));
            element2.appendChild(this.Dv().b(String.valueOf(iiy2.bEY()), "MembersNumber", false));
            String[] stringArray = iiy2.CQ();
            StringBuffer stringBuffer = new StringBuffer();
            for (String string : stringArray) {
                if (stringBuffer.length() == 0) {
                    stringBuffer.append(string);
                    continue;
                }
                stringBuffer.append(',' + string);
            }
            element2.appendChild(this.Dv().b(stringBuffer.toString(), "Races", false));
            element2.appendChild(this.Dv().b(aem2.ut() + " " + aem2.us(), "FullName", false));
        }
        node.appendChild(element);
    }
}

