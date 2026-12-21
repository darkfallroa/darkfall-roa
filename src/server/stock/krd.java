// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public class krd
extends etv {
    private String FirstName = null;
    private String LastName = null;
    private int Race = -1;
    private int Gender = -1;
    private int gP = -1;
    private int M = -1;
    private Boolean kIc;
    private List kId;

    public krd() {
        super(SFPersistenceWorkerType.GET_CHARACTER_LIST);
    }

    public final void ae(String string, String string2) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerGetCharacterCount", "setName(): Can't set lookup name while working");
            assert (false);
            return;
        }
        this.FirstName = string;
        this.LastName = string2;
    }

    public final void setRace(int n2) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerGetCharacterCount", "setRace(): Can't set lookup race while working");
            assert (false);
            return;
        }
        this.Race = n2;
    }

    public final void setGender(int n2) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerGetCharacterCount", "setGender(): Can't set lookup gender while working");
            assert (false);
            return;
        }
        this.Gender = n2;
    }

    public final void L(int n2) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerGetCharacterCount", "setAccountID(): Can't set lookup account ID while working");
            assert (false);
            return;
        }
        this.gP = n2;
    }

    public final void gW(int n2) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerGetCharacterCount", "setCharacterID(): Can't set lookup character ID while working");
            assert (false);
            return;
        }
        this.M = n2;
    }

    public final void b(Boolean bl2) {
        this.kIc = bl2;
    }

    public final void ceM() {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerGetCharacterCount", "resetCriteria(): Can't reset lookup criteria while working");
            assert (false);
            return;
        }
        this.FirstName = null;
        this.LastName = null;
        this.Race = -1;
        this.Gender = -1;
        this.gP = -1;
        this.M = -1;
        this.kIc = null;
    }

    @Override
    protected void x() {
        this.kId = null;
    }

    @Override
    protected void y() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SELECT AccountID, CharacterID, FirstName, LastName, Race, Gender, unix_timestamp(LastUpdate), Enabled FROM login_characters WHERE GameID=");
        stringBuilder.append(hip.bba);
        stringBuilder.append(" AND WorldID=");
        stringBuilder.append(hip.bbb);
        if (this.FirstName != null) {
            stringBuilder.append(" AND FirstName='");
            stringBuilder.append(eml.ic(this.FirstName));
            stringBuilder.append("'");
        }
        if (this.LastName != null) {
            stringBuilder.append(" AND LastName='");
            stringBuilder.append(eml.ic(this.LastName));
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
        if (this.gP >= 0) {
            stringBuilder.append(" AND AccountID=");
            stringBuilder.append(this.gP);
        }
        if (this.M >= 0) {
            stringBuilder.append(" AND CharacterID=");
            stringBuilder.append(this.M);
        }
        if (this.kIc != null) {
            if (this.kIc.booleanValue()) {
                stringBuilder.append(" AND Enabled=1");
            } else {
                stringBuilder.append(" AND NOT Enabled=1");
            }
        }
        stringBuilder.append(" LIMIT 100");
        this.a(stringBuilder.toString(), null, true);
    }

    @Override
    protected void a(ckj ckj2, hsy hsy2) {
        if (hsy2.getErrorCode() != 0) {
            this.pI("Error retrieving character list:" + hsy2.getErrorCode());
            return;
        }
        this.kId = kvs.Il(hsy2.bxb().length);
        for (int i2 = 0; i2 < hsy2.bxb().length; ++i2) {
            hiu hiu2 = hsy2.bxb()[i2];
            kwg kwg2 = new kwg(hiu2.bqM());
            this.kId.add(kwg2);
        }
        this.pI(null);
    }

    public final List ceN() {
        return this.kId;
    }
}

