// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ee {
    private SFGUID gO;
    private int gP;
    private SFGUID gQ;
    private String gR;
    private String BindstoneName;
    private String gS;
    private jis gT;

    public boolean isValid() {
        if (this.gO == null) {
            dkh.c(4, "SFCharacterCreatorCharacterData", "isValid(): FromGuid == null");
            return false;
        }
        if (this.gP == 0) {
            dkh.c(4, "SFCharacterCreatorCharacterData", "isValid(): AccountID == 0");
            return false;
        }
        if (this.gQ == null) {
            dkh.c(4, "SFCharacterCreatorCharacterData", "isValid(): CharacterGUID == null");
            return false;
        }
        if (this.gT == null) {
            dkh.c(4, "SFCharacterCreatorCharacterData", "isValid(): CharacterPSO == null");
            return false;
        }
        return true;
    }

    public int cB() {
        return this.gP;
    }

    public void L(int n2) {
        this.gP = n2;
    }

    public SFGUID cC() {
        return this.gO;
    }

    public void l(SFGUID sFGUID) {
        this.gO = sFGUID;
    }

    public SFGUID cD() {
        return this.gQ;
    }

    public void m(SFGUID sFGUID) {
        this.gQ = sFGUID;
    }

    public jis cE() {
        return this.gT;
    }

    public void a(jis jis2) {
        this.gT = jis2;
    }

    public String getPassword() {
        return this.gR;
    }

    public void setPassword(String string) {
        this.gR = string;
    }

    public String getBindstoneName() {
        return this.BindstoneName;
    }

    public void setBindstoneName(String string) {
        this.BindstoneName = string;
    }

    public String toString() {
        return "SFCharacterCreatorCharacterData: FromGUID = " + this.gO + ", AccountID = " + this.gP + ", CharacterGUID = " + this.gQ;
    }

    public String cF() {
        return this.gS;
    }

    public void s(String string) {
        this.gS = string;
    }
}

