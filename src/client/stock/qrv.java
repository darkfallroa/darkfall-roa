// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public final class qrv {
    private static final SFColorRGBA[] chip = new SFColorRGBA[]{null, new SFColorRGBA(189, 203, 41, 255), new SFColorRGBA(219, 32, 33, 255), new SFColorRGBA(24, 73, 146, 255), new SFColorRGBA(66, 219, 107, 255), new SFColorRGBA(220, 138, 22, 255), new SFColorRGBA(165, 9, 231, 255), new SFColorRGBA(74, 120, 197, 255), new SFColorRGBA(87, 153, 163, 255), new SFColorRGBA(23, 76, 83, 255), new SFColorRGBA(101, 65, 57, 255)};

    private qrv() {
    }

    public static SFColorRGBA ekg(int n) {
        if (n <= 0 || n >= chip.length) {
            return null;
        }
        return chip[n];
    }

    public static int vhr() {
        return chip.length - 1;
    }
}

