// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iwk
extends kay {
    private final nkh askg;
    private final nkh askh;
    public final ilw aski;
    private final kvo askj;
    private final kvo askk;
    private final SFComponentText askl;
    private final SFComponentText askm;
    private final iwl askn;
    private boolean ass;

    public iwk(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, ilw ilw2, iwl iwl2) {
        super(kbr2, string, sFPoint, sFSize);
        SFGuiDarkfall sFGuiDarkfall = (SFGuiDarkfall)kbr2;
        this.askg = sFGuiDarkfall.awtk.awmj;
        this.askh = sFGuiDarkfall.awtk.awmm;
        this.aski = ilw2;
        this.askn = iwl2;
        this.askj = new kvo(kbr2, "Background", SFPoint.ZERO, this.askg.btxx, this.askg);
        this.aal(this.askj);
        this.askk = new kvo(kbr2, "Skill Icon", SFPoint.ZERO, new SFSize(32, 32), this.aski.Texture);
        this.askk.abi(32.0f / (float)this.aski.Texture.btxx.W, 32.0f / (float)this.aski.Texture.btxx.H);
        this.aal(this.askk);
        this.askl = new SFComponentText(kbr2, "Skill Name", SFPoint.ZERO, SFSize.btwg, sFGuiDarkfall.awub, this.aski.DisplayName);
        this.aal(this.askl);
        this.askm = new SFComponentText(kbr2, "Skill Description", SFPoint.ZERO, SFSize.btwg, sFGuiDarkfall.awub, this.aski.Description);
        this.aal(this.askm);
        this.nbx();
    }

    private void nbx() {
        if (this.ovt() > 0) {
            this.askk.ahl(10, 13);
            this.askl.aaj(50, 5, this.ovt() - 50, 13);
            this.askm.aaj(50, 18, this.ovt() - 50, this.ovu() - 18);
        }
    }

    public void aap(boolean bl) {
        if (bl == this.ass) {
            return;
        }
        this.ass = bl;
        this.askj.aag(this.ass ? this.askh : this.askg);
    }

    public boolean ahe() {
        return this.ass;
    }

    @Override
    public void lzw() {
        super.lzw();
        this.nbx();
    }

    @Override
    public void lyq() {
        super.lyq();
        this.askn.aaa(this);
    }
}

