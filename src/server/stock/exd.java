// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class exd {
    public Object fGI = null;
    public Object fGJ = null;
    public Object fGK = null;
    public Object fGL = null;

    public exd() {
    }

    public exd(Object object, Object object2, Object object3, Object object4) {
        this.fGI = object;
        this.fGJ = object2;
        this.fGK = object3;
        this.fGL = object4;
    }

    public exd(exd exd2) {
        this.fGI = exd2.fGI;
        this.fGJ = exd2.fGJ;
        this.fGK = exd2.fGK;
        this.fGL = exd2.fGL;
    }

    public boolean equals(Object object) {
        if (!(object instanceof exd)) {
            return false;
        }
        exd exd2 = (exd)object;
        if (this.fGI != null ? !this.fGI.equals(exd2.fGI) : exd2.fGI != null) {
            return false;
        }
        if (this.fGJ != null ? !this.fGJ.equals(exd2.fGJ) : exd2.fGJ != null) {
            return false;
        }
        if (this.fGK != null ? !this.fGK.equals(exd2.fGK) : exd2.fGK != null) {
            return false;
        }
        return !(this.fGL != null ? !this.fGL.equals(exd2.fGL) : exd2.fGL != null);
    }

    public String toString() {
        return "First: " + this.fGI.toString() + " Second: " + this.fGJ.toString() + " Third: " + this.fGK.toString() + " Fourth: " + this.fGL.toString();
    }
}

