// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.StringTokenizer;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class edh
extends ecb {
    private int[] abst = null;
    private int[] absu = null;
    private int absv = 2;
    private boolean absw = false;

    public edh(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        SFGUID sFGUID = this.klx().abny;
        if (this.esz == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        if (sFGUID == null || !sFGUID.equals(this.esz)) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.kjz();
            return;
        }
        this.kjd();
    }

    private void kjd() {
        this.absw = SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz).canChangeConfiguration();
        if (!SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz).canSeeConfiguration()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        String string = "SELECT AcceptMembers,AllowedAlignments,AllowedRaces FROM clan_info WHERE ClanGUID=" + this.klx().abny.getGUID() + " AND WorldID=" + SFDarkfallConfig.abkx + " AND GameID=" + SFDarkfallConfig.abkw;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    private void aax(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        if (nopArray.length == 1) {
            noj[] nojArray = nopArray[0].sqn();
            assert (nohArray.length == nojArray.length);
            if (nojArray.length == 3) {
                try {
                    Object object;
                    this.absv = Integer.parseInt(nojArray[0].toString());
                    String string = nojArray[1].toString();
                    if (string != null && !string.equals("null")) {
                        object = new StringTokenizer(string, ":", false);
                        int n = 0;
                        this.abst = new int[((StringTokenizer)object).countTokens()];
                        while (((StringTokenizer)object).hasMoreTokens()) {
                            int n2;
                            String string2 = ((StringTokenizer)object).nextToken();
                            this.abst[n] = n2 = Integer.parseInt(string2);
                            ++n;
                        }
                    }
                    if ((object = nojArray[2].toString()) != null && !((String)object).equals("null")) {
                        StringTokenizer stringTokenizer = new StringTokenizer((String)object, ":", false);
                        int n = 0;
                        this.absu = new int[stringTokenizer.countTokens()];
                        while (stringTokenizer.hasMoreTokens()) {
                            int n3;
                            String string3 = stringTokenizer.nextToken();
                            this.absu[n] = n3 = Integer.parseInt(string3);
                            ++n;
                        }
                    }
                }
                catch (NumberFormatException numberFormatException) {
                }
                catch (NullPointerException nullPointerException) {
                    // empty catch block
                }
            }
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.ConfigurationHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.ConfigurationHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.klx().abny);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        if (this.absw) {
            this.aaq(node);
        } else {
            this.aar(node);
        }
    }

    private void aaq(Node node) {
        Element element;
        Object object;
        Object object2;
        int n;
        int n2;
        Object object3;
        Object object4;
        Element element2 = this.kka().aal("PostData", false);
        element2.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.ConfigurationManagementAction.ordinal()), "PostSave", false));
        node.appendChild(element2);
        node.appendChild(this.kka().aac(String.valueOf("TriggerSave"), "PluginCase", false));
        if (this.absv == 1) {
            object4 = this.kka().aal("CurrentAcceptMembers", false);
            object4.appendChild(this.kka().aac(String.valueOf(1), "CurrentAcceptMembersIndex", false));
            node.appendChild((Node)object4);
        }
        if (this.absu != null && this.absu.length > 0) {
            object4 = this.kka().aal("CurrentRaces", false);
            object3 = this.absu;
            n2 = ((Object)object3).length;
            for (n = 0; n < n2; ++n) {
                object2 = object3[n];
                if (!SFDarkfallConstants.aak(object2)) continue;
                object = this.kka().aal("CurrentRace", false);
                object.appendChild(this.kka().aac(String.valueOf(object2), "CurrentRaceIndex", false));
                object4.appendChild((Node)object);
            }
            node.appendChild((Node)object4);
        }
        if (this.abst != null && this.abst.length > 0) {
            object4 = this.kka().aal("CurrentAlignments", false);
            object3 = this.abst;
            n2 = ((Object)object3).length;
            for (n = 0; n < n2; ++n) {
                object2 = object3[n];
                if (object2 != 1 && object2 != -1) continue;
                object = this.kka().aal("CurrentAlignment", false);
                object.appendChild(this.kka().aac(String.valueOf(object2), "CurrentAlignmentIndex", false));
                object4.appendChild((Node)object);
            }
            node.appendChild((Node)object4);
        }
        object4 = "button_race_";
        object3 = ".gif";
        Element element3 = this.kka().aal("Races", false);
        List list = SFDarkfallConstants.acr();
        for (object2 = 0; object2 < list.size(); ++object2) {
            object = (String)list.get((int)object2);
            element = this.kka().aal("Race", false);
            element.appendChild(this.kka().aac((String)object, "Name", false));
            element.appendChild(this.kka().aac(String.valueOf(SFDarkfallConstants.aaq((String)object)), "Index", false));
            element.appendChild(this.kka().aac(String.valueOf(1), "Check", false));
            element.appendChild(this.kka().aac((String)object4 + ((String)object).toLowerCase() + (String)object3, "Photo", false));
            element3.appendChild(element);
        }
        node.appendChild(element3);
        String string = "button_alignment_";
        object = ".gif";
        element = this.kka().aal("Alignments", true);
        List list2 = SFDarkfallConstants.acs();
        for (int i = 0; i < list2.size(); ++i) {
            String string2 = (String)list2.get(i);
            Element element4 = this.kka().aal("Alignment", false);
            element4.appendChild(this.kka().aac(string2, "Name", false));
            element4.appendChild(this.kka().aac(String.valueOf(SFDarkfallConstants.aat(string2)), "Index", false));
            element4.appendChild(this.kka().aac(String.valueOf(1), "Check", false));
            element4.appendChild(this.kka().aac(string + string2.toLowerCase() + (String)object, "Photo", false));
            element.appendChild(element4);
        }
        node.appendChild(element);
        Element element5 = this.kka().aal("AcceptMembers", false);
        element5.appendChild(this.kka().aac("Accept", "Name", false));
        element5.appendChild(this.kka().aac(String.valueOf(1), "Index", false));
        element5.appendChild(this.kka().aac(String.valueOf(1), "Check", false));
        node.appendChild(element5);
    }

    private void aar(Node node) {
        Object object;
        node.appendChild(this.kka().aac(String.valueOf("TriggerResult"), "PluginCase", false));
        Element element = this.kka().aal("Races", false);
        if (this.absu != null && this.absu.length > 0) {
            for (Object object2 : (Element)this.absu) {
                if (!SFDarkfallConstants.aak((int)object2)) continue;
                String string = SFDarkfallConstants.aal((int)object2);
                object = this.kka().aal("Race", false);
                object.appendChild(this.kka().aac(string, "Name", false));
                object.appendChild(this.kka().aac(String.valueOf((int)object2), "Index", false));
                object.appendChild(this.kka().aac(string.toLowerCase(), "IconFileName", false));
                element.appendChild((Node)object);
            }
            node.appendChild(element);
        }
        Element element2 = this.kka().aal("Alignments", true);
        if (this.abst != null && this.abst.length > 0) {
            int[] nArray = this.abst;
            int n = nArray.length;
            for (Object object2 = (Object)false; object2 < n; ++object2) {
                int n2 = nArray[object2];
                if (n2 != 1 && n2 != -1) continue;
                object = SFDarkfallConstants.aam(n2);
                Element element3 = this.kka().aal("Alignment", false);
                element3.appendChild(this.kka().aac((String)object, "Name", false));
                element3.appendChild(this.kka().aac(String.valueOf(n2), "Index", false));
                element3.appendChild(this.kka().aac(((String)object).toLowerCase(), "IconFileName", false));
                element2.appendChild(element3);
            }
        }
        node.appendChild(element2);
        String string = this.absv == 1 ? "Yes" : "No";
        Element element4 = this.kka().aal("AcceptMembers", false);
        element4.appendChild(this.kka().aac(string, "Name", false));
        node.appendChild(element4);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aax((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void kiy() {
        this.abst = null;
        this.absu = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

