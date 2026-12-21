// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.manager.SFCommandConstants$TeamCommandTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class cgu
extends cgf {
    private dxx ozt = null;
    private cho ozu = null;
    private des ksi = new des();
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public void aaa(cho cho2) {
        this.ozu = cho2;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.ozt = (dxx)this.MessageDelegator;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 16653: {
                this.aaa((fer)sFMessageBase);
                break;
            }
            case 16654: {
                this.aaa((feb)sFMessageBase);
                break;
            }
            case 16657: {
                this.aab((fee)sFMessageBase);
                break;
            }
            case 16656: {
                this.aac((fed)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(feb feb2) {
        mnz mnz2 = (mnz)this.MessageDelegator.aae(3847);
        mnz2.gnq = feb2.agvo;
        mnz2.afs = this.GUID;
        mnz2.acom = false;
        mnz2.ajnu = false;
        this.MessageDelegator.aaa(mnz2);
    }

    private void aab(fee fee2) {
        mnv mnv2 = (mnv)this.MessageDelegator.aae(3848);
        mnv2.agwr = 6;
        mnv2.bmnq = fee2.agwy;
        mnv2.agxa = fee2.agxa;
        mnv2.agwz = fee2.agwz;
        mnv2.blu(this.getGUID());
        mnv2.avf(false);
        mnv2.bjk(false);
        this.MessageDelegator.aaa(mnv2);
    }

    private void aac(fed fed2) {
        nhv.aav(3, "SFCommandManagerPlayer", "handleCommandEngineSystemIProfControlMessage() forwarding to system chat proxy");
        fed2.bfa(net.bpdr);
        this.MessageDelegator.abd(fed2);
    }

    private void aap(String[] stringArray) {
        Cloneable cloneable;
        if (stringArray == null || stringArray.length == 0) {
            return;
        }
        SFGUID sFGUID = this.fvx();
        if (sFGUID == null) {
            return;
        }
        String string = stringArray[0];
        if (string == null) {
            return;
        }
        int n = 0;
        if (string.startsWith("*")) {
            string = string.replace("*", "");
            cloneable = ner.rzj();
            this.ksi.aab(string, (List)((Object)cloneable));
            if (cloneable.isEmpty()) {
                return;
            }
            if (cloneable.size() > 1) {
                return;
            }
            n = ((ddr)cloneable.get((int)0)).ResourceType;
        } else {
            n = ResourceTree.arm(string);
            if (n <= 0) {
                return;
            }
        }
        if (ResourceTree.adz(n, SFResourceConstants.ucl)) {
            cloneable = (fon)this.MessageDelegator.aap(9237, this.GUID, sFGUID.getOSGUID());
            ((fon)cloneable).hig = SFFunctionConstants.nit;
            ((fon)cloneable).SourceObjectGUID = sFGUID;
            ((fon)cloneable).TargetObjectGUID = sFGUID;
            ((fon)cloneable).ResourceType = n;
            ((fon)cloneable).DisplayName = stringArray.length == 2 ? stringArray[1] : "Korpius";
            this.MessageDelegator.abd((SFMessageBase)cloneable);
        }
    }

    private void aaq(String[] stringArray) {
        if (stringArray == null) {
            return;
        }
        if (stringArray.length < 2) {
            return;
        }
        SFCommandConstants$TeamCommandTypes sFCommandConstants$TeamCommandTypes = SFCommandConstants$TeamCommandTypes.getTeamCommandType(stringArray[0]);
        if (sFCommandConstants$TeamCommandTypes == null) {
            return;
        }
        switch (sFCommandConstants$TeamCommandTypes) {
            case CREATE: 
            case REMOVE: {
                String string = stringArray[1];
                if (string == null || string.trim().equals("")) {
                    return;
                }
                hav hav2 = (hav)this.MessageDelegator.aap(17153, this.GUID, net.bozj);
                hav2.cup(sFCommandConstants$TeamCommandTypes.ordinal());
                hav2.acs(this.MessageDelegator.getGUID());
                hav2.awr(string);
                this.MessageDelegator.abd(hav2);
                break;
            }
            case JOIN: 
            case LEAVE: {
                if (stringArray.length < 3) {
                    return;
                }
                String string = stringArray[1];
                if (string == null || string.trim().equals("")) {
                    return;
                }
                String string2 = stringArray[2];
                if (string2 == null || string2.trim().equals("")) {
                    return;
                }
                hav hav3 = (hav)this.MessageDelegator.aap(17153, this.GUID, net.bozj);
                hav3.cup(sFCommandConstants$TeamCommandTypes.ordinal());
                hav3.acs(this.MessageDelegator.getGUID());
                hav3.akn(string);
                hav3.awr(string2);
                this.MessageDelegator.abd(hav3);
                break;
            }
            case LIST: {
                haw haw2 = (haw)this.MessageDelegator.aap(17154, this.GUID, net.bozj);
                haw2.cup(sFCommandConstants$TeamCommandTypes.ordinal());
                haw2.acs(this.MessageDelegator.getGUID());
                this.MessageDelegator.abd(haw2);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(fer fer2) {
        switch (fer2.agvg) {
            case 1: {
                this.aap(fer2.ahci);
                break;
            }
            case 2: {
                this.aaq(fer2.ahci);
                break;
            }
            default: {
                return;
            }
        }
    }

    private SFVector3 fvv() {
        SFGUID sFGUID = this.ozt.kdm().aadx;
        SFObject sFObject = ((dxg)this.MessageDelegator).kbs().aad(sFGUID);
        if (sFObject == null) {
            return null;
        }
        return ((css)sFObject).gdz().gav();
    }

    private SFGUID fvw() {
        return this.ozu.fvw();
    }

    private SFGUID fvx() {
        return this.ozt.kdm().aadw;
    }
}

