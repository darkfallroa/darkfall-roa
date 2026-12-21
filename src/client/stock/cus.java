// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class cus {
    public final int rpb;
    public final String rpc;

    public cus(cur cur2, int n, String string) {
        this.rpb = n;
        this.rpc = string;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PlayerFunction: Name='");
        stringBuilder.append(this.rpc);
        stringBuilder.append("' Type=");
        stringBuilder.append(this.rpb);
        return stringBuilder.toString();
    }
}

