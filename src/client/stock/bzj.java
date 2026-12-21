// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;

public abstract class bzj
extends cgf {
    public static final int nus = 0;
    public static final int nut = 1;
    public static final int nuu = 2;
    public static final int nuv = 3;
    protected final boolean nuw;
    protected int nux = 0;
    protected int nuy = 0;
    protected bzr nuz;

    public bzj(boolean bl) {
        this.nuw = bl;
    }

    public final int ffs() {
        return this.nux;
    }

    public final int fft() {
        return this.nuy;
    }

    public final void aab(bzr bzr2) {
        this.nuz = bzr2;
    }

    public final String ffu() {
        return bzt.azq(this.nuy);
    }

    public void aaa(cbm cbm2) {
    }

    public void aab(cbm cbm2) {
    }

    @Override
    public void initialize() {
        assert (this.GUID != null);
        super.initialize();
        this.nux = 1;
    }

    public boolean ffv() {
        return true;
    }

    public final void ffw() {
        this.nux = 2;
    }

    @Override
    public String toString() {
        return "SFInteractionLogic: Type='" + this.ffu() + "' GUID=" + String.valueOf(this.GUID);
    }

    protected final SFGUID ffx() {
        if (this.nuz == null) {
            return null;
        }
        return this.nuz.fgd();
    }

    protected final void aag(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        assert (this.Initialized);
        assert (!this.nuw);
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, net.bpdb);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        this.MessageDelegator.abd(euj2);
    }

    @Override
    protected void setDefaultState() {
        super.setDefaultState();
        this.nux = 0;
    }
}

