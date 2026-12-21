// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class ajm
extends epa {
    private kzs aDc = null;
    private aax aDd = null;
    private beo aCY = null;
    private gcu aDe = null;
    private SFGUID dfOutputBag;

    public ajm() {
        this.fuB = SFFunctionConstants.FunctionObjectTypes.CRAFTING;
    }

    public void a(int n, ayz ayz2) {
        if (ayz2.caC() != 9226) {
            dkh.c((int)5, (String)"SFCraftingFO", (String)("doFunction() Invalid message provided: " + ayz2.getClass().getName()));
            this.aAC();
            return;
        }
        this.aDc = (kzs)ayz2;
        this.aDd = euj.aN((int)this.aDc.IY, (int)this.aDc.ResourceType);
        if (this.aDd == null) {
            dkh.c((int)5, (String)"SFCraftingFO", (String)("doFunction() No craftingrecipe found for resource '" + ResourceTree.getName(this.aDc.ResourceType) + "'"));
            this.aAC();
            return;
        }
        this.aCY = (beo)this.br(this.aDc.SourceObjectGUID);
        this.dfOutputBag = DfCraftOutputBag.select(this.aCY);
        if (this.aCY == null) {
            dkh.c((int)5, (String)"SFCraftingFO", (String)("doFunction() Could not find sourceobject " + this.aDc.SourceObjectGUID));
            this.aAC();
            return;
        }
        if (this.aCY.Kw() == null) {
            dkh.c((int)5, (String)"SFCraftingFO", (String)("doFunction() Sourceobject " + this.aDc.SourceObjectGUID + " has no persistentsessionobject."));
            this.aAC();
            return;
        }
        if (lft.Kr(this.aDc.ResourceType)) {
            this.a(this.aCY.getGUID(), this.aDc.ResourceType, this.aDd.eo());
        } else {
            this.b(-1, this.aDc.ResourceType, this.aDc.SourceObjectGUID, this.aDd.eo());
        }
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 6146: {
                this.a((ejw)sFMessageBase);
                break;
            }
            case 7994: {
                this.a((bpj)sFMessageBase);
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

    private bee a(int n, int n2, float f) {
        assert (n > 0);
        assert (n2 > 0);
        assert (f != 0.0f);
        hek hek2 = (hek)hsj.bvR().get(n2);
        if (hek2 == null) {
            dkh.c((int)5, (String)"SFCraftingFO", (String)("createEnchantmentAttribute() No enchantmentinfo mapped to " + n2));
            dkh.c((int)5, (String)"SFCraftingFO", (String)("createEnchantmentAttribute() Unable to create attribute '" + nc.bg(n) + "'"));
            return null;
        }
        bee bee2 = new bee();
        bee2.setType(n);
        bee2.hg(n2);
        bee2.cc(f);
        bee2.j(null);
        return bee2;
    }

    private void a(bpj bpj2) {
        assert (this.aCY != null);
        assert (this.aCY.Kw() != null);
        if (bpj2.cKw) {
            buk buk2;
            if (bpj2.Mb == null) {
                dkh.c((int)5, (String)"SFCraftingFO", (String)"handleInventoryResourceAddResponse() ItemGUID is null.");
                this.aAC();
                return;
            }
            if (this.aDc.Cq()) {
                this.a((ayz)this.aDc, true);
            }
            if ((buk2 = this.aCY.atB().e(bpj2.Mb)) == null) {
                dkh.c((int)5, (String)"SFCraftingFO", (String)("handleInventoryResourceAddResponse() Could not find inventoryitem " + bpj2.Mb));
                assert (false);
            } else {
                gkw gkw2 = buk2.WX();
                gkw2.jW = bpj2.jW;
                this.aCY.Kw().a(gkw2, this.aDc.IY, this.aDc.aCl);
            }
            this.aAC();
            return;
        }
        this.b(-1, this.aDc.ResourceType, this.aDc.SourceObjectGUID, this.aDd.eo());
    }

    private void a(ejw ejw2) {
        eme eme2;
        assert (this.aDc != null);
        assert (this.aDd != null);
        this.aDe = ejw2.aDe;
        if (this.aDe == null) {
            dkh.c((int)5, (String)"SFCraftingFO", (String)"handleResourceCreateResponse() Resource returned from resourcemanager is null.");
            if (this.aDc.Cq()) {
                this.a((ayz)this.aDc, false);
            }
            this.aAC();
            return;
        }
        assert (this.aDe.bu() == null);
        assert (this.aDe.baX() != null);
        if (this.aDe.eo() != this.aDd.eo()) {
            dkh.c((int)5, (String)"SFCraftingFO", (String)("handleResourceCreateResponse() Quantity is " + this.aDe.eo() + " but should have been " + this.aDd.eo()));
            assert (false);
            this.aAC();
            return;
        }
        if (!lft.Kr(this.aDe.br())) {
            eme2 = (eme)this.aDe.aup().js(1360);
            if (eme2 == null) {
                eme2 = new eme();
                eme2.setType(1360);
                this.aDe.aup().d((dsy)eme2);
            }
            eme2.ib(this.aCY.Kw().kQ());
        }
        if (this.aDc.VC > 0) {
            assert (this.aDc.kRv != 0.0f);
            eme2 = this.a(1440, this.aDc.VC, this.aDc.kRv);
            if (eme2 != null) {
                this.aDe.aup().d((dsy)eme2);
            }
        }
        if (this.aDc.VD > 0) {
            assert (this.aDc.kRw != 0.0f);
            eme2 = this.a(1456, this.aDc.VD, this.aDc.kRw);
            if (eme2 != null) {
                this.aDe.aup().d((dsy)eme2);
            }
        }
        eme2 = new lad();
        eme2.a(this.aCY, this.aDe, this.aDc.kRu);
        buk buk2 = this.g(this.aDe);
        if (buk2 == null) {
            dkh.c((int)5, (String)"SFCraftingFO", (String)("handleResourceCreateResponse() Could not create inventoryitem for resource '" + this.aDe.getResourceName() + "'"));
            this.aAC();
            return;
        }
        this.MessageDelegator.a((kof)this.aDe);
        ng ng2 = new ng();
        ng2.GT = buk2;
        htg htg2 = new htg();
        htg2.hqw = this.MessageDelegator.DT();
        htg2.ada = this.GUID;
        htg2.hqx = this.aCY.br();
        htg2.hqy = this.aCY.br();
        htg2.aNO = this.aCY.eR().rK().getGUID();
        htg2.Mc = DfCraftOutputBag.destination(htg2.aNO, this.aCY, this.dfOutputBag);
        htg2.gZk = new ng[]{ng2};
        this.b((gkl)htg2);
    }

    private void a(irc irc2) {
        buk buk2;
        assert (this.aCY != null);
        assert (this.aCY.Kw() != null);
        assert (this.aDe != null);
        if (irc2.efw == null) {
            dkh.c((int)5, (String)"SFCraftingFO", (String)"handleTransactionResponse() Info is null.");
            this.aAC();
            return;
        }
        if (this.aDc.Cq()) {
            this.a((ayz)this.aDc, true);
        }
        if ((buk2 = this.aCY.atB().e(this.aDe.getGUID())) == null) {
            dkh.c((int)5, (String)"SFCraftingFO", (String)("handleTransactionResponse() Could not find inventoryitem " + this.aDe.getGUID()));
            assert (false);
        } else {
            gkw gkw2 = buk2.WX();
            this.aCY.Kw().a(gkw2, this.aDc.IY, this.aDc.aCl);
        }
        this.aAC();
    }

    private void a(SFGUID sFGUID, int n, int n2) {
        assert (sFGUID != null);
        assert (n > 0);
        knv knv2 = (knv)this.MessageDelegator.a(7993, this.GUID, sFGUID);
        knv2.ResourceType = n;
        knv2.jW = n2;
        knv2.Mc = DfCraftOutputBag.destination(null, this.aCY, this.dfOutputBag);
        this.MessageDelegator.w((SFMessageBase)knv2);
    }
}

