// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.middlewaremessage.SFMiddlewareMessage;

public class lzu
extends SFMiddlewareMessage {
    private boolean ajzi = true;
    private int NodeID = 0;
    private int aol = 0;
    private int dfe = 0;
    private int bity = 0;
    private int dff = 0;
    private int dfg = 0;
    private boolean hjn = false;
    private String aoo = null;
    private String bitz = null;
    public String dfh = "";
    public String cezp = "";

    public String toString() {
        return this.getClass().getSimpleName() + "-> Connect: " + this.ajzi + ", NodeID: " + this.NodeID + ", AccountID: " + this.aol + ", CharacterID: " + this.dfe + ", AccountName: " + this.aoo;
    }

    lzu() {
        super(258);
    }

    public boolean qqj() {
        return this.ajzi;
    }

    public void bji(boolean bl) {
        this.ajzi = bl;
    }

    public int getNodeID() {
        return this.NodeID;
    }

    public void setNodeID(int n) {
        this.NodeID = n;
    }

    public int aei() {
        return this.aol;
    }

    public void abk(int n) {
        this.aol = n;
    }

    public int bnx() {
        return this.dfe;
    }

    public void aiv(int n) {
        this.dfe = n;
    }

    public String aen() {
        return this.aoo;
    }

    public void aaz(String string) {
        this.aoo = string;
    }

    public String qqk() {
        return this.bitz;
    }

    public void blf(String string) {
        this.bitz = string;
    }

    public int qql() {
        return this.bity;
    }

    public void dmb(int n) {
        this.bity = n;
    }

    public boolean isAdmin() {
        return this.hjn;
    }

    public void afm(boolean bl) {
        this.hjn = bl;
    }

    public int qqm() {
        return this.dff;
    }

    public void dmc(int n) {
        this.dff = n;
    }

    public int qqn() {
        return this.dfg;
    }

    public void dmd(int n) {
        this.dfg = n;
    }

    public String yrf() {
        return this.cezp;
    }

    public void chz(String string) {
        this.cezp = string != null ? string : "";
    }
}

