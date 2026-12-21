// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.hid.gui.event.SFGUIEventType;
import spenefett.util.SFGUID;

public class lki
extends lkf {
    public final String bclf;
    private int tog = 0;
    private int toh = 0;
    private byte[] bclg = null;
    private int bclh = 0;
    private int bcli = 0;
    private int bclj = 0;
    private int bclk = 0;
    public static final int bcll = 0;
    public static final int bclm = 1;
    public static final int bcln = 2;
    int State = 0;

    void aab(mqt mqt2) {
        if (mqt2.agn == 0) {
            this.tog = mqt2.bmyq;
            this.toh = mqt2.bmyr;
            this.bclh = mqt2.bclh;
            this.bclj = mqt2.bclj;
            this.bcli = mqt2.bcli;
            this.bclk = mqt2.bclk;
            this.bclg = mqt2.bmys;
            this.State = 1;
        } else {
            this.State = 2;
        }
        if (this.aaa(SFGUIEventType.EVENT_TEXTURE_LOADED)) {
            lkc lkc2 = new lkc(this, this.State == 1);
            this.aaa(lkc2);
        }
    }

    lki(SFGUID sFGUID, String string) {
        super(sFGUID);
        this.bclf = string;
    }

    public int hcv() {
        return this.State;
    }

    public final int qee() {
        return this.tog;
    }

    public final int qef() {
        return this.toh;
    }

    public final int qeg() {
        return this.bclh;
    }

    public final int qeh() {
        return this.bcli;
    }

    public final int qei() {
        return this.bclj;
    }

    public final int qej() {
        return this.bclk;
    }

    public final boolean aiy(int n, int n2) {
        if (this.bclg == null) {
            return false;
        }
        int n3 = (this.tog + 7) / 8;
        if (n3 * this.toh != this.bclg.length) {
            assert (false);
            return false;
        }
        if (n < 0 || n >= this.tog || n2 < 0 || n2 >= this.toh) {
            return false;
        }
        int n4 = n2 * n3 + n / 8;
        int n5 = n % 8;
        return (this.bclg[n4] & 1 << n5) != 0;
    }
}

