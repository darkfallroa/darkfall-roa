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

public class apa
extends amn {
    private final amx[] ftq;
    private LinkedList fsr = ner.rzo();
    private LinkedList fss = ner.rzo();
    private Set fms = ner.rzl();
    private boolean fkj;
    private String fte;
    private int ftf = -1;

    public apa(amx[] amxArray) {
        super(SFPersistenceWorkerType.LOAD_ALL_PLAYER_VILLAGES);
        this.ftq = amxArray;
    }

    public void aal(Collection collection) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadAllPlayerVillages", "setVillageGUIDs: Can't set village GUIDs while working");
            assert (false);
            return;
        }
        this.fsr.addAll(collection);
    }

    @Override
    public void initialize() {
        super.initialize();
        for (int i = 0; i < 10; ++i) {
            this.fss.add((anu)this.aaj(new anu()));
        }
    }

    @Override
    public void cleanUp() {
        for (anu anu2 : this.fss) {
            this.aai(anu2);
        }
        this.fss.clear();
        super.cleanUp();
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (bl) {
            this.fkj = true;
            if (amt2 instanceof anu) {
                anu anu2 = (anu)amt2;
                this.fss.add(anu2);
            }
        } else {
            anu anu3 = (anu)amt2;
            SFGUID sFGUID = anu3.bop();
            if (sFGUID == null) {
                nhv.aav(5, "SFPersistenceWorkerLoadAllPlayerVillages", "childWorkerCompleted: VillageGUID is null in village loaded by " + String.valueOf(anu3));
            }
            this.fss.add(anu3);
        }
        this.brx();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 24322: {
                this.aaa((gkx)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private int brp() {
        int n = this.ftq[this.ftf].fgj.NodeID;
        ++this.ftf;
        if (this.ftf >= this.ftq.length) {
            this.ftf = 0;
        }
        return n;
    }

    @Override
    protected void bmk() {
        this.fms.clear();
        this.fkj = false;
        this.fte = null;
        this.ftf = new Random().nextInt(this.ftq.length);
    }

    @Override
    protected void bmj() {
        if (nju.cjmg) {
            nhv.aav(3, "SFPersistenceWorkerLoadAllPlayerVillages", "startWork: Instance node - villages are not loaded or created here.");
            this.adx(null);
            return;
        }
        if (!this.brw()) {
            this.adx("Could not load villages from file");
            return;
        }
        this.brx();
    }

    private boolean brw() {
        lvg lvg2 = new lvg();
        List list = lvg2.qop();
        if (list == null) {
            return false;
        }
        for (String string : list) {
            this.fms.add(string.toLowerCase());
        }
        return true;
    }

    private final void brx() {
        if (!this.fkj) {
            while (!this.fss.isEmpty() && !this.fsr.isEmpty()) {
                anu anu2 = (anu)this.fss.pollFirst();
                anu2.ahh((SFGUID)this.fsr.pollFirst());
                anu2.aad(this.fms);
                anu2.aix(this.brp());
                this.aaa(anu2);
            }
        }
        if (this.fkj) {
            if (this.fss.size() == 10) {
                this.adx("Child Error");
            }
            return;
        }
        if (!this.fsr.isEmpty()) {
            return;
        }
        if (this.fss.size() < 10) {
            return;
        }
        if (this.fms.isEmpty()) {
            this.adx(null);
            return;
        }
        for (String string : this.fms) {
            int n = this.brp();
            gkw gkw2 = (gkw)this.MessageDelegator.aap(24321, this.getGUID(), net.acu(net.bpar, n));
            gkw2.szn = string;
            this.MessageDelegator.abd(gkw2);
        }
    }

    private void aaa(gkx gkx2) {
        boolean bl = this.fms.remove(gkx2.ahnl.toLowerCase());
        if (!bl) {
            nhv.aav(5, "SFPersistenceWorkerLoadAllPlayerVillages", "handlePlayerVillageCreateResponse: Response for unknown file " + gkx2.ahnl);
            if (this.fte == null) {
                this.fte = "Village create response for unknown village " + gkx2.ahnl;
            }
        } else if (!gkx2.agf) {
            nhv.aav(5, "SFPersistenceWorkerLoadAllPlayerVillages", "handlePlayerVillageCreateResponse: Failed to create village " + gkx2.ahnl);
            if (this.fte == null) {
                this.fte = "Village create failed for village " + gkx2.ahnl;
            }
        }
        if (this.fms.isEmpty()) {
            this.adx(this.fte);
        }
    }
}

