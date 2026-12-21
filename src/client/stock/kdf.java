// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFDirection1D;

public class kdf {
    protected static hhq akvo = hhq.akxy;
    final let axrj;
    private final String[] axrk;
    boolean Initialized;
    String axrl = "";
    int axrm = 0;
    boolean axrn;
    private int axro;
    private final ndk axrp = new kdg(this);
    private final ndk axrq = new kdh(this);
    private final ndk axrr = new kdi(this);
    private final ndn axrs = new kdj(this);
    private final ndn axrt = new kdk(this);
    private final ndn axru = new kdl(this);
    private final ndn axrv = new kdm(this);

    public kdf(let let2, String[] stringArray) {
        this.axrj = let2;
        this.axrk = stringArray;
        this.Initialized = true;
        this.bal(true);
    }

    void aaa(SFDirection1D sFDirection1D) {
        assert (sFDirection1D == SFDirection1D.FORWARD || sFDirection1D == SFDirection1D.BACKWARD);
        int n = Math.min(this.axrm, this.axrl.length());
        String string = this.axrl.substring(0, n).toLowerCase();
        int n2 = this.axro + sFDirection1D.SignValue;
        while (true) {
            if (n2 > this.axrk.length) {
                n2 = 0;
            } else if (n2 < 0) {
                n2 = this.axrk.length;
            }
            if (n2 == this.axro) {
                return;
            }
            if (n2 == this.axrk.length) {
                this.axro = n2;
                this.bcu(this.axrl);
                break;
            }
            if (this.axrk[n2].toLowerCase().startsWith(string)) {
                this.axro = n2;
                this.bcu(this.axrk[n2] + " ");
                break;
            }
            n2 += sFDirection1D.SignValue;
        }
    }

    void bcu(String string) {
        this.axrn = true;
        this.axrj.pvj().bao(string);
        this.axrj.pvj().cyj(string.length());
        this.axrn = false;
    }

    void pcn() {
        this.axrl = "";
        this.axrm = 0;
        this.axro = 0;
    }

    void bal(boolean bl) {
        this.axrj.oux().aaa(bl, this.axrp);
        this.axrj.pvj().mvk().aaa(bl, this.axrq);
        this.axrj.pvj().mvj().aaa(bl, this.axrr);
        this.axrj.aaa(bl, this.axrs, 9, SFKeyModifier.SetOfNone);
        this.axrj.aaa(bl, this.axrt, 9, SFKeyModifier.SetOfShift);
        this.axrj.aaa(bl, this.axru, 27, SFKeyModifier.SetOfNone);
        this.axrj.aaa(bl, this.axrv, 13, SFKeyModifier.SetOfNone);
    }
}

