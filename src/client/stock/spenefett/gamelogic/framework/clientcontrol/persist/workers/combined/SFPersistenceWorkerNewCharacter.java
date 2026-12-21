// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.persist.workers.combined;

import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorUtility;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorUtility$SFNameCheckResult;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.framework.clientcontrol.persist.workers.combined.SFPersistenceWorkerCreateCharacterInDB;
import spenefett.gamelogic.framework.clientcontrol.persist.workers.combined.SFPersistenceWorkerNewCharacter$NewCharacterStage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class SFPersistenceWorkerNewCharacter
extends amn {
    private String fnd = null;
    private int aol = -1;
    private int fne = -1;
    private int fbd = -1;
    private int dfe = -1;
    private adk fnf;
    private SFPersistenceWorkerNewCharacter$NewCharacterStage fng = null;
    private aiq aop;
    private mcw fiv;
    private SFPersistenceWorkerCreateCharacterInDB fnh;
    private aqp fni;
    private ant fnj;
    private aqh fnk;
    private aqn fop;
    private aqh fnl;
    private apt fjq;
    private String fnm;

    public SFPersistenceWorkerNewCharacter() {
        super(SFPersistenceWorkerType.CREATE_NEW_CHARACTER);
    }

    public int bnx() {
        return this.dfe;
    }

    public void aaa(int n, int n2, int n3, int n4, String string) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerNewCharacter", "setupWorker(): Can't setup worker while working");
            assert (false);
            return;
        }
        this.fbd = n;
        this.aol = n2;
        this.fne = n3;
        this.dfe = n4;
        this.fnd = string;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fnk = (aqh)this.aaj(new aqh());
        this.fnh = (SFPersistenceWorkerCreateCharacterInDB)this.aaj(new SFPersistenceWorkerCreateCharacterInDB());
        this.fni = (aqp)this.aaj(new aqp());
        this.fnj = (ant)this.aaj(new ant());
        this.fop = (aqn)this.aaj(new aqn());
    }

    @Override
    public void cleanUp() {
        this.aai(this.fnk);
        this.aai(this.fnh);
        this.aai(this.fni);
        this.aai(this.fnj);
        this.aai(this.fop);
        this.aai(this.fnl);
        this.aai(this.fjq);
        super.cleanUp();
    }

    @Override
    public void aaa(amt amt2, boolean bl) {
        switch (this.fng.ordinal()) {
            case 0: {
                this.bos();
                break;
            }
            case 1: {
                this.bou();
                break;
            }
            case 2: {
                this.bow();
                break;
            }
            case 3: {
                this.boy();
                break;
            }
            case 4: {
                this.wma();
                break;
            }
            case 5: {
                this.bpa();
                break;
            }
            case 6: {
                this.aak(amt2);
            }
        }
    }

    @Override
    public void bmk() {
        this.fnf = null;
        this.fng = null;
        this.fnm = null;
        this.aop = null;
        this.fiv = null;
    }

    @Override
    public void bmj() {
        if (this.fnd == null) {
            this.adx("CharacterXML is null");
            return;
        }
        if (this.aol <= 0) {
            this.adx("AccountID is invalid");
            return;
        }
        if (this.fne < 0 || this.fne > SFPlayerAccessLevelType.ADMIN.ordinal()) {
            this.adx("AccessLevel is invalid");
            return;
        }
        int n = 50000 + this.fbd * 10000;
        int n2 = n + 10000;
        if (this.dfe < n || this.dfe >= n2) {
            this.adx("CharacterID is invalid");
            return;
        }
        this.fnf = adl.abb(this.fnd);
        if (this.fnf == null) {
            this.adx("Invalid character data XML");
            return;
        }
        SFCharacterCreatorUtility$SFNameCheckResult sFCharacterCreatorUtility$SFNameCheckResult = SFCharacterCreatorUtility.aaa(this.fnf.ael().avw(), this.fnf.ael().avy(), SFPlayerAccessLevelType.Values[this.fne], null);
        if (sFCharacterCreatorUtility$SFNameCheckResult != SFCharacterCreatorUtility$SFNameCheckResult.NameOK) {
            this.adx("Invalid character name");
            return;
        }
        this.fnf.aam(new SFGUID(this.getGUID().getNodeID(), this.dfe, 50));
        this.bor();
    }

    private final void bor() {
        this.fng = SFPersistenceWorkerNewCharacter$NewCharacterStage.STAGE_COUNT_CHARACTERS_FIRST;
        this.fnk.aaa(false, false, "SELECT COUNT(*) FROM login_characters where GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND AccountID=" + this.aol + " AND Enabled=1");
        this.aaa(this.fnk);
    }

    private final void bos() {
        if (this.fnk.bme()) {
            this.fnm = "DB Error stage " + this.fng.ordinal();
            this.adx("Child error");
            return;
        }
        if (this.fnk.bta().lrj() != 0) {
            this.fnm = "DB Error stage " + this.fng.ordinal();
            this.adx("Child error");
            return;
        }
        int n = (int)((non)this.fnk.bta().sql()[0].sqn()[0]).sqj();
        if (this.fne <= SFPlayerAccessLevelType.PLAYER.ordinal() && n > 0) {
            this.fnm = "Too many characters";
            this.adx(null);
            return;
        }
        this.bot();
    }

    private final void bot() {
        this.fng = SFPersistenceWorkerNewCharacter$NewCharacterStage.STAGE_CREATE_CHARACTER_IN_DB;
        this.fnh.aaa(this.aol, this.dfe, this.fnf.ael().avw(), this.fnf.ael().avy(), this.fnf.ael().axu(), this.fnf.ael().axw());
        this.aaa(this.fnh);
    }

    private final void bou() {
        if (this.fnh.bme()) {
            this.fnm = "Could not create character in database";
            this.bpb();
            return;
        }
        this.bov();
    }

    private final void bov() {
        this.fng = SFPersistenceWorkerNewCharacter$NewCharacterStage.STAGE_COUNT_CHARACTERS_SECOND;
        this.fnk.aaa(false, false, "SELECT COUNT(*) FROM login_characters where GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND AccountID=" + this.aol + " AND Enabled=1");
        this.aaa(this.fnk);
    }

    private final void bow() {
        if (this.fnk.bme()) {
            this.fnm = "DB Error stage " + this.fng.ordinal();
            this.bpb();
            return;
        }
        if (this.fnk.bta().lrj() != 0) {
            this.fnm = "DB Error stage " + this.fng.ordinal();
            this.bpb();
            return;
        }
        int n = (int)((non)this.fnk.bta().sql()[0].sqn()[0]).sqj();
        if (this.fne <= SFPlayerAccessLevelType.PLAYER.ordinal() && n > 1) {
            this.fnm = "Too many characters";
            this.bpb();
            return;
        }
        this.box();
    }

    private final void box() {
        this.fng = SFPersistenceWorkerNewCharacter$NewCharacterStage.STAGE_CREATE_PERSISTENT_OBJECTS;
        aiq aiq2 = this.fnf.ael();
        int n = SFDarkfallConstants.aag(aiq2.axu(), aiq2.axw());
        aiq2.agj(n);
        aiq2.agk(0);
        aqz aqz2 = new aqz(aiq2);
        String string = this.fnf.getBindstoneName();
        String string2 = SFDarkfallConstants.afx(aiq2.axu());
        if (string == null || !string.equals(string2) && !string.equals("Dawnshore")) {
            nhv.aav(4, "SFPersistenceWorkerNewCharacter", "startCreatePersistentObjects() : Client-supplied bindstone name [" + string + "] is not the racial capital or the tutorial isle for race [" + aiq2.axu() + "] - falling back to racial capital [" + string2 + "]");
            string = string2;
        }
        aqz2.aeo(string);
        aqz2.ajy(1);
        aqz2.abh(new SFVector3());
        aiq2.aaa(aqz2);
        aiq2.aaa(new aqv(aiq2));
        this.fiv = new mcw();
        this.fiv = aiq2.auv();
        this.fiv.afb(200);
        this.fiv.ago(aiq2.aym());
        this.fiv.agp(aiq2.ayn());
        this.fiv.agq(10);
        this.fiv.aad(0L);
        this.fiv.aaa(System.currentTimeMillis());
        this.fiv.aab(System.currentTimeMillis());
        this.fiv.aac(System.currentTimeMillis());
        this.fiv.age(0);
        this.fiv.aae(0L);
        this.fiv.aaf(0L);
        mcv mcv2 = new mcv();
        mcv2.aal(aiq2);
        mbe mbe2 = aiq2.azt();
        mcj mcj2 = new mcj();
        mcj2.bjde = new mci[0];
        SFGUID[] sFGUIDArray = new SFGUID[]{SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(this.dfe), SFPersistenceStorableCategory.TITLES.getPersistenceGUID(this.dfe), SFPersistenceStorableCategory.CHARACTER.getPersistenceGUID(this.dfe), SFPersistenceStorableCategory.SKILL_EXTENSIONS.getPersistenceGUID(this.dfe)};
        mbb[] mbbArray = new mbb[]{this.fiv, mcv2, mbe2, mcj2};
        this.fni.aaa(mbbArray, sFGUIDArray);
        this.aaa(this.fni);
    }

    private final void boy() {
        if (this.fni.bme()) {
            this.fnm = "Could not store persistent objects";
            this.bpb();
            return;
        }
        this.wlz();
    }

    private final void wlz() {
        this.fng = SFPersistenceWorkerNewCharacter$NewCharacterStage.STAGE_UPDATE_PLAYER_INFO;
        this.fiv.agq(10);
        this.fop.aaa(this.fiv, this.dfe, 0.0);
        this.aaa(this.fop);
    }

    private final void wma() {
        if (this.fop.bme()) {
            this.fnm = "Could not store player info";
            this.bpb();
            return;
        }
        this.boz();
    }

    private final void boz() {
        this.fng = SFPersistenceWorkerNewCharacter$NewCharacterStage.STAGE_LOAD_PSO;
        this.fnj.aiv(this.dfe);
        this.aaa(this.fnj);
    }

    private final void bpa() {
        if (this.fnj.bme()) {
            this.fnm = "Could not load PSO";
            this.bpb();
            return;
        }
        this.aop = this.fnj.bon();
        if (this.aop == null) {
            this.fnm = "Could not create PSO";
            this.bpb();
            return;
        }
        this.aop.agq(10);
        this.adx(null);
    }

    private final void bpb() {
        int n = this.fng.ordinal();
        this.fng = SFPersistenceWorkerNewCharacter$NewCharacterStage.STAGE_CLEANUP;
        if (n >= SFPersistenceWorkerNewCharacter$NewCharacterStage.STAGE_CREATE_CHARACTER_IN_DB.ordinal()) {
            this.fnl = (aqh)this.aaj(new aqh());
            this.fnl.aaa(false, true, "DELETE FROM login_characters WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND CharacterID=" + this.dfe + " LIMIT 1");
            this.aaa(this.fnl);
        }
        if (n >= SFPersistenceWorkerNewCharacter$NewCharacterStage.STAGE_CREATE_PERSISTENT_OBJECTS.ordinal()) {
            this.fjq = (apt)this.aaj(new apt());
            this.fjq.aac(new SFGUID[]{SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(this.dfe), SFPersistenceStorableCategory.TITLES.getPersistenceGUID(this.dfe), SFPersistenceStorableCategory.CHARACTER.getPersistenceGUID(this.dfe), SFPersistenceStorableCategory.SKILL_EXTENSIONS.getPersistenceGUID(this.dfe)});
            this.aaa(this.fjq);
        }
        if (n >= SFPersistenceWorkerNewCharacter$NewCharacterStage.STAGE_LOAD_PSO.ordinal()) {
            SFGUID sFGUID = net.dwn(this.dfe);
            if (this.MessageDelegator.kbw().kbs().aad(sFGUID) != null) {
                this.MessageDelegator.kbw().kbs().aoi(sFGUID);
                this.MessageDelegator.kbw().kbs().bep(sFGUID.getOSGUID());
            }
        }
        if (!this.bld()) {
            this.adx(null);
        }
    }

    private final void aak(amt amt2) {
        if (!this.bld()) {
            this.adx(null);
        }
    }

    public String bpc() {
        return this.fnm;
    }

    public adk bpd() {
        return this.fnf;
    }

    public aiq ael() {
        return this.aop;
    }

    public int aei() {
        return this.aol;
    }
}

