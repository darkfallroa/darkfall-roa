// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.TreeMap;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanForumType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;

public class fdn
extends esw {
    private int fXL = -1;
    private int fXM = -1;
    private Map fXN = new TreeMap();
    private Map fXO = new TreeMap();
    private int fXP = 1;

    @Override
    public void initialize() {
        super.initialize();
    }

    int aNx() {
        return this.fXL;
    }

    goq iO(String string) {
        return (goq)this.fXN.get(string);
    }

    goq iP(String string) {
        goq goq2 = this.iO(string);
        if (goq2 == null) {
            goq2 = new goq();
            this.fXN.put(string, goq2);
        }
        return goq2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 21508: {
                this.a((fpj)sFMessageBase);
                break;
            }
            case 21505: {
                this.a((irz)sFMessageBase);
                break;
            }
            case 21507: {
                this.a((gfr)sFMessageBase);
                break;
            }
            case 21510: {
                this.a((q)sFMessageBase);
                break;
            }
            case 21511: {
                this.a((cp)sFMessageBase);
                break;
            }
            case 21512: {
                this.a((bdx)sFMessageBase);
                break;
            }
            case 21514: {
                this.a((ta)sFMessageBase);
                break;
            }
            case 21513: {
                this.a((awx)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.g((ekn)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void g(ekn ekn2) {
        if (ekn2.aDP().getErrorCode() != 0) {
            // empty if block
        }
        if (this.fXO.containsKey(ekn2.getContext())) {
            ebf ebf2 = (ebf)this.fXO.get(ekn2.getContext());
            this.fXO.remove(ekn2.getContext());
            ebf2.a(ekn2.getContext(), ekn2.aDP());
        }
    }

    private void a(fpj fpj2) {
        if (!hip.ieu) {
            jay jay2 = (jay)this.MessageDelegator.a(21509, fpj2.alC(), fpj2.cC());
            jay2.eeX = new int[SFClanForumType.values().length];
            for (int i2 = 0; i2 < jay2.eeX.length; ++i2) {
                jay2.eeX[i2] = 1;
            }
            jay2.hi(fpj2.aSG());
            this.MessageDelegator.d(jay2);
            return;
        }
        agz agz2 = new agz(this, fpj2.oP(), fpj2.aSG());
        agz2.fcG = fpj2.cC();
        agz2.start();
    }

    private void a(irz irz2) {
        if (!hip.ieu) {
            return;
        }
        jfu jfu2 = new jfu(this, irz2.M, irz2.FirstName, irz2.LastName, irz2.gR, irz2.Gender, irz2.Race);
        jfu2.fcG = irz2.cC();
        jfu2.start();
    }

    private void a(gfr gfr2) {
        if (!hip.ieu) {
            return;
        }
        jcz jcz2 = new jcz(this, gfr2.M);
        jcz2.fcG = gfr2.cC();
        jcz2.start();
    }

    private void a(q q2) {
        if (!hip.ieu) {
            return;
        }
        td td2 = new td(this, q2.M, q2.K, q2.L, SFClanAccessLevelType.values()[q2.O]);
        td2.fcG = q2.cC();
        td2.start();
    }

    private void a(cp cp2) {
        if (!hip.ieu) {
            return;
        }
        lxv lxv2 = new lxv(this, cp2.M, cp2.K);
        lxv2.fcG = cp2.cC();
        lxv2.start();
    }

    private void a(bdx bdx2) {
        if (!hip.ieu) {
            return;
        }
        td td2 = new td(this, bdx2.M, bdx2.K, bdx2.L, SFClanAccessLevelType.values()[bdx2.clX]);
        td2.fcG = bdx2.cC();
        td2.start();
    }

    private void a(ta ta2) {
        if (!hip.ieu) {
            return;
        }
        inl inl2 = new inl(this, ta2.L, ta2.M, ta2.OM, ta2.LastName, ta2.FirstName, ta2.Race, ta2.Gender, ta2.OO);
        inl2.fcG = ta2.cC();
        inl2.start();
    }

    private void a(awx awx2) {
        if (!hip.ieu) {
            return;
        }
        jqb jqb2 = new jqb(this, awx2.cC());
        jqb2.fcG = awx2.cC();
        jqb2.start();
    }

    void a(ebf ebf2) {
        switch (ebf2.getType()) {
            case 4: {
                break;
            }
            case 2: {
                break;
            }
            case 1: {
                agz agz2 = (agz)ebf2;
                jay jay2 = (jay)this.MessageDelegator.a(21509, this.getGUID(), agz2.fcG);
                jay2.hi(agz2.vR());
                goq goq2 = this.iO(agz2.oP());
                if (goq2 != null) {
                    this.fXN.remove(agz2.oP());
                }
                jay2.eeX = null;
                this.MessageDelegator.w(jay2);
                break;
            }
            case 5: {
                jqb jqb2 = (jqb)ebf2;
                dkh.c(5, "taskFailed", "Could disable clan with guid " + jqb2.L);
                break;
            }
            case 6: {
                break;
            }
            case 3: {
                break;
            }
        }
    }

    void b(ebf ebf2) {
        switch (ebf2.getType()) {
            case 4: {
                break;
            }
            case 2: {
                break;
            }
            case 1: {
                agz agz2 = (agz)ebf2;
                jay jay2 = (jay)this.MessageDelegator.a(21509, this.getGUID(), agz2.fcG);
                jay2.hi(agz2.vR());
                goq goq2 = this.iO(agz2.oP());
                assert (goq2 != null);
                assert (goq2.eeX != null);
                if (goq2 == null) {
                    dkh.c(5, "SFBoardManager", "taskCompleted() Creation Of Clan Forum Failed. Clan Data are NULL.");
                    goq2 = new goq();
                } else if (goq2.eeX == null) {
                    dkh.c(5, "SFBoardManager", "taskCompleted() Creation Of Clan Forum Failed. Forum IDS are NULL.");
                }
                jay2.eeX = goq2.eeX;
                this.MessageDelegator.w(jay2);
                break;
            }
            case 5: {
                break;
            }
            case 6: {
                break;
            }
            case 3: {
                break;
            }
        }
    }

    int a(ebf ebf2, String string, String string2) {
        int n2 = this.fXP++;
        this.fXO.put(n2, ebf2);
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), bvd.cUx);
        bck2.dw(string);
        bck2.setContext(n2);
        bck2.dx(string2);
        this.MessageDelegator.b(bck2);
        return n2;
    }

    public int aNy() {
        return this.fXM;
    }
}

