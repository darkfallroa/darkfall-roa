// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class adk {
    private SFGUID aok;
    private int aol;
    private SFGUID aom;
    private String aon;
    private String BindstoneName;
    private String aoo;
    private aiq aop;

    public boolean isValid() {
        if (this.aok == null) {
            nhv.aav(4, "SFCharacterCreatorCharacterData", "isValid(): FromGuid == null");
            return false;
        }
        if (this.aol == 0) {
            nhv.aav(4, "SFCharacterCreatorCharacterData", "isValid(): AccountID == 0");
            return false;
        }
        if (this.aom == null) {
            nhv.aav(4, "SFCharacterCreatorCharacterData", "isValid(): PSOGUID == null");
            return false;
        }
        if (this.aop == null) {
            nhv.aav(4, "SFCharacterCreatorCharacterData", "isValid(): CharacterPSO == null");
            return false;
        }
        return true;
    }

    public int aei() {
        return this.aol;
    }

    public void abk(int n) {
        this.aol = n;
    }

    public SFGUID aej() {
        return this.aok;
    }

    public void aal(SFGUID sFGUID) {
        this.aok = sFGUID;
    }

    public SFGUID aek() {
        return this.aom;
    }

    public void aam(SFGUID sFGUID) {
        this.aom = sFGUID;
    }

    public aiq ael() {
        return this.aop;
    }

    public void aaa(aiq aiq2) {
        this.aop = aiq2;
    }

    public String aem() {
        return this.aon;
    }

    public void aay(String string) {
        this.aon = string;
    }

    public String getBindstoneName() {
        return this.BindstoneName;
    }

    public void setBindstoneName(String string) {
        this.BindstoneName = string;
    }

    public String toString() {
        return "SFCharacterCreatorCharacterData: FromGUID = " + String.valueOf(this.aok) + ", AccountID = " + this.aol + ", PSOGUID = " + String.valueOf(this.aom);
    }

    public String aen() {
        return this.aoo;
    }

    public void aaz(String string) {
        this.aoo = string;
    }
}

