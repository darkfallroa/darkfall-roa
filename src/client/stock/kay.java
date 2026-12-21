// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentBorder;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFCursor;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class kay
extends SFComponent {
    private final ArrayList axhb = new ArrayList();
    private final List axhc = Collections.unmodifiableList(this.axhb);
    private final ndk axhd = new kaz(this);
    private boolean Initialized;
    private kbr axhe;
    private SFComponent axhf;
    private SFComponentBorder axhg;
    private kvo axhh;
    private kkv axhi;
    private Integer[] axhj = new Integer[]{0, 0, 0, 0};
    private Integer[] axhk = new Integer[]{0, 0, 0, 0};

    public kay(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize) {
        super(kbr2, string, sFPoint, sFSize);
        this.axhe = kbr2;
    }

    public final void aal(SFComponent sFComponent) {
        assert (sFComponent != null);
        assert (!sFComponent.ouu());
        assert (!this.axhb.contains(sFComponent));
        sFComponent.aac(this);
        this.aas(sFComponent);
        if (this.Initialized) {
            sFComponent.ouv();
        }
    }

    public final List oxp() {
        return this.axhc;
    }

    public final void aaa(SFComponent sFComponent, SFComponent sFComponent2) {
        assert (this.Initialized);
        assert (this.aap(sFComponent));
        assert (!sFComponent2.ouu());
        int n = this.axhb.indexOf(sFComponent);
        assert (n != -1);
        SFRectangle sFRectangle = sFComponent.ovv();
        sFComponent.ous();
        sFComponent2.ahm(sFRectangle.W, sFRectangle.H);
        this.aal(sFComponent2);
        sFComponent2.ahl(sFRectangle.X, sFRectangle.Y);
        this.aab(sFComponent2, n);
    }

    public final SFComponent aaa(SFPoint sFPoint, Class clazz) {
        assert (this.Initialized);
        assert (SFComponent.class.isAssignableFrom(clazz));
        return this.aac(sFPoint, clazz);
    }

    public final boolean aab(SFComponent sFComponent, SFPoint sFPoint) {
        assert (this.Initialized);
        assert (this.aap(sFComponent));
        sFPoint = sFComponent.aaa((SFComponent)this, sFPoint);
        return sFComponent.abl(sFPoint);
    }

    public final SFComponent aab(SFPoint sFPoint, Class clazz) {
        assert (this.Initialized);
        assert (SFComponent.class.isAssignableFrom(clazz));
        for (int i = this.axhb.size() - 1; i >= 0; --i) {
            kay kay2;
            SFComponent sFComponent;
            SFPoint sFPoint2;
            SFComponent sFComponent2 = (SFComponent)this.axhb.get(i);
            if (!sFComponent2.abl(sFPoint2 = sFComponent2.aaa((SFComponent)this, sFPoint))) continue;
            if (sFComponent2 instanceof kay && (sFComponent = (kay2 = (kay)sFComponent2).aab(sFPoint2, clazz)) != null) {
                return sFComponent;
            }
            if (!clazz.isInstance(sFComponent2)) continue;
            return sFComponent2;
        }
        return null;
    }

    public final void aam(SFComponent sFComponent) {
        assert (this.aap(sFComponent));
        this.aab(sFComponent, this.axhb.size() - 1);
    }

    public final void aan(SFComponent sFComponent) {
        assert (this.aap(sFComponent));
        this.aab(sFComponent, 0);
    }

    public final int aao(SFComponent sFComponent) {
        assert (this.aap(sFComponent));
        return this.axhb.indexOf(sFComponent);
    }

    public final void aab(SFComponent sFComponent, int n) {
        assert (this.aap(sFComponent));
        int n2 = this.axhb.indexOf(sFComponent);
        assert (n2 != -1);
        if (n2 == n) {
            return;
        }
        SFComponent sFComponent2 = (SFComponent)this.axhb.remove(n2);
        assert (sFComponent2 == sFComponent);
        if (n >= this.axhb.size()) {
            n = this.axhb.size();
        }
        this.axhb.add(n, sFComponent);
        for (int i = Math.min(n, n2); i < this.axhb.size(); ++i) {
            SFComponent sFComponent3 = (SFComponent)this.axhb.get(i);
            if (!sFComponent3.ouu()) continue;
            sFComponent3.oxb();
        }
        if (this.Initialized) {
            this.oxt();
        }
    }

    public final SFComponent oxq() {
        if (this.axhb.size() == 0) {
            return null;
        }
        return (SFComponent)this.axhb.get(this.axhb.size() - 1);
    }

    public final boolean aaa(SFComponent sFComponent, float f) {
        return this.aaa(sFComponent, this.ovw(), f);
    }

    public final boolean aaa(SFComponent sFComponent, SFRectangle sFRectangle, float f) {
        return this.aaa(sFComponent, sFComponent.ovv(), sFRectangle, f);
    }

    public final boolean aaa(SFComponent sFComponent, SFRectangle sFRectangle, SFRectangle sFRectangle2, float f) {
        assert (this.aap(sFComponent));
        SFSize sFSize = sFRectangle2.calculateOffsetToFit(sFRectangle);
        if (sFSize.W == 0 && sFSize.H == 0) {
            return false;
        }
        sFComponent.aaa(sFSize, f);
        return true;
    }

    public final boolean aap(SFComponent sFComponent) {
        return sFComponent.ovj() == this;
    }

    public final boolean aaq(SFComponent sFComponent) {
        assert (this.Initialized);
        if (this.aap(sFComponent)) {
            return true;
        }
        kay kay2 = sFComponent.ovj();
        if (kay2 == null) {
            return false;
        }
        return this.aaq(kay2);
    }

    public final SFComponent oxr() {
        return this.axhf;
    }

    public final void aar(SFComponent sFComponent) {
        assert (sFComponent == null || this.aap(sFComponent));
        if (sFComponent == this.axhf) {
            return;
        }
        if (sFComponent == null) {
            nfe.dwt(1);
        }
        SFComponent sFComponent2 = this.axhf;
        this.bfa(false);
        this.axhf = sFComponent;
        this.bfa(true);
        if (sFComponent2 != null && sFComponent2.ouu()) {
            sFComponent2.owq();
        }
        if (sFComponent != null && sFComponent.ouu()) {
            sFComponent.owq();
        }
        if (this.ouu()) {
            this.oxu();
        }
    }

    public void oxs() {
        if (this.axgh.sla()) {
            this.axgh.slc();
        }
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        if (this.axhb.size() > 0) {
            for (int i = 0; i < this.axhb.size(); ++i) {
                SFComponent sFComponent = (SFComponent)this.axhb.get(i);
                sFComponent.ouv();
                this.aaa(true, sFComponent, 1);
            }
            this.oxt();
        }
        this.bal(true);
        this.owq();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.aar(null);
        this.bal(false);
        ArrayList arrayList = new ArrayList(this.axhb);
        Collections.reverse(arrayList);
        for (SFComponent sFComponent : arrayList) {
            if (!sFComponent.ouu()) continue;
            sFComponent.ouw();
            this.aaa(sFComponent, false);
        }
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void owu() {
        assert (this.Initialized);
        super.owu();
        for (int i = 0; i < this.axhb.size(); ++i) {
            SFComponent sFComponent = (SFComponent)this.axhb.get(i);
            sFComponent.oxg();
        }
    }

    @Override
    public void mum() {
        super.mum();
        for (SFComponent sFComponent : this.axhb) {
            sFComponent.bey(false);
        }
    }

    @Override
    public void mpr() {
        assert (this.Initialized);
        super.mpr();
        for (SFComponent sFComponent : this.axhb) {
            sFComponent.ovp();
        }
    }

    @Override
    public void lxy() {
        assert (this.Initialized);
        super.lxy();
        SFComponent sFComponent = this.aaa(this.ovk(), SFComponent.class);
        if (sFComponent != null) {
            sFComponent.owa();
        }
    }

    @Override
    public void njf() {
        super.njf();
        SFComponent sFComponent = this.aaa(this.ovk(), SFComponent.class);
        if (sFComponent != null) {
            sFComponent.owb();
        }
    }

    @Override
    public boolean cww(int n) {
        assert (this.Initialized);
        if (super.cww(n)) {
            return true;
        }
        if (this.axhf != null) {
            return this.axhf.ddz(n);
        }
        return false;
    }

    @Override
    public boolean aaa(int n, boolean bl, Set set2) {
        assert (this.Initialized);
        if (super.aaa(n, bl, set2)) {
            return true;
        }
        SFComponent sFComponent = this.axhf;
        if (sFComponent == null) {
            sFComponent = this.oxq();
        }
        if (sFComponent != null) {
            return sFComponent.aab(n, bl, set2);
        }
        return false;
    }

    @Override
    public boolean cwx(int n) {
        assert (this.Initialized);
        if (super.cwx(n)) {
            return true;
        }
        if (this.axhf != null) {
            return this.axhf.ddy(n);
        }
        return false;
    }

    @Override
    public SFCursor mpq() {
        assert (this.Initialized);
        SFComponent sFComponent = this.aaa(this.ovk(), SFComponent.class);
        if (sFComponent != null) {
            return sFComponent.owc();
        }
        return super.mpq();
    }

    @Override
    public void lyq() {
        assert (this.Initialized);
        super.lyq();
        if (!this.Initialized) {
            return;
        }
        SFComponent sFComponent = this.aaa(this.ovk(), SFComponent.class);
        if (sFComponent != null) {
            sFComponent.owd();
        }
    }

    @Override
    public void lxz() {
        assert (this.Initialized);
        super.lxz();
        if (!this.Initialized) {
            return;
        }
        SFComponent sFComponent = this.aaa(this.ovk(), SFComponent.class);
        if (sFComponent != null) {
            sFComponent.owe();
        }
    }

    @Override
    public void lyr() {
        assert (this.Initialized);
        super.lyr();
        if (!this.Initialized) {
            return;
        }
        SFComponent sFComponent = this.aaa(this.ovk(), SFComponent.class);
        if (sFComponent != null) {
            sFComponent.owf();
        }
    }

    @Override
    public void lzj() {
        assert (this.Initialized);
        super.lzj();
        if (!this.Initialized) {
            return;
        }
        SFComponent sFComponent = this.aaa(this.ovk(), SFComponent.class);
        if (sFComponent != null) {
            sFComponent.owg();
        }
    }

    @Override
    public void owv() {
        assert (this.Initialized);
        super.owv();
        if (!this.Initialized) {
            return;
        }
        SFComponent sFComponent = this.aaa(this.ovk(), SFComponent.class);
        if (sFComponent != null) {
            sFComponent.owh();
        }
    }

    @Override
    public void oww() {
        assert (this.Initialized);
        super.owv();
        if (!this.Initialized) {
            return;
        }
        SFComponent sFComponent = this.aaa(this.ovk(), SFComponent.class);
        if (sFComponent != null) {
            sFComponent.owi();
        }
    }

    @Override
    public void lzu() {
        assert (this.Initialized);
        super.lzu();
        SFComponent sFComponent = this.aaa(this.ovk(), SFComponent.class);
        if (sFComponent != null && sFComponent.own()) {
            sFComponent.owj();
        }
    }

    @Override
    public boolean aak(SFComponent sFComponent) {
        assert (this.Initialized);
        assert (sFComponent != null);
        for (int i = 0; i < this.axhb.size(); ++i) {
            SFComponent sFComponent2 = (SFComponent)this.axhb.get(i);
            if (sFComponent2 == sFComponent) {
                return true;
            }
            if (!sFComponent2.aak(sFComponent)) continue;
            return true;
        }
        return false;
    }

    @Override
    public void lzy() {
        assert (this.Initialized);
        super.lzy();
        if (this.axhf != null) {
            this.axhf.owq();
        }
    }

    @Override
    public void aaa(boolean bl, kau kau2) {
        for (SFComponent sFComponent : this.axhb) {
            sFComponent.aab(bl, kau2);
        }
    }

    @Override
    public void owz() {
        super.owz();
        for (SFComponent sFComponent : this.axhb) {
            sFComponent.oxb();
        }
    }

    public void aaa(boolean bl, SFComponent sFComponent, int n) {
        assert (this.Initialized);
        assert (this.ovj() != this);
        kay kay2 = this.ovj();
        if (kay2 != null) {
            kay2.aab(bl, sFComponent, n + 1);
        }
    }

    protected void oxt() {
        assert (this.Initialized);
        this.axfv.ozo();
    }

    protected void oxu() {
    }

    protected void mym() {
        this.aar(null);
    }

    protected SFComponent aac(SFPoint sFPoint, Class clazz) {
        int n = this.aaf(SFDimension.HORIZONTAL, sFPoint.X);
        int n2 = this.aaf(SFDimension.VERTICAL, sFPoint.Y);
        for (int i = this.axhb.size() - 1; i >= 0; --i) {
            int n3;
            int n4;
            SFComponent sFComponent = (SFComponent)this.axhb.get(i);
            if (!clazz.isInstance(sFComponent) || !sFComponent.ahn(n4 = sFComponent.aae(SFDimension.HORIZONTAL, n), n3 = sFComponent.aae(SFDimension.VERTICAL, n2))) continue;
            return sFComponent;
        }
        return null;
    }

    protected final void aab(boolean bl, SFComponent sFComponent, int n) {
        if (this.Initialized) {
            this.aaa(bl, sFComponent, n + 1);
        }
    }

    public final void aas(SFComponent sFComponent) {
        assert (this.aap(sFComponent));
        assert (!this.axhb.contains(sFComponent));
        this.axhb.add(sFComponent);
        if (this.Initialized) {
            this.oxt();
            this.aaa(true, sFComponent, 1);
        }
    }

    public final void aaa(SFComponent sFComponent, boolean bl) {
        assert (this.aap(sFComponent));
        assert (this.axhb.contains(sFComponent));
        if (bl && this.Initialized) {
            this.aaa(false, sFComponent, 1);
        }
        int n = this.axhb.indexOf(sFComponent);
        assert (n != -1);
        SFComponent sFComponent2 = (SFComponent)this.axhb.remove(n);
        assert (sFComponent2 == sFComponent);
        sFComponent.aac(null);
        if (bl && this.Initialized) {
            this.oxt();
        }
    }

    private void bfa(boolean bl) {
        if (this.axhf != null) {
            this.axhf.oux().aaa(bl, this.axhd);
        }
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }

    public void aaa(kkv kkv2) {
        if (kkv2 == null) {
            if (this.axhg != null) {
                this.axhi = null;
                this.axhg.ous();
                this.axhg = null;
            }
            return;
        }
        this.axhi = kkv2;
        if (this.axhg == null) {
            SFPoint sFPoint = new SFPoint(this.axhk[0], this.axhk[2]);
            SFSize sFSize = this.ovl();
            sFSize = new SFSize(sFSize.W - this.axhk[0] - this.axhk[1], sFSize.H - this.axhk[2] - this.axhk[3]);
            this.axhg = new SFComponentBorder(this.axfv, null, sFPoint, sFSize, kkv2);
            this.aal(this.axhg);
        } else {
            this.axhg.aaa(kkv2);
        }
    }

    public kkv oxv() {
        return this.axhi;
    }

    public SFPoint oxw() {
        if (this.axhg != null) {
            SFPoint sFPoint = this.axhg.oxw().newAdded(this.axhj[0], this.axhj[2]);
            return sFPoint;
        }
        return new SFPoint(this.axhk[0] + this.axhj[0], this.axhk[2] + this.axhj[2]);
    }

    @Override
    public void lzw() {
        SFSize sFSize;
        super.lzw();
        if (this.axhg != null) {
            sFSize = this.ovl();
            this.axhg.aak(new SFSize(sFSize.W - this.axhk[0] - this.axhk[1], sFSize.H - this.axhk[2] - this.axhk[3]));
        }
        if (this.axhh != null) {
            sFSize = this.ovl();
            this.axhh.aak(new SFSize(sFSize.W - this.axhk[0] - this.axhk[1], sFSize.H - this.axhk[2] - this.axhk[3]));
        }
    }

    public SFSize oxx() {
        if (this.axhg != null) {
            SFSize sFSize = this.axhg.oxx();
            int n = sFSize.W - this.axhj[0] - this.axhj[1];
            int n2 = sFSize.H - this.axhj[2] - this.axhj[3];
            return new SFSize(n, n2);
        }
        int n = super.ovt() - this.axhk[0] - this.axhk[1] - this.axhj[0] - this.axhj[1];
        int n3 = super.ovu() - this.axhk[2] - this.axhk[3] - this.axhj[2] - this.axhj[3];
        return new SFSize(n, n3);
    }

    public SFRectangle getClientRect() {
        SFSize sFSize = this.oxx();
        SFPoint sFPoint = this.oxw();
        return new SFRectangle(sFPoint, sFSize);
    }

    public void abo(SFColorRGBA sFColorRGBA) {
        this.aaa(sFColorRGBA, null);
    }

    public void aaa(SFColorRGBA sFColorRGBA, nkh nkh2) {
        if (sFColorRGBA == null) {
            if (this.axhh != null) {
                this.axhh.ous();
                this.axhh = null;
            }
            return;
        }
        if (this.axhh != null && this.axhh.pph() != nkh2) {
            this.axhh.ous();
            this.axhh = null;
        }
        if (this.axhh == null) {
            SFSize sFSize = super.ovl();
            this.axhh = nkh2 == null ? new kvo(this.axhe, null, SFPoint.ZERO, sFSize, jze.awjn) : new kvo(this.axhe, null, SFPoint.ZERO, sFSize, nkh2);
            this.axhh.aak(this.ovl());
            this.aal(this.axhh);
            this.aan(this.axhh);
        }
        this.axhh.abw(sFColorRGBA);
    }

    public void aak(int n, int n2, int n3, int n4) {
        this.axhk[0] = n;
        this.axhk[1] = n2;
        this.axhk[2] = n3;
        this.axhk[3] = n4;
    }

    public void aal(int n, int n2, int n3, int n4) {
        this.axhj[0] = n;
        this.axhj[1] = n2;
        this.axhj[2] = n3;
        this.axhj[3] = n4;
    }
}

