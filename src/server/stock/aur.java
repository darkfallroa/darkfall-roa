// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gui.darkfall.SFGuiItemClass$Kind;
import spenefett.util.SFGUID;
import spenefett.util.SFRectangle;

public class aur
extends inm {
    public static final ije biK = new ije();
    public static final aur biL = aur.gb(lft.las);
    public static final aur biM = aur.gb(lft.leV);
    public static final aur biN = aur.gb(lft.kYg);
    public static final aur biO = aur.gb(lft.kXY);
    public static final aur biP = aur.gb(lft.kZw);
    public static final aur biQ = aur.gb(lft.lbx);
    public static final aur biR = aur.gb(lft.lbX);
    public static final aur biS = aur.gb(lft.lbY);
    public static final aur biT = aur.gb(lft.lbZ);
    public static final aur biU = aur.gb(lft.lbs);
    public static final aur biV = aur.gb(lft.lbu);
    public static final aur biW = aur.gb(lft.lbv);
    public static final aur biX = aur.gb(lft.lbw);
    public static final aur biY = aur.gb(lft.lbO);
    public static final aur biZ = aur.gb(lft.lby);
    public static final aur bja = aur.gb(lft.lbz);
    public static final aur bjb = aur.gb(lft.lbA);
    public static final aur bjc = aur.gb(lft.lbB);
    public static final aur bjd = aur.gb(lft.lbC);
    public static final aur bje = aur.gb(lft.lbD);
    public static final aur bjf = aur.gb(lft.lbE);
    public static final aur bjg = aur.gb(lft.lbF);
    public static final aur bjh = aur.gb(lft.lbG);
    public static final aur bji = aur.gb(lft.lbH);

    public static aur gb(int n2) {
        assert (hsj.bvJ().contains(n2));
        return (aur)aur.b(n2, SFGuiItemClass$Kind.Resource);
    }

    protected aur(int n2) {
        super(n2);
    }

    protected aur(int n2, boolean bl2) {
        super(n2, bl2);
    }

    @Override
    public SFGuiItemClass$Kind ET() {
        return SFGuiItemClass$Kind.Resource;
    }

    public final aax eo(int n2) {
        return this.Fa().eo(n2);
    }

    public final SFPaperdollConstants$LayerTypes zr() {
        return this.Fa().zr();
    }

    public final boolean zt() {
        return this.Fa().zt();
    }

    public final boolean zu() {
        return this.Fa().zu();
    }

    public final boolean zv() {
        cex cex2 = this.Fa();
        if (cex2 == null) {
            return false;
        }
        return cex2.zv();
    }

    public final boolean EU() {
        return this.Fa().add();
    }

    public final boolean EV() {
        return this.Fa().EV();
    }

    public final lzk zw() {
        return this.Fa().zw();
    }

    public final dsy[] EW() {
        return ayv.gF(this.Type);
    }

    public final boolean a(eis eis2, eis eis3, boolean bl2) {
        assert (eis2 != null);
        return gsr.a(eis2.fnQ.fnS, eis2.fnS, eis3 == null ? SFInventoryConstants$InventoryType.INVENTORY_NONE : eis3.fnQ.fnS, eis3 == null ? SFInventoryConstants$InventoryType.INVENTORY_NONE : eis3.fnS, bl2, this.Type);
    }

    public final float EX() {
        return this.Fa().acZ();
    }

    public final aur EY() {
        return (aur)this.bHe();
    }

    @Override
    public lzk kS() {
        return this.Fa().kS();
    }

    @Override
    public lzk EZ() {
        return kcc.jZk;
    }

    @Override
    public boolean kT() {
        return this.Fa().kT();
    }

    @Override
    public kyi kU() {
        return this.Fa().kU();
    }

    @Override
    public SFRectangle kV() {
        return this.Fa().kV();
    }

    @Override
    public SFRectangle kW() {
        return this.Fa().kW();
    }

    @Override
    public boolean l(int n2, int n3) {
        SFRectangle sFRectangle = this.kV();
        lzk lzk2 = this.kS();
        if ((n2 += sFRectangle.X) < 0 || (n3 += sFRectangle.Y) < 0 || n2 >= lzk2.ang.W || n3 >= lzk2.ang.H) {
            return true;
        }
        return this.kU().aA(n2, n3);
    }

    @Override
    public lqj a(dow dow2, SFGUID sFGUID) {
        return new clk(dow2, sFGUID, this);
    }

    @Override
    public inm by(int n2) {
        return new aur(n2);
    }

    @Override
    protected dux kX() {
        return hsj.bvJ();
    }

    private cex Fa() {
        return (cex)hsj.bvJ().pi(this.Type);
    }
}

