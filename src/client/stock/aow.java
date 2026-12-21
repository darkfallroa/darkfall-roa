// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class aow
extends amn {
    private final amx[] ftd;
    private LinkedList fsr = ner.rzo();
    private LinkedList fss = ner.rzo();
    private Set flt = ner.rzl();
    private boolean fkj;
    private String fte;
    private int ftf = -1;

    public aow(amx[] amxArray) {
        super(SFPersistenceWorkerType.LOAD_ALL_FORTRESSES);
        this.ftd = amxArray;
    }

    public void aai(Collection collection) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadAllFortresses", "setFortressGUIDs: Can't set fortress GUIDs while working");
            assert (false);
            return;
        }
        this.fsr.addAll(collection);
    }

    @Override
    public void initialize() {
        super.initialize();
        for (int i = 0; i < 5; ++i) {
            this.fss.add((anp)this.aaj(new anp()));
        }
    }

    @Override
    public void cleanUp() {
        for (anp anp2 : this.fss) {
            this.aai(anp2);
        }
        this.fss.clear();
        super.cleanUp();
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (bl) {
            this.fkj = true;
            if (amt2 instanceof anp) {
                anp anp2 = (anp)amt2;
                this.fss.add(anp2);
            }
        } else {
            anp anp3 = (anp)amt2;
            SFGUID sFGUID = anp3.bog();
            if (sFGUID == null) {
                nhv.aav(5, "SFPersistenceWorkerLoadAllFortresses", "childWorkerCompleted: FortressGUID is null in fortress loaded by " + String.valueOf(anp3));
            }
            this.fss.add(anp3);
        }
        this.brr();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 24834: {
                this.aab((fmy)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private int brp() {
        int n = this.ftd[this.ftf].fgj.NodeID;
        ++this.ftf;
        if (this.ftf >= this.ftd.length) {
            this.ftf = 0;
        }
        return n;
    }

    @Override
    protected void bmk() {
        this.flt.clear();
        this.fkj = false;
        this.fte = null;
        this.ftf = new Random().nextInt(this.ftd.length);
    }

    @Override
    protected void bmj() {
        if (nju.cjmg) {
            nhv.aav(3, "SFPersistenceWorkerLoadAllFortresses", "startWork: Instance node - fortresses are not loaded or created here.");
            this.adx(null);
            return;
        }
        if (!this.brq()) {
            this.adx("Could not load fortresses from file");
            return;
        }
        this.brr();
    }

    private boolean brq() {
        lub lub2 = new lub();
        List list = lub2.qop();
        for (String string : list) {
            this.flt.add(string.toLowerCase());
        }
        return true;
    }

    private final void brr() {
        if (!this.fkj) {
            while (!this.fss.isEmpty() && !this.fsr.isEmpty()) {
                anp anp2 = (anp)this.fss.pollFirst();
                anp2.ahh((SFGUID)this.fsr.pollFirst());
                anp2.aac(this.flt);
                anp2.aix(this.brp());
                this.aaa(anp2);
            }
        }
        if (this.fkj) {
            if (this.fss.size() == 5) {
                this.adx("Child Error");
            }
            return;
        }
        if (!this.fsr.isEmpty()) {
            return;
        }
        if (this.fss.size() < 5) {
            return;
        }
        if (this.flt.isEmpty()) {
            this.adx(null);
            return;
        }
        for (String string : this.flt) {
            int n = this.brp();
            fmx fmx2 = (fmx)this.MessageDelegator.aap(24833, this.getGUID(), net.acu(net.bpat, n));
            fmx2.ahnk = string;
            this.MessageDelegator.abd(fmx2);
        }
    }

    private void aab(fmy fmy2) {
        boolean bl = this.flt.remove(fmy2.ahnk);
        if (!bl) {
            nhv.aav(5, "SFPersistenceWorkerLoadAllFortresses", "handleFortressSystemCreateResponse: Response for unknown file " + fmy2.ahnk);
            if (this.fte == null) {
                this.fte = "Fortress create response for unknown fortress " + fmy2.ahnk;
            }
        } else if (!fmy2.agf) {
            nhv.aav(5, "SFPersistenceWorkerLoadAllFortresses", "handleFortressSystemCreateResponse: Failed to create fortress " + fmy2.ahnk);
            if (this.fte == null) {
                this.fte = "Fortress create failed for fortress " + fmy2.ahnk;
            }
        }
        if (this.flt.isEmpty()) {
            this.adx(this.fte);
        }
    }
}

