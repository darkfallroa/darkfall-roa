// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class cis {
    public SFGUID cQe = null;
    public SFGUID dGk = null;
    public int ano = 0;
    public ggz dGl = null;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFInteractingClient: SessionHandlerGUID=");
        stringBuilder.append(this.cQe);
        stringBuilder.append(" InteractionManagerGUID=");
        stringBuilder.append(this.dGk);
        stringBuilder.append(" ClientNodeID=");
        stringBuilder.append(this.ano);
        return stringBuilder.toString();
    }
}

