// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class cbm {
    public SFGUID och = null;
    public SFGUID oci = null;
    public int dcl = 0;
    public fun ocj = null;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFInteractingClient: SessionHandlerGUID=");
        stringBuilder.append(this.och);
        stringBuilder.append(" InteractionManagerGUID=");
        stringBuilder.append(this.oci);
        stringBuilder.append(" ClientNodeID=");
        stringBuilder.append(this.dcl);
        return stringBuilder.toString();
    }
}

