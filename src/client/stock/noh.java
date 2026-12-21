// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class noh {
    private int Type = 0;
    private String Name = null;
    private int bvdp = 0;

    public int getType() {
        return this.Type;
    }

    public void setType(int n) {
        this.Type = n;
    }

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public int sqh() {
        return this.bvdp;
    }

    public void dzr(int n) {
        this.bvdp = n;
    }

    public String toString() {
        return "Column Name =" + this.Name + ", Type =" + this.Type + ", MaxSize = " + this.bvdp;
    }
}

