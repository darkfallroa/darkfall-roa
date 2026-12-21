// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.SFCameraControllerTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class cyj
extends cys {
    private SFVector3 snu = null;
    private nir snv = null;
    protected int snw = -1;
    protected double snx = 0.0;
    protected boolean sku = false;
    private boolean sny = false;
    protected cks snz = null;
    protected double soa = 0.0;

    public cyj(boolean bl) {
        super(bl);
        this.ObjectType = 85;
    }

    public static int apf(String string) {
        if (string == null) {
            assert (false);
            return -1;
        }
        String string2 = string + " Base";
        return SFGamelogicInfo.sby().arm(string2);
    }

    public static int blw(int n) {
        String string = SFGamelogicInfo.sby().dww(n);
        return cyj.apf(string);
    }

    public static int apg(String string) {
        if (!string.toLowerCase().endsWith(" base")) {
            return -1;
        }
        String string2 = string.substring(0, string.length() - 5);
        return SFGamelogicInfo.sby().arm(string2);
    }

    public static int blx(int n) {
        String string = SFGamelogicInfo.sby().dww(n);
        return cyj.apg(string);
    }

    private SFGUID ayj(SFGUID sFGUID) {
        return net.acu(sFGUID, this.adp);
    }

    @Override
    public SFCameraControllerTypes hpo() {
        return SFCameraControllerTypes.CAMERA_POS_ROT_RELATION;
    }

    @Override
    public void gwm() {
        super.gwm();
        if (!this.gvu()) {
            cks cks2 = (cks)SFGamelogicInfo.scj().get(this.getResourceType());
            if (cks2 == null) {
                assert (false) : "No CannonInfo for this: " + this.gwa();
                return;
            }
            this.aaa(cks2);
        }
    }

    public SFVector3 hri() {
        return this.snu;
    }

    public void aex(SFVector3 sFVector3) {
        SFVector3 sFVector32;
        this.snu = sFVector32 = new SFVector3(sFVector3);
    }

    public nir hrj() {
        return this.snv;
    }

    public void aaz(nir nir2) {
        this.snv = nir2;
    }

    public boolean hrk() {
        return this.sny;
    }

    public void apo(boolean bl) {
        this.sny = bl;
    }

    public cks hrl() {
        return this.snz;
    }

    public void hrm() {
        this.soa = this.MessageDelegator.fcs().TotalTime;
    }

    public void aaa(cks cks2) {
        this.snz = cks2;
        this.snw = this.snz.ggc();
        this.snx = this.snz.ggg();
    }

    public SFGUID hrn() {
        return null;
    }

    public void ayk(SFGUID sFGUID) {
    }
}

