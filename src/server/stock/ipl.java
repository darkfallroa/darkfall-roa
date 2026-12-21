// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ipl
extends jjp {
    protected SFGUID HV = null;
    protected int jbs = -1;
    protected String aJG = null;
    protected aaz jbt = null;

    ipl() {
        super(11523);
    }

    public SFGUID kP() {
        return this.HV;
    }

    public void V(SFGUID sFGUID) {
        this.HV = sFGUID;
    }

    public int bIa() {
        return this.jbs;
    }

    public void DG(int n2) {
        this.jbs = n2;
    }

    public String getDirectoryName() {
        return this.aJG;
    }

    public void setDirectoryName(String string) {
        this.aJG = string;
    }

    public aaz bIb() {
        return this.jbt;
    }

    public void a(aaz aaz2) {
        this.jbt = aaz2;
    }
}

