// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;

public class itb
extends fcz {
    public final Object jC;

    public itb(ino ino2, Object object) {
        super(ino2);
        this.jC = object;
    }

    public itb(itb itb2) {
        this(itb2.bIQ(), itb2.jC);
    }

    public final ino bIQ() {
        return (ino)this.bLE();
    }

    @Override
    protected final String any() {
        String string;
        Field field = this.bIQ().tE;
        boolean bl2 = field.isAccessible();
        if (!bl2) {
            field.setAccessible(true);
        }
        try {
            string = (String)field.get(this.jC);
        }
        catch (Exception exception) {
            assert (false);
            string = null;
        }
        if (!bl2) {
            field.setAccessible(false);
        }
        return string;
    }

    @Override
    protected final void gn(String string) {
        boolean bl2;
        Field field;
        block4: {
            field = this.bIQ().tE;
            bl2 = field.isAccessible();
            if (!bl2) {
                field.setAccessible(true);
            }
            try {
                field.set(this.jC, string);
            }
            catch (Exception exception) {
                if (s) break block4;
                throw new AssertionError();
            }
        }
        if (!bl2) {
            field.setAccessible(false);
        }
    }
}

