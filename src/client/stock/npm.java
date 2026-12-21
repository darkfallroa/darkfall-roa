// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class npm
extends noy {
    public static final npm bvfm;
    public final Class bvfn;
    static final /* synthetic */ boolean bvfo;

    private npm() {
        this(nov.bved, null);
    }

    public npm(Class clazz) {
        this(bvfm, clazz);
    }

    public npm(nov nov2, Class clazz) {
        super(nov2);
        this.bvfn = clazz;
    }

    public final npl aco(Object object) {
        if (!bvfo && this.bvfn == null) {
            throw new AssertionError();
        }
        if (!bvfo && object == null) {
            throw new AssertionError();
        }
        return this.acp(object);
    }

    @Override
    protected nox srf() {
        if (!bvfo && this.bvfn == null) {
            throw new AssertionError();
        }
        Object object = this.srv();
        return this.aco(object);
    }

    protected Object srv() {
        if (!bvfo && this.bvfn == null) {
            throw new AssertionError();
        }
        if (!bvfo) {
            throw new AssertionError();
        }
        return null;
    }

    protected npl acp(Object object) {
        if (!bvfo && !nfe.ahn(object)) {
            throw new AssertionError();
        }
        if (!bvfo) {
            throw new AssertionError();
        }
        return null;
    }

    protected List acq(Object object) {
        if (!bvfo && !nfe.ahn(object)) {
            throw new AssertionError();
        }
        if (!bvfo) {
            throw new AssertionError();
        }
        return null;
    }

    public static nov aaa(Class clazz, nou nou2) {
        if (nou2 != null && now.class.isAssignableFrom(clazz)) {
            return (nov)nou2.get(clazz);
        }
        if (clazz.isArray()) {
            return new npt(clazz, nou2);
        }
        return new npo(clazz, nou2);
    }

    @Override
    protected String mcv() {
        return this.bvfn.getSimpleName();
    }

    static {
        bvfo = !npl.class.desiredAssertionStatus();
        bvfm = new npm();
    }
}

