// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class auz
extends auy {
    public final int gro;
    final /* synthetic */ auw grp;

    public auz(auw auw2, int n) {
        this.grp = auw2;
        super(auw2, n);
        this.gro = this.ame(this.grm);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(" LinkedEventType='");
        stringBuilder.append(this.grp.amb(this.gro));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    private int ame(int n) {
        switch (n) {
            case 2: {
                return 4;
            }
            case 512: {
                return 1024;
            }
            case 1024: {
                return 512;
            }
            case 2048: {
                return 4096;
            }
            case 4096: {
                return 2048;
            }
            case 8192: {
                return 16384;
            }
            case 16384: {
                return 8192;
            }
        }
        return -1;
    }
}

