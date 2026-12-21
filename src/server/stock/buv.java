// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class buv
extends epa {
    private gxr cRO = null;
    private duc cRP = null;

    public buv() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.SKINNING;
    }

    @Override
    public void a(int n2, ayz ayz2) {
        if (ayz2.caC() != 9236) {
            dkh.c(5, "SFSkinningFO", "doFunction() Invalid message provided: " + ayz2.getClass().getName());
            this.aAC();
            return;
        }
        this.cRO = (gxr)ayz2;
        boolean bl2 = this.dM(ayz2.TargetObjectGUID);
        if (!bl2) {
            if (ayz2.Cq()) {
                this.a(ayz2, false);
            }
            this.aAC();
            return;
        }
        this.cRP.go(true);
        ft[] ftArray = aph.c(this.cRP.avI(), this.cRO.hML);
        if (ftArray == null || ftArray.length == 0) {
            if (ayz2.Cq()) {
                this.a(ayz2, false);
            }
            this.aAC();
            return;
        }
        this.a(ftArray);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 9219: {
                this.b((aw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private boolean dM(SFGUID sFGUID) {
        kof kof2 = this.MessageDelegator.br(sFGUID);
        if (kof2 == null) {
            dkh.c(5, "SFSkinningFO", "checkCanBeSkinned() Could not find object " + sFGUID);
            return false;
        }
        if (!(kof2 instanceof duc)) {
            dkh.c(5, "SFSkinningFO", "checkCanBeSkinned() Object " + sFGUID + " is not a SFStorageObjectCorpse: " + kof2.getClass().getName());
            return false;
        }
        this.cRP = (duc)kof2;
        if (this.cRP.avJ()) {
            if (this.cRO.IW != null) {
                this.e(this.cRO.IW, SFChatConstants$ChatNotificationType.NOTIFICATION_SKINNING_ALREADY_PERFORMED, null);
            }
            return false;
        }
        csg csg2 = (csg)hsj.bwv().get(this.cRP.avI());
        if (csg2 == null) {
            dkh.c(5, "SFSkinningFO", "checkCanBeSkinned() No monsterinventoryinfo found for resource '" + ResourceTree.getName(this.cRP.avI()) + "'");
            return false;
        }
        return true;
    }

    private void b(aw aw2) {
        if (!aw2.bs) {
            dkh.c(5, "SFSkinningFO", "handleFunctionCompletionResult() Equipment could not be created.");
        }
        if (this.cRO.Cq()) {
            this.a(this.cRO, aw2.bs);
        }
        this.aAC();
    }

    private void a(ft[] ftArray) {
        assert (this.cRO != null);
        assert (ftArray != null);
        assert (ftArray.length > 0);
        itz itz2 = (itz)this.MessageDelegator.a(9229, this.GUID, this.MessageDelegator.getGUID());
        itz2.aYS = 8;
        itz2.bt = lmr.lnS;
        itz2.SourceObjectGUID = this.cRO.SourceObjectGUID;
        itz2.TargetObjectGUID = this.cRO.SourceObjectGUID;
        itz2.ctM = ftArray;
        itz2.ctN = false;
        itz2.jhq = true;
        this.MessageDelegator.w(itz2);
    }
}

