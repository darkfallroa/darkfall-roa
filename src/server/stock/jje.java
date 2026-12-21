// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.manager.SFCommandConstants$TeamCommandTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class jje
extends esw {
    private cgk jCT = null;
    private hiv inL = null;
    private fve gPB = new fve();
    private static dux ResourceTree = hsj.bvJ();

    public void a(hiv hiv2) {
        this.inL = hiv2;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.jCT = (cgk)this.MessageDelegator;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 16653: {
                this.a((efw)sFMessageBase);
                break;
            }
            case 16654: {
                this.a((dzs)sFMessageBase);
                break;
            }
            case 16657: {
                this.b((kav)sFMessageBase);
                break;
            }
            case 16656: {
                this.c((nn)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(dzs dzs2) {
        knh knh2 = (knh)this.MessageDelegator.ef(3847);
        knh2.bD = dzs2.eND;
        knh2.ada = this.GUID;
        knh2.jse = false;
        knh2.awP = false;
        this.MessageDelegator.a(knh2);
    }

    private void b(kav kav2) {
        hsf hsf2 = (hsf)this.MessageDelegator.ef(3848);
        hsf2.HA = 6;
        hsf2.ixd = kav2.bkH;
        hsf2.bkJ = kav2.bkJ;
        hsf2.bkI = kav2.bkI;
        hsf2.i(this.getGUID());
        hsf2.mP(false);
        hsf2.ey(false);
        this.MessageDelegator.a(hsf2);
    }

    private void c(nn nn2) {
        dkh.c(3, "SFCommandManagerPlayer", "handleCommandEngineSystemIProfControlMessage() forwarding to system chat proxy");
        nn2.hD(bvd.cYe);
        this.MessageDelegator.w(nn2);
    }

    private void A(String[] stringArray) {
        Cloneable cloneable;
        if (stringArray == null || stringArray.length == 0) {
            return;
        }
        SFGUID sFGUID = this.bRP();
        if (sFGUID == null) {
            return;
        }
        String string = stringArray[0];
        if (string == null) {
            return;
        }
        int n2 = 0;
        if (string.startsWith("*")) {
            string = string.replace("*", "");
            cloneable = kvs.cgy();
            this.gPB.a(string, (List)((Object)cloneable));
            if (cloneable.isEmpty()) {
                return;
            }
            if (cloneable.size() > 1) {
                return;
            }
            n2 = ((ft)cloneable.get((int)0)).ResourceType;
        } else {
            n2 = ResourceTree.getType(string);
            if (n2 <= 0) {
                return;
            }
        }
        if (ResourceTree.isDescendant(n2, lft.kYb)) {
            cloneable = (jrk)this.MessageDelegator.a(9237, this.GUID, sFGUID.getOSGUID());
            ((jrk)cloneable).bt = lmr.lnY;
            ((jrk)cloneable).SourceObjectGUID = sFGUID;
            ((jrk)cloneable).TargetObjectGUID = sFGUID;
            ((jrk)cloneable).ResourceType = n2;
            ((jrk)cloneable).DisplayName = stringArray.length == 2 ? stringArray[1] : "Korpius";
            this.MessageDelegator.w((SFMessageBase)cloneable);
        }
    }

    private void B(String[] stringArray) {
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
                nx nx2 = (nx)this.MessageDelegator.a(17153, this.GUID, bvd.cWj);
                nx2.bx(sFCommandConstants$TeamCommandTypes.ordinal());
                nx2.V(this.MessageDelegator.getGUID());
                nx2.am(string);
                this.MessageDelegator.w(nx2);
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
                nx nx3 = (nx)this.MessageDelegator.a(17153, this.GUID, bvd.cWj);
                nx3.bx(sFCommandConstants$TeamCommandTypes.ordinal());
                nx3.V(this.MessageDelegator.getGUID());
                nx3.al(string);
                nx3.am(string2);
                this.MessageDelegator.w(nx3);
                break;
            }
            case LIST: {
                dbl dbl2 = (dbl)this.MessageDelegator.a(17154, this.GUID, bvd.cWj);
                dbl2.bx(sFCommandConstants$TeamCommandTypes.ordinal());
                dbl2.V(this.MessageDelegator.getGUID());
                this.MessageDelegator.w(dbl2);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void a(efw efw2) {
        switch (efw2.fiK) {
            case 1: {
                this.A(efw2.fiL);
                break;
            }
            case 2: {
                this.B(efw2.fiL);
                break;
            }
            default: {
                return;
            }
        }
    }

    private SFVector3 bRO() {
        SFGUID sFGUID = this.jCT.cca().lif;
        kof kof2 = ((guv)this.MessageDelegator).bkz().br(sFGUID);
        if (kof2 == null) {
            return null;
        }
        return ((drx)kof2).bu().getPosition();
    }

    private SFGUID bqR() {
        return this.inL.bqR();
    }

    private SFGUID bRP() {
        return this.jCT.cca().lie;
    }
}

