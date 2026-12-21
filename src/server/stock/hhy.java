// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.hid.input.util.SFDirectInputDevice;
import spenefett.hid.input.util.SFDirectInputEvent;
import spenefett.hid.input.util.SFInputEvent;
import spenefett.hid.input.util.SFMessageInputEvent;
import spenefett.hid.util.SFHIDInterfaceMode;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.jni.SFJNStub;

public class hhy
extends hmr
implements lct {
    private final gzu hIb;
    private fbq ibJ = new fbq();
    private fbq ibK = new fbq();
    private Map ibL = kvs.cgz();
    private Map ibM = kvs.cgz();
    public SFDirectInputDevice[] ibN;
    private int ibO = 0;
    private boolean ibP;
    private boolean ibQ;

    public hhy() {
        this.hIb = gzu.bmC();
    }

    @Override
    public final void initialize() {
        super.initialize();
        int n2 = SFJNStub.getInputDeviceCount();
        this.ibN = new SFDirectInputDevice[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            SFGUID sFGUID = new SFGUID(SFJNStub.getInputDeviceGUID(i2));
            this.ibN[i2] = new SFDirectInputDevice(sFGUID);
            this.ibN[i2].dump();
        }
        this.ibP = false;
        this.ibQ = false;
        this.ibO = 0;
    }

    @Override
    public final void cleanUp() {
        this.bqq();
        this.bqk();
        this.ibN = null;
        this.ibO = 0;
        super.cleanUp();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.bqo();
        this.bqf();
    }

    public final void bqf() {
        boolean bl2 = SFJNStub.isMouseCaptured();
        if (bl2 && !this.ibQ) {
            this.ibQ = true;
        }
        this.bqj();
        this.bqn();
        if (this.ibQ && !bl2) {
            this.ibQ = bl2;
            this.t(this.ibO, Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
    }

    private final SFDirectInputDevice iS(SFGUID sFGUID) {
        int n2 = this.ibN.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!this.ibN[i2].GUID.equals(sFGUID)) continue;
            return this.ibN[i2];
        }
        assert (false);
        return null;
    }

    private final void bqg() {
        this.bqp();
    }

    private final void bqh() {
        this.bqq();
        this.bqm();
        this.bqk();
        this.bql();
        this.bqr();
        this.bqs();
    }

    public final void bjJ() {
        this.bqi();
    }

    public final void bjI() {
        this.bqi();
    }

    public final void bqi() {
        if (this.hIb.hPz.isApplicationActive() && this.hIb.bmD() != SFHIDInterfaceMode.DISABLED) {
            this.bqg();
        } else {
            this.bqh();
        }
    }

    private final void bqj() {
        SFInputEvent[] sFInputEventArray = kbq.readMessageInputEvents();
        if (sFInputEventArray == null || sFInputEventArray.length == 0) {
            return;
        }
        int n2 = sFInputEventArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.a((SFMessageInputEvent)sFInputEventArray[i2]);
        }
    }

    final void bqk() {
        int[] nArray = this.ibJ.aMh();
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            this.ibJ.sq(nArray[i2]);
            this.hIb.bs(nArray[i2], this.ibO);
        }
    }

    final void bql() {
        int[] nArray = this.ibK.aMh();
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            this.ibK.sq(nArray[i2]);
            this.hIb.i(nArray[i2], this.ibO, -1, -1);
        }
    }

    final void bqm() {
        if (this.ibP) {
            this.t(this.ibO, -1, -1);
        }
    }

    private final void a(SFMessageInputEvent sFMessageInputEvent) {
        if (!this.hIb.hPz.isApplicationActive()) {
            return;
        }
        if (this.hIb.bmD() == SFHIDInterfaceMode.DISABLED) {
            return;
        }
        this.ibO = Math.max(sFMessageInputEvent.TimeStamp, this.ibO);
        switch (sFMessageInputEvent.Message) {
            case 256: 
            case 260: {
                this.bv(sFMessageInputEvent.WParam, sFMessageInputEvent.TimeStamp);
                break;
            }
            case 257: 
            case 261: {
                this.bw(sFMessageInputEvent.WParam, sFMessageInputEvent.TimeStamp);
                break;
            }
            case 258: 
            case 259: 
            case 262: 
            case 263: {
                this.hIb.a((char)sFMessageInputEvent.WParam, sFMessageInputEvent.TimeStamp);
                break;
            }
            case 513: {
                this.k(0, sFMessageInputEvent.TimeStamp, sFMessageInputEvent.LParam & 0xFFFF, sFMessageInputEvent.LParam >> 16);
                break;
            }
            case 515: {
                this.l(0, sFMessageInputEvent.TimeStamp, sFMessageInputEvent.LParam & 0xFFFF, sFMessageInputEvent.LParam >> 16);
                break;
            }
            case 514: {
                this.m(0, sFMessageInputEvent.TimeStamp, sFMessageInputEvent.LParam & 0xFFFF, sFMessageInputEvent.LParam >> 16);
                break;
            }
            case 516: {
                this.k(0, sFMessageInputEvent.TimeStamp, sFMessageInputEvent.LParam & 0xFFFF, sFMessageInputEvent.LParam >> 16);
                break;
            }
            case 518: {
                this.l(1, sFMessageInputEvent.TimeStamp, sFMessageInputEvent.LParam & 0xFFFF, sFMessageInputEvent.LParam >> 16);
                break;
            }
            case 517: {
                this.m(1, sFMessageInputEvent.TimeStamp, sFMessageInputEvent.LParam & 0xFFFF, sFMessageInputEvent.LParam >> 16);
                break;
            }
            case 519: {
                this.k(1, sFMessageInputEvent.TimeStamp, sFMessageInputEvent.LParam & 0xFFFF, sFMessageInputEvent.LParam >> 16);
                break;
            }
            case 521: {
                this.l(1, sFMessageInputEvent.TimeStamp, sFMessageInputEvent.LParam & 0xFFFF, sFMessageInputEvent.LParam >> 16);
                break;
            }
            case 520: {
                this.m(1, sFMessageInputEvent.TimeStamp, sFMessageInputEvent.LParam & 0xFFFF, sFMessageInputEvent.LParam >> 16);
                break;
            }
            case 523: {
                this.k(3 + (sFMessageInputEvent.WParam >> 16) - 1, sFMessageInputEvent.TimeStamp, sFMessageInputEvent.LParam & 0xFFFF, sFMessageInputEvent.LParam >> 16);
                break;
            }
            case 525: {
                this.l(3 + (sFMessageInputEvent.WParam >> 16) - 1, sFMessageInputEvent.TimeStamp, sFMessageInputEvent.LParam & 0xFFFF, sFMessageInputEvent.LParam >> 16);
                break;
            }
            case 524: {
                this.m(3 + (sFMessageInputEvent.WParam >> 16) - 1, sFMessageInputEvent.TimeStamp, sFMessageInputEvent.LParam & 0xFFFF, sFMessageInputEvent.LParam >> 16);
                break;
            }
            case 512: {
                this.t(sFMessageInputEvent.TimeStamp, (short)sFMessageInputEvent.LParam, sFMessageInputEvent.LParam >> 16);
                break;
            }
            case 522: {
                this.n(sFMessageInputEvent.TimeStamp, (sFMessageInputEvent.WParam >> 16) / 120, sFMessageInputEvent.LParam & 0xFFFF, sFMessageInputEvent.LParam >> 16);
                break;
            }
        }
    }

    private final void bv(int n2, int n3) {
        if (!this.ibJ.isSet(n2)) {
            this.ibJ.set(n2);
        }
        this.hIb.br(n2, n3);
    }

    private final void bw(int n2, int n3) {
        if (this.ibJ.isSet(n2)) {
            this.ibJ.sq(n2);
            this.hIb.bs(n2, n3);
        }
    }

    private final void k(int n2, int n3, int n4, int n5) {
        if (this.ibK.isSet(n2)) {
            return;
        }
        this.ibK.set(n2);
        this.hIb.h(n2, n3, n4, n5);
    }

    private final void l(int n2, int n3, int n4, int n5) {
        if (this.ibK.isSet(n2)) {
            return;
        }
        this.ibK.set(n2);
        this.hIb.h(n2, n3, n4, n5);
    }

    private final void m(int n2, int n3, int n4, int n5) {
        if (!this.ibK.isSet(n2)) {
            return;
        }
        this.ibK.sq(n2);
        this.hIb.i(n2, n3, n4, n5);
    }

    private final void t(int n2, int n3, int n4) {
        boolean bl2;
        boolean bl3 = bl2 = this.hIb.hPz.cr(n3, n4) || this.ibQ;
        if (this.ibP != bl2) {
            this.ibP = bl2;
            if (this.ibP) {
                this.hIb.r(n2, n3, n4);
            } else {
                this.hIb.s(n2, n3, n4);
            }
        }
        if (bl2) {
            this.hIb.f(n2, n3, n4);
        }
    }

    private final void n(int n2, int n3, int n4, int n5) {
        this.hIb.j(n2, n3, n4, n5);
    }

    private final void bqn() {
        for (SFDirectInputDevice sFDirectInputDevice : this.ibN) {
            SFInputEvent[] sFInputEventArray;
            if (!sFDirectInputDevice.isAcquired() || (sFInputEventArray = sFDirectInputDevice.readInputEvents()) == null || sFInputEventArray.length == 0) continue;
            int n2 = sFInputEventArray.length;
            block4: for (int i2 = 0; i2 < n2; ++i2) {
                SFInputEvent sFInputEvent = sFInputEventArray[i2];
                sFInputEvent.DeviceGUID = sFDirectInputDevice.GUID;
                switch (sFInputEvent.Type) {
                    case 4: 
                    case 5: 
                    case 6: {
                        ((SFDirectInputEvent)sFInputEvent).Device = sFDirectInputDevice;
                        ((SFDirectInputEvent)sFInputEvent).DeviceObject = sFDirectInputDevice.DeviceObjects[((SFDirectInputEvent)sFInputEvent).DeviceObjectIndex];
                        this.a((SFDirectInputEvent)sFInputEvent);
                        continue block4;
                    }
                }
            }
        }
    }

    final void bqo() {
        if (this.hIb.hPz.isApplicationActive() && this.hIb.bmD() != SFHIDInterfaceMode.DISABLED) {
            this.bqp();
        } else {
            this.bqq();
        }
    }

    final void bqp() {
        for (int i2 = 0; i2 < this.ibN.length; ++i2) {
            int n2;
            SFDirectInputDevice sFDirectInputDevice = this.ibN[i2];
            if (!sFDirectInputDevice.isAcquired() && sFDirectInputDevice.DeviceObjects.length > 0 && (n2 = sFDirectInputDevice.acquire(false, true)) != 0) continue;
        }
    }

    final void bqq() {
        for (int i2 = 0; i2 < this.ibN.length; ++i2) {
            int n2;
            SFDirectInputDevice sFDirectInputDevice = this.ibN[i2];
            if (sFDirectInputDevice.isAcquired() && (n2 = sFDirectInputDevice.release()) != 0) continue;
        }
    }

    final void bqr() {
        for (SFGUID sFGUID : this.ibL.keySet()) {
            fbq fbq2 = (fbq)this.ibL.get(sFGUID);
            int[] nArray = fbq2.aMh();
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                fbq2.sq(nArray[i2]);
                this.b(this.iS(sFGUID), nArray[i2], this.ibO, 0);
            }
        }
    }

    final void bqs() {
    }

    private final void a(SFDirectInputEvent sFDirectInputEvent) {
        if (!this.hIb.hPz.isApplicationActive()) {
            return;
        }
        switch (sFDirectInputEvent.Type) {
            case 4: {
                fbq fbq2 = (fbq)this.ibL.get(sFDirectInputEvent.DeviceGUID);
                if (fbq2 == null) {
                    fbq2 = new fbq();
                    this.ibL.put(sFDirectInputEvent.DeviceGUID, fbq2);
                }
                if (sFDirectInputEvent.Value != 0) {
                    if (fbq2.isSet(sFDirectInputEvent.DeviceObjectIndex)) {
                        return;
                    }
                    fbq2.set(sFDirectInputEvent.DeviceObjectIndex);
                    this.a(sFDirectInputEvent.Device, sFDirectInputEvent.DeviceObjectIndex, sFDirectInputEvent.TimeStamp, sFDirectInputEvent.Sequence);
                    break;
                }
                if (!fbq2.isSet(sFDirectInputEvent.DeviceObjectIndex)) {
                    return;
                }
                fbq2.sq(sFDirectInputEvent.DeviceObjectIndex);
                this.b(sFDirectInputEvent.Device, sFDirectInputEvent.DeviceObjectIndex, sFDirectInputEvent.TimeStamp, sFDirectInputEvent.Sequence);
                break;
            }
            case 5: {
                axl axl2 = (axl)this.ibM.get(sFDirectInputEvent.DeviceGUID);
                if (axl2 == null) {
                    axl2 = new axl(1000);
                    this.ibM.put(sFDirectInputEvent.DeviceGUID, axl2);
                }
                axl2.F(sFDirectInputEvent.DeviceObjectIndex, sFDirectInputEvent.Value);
                this.a(sFDirectInputEvent.Device, sFDirectInputEvent.DeviceObjectIndex, sFDirectInputEvent.TimeStamp, sFDirectInputEvent.Sequence, axl2.gu(sFDirectInputEvent.DeviceObjectIndex));
                break;
            }
            case 6: {
                axl axl3 = (axl)this.ibM.get(sFDirectInputEvent.DeviceGUID);
                if (axl3 == null) {
                    axl3 = new axl(1000);
                    this.ibM.put(sFDirectInputEvent.DeviceGUID, axl3);
                }
                axl3.F(sFDirectInputEvent.DeviceObjectIndex, sFDirectInputEvent.Value);
                this.b(sFDirectInputEvent.Device, sFDirectInputEvent.DeviceObjectIndex, sFDirectInputEvent.TimeStamp, sFDirectInputEvent.Sequence, axl3.gu(sFDirectInputEvent.DeviceObjectIndex));
                break;
            }
        }
    }

    private final void a(SFDirectInputDevice sFDirectInputDevice, int n2, int n3, int n4) {
        String string = iym.a(sFDirectInputDevice, n2);
        if (string == null) {
            string = iym.b(sFDirectInputDevice, n2);
        }
        this.hIb.hPB.f(string, n3, n4);
    }

    private final void b(SFDirectInputDevice sFDirectInputDevice, int n2, int n3, int n4) {
        String string = iym.a(sFDirectInputDevice, n2);
        if (string == null) {
            string = iym.b(sFDirectInputDevice, n2);
        }
        this.hIb.hPB.g(string, n3, n4);
    }

    private final void a(SFDirectInputDevice sFDirectInputDevice, int n2, int n3, int n4, float f2) {
        String string = iym.a(sFDirectInputDevice, n2);
        if (string == null) {
            string = iym.b(sFDirectInputDevice, n2);
        }
        this.hIb.hPB.a(string, n3, n4, f2);
    }

    private final void b(SFDirectInputDevice sFDirectInputDevice, int n2, int n3, int n4, float f2) {
        String string = iym.a(sFDirectInputDevice, n2);
        if (string == null) {
            string = iym.b(sFDirectInputDevice, n2);
        }
        this.hIb.hPB.b(string, n3, n4, f2);
    }
}

