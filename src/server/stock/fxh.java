// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class fxh
extends gvn {
    private Set duH = kvs.cgA();

    public fxh() {
        super(true);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7980: {
                this.a((hmh)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void a(ggz ggz2) {
        if (ggz2.gce == null) {
            return;
        }
        if (ggz2.hnC == null) {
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
        gkw[] gkwArray = ggz2.hnC;
        int n3 = gkwArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            int n4 = bvd.jB(gkwArray[i2].GUID.getObjectSpaceGUID());
            gkwArray[i2].GUID = bvd.j(gkwArray[i2].GUID, n4);
        }
        this.duH.add(cis2.ano);
        ggz2.j(cis2.ano);
        ips ips2 = (ips)this.MessageDelegator.a(7979, this.GUID, ggz2.gce);
        ips2.bu = cis2.ano;
        ips2.jdh = this.fZT.cee();
        ips2.lv = gkwArray;
        this.MessageDelegator.w(ips2);
    }

    @Override
    protected void a(ard ard2) {
        cis cis2;
        if (ard2.ac() == -1) {
            return;
        }
        Integer n2 = new Integer(ard2.ac());
        if (!this.duH.contains(n2)) {
            return;
        }
        this.duH.remove(n2);
        if (ard2.aXH) {
            // empty if block
        }
        if ((cis2 = ((inn)this.fZT).Dy(ard2.ac())) == null) {
            return;
        }
        ard2.l(this.GUID);
        ard2.hD(bvd.i(this.GUID, cis2.ano));
        this.MessageDelegator.w(ard2);
    }

    private void dr(float f2) {
        if (f2 >= 0.0f) {
            return;
        }
        this.fZT.ceg().Bz((int)f2);
    }

    private void a(hmh hmh2) {
        if (hmh2.ac() == -1) {
            return;
        }
        if (!this.duH.remove(hmh2.ac())) {
            return;
        }
        cis cis2 = ((inn)this.fZT).Dy(hmh2.ac());
        if (cis2 == null) {
            return;
        }
        if (hmh2.ipo) {
            this.dr(-hmh2.ipp);
            this.a(bvd.i(this.GUID, cis2.ano), true, null);
        } else {
            this.a(bvd.i(this.GUID, cis2.ano), false, SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_ITEMS_NOT_SOLD);
        }
    }

    private void a(SFGUID sFGUID, boolean bl2, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        assert (sFGUID != null);
        ard ard2 = (ard)this.MessageDelegator.a(11782, this.GUID, sFGUID);
        ard2.aXH = bl2;
        ard2.b(sFChatConstants$ChatNotificationType);
        this.MessageDelegator.w(ard2);
    }
}

