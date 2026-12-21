// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPersistence;
import spenefett.util.SFPersistentStore$Direction;

public class rtf
implements ndu {
    public final nfo crcd = new nfo();
    public final nfo crce = new nfo();
    private final String crcf;
    private final rte crcg = new rte();
    private boolean jcl;
    private static final long crch = 300000000L;
    private boolean cdpl;
    private long crci;

    public rtf(String string) {
        this.crcf = string;
    }

    public final rte xsc() {
        this.vwl();
        return new rte(this.crcg);
    }

    public final void aab(rte rte2) {
        this.vwl();
        rte rte3 = new rte(rte2);
        rte3.xrx();
        if (rte3.equals(this.crcg)) {
            return;
        }
        this.crcg.aaa(rte3);
        this.cdpl = true;
        this.crci = System.nanoTime();
        this.crcd.say();
    }

    public final boolean xsd() {
        return this.cdpl;
    }

    public final boolean xse() {
        if (this.cdpl && System.nanoTime() - this.crci >= 300000000L) {
            this.xsf();
        }
        return !this.cdpl;
    }

    public final void xsf() {
        if (!this.cdpl) {
            return;
        }
        this.cdpl = false;
        this.hkh();
    }

    @Override
    public final boolean persistentPersist(SFPersistence sFPersistence) {
        rte rte2 = this.crcg;
        rte2.crbk = sFPersistence.persist("Style", rte2.crbk);
        rte2.Size = sFPersistence.persist("Size", rte2.Size);
        rte2.chah = sFPersistence.persist("Thickness", rte2.chah);
        rte2.crbl = sFPersistence.persist("Gap", rte2.crbl);
        rte2.crbm = sFPersistence.persist("Dot", rte2.crbm);
        rte2.crbn = sFPersistence.persist("TStyle", rte2.crbn);
        rte2.crbo = sFPersistence.persist("Outline", rte2.crbo);
        rte2.crbp = sFPersistence.persist("OutlineThickness", rte2.crbp);
        rte2.crbq = sFPersistence.persist("ColorPreset", rte2.crbq);
        rte2.crbr = sFPersistence.persist("Red", rte2.crbr);
        rte2.crbs = sFPersistence.persist("Green", rte2.crbs);
        rte2.crbt = sFPersistence.persist("Blue", rte2.crbt);
        rte2.crbu = sFPersistence.persist("Alpha", rte2.crbu);
        rte2.crbv = sFPersistence.persist("UseAlpha", rte2.crbv);
        if (sFPersistence.isReading()) {
            rte2.xrx();
        }
        return sFPersistence.isReading();
    }

    private void vwl() {
        if (this.jcl) {
            return;
        }
        this.jcl = true;
        nie.aaa(this, SFPersistentStore$Direction.INPUT, this.crcf, "GuiPersistence", SFDarkfallConfig.bpim);
    }

    private void hkh() {
        nie.aaa(this, SFPersistentStore$Direction.OUTPUT, this.crcf, "GuiPersistence", SFDarkfallConfig.bpim);
    }
}

