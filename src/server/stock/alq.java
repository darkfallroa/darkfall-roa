// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.tree.DefaultMutableTreeNode;

public class alq
extends DefaultMutableTreeNode {
    public static final int aGQ = 1;
    public static final int aGR = 2;
    public static final int aGS = 3;
    public static final int aGT = 4;
    public static final int aGU = 5;
    public static final int aGV = 6;
    public static final int OTHER = 7;
    private String[] aGW = new String[]{"", "Class", "Name", "Type", "", "", "", ""};
    private int HH = -1;
    private String aGX = null;
    private Object aGY = null;
    private boolean aGZ = false;

    public alq(String string, int n2) {
        this.aGX = string;
        this.HH = n2;
    }

    public alq(String string, int n2, Object object) {
        this.aGX = string;
        this.HH = n2;
        this.aGY = object;
    }

    public int getNodeType() {
        return this.HH;
    }

    public void bB(int n2) {
        this.HH = n2;
    }

    public String getNodeName() {
        return this.aGX;
    }

    public void co(String string) {
        this.aGX = string;
    }

    public Object ze() {
        return this.aGY;
    }

    public void q(Object object) {
        this.aGY = object;
    }

    public boolean zf() {
        return this.aGZ;
    }

    public void bj(boolean bl2) {
        this.aGZ = bl2;
    }

    public boolean isField() {
        return this.getParent() != null && ((alq)this.getParent()).getNodeName().equals("Field") && (this.HH == 1 || this.HH == 4);
    }

    public boolean zg() {
        return this.getParent() != null && ((alq)this.getParent()).getNodeName().equals("ListItem") && (this.HH == 1 || this.HH == 4);
    }

    public boolean zh() {
        alq alq2 = (alq)this.getParent();
        return alq2 != null && alq2.getNodeName().equals("Entry") && alq2.getFirstChild().equals(this) && (this.HH == 1 || this.HH == 4);
    }

    public boolean zi() {
        alq alq2 = (alq)this.getParent();
        return alq2 != null && alq2.getNodeName().equals("Entry") && !alq2.getFirstChild().equals(this) && (this.HH == 1 || this.HH == 4);
    }

    public alq zj() {
        if (this.HH == 1) {
            return this;
        }
        if (this.getParent() != null) {
            return ((alq)this.getParent()).zj();
        }
        return null;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        if (!this.aGW[this.HH].equals("")) {
            stringBuilder.append(this.aGW[this.HH]);
            stringBuilder.append(": ");
        }
        if (this.aGZ) {
            stringBuilder.append(this.aGX);
        } else {
            stringBuilder.append(this.getClassName());
        }
        return stringBuilder.toString();
    }

    public String getClassName() {
        int n2 = this.aGX.lastIndexOf(".");
        if (n2 > 0) {
            return this.aGX.substring(n2 + 1);
        }
        return this.aGX;
    }
}

