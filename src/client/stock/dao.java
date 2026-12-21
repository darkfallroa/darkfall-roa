// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;

public abstract class dao {
    public static final int tcn = 0;
    public static final int tco = 1;
    public static final int tcp = 2;
    public static final int tcq = 3;
    private int jrv;
    private String Name;
    private boolean tcr;
    private Object kug;
    private Class tcs;
    private nlg arz;
    public final SFPlayerAccessLevelType tct;

    public dao(SFPlayerAccessLevelType sFPlayerAccessLevelType, int n, String string, boolean bl, Object object, Class clazz, nlg nlg2) {
        assert (object == null || object.getClass() == clazz);
        this.jrv = n;
        this.Name = string;
        this.tcr = bl;
        this.kug = object;
        this.tcs = clazz;
        this.arz = nlg2;
        this.tct = sFPlayerAccessLevelType;
    }

    public final int hzk() {
        return this.jrv;
    }

    public final String hzl() {
        return this.Name;
    }

    public final nlg hzm() {
        return this.arz;
    }

    public final boolean hzn() {
        return this.tcr;
    }

    public final Class hzo() {
        return this.tcs;
    }

    public final Object hzp() {
        if (this.kug == null) {
            return null;
        }
        return this.aap(this.kug);
    }

    public final int aao(Object object) {
        return this.aaq(object);
    }

    public final String bmr(int n) {
        return this.bms(n);
    }

    public final Object apo(String string) {
        Object object = this.app(string);
        assert (object == null || object.getClass() == this.tcs);
        return object;
    }

    public final asq hzq() {
        return this.hzv();
    }

    public final Object aap(Object object) {
        assert (object == null || object.getClass() == this.tcs);
        if (object == null) {
            return null;
        }
        Object object2 = this.aas(object);
        assert (this.tcs.isInstance(object2));
        return object2;
    }

    public final boolean hzr() {
        return this.hzw();
    }

    public final Object aac(Object object, Object object2) {
        assert (this.hzr());
        assert (object == null || object.getClass() == this.tcs);
        assert (object2 == null || object2.getClass() == this.tcs);
        if (object == null && object2 == null) {
            return null;
        }
        Object object3 = object == null ? this.aas(object2) : (object2 == null ? this.aas(object) : this.aad(object, object2));
        assert (object3.getClass() == this.tcs);
        return object3;
    }

    public final boolean hzs() {
        return this.hzx();
    }

    public final Object aab(Object object, Object object2, float f) {
        assert (this.hzs());
        assert (object == null || object.getClass() == this.tcs);
        assert (object2 == null || object2.getClass() == this.tcs);
        if (object == null && object2 == null) {
            return null;
        }
        if (object == null) {
            return object2;
        }
        if (object2 == null) {
            return object;
        }
        Object object3 = this.aac(object, object2, f);
        assert (object3.getClass() == this.tcs);
        return object3;
    }

    public final boolean hzt() {
        return this.hzy();
    }

    public final Object aaa(Object[] objectArray, float[] fArray) {
        assert (this.hzt());
        assert (this.aaa(objectArray, this.tcs));
        assert (objectArray.length == fArray.length);
        assert (objectArray.length == 3 || objectArray.length == 4);
        for (int i = 0; i < objectArray.length; ++i) {
            if (objectArray[i] != null) continue;
            return null;
        }
        Object object = this.aab(objectArray, fArray);
        assert (object == null || object.getClass() == this.tcs);
        return object;
    }

    public final boolean hzu() {
        return this.hzz();
    }

    public final Object ahd(Object[] objectArray) {
        assert (this.hzu());
        assert (this.aaa(objectArray, this.tcs));
        assert (objectArray.length == 3 || objectArray.length == 4);
        Object object = this.ahe(objectArray);
        assert (object.getClass() == this.tcs);
        return object;
    }

    protected int aaq(Object object) {
        if (object == null) {
            if (!this.tcr) {
                return 1;
            }
        } else if (!this.tcs.isInstance(object)) {
            return 2;
        }
        return 0;
    }

    protected String bms(int n) {
        switch (n) {
            case 0: {
                return "VALIDITY_OK";
            }
            case 2: {
                return "VALIDITY_WRONG_CLASS";
            }
        }
        assert (false) : n;
        return "VALIDITY_UNKNOWN";
    }

    protected abstract Object app(String var1);

    public abstract nlg aar(Object var1);

    protected abstract asq hzv();

    protected abstract Object aas(Object var1);

    protected boolean hzw() {
        return false;
    }

    protected Object aad(Object object, Object object2) {
        assert (false);
        return null;
    }

    protected boolean hzx() {
        return false;
    }

    protected Object aac(Object object, Object object2, float f) {
        assert (false);
        return null;
    }

    protected boolean hzy() {
        return false;
    }

    protected Object aab(Object[] objectArray, float[] fArray) {
        assert (false);
        return null;
    }

    protected boolean hzz() {
        return false;
    }

    protected Object ahe(Object[] objectArray) {
        assert (false);
        return null;
    }

    private boolean aaa(Object[] objectArray, Class clazz) {
        for (int i = 0; i < objectArray.length; ++i) {
            if (objectArray[i] == null || objectArray[i].getClass() == clazz) continue;
            return false;
        }
        return true;
    }
}

