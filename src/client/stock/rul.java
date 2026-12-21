// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPersistence;
import spenefett.util.SFPersistentStore$Direction;

public class rul
implements ndu {
    public static final int crnb = 2;
    private static final int crnc = 1;
    public static final int crnd = 10;
    private static final String crne = "hotbar_layout.xml";
    private static final String crnf = "Vertical";
    private static final String crng = "Horizontal";
    private final nfo crnh = new nfo();
    private boolean crni = false;
    private int crnj = 1;
    private boolean crnk = false;
    private boolean crnl = false;
    private boolean kue = false;
    private boolean crnm = false;
    private boolean jcl = false;

    public final nfo xuv() {
        return this.crnh;
    }

    public final boolean xuw() {
        this.vwl();
        return this.crni;
    }

    public final void byb(boolean bl) {
        this.vwl();
        if (bl == this.crni) {
            return;
        }
        this.crni = bl;
        this.hkh();
        this.crnh.say();
    }

    public final int xux() {
        this.vwl();
        return this.crnj;
    }

    public final void flh(int n) {
        this.vwl();
        n = rul.eqj(n);
        if (n == this.crnj) {
            return;
        }
        this.crnj = n;
        this.hkh();
    }

    public final boolean xuy() {
        this.vwl();
        return this.crnk;
    }

    public final void byc(boolean bl) {
        this.vwl();
        if (bl == this.crnk) {
            return;
        }
        this.crnk = bl;
        this.hkh();
    }

    public final boolean xuz() {
        this.vwl();
        if (this.crnl || this.kue || this.crnm) {
            return false;
        }
        this.crnl = true;
        this.crnk = true;
        this.hkh();
        return true;
    }

    @Override
    public final boolean persistentPersist(SFPersistence sFPersistence) {
        if (sFPersistence.isReading()) {
            this.aav(sFPersistence);
            return true;
        }
        sFPersistence.persist("SchemaVersion", 2);
        sFPersistence.persist("MinReaderVersion", 1);
        SFPersistence sFPersistence2 = sFPersistence.newScope("MainBar");
        sFPersistence2.persist("Orientation", this.crni ? crng : crnf);
        sFPersistence2.persist("BandsShown", this.crnj);
        sFPersistence.newScope("Sections").persist("Count", 0);
        SFPersistence sFPersistence3 = sFPersistence.newScope("WeaponDropdown");
        sFPersistence3.persist("Expanded", this.crnk);
        sFPersistence3.persist("Introduced", this.crnl);
        return false;
    }

    private void aav(SFPersistence sFPersistence) {
        boolean bl;
        int n = sFPersistence.persist("SchemaVersion", -1);
        if (n < 1) {
            return;
        }
        int n2 = sFPersistence.persist("MinReaderVersion", n);
        if (n2 > 2) {
            this.kue = true;
            return;
        }
        SFPersistence sFPersistence2 = sFPersistence.newScope("MainBar");
        String string = sFPersistence2.persist("Orientation", "");
        if (crng.equals(string)) {
            bl = true;
        } else if (crnf.equals(string)) {
            bl = false;
        } else {
            this.crnm = true;
            return;
        }
        this.crni = bl;
        this.crnj = rul.eqj(sFPersistence2.persist("BandsShown", 1));
        SFPersistence sFPersistence3 = sFPersistence.newScope("WeaponDropdown");
        this.crnk = sFPersistence3.persist("Expanded", false);
        this.crnl = sFPersistence3.persist("Introduced", false);
    }

    private static int eqj(int n) {
        if (n < 1) {
            return 1;
        }
        if (n > 10) {
            return 10;
        }
        return n;
    }

    private void vwl() {
        if (this.jcl) {
            return;
        }
        this.jcl = true;
        nie.aaa(this, SFPersistentStore$Direction.INPUT, crne, "GuiPersistence", SFDarkfallConfig.bpim);
    }

    private void hkh() {
        if (this.kue) {
            return;
        }
        nie.aaa(this, SFPersistentStore$Direction.OUTPUT, crne, "GuiPersistence", SFDarkfallConfig.bpim);
    }
}

