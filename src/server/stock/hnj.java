// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFPoint;

public class hnj
extends fzj {
    private final clk KN;

    public hnj(bcs bcs2, String string, SFPoint sFPoint, clk clk2) {
        this(bcs2, string, sFPoint, clk2, clk2.hWb.kS());
    }

    private hnj(bcs bcs2, String string, SFPoint sFPoint, clk clk2, lzk lzk2) {
        super(bcs2, string, sFPoint, kcc.kbs, clk2, (aur)clk2.hWb, true, false, true, true);
        this.KN = clk2;
    }

    @Override
    protected void A() {
        super.A();
    }

    @Override
    protected void B() {
        super.B();
    }

    @Override
    protected void G() {
    }

    @Override
    protected boolean e(int n2, int n3) {
        if (n2 > this.getSize().W || n3 > this.getSize().H || n2 < 0 || n3 < 0) {
            return false;
        }
        if (this.hWb == null) {
            return false;
        }
        if (this.hWb.kS() == null) {
            return false;
        }
        if (this.getSize().W == 0 || this.getSize().H == 0) {
            return false;
        }
        return !this.hWb.l(n2 = (int)((float)n2 * (float)this.hWb.kS().ang.W / (float)this.getSize().W), n3 = (int)((float)n3 * (float)this.hWb.kS().ang.H / (float)this.getSize().H));
    }

    @Override
    protected void d(List list) {
        list.add(new az(this.cM().kEC, this.KN.aDl().h()));
        super.d(list);
    }
}

