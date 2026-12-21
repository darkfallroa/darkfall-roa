// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qqq
extends kay
implements jzv {
    private static final int chdj = 32;
    private static final int chdk = 4;
    private static final int chdl = 60;
    private static final String chdm = "(no item displayed)";
    private final kvo chdn;
    private final SFComponentText chdo;
    private final lfp chdp;
    private boolean chdq;
    private boolean chdr;
    private final ndk chds = new qqr(this);

    public qqq(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.chdn = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(4, 4), new SFSize(32, 32), hpj.ammt);
        this.aal(this.chdn);
        int n = 40;
        int n2 = Math.max(0, sFSize.W - n - 4 - 60 - 4);
        this.chdo = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n, 4), new SFSize(n2, 32), sFGuiDarkfall.awvu, chdm);
        this.aal(this.chdo);
        int n3 = sFSize.W - 4 - 60;
        this.chdp = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(n3, 4), new SFSize(60, 32), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "Clear");
        this.aal(this.chdp);
        this.chdp.pti().aaa(true, this.chds);
        this.chdp.bew(true);
    }

    public void aaa(String string, hry hry2, int n) {
        Object object;
        this.chdr = true;
        Object object2 = object = n > 1 ? " (x" + n + ")" : "";
        if (hry2 != null) {
            this.chdo.bdx(hry2.miq().fjh() + (String)object);
            this.chdn.aag(hry2.fja());
        } else {
            this.chdo.bdx((string == null ? "" : string) + (String)object);
            this.chdn.aag(hpj.ammt);
        }
        this.vhf();
    }

    public void clear() {
        this.chdr = false;
        this.chdo.bdx(this.yna());
        this.chdn.aag(hpj.ammt);
        this.vhf();
    }

    public void btq(boolean bl) {
        this.chdq = bl;
        if (!this.chdr) {
            this.chdo.bdx(this.yna());
        }
        this.vhf();
    }

    private String yna() {
        return (this.chdq ? nfb.cybw : nfb.cybx).fjh();
    }

    private void vhf() {
        this.chdp.bew(!this.chdq || !this.chdr);
    }

    @Override
    public boolean aab(SFComponent sFComponent) {
        if (!this.chdq) {
            return false;
        }
        if (!(sFComponent instanceof ipi)) {
            return false;
        }
        ipi ipi2 = (ipi)sFComponent;
        int n = ipi2.ngb().mkj().getResourceType();
        if (n == SFResourceConstants.ukv) {
            return false;
        }
        return !ipi2.nga().mjd();
    }

    public final boolean aai(ipi ipi2, boolean bl) {
        if (bl) {
            return true;
        }
        hry hry2 = ipi2.nga();
        String string = hry2.mip();
        int n = ipi2.ngb().mjz();
        this.lyt().mfz().aogl.acc(string, n > 0 ? n : 0);
        return false;
    }

    @Override
    public void mot() {
    }

    @Override
    public void mou() {
    }

    SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }
}

