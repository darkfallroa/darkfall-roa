// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class cca
extends bzq {
    private Set ock = ner.rzl();

    public cca() {
        super(true);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11781: {
                this.aaa((fun)sFMessageBase);
                break;
            }
            case 12820: {
                this.aaa((eru)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void ahb(float f) {
        if (f <= 0.0f) {
            return;
        }
        this.nuz.fgc().bcq((int)f);
    }

    private void aaa(eru eru2) {
        if (eru2.hqo() == -1) {
            return;
        }
        if (!this.ock.remove(eru2.hqo())) {
            return;
        }
        cbm cbm2 = ((ccb)this.nuz).bba(eru2.hqo());
        if (cbm2 == null) {
            return;
        }
        assert (cbm2.ocj != null);
        if (eru2.afvf <= 0.0f) {
            eru2.afxi = false;
        }
        if (eru2.afxi) {
            fun fun2 = cbm2.ocj;
            this.ahb(eru2.afvf);
            cfb cfb2 = this.nuz.fgc().atg(fun2.ili);
            if (cfb2 == null) {
                this.aaa(eru2.aej(), false, SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_SKILL_NOT_LEARNED);
                return;
            }
            dni dni2 = new dni();
            dni2.SkillType = cfb2.aod();
            dni2.SkillLevel = bzt.azr(cfb2.aod());
            this.aaa(fun2.dqd, dni2);
            this.aaa(net.acu(this.GUID, cbm2.dcl), true, null);
        } else if (eru2.drr) {
            this.aaa(net.acu(this.GUID, cbm2.dcl), false, SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_IS_TRIAL_ACCOUNT_CAN_NOT_LEARN_THIS_SKILL);
        } else {
            this.aaa(net.acu(this.GUID, cbm2.dcl), false, SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_SKILL_NOT_LEARNED);
        }
        cbm2.ocj = null;
    }

    private void aaa(fun fun2) {
        if (fun2.dqd == null) {
            return;
        }
        if (fun2.nvw == null) {
            return;
        }
        if (fun2.ili == null) {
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
        fun2.dqd = net.acu(fun2.dqd, n);
        fun2.ili = net.acu(fun2.ili, this.GUID.getNodeID());
        cfb cfb2 = this.nuz.fgc().atg(fun2.ili);
        if (cfb2 == null) {
            this.aaa(fun2.aej(), false, SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_SKILL_NOT_LEARNED);
            return;
        }
        cbm2.ocj = fun2;
        this.ock.add(cbm2.dcl);
        ert ert2 = (ert)this.MessageDelegator.aap(12819, this.GUID, fun2.dqd);
        ert2.nhn = cbm2.dcl;
        ert2.SkillType = cfb2.aod();
        ert2.asm = (int)cfb2.cbu();
        this.MessageDelegator.abd(ert2);
    }

    private void aaa(SFGUID sFGUID, dni dni2) {
        assert (sFGUID != null);
        assert (dni2 != null);
        fok fok2 = (fok)this.MessageDelegator.aap(9235, this.GUID, sFGUID.getOSGUID());
        fok2.hig = SFFunctionConstants.nip;
        fok2.SourceObjectGUID = sFGUID;
        fok2.TargetObjectGUID = sFGUID;
        fok2.nsh = new dni[]{dni2};
        fok2.ahwh = false;
        this.MessageDelegator.abd(fok2);
    }

    private void aaa(SFGUID sFGUID, boolean bl, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        assert (sFGUID != null);
        fuo fuo2 = (fuo)this.MessageDelegator.aap(11782, this.GUID, sFGUID);
        fuo2.aigr = bl;
        fuo2.aak(sFChatConstants$ChatNotificationType);
        this.MessageDelegator.abd(fuo2);
    }
}

