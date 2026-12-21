// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.List;

public final class kmx {
    public final boolean azal;
    public final String azam;
    public final List atye;

    private kmx(boolean bl, String string, List list) {
        this.azal = bl;
        this.azam = string;
        this.atye = list;
    }

    public static kmx bdj(String string) {
        return new kmx(false, string, Collections.emptyList());
    }

    public static kmx aen(List list) {
        return new kmx(true, null, list);
    }
}

