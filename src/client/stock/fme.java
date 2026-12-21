// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fme
extends fmc {
    public bse ahsd = null;
    public SFGUID dgh = null;
    public SFGUID esz = null;
    public SFGUID jik = null;
    public SFVector3 Position = null;
    public int dak = 0;
    public boolean izm = false;
    public boolean fxx = false;
    public boolean ahse = false;
    public boolean ahsf = false;
    public boolean evx = false;
    public boolean evy = false;
    public int afsj = 0;

    fme() {
        super(12548);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFEventOccuredMessage: ");
        stringBuilder.append(super.toString());
        stringBuilder.append(" Event=");
        stringBuilder.append(this.ahsd);
        return stringBuilder.toString();
    }
}

