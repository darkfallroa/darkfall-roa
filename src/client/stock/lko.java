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

public class lko
extends liq
implements cgj {
    private final lio bcme;
    private lkr bcmf = new lkr();
    private lkr bcmg = new lkr();
    private Map bcmh = ner.rzk();
    private Map bcmi = ner.rzk();
    public SFDirectInputDevice[] bcmj;
    private int bcmk = 0;
    private boolean bcml;
    private boolean bcmm;

    public lko() {
        this.bcme = lio.pzf();
    }

    @Override
    public final void initialize() {
        super.initialize();
        int n = SFJNStub.getInputDeviceCount();
        this.bcmj = new SFDirectInputDevice[n];
        for (int i = 0; i < n; ++i) {
            SFGUID sFGUID = new SFGUID(SFJNStub.getInputDeviceGUID(i));
            this.bcmj[i] = new SFDirectInputDevice(sFGUID);
            this.bcmj[i].dump();
        }
        this.bcml = false;
        this.bcmm = false;
        this.bcmk = 0;
    }

    @Override
    public final void cleanUp() {
        this.qfd();
        this.qex();
        this.bcmj = null;
        this.bcmk = 0;
        super.cleanUp();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.qfb();
        this.qeq();
    }

    public final void qeq() {
        boolean bl = SFJNStub.isMouseCaptured();
        if (bl && !this.bcmm) {
            this.bcmm = true;
        }
        this.qew();
        this.qfa();
        if (this.bcmm && !bl) {
            this.bcmm = bl;
            this.abf(this.bcmk, Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
    }

    private final SFDirectInputDevice blb(SFGUID sFGUID) {
        int n = this.bcmj.length;
        for (int i = 0; i < n; ++i) {
            if (!this.bcmj[i].GUID.equals(sFGUID)) continue;
            return this.bcmj[i];
        }
        assert (false);
        return null;
    }

    private final void qer() {
        this.qfc();
    }

    private final void qes() {
        this.qfd();
        this.qez();
        this.qex();
        this.qey();
        this.qfe();
        this.qff();
    }

    public final void qet() {
        this.qev();
    }

    public final void qeu() {
        this.qev();
    }

    public final void qev() {
        if (this.bcme.bcek.pzm() && this.bcme.pzg() != SFHIDInterfaceMode.DISABLED) {
            this.qer();
        } else {
            this.qes();
        }
    }

    private final void qew() {
        SFInputEvent[] sFInputEventArray = lir.readMessageInputEvents();
        if (sFInputEventArray == null || sFInputEventArray.length == 0) {
            return;
        }
        int n = sFInputEventArray.length;
        for (int i = 0; i < n; ++i) {
            this.aaa((SFMessageInputEvent)sFInputEventArray[i]);
        }
    }

    final void qex() {
        int[] nArray = this.bcmf.qfh();
        for (int i = 0; i < nArray.length; ++i) {
            this.bcmf.dkb(nArray[i]);
            this.bcme.ait(nArray[i], this.bcmk);
        }
    }

    final void qey() {
        int[] nArray = this.bcmg.qfh();
        for (int i = 0; i < nArray.length; ++i) {
            this.bcmg.dkb(nArray[i]);
            this.bcme.aar(nArray[i], this.bcmk, -1, -1);
        }
    }

    final void qez() {
        if (this.bcml) {
            this.abf(this.bcmk, -1, -1);
        }
    }

    private final void aaa(SFMessageInputEvent sFMessageInputEvent) {
        if (!this.bcme.bcek.pzm()) {
            return;
        }
        if (this.bcme.pzg() == SFHIDInterfaceMode.DISABLED) {
            return;
        }
        this.bcmk = Math.max(sFMessageInputEvent.TimeStamp, this.bcmk);
        switch (sFMessageInputEvent.Message) {
            case 256: 
            case 260: {
                this.aiz(sFMessageInputEvent.WParam, sFMessageInputEvent.TimeStamp);
                break;
            }
            case 257: 
            case 261: {
                this.aja(sFMessageInputEvent.WParam, sFMessageInputEvent.TimeStamp);
                break;
            }
            case 258: 
            case 259: 
            case 262: 
            case 263: {
                this.bcme.aab((char)sFMessageInputEvent.WParam, sFMessageInputEvent.TimeStamp);
                break;
            }
            case 513: {
                this.aav(0, sFMessageInputEvent.TimeStamp, sFMessageInputEvent.LParam & 0xFFFF, sFMessageInputEvent.LParam >> 16);
                break;
            }
            case 515: {
                this.aaw(0, sFMessageInputEvent.TimeStamp, sFMessageInputEvent.LParam & 0xFFFF, sFMessageInputEvent.LParam >> 16);
                break;
            }
            case 514: {
                this.aax(0, sFMessageInputEvent.TimeStamp, sFMessageInputEvent.LParam & 0xFFFF, sFMessageInputEvent.LParam >> 16);
                break;
            }
            case 516: {
                this.aav(0, sFMessageInputEvent.TimeStamp, sFMessageInputEvent.LParam & 0xFFFF, sFMessageInputEvent.LParam >> 16);
                break;
            }
            case 518: {
                this.aaw(1, sFMessageInputEvent.TimeStamp, sFMessageInputEvent.LParam & 0xFFFF, sFMessageInputEvent.LParam >> 16);
                break;
            }
            case 517: {
                this.aax(1, sFMessageInputEvent.TimeStamp, sFMessageInputEvent.LParam & 0xFFFF, sFMessageInputEvent.LParam >> 16);
                break;
            }
            case 519: {
                this.aav(1, sFMessageInputEvent.TimeStamp, sFMessageInputEvent.LParam & 0xFFFF, sFMessageInputEvent.LParam >> 16);
                break;
            }
            case 521: {
                this.aaw(1, sFMessageInputEvent.TimeStamp, sFMessageInputEvent.LParam & 0xFFFF, sFMessageInputEvent.LParam >> 16);
                break;
            }
            case 520: {
                this.aax(1, sFMessageInputEvent.TimeStamp, sFMessageInputEvent.LParam & 0xFFFF, sFMessageInputEvent.LParam >> 16);
                break;
            }
            case 523: {
                this.aav(3 + (sFMessageInputEvent.WParam >> 16) - 1, sFMessageInputEvent.TimeStamp, sFMessageInputEvent.LParam & 0xFFFF, sFMessageInputEvent.LParam >> 16);
                break;
            }
            case 525: {
                this.aaw(3 + (sFMessageInputEvent.WParam >> 16) - 1, sFMessageInputEvent.TimeStamp, sFMessageInputEvent.LParam & 0xFFFF, sFMessageInputEvent.LParam >> 16);
                break;
            }
            case 524: {
                this.aax(3 + (sFMessageInputEvent.WParam >> 16) - 1, sFMessageInputEvent.TimeStamp, sFMessageInputEvent.LParam & 0xFFFF, sFMessageInputEvent.LParam >> 16);
                break;
            }
            case 512: {
                this.abf(sFMessageInputEvent.TimeStamp, (short)sFMessageInputEvent.LParam, sFMessageInputEvent.LParam >> 16);
                break;
            }
            case 522: {
                this.aay(sFMessageInputEvent.TimeStamp, (sFMessageInputEvent.WParam >> 16) / 120, sFMessageInputEvent.LParam & 0xFFFF, sFMessageInputEvent.LParam >> 16);
                break;
            }
        }
    }

    private final void aiz(int n, int n2) {
        if (!this.bcmf.dkc(n)) {
            this.bcmf.dka(n);
        }
        this.bcme.ais(n, n2);
    }

    private final void aja(int n, int n2) {
        if (this.bcmf.dkc(n)) {
            this.bcmf.dkb(n);
            this.bcme.ait(n, n2);
        }
    }

    private final void aav(int n, int n2, int n3, int n4) {
        if (this.bcmg.dkc(n)) {
            return;
        }
        this.bcmg.dka(n);
        this.bcme.aaq(n, n2, n3, n4);
    }

    private final void aaw(int n, int n2, int n3, int n4) {
        if (this.bcmg.dkc(n)) {
            return;
        }
        this.bcmg.dka(n);
        this.bcme.aaq(n, n2, n3, n4);
    }

    private final void aax(int n, int n2, int n3, int n4) {
        if (!this.bcmg.dkc(n)) {
            return;
        }
        this.bcmg.dkb(n);
        this.bcme.aar(n, n2, n3, n4);
    }

    private final void abf(int n, int n2, int n3) {
        boolean bl;
        boolean bl2 = bl = this.bcme.bcek.aiv(n2, n3) || this.bcmm;
        if (this.bcml != bl) {
            this.bcml = bl;
            if (this.bcml) {
                this.bcme.aba(n, n2, n3);
            } else {
                this.bcme.abb(n, n2, n3);
            }
        }
        if (bl) {
            this.bcme.aaz(n, n2, n3);
        }
    }

    private final void aay(int n, int n2, int n3, int n4) {
        this.bcme.aas(n, n2, n3, n4);
    }

    private final void qfa() {
        for (SFDirectInputDevice sFDirectInputDevice : this.bcmj) {
            SFInputEvent[] sFInputEventArray;
            if (!sFDirectInputDevice.isAcquired() || (sFInputEventArray = sFDirectInputDevice.readInputEvents()) == null || sFInputEventArray.length == 0) continue;
            int n = sFInputEventArray.length;
            block4: for (int i = 0; i < n; ++i) {
                SFInputEvent sFInputEvent = sFInputEventArray[i];
                sFInputEvent.DeviceGUID = sFDirectInputDevice.GUID;
                switch (sFInputEvent.Type) {
                    case 4: 
                    case 5: 
                    case 6: {
                        ((SFDirectInputEvent)sFInputEvent).Device = sFDirectInputDevice;
                        ((SFDirectInputEvent)sFInputEvent).DeviceObject = sFDirectInputDevice.DeviceObjects[((SFDirectInputEvent)sFInputEvent).DeviceObjectIndex];
                        this.aaa((SFDirectInputEvent)sFInputEvent);
                        continue block4;
                    }
                }
            }
        }
    }

    final void qfb() {
        if (this.bcme.bcek.pzm() && this.bcme.pzg() != SFHIDInterfaceMode.DISABLED) {
            this.qfc();
        } else {
            this.qfd();
        }
    }

    final void qfc() {
        for (int i = 0; i < this.bcmj.length; ++i) {
            int n;
            SFDirectInputDevice sFDirectInputDevice = this.bcmj[i];
            if (!sFDirectInputDevice.isAcquired() && sFDirectInputDevice.DeviceObjects.length > 0 && (n = sFDirectInputDevice.acquire(false, true)) != 0) continue;
        }
    }

    final void qfd() {
        for (int i = 0; i < this.bcmj.length; ++i) {
            int n;
            SFDirectInputDevice sFDirectInputDevice = this.bcmj[i];
            if (sFDirectInputDevice.isAcquired() && (n = sFDirectInputDevice.release()) != 0) continue;
        }
    }

    final void qfe() {
        for (SFGUID sFGUID : this.bcmh.keySet()) {
            lkr lkr2 = (lkr)this.bcmh.get(sFGUID);
            int[] nArray = lkr2.qfh();
            for (int i = 0; i < nArray.length; ++i) {
                lkr2.dkb(nArray[i]);
                this.aab(this.blb(sFGUID), nArray[i], this.bcmk, 0);
            }
        }
    }

    final void qff() {
    }

    private final void aaa(SFDirectInputEvent sFDirectInputEvent) {
        if (!this.bcme.bcek.pzm()) {
            return;
        }
        switch (sFDirectInputEvent.Type) {
            case 4: {
                lkr lkr2 = (lkr)this.bcmh.get(sFDirectInputEvent.DeviceGUID);
                if (lkr2 == null) {
                    lkr2 = new lkr();
                    this.bcmh.put(sFDirectInputEvent.DeviceGUID, lkr2);
                }
                if (sFDirectInputEvent.Value != 0) {
                    if (lkr2.dkc(sFDirectInputEvent.DeviceObjectIndex)) {
                        return;
                    }
                    lkr2.dka(sFDirectInputEvent.DeviceObjectIndex);
                    this.aaa(sFDirectInputEvent.Device, sFDirectInputEvent.DeviceObjectIndex, sFDirectInputEvent.TimeStamp, sFDirectInputEvent.Sequence);
                    break;
                }
                if (!lkr2.dkc(sFDirectInputEvent.DeviceObjectIndex)) {
                    return;
                }
                lkr2.dkb(sFDirectInputEvent.DeviceObjectIndex);
                this.aab(sFDirectInputEvent.Device, sFDirectInputEvent.DeviceObjectIndex, sFDirectInputEvent.TimeStamp, sFDirectInputEvent.Sequence);
                break;
            }
            case 5: {
                lkp lkp2 = (lkp)this.bcmi.get(sFDirectInputEvent.DeviceGUID);
                if (lkp2 == null) {
                    lkp2 = new lkp(1000);
                    this.bcmi.put(sFDirectInputEvent.DeviceGUID, lkp2);
                }
                lkp2.ajb(sFDirectInputEvent.DeviceObjectIndex, sFDirectInputEvent.Value);
                this.aaa(sFDirectInputEvent.Device, sFDirectInputEvent.DeviceObjectIndex, sFDirectInputEvent.TimeStamp, sFDirectInputEvent.Sequence, lkp2.djy(sFDirectInputEvent.DeviceObjectIndex));
                break;
            }
            case 6: {
                lkp lkp3 = (lkp)this.bcmi.get(sFDirectInputEvent.DeviceGUID);
                if (lkp3 == null) {
                    lkp3 = new lkp(1000);
                    this.bcmi.put(sFDirectInputEvent.DeviceGUID, lkp3);
                }
                lkp3.ajb(sFDirectInputEvent.DeviceObjectIndex, sFDirectInputEvent.Value);
                this.aab(sFDirectInputEvent.Device, sFDirectInputEvent.DeviceObjectIndex, sFDirectInputEvent.TimeStamp, sFDirectInputEvent.Sequence, lkp3.djy(sFDirectInputEvent.DeviceObjectIndex));
                break;
            }
        }
    }

    private final void aaa(SFDirectInputDevice sFDirectInputDevice, int n, int n2, int n3) {
        String string = lks.aaa(sFDirectInputDevice, n);
        if (string == null) {
            string = lks.aab(sFDirectInputDevice, n);
        }
        this.bcme.bcem.aak(string, n2, n3);
    }

    private final void aab(SFDirectInputDevice sFDirectInputDevice, int n, int n2, int n3) {
        String string = lks.aaa(sFDirectInputDevice, n);
        if (string == null) {
            string = lks.aab(sFDirectInputDevice, n);
        }
        this.bcme.bcem.aal(string, n2, n3);
    }

    private final void aaa(SFDirectInputDevice sFDirectInputDevice, int n, int n2, int n3, float f) {
        String string = lks.aaa(sFDirectInputDevice, n);
        if (string == null) {
            string = lks.aab(sFDirectInputDevice, n);
        }
        this.bcme.bcem.aaa(string, n2, n3, f);
    }

    private final void aab(SFDirectInputDevice sFDirectInputDevice, int n, int n2, int n3, float f) {
        String string = lks.aaa(sFDirectInputDevice, n);
        if (string == null) {
            string = lks.aab(sFDirectInputDevice, n);
        }
        this.bcme.bcem.aab(string, n2, n3, f);
    }
}

