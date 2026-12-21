// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class mz
extends esw
implements lct {
    private boolean vJ = true;
    private ljp[] wR = new ljp[7];
    private ljp[] wS = new ljp[2];
    private double wT;
    private double wU;
    private boolean First;
    private String wV = "audio/track1.mp3";
    private SFGUID wW;

    @Override
    public void initialize() {
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.vJ) {
            this.jS();
            this.vJ = false;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
    }

    private void jR() {
        int n2;
        System.out.println("\n---------------\nSF-Debug: Inserting 2daudio!\n-----------------\n");
        String string = null;
        ljp ljp2 = null;
        for (n2 = 0; n2 < 7; ++n2) {
            string = "2DAudioA" + n2 + ".xml";
            ljp2 = new ljp();
            ljp2.setActive(true);
            ljp2.setGUID(this.MessageDelegator.bk(this.GUID));
            ljp2.ce(string);
            this.wR[n2] = ljp2;
            this.MessageDelegator.a(ljp2);
            aci aci2 = (aci)this.MessageDelegator.eh(8);
            aci2.c(this.wR[n2].getGUID());
            aci2.bt(string);
            this.MessageDelegator.a(aci2);
            dkh.print(" <><> Created AudioResource for Audio GUID[" + this.wR[n2] + ", ResourceFile=" + string);
        }
        for (n2 = 1; n2 < 3; ++n2) {
            string = "2DAudioB" + n2 + ".xml";
            ljp2 = new ljp();
            ljp2.setActive(true);
            ljp2.setGUID(this.MessageDelegator.bk(this.GUID));
            ljp2.ce(string);
            this.wS[n2 - 1] = ljp2;
            this.MessageDelegator.a(ljp2);
        }
    }

    private void aW(int n2) {
        dkh.c(0, this.getClass().getName(), "playAudio() : Play ambien audio");
        aec aec2 = (aec)this.MessageDelegator.ef(1281);
        aec2.dn(1);
        aec2.aJ(false);
        aec2.gH(this.wR[n2].getGUID());
        this.MessageDelegator.a(aec2);
        this.wR[n2].play();
    }

    private void T(SFGUID sFGUID) {
        dkh.c(0, this.getClass().getName(), "playAudio() : Play ambien audio");
        aec aec2 = (aec)this.MessageDelegator.ef(1281);
        aec2.i(this.GUID);
        aec2.dn(1);
        aec2.aJ(false);
        aec2.gH(sFGUID);
        this.MessageDelegator.a(aec2);
    }

    private void aX(int n2) {
        this.wS[n2].play();
    }

    private void jS() {
        this.wW = this.MessageDelegator.DT();
        dkh.c(0, this.getClass().getName(), "playMP3() : playing: " + this.wV);
        ifu ifu2 = (ifu)this.MessageDelegator.ef(1282);
        ifu2.i(this.GUID);
        ifu2.gH(this.wW);
        ifu2.iOs = 1;
        ifu2.ResourceName = this.wV;
        this.MessageDelegator.a(ifu2);
    }
}

