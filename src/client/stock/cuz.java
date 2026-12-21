// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class cuz {
    private final cux rtt;
    private afx rtu = null;
    private SFGUID rtv = null;
    private int rtw = 0;

    public cuz(cux cux2) {
        this.rtt = cux2;
    }

    public void initialize() {
        this.rtu = this.rtt.gvx().adi(10400);
        if (this.rtu != null) {
            this.rtu.aet(0);
        }
    }

    public void axa(SFGUID sFGUID) {
        assert (sFGUID != null);
        if (this.rtu == null) {
            return;
        }
        assert (this.rtu.aop() >= 0) : this.rtu.aop();
        assert (this.rtu.aop() <= 4) : this.rtu.aop();
        assert (this.rtu.aop() == this.rtw);
        if (this.rtv != null && this.rtv.equals(sFGUID)) {
            if (this.rtw == 4) {
                this.han();
                return;
            }
            ++this.rtw;
            this.rtu.aet(this.rtw);
        } else {
            this.rtv = sFGUID;
            this.rtw = 1;
            this.rtu.aet(this.rtw);
        }
    }

    public void han() {
        if (this.rtv == null) {
            return;
        }
        if (this.rtu == null) {
            return;
        }
        this.rtv = null;
        this.rtw = 0;
        this.rtu.aet(this.rtw);
    }
}

