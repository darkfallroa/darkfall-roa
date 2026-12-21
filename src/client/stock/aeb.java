// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class aeb
extends cgf
implements cgj {
    private boolean aih = true;
    private duv[] aut = new duv[7];
    private duv[] auu = new duv[2];
    private double auv;
    private double auw;
    private boolean First;
    private String auy = "audio/track1.mp3";
    private SFGUID auz;

    @Override
    public void initialize() {
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.aih) {
            this.ahr();
            this.aih = false;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
    }

    private void ahq() {
        int n;
        System.out.println("\n---------------\nSF-Debug: Inserting 2daudio!\n-----------------\n");
        String string = null;
        duv duv2 = null;
        for (n = 0; n < 7; ++n) {
            string = "2DAudioA" + n + ".xml";
            duv2 = new duv();
            duv2.setActive(true);
            duv2.setGUID(this.MessageDelegator.azx(this.GUID));
            duv2.asa(string);
            this.aut[n] = duv2;
            this.MessageDelegator.aaa(duv2);
            mpt mpt2 = (mpt)this.MessageDelegator.aag(8);
            mpt2.ahm(this.aut[n].getGUID());
            mpt2.bmk(string);
            this.MessageDelegator.aaa(mpt2);
            nhv.brk(" <><> Created AudioResource for Audio GUID[" + String.valueOf(this.aut[n]) + ", ResourceFile=" + string);
        }
        for (n = 1; n < 3; ++n) {
            string = "2DAudioB" + n + ".xml";
            duv2 = new duv();
            duv2.setActive(true);
            duv2.setGUID(this.MessageDelegator.azx(this.GUID));
            duv2.asa(string);
            this.auu[n - 1] = duv2;
            this.MessageDelegator.aaa(duv2);
        }
    }

    private void ace(int n) {
        nhv.aav(0, this.getClass().getName(), "playAudio() : Play ambien audio");
        mgq mgq2 = (mgq)this.MessageDelegator.aae(1281);
        mgq2.dow(1);
        mgq2.axr(false);
        mgq2.bme(this.aut[n].getGUID());
        this.MessageDelegator.aaa(mgq2);
        this.aut[n].play();
    }

    private void aas(SFGUID sFGUID) {
        nhv.aav(0, this.getClass().getName(), "playAudio() : Play ambien audio");
        mgq mgq2 = (mgq)this.MessageDelegator.aae(1281);
        mgq2.blu(this.GUID);
        mgq2.dow(1);
        mgq2.axr(false);
        mgq2.bme(sFGUID);
        this.MessageDelegator.aaa(mgq2);
    }

    private void acf(int n) {
        this.auu[n].play();
    }

    private void ahr() {
        this.auz = this.MessageDelegator.kbu();
        nhv.aav(0, this.getClass().getName(), "playMP3() : playing: " + this.auy);
        mgv mgv2 = (mgv)this.MessageDelegator.aae(1282);
        mgv2.blu(this.GUID);
        mgv2.bme(this.auz);
        mgv2.bkku = 1;
        mgv2.ResourceName = this.auy;
        this.MessageDelegator.aaa(mgv2);
    }
}

