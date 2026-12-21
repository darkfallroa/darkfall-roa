// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.StringTokenizer;
import java.util.Vector;
import javax.swing.DefaultListModel;
import javax.swing.JList;
import javax.swing.ListModel;

public class dwp
extends JList
implements lkk {
    lpf eIt;
    String eIu = null;
    kec eIv = null;

    public dwp(ListModel listModel) {
        super(listModel);
    }

    public dwp(Object[] objectArray) {
        super(objectArray);
    }

    public dwp(Vector vector) {
        super(vector);
    }

    public dwp() {
    }

    @Override
    public void a(String string, double d2, double d3) {
        dkh.c(0, this.getClass().getName(), "dropString called with String: " + string);
        if (string.contains("\n")) {
            StringTokenizer stringTokenizer = new StringTokenizer(string, "\n");
            while (stringTokenizer.hasMoreElements()) {
                this.hB(stringTokenizer.nextToken());
            }
        } else {
            this.hB(string);
        }
    }

    private void hB(String string) {
        if (this.eIu == null) {
            this.hC(string);
        } else if ((string = string.toLowerCase()).endsWith(this.eIu)) {
            this.hC(string);
        } else {
            dkh.c(3, this.getClass().getName(), "addFromDrop() : The String [" + string + "] doesnt end with [" + this.eIu + "]. Not dropped.");
        }
    }

    private void hC(String string) {
        if (this.eIv != null) {
            string = this.eIv.bZ(string);
        }
        if (string != null) {
            ((DefaultListModel)this.getModel()).addElement(string);
        }
    }

    public final lpf awI() {
        return this.eIt;
    }

    public final void a(lpf lpf2) {
        this.eIt = lpf2;
    }

    public final String awJ() {
        return this.eIu;
    }

    public final void hD(String string) {
        this.eIu = string.toLowerCase();
    }

    public final kec awK() {
        return this.eIv;
    }

    public final void a(kec kec2) {
        this.eIv = kec2;
    }
}

