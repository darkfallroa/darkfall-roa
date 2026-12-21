// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.duel;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import spenefett.gamelogic.framework.object.duel.SFDuelClient$PendingUpdateType;
import spenefett.gamelogic.framework.object.duel.SFDuelMemberStatus;
import spenefett.gamelogic.framework.object.duel.SFDuelStatus;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class SFDuelClient
extends bqx
implements cgj {
    public static final String mio = SFDuelClient.class.getSimpleName();
    private boolean mip = false;
    private int cnaz;
    private int cnba = -1;
    private final Map miq = ner.bpa(false);
    private final Map mir = ner.bpa(false);
    private boolean mis = false;
    private final Map mit = ner.rzk();
    private final Map miu = ner.rzk();

    @Override
    public void initialize() {
        super.initialize();
        fku fku2 = (fku)this.MessageDelegator.aap(33285, this.GUID, net.bowd);
        this.MessageDelegator.abd(fku2);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        nhv.acv(mio, "Removing duel client");
        fkx fkx2 = (fkx)this.MessageDelegator.aap(33287, this.GUID, net.bowd);
        this.MessageDelegator.abd(fkx2);
        if (!this.mip) {
            return;
        }
        fkk fkk2 = (fkk)this.MessageDelegator.aap(33289, this.GUID, net.bpct);
        this.MessageDelegator.abd(fkk2);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.mip) {
            return;
        }
        if (!this.mir.isEmpty()) {
            this.euo();
            this.mir.clear();
        }
        if (!this.miq.isEmpty()) {
            this.euq();
            this.miq.clear();
        }
        if (this.mis) {
            this.mis = false;
            this.eur();
        }
    }

    private void euo() {
        fkw fkw2 = (fkw)this.MessageDelegator.aap(33302, this.GUID, net.bpct);
        fkw2.ahoq = new LinkedHashSet();
        fkw2.ahor = new HashSet();
        fkw2.ahos = new HashSet();
        for (Map.Entry entry : this.mir.entrySet()) {
            if (entry.getValue() == SFDuelClient$PendingUpdateType.REMOVE) {
                fkw2.ahos.add((Integer)entry.getKey());
                continue;
            }
            brf brf2 = (brf)this.miu.get(entry.getKey());
            if (brf2 == null) continue;
            if (entry.getValue() == SFDuelClient$PendingUpdateType.ADD) {
                fkw2.ahoq.add(brf2);
                continue;
            }
            fkw2.ahor.add(brf2);
        }
        this.MessageDelegator.abd(fkw2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 33286: {
                this.aaa((fkv)sFMessageBase);
                break;
            }
            case 2574: {
                this.aab((fpz)sFMessageBase);
                break;
            }
            case 11033: {
                this.aab((gze)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fkv fkv2) {
        this.mip = fkv2.mip;
        if (this.mip) {
            this.eup();
        }
    }

    private void aab(fpz fpz2) {
        if (this.mip == fpz2.qsi) {
            nhv.acz(mio, "Gui status did not change.");
            return;
        }
        this.mip = fpz2.qsi;
        if (this.mip) {
            this.eup();
        }
    }

    private void eup() {
        fke fke2 = (fke)this.MessageDelegator.aap(33288, this.GUID, net.bpct);
        this.MessageDelegator.abd(fke2);
        this.miq.clear();
        for (Object object : this.miu.values()) {
            this.mir.put(((brf)object).cav(), SFDuelClient$PendingUpdateType.ADD);
        }
        for (Object object : this.mit.values()) {
            this.miq.put(((brc)object).cau(), SFDuelClient$PendingUpdateType.ADD);
        }
    }

    private void aab(gze gze2) {
        if (gze2.ajzz == null) {
            nhv.acz(mio, "handleSystemSubscriptionEventMessage() Null property updates");
            return;
        }
        asq[] asqArray = gze2.ajzz;
        for (int i = 0; i < asqArray.length; ++i) {
            if (asqArray[i] instanceof ath) {
                this.aaa((ath)asqArray[i]);
                continue;
            }
            if (asqArray[i] instanceof atg) {
                this.aaa((atg)asqArray[i]);
                continue;
            }
            this.aac(asqArray[i]);
        }
    }

    private void aaa(ath ath2) {
        if ((ath2.goz & 1) > 0) {
            this.aab(ath2);
        }
        if ((ath2.goz & 8) > 0) {
            this.aad(ath2);
        }
        if ((ath2.goz & 4) > 0) {
            this.aac(ath2);
        }
    }

    private void aab(ath ath2) {
        if (this.miu.containsKey(ath2.gof)) {
            if (ath2.bzn() == 1) {
                nhv.acz(mio, "Team with this id already exists! Id: " + ath2.gof);
            }
            return;
        }
        brf brf2 = new brf(ath2.gof, ath2.amo, ath2.goi, ath2.goh);
        this.miu.put(brf2.cav(), brf2);
        this.mir.put(brf2.cav(), SFDuelClient$PendingUpdateType.ADD);
    }

    private void aac(ath ath2) {
        brf brf2 = (brf)this.miu.remove(ath2.gof);
        if (brf2 == null) {
            nhv.acy(mio, "Could not remove team because it didn't exist! Id: " + ath2.gof);
            return;
        }
        this.mir.put(brf2.cav(), SFDuelClient$PendingUpdateType.REMOVE);
    }

    private void aad(ath ath2) {
        brf brf2 = (brf)this.miu.get(ath2.gof);
        if (brf2 == null) {
            nhv.acz(mio, "Cannot update team because it doesn't exist! Id: " + ath2.gof);
            return;
        }
        brf2.setName(ath2.amo);
        brf2.alx(ath2.goi);
        brf2.alw(ath2.goh);
        SFDuelClient$PendingUpdateType sFDuelClient$PendingUpdateType = (SFDuelClient$PendingUpdateType)((Object)this.mir.get(brf2.cav()));
        if (SFDuelClient$PendingUpdateType.ADD != sFDuelClient$PendingUpdateType) {
            this.mir.put(brf2.cav(), SFDuelClient$PendingUpdateType.UPDATE);
        }
    }

    private void aac(asq asq2) {
        switch (asq2.dhv) {
            case 3: {
                String[] stringArray;
                String string = ((asu)asq2).Value;
                String[] stringArray2 = stringArray = string == null ? new String[]{} : string.split(":");
                if (stringArray.length != 2) {
                    return;
                }
                try {
                    int n = Integer.parseInt(stringArray[0]);
                    int n2 = Integer.parseInt(stringArray[1]);
                    if (n < this.cnaz) {
                        return;
                    }
                    this.cnaz = n;
                    this.cnba = n2;
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    nhv.acz(mio, "Invalid duel result: " + string);
                    return;
                }
            }
            case 1: {
                int n = ((asn)asq2).Value;
                this.mil = SFDuelStatus.fromOrdinal(n);
                nhv.acw(mio, String.format("handleDuelPropertyUpdate() Duel status changed. Received value %d (%s)", n, this.mil.name()));
                break;
            }
            case 2: {
                int n;
                this.mim = n = ((asn)asq2).Value;
                nhv.acw(mio, String.format("handleDuelPropertyUpdate() Countdown changed. Received value %d", n));
                break;
            }
            default: {
                nhv.acy(mio, "handleDuelPropertyUpdate() Received unhandled property id: " + asq2.dhv);
            }
        }
        this.mis = true;
    }

    private void aaa(atg atg2) {
        if ((atg2.goz & 1) > 0) {
            this.aab(atg2);
        }
        if ((atg2.goz & 2) > 0) {
            this.aad(atg2);
            this.aab(atg2);
        }
        if ((atg2.goz & 8) > 0) {
            this.aac(atg2);
        }
        if ((atg2.goz & 4) > 0) {
            this.aad(atg2);
        }
    }

    private void aab(atg atg2) {
        if (this.mit.containsKey(atg2.goe)) {
            if (atg2.bzn() == 1) {
                nhv.acz(mio, "Member with this id already exists! Id: " + atg2.goe);
            }
            return;
        }
        brc brc2 = new brc(atg2.goe, atg2.ggx, atg2.edl, atg2.edm, atg2.gof, SFDuelMemberStatus.fromOrdinal(atg2.gog));
        this.mit.put(brc2.cau(), brc2);
        this.miq.put(brc2.cau(), SFDuelClient$PendingUpdateType.ADD);
    }

    private void aac(atg atg2) {
        brc brc2 = (brc)this.mit.get(atg2.goe);
        if (brc2 == null) {
            nhv.acz(mio, "Cannot update member because it doesn't exist! Id: " + atg2.goe);
            return;
        }
        brc2.alt(atg2.gof);
        brc2.aaa(SFDuelMemberStatus.fromOrdinal(atg2.gog));
        SFDuelClient$PendingUpdateType sFDuelClient$PendingUpdateType = (SFDuelClient$PendingUpdateType)((Object)this.miq.get(brc2.cau()));
        if (SFDuelClient$PendingUpdateType.ADD != sFDuelClient$PendingUpdateType) {
            this.miq.put(brc2.cau(), SFDuelClient$PendingUpdateType.UPDATE);
        }
    }

    private void aad(atg atg2) {
        brc brc2 = (brc)this.mit.remove(atg2.goe);
        if (brc2 == null) {
            nhv.acy(mio, "Could not remove member because it didn't exist! Id: " + atg2.goe);
            return;
        }
        this.miq.put(brc2.cau(), SFDuelClient$PendingUpdateType.REMOVE);
    }

    private void euq() {
        fkq fkq2 = (fkq)this.MessageDelegator.aap(33292, this.GUID, net.bpct);
        fkq2.ahol = new LinkedHashSet();
        fkq2.ahom = new HashSet();
        fkq2.ahon = new HashSet();
        for (Map.Entry entry : this.miq.entrySet()) {
            if (entry.getValue() == SFDuelClient$PendingUpdateType.REMOVE) {
                fkq2.ahon.add((Integer)entry.getKey());
                continue;
            }
            brc brc2 = (brc)this.mit.get(entry.getKey());
            if (brc2 == null) continue;
            if (entry.getValue() == SFDuelClient$PendingUpdateType.ADD) {
                fkq2.ahol.add(brc2);
                continue;
            }
            fkq2.ahom.add(brc2);
        }
        this.MessageDelegator.abd(fkq2);
    }

    private void eur() {
        fky fky2 = (fky)this.MessageDelegator.aap(33300, this.GUID, net.bpct);
        fky2.ahot = bqz.aaa(this.mil, this.mim);
        fky2.ahot.cnaz = this.cnaz;
        fky2.ahot.cnba = this.cnba;
        this.MessageDelegator.abd(fky2);
    }
}

