// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class pzj
extends cgf {
    private static final String cchr = "SFTutorialIslandManager";
    private static final double cchs = 1.0;
    private static final double ccht = 10.0;
    private final aiq cchu;
    private double evv = 0.0;
    private double cchv = 0.0;
    private boolean cmdj = false;

    public pzj(aiq aiq2) {
        this.cchu = aiq2;
    }

    public void doTick(SFGameTime sFGameTime) {
        if (!this.cchu.awu()) {
            return;
        }
        if (this.cchu.axi() == null) {
            return;
        }
        if (this.cchv > 0.0) {
            this.cchv -= sFGameTime.FrameTime;
        }
        this.evv -= sFGameTime.FrameTime;
        if (this.evv > 0.0) {
            return;
        }
        this.evv = 1.0;
        if (this.cchu.axi().gdz() == null) {
            return;
        }
        if (this.cchu.axi().gdz().gaw() == null) {
            return;
        }
        this.bka();
    }

    private void bka() {
        SFVector3 sFVector3 = this.cchu.axi().gdz().gaw();
        if (sFVector3 == null) {
            return;
        }
        String string = SFDarkfallConfig.ajj(sFVector3);
        if (string == null) {
            nhv.aav(5, cchr, "checkPosition() TileID == null for this position: " + String.valueOf(sFVector3));
            return;
        }
        if (!SFDarkfallConstants.ayl(string)) {
            if (!this.cmdj) {
                this.cmdj = reo.aau(this.cchu);
            }
            return;
        }
        if (this.cchv > 0.0) {
            return;
        }
        if (nju.clmy) {
            return;
        }
        if (this.isGM() || this.ukn()) {
            return;
        }
        this.cchv = 10.0;
        this.cchu.ayl().ukm();
    }

    private boolean isGM() {
        return this.cchu.azx() != null && this.cchu.azx().isGM();
    }

    private boolean ukn() {
        boolean bl = "Dawnshore".equals(this.cchu.ayl().bvv());
        boolean bl2 = this.cchu.ayo().bug().contains(21039);
        return bl && !bl2;
    }
}

