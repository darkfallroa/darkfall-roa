// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestOperationsResult;
import spenefett.util.SFGUID;

public class fga
extends fgl
implements ekp {
    public static final int ahfu = 0;
    public static final int ahfv = 1;
    public static final int ahfw = 2;
    public static final int ahfx = 3;
    public static final int ahfy = 4;
    public static final int ahfz = 5;
    public static final int ahga = 6;
    public static final int ahgb = 7;
    public static final int ahgc = 8;
    public static final int ahgd = 9;
    public static final int ahge = 10;
    public static final int ahgf = 11;
    public static final int ahgg = 12;
    private int nhn = -1;
    private int ahft = 0;
    private SFGUID lof = null;
    private String log = null;
    private SFGUID loh = null;
    private int lnq = -1;
    private double dbh = 0.0;
    private int ahgh = 0;
    private int lol = 0;
    private int ahgi = 0;
    private int lom = 0;
    private int ahgj = 0;
    private boolean ahgk = false;

    public fga() {
        super(19998);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public int kyl() {
        return this.ahft;
    }

    public void cmp(int n) {
        this.ahft = n;
    }

    public SFGUID eip() {
        return this.lof;
    }

    public String eiq() {
        return this.log;
    }

    public void aba(SFGUID sFGUID, String string) {
        this.lof = sFGUID;
        this.log = string;
    }

    public SFGUID kyn() {
        return this.loh;
    }

    public void aml(SFGUID sFGUID) {
        this.loh = sFGUID;
    }

    public int kyo() {
        return this.lnq;
    }

    public void avj(int n) {
        this.lnq = n;
    }

    public double kyp() {
        return this.dbh;
    }

    public void agl(double d) {
        this.dbh = d;
    }

    public int kyq() {
        return this.ahgh;
    }

    public void cmq(int n) {
        this.ahgh = n;
    }

    public int eit() {
        return this.lol;
    }

    public int eiu() {
        return this.ahgi;
    }

    public int eol() {
        return this.lom;
    }

    public void aas(int n, int n2, int n3) {
        this.lol = n;
        this.ahgi = n2;
        this.lom = n3;
    }

    public int kyr() {
        return this.ahgj;
    }

    public void cmr(int n) {
        this.ahgj = n;
    }

    public boolean kys() {
        return this.ahft == 0;
    }

    public boolean efi() {
        return this.ahgk;
    }

    public void awo(boolean bl) {
        this.ahgk = bl;
    }

    public SFClanConquestOperationsResult kyt() {
        switch (this.ahft) {
            case 0: {
                return SFClanConquestOperationsResult.OPERATION_SUCCESSFULL;
            }
            case 1: {
                return SFClanConquestOperationsResult.CLAN_NOT_AT_WAR;
            }
            case 2: {
                return SFClanConquestOperationsResult.DEFENDER_DOES_NOT_OWN_CHALLENGED_CITY;
            }
            case 3: {
                return SFClanConquestOperationsResult.CLAN_IS_ATTACKER_FOR_ANOTHER_CHALLENGE;
            }
            case 4: {
                return SFClanConquestOperationsResult.MAX_ACTIVE_DEFENDER_CHALLENGES_REACHED;
            }
            case 5: {
                return SFClanConquestOperationsResult.CITY_ALREADY_IN_ACTIVE_ATTACK_CHALLENGE_BY_CLAN;
            }
            case 6: {
                return SFClanConquestOperationsResult.MAX_ATTACKERS_PER_CITY_REACHED;
            }
            case 7: {
                return SFClanConquestOperationsResult.CANNOT_JOIN_CHALLENGE_AT_THIS_TIME;
            }
            case 8: {
                return SFClanConquestOperationsResult.MAX_CITY_DEFENCE_CHALLENGES_REACHED;
            }
            case 9: {
                return SFClanConquestOperationsResult.TOO_SOON_TO_START_ANOTHER_CHALLENGE;
            }
            case 10: {
                return SFClanConquestOperationsResult.ATTACKERS_CANNOT_REJOIN_AFTER_BEING_REMOVED;
            }
            case 11: {
                return SFClanConquestOperationsResult.CITY_IS_IN_GRACE_PERIOD_AND_CANNOT_BE_CHALLENGED_NOW;
            }
            case 12: {
                return SFClanConquestOperationsResult.CLAN_IS_INVULNERABLE;
            }
        }
        return SFClanConquestOperationsResult.GENERIC_ERROR;
    }
}

