// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ckr {
    public static final int ptg = 1;
    public static final int pth = 2;
    public final int pti;

    public ckr(int n) {
        this.pti = n;
    }

    public String toString() {
        switch (this.pti) {
            case 1: {
                return "Position";
            }
            case 2: {
                return "Rotation";
            }
        }
        return "" + this.pti;
    }
}

