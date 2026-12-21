// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class vi
extends gky {
    public static final int NEW = 1;
    public static final int DELETE = 2;
    public static final int TR = 4;
    private int TS = 0;
    private String AttachPointName;
    private String li;
    private SFGUID TT;
    private SFGUID TU;
    private SFGUID RelationGUID;
    private int TV;
    private String TW;
    private SFVector3 Hg;
    protected boolean ll = false;
    protected boolean TX = false;

    vi() {
        super(4112);
    }

    public String getAttachPointName() {
        return this.AttachPointName;
    }

    public void setAttachPointName(String string) {
        this.AttachPointName = string;
    }

    public String oo() {
        return this.li;
    }

    public void bd(String string) {
        this.li = string;
    }

    public SFGUID op() {
        return this.TT;
    }

    public void ap(SFGUID sFGUID) {
        this.TT = sFGUID;
    }

    public SFGUID oq() {
        return this.TU;
    }

    public void aq(SFGUID sFGUID) {
        this.TU = sFGUID;
    }

    public String or() {
        return this.TW;
    }

    public void be(String string) {
        this.TW = string;
    }

    public SFVector3 kD() {
        return this.Hg;
    }

    public void s(SFVector3 sFVector3) {
        this.Hg = sFVector3;
    }

    public boolean os() {
        return this.ll;
    }

    public void ac(boolean bl2) {
        this.ll = bl2;
    }

    public int ot() {
        return this.TS;
    }

    public void ci(int n2) {
        this.TS = n2;
    }

    public final SFGUID jh() {
        return this.RelationGUID;
    }

    public final void G(SFGUID sFGUID) {
        this.RelationGUID = sFGUID;
    }

    public int ou() {
        return this.TV;
    }

    public void cj(int n2) {
        this.TV = n2;
    }

    public boolean ov() {
        return this.TX;
    }

    public void ad(boolean bl2) {
        this.TX = bl2;
    }
}

