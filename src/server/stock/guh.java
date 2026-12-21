// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.SFCameraControllerTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class guh
extends mp {
    private SFVector3 hGl = null;
    private jei hGm = null;
    protected int hGn = -1;
    protected double hGo = 0.0;
    protected boolean gRN = false;
    private boolean hGp = false;
    protected cvt hGq = null;
    protected double hGr = 0.0;

    public guh(boolean bl2) {
        super(bl2);
        this.ObjectType = 85;
    }

    public static int kV(String string) {
        if (string == null) {
            assert (false);
            return -1;
        }
        String string2 = string + " Base";
        return hsj.bvJ().getType(string2);
    }

    public static int xy(int n2) {
        String string = hsj.bvJ().getName(n2);
        return guh.kV(string);
    }

    public static int kW(String string) {
        if (!string.toLowerCase().endsWith(" base")) {
            return -1;
        }
        String string2 = string.substring(0, string.length() - 5);
        return hsj.bvJ().getType(string2);
    }

    public static int xz(int n2) {
        String string = hsj.bvJ().getName(n2);
        return guh.kW(string);
    }

    private SFGUID ik(SFGUID sFGUID) {
        return bvd.i(sFGUID, this.lf);
    }

    @Override
    public SFCameraControllerTypes iF() {
        return SFCameraControllerTypes.CAMERA_POS_ROT_RELATION;
    }

    @Override
    protected void q() {
        super.q();
        if (!this.isServerObject()) {
            cvt cvt2 = (cvt)hsj.bvV().get(this.br());
            if (cvt2 == null) {
                assert (false) : "No CannonInfo for this: " + this.getResourceName();
                return;
            }
            this.a(cvt2);
        }
    }

    public SFVector3 bjA() {
        return this.hGl;
    }

    public void bR(SFVector3 sFVector3) {
        SFVector3 sFVector32;
        this.hGl = sFVector32 = new SFVector3(sFVector3);
    }

    public jei bjB() {
        return this.hGm;
    }

    public void L(jei jei2) {
        this.hGm = jei2;
    }

    public boolean bjC() {
        return this.hGp;
    }

    public void kO(boolean bl2) {
        this.hGp = bl2;
    }

    public cvt bjD() {
        return this.hGq;
    }

    public void a(cvt cvt2) {
        this.hGq = cvt2;
        this.hGn = this.hGq.akn();
        this.hGo = this.hGq.akr();
    }

    public SFGUID xp() {
        return null;
    }

    public void bm(SFGUID sFGUID) {
    }
}

