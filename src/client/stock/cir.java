// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class cir {
    private SFGUID pjv;
    private SFVector3 Position;
    private int ResourceType;
    private String DisplayName;
    private String dnm;
    private SFRaceAlliance dnn;

    public cir(SFGUID sFGUID, SFVector3 sFVector3, int n, String string) {
        this.pjv = sFGUID;
        this.Position = sFVector3;
        this.ResourceType = n;
        this.DisplayName = string;
    }

    public cir(SFGUID sFGUID, SFVector3 sFVector3, int n, String string, String string2) {
        this.pjv = sFGUID;
        this.Position = sFVector3;
        this.ResourceType = n;
        this.DisplayName = string;
        this.dnm = string2;
    }

    public cir(SFGUID sFGUID, SFVector3 sFVector3, int n, String string, SFRaceAlliance sFRaceAlliance) {
        this.pjv = sFGUID;
        this.Position = sFVector3;
        this.ResourceType = n;
        this.DisplayName = string;
        this.dnn = sFRaceAlliance;
    }

    public SFGUID fzv() {
        return this.pjv;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public String getDisplayName() {
        return this.DisplayName;
    }

    public String fzw() {
        return this.dnm;
    }

    public SFRaceAlliance eae() {
        return this.dnn;
    }

    public boolean eaf() {
        return this.eae() != null && this.eae() != SFRaceAlliance.UNKNOWN;
    }
}

