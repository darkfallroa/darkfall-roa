// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;

public class for
extends esw {
    public static final int gkg = 10;
    private Map gkh = kvs.cgz();
    private int jV = 1;

    public void a(aga aga2) {
        this.MessageDelegator.bv(aga2.getGUID());
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 17921: {
                this.a((gin)sFMessageBase);
                break;
            }
            case 18946: {
                this.a((kkk)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(kkk kkk2) {
        if (kkk2.bu == -1) {
            return;
        }
        if (kkk2.cHt == null) {
            return;
        }
        assert (kkk2.cHt.Type == 3);
        gin gin2 = (gin)this.gkh.remove(kkk2.bu);
        if (gin2 == null) {
            return;
        }
        this.a(kkk2.cHt, gin2);
    }

    private void a(gin gin2) {
        int n2 = this.jV++;
        this.gkh.put(n2, gin2);
        lck lck2 = (lck)this.MessageDelegator.a(18945, this.GUID, bvd.cWo);
        lck2.bu = n2;
        lck2.gYN = 3;
        this.MessageDelegator.w(lck2);
    }

    private void a(aer aer2, gin gin2) {
        assert (aer2 != null);
        assert (gin2 != null);
        jcc jcc2 = new jcc();
        jcc2.bv(this.MessageDelegator.yx().TotalTime);
        jcc2.dU(gin2.cC());
        jcc2.m(gin2.gQ);
        jcc2.kA(gin2.dCC);
        jcc2.setAlignment(gin2.kS);
        jcc2.dp(gin2.dCD);
        jcc2.dr(gin2.dCE);
        jcc2.bK(gin2.kV);
        jcc2.bL(gin2.kW);
        jcc2.ano = gin2.ano;
        hys hys2 = new hys(this, jcc2);
        hys2.setGUID(this.MessageDelegator.DT());
        hys2.Br(10);
        hys2.e(aer2);
        this.MessageDelegator.a(hys2);
        gwm gwm2 = (gwm)this.MessageDelegator.a(17922, this.getGUID(), gin2.cC());
        this.MessageDelegator.a(gin2, gwm2);
        gwm2.hLn = 0;
        gwm2.UY = hys2.getGUID();
        this.MessageDelegator.d(gwm2);
        dgs dgs2 = (dgs)this.MessageDelegator.a(17930, this.getGUID(), gin2.cC());
        dgs2.UY = hys2.getGUID();
        dgs2.eqJ = 10;
        dgs2.eqK = 1;
        this.MessageDelegator.w(dgs2);
    }
}

