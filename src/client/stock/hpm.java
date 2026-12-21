// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiController;

public class hpm
implements ndf {
    static final /* synthetic */ boolean annd;
    final /* synthetic */ SFGuiController anne;

    public hpm(SFGuiController sFGuiController) {
        this.anne = sFGuiController;
    }

    public void aab(gwh gwh2) {
        if (!annd && !this.anne.amkw) {
            throw new AssertionError();
        }
        if (gwh2.jto == null) {
            return;
        }
        if (gwh2.jto.dvo) {
            this.anne.dvo = true;
        }
        switch (gwh2.jto.aadv) {
            default: {
                break;
            }
            case 3: {
                this.anne.baz(false);
                this.anne.aah(gwh2.jto);
                this.anne.baz(true);
                break;
            }
            case 1: {
                this.anne.aah(gwh2.jto);
                this.anne.baz(true);
                break;
            }
            case 2: 
            case 4: {
                this.anne.baz(false);
            }
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aab((gwh)object);
    }

    static {
        annd = !SFGuiController.class.desiredAssertionStatus();
    }
}

