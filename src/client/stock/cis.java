// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage$OPERATION;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;

public class cis
extends cgf
implements cgj {
    private static final nkh pjw = new nkh(16, 16, "gui/targeticons/take.dds");
    private Map pjx = ner.rzk();
    private Map pjy = ner.rzk();
    private Map pjz = ner.rzk();
    private Map pka = ner.rzk();
    private Map pkb = ner.rzk();
    private Map pkc = ner.rzk();
    private Map pkd = ner.rzk();
    private Map pke = ner.rzk();
    public static final double cnmi = 90.0;
    private static rkr cnmj = null;
    private static volatile boolean cnmk = false;
    private static int cnml = -1;
    private final Map cnmm = ner.rzk();
    private double chug = 0.0;
    private int cnlt = -1;
    private long pkf = 0L;
    private String cguu = null;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11099: {
                gwk gwk2 = (gwk)sFMessageBase;
                int n = gwk2.ajwp;
                switch (n) {
                    case 0: {
                        this.aac(gwk2);
                        break;
                    }
                    case 1: {
                        this.aad(gwk2);
                    }
                }
                break;
            }
            case 11117: {
                gwi gwi2 = (gwi)sFMessageBase;
                int n = gwi2.ajwp;
                switch (n) {
                    case 0: {
                        this.aac(gwi2);
                        break;
                    }
                    case 1: {
                        this.aad(gwi2);
                    }
                }
                break;
            }
            case 11118: {
                gxa gxa2 = (gxa)sFMessageBase;
                int n = gxa2.ajwp;
                switch (n) {
                    case 0: {
                        this.aac(gxa2);
                        break;
                    }
                    case 1: {
                        this.aad(gxa2);
                    }
                }
                break;
            }
            case 11119: {
                gwz gwz2 = (gwz)sFMessageBase;
                switch (gwz2.ajwp) {
                    case 0: {
                        if (!cis.aac(gwz2.ResourceType, gwz2.eae())) {
                            if (gwz2.ResourceType != cis.wwt()) break;
                            this.bvi(gwz2.pjv);
                            break;
                        }
                        if (gwz2.ResourceType == cis.wwt()) {
                            this.cnmm.put(gwz2.pjv, this.chug);
                        }
                        this.aac(gwz2);
                        break;
                    }
                    case 1: {
                        this.aad(gwz2);
                    }
                }
                break;
            }
        }
    }

    private void aac(gwz gwz2) {
        if (gwz2.pjv == null || gwz2.DisplayName == null || gwz2.Position == null) {
            return;
        }
        if (this.pkd.containsKey(gwz2.pjv)) {
            cir cir2 = gwz2.dnm != null && !gwz2.dnm.isEmpty() ? new cir(gwz2.pjv, gwz2.Position, gwz2.ResourceType, gwz2.DisplayName, gwz2.dnm) : (gwz2.eaf() ? new cir(gwz2.pjv, gwz2.Position, gwz2.ResourceType, gwz2.DisplayName, gwz2.eae()) : new cir(gwz2.pjv, gwz2.Position, gwz2.ResourceType, gwz2.DisplayName));
            this.pkd.put(gwz2.pjv, cir2);
            this.aab(cir2);
            return;
        }
        if (gwz2.dnm != null && !gwz2.dnm.isEmpty()) {
            this.pke.put(gwz2.pjv, new cir(gwz2.pjv, gwz2.Position, gwz2.ResourceType, gwz2.DisplayName, gwz2.dnm));
        } else if (gwz2.eaf()) {
            this.pke.put(gwz2.pjv, new cir(gwz2.pjv, gwz2.Position, gwz2.ResourceType, gwz2.DisplayName, gwz2.eae()));
        } else {
            this.pke.put(gwz2.pjv, new cir(gwz2.pjv, gwz2.Position, gwz2.ResourceType, gwz2.DisplayName));
        }
    }

    private void aad(gwz gwz2) {
        this.bvi(gwz2.pjv);
    }

    private void bvi(SFGUID sFGUID) {
        this.cnmm.remove(sFGUID);
        cir cir2 = (cir)this.pkd.remove(sFGUID);
        if (cir2 != null) {
            this.auf(cir2.fzv());
            return;
        }
        cir2 = (cir)this.pke.remove(sFGUID);
        if (cir2 != null && cir2.fzv() != null) {
            this.MessageDelegator.bel(cir2.fzv());
        }
    }

    public static void aaa(rkr rkr2) {
        cnmj = rkr2;
        cnmk = true;
    }

    public static void wws() {
        cnmj = null;
        cnmk = true;
    }

    public static List aaa(Map map2, rkr rkr2) {
        ArrayList arrayList = ner.rzj();
        for (Map.Entry entry : map2.entrySet()) {
            boolean bl = rkr2 != null && cis.aaa(cis.wwt(), (SFRaceAlliance)((Object)entry.getValue()), rkr2.wwx(), rkr2.wwy(), rkr2.wwz());
            if (bl) continue;
            arrayList.add((SFGUID)entry.getKey());
        }
        return arrayList;
    }

    public static boolean aac(int n, SFRaceAlliance sFRaceAlliance) {
        rkr rkr2 = cnmj;
        if (rkr2 == null) {
            return n != cis.wwt();
        }
        return cis.aaa(n, sFRaceAlliance, rkr2.wwx(), rkr2.wwy(), rkr2.wwz());
    }

    public static void eyy(int n) {
        cnml = n;
    }

    private static int wwt() {
        return cnml >= 0 ? cnml : SFResourceConstants.coof;
    }

    public static boolean aaa(int n, SFRaceAlliance sFRaceAlliance, SFRaceAlliance sFRaceAlliance2, boolean bl, boolean bl2) {
        if (n != cis.wwt()) {
            return true;
        }
        if (sFRaceAlliance == null || sFRaceAlliance == SFRaceAlliance.UNKNOWN) {
            return false;
        }
        if (sFRaceAlliance2 == null || sFRaceAlliance2 == SFRaceAlliance.UNKNOWN) {
            return false;
        }
        if (!bl || bl2) {
            return false;
        }
        return sFRaceAlliance == sFRaceAlliance2;
    }

    public static boolean aap(double d, double d2) {
        return qko.aao(d, d2);
    }

    private void wwu() {
        if (!cnmk) {
            return;
        }
        cnmk = false;
        if (this.cnmm.isEmpty()) {
            return;
        }
        Map map2 = ner.rzk();
        for (SFGUID sFGUID : this.cnmm.keySet()) {
            cir cir2 = (cir)this.pkd.get(sFGUID);
            if (cir2 == null) {
                cir2 = (cir)this.pke.get(sFGUID);
            }
            map2.put(sFGUID, cir2 != null ? cir2.eae() : SFRaceAlliance.UNKNOWN);
        }
        for (SFGUID sFGUID : cis.aaa(map2, cnmj)) {
            this.bvi(sFGUID);
        }
    }

    private static nlg aac(cir cir2) {
        if (cir2.getResourceType() == cis.wwt()) {
            return new nmc("map_marker_capital_invader");
        }
        return new nly(cir2.getDisplayName());
    }

    private void wwv() {
        if (this.cnmm.isEmpty()) {
            return;
        }
        ArrayList arrayList = ner.rzj();
        for (Map.Entry entry : this.cnmm.entrySet()) {
            if (!cis.aap((Double)entry.getValue(), this.chug)) continue;
            arrayList.add((SFGUID)entry.getKey());
        }
        for (Map.Entry entry : arrayList) {
            this.bvi((SFGUID)((Object)entry));
        }
    }

    private void aac(gxa gxa2) {
        if (gxa2.yvw == null || gxa2.DisplayName == null || gxa2.aggx == null) {
            return;
        }
        if (this.pjz.containsKey(gxa2.yvw)) {
            ciu ciu2 = new ciu(gxa2.yvw, gxa2.aggx, gxa2.ResourceType, gxa2.DisplayName, gxa2.akan);
            this.pjz.put(gxa2.yvw, ciu2);
            this.aab(ciu2);
            return;
        }
        if (this.pka.containsKey(gxa2.yvw)) {
            // empty if block
        }
        this.pka.put(gxa2.yvw, new ciu(gxa2.yvw, gxa2.aggx, gxa2.ResourceType, gxa2.DisplayName, gxa2.akan));
    }

    private void aad(gxa gxa2) {
        ciu ciu2 = (ciu)this.pjz.remove(gxa2.yvw);
        if (ciu2 != null) {
            this.auf(ciu2.fzv());
            return;
        }
        ciu2 = (ciu)this.pka.remove(gxa2.yvw);
        if (ciu2 != null && ciu2.fzv() != null) {
            this.MessageDelegator.bel(ciu2.fzv());
        }
    }

    private void aac(gwi gwi2) {
        if (gwi2.pjv == null || gwi2.DisplayName == null || gwi2.Position == null || gwi2.ResourceType == -1) {
            return;
        }
        if (this.pjx.containsKey(gwi2.pjv)) {
            civ civ2 = new civ(gwi2.pjv, gwi2.Position, gwi2.ResourceType, gwi2.DisplayName, gwi2.dnt, gwi2.dnu, gwi2.dnv, gwi2.pkk);
            this.pjx.put(gwi2.pjv, civ2);
            this.aab(civ2);
            return;
        }
        if (this.pjy.containsKey(gwi2.pjv)) {
            // empty if block
        }
        this.pjy.put(gwi2.pjv, new civ(gwi2.pjv, gwi2.Position, gwi2.ResourceType, gwi2.DisplayName, gwi2.dnt, gwi2.dnu, gwi2.dnv, gwi2.pkk));
    }

    private void aad(gwi gwi2) {
        civ civ2 = (civ)this.pjx.remove(gwi2.pjv);
        if (civ2 != null) {
            this.auf(civ2.fzv());
            return;
        }
        civ2 = (civ)this.pjy.remove(gwi2.pjv);
        if (civ2 != null && civ2.fzv() != null) {
            this.MessageDelegator.bel(civ2.fzv());
        }
    }

    private void aac(gwk gwk2) {
        if (gwk2.pjv != null && gwk2.DisplayName != null && gwk2.Position != null && gwk2.ResourceType != -1 && gwk2.Duration >= 0.0 && gwk2.dnr >= 0.0) {
            if (this.pkb.containsKey(gwk2.pjv)) {
                ciw ciw2 = (ciw)this.pkb.get(gwk2.pjv);
                ciw2 = new ciw(gwk2.pjv, gwk2.Position, gwk2.ResourceType, gwk2.DisplayName, gwk2.dno, gwk2.dnp, gwk2.dnq, gwk2.qzf, gwk2.Duration, gwk2.dnr, this.MessageDelegator.fcs().TotalTime);
                this.pkb.put(gwk2.pjv, ciw2);
                this.aab(ciw2);
                return;
            }
            if (this.pkc.containsKey(gwk2.pjv)) {
                this.pkc.put(gwk2.pjv, new ciw(gwk2.pjv, gwk2.Position, gwk2.ResourceType, gwk2.DisplayName, gwk2.dno, gwk2.dnp, gwk2.dnq, gwk2.qzf, gwk2.Duration, gwk2.dnr, this.MessageDelegator.fcs().TotalTime));
                return;
            }
            this.pkc.put(gwk2.pjv, new ciw(gwk2.pjv, gwk2.Position, gwk2.ResourceType, gwk2.DisplayName, gwk2.dno, gwk2.dnp, gwk2.dnq, gwk2.qzf, gwk2.Duration, gwk2.dnr, this.MessageDelegator.fcs().TotalTime));
        } else {
            nhv.aav(5, "SFMapMarkerTimerClientManager", "addTimerMarkerInWaitList() Invalid marker provided");
        }
    }

    private void aad(gwk gwk2) {
        String string = gwk2.DisplayName;
        ciw ciw2 = (ciw)this.pkb.remove(gwk2.pjv);
        if (ciw2 != null) {
            this.auf(ciw2.fzv());
            return;
        }
        ciw2 = (ciw)this.pkc.remove(gwk2.pjv);
        if (ciw2 != null) {
            return;
        }
        nhv.aav(5, "SFMapMarkerTimerClientManager", "removeTimerMarker() There Is No Marker With Name " + string);
    }

    private void aaa(ciu ciu2) {
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.CREATE;
        sFGuiMarkerRequestMessage.lkt = ciu2.fzv();
        sFGuiMarkerRequestMessage.ahxs = new nly(ciu2.getDisplayName());
        sFGuiMarkerRequestMessage.Texture = pjw;
        sFGuiMarkerRequestMessage.ResourceType = ciu2.getResourceType();
        sFGuiMarkerRequestMessage.ahxt = ciu2.getPosition();
        sFGuiMarkerRequestMessage.Rotation = 0.0f;
        sFGuiMarkerRequestMessage.qsc = new SFVector2(1.0f, 1.0f);
        sFGuiMarkerRequestMessage.dns = ciu2.fzy();
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
        this.pjz.put(ciu2.fzv(), ciu2);
    }

    private void aaa(civ civ2) {
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.CREATE;
        sFGuiMarkerRequestMessage.lkt = civ2.fzv();
        sFGuiMarkerRequestMessage.ahxs = new nly(civ2.getDisplayName());
        sFGuiMarkerRequestMessage.Texture = pjw;
        sFGuiMarkerRequestMessage.ResourceType = civ2.getResourceType();
        sFGuiMarkerRequestMessage.ahxt = civ2.getPosition();
        sFGuiMarkerRequestMessage.Rotation = 0.0f;
        sFGuiMarkerRequestMessage.qsc = new SFVector2(1.0f, 1.0f);
        sFGuiMarkerRequestMessage.ahxu = civ2.gaa();
        sFGuiMarkerRequestMessage.afnv = civ2.gab();
        sFGuiMarkerRequestMessage.dnv = civ2.gac();
        sFGuiMarkerRequestMessage.pkk = civ2.gad();
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
        this.pjx.put(civ2.fzv(), civ2);
    }

    private void aaa(ciw ciw2) {
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.CREATE;
        sFGuiMarkerRequestMessage.lkt = ciw2.fzv();
        sFGuiMarkerRequestMessage.ahxs = new nly(ciw2.gah());
        sFGuiMarkerRequestMessage.ahxv = ciw2.gaj();
        sFGuiMarkerRequestMessage.ahxw = ciw2.aed(this.MessageDelegator.fcs().TotalTime);
        sFGuiMarkerRequestMessage.Texture = pjw;
        sFGuiMarkerRequestMessage.ResourceType = ciw2.getResourceType();
        sFGuiMarkerRequestMessage.ahxt = ciw2.getPosition();
        sFGuiMarkerRequestMessage.Rotation = 0.0f;
        sFGuiMarkerRequestMessage.qsc = new SFVector2(1.0f, 1.0f);
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
        this.pkb.put(ciw2.fzv(), ciw2);
    }

    private void aaa(cir cir2) {
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.CREATE;
        sFGuiMarkerRequestMessage.lkt = cir2.fzv();
        sFGuiMarkerRequestMessage.ahxs = cis.aac(cir2);
        sFGuiMarkerRequestMessage.Texture = pjw;
        sFGuiMarkerRequestMessage.ResourceType = cir2.getResourceType();
        sFGuiMarkerRequestMessage.ahxt = cir2.getPosition();
        sFGuiMarkerRequestMessage.Rotation = 0.0f;
        sFGuiMarkerRequestMessage.qsc = new SFVector2(1.0f, 1.0f);
        if (cir2.fzw() != null) {
            sFGuiMarkerRequestMessage.dnm = cir2.fzw();
        } else if (cir2.eaf() && cir2.getResourceType() != cis.wwt()) {
            sFGuiMarkerRequestMessage.afsf = cir2.eae().ordinal();
        }
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
        this.pkd.put(cir2.fzv(), cir2);
    }

    private void www() {
        Iterator iterator = this.pjx.values().iterator();
        while (iterator.hasNext()) {
            if (!rep.alh(((civ)iterator.next()).getPosition())) continue;
            iterator.remove();
        }
        iterator = this.pjy.values().iterator();
        while (iterator.hasNext()) {
            if (!rep.alh(((civ)iterator.next()).getPosition())) continue;
            iterator.remove();
        }
        iterator = this.pkd.values().iterator();
        while (iterator.hasNext()) {
            if (!rep.alh(((cir)iterator.next()).getPosition())) continue;
            iterator.remove();
        }
        iterator = this.pke.values().iterator();
        while (iterator.hasNext()) {
            if (!rep.alh(((cir)iterator.next()).getPosition())) continue;
            iterator.remove();
        }
        iterator = this.pjz.values().iterator();
        while (iterator.hasNext()) {
            if (!rep.alh(((ciu)iterator.next()).getPosition())) continue;
            iterator.remove();
        }
        iterator = this.pka.values().iterator();
        while (iterator.hasNext()) {
            if (!rep.alh(((ciu)iterator.next()).getPosition())) continue;
            iterator.remove();
        }
    }

    private void fxs() {
        this.www();
        if (!this.pkb.isEmpty()) {
            for (Object object : this.pkb.values()) {
                this.aaa((ciw)object);
            }
        }
        if (!this.pjx.isEmpty()) {
            for (Object object : this.pjx.values()) {
                this.aaa((civ)object);
            }
        }
        if (!this.pjz.isEmpty()) {
            for (Object object : this.pjz.values()) {
                this.aaa((ciu)object);
            }
        }
        if (!this.pkd.isEmpty()) {
            for (Object object : this.pkd.values()) {
                this.aaa((cir)object);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.pkf == (long)sFGameTime.TotalTime) {
            return;
        }
        this.pkf = (long)sFGameTime.TotalTime;
        this.chug = sFGameTime.TotalTime;
        this.wwv();
        this.wwu();
        if (!this.pkc.isEmpty()) {
            for (Object object : this.pkc.values()) {
                if (((ciw)object).gan()) continue;
                ((ciw)object).aax(sFGameTime.TotalTime);
            }
        }
        if (!this.pkb.isEmpty()) {
            for (Object object : this.pkb.values()) {
                if (((ciw)object).gan()) continue;
                ((ciw)object).aax(sFGameTime.TotalTime);
            }
        }
        if (!SFDarkfallConfig.bpii) {
            return;
        }
        if (this.cnlt != SFDarkfallConfig.cxid) {
            this.fxs();
            this.cnlt = SFDarkfallConfig.cxid;
        }
        if (!this.pka.isEmpty()) {
            for (Object object : this.pka.values()) {
                this.aaa((ciu)object);
            }
            this.pka.clear();
        }
        if (!this.pjz.isEmpty()) {
            for (Object object : this.pjz.values()) {
                if (!((ciu)object).fzz()) continue;
                this.aab((ciu)object);
            }
        }
        if (!this.pjy.isEmpty()) {
            for (Object object : this.pjy.values()) {
                this.aaa((civ)object);
            }
            this.pjy.clear();
        }
        if (!this.pjx.isEmpty()) {
            for (Object object : this.pjx.values()) {
                if (!((civ)object).fzz()) continue;
                this.aab((civ)object);
            }
        }
        if (!this.pke.isEmpty()) {
            for (Object object : this.pke.values()) {
                this.aaa((cir)object);
            }
            this.pke.clear();
        }
        if (!this.pkc.isEmpty()) {
            for (Object object : this.pkc.values()) {
                this.aaa((ciw)object);
            }
            this.pkc.clear();
        }
        if (!this.pkb.isEmpty()) {
            this.vei();
        }
        if (!this.pkb.isEmpty()) {
            for (Object object : this.pkb.values()) {
                boolean bl = ((ciw)object).gan();
                boolean bl2 = ((ciw)object).gao();
                boolean bl3 = ((ciw)object).gaq();
                if (!bl3) continue;
                if (!bl || bl2) {
                    this.aab((ciw)object);
                }
                if (!bl || !bl2) continue;
                ((ciw)object).alx(false);
            }
        }
    }

    private void aab(cir cir2) {
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.MODIFY;
        sFGuiMarkerRequestMessage.lkt = cir2.fzv();
        sFGuiMarkerRequestMessage.ahxs = cis.aac(cir2);
        sFGuiMarkerRequestMessage.Texture = pjw;
        sFGuiMarkerRequestMessage.ResourceType = cir2.getResourceType();
        sFGuiMarkerRequestMessage.ahxt = cir2.getPosition();
        sFGuiMarkerRequestMessage.Rotation = 0.0f;
        sFGuiMarkerRequestMessage.qsc = new SFVector2(1.0f, 1.0f);
        if (cir2.fzw() != null) {
            sFGuiMarkerRequestMessage.dnm = cir2.fzw();
        } else if (cir2.eaf() && cir2.getResourceType() != cis.wwt()) {
            sFGuiMarkerRequestMessage.afsf = cir2.eae().ordinal();
        }
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
    }

    private void aab(ciu ciu2) {
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.MODIFY;
        sFGuiMarkerRequestMessage.lkt = ciu2.fzv();
        sFGuiMarkerRequestMessage.ahxs = new nly(ciu2.getDisplayName());
        sFGuiMarkerRequestMessage.Texture = pjw;
        sFGuiMarkerRequestMessage.ResourceType = ciu2.getResourceType();
        sFGuiMarkerRequestMessage.ahxt = ciu2.getPosition();
        sFGuiMarkerRequestMessage.Rotation = 0.0f;
        sFGuiMarkerRequestMessage.qsc = new SFVector2(1.0f, 1.0f);
        sFGuiMarkerRequestMessage.dns = ciu2.fzy();
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
    }

    private void aab(civ civ2) {
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.MODIFY;
        sFGuiMarkerRequestMessage.lkt = civ2.fzv();
        sFGuiMarkerRequestMessage.ahxs = new nly(civ2.getDisplayName());
        sFGuiMarkerRequestMessage.Texture = pjw;
        sFGuiMarkerRequestMessage.ResourceType = civ2.getResourceType();
        sFGuiMarkerRequestMessage.ahxt = civ2.getPosition();
        sFGuiMarkerRequestMessage.Rotation = 0.0f;
        sFGuiMarkerRequestMessage.qsc = new SFVector2(1.0f, 1.0f);
        sFGuiMarkerRequestMessage.ahxu = civ2.gaa();
        sFGuiMarkerRequestMessage.afnv = civ2.gab();
        sFGuiMarkerRequestMessage.dnv = civ2.gac();
        sFGuiMarkerRequestMessage.pkk = civ2.gad();
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
    }

    private void vei() {
        String string = SFClientStateInfo.kaj().awc();
        if (string == null ? this.cguu == null : string.equals(this.cguu)) {
            return;
        }
        this.cguu = string;
        for (ciw ciw2 : this.pkb.values()) {
            if (ciw2.upl() < 0) continue;
            this.aab(ciw2);
        }
    }

    private void aab(ciw ciw2) {
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.MODIFY;
        sFGuiMarkerRequestMessage.lkt = ciw2.fzv();
        sFGuiMarkerRequestMessage.ahxs = new nly(ciw2.gah());
        sFGuiMarkerRequestMessage.ahxv = ciw2.gaj();
        sFGuiMarkerRequestMessage.ahxw = ciw2.aed(this.MessageDelegator.fcs().TotalTime);
        sFGuiMarkerRequestMessage.Texture = pjw;
        sFGuiMarkerRequestMessage.ResourceType = ciw2.getResourceType();
        sFGuiMarkerRequestMessage.ahxt = ciw2.getPosition();
        sFGuiMarkerRequestMessage.Rotation = 0.0f;
        sFGuiMarkerRequestMessage.qsc = new SFVector2(1.0f, 1.0f);
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
    }

    private void fzx() {
        for (Object object : this.pkc.values()) {
            if (((ciw)object).fzv() == null) continue;
            this.MessageDelegator.bel(((ciw)object).fzv());
        }
        this.pkc.clear();
        for (Object object : this.pkb.values()) {
            if (((ciw)object).fzv() == null) continue;
            this.auf(((ciw)object).fzv());
        }
        this.pkb.clear();
        for (Object object : this.pjy.values()) {
            if (((civ)object).fzv() == null) continue;
            this.MessageDelegator.bel(((civ)object).fzv());
        }
        this.pjy.clear();
        for (Object object : this.pjx.values()) {
            if (((civ)object).fzv() == null) continue;
            this.auf(((civ)object).fzv());
        }
        this.pjx.clear();
        for (Object object : this.pka.values()) {
            if (((ciu)object).fzv() == null) continue;
            this.MessageDelegator.bel(((ciu)object).fzv());
        }
        this.pka.clear();
        for (Object object : this.pjz.values()) {
            if (((ciu)object).fzv() == null) continue;
            this.auf(((ciu)object).fzv());
        }
        this.pjz.clear();
        for (Object object : this.pke.values()) {
            if (((cir)object).fzv() == null) continue;
            this.MessageDelegator.bel(((cir)object).fzv());
        }
        this.pke.clear();
        for (Object object : this.pkd.values()) {
            if (((cir)object).fzv() == null) continue;
            this.auf(((cir)object).fzv());
        }
        this.pkd.clear();
    }

    private void auf(SFGUID sFGUID) {
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.DELETE;
        sFGuiMarkerRequestMessage.lkt = sFGUID;
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
        this.MessageDelegator.bel(sFGUID);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.fzx();
    }
}

