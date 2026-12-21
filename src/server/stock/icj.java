// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class icj
extends esw {
    private final clb fDN = new clb();
    private final kki bao;
    private kmy faP;
    private SFGUID OB = null;
    private final fak iKc = new iof(this);
    private final fak iKd = new ioh(this);
    private final fak iKe = new iog(this);
    private final fak iKf = new ioq(this);
    private final fak iKg = new ior(this);
    private final sf fDU = new iom(this);
    private final aps fDW = new ioo(this);

    public icj() {
        this.bao = new kki(this.fDN.dIH, this.fDU, this.fDW);
    }

    public boolean I(SFMessageBase sFMessageBase) {
        return this.fDN.G(sFMessageBase);
    }

    @Override
    public void initialize() {
        if (hip.bqy()) {
            return;
        }
        this.faP = new kmy(bvd.cVS, this.bao);
        this.bO(true);
    }

    private void bO(boolean bl2) {
        esj esj2 = this.faP.gN;
        esj2.a(bl2, fti.gTZ, this.iKc);
        esj2.a(bl2, fti.gUa, this.iKd);
        esj2.a(bl2, fti.gUb, this.iKe);
        esj2.a(bl2, fti.gUc, this.iKf);
        esj2.a(bl2, fti.gUd, this.iKg);
    }

    private void nq(String string) {
        this.bao.kyU.l(khd.a(this.bao.kyT, bvd.cXN, string, null, null));
    }

    public void ar(SFGUID sFGUID) {
        this.OB = sFGUID;
    }

    private void rq(int n2) {
        if (this.OB == null) {
            dkh.c(5, "SFExtraActionHandler", "sendCommandEmoteAnimationMessage() PlayerObjectGUID is null.");
            return;
        }
        eyq eyq2 = (eyq)this.MessageDelegator.a(16643, this.GUID, this.OB);
        eyq2.UL = n2;
        dkh.c(0, "SFExtraActionHandler", "sendCommandEmoteAnimationMessage() Sending message to " + eyq2.alC());
        this.MessageDelegator.w(eyq2);
    }

    static /* synthetic */ exv a(icj icj2) {
        return icj2.MessageDelegator;
    }

    static /* synthetic */ void a(icj icj2, String string) {
        icj2.nq(string);
    }

    static /* synthetic */ void a(icj icj2, int n2) {
        icj2.rq(n2);
    }

    static /* synthetic */ exv b(icj icj2) {
        return icj2.MessageDelegator;
    }

    static /* synthetic */ exv c(icj icj2) {
        return icj2.MessageDelegator;
    }
}

