// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qfk
extends kgd {
    public static final int ceiw = 32;
    private final SFGuiDarkfall ceix;
    private kvo aynv;
    private nkh asex;
    private int ayod = -1;
    private String ceiy = "";
    private String ceiz = "";

    public qfk(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint) {
        super(sFGuiDarkfall, "House upgrade icon", sFPoint, new SFSize(32, 32));
        this.ceix = sFGuiDarkfall;
        this.pex();
    }

    public void aaa(int n, String string, String string2, nkh nkh2) {
        this.ayod = n;
        this.ceiy = string == null ? "" : string;
        this.ceiz = string2 == null ? "" : string2;
        this.aaf(nkh2);
        this.bew(false);
    }

    public void pex() {
        this.ayod = -1;
        this.ceiy = "";
        this.ceiz = "";
        if (this.aynv != null) {
            this.aynv.bew(true);
        }
        this.bew(true);
    }

    private void aaf(nkh nkh2) {
        if (nkh2 == null) {
            this.asex = null;
            if (this.aynv != null) {
                this.aynv.bew(true);
            }
            return;
        }
        if (this.aynv == null) {
            this.aynv = new kvo((kbr)this.ceix, "House upgrade icon sprite", SFPoint.ZERO, new SFSize(32, 32), nkh2);
            this.aal(this.aynv);
            this.asex = nkh2;
        } else if (nkh2 != this.asex) {
            this.aynv.aag(nkh2);
            this.asex = nkh2;
        }
        this.aynv.bew(false);
    }

    @Override
    public void lzu() {
        if (this.ayod < 0) {
            return;
        }
        ArrayList<kdu> arrayList = new ArrayList<kdu>();
        arrayList.add(new kdu(this.ceix.axbn, this.ceiy));
        if (this.ceiz.length() > 0) {
            arrayList.add(new kdu(this.ceix.axbq, this.ceiz));
        }
        this.ceix.aaa(this.asex, arrayList);
    }
}

