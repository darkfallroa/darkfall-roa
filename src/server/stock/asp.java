// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import spenefett.input.SFInputDeviceInfo;
import spenefett.input.SFInputDeviceObject;
import spenefett.input.framework.action.SFModifierOfAction;
import spenefett.util.SFGUID;

public class asp {
    protected static final hlf gJ = hlf.ioy;
    public final dsu JP;
    private final kki bao;
    private final kki bap;
    private final Map baq = new HashMap();
    private final Map bar = new HashMap();
    private final eys bas = new eys();
    private final List bat = new ArrayList();
    public final Collection bau = Collections.unmodifiableCollection(this.bat);
    public final Collection bav = eoq.a(this.bau, fsu.class);
    public final ljw baw;
    public final bpw bax;
    public final asx bay;
    public final jmb baz;
    private final aps baA = new kpg(this);
    private final aps baB = new kph(this);
    private final aps baC = new kpc(this);
    private final aps baD = new kpf(this);
    private final aps baE = new kpb(this);
    private final aps baF = new kpa(this);
    private final aps baG = new kox(this);
    private final aps baH = new kow(this);
    private final aps baI = new kov(this);
    private final aps baJ = new keq(this);
    public final jav baK = new ker(this);
    private boolean bO;
    private aps baL;
    private aps baM;
    private int baN;
    private int baO;
    private int baP;
    private int baQ;
    private int baR;
    private int baS;
    private int baT;
    private boolean baU;

    public final void b(double d2, double d3, int n2) {
        this.bax.UQ();
        if (this.baU) {
            this.baU = false;
            this.bas.aKM();
        }
    }

    public asp(dsu dsu2, kki kki2, kki kki3, gbe[] gbeArray) {
        this.JP = dsu2;
        this.bao = kki2;
        this.bap = kki3;
        this.bap.dIH.a(true, gbv.class, this.baA);
        this.bap.dIH.a(true, fpn.class, this.baB);
        this.bap.dIH.a(true, azr.class, this.baC);
        this.bap.dIH.a(true, kqy.class, this.baD);
        this.bap.dIH.a(true, cct.class, this.baF);
        this.bap.dIH.a(true, ima.class, this.baG);
        this.bap.dIH.a(true, bnj.class, this.baE);
        this.bao.dIH.a(true, ish.class, this.baH);
        Object object = gqf.l(this.bap.kyT);
        ((gqf)object).vk(127);
        this.bap.kyU.l(object);
        object = new HashMap();
        ljw ljw2 = null;
        bpw bpw2 = null;
        asx asx2 = null;
        jmb jmb2 = null;
        for (gbe gbe2 : gbeArray) {
            SFInputDeviceInfo sFInputDeviceInfo = gbe2.hcD;
            String string = this.fM(sFInputDeviceInfo.getType());
            Object object2 = (Integer)object.get(string);
            if (object2 == null) {
                object.put(string, new Integer(1));
            } else {
                object2 = new Integer((Integer)object2 + 1);
                string = string + object2;
            }
            object2 = null;
            switch (sFInputDeviceInfo.getType()) {
                case 255: {
                    if (jmb2 != null) break;
                    jmb2 = new jmb(this, sFInputDeviceInfo.getGUID(), this.baJ);
                    object2 = jmb2;
                    break;
                }
                case 18: {
                    if (bpw2 != null) break;
                    bpw2 = new bpw(this.JP, this, sFInputDeviceInfo.getGUID(), this.baI, string, sFInputDeviceInfo.getName(), sFInputDeviceInfo.getProductName(), sFInputDeviceInfo.getUsagePage(), sFInputDeviceInfo.getUsage(), sFInputDeviceInfo.getType(), gbe2.hcE);
                    object2 = bpw2;
                    break;
                }
                case 19: {
                    if (ljw2 != null) break;
                    ljw2 = new ljw(this, sFInputDeviceInfo.getGUID(), this.baI, string, sFInputDeviceInfo.getName(), sFInputDeviceInfo.getProductName(), sFInputDeviceInfo.getUsagePage(), sFInputDeviceInfo.getUsage(), sFInputDeviceInfo.getType(), gbe2.hcE);
                    object2 = ljw2;
                    break;
                }
                case 20: {
                    if (asx2 != null) break;
                    asx2 = new asx(this, sFInputDeviceInfo.getGUID(), this.baI, string, sFInputDeviceInfo.getName(), sFInputDeviceInfo.getProductName(), sFInputDeviceInfo.getUsagePage(), sFInputDeviceInfo.getUsage(), sFInputDeviceInfo.getType(), gbe2.hcE);
                    object2 = asx2;
                    break;
                }
            }
            if (object2 == null) {
                object2 = new fsu(this, sFInputDeviceInfo.getGUID(), this.baI, string, sFInputDeviceInfo.getName(), sFInputDeviceInfo.getProductName(), sFInputDeviceInfo.getUsagePage(), sFInputDeviceInfo.getUsage(), sFInputDeviceInfo.getType(), gbe2.hcE);
            }
            assert (this.baq.get(sFInputDeviceInfo.getGUID()) == null);
            this.baq.put(sFInputDeviceInfo.getGUID(), object2);
            this.bat.add(object2);
            this.bW(sFInputDeviceInfo.getGUID());
        }
        this.baw = ljw2;
        this.bax = bpw2;
        this.bay = asx2;
        this.baz = jmb2;
        this.bO = true;
        if (this.baw != null) {
            for (SFModifierOfAction sFModifierOfAction : SFModifierOfAction.ListOfValue) {
                lgq lgq2 = this.baw.jD(sFModifierOfAction.Name);
                assert (!this.bar.containsKey(lgq2));
                this.bar.put(lgq2, sFModifierOfAction);
            }
        }
    }

