// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Enumeration;
import javax.swing.tree.DefaultMutableTreeNode;

public class old
extends DefaultMutableTreeNode {
    public static final int bxmx = 0;
    public static final int bxmy = 4;
    protected int bxmz;
    protected boolean atnt;
    protected int bxna = 0;

    public old() {
        this(null);
    }

    public old(Object object) {
        this(object, true, false);
    }

    public old(Object object, boolean bl, boolean bl2) {
        super(object, bl);
        this.atnt = bl2;
        this.ect(4);
    }

    public void ect(int n) {
        this.bxmz = n;
    }

    public int tmp() {
        return this.bxmz;
    }

    public void aap(boolean bl) {
        this.atnt = bl;
        if (this.bxmz == 4 && this.children != null) {
            Enumeration enumeration = this.children.elements();
            while (enumeration.hasMoreElements()) {
                old old2 = (old)enumeration.nextElement();
                old2.aap(bl);
            }
        }
    }

    public boolean ahe() {
        return this.atnt;
    }

    @Override
    public void setUserObject(Object object) {
        if (object instanceof Boolean) {
            this.aap((Boolean)object);
        } else {
            super.setUserObject(object);
        }
    }

    public int tmq() {
        return this.bxna;
    }

    public void ecu(int n) {
        this.bxna = n;
    }
}

