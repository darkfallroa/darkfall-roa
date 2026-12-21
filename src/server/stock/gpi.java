// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class gpi
extends koj {
    private Set duH = kvs.cgA();

    public gpi() {
        super(true);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11781: {
                this.a((ggz)sFMessageBase);
                break;
            }
            case 12819: {
                this.a((gyf)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void dr(float f2) {
        if (f2 <= 0.0f) {
            return;
        }
        this.fZT.ceg().Bz((int)f2);
    }

    private void a(gyf gyf2) {
        if (gyf2.ac() == -1) {
            return;
        }
        if (!this.duH.remove(gyf2.ac())) {
            return;
        }
        cis cis2 = ((inn)this.fZT).Dy(gyf2.ac());
        if (cis2 == null) {
            return;
        }
        assert (cis2.dGl != null);
        if (gyf2.fSR <= 0.0f) {
            gyf2.hNv = false;
        }
        if (gyf2.hNv) {
            ggz ggz2 = cis2.dGl;
            this.dr(gyf2.fSR);
            hha hha2 = this.fZT.ceg().jy(ggz2.Mb);
            if (hha2 == null) {
                this.a(gyf2.cC(), false, SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_SKILL_NOT_LEARNED);
                return;
            }
            amg amg2 = new amg();
            amg2.SkillType = hha2.gQ();
            amg2.SkillLevel = 1.0f;
            this.a(ggz2.Uk, amg2);
            this.a(bvd.i(this.GUID, cis2.ano), true, null);
        } else if (gyf2.cJz) {
            this.a(bvd.i(this.GUID, cis2.ano), false, SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_IS_TRIAL_ACCOUNT_CAN_NOT_LEARN_THIS_SKILL);
        } else {
            this.a(bvd.i(this.GUID, cis2.ano), false, SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_SKILL_NOT_LEARNED);
        }
        cis2.dGl = null;
    }

    private void a(ggz ggz2) {
        if (ggz2.Uk == null) {
            return;
        }
        if (ggz2.gce == null) {
            return;
        }
        if (ggz2.Mb == null) {
            return;
        }
        cis cis2 = ((inn)this.fZT).Dy(ggz2.cC().getNodeID());
        if (cis2 == null) {
            return;
        }
        if (this.duH.contains(cis2.ano)) {
            this.a(ggz2.cC(), false, SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_FOUND_PENDING_TRANSACTION);
            return;
        }
        int n2 = bvd.jE(ggz2.gce.getObjectSpaceGUID());
        ggz2.gce = bvd.i(ggz2.gce, n2);
        ggz2.Uk = bvd.i(ggz2.Uk, n2);
        ggz2.Mb = bvd.i(ggz2.Mb, this.GUID.getNodeID());
        hha hha2 = this.fZT.ceg().jy(ggz2.Mb);
        if (hha2 == null) {
            this.a(ggz2.cC(), false, SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_SKILL_NOT_LEARNED);
            return;
        }
        cis2.dGl = ggz2;
        this.duH.add(cis2.ano);
        fch fch2 = (fch)this.MessageDelegator.a(12818, this.GUID, ggz2.Uk);
        fch2.bu = cis2.ano;
        fch2.SkillType = hha2.gQ();
        fch2.fVV = (int)hha2.mV();
        this.MessageDelegator.w(fch2);
    }

    private void a(SFGUID sFGUID, amg amg2) {
        assert (sFGUID != null);
        assert (amg2 != null);
        afn afn2 = (afn)this.MessageDelegator.a(9235, this.GUID, sFGUID.getOSGUID());
        afn2.bt = lmr.lnU;
        afn2.SourceObjectGUID = sFGUID;
        afn2.TargetObjectGUID = sFGUID;
        afn2.apl = new amg[]{amg2};
        afn2.apm = false;
        this.MessageDelegator.w(afn2);
    }

    private void a(SFGUID sFGUID, boolean bl2, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        assert (sFGUID != null);
        ard ard2 = (ard)this.MessageDelegator.a(11782, this.GUID, sFGUID);
        ard2.aXH = bl2;
        ard2.b(sFChatConstants$ChatNotificationType);
        this.MessageDelegator.w(ard2);
    }
}

