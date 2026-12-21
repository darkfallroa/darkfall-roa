// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.tree.DefaultMutableTreeNode;

public class acy
extends DefaultMutableTreeNode {
    public static final int ais = 1;
    public static final int ait = 2;
    public static final int aiu = 3;
    public static final int aiv = 4;
    public static final int aiw = 5;
    public static final int aix = 6;
    public static final int aiy = 7;
    private String[] aiz = new String[]{"", "Class", "Name", "Type", "", "", "", ""};
    private int aja = -1;
    private String ahk = null;
    private Object ajb = null;
    private boolean ajc = false;

    public acy(String string, int n) {
        this.ahk = string;
        this.aja = n;
    }

    public acy(String string, int n, Object object) {
        this.ahk = string;
        this.aja = n;
        this.ajb = object;
    }

    public int aca() {
        return this.aja;
    }

    public void aah(int n) {
        this.aja = n;
    }

    public String acb() {
        return this.ahk;
    }

    public void aam(String string) {
        this.ahk = string;
    }

    public Object acc() {
        return this.ajb;
    }

    public void aab(Object object) {
        this.ajb = object;
    }

    public boolean acd() {
        return this.ajc;
    }

    public void aaf(boolean bl) {
        this.ajc = bl;
    }

    public boolean ace() {
        return this.getParent() != null && ((acy)this.getParent()).acb().equals("Field") && (this.aja == 1 || this.aja == 4);
    }

    public boolean acf() {
        return this.getParent() != null && ((acy)this.getParent()).acb().equals("ListItem") && (this.aja == 1 || this.aja == 4);
    }

    public boolean acg() {
        acy acy2 = (acy)this.getParent();
        return acy2 != null && acy2.acb().equals("Entry") && acy2.getFirstChild().equals(this) && (this.aja == 1 || this.aja == 4);
    }

    public boolean ach() {
        acy acy2 = (acy)this.getParent();
        return acy2 != null && acy2.acb().equals("Entry") && !acy2.getFirstChild().equals(this) && (this.aja == 1 || this.aja == 4);
    }

    public acy aci() {
        if (this.aja == 1) {
            return this;
        }
        if (this.getParent() != null) {
            return ((acy)this.getParent()).aci();
        }
        return null;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        if (!this.aiz[this.aja].equals("")) {
            stringBuilder.append(this.aiz[this.aja]);
            stringBuilder.append(": ");
        }
        if (this.ajc) {
            stringBuilder.append(this.ahk);
        } else {
            stringBuilder.append(this.acj());
        }
        return stringBuilder.toString();
    }

    public String acj() {
        int n = this.ahk.lastIndexOf(".");
        if (n > 0) {
            return this.ahk.substring(n + 1);
        }
        return this.ahk;
    }
}

