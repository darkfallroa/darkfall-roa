// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.jgraph.graph.DefaultGraphCell;
import java.io.Serializable;

public class ojh
implements DefaultGraphCell.ValueChangeHandler,
Serializable {
    protected Object bxid;

    public ojh() {
    }

    public ojh(Object object) {
        this.bxid = object;
    }

    public Object tll() {
        return this.bxid;
    }

    public void setUserObject(Object object) {
        this.bxid = object;
    }

    public Object valueChanged(Object object) {
        Object object2 = this.tll();
        this.setUserObject(object);
        return object2;
    }

    public Object clone() {
        return new ojh(this.bxid);
    }

    public String toString() {
        return "SFCustomUserObject: Baseclass ";
    }
}

