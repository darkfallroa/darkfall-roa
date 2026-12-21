// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;

public class iuf
extends liu {
    private static final int jhG = 1;
    private static final int jhH = 2;
    private static final int jhI = 3;
    private static final int jhJ = 4;
    private int jhK = 0;
    private kqx dvx;
    private Set jhL = kvs.cgA();
    private Set jhM = kvs.cgA();
    private LinkedList jhN = kvs.cgD();
    private Set jhO = kvs.cgK();

    public iuf() {
        super(SFPersistenceWorkerType.EXPIRE_ALL_CHARACTERS);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.dvx = (kqx)this.c(new kqx());
    }

    @Override
    public void cleanUp() {
        this.b(this.dvx);
        for (kqx kqx2 : this.jhL) {
            this.b(kqx2);
        }
        this.jhL.clear();
        super.cleanUp();
    }

    @Override
    public String toString() {
        return super.toString() + " Pending " + this.jhN.size() + " Current " + this.jhO.size();
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (jqk2 == this.dvx) {
            int n2;
            if (bl2) {
                this.pI("Child error");
                return;
            }
            if (this.dvx.ceJ().getErrorCode() != 0) {
                this.pI("Query error:" + this.dvx.ceJ().getErrorCode());
                return;
            }
            for (n2 = 0; n2 < this.dvx.ceJ().bxb().length; ++n2) {
                int n3 = ((cwa)this.dvx.ceJ().bxb()[n2].bqM()[0]).getValue();
                this.jhM.add(n3);
            }
            switch (this.jhK) {
                case 1: {
                    this.jhK = 3;
                    this.dvx.a(true, false, "SELECT CharacterID from darkfall.login_characters, User WHERE login_characters.GameID=" + hip.bba + " AND login_characters.WorldID=" + hip.bbb + " AND login_characters.Enabled=1" + " AND login_characters.AccountID = User.AccountID" + " AND User.status & 1 = 0" + " AND User.lastactive < DATE_SUB(NOW(), INTERVAL " + kit.ktl + " DAY)" + " ORDER BY login_characters.LastUpdate ASC " + " LIMIT " + kit.kti);
                    this.d(this.dvx);
                    break;
                }
                case 3: {
                    this.jhK = 2;
                    this.dvx.a(false, false, "SELECT CharacterID from login_characters WHERE GameID=" + hip.bba + " AND WorldID=" + hip.bbb + " AND Enabled=5" + " ORDER BY LastUpdate ASC " + " LIMIT " + kit.kti);
                    this.d(this.dvx);
                    break;
                }
                case 2: {
                    this.jhK = 4;
                    n2 = 0;
                    for (Integer n4 : this.jhM) {
                        this.jhN.add(n4);
                        if (++n2 < kit.kti) continue;
                        break;
                    }
                    this.jhM.clear();
                    for (int i2 = 0; i2 < 20; ++i2) {
                        if (!this.bTA()) continue;
                        this.bKk();
                    }
                    break;
                }
            }
        } else if (this.jhL.contains(jqk2)) {
            this.b(jqk2);
            this.jhL.remove(jqk2);
            this.bKk();
        }
    }

    @Override
    protected void x() {
        this.jhN.clear();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7204: {
                this.a((kgw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void y() {
        this.jhK = 1;
        this.dvx.a(false, false, "SELECT CharacterID from login_characters WHERE GameID=" + hip.bba + " AND WorldID=" + hip.bbb + " AND Enabled=2" + " AND ((LastUpdate is null) OR (LastUpdate < DATE_SUB(NOW(), INTERVAL " + kit.ktk + " DAY))) " + " ORDER BY LastUpdate ASC" + " LIMIT " + kit.kti);
        this.d(this.dvx);
    }

    private final void bKk() {
        if (this.jhN.isEmpty() && this.jhO.isEmpty() && this.jhL.isEmpty()) {
            this.pI(null);
            return;
        }
        if (this.jhN.isEmpty()) {
            return;
        }
        int n2 = (Integer)this.jhN.pollFirst();
        this.jhO.add(n2);
        int n3 = bvd.jE(n2);
        ein ein2 = (ein)this.MessageDelegator.a(7203, this.getGUID(), bvd.i(bvd.cEh, n3));
        ein2.M = n2;
        this.MessageDelegator.d(ein2);
    }

    private final void a(kgw kgw2) {
        if (kgw2.ml != null) {
            dkh.c(5, "SFPersistenceWorkerExpireAllCharacters", "handlePersistenceManagerExpireCharacterResponse: Error " + kgw2.ml + " expiring character " + kgw2.M + " - disabling it");
            kqx kqx2 = (kqx)this.c(new kqx());
            kqx2.a(false, true, "UPDATE login_characters set Enabled=(Enabled | 256) WHERE GameID=" + hip.bba + " AND WorldID=" + hip.bbb + " AND CharacterID=" + kgw2.M);
            this.jhO.remove(kgw2.M);
            this.d(kqx2);
            this.jhL.add(kqx2);
        } else {
            dkh.c(3, "SFPersistenceWorkerExpireAllCharacters", "handlePersistenceManagerExpireCharacterResponse(): Expired " + kgw2.M + " HistoricID " + kgw2.KM);
            this.jhO.remove(kgw2.M);
            this.bKk();
        }
    }
}

