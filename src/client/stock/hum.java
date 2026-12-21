// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedHashMap;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFComponentInventory;
import spenefett.gui.darkfall.components.SFComponentInventory$ItemView;
import spenefett.gui.darkfall.components.SFComponentInventory$PercentBarType;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class hum
extends hus
implements ndu {
    private SFGuiDarkfall amkp;
    hvf aopu;
    iaa aopv;
    SFComponentInventory aolb;
    private boolean Initialized = false;
    private static final int csei = 180;
    private static final int csej = 22;
    private static final int csek = 12;
    private static final SFColorRGBA csel = new SFColorRGBA(0.62f, 0.62f, 0.62f, 1.0f);
    private static final nkh csem = new nkh(12, 12, "gui/button/sticky_yes_small.dds", true, true);
    final SFComponentInventory csen;
    private final SFComponentText cseo;
    private final kvo csep;
    private final kvo cseq;
    boolean cser = false;
    private int cses = 0;
    private int cset = -1;
    private boolean cseu = false;
    private boolean csev = false;
    private boolean csew = false;

    public hum(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, hvf hvf2, boolean bl, ndk ndk2, nlg nlg2, SFComponentInventory sFComponentInventory) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, hvf2, new hvc(nlg2), new hvd(true), new ked(sFGuiDarkfall.annr.amoe, new SFSize(2000, 2000)), new jzq(false), new hva(bl), new kec(ndk2));
        this.aopu = hvf2;
        this.aolb = sFComponentInventory;
        this.aaz(this.aolb);
        this.amkp = sFGuiDarkfall;
        this.aopv = new iaa(this.amkp, null, new SFPoint(this.aolb.ovn(), this.aolb.ovo() + this.aolb.ovu()), new SFSize(this.aolb.ovt(), 32));
        this.aal(this.aopv);
        this.aopv.aak(new qig(this));
        this.aolb.aaa(SFComponentInventory$ItemView.EXCLUDE_DRAWER);
        this.csen = new SFComponentInventory(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(180, 200), new lbb(sFGuiDarkfall.annr.amod, csel), this.aolb.ndc(), SFComponentInventory$PercentBarType.NONE);
        this.csen.aaa(SFComponentInventory$ItemView.ONLY_DRAWER);
        this.csen.bew(true);
        this.csen.aao(new rvr(this));
        this.aal(this.csen);
        this.csep = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(180, 22), sFGuiDarkfall.annr.amod);
        this.csep.abw(csel);
        this.csep.bew(true);
        this.aal(this.csep);
        this.cseq = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(12, 12), csem);
        this.cseq.abw(sjj.cwce);
        this.cseq.bew(true);
        this.aal(this.cseq);
        this.cseo = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(180, 22), new kxa(sFGuiDarkfall.awtk.awim, sjj.cwce, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE), nfb.cyhh.fjh().toUpperCase());
        this.cseo.bew(true);
        this.aal(this.cseo);
        this.aopv.aap(new rvs(this));
    }

    @Override
    public void lzw() {
        super.lzw();
        this.moy();
    }

    @Override
    public void cnd() {
        super.cnd();
        this.Initialized = true;
        this.moy();
        this.xya();
    }

    @Override
    public void mox() {
    }

    void byh(boolean bl) {
        int n;
        if (bl == this.cser) {
            return;
        }
        this.cser = bl;
        this.aopv.bzo(bl);
        int n2 = bl ? 180 : -180;
        SFPoint sFPoint = this.ovm();
        if (bl) {
            n = Math.max(0, sFPoint.X - 180);
            this.cses = 180 - (sFPoint.X - n);
            this.cset = n;
        } else {
            int n3 = sFPoint.X == this.cset ? this.cses : 0;
            n = sFPoint.X + 180 - n3;
            this.cses = 0;
            this.cset = -1;
        }
        this.ahl(n, sFPoint.Y);
        if (!this.ahm(this.ovt() + n2, this.ovu())) {
            this.moy();
        }
    }

    private void xya() {
        if (this.cseu) {
            return;
        }
        this.cseu = true;
        this.byh(true);
    }

    void xyb() {
        if (!this.csev || ruv.crur.xwj()) {
            return;
        }
        if (this.aolb.ndc().mmo().isEmpty()) {
            return;
        }
        LinkedHashMap<hsc, SFPoint> linkedHashMap = new LinkedHashMap<hsc, SFPoint>();
        if (this.csew) {
            this.csen.ydx();
            for (ipi ipi2 : nle.aaa(this.csen.oxp(), ipi.class)) {
                linkedHashMap.put(ipi2.ngb(), ipi2.ovm());
            }
        }
        ruv.crur.aco(linkedHashMap);
        this.aolb.ydv();
        this.csen.ydv();
    }

    private void moy() {
        if (!this.Initialized) {
            return;
        }
        SFRectangle sFRectangle = this.getClientRect();
        int n = this.cser ? 180 : 0;
        int n2 = sFRectangle.X + n;
        int n3 = Math.max(1, sFRectangle.W - n);
        int n4 = this.aolb.aqzr.ovu();
        int n5 = Math.max(1, sFRectangle.H - this.aopv.ovu() - 1 - n4);
        this.aolb.aaj(n2, sFRectangle.Y, n3, n5);
        this.aolb.aqzr.agu(n3, 15);
        this.aolb.aqzr.ahl(n2, this.aolb.ovo() + this.aolb.ovu());
        this.aolb.aqzs.ahm(n3, 15);
        this.aolb.aqzs.ahl(n2, this.aolb.aqzr.ovm().Y);
        this.aopv.aaa(this.aolb.ovl().ajy(0, this.aolb.aqzr.ovl().H), this.aolb.ovm());
        this.csen.bew(!this.cser);
        this.cseo.bew(!this.cser);
        this.csep.bew(!this.cser);
        this.cseq.bew(!this.cser);
        if (this.cser) {
            this.csep.ahl(sFRectangle.X, sFRectangle.Y);
            this.cseq.ahl(sFRectangle.X + 10, sFRectangle.Y + 5);
            this.cseo.aaj(sFRectangle.X + 10 + 12 + 6, sFRectangle.Y, 152, 22);
            this.csen.aaj(sFRectangle.X, sFRectangle.Y + 22, 180, Math.max(1, sFRectangle.H - 22));
            this.csen.ndg();
        }
        this.aolb.ndg();
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        boolean bl = sFPersistence.persist("NoDropDrawerOpen", this.cser);
        boolean bl2 = sFPersistence.persist("NoDropDrawerIntroduced", this.cseu);
        this.cses = sFPersistence.persist("NoDropDrawerClampShift", this.cses);
        this.cset = sFPersistence.persist("NoDropDrawerOpenedAtX", this.cset);
        sFPersistence.persist("NoDropDrawer", this.csen);
        if (sFPersistence.isReading()) {
            this.csew = sFPersistence.persist("NoDropDrawerOpen", true) == sFPersistence.persist("NoDropDrawerOpen", false);
            this.csev = true;
            this.xyb();
            if (bl != this.cser) {
                this.cser = bl;
                this.aopv.bzo(bl);
                this.moy();
            }
            this.cseu = bl2;
            this.xya();
        }
        return sFPersistence.isReading();
    }
}

