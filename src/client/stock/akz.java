// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class akz
extends cgf
implements cgj {
    private static final int epq = 80;
    private static final int epr = 128;
    private static final long eps = 1000000000L;
    private static final long ept = 5000L;
    private static final long epu = 3000L;
    private static final long epv = 60000L;
    private final Map epw = ner.rzk();
    private final Map epx = ner.rzk();
    private final Map epy = ner.rzk();
    private final Map epz = ner.rzk();
    private final Map ckex = ner.rzk();
    private final Map ckfh = ner.rzk();
    private final int[] eqa = new int[2];
    private final byte[] eqb = new byte[1276];
    private final int[] eqc = new int[2];
    private final long[] eqd = new long[1];
    private agq eqe;
    private final qkn ckfi = new qkn();
    private long eqf;
    private long eqg;
    private long eqh;
    private long eqi;
    private static final int[] eqj = new int[0];
    private static final int eqk = 32;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.bhq();
        this.bhz();
        this.bia();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 33793: {
                this.aaa((hff)sFMessageBase);
                break;
            }
            case 17971: {
                this.aaa((rsu)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private agq bhx() {
        if (this.eqe != null) {
            return this.eqe;
        }
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(net.bozb);
        if (sFObject instanceof agq) {
            this.eqe = (agq)sFObject;
        }
        return this.eqe;
    }

    private boolean afv(SFGUID sFGUID) {
        long l = System.nanoTime();
        ala ala2 = (ala)this.epw.get(sFGUID);
        if (ala2 == null) {
            ala2 = new ala();
            this.epw.put(sFGUID, ala2);
        }
        if (l - ala2.eql >= 1000000000L) {
            ala2.eql = l;
            ala2.eqm = 0;
        }
        ++ala2.eqm;
        return ala2.eqm > 80;
    }

    private boolean aaj(SFGUID sFGUID, SFGUID sFGUID2) {
        agq agq2 = this.bhx();
        if (agq2 != null) {
            if (agq2.ack(sFGUID2)) {
                return true;
            }
            if (agq2.aaa(sFGUID, sFGUID2)) {
                return true;
            }
        }
        return false;
    }

    private void bhq() {
        for (int i = 0; i < 128; ++i) {
            int n = this.bhy();
            if (n <= 0) {
                return;
            }
            SFGUID sFGUID = new SFGUID(this.eqd[0]);
            this.aaa(sFGUID, this.eqc[0], this.eqc[1], this.eqb, n);
        }
    }

    private int bhy() {
        try {
            return nsf.sum().pollVoiceUDPFrameUp(this.eqb, this.eqc, this.eqd);
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private void aaa(SFGUID sFGUID, int n, int n2, byte[] byArray, int n3) {
        int n4;
        ++this.eqh;
        if (sFGUID == null || byArray == null || n3 <= 0) {
            return;
        }
        agq agq2 = this.bhx();
        if (agq2 == null) {
            nhv.aav(5, "SFVoiceManager", "handleUDPVoiceFrame() chat manager not available; dropping frame from " + String.valueOf(sFGUID));
            return;
        }
        if (this.afv(sFGUID)) {
            return;
        }
        this.eqa[0] = 0;
        this.eqa[1] = 0;
        SFGUID sFGUID2 = this.btz(sFGUID);
        Set set2 = agq2.aaa(sFGUID2, this.eqa);
        if (set2 == null) {
            set2 = ner.rzl();
        }
        Set set3 = this.ckfi.bud(sFGUID2);
        this.epy.put(sFGUID, System.currentTimeMillis());
        if (set2.isEmpty() && set3.isEmpty()) {
            this.aab(sFGUID, eqj, eqj);
            return;
        }
        String string = this.afx(sFGUID2);
        int[] nArray = new int[2];
        Set set4 = ner.rzl();
        qkm qkm2 = this.aaa(agq2, sFGUID, sFGUID2, set2, string, nArray, set4);
        qkm qkm3 = this.aaa(agq2, sFGUID, sFGUID2, set3, string, nArray, set4);
        int[] nArray2 = qkn.aaa(n2, qkm2.ckfj, qkm3.ckfj);
        int n5 = 0;
        for (n4 = 0; n4 < nArray2.length; ++n4) {
            try {
                if (!nsf.sum().sendVoiceUDPFrameDown(nArray2[n4], sFGUID.getGUID(), byArray, n3, n, n2)) continue;
                ++n5;
                ++this.eqi;
                continue;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        this.aab(sFGUID, qkm2.ckfj, qkm3.ckfj);
        n4 = qkm2.ckfj.length * 1000 + qkm3.ckfj.length;
        Integer n6 = (Integer)this.epz.get(sFGUID);
        if (n6 == null || n6 != n4) {
            nhv.aav(3, "SFVoiceManager", "voice route built speaker=" + String.valueOf(sFGUID) + " listeners=" + qkm2.ckfj.length + " party=" + qkm3.ckfj.length + " (own=" + this.eqa[0] + " reverseOnly=" + this.eqa[1] + " skippedNoChatClient=" + nArray[0] + " skippedMuted=" + nArray[1] + ") to=" + akz.aaa(qkm2.ckfk, qkm2.ckfk.length) + " partyTo=" + akz.aaa(qkm3.ckfk, qkm3.ckfk.length) + " candidates=" + akz.aab(set2));
            this.epz.put(sFGUID, n4);
        }
    }

    private qkm aaa(agq agq2, SFGUID sFGUID, SFGUID sFGUID2, Set set2, String string, int[] nArray, Set set3) {
        SFGUID[] sFGUIDArray3;
        int[] nArray2 = new int[set2.size()];
        SFGUID[] sFGUIDArray2 = new SFGUID[set2.size()];
        int n = 0;
        for (SFGUID[] sFGUIDArray3 : set2) {
            if (sFGUIDArray3.equals(sFGUID2)) continue;
            if (this.aaj((SFGUID)sFGUIDArray3, sFGUID2)) {
                nArray[1] = nArray[1] + 1;
                continue;
            }
            int n2 = agq2.aci((SFGUID)sFGUIDArray3);
            if (n2 == 0) {
                nArray[0] = nArray[0] + 1;
                continue;
            }
            nArray2[n] = n2;
            sFGUIDArray2[n] = sFGUIDArray3;
            ++n;
            if (!set3.add(sFGUIDArray3)) continue;
            this.aaa(sFGUID, (SFGUID)sFGUIDArray3, string);
            this.aak(sFGUID, (SFGUID)sFGUIDArray3);
        }
        Object object = new int[n];
        sFGUIDArray3 = new SFGUID[n];
        System.arraycopy(nArray2, 0, object, 0, n);
        System.arraycopy(sFGUIDArray2, 0, sFGUIDArray3, 0, n);
        return new qkm((int[])object, sFGUIDArray3);
    }

    private void aaa(rsu rsu2) {
        Set set2 = this.ckfi.aaa(rsu2.jik, rsu2.Enabled, rsu2.cqxr);
        for (SFGUID sFGUID : set2) {
            this.afw(sFGUID);
        }
    }

    private SFGUID btz(SFGUID sFGUID) {
        SFGUID sFGUID2 = (SFGUID)this.ckfh.get(sFGUID);
        if (sFGUID2 != null) {
            return sFGUID2;
        }
        int n = sFGUID.getObjectSpaceGUID();
        int n2 = net.dwk(n);
        if (n2 == 0 || n2 == sFGUID.getNodeID()) {
            return sFGUID;
        }
        SFGUID sFGUID3 = new SFGUID(n2, n, sFGUID.getObjectGUID());
        this.ckex.put(sFGUID3, sFGUID);
        this.ckfh.put(sFGUID, sFGUID3);
        return sFGUID3;
    }

    private SFGUID bua(SFGUID sFGUID) {
        SFGUID sFGUID2 = (SFGUID)this.ckfh.get(sFGUID);
        return sFGUID2 != null ? sFGUID2 : sFGUID;
    }

    private void bub(SFGUID sFGUID) {
        SFGUID sFGUID2 = (SFGUID)this.ckfh.remove(sFGUID);
        if (sFGUID2 != null) {
            this.ckex.remove(sFGUID2);
        }
    }

    private SFGUID buc(SFGUID sFGUID) {
        SFGUID sFGUID2 = (SFGUID)this.ckex.get(sFGUID);
        return sFGUID2 != null ? sFGUID2 : sFGUID;
    }

    private void aab(SFGUID sFGUID, int[] nArray, int[] nArray2) {
        if (sFGUID == null) {
            return;
        }
        try {
            nsf.sum().setVoiceRoutingWithParty(sFGUID.getGUID(), nArray, nArray2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public void afw(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        sFGUID = this.buc(sFGUID);
        this.epx.remove(sFGUID);
        try {
            nsf.sum().clearVoiceRouting(sFGUID.getGUID());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private void aaa(hff hff2) {
        Set set2;
        ++this.eqf;
        SFGUID sFGUID = hff2.aej();
        if (sFGUID == null) {
            return;
        }
        if (hff2.akmo == null || hff2.akmo.length == 0) {
            return;
        }
        agq agq2 = this.bhx();
        if (agq2 == null) {
            nhv.aav(5, "SFVoiceManager", "handleVoiceFrameRequestMessage() chat manager not available; dropping frame from " + String.valueOf(sFGUID));
            return;
        }
        SFGUID sFGUID2 = agq2.aff(sFGUID.getNodeID());
        if (sFGUID2 == null) {
            return;
        }
        if (this.afv(sFGUID2)) {
            return;
        }
        int n = hff2.jeu & 0xFF;
        Set set3 = ner.rzl();
        if ((n & 8) == 0 && (set2 = agq2.aaa(sFGUID2, (int[])null)) != null) {
            set3.addAll(set2);
        }
        if ((n & 4) != 0) {
            set3.addAll(this.ckfi.bud(sFGUID2));
        }
        if (set3.isEmpty()) {
            return;
        }
        int n2 = 0;
        for (SFGUID sFGUID3 : set3) {
            if (sFGUID3.equals(sFGUID2) || this.aaj(sFGUID3, sFGUID2)) continue;
            this.aaa(sFGUID2, sFGUID3, hff2);
            ++n2;
            ++this.eqg;
        }
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, hff hff2) {
        hfe hfe2 = (hfe)this.MessageDelegator.aap(33794, this.getGUID(), sFGUID2);
        hfe2.akmn = sFGUID;
        hfe2.era = this.afx(sFGUID);
        hfe2.akmo = hff2.akmo;
        hfe2.Sequence = hff2.Sequence;
        hfe2.jeu = hff2.jeu;
        this.MessageDelegator.abc(hfe2);
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, String string) {
        if (string == null || string.length() == 0) {
            return;
        }
        try {
            hfe hfe2 = (hfe)this.MessageDelegator.aap(33794, this.getGUID(), sFGUID2);
            hfe2.akmn = sFGUID;
            hfe2.era = string;
            hfe2.akmo = null;
            hfe2.Sequence = 0;
            hfe2.jeu = 0;
            this.MessageDelegator.abc(hfe2);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private void aak(SFGUID sFGUID, SFGUID sFGUID2) {
        if (sFGUID == null || sFGUID2 == null) {
            return;
        }
        Map map2 = (Map)this.epx.get(sFGUID);
        if (map2 == null) {
            map2 = ner.rzk();
            this.epx.put(sFGUID, map2);
        }
        map2.put(sFGUID2, System.currentTimeMillis());
    }

    private void bhz() {
        if (this.epx.isEmpty()) {
            return;
        }
        long l = System.currentTimeMillis();
        long l2 = l - 5000L;
        block0: for (Map.Entry entry : this.epx.entrySet()) {
            Map map2 = (Map)entry.getValue();
            if (map2 == null || map2.isEmpty()) continue;
            SFGUID sFGUID = (SFGUID)entry.getKey();
            String string = null;
            for (Map.Entry entry2 : map2.entrySet()) {
                if ((Long)entry2.getValue() > l2) continue;
                if (string == null && ((string = this.afx(this.bua(sFGUID))) == null || string.length() == 0)) continue block0;
                this.aaa(sFGUID, (SFGUID)entry2.getKey(), string);
                entry2.setValue(l);
            }
        }
    }

    private void bia() {
        if (this.epy.isEmpty()) {
            return;
        }
        long l = System.currentTimeMillis();
        long l2 = l - 3000L;
        long l3 = l - 60000L;
        Iterator iterator = this.epy.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            long l4 = (Long)entry.getValue();
            if (l4 < l3) {
                iterator.remove();
                this.epz.remove(entry.getKey());
                this.bub((SFGUID)entry.getKey());
                continue;
            }
            if (l4 > l2) continue;
            entry.setValue(l);
            try {
                nsf.sum().clearVoiceRouting(((SFGUID)entry.getKey()).getGUID());
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            this.epx.remove(entry.getKey());
        }
    }

    private static String aaa(SFGUID[] sFGUIDArray, int n) {
        if (n <= 0) {
            return "[]";
        }
        StringBuilder stringBuilder = new StringBuilder(n * 16);
        stringBuilder.append('[');
        int n2 = n < 32 ? n : 32;
        for (int i = 0; i < n2; ++i) {
            if (i > 0) {
                stringBuilder.append(',');
            }
            stringBuilder.append(sFGUIDArray[i]);
        }
        if (n > 32) {
            stringBuilder.append(",...+").append(n - 32);
        }
        stringBuilder.append(']');
        return stringBuilder.toString();
    }

    private static String aab(Set set2) {
        if (set2 == null || set2.isEmpty()) {
            return "[]";
        }
        StringBuilder stringBuilder = new StringBuilder(set2.size() * 16);
        stringBuilder.append('[');
        int n = 0;
        for (SFGUID sFGUID : set2) {
            if (n >= 32) {
                stringBuilder.append(",...+").append(set2.size() - 32);
                break;
            }
            if (n > 0) {
                stringBuilder.append(',');
            }
            stringBuilder.append(sFGUID);
            ++n;
        }
        stringBuilder.append(']');
        return stringBuilder.toString();
    }

    private String afx(SFGUID sFGUID) {
        agq agq2 = this.bhx();
        if (agq2 == null) {
            return null;
        }
        return agq2.acj(sFGUID);
    }

    private boolean aaa(agq agq2, SFGUID sFGUID, SFGUID sFGUID2, int n, int n2, byte[] byArray, int n3) {
        int n4 = agq2.aci(sFGUID2);
        if (n4 == 0) {
            return false;
        }
        try {
            return nsf.sum().sendVoiceUDPFrameDown(n4, sFGUID.getGUID(), byArray, n3, n, n2);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public void afy(SFGUID sFGUID) {
        SFGUID sFGUID2 = (SFGUID)this.ckex.get(sFGUID);
        if (sFGUID2 != null) {
            this.bub(sFGUID2);
            this.afw(sFGUID2);
            this.epw.remove(sFGUID2);
            this.epy.remove(sFGUID2);
            this.epz.remove(sFGUID2);
        }
        this.epw.remove(sFGUID);
        this.epy.remove(sFGUID);
        this.epz.remove(sFGUID);
        this.afw(sFGUID);
        Iterator iterator = this.epx.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            Map map2 = (Map)entry.getValue();
            if (map2 == null) {
                iterator.remove();
                continue;
            }
            map2.remove(sFGUID);
            if (!map2.isEmpty()) continue;
            iterator.remove();
        }
    }
}

