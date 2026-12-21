// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.util.SFGUID;

public class bxt {
    private SFGUID deD = null;
    private SFClanAccessLevelType deE = null;
    private int kS = 0;
    private String kV = null;
    private String kW = null;
    private String Ui = null;
    private int kX = 0;
    private int kY = 0;
    private boolean kZ = false;
    private long la = -1L;
    private int ano = -1;
    private boolean aKJ = false;
    private fsj deF = null;
    private fsj deG = null;
    private fsj deH = null;

    public SFGUID YO() {
        return this.deD;
    }

    public void dU(SFGUID sFGUID) {
        this.deD = sFGUID;
    }

    public SFClanAccessLevelType YP() {
        return this.deE;
    }

    public fsj YQ() {
        return new fsj(this.deE.toString());
    }

    public void a(SFClanAccessLevelType sFClanAccessLevelType) {
        this.deE = sFClanAccessLevelType;
    }

    public int getAlignment() {
        return this.kS;
    }

    public void setAlignment(int n2) {
        this.kS = n2;
    }

    public int uw() {
        return this.kX;
    }

    public void dp(int n2) {
        this.kX = n2;
    }

    public int uy() {
        return this.kY;
    }

    public void dr(int n2) {
        this.kY = n2;
    }

    public String us() {
        return this.kV;
    }

    public void bK(String string) {
        this.kV = string;
        if (this.kV != null && this.kW != null) {
            this.Ui = this.kV + " " + this.kW;
            this.deH = new fsj(this.Ui);
        }
        if (this.kV != null) {
            this.deF = new fsj(this.kV);
        }
    }

    public String YR() {
        return this.Ui;
    }

    public String ut() {
        return this.kW;
    }

    public void bL(String string) {
        this.kW = string;
        if (this.kV != null && this.kW != null) {
            this.Ui = this.kV + " " + this.kW;
            this.deH = new fsj(this.Ui);
        }
        if (this.kW != null) {
            this.deG = new fsj(this.kW);
        }
    }

    public boolean uC() {
        return this.kZ;
    }

    public void aM(boolean bl2) {
        this.kZ = bl2;
    }

    public int uD() {
        return this.ano;
    }

    public void du(int n2) {
        this.ano = n2;
    }

    public fsj YS() {
        return this.deF;
    }

    public fsj YT() {
        return this.deG;
    }

    public fsj YU() {
        return this.deH;
    }

    public long YV() {
        return this.la;
    }

    public void k(long l2) {
        this.la = l2;
    }

    public void pZ(boolean bl2) {
        this.aKJ = bl2;
    }

    public boolean IM() {
        return this.aKJ;
    }
}

