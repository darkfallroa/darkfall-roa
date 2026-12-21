// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

import spenefett.gamelogic.framework.clientcontrol.SFPlayerAttachHandler$SFPlayerAttachState;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class SFPlayerAttachHandler
extends cgf
implements cgj {
    public final cux dwz;
    private SFPlayerAttachHandler$SFPlayerAttachState dxa;
    private aml dxb;
    private SFGUID dxc;

    public SFPlayerAttachHandler(cux cux2) {
        this.dwz = cux2;
        this.dxa = SFPlayerAttachHandler$SFPlayerAttachState.NOT_ATTACHED;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        boolean bl;
        if (this.dxa == SFPlayerAttachHandler$SFPlayerAttachState.NOT_ATTACHED) {
            return;
        }
        boolean bl2 = bl = this.dwz.isInitialized() && this.dwz.gwi() && this.dwz.gdz() != null && !this.dwz.bes().avm();
        if (this.dxa == SFPlayerAttachHandler$SFPlayerAttachState.ATTACHED_TO_OTHER_PLAYER) {
            boolean bl3 = false;
            if (this.dwz.hap() != null) {
                bl3 = ((cud)this.dwz.hap()).hec();
            }
            bl &= !bl3;
        }
        if (!bl) {
            if (this.dxa == SFPlayerAttachHandler$SFPlayerAttachState.OTHER_PLAYER_ATTACHED_TO_ME) {
                if (this.dxc == null) {
                    nhv.aav(5, "SFPlayerAttachHandler", "doTick(): AttachedPlayerGUID is null");
                    assert (false);
                    return;
                }
                gby gby2 = (gby)this.MessageDelegator.aap(26635, this.getGUID(), this.dxc);
                gby2.aisc = false;
                gby2.aisd = true;
                this.MessageDelegator.abc(gby2);
                this.dxa = SFPlayerAttachHandler$SFPlayerAttachState.NOT_ATTACHED;
                this.Active = false;
                return;
            }
            if (this.dxa == SFPlayerAttachHandler$SFPlayerAttachState.ATTACHED_TO_OTHER_PLAYER) {
                this.bbz();
            }
        } else if (this.dxa == SFPlayerAttachHandler$SFPlayerAttachState.OTHER_PLAYER_ATTACHED_TO_ME && this.dwz.gdz() != null) {
            gbz gbz2 = (gbz)this.MessageDelegator.aap(26636, this.getGUID(), this.dxc);
            gbz2.Position = this.dwz.gdz().gav();
            gbz2.Rotation = this.dwz.gdz().gax();
            this.MessageDelegator.abc(gbz2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.aac((gxy)sFMessageBase);
                break;
            }
            case 26635: {
                this.aab((gby)sFMessageBase);
                break;
            }
            case 26634: {
                this.aab((gbx)sFMessageBase);
                break;
            }
            case 26636: {
                this.aab((gbz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private final void aac(gxy gxy2) {
        switch (gxy2.akci) {
            default: 
        }
        super.handleSystemMessageSendingErrorMessage(gxy2);
    }

    private final void aab(gbx gbx2) {
        gby gby2 = (gby)this.MessageDelegator.aap(26635, this.getGUID(), gbx2.aej());
        gby2.nhn = gbx2.nhn;
        gby2.aisc = gbx2.aisc;
        if (gbx2.aisc) {
            if (this.dxa == SFPlayerAttachHandler$SFPlayerAttachState.NOT_ATTACHED) {
                this.Active = true;
                gby2.aisd = true;
                this.dxa = SFPlayerAttachHandler$SFPlayerAttachState.OTHER_PLAYER_ATTACHED_TO_ME;
                this.dxc = gbx2.aej();
            } else {
                gby2.aisd = false;
            }
        } else if (this.dxa == SFPlayerAttachHandler$SFPlayerAttachState.OTHER_PLAYER_ATTACHED_TO_ME && this.dxc != null && gbx2.aej().equals(this.dxc)) {
            this.Active = false;
            gby2.aisd = true;
            this.dxa = SFPlayerAttachHandler$SFPlayerAttachState.NOT_ATTACHED;
            this.dxc = null;
        } else {
            gby2.aisd = false;
        }
        this.MessageDelegator.abc(gby2);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void aab(gby gby2) {
        if (gby2.aisc) {
            if (this.dxa != SFPlayerAttachHandler$SFPlayerAttachState.ATTACHING_TO_OTHER_PLAYER) {
                nhv.aav(5, "SFPlayerAttachHandler", "handleMonitorPositionAttachResponse(): Got Attach response but my state is " + String.valueOf((Object)this.dxa));
                assert (false);
                return;
            }
            if (this.dxb == null) {
                nhv.aav(5, "SFPlayerAttachHandler", "handleMonitorPositionAttachResponse(): Got attach response but have no PlayerAttachedTo");
                assert (false);
                return;
            }
            if (gby2.aisd) {
                this.adc("Attached to '" + this.dxb.aai + "'");
                this.dxa = SFPlayerAttachHandler$SFPlayerAttachState.ATTACHED_TO_OTHER_PLAYER;
                return;
            }
            this.adc("Could not attach to '" + this.dxb.aai + "'");
            this.dxa = SFPlayerAttachHandler$SFPlayerAttachState.NOT_ATTACHED;
            this.dxb = null;
            return;
        }
        if (this.dxb == null) {
            nhv.aav(5, "SFPlayerAttachHandler", "handleMonitorPositionAttachResponse(): Got detach response but have no PlayerAttachedTo");
            assert (false);
            return;
        }
        if (this.dxa == SFPlayerAttachHandler$SFPlayerAttachState.ATTACHED_TO_OTHER_PLAYER) {
            if (gby2.aisd) {
                this.adc("Detached from '" + this.dxb.aai + "' - player is no longer in the world");
                this.dxa = SFPlayerAttachHandler$SFPlayerAttachState.NOT_ATTACHED;
                this.dxb = null;
                return;
            }
            nhv.aav(5, "SFPlayerAttachHandler", "handleMonitorPositionAttachResponse(): Got unsuccessfull detach but my state is " + String.valueOf((Object)this.dxa));
            assert (false);
            return;
        }
        if (this.dxa != SFPlayerAttachHandler$SFPlayerAttachState.DETACHING_FROM_OTHER_PLAYER) {
            nhv.aav(5, "SFPlayerAttachHandler", "handleMonitorPositionAttachResponse(): Got Detach response but my state is " + String.valueOf((Object)this.dxa));
            assert (false);
            return;
        }
        if (gby2.aisd) {
            this.adc("Detached from '" + this.dxb.aai + "'");
            this.dxa = SFPlayerAttachHandler$SFPlayerAttachState.NOT_ATTACHED;
            this.dxb = null;
            return;
        }
        this.adc("Detach from '" + this.dxb.aai + "' failed");
        assert (false);
        return;
    }

    private final void aab(gbz gbz2) {
        SFVector3 sFVector3 = new SFVector3(0.0, 3.0, 4.0);
        sFVector3 = gbz2.Rotation.akc(sFVector3);
        SFVector3 sFVector32 = gbz2.Position;
        sFVector32.add(sFVector3);
        if (this.dwz.gdz() != null) {
            this.dwz.gdz().aak(sFVector32, gbz2.Rotation);
        }
        gbz2.Position = sFVector32;
        gbz2.bfa(net.aal(this.dwz.getGUID(), this.dwz.bes().axt(), this.dwz.bes().getGUID().getObjectSpaceGUID()));
        this.MessageDelegator.abc(gbz2);
    }

    public final void aae(aml aml2) {
        switch (this.dxa.ordinal()) {
            case 0: {
                break;
            }
            case 1: {
                this.add("Already attaching to a player");
                return;
            }
            case 2: {
                this.add("Already attached to a player");
                return;
            }
            case 3: {
                this.add("Detaching from a player - try again soon");
                return;
            }
            case 4: {
                this.add("Another player attached to me");
                return;
            }
            default: {
                assert (false);
                return;
            }
        }
        if (this.dwz.hap() != null && ((cud)this.dwz.hap()).hec()) {
            this.add("You're attached to another object, please detach first");
            return;
        }
        this.dxa = SFPlayerAttachHandler$SFPlayerAttachState.ATTACHING_TO_OTHER_PLAYER;
        this.dxb = aml2;
        gbx gbx2 = (gbx)this.MessageDelegator.aap(26634, this.getGUID(), this.dxb.dbz);
        gbx2.aisc = true;
        this.MessageDelegator.abc(gbx2);
    }

    public final void bbz() {
        switch (this.dxa.ordinal()) {
            case 0: 
            case 4: {
                this.add("Not attached to anyone");
                return;
            }
            case 1: {
                this.add("Attach to player pending - retry detach soon");
                return;
            }
            case 2: {
                break;
            }
            case 3: {
                this.add("Already detaching");
                return;
            }
            default: {
                assert (false);
                return;
            }
        }
        this.dxa = SFPlayerAttachHandler$SFPlayerAttachState.DETACHING_FROM_OTHER_PLAYER;
        gbx gbx2 = (gbx)this.MessageDelegator.aap(26634, this.getGUID(), this.dxb.dbz);
        gbx2.aisc = false;
        this.MessageDelegator.abc(gbx2);
    }

    private final void adc(String string) {
        SFGUID sFGUID = net.acu(net.bpdb, this.dwz.bes().axt());
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.dwz.getGUID(), sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = new nlg[]{new nly(string)};
        this.MessageDelegator.abd(euj2);
    }

    private final void add(String string) {
        SFGUID sFGUID = net.acu(net.bpdb, this.dwz.bes().axt());
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.dwz.getGUID(), sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
        euj2.agbe = new nlg[]{new nly(string)};
        this.MessageDelegator.abd(euj2);
    }
}

