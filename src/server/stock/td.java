// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.util.SFGUID;

public class td
extends ebf {
    SFGUID QJ;
    String QK;
    int QL;
    SFClanAccessLevelType QM;
    boolean QN = false;

    public td(fdn fdn2, int n2, String string, SFGUID sFGUID, SFClanAccessLevelType sFClanAccessLevelType) {
        super(fdn2, 4);
        this.QK = string;
        this.QJ = sFGUID;
        this.QL = n2;
        this.QM = sFClanAccessLevelType;
    }

    @Override
    public void start() {
        String string = "call AddUserToClan('" + this.QJ.getGUID() + "'" + "," + this.QM.toBoardMetaAccessLevel().ordinal() + "," + this.QL + ")";
        this.a(new ckc(this, string));
    }

    @Override
    protected void ni() {
        this.pO(0);
    }

    @Override
    protected void a(ebt ebt2, int n2) {
        this.pO(n2);
    }
}

