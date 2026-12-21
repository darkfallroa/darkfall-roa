// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.input.SFMessageInputBindResponse;
import spenefett.gamelogic.message.input.SFMessageInputBindResponse$Result;
import spenefett.input.darkfall.SFInputRouterForDarkfall;

public class lly
implements ndf {
    static final /* synthetic */ boolean clvy;
    final /* synthetic */ SFInputRouterForDarkfall bdjp;

    public lly(SFInputRouterForDarkfall sFInputRouterForDarkfall) {
        this.bdjp = sFInputRouterForDarkfall;
    }

    public void aaa(fst fst2) {
        lmn lmn2;
        try {
            lmn2 = lmn.aaa(fst2.aidc, this.bdjp.bdib.begj);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            this.bdjp.bdia.btqb.aah(SFMessageInputBindResponse.aaa(this.bdjp.bdia.btqa, fst2.aej(), SFMessageInputBindResponse$Result.UnparsableBinding));
            return;
        }
        if (fst2.jqk == null) {
            lmi lmi2 = this.bdjp.bdic.aac(lmn2);
            if (lmi2 == null) {
                this.bdjp.bdia.btqb.aah(SFMessageInputBindResponse.aaa(this.bdjp.bdia.btqa, fst2.aej(), SFMessageInputBindResponse$Result.NotBound));
                return;
            }
            this.bdjp.bdic.aaa(lmi2, null);
            if (lmi2 instanceof lmj) {
                lmj lmj2 = (lmj)lmi2;
                this.bdjp.bdie.bdkm.aaa(false, lmj2, this.bdjp.bdit);
            }
        } else {
            lmi lmi3 = this.bdjp.bdic.beo(fst2.jqk);
            if (lmi3 == null) {
                lmj lmj3 = new lmj(fst2.jqk);
                this.bdjp.bdic.aak(lmj3);
                lmi3 = lmj3;
                this.bdjp.bdie.bdkm.aaa(true, lmj3, this.bdjp.bdit);
            }
            if (lmi3 instanceof lmk) {
                if (!(lmn2.bdkg instanceof lna)) {
                    this.bdjp.bdia.btqb.aah(SFMessageInputBindResponse.aaa(this.bdjp.bdia.btqa, fst2.aej(), SFMessageInputBindResponse$Result.ExpectedLinearBinding));
                    return;
                }
            } else if (lmi3 instanceof lml) {
                if (!(lmn2.bdkg instanceof lnb)) {
                    this.bdjp.bdia.btqb.aah(SFMessageInputBindResponse.aaa(this.bdjp.bdia.btqa, fst2.aej(), SFMessageInputBindResponse$Result.ExpectedSwitchBinding));
                    return;
                }
            } else if (!clvy) {
                throw new AssertionError(lmn2.bdkg);
            }
            this.bdjp.bdic.aaa(lmi3, lmn2);
        }
        this.bdjp.bdia.btqb.aah(SFMessageInputBindResponse.aaa(this.bdjp.bdia.btqa, fst2.aej(), SFMessageInputBindResponse$Result.Ok));
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((fst)object);
    }

    static {
        clvy = !SFInputRouterForDarkfall.class.desiredAssertionStatus();
    }
}

