// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components.NewWindowComponents.journal.quests;

import spenefett.gui.framework.components.NewWindowComponents.journal.quests.SFControllerJournalQuests$QuestFactionMode;

public class SFControllerJournalQuests {
    public final jrj aypt;
    public SFControllerJournalQuests$QuestFactionMode aypu;
    private nfo aypv = new nfo();
    public kjf aypw;
    public kjd aypx;
    public lev aypm;
    public lev aypn;
    public kjj aypq;
    public kjh ayps;
    public kjk aypr;
    private final ndk cemx = new kit(this);
    private final ndk aypy = new kiu(this);
    private final ndk aypz = new kiv(this);
    private final ndq ayqa = new kiw(this);
    public int[] ciuq = null;
    public int[] ciur = null;
    private final ndk ayqb = new kix(this);
    private final ndk ayqc = new kiy(this);
    private final ndk ayqd = new kiz(this);
    private final ndq ayqe = new kja(this);
    private final ndk ayqf = new kjb(this);
    private final ndk ayqg = new qgc(this);

    public SFControllerJournalQuests(jrj jrj2) {
        this.aypt = jrj2;
    }

    public void aaa(kjf kjf2) {
        this.aypw = kjf2;
    }

    public void aaa(kjd kjd2) {
        this.aypx = kjd2;
    }

    public void aaa(lev lev2) {
        this.aypm = lev2;
    }

    public void aab(lev lev2) {
        this.aypn = lev2;
    }

    public void aaa(kjj kjj2) {
        this.aypq = kjj2;
    }

    public void aaa(kjk kjk2) {
        this.aypr = kjk2;
    }

    public void aaa(kjh kjh2) {
        this.ayps = kjh2;
    }

    public void initialize() {
        this.bal(true);
        this.aypy.observeEvent();
    }

    public void abg() {
        this.bal(false);
    }

    private void bal(boolean bl) {
        this.bfs(bl);
        this.bft(bl);
        this.bfu(bl);
        if (this.aypq != null) {
            this.aypq.psp().aaa(bl, this.cemx);
        }
    }

    private void bfs(boolean bl) {
        if (this.aypw == null) {
            nhv.acz("SFControllerJournalQuests", "HeaderComponent missing!");
            return;
        }
        this.aypw.pgw().aaa(bl, this.aypy);
        this.aypw.pgx().aaa(bl, this.aypz);
    }

    private void bft(boolean bl) {
        this.aypt.oqr().aaa(bl, this.ayqb);
        this.aypt.oqs().aaa(bl, this.ayqc);
        this.aypt.oqt().aaa(bl, this.ayqf);
        this.aypt.oqw().aaa(bl, this.ayqg);
        this.aypt.oqu().aaa(bl, this.ayqd);
        this.aypt.oqv().aaa(bl, this.ayqe);
    }

    private void bfu(boolean bl) {
        this.aypx.pgu().aaa(bl, this.ayqa);
    }

    public void pgj() {
        this.aypr.aab(new are[0]);
        this.pgl();
    }

    public void aaa(jrh jrh2) {
        this.aypm.bew(false);
        this.aypr.aab(jrh2.oqm());
        this.aypn.bew(true);
        this.aypq.aaw(jrh2.lkf(), jrh2.lkg(), jrh2.lkh());
        this.aypq.bew(false);
    }

    public void aaa(jri jri2) {
        this.aypm.bew(false);
        this.aypr.aab(jri2.oqn());
        this.aypn.bew(true);
        this.aypq.aaw(jri2.lkf(), jri2.lkg(), jri2.lkh());
        this.aypq.bew(false);
    }

    public void pgk() {
        this.aypn.bew(true);
        this.aypm.bew(false);
    }

    public void pgl() {
        this.aypm.bew(true);
        this.aypq.bew(true);
    }

    public void dfh(int n) {
        this.aypt.ddj(n);
    }

    public void ahx(int n, int n2) {
        this.aypt.ahj(n, n2);
    }

    public SFControllerJournalQuests$QuestFactionMode pgm() {
        return this.aypu;
    }

    public void aaa(SFControllerJournalQuests$QuestFactionMode sFControllerJournalQuests$QuestFactionMode) {
        this.aypu = sFControllerJournalQuests$QuestFactionMode;
    }

    public nfo pgn() {
        return this.aypv;
    }

    public ndk pgo() {
        return this.aypy;
    }

    public ndk pgp() {
        return this.aypz;
    }
}

