// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.gamelogic.framework.object.session.SFSessionHandler$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class cbg
extends esw {
    protected final SFSessionConstants$SessionTypes dwe;
    protected final int hQ;
    protected final boolean ServerObject;
    protected SFSessionHandler$States dwf = SFSessionHandler$States.NO_SESSION;
    private jdx dwg = null;

    public cbg(SFSessionConstants$SessionTypes sFSessionConstants$SessionTypes, int n2, boolean bl2) {
        this.dwe = sFSessionConstants$SessionTypes;
        this.hQ = n2;
        this.ServerObject = bl2;
    }

    public final SFSessionConstants$SessionTypes aaX() {
        return this.dwe;
    }

    public final int BO() {
        return this.hQ;
    }

    public final SFSessionHandler$States aaY() {
        return this.dwf;
    }

    public final jdx aaZ() {
        return this.dwg;
    }

    public final void a(jdx jdx2) {
        this.dwg = jdx2;
    }

    @Override
    public final void cleanUp() {
        super.cleanUp();
    }

    @Override
    public final void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 12294: {
                this.b((kae)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void nA() {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": ");
        stringBuilder.append((Object)this.dwe);
        stringBuilder.append(" (");
        stringBuilder.append(this.hQ);
        stringBuilder.append(") GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" PlayerObject=");
        stringBuilder.append(this.dwg.vK().getGUID());
        return stringBuilder.toString();
    }

    protected final SFGUID BN() {
        assert (this.ServerObject);
        assert (this.dwg != null);
        return this.dwg.vK().atU().boz();
    }

    protected final int uD() {
        assert (this.ServerObject);
        assert (this.dwg != null);
        return this.dwg.vK().atU().uD();
    }

    protected final SFGUID aba() {
        assert (this.ServerObject);
        assert (this.dwg != null);
        return bvd.f(this.GUID, this.uD(), this.ry().getObjectSpaceGUID());
    }

    protected final kof br(SFGUID sFGUID) {
        assert (sFGUID != null);
        return this.MessageDelegator.aKm().bkz().br(sFGUID);
    }

    protected final SFGUID ry() {
        assert (this.ServerObject);
        assert (this.dwg != null);
        return ((beo)this.dwg.vK()).Kw().getGUID();
    }

    protected final String kQ() {
        assert (this.ServerObject);
        assert (this.dwg != null);
        return ((beo)this.dwg.vK()).Kw().kQ();
    }

    protected final SFGUID abb() {
        assert (!this.ServerObject);
        assert (this.dwg != null);
        return bvd.i(this.GUID, this.dwg.vK().atT().asv());
    }

    protected void dX(SFGUID sFGUID) {
        dkh.c(4, "SFSessionHandler", "notifyObjectObserved() Object " + sFGUID + " was observed. Nothing done in " + this.getClass().getSimpleName());
    }

    protected final void abc() {
        this.dwg.a(this);
    }

    protected final void d(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe ... hbeArray) {
        assert (sFGUID != null);
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = hbeArray;
        this.MessageDelegator.w(heu2);
    }

    protected final void dY(SFGUID sFGUID) {
        assert (sFGUID != null);
        kz kz2 = (kz)this.MessageDelegator.a(12292, this.GUID, bvd.cUM);
        kz2.ri = 1;
        kz2.rj = sFGUID;
        this.MessageDelegator.w(kz2);
    }

    private void b(kae kae2) {
        if (kae2.jXC == null) {
            return;
        }
        this.dX(kae2.jXC);
    }
}