    public final void dispose() {
        assert (this.bO);
        for (dri dri2 : this.baq.values()) {
            dri2.dispose();
        }
        this.baq.clear();
        this.bO = false;
    }

    public final gve Dp() {
        return this.bas;
    }

    public boolean isInitialized() {
        return this.bO;
    }

    public final void a(SFGUID sFGUID, boolean bl2, int[] nArray) {
        assert (this.bO);
        assert (nArray != null);
        eev eev2 = eev.h(this.bap.kyT);
        eev2.setBufferSize(4096);
        eev2.dw(sFGUID);
        eev2.s(nArray);
        eev2.gH(bl2);
        eev2.gI(true);
        this.bap.kyU.l(eev2);
    }

    public final void bV(SFGUID sFGUID) {
        assert (this.bO);
        fyk fyk2 = fyk.i(this.bap.kyT);
        fyk2.dw(sFGUID);
        this.bap.kyU.l(fyk2);
    }

    public final void b(boolean bl2, aps aps2) {
        assert (this.bO);
        if (bl2) {
            assert (this.baL == null);
            this.baL = aps2;
        } else {
            assert (this.baL == aps2);
            this.baL = null;
        }
    }

    public final void c(boolean bl2, aps aps2) {
        assert (this.bO);
        if (bl2) {
            assert (this.baM == null);
            this.baM = aps2;
        } else {
            assert (this.baM == aps2);
            this.baM = null;
        }
    }

    public final fsu cF(String string) {
        assert (this.bO);
        for (dri dri2 : this.bat) {
            fsu fsu2;
            if (!(dri2 instanceof fsu) || !(fsu2 = (fsu)dri2).getName().equals(string)) continue;
            return fsu2;
        }
        return null;
    }

    public final void a(gac gac2) {
        dri dri2 = (dri)this.baq.get(gac2.Td());
        if (gac2.getErrorCode() != 0) {
            return;
        }
        if (gac2.aZU().length == 0) {
            return;
        }
        this.a((fsu)dri2, gac2.aZU());
    }

    private final void a(fsu fsu2, SFInputDeviceObject[] sFInputDeviceObjectArray) {
        for (int i2 = 0; i2 < sFInputDeviceObjectArray.length; ++i2) {
            doa doa2 = (doa)fsu2.gRm.get(i2);
            if (!(doa2 instanceof akk)) continue;
            akk akk2 = (akk)doa2;
            int n2 = sFInputDeviceObjectArray[i2].getGranularity();
            if (n2 == 0) continue;
            akk2.setGranularity(n2);
        }
    }

