// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class ko
extends lzu {
    private boolean qH = false;
    private boolean qI = false;

    public ko(int n2) {
        super(n2);
    }

    public void E(boolean bl2) {
        this.qH = bl2;
    }

    @Override
    public boolean gX() {
        return this.qI;
    }

    public void F(boolean bl2) {
        this.qI = bl2;
    }

    @Override
    public String av(int n2) {
        switch (n2) {
            case 3: {
                return "NotifyObjectsWhenCreated";
            }
        }
        return super.av(n2);
    }

    @Override
    protected enm h(int n2, int n3) {
        switch (n2) {
            case 3: {
                hkz hkz2 = new hkz();
                hkz2.tj = n2;
                hkz2.dYy = this.qH;
                return hkz2;
            }
        }
        return super.h(n2, n3);
    }
}

