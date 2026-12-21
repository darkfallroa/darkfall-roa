// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.SFWindowFrameless$ParameterButtonPlacement$Mode;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFCursor;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class kel
extends kef {
    private final kek axuo;
    private final SFControlButton axup;
    private final SFControlButton axuq;
    final ldd axur;
    private final SFControlButton axus;
    private final SFControlButton axut;
    private final kug axuu;
    private final SFComponentText axuv;
    private final ndk axuw;
    private final ndk axux;
    private final ndk axuy = new kem(this);
    private final ndk axuz = new ken(this);
    private final ndk axva = new keo(this);
    private final ndk axvb = new kep(this);
    private final ndk axvc = new keq(this);
    boolean Initialized;
    private nlg ahxs;
    boolean ere = true;
    private kap aoqz;
    private float aora = 1.0f;
    private boolean aorb = true;

    public kel(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, kek kek2, keh ... kehArray) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, kek2, kel.aaa(kehArray));
    }

    public kel(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, kek kek2, List list) {
        super((kbr)sFGuiDarkfall, string, sFPoint, sFSize, kek2, list);
        nlg nlg2 = null;
        ndk ndk2 = null;
        ndk ndk3 = null;
        boolean bl = false;
        boolean bl2 = false;
        boolean bl3 = false;
        boolean bl4 = false;
        Object object = list.iterator();
        while (object.hasNext()) {
            keh keh2 = (keh)object.next();
            if (keh2 instanceof kev) {
                nlg2 = ((kev)keh2).axvm;
            } else if (keh2 instanceof ker) {
                ndk2 = ((ker)keh2).axvi;
            } else if (keh2 instanceof kes) {
                ndk3 = ((kes)keh2).axvj;
            } else if (keh2 instanceof ket) {
                bl = ((ket)keh2).axvk;
            } else if (keh2 instanceof keu) {
                bl2 = ((keu)keh2).axvl;
            } else if (keh2 instanceof kew) {
                bl3 = ((kew)keh2).axvn;
            } else {
                if (!(keh2 instanceof kex)) continue;
                bl4 = ((kex)keh2).axvo;
            }
            object.remove();
        }
        this.axuo = kek2;
        this.ahxs = nlg2;
        this.axuw = ndk2;
        this.axux = ndk3;
        if (nlg2 != null) {
            this.axuu = new kug(this.axfv, null, SFPoint.ZERO, new SFSize(300, 50));
            this.aal(this.axuu);
            this.axuv = new SFComponentText(this.axfv, null, SFPoint.ZERO, new SFSize(300, 50), sFGuiDarkfall.awvz, this.ahxs.fjh());
            this.axuu.aal(this.axuv);
        } else {
            this.axuu = null;
            this.axuv = null;
        }
        if (this.axug != null) {
            this.axup = new lft(this.axfv, null, new SFPoint(this.ovt() - 28, 8), null, SFControlButton$Mode.Click, sFGuiDarkfall.awyr, sFGuiDarkfall.awtk.awpy, new kdu(this.lyt().axba, nfb.bqui.fjh()));
            this.axup.pti().aaa(true, this.axug);
            this.aal(this.axup);
            this.axup.ovx();
        } else {
            this.axup = null;
        }
        if (bl) {
            object = sFGuiDarkfall.axan;
            if (bl2) {
                object = sFGuiDarkfall.axao;
            }
            this.axuq = new lfu(this.axfv, null, SFPoint.ZERO, ((lfv)object).bbvg.btyc, (lfv)object, new kdu(this.lyt().axba, nfb.bquj.fjh()));
            this.axuq.pti().aaa(true, this.axvc);
            this.aal(this.axuq);
            this.axuq.bgn(this.ere);
        } else {
            this.axuq = null;
        }
        if (bl3) {
            object = sFGuiDarkfall.awtk.awqe;
            if (bl4) {
                object = sFGuiDarkfall.awtk.awqf;
            }
            this.axur = new ldd(this.axfv, null, SFPoint.ZERO, ((nki)object).btyc, sFGuiDarkfall.axaq, (nki)object, 0.3, 1.0, true, this.aora, 0.01, this.axvb, new kdu(this.lyt().axba, nfb.bqul.fjh()));
            this.aal(this.axur);
        } else {
            this.axur = null;
        }
        if (this.axuw != null) {
            this.axus = new lft(this.axfv, null, SFPoint.ZERO, null, SFControlButton$Mode.Click, sFGuiDarkfall.awyr, sFGuiDarkfall.awtk.awqr);
            this.axus.pti().aaa(true, this.axuw);
            this.aal(this.axus);
        } else {
            this.axus = null;
        }
        if (this.axux != null) {
            this.axut = new lft(this.axfv, null, SFPoint.ZERO, null, SFControlButton$Mode.Click, sFGuiDarkfall.awyr, sFGuiDarkfall.awtk.awqc, new kdu(this.lyt().axba, nfb.bquk.fjh()));
            this.axut.pti().aaa(true, this.axux);
            this.aal(this.axut);
        } else {
            this.axut = null;
        }
        this.pdo();
    }

    public final boolean pdk() {
        return this.ere;
    }

    public final void aav(boolean bl, boolean bl2) {
        if (bl == this.ere) {
            return;
        }
        this.ere = bl;
        if (this.Initialized) {
            this.bbi(bl2);
        }
    }

    public final void aaw(boolean bl, boolean bl2) {
        if (this.aoqz == null) {
            assert (bl);
            return;
        }
        this.aoqz.aau(bl, bl2);
    }

    public final boolean pdl() {
        if (this.aoqz == null) {
            return true;
        }
        return this.aoqz.pck();
    }

    @Override
    public void lyq() {
        SFPoint sFPoint = this.ovk();
        SFComponent sFComponent = this.aaa(sFPoint, SFComponent.class);
        if (sFComponent != null) {
            if (this.abb(sFComponent)) {
                super.lyq();
                return;
            }
            if (sFComponent instanceof lez || sFComponent instanceof kwp) {
                super.lyq();
                return;
            }
            if (!this.aac(sFComponent, sFPoint)) {
                super.lyq();
                return;
            }
            this.pdf();
        }
        super.lyq();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bfl(true);
    }

    @Override
    protected void mpi() {
        boolean bl;
        super.mpi();
        int n = this.ovt();
        int n2 = 0;
        if (this.cwfw != null) {
            n -= 4;
            n2 = this.cwfw == SFWindowFrameless$ParameterButtonPlacement$Mode.INSIDE ? 4 : 1;
        } else if (this.axuo.axum != null) {
            n -= -this.axuo.axum.X;
            n2 -= -this.axuo.axum.Y;
        }
        boolean bl2 = bl = this.cwfw != null || n2 >= this.getClientRect().Y;
        if (this.aorb && this.axup != null) {
            this.axup.ahl(n -= this.axup.ovt(), n2);
            if (bl) {
                this.axup.ovx();
            }
            n -= -this.axuo.axun;
        }
        if (this.aorb && this.axuq != null) {
            this.axuq.ahl(n -= this.axuq.ovt(), n2);
            if (bl) {
                this.axuq.ovx();
            }
            n -= -this.axuo.axun;
        }
        if (this.aorb && this.axus != null) {
            this.axus.ahl(n -= this.axus.ovt(), n2);
            if (bl) {
                this.axus.ovx();
            }
            n -= -this.axuo.axun;
        }
        if (this.aorb && this.axut != null) {
            this.axut.ahl(n -= this.axut.ovt(), n2);
            if (bl) {
                this.axut.ovx();
            }
            n -= -this.axuo.axun;
        }
        if (this.aorb && this.axur != null) {
            this.axur.ahl(n -= this.axur.ovt(), n2);
            if (bl) {
                this.axur.ovx();
            }
            n -= -this.axuo.axun;
        }
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.aav(true, false);
        this.bfl(false);
        super.cne();
        this.Initialized = false;
    }

    public final void adn(SFColorRGBA sFColorRGBA) {
        if (this.axup != null) {
            this.axup.ado(sFColorRGBA);
        }
        if (this.axuq != null) {
            this.axuq.ado(sFColorRGBA);
        }
        if (this.axur != null) {
            this.axur.ado(sFColorRGBA);
        }
        if (this.axus != null) {
            this.axus.ado(sFColorRGBA);
        }
        if (this.axut != null) {
            this.axut.ado(sFColorRGBA);
        }
    }

    @Override
    protected SFColorRGBA mph() {
        if (this.axuv != null && this.axuv.ouu()) {
            if (this.owp()) {
                this.axuv.aab(this.lyt().awwa);
            } else {
                this.axuv.aab(this.lyt().awvz);
            }
        }
        return super.mph();
    }

    @Override
    public SFCursor mpq() {
        assert (this.Initialized);
        SFPoint sFPoint = this.ovk();
        SFComponent sFComponent = this.aaa(sFPoint, SFComponent.class);
        if (sFComponent != null) {
            if (this.abb(sFComponent)) {
                return sFComponent.owc();
            }
            if (sFComponent instanceof lez || sFComponent instanceof kwp) {
                return sFComponent.owc();
            }
            if (!this.aac(sFComponent, sFPoint)) {
                return sFComponent.owc();
            }
            return this.axfv.axla;
        }
        return super.mpq();
    }

    @Override
    protected float mpk() {
        return this.aora;
    }

    public final float pdm() {
        return this.aora;
    }

    public final boolean atq(float f) {
        if (nfu.abs(f, this.aora)) {
            return false;
        }
        this.aora = f;
        this.pdn();
        return true;
    }

    private boolean aac(SFComponent sFComponent, SFPoint sFPoint) {
        if (!(sFComponent instanceof rbk)) {
            return true;
        }
        SFRectangle sFRectangle = sFComponent.ovv();
        return ((rbk)((Object)sFComponent)).acs(new SFPoint(sFPoint.X - sFRectangle.X, sFPoint.Y - sFRectangle.Y));
    }

    public final boolean abb(SFComponent sFComponent) {
        if (sFComponent == null) {
            return false;
        }
        if (sFComponent == this.wci()) {
            return true;
        }
        return sFComponent == this.axup || sFComponent == this.axuq || sFComponent == this.axur;
    }

    private SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected void bbi(boolean bl) {
        assert (this.Initialized);
        boolean bl2 = this.lyt().mgd();
        if (!bl2) {
            if (this.axuq != null) {
                this.axuq.bew(true);
            }
            if (this.axup != null) {
                this.axup.bew(true);
            }
            if (this.axur != null) {
                this.axur.bew(true);
            }
            if (this.axut != null) {
                this.axut.bew(true);
            }
        } else {
            if (this.axuq != null) {
                this.axuq.bew(false);
            }
            if (this.axup != null) {
                this.axup.bew(false);
            }
            if (this.axur != null) {
                this.axur.bew(false);
            }
            if (this.axut != null) {
                this.axut.bew(false);
            }
        }
        if (this.ere) {
            if (this.aoqz != null) {
                this.aoqz.aau(bl2 || this.ere, false);
                this.aoqz.pcf();
                this.aoqz = null;
            }
        } else {
            if (this.aoqz == null) {
                this.aoqz = this.lyt().aaa(this);
            }
            this.aoqz.aau(bl2 || this.ere, bl);
        }
        if (this.axuq != null) {
            this.axuq.bgn(this.ere);
        }
        this.psg();
    }

    protected void pdn() {
        if (this.axur != null) {
            this.axur.ahs(this.aora);
        }
        this.psg();
    }

    protected static List aaa(keh[] kehArray) {
        return new ArrayList<keh>(Arrays.asList(kehArray));
    }

    protected void pdo() {
    }

    private void bfl(boolean bl) {
        this.lyt().anvb.mdd().sqw().aaa(bl, this.axuy);
        this.lyt().anvb.mdo().sqw().aaa(bl, this.axuz);
        this.lyt().anvb.mdp().sqw().aaa(bl, this.axuz);
        this.lyt().mgb().aaa(bl, this.axva);
    }
}

