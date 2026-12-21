// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class kpu
extends ehq {
    public kcj kGu = null;
    public SFGUID my = null;
    public SFGUID L = null;
    public SFGUID UY = null;
    public SFVector3 Position = null;
    public int kS = 0;
    public boolean iAe = false;

    kpu() {
        super(12548);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFEventOccuredMessage: ");
        stringBuilder.append(super.toString());
        stringBuilder.append(" Event=");
        stringBuilder.append(this.kGu);
        return stringBuilder.toString();
    }
}

