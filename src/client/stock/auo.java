// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class auo
extends awc {
    private boolean gqp = false;
    private boolean gqq = false;

    public auo(int n) {
        super(n);
    }

    public void aex(boolean bl) {
        this.gqp = bl;
    }

    @Override
    public boolean cam() {
        return this.gqq;
    }

    public void aey(boolean bl) {
        this.gqq = bl;
    }

    @Override
    public String ald(int n) {
        switch (n) {
            case 3: {
                return "NotifyObjectsWhenCreated";
            }
        }
        return super.ald(n);
    }

    @Override
    protected asq abi(int n, int n2) {
        switch (n) {
            case 3: {
                asf asf2 = new asf();
                asf2.dhv = n;
                asf2.cxf = this.gqp;
                return asf2;
            }
        }
        return super.abi(n, n2);
    }
}

