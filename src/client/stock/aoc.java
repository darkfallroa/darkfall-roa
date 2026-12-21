// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;

public class aoc
extends amn {
    private static final int fpd = 1;
    private static final int fpe = 2;
    private static final int fpf = 3;
    private static final int fpg = 4;
    private int CurrentStage = 0;
    private aqh fph;
    private Set fpi = ner.rzl();
    private Set fpj = ner.rzl();
    private LinkedList fpk = ner.rzo();
    private Set fpl = ner.rzu();
    private final String fpm = "darkfall";
    private final String fpn = "login_characters";
    private final String fpo = "login_character_state";
    private final String fpp = "player_info";

    public aoc() {
        super(SFPersistenceWorkerType.EXPIRE_ALL_CHARACTERS);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fph = (aqh)this.aaj(new aqh());
    }

    @Override
    public void cleanUp() {
        this.aai(this.fph);
        for (aqh aqh2 : this.fpi) {
            this.aai(aqh2);
        }
        this.fpi.clear();
        super.cleanUp();
    }

    @Override
    public String toString() {
        return super.toString() + " Pending " + this.fpk.size() + " Current " + this.fpl.size();
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (amt2 == this.fph) {
            int n;
            if (bl) {
                this.adx("Child error");
                return;
            }
            if (this.fph.bta().lrj() != 0) {
                this.adx("Query error:" + this.fph.bta().lrj());
                return;
            }
            for (n = 0; n < this.fph.bta().sql().length; ++n) {
                int n2 = ((nom)this.fph.bta().sql()[n].sqn()[0]).getValue();
                this.fpj.add(n2);
            }
            switch (this.CurrentStage) {
                case 1: {
                    this.CurrentStage = 3;
                    this.fph.aaa(true, false, "SELECT darkfall.login_characters.CharacterID FROM darkfall.login_characters INNER JOIN darkfall.login_character_state ON (darkfall.login_characters.CharacterID = darkfall.login_character_state.CharacterID AND darkfall.login_characters.GameID = darkfall.login_character_state.GameID AND darkfall.login_characters.WorldID = darkfall.login_character_state.WorldID) INNER JOIN darkfall.player_info ON (darkfall.login_characters.CharacterID = darkfall.player_info.CharacterID) INNER JOIN accounts.User ON darkfall.login_characters.AccountID = accounts.User.AccountID WHERE darkfall.login_characters.GameID = " + SFDarkfallConfig.abkw + " AND darkfall.login_characters.WorldID = " + SFDarkfallConfig.abkx + " AND darkfall.login_characters.Enabled = 1 AND darkfall.player_info.Rank != 10 AND accounts.User.subend <= CURDATE() AND darkfall.login_character_state.Time_Change_State < DATE_SUB(NOW(), INTERVAL " + amr.fci + " DAY) ORDER BY darkfall.login_character_state.Time_Change_State ASC LIMIT " + amr.fcf);
                    this.aaa(this.fph);
                    break;
                }
                case 3: {
                    this.CurrentStage = 2;
                    this.fph.aaa(false, false, "SELECT CharacterID from login_characters WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND Enabled=5 ORDER BY LastUpdate ASC  LIMIT " + amr.fcf);
                    this.aaa(this.fph);
                    break;
                }
                case 2: {
                    this.CurrentStage = 4;
                    n = 0;
                    for (Integer n3 : this.fpj) {
                        this.fpk.add(n3);
                        if (++n < amr.fcf) continue;
                        break;
                    }
                    this.fpj.clear();
                    for (int i = 0; i < 5; ++i) {
                        if (!this.bmc()) continue;
                        this.bqh();
                    }
                    break;
                }
            }
        } else if (this.fpi.contains(amt2)) {
            this.aai(amt2);
            this.fpi.remove(amt2);
            this.bqh();
        }
    }

    @Override
    protected void bmk() {
        this.fpk.clear();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7204: {
                this.aab((ghi)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void bmj() {
        this.CurrentStage = 1;
        this.fph.aaa(false, false, "SELECT login_characters.CharacterID FROM login_characters INNER JOIN login_character_state ON (login_characters.CharacterID = login_character_state.CharacterID AND login_characters.GameID = login_character_state.GameID AND login_characters.WorldID = login_character_state.WorldID) WHERE login_characters.GameID = " + SFDarkfallConfig.abkw + " AND login_characters.WorldID = " + SFDarkfallConfig.abkx + " AND login_characters.Enabled = 2 AND ((login_character_state.Time_Change_State is NULL) OR (login_character_state.Time_Change_State < DATE_SUB(NOW(), INTERVAL " + amr.fch + " DAY))) ORDER BY login_character_state.Time_Change_State ASC LIMIT " + amr.fcf);
        this.aaa(this.fph);
    }

    private final void bqh() {
        if (this.fpk.isEmpty() && this.fpl.isEmpty() && this.fpi.isEmpty()) {
            this.adx(null);
            return;
        }
        if (this.fpk.isEmpty()) {
            return;
        }
        int n = (Integer)this.fpk.pollFirst();
        this.fpl.add(n);
        int n2 = net.dwk(n);
        ghh ghh2 = (ghh)this.MessageDelegator.aap(7203, this.getGUID(), net.acu(net.tzr, n2));
        ghh2.dfe = n;
        this.MessageDelegator.abc(ghh2);
    }

    private final void aab(ghi ghi2) {
        if (ghi2.fte != null) {
            nhv.aav(5, "SFPersistenceWorkerExpireAllCharacters", "handlePersistenceManagerExpireCharacterResponse: Error " + ghi2.fte + " expiring character " + ghi2.dfe + " - disabling it");
            aqh aqh2 = (aqh)this.aaj(new aqh());
            aqh2.aaa(false, true, "UPDATE login_characters set Enabled=(Enabled | 256) WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND CharacterID=" + ghi2.dfe);
            this.fpl.remove(ghi2.dfe);
            this.aaa(aqh2);
            this.fpi.add(aqh2);
        } else {
            nhv.aav(3, "SFPersistenceWorkerExpireAllCharacters", "handlePersistenceManagerExpireCharacterResponse(): Expired " + ghi2.dfe + " HistoricID " + ghi2.fjt);
            this.fpl.remove(ghi2.dfe);
            this.bqh();
        }
    }
}

