// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;

public class fwc
extends fwj {
    public static final int aiir = 1;
    public static final int aiis = 2;
    public static final int aiit = 4;
    public static final int aiiu = 8;
    public static final int aiiv = 16;
    public static final int aiiw = 16;
    public static final int aiix = 32;
    public int rjq = 0;
    public boolean aigw = false;
    public SFGUID zbe = null;
    public SFGUID ahxo = null;
    public SFGUID[] aigu = null;
    public SFGUID zbf = null;
    public SFGUID aiip = null;
    private int ahrv = -1;

    fwc() {
        super(7970);
    }

    public SFChatConstants$ChatNotificationType cen() {
        if (this.ahrv < 0) {
            return null;
        }
        return SFChatConstants$ChatNotificationType.getValue(this.ahrv);
    }

    public void aak(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        this.ahrv = sFChatConstants$ChatNotificationType.ordinal();
    }

    public fwc lek() {
        fwc fwc2 = new fwc();
        fwc2.rjq = this.rjq;
        fwc2.ahxo = this.ahxo;
        fwc2.aigu = this.aigu;
        fwc2.aiip = this.aiip;
        fwc2.aigw = this.aigw;
        fwc2.zbf = this.zbf;
        fwc2.ahrv = this.ahrv;
        fwc2.bfa(this.ess());
        fwc2.aal(this.aej());
        fwc2.blt(this.hqo());
        return fwc2;
    }
}

