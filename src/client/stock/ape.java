// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.framework.object.SFObject;

public class ape
extends amn {
    private apb fuc;

    public ape() {
        super(SFPersistenceWorkerType.SAVE_ALL_ALLIANCES);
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
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(net.bpga);
        if (sFObject == null) {
            this.adx("Could not get AllianceManager instance");
            return;
        }
        if (!(sFObject instanceof baw)) {
            this.adx("Object " + String.valueOf(net.bpga) + " is not a SFAllianceManager: " + String.valueOf(sFObject));
            return;
        }
        baw baw2 = (baw)sFObject;
        Collection collection = baw2.ckn();
        this.fuc.ajd(5);
        this.fuc.aam(collection);
        this.aaa(this.fuc);
    }
}

