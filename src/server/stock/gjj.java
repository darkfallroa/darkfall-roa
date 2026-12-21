// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class gjj
extends gxg {
    public final Field tE;

    public gjj(chz chz2, Field field) {
        super(chz2, field.getName());
        this.tE = field;
    }

    @Override
    public String toString() {
        return super.toString() + "@" + this.tE.getDeclaringClass().getName();
    }
}

