// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class dtz
extends cgf
implements cgj {
    public static final String zgj = dtz.class.getSimpleName();
    private final Set zgk = ner.rzl();
    private final Map zgl = ner.rzk();
    private final Map zgm = ner.rzk();
    private final Map zgn = ner.rzk();
    private final Map zgo = ner.rzk();
    private final Map zgp = ner.rzk();
    private final Map zgq = ner.rzk();
    private final double zgr = 300.0;
    private double zgs = 0.0;
    private final int[] zgt = new int[]{9840, 1312, 11120, 11136, 9844};

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 23300: {
                this.aac((emd)sFMessageBase);
                break;
            }
            case 8196: {
                break;
            }
            case 8197: {
                this.aaa((hfw)sFMessageBase);
                break;
            }
            case 8195: {
                this.aaa((hfq)sFMessageBase);
                break;
            }
            case 33025: {
                this.aaa((het)sFMessageBase);
                break;
            }
            case 33026: {
                this.aaa((heu)sFMessageBase);
                break;
            }
            case 33027: {
                this.aaa((hew)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.zgs = this.MessageDelegator.fcs().TotalTime + 300.0;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime >= this.zgs) {
            this.joc();
        }
    }

    private void joc() {
        Iterator iterator = this.zgq.entrySet().iterator();
        while (iterator.hasNext()) {
            Double d;
            Map.Entry entry = iterator.next();
            SFGUID sFGUID = (SFGUID)entry.getKey();
            Set set2 = (Set)this.zgm.get(sFGUID);
            if (set2 != null && set2.size() > 0 || (d = (Double)entry.getValue()) + 300.0 > this.MessageDelegator.fcs().TotalTime) continue;
            iterator.remove();
            this.bdb(sFGUID);
            this.zgn.remove(sFGUID);
        }
        this.zgs += 300.0;
    }

    public void aaa(het het2) {
        SFGUID sFGUID = het2.dbz;
        SFGUID sFGUID2 = het2.aej();
        this.zgq.put(sFGUID, this.MessageDelegator.fcs().TotalTime);
        dty dty2 = (dty)this.zgn.get(sFGUID);
        if (dty2 != null) {
            this.aaa(dty2, sFGUID2);
            return;
        }
        this.aci(sFGUID, sFGUID2);
        this.bcz(sFGUID);
    }

    public void aaa(heu heu2) {
        SFGUID sFGUID = heu2.dbz;
        SFGUID sFGUID2 = heu2.aej();
        Set set2 = (Set)this.zgm.get(sFGUID);
        if (set2 == null) {
            set2 = ner.rzl();
            this.zgm.put(sFGUID, set2);
        } else if (set2.contains(sFGUID2)) {
            nhv.acz(zgj, "subscribeToPlayerInfo: A Consumer tried to subscribe to PSOGUID " + String.valueOf(sFGUID) + " while already having a subscription");
            return;
        }
        set2.add(sFGUID2);
        dty dty2 = (dty)this.zgn.get(sFGUID);
        if (dty2 != null) {
            this.aaa(dty2, sFGUID2);
            return;
        }
        this.bcz(sFGUID);
    }

    public void aaa(hew hew2) {
        SFGUID[] sFGUIDArray = hew2.akmi;
        SFGUID sFGUID = hew2.aej();
        for (SFGUID sFGUID2 : sFGUIDArray) {
            Set set2 = (Set)this.zgm.get(sFGUID2);
            if (set2 == null) {
                return;
            }
            set2.remove(sFGUID);
            this.zgq.put(sFGUID2, this.MessageDelegator.fcs().TotalTime);
        }
    }

    private void aci(SFGUID sFGUID, SFGUID sFGUID2) {
        Set set2 = (Set)this.zgl.get(sFGUID);
        if (set2 == null) {
            set2 = ner.rzl();
            this.zgl.put(sFGUID, set2);
        }
        set2.add(sFGUID2);
    }

    private void bcz(SFGUID sFGUID) {
        if (this.zgk.contains(sFGUID)) {
            return;
        }
        this.zgk.add(sFGUID);
        emc emc2 = (emc)this.MessageDelegator.aap(23299, this.getGUID(), sFGUID);
        this.MessageDelegator.abd(emc2);
    }

    private void aac(emd emd2) {
        SFGUID sFGUID = emd2.aej();
        this.zgk.remove(sFGUID);
        dty dty2 = dty.aad(emd2);
        this.zgn.put(sFGUID, dty2);
        this.aai(dty2);
        this.aaj(dty2);
        this.bda(sFGUID);
    }

    private void aai(dty dty2) {
        Set set2 = (Set)this.zgl.remove(dty2.boo());
        if (set2 == null || set2.isEmpty()) {
            return;
        }
        for (SFGUID sFGUID : set2) {
            this.aaa(dty2, sFGUID);
        }
    }

    private void aaj(dty dty2) {
        Set set2 = (Set)this.zgm.get(dty2.boo());
        if (set2 == null || set2.isEmpty()) {
            return;
        }
        for (SFGUID sFGUID : set2) {
            this.aaa(dty2, sFGUID);
        }
    }

    private void aaa(dty dty2, SFGUID sFGUID) {
        hev hev2 = (hev)this.MessageDelegator.aap(33028, this.getGUID(), sFGUID);
        hev2.zgb = dty2;
        this.MessageDelegator.abd(hev2);
    }

    private void bda(SFGUID sFGUID) {
        if (this.bdc(sFGUID) != null) {
            return;
        }
        dun dun2 = new dun();
        dun2.setGUID(this.MessageDelegator.kbu());
        dun2.bdd(this.GUID);
        dun2.abi(this.zgt);
        hfo hfo2 = (hfo)this.MessageDelegator.aap(8193, this.GUID, sFGUID);
        hfo2.akmv = dun2;
        this.MessageDelegator.abd(hfo2);
        this.zgo.put(sFGUID, dun2.getGUID());
        this.zgp.put(dun2.getGUID(), sFGUID);
    }

    private void aaa(hfw hfw2) {
        if (hfw2.akmy == 1) {
            nhv.acz(zgj, "handleWiretapStatusMessage: Attribute not found " + hfw2.AttributeType);
        }
    }

    private void aaa(hfq hfq2) {
        if (hfq2.goz <= 0) {
            return;
        }
        afm afm2 = hfq2.gqd;
        if (afm2 == null) {
            return;
        }
        SFGUID sFGUID = (SFGUID)this.zgp.get(hfq2.aej());
        if (sFGUID == null) {
            nhv.acz(zgj, "handleAttributeChangedMessage: PSOGUID not found");
            this.bdb(hfq2.aej());
            return;
        }
        if (hfq2.goz != 2) {
            return;
        }
        dty dty2 = (dty)this.zgn.get(sFGUID);
        if (dty2 == null) {
            nhv.acz(zgj, "handleAttributeChangedMessage: Player info not found");
            this.bdb(sFGUID);
            return;
        }
        this.aaa(afm2, sFGUID, dty2);
    }

    private void aaa(afm afm2, SFGUID sFGUID, dty dty2) {
        dty dty3;
        switch (afm2.getType()) {
            case 9840: {
                SFGUID sFGUID2 = (SFGUID)afm2.anl();
                if (sFGUID2 == null && dty2.auz() == null) {
                    return;
                }
                if (sFGUID2 != null && sFGUID2.equals(dty2.auz())) {
                    return;
                }
                dty3 = dty2.bcx(sFGUID2);
                break;
            }
            case 1312: {
                boolean bl = Boolean.TRUE.equals(afm2.anl());
                if (dty2.ayv() == bl) {
                    return;
                }
                dty3 = dty2.asq(bl);
                break;
            }
            case 11120: {
                boolean bl = Boolean.TRUE.equals(afm2.anl());
                if (dty2.isLawful() == bl) {
                    return;
                }
                dty3 = dty2.asp(bl);
                break;
            }
            case 11136: {
                int n = ((afx)afm2).aop();
                if (dty2.bbc().ordinal() == n) {
                    return;
                }
                dty3 = dty2.cdt(n);
                break;
            }
            case 9844: {
                SFGUID sFGUID3 = (SFGUID)afm2.anl();
                if (sFGUID3 == null && dty2.azj() == null) {
                    return;
                }
                if (sFGUID3 != null && sFGUID3.equals(dty2.azj())) {
                    return;
                }
                dty3 = dty2.bcy(sFGUID3);
                break;
            }
            default: {
                nhv.acz(zgj, "handleWiretapAttributeChangedMessage: Unexpected attribute " + SFAttributeTypes.adx(afm2.getType()));
                return;
            }
        }
        this.zgn.put(sFGUID, dty3);
        this.aaj(dty3);
    }

    public void bdb(SFGUID sFGUID) {
        SFGUID sFGUID2 = this.bdc(sFGUID);
        if (sFGUID2 == null) {
            return;
        }
        hfs hfs2 = (hfs)this.MessageDelegator.aap(8194, this.GUID, sFGUID);
        hfs2.jih = sFGUID2;
        this.MessageDelegator.abd(hfs2);
        this.MessageDelegator.bel(sFGUID2);
        this.zgo.remove(sFGUID);
        this.zgp.remove(sFGUID2);
    }

    private SFGUID bdc(SFGUID sFGUID) {
        return (SFGUID)this.zgo.get(sFGUID);
    }
}

