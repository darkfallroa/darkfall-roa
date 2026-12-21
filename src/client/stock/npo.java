// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class npo
extends npm
implements not {
    public static final npo bvfp;
    private final List bvfq;
    private final List bvfr;
    static final /* synthetic */ boolean bvfs;

    private npo() {
        super(bvfp, null);
        this.bvfq = null;
        this.bvfr = null;
    }

    public npo(Class clazz, nou nou2) {
        super(bvfp, clazz);
        if (!bvfs && clazz.isArray()) {
            throw new AssertionError();
        }
        this.bvfq = npo.aab(clazz, nou2);
        List list = noa.afn(this.bvfq);
        this.bvfr = Collections.unmodifiableList(list);
    }

    public npn acr(Object object) {
        if (!bvfs && this.bvfn == null) {
            throw new AssertionError();
        }
        if (!bvfs && object == null) {
            throw new AssertionError();
        }
        if (!bvfs && !this.bvfn.isInstance(object)) {
            throw new AssertionError();
        }
        return new npn(this, object);
    }

    @Override
    public now acn(Object object) {
        return this.acr(object);
    }

    @Override
    public Class sqo() {
        return this.bvfn;
    }

    @Override
    protected List acq(Object object) {
        if (!bvfs && object == null) {
            throw new AssertionError();
        }
        if (!bvfs && !this.bvfn.isInstance(object)) {
            throw new AssertionError();
        }
        ArrayList<now> arrayList = new ArrayList<now>(this.bvfq.size());
        for (npp npp2 : this.bvfq) {
            now now2;
            if (npp2.bveo instanceof npo) {
                var7_7 = npp2.bvft.isAccessible();
                if (!var7_7) {
                    npp2.bvft.setAccessible(true);
                }
                try {
                    var6_6 = npp2.bvft.get(object);
                }
                catch (Exception exception) {
                    if (!bvfs) {
                        throw new AssertionError((Object)exception);
                    }
                    var6_6 = null;
                }
                if (!var7_7) {
                    npp2.bvft.setAccessible(false);
                }
                var8_8 = (npo)npp2.bveo;
                now2 = var6_6 == null ? null : ((npm)var8_8).aco(var6_6);
            } else if (npp2.bveo instanceof npt) {
                var7_7 = npp2.bvft.isAccessible();
                if (!var7_7) {
                    npp2.bvft.setAccessible(true);
                }
                try {
                    var6_6 = npp2.bvft.get(object);
                }
                catch (Exception exception) {
                    if (!bvfs) {
                        throw new AssertionError((Object)exception);
                    }
                    var6_6 = null;
                }
                if (!var7_7) {
                    npp2.bvft.setAccessible(false);
                }
                var8_8 = (npt)npp2.bveo;
                now2 = var6_6 == null ? null : ((npt)var8_8).acs(var6_6);
            } else if (npp2.bveo instanceof not) {
                var6_6 = (not)((Object)npp2.bveo);
                now2 = var6_6.acn(object);
            } else {
                now2 = npp2.bveo.sqp();
            }
            arrayList.add(now2);
        }
        return arrayList;
    }

    @Override
    protected Object srv() {
        if (!bvfs && this.bvfn == null) {
            throw new AssertionError();
        }
        try {
            return this.bvfn.newInstance();
        }
        catch (Exception exception) {
            if (!bvfs) {
                throw new AssertionError();
            }
            return null;
        }
    }

    @Override
    protected final npl acp(Object object) {
        if (!bvfs && this.bvfn == null) {
            throw new AssertionError();
        }
        return new npn(this, object);
    }

    @Override
    protected List srg() {
        return this.bvfr;
    }

    private static final List aab(Class clazz, nou nou2) {
        ArrayList<npp> arrayList = new ArrayList<npp>();
        while (clazz != null) {
            for (Field field : clazz.getDeclaredFields()) {
                if (Modifier.isStatic(field.getModifiers())) continue;
                nov nov2 = npo.aaa(field, nou2);
                arrayList.add(new npp(nov2, field));
            }
            clazz = clazz.getSuperclass();
        }
        return arrayList;
    }

    public static nov aaa(Field field, nou nou2) {
        Class<?> clazz = field.getType();
        if (clazz == Boolean.TYPE) {
            return new nqb(field);
        }
        if (clazz == Double.TYPE) {
            return new nqj(field);
        }
        if (clazz == Float.TYPE) {
            return new nqz(field);
        }
        if (clazz == Integer.TYPE) {
            return new nrh(field);
        }
        if (clazz == Long.TYPE) {
            return new nrp(field);
        }
        if (clazz == String.class) {
            return new nsa(field);
        }
        if (Enum.class.isAssignableFrom(clazz)) {
            return new nqr(field);
        }
        return npm.aaa(clazz, nou2);
    }

    @Override
    protected String mcv() {
        return this.bvfn.getSimpleName();
    }

    static {
        bvfs = !npn.class.desiredAssertionStatus();
        bvfp = new npo();
    }
}

