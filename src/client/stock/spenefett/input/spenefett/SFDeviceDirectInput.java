// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.input.spenefett;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import spenefett.input.SFInputDeviceObject;
import spenefett.input.spenefett.SFDeviceDirectInput$TYPE;
import spenefett.input.spenefett.SFDeviceobject;
import spenefett.input.spenefett.SFDeviceobject$TYPE;
import spenefett.util.SFGUID;

public class SFDeviceDirectInput
extends lop
implements lnc {
    public final String becy;
    public final String becz;
    public final String beda;
    public final SFDeviceDirectInput$TYPE bedb;
    public final short bedc;
    public final short bedd;
    public final int bede;
    private final ndf bedf;
    private final List bedg = new ArrayList();
    public final List bedh = Collections.unmodifiableList(this.bedg);
    private final List bedi = new ArrayList();
    public final Collection bedj = Collections.unmodifiableCollection(this.bedi);
    private int[] bedk = new int[0];

    public SFDeviceDirectInput(lpe lpe2, SFGUID sFGUID, ndf ndf2, String string, String string2, String string3, short s, short s2, int n, SFInputDeviceObject[] sFInputDeviceObjectArray) {
        super(lpe2, sFGUID);
        assert (string != null);
        assert (sFInputDeviceObjectArray != null);
        this.becy = string;
        this.bedf = ndf2;
        this.becz = string2;
        this.beda = string3;
        this.bedc = s;
        this.bedd = s2;
        this.bede = n;
        assert (nfe.ahn(this.becz));
        assert (nfe.dwt(this.bedc));
        assert (nfe.dwt(this.bedd));
        assert (nfe.dwt(this.bede));
        switch (n) {
            case 19: {
                this.bedb = SFDeviceDirectInput$TYPE.KEYBOARD;
                break;
            }
            case 18: {
                this.bedb = SFDeviceDirectInput$TYPE.MOUSE;
                break;
            }
            case 20: {
                this.bedb = SFDeviceDirectInput$TYPE.JOYSTICK;
                break;
            }
            case 21: {
                this.bedb = SFDeviceDirectInput$TYPE.GAMEPAD;
                break;
            }
            case 22: {
                this.bedb = SFDeviceDirectInput$TYPE.DRIVING;
                break;
            }
            case 23: {
                this.bedb = SFDeviceDirectInput$TYPE.FLIGHT;
                break;
            }
            case 24: {
                this.bedb = SFDeviceDirectInput$TYPE.FIRSTPERSON;
                break;
            }
            case 25: {
                this.bedb = SFDeviceDirectInput$TYPE.DEVICECTRL;
                break;
            }
            case 26: {
                this.bedb = SFDeviceDirectInput$TYPE.SCREENPOINTER;
                break;
            }
            case 27: {
                this.bedb = SFDeviceDirectInput$TYPE.REMOTE;
                break;
            }
            case 28: {
                this.bedb = SFDeviceDirectInput$TYPE.SUPPLEMENTAL;
                break;
            }
            case 17: {
                this.bedb = SFDeviceDirectInput$TYPE.OTHER;
                break;
            }
            default: {
                this.bedb = SFDeviceDirectInput$TYPE.UNKNOWN;
            }
        }
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        int n6 = 0;
        int n7 = 0;
        int n8 = 0;
        int n9 = 0;
        int n10 = 0;
        for (int i = 0; i < sFInputDeviceObjectArray.length; ++i) {
            SFInputDeviceObject sFInputDeviceObject = sFInputDeviceObjectArray[i];
            nly nly2 = new nly(sFInputDeviceObject.getName());
            int n11 = sFInputDeviceObject.getDeviceObjectType();
            SFDeviceobject sFDeviceobject = switch (n11) {
                case 1, 2, 3, 4, 5, 6, 7 -> {
                    Object var26_31;
                    lmz[] var25_25;
                    int var27_32 = -1;
                    switch (n11) {
                        case 1: {
                            var25_25 = SFDeviceobject$TYPE.AXIS_X;
                            var26_31 = "AXIS_X_";
                            var27_32 = n2++;
                            break;
                        }
                        case 2: {
                            var25_25 = SFDeviceobject$TYPE.AXIS_Y;
                            var26_31 = "AXIS_Y_";
                            var27_32 = n3++;
                            break;
                        }
                        case 3: {
                            var25_25 = SFDeviceobject$TYPE.AXIS_Z;
                            var26_31 = "AXIS_Z_";
                            var27_32 = n4++;
                            break;
                        }
                        case 4: {
                            var25_25 = SFDeviceobject$TYPE.AXIS_ROTX;
                            var26_31 = "AXIS_ROTX_";
                            var27_32 = n5++;
                            break;
                        }
                        case 5: {
                            var25_25 = SFDeviceobject$TYPE.AXIS_ROTY;
                            var26_31 = "AXIS_ROTY_";
                            var27_32 = n6++;
                            break;
                        }
                        case 6: {
                            var25_25 = SFDeviceobject$TYPE.AXIS_ROTZ;
                            var26_31 = "AXIS_ROTZ_";
                            var27_32 = n7++;
                            break;
                        }
                        case 7: {
                            var25_25 = SFDeviceobject$TYPE.SLIDER;
                            var26_31 = "SLIDER_";
                            var27_32 = n8++;
                            break;
                        }
                        default: {
                            if (!bedl) {
                                throw new AssertionError();
                            }
                            var25_25 = SFDeviceobject$TYPE.UNSUPPORTED;
                            var26_31 = "UNSUPPORTED_";
                        }
                    }
                    if (var27_32 != -1) {
                        var26_31 = (String)var26_31 + Integer.toString(var27_32);
                    }
                    if (this.bedb == SFDeviceDirectInput$TYPE.MOUSE && var25_25 == SFDeviceobject$TYPE.AXIS_Z) {
                        yield new lpb(lpe2.befm, this, (SFDeviceobject$TYPE)var25_25, (String)var26_31, nly2, i, sFInputDeviceObject.getGranularity(), this.bedf, "WHEEL_UP", new nlt(nly2, new nly("_up")), "WHEEL_DOWN", new nlt(nly2, new nly("_down")));
                    }
                    yield new lox(this, (SFDeviceobject$TYPE)var25_25, (String)var26_31, nly2, i, sFInputDeviceObject.getGranularity(), this.bedf);
                }
                case 8 -> {
                    int var25_26 = n9++;
                    Object var26_31 = "BUTTON_" + var25_26;
                    yield new loz(this, (String)var26_31, nly2, i, this.bedf);
                }
                case 9 -> {
                    int var25_27 = sFInputDeviceObject.getScanCode();
                    Object var26_31 = njm.dyc(var25_27);
                    yield new lpa(this, (String)var26_31, nly2, i, sFInputDeviceObject.getScanCode(), this.bedf);
                }
                default -> {
                    int var25_28 = n10++;
                    Object var26_31 = "UNKNOWN_" + var25_28;
                    yield new lpd(this, (String)var26_31, nly2, i, this.bedf);
                }
            };
            this.bedg.add(sFDeviceobject);
            for (lmz lmz2 : sFDeviceobject.qkg()) {
                this.bedi.add(lmz2);
            }
        }
    }

    public final void big(boolean bl) {
        int[] nArray = new int[this.bedg.size()];
        int n = 0;
        for (SFDeviceobject sFDeviceobject : this.bedg) {
            if (sFDeviceobject.beev == -1) continue;
            nArray[n++] = sFDeviceobject.beev;
        }
        this.aaa(bl, Arrays.copyOf(nArray, n));
    }

    public final void aaa(boolean bl, int[] nArray) {
        assert (nArray != null);
        this.bedk = nArray;
        if (nArray.length != 0) {
            this.becu.aaa(this.becv, bl, nArray);
        }
    }

    public final void qjy() {
        this.becu.blh(this.becv);
    }

    public final void aaz(int n, int n2, int n3, int n4) {
        int n5 = this.bedk[n];
        SFDeviceobject sFDeviceobject = (SFDeviceobject)this.bedg.get(n5);
        this.aaa(sFDeviceobject, n2, n3, n4);
    }

    public final SFDeviceobject bet(String string) {
        for (SFDeviceobject sFDeviceobject : this.bedg) {
            if (!sFDeviceobject.beet.equalsIgnoreCase(string)) continue;
            return sFDeviceobject;
        }
        return null;
    }

    @Override
    public final lnd qhj() {
        return this.becu.begj;
    }

    @Override
    public final String getName() {
        return this.becy;
    }

    @Override
    public final nlg getNameUtterance() {
        return new nly(this.beda);
    }

    @Override
    public final lmz bep(String string) {
        for (lmz lmz2 : this.bedi) {
            if (!lmz2.getName().equalsIgnoreCase(string)) continue;
            return lmz2;
        }
        return null;
    }

    @Override
    public String mcv() {
        return this.becy;
    }

    public void aaa(SFDeviceobject sFDeviceobject, int n, int n2, int n3) {
        assert (nfe.dwt(n3));
        sFDeviceobject.aje(n, n2);
    }
}

