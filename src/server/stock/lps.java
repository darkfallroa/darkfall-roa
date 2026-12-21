// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lps {
    private int Type = 0;
    private String Name = null;
    private int lqH = 0;

    public int getType() {
        return this.Type;
    }

    public void setType(int n2) {
        this.Type = n2;
    }

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public int coZ() {
        return this.lqH;
    }

    public void LA(int n2) {
        this.lqH = n2;
    }

    public String toString() {
        return "Column Name =" + this.Name + ", Type =" + this.Type + ", MaxSize = " + this.lqH;
    }
}

