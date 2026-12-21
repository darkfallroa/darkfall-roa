// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public class nib
extends SFPersistence {
    private final SFPersistence btjp;

    public nib(SFPersistence sFPersistence) {
        this.btjp = sFPersistence;
    }

    @Override
    public Object onPersistObject(String string, Object object, Class clazz) {
        try {
            return this.btjp.onPersistObject(string, object, clazz);
        }
        catch (Throwable throwable) {
            Out.aac(throwable);
            return null;
        }
    }

    @Override
    public SFPersistence onNewScope(String string) {
        try {
            return this.btjp.onNewScope(string);
        }
        catch (Throwable throwable) {
            Out.aac(throwable);
            return this;
        }
    }

    @Override
    public boolean onIsReading() {
        return this.btjp.onIsReading();
    }
}

