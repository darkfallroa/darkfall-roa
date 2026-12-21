// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class hwf
extends eon {
    public static final int iCM = 1;
    public static final int iCN = 2;
    public static final int iCO = 4;
    public static final int iCP = 8;
    public static final int iCQ = 16;
    public static final int iCR = 32;
    private int iCS;
    private SFVector3 Position;
    private jei Rotation;
    private SFGUID iCT;
    private boolean iCU;
    private boolean amM;
    private float Speed;
    private float eFW;

    public hwf() {
        super(1036);
    }

    public int byq() {
        return this.iCS;
    }

    public void Be(int n2) {
        this.iCS = n2;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public jei getRotation() {
        return this.Rotation;
    }

    public void setRotation(jei jei2) {
        this.Rotation = jei2;
    }

    public SFGUID byr() {
        return this.iCT;
    }

    public void jr(SFGUID sFGUID) {
        this.iCT = sFGUID;
    }

    public boolean bys() {
        return this.iCU;
    }

    public void lD(boolean bl2) {
        this.iCU = bl2;
    }

    public boolean uo() {
        return this.amM;
    }

    public void aJ(boolean bl2) {
        this.amM = bl2;
    }

    public float getSpeed() {
        return this.Speed;
    }

    public void setSpeed(float f2) {
        this.Speed = f2;
    }

    public float byt() {
        return this.eFW;
    }

    public void hE(float f2) {
        this.eFW = f2;
    }
}

