// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mup
extends mul {
    private boolean bnkw = true;

    public boolean rqv() {
        return this.bnkw;
    }

    public void bog(boolean bl) {
        this.bnkw = bl;
    }

    @Override
    public String cia() {
        return cqs.bhm(this.hig);
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof mup) {
            return super.equals(object);
        }
        return false;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFGamelogicFunctionCode: Function='");
        stringBuilder.append(this.cia());
        stringBuilder.append(" SimpleFunction=");
        stringBuilder.append(this.bnkw);
        stringBuilder.append("' ");
        stringBuilder.append(this.rqi());
        return stringBuilder.toString();
    }
}

