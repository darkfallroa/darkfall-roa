// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.admin.SFAdminCityStructureOperationType;
import spenefett.util.SFGUID;

public class ali
extends cgf {
    public static final String esc = ali.class.getSimpleName();
    private final aiq esd;
    private int ese = 0;
    private Map esf = ner.rzk();
    private Map esg = ner.rzk();

    public ali(aiq aiq2) {
        this.esd = aiq2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.kov() == 32768 && ((ekv)sFMessageBase).kox()) {
            int n;
            int n2 = sFMessageBase.aej().getNodeID();
            if (n2 != (n = this.esd.axt())) {
                nhv.acz(esc, String.format("SUSPICIOUS ACTIVITY: Received admin message for player \"%s\" (%s) with clientNodeId %s from sender %s", this.esd.awb(), this.esd.getGUID(), n, sFMessageBase.aej()));
                return;
            }
            if (!this.esd.azx().isAdmin()) {
                nhv.acz(esc, String.format("SUSPICIOUS ACTIVITY: Received admin message for player \"%s\" (%s) from %s, but player is not an admin!", this.esd.awb(), this.esd.getGUID(), sFMessageBase.aej()));
                return;
            }
            switch (sFMessageBase.kor()) {
                case 32769: {
                    this.aaa((ekt)sFMessageBase);
                    break;
                }
                case 32771: {
                    this.aaa((ekq)sFMessageBase);
                    break;
                }
                case 32773: {
                    this.aaa((eks)sFMessageBase);
                    break;
                }
                default: {
                    super.receiveMessage(sFMessageBase);
                    break;
                }
            }
        } else {
            switch (sFMessageBase.kor()) {
                case 30984: {
                    this.aaa((gnf)sFMessageBase);
                    break;
                }
                case 32772: {
                    this.aaa((ekr)sFMessageBase);
                    break;
                }
                default: {
                    super.receiveMessage(sFMessageBase);
                }
            }
        }
    }

    private void aaa(ekt ekt2) {
        this.esf.put(++this.ese, ekt2);
        gne gne2 = (gne)this.MessageDelegator.aap(30983, this.getGUID(), (SFGUID)net.bpav.get((Object)SFRaceAlliance.getRaceAllianceFromOrdinal(ekt2.afmq)));
        gne2.blt(this.ese);
        this.MessageDelegator.abd(gne2);
    }

    private void aaa(gnf gnf2) {
        ekt ekt2 = (ekt)this.esf.remove(gnf2.hqo());
        if (ekt2 == null) {
            return;
        }
        eku eku2 = (eku)this.MessageDelegator.aap(32770, this.getGUID(), ekt2.aej());
        eku2.blt(ekt2.hqo());
        eku2.afmr = gnf2.afmr;
        this.MessageDelegator.abd(eku2);
    }

    private void aaa(ekq ekq2) {
        this.esg.put(++this.ese, ekq2);
        ekx ekx2 = (ekx)this.MessageDelegator.aap(32774, this.getGUID(), ekq2.lms);
        ekx2.blt(this.ese);
        this.MessageDelegator.abd(ekx2);
    }

    private void aaa(ekr ekr2) {
        ekq ekq2 = (ekq)this.esg.remove(ekr2.hqo());
        if (ekq2 == null) {
            return;
        }
        ekr2.blt(ekq2.hqo());
        ekr2.bfa(ekq2.aej());
        this.MessageDelegator.abd(ekr2);
    }

    private void aaa(eks eks2) {
        if (eks2.afmp < 0) {
            return;
        }
        if (eks2.afmp >= SFAdminCityStructureOperationType.values().length) {
            return;
        }
        eky eky2 = (eky)this.MessageDelegator.aap(32775, this.getGUID(), eks2.lms);
        eky2.afmo = eks2.afmo;
        eky2.afmp = eks2.afmp;
        this.MessageDelegator.abd(eky2);
    }
}

