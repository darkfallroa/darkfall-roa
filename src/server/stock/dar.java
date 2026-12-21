// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class dar {
    public SFGUID cQe = null;
    public SFGUID ekT = null;
    public boolean bro = true;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFStorageSession: SessionHandlerGUID=");
        stringBuilder.append(this.cQe);
        stringBuilder.append(" StorageObjectClientGUID=");
        stringBuilder.append(this.ekT);
        stringBuilder.append(" CanPerformInventoryOperations=");
        stringBuilder.append(this.bro);
        return stringBuilder.toString();
    }
}

