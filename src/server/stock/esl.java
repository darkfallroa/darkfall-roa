// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class esl
extends afz {
    private bik fzT = null;
    private ewg fzU = null;
    private ihw fzV = null;
    private hep fzW = null;

    public esl(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        ixz ixz2 = (ixz)this.MessageDelegator.a(23839, this.getGUID(), this.bId().eNN.EC());
        ixz2.jse = true;
        this.MessageDelegator.w(ixz2);
    }

    private void a(bik bik2) {
        SFGUID sFGUID = bik2.bso;
        if (sFGUID == null) {
            this.aHY();
            this.Dt();
            return;
        }
        this.fzT = bik2;
        ecn ecn2 = (ecn)this.MessageDelegator.a(23820, this.getGUID(), sFGUID);
        this.MessageDelegator.w(ecn2);
        jjh jjh2 = (jjh)this.MessageDelegator.a(23829, this.getGUID(), sFGUID);
        this.MessageDelegator.w(jjh2);
        huj huj2 = (huj)this.MessageDelegator.a(23825, this.getGUID(), this.fzT.bso);
        this.MessageDelegator.w(huj2);
    }

    private void a(ewg ewg2) {
        this.fzU = ewg2;
        if (this.fzV != null && this.fzW != null) {
            this.d();
            this.Dt();
        }
    }

    private void a(ihw ihw2) {
        this.fzV = ihw2;
        if (this.fzU != null && this.fzW != null) {
            this.d();
            this.Dt();
        }
    }

    private void a(hep hep2) {
        this.fzW = hep2;
        if (this.fzU != null && this.fzV != null) {
            this.d();
            this.Dt();
        }
    }

    private void aHY() {
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.HouseHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.HouseHarvester.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
    }

    @Override
    protected void d() {
        Object object;
        Object object2;
        Object object3;
        String string;
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.HouseHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.HouseHarvester.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        int n2 = this.fzT.aJU;
        boolean bl2 = this.fzT.cui;
        Element element = this.Dv().b("PostData", false);
        element.appendChild(this.Dv().b(String.valueOf(SFWebGateJournalRequest.HouseManagementAction.ordinal()), "PostSave", false));
        node.appendChild(element);
        cex cex2 = (cex)hsj.bvJ().pi(n2);
        String string2 = cex2.getDescription();
        int[] nArray = this.fzU.fEg;
        String[] stringArray = this.fzV.iSC;
        String[] stringArray2 = this.fzV.iSD;
        SFGUID[] sFGUIDArray = this.fzV.iSB;
        String string3 = string = this.fzW.hWc == 0 ? "green" : "red";
        if (bl2) {
            node.appendChild(this.Dv().b("TriggerResult", "PluginCase", false));
            node.appendChild(this.Dv().b("TriggerRemove", "PluginCase", false));
        } else {
            node.appendChild(this.Dv().b("TriggerResult", "PluginCase", false));
            node.appendChild(this.Dv().b("TriggerSave", "PluginCase", false));
        }
        if (sFGUIDArray != null && sFGUIDArray.length > 0) {
            object3 = this.Dv().b("Players", true);
            node.appendChild((Node)object3);
            for (int i2 = 0; i2 < sFGUIDArray.length; ++i2) {
                object2 = this.Dv().b("Player", false);
                int n3 = sFGUIDArray[i2].getObjectSpaceGUID();
                object = stringArray[i2] + " " + stringArray2[i2];
                object2.appendChild(this.Dv().d(n3, false));
                object2.appendChild(this.Dv().b((String)object, "FullName", false));
                if (this.bId().eNN.EC().equals(sFGUIDArray[i2])) {
                    Element element2 = this.Dv().b("CurrentPlayer", true);
                    element2.appendChild(this.Dv().b(String.valueOf(this.Dv().cs(n3)), "ID", false));
                    node.appendChild(element2);
                }
                object3.appendChild((Node)object2);
            }
        }
        object3 = lft.Jn(n2);
        Element element3 = this.Dv().b("PlayerHouse", false);
        object2 = hsj.bvJ().getName(n2);
        if (object2 != null) {
            object2 = ((String)object2).replace("r_", "").toLowerCase();
        }
        element3.appendChild(this.Dv().b((String)object2, "Type", false));
        element3.appendChild(this.Dv().b(string, "Access", false));
        element3.appendChild(this.Dv().b((String)object3, "Name", false));
        element3.appendChild(this.Dv().b(string2, "Description", false));
        node.appendChild(element3);
        Element element4 = this.Dv().b("Exteriors", false);
        object = this.Dv().b("Interiors", false);
        element3.appendChild(element4);
        element3.appendChild((Node)object);
        if (nArray != null && nArray.length > 0) {
            for (int i3 = 0; i3 < nArray.length; ++i3) {
                int n4 = nArray[i3];
                cex cex3 = (cex)hsj.bvJ().pi(n4);
                String string4 = lft.Jn(n4);
                String string5 = cex3.Km();
                if (string5 != null) {
                    int n5 = string5.lastIndexOf("/");
                    if (n5 != -1) {
                        string5 = string5.substring(n5 + 1);
                    }
                    string5 = string5.replace(".dds", "");
                }
                if (hsj.bvJ().isDescendant(n4, lft.kXR)) {
                    Element element5 = this.Dv().b("Exterior", false);
                    element5.appendChild(this.Dv().b(string4, "ResourceName", false));
                    element5.appendChild(this.Dv().b(string5, "IconFileName", false));
                    element4.appendChild(element5);
                    continue;
                }
                if (!hsj.bvJ().isDescendant(n4, lft.kXS)) continue;
                Element element6 = this.Dv().b("Interior", false);
                element6.appendChild(this.Dv().b(string4, "ResourceName", false));
                element6.appendChild(this.Dv().b(string5, "IconFileName", false));
                object.appendChild(element6);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.Dt();
                break;
            }
            case 23840: {
                this.a((bik)sFMessageBase);
                break;
            }
            case 23821: {
                this.a((ewg)sFMessageBase);
                break;
            }
            case 23830: {
                this.a((ihw)sFMessageBase);
                break;
            }
            case 23826: {
                this.a((hep)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void e() {
        this.fzT = null;
        this.fzU = null;
        this.fzV = null;
        this.fzW = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

