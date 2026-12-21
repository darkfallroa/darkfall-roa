// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class hfz
extends hge {
    public static final int aknc = 1;
    public static final int aknd = 2;
    public static final int akne = 4;
    private int aknf = 0;
    private String AttachPointName;
    private String bgz;
    private SFGUID akng;
    private SFGUID aknh;
    private SFGUID RelationGUID;
    private int bgy;
    private String akni;
    private SFVector3 bha;
    protected boolean gpw = false;
    protected boolean aknj = false;

    hfz() {
        super(4112);
    }

    public String getAttachPointName() {
        return this.AttachPointName;
    }

    public void setAttachPointName(String string) {
        this.AttachPointName = string;
    }

    public String amx() {
        return this.bgz;
    }

    public void aby(String string) {
        this.bgz = string;
    }

    public SFGUID lrm() {
        return this.akng;
    }

    public void bjn(SFGUID sFGUID) {
        this.akng = sFGUID;
    }

    public SFGUID lrn() {
        return this.aknh;
    }

    public void bjo(SFGUID sFGUID) {
        this.aknh = sFGUID;
    }

    public String lro() {
        return this.akni;
    }

    public void awt(String string) {
        this.akni = string;
    }

    public SFVector3 amy() {
        return this.bha;
    }

    public void aas(SFVector3 sFVector3) {
        this.bha = sFVector3;
    }

    public boolean lln() {
        return this.gpw;
    }

    public void aev(boolean bl) {
        this.gpw = bl;
    }

    public int lrp() {
        return this.aknf;
    }

    public void cvh(int n) {
        this.aknf = n;
    }

    public final SFGUID lrq() {
        return this.RelationGUID;
    }

    public final void bjp(SFGUID sFGUID) {
        this.RelationGUID = sFGUID;
    }

    public int amw() {
        return this.bgy;
    }

    public void acp(int n) {
        this.bgy = n;
    }

    public boolean lrr() {
        return this.aknj;
    }

    public void azm(boolean bl) {
        this.aknj = bl;
    }
}

