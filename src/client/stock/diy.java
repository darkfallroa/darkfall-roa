// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class diy
extends diw {
    public static final float xcg = 4.0f;
    private SFVector3 xch = new SFVector3(0.0f, 0.2f, 0.0f);
    private Map xci = ner.rzk();
    private Map xcj = ner.rzk();
    private static final int xck = 65535;
    private static final int xcl = Integer.MAX_VALUE;
    private int dah = 0;
    private int xcm = 65535;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 4622: {
                this.aaa((gqs)sFMessageBase);
                break;
            }
            case 4623: {
                this.aaa((gqr)sFMessageBase);
                break;
            }
            case 4621: {
                this.aaa((gqt)sFMessageBase);
                break;
            }
            case 5636: {
                this.aad((gdw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        if (gxy2.akcj == -1) {
            return;
        }
        gqy gqy2 = (gqy)this.xci.remove(gxy2.akcj);
        if (gqy2 != null) {
            return;
        }
        gqy2 = (gqy)this.xcj.remove(gxy2.akcj);
        if (gqy2 == null) {
            return;
        }
    }

    private void aad(gdw gdw2) {
        assert (gdw2.hqo() != -1);
        if (gdw2.hqo() < 65535) {
            if (gdw2.aiws == null) {
                return;
            }
            gqy gqy2 = (gqy)this.xci.remove(gdw2.hqo());
            if (gqy2 == null) {
                return;
            }
            switch (gqy2.kor()) {
                case 4621: {
                    gqt gqt2 = (gqt)gqy2;
                    this.aaa(gdw2.aiws, gdw2.aiws.getNodeID(), gqt2.ajra, gqt2.Center, gqt2.xtt, gqt2.Radius, gqt2.ajqy, gqt2.hjk, gqt2.hjl, gqt2.CauseObjectLawful, gqt2.CauseObjectRaceAlliance, gqt2.CauseObjectAlignmentSuspicious, gqt2.CauseObjectDuelData);
                    break;
                }
                case 4622: {
                    gqs gqs2 = (gqs)gqy2;
                    this.aaa(gqs2.Direction, gdw2.aiws.getNodeID(), gdw2.aiws, gqs2.xtt);
                    break;
                }
            }
        } else {
            gqy gqy3 = (gqy)this.xcj.remove(gdw2.hqo());
            if (gqy3 == null) {
                return;
            }
            if (gdw2.nla == null) {
                return;
            }
            this.xci.put(this.dah, gqy3);
            gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.getGUID(), gdw2.nla);
            gdv2.blt(this.dah);
            gdv2.avf(true);
            gdv2.aiwr = false;
            gdv2.cqr(64);
            this.MessageDelegator.abd(gdv2);
            ++this.dah;
            if (this.dah == 65535) {
                this.dah = 0;
            }
        }
    }

    private void aaa(gqs gqs2) {
        this.xcj.put(this.xcm, gqs2);
        gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.getGUID(), gqs2.dho);
        gdv2.blt(this.xcm);
        gdv2.avf(true);
        gdv2.aiwr = false;
        gdv2.cqr(1);
        this.MessageDelegator.abd(gdv2);
        ++this.xcm;
        if (this.xcm == Integer.MAX_VALUE) {
            this.xcm = 65535;
        }
    }

    private void aaa(gqr gqr2) {
    }

    private void aaa(SFVector3 sFVector3, int n, SFGUID sFGUID, float f) {
        SFVector3 sFVector32 = new SFVector3(sFVector3);
        sFVector32.multiply(f * 4.0f);
        SFGUID sFGUID2 = this.aeq(n, sFGUID.getObjectSpaceGUID());
        gqr gqr2 = (gqr)this.MessageDelegator.aap(4623, this.getGUID(), sFGUID2);
        gqr2.ajqx = sFVector32;
        gqr2.aom = sFGUID;
        this.MessageDelegator.abd(gqr2);
    }

    private void aaa(gqt gqt2) {
        this.xcj.put(this.xcm, gqt2);
        gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.getGUID(), gqt2.aom);
        gdv2.blt(this.xcm);
        gdv2.avf(true);
        gdv2.aiwr = false;
        gdv2.cqr(1);
        this.MessageDelegator.abd(gdv2);
        ++this.xcm;
        if (this.xcm == Integer.MAX_VALUE) {
            this.xcm = 65535;
        }
    }

    private void aaa(SFGUID sFGUID, int n, SFVector3 sFVector3, SFVector3 sFVector32, float f, float f2, int n2, SFGUID sFGUID2, int n3, boolean bl, int n4, boolean bl2, azk azk2) {
        SFVector3 sFVector33 = this.aaa(sFVector3, sFVector32, f, f2);
        SFGUID sFGUID3 = this.aeq(n, sFGUID.getObjectSpaceGUID());
        gqr gqr2 = (gqr)this.MessageDelegator.aap(4623, this.getGUID(), sFGUID3);
        gqr2.ajqx = sFVector33;
        gqr2.aom = sFGUID;
        gqr2.ajqy = n2;
        gqr2.hjl = n3;
        gqr2.hjk = sFGUID2;
        gqr2.CauseObjectLawful = bl;
        gqr2.CauseObjectAlignmentSuspicious = bl2;
        gqr2.CauseObjectRaceAlliance = n4;
        gqr2.CauseObjectDuelData = azk2;
        this.MessageDelegator.abd(gqr2);
    }

    private SFGUID aeq(int n, int n2) {
        return net.aal(net.bpcl, n, n2);
    }

    private SFVector3 aaa(SFVector3 sFVector3, SFVector3 sFVector32, float f, float f2) {
        SFVector3 sFVector33 = new SFVector3(sFVector3);
        sFVector33.add(this.xch);
        sFVector33.subtract(sFVector32);
        float f3 = sFVector33.length();
        if (f3 > f2) {
            f3 = f2;
        }
        float f4 = 1.0f - Math.abs(f3) / f2;
        sFVector33.normalize();
        sFVector33.multiply(f4 * f * 4.0f);
        return sFVector33;
    }
}

