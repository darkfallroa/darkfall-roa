// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class cbo
extends bzl {
    private Set ock = ner.rzl();

    public cbo() {
        super(true);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7980: {
                this.aaa((fxd)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void aaa(fun fun2) {
        if (fun2.nvw == null) {
            return;
        }
        if (fun2.aigo == null) {
            return;
        }
        cbm cbm2 = ((ccb)this.nuz).bba(fun2.aej().getNodeID());
        if (cbm2 == null) {
            return;
        }
        if (this.ock.contains(cbm2.dcl)) {
            this.aaa(fun2.aej(), false, SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_FOUND_PENDING_TRANSACTION);
            return;
        }
        int n = net.dwk(fun2.nvw.getObjectSpaceGUID());
        fun2.nvw = net.acu(fun2.nvw, n);
        cej[] cejArray = fun2.aigo;
        int n2 = cejArray.length;
        for (int i = 0; i < n2; ++i) {
            int n3 = net.dwh(cejArray[i].GUID.getObjectSpaceGUID());
            cejArray[i].GUID = net.acv(cejArray[i].GUID, n3);
        }
        this.ock.add(cbm2.dcl);
        fun2.blt(cbm2.dcl);
        fxc fxc2 = (fxc)this.MessageDelegator.aap(7979, this.GUID, fun2.nvw);
        fxc2.nhn = cbm2.dcl;
        fxc2.aikz = this.nuz.ffz();
        fxc2.oba = cejArray;
        this.MessageDelegator.abd(fxc2);
    }

    @Override
    protected void aaa(fuo fuo2) {
        cbm cbm2;
        if (fuo2.hqo() == -1) {
            return;
        }
        Integer n = new Integer(fuo2.hqo());
        if (!this.ock.contains(n)) {
            return;
        }
        this.ock.remove(n);
        if (fuo2.aigr) {
            // empty if block
        }
        if ((cbm2 = ((ccb)this.nuz).bba(fuo2.hqo())) == null) {
            return;
        }
        fuo2.aal(this.GUID);
        fuo2.bfa(net.acu(this.GUID, cbm2.dcl));
        this.MessageDelegator.abd(fuo2);
    }

    private void ahb(float f) {
        if (f >= 0.0f) {
            return;
        }
        this.nuz.fgc().bcq((int)f);
    }

    private void aaa(fxd fxd2) {
        if (fxd2.hqo() == -1) {
            return;
        }
        if (!this.ock.remove(fxd2.hqo())) {
            return;
        }
        cbm cbm2 = ((ccb)this.nuz).bba(fxd2.hqo());
        if (cbm2 == null) {
            return;
        }
        if (fxd2.aila) {
            this.ahb(-fxd2.ailb);
            this.aaa(net.acu(this.GUID, cbm2.dcl), true, null);
        } else {
            this.aaa(net.acu(this.GUID, cbm2.dcl), false, SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_ITEMS_NOT_SOLD);
        }
    }

    private void aaa(SFGUID sFGUID, boolean bl, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        assert (sFGUID != null);
        fuo fuo2 = (fuo)this.MessageDelegator.aap(11782, this.GUID, sFGUID);
        fuo2.aigr = bl;
        fuo2.aak(sFChatConstants$ChatNotificationType);
        this.MessageDelegator.abd(fuo2);
    }
}

