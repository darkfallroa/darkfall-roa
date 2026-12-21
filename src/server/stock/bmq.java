// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bmq {
    public static final int cEI = 0;
    public static final int cEJ = 1;
    public static final int cEK = 2;
    public static final int cEL = 3;
    public static final int cEM = 4;
    public static final int cEN = 5;
    public static final int cEO = 6;
    public static final int cEP = 7;
    private SFGUID mD;
    private String cV;
    private String gS;
    private String cEQ;
    private SFVector3 aCl = new SFVector3();
    private boolean cER = false;
    private int Type = 0;
    private int Race;
    private int cES;
    private int NodeID;

    public SFGUID SE() {
        return this.mD;
    }

    public void dt(SFGUID sFGUID) {
        this.mD = sFGUID;
    }

    public String getInfo() {
        return this.cEQ;
    }

    public void setInfo(String string) {
        if (string == null) {
            return;
        }
        this.cEQ = string;
    }

    public int getType() {
        return this.Type;
    }

    public void setType(int n2) {
        this.Type = n2;
    }

    public String kQ() {
        return this.cV;
    }

    public void al(String string) {
        if (string == null) {
            return;
        }
        this.cV = string;
    }

    public String cF() {
        return this.gS;
    }

    public void s(String string) {
        if (string == null) {
            return;
        }
        this.gS = string;
    }

    public SFVector3 xf() {
        return this.aCl;
    }

    public void A(SFVector3 sFVector3) {
        this.aCl = sFVector3;
    }

    public boolean SF() {
        return this.cER;
    }

    public void dl(boolean bl2) {
        this.cER = bl2;
    }

    public final int getRace() {
        return this.Race;
    }

    public final void setRace(int n2) {
        this.Race = n2;
    }

    public final int SG() {
        return this.cES;
    }

    public final void ix(int n2) {
        this.cES = n2;
    }

    public int getNodeID() {
        return this.NodeID;
    }

    public void setNodeID(int n2) {
        this.NodeID = n2;
    }
}

