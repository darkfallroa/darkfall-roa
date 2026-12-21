// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class cin
extends cgf
implements cgj {
    private static cin piw;
    private cim pix = null;
    private final nfo piy = new nfo();
    private final nfr piz = new nfr();

    public static cin fzf() {
        return piw;
    }

    public nfo fzg() {
        return this.piy;
    }

    public nfr fzh() {
        return this.piz;
    }

    public cim fzi() {
        return this.pix;
    }

    public cin() {
        piw = this;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 27394: {
                this.aaa((gju)sFMessageBase);
                break;
            }
            case 27396: {
                this.aaa((gjy)sFMessageBase);
            }
        }
    }

    private void aaa(gju gju2) {
        if (gju2 == null) {
            return;
        }
        this.pix = new cim(gju2.pil, gju2.pim, gju2.pin, gju2.pio, gju2.pip, gju2.piq, gju2.pir, gju2.pis, gju2.pit, gju2.piu, gju2.Enabled);
        this.piy.say();
    }

    private void aaa(gjy gjy2) {
        if (gjy2 == null) {
            return;
        }
        this.piz.abt(new cil(-1, gjy2.agn));
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
    }
}

