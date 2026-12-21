// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.util.SFGUID;

public class jnl
implements hkl {
    private SFGUID GUID = null;
    private SFGUID Mc = null;
    private SFGUID dFL = null;
    private SFGUID aNO = null;
    private int ka = 0;
    private int ResourceType = 0;
    private int jW = 0;
    private SFPaperdollConstants$LayerTypes br = null;
    private SFEnchantmentConstants$EnchantmentSlotTypes sa;
    private int cRt = -1;
    private boolean cRu = true;
    private String DisplayName = null;
    private dsy[] jZ = null;

    public jnl() {
    }

    public jnl(jnl jnl2) {
        this.GUID = jnl2.GUID;
        this.ResourceType = jnl2.ResourceType;
        this.b(jnl2);
    }

    @Override
    public SFGUID getGUID() {
        return this.GUID;
    }

    public void setGUID(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    @Override
    public SFGUID rL() {
        return this.Mc;
    }

    public void aM(SFGUID sFGUID) {
        this.Mc = sFGUID;
    }

    public SFGUID aek() {
        return this.dFL;
    }

    public void ez(SFGUID sFGUID) {
        this.dFL = sFGUID;
    }

    @Override
    public SFGUID brV() {
        return this.aNO;
    }

    public void kp(SFGUID sFGUID) {
        this.aNO = sFGUID;
    }

    @Override
    public int WQ() {
        return this.ka;
    }

    public void jo(int n2) {
        this.ka = n2;
    }

    @Override
    public int br() {
        return this.ResourceType;
    }

    public void S(int n2) {
        this.ResourceType = n2;
    }

    @Override
    public int eo() {
        return this.jW;
    }

    public void aa(int n2) {
        this.jW = n2;
    }

    @Override
    public SFPaperdollConstants$LayerTypes zr() {
        return this.br;
    }

    public void a(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        this.br = sFPaperdollConstants$LayerTypes;
    }

    @Override
    public SFEnchantmentConstants$EnchantmentSlotTypes agf() {
        return this.sa;
    }

    public void f(SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        this.sa = sFEnchantmentConstants$EnchantmentSlotTypes;
    }

    @Override
    public int WS() {
        return this.cRt;
    }

    public void jq(int n2) {
        this.cRt = n2;
    }

    @Override
    public boolean WU() {
        return this.cRu;
    }

    public void dG(boolean bl2) {
        this.cRu = bl2;
    }

    public String getDisplayName() {
        return this.DisplayName;
    }

    public void setDisplayName(String string) {
        this.DisplayName = string;
    }

    public void b(jnl jnl2) {
        assert (jnl2 != null);
        assert (this.GUID.equals(jnl2.getGUID()));
        assert (this.ResourceType == jnl2.br());
        this.Mc = jnl2.rL();
        this.dFL = jnl2.aek();
        this.aNO = jnl2.brV();
        this.jW = jnl2.eo();
        this.br = jnl2.br;
        this.cRt = jnl2.WS();
        this.sa = jnl2.agf();
        this.cRu = jnl2.WU();
        this.ka = jnl2.ka;
        this.DisplayName = jnl2.getDisplayName();
        this.jZ = new dsy[jnl2.jZ.length];
        int n2 = this.jZ.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.jZ[i2] = jnl2.jZ[i2].FE();
        }
    }

    public final boolean c(jnl jnl2) {
        return this.GUID.equals(jnl2.GUID);
    }

    public boolean equals(Object object) {
        if (object == null) {
            return false;
        }
        if (object instanceof jnl) {
            return this.c((jnl)object);
        }
        dkh.c(0, "SFResourceItem", "equals() Comparing to different object: " + object.getClass().getName());
        assert (false);
        return false;
    }

    public String WZ() {
        return this.br.name();
    }

    @Override
    public final amb brT() {
        amb amb2 = hsj.AM(this.ResourceType);
        if (amb2 == null) {
            dkh.c(5, "SFResourceItem", "getResourceItemClass() No ResourceItemClass found for item " + this.GUID + " with resourcetype=" + this.ResourceType);
            assert (false);
        }
        return amb2;
    }

    public String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }

    public boolean zt() {
        amb amb2 = this.brT();
        if (amb2 == null) {
            dkh.c(5, "SFResourceItem", "isAttachable() No ResourceItemClass found for item " + this.GUID + " with resourcetype=" + this.ResourceType);
            return false;
        }
        return amb2.zt();
    }

    public boolean Xa() {
        return this.cRt >= 0;
    }

    public boolean Xb() {
        return this.sa != null;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFResourceItem: ");
        stringBuilder.append("GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" ");
        stringBuilder.append(this.getResourceName());
        if (this.brT().zu()) {
            stringBuilder.append(" (");
            stringBuilder.append(this.jW);
            stringBuilder.append(")");
        }
        return stringBuilder.toString();
    }

    public String jK() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFResourceItem: ");
        stringBuilder.append("GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("' Quantity=");
        stringBuilder.append(this.jW);
        return stringBuilder.toString();
    }

    @Override
    public dsy[] ey() {
        return this.jZ;
    }

    @Override
    public boolean jr(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFResourceItem", "containsAttribute() AttributeType is invalid.");
            return false;
        }
        if (this.jZ == null) {
            return false;
        }
        return this.jw(n2) != null;
    }

    public dsy js(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFResourceItem", "getAttribute() AttributeType is invalid.");
            return null;
        }
        return this.jw(n2);
    }

    public efr jt(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFResourceItem", "getFloatAttribute() AttributeType is invalid.");
            return null;
        }
        return (efr)this.jw(n2);
    }

    public float q(int n2) {
        efr efr2 = this.jt(n2);
        if (efr2 == null) {
            dkh.c(0, "SFResourceItem", "getFloatAttributeValue() Attribute '" + nc.bg(n2) + "' was not found.");
            return 0.0f;
        }
        return efr2.OX();
    }

    public biu ju(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFResourceItem", "getIntegerAttribute() AttributeType is invalid.");
            return null;
        }
        return (biu)this.jw(n2);
    }

    public void l(int n2, float f2) {
        efr efr2 = this.jt(n2);
        if (efr2 == null) {
            efr2 = new efr();
            efr2.setType(n2);
            efr2.cL(f2);
            this.d(efr2);
        } else {
            efr2.cL(f2);
        }
    }

    public void c(dsy dsy2) {
        if (dsy2 == null) {
            dkh.c(5, "SFResourceItem", "updateAttribute() Attribute is null.");
            return;
        }
        switch (dsy2.getDataType()) {
            case 1: {
                this.a((bee)dsy2);
                break;
            }
            case 2: {
                this.c((efr)dsy2);
                break;
            }
            case 3: {
                this.a((biu)dsy2);
                break;
            }
            case 6: {
                this.a((avv)dsy2);
                break;
            }
            case 7: {
                this.b((eme)dsy2);
                break;
            }
            default: {
                dkh.c(5, "SFResourceItem", "updateAttribute() Unhandled datatype provided: '" + dsy2.auq() + "'");
                return;
            }
        }
    }

    private void d(dsy dsy2) {
        if (dsy2 == null) {
            dkh.c(5, "SFResourceItem", "addAttribute() Attribute is null.");
            return;
        }
        if (this.jr(dsy2.getType())) {
            dkh.c(5, "SFResourceItem", "addAttribute() Item " + this.GUID + " already contains attribute '" + dsy2.getName() + "'");
            this.c(dsy2);
            return;
        }
        if (this.jZ == null) {
            this.jZ = new dsy[1];
            this.jZ[0] = dsy2;
            return;
        }
        dsy[] dsyArray = new dsy[this.jZ.length + 1];
        for (dsy dsyArray[var3_3] : this.jZ) {
        }
        dsyArray[this.jZ.length] = dsy2;
        this.jZ = dsyArray;
    }

    private dsy jw(int n2) {
        assert (n2 > 0);
        if (this.jZ == null) {
            return null;
        }
        int n3 = this.jZ.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (this.jZ[i2].getType() != n2) continue;
            return this.jZ[i2];
        }
        return null;
    }

    private void a(bee bee2) {
        assert (bee2 != null);
        bee bee3 = (bee)this.js(bee2.getType());
        if (bee3 == null) {
            this.d(bee2);
            return;
        }
        dkh.c(0, "SFResourceItem", "updateEnchantmentAttribute() Updating attribute '" + bee2.getName() + "' with enchantment " + bee2.getEnchantmentName() + "'");
        dkh.c(0, "SFResourceItem", "updateEnchantmentAttribute() Updating strength from " + bee3.Kf() + " to " + bee2.Kf());
        bee3.hg(bee2.Ke());
        bee3.cc(bee2.Kf());
        bee3.j(bee2.Kg());
    }

    private void c(efr efr2) {
        assert (efr2 != null);
        efr efr3 = this.jt(efr2.getType());
        if (efr3 == null) {
            this.d(efr2);
            return;
        }
        efr3.cL(efr2.OX());
    }

    private void a(biu biu2) {
        assert (biu2 != null);
        biu biu3 = this.ju(biu2.getType());
        if (biu3 == null) {
            this.d(biu2);
            return;
        }
        biu3.hT(biu2.NS());
    }

    private void b(eme eme2) {
        assert (eme2 != null);
        eme eme3 = (eme)this.js(eme2.getType());
        if (eme3 == null) {
            this.d(eme2);
            return;
        }
        dkh.c(0, "SFResourceItem", "updateStringAttribute() Updating Attribute '" + eme2.getName() + "' from " + eme3.getStringValue() + " to " + eme2.getStringValue());
        eme3.ib(eme2.getStringValue());
    }

    private void a(avv avv2) {
        assert (avv2 != null);
        avv avv3 = (avv)this.js(avv2.getType());
        if (avv3 == null) {
            this.d(avv2);
            return;
        }
        dkh.c(0, "SFResourceItem", "updateVector3Attribute() Updating Attribute '" + avv2.getName() + "' from " + avv3.FD() + " to " + avv2.FD());
        avv3.M(avv2.FD());
    }

    @Override
    public fbg aLR() {
        return new jnl(this);
    }

    @Override
    public String aLS() {
        return this.brT().getName();
    }

    @Override
    public hbe aLT() {
        return new lns(this.DisplayName);
    }

    @Override
    public float brU() {
        return this.q(1104);
    }

    @Override
    public boolean aLU() {
        return true;
    }

    @Override
    public ffv aLV() {
        return this.brT();
    }

    @Override
    public float mV() {
        return 0.0f;
    }
}

