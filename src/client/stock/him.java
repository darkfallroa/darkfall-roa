// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class him
extends key {
    private boolean Initialized;
    private boolean ales = true;
    private Object[] akyl;
    private SFSize alet = new SFSize(240, 60);
    private SFSize aleu = new SFSize(0, 52);
    private SFSize alev = new SFSize(24, 15);
    private final int alew;

    public him(hib hib2, String string, SFPoint sFPoint, Object[] objectArray, nkh nkh2) {
        super(hib2, string, sFPoint, new SFSize(nkh2.btxx.W, hib.aaa(hib2, nkh2)), him.aab(nkh2));
        this.akyl = objectArray;
        assert (this.akyl[0] instanceof Integer) : "First Value is not an integer!";
        this.alew = (Integer)this.akyl[0];
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        SFPoint sFPoint = new SFPoint(8, 8);
        this.lws();
    }

    private void lws() {
        int n = this.alet.W;
        int n2 = this.alet.H;
        int n3 = this.aleu.H;
        int n4 = 140;
        int n5 = 32;
        Object object = new SFSize(280, 50);
        Object object2 = new SFPoint(140, 12);
        Object object3 = new SFComponentText(this.axfv, "", (SFPoint)object2, (SFSize)object, ((hib)this.axfv).alax, nfa.bqde.fjh());
        this.aal((SFComponent)object3);
        object = SFDarkfallConstants.amj[this.alew];
        object2 = hii.aldx[this.alew];
        this.aaa(n, n2, n4 + 30, n5, nfb.brye.fjh(), new hip(this, 1054), (String)object, (nkh)object2);
        object = SFDarkfallConstants.ami[this.alew];
        object2 = hii.aldw[this.alew];
        this.aaa(n, n2 += n3, n4, n5, nfb.bryf.fjh(), new hip(this, 1053), (String)object, (nkh)object2);
        n2 += n3;
        for (int i = 0; i < this.akyl.length; ++i) {
            if (!(this.akyl[i] instanceof adr)) continue;
            object2 = (adr)this.akyl[i];
            object3 = new SFPoint(n, n2 - 5);
            Object object4 = new kvo(this.axfv, "", (SFPoint)object3, new SFSize(256, 64), hii.aled);
            this.aal((SFComponent)object4);
            object3 = new SFSize(180, 50);
            object4 = new SFPoint(n, n2);
            SFComponentText sFComponentText = new SFComponentText(this.axfv, "", (SFPoint)object4, (SFSize)object3, ((hib)this.axfv).alav, ((adr)object2).getDisplayName());
            this.aal(sFComponentText);
            object3 = new hin(this, ((adr)object2).agt(), false, ((adr)object2).agx());
            object4 = new hin(this, ((adr)object2).agu(), true, ((adr)object2).agx());
            int n6 = ((adr)object2).agv();
            int n7 = ((adr)object2).agw();
            SFRectangle sFRectangle = new SFRectangle(n + this.alev.W, n2 + this.alev.H, n4, n5);
            hhz hhz2 = new hhz(this.lwp(), sFRectangle, (ndk)object3, (ndk)object4, this.aft(n7, n6), false);
            ((hin)object3).aaa(hhz2);
            ((hin)object4).aaa(hhz2);
            hhz2.cwm(n7);
            hhz2.cwn(n6);
            this.aal(hhz2);
            n2 += n3;
        }
        if (this.akyl.length == 1) {
            SFSize sFSize = new SFSize(200, 50);
            object2 = new SFPoint(230, n2);
            object3 = new SFComponentText(this.axfv, "", (SFPoint)object2, sFSize, ((hib)this.axfv).alau, nfa.bqbn.fjh());
            this.aal((SFComponent)object3);
        }
        hhr hhr2 = ((hib)this.axfv).aay(4, true);
        this.lxp().albq.aal(hhr2);
        hhr2.bam(this.ales);
        ((hib)this.axfv).lxd();
    }

    String aft(int n, int n2) {
        String string = n + 1 + " " + nfa.bqdc.fjh() + " " + (n2 + 1);
        return string;
    }

    private void aaa(int n, int n2, int n3, int n4, String string, hip hip2, String string2, nkh nkh2) {
        Object object = new SFPoint(n, n2 - 5);
        Object object2 = new kvo(this.axfv, "", (SFPoint)object, new SFSize(256, 64), hii.aled);
        this.aal((SFComponent)object2);
        object = new SFSize(180, 50);
        object2 = new SFPoint(n, n2);
        SFComponent sFComponent = new SFComponentText(this.axfv, "", (SFPoint)object2, (SFSize)object, ((hib)this.axfv).alav, string);
        this.aal(sFComponent);
        object = new SFRectangle(n + this.alev.W, n2 + this.alev.H + 5, n3, n4);
        object2 = new ldz(new ldx(((hib)this.axfv).awym, SFDimension.HORIZONTAL, this.lxp().awtk.awjp, nkh2, this.lxp().awtk.awjr, SFColorRGBA.COLORSHIFT_NEUTRAL, this.lxp().awtk.awjt, this.lxp().awtk.awju), jzh.bcr(string2));
        sFComponent = new ldy(this.axfv, "", ((SFRectangle)object).getLocation(), new SFSize(144, 16), (ldz)object2, new SFColorRGBA(0.5f, 0.5f, 0.5f, 1.0f), hip2);
        hip2.aaa((ldy)sFComponent);
        this.aal(sFComponent);
    }

    protected final hib lxp() {
        return (hib)this.axfv;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        super.cne();
        this.Initialized = false;
    }

    hib lwp() {
        return (hib)this.axfv;
    }

    private static kez aab(nkh nkh2) {
        return new kez(nkh2, SFColorRGBA.COLORSHIFT_NEUTRAL);
    }

    public boolean lxq() {
        return this.ales;
    }

    public void bao(boolean bl) {
        this.ales = bl;
    }
}

