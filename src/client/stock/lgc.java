// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lgc
extends lga {
    public lgc(Class clazz) {
        super((ndw[])clazz.getEnumConstants());
    }

    public lgc(ndw[] ndwArray) {
        super(ndwArray);
    }

    public String aaa(ndw ndw2, int n) {
        assert (n == 0);
        return ndw2.utterDisplayName();
    }
}

