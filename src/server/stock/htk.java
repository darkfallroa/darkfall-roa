// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class htk
extends ika
implements lct {
    private lug aCz = null;
    private cuf gWa = null;
    private aoy aCw = new aoy(this);
    private static final double izg = 10.0;
    private double izh = 0.0;
    private static final int izi = 10;
    private int izj = 0;

    public htk() {
        super(true);
    }

    @Override
    public final gsz iC() {
        return this.aCw;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.aCw.doTick(sFGameTime);
    }

    public int bxf() {
        return 10;
    }

    protected boolean bxg() {
        if (!this.atE()) {
            return false;
        }
        if (this.izh + 10.0 > this.MessageDelegator.yx().TotalTime) {
            return false;
        }
        return this.izj < 10;
    }

    @Override
    public void initialize() {
        this.izh = this.MessageDelegator.yx().TotalTime;
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.gWa == null || !this.gWa.a(sFMessageBase, this)) {
            switch (sFMessageBase.caC()) {
                case 24580: {
                    this.a((hws)sFMessageBase);
                    break;
                }
                default: {
                    super.receiveMessage(sFMessageBase);
                }
            }
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    public void jo() {
        this.q();
    }

    public final lug aXa() {
        return this.aCz;
    }

    public final void c(lug lug2) {
        this.aCz = lug2;
    }

    public final cuf aXc() {
        return this.gWa;
    }

    public final void c(cuf cuf2) {
        this.gWa = cuf2;
    }

    @Override
    public void a(efr efr2) {
        if (efr2.getType() == 352) {
            fsm fsm2 = (fsm)this.aCw.bjm();
            if (fsm2 != null) {
                this.aCw.a(5, fsm2);
            }
            if (this.aCz != null) {
                this.aCz.b(this);
            }
        }
        super.a(efr2);
    }

    @Override
    public void a(efr efr2, float f2) {
        super.a(efr2, f2);
        if (this.aCz != null) {
            this.aCz.a(this, efr2);
        }
    }

    @Override
    protected void q() {
        super.q();
    }

    private void a(hws hws2) {
        fbt fbt2 = (fbt)this.MessageDelegator.a(24581, this.getGUID(), hws2.cC());
        this.MessageDelegator.a(hws2, fbt2);
        if (!this.bxg()) {
            fbt2.cW = 1;
            this.MessageDelegator.w(fbt2);
            return;
        }
        fbt2.cW = 4;
        this.MessageDelegator.w(fbt2);
    }

    public void b(int n2, SFVector3 sFVector3, jei jei2) {
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.getGUID(), bvd.cZc);
        gmp2.setSpecialEffectType(n2);
        gmp2.setSourceObjectGUID(null);
        gmp2.setTargetObjectGUID(null);
        gmp2.setSourceRotation(jei2);
        if (jei2 != null) {
            gmp2.wC(4);
        }
        gmp2.setTargetPosition(sFVector3);
        this.MessageDelegator.w(gmp2);
    }
}

