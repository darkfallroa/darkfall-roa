// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentBorder$DirectionEnum;
import spenefett.gui.framework.components.SFComponentBorder$Section$STYLE$BehaviorEnum;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class cgp
extends att {
    public final jjs dDC;
    static final /* synthetic */ boolean s;

    public cgp(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, jjs jjs2) {
        super(hnf2, string, sFPoint, sFSize, jjs2.hO, jjs2.bhp);
        this.dDC = jjs2;
    }

    @Override
    protected void G() {
        super.G();
        if (this.fvt.btn()) {
            if (this.dDC.jGO == SFComponentBorder$Section$STYLE$BehaviorEnum.Move) {
                this.adO().abV();
            }
        } else {
            switch (this.dDC.jGO) {
                case Size: {
                    if (!s && this.adO().abX()) {
                        throw new AssertionError();
                    }
                    if (!this.adO().a(this.dDC.jGN.getDirection())) break;
                    if (!s && !this.adO().abX()) {
                        throw new AssertionError();
                    }
                    this.aGy();
                    break;
                }
                case Move: {
                    this.adO().abY();
                    break;
                }
            }
        }
    }

    @Override
    protected void cI() {
        if (this.fvt.btm()) {
            switch (this.dDC.jGO) {
                case Size: {
                    if (!this.aGA()) break;
                    if (!s && !this.adO().abX()) {
                        throw new AssertionError();
                    }
                    this.adO().b(this.dDC.jGN.getDirection());
                    break;
                }
            }
        }
        super.cI();
    }

    @Override
    protected void cJ() {
        switch (this.dDC.jGO) {
            case Size: {
                if (!this.aGA()) break;
                if (!s && !this.adO().abX()) {
                    throw new AssertionError();
                }
                this.adO().abW();
                if (!s && this.adO().abX()) {
                    throw new AssertionError();
                }
                this.aGz();
                break;
            }
        }
        super.cJ();
    }

    @Override
    protected gdn eF() {
        switch (this.dDC.jGO) {
            case Size: {
                return this.c(this.dDC.jGN.getDirection());
            }
            case Move: {
                return this.fvt.iqD;
            }
        }
        return this.fvt.iqq;
    }

    @Override
    protected void eG() {
        switch (this.dDC.jGO) {
            case Size: {
                if (!s && !this.adO().abX()) {
                    throw new AssertionError();
                }
                this.adO().abW();
                if (!s && this.adO().abX()) {
                    throw new AssertionError();
                }
                break;
            }
        }
    }

    private gdn c(SFComponentBorder$DirectionEnum sFComponentBorder$DirectionEnum) {
        switch (sFComponentBorder$DirectionEnum) {
            case SW: {
                return this.fvt.iqv;
            }
            case SE: {
                return this.fvt.iqw;
            }
            case NW: {
                return this.fvt.iqx;
            }
            case NE: {
                return this.fvt.iqy;
            }
            case N: {
                return this.fvt.iqz;
            }
            case S: {
                return this.fvt.iqA;
            }
            case W: {
                return this.fvt.iqB;
            }
            case E: {
                return this.fvt.iqC;
            }
        }
        if (!s) {
            throw new AssertionError((Object)sFComponentBorder$DirectionEnum);
        }
        return null;
    }

    private jsi adO() {
        kkb kkb2 = (kkb)this.aFV();
        return kkb.a(kkb2);
    }

    static {
        s = !kkb.class.desiredAssertionStatus();
    }
}

