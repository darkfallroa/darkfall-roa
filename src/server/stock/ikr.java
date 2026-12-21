// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.StringTokenizer;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class ikr
extends mh {
    private int[] iVh = null;
    private int[] iVi = null;
    private int iVj = 2;
    private boolean iVk = false;

    public ikr(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        SFGUID sFGUID = this.bMN().eKK;
        if (this.L == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        if (sFGUID == null || !sFGUID.equals(this.L)) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.Dt();
            return;
        }
        this.c();
    }

    private void c() {
        this.iVk = SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM).canChangeConfiguration();
        if (!SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM).canSeeConfiguration()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        String string = "SELECT AcceptMembers,AllowedAlignments,AllowedRaces FROM clan_info WHERE ClanGUID=" + this.bMN().eKK.getGUID() + " AND WorldID=" + hip.bbb + " AND GameID=" + hip.bba;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string);
        this.MessageDelegator.b(bck2);
    }

    private void b(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        if (hiuArray.length == 1) {
            czn[] cznArray = hiuArray[0].bqM();
            assert (lpsArray.length == cznArray.length);
            if (cznArray.length == 3) {
                try {
                    Object object;
                    this.iVj = Integer.parseInt(cznArray[0].toString());
                    String string = cznArray[1].toString();
                    if (string != null && !string.equals("null")) {
                        object = new StringTokenizer(string, ":", false);
                        int n2 = 0;
                        this.iVh = new int[((StringTokenizer)object).countTokens()];
                        while (((StringTokenizer)object).hasMoreTokens()) {
                            int n3;
                            String string2 = ((StringTokenizer)object).nextToken();
                            this.iVh[n2] = n3 = Integer.parseInt(string2);
                            ++n2;
                        }
                    }
                    if ((object = cznArray[2].toString()) != null && !((String)object).equals("null")) {
                        StringTokenizer stringTokenizer = new StringTokenizer((String)object, ":", false);
                        int n4 = 0;
                        this.iVi = new int[stringTokenizer.countTokens()];
                        while (stringTokenizer.hasMoreTokens()) {
                            int n5;
                            String string3 = stringTokenizer.nextToken();
                            this.iVi[n4] = n5 = Integer.parseInt(string3);
                            ++n4;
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
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.ConfigurationHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.ConfigurationHarvester.getName();
            return;
        }
        Integer n2 = hdg.iN(this.bMN().eKK);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        if (this.iVk) {
            this.dj(node);
        } else {
            this.dk(node);
        }
    }

    private void dj(Node node) {
        Element element;
        Object object;
        Object object2;
        int n2;
        int n3;
        Object object3;
        Object object4;
        Element element2 = this.Dv().b("PostData", false);
        element2.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.ConfigurationManagementAction.ordinal()), "PostSave", false));
        node.appendChild(element2);
        node.appendChild(this.Dv().b(String.valueOf("TriggerSave"), "PluginCase", false));
        if (this.iVj == 1) {
            object4 = this.Dv().b("CurrentAcceptMembers", false);
            object4.appendChild(this.Dv().b(String.valueOf(1), "CurrentAcceptMembersIndex", false));
            node.appendChild((Node)object4);
        }
        if (this.iVi != null && this.iVi.length > 0) {
            object4 = this.Dv().b("CurrentRaces", false);
            object3 = this.iVi;
            n3 = ((Object)object3).length;
            for (n2 = 0; n2 < n3; ++n2) {
                object2 = object3[n2];
                if (!igs.Cp(object2)) continue;
                object = this.Dv().b("CurrentRace", false);
                object.appendChild(this.Dv().b(String.valueOf(object2), "CurrentRaceIndex", false));
                object4.appendChild((Node)object);
            }
            node.appendChild((Node)object4);
        }
        if (this.iVh != null && this.iVh.length > 0) {
            object4 = this.Dv().b("CurrentAlignments", false);
            object3 = this.iVh;
            n3 = ((Object)object3).length;
            for (n2 = 0; n2 < n3; ++n2) {
                object2 = object3[n2];
                if (object2 != 1 && object2 != -1) continue;
                object = this.Dv().b("CurrentAlignment", false);
                object.appendChild(this.Dv().b(String.valueOf(object2), "CurrentAlignmentIndex", false));
                object4.appendChild((Node)object);
            }
            node.appendChild((Node)object4);
        }
        object4 = "button_race_";
        object3 = ".gif";
        Element element3 = this.Dv().b("Races", false);
        List list = igs.bEy();
        for (object2 = 0; object2 < list.size(); ++object2) {
            object = (String)list.get((int)object2);
            element = this.Dv().b("Race", false);
            element.appendChild(this.Dv().b((String)object, "Name", false));
            element.appendChild(this.Dv().b(String.valueOf(igs.nz((String)object)), "Index", false));
            element.appendChild(this.Dv().b(String.valueOf(1), "Check", false));
            element.appendChild(this.Dv().b((String)object4 + ((String)object).toLowerCase() + (String)object3, "Photo", false));
            element3.appendChild(element);
        }
        node.appendChild(element3);
        String string = "button_alignment_";
        object = ".gif";
        element = this.Dv().b("Alignments", true);
        List list2 = igs.bEz();
        for (int i2 = 0; i2 < list2.size(); ++i2) {
            String string2 = (String)list2.get(i2);
            Element element4 = this.Dv().b("Alignment", false);
            element4.appendChild(this.Dv().b(string2, "Name", false));
            element4.appendChild(this.Dv().b(String.valueOf(igs.nC(string2)), "Index", false));
            element4.appendChild(this.Dv().b(String.valueOf(1), "Check", false));
            element4.appendChild(this.Dv().b(string + string2.toLowerCase() + (String)object, "Photo", false));
            element.appendChild(element4);
        }
        node.appendChild(element);
        Element element5 = this.Dv().b("AcceptMembers", false);
        element5.appendChild(this.Dv().b("Accept", "Name", false));
        element5.appendChild(this.Dv().b(String.valueOf(1), "Index", false));
        element5.appendChild(this.Dv().b(String.valueOf(1), "Check", false));
        node.appendChild(element5);
    }

    private void dk(Node node) {
        Object object;
        node.appendChild(this.Dv().b(String.valueOf("TriggerResult"), "PluginCase", false));
        Element element = this.Dv().b("Races", false);
        if (this.iVi != null && this.iVi.length > 0) {
            for (Object object2 : (Element)this.iVi) {
                if (!igs.Cp((int)object2)) continue;
                String string = igs.Cq((int)object2);
                object = this.Dv().b("Race", false);
                object.appendChild(this.Dv().b(string, "Name", false));
                object.appendChild(this.Dv().b(String.valueOf((int)object2), "Index", false));
                object.appendChild(this.Dv().b(string.toLowerCase(), "IconFileName", false));
                element.appendChild((Node)object);
            }
            node.appendChild(element);
        }
        Element element2 = this.Dv().b("Alignments", true);
        if (this.iVh != null && this.iVh.length > 0) {
            int[] nArray = this.iVh;
            int n2 = nArray.length;
            for (Object object2 = (Object)false; object2 < n2; ++object2) {
                int n3 = nArray[object2];
                if (n3 != 1 && n3 != -1) continue;
                object = igs.Cr(n3);
                Element element3 = this.Dv().b("Alignment", false);
                element3.appendChild(this.Dv().b((String)object, "Name", false));
                element3.appendChild(this.Dv().b(String.valueOf(n3), "Index", false));
                element3.appendChild(this.Dv().b(((String)object).toLowerCase(), "IconFileName", false));
                element2.appendChild(element3);
            }
        }
        node.appendChild(element2);
        String string = this.iVj == 1 ? "Yes" : "No";
        Element element4 = this.Dv().b("AcceptMembers", false);
        element4.appendChild(this.Dv().b(string, "Name", false));
        node.appendChild(element4);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.b((ekn)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void e() {
        this.iVh = null;
        this.iVi = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

