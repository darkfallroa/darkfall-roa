// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.util.SFVector3;

class aic {
    SFVector3 Position;
    int ResourceType;
    String DisplayName;
    String dnm;
    SFRaceAlliance dnn;

    public aic(aib aib2, SFVector3 sFVector3, int n, String string) {
        this.Position = sFVector3;
        this.ResourceType = n;
        this.DisplayName = string;
    }

    public aic(aib aib2, SFVector3 sFVector3, int n, String string, String string2) {
        this.Position = sFVector3;
        this.ResourceType = n;
        this.DisplayName = string;
        this.dnm = string2;
    }

    public aic(aib aib2, SFVector3 sFVector3, int n, String string, SFRaceAlliance sFRaceAlliance) {
        this.Position = sFVector3;
        this.ResourceType = n;
        this.DisplayName = string;
        this.dnn = sFRaceAlliance;
    }
}

