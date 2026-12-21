// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;

public class edx
extends ecs {
    public edx(ecf ecf2) {
        super(ecf2);
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.GetClansForPoliticsHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.GetClansForPoliticsHarvester.getName();
            return;
        }
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), null, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element = this.kka().aal("Clans", false);
        for (erz erz2 : this.aayl.keySet()) {
            fah fah2 = (fah)this.aayl.get(erz2);
            Element element2 = this.kka().aal("Clan", false);
            element.appendChild(element2);
            element2.appendChild(this.kka().abj(fah2.auz(), false));
            element2.appendChild(this.kka().aac(fah2.awc(), "ClanName", false));
            element2.appendChild(this.kka().aac(String.valueOf(fah2.kus()), "MembersNumber", false));
            String[] stringArray = fah2.eel();
            StringBuffer stringBuffer = new StringBuffer();
            for (String string : stringArray) {
                if (stringBuffer.length() == 0) {
                    stringBuffer.append(string);
                    continue;
                }
                stringBuffer.append("," + string);
            }
            element2.appendChild(this.kka().aac(stringBuffer.toString(), "Races", false));
            element2.appendChild(this.kka().aac(erz2.avy() + " " + erz2.avw(), "FullName", false));
        }
        node.appendChild(element);
    }
}

