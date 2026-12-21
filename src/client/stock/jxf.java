// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class jxf
extends hpd {
    private static final SFSize chir = new SFSize(180, 68);
    private hue asby;
    private SFPoint awco;
    private String cvzt;
    private int cvzu;

    public jxf(SFGuiDarkfall sFGuiDarkfall, int n, SFPoint sFPoint) {
        super(sFGuiDarkfall, null, "Partymember" + n, 828, null);
        this.awco = sFPoint;
    }

    public void abg(SFPoint sFPoint) {
        this.awco = sFPoint;
    }

    public final hue osg() {
        return this.asby;
    }

    public final void aac(hue hue2) {
        this.asby = hue2;
        if (hue2 != null) {
            this.cvzt = hue2.aooe.fjh();
        }
    }

    public final boolean aaq(nlg nlg2) {
        return this.cvzt != null && this.cvzt.equals(nlg2.fjh());
    }

    public final int yoj() {
        return this.cvzu;
    }

    public final void fqv(int n) {
        this.cvzu = n;
    }

    @Override
    protected boolean aac(SFPersistence sFPersistence) {
        boolean bl = super.aac(sFPersistence);
        this.cvzt = sFPersistence.persist("Member", this.cvzt);
        this.cvzu = sFPersistence.persist("Vacated", this.cvzu);
        return bl;
    }

    @Override
    protected hus mfr() {
        assert (this.asby != null);
        SFSize sFSize = jxf.aag(this.amlx);
        qqf qqf2 = new qqf(this.amlx, null, SFPoint.ZERO, chir, this.asby);
        hwu hwu2 = new hwu(this.amlx, null, this.awco, sFSize, this.amlx.anox, this.asby.aooe);
        hwu2.aaz(qqf2);
        return hwu2;
    }

    @Override
    public String toString() {
        return super.toString() + " Partymember " + this.asby.aooe.fjh();
    }

    public static SFSize aag(SFGuiDarkfall sFGuiDarkfall) {
        SFSize sFSize = chir;
        SFSize sFSize2 = sFGuiDarkfall.anox.aorp.axdw.axud.piq();
        sFSize = sFSize.aau(sFSize2);
        return sFSize;
    }

    private static SFPoint aab(SFGuiDarkfall sFGuiDarkfall, SFSize sFSize) {
        SFRectangle sFRectangle = new SFRectangle(SFPoint.ZERO, sFGuiDarkfall.axln.ovl());
        sFRectangle = sFRectangle.newExpanded(-(sFRectangle.W / 4), -(sFRectangle.H / 4));
        SFPoint sFPoint = sFRectangle.newRandomPoint(sFGuiDarkfall.mfz().aofp);
        return new SFPoint(sFPoint.X - sFSize.W / 2, sFPoint.Y - sFSize.H / 2);
    }
}

