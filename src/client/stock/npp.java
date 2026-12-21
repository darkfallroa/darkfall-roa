// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class npp
extends noz {
    public final Field bvft;

    public npp(nov nov2, Field field) {
        super(nov2, field.getName());
        this.bvft = field;
    }

    @Override
    public String toString() {
        return super.toString() + "@" + this.bvft.getDeclaringClass().getName();
    }
}

