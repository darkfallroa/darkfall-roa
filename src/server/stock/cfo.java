// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class cfo
extends esw {
    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 18725: {
                this.a((lzh)sFMessageBase);
                break;
            }
            case 13908: {
                this.a((her)sFMessageBase);
                break;
            }
            case 13910: {
                this.a((aov)sFMessageBase);
                break;
            }
            case 13912: {
                this.a((cdb)sFMessageBase);
                break;
            }
            case 19989: {
                this.a((kvc)sFMessageBase);
                break;
            }
            case 11108: {
                this.a((sy)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(lzh lzh2) {
        lzh2.hD(bvd.cXs);
        this.MessageDelegator.w(lzh2);
    }

    private void a(her her2) {
        her2.hD(bvd.cZd);
        this.MessageDelegator.w(her2);
    }

    private void a(aov aov2) {
        aov2.hD(bvd.cZd);
        this.MessageDelegator.w(aov2);
    }

    private void a(cdb cdb2) {
        cdb2.hD(bvd.cZd);
        this.MessageDelegator.w(cdb2);
    }

    private void a(kvc kvc2) {
        kvc2.hD(bvd.cZd);
        this.MessageDelegator.w(kvc2);
    }

    private void a(sy sy2) {
        sy sy3 = (sy)this.MessageDelegator.a(11108, this.getGUID(), sy2.cC());
        sy3.OH = true;
        sy3.OG = sy2.OG;
        sy3.bu = sy2.bu;
        switch (sy2.OG) {
            case 0: {
                bkw.cBf = sy2.OI;
                sy3.fm = true;
                break;
            }
            case 1: {
                bkw.cBe = sy2.OJ;
                sy3.fm = true;
                break;
            }
            default: {
                sy3.fm = false;
                dkh.c(5, "SFGamelogicNodeMessageForwarder", "handleSystemConfigureGlobalSettingMessage(): Unhandled setting " + sy2.OG);
            }
        }
        this.MessageDelegator.d(sy3);
    }
}

