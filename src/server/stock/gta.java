// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.hid.gui.event.SFGUIEventType;
import spenefett.util.SFGUID;

public class gta
extends iqk {
    public final String Name;
    private int hFm = 0;
    private int bE = 0;
    private byte[] hFn = null;
    private int hFo = 0;
    private int hFp = 0;
    private int hFq = 0;
    private int hFr = 0;
    public static final int hFs = 0;
    public static final int hFt = 1;
    public static final int hFu = 2;
    int State = 0;

    void b(imi imi2) {
        if (imi2.cW == 0) {
            this.hFm = imi2.iWm;
            this.bE = imi2.iWn;
            this.hFo = imi2.hFo;
            this.hFq = imi2.hFq;
            this.hFp = imi2.hFp;
            this.hFr = imi2.hFr;
            this.hFn = imi2.iWo;
            this.State = 1;
        } else {
            this.State = 2;
        }
        if (this.a(SFGUIEventType.EVENT_TEXTURE_LOADED)) {
            lbs lbs2 = new lbs(this, this.State == 1);
            this.b(lbs2);
        }
    }

    gta(SFGUID sFGUID, String string) {
        super(sFGUID);
        this.Name = string;
    }

    public int getState() {
        return this.State;
    }

    public final int getWidth() {
        return this.hFm;
    }

    public final int getHeight() {
        return this.bE;
    }

    public final int bjn() {
        return this.hFo;
    }

    public final int bjo() {
        return this.hFp;
    }

    public final int bjp() {
        return this.hFq;
    }

    public final int bjq() {
        return this.hFr;
    }

    public final boolean bl(int n2, int n3) {
        if (this.hFn == null) {
            return false;
        }
        int n4 = (this.hFm + 7) / 8;
        if (n4 * this.bE != this.hFn.length) {
            assert (false);
            return false;
        }
        if (n2 < 0 || n2 >= this.hFm || n3 < 0 || n3 >= this.bE) {
            return false;
        }
        int n5 = n3 * n4 + n2 / 8;
        int n6 = n2 % 8;
        return (this.hFn[n5] & 1 << n6) != 0;
    }
}

