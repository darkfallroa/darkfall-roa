// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashSet;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class kcp
extends esw {
    private SFGUID kjo = null;
    private HashSet ezM = new HashSet();
    private final SFGUID dzd;
    private SFVector3 kjp = null;
    private float emK = 0.0f;
    private boolean kjq = false;
    private boolean kjr = false;
    private final hux ezN;

    public kcp(hux hux2, SFGUID sFGUID) {
        assert (hux2 != null);
        assert (sFGUID != null);
        this.ezN = hux2;
        this.dzd = sFGUID;
    }

    public void enable() {
        if (this.kjp == null) {
            this.kjr = true;
            if (!this.kjq) {
                this.bXc();
            }
            return;
        }
        this.abR();
    }

    public void disable() {
        this.kjr = false;
        this.abU();
    }

    public void ox(int n2) {
        assert (n2 > 0);
        this.ezM.add(n2);
    }

    public boolean oy(int n2) {
        return this.ezM.remove(n2);
    }

    public void asH() {
        this.ezM.clear();
    }

    @Override
    public void initialize() {
        super.initialize();
        this.bXc();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 5636: {
                this.a((apm)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 512: {
                this.a((fwe)sFResponseBase);
                break;
            }
            case 5386: {
                this.a((lpc)sFResponseBase);
                break;
            }
            case 532: {
                this.a((kqf)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.abU();
    }

    private void a(fwe fwe2) {
        assert (fwe2.ckF != null);
        if (fwe2.ckF == null) {
            return;
        }
        this.kjo = fwe2.ckF;
    }

    private void a(kqf kqf2) {
        if (kqf2.egv == null) {
            return;
        }
        if (kqf2.egv.length <= 0) {
            return;
        }
        for (int i2 = 0; i2 < kqf2.egv.length; ++i2) {
            if (!this.ezM.contains(kqf2.egv[i2])) continue;
            ggn ggn2 = (ggn)this.MessageDelegator.a(5635, this.getGUID(), kqf2.kGC[i2]);
            ggn2.aNN = 1;
            ggn2.j(kqf2.egv[i2]);
            this.MessageDelegator.w(ggn2);
        }
    }

    private void a(lpc lpc2) {
        this.kjq = false;
        if (lpc2.cW != 0) {
            if (this.kjr) {
                this.bXc();
            }
            return;
        }
        switch (lpc2.lqf) {
            case 2: 
            case 11: {
                assert (lpc2.jQK != null);
                assert (lpc2.jQK.length > 0);
                this.kjp = lpc2.jQK[0].Center;
                this.emK = lpc2.jQK[0].Radius;
                break;
            }
            case 12: {
                assert (false);
                this.kjp = lpc2.lqg.Center;
                this.emK = lpc2.lqg.eHI.getMaxMember();
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        if (this.kjr) {
            this.abR();
            this.kjr = false;
        }
    }

    private void a(apm apm2) {
        if (this.kjo == null) {
            return;
        }
        if (this.ezN == null) {
            return;
        }
        if (apm2.aau != null) {
            this.ezN.h(apm2.ac(), apm2.aau);
        }
    }

    private void bXc() {
        ado ado2 = (ado)this.MessageDelegator.ef(3354);
        ado2.aki = 1;
        ado2.bT = this.dzd;
        ado2.i(this.getGUID());
        this.MessageDelegator.a(ado2);
        this.kjq = true;
    }

    private void abR() {
        elo elo2 = (elo)this.MessageDelegator.ef(533);
        elo2.dzd = this.dzd;
        elo2.wA = 0;
        elo2.wF = false;
        elo2.wB = 0.01f;
        elo2.wC = this.emK;
        elo2.wH = this.kjp;
        elo2.wD = true;
        elo2.awP = false;
        elo2.jse = false;
        int[] nArray = new int[this.ezM.size()];
        int n2 = 0;
        for (Integer n3 : this.ezM) {
            nArray[n2] = n3;
            ++n2;
        }
        elo2.wI = nArray;
        elo2.V = false;
        elo2.ab = this.kjo = this.MessageDelegator.DT();
        elo2.ada = this.getGUID();
        this.MessageDelegator.a(elo2);
    }

    private void abU() {
        if (this.kjo == null) {
            return;
        }
        agc agc2 = (agc)this.MessageDelegator.ef(535);
        agc2.jse = false;
        agc2.awP = false;
        agc2.ada = this.getGUID();
        agc2.ab = this.kjo;
        this.MessageDelegator.a(agc2);
        this.MessageDelegator.gA(this.kjo);
        this.kjo = null;
    }
}

