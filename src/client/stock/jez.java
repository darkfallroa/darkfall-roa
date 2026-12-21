// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFIObserverForItemsMarket;
import spenefett.gui.darkfall.SFIObserverForItemsMarket$Type;
import spenefett.gui.framework.SFComponent;

class jez
implements SFIObserverForItemsMarket {
    final /* synthetic */ jeu atos;

    jez(jeu jeu2) {
        this.atos = jeu2;
    }

    @Override
    public void aab(SFIObserverForItemsMarket$Type sFIObserverForItemsMarket$Type, ipi ipi2) {
        switch (sFIObserverForItemsMarket$Type) {
            case View: {
                this.atos.atoh.barz.bao(ipi2.ngb().mia().fjh());
                break;
            }
            case Buy: {
                break;
            }
            case Sell: {
                break;
            }
            default: {
                SFComponent.axfu.brn("Invalid IObserverForMarketItems.type");
            }
        }
    }
}

