// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.jgraph.graph.DefaultGraphCell;
import java.io.Serializable;

public class cvf
implements DefaultGraphCell.ValueChangeHandler,
Serializable {
    protected Object userObject;

    public cvf() {
    }

    public cvf(Object object) {
        this.userObject = object;
    }

    public Object getUserObject() {
        return this.userObject;
    }

    public void setUserObject(Object object) {
        this.userObject = object;
    }

    public Object valueChanged(Object object) {
        Object object2 = this.getUserObject();
        this.setUserObject(object);
        return object2;
    }

    public Object clone() {
        return new cvf(this.userObject);
    }

    public String toString() {
        return "SFCustomUserObject: Baseclass ";
    }
}

