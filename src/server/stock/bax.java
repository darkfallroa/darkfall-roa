// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.List;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFPersistence;

public class bax
implements djv {
    protected static xr bK = xr.Xf;
    private final List btU = new LinkedList();
    private final bpb btV;
    private final hcz dZ = new eth(this);
    private final hcz btW = new eta(this);
    private final kii La = new etd(this);
    private final kii Lb = new etk(this);
    private final kii Wd = new etm(this);
    private final kii btX = new eti(this);
    private boolean Initialized;
    private int btY;
    private String btZ = "";
    private boolean bua;

    public bax(bpb bpb2) {
        assert (bpb2 != null);
        this.btV = bpb2;
        this.Initialized = true;
        this.d(true);
    }

    public final void clear() {
        assert (this.Initialized);
        this.btU.clear();
        this.btY = 0;
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        if (sFPersistence.isReading()) {
            this.btU.clear();
        }
        int n2 = this.btU.size();
        n2 = sFPersistence.persist("Length", n2);
        for (int i2 = 0; i2 < n2; ++i2) {
            String string = sFPersistence.isReading() ? "" : (String)this.btU.get(i2);
            string = sFPersistence.persist("Item" + i2, string);
            if (!sFPersistence.isReading()) continue;
            this.btU.add(string);
        }
        if (sFPersistence.isReading()) {
            this.btY = this.btU.size();
        }
        return sFPersistence.isReading();
    }

    private void gJ(int n2) {
        assert (n2 == -1 || n2 == 1);
        this.btY += n2;
        if (this.btY < 0) {
            this.btY = this.btU.size();
        } else if (this.btY > this.btU.size()) {
            this.btY = 0;
        }
        this.HK();
    }

    private String HJ() {
        if (this.btY == this.btU.size()) {
            return this.btZ;
        }
        return (String)this.btU.get(this.btY);
    }

    private void HK() {
        String string = this.HJ();
        this.bua = true;
        this.btV.Uy().iJ(string);
        this.btV.Uy().setCaretPosition(string.length());
        this.bua = false;
    }

    private boolean dp(String string) {
        if (this.btU.size() == 0) {
            return false;
        }
        return string.equals(this.btU.get(this.btU.size() - 1));
    }

    private void HL() {
        String string = this.btV.Uy().Dq();
        if ((string = string.trim()).length() == 0) {
            return;
        }
        if (!this.dp(string)) {
            this.btU.add(string);
        }
        while (this.btU.size() > 100) {
            this.btU.remove(0);
        }
        this.btY = this.btU.size();
        this.btZ = "";
    }

    private void d(boolean bl2) {
        this.btV.aFO().a(bl2, this.dZ);
        this.btV.Uy().aLZ().a(bl2, this.btW);
        this.btV.a(bl2, this.La, 38, SFKeyModifier.SetOfNone);
        this.btV.a(bl2, this.Lb, 40, SFKeyModifier.SetOfNone);
        this.btV.a(bl2, this.Wd, 27, SFKeyModifier.SetOfNone);
        this.btV.a(bl2, this.btX, 13, SFKeyModifier.SetOfNone);
    }

    static /* synthetic */ boolean a(bax bax2) {
        return bax2.Initialized;
    }

    static /* synthetic */ void a(bax bax2, boolean bl2) {
        bax2.d(bl2);
    }

    static /* synthetic */ boolean b(bax bax2, boolean bl2) {
        bax2.Initialized = bl2;
        return bax2.Initialized;
    }

    static /* synthetic */ boolean b(bax bax2) {
        return bax2.bua;
    }

    static /* synthetic */ String a(bax bax2, String string) {
        bax2.btZ = string;
        return bax2.btZ;
    }

    static /* synthetic */ bpb c(bax bax2) {
        return bax2.btV;
    }

    static /* synthetic */ void a(bax bax2, int n2) {
        bax2.gJ(n2);
    }

    static /* synthetic */ String d(bax bax2) {
        return bax2.btZ;
    }

    static /* synthetic */ int b(bax bax2, int n2) {
        bax2.btY = n2;
        return bax2.btY;
    }

    static /* synthetic */ List e(bax bax2) {
        return bax2.btU;
    }

    static /* synthetic */ boolean c(bax bax2, boolean bl2) {
        bax2.bua = bl2;
        return bax2.bua;
    }

    static /* synthetic */ void f(bax bax2) {
        bax2.HL();
    }
}

