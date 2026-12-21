// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class cqo
extends fli {
    private int dTC = 0;
    private int Jb = 0;
    private SFVector3 Position = null;
    private jei Rotation = null;
    private double XB = 0.0;
    private SFVector3 StartDirection = null;
    private float eR = 0.0f;
    private float Power = 0.0f;
    private float eV = 0.0f;
    private SFGUID[] fb = null;

    public cqo() {
        super(10);
        this.hdM = SFStateObjectConstants$StateObjectTypes.MISSILE_OBJECT;
    }

    public int aiP() {
        return this.dTC;
    }

    public void mg(int n2) {
        this.dTC = n2;
    }

    public void cB(int n2) {
        this.Jb = n2;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public void setRotation(jei jei2) {
        this.Rotation = jei2;
    }

    public void t(double d2) {
        this.XB = d2;
    }

    public void setStartDirection(SFVector3 sFVector3) {
        this.StartDirection = sFVector3;
    }

    public void p(float f2) {
        this.eR = f2;
    }

    public void setPower(float f2) {
        this.Power = f2;
    }

    public void t(float f2) {
        this.eV = f2;
    }

    public void a(SFGUID[] sFGUIDArray) {
        this.fb = sFGUIDArray;
    }

    @Override
    public String av(int n2) {
        switch (n2) {
            case 1: {
                return "MissileInfoType";
            }
            case 2: {
                return "Position";
            }
            case 3: {
                return "Rotation";
            }
            case 4: {
                return "GlobalStartTime";
            }
            case 5: {
                return "StartDirection";
            }
            case 6: {
                return "MaxDistanceTravel";
            }
            case 7: {
                return "Power";
            }
            case 8: {
                return "StartVelocity";
            }
            case 9: {
                return "IgnoreGUIDs";
            }
        }
        return super.av(n2);
    }

    @Override
    public void a(cps cps2, int n2) {
        dkh.c(5, "SFMissileObjectStateObject", "handleUpdateMessage() A missile should never be updated.");
        assert (false);
    }

    @Override
    protected enm h(int n2, int n3) {
        switch (n2) {
            case 1: {
                kyx kyx2 = new kyx();
                kyx2.tj = n2;
                kyx2.Value = this.Jb;
                return kyx2;
            }
            case 2: {
                gne gne2 = new gne();
                gne2.tj = n2;
                gne2.blw = this.Position;
                return gne2;
            }
            case 3: {
                bhw bhw2 = new bhw();
                bhw2.tj = n2;
                bhw2.ctt = this.Rotation;
                return bhw2;
            }
            case 4: {
                fm fm2 = new fm();
                fm2.tj = n2;
                fm2.iX = this.XB;
                return fm2;
            }
            case 5: {
                gne gne3 = new gne();
                gne3.tj = n2;
                gne3.blw = this.StartDirection;
                return gne3;
            }
            case 6: {
                fmq fmq2 = new fmq();
                fmq2.tj = n2;
                fmq2.ake = this.eR;
                return fmq2;
            }
            case 7: {
                fmq fmq3 = new fmq();
                fmq3.tj = n2;
                fmq3.ake = this.Power;
                return fmq3;
            }
            case 8: {
                fmq fmq4 = new fmq();
                fmq4.tj = n2;
                fmq4.ake = this.eV;
                return fmq4;
            }
            case 9: {
                ddq ddq2 = new ddq();
                ddq2.tj = n2;
                ddq2.eoO = this.fb;
                return ddq2;
            }
        }
        return super.h(n2, n3);
    }
}

