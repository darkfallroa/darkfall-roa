// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;

public final class sfi {
    final kbr axfa;
    private final lfp cveu;
    private final SFComponentText cvev;
    private final kwy cvew;
    private final kwy cvex;
    boolean Active;
    final ndk cvey = new sfj(this);

    public sfi(kbr kbr2, lfp lfp2, kwy kwy2) {
        this(kbr2, lfp2, null, kwy2);
    }

    public sfi(kbr kbr2, SFComponentText sFComponentText, kwy kwy2) {
        this(kbr2, null, sFComponentText, kwy2);
    }

    private sfi(kbr kbr2, lfp lfp2, SFComponentText sFComponentText, kwy kwy2) {
        this.axfa = kbr2;
        this.cveu = lfp2;
        this.cvev = sFComponentText;
        this.cvew = kwy2;
        this.cvex = sfh.aah(kwy2);
    }

    public void setActive(boolean bl) {
        if (this.Active == bl) {
            return;
        }
        this.Active = bl;
        if (!bl) {
            this.aaa(this.cvew);
            this.abd(SFColorRGBA.COLORSHIFT_NEUTRAL);
            return;
        }
        this.aaa(this.cvex);
        this.abd(sfh.aab(this.axfa.axkj));
        this.axfa.axkj.aag(this.cvey);
    }

    private void aaa(kwy kwy2) {
        if (this.cveu != null) {
            this.cveu.aad(kwy2);
        } else {
            this.cvev.aab(kwy2);
        }
    }

    void abd(SFColorRGBA sFColorRGBA) {
        if (this.cveu != null) {
            this.cveu.acc(sFColorRGBA);
        } else {
            this.cvev.abw(sFColorRGBA);
        }
    }

    public boolean isActive() {
        return this.Active;
    }
}

