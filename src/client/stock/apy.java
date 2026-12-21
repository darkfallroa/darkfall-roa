// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFDarkfallConfig;

public class apy
extends amu {
    private String FirstName = null;
    private String LastName = null;
    private int Race = -1;
    private int Gender = -1;
    private int aol = -1;
    private int dfe = -1;
    private Boolean fvf;
    private List fvg;

    public apy() {
        super(SFPersistenceWorkerType.GET_CHARACTER_LIST);
    }

    public final void aai(String string, String string2) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerGetCharacterCount", "setName(): Can't set lookup name while working");
            assert (false);
            return;
        }
        this.FirstName = string;
        this.LastName = string2;
    }

    public final void aje(int n) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerGetCharacterCount", "setRace(): Can't set lookup race while working");
            assert (false);
            return;
        }
        this.Race = n;
    }

    public final void ajf(int n) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerGetCharacterCount", "setGender(): Can't set lookup gender while working");
            assert (false);
            return;
        }
        this.Gender = n;
    }

    public final void ajg(int n) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerGetCharacterCount", "setAccountID(): Can't set lookup account ID while working");
            assert (false);
            return;
        }
        this.aol = n;
    }

    public final void ajh(int n) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerGetCharacterCount", "setCharacterID(): Can't set lookup character ID while working");
            assert (false);
            return;
        }
        this.dfe = n;
    }

    public final void aab(Boolean bl) {
        this.fvf = bl;
    }

    public final void bsk() {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerGetCharacterCount", "resetCriteria(): Can't reset lookup criteria while working");
            assert (false);
            return;
        }
        this.FirstName = null;
        this.LastName = null;
        this.Race = -1;
        this.Gender = -1;
        this.aol = -1;
        this.dfe = -1;
        this.fvf = null;
    }

    @Override
    protected void bmk() {
        this.fvg = null;
    }

    @Override
    protected void bmj() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SELECT AccountID, CharacterID, FirstName, LastName, Race, Gender, unix_timestamp(LastUpdate), Enabled FROM login_characters WHERE GameID=");
        stringBuilder.append(SFDarkfallConfig.abkw);
        stringBuilder.append(" AND WorldID=");
        stringBuilder.append(SFDarkfallConfig.abkx);
        if (this.FirstName != null) {
            stringBuilder.append(" AND FirstName='");
            stringBuilder.append(dzm.atb(this.FirstName));
            stringBuilder.append("'");
        }
        if (this.LastName != null) {
            stringBuilder.append(" AND LastName='");
            stringBuilder.append(dzm.atb(this.LastName));
            stringBuilder.append("'");
        }
        if (this.Race >= 0) {
            stringBuilder.append(" AND Race=");
            stringBuilder.append(this.Race);
        }
        if (this.Gender >= 0) {
            stringBuilder.append(" AND Gender=");
            stringBuilder.append(this.Gender);
        }
        if (this.aol >= 0) {
            stringBuilder.append(" AND AccountID=");
            stringBuilder.append(this.aol);
        }
        if (this.dfe >= 0) {
            stringBuilder.append(" AND CharacterID=");
            stringBuilder.append(this.dfe);
        }
        if (this.fvf != null) {
            if (this.fvf.booleanValue()) {
                stringBuilder.append(" AND Enabled=1");
            } else {
                stringBuilder.append(" AND NOT Enabled=1");
            }
        }
        stringBuilder.append(" LIMIT 100");
        this.aaa(stringBuilder.toString(), null, true);
    }

    @Override
    protected void aaa(amw amw2, noo noo2) {
        if (noo2.lrj() != 0) {
            this.adx("Error retrieving character list:" + noo2.lrj());
            return;
        }
        this.fvg = ner.dwb(noo2.sql().length);
        for (int i = 0; i < noo2.sql().length; ++i) {
            nop nop2 = noo2.sql()[i];
            apz apz2 = new apz(nop2.sqn());
            this.fvg.add(apz2);
        }
        this.adx(null);
    }

    public final List bsl() {
        return this.fvg;
    }
}

