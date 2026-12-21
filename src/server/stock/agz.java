// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class agz
extends ebf {
    private String awF;
    private int awG;
    private SFGUID awH;
    private boolean awI = false;

    public SFGUID vR() {
        return this.awH;
    }

    public String oP() {
        return this.awF;
    }

    public agz(fdn fdn2, String string, SFGUID sFGUID) {
        super(fdn2, 1);
        this.awH = sFGUID;
        this.awF = string;
        this.awG = this.awH.getObjectSpaceGUID();
    }

    @Override
    public void start() {
        if (!hip.ieu) {
            this.pO(0);
            return;
        }
        assert (this.awF != null);
        assert (this.awG > 0);
        assert (this.awH != null);
        this.a(new dmy(this, this.awG, this.awF));
    }

    @Override
    protected void ni() {
        if (!this.awI) {
            this.awI = true;
        }
        this.pO(0);
    }

    @Override
    protected void a(ebt ebt2, int n2) {
        this.pO(n2);
    }
}

