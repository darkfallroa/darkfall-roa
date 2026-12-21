// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.input.SFMessageInputBindResponse$Result;

class bhh
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ gze csp;

    bhh(gze gze2) {
        this.csp = gze2;
    }

    public void a(hea hea2) {
        lmh lmh2;
        try {
            lmh2 = lmh.a(hea2.hVw, gze.g((gze)this.csp).baK);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            gze.f((gze)this.csp).kyU.l(byr.a(gze.f((gze)this.csp).kyT, hea2.cC(), SFMessageInputBindResponse$Result.UnparsableBinding));
            return;
        }
        if (hea2.bmM == null) {
            bet bet2 = gze.c(this.csp).b(lmh2);
            if (bet2 == null) {
                gze.f((gze)this.csp).kyU.l(byr.a(gze.f((gze)this.csp).kyT, hea2.cC(), SFMessageInputBindResponse$Result.NotBound));
                return;
            }
            gze.c(this.csp).a(bet2, null);
            if (bet2 instanceof fbs) {
                fbs fbs2 = (fbs)bet2;
                gze.i((gze)this.csp).gN.a(false, fbs2, gze.h(this.csp));
            }
        } else {
            bet bet3 = gze.c(this.csp).sq(hea2.bmM);
            if (bet3 == null) {
                fbs fbs3 = new fbs(hea2.bmM);
                gze.c(this.csp).f(fbs3);
                bet3 = fbs3;
                gze.i((gze)this.csp).gN.a(true, fbs3, gze.h(this.csp));
            }
            if (bet3 instanceof kdn) {
                if (!(lmh2.lnA instanceof ldn)) {
                    gze.f((gze)this.csp).kyU.l(byr.a(gze.f((gze)this.csp).kyT, hea2.cC(), SFMessageInputBindResponse$Result.ExpectedLinearBinding));
                    return;
                }
            } else if (bet3 instanceof cef) {
                if (!(lmh2.lnA instanceof avj)) {
                    gze.f((gze)this.csp).kyU.l(byr.a(gze.f((gze)this.csp).kyT, hea2.cC(), SFMessageInputBindResponse$Result.ExpectedSwitchBinding));
                    return;
                }
            } else if (!s) {
                throw new AssertionError(lmh2.lnA);
            }
            gze.c(this.csp).a(bet3, lmh2);
        }
        gze.f((gze)this.csp).kyU.l(byr.a(gze.f((gze)this.csp).kyT, hea2.cC(), SFMessageInputBindResponse$Result.Ok));
    }

    static {
        s = !gze.class.desiredAssertionStatus();
    }
}

