// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dst
extends lnv {
    private int bxp = 0;
    private String eCY = null;
    private String eCZ = null;

    public dst() {
        super(11020);
    }

    public int getMessageType() {
        return this.bxp;
    }

    public void setMessageType(int n2) {
        this.bxp = n2;
    }

    public String aui() {
        return this.eCY;
    }

    public void gX(String string) {
        this.eCY = string;
    }

    public String auj() {
        return this.eCZ;
    }

    public void gY(String string) {
        this.eCZ = string;
    }

    @Override
    public String toString() {
        return "Module: " + this.eCY + ", DebugString: " + this.eCZ;
    }
}

