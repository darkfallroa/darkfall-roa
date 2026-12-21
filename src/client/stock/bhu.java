// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.util.SFGUID;

public class bhu
extends bhr {
    SFGUID jom;
    String jon;
    int joo;
    SFClanAccessLevelType jop;
    boolean joq = false;

    public bhu(bho bho2, int n, String string, SFGUID sFGUID, SFClanAccessLevelType sFClanAccessLevelType) {
        super(bho2, 4);
        this.jon = string;
        this.jom = sFGUID;
        this.joo = n;
        this.jop = sFClanAccessLevelType;
    }

    @Override
    public void bmb() {
        String string = "call AddUserToClan('" + this.jom.getGUID() + "'," + this.jop.toBoardMetaAccessLevel().ordinal() + "," + this.joo + ")";
        this.aaa(new bht(this, string));
    }

    @Override
    protected void drz() {
        this.ate(0);
    }

    @Override
    protected void aaa(bhs bhs2, int n) {
        this.ate(n);
    }
}

