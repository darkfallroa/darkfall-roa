// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import spenefett.input.SFInputDeviceObject;
import spenefett.input.spenefett.SFDeviceDirectInput;
import spenefett.input.spenefett.SFDeviceobject;
import spenefett.input.spenefett.SFDeviceobject$TYPE;
import spenefett.util.SFGUID;

public class los
extends SFDeviceDirectInput {
    private final Map bedu = new HashMap();
    protected final nde bedv;
    public final loz bedw;
    public final loz bedx;
    public final loz bedy;
    public final loz bedz;
    public final loz beea;
    public final lox beeb;
    public final lox beec;
    public final lpb beed;
    boolean beee = true;
    double beef = 0.05;

    public final void qka() {
        for (SFDeviceobject sFDeviceobject : this.bedu.keySet()) {
            lot lot2 = (lot)this.bedu.get(sFDeviceobject);
            double d = lot2.qkb();
            if (d == 0.0) continue;
            if (sFDeviceobject.beet.contains("AXIS_Z_0")) {
                sFDeviceobject.ajf((int)d, -1);
                continue;
            }
            ((lox)sFDeviceobject).aab(d, -1);
        }
    }

    public los(nde nde2, lpe lpe2, SFGUID sFGUID, ndf ndf2, String string, String string2, String string3, short s, short s2, int n, SFInputDeviceObject[] sFInputDeviceObjectArray) {
        super(lpe2, sFGUID, ndf2, string, string2, string3, s, s2, n, sFInputDeviceObjectArray);
        assert (string != null);
        this.bedv = nde2;
        this.bedw = (loz)this.bep("BUTTON_0");
        this.bedx = (loz)this.bep("BUTTON_1");
        this.bedy = (loz)this.bep("BUTTON_2");
        this.bedz = (loz)this.bep("BUTTON_3");
        this.beea = (loz)this.bep("BUTTON_4");
        this.beeb = (lox)this.bep("AXIS_X_0");
        this.beec = (lox)this.bep("AXIS_Y_0");
        this.beed = (lpb)((Object)this.bep("AXIS_Z_0"));
        this.ahp(true);
    }

    public final void aac(boolean bl, double d) {
        this.beee = bl;
        this.beef = d;
    }

    @Override
    public void aaa(SFDeviceobject sFDeviceobject, int n, int n2, int n3) {
        assert (nfe.dwt(n3));
        if (sFDeviceobject.bees == SFDeviceobject$TYPE.AXIS_X || sFDeviceobject.bees == SFDeviceobject$TYPE.AXIS_Y || sFDeviceobject.bees == SFDeviceobject$TYPE.AXIS_Z) {
            if (this.bedu.containsKey(sFDeviceobject)) {
                lot lot2 = (lot)this.bedu.get(sFDeviceobject);
                lot2.ajd(n, n3);
            } else {
                lot lot3 = new lot(this, n, n3);
                this.bedu.put(sFDeviceobject, lot3);
            }
        } else {
            super.aaa(sFDeviceobject, n, n2, n3);
        }
    }

    @Override
    protected void lxh() {
        this.ahp(false);
        super.lxh();
    }

    private void ahp(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

