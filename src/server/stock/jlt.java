// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jlt
extends hyr {
    public final int jKg;
    final /* synthetic */ fui iGa;

    public jlt(fui fui2, int n2) {
        this.iGa = fui2;
        super(fui2, n2);
        this.jKg = this.Fx(this.aGI);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(" LinkedEventType='");
        stringBuilder.append(this.iGa.dQ(this.jKg));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    private int Fx(int n2) {
        switch (n2) {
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

