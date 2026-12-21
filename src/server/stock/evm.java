// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoItemAlteration;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class evm
extends dxl {
    private static final Random cmN = new Random();
    private final double fDt = 0.3;
    private gro fDu = new gro(this);
    private double Xe = 0.0;

    public evm(gcu gcu2) {
        super(gcu2);
    }

    public final gro aIQ() {
        return this.fDu;
    }

    public final void a(int n2, SFAttributeTypes$AttributeBlockingTypes sFAttributeTypes$AttributeBlockingTypes) {
        if (n2 <= 0) {
            dkh.c(5, "SFAttributeManagerServer", "handleAttributeAdded() AttributeType is invalid.");
            return;
        }
        if (sFAttributeTypes$AttributeBlockingTypes == null) {
            dkh.c(5, "SFAttributeManagerServer", "handleAttributeAdded() AttributeBlockingType is null.");
            return;
        }
        bka bka2 = (bka)this.jt(n2);
        if (bka2 == null) {
            dkh.c(5, "SFAttributeManagerServer", "handleAttributeAdded() Could not find attribute '" + nc.bg(n2) + "'");
            return;
        }
        bka2.a(sFAttributeTypes$AttributeBlockingTypes);
    }

    @Override
    public final void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime <= this.Xe) {
            return;
        }
        this.Xe = sFGameTime.TotalTime + 0.3 + cmN.nextDouble() * 0.1;
        this.fDu.doTick(sFGameTime);
    }

    public final void initialize() {
        assert (this.eJB != null);
        if (this.eJy.isEmpty()) {
            return;
        }
        for (Object object : this.eJy.values()) {
            emx emx2 = nc.bt(((dsy)object).getType());
            if (emx2 == null || emx2.eDf != 2 || !emx2.fsM || !nc.aZ(((dsy)object).getType())) continue;
            if (!(object instanceof cbw)) {
                dkh.c(5, "SFAttributeManagerServer", "initialize: Attribute " + ((dsy)object).NU() + " is not a SFLimitedFloatAttribute but a " + object.getClass().getSimpleName());
                continue;
            }
            cbw cbw2 = (cbw)object;
            int n2 = nc.k(((dsy)object).getType(), 2);
            efr efr2 = this.jt(n2);
            cbw2.d(efr2);
            n2 = nc.k(((dsy)object).getType(), 1);
            efr2 = this.jt(n2);
            cbw2.e(efr2);
            cbw2 = (cbw)cbw2.abj();
            n2 = nc.k(((dsy)object).getType(), 4);
            efr2 = this.jt(n2);
            cbw2.d(efr2);
        }
        if (hsj.bvJ().isDescendant(this.eJB.br(), lft.lau)) {
            Object object;
            Object object2 = (bee)this.js(1600);
            if (object2 != null && ((bee)object2).getEnchantmentInfo() instanceof SFEnchantmentInfoItemAlteration) {
                object = (SFEnchantmentInfoItemAlteration)((bee)object2).getEnchantmentInfo();
                this.a((bee)object2, (SFEnchantmentInfoItemAlteration)object);
            }
            if ((object2 = (bee)this.js(1584)) != null && ((bee)object2).getEnchantmentInfo() instanceof SFEnchantmentInfoItemAlteration) {
                object = (SFEnchantmentInfoItemAlteration)((bee)object2).getEnchantmentInfo();
                this.a((bee)object2, (SFEnchantmentInfoItemAlteration)object);
            }
        }
    }

    @Override
    public final boolean isServerObject() {
        return true;
    }

    @Override
    protected final void f(dsy dsy2) {
        if (this.isInitialized()) {
            super.f(dsy2);
            if (nc.bp(dsy2.getType())) {
                this.c(1, dsy2.FF());
            }
        }
    }

    @Override
    protected final void g(dsy dsy2) {
        if (this.isInitialized()) {
            super.g(dsy2);
            if (nc.bp(dsy2.getType())) {
                this.c(3, dsy2.FF());
            }
        }
    }

    @Override
    protected final void e(dsy dsy2) {
        assert (dsy2.getDataType() != 2);
        if (nc.bp(dsy2.getType())) {
            this.h(dsy2);
        }
        if (this.isInitialized()) {
            this.b(2, dsy2);
        }
    }

    @Override
    protected final void b(exf exf2, boolean bl2) {
        assert (exf2.getDataType() == 0);
        if (nc.bp(exf2.getType())) {
            this.h(exf2);
        }
        if (this.isInitialized()) {
            this.b(2, exf2);
            this.eJB.a(exf2, bl2);
        }
    }

    protected final void g(efr efr2) {
        if (this.isInitialized()) {
            this.b(2, efr2);
            this.eJB.g(efr2);
        }
    }

    protected final void a(cbw cbw2) {
        if (this.isInitialized()) {
            this.b(2, cbw2.FF());
            if (cbw2.getType() == 352) {
                cbw2.ef(false);
            }
            this.eJB.a(cbw2);
        }
    }

    @Override
    protected final void d(efr efr2, float f2) {
        assert (efr2.getDataType() == 2);
        if (nc.bp(efr2.getType())) {
            this.h(efr2);
        }
        float f3 = efr2.OX();
        if (nc.ba(efr2.getType())) {
            int n2 = nc.k(efr2.getType(), 0);
            bka bka2 = (bka)this.js(n2);
            if (bka2 == null) {
                dkh.c(5, "SFAttributeManagerServer", "handleFloatAttributeUpdated() Attribute '" + nc.bg(n2) + "' was not found.");
                assert (false);
            } else if (bka2.aBS() > f3) {
                bka2.cL(f3);
            }
        } else if (nc.bb(efr2.getType())) {
            int n3 = nc.k(efr2.getType(), 0);
            bka bka3 = (bka)this.js(n3);
            if (bka3 == null) {
                dkh.c(5, "SFAttributeManagerServer", "handleFloatAttributeUpdated() Attribute '" + nc.bg(n3) + "' was not found.");
                assert (false);
            } else if (bka3.aBS() < f3) {
                bka3.cL(f3);
            }
        }
        if (this.isInitialized()) {
            this.b(2, efr2);
            this.eJB.a(efr2, f2);
        }
    }

    @Override
    protected final void c(biu biu2, int n2) {
        assert (biu2.getDataType() == 3);
        if (nc.bp(biu2.getType())) {
            this.h(biu2);
        }
        if (this.isInitialized()) {
            this.b(2, biu2);
        }
    }

    private void h(dsy dsy2) {
        assert (dsy2 != null);
        if (!this.eJB.isInitialized()) {
            return;
        }
        this.c(2, dsy2.FF());
    }

    private void a(bee bee2, SFEnchantmentInfoItemAlteration sFEnchantmentInfoItemAlteration) {
        assert (this.eJB.isInitialized());
        assert (bee2 != null);
        assert (sFEnchantmentInfoItemAlteration != null);
        dsr dsr2 = new dsr();
        dsr2.setGUID(this.eJB.getMessageDelegator().DT());
        dsr2.bm(-2.0);
        dsr2.Cb(2);
        dsr2.kF(0);
        dsr2.Cc(0);
        dsr2.jU(this.eJB.getGUID());
        dsr2.Cd(this.eJB.br());
        dsr2.Ce(arc.aSM);
        dsr2.ab(mk.uj);
        dsr2.lR(1);
        dsr2.fU(sFEnchantmentInfoItemAlteration.AttributeType);
        dsr2.fd(bee2.Kf());
        dsr2.fe(0.0f);
        dsr2.ff(bee2.Kf());
        this.d(dsr2);
        bee2.cJ(dsr2.getGUID());
    }

    private void n(int n2, float f2) {
        assert (n2 > 0);
        assert (f2 != 0.0f);
        emx emx2 = nc.bt(n2);
        if (emx2 == null) {
            dkh.c(5, "SFAttributeManagerServer", "createFloatAttribute() AttributeTypeInfo not found for attribute " + n2);
            assert (false);
            return;
        }
        assert (emx2.eDf == 2);
        assert (emx2.fsM);
        bka bka2 = new bka();
        bka2.setType(n2);
        bka2.cL(f2);
        bka bka3 = new bka();
        bka3.setType(nc.k(n2, 2));
        efr efr2 = new efr();
        efr2.setType(nc.k(n2, 4));
        efr efr3 = new efr();
        efr3.setType(nc.k(n2, 1));
        if (f2 > 0.0f) {
            bka3.cL(f2);
            efr2.cL(f2);
            efr3.cL(0.0f);
        } else {
            bka3.cL(0.0f);
            efr2.cL(0.0f);
            efr3.cL(f2);
        }
        bka2.d(bka3);
        bka2.e(efr3);
        bka3.d(efr2);
        this.d(bka2);
        this.d(bka3);
        this.d(efr2);
        this.d(efr3);
    }

    private void c(dsy dsy2) {
        assert (this.eJB != null);
        if (dsy2 == null) {
            dkh.c(5, "SFAttributeManagerServer", "updateAttribute() Attribute is null.");
            return;
        }
        dsy dsy3 = this.js(dsy2.getType());
        if (dsy3 == null) {
            dkh.c(5, "SFAttributeManagerServer", "updateAttribute() Attribute '" + dsy2.getName() + "' was not found in object " + this.eJB.getGUID());
            return;
        }
        switch (dsy2.getDataType()) {
            case 0: {
                dsy3.setValue(dsy2.getValue());
                break;
            }
            case 2: {
                dsy3.setValue(dsy2.getValue());
                break;
            }
            case 1: {
                dkh.c(5, "SFAttributeManagerServer", "updateAttribute() Enchantment attribute '" + dsy2.getName() + "' can't be updated.");
                assert (false);
                break;
            }
            default: {
                dsy3.setValue(dsy2.getValue());
            }
        }
    }

    @Override
    public final void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 5377: {
                this.a((knr)sFMessageBase);
                break;
            }
            case 5378: {
                this.a((fwk)sFMessageBase);
                break;
            }
            case 5379: {
                this.a((hgs)sFMessageBase);
                break;
            }
            case 5380: {
                this.a((ecs)sFMessageBase);
                break;
            }
            case 10753: {
                this.a((hmp)sFMessageBase);
                break;
            }
            case 10754: {
                this.a((dlo)sFMessageBase);
                break;
            }
            case 10755: {
                this.a((cds)sFMessageBase);
                break;
            }
            case 10756: {
                this.a((low)sFMessageBase);
                break;
            }
            case 10757: {
                this.a((cn)sFMessageBase);
                break;
            }
            case 10758: {
                this.a((xl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(hmp hmp2) {
        if (hmp2.AttributeType <= 0) {
            dkh.c(5, "SFAttributeManagerServer", "handleAttributeAddFloatAttributeMessage() AttributeType is invalid.");
            return;
        }
        if (this.jr(hmp2.AttributeType)) {
            String string = nc.bg(hmp2.AttributeType);
            dkh.c(5, "SFAttributeManagerServer", "handleAttributeAddFloatAttributeMessage() Attribute '" + string + "' already exists.");
            return;
        }
        emx emx2 = nc.bt(hmp2.AttributeType);
        if (emx2.fsM) {
            this.n(hmp2.AttributeType, hmp2.AttributeValue);
        } else {
            efr efr2 = new efr();
            efr2.setType(hmp2.AttributeType);
            efr2.cL(hmp2.AttributeValue);
            this.d(efr2);
        }
    }

    private void a(dlo dlo2) {
        assert (this.eJB != null);
        if (dlo2.dF == null) {
            dkh.c(5, "SFAttributeManagerServer", "handleAttributeAddMessage() Attribute is null.");
            return;
        }
        this.d(dlo2.dF);
    }

    private void a(cds cds2) {
        assert (this.eJB != null);
        if (cds2.cpc <= 0) {
            dkh.c(5, "SFAttributeManagerServer", "handleAttributeModifyFloatAttributeMessage() ModifyType is invalid.");
            return;
        }
        if (cds2.AttributeType <= 0) {
            dkh.c(5, "SFAttributeManagerServer", "handleAttributeModifyFloatAttributeMessage() AttributeType is invalid.");
            return;
        }
        efr efr2 = this.jt(cds2.AttributeType);
        if (efr2 == null) {
            String string = nc.bg(cds2.AttributeType);
            dkh.c(5, "SFAttributeManagerServer", "handleAttributeModifyFloatAttributeMessage() Could not find attribute '" + string + "'");
            return;
        }
        switch (cds2.cpc) {
            case 1: {
                efr2.fw(cds2.dzS);
                break;
            }
            case 2: {
                efr2.cL(cds2.dzS);
                break;
            }
            case 3: {
                if (!nc.bl(efr2.getType())) {
                    dkh.c(5, "SFAttributeManagerServer", "handleAttributeModifyFloatAttributeMessage() Attribute '" + efr2.getName() + "' does not have related types.");
                    return;
                }
                bka bka2 = (bka)efr2;
                bka2.abp();
                break;
            }
            case 4: {
                if (!nc.bl(efr2.getType())) {
                    dkh.c(5, "SFAttributeManagerServer", "handleAttributeModifyFloatAttributeMessage() Attribute '" + efr2.getName() + "' does not have related types.");
                    return;
                }
                bka bka3 = (bka)efr2;
                bka3.abq();
                break;
            }
            case 5: {
                if (!nc.bl(efr2.getType())) {
                    dkh.c(5, "SFAttributeManagerServer", "handleAttributeModifyFloatAttributeMessage() Attribute '" + efr2.getName() + "' does not have related types.");
                    return;
                }
                bka bka4 = (bka)efr2;
                bka4.abr();
                break;
            }
            default: {
                dkh.c(5, "SFAttributeManagerServer", "handleAttributeModifyFloatAttributeMessage() Invalid modifytype provided: " + cds2.cpc);
                return;
            }
        }
    }

    private void a(low low2) {
        if (low2.AttributeType <= 0) {
            dkh.c(5, "SFAttributeManagerServer", "handleAttributePrintValueMessage() AttributeType is invalid.");
            return;
        }
        dsy dsy2 = this.js(low2.AttributeType);
        if (dsy2 == null) {
            String string = nc.bg(low2.AttributeType);
            dkh.c(5, "SFAttributeManagerServer", "handleAttributePrintValueMessage() Could not find attribute '" + string + "'");
            return;
        }
        SFGUID sFGUID = bvd.i(bvd.cXO, low2.cC().getNodeID());
        lns lns2 = new lns("Value of attribute '" + dsy2.getName() + "' for " + this.eJB.getGUID() + " is " + dsy2.toString());
        heu heu2 = (heu)this.eJB.getMessageDelegator().a(2305, this.eJB.getGUID(), sFGUID);
        heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        heu2.aKO = new hbe[]{lns2};
        this.eJB.getMessageDelegator().w(heu2);
    }

    private void a(cn cn2) {
        assert (this.eJB != null);
        if (cn2.dF == null) {
            dkh.c(5, "SFAttributeManagerServer", "handleAttributeUpdateMessage() Attribute is null.");
            return;
        }
        this.c(cn2.dF);
    }

    private void a(xl xl2) {
        assert (this.eJB != null);
        if (xl2.AttributeType <= 0) {
            dkh.c(5, "SFAttributeManagerServer", "handleUpdateEnchantmentAttributeMessage() AttributeType is invalid.");
            return;
        }
        if (xl2.WM == null) {
            dkh.c(5, "SFAttributeManagerServer", "handleUpdateEnchantmentAttributeMessage() ModifierGUID is null.");
            return;
        }
        bee bee2 = (bee)this.js(xl2.AttributeType);
        if (bee2 == null) {
            String string = nc.bg(xl2.AttributeType);
            dkh.c(5, "SFAttributeManagerServer", "handleUpdateEnchantmentAttributeMessage() Could not find attribute '" + string + "'");
            return;
        }
        if (bee2.Kh() != null) {
            dkh.c(5, "SFAttributeManagerServer", "handleUpdateEnchantmentAttributeMessage() ModifierGUID is already set in attribute '" + bee2.getName() + "'");
            dkh.c(5, "SFAttributeManagerServer", "handleUpdateEnchantmentAttributeMessage() Attribute.ModifierGUID=" + bee2.Kh());
            dkh.c(5, "SFAttributeManagerServer", "handleUpdateEnchantmentAttributeMessage() Message.ModifierGUID=" + xl2.WM);
            return;
        }
        bee2.cJ(xl2.WM);
    }

    private void c(int n2, dsy dsy2) {
        assert (this.eJB != null);
        assert (n2 > 0);
        assert (dsy2 != null);
        this.a(new int[]{n2}, new dsy[]{dsy2});
    }

    private void a(int[] nArray, dsy[] dsyArray) {
        assert (this.eJB != null);
        assert (nArray != null);
        assert (nArray.length > 0);
        assert (dsyArray != null);
        assert (dsyArray.length > 0);
        assert (nArray.length == dsyArray.length);
        awd awd2 = (awd)this.eJB.getMessageDelegator().a(12045, this.eJB.getGUID(), bvd.cVY);
        awd2.RV = 2;
        awd2.NQ = nArray;
        awd2.jZ = dsyArray;
        this.eJB.getMessageDelegator().d(awd2);
    }

    private void a(boolean bl2, lof lof2) {
        assert (this.eJB != null);
        assert (lof2 != null);
        awd awd2 = (awd)this.eJB.getMessageDelegator().a(12045, this.eJB.getGUID(), bvd.cVY);
        awd2.RV = 4;
        awd2.NQ = bl2 ? new int[]{4} : new int[]{5};
        awd2.bmq = new lof[]{lof2};
        this.eJB.getMessageDelegator().d(awd2);
    }

    public final void a(bxz bxz2) {
        if (bxz2 == null) {
            dkh.c(5, "SFAttributeManagerServer", "addAttributeModifier() Modifier is null.");
            return;
        }
        if (bxz2 instanceof dkx) {
            this.a((dkx)bxz2);
        } else if (bxz2 instanceof dsr) {
            if (!this.jr(bxz2.DY())) {
                dsr dsr2 = (dsr)bxz2;
                this.n(dsr2.DY(), dsr2.aug());
            }
            this.d((dsr)bxz2);
        } else {
            dkh.c(5, "SFAttributeManagerServer", "addAttributeModifier() Unhandled modifiertype provided: " + bxz2.getClass().getName());
        }
    }

    public final void c(dsr dsr2) {
        if (dsr2 == null) {
            dkh.c(5, "SFAttributeManagerServer", "handleModifierChanged() Modifier is null.");
            return;
        }
        bka bka2 = (bka)this.js(dsr2.DY());
        if (bka2 == null) {
            dkh.c(5, "SFAttributeManagerServer", "handleModifierChanged() Attribute '" + dsr2.getAttributeName() + "' was not found.");
            return;
        }
        if (bka2.b(dsr2)) {
            return;
        }
        this.eJB.a(12, dsr2);
        if (dsr2.bDG()) {
            bka2.fw(dsr2.auf());
            dsr2.fd(0.0f);
        } else {
            bka2.OZ();
        }
    }

    public final void c(igd igd2) {
        if (igd2 == null) {
            dkh.c(5, "SFAttributeManagerServer", "handleModifierTimedOut() Modifier is null.");
            return;
        }
        if (igd2 instanceof dkx) {
            dkx dkx2 = (dkx)igd2;
            bka bka2 = (bka)this.js(dkx2.DY());
            if (bka2 == null) {
                dkh.c(5, "SFAttributeManagerServer", "handleModifierTimedOut() Attribute '" + dkx2.getAttributeName() + "' was not found.");
                return;
            }
            bka2.cX(dkx2.getGUID());
            bka2.a(SFAttributeTypes$AttributeBlockingTypes.BLOCK_NOTHING);
        } else if (igd2 instanceof cfs) {
            cfs cfs2 = (cfs)igd2;
            kmt kmt2 = (kmt)this.js(cfs2.DY());
            if (kmt2 == null) {
                dkh.c(5, "SFAttributeManagerServer", "handleModifierTimedOut() Attribute '" + cfs2.getAttributeName() + "' was not found.");
                return;
            }
            kmt2.lY(cfs2.getGUID());
        } else if (igd2 instanceof dsr) {
            dsr dsr2 = (dsr)igd2;
            bka bka3 = (bka)this.js(dsr2.DY());
            if (bka3 == null) {
                dkh.c(5, "SFAttributeManagerServer", "handleModifierTimedOut() Attribute '" + dsr2.getAttributeName() + "' was not found.");
                return;
            }
            if (this.e(dsr2)) {
                bka3.ef(false);
                bka3.cX(dsr2.getGUID());
                bka3.ef(true);
                this.eJB.a(13, dsr2);
                if (dsr2.aue() != 0.0f) {
                    bka3.fw(dsr2.aue());
                }
            } else {
                bka3.cX(dsr2.getGUID());
            }
        } else {
            dkh.c(5, "SFAttributeManagerServer", "handleModifierTimedOut() Unhandled modifiertype provided: " + igd2.getClass().getName());
        }
    }

    public final void hH(boolean bl2) {
        SFGUID sFGUID = this.eJB.getGUID();
        klw klw2 = this.fDu.ih(sFGUID);
        if (klw2 == null) {
            return;
        }
        if (bl2 && klw2.eta.btN()) {
            return;
        }
        this.gv(sFGUID);
    }

    public final void gu(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c(5, "SFAttributeManagerServer", "removeModifier() ModifierGUID is null.");
            return;
        }
        this.gv(sFGUID);
    }

    public final void a(cfs cfs2, int n2) {
        if (cfs2 == null) {
            dkh.c(5, "SFAttributeManagerServer", "removeModifierFromAttribute() Modifier is null.");
            return;
        }
        if (n2 <= 0) {
            dkh.c(5, "SFAttributeManagerServer", "removeModifierFromAttribute() AttributeType is invalid.");
            return;
        }
        kmt kmt2 = (kmt)this.js(n2);
        if (kmt2 == null) {
            dkh.c(5, "SFAttributeManagerServer", "removeModifierFromAttribute() Attribute '" + nc.bg(n2) + "' was not found.");
            return;
        }
        cfs cfs3 = kmt2.lY(cfs2.getGUID());
        if (cfs3 == null) {
            dkh.c(5, "SFAttributeManagerServer", "removeModifierFromAttribute() Could not find modifier " + cfs2.getGUID() + " in attribute '" + kmt2.getName() + "'");
            return;
        }
    }

    public final void a(dsr dsr2, int n2) {
        if (dsr2 == null) {
            dkh.c(5, "SFAttributeManagerServer", "removeModifierFromAttribute() Modifier is null.");
            return;
        }
        if (n2 <= 0) {
            dkh.c(5, "SFAttributeManagerServer", "removeModifierFromAttribute() AttributeType is invalid.");
            return;
        }
        bka bka2 = (bka)this.js(n2);
        if (bka2 == null) {
            dkh.c(5, "SFAttributeManagerServer", "removeModifierFromAttribute() Attribute '" + nc.bg(n2) + "' was not found.");
            return;
        }
        if (this.e(dsr2)) {
            bka2.ef(false);
            dsr dsr3 = bka2.cX(dsr2.getGUID());
            if (dsr3 == null) {
                dkh.c(5, "SFAttributeManagerServer", "removeModifierFromAttribute() Could not find modifier " + dsr2.getGUID() + " in attribute '" + bka2.getName() + "'");
                return;
            }
            bka2.ef(true);
            this.eJB.a(13, dsr2);
            if (dsr2.aue() != 0.0f) {
                bka2.fw(dsr2.aue());
            }
        } else {
            dsr dsr4 = bka2.cX(dsr2.getGUID());
            if (dsr4 == null) {
                dkh.c(5, "SFAttributeManagerServer", "removeModifierFromAttribute() Could not find modifier " + dsr2.getGUID() + " in attribute '" + bka2.getName() + "'");
                return;
            }
        }
    }

    public final void aIR() {
        kmt kmt2 = (kmt)this.js(1376);
        if (kmt2 == null) {
            String string = nc.bg(1376);
            dkh.c(5, "SFAttributeManagerServer", "removeReflectEffect() Could not find attribute '" + string + "'");
            return;
        }
        this.fDu.xf(kmt2.getType());
        kmt2.hL(false);
    }

    private void a(dkx dkx2) {
        if (dkx2 == null) {
            dkh.c(5, "SFAttributeManagerServer", "addAttributeBlockingModifier() Modifier is null.");
            return;
        }
        if (nc.bf(dkx2.DY()) != 2) {
            dkh.c(5, "SFAttributeManagerServer", "addAttributeBlockingModifier() Attribute '" + dkx2.getAttributeName() + "' is not a float attribute.");
            return;
        }
        if (dkx2.bDA() <= 0.0 && dkx2.bDA() != -2.0) {
            dkh.c(5, "SFAttributeManagerServer", "addAttributeBlockingModifier() Expirationtime is invalid.");
            return;
        }
        if (dkx2.OW() == null) {
            dkh.c(5, "SFAttributeManagerServer", "addAttributeBlockingModifier() AttributeBlockingType is null.");
            return;
        }
        bka bka2 = (bka)this.js(dkx2.DY());
        if (bka2 == null) {
            dkh.c(5, "SFAttributeManagerServer", "addAttributeBlockingModifier() Attribute '" + dkx2.getAttributeName() + "' was not found.");
            assert (false);
            return;
        }
        boolean bl2 = this.fDu.h(dkx2);
        if (!bl2) {
            dkh.c(5, "SFAttributeManagerServer", "addAttributeBlockingModifier() Modifier could not be registered.");
            return;
        }
        bka2.a(dkx2.OW());
    }

    private void a(cfs cfs2) {
        if (cfs2 == null) {
            dkh.c(5, "SFAttributeManagerServer", "addBooleanAttributeModifier() Modifier is null.");
            return;
        }
        if (nc.bf(cfs2.DY()) != 0) {
            dkh.c(5, "SFAttributeManagerServer", "addBooleanAttributeModifier() Attribute '" + cfs2.getAttributeName() + "' is not a boolean attribute.");
            return;
        }
        if (cfs2.bBE()) {
            dkh.c(5, "SFAttributeManagerServer", "addBooleanAttributeModifier() Instant Modification is invalid for boolean attributes.");
            return;
        }
        exf exf2 = this.pq(cfs2.DY());
        if (exf2 == null) {
            dkh.c(5, "SFAttributeManagerServer", "addBooleanAttributeModifier() Attribute '" + cfs2.getAttributeName() + "' was not found.");
            return;
        }
        boolean bl2 = this.fDu.h(cfs2);
        if (!bl2) {
            dkh.c(5, "SFAttributeManagerServer", "addBooleanAttributeModifier() Modifier could not be registered.");
            return;
        }
        kmt kmt2 = (kmt)exf2;
        kmt2.b(cfs2);
    }

    private void d(dsr dsr2) {
        if (dsr2 == null) {
            dkh.c(5, "SFAttributeManagerServer", "addFloatAttributeModifier() Modifier is null.");
            return;
        }
        if (nc.bf(dsr2.DY()) != 2) {
            dkh.c(5, "SFAttributeManagerServer", "addFloatAttributeModifier() Attribute '" + dsr2.getAttributeName() + "' is not a float attribute.");
            return;
        }
        efr efr2 = this.jt(dsr2.DY());
        if (efr2 == null) {
            this.n(dsr2.DY(), dsr2.aug());
            efr2 = this.jt(dsr2.DY());
            assert (efr2 != null);
        }
        if (dsr2.bBE()) {
            efr2.fw(dsr2.aue());
        } else {
            boolean bl2 = this.fDu.h(dsr2);
            if (!bl2) {
                dkh.c(5, "SFAttributeManagerServer", "addFloatAttributeModifier() Modifier could not be registered.");
                return;
            }
            bka bka2 = (bka)efr2;
            bka2.a(dsr2);
        }
    }

    private boolean e(dsr dsr2) {
        if (!dsr2.bDG()) {
            return false;
        }
        if (dsr2.DY() != 352) {
            return true;
        }
        if (!this.pr(1344)) {
            return true;
        }
        return hsj.bvG().isDescendant(dsr2.es(), mk.ue);
    }

    private void a(knr knr2) {
        if (knr2.kCX == null) {
            dkh.c(5, "SFAttributeManagerServer", "handleModifierAddMessage() Modifiers array is null.");
            return;
        }
        if (!knr2.hXf) {
            dkh.c(5, "SFAttributeManagerServer", "handleModifierAddMessage() SkillModifiers is not handled by the attributemanager.");
            dkh.c(5, "SFAttributeManagerServer", "handleModifierAddMessage() GUID=" + this.eJB.getGUID() + " ResourceType='" + this.eJB.getResourceName() + "'");
            return;
        }
        igd[] igdArray = knr2.kCX;
        int n2 = igdArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            assert (igdArray[i2].bDD() > 0);
            if (igdArray[i2] instanceof dkx) {
                this.a((dkx)igdArray[i2]);
                continue;
            }
            if (igdArray[i2] instanceof cfs) {
                this.a((cfs)igdArray[i2]);
                continue;
            }
            if (igdArray[i2] instanceof dsr) {
                this.d((dsr)igdArray[i2]);
                continue;
            }
            dkh.c(5, "SFAttributeManagerServer", "handleModifierAddMessage() Unhandled modifiertype provided: " + igdArray[i2].getClass().getName());
        }
    }

    private void a(fwk fwk2) {
        if (fwk2.EffectType <= 0) {
            dkh.c(5, "SFAttributeManagerServer", "handleModifierRemoveEffectMessage() EffectType is invalid.");
            return;
        }
        this.fDu.xg(fwk2.EffectType);
    }

    private void a(hgs hgs2) {
        if (hgs2.apW == null || hgs2.apW.length == 0) {
            dkh.c(5, "SFAttributeManagerServer", "handleModifierRemoveMessage() ModifierGUIDs array is null or empty.");
            return;
        }
        if (!hgs2.hXf) {
            dkh.c(5, "SFAttributeManagerServer", "handleModifierRemoveMessage() SkillModifiers is not handled by the attributemanager.");
            dkh.c(5, "SFAttributeManagerServer", "handleModifierRemoveMessage() GUID=" + this.eJB.getGUID() + " ResourceType='" + this.eJB.getResourceName() + "'");
            return;
        }
        SFGUID[] sFGUIDArray = hgs2.apW;
        int n2 = sFGUIDArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (sFGUIDArray[i2] == null) {
                dkh.c(5, "SFAttributeManagerServer", "handleModifierRemoveMessage() ModifierGUID " + i2 + " is null.");
                continue;
            }
            this.gv(sFGUIDArray[i2]);
        }
    }

    private void a(ecs ecs2) {
        if (ecs2.WM == null) {
            dkh.c(5, "SFAttributeManagerServer", "handleModifierUpdateMessage() ModifierGUID is null.");
            return;
        }
        if (ecs2.eCU == 0.0f) {
            dkh.c(5, "SFAttributeManagerServer", "handleModifierUpdateMessage() ModifierValue is invalid.");
            return;
        }
        klw klw2 = this.fDu.ih(ecs2.WM);
        if (klw2 == null) {
            dkh.c(5, "SFAttributeManagerServer", "handleModifierUpdateMessage() Could not find timer for modifier " + ecs2.WM);
            return;
        }
        dsr dsr2 = (dsr)klw2.eta;
        assert (dsr2.btN());
        assert (!dsr2.bDJ());
        dsr2.fd(ecs2.eCU);
        dsr2.ff(ecs2.eCU);
        this.c(dsr2);
    }

    private void gv(SFGUID sFGUID) {
        assert (sFGUID != null);
        bxz bxz2 = this.fDu.ii(sFGUID);
        if (bxz2 == null) {
            dkh.c(5, "SFAttributeManagerServer", "removeAttributeModifier() Modifier is null. Failed to remove modifier " + sFGUID);
            return;
        }
        if (bxz2 instanceof dkx) {
            dkx dkx2 = (dkx)bxz2;
            bka bka2 = (bka)this.js(dkx2.DY());
            if (bka2 == null) {
                dkh.c(5, "SFAttributeManagerServer", "removeAttributeModifier() Attribute '" + dkx2.getAttributeName() + "' was not found.");
                return;
            }
            bka2.a(SFAttributeTypes$AttributeBlockingTypes.BLOCK_NOTHING);
        } else if (bxz2 instanceof dsr) {
            bka bka3 = (bka)this.js(bxz2.DY());
            if (bka3 == null) {
                dkh.c(5, "SFAttributeManagerServer", "removeAttributeModifier() Attribute '" + bxz2.getAttributeName() + "' was not found.");
                return;
            }
            if (this.e((dsr)bxz2)) {
                bka3.ef(false);
                dsr dsr2 = bka3.cX(sFGUID);
                if (dsr2 == null) {
                    dkh.c(5, "SFAttributeManagerServer", "removeAttributeModifier() Could not find modifier " + sFGUID + " in attribute '" + bka3.getName() + "'");
                    return;
                }
                bka3.ef(true);
                this.eJB.a(13, dsr2);
                if (dsr2.aue() != 0.0f) {
                    bka3.fw(dsr2.aue());
                }
            } else {
                dsr dsr3 = bka3.cX(sFGUID);
                if (dsr3 == null) {
                    dkh.c(5, "SFAttributeManagerServer", "removeAttributeModifier() Could not find modifier " + sFGUID + " in attribute '" + bka3.getName() + "'");
                    return;
                }
            }
        } else {
            dkh.c(5, "SFAttributeManagerServer", "removeAttributeModifier() Unhandled modifiertype provided: " + bxz2.getClass().getName());
        }
    }

    public final void a(igd igd2, int n2) {
        if (igd2 == null) {
            dkh.c(5, "SFAttributeManagerServer", "notifyModifierTimerAdded() Modifier is null.");
            return;
        }
        if (n2 <= 0) {
            dkh.c(5, "SFAttributeManagerServer", "notifyModifierTimerAdded() ModifierTimerID is invalid.");
            return;
        }
        if (igd2 instanceof dkx) {
            dkx dkx2 = (dkx)igd2;
            this.a(dkx2, n2);
        } else if (igd2 instanceof cfs) {
            cfs cfs2 = (cfs)igd2;
            this.a((bxz)cfs2, n2);
        } else if (igd2 instanceof dsr) {
            dsr dsr2 = (dsr)igd2;
            this.eJB.a(10, dsr2);
            this.a((bxz)dsr2, n2);
        } else {
            dkh.c(5, "SFAttributeManagerServer", "notifyModifierTimerAdded() Unhandled modifiertype provided: " + igd2.getClass().getName());
        }
    }

    public final void b(igd igd2, int n2) {
        if (igd2 == null) {
            dkh.c(5, "SFAttributeManagerServer", "notifyModifierTimerRemoved() Modifier is null.");
            return;
        }
        if (n2 <= 0) {
            dkh.c(5, "SFAttributeManagerServer", "notifyModifierTimerRemoved() ModifierTimerID is invalid.");
            return;
        }
        if (igd2 instanceof dkx) {
            dkx dkx2 = (dkx)igd2;
            this.b(dkx2, n2);
        } else if (igd2 instanceof cfs) {
            cfs cfs2 = (cfs)igd2;
            this.b(cfs2, n2);
        } else if (igd2 instanceof dsr) {
            dsr dsr2 = (dsr)igd2;
            this.eJB.a(11, dsr2);
            this.b(dsr2, n2);
        } else {
            dkh.c(5, "SFAttributeManagerServer", "notifyModifierTimerRemoved() Unhandled modifiertype: " + igd2.getClass().getName());
        }
    }

    private void a(bxz bxz2, int n2) {
        igd igd2;
        lof lof2;
        assert (this.isInitialized());
        assert (bxz2 != null);
        klw klw2 = this.fDu.ih(bxz2.getGUID());
        if (klw2 == null) {
            dkh.c(5, "SFAttributeManagerServer", "createModifierInfo() ModifierTimer is null for modifier " + bxz2.getGUID());
            return;
        }
        if (this.eJA == null) {
            this.eJA = kvs.Il(2);
        }
        if ((lof2 = this.a((igd2 = klw2.eta).bDC(), igd2.es(), igd2.BO(), klw2.StartTime)) == null) {
            lof2 = new lof();
            lof2.jU(klw2.eta.bDC());
            lof2.ab(klw2.eta.es());
            lof2.lR(klw2.eta.BO());
            lof2.cg(klw2.StartTime);
            lof2.ch(klw2.eta.bDA());
            lof2.Lu(n2);
            this.eJA.add(lof2);
            this.a(true, lof2);
            this.f(igd2);
        } else {
            if (lof2.coG() != klw2.eta.bDA()) {
                dkh.c(5, "SFAttributeManagerServer", "createModifierInfo() Info.EffectDurationTime=" + lof2.coG() + " ExpirationTime=" + klw2.eta.bDA());
                dkh.c(5, "SFAttributeManagerServer", "createModifierInfo() " + lof2);
                dkh.c(5, "SFAttributeManagerServer", "createModifierInfo() " + bxz2);
                this.fDu.BL();
                int n3 = this.eJA.size();
                for (int i2 = 0; i2 < n3; ++i2) {
                    dkh.c(0, "SFAttributeManagerServer", "createModifierInfo() " + this.eJA.get(i2));
                }
                assert (false);
            }
            lof2.Lu(klw2.kzT);
        }
    }

    private lof a(SFGUID sFGUID, int n2, int n3, double d2) {
        assert (sFGUID != null);
        assert (n2 > 0);
        assert (n3 > 0);
        assert (d2 > 0.0);
        if (this.eJA.isEmpty()) {
            return null;
        }
        int n4 = this.eJA.size();
        for (int i2 = 0; i2 < n4; ++i2) {
            lof lof2 = (lof)this.eJA.get(i2);
            if (!lof2.b(sFGUID, n2, n3, d2)) continue;
            return lof2;
        }
        return null;
    }

    private void b(bxz bxz2, int n2) {
        assert (this.isInitialized());
        assert (bxz2 != null);
        assert (n2 > 0);
        int n3 = this.eJA.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            lof lof2 = (lof)this.eJA.get(i2);
            if (!lof2.Lv(n2)) continue;
            assert (lof2.bDC().equals(bxz2.bDC()));
            assert (lof2.es() == bxz2.es());
            assert (lof2.BO() == bxz2.BO());
            lof2.Lw(n2);
            if (lof2.coL() == 0) {
                this.eJA.remove(i2);
                if (this.eJA.isEmpty()) {
                    this.eJA = null;
                }
                this.a(false, lof2);
                this.g(bxz2);
            }
            return;
        }
        dkh.c(5, "SFAttributeManagerServer", "removeModifierInfo() ModifierInfo was not found for timed out modifier.");
        dkh.c(5, "SFAttributeManagerServer", "removeModifierInfo() " + bxz2);
    }

    private void d(igd igd2) {
        assert (igd2 != null);
        assert (igd2.getSpecialEffectType() > 0);
        assert (igd2.ayd() == null);
        SFGUID sFGUID = this.eJB.getMessageDelegator().bk(bvd.cZc);
        igd2.fL(sFGUID);
        gmp gmp2 = (gmp)this.eJB.getMessageDelegator().a(13057, this.eJB.getGUID(), bvd.cZc);
        gmp2.SpecialEffectType = igd2.getSpecialEffectType();
        gmp2.kl = igd2.ayd();
        gmp2.TargetObjectGUID = this.eJB.bu().getGUID();
        gmp2.TargetPosition = this.eJB.bu().getPosition();
        this.eJB.getMessageDelegator().w(gmp2);
    }

    private void e(igd igd2) {
        assert (igd2 != null);
        assert (igd2.getSpecialEffectType() > 0);
        assert (igd2.ayd() != null);
        cvu cvu2 = (cvu)this.eJB.getMessageDelegator().a(13058, this.eJB.getGUID(), bvd.cZc);
        cvu2.eer = 1;
        cvu2.kl = igd2.ayd();
        this.eJB.getMessageDelegator().w(cvu2);
        igd2.fL(null);
    }

    private void f(igd igd2) {
        if (igd2.getSpecialEffectType() > 0) {
            this.d(igd2);
        }
        if (igd2.es() == mk.uC) {
            this.o(1344, true);
        }
    }

    private void g(igd igd2) {
        if (igd2.getSpecialEffectType() > 0) {
            this.e(igd2);
        }
        if (igd2.es() == mk.uC) {
            this.o(1344, false);
            this.fDu.biT();
            bka bka2 = (bka)this.js(352);
            bka2.OZ();
        }
    }
}

