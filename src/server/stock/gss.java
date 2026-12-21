// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoItemAlteration;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.resource.SFRecipeEnchantment;
import spenefett.gamelogic.framework.object.resource.SFRecipeTransmutation;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class gss
extends epa {
    private Map hEG = hsj.bvR();
    private ggj hEH = null;
    private sn[] hjS = null;
    private int[] hEI = null;
    private gcu hEJ = null;
    private gcu hEK = null;
    private htg hEL = null;

    public gss() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.ENCHANTING;
    }

    @Override
    public void a(int n2, ayz ayz2) {
        if (ayz2.caC() != 9228) {
            dkh.c(5, "SFEnchantingFO", "doFunction() Invalid message provided: " + ayz2.getClass().getName());
            this.aAC();
            return;
        }
        this.hEH = (ggj)ayz2;
        this.hjS = this.hEH.hjS;
        boolean bl2 = true;
        if (this.hEH.Mb == null) {
            dkh.c(5, "SFEnchantingFO", "doFunction() ItemGUID is null.");
            bl2 = false;
        } else if (this.hEH.hjS == null) {
            dkh.c(5, "SFEnchantingFO", "doFunction() EnchantmentParams array is null.");
            bl2 = false;
        } else if (this.hEH.hjS[0].dG == 0) {
            if (this.hEH.cV == null) {
                dkh.c(5, "SFEnchantingFO", "doFunction() PlayerName is null.");
                bl2 = false;
            } else if (this.hEH.glf <= 0) {
                dkh.c(5, "SFEnchantingFO", "doFunction() PlayerResourceType is invalid.");
                bl2 = false;
            } else if (this.hEH.aNO == null) {
                dkh.c(5, "SFEnchantingFO", "doFunction() InventoryGUID is null.");
                bl2 = false;
            } else if (this.hEH.ahZ == null) {
                dkh.c(5, "SFEnchantingFO", "doFunction() ItemLockID is null.");
                bl2 = false;
            } else if (this.hEH.hjT < 0.0f) {
                dkh.c(5, "SFEnchantingFO", "doFunction() TransmutingLevel is invalid.");
                bl2 = false;
            }
        }
        if (!bl2) {
            this.aAC();
            return;
        }
        sn[] snArray = new sn[3];
        for (sn snArray[this.hjS[n3].dG] : this.hjS) {
        }
        this.hjS = snArray;
        this.hEJ = (gcu)this.MessageDelegator.br(this.hEH.Mb);
        if (this.hEJ == null) {
            dkh.c(5, "SFEnchantingFO", "doFunction() Could not find object " + this.hEH.Mb);
            this.aAC();
            return;
        }
        int n3 = 0;
        if (this.hjS[n3] != null) {
            SFRecipeTransmutation sFRecipeTransmutation = (SFRecipeTransmutation)hsj.bvQ().get(this.hjS[n3].NZ);
            if (sFRecipeTransmutation == null) {
                dkh.c(5, "SFEnchantingFO", "doFunction() Could not find recipe with EnchantmentRecipeType=" + this.hjS[n3].NZ);
                this.aAC();
                return;
            }
            this.hEI = sFRecipeTransmutation.IngredientResourceTypes;
            this.g(sFRecipeTransmutation.TargetResourceType, this.hEH.Mb);
        } else {
            this.k(this.hEJ);
            this.ij(this.hEH.aNO);
            this.aAC();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 6146: {
                this.a((ejw)sFMessageBase);
                break;
            }
            case 7946: {
                this.a((kvq)sFMessageBase);
                break;
            }
            case 11266: {
                this.a((irc)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(gcu gcu2, bee bee2, boolean bl2, float f2) {
        Object object;
        assert (gcu2 != null);
        assert (bee2 != null);
        if (bl2) assert (f2 > 0.0f);
        String string = this.j(gcu2);
        gcu2.aup().d(bee2);
        if (bl2) {
            object = (eae)this.MessageDelegator.a(3596, this.GUID, bvd.cZm);
            ((eae)object).kT = bvd.dO(this.hEH.SourceObjectGUID);
            ((eae)object).aCl = this.hEH.aCl;
            ((eae)object).ahJ = this.hEK != null ? this.hEK.br() : this.hEJ.br();
            ((eae)object).faO = (bee)bee2.FE();
            ((eae)object).faM = true;
            ((eae)object).faL = string;
            ((eae)object).faN = this.j(gcu2);
            ((eae)object).Oa = f2;
            this.MessageDelegator.w((SFMessageBase)object);
        }
        if (bee2.getEnchantmentInfo() instanceof SFEnchantmentInfoItemAlteration) {
            object = (SFEnchantmentInfoItemAlteration)bee2.getEnchantmentInfo();
            dsr dsr2 = new dsr();
            dsr2.setGUID(this.MessageDelegator.DT());
            dsr2.bm(-2.0);
            dsr2.Cb(2);
            dsr2.kF(0);
            dsr2.Cc(0);
            dsr2.jU(this.hEH.SourceObjectGUID);
            dsr2.Cd(this.hEH.NG);
            dsr2.Ce(arc.aSM);
            dsr2.ab(mk.uj);
            dsr2.lR(1);
            dsr2.fU(((SFEnchantmentInfoItemAlteration)object).AttributeType);
            dsr2.fd(bee2.Kf());
            dsr2.fe(0.0f);
            dsr2.ff(bee2.Kf());
            this.a(gcu2.getGUID(), dsr2);
            this.e(gcu2.getGUID(), bee2.getType(), dsr2.getGUID());
        }
    }

    private String j(gcu gcu2) {
        assert (gcu2 != null);
        String string = lft.Jn(gcu2.br());
        bee bee2 = (bee)gcu2.aup().js(1600);
        if (bee2 != null) {
            string = bee2.getEnchantmentInfo().PrefixName + " " + string;
        }
        if ((bee2 = (bee)gcu2.aup().js(1584)) != null) {
            string = string + " " + bee2.getEnchantmentInfo().PostfixName;
        }
        return string;
    }

    private void k(gcu gcu2) {
        assert (gcu2 != null);
        assert (this.hjS != null);
        int n2 = this.hjS.length;
        for (int i2 = 1; i2 < n2; ++i2) {
            if (this.hjS[i2] == null) continue;
            SFRecipeEnchantment sFRecipeEnchantment = (SFRecipeEnchantment)hsj.bvP().get(this.hjS[i2].NZ);
            if (sFRecipeEnchantment == null) {
                dkh.c(5, "SFEnchantingFO", "createEnchantmentAttributes() Could not find recipe with EnchantmentRecipeType=" + this.hjS[i2].NZ);
                return;
            }
            hek hek2 = (hek)this.hEG.get(sFRecipeEnchantment.EnchantmentType);
            if (hek2 == null) {
                dkh.c(5, "SFEnchantingFO", "createEnchantmentAttributes() Could not find enchantmentinfo with Type=" + sFRecipeEnchantment.EnchantmentType);
                return;
            }
            bee bee2 = new bee();
            bee2.hg(sFRecipeEnchantment.EnchantmentType);
            bee2.cc(this.hjS[i2].Q);
            bee2.j(sFRecipeEnchantment.IngredientResourceTypes);
            switch (i2) {
                case 1: {
                    bee2.setType(1600);
                    break;
                }
                case 2: {
                    bee2.setType(1584);
                    break;
                }
                default: {
                    dkh.c(5, "SFEnchantingFO", "createEnchantmentAttributes() Invalid index found: " + i2);
                    assert (false);
                    return;
                }
            }
            this.a(gcu2, bee2, true, this.hjS[i2].Oa);
        }
    }

    private void a(kvq kvq2) {
        if (kvq2.FO == 2) {
            if (kvq2.fm) {
                // empty if block
            }
            this.b(this.hEL);
        } else {
            dkh.c(5, "SFEnchantingFO", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + kvq2.FO);
        }
    }

    private void a(ejw ejw2) {
        Object object;
        assert (this.hEH != null);
        assert (this.hEJ != null);
        this.hEK = ejw2.aDe;
        if (this.hEK == null) {
            dkh.c(5, "SFEnchantingFO", "handleResourceCreateResponse() Resource returned from resourcemanager is null.");
            if (this.hEH.Cq()) {
                this.a(this.hEH, false);
            }
            this.aAC();
            return;
        }
        assert (this.hEK.bu() == null);
        assert (this.hEK.baX() != null);
        if (this.hEK.eo() != 1) {
            dkh.c(5, "SFEnchantingFO", "handleResourceCreateResponse() Quantity of resource '" + this.hEK.getResourceName() + "' is invalid.");
            assert (false);
            this.hEK.aa(1);
        }
        if (!lft.Kr(this.hEK.br())) {
            object = (eme)this.hEK.aup().js(1360);
            if (object == null) {
                object = new eme();
                ((dsy)object).setType(1360);
                this.hEK.aup().d((dsy)object);
            }
            ((eme)object).ib(this.hEH.cV);
        }
        object = new lad();
        ((lad)object).a(this.hEJ, this.hEK, this.hEH.hjT);
        buk buk2 = this.g(this.hEK);
        if (buk2 == null) {
            dkh.c(5, "SFEnchantingFO", "handleResourceCreateResponse() Could not create inventoryitem for resource '" + this.hEK.getResourceName() + "'");
            this.aAC();
            return;
        }
        bee bee2 = new bee();
        bee2.setType(1616);
        bee2.hg(0);
        bee2.cc(this.hjS[0].Q);
        bee2.j(this.hEI);
        this.hEK.aup().d(bee2);
        bee bee3 = (bee)bee2.FE();
        bee2 = (bee)this.hEJ.aup().js(1600);
        if (bee2 != null) {
            if (this.hjS[1] != null) {
                dkh.c(5, "SFEnchantingFO", "handleResourceCreateResponse() OldResource '" + this.hEJ.getResourceName() + "' contains 'Prefix Enchantment' while INDEX_OF_PREFIX is not null.");
                this.aAC();
                return;
            }
            this.a(this.hEK, (bee)bee2.FE(), false, 0.0f);
        }
        if ((bee2 = (bee)this.hEJ.aup().js(1584)) != null) {
            if (this.hjS[2] != null) {
                dkh.c(5, "SFEnchantingFO", "handleResourceCreateResponse() OldResource '" + this.hEJ.getResourceName() + "' contains 'Postfix Enchantment' while INDEX_OF_POSTFIX is not null.");
                this.aAC();
                return;
            }
            this.a(this.hEK, (bee)bee2.FE(), false, 0.0f);
        }
        this.k(this.hEK);
        eae eae2 = (eae)this.MessageDelegator.a(3596, this.GUID, bvd.cZm);
        eae2.kT = bvd.dO(this.hEH.SourceObjectGUID);
        eae2.aCl = this.hEH.aCl;
        eae2.faM = false;
        eae2.faL = this.j(this.hEJ);
        eae2.ahJ = this.hEJ.br();
        eae2.faO = bee3;
        eae2.Oa = this.hjS[0].Oa;
        eae2.faN = this.l(this.hEJ) ? this.j(this.hEK) : this.hEK.getResourceName();
        this.MessageDelegator.w(eae2);
        this.MessageDelegator.a(this.hEK);
        ng ng2 = new ng();
        ng2.GT = buk2;
        ng2.GU = SFEnchantmentConstants$EnchantmentSlotTypes.ITEM.ordinal();
        this.hEL = new htg();
        this.hEL.hqw = this.MessageDelegator.DT();
        this.hEL.ada = this.GUID;
        this.hEL.hqx = this.hEH.glf;
        this.hEL.hqy = this.hEH.glf;
        this.hEL.aNO = this.hEH.aNO;
        this.hEL.Mc = this.hEH.hjR;
        this.hEL.gZk = new ng[]{ng2};
        this.b(this.hEH.aNO, this.hEH.Mb, this.hEH.ahZ);
    }

    private void a(irc irc2) {
        if (irc2.efw == null) {
            dkh.c(5, "SFEnchantingFO", "handleTransactionResponse() Info is null.");
            return;
        }
        if (this.hEH.Cq()) {
            this.a(this.hEH, true);
        }
        if (irc2.efw.hqw != null) {
            this.MessageDelegator.gA(irc2.efw.hqw);
        }
        this.aAC();
    }

    private boolean l(gcu gcu2) {
        if (gcu2 == null) {
            return false;
        }
        bee bee2 = (bee)gcu2.aup().js(1600);
        if (bee2 != null) {
            return true;
        }
        bee2 = (bee)gcu2.aup().js(1584);
        return bee2 != null;
    }

    private void ij(SFGUID sFGUID) {
        assert (sFGUID != null);
        ejt ejt2 = (ejt)this.MessageDelegator.a(7987, this.GUID, sFGUID);
        ejt2.dzG = 2;
        this.MessageDelegator.w(ejt2);
    }

    private void a(SFGUID sFGUID, bee bee2) {
        assert (sFGUID != null);
        assert (bee2 != null);
        dlo dlo2 = (dlo)this.MessageDelegator.a(10754, this.GUID, sFGUID);
        dlo2.dF = bee2;
        this.MessageDelegator.w(dlo2);
    }

    private void b(SFGUID sFGUID, SFGUID sFGUID2, ajo ajo2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (ajo2 != null);
        acy acy2 = (acy)this.MessageDelegator.a(7940, this.GUID, sFGUID);
        acy2.Mb = sFGUID2;
        acy2.ahZ = ajo2;
        acy2.aia = true;
        acy2.aic = false;
        acy2.aib = false;
        this.MessageDelegator.w(acy2);
    }

    private void e(SFGUID sFGUID, int n2, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (n2 > 0);
        assert (sFGUID2 != null);
        xl xl2 = (xl)this.MessageDelegator.a(10758, this.GUID, sFGUID);
        xl2.AttributeType = n2;
        xl2.WM = sFGUID2;
        this.MessageDelegator.w(xl2);
    }
}

