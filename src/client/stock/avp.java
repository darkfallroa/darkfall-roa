// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class avp
extends awr {
    private int gsk = 0;
    private int gsl = 0;
    private int cljb;
    private SFVector3 Position = null;
    private nir Rotation = null;
    private double gsm = 0.0;
    private SFVector3 StartDirection = null;
    private float gsn = 0.0f;
    private float Power = 0.0f;
    private float gso = 0.0f;
    private SFGUID[] gsp = null;

    public void esq(int n) {
        this.cljb = n;
    }

    public avp() {
        super(11);
        this.gyt = SFStateObjectConstants$StateObjectTypes.MISSILE_OBJECT;
    }

    public int cby() {
        return this.gsk;
    }

    public void amm(int n) {
        this.gsk = n;
    }

    public void amn(int n) {
        this.gsl = n;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public void setRotation(nir nir2) {
        this.Rotation = nir2;
    }

    public void abb(double d) {
        this.gsm = d;
    }

    public void setStartDirection(SFVector3 sFVector3) {
        this.StartDirection = sFVector3;
    }

    public void abt(float f) {
        this.gsn = f;
    }

    public void abu(float f) {
        this.Power = f;
    }

    public void abv(float f) {
        this.gso = f;
    }

    public void aad(SFGUID[] sFGUIDArray) {
        this.gsp = sFGUIDArray;
    }

    @Override
    public String ald(int n) {
        switch (n) {
            case 10: {
                return "CosmeticFiringEffect";
            }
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
        return super.ald(n);
    }

    @Override
    public void aaa(hec hec2, int n) {
        nhv.aav(5, "SFMissileObjectStateObject", "handleUpdateMessage() A missile should never be updated.");
        assert (false);
    }

    @Override
    protected asq abi(int n, int n2) {
        switch (n) {
            case 10: {
                asn asn2 = new asn();
                asn2.dhv = n;
                asn2.Value = this.cljb;
                return asn2;
            }
            case 1: {
                asn asn3 = new asn();
                asn3.dhv = n;
                asn3.Value = this.gsl;
                return asn3;
            }
            case 2: {
                asw asw2 = new asw();
                asw2.dhv = n;
                asw2.czi = this.Position;
                return asw2;
            }
            case 3: {
                ass ass2 = new ass();
                ass2.dhv = n;
                ass2.gnn = this.Rotation;
                return ass2;
            }
            case 4: {
                asj asj2 = new asj();
                asj2.dhv = n;
                asj2.glp = this.gsm;
                return asj2;
            }
            case 5: {
                asw asw3 = new asw();
                asw3.dhv = n;
                asw3.czi = this.StartDirection;
                return asw3;
            }
            case 6: {
                ask ask2 = new ask();
                ask2.dhv = n;
                ask2.cxp = this.gsn;
                return ask2;
            }
            case 7: {
                ask ask3 = new ask();
                ask3.dhv = n;
                ask3.cxp = this.Power;
                return ask3;
            }
            case 8: {
                ask ask4 = new ask();
                ask4.dhv = n;
                ask4.cxp = this.gso;
                return ask4;
            }
            case 9: {
                asl asl2 = new asl();
                asl2.dhv = n;
                asl2.glq = this.gsp;
                return asl2;
            }
        }
        return super.abi(n, n2);
    }
}

