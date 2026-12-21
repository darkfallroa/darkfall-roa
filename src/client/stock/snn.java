// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPersistence;
import spenefett.util.SFPersistentStore$Direction;

public final class snn
implements ndu {
    public static final snn cyny = new snn();
    private static final String cynz = "midi_input.xml";
    private boolean Enabled = true;
    private String cyoa = "";
    private boolean jcl = false;
    private volatile int cmjr = 0;

    private snn() {
    }

    public synchronized boolean isEnabled() {
        this.vwl();
        return this.Enabled;
    }

    public synchronized String ysr() {
        this.vwl();
        return this.cyoa;
    }

    public synchronized void setEnabled(boolean bl) {
        this.vwl();
        this.Enabled = bl;
        ++this.cmjr;
        this.hkh();
    }

    public synchronized void csd(String string) {
        this.vwl();
        this.cyoa = string == null ? "" : string;
        ++this.cmjr;
        this.hkh();
    }

    public int xkd() {
        return this.cmjr;
    }

    @Override
    public final boolean persistentPersist(SFPersistence sFPersistence) {
        this.Enabled = sFPersistence.persist("Enabled", this.Enabled);
        this.cyoa = sFPersistence.persist("Device", this.cyoa);
        if (this.cyoa == null) {
            this.cyoa = "";
        }
        return true;
    }

    private void vwl() {
        if (this.jcl) {
            return;
        }
        this.jcl = true;
        nie.aaa(this, SFPersistentStore$Direction.INPUT, cynz, "GuiPersistence", SFDarkfallConfig.bpim);
    }

    private void hkh() {
        nie.aaa(this, SFPersistentStore$Direction.OUTPUT, cynz, "GuiPersistence", SFDarkfallConfig.bpim);
    }
}

