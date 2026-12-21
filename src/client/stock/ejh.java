// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class ejh
extends ehj {
    private frd ackh = null;
    private fsg acki = null;
    private fry ackj = null;
    private fro ackk = null;

    public ejh(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        frc frc2 = (frc)this.MessageDelegator.aap(23839, this.getGUID(), this.knu().abob.kle());
        frc2.acom = true;
        this.MessageDelegator.abd(frc2);
    }

    private void aaa(frd frd2) {
        SFGUID sFGUID = frd2.acko;
        if (sFGUID == null) {
            this.koh();
            this.kjz();
            return;
        }
        this.ackh = frd2;
        fsf fsf2 = (fsf)this.MessageDelegator.aap(23820, this.getGUID(), sFGUID);
        this.MessageDelegator.abd(fsf2);
        frx frx2 = (frx)this.MessageDelegator.aap(23829, this.getGUID(), sFGUID);
        this.MessageDelegator.abd(frx2);
        frn frn2 = (frn)this.MessageDelegator.aap(23825, this.getGUID(), this.ackh.acko);
        this.MessageDelegator.abd(frn2);
    }

    private void aaa(fsg fsg2) {
        this.acki = fsg2;
        if (this.ackj != null && this.ackk != null) {
            this.kls();
            this.kjz();
        }
    }

    private void aaa(fry fry2) {
        this.ackj = fry2;
        if (this.acki != null && this.ackk != null) {
            this.kls();
            this.kjz();
        }
    }

    private void aaa(fro fro2) {
        this.ackk = fro2;
        if (this.acki != null && this.ackj != null) {
            this.kls();
            this.kjz();
        }
    }

    private void koh() {
        Document document = (Document)ebs.abko.get(SFWebGateJournalRequest.HouseHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.HouseHarvester.getName();
            return;
        }
        this.kka().aaa(document, this.kkb(), this.knu().abob.klf(), null, this.acdo, new nhz[0]);
    }

    @Override
    protected void kls() {
        int n;
        Object object;
        Object object2;
        Object object3;
        String string;
        Document document = (Document)ebs.abko.get(SFWebGateJournalRequest.HouseHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.HouseHarvester.getName();
            return;
        }
        this.kka().aaa(document, this.kkb(), this.knu().abob.klf(), null, this.acdo, new nhz[0]);
        Node node = this.kka().klo();
        int n2 = this.ackh.euw;
        boolean bl = this.ackh.eux;
        Element element = this.kka().aal("PostData", false);
        element.appendChild(this.kka().aac(String.valueOf(SFWebGateJournalRequest.HouseManagementAction.ordinal()), "PostSave", false));
        element.appendChild(this.kka().aac(String.valueOf(0), "PostOperationKick", false));
        element.appendChild(this.kka().aac(String.valueOf(1), "PostOperationAccess", false));
        node.appendChild(element);
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(n2);
        String string2 = njb2.getDescription();
        int[] nArray = this.acki.aiby;
        String[] stringArray = this.ackj.aibb;
        String[] stringArray2 = this.ackj.aibc;
        SFGUID[] sFGUIDArray = this.ackj.aiba;
        boolean[] blArray = this.ackj.aibd;
        String string3 = string = this.ackk.aiad == 0 ? "green" : "red";
        if (bl) {
            node.appendChild(this.kka().aac("TriggerResult", "PluginCase", false));
            node.appendChild(this.kka().aac("TriggerRemove", "PluginCase", false));
        } else {
            node.appendChild(this.kka().aac("TriggerResult", "PluginCase", false));
            node.appendChild(this.kka().aac("TriggerSave", "PluginCase", false));
        }
        Element element2 = this.kka().aal("CurrentTenants", false);
        node.appendChild(element2);
        if (sFGUIDArray != null && sFGUIDArray.length > 0) {
            object3 = this.kka().aal("Players", true);
            node.appendChild((Node)object3);
            for (int i = 0; i < sFGUIDArray.length; ++i) {
                Element element3;
                object2 = this.kka().aal("Player", false);
                int n3 = sFGUIDArray[i].getObjectSpaceGUID();
                object = stringArray[i] + " " + stringArray2[i];
                n = blArray[i];
                object2.appendChild(this.kka().aax(n3, false));
                object2.appendChild(this.kka().aac((String)object, "FullName", false));
                object2.appendChild(this.kka().aac(n != 0 ? "Yes" : "No", "BankAccess", false));
                if (n != 0) {
                    element3 = this.kka().aal("CurrentTenant", false);
                    element3.appendChild(this.kka().aac(String.valueOf(this.kka().chp(n3)), "CurrentTenantIndex", false));
                    element2.appendChild(element3);
                }
                if (this.knu().abob.kle().equals(sFGUIDArray[i])) {
                    element3 = this.kka().aal("CurrentPlayer", true);
                    element3.appendChild(this.kka().aac(String.valueOf(this.kka().chp(n3)), "ID", false));
                    node.appendChild(element3);
                }
                object3.appendChild((Node)object2);
            }
        }
        object3 = SFResourceConstants.brt(n2);
        Element element4 = this.kka().aal("PlayerHouse", false);
        object2 = SFGamelogicInfo.sby().dww(n2);
        if (object2 != null) {
            object2 = ((String)object2).replace("r_", "").toLowerCase();
        }
        element4.appendChild(this.kka().aac((String)object2, "Type", false));
        element4.appendChild(this.kka().aac(string, "Access", false));
        element4.appendChild(this.kka().aac((String)object3, "Name", false));
        element4.appendChild(this.kka().aac(string2, "Description", false));
        node.appendChild(element4);
        Element element5 = this.kka().aal("Exteriors", false);
        object = this.kka().aal("Interiors", false);
        element4.appendChild(element5);
        element4.appendChild((Node)object);
        if (nArray != null && nArray.length > 0) {
            for (n = 0; n < nArray.length; ++n) {
                int n4 = nArray[n];
                njb njb3 = (njb)SFGamelogicInfo.sby().dxj(n4);
                String string4 = SFResourceConstants.brt(n4);
                String string5 = njb3.sav();
                if (string5 != null) {
                    int n5 = string5.lastIndexOf("/");
                    if (n5 != -1) {
                        string5 = string5.substring(n5 + 1);
                    }
                    string5 = string5.replace(".dds", "");
                }
                if (SFGamelogicInfo.sby().adz(n4, SFResourceConstants.ucb)) {
                    Element element6 = this.kka().aal("Exterior", false);
                    element6.appendChild(this.kka().aac(string4, "ResourceName", false));
                    element6.appendChild(this.kka().aac(string5, "IconFileName", false));
                    element5.appendChild(element6);
                    continue;
                }
                if (!SFGamelogicInfo.sby().adz(n4, SFResourceConstants.ucc)) continue;
                Element element7 = this.kka().aal("Interior", false);
                element7.appendChild(this.kka().aac(string4, "ResourceName", false));
                element7.appendChild(this.kka().aac(string5, "IconFileName", false));
                object.appendChild(element7);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.kjz();
                break;
            }
            case 23840: {
                this.aaa((frd)sFMessageBase);
                break;
            }
            case 23821: {
                this.aaa((fsg)sFMessageBase);
                break;
            }
            case 23830: {
                this.aaa((fry)sFMessageBase);
                break;
            }
            case 23826: {
                this.aaa((fro)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void kiy() {
        this.ackh = null;
        this.acki = null;
        this.ackj = null;
        this.ackk = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

