// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.util.SFGUID;

public class buk
extends jyq {
    private int ResourceType = 0;
    private int ka = 0;
    private int jW = 0;
    private SFPaperdollConstants$LayerTypes br = null;
    private int cRs = -1;
    private int cRt = -1;
    private SFGUID bcr = null;
    private boolean cRu = true;
    private boolean cRv = false;
    private List bcs = null;

    public buk() {
        this.setWeight(0.0f);
    }

    public int br() {
        return this.ResourceType;
    }

    public void S(int n2) {
        this.ResourceType = n2;
    }

    public int WQ() {
        return this.ka;
    }

    public void jo(int n2) {
        this.ka = n2;
    }

    public int eo() {
        return this.jW;
    }

    public void aa(int n2) {
        assert (this.jW >= 0);
        if (n2 < 0) {
            dkh.c(5, "SFInventoryItem", "setQuantity() Quantity is invalid: " + n2);
            dkh.c(5, "SFInventoryItem", "setQuantity() " + this.toString());
            assert (false);
            return;
        }
        this.jW = n2;
    }

    public SFPaperdollConstants$LayerTypes zr() {
        return this.br;
    }

    public void a(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        this.br = sFPaperdollConstants$LayerTypes;
    }

    public int WR() {
        return this.cRs;
    }

    public void jp(int n2) {
        this.cRs = n2;
    }

    public int WS() {
        return this.cRt;
    }

    public void jq(int n2) {
        this.cRt = n2;
    }

    public SFGUID WT() {
        return this.bcr;
    }

    public void dL(SFGUID sFGUID) {
        this.bcr = sFGUID;
    }

    public boolean WU() {
        return this.cRu;
    }

    public void dG(boolean bl2) {
        this.cRu = bl2;
    }

    public boolean WV() {
        return this.cRv;
    }

    public void dH(boolean bl2) {
        this.cRv = bl2;
    }

    @Override
    public final jyq vz() {
        buk buk2 = new buk();
        buk2.setGUID(this.GUID);
        buk2.jo(this.ka);
        buk2.S(this.ResourceType);
        buk2.aa(this.jW);
        buk2.a(this.br);
        buk2.jp(-1);
        buk2.jq(-1);
        buk2.dG(true);
        buk2.dH(false);
        efr efr2 = this.jt(1104);
        if (efr2 != null) {
            buk2.c(efr2.FF());
        }
        if (lft.Jg(this.ResourceType)) {
            efr2 = this.jt(1232);
            if (efr2 != null) {
                buk2.c(efr2.FF());
            }
            if ((efr2 = this.jt(1234)) != null) {
                buk2.c(efr2.FF());
            }
        }
        return buk2;
    }

    public jnl WW() {
        jnl jnl2 = new jnl();
        jnl2.setGUID(this.GUID);
        jnl2.jo(this.ka);
        jnl2.S(this.ResourceType);
        jnl2.aa(this.jW);
        jnl2.a(this.br);
        if (this.cRs >= 0) {
            SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes = SFEnchantmentConstants$EnchantmentSlotTypes.getEnchantmentSlotType(this.cRs);
            jnl2.f(sFEnchantmentConstants$EnchantmentSlotTypes);
        }
        jnl2.jq(this.cRt);
        jnl2.dG(this.cRu);
        jnl2.setDisplayName(this.Xi());
        if (this.bcs != null) {
            int n2 = this.bcs.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                dsy dsy2 = (dsy)this.bcs.get(i2);
                jnl2.c(dsy2.FE());
            }
        }
        jnl2.aM(this.rL());
        jnl2.ez(this.aek());
        jnl2.kp(this.brV());
        return jnl2;
    }

    public boolean equals(Object object) {
        if (object instanceof buk) {
            buk buk2 = (buk)object;
            return SFGUID.equal(this.GUID, buk2.getGUID());
        }
        return false;
    }

    public jot dI(boolean bl2) {
        assert (this.ResourceType > 0);
        assert (this.jW >= 0);
        return new jot(this.ResourceType, this.jW, bl2);
    }

    public gkw WX() {
        assert (this.ResourceType > 0);
        assert (this.jW >= 0);
        gkw gkw2 = new gkw();
        gkw2.GUID = this.GUID;
        gkw2.ResourceType = this.ResourceType;
        gkw2.jW = this.jW;
        return gkw2;
    }

    public String getDisplayName() {
        String string = ((cex)hsj.bvJ().pi(this.ResourceType)).KQ().h();
        eme eme2 = (eme)this.js(1328);
        if (eme2 == null || eme2.getStringValue() == null) {
            return string;
        }
        if (string.equals(eme2.getStringValue())) {
            return string;
        }
        return eme2.getStringValue();
    }

    public hbe WY() {
        return new fsj(this.getDisplayName());
    }

    public String WZ() {
        if (this.br != null) {
            return this.br.name();
        }
        return "null";
    }

    public String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }

    public float getWeight() {
        return this.q(1104);
    }

    public boolean Xa() {
        return this.cRt >= 0;
    }

    public boolean zv() {
        assert (this.ResourceType > 0);
        return hsj.bvJ().isDescendant(this.ResourceType, lft.laj);
    }

    public boolean Xb() {
        return this.cRs >= 0;
    }

    public final boolean zu() {
        return lft.Kr(this.ResourceType);
    }

    public final boolean Xc() {
        return !this.cRu;
    }

    public void Xd() {
        this.cRs = -1;
    }

    public void Xe() {
        this.cRt = -1;
    }

    public void Xf() {
        this.Xd();
        this.Xe();
    }

    public void setWeight(float f2) {
        this.f(1104, f2);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.jK());
        stringBuilder.append(" LayerType='");
        stringBuilder.append(this.WZ());
        stringBuilder.append("'");
        if (this.Xa()) {
            stringBuilder.append(" LayerSlotNumber=");
            stringBuilder.append(this.cRt);
        } else if (this.Xb()) {
            stringBuilder.append(" EnchantmentSlotNumber=");
            stringBuilder.append(this.cRs);
        }
        stringBuilder.append(" PersistentID=");
        stringBuilder.append(this.ka & Integer.MAX_VALUE);
        return stringBuilder.toString();
    }

    public String jK() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("' Quantity=");
        stringBuilder.append(this.jW);
        return stringBuilder.toString();
    }

    public boolean validate() {
        if (this.GUID == null) {
            dkh.c(5, "SFInventoryItem", "validate() GUID is null.");
            return false;
        }
        if (this.ResourceType <= 0) {
            dkh.c(5, "SFInventoryItem", "validate() ResourceType is invalid.");
            return false;
        }
        if (this.jW <= 0) {
            dkh.c(5, "SFInventoryItem", "validate() Quantity is invalid.");
            return false;
        }
        if (!this.jr(1104)) {
            dkh.c(5, "SFInventoryItem", "validate() Attribute 'Weight' was not found.");
            return false;
        }
        return true;
    }

    public dsy[] Xg() {
        if (this.bcs == null) {
            return null;
        }
        dsy[] dsyArray = new dsy[this.bcs.size()];
        this.bcs.toArray(dsyArray);
        return dsyArray;
    }

    public List getAttributes() {
        return this.bcs;
    }

    public boolean jr(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFInventoryItem", "containsAttribute() AttributeType is invalid.");
            return false;
        }
        if (this.bcs == null) {
            return false;
        }
        return this.jw(n2) != null;
    }

    public dsy js(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFInventoryItem", "getAttribute() AttributeType is invalid.");
            return null;
        }
        return this.jw(n2);
    }

    public float Xh() {
        float f2 = this.q(1232);
        float f3 = this.q(1234);
        if (f3 == 0.0f) {
            return 0.0f;
        }
        return f2 / f3;
    }

    public efr jt(int n2) {
        if (n2 <= 0) {
            return null;
        }
        return (efr)this.jw(n2);
    }

    public float q(int n2) {
        efr efr2 = this.jt(n2);
        if (efr2 == null) {
            return 0.0f;
        }
        return efr2.OX();
    }

    public biu ju(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFInventoryItem", "getIntegerAttribute() AttributeType is invalid.");
            return null;
        }
        return (biu)this.jw(n2);
    }

    public int jv(int n2) {
        biu biu2 = this.ju(n2);
        if (biu2 == null) {
            return 0;
        }
        return biu2.NS();
    }

    public void removeAttribute(int n2) {
        if (this.bcs != null) {
            int n3 = this.bcs.size();
            for (int i2 = 0; i2 < n3; ++i2) {
                dsy dsy2 = (dsy)this.bcs.get(i2);
                if (dsy2.getType() != n2) continue;
                this.bcs.remove(i2);
                return;
            }
        }
        dkh.c(5, "SFInventoryItem", "removeAttribute() Could not find attribute '" + nc.bg(n2) + "'");
    }

    public void f(int n2, float f2) {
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
            dkh.c(5, "SFInventoryItem", "updateAttribute() Attribute is null.");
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
                dkh.c(5, "SFInventoryItem", "updateAttribute() Unhandled datatype provided: '" + dsy2.auq() + "'");
                return;
            }
        }
    }

    private void d(dsy dsy2) {
        if (dsy2 == null) {
            dkh.c(5, "SFInventoryItem", "addAttribute() Attribute is null.");
            return;
        }
        if (this.jr(dsy2.getType())) {
            dkh.c(5, "SFInventoryItem", "addAttribute() Item " + this.GUID + " already contains attribute '" + dsy2.getName() + "'");
            this.c(dsy2);
            return;
        }
        if (this.bcs == null) {
            this.bcs = new ArrayList(2);
        }
        this.bcs.add(dsy2);
    }

    private String Xi() {
        String string = this.getDisplayName();
        if (hsj.bvJ().isDescendant(this.ResourceType, lft.lfA)) {
            biu biu2 = (biu)this.js(10384);
            if (biu2 != null) {
                string = string + " for " + arc.eY(biu2.NS());
            }
            return string;
        }
        if (!lft.Jf(this.ResourceType)) {
            return string;
        }
        bee bee2 = (bee)this.js(1440);
        if (bee2 != null && bee2.getEnchantmentInfo() != null) {
            string = bee2.getEnchantmentInfo().PrefixName + " " + string;
        }
        if ((bee2 = (bee)this.js(1600)) != null && bee2.getEnchantmentInfo() != null) {
            string = bee2.getEnchantmentInfo().PrefixName + " " + string;
        }
        if ((bee2 = (bee)this.js(1584)) != null && bee2.getEnchantmentInfo() != null) {
            string = string + " " + bee2.getEnchantmentInfo().PostfixName;
        }
        return string;
    }

    private dsy jw(int n2) {
        assert (n2 > 0);
        if (this.bcs != null) {
            int n3 = this.bcs.size();
            for (int i2 = 0; i2 < n3; ++i2) {
                dsy dsy2 = (dsy)this.bcs.get(i2);
                if (dsy2.getType() != n2) continue;
                return dsy2;
            }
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
        eme3.ib(eme2.getStringValue());
    }

    private void a(avv avv2) {
        assert (avv2 != null);
        avv avv3 = (avv)this.js(avv2.getType());
        if (avv3 == null) {
            this.d(avv2);
            return;
        }
        avv3.M(avv2.FD());
    }
}

