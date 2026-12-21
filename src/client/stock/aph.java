// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.framework.object.SFObject;

public class aph
extends amn {
    private apb fuc;

    public aph() {
        super(SFPersistenceWorkerType.SAVE_ALL_CLANS);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fuc = (apb)this.aaj(new apb());
    }

    @Override
    public void cleanUp() {
        this.aai(this.fuc);
        super.cleanUp();
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        this.adx(bl ? "Child Error" : null);
    }

    @Override
    protected void bmk() {
    }

    @Override
    protected void bmj() {
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(net.bpfz);
        if (sFObject == null) {
            this.adx("Could not get ClanManager instance");
            return;
        }
        if (!(sFObject instanceof bnu)) {
            this.adx("Object " + String.valueOf(net.bpfz) + " is not a SFClanManager: " + String.valueOf(sFObject));
            return;
        }
        bnu bnu2 = (bnu)sFObject;
        Collection collection = bnu2.egn();
        this.fuc.ajd(5);
        this.fuc.aam(collection);
        this.aaa(this.fuc);
    }
}

