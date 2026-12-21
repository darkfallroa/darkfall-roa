// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPersistence;
import spenefett.util.SFPersistentStore$Direction;

public class qzo
implements ndu {
    public static final int ckkl = 80;
    public static final int ckkm = 150;
    public static final int ckkn = 100;
    private static final String ckko = "gui_scale.xml";
    public static final qzo ckkp = new qzo();
    private int ckkq = 100;
    private boolean jcl = false;

    private qzo() {
    }

    public int vzl() {
        this.vwl();
        return qzo.eqj(this.ckkq);
    }

    public void eqi(int n) {
        this.vwl();
        int n2 = qzo.eqj(n);
        if (n2 == this.ckkq) {
            return;
        }
        this.ckkq = n2;
        this.hkh();
    }

    @Override
    public final boolean persistentPersist(SFPersistence sFPersistence) {
        this.ckkq = sFPersistence.persist("GuiScale", this.ckkq);
        return sFPersistence.isReading();
    }

    private static int eqj(int n) {
        if (n < 80) {
            return 80;
        }
        if (n > 150) {
            return 150;
        }
        return n;
    }

    private void vwl() {
        if (this.jcl) {
            return;
        }
        this.jcl = true;
        nie.aaa(this, SFPersistentStore$Direction.INPUT, ckko, "GuiPersistence", SFDarkfallConfig.bpim);
        this.ckkq = qzo.eqj(this.ckkq);
    }

    private void hkh() {
        nie.aaa(this, SFPersistentStore$Direction.OUTPUT, ckko, "GuiPersistence", SFDarkfallConfig.bpim);
    }
}

