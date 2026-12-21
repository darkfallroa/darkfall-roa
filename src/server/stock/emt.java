// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.response.SFResponseBase;

public class emt
extends gjg {
    private Map aDg = kvs.cgz();

    public emt(bdf bdf2) {
        super(bdf2);
    }

    @Override
    public void xQ() {
        assert (this.nH != null);
        assert (this.nH.Jr() != null);
        assert (this.hpH != null);
        igp igp2 = (igp)this.MessageDelegator.ef(3329);
        igp2.Cn(8);
        igp2.i(this.GUID);
        igp2.c(this.nH.Jr());
        igp2.jV(this.hpH);
        this.MessageDelegator.a(igp2);
    }

    @Override
    public void xR() {
        emh emh2 = (emh)this.MessageDelegator.ef(3348);
        emh2.i(this.GUID);
        emh2.b(true);
        emh2.hp(true);
        emh2.ey(true);
        emh2.c(this.nH.Jr());
        emh2.ho(false);
        emh2.setType(33);
        this.MessageDelegator.a(emh2);
        this.aDg.put(emh2.GUID, emh2);
    }

    @Override
    public void xS() {
        assert (this.nH != null);
        assert (this.nH.Jr() != null);
        assert (this.hpH != null);
        igp igp2 = (igp)this.MessageDelegator.ef(3329);
        igp2.Cn(16);
        igp2.i(this.GUID);
        igp2.c(this.nH.Jr());
        igp2.jV(this.hpH);
        this.MessageDelegator.a(igp2);
    }

    @Override
    public void xT() {
        assert (this.nH != null);
        assert (this.hpH != null);
        emh emh2 = (emh)this.MessageDelegator.ef(3348);
        emh2.i(this.GUID);
        emh2.setType(2);
        emh2.c(this.hpH);
        this.MessageDelegator.a(emh2);
        this.hpH = null;
    }

    @Override
    public void f(mq mq2) {
        assert (this.nH != null);
        assert (mq2 != null);
        if (this.hpH == null) {
            return;
        }
        gag gag2 = (gag)this.MessageDelegator.ef(3349);
        gag2.i(this.GUID);
        gag2.c(this.hpH);
        gag2.vS = mq2.vS;
        gag2.apG = mq2.jI();
        gag2.Rotation = mq2.jJ();
        gag2.apH = mq2.vT;
        this.MessageDelegator.a(gag2);
    }

    @Override
    public void g(mq mq2) {
        assert (this.nH != null);
        assert (mq2 != null);
        if (this.hpH == null) {
            return;
        }
        emh emh2 = (emh)this.MessageDelegator.ef(3348);
        emh2.i(this.GUID);
        emh2.setType(8);
        emh2.c(this.hpH);
        emh2.hd(mq2.vS);
        emh2.a(mq2.jI());
        emh2.setRotation(mq2.jJ());
        this.MessageDelegator.a(emh2);
    }

    @Override
    public final void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 5376: {
                this.a((cdg)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void a(cdg cdg2) {
        jad jad2 = (jad)this.aDg.remove(cdg2.gJ());
        if (jad2 == null) {
            return;
        }
        if (cdg2.getResult() != 0) {
            if (this.hpH == null) {
                // empty if block
            }
            return;
        }
        switch (jad2.getRequestType()) {
            case 3348: {
                if (this.hpH != null) {
                    return;
                }
                this.hpH = cdg2.Jr();
                this.xQ();
                break;
            }
            default: {
                return;
            }
        }
    }
}

