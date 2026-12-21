// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Objects;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class hhu
extends kuh {
    private final SFSize akyj = new SFSize(6, 10);
    private final SFSize akyk = new SFSize(12, 5);
    private boolean Initialized;
    private Object[] akyl;
    private final ndn akym = new hhv(this);
    private final ndk akyn = new hhw(this);

    public hhu(hib hib2, SFRectangle sFRectangle, Object[] objectArray) {
        super(hib2, "", sFRectangle.getLocation(), sFRectangle.getSize(), hhu.lwt());
        this.akyl = objectArray;
        this.aak(new SFSize(this.ovt(), 10));
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        SFPoint sFPoint = new SFPoint(8, 8);
        this.bal(true);
        this.lws();
    }

    private void lws() {
        Object object;
        int n = 12;
        int n2 = 5;
        int n3 = 180;
        int n4 = 20;
        int n5 = 3;
        int n6 = 4;
        int n7 = 0;
        int n8 = 0;
        for (int i = 0; i < this.akyl.length; ++i) {
            if (this.akyl[i] instanceof adt) {
                n = this.akyk.W + (n3 + this.akyj.W) * n8;
                n2 = this.akyk.H + (n4 + this.akyj.H) * n7;
                object = (adt)this.akyl[i];
                hib hib2 = this.lwp();
                Objects.requireNonNull(hib2);
                hig hig2 = new hig(hib2, 0);
                hib hib3 = this.lwp();
                Objects.requireNonNull(hib3);
                hig hig3 = new hig(hib3, 0);
                SFRectangle sFRectangle = new SFRectangle(n, n2, n3, n4);
                hia hia2 = new hia(this.lwp(), sFRectangle, hig3, false, (adt)object);
                this.aal(hia2);
                if (++n7 != n5) continue;
                n7 = 0;
                if (++n8 > n6) assert (false);
                continue;
            }
            assert (false);
        }
        n = this.akyk.W;
        n2 = this.akyk.H + (n4 + this.akyj.H) * n5;
        SFRectangle sFRectangle = new SFRectangle(n, n2, n3, n4);
        object = new SFComponentText(this.axfv, "", sFRectangle.getLocation(), sFRectangle.getSize(), this.lwp().awud, nfa.bqbu.fjh() + " 16");
        this.aal((SFComponent)object);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    private hib lwp() {
        return (hib)this.axfv;
    }

    private static lbb lwt() {
        nkh nkh2 = new nkh(256, 256, "gui/background/background.dds");
        return new lbb(nkh2, SFColorRGBA.COLORSHIFT_NEUTRAL);
    }

    private void bal(boolean bl) {
        this.aaa(bl, this.akym, 27, SFKeyModifier.SetOfNone);
    }
}

