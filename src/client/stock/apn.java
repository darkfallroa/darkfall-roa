// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class apn
extends amn {
    private aqh fuj = null;
    private Map fuk = ner.rzk();

    public apn() {
        super(SFPersistenceWorkerType.MEDITATION_SCAN);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fuj = (aqh)this.aaj(new aqh());
    }

    @Override
    protected void bmj() {
        this.fuj.aaa(false, true, "Call scanMeditationPollTable(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + ")");
        this.aaa(this.fuj);
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (bl) {
            this.adx("Child error");
            return;
        }
        if (this.fuj.bta() == null) {
            this.adx(null);
            return;
        }
        if (this.fuj.bta().lrj() != 0) {
            this.adx("Query error:" + this.fuj.bta().lrj());
            return;
        }
        for (int i = 0; i < this.fuj.bta().sql().length; ++i) {
            int n = ((nom)this.fuj.bta().sql()[i].sqn()[0]).getValue();
            int n2 = ((nom)this.fuj.bta().sql()[i].sqn()[1]).getValue();
            this.fuk.put(n, n2);
        }
        if (!this.fuk.isEmpty()) {
            for (Map.Entry entry : this.fuk.entrySet()) {
                SFGUID sFGUID = net.dwn((Integer)entry.getKey());
                gjx gjx2 = (gjx)this.MessageDelegator.aap(27395, this.getGUID(), sFGUID);
                gjx2.aft = 4;
                gjx2.MeditationPoints = (Integer)entry.getValue();
                this.MessageDelegator.abd(gjx2);
            }
        }
        this.adx(null);
    }

    @Override
    protected void bmk() {
        this.fuk.clear();
    }

    @Override
    public void cleanUp() {
        this.aai(this.fuj);
        this.fuk.clear();
        super.cleanUp();
    }
}

