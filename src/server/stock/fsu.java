// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import spenefett.input.SFInputDeviceObject;
import spenefett.input.spenefett.SFDeviceDirectInput$TYPE;
import spenefett.input.spenefett.SFDeviceobject$TYPE;
import spenefett.util.SFGUID;

public class fsu
extends dri
implements ill {
    public final String Name;
    public final String gRh;
    public final String gRi;
    public final SFDeviceDirectInput$TYPE gRj;
    public final short UsagePage;
    public final short Usage;
    public final int gRk;
    private final aps baI;
    private final List gRl = new ArrayList();
    public final List gRm = Collections.unmodifiableList(this.gRl);
    private final List gRn = new ArrayList();
    public final Collection gRo = Collections.unmodifiableCollection(this.gRn);
    private int[] gRp = new int[0];

    public fsu(asp asp2, SFGUID sFGUID, aps aps2, String string, String string2, String string3, short s2, short s3, int n2, SFInputDeviceObject[] sFInputDeviceObjectArray) {
        super(asp2, sFGUID);
        assert (string != null);
        assert (sFInputDeviceObjectArray != null);
        this.Name = string;
        this.baI = aps2;
        this.gRh = string2;
        this.gRi = string3;
        this.UsagePage = s2;
        this.Usage = s3;
        this.gRk = n2;
        assert (kax.bz(this.gRh));
        assert (kax.Gm(this.UsagePage));
        assert (kax.Gm(this.Usage));
        assert (kax.Gm(this.gRk));
        switch (n2) {
            case 19: {
                this.gRj = SFDeviceDirectInput$TYPE.KEYBOARD;
                break;
            }
            case 18: {
                this.gRj = SFDeviceDirectInput$TYPE.MOUSE;
                break;
            }
            case 20: {
                this.gRj = SFDeviceDirectInput$TYPE.JOYSTICK;
                break;
            }
            case 21: {
                this.gRj = SFDeviceDirectInput$TYPE.GAMEPAD;
                break;
            }
            case 22: {
                this.gRj = SFDeviceDirectInput$TYPE.DRIVING;
                break;
            }
            case 23: {
                this.gRj = SFDeviceDirectInput$TYPE.FLIGHT;
                break;
            }
            case 24: {
                this.gRj = SFDeviceDirectInput$TYPE.FIRSTPERSON;
                break;
            }
            case 25: {
                this.gRj = SFDeviceDirectInput$TYPE.DEVICECTRL;
                break;
            }
            case 26: {
                this.gRj = SFDeviceDirectInput$TYPE.SCREENPOINTER;
                break;
            }
            case 27: {
                this.gRj = SFDeviceDirectInput$TYPE.REMOTE;
                break;
            }
            case 28: {
                this.gRj = SFDeviceDirectInput$TYPE.SUPPLEMENTAL;
                break;
            }
            case 17: {
                this.gRj = SFDeviceDirectInput$TYPE.OTHER;
                break;
            }
            default: {
                this.gRj = SFDeviceDirectInput$TYPE.UNKNOWN;
            }
        }
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        int n6 = 0;
        int n7 = 0;
        int n8 = 0;
        int n9 = 0;
        int n10 = 0;
        int n11 = 0;
        for (int i2 = 0; i2 < sFInputDeviceObjectArray.length; ++i2) {
            doa doa2;
            SFInputDeviceObject sFInputDeviceObject = sFInputDeviceObjectArray[i2];
            lns lns2 = new lns(sFInputDeviceObject.getName());
            int n12 = sFInputDeviceObject.getDeviceObjectType();
            switch (n12) {
                case 1: 
                case 2: 
                case 3: 
                case 4: 
                case 5: 
                case 6: 
                case 7: {
                    String string4;
                    lgq[] lgqArray;
                    int n13 = -1;
                    switch (n12) {
                        case 1: {
                            lgqArray = SFDeviceobject$TYPE.AXIS_X;
                            string4 = "AXIS_X_";
                            n13 = n3++;
                            break;
                        }
                        case 2: {
                            lgqArray = SFDeviceobject$TYPE.AXIS_Y;
                            string4 = "AXIS_Y_";
                            n13 = n4++;
                            break;
                        }
                        case 3: {
                            lgqArray = SFDeviceobject$TYPE.AXIS_Z;
                            string4 = "AXIS_Z_";
                            n13 = n5++;
                            break;
                        }
                        case 4: {
                            lgqArray = SFDeviceobject$TYPE.AXIS_ROTX;
                            string4 = "AXIS_ROTX_";
                            n13 = n6++;
                            break;
                        }
                        case 5: {
                            lgqArray = SFDeviceobject$TYPE.AXIS_ROTY;
                            string4 = "AXIS_ROTY_";
                            n13 = n7++;
                            break;
                        }
                        case 6: {
                            lgqArray = SFDeviceobject$TYPE.AXIS_ROTZ;
                            string4 = "AXIS_ROTZ_";
                            n13 = n8++;
                            break;
                        }
                        case 7: {
                            lgqArray = SFDeviceobject$TYPE.SLIDER;
                            string4 = "SLIDER_";
                            n13 = n9++;
                            break;
                        }
                        default: {
                            assert (false);
                            lgqArray = SFDeviceobject$TYPE.UNSUPPORTED;
                            string4 = "UNSUPPORTED_";
                        }
                    }
                    if (n13 != -1) {
                        string4 = string4 + Integer.toString(n13);
                    }
                    doa2 = new akk(this, (SFDeviceobject$TYPE)lgqArray, string4, lns2, i2, sFInputDeviceObject.getGranularity(), this.baI);
                    break;
                }
                case 8: {
                    int n14 = n10++;
                    String string4 = "BUTTON_" + n14;
                    doa2 = new jea(this, string4, lns2, i2, this.baI);
                    break;
                }
                case 9: {
                    int n15 = sFInputDeviceObject.getScanCode();
                    String string4 = ggw.wc(n15);
                    doa2 = new ox(this, string4, lns2, i2, sFInputDeviceObject.getScanCode(), this.baI);
                    break;
                }
                default: {
                    int n16 = n11++;
                    String string4 = "UNKNOWN_" + n16;
                    doa2 = new izf(this, string4, lns2, i2, this.baI);
                    break;
                }
            }
            this.gRl.add(doa2);
            for (lgq lgq2 : doa2.arE()) {
                this.gRn.add(lgq2);
            }
        }
    }

    public final void jd(boolean bl2) {
        int[] nArray = new int[this.gRl.size()];
        int n2 = 0;
        for (doa doa2 : this.gRl) {
            if (doa2.dG == -1) continue;
            nArray[n2++] = doa2.dG;
        }
        this.a(bl2, Arrays.copyOf(nArray, n2));
    }

    public final void a(boolean bl2, int[] nArray) {
        assert (nArray != null);
        this.gRp = nArray;
        if (nArray.length != 0) {
            this.eBb.a(this.abu, bl2, nArray);
        }
    }

    public final void aWg() {
        this.eBb.bV(this.abu);
    }

    public final void g(int n2, int n3, int n4, int n5) {
        int n6 = this.gRp[n2];
        doa doa2 = (doa)this.gRl.get(n6);
        this.a(doa2, n3, n4, n5);
    }

    public final doa jC(String string) {
        for (doa doa2 : this.gRl) {
            if (!doa2.Name.equalsIgnoreCase(string)) continue;
            return doa2;
        }
        return null;
    }

    @Override
    public final jav aWh() {
        return this.eBb.baK;
    }

    @Override
    public final String getName() {
        return this.Name;
    }

    @Override
    public final hbe KQ() {
        return new lns(this.gRi);
    }

    @Override
    public final lgq jD(String string) {
        for (lgq lgq2 : this.gRn) {
            if (!lgq2.getName().equalsIgnoreCase(string)) continue;
            return lgq2;
        }
        return null;
    }

    @Override
    protected String BT() {
        return this.Name;
    }

    protected void a(doa doa2, int n2, int n3, int n4) {
        assert (kax.Gm(n4));
        doa2.at(n2, n3);
    }
}

