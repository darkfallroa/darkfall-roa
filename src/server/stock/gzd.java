// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAttachHandler$SFPlayerAttachState;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class gzd
extends esw
implements lct {
    public final beo aCY;
    private SFPlayerAttachHandler$SFPlayerAttachState hOQ;
    private gtk hOR;
    private SFGUID hOS;

    public gzd(beo beo2) {
        this.aCY = beo2;
        this.hOQ = SFPlayerAttachHandler$SFPlayerAttachState.NOT_ATTACHED;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        boolean bl2;
        if (this.hOQ == SFPlayerAttachHandler$SFPlayerAttachState.NOT_ATTACHED) {
            return;
        }
        boolean bl3 = bl2 = this.aCY.isInitialized() && this.aCY.atE() && this.aCY.bu() != null && !this.aCY.Kw().bQE();
        if (this.hOQ == SFPlayerAttachHandler$SFPlayerAttachState.ATTACHED_TO_OTHER_PLAYER) {
            boolean bl4 = false;
            if (this.aCY.eQ() != null) {
                bl4 = ((bkw)this.aCY.eQ()).QI();
            }
            bl2 &= !bl4;
        }
        if (!bl2) {
            if (this.hOQ == SFPlayerAttachHandler$SFPlayerAttachState.OTHER_PLAYER_ATTACHED_TO_ME) {
                if (this.hOS == null) {
                    dkh.c(5, "SFPlayerAttachHandler", "doTick(): AttachedPlayerGUID is null");
                    assert (false);
                    return;
                }
                ijy ijy2 = (ijy)this.MessageDelegator.a(26635, this.getGUID(), this.hOS);
                ijy2.hXg = false;
                ijy2.iUt = true;
                this.MessageDelegator.d(ijy2);
                this.hOQ = SFPlayerAttachHandler$SFPlayerAttachState.NOT_ATTACHED;
                this.Active = false;
                return;
            }
            if (this.hOQ == SFPlayerAttachHandler$SFPlayerAttachState.ATTACHED_TO_OTHER_PLAYER) {
                this.bmn();
            }
        } else if (this.hOQ == SFPlayerAttachHandler$SFPlayerAttachState.OTHER_PLAYER_ATTACHED_TO_ME && this.aCY.bu() != null) {
            ahl ahl2 = (ahl)this.MessageDelegator.a(26636, this.getGUID(), this.hOS);
            ahl2.Position = this.aCY.bu().getPosition();
            ahl2.Rotation = this.aCY.bu().getRotation();
            this.MessageDelegator.d(ahl2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.a((lpv)sFMessageBase);
                break;
            }
            case 26635: {
                this.a((ijy)sFMessageBase);
                break;
            }
            case 26634: {
                this.a((hgt)sFMessageBase);
                break;
            }
            case 26636: {
                this.b((ahl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private final void a(lpv lpv2) {
        switch (lpv2.lqO) {
            default: 
        }
        super.handleSystemMessageSendingErrorMessage(lpv2);
    }

    private final void a(hgt hgt2) {
        ijy ijy2 = (ijy)this.MessageDelegator.a(26635, this.getGUID(), hgt2.cC());
        ijy2.bu = hgt2.bu;
        ijy2.hXg = hgt2.hXg;
        if (hgt2.hXg) {
            if (this.hOQ == SFPlayerAttachHandler$SFPlayerAttachState.NOT_ATTACHED) {
                this.Active = true;
                ijy2.iUt = true;
                this.hOQ = SFPlayerAttachHandler$SFPlayerAttachState.OTHER_PLAYER_ATTACHED_TO_ME;
                this.hOS = hgt2.cC();
            } else {
                ijy2.iUt = false;
            }
        } else if (this.hOQ == SFPlayerAttachHandler$SFPlayerAttachState.OTHER_PLAYER_ATTACHED_TO_ME && this.hOS != null && hgt2.cC().equals(this.hOS)) {
            this.Active = false;
            ijy2.iUt = true;
            this.hOQ = SFPlayerAttachHandler$SFPlayerAttachState.NOT_ATTACHED;
            this.hOS = null;
        } else {
            ijy2.iUt = false;
        }
        this.MessageDelegator.d(ijy2);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void a(ijy ijy2) {
        if (ijy2.hXg) {
            if (this.hOQ != SFPlayerAttachHandler$SFPlayerAttachState.ATTACHING_TO_OTHER_PLAYER) {
                dkh.c(5, "SFPlayerAttachHandler", "handleMonitorPositionAttachResponse(): Got Attach response but my state is " + (Object)((Object)this.hOQ));
                assert (false);
                return;
            }
            if (this.hOR == null) {
                dkh.c(5, "SFPlayerAttachHandler", "handleMonitorPositionAttachResponse(): Got attach response but have no PlayerAttachedTo");
                assert (false);
                return;
            }
            if (ijy2.iUt) {
                this.d("Attached to '" + this.hOR.rH + "'");
                this.hOQ = SFPlayerAttachHandler$SFPlayerAttachState.ATTACHED_TO_OTHER_PLAYER;
                return;
            }
            this.d("Could not attach to '" + this.hOR.rH + "'");
            this.hOQ = SFPlayerAttachHandler$SFPlayerAttachState.NOT_ATTACHED;
            this.hOR = null;
            return;
        }
        if (this.hOR == null) {
            dkh.c(5, "SFPlayerAttachHandler", "handleMonitorPositionAttachResponse(): Got detach response but have no PlayerAttachedTo");
            assert (false);
            return;
        }
        if (this.hOQ == SFPlayerAttachHandler$SFPlayerAttachState.ATTACHED_TO_OTHER_PLAYER) {
            if (ijy2.iUt) {
                this.d("Detached from '" + this.hOR.rH + "' - player is no longer in the world");
                this.hOQ = SFPlayerAttachHandler$SFPlayerAttachState.NOT_ATTACHED;
                this.hOR = null;
                return;
            }
            dkh.c(5, "SFPlayerAttachHandler", "handleMonitorPositionAttachResponse(): Got unsuccessfull detach but my state is " + (Object)((Object)this.hOQ));
            assert (false);
            return;
        }
        if (this.hOQ != SFPlayerAttachHandler$SFPlayerAttachState.DETACHING_FROM_OTHER_PLAYER) {
            dkh.c(5, "SFPlayerAttachHandler", "handleMonitorPositionAttachResponse(): Got Detach response but my state is " + (Object)((Object)this.hOQ));
            assert (false);
            return;
        }
        if (ijy2.iUt) {
            this.d("Detached from '" + this.hOR.rH + "'");
            this.hOQ = SFPlayerAttachHandler$SFPlayerAttachState.NOT_ATTACHED;
            this.hOR = null;
            return;
        }
        this.d("Detach from '" + this.hOR.rH + "' failed");
        assert (false);
        return;
    }

    private final void b(ahl ahl2) {
        SFVector3 sFVector3 = new SFVector3(0.0, 3.0, 4.0);
        sFVector3 = ahl2.Rotation.cx(sFVector3);
        SFVector3 sFVector32 = ahl2.Position;
        sFVector32.add(sFVector3);
        if (this.aCY.bu() != null) {
            this.aCY.bu().k(sFVector32, ahl2.Rotation);
        }
        ahl2.Position = sFVector32;
        ahl2.hD(bvd.f(this.aCY.getGUID(), this.aCY.Kw().uD(), this.aCY.Kw().getGUID().getObjectSpaceGUID()));
        this.MessageDelegator.d(ahl2);
    }

    public final void h(gtk gtk2) {
        switch (this.hOQ) {
            case NOT_ATTACHED: {
                break;
            }
            case ATTACHING_TO_OTHER_PLAYER: {
                this.c("Already attaching to a player");
                return;
            }
            case ATTACHED_TO_OTHER_PLAYER: {
                this.c("Already attached to a player");
                return;
            }
            case DETACHING_FROM_OTHER_PLAYER: {
                this.c("Detaching from a player - try again soon");
                return;
            }
            case OTHER_PLAYER_ATTACHED_TO_ME: {
                this.c("Another player attached to me");
                return;
            }
            default: {
                assert (false);
                return;
            }
        }
        if (this.aCY.eQ() != null && ((bkw)this.aCY.eQ()).QI()) {
            this.c("You're attached to another object, please detach first");
            return;
        }
        this.hOQ = SFPlayerAttachHandler$SFPlayerAttachState.ATTACHING_TO_OTHER_PLAYER;
        this.hOR = gtk2;
        hgt hgt2 = (hgt)this.MessageDelegator.a(26634, this.getGUID(), this.hOR.kT);
        hgt2.hXg = true;
        this.MessageDelegator.d(hgt2);
    }

    public final void bmn() {
        switch (this.hOQ) {
            case NOT_ATTACHED: 
            case OTHER_PLAYER_ATTACHED_TO_ME: {
                this.c("Not attached to anyone");
                return;
            }
            case ATTACHING_TO_OTHER_PLAYER: {
                this.c("Attach to player pending - retry detach soon");
                return;
            }
            case ATTACHED_TO_OTHER_PLAYER: {
                break;
            }
            case DETACHING_FROM_OTHER_PLAYER: {
                this.c("Already detaching");
                return;
            }
            default: {
                assert (false);
                return;
            }
        }
        this.hOQ = SFPlayerAttachHandler$SFPlayerAttachState.DETACHING_FROM_OTHER_PLAYER;
        hgt hgt2 = (hgt)this.MessageDelegator.a(26634, this.getGUID(), this.hOR.kT);
        hgt2.hXg = false;
        this.MessageDelegator.d(hgt2);
    }

    private final void d(String string) {
        SFGUID sFGUID = bvd.i(bvd.cXO, this.aCY.Kw().uD());
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.aCY.getGUID(), sFGUID);
        heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        heu2.aKO = new hbe[]{new lns(string)};
        this.MessageDelegator.w(heu2);
    }

    private final void c(String string) {
        SFGUID sFGUID = bvd.i(bvd.cXO, this.aCY.Kw().uD());
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.aCY.getGUID(), sFGUID);
        heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
        heu2.aKO = new hbe[]{new lns(string)};
        this.MessageDelegator.w(heu2);
    }
}

