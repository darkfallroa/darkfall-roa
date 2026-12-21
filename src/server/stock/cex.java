// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ActivatableActions;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.util.SFRectangle;

public class cex
extends fcv
implements amb {
    private lzk hO = null;
    private lzk dBK = null;
    private String ev = null;
    private SFInventoryConstants$ActivatableActions dBL = null;
    private boolean dBM = false;
    private boolean dBN = false;
    private SFPaperdollConstants$LayerTypes br = SFPaperdollConstants$LayerTypes.LAYER_NONE;
    private float dBO = 0.0f;
    private kyi dBP;
    private SFRectangle dBQ;
    private SFRectangle dBR;
    private String cmk = null;
    private String dBS = null;
    private eme dBT = null;
    private static dux ResourceTree = hsj.bvJ();

    @Override
    public lzk kS() {
        return this.hO;
    }

    public void b(lzk lzk2) {
        assert (lzk2 != null);
        this.hO = lzk2;
    }

    public lzk acW() {
        return this.dBK;
    }

    public void c(lzk lzk2) {
        assert (lzk2 != null);
        this.dBK = lzk2;
    }

    public String bv() {
        return this.ev;
    }

    public void o(String string) {
        assert (string != null);
        this.ev = string;
    }

    @Override
    public boolean kT() {
        if (this.dBL == null) {
            return false;
        }
        return this.dBL != SFInventoryConstants$ActivatableActions.ACTIVATABLE_ACTION_NONE;
    }

    public SFInventoryConstants$ActivatableActions acX() {
        return this.dBL;
    }

    public void a(SFInventoryConstants$ActivatableActions sFInventoryConstants$ActivatableActions) {
        assert (sFInventoryConstants$ActivatableActions != null);
        this.dBL = sFInventoryConstants$ActivatableActions;
    }

    public boolean acY() {
        return this.dBM;
    }

    public void eq(boolean bl2) {
        this.dBM = bl2;
    }

    @Override
    public boolean zu() {
        return this.dBN;
    }

    @Override
    public boolean zv() {
        return ResourceTree.isDescendant(this.Type, lft.laj);
    }

    @Override
    public lzk zw() {
        return lft.JH(this.Type);
    }

    public void er(boolean bl2) {
        this.dBN = bl2;
    }

    @Override
    public SFPaperdollConstants$LayerTypes zr() {
        return this.br;
    }

    public void a(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        this.br = sFPaperdollConstants$LayerTypes;
    }

    public float acZ() {
        return this.dBO;
    }

    public void dy(float f2) {
        this.dBO = f2;
    }

    @Override
    public kyi kU() {
        return this.dBP;
    }

    public void a(kyi kyi2) {
        assert (kyi2 != null);
        this.dBP = kyi2;
    }

    @Override
    public SFRectangle kV() {
        assert (this.dBQ != null);
        return new SFRectangle(this.dBQ);
    }

    public SFRectangle kW() {
        assert (this.dBR != null);
        return new SFRectangle(this.dBR);
    }

    public void e(SFRectangle sFRectangle) {
        assert (sFRectangle != null);
        assert (sFRectangle.X >= 0);
        assert (sFRectangle.Y >= 0);
        assert (sFRectangle.W <= this.hO.ang.W);
        assert (sFRectangle.H <= this.hO.ang.H);
        assert (sFRectangle.X + sFRectangle.W <= this.hO.ang.W);
        assert (sFRectangle.Y + sFRectangle.H <= this.hO.ang.H);
        this.dBQ = sFRectangle;
    }

    public void f(SFRectangle sFRectangle) {
        assert (sFRectangle != null);
        assert (sFRectangle.X >= 0);
        assert (sFRectangle.Y >= 0);
        assert (sFRectangle.W <= this.hO.ang.W);
        assert (sFRectangle.H <= this.hO.ang.H);
        assert (sFRectangle.X + sFRectangle.W <= this.hO.ang.W);
        assert (sFRectangle.Y + sFRectangle.H <= this.hO.ang.H);
        this.dBR = sFRectangle;
    }

    public String Km() {
        return this.cmk;
    }

    public void dF(String string) {
        this.cmk = string;
    }

    public String ada() {
        return this.dBS;
    }

    public void fg(String string) {
        this.dBS = string;
    }

    public void b(cex cex2) {
        cex2.b(this.hO);
        cex2.c(this.dBK);
        cex2.o(this.ev);
        cex2.a(this.dBL);
        cex2.eq(this.dBM);
        cex2.er(this.dBN);
        cex2.a(this.br);
        cex2.a(this.dBP);
        cex2.e(this.dBQ);
        cex2.f(this.dBR);
    }

    @Override
    public aax eo(int n2) {
        return euj.aN(n2, this.Type);
    }

    @Override
    public hbe KQ() {
        if (this.dBT == null) {
            this.dBT = this.adb();
        }
        return new fsj(this.dBT.getStringValue());
    }

    @Override
    public ffv Nw() {
        int n2 = ResourceTree.ph(this.Type);
        if (n2 < 0) {
            return null;
        }
        return (ffv)((Object)ResourceTree.pi(n2));
    }

    @Override
    public amb zs() {
        return (amb)this.Nw();
    }

    @Override
    public boolean zt() {
        return this.br != SFPaperdollConstants$LayerTypes.LAYER_NONE;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFFResourceListItem:");
        stringBuilder.append("super=");
        stringBuilder.append(super.toString());
        stringBuilder.append(";");
        stringBuilder.append("ResourceType:");
        stringBuilder.append(this.Type);
        stringBuilder.append("Name:'");
        stringBuilder.append(this.getName());
        stringBuilder.append("', Description:'");
        stringBuilder.append(this.cIj);
        stringBuilder.append("', Texture:'");
        stringBuilder.append(this.hO);
        stringBuilder.append("', Stackable: ");
        stringBuilder.append(this.dBN);
        return stringBuilder.toString();
    }

    private eme adb() {
        eme eme2;
        if (this.dBM && (eme2 = (eme)lft.cf(this.Type, 1328)) != null) {
            return eme2;
        }
        return this.adc();
    }

    private eme adc() {
        eme eme2 = new eme();
        eme2.setType(1328);
        eme2.ib(lft.U(this.Type, this.getName()));
        return eme2;
    }

    @Override
    public boolean a(amb amb2) {
        return ResourceTree.isDescendant(this.Type, amb2.getType());
    }

    public boolean add() {
        return ResourceTree.isDescendant(this.Type, lft.kZn);
    }

    public boolean EV() {
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = SFInventoryConstants$WeaponTypes.getWeaponType(this.Type);
        if (sFInventoryConstants$WeaponTypes == null) {
            return false;
        }
        return SFInventoryConstants$WeaponTypes.isTwoHandedWeapon(sFInventoryConstants$WeaponTypes);
    }
}

