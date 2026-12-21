// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFComponentInventory;
import spenefett.gui.darkfall.components.SFComponentInventory$PercentBarType;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qyk
extends SFComponentInventory {
    private static final double ckca = 0.375;
    private static final double ctpa = 0.75;
    private static final int ckcb = 48;
    private static final int ckcc = 120;
    private static final SFColorRGBA ckcd = new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.6f);
    private static final int ckce = 90;
    private static final int ckcf = 18;
    private static final int ckcg = 4;
    private final boolean ctpb;
    private final lfp ckch;
    private final nkm ckci;
    private final List ckcj = new ArrayList();
    private static final int ckck = 0;
    private static final int ckcl = 1;
    private static final int ckcm = 2;
    private static final int ckcn = 3;
    private static final int ckco = 4;
    private static final double ckcp = 2.0;
    int lrz = 0;
    boolean ado = false;
    private int ckcq = 0;
    private jdz ckcr = null;
    private ipi ckcs = null;

    private static String vya() {
        return nfb.ckic.fjh();
    }

    private static String vyb() {
        return nfb.ckid.fjh();
    }

    public qyk(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, lbb lbb2, htr htr2, SFComponentInventory$PercentBarType sFComponentInventory$PercentBarType) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, lbb2, htr2, sFComponentInventory$PercentBarType);
        this.ctpb = htr2 != null && htr2.aoma == SFInventoryConstants$InventoryType.INVENTORY_LOOT_MONSTER;
        lfp lfp2 = this.ckch = !this.ctpb ? null : new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(90, 18), SFControlButton$Mode.Click, sFGuiDarkfall.axal, qyk.vya());
        if (this.ckch != null) {
            this.ckch.pti().aaa(true, new qyl(this));
        }
        if (this.ctpb) {
            this.ckcr = new jdz(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(48, 48), 120.0f, new nkh(480, 480, "gui/circle_progress_spritesheet.dds"), false);
            this.aal(this.ckcr);
            this.ckcr.abe(ckcd);
            this.ckcr.stop();
        }
        this.ckci = new qym(this, sFGuiDarkfall.axkj);
    }

    @Override
    public void cnd() {
        super.cnd();
        if (this.ovj() != null && this.ckch != null) {
            this.ovj().aal(this.ckch);
            this.vyc();
        }
        SFDarkfallConfig.ckho = true;
        this.ckci.skl();
        this.ckci.skj();
        if (SFDarkfallConfig.ckhn) {
            SFDarkfallConfig.ckhn = false;
            if (this.ctpb) {
                this.ado = true;
                this.lrz = 4;
            }
        }
    }

    @Override
    public void cne() {
        SFDarkfallConfig.ckho = false;
        this.ado = false;
        this.lrz = 0;
        this.ckcs = null;
        this.ckcj.clear();
        if (this.ckci.ski()) {
            this.ckci.skk();
        }
        super.cne();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.vyc();
    }

    private void vyc() {
        if (this.ckch == null) {
            return;
        }
        int n = this.ovn() + (this.ovt() - 90) / 2;
        int n2 = this.ovo() + this.ovu() + 4;
        if (this.ovj() != null && n2 + 18 > this.ovj().ovu()) {
            n2 = this.ovo() + this.ovu() - 18 - 4;
        }
        if (n < this.ovn()) {
            n = this.ovn() + 4;
        }
        if (n2 < 0) {
            n2 = this.ovo() + 4;
        }
        this.ckch.ahl(n, n2);
    }

    void vyd() {
        if (!this.ctpb) {
            return;
        }
        this.ckcj.clear();
        for (ipi ipi2 : nle.aaa(this.oxp(), ipi.class)) {
            if (ipi2 == null) continue;
            this.ckcj.add(ipi2);
        }
        if (this.ckcj.isEmpty()) {
            return;
        }
        Collections.shuffle(this.ckcj);
        this.ckcq = this.ckcj.size();
        this.ado = true;
        this.lrz = 1;
        this.ckch.setText(qyk.vyb());
        this.ckci.skl();
        this.ckci.skj();
        this.vyf();
    }

    void vye() {
        this.ado = false;
        this.lrz = 0;
        this.ckcj.clear();
        this.ckcs = null;
        if (this.ckcr != null) {
            this.ckcr.setStartTime(0.0);
        }
        this.ckci.skl();
        if (this.ckch != null) {
            this.ckch.setText(qyk.vya());
        }
    }

    private void vyf() {
        while (!this.ckcj.isEmpty()) {
            ipi ipi2 = (ipi)this.ckcj.remove(this.ckcj.size() - 1);
            if (ipi2 == null || ipi2.ovj() != this) continue;
            this.ckcs = ipi2;
            if (this.ckcr != null) {
                this.ckcr.ahl(ipi2.ovn() + (ipi2.ovt() - 48) / 2, ipi2.ovo() + (ipi2.ovu() - 48) / 2);
                this.ckcr.ahe(0.375);
                this.ckcr.setStartTime(this.nde().axkj.ryj());
                this.vyh();
            }
            return;
        }
        this.ckcs = null;
        this.vyl();
    }

    void vyg() {
        if (this.ckcs != null && this.ckcs.ovj() == this) {
            this.ckcs.vxy();
        }
        this.ckcs = null;
        this.vyf();
    }

    private void vyh() {
        if (this.ckcr != null && this.ckcr.ovj() == this) {
            this.aam(this.ckcr);
        }
    }

    void vyi() {
        if (this.ckcr == null) {
            return;
        }
        this.vyh();
        this.ckcr.acq(new SFGameTime(0.0, this.nde().axkj.ryj(), 0, 0));
    }

    boolean yef() {
        try {
            return this.ndf().aofz.xav();
        }
        catch (Exception exception) {
            return false;
        }
    }

    private void vyl() {
        this.lrz = 2;
        this.ckci.skl();
    }

    void vym() {
        int n = nle.aaa(this.oxp(), ipi.class).size();
        int n2 = this.ckcq - n;
        if (n2 < 0) {
            n2 = 0;
        }
        if (this.ckch != null) {
            this.ckch.setText(n2 + " / " + this.ckcq);
        }
        this.lrz = 3;
        this.ckci.skl();
    }
}

