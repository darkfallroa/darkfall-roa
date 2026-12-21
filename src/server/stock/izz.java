// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class izz
extends esw
implements lct {
    private final double jrY = 10.0;
    private final Map jrZ = kvs.cgz();
    private final Map jsa = kvs.cgz();
    private final Map jsb = kvs.cgz();
    private int jV = 1;
    private final Map iyb = hsj.bwD();
    private final dux ResourceTree = hsj.bvJ();
    private bon hRn = null;
    private ger jsc = null;
    protected List jfR = kvs.cgy();
    private int jsd = 0;

    @Override
    public void initialize() {
        super.initialize();
        this.hRn = new bon(this);
        this.hRn.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.hRn);
        this.jsc = new ger(this);
        this.jsc.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.jsc);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 6152: {
                this.a((azk)sFMessageBase);
                break;
            }
            case 7982: {
                this.e((dmz)sFMessageBase);
                break;
            }
            case 6164: {
                this.a((hac)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(azk azk2) {
        double d2;
        double d3;
        joi joi2 = (joi)this.MessageDelegator.a(6153, this.GUID, azk2.cC());
        this.MessageDelegator.a(azk2, joi2);
        joi2.ctM = null;
        if (azk2.ano <= 0) {
            this.MessageDelegator.w(joi2);
            return;
        }
        if (azk2.SourceObjectGUID == null) {
            this.MessageDelegator.w(joi2);
            return;
        }
        if (azk2.brr == null) {
            this.MessageDelegator.w(joi2);
            return;
        }
        if (azk2.brs <= 0) {
            this.MessageDelegator.w(joi2);
            return;
        }
        if (!this.ResourceTree.isDescendant(azk2.brs, lft.lad)) {
            this.MessageDelegator.w(joi2);
            return;
        }
        if (!this.iyb.containsKey(azk2.brs)) {
            this.MessageDelegator.w(joi2);
            return;
        }
        boolean bl2 = lft.Jj(azk2.brs);
        if (this.jrZ.containsKey(azk2.brr) && (d3 = ((Double)this.jrZ.get(azk2.brr)).doubleValue()) > (d2 = this.MessageDelegator.yx().TotalTime)) {
            this.MessageDelegator.w(joi2);
            hbe hbe2 = this.ED(azk2.brs);
            this.a(azk2.ano, SFChatConstants$ChatNotificationType.NOTIFICATION_CHEST_IS_EMPTY, hbe2);
            return;
        }
        int n2 = -1;
        if (bl2) {
            n2 = lft.Jt(azk2.brs);
            if (n2 <= 0) {
                this.MessageDelegator.w(joi2);
                return;
            }
        } else {
            joi2.ctM = this.ResourceTree.isDescendant(azk2.brs, lft.lae) ? (this.hRn.dB(azk2.brr) ? this.EB(azk2.brs) : null) : (this.ResourceTree.isDescendant(azk2.brs, lft.laf) ? (this.jsc.hO(azk2.brr) ? this.EC(azk2.brs) : null) : this.I(azk2.brr, azk2.brs));
            this.MessageDelegator.w(joi2);
            if (joi2.ctM == null) {
                hbe hbe3 = this.ED(azk2.brs);
                this.a(azk2.ano, SFChatConstants$ChatNotificationType.NOTIFICATION_CHEST_IS_EMPTY, hbe3);
            } else {
                hbe hbe4 = this.ED(azk2.brs);
                this.a(azk2.ano, SFChatConstants$ChatNotificationType.NOTIFICATION_CHEST_CHEST_WAS_OPENED, hbe4);
            }
            this.a(azk2.ano, joi2.ctM);
            return;
        }
        assert (n2 > 0);
        int n3 = this.jV++;
        this.jsa.put(n3, new jip[]{azk2, joi2});
        d2 = this.MessageDelegator.yx().TotalTime + 10.0;
        this.jsb.put(n3, d2);
        jsu jsu2 = (jsu)this.MessageDelegator.a(6163, this.GUID, azk2.SourceObjectGUID);
        jsu2.bu = n3;
        jsu2.jPN = d2;
        this.MessageDelegator.w(jsu2);
    }

    private void a(hac hac2) {
        Double d2 = (Double)this.jsb.remove(hac2.bu);
        jip[] jipArray = (jip[])this.jsa.get(hac2.bu);
        if (jipArray == null) {
            return;
        }
        if (d2 == null) {
            return;
        }
        azk azk2 = (azk)jipArray[0];
        joi joi2 = (joi)jipArray[1];
        if (!hac2.cC().equals(azk2.SourceObjectGUID)) {
            return;
        }
        this.MessageDelegator.w(joi2);
        this.jsa.remove(hac2.bu);
    }

    private void i(Integer n2) {
        jip[] jipArray = (jip[])this.jsa.get(n2);
        azk azk2 = (azk)jipArray[0];
        joi joi2 = (joi)jipArray[1];
        joi2.ctM = null;
        if (!this.jrZ.containsKey(azk2.brr) || (Double)this.jrZ.get(azk2.brr) <= this.MessageDelegator.yx().TotalTime) {
            joi2.ctM = this.I(azk2.brr, azk2.brs);
        }
        if (joi2.ctM == null) {
            this.MessageDelegator.w(joi2);
            hbe hbe2 = this.ED(azk2.brs);
            this.a(azk2.ano, SFChatConstants$ChatNotificationType.NOTIFICATION_CHEST_IS_EMPTY, hbe2);
            this.jsa.remove(n2);
            return;
        }
        kja kja2 = (kja)this.MessageDelegator.a(7981, this.GUID, azk2.SourceObjectGUID);
        kja2.bu = n2;
        kja2.ResourceType = lft.Jt(azk2.brs);
        kja2.jW = 1;
        this.MessageDelegator.w(kja2);
    }

    private void e(dmz dmz2) {
        jip[] jipArray = (jip[])this.jsa.remove(dmz2.bu);
        if (jipArray == null) {
            return;
        }
        azk azk2 = (azk)jipArray[0];
        joi joi2 = (joi)jipArray[1];
        if (dmz2.ewz) {
            hbe hbe2 = this.ED(azk2.brs);
            this.a(azk2.ano, SFChatConstants$ChatNotificationType.NOTIFICATION_CHEST_CHEST_WAS_OPENED, hbe2);
            this.a(azk2.ano, joi2.ctM);
        } else {
            dkh.c(5, "SFChestManager", "handleResourceRemoveResponse() Key was not removed from " + dmz2.cC());
            hbe hbe3 = lft.Jo(dmz2.ResourceType);
            if (hbe3 == null) {
                hbe3 = new fsj("Unknown");
            }
            hbe hbe4 = this.ED(azk2.brs);
            this.a(azk2.ano, SFChatConstants$ChatNotificationType.NOTIFICATION_CHEST_KEY_NOT_FOUND, hbe3, hbe4);
            this.jrZ.remove(azk2.brr);
            joi2.ctM = null;
        }
        this.MessageDelegator.w(joi2);
    }

    private ft[] EB(int n2) {
        assert (n2 > 0);
        grv grv2 = (grv)this.iyb.get(n2);
        if (grv2 == null) {
            return null;
        }
        ft[] ftArray = aph.a(grv2);
        if (ftArray != null && ftArray.length == 0) {
            return null;
        }
        return ftArray;
    }

    private ft[] EC(int n2) {
        assert (n2 > 0);
        grv grv2 = (grv)this.iyb.get(n2);
        if (grv2 == null) {
            return null;
        }
        ft[] ftArray = aph.a(grv2);
        if (ftArray != null && ftArray.length == 0) {
            return null;
        }
        return ftArray;
    }

    private ft[] I(SFGUID sFGUID, int n2) {
        double d2;
        assert (sFGUID != null);
        assert (n2 > 0);
        grv grv2 = (grv)this.iyb.get(n2);
        if (grv2 == null) {
            return null;
        }
        double d3 = lbh.ckg().nextFloat();
        double d4 = d2 = d3 * (grv2.hCn - grv2.hCo) + grv2.hCo;
        this.jrZ.put(sFGUID, d2 += this.MessageDelegator.yx().TotalTime);
        ft[] ftArray = aph.a(grv2);
        if (ftArray != null && ftArray.length == 0) {
            return null;
        }
        return ftArray;
    }

    private hbe ED(int n2) {
        hbe hbe2 = lft.Jo(n2);
        if (hbe2 == null) {
            hbe2 = new fsj("Unknown");
        }
        return hbe2;
    }

    private void a(int n2, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe ... hbeArray) {
        assert (n2 > 0);
        assert (sFChatConstants$ChatNotificationType != null);
        SFGUID sFGUID = bvd.i(bvd.cXO, n2);
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = hbeArray;
        this.MessageDelegator.w(heu2);
    }

    private void a(int n2, ft[] ftArray) {
        if (ftArray == null) {
            return;
        }
        if (ftArray.length == 0) {
            return;
        }
        for (int i2 = 0; i2 < ftArray.length; ++i2) {
            if (ftArray[i2] == null || !this.EE(ftArray[i2].ResourceType)) continue;
            this.a(n2, SFChatConstants$ChatNotificationType.NOTIFICATION_CHEST_EPIC_ITEM, lft.Jo(ftArray[i2].ResourceType));
        }
    }

    public boolean EE(int n2) {
        if (hsj.bvJ().isDescendant(n2, lft.lfH)) {
            return true;
        }
        if (hsj.bvJ().isDescendant(n2, lft.lfI)) {
            return true;
        }
        if (hsj.bvJ().isDescendant(n2, lft.lfA)) {
            return true;
        }
        return hsj.bvJ().isDescendant(n2, lft.lgp);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        Iterator iterator = this.jsb.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            if (sFGameTime.TotalTime < (Double)entry.getValue()) continue;
            this.i((Integer)entry.getKey());
            iterator.remove();
        }
    }

    private void b(int n2, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        assert (n2 > 0);
        assert (sFChatConstants$ChatNotificationType != null);
        SFGUID sFGUID = bvd.i(bvd.cXO, n2);
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = null;
        this.MessageDelegator.w(heu2);
    }

    public final List bMT() {
        return this.jfR;
    }

    public final void aZ(List list) {
        this.jfR = list;
    }

    public int Ua() {
        if (this.jfR.isEmpty()) {
            return -1;
        }
        int n2 = this.jsd++;
        if (this.jsd >= this.jfR.size()) {
            this.jsd = 0;
        }
        return ((SFNodeInfo)this.jfR.get((int)n2)).NodeID;
    }
}

