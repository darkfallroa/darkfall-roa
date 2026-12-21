// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;

public abstract class ffc
extends esw {
    public static final int fZO = 0;
    public static final int cFt = 1;
    public static final int fZP = 2;
    public static final int fZQ = 3;
    protected final boolean ServerObject;
    protected int fZR = 0;
    protected int fZS = 0;
    protected kqe fZT;

    public ffc(boolean bl2) {
        this.ServerObject = bl2;
    }

    public final int aOd() {
        return this.fZR;
    }

    public final int aOe() {
        return this.fZS;
    }

    public final void a(kqe kqe2) {
        this.fZT = kqe2;
    }

    public final String aOf() {
        return ann.ez(this.fZS);
    }

    public void b(cis cis2) {
    }

    public void a(cis cis2) {
    }

    @Override
    public void initialize() {
        assert (this.GUID != null);
        super.initialize();
        this.fZR = 1;
    }

    public boolean aOg() {
        return true;
    }

    public final void aOh() {
        this.fZR = 2;
    }

    @Override
    public String toString() {
        return "SFInteractionLogic: Type='" + this.aOf() + "' GUID=" + this.GUID;
    }

    protected final SFGUID DI() {
        if (this.fZT == null) {
            return null;
        }
        return this.fZT.DI();
    }

    protected final void d(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        assert (this.Initialized);
        assert (!this.ServerObject);
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, bvd.cXO);
        heu2.a(sFChatConstants$ChatNotificationType);
        this.MessageDelegator.w(heu2);
    }

    @Override
    protected void setDefaultState() {
        super.setDefaultState();
        this.fZR = 0;
    }
}

