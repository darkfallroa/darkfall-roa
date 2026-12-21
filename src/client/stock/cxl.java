// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class cxl {
    public SFGUID och = null;
    public SFGUID sjf = null;
    public boolean ooh = true;
    public boolean ooi = true;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFStorageSession: SessionHandlerGUID=");
        stringBuilder.append(this.och);
        stringBuilder.append(" StorageObjectClientGUID=");
        stringBuilder.append(this.sjf);
        stringBuilder.append(" CanPerformInventoryOperations=");
        stringBuilder.append(this.ooh);
        return stringBuilder.toString();
    }
}