    private String fM(int n2) {
        switch (n2) {
            case 17: {
                return "Device";
            }
            case 18: {
                return "Mouse";
            }
            case 19: {
                return "Keyboard";
            }
            case 20: {
                return "Joystick";
            }
            case 21: {
                return "Gamepad";
            }
            case 22: {
                return "Driving";
            }
            case 23: {
                return "Flight";
            }
            case 24: {
                return "FirstPerson";
            }
            case 25: {
                return "DeviceCtrl";
            }
            case 26: {
                return "ScreenPointer";
            }
            case 27: {
                return "Remote";
            }
            case 28: {
                return "Supplemental";
            }
        }
        return "Unknown_" + n2;
    }

    private String fN(int n2) {
        switch (n2) {
            case 0: {
                return "Unknown";
            }
            case 1: {
                return "X Axis";
            }
            case 2: {
                return "Y Axis";
            }
            case 3: {
                return "Z Axis";
            }
            case 4: {
                return "RX Axis";
            }
            case 5: {
                return "RY Axis";
            }
            case 6: {
                return "RZ Axis";
            }
            case 7: {
                return "Slider";
            }
            case 8: {
                return "Button";
            }
            case 9: {
                return "Key";
            }
            case 10: {
                return "Pov";
            }
        }
        return "Unknown_" + n2;
    }

    private String l(int n2, String string) {
        return String.format("%" + n2 + "s", string);
    }

    private String z(int n2, int n3) {
        return String.format("%" + n2 + "s", Integer.toString(n3));
    }

    private void bW(SFGUID sFGUID) {
        kbl kbl2 = kbl.o(this.bap.kyT);
        kbl2.dw(sFGUID);
        kbl2.gw(255);
        kbl2.gx(0);
        kbl2.a(SFGUID.DUMMY_GUID);
        this.bap.kyU.l(kbl2);
    }

    static /* synthetic */ int a(asp asp2, int n2) {
        asp2.baT = n2;
        return asp2.baT;
    }

    static /* synthetic */ int b(asp asp2, int n2) {
        asp2.baN = n2;
        return asp2.baN;
    }

    static /* synthetic */ int c(asp asp2, int n2) {
        asp2.baO = n2;
        return asp2.baO;
    }

    static /* synthetic */ int d(asp asp2, int n2) {
        asp2.baQ = n2;
        return asp2.baQ;
    }

    static /* synthetic */ int e(asp asp2, int n2) {
        asp2.baS = n2;
        return asp2.baS;
    }

    static /* synthetic */ int f(asp asp2, int n2) {
        asp2.baR = n2;
        return asp2.baR;
    }

    static /* synthetic */ int g(asp asp2, int n2) {
        asp2.baP = n2;
        return asp2.baP;
    }

    static /* synthetic */ Map a(asp asp2) {
        return asp2.baq;
    }

    static /* synthetic */ kki b(asp asp2) {
        return asp2.bap;
    }

    static /* synthetic */ boolean a(asp asp2, boolean bl2) {
        asp2.baU = bl2;
        return asp2.baU;
    }

    static /* synthetic */ kki c(asp asp2) {
        return asp2.bao;
    }

    static /* synthetic */ int d(asp asp2) {
        return asp2.baN;
    }

    static /* synthetic */ int e(asp asp2) {
        return asp2.baO;
    }

    static /* synthetic */ int f(asp asp2) {
        return asp2.baP;
    }

    static /* synthetic */ int g(asp asp2) {
        return asp2.baQ;
    }

    static /* synthetic */ int h(asp asp2) {
        return asp2.baR;
    }

    static /* synthetic */ int i(asp asp2) {
        return asp2.baS;
    }

    static /* synthetic */ int j(asp asp2) {
        return asp2.baT;
    }

    static /* synthetic */ aps k(asp asp2) {
        return asp2.baL;
    }

    static /* synthetic */ aps l(asp asp2) {
        return asp2.baM;
    }

    static /* synthetic */ boolean m(asp asp2) {
        return asp2.bO;
    }

    static /* synthetic */ List n(asp asp2) {
        return asp2.bat;
    }

    static /* synthetic */ Map o(asp asp2) {
        return asp2.bar;
    }
}

