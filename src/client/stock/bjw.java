// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.input.SFMessageInputBindResponse;

class bjw
implements ndf {
    static final /* synthetic */ boolean ked;
    final /* synthetic */ bjv kee;

    bjw(bjv bjv2) {
        this.kee = bjv2;
    }

    public void aaa(SFMessageInputBindResponse sFMessageInputBindResponse) {
        switch (sFMessageInputBindResponse.ldw()) {
            case NotBound: {
                this.kee.aac(nfb.brem);
                break;
            }
            case Ok: {
                break;
            }
            case UnparsableBinding: {
                this.kee.aac(nfb.breo);
                break;
            }
            case ExpectedLinearBinding: {
                this.kee.aac(nfb.breo);
                break;
            }
            case ExpectedSwitchBinding: {
                this.kee.aac(nfb.breo);
                break;
            }
            default: {
                if (!ked) {
                    throw new AssertionError((Object)sFMessageInputBindResponse.ldw());
                }
                break;
            }
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((SFMessageInputBindResponse)object);
    }

    static {
        ked = !bjv.class.desiredAssertionStatus();
    }
}

