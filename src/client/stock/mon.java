// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.request.terraineditorrequest.SFTerrainEditorCarveListRequest;
import spenefett.request.terraineditorrequest.SFTerrainEditorSetBrushRequest;

public class mon {
    public mfr dtv(int n) {
        mom mom2 = null;
        switch (n) {
            case 4097: {
                mom2 = new SFTerrainEditorSetBrushRequest();
                break;
            }
            case 4098: {
                mom2 = new moj();
                break;
            }
            case 4099: {
                mom2 = new mos();
                break;
            }
            case 4100: {
                mom2 = new mol();
                break;
            }
            case 4101: {
                mom2 = new moo();
                break;
            }
            case 4102: {
                mom2 = new moq();
                break;
            }
            case 4103: {
                mom2 = new moh();
                break;
            }
            case 4104: {
                mom2 = new mop();
                break;
            }
            case 4105: {
                mom2 = new mog();
                break;
            }
            case 4106: {
                mom2 = new moi();
                break;
            }
            case 4107: {
                mom2 = new mot();
                break;
            }
            case 4108: {
                mom2 = new mof();
                break;
            }
            case 4109: {
                mom2 = new mod();
                break;
            }
            case 4110: {
                mom2 = new mok();
                break;
            }
            case 4111: {
                mom2 = new mor();
                break;
            }
            case 4112: {
                mom2 = new moe();
                break;
            }
            case 4113: {
                mom2 = new SFTerrainEditorCarveListRequest();
                break;
            }
            default: {
                nhv.aav(5, this.getClass().getName(), "createSystemRequest() : unknown request type");
            }
        }
        return mom2;
    }
}

