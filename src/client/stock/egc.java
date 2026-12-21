// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;

public class egc
extends eem {
    public egc(ecf ecf2) {
        super(ecf2);
    }

    @Override
    protected void kjd() {
        if (!SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz).canSeeClanVault()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        Integer n = SFDarkfallConfig.bqm(this.lft);
        if (n == null) {
            // empty if block
        }
        fbd fbd2 = (fbd)this.MessageDelegator.aap(13845, this.getGUID(), this.klx().abny);
        fbd2.dqd = this.klx().abob.kle();
        fbd2.agpi = this.aayr;
        fbd2.afxe = this.lfq;
        fbd2.ablp = this.lfs != null && !this.lfs.trim().equals("") ? this.lfs : "desc";
        fbd2.aggz = n != null ? n.intValue() : SFDarkfallConfig$SortSearchBy.PLAYER_NAME.ordinal();
        fbd2.afxf = 20;
        this.MessageDelegator.abd(fbd2);
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.ClanVaultHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester:" + SFWebGateClanRequest.ClanVaultHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element = this.kka().aal("Players", false);
        String[] stringArray = this.abwb.agpo;
        SFGUID[] sFGUIDArray = this.abwb.agpl;
        int[] nArray = this.abwb.agpm;
        int[] nArray2 = this.abwb.agpp;
        int[] nArray3 = this.abwb.agps;
        int[] nArray4 = this.abwb.agpr;
        if (stringArray != null) {
            for (int i = 0; i < stringArray.length; ++i) {
                Element element2 = this.kka().aal("Player", false);
                Element element3 = this.kka().aax(sFGUIDArray[i].getObjectSpaceGUID(), false);
                Element element4 = this.kka().aac(stringArray[i], "FullName", false);
                Element element5 = this.kka().aac(String.valueOf(nArray2[i]), "Alignment", false);
                Element element6 = this.kka().aac(SFDarkfallConstants.aau(nArray3[i]), "Gender", false);
                Element element7 = this.kka().aac(SFDarkfallConstants.aal(nArray4[i]), "Race", false);
                Element element8 = this.kka().aac(SFClanAccessLevelType.getValueByOrdinal(nArray[i]).name(), "RankName", false);
                int n2 = nArray[i];
                SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.Values[n2];
                String string = SFClanAccessLevelType.getClanVaultAccess(sFClanAccessLevelType);
                Element element9 = this.kka().aac(string, "Access", false);
                element2.appendChild(element3);
                element2.appendChild(element4);
                element2.appendChild(element5);
                element2.appendChild(element6);
                element2.appendChild(element7);
                element2.appendChild(element8);
                element2.appendChild(element9);
                element.appendChild(element2);
            }
        }
        node.appendChild(element);
    }
}

