// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.jgraph.graph.DefaultGraphCell;
import spenefett.util.SFGUID;

public class oin
extends DefaultGraphCell {
    public oin() {
        System.out.println("Kalles");
    }

    public oin(cgf cgf2) {
        super((Object)cgf2);
    }

    public SFGUID bsf() {
        if (this.userObject instanceof cgf) {
            return ((cgf)this.userObject).getGUID();
        }
        System.out.println("userObject is TYPE [[" + this.userObject.getClass().getName() + "]]");
        return null;
    }

    public cgf tlg() {
        if (this.userObject instanceof cgf) {
            return (cgf)this.userObject;
        }
        System.out.println("userObject is TYPE [[" + this.userObject.getClass().getName() + "]]");
        return null;
    }
}

