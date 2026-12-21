// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class bwx
extends bvy {
    private fol nmy = null;
    private cxf nmz = null;

    public bwx() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.SKINNING;
    }

    @Override
    public void aaa(int n, foo foo2) {
        if (foo2.kor() != 9236) {
            nhv.aav(5, "SFSkinningFO", "doFunction() Invalid message provided: " + foo2.getClass().getName());
            this.fdb();
            return;
        }
        this.nmy = (fol)foo2;
        boolean bl = this.aqb(foo2.TargetObjectGUID);
        if (!bl) {
            if (foo2.lbw()) {
                this.aaa(foo2, false);
            }
            this.fdb();
            return;
        }
        this.nmz.apm(true);
        ddr[] ddrArray = dds.aaz(this.nmz.hnk(), this.nmy.ahwi);
        if (ddrArray == null || ddrArray.length == 0) {
            this.aae(foo2.hjk, SFChatConstants$ChatNotificationType.NOTIFICATION_SINGLE_PARAM_SYSTEM, new nly("You have skinned the creature, but found nothing of use!"));
            this.fdb();
            return;
        }
        this.aaa(ddrArray);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 9219: {
                this.aab((fnl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private boolean aqb(SFGUID sFGUID) {
        return false;
    }

    private void aab(fnl fnl2) {
        if (!fnl2.ahuc) {
            nhv.aav(5, "SFSkinningFO", "handleFunctionCompletionResult() Equipment could not be created.");
        }
        if (this.nmy.lbw()) {
            this.aaa(this.nmy, fnl2.ahuc);
        }
        this.fdb();
    }

    private void aaa(ddr[] ddrArray) {
        assert (this.nmy != null);
        assert (ddrArray != null);
        assert (ddrArray.length > 0);
        fnr fnr2 = (fnr)this.MessageDelegator.aap(9229, this.GUID, this.MessageDelegator.getGUID());
        fnr2.ahvp = 8;
        fnr2.hig = SFFunctionConstants.nin;
        fnr2.SourceObjectGUID = this.nmy.SourceObjectGUID;
        fnr2.TargetObjectGUID = this.nmy.SourceObjectGUID;
        fnr2.nra = ddrArray;
        fnr2.agxe = false;
        fnr2.ahuw = true;
        this.MessageDelegator.abd(fnr2);
        SFGUID sFGUID = net.bmt(this.nmy.SourceObjectGUID);
        hao hao2 = (hao)this.MessageDelegator.aap(28167, this.getGUID(), sFGUID);
        hao2.nra = ddrArray;
        this.MessageDelegator.abd(hao2);
    }
}

