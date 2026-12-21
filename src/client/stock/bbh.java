// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.SFObject;

public class bbh {
    public SFObject aqp(int n) {
        SFObject sFObject = null;
        switch (n) {
            case 3: {
                sFObject = new dpv();
                break;
            }
            case 5: 
            case 24: {
                sFObject = new duw();
                break;
            }
            case 6: {
                sFObject = new SFObject();
                break;
            }
            case 8: {
                sFObject = new dwg();
                break;
            }
            case 9: {
                sFObject = new dwi();
                break;
            }
            case 10: {
                sFObject = new dwd();
                break;
            }
            case 13: {
                assert (false);
                break;
            }
            case 25: {
                sFObject = new dpw();
                break;
            }
            case 26: {
                sFObject = new duv();
                break;
            }
            case 33: {
                sFObject = new dvx();
                break;
            }
            case 35: {
                sFObject = new dvy();
                break;
            }
            case 36: {
                sFObject = new dwj();
                break;
            }
            case 37: {
                sFObject = new dyr();
                break;
            }
            case 38: {
                sFObject = new bpv();
                break;
            }
            case 47: {
                sFObject = new dwk();
                break;
            }
            case 50: {
                sFObject = new dvo();
                break;
            }
            case 51: {
                sFObject = new dvp();
                break;
            }
            case 54: {
                sFObject = new dve();
                break;
            }
            case 55: {
                sFObject = new cdx();
                break;
            }
            case 63: {
                sFObject = new ceg();
                sFObject.setObjectType(63);
                break;
            }
            case 65: {
                sFObject = new ccb();
                break;
            }
            case 66: {
                sFObject = new cbo();
                break;
            }
            case 67: {
                sFObject = new cbx();
                break;
            }
            case 127: {
                sFObject = new cbp();
                break;
            }
            case 72: {
                sFObject = new aeg();
                break;
            }
            case 74: {
                sFObject = new dwh();
                break;
            }
            case 69: {
                sFObject = new dwe();
                break;
            }
            case 57: {
                sFObject = new bnl();
                break;
            }
            case 46: {
                sFObject = new dww();
                break;
            }
            default: {
                nhv.aav(5, "SFObjectFactory", "createObject() Unable to create SFObject. Invalid ObjectType provided: " + n);
            }
        }
        return sFObject;
    }
}

