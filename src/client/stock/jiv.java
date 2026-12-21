// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFIObserverForNotificationsMarket;
import spenefett.gui.darkfall.SFIObserverForNotificationsMarket$Type;
import spenefett.gui.framework.SFComponent;

class jiv
implements SFIObserverForNotificationsMarket {
    final /* synthetic */ jip aufq;

    jiv(jip jip2) {
        this.aufq = jip2;
    }

    @Override
    public void aab(SFIObserverForNotificationsMarket$Type sFIObserverForNotificationsMarket$Type, boolean bl) {
        switch (sFIObserverForNotificationsMarket$Type) {
            case Update: {
                break;
            }
            case Cancel: {
                jip.aaa((jip)this.aufq).antn.atts.aap(bl ? nfb.broc.fjh() : nfb.brod.fjh(), bl);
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

