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
import spenefett.input.spenefett.SFDeviceDirectInput;
import spenefett.input.spenefett.SFDeviceobject;
import spenefett.util.SFGUID;

public class lpe {
    protected static final llk befl = llk.bdbh;
    public final nde befm;
    final njj befn;
    final njj befo;
    final Map befp = new HashMap();
    final Map befq = new HashMap();
    private final nfo befr = new nfo();
    final List befs = new ArrayList();
    public final Collection beft = Collections.unmodifiableCollection(this.befs);
    public final Collection befu = nle.aaa(this.beft, SFDeviceDirectInput.class);
    public final lor befv;
    public final los befw;
    public final loq befx;
    public final lov befy;
    private final ndf befz = new lpf(this);
    private final ndf bega = new lpi(this);
    private final ndf begb = new lpj(this);
    private final ndf begc = new lpk(this);
    private final ndf begd = new lpl(this);
    private final ndf bege = new lpm(this);
    private final ndf begf = new lpn(this);
    private final ndf begg = new lpo(this);
    private final ndf begh = new lpp(this);
    private final ndf begi = new lpg(this);
    public final lnd begj = new lph(this);
    boolean amkw;
    ndf begk;
    ndf begl;
    int aido;
    int aidp;
    int aidq;
    int aidr;
    int aids;
    int aidt;
    int begm;
    boolean begn;

    public final void aae(double d, double d2, int n) {
        this.befw.qka();
        if (this.begn) {
            this.begn = false;
            this.befr.say();
        }
    }

    public lpe(nde nde2, njj njj2, njj njj3, lpq[] lpqArray) {
        this.befm = nde2;
        this.befn = njj2;
        this.befo = njj3;
        this.befo.btpz.aab(true, lql.class, this.befz);
        this.befo.btpz.aab(true, lqb.class, this.bega);
        this.befo.btpz.aab(true, lqd.class, this.begb);
        this.befo.btpz.aab(true, lqk.class, this.begc);
        this.befo.btpz.aab(true, lqf.class, this.bege);
        this.befo.btpz.aab(true, lqg.class, this.begf);
        this.befo.btpz.aab(true, lqh.class, this.begd);
        this.befn.btpz.aab(true, fsz.class, this.begg);
        Object object = lqa.aao(this.befo.btqa);
        ((lqa)object).dlb(127);
        this.befo.btqb.aah(object);
        object = new HashMap();
        lor lor2 = null;
        los los2 = null;
        loq loq2 = null;
        lov lov2 = null;
        for (lpq lpq2 : lpqArray) {
            SFInputDeviceInfo sFInputDeviceInfo = lpq2.behg;
            Object object2 = this.dkv(sFInputDeviceInfo.getType());
            Object object3 = (Integer)object.get(object2);
            if (object3 == null) {
                object.put(object2, new Integer(1));
            } else {
                object3 = new Integer((Integer)object3 + 1);
                object2 = (String)object2 + (Integer)object3;
            }
            object3 = null;
            switch (sFInputDeviceInfo.getType()) {
                case 255: {
                    if (lov2 != null) break;
                    lov2 = new lov(this, sFInputDeviceInfo.getGUID(), this.begi);
                    object3 = lov2;
                    break;
                }
                case 18: {
                    if (los2 != null) break;
                    los2 = new los(this.befm, this, sFInputDeviceInfo.getGUID(), this.begh, (String)object2, sFInputDeviceInfo.getName(), sFInputDeviceInfo.getProductName(), sFInputDeviceInfo.getUsagePage(), sFInputDeviceInfo.getUsage(), sFInputDeviceInfo.getType(), lpq2.behh);
                    object3 = los2;
                    break;
                }
                case 19: {
                    if (lor2 != null) break;
                    lor2 = new lor(this, sFInputDeviceInfo.getGUID(), this.begh, (String)object2, sFInputDeviceInfo.getName(), sFInputDeviceInfo.getProductName(), sFInputDeviceInfo.getUsagePage(), sFInputDeviceInfo.getUsage(), sFInputDeviceInfo.getType(), lpq2.behh);
                    object3 = lor2;
                    break;
                }
                case 20: {
                    if (loq2 != null) break;
                    loq2 = new loq(this, sFInputDeviceInfo.getGUID(), this.begh, (String)object2, sFInputDeviceInfo.getName(), sFInputDeviceInfo.getProductName(), sFInputDeviceInfo.getUsagePage(), sFInputDeviceInfo.getUsage(), sFInputDeviceInfo.getType(), lpq2.behh);
                    object3 = loq2;
                    break;
                }
            }
            if (object3 == null) {
                object3 = new SFDeviceDirectInput(this, sFInputDeviceInfo.getGUID(), this.begh, (String)object2, sFInputDeviceInfo.getName(), sFInputDeviceInfo.getProductName(), sFInputDeviceInfo.getUsagePage(), sFInputDeviceInfo.getUsage(), sFInputDeviceInfo.getType(), lpq2.behh);
            }
            assert (this.befp.get(sFInputDeviceInfo.getGUID()) == null);
            this.befp.put(sFInputDeviceInfo.getGUID(), object3);
            this.befs.add(object3);
            this.bli(sFInputDeviceInfo.getGUID());
        }
        this.befv = lor2;
        this.befw = los2;
        this.befx = loq2;
        this.befy = lov2;
        this.amkw = true;
        if (this.befv != null) {
            for (SFModifierOfAction sFModifierOfAction : SFModifierOfAction.ListOfValue) {
                lmz lmz2 = this.befv.bep(sFModifierOfAction.Name);
                assert (!this.befq.containsKey(lmz2));
                this.befq.put(lmz2, sFModifierOfAction);
            }
        }
    }

