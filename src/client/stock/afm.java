// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;

public abstract class afm {
    private int aty;
    protected int Type = -1;
    protected afo cap = null;

    public afm(int n) {
        this.aty = n;
    }

    private afm() {
    }

    public final int ane() {
        return this.aty;
    }

    public final int getType() {
        return this.Type;
    }

    public final void setType(int n) {
        if (n < 0) {
            nhv.aav(5, "SFAttribute", "setType() AttributeType is invalid.");
            return;
        }
        this.Type = n;
    }

    public final afo anf() {
        return this.cap;
    }

    public final void aaa(afo afo2) {
        this.cap = afo2;
    }

    public abstract String ang();

    public abstract boolean acd(String var1);

    public int hashCode() {
        return this.anl().hashCode();
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (this.getClass() != object.getClass()) {
            return false;
        }
        afm afm2 = (afm)object;
        if (this.Type != afm2.Type) {
            return false;
        }
        return nle.aaj(this.anl(), afm2.anl());
    }

    public final String anh() {
        return SFAttributeTypes.adx(this.Type);
    }

    public final String ani() {
        return SFAttributeTypes.ady(this.aty);
    }

    public abstract afm anj();

    public abstract afm ank();

    public abstract Object anl();

    public abstract void aae(Object var1);

    public String anm() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": Name='");
        stringBuilder.append(this.anh());
        stringBuilder.append("' DataType='");
        stringBuilder.append(this.ani());
        stringBuilder.append("' Value=");
        stringBuilder.append(this.toString());
        return stringBuilder.toString();
    }

    public void aaa(afm afm2) {
        afm2.setType(this.Type);
    }
}

