// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public final class rhu {
    public final SFGUID cmxl;
    public final long cmxm;

    public rhu(SFGUID sFGUID, long l) {
        this.cmxl = sFGUID;
        this.cmxm = l;
    }

    public static rhu aah(String string, long l) {
        SFGUID sFGUID = null;
        if (string != null && !string.trim().isEmpty()) {
            sFGUID = SFGUID.fromString(string.trim());
        }
        return new rhu(sFGUID, Math.max(0L, l));
    }

    public String wsu() {
        return this.cmxl != null ? this.cmxl.toString() : "";
    }
}

