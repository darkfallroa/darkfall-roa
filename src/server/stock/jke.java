// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.jgraph.graph.DefaultGraphCell;
import spenefett.util.SFGUID;

public class jke
extends DefaultGraphCell {
    public jke() {
        System.out.println("Kalles");
    }

    public jke(esw esw2) {
        super((Object)esw2);
    }

    public SFGUID aj() {
        if (this.userObject instanceof esw) {
            return ((esw)this.userObject).getGUID();
        }
        System.out.println("userObject is TYPE [[" + this.userObject.getClass().getName() + "]]");
        return null;
    }

    public esw bRV() {
        if (this.userObject instanceof esw) {
            return (esw)this.userObject;
        }
        System.out.println("userObject is TYPE [[" + this.userObject.getClass().getName() + "]]");
        return null;
    }
}

