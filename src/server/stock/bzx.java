// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import spenefett.gamelogic.message.SFMessageBase;

public class bzx
extends esw {
    private boolean Initialized;
    private gyg drP;

    @Override
    public void initialize() {
        assert (!this.Initialized);
        this.Initialized = true;
        this.drP = new gyg(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.drP);
    }

    public gyg aal() {
        assert (this.Initialized);
        return this.drP;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        assert (this.Initialized);
        if (sFMessageBase instanceof baj) {
            this.b((baj)sFMessageBase);
            return;
        }
        if (sFMessageBase instanceof cnm) {
            this.b((cnm)sFMessageBase);
            return;
        }
        if (sFMessageBase instanceof lqp) {
            this.a((lqp)sFMessageBase);
            return;
        }
        if (sFMessageBase instanceof iih) {
            this.a((iih)sFMessageBase);
            return;
        }
        if (sFMessageBase instanceof ebv) {
            this.a((ebv)sFMessageBase);
            return;
        }
        if (sFMessageBase instanceof gqo) {
            this.a((gqo)sFMessageBase);
            return;
        }
        super.receiveMessage(sFMessageBase);
    }

    private void b(baj baj2) {
        assert (kax.bz(baj2));
    }

    private void b(cnm cnm2) {
        ivz ivz2 = (ivz)this.MessageDelegator.a(7945, this.GUID, cnm2.cC());
        ivz2.Mc = this.GUID;
        ivz2.jjP = 100.0f;
        ivz2.jjQ = 90.0f;
        ivz2.jjO = new HashMap();
        this.MessageDelegator.w(ivz2);
    }

    private void a(lqp lqp2) {
        ksz ksz2 = (ksz)this.MessageDelegator.a(4614, this.GUID, lqp2.cC());
        ksz2.fUl = new kor[0];
        this.MessageDelegator.w(ksz2);
    }

    private void a(iih iih2) {
        jia jia2 = (jia)this.MessageDelegator.a(12802, this.GUID, iih2.cC());
        jia2.jAK = null;
        this.MessageDelegator.w(jia2);
    }

    private void a(ebv ebv2) {
        assert (kax.bz(ebv2));
    }

    private void a(gqo gqo2) {
        kur kur2 = (kur)this.MessageDelegator.a(23561, this.GUID, gqo2.cC());
        kur2.kLg = new lof[0];
        this.MessageDelegator.w(kur2);
    }
}

