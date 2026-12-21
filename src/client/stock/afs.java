// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class afs
extends afm {
    protected boolean cxf = false;

    public afs() {
        super(0);
    }

    public boolean aoa() {
        return this.cxf;
    }

    public void acc(boolean bl) {
        if (this.cxf == bl) {
            return;
        }
        boolean bl2 = this.cxf;
        this.cxf = bl;
        if (this.cap != null) {
            this.cap.aaa(this, bl2);
        }
    }

    @Override
    public final Object anl() {
        return this.cxf;
    }

    @Override
    public final void aae(Object object) {
        if (object == null) {
            nhv.aav(5, "SFBooleanAttribute", "setValue() Value is null.");
        } else if (object instanceof Boolean) {
            this.acc((Boolean)object);
        } else {
            nhv.aav(5, "SFBooleanAttribute", "setValue() Value is not a Boolean, it is: " + object.getClass().getName());
        }
    }

    @Override
    public afm anj() {
        afs afs2 = new afs();
        this.aaa(afs2);
        return afs2;
    }

    @Override
    public afm ank() {
        return this.anj();
    }

    public final void aob() {
        this.acc(!this.cxf);
    }

    public String toString() {
        return Boolean.toString(this.aoa());
    }

    @Override
    protected void aaa(afm afm2) {
        super.aaa(afm2);
        afs afs2 = (afs)afm2;
        afs2.acc(this.cxf);
    }

    @Override
    public final String ang() {
        return "" + this.aoa();
    }

    @Override
    public final boolean acd(String string) {
        this.acc(Boolean.parseBoolean(string));
        return true;
    }
}