    public final void qko() {
        assert (this.amkw);
        for (lop lop2 : this.befp.values()) {
            lop2.qjt();
        }
        this.befp.clear();
        this.amkw = false;
    }

    public final ndi qkp() {
        return this.befr;
    }

    public boolean isInitialized() {
        return this.amkw;
    }

    public final void aaa(SFGUID sFGUID, boolean bl, int[] nArray) {
        assert (this.amkw);
        assert (nArray != null);
        lpr lpr2 = lpr.aak(this.befo.btqa);
        lpr2.dkx(4096);
        lpr2.blj(sFGUID);
        lpr2.acs(nArray);
        lpr2.bik(bl);
        lpr2.bil(true);
        this.befo.btqb.aah(lpr2);
    }

    public final void blh(SFGUID sFGUID) {
        assert (this.amkw);
        lpt lpt2 = lpt.aal(this.befo.btqa);
        lpt2.blj(sFGUID);
        this.befo.btqb.aah(lpt2);
    }

    public final void aab(boolean bl, ndf ndf2) {
        assert (this.amkw);
        if (bl) {
            assert (this.begk == null);
            this.begk = ndf2;
        } else {
            assert (this.begk == ndf2);
            this.begk = null;
        }
    }

    public final void aac(boolean bl, ndf ndf2) {
        assert (this.amkw);
        if (bl) {
            assert (this.begl == null);
            this.begl = ndf2;
        } else {
            assert (this.begl == ndf2);
            this.begl = null;
        }
    }

    public final SFDeviceDirectInput beu(String string) {
        assert (this.amkw);
        for (lop lop2 : this.befs) {
            SFDeviceDirectInput sFDeviceDirectInput;
            if (!(lop2 instanceof SFDeviceDirectInput) || !(sFDeviceDirectInput = (SFDeviceDirectInput)lop2).getName().equals(string)) continue;
            return sFDeviceDirectInput;
        }
        return null;
    }

    public final void aac(lqc lqc2) {
        lop lop2 = (lop)this.befp.get(lqc2.qks());
        if (lqc2.lrj() != 0) {
            return;
        }
        if (lqc2.qky().length == 0) {
            return;
        }
        this.aaa((SFDeviceDirectInput)lop2, lqc2.qky());
    }

    private final void aaa(SFDeviceDirectInput sFDeviceDirectInput, SFInputDeviceObject[] sFInputDeviceObjectArray) {
        for (int i = 0; i < sFInputDeviceObjectArray.length; ++i) {
            SFDeviceobject sFDeviceobject = (SFDeviceobject)sFDeviceDirectInput.bedh.get(i);
            if (!(sFDeviceobject instanceof lox)) continue;
            lox lox2 = (lox)sFDeviceobject;
            int n = sFInputDeviceObjectArray[i].getGranularity();
            if (n == 0) continue;
            lox2.dku(n);
        }
    }

    private String dkv(int n) {
        switch (n) {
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
        return "Unknown_" + n;
    }

    private String dkw(int n) {
        switch (n) {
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
        return "Unknown_" + n;
    }

    private String abd(int n, String string) {
        return String.format("%" + n + "s", string);
    }

    private String ajg(int n, int n2) {
        return String.format("%" + n + "s", Integer.toString(n2));
    }

    private void bli(SFGUID sFGUID) {
        lpz lpz2 = lpz.aan(this.befo.btqa);
        lpz2.blj(sFGUID);
        lpz2.dkz(255);
        lpz2.dla(0);
        lpz2.bll(SFGUID.DUMMY_GUID);
        this.befo.btqb.aah(lpz2);
    }
}

