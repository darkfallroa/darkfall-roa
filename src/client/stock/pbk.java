// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.Serializable;

class pbk
implements Serializable {
    public String artb = "";
    public Double bziv = -10.0;
    public Double bziw = 10.0;
    final /* synthetic */ ozk bzjh;

    public pbk(ozk ozk2, String string, Double d, Double d2) {
        this.bzjh = ozk2;
        this.artb = string;
        this.bziv = d;
        this.bziw = d2;
    }

    public String toString() {
        return this.artb + ":" + this.bziv + "-" + this.bziw;
    }
}

