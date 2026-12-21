// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.middlewaremessage.SFMiddlewareMessage;

public class cmq
extends SFMiddlewareMessage {
    private boolean dMP = true;
    private int NodeID = 0;
    private int gP = 0;
    private int M = 0;
    private int dMQ = 0;
    private int dMR = 0;
    private boolean dMS = false;
    private String gS = null;
    private String dMT = null;
    public String OO = "";

    public String toString() {
        return this.getClass().getSimpleName() + "-> Connect: " + this.dMP + ", NodeID: " + this.NodeID + ", AccountID: " + this.gP + ", CharacterID: " + this.M + ", AccountName: " + this.gS;
    }

    cmq() {
        super(258);
    }

    public boolean ahi() {
        return this.dMP;
    }

    public void eA(boolean bl2) {
        this.dMP = bl2;
    }

    public int getNodeID() {
        return this.NodeID;
    }

    public void setNodeID(int n2) {
        this.NodeID = n2;
    }

    public int cB() {
        return this.gP;
    }

    public void L(int n2) {
        this.gP = n2;
    }

    public int IB() {
        return this.M;
    }

    public void gW(int n2) {
        this.M = n2;
    }

    public String cF() {
        return this.gS;
    }

    public void s(String string) {
        this.gS = string;
    }

    public String ahj() {
        return this.dMT;
    }

    public void fp(String string) {
        this.dMT = string;
    }

    public int ahk() {
        return this.dMQ;
    }

    public void lJ(int n2) {
        this.dMQ = n2;
    }

    public boolean isAdmin() {
        return this.dMS;
    }

    public void eB(boolean bl2) {
        this.dMS = bl2;
    }

    public int ahl() {
        return this.dMR;
    }

    public void lK(int n2) {
        this.dMR = n2;
    }
}

