// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dxm
extends iqn {
    private int bt = 0;

    public int getFunctionType() {
        return this.bt;
    }

    public void pA(int n2) {
        this.bt = n2;
    }

    public String getFunctionName() {
        return hsj.bvH().getName(this.bt);
    }

    @Override
    public String toString() {
        return "SFSpecialFunction:" + super.toString() + " FunctionType=" + this.bt + " FunctionName='" + this.getFunctionName() + "'";
    }

    @Override
    protected void a(iqn iqn2) {
        super.a(iqn2);
        dxm dxm2 = (dxm)iqn2;
        dxm2.pA(this.bt);
    }
}

