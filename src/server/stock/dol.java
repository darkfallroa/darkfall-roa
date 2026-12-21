// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public class dol
extends SFPersistence {
    private final SFPersistence exP;

    public dol(SFPersistence sFPersistence) {
        this.exP = sFPersistence;
    }

    @Override
    protected Object onPersistObject(String string, Object object, Class clazz) {
        try {
            return this.exP.onPersistObject(string, object, clazz);
        }
        catch (Throwable throwable) {
            Out.a(throwable);
            return null;
        }
    }

    @Override
    protected SFPersistence onNewScope(String string) {
        try {
            return this.exP.onNewScope(string);
        }
        catch (Throwable throwable) {
            Out.a(throwable);
            return this;
        }
    }

    @Override
    protected boolean onIsReading() {
        return this.exP.onIsReading();
    }
}

