// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.StringTokenizer;
import java.util.Vector;
import javax.swing.DefaultListModel;
import javax.swing.JList;
import javax.swing.ListModel;

public class nxw
extends JList
implements pwd {
    nxx bwfg;
    String bwfh = null;
    nwo bwfi = null;

    public nxw(ListModel listModel) {
        super(listModel);
    }

    public nxw(Object[] objectArray) {
        super(objectArray);
    }

    public nxw(Vector vector) {
        super(vector);
    }

    public nxw() {
    }

    @Override
    public void aaa(String string, double d, double d2) {
        nhv.aav(0, this.getClass().getName(), "dropString called with String: " + string);
        if (string.contains("\n")) {
            StringTokenizer stringTokenizer = new StringTokenizer(string, "\n");
            while (stringTokenizer.hasMoreElements()) {
                this.bvf(stringTokenizer.nextToken());
            }
        } else {
            this.bvf(string);
        }
    }

    private void bvf(String string) {
        if (this.bwfh == null) {
            this.bvg(string);
        } else if ((string = string.toLowerCase()).endsWith(this.bwfh)) {
            this.bvg(string);
        } else {
            nhv.aav(3, this.getClass().getName(), "addFromDrop() : The String [" + string + "] doesnt end with [" + this.bwfh + "]. Not dropped.");
        }
    }

    private void bvg(String string) {
        if (this.bwfi != null) {
            string = this.bwfi.bva(string);
        }
        if (string != null) {
            ((DefaultListModel)this.getModel()).addElement(string);
        }
    }

    public final nxx tfh() {
        return this.bwfg;
    }

    public final void aaa(nxx nxx2) {
        this.bwfg = nxx2;
    }

    public final String tfi() {
        return this.bwfh;
    }

    public final void bvh(String string) {
        this.bwfh = string.toLowerCase();
    }

    public final nwo tfj() {
        return this.bwfi;
    }

    public final void aaa(nwo nwo2) {
        this.bwfi = nwo2;
    }
}

