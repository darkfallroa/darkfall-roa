// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public abstract class aay
extends esw {
    protected lyl acE = null;
    protected gqz acF = null;
    protected boolean acG = true;

    public final void a(lyl lyl2) {
        this.acE = lyl2;
    }

    public final boolean rq() {
        return this.acG;
    }

    public final void av(boolean bl2) {
        this.acG = bl2;
    }

    public abstract aay bF();

    public void doTick(SFGameTime sFGameTime) {
    }

    @Override
    public void initialize() {
        super.initialize();
        this.setActive(false);
        this.rw();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 12294: {
                this.a((kae)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void aw(boolean bl2) {
    }

    private void a(kae kae2) {
        this.ru();
        if (this.acF != null) {
            this.setActive(true);
        }
    }

    public void a(exf exf2) {
    }

    public void b(efr efr2, float f2) {
    }

    public void a(biu biu2, int n2) {
    }

    public void ql() {
    }

    public void d(SFGUID sFGUID, int n2) {
    }

    public void w(int n2) {
    }

    public void aC(float f2) {
    }

    public void cE(int n2) {
    }

    public void cF(int n2) {
    }

    public void aq(boolean bl2) {
    }

    public void a(cyu cyu2, float f2) {
    }

    public void b(cyu cyu2) {
    }

    protected final int rr() {
        return this.acE.vK().eR().rK().ccY().b(SFPaperdollConstants$LayerTypes.LAYER_AMMUNITION);
    }

    protected final SFVector3 rs() {
        return this.acF.bir();
    }

    protected final jei rt() {
        return this.acF.bis();
    }

    private void ru() {
        assert (this.acF == null);
        this.acF = (gqz)((guv)this.MessageDelegator).bkz().br(bvd.cyr);
        if (this.acF == null) {
            // empty if block
        }
    }

    protected final SFGUID rv() {
        return bvd.CameraRelationGUID;
    }

    private void rw() {
        assert (this.Initialized);
        assert (this.MessageDelegator != null);
        int n2 = 1;
        kz kz2 = (kz)this.MessageDelegator.a(12292, this.GUID, bvd.cUM);
        kz2.ri = n2;
        kz2.rj = bvd.cyr;
        this.MessageDelegator.w(kz2);
    }
}

