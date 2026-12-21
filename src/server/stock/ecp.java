// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFDirection1D;

public class ecp {
    protected static xr bK = xr.Xf;
    private final bpb btV;
    private final String[] fcl;
    private boolean Initialized;
    private String btZ = "";
    private int feH = 0;
    private boolean bua;
    private int feI;
    private final hcz dZ = new kkt(this);
    private final hcz btW = new kko(this);
    private final hcz feJ = new kkp(this);
    private final kii feK = new kkx(this);
    private final kii feL = new kky(this);
    private final kii Wd = new kku(this);
    private final kii btX = new kkw(this);

    public ecp(bpb bpb2, String[] stringArray) {
        this.btV = bpb2;
        this.fcl = stringArray;
        this.Initialized = true;
        this.d(true);
    }

    private void b(SFDirection1D sFDirection1D) {
        assert (sFDirection1D == SFDirection1D.FORWARD || sFDirection1D == SFDirection1D.BACKWARD);
        int n2 = Math.min(this.feH, this.btZ.length());
        String string = this.btZ.substring(0, n2).toLowerCase();
        int n3 = this.feI + sFDirection1D.SignValue;
        while (true) {
            if (n3 > this.fcl.length) {
                n3 = 0;
            } else if (n3 < 0) {
                n3 = this.fcl.length;
            }
            if (n3 == this.feI) {
                return;
            }
            if (n3 == this.fcl.length) {
                this.feI = n3;
                this.hL(this.btZ);
                break;
            }
            if (this.fcl[n3].toLowerCase().startsWith(string)) {
                this.feI = n3;
                this.hL(this.fcl[n3] + " ");
                break;
            }
            n3 += sFDirection1D.SignValue;
        }
    }

    private void hL(String string) {
        this.bua = true;
        this.btV.Uy().iJ(string);
        this.btV.Uy().setCaretPosition(string.length());
        this.bua = false;
    }

    private void HL() {
        this.btZ = "";
        this.feH = 0;
        this.feI = 0;
    }

    private void d(boolean bl2) {
        this.btV.aFO().a(bl2, this.dZ);
        this.btV.Uy().aLZ().a(bl2, this.btW);
        this.btV.Uy().aLY().a(bl2, this.feJ);
        this.btV.a(bl2, this.feK, 9, SFKeyModifier.SetOfNone);
        this.btV.a(bl2, this.feL, 9, SFKeyModifier.SetOfShift);
        this.btV.a(bl2, this.Wd, 27, SFKeyModifier.SetOfNone);
        this.btV.a(bl2, this.btX, 13, SFKeyModifier.SetOfNone);
    }

    static /* synthetic */ boolean a(ecp ecp2) {
        return ecp2.Initialized;
    }

    static /* synthetic */ void a(ecp ecp2, boolean bl2) {
        ecp2.d(bl2);
    }

    static /* synthetic */ boolean b(ecp ecp2, boolean bl2) {
        ecp2.Initialized = bl2;
        return ecp2.Initialized;
    }

    static /* synthetic */ boolean b(ecp ecp2) {
        return ecp2.bua;
    }

    static /* synthetic */ String a(ecp ecp2, String string) {
        ecp2.btZ = string;
        return ecp2.btZ;
    }

    static /* synthetic */ bpb c(ecp ecp2) {
        return ecp2.btV;
    }

    static /* synthetic */ int a(ecp ecp2, int n2) {
        ecp2.feH = n2;
        return ecp2.feH;
    }

    static /* synthetic */ void a(ecp ecp2, SFDirection1D sFDirection1D) {
        ecp2.b(sFDirection1D);
    }

    static /* synthetic */ String d(ecp ecp2) {
        return ecp2.btZ;
    }

    static /* synthetic */ void b(ecp ecp2, String string) {
        ecp2.hL(string);
    }

    static /* synthetic */ void e(ecp ecp2) {
        ecp2.HL();
    }
}

