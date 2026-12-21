// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$CompositeStateObjectTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cqn
extends cqf
implements cgj {
    private final cqh qth;
    private SFGUID qti;
    private int fxo = 0;
    private ahv qtj = null;
    private final rlk cnro = new rlk();
    private SFGUID cnrp = null;
    private String cnrq = null;
    private SFVector3 cnrr = null;
    private int cnrs = 0;
    private rsx cnrt = null;
    private final rlk cnru = new rlk();
    private TreeMap qsx = ner.rzt();
    private final Map cnrv = new LinkedHashMap();
    private static final int cnrw = 20;
    private SFGUID cnrx = null;
    private boolean cnry = false;
    private int cnrz = 0;
    private int cnsa = 0;
    private String cnsb = "";
    private boolean cnsc = false;
    private double cnsd = 0.0;
    private List qtk = ner.rzj();
    private cql qtl = new cql();
    private int qtm = 1;
    private SFGUID cknd = null;
    private int qtn;
    private boolean fxx;
    private final Map cgvl = ner.rzk();
    private static final double cgvm = 1.0;
    private final Set cgzv = ner.rzl();
    private final Set cnse = new LinkedHashSet();
    private final Map cnsf = new LinkedHashMap();
    private double cnsg = 0.0;
    private boolean cnsh = false;
    private boolean cgvn = true;
    private final rlj cnsi = new rlj();
    private String cgvo;
    private int cgvp;
    private final Map cgvq = ner.rzk();
    private SFGUID cgvr = null;
    private String[] cgvs = new String[0];
    private int[] cgvt = new int[0];
    private SFGUID[] cgvu = new SFGUID[0];
    private boolean[] cgvv = new boolean[0];
    private int[] cgvw = new int[0];
    private SFGUID[] cgvx = new SFGUID[0];
    private final Map cgvy = ner.rzk();
    private static final int cgvz = 1000000;
    private static final int cgwa = 9;
    private static final int cgwb = 1;
    private static final int cgwc = 10;
    private static final String cgwd = "GUID:";
    private static final float cnsj = 3000.0f;
    private static final float cnsk = 6000.0f;
    private static final SFVector3 cnsl = new SFVector3(0.0f, -1.0f, 0.0f);
    private final ArrayDeque cnsm = new ArrayDeque();

    public cqn(cqh cqh2, cqi cqi2, int n, boolean bl) {
        assert (cqi2 != null);
        assert (cqi2.gpk == 0);
        assert (cqi2.ego() != null);
        this.qtn = n;
        this.fxx = bl;
        this.qti = cqi2.ego();
        this.qth = cqh2;
        cqi2.gpk = this.qtm++;
        this.qsx.put(this.qti, cqi2);
        this.qtk.add(this.qti);
    }

    public final SFGUID hdh() {
        return this.qti;
    }

    public void bhg(int n) {
        this.fxo = n;
    }

    public ahv guy() {
        return this.qtj;
    }

    public void aag(ahv ahv2) {
        this.qtj = ahv2;
    }

    @Override
    public void cleanUp() {
        assert (this.qtj != null);
        super.cleanUp();
        Iterator iterator = this.qsx.values().iterator();
        while (iterator.hasNext()) {
            this.aab(((cqi)iterator.next()).ego(), this.qtj);
        }
        this.MessageDelegator.aoi(this.qtl.getGUID());
    }

    @Override
    public void initialize() {
        super.initialize();
        assert (this.qtj != null);
        assert (this.qtj.dmd == 3);
        assert (this.qsx.size() == 1);
        cqi cqi2 = (cqi)this.qsx.get(this.qti);
        SFGUID sFGUID = net.aal(net.bowd, cqi2.dcl, cqi2.aek().getObjectSpaceGUID());
        this.avz(sFGUID);
        this.aaa(cqi2.ego(), this.qtj);
        this.aaa(cqi2, true);
        this.aap(cqi2.gpk, cqi2.ego());
        this.qtl.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.qtl);
        this.qtl.aaa(this.qsx);
        this.qtl.aab(this);
        this.veq();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 17952: {
                this.aaa((gfz)sFMessageBase);
                break;
            }
            case 17933: {
                this.aaa((gff)sFMessageBase);
                break;
            }
            case 17935: {
                this.aaa((ggp)sFMessageBase);
                break;
            }
            case 17925: {
                this.aaa((gft)sFMessageBase);
                break;
            }
            case 17938: {
                this.aac((ggh)sFMessageBase);
                break;
            }
            case 17940: {
                this.aaa((gfx)sFMessageBase);
                break;
            }
            case 17927: {
                this.aaa((ggj)sFMessageBase);
                break;
            }
            case 17945: {
                this.aaa((ggs)sFMessageBase);
                break;
            }
            case 17979: {
                this.aaa((rsx)sFMessageBase);
                break;
            }
            case 17948: {
                this.aaa((gfw)sFMessageBase);
                break;
            }
            case 17954: {
                this.aaa((qpj)sFMessageBase);
                break;
            }
            case 17955: {
                this.aaa((qpk)sFMessageBase);
                break;
            }
            case 17957: {
                this.aab((qpa)sFMessageBase);
                break;
            }
            case 17959: {
                this.aaa((qph)sFMessageBase);
                break;
            }
            case 17969: {
                this.aaa((rsv)sFMessageBase);
                break;
            }
            case 17958: {
                this.aaa((qpg)sFMessageBase);
                break;
            }
            case 20994: {
                this.aab((fet)sFMessageBase);
                break;
            }
            case 2315: {
                this.aaa((euk)sFMessageBase);
                break;
            }
            case 2305: {
                this.aaa((euj)sFMessageBase);
                break;
            }
            case 19733: {
                this.qtl.aaa((gge)sFMessageBase);
                break;
            }
            case 11109: {
                this.aaa((gvy)sFMessageBase);
                break;
            }
            case 17963: {
                this.aaa((qpf)sFMessageBase);
                break;
            }
            case 17965: {
                this.aab((qpm)sFMessageBase);
                break;
            }
            case 17964: {
                this.aaa((qpc)sFMessageBase);
                break;
            }
            case 17962: {
                this.aab((qpd)sFMessageBase);
                break;
            }
            case 17966: {
                this.aaa((rag)sFMessageBase);
                break;
            }
            case 16645: {
                this.abk((feg)sFMessageBase);
                break;
            }
            case 17972: {
                this.aaa((rsn)sFMessageBase);
                break;
            }
            case 17978: {
                this.aab((rst)sFMessageBase);
                break;
            }
            case 17974: {
                this.aab((rss)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void abk(feg feg2) {
        if (feg2.rjq != 95) {
            return;
        }
        for (SFGUID sFGUID : this.qsx.keySet()) {
            if (sFGUID.equals(feg2.aej())) continue;
            feg feg3 = (feg)feg2.clone();
            feg3.bfa(sFGUID);
            this.MessageDelegator.abc(feg3);
        }
    }

    private void guz() {
        if (!this.qsx.isEmpty()) {
            return;
        }
        if (this.cgvr != null) {
            this.btm(true);
        } else if (!this.cgvq.isEmpty()) {
            this.veu();
        }
        if (this.cnsi.isEnabled()) {
            this.cnsi.reset();
            this.wyj();
        }
        this.cnry = false;
        this.wyq();
        for (SFGUID sFGUID : this.cnrv.keySet()) {
            this.aag(sFGUID, 8, null);
        }
        this.cnrv.clear();
        this.qth.aaa(this);
    }

    private void aaa(euk euk2) {
        for (SFGUID sFGUID : this.qsx.keySet()) {
            euk euk3 = (euk)euk2.clone();
            euk3.bfa(sFGUID);
            this.MessageDelegator.abc(euk3);
        }
    }

    private void aaa(euj euj2) {
        for (SFGUID sFGUID : this.qsx.keySet()) {
            euj euj3 = (euj)euj2.clone();
            euj3.bfa(sFGUID);
            this.MessageDelegator.abc(euj3);
        }
    }

    private void aaa(gfx gfx2) {
        int n;
        int n2;
        Object object;
        Cloneable cloneable2;
        SFGUID sFGUID = gfx2.aej();
        ArrayList arrayList = ner.rzj();
        int n3 = 1000;
        int n4 = -1000;
        for (Cloneable cloneable2 : this.qsx.keySet()) {
            object = (cqi)this.qsx.get(cloneable2);
            n2 = ((cqi)object).axu();
            if (!arrayList.contains(n2)) {
                arrayList.add(n2);
            }
            if ((n = ((cqi)object).aqf()) > n4) {
                n4 = n;
            }
            if (n >= n3) continue;
            n3 = n;
        }
        cloneable2 = (gfy)this.MessageDelegator.aap(17941, this.getGUID(), sFGUID);
        ((gfy)cloneable2).crb(this.qsx.size());
        ((gfy)cloneable2).bhu(n4);
        ((gfy)cloneable2).bhv(n3);
        object = new int[arrayList.size()];
        n = arrayList.size();
        for (n2 = 0; n2 < n; ++n2) {
            object[n2] = (Integer)arrayList.get(n2);
        }
        ((gfy)cloneable2).abt((int[])object);
        this.MessageDelegator.abd((SFMessageBase)cloneable2);
        this.veq();
        if (this.cgvo != null) {
            this.ver();
        }
        this.ves();
        this.wyi();
        if (this.cnsi.isEnabled()) {
            this.wyj();
        }
        this.wyd();
        this.wyg();
        this.wyk();
    }

    private void aaa(gfw gfw2) {
        if (gfw2.ahco == null) {
            return;
        }
        cqi cqi2 = (cqi)this.qsx.get(gfw2.aej());
        if (cqi2 == null) {
            return;
        }
        SFGUID sFGUID = net.acu(net.boyy, cqi2.ego().getNodeID());
        fex fex2 = (fex)this.MessageDelegator.aap(20996, this.GUID, sFGUID);
        fex2.afnn = 1;
        fex2.qsr = cqi2.qsr;
        fex2.ahco = gfw2.ahco;
        this.MessageDelegator.abd(fex2);
    }

    private void aaa(gfz gfz2) {
        SFGUID sFGUID = gfz2.aej();
        if (!rlh.adt(sFGUID, this.qti)) {
            this.aaa(gfz2, sFGUID);
            return;
        }
        for (SFGUID sFGUID2 : this.qtk) {
            if (!this.qsx.containsKey(sFGUID2)) continue;
            this.bsp(sFGUID2);
            cqi cqi2 = (cqi)this.qsx.remove(sFGUID2);
            this.cnsi.bvs(sFGUID2);
            this.cnro.bvv(sFGUID2);
            this.aab(cqi2.ego(), this.qtj);
            this.aaa(cqi2, false);
            SFGUID sFGUID3 = net.aal(this.GUID, cqi2.dcl, cqi2.aek().getObjectSpaceGUID());
            this.avy(sFGUID3);
            SFGUID sFGUID4 = net.acu(net.boyy, cqi2.ego().getNodeID());
            this.abw(sFGUID4, cqi2.qsr);
            ggi ggi2 = (ggi)this.MessageDelegator.aap(17939, this.getGUID(), sFGUID2);
            ggi2.agn = 2;
            this.MessageDelegator.abd(ggi2);
            gfi gfi2 = (gfi)this.MessageDelegator.aap(17931, this.GUID, gfz2.ajbt);
            gfi2.aizz = gfz2.ajbt;
            gfi2.ajaa = sFGUID2;
            gfi2.ajab = true;
            this.MessageDelegator.abd(gfi2);
        }
        if (!this.qsx.isEmpty() && this.cnsi.isEnabled()) {
            this.wyi();
            this.wyj();
        }
        this.guz();
    }

    private void aaa(gff gff2) {
        SFGUID sFGUID = gff2.lih();
        if (sFGUID == null) {
            return;
        }
        this.qtk.add(sFGUID);
        gfg gfg2 = (gfg)this.MessageDelegator.aap(17934, this.getGUID(), sFGUID);
        gfg2.bid(sFGUID);
        gfg2.bie(this.getGUID());
        this.MessageDelegator.abd(gfg2);
    }

    private void aaa(ggp ggp2) {
        SFGUID sFGUID = ggp2.stv;
        if (sFGUID == null) {
            return;
        }
        if (!this.qtk.remove(sFGUID)) {
            return;
        }
        ggq ggq2 = (ggq)this.MessageDelegator.aap(17936, this.getGUID(), sFGUID);
        ggq2.bid(sFGUID);
        ggq2.bie(this.getGUID());
        this.MessageDelegator.abd(ggq2);
    }

    private void aaa(gft gft2) {
        SFGUID sFGUID = gft2.aej();
        if (sFGUID == null) {
            return;
        }
        if (this.qsx.containsKey(sFGUID)) {
            gfu gfu2 = (gfu)this.MessageDelegator.aap(17926, this.getGUID(), sFGUID);
            gfu2.agn = 1;
            this.MessageDelegator.abd(gfu2);
            return;
        }
        if (gft2.aom == null) {
            return;
        }
        if (gft2.qsp == null) {
            return;
        }
        if (rlh.ann(this.qsx.size(), this.fxo)) {
            gfu gfu3 = (gfu)this.MessageDelegator.aap(17926, this.getGUID(), sFGUID);
            gfu3.agn = 4;
            this.MessageDelegator.abd(gfu3);
            return;
        }
        cqi cqi2 = new cqi();
        cqi2.aem(this.MessageDelegator.fcs().TotalTime);
        cqi2.gpk = this.qtm++;
        cqi2.ali(gft2.aej());
        cqi2.aam(gft2.aom);
        cqi2.avw(gft2.qsp);
        cqi2.afb(gft2.dak);
        cqi2.agl(gft2.pye);
        cqi2.agm(gft2.aglh);
        cqi2.acw(gft2.dqz);
        cqi2.acx(gft2.dra);
        cqi2.dcl = gft2.dcl;
        this.qsx.put(sFGUID, cqi2);
        if (this.cnrv.remove(sFGUID) != null) {
            this.wyl();
        }
        SFGUID sFGUID2 = net.aal(net.bowd, cqi2.dcl, cqi2.aek().getObjectSpaceGUID());
        this.avz(sFGUID2);
        this.aaa(cqi2.ego(), this.qtj);
        this.aaa(cqi2, true);
        this.aap(cqi2.gpk, cqi2.ego());
        SFGUID sFGUID3 = net.aal(this.GUID, cqi2.dcl, cqi2.aek().getObjectSpaceGUID());
        this.avx(sFGUID3);
        this.veq();
        if (this.cnsi.isEnabled()) {
            this.wyi();
            this.wyj();
        }
        this.aaa(1, cqi2.aek(), cqn.aaa(cqi2), null);
        this.vev();
        gfu gfu4 = (gfu)this.MessageDelegator.aap(17926, this.getGUID(), sFGUID);
        gfu4.agn = 3;
        this.MessageDelegator.abd(gfu4);
        this.qtk.add(sFGUID);
        int n = this.qtk.size();
        for (int i = 0; i < n; ++i) {
            SFGUID sFGUID4 = (SFGUID)this.qtk.get(i);
            ggk ggk2 = (ggk)this.MessageDelegator.aap(17930, this.getGUID(), sFGUID4);
            ggk2.jik = this.GUID;
            ggk2.fxo = this.fxo;
            ggk2.fxn = this.qsx.size();
            ggk2.qtn = this.qtn;
            ggk2.fxx = this.fxx;
            this.MessageDelegator.abd(ggk2);
        }
    }

    private void aac(ggh ggh2) {
        SFGUID sFGUID = ggh2.aej();
        if (!this.qsx.containsKey(sFGUID)) {
            ggi ggi2 = (ggi)this.MessageDelegator.aap(17939, this.getGUID(), sFGUID);
            ggi2.agn = 1;
            this.MessageDelegator.abd(ggi2);
            return;
        }
        if (sFGUID.equals(this.qti) && !this.cgvq.isEmpty()) {
            this.veu();
        }
        this.bsp(sFGUID);
        cqi cqi2 = (cqi)this.qsx.remove(sFGUID);
        this.aab(cqi2.ego(), this.qtj);
        this.aaa(cqi2, false);
        SFGUID sFGUID2 = net.aal(this.GUID, cqi2.dcl, cqi2.aek().getObjectSpaceGUID());
        this.avy(sFGUID2);
        SFGUID sFGUID3 = net.acu(net.boyy, cqi2.ego().getNodeID());
        this.abw(sFGUID3, cqi2.qsr);
        this.bvq(sFGUID);
        this.wyq();
        this.aaa(2, cqi2.aek(), cqn.aaa(cqi2), null);
        this.wah();
        this.bvp(sFGUID);
        this.bvn(sFGUID);
        this.vev();
        ggi ggi3 = (ggi)this.MessageDelegator.aap(17939, this.getGUID(), sFGUID);
        ggi3.agn = 2;
        this.MessageDelegator.abd(ggi3);
        if (!this.qtk.remove(sFGUID)) {
            // empty if block
        }
        for (int i = 0; i < this.qtk.size(); ++i) {
            SFGUID sFGUID4 = (SFGUID)this.qtk.get(i);
            ggk ggk2 = (ggk)this.MessageDelegator.aap(17930, this.getGUID(), sFGUID4);
            ggk2.jik = this.GUID;
            ggk2.fxo = this.fxo;
            ggk2.fxn = this.qsx.size();
            ggk2.qtn = this.qtn;
            ggk2.fxx = this.fxx;
            this.MessageDelegator.abd(ggk2);
        }
        this.guz();
    }

    private void aaa(ggj ggj2) {
        SFGUID sFGUID = ggj2.aej();
        if (!this.qsx.containsKey(sFGUID)) {
            return;
        }
        if (sFGUID.equals(this.qti) && !this.cgvq.isEmpty()) {
            this.veu();
        }
        this.bsp(sFGUID);
        cqi cqi2 = (cqi)this.qsx.remove(sFGUID);
        this.aab(cqi2.ego(), this.qtj);
        this.aaa(cqi2, false);
        SFGUID sFGUID2 = net.aal(this.GUID, cqi2.dcl, cqi2.aek().getObjectSpaceGUID());
        this.avy(sFGUID2);
        SFGUID sFGUID3 = net.acu(net.boyy, cqi2.ego().getNodeID());
        this.abw(sFGUID3, cqi2.qsr);
        this.bvq(sFGUID);
        this.wyq();
        this.aaa(2, cqi2.aek(), cqn.aaa(cqi2), null);
        this.wah();
        this.bvp(sFGUID);
        this.bvn(sFGUID);
        this.vev();
        if (!this.qtk.remove(sFGUID)) {
            // empty if block
        }
        int n = this.qtk.size();
        for (int i = 0; i < n; ++i) {
            SFGUID sFGUID4 = (SFGUID)this.qtk.get(i);
            ggk ggk2 = (ggk)this.MessageDelegator.aap(17930, this.GUID, sFGUID4);
            ggk2.jik = this.GUID;
            ggk2.fxo = this.fxo;
            ggk2.fxn = this.qsx.size();
            ggk2.qtn = this.qtn;
            ggk2.fxx = this.fxx;
            this.MessageDelegator.abd(ggk2);
        }
        this.guz();
    }

    private void aaa(ggs ggs2) {
        boolean bl;
        cqi cqi2 = this.aab(ggs2);
        if (cqi2 == null) {
            nhv.aav(4, "SFPartyServer", "handlePartyWaypointMessage() Request from " + String.valueOf(ggs2.aej()) + " (claiming " + String.valueOf(ggs2.stv) + ") is not from a member of " + String.valueOf(this.GUID) + ". Rejecting.");
            return;
        }
        boolean bl2 = bl = ggs2.agtj && ggs2.gta != null && ggs.bgj(ggs2.gta.y);
        if (ggs2.agtj && !cqn.amv(bl ? new SFVector3(ggs2.gta.x, 0.0f, ggs2.gta.z) : ggs2.gta)) {
            nhv.aav(4, "SFPartyServer", "handlePartyWaypointMessage() Invalid position " + String.valueOf(ggs2.gta) + " from " + String.valueOf(cqi2.ego()) + ". Rejecting.");
            return;
        }
        double d = this.MessageDelegator.fcs().TotalTime;
        SFGUID sFGUID = cqi2.ego();
        if (ggs2.ccrg == 1) {
            if (this.cgvq.isEmpty() || !sFGUID.equals(this.qti)) {
                if (ggs2.agtj) {
                    this.abs(sFGUID, "Only the commander of linked parties can place the commander waypoint.");
                }
                return;
            }
            if (ggs2.agtj) {
                if (!this.cnru.aah(sFGUID, d)) {
                    return;
                }
                if (bl) {
                    this.aab(sFGUID, ggs2.ccrg, ggs2.gta);
                    return;
                }
                this.aaa(cqi2, ggs2.ccrg, ggs2.gta);
                return;
            }
            if (this.cnrr == null) {
                return;
            }
            this.wye();
            ++this.cnrs;
            this.wyf();
            return;
        }
        if (ggs2.agtj) {
            if (!this.cnro.aah(sFGUID, d)) {
                return;
            }
            if (bl) {
                this.aab(sFGUID, ggs2.ccrg, ggs2.gta);
                return;
            }
            this.aaa(cqi2, ggs2.ccrg, ggs2.gta);
            return;
        }
        if (!this.cnro.bvu(sFGUID)) {
            return;
        }
        this.wyd();
    }

    private void aaa(cqi cqi2, int n, SFVector3 sFVector3) {
        if (n == 1) {
            this.cnrp = cqi2.aek();
            this.cnrq = cqn.aaa(cqi2);
            this.cnrr = new SFVector3(sFVector3);
            ++this.cnrs;
            this.wyf();
            return;
        }
        this.cnro.aaa(cqi2.ego(), cqi2.aek(), cqn.aaa(cqi2), sFVector3);
        this.wyd();
    }

    private void aab(SFGUID sFGUID, int n, SFVector3 sFVector3) {
        mhp mhp2 = (mhp)this.MessageDelegator.aae(2818);
        mhp2.bme(true);
        mhp2.bmf(false);
        mhp2.afs = this.GUID;
        mhp2.bkqx = 0;
        mhp2.dpn(2);
        mhp2.dpo(2);
        mhp2.afs(new SFVector3(sFVector3.x, 3000.0f, sFVector3.z));
        mhp2.agl(cnsl);
        mhp2.setLength(6000.0f);
        this.cnsm.addLast(new Object[]{sFGUID, n, sFVector3});
        this.MessageDelegator.aaa(mhp2);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.roa() == 4866 && !this.cnsm.isEmpty()) {
            this.aaj((mrn)sFResponseBase);
            return;
        }
        super.receiveResponse(sFResponseBase);
    }

    private void aaj(mrn mrn2) {
        Object[] objectArray = (Object[])this.cnsm.pollFirst();
        SFGUID sFGUID = (SFGUID)objectArray[0];
        int n = (Integer)objectArray[1];
        cqi cqi2 = (cqi)this.qsx.get(sFGUID);
        if (cqi2 == null) {
            return;
        }
        if (n == 1 && (this.cgvq.isEmpty() || !sFGUID.equals(this.qti))) {
            return;
        }
        int n2 = -1;
        if (mrn2.aghs != null && mrn2.bldl != null) {
            int n3 = Math.min(mrn2.aghs.length, mrn2.bldl.length);
            for (int i = 0; i < n3; ++i) {
                if (mrn2.aghs[i] == null || n2 >= 0 && !(mrn2.bldl[i] < mrn2.bldl[n2])) continue;
                n2 = i;
            }
        }
        if (n2 >= 0 && cqn.amv(mrn2.aghs[n2])) {
            this.aaa(cqi2, n, mrn2.aghs[n2]);
            return;
        }
        SFVector3 sFVector3 = (SFVector3)objectArray[2];
        SFVector3 sFVector32 = new SFVector3(sFVector3.x, ggs.bgk(sFVector3.y), sFVector3.z);
        if (!cqn.amv(sFVector32)) {
            return;
        }
        this.aaa(cqi2, n, sFVector32);
    }

    private cqi aab(ggs ggs2) {
        SFGUID sFGUID = ggs2.aej();
        if (sFGUID == null) {
            return null;
        }
        if (cqn.bvr(sFGUID)) {
            return ggs2.stv == null ? null : (cqi)this.qsx.get(ggs2.stv);
        }
        for (cqi cqi2 : this.qsx.values()) {
            if (cqi2.dcl != sFGUID.getNodeID()) continue;
            return cqi2;
        }
        return null;
    }

    private void abs(SFGUID sFGUID, String string) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.jth = SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC.ordinal();
        euj2.agbe = new nlg[]{new nly(string)};
        this.MessageDelegator.abc(euj2);
    }

    private static boolean amv(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return false;
        }
        float f = 1000000.0f;
        return !Float.isNaN(sFVector3.x) && !Float.isNaN(sFVector3.y) && !Float.isNaN(sFVector3.z) && Math.abs(sFVector3.x) < 1000000.0f && Math.abs(sFVector3.y) < 1000000.0f && Math.abs(sFVector3.z) < 1000000.0f;
    }

    private void bvn(SFGUID sFGUID) {
        if (this.cnro.bvv(sFGUID)) {
            this.wyd();
        }
    }

    private void wyd() {
        int n = 5;
        boolean[] blArray = new boolean[n];
        SFGUID[] sFGUIDArray = new SFGUID[n];
        String[] stringArray = new String[n];
        float[] fArray = new float[n * 3];
        for (int i = 0; i < n; ++i) {
            blArray[i] = this.cnro.ezl(i);
            sFGUIDArray[i] = blArray[i] ? this.cnro.ezn(i) : SFGUID.RESERVED_GUID;
            stringArray[i] = blArray[i] ? this.cnro.egy(i) : "";
            SFVector3 sFVector3 = blArray[i] ? this.cnro.ezo(i) : null;
            fArray[i * 3] = sFVector3 == null ? 0.0f : sFVector3.x;
            fArray[i * 3 + 1] = sFVector3 == null ? 0.0f : sFVector3.y;
            fArray[i * 3 + 2] = sFVector3 == null ? 0.0f : sFVector3.z;
        }
        SFGUID[] sFGUIDArray2 = this.gvb();
        for (int i = 0; i < sFGUIDArray2.length; ++i) {
            rsx rsx2 = (rsx)this.MessageDelegator.aap(17979, this.GUID, sFGUIDArray2[i]);
            rsx2.ccrg = 0;
            rsx2.cqyc = this.GUID;
            rsx2.tnt = this.cnro.wyr();
            rsx2.cqyd = blArray;
            rsx2.cqye = sFGUIDArray;
            rsx2.cqyf = stringArray;
            rsx2.cqyg = fArray;
            this.MessageDelegator.abd(rsx2);
        }
    }

    private void wye() {
        this.cnrp = null;
        this.cnrq = null;
        this.cnrr = null;
    }

    private rsx bvo(SFGUID sFGUID) {
        float[] fArray;
        rsx rsx2 = (rsx)this.MessageDelegator.aap(17979, this.GUID, sFGUID);
        rsx2.ccrg = 1;
        if (this.cnrt != null) {
            rsx2.cqyc = this.cnrt.cqyc;
            rsx2.tnt = this.cnrt.tnt;
            rsx2.cqyd = this.cnrt.cqyd;
            rsx2.cqye = this.cnrt.cqye;
            rsx2.cqyf = this.cnrt.cqyf;
            rsx2.cqyg = this.cnrt.cqyg;
            return rsx2;
        }
        boolean bl = this.cnrr != null && !this.cgvq.isEmpty();
        rsx2.cqyc = this.GUID;
        rsx2.tnt = this.cnrs;
        rsx2.cqyd = new boolean[]{bl};
        rsx2.cqye = new SFGUID[]{bl ? this.cnrp : SFGUID.RESERVED_GUID};
        rsx2.cqyf = new String[]{bl ? this.cnrq : ""};
        if (bl) {
            float[] fArray2 = new float[3];
            fArray2[0] = this.cnrr.x;
            fArray2[1] = this.cnrr.y;
            fArray = fArray2;
            fArray2[2] = this.cnrr.z;
        } else {
            float[] fArray3 = new float[3];
            fArray3[0] = 0.0f;
            fArray3[1] = 0.0f;
            fArray = fArray3;
            fArray3[2] = 0.0f;
        }
        rsx2.cqyg = fArray;
        return rsx2;
    }

    private void wyf() {
        this.wyg();
        if (this.cnrt == null) {
            for (SFGUID sFGUID : this.cgvq.keySet()) {
                this.MessageDelegator.abd(this.bvo(sFGUID));
            }
        }
    }

    private void wyg() {
        SFGUID[] sFGUIDArray = this.gvb();
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            this.MessageDelegator.abd(this.bvo(sFGUIDArray[i]));
        }
    }

    private void aaa(rsx rsx2) {
        if (rsx2.ccrg != 1 || this.cgvr == null || !this.cgvr.equals(rsx2.aej())) {
            return;
        }
        if (this.cnrt != null && rsx2.cqyc != null && rsx2.cqyc.equals(this.cnrt.cqyc) && rsx2.tnt <= this.cnrt.tnt) {
            return;
        }
        this.cnrt = rsx2;
        this.wyg();
    }

    private void wyh() {
        this.cnrt = null;
        this.wye();
        ++this.cnrs;
        this.wyg();
    }

    private void aaa(SFGUID sFGUID, ahv ahv2) {
        assert (sFGUID != null);
        assert (ahv2 != null);
        fyj fyj2 = (fyj)this.MessageDelegator.aap(18947, this.GUID, sFGUID);
        fyj2.eic = ahv2;
        this.MessageDelegator.abd(fyj2);
    }

    private void aab(SFGUID sFGUID, ahv ahv2) {
        assert (sFGUID != null);
        assert (ahv2 != null);
        fyo fyo2 = (fyo)this.MessageDelegator.aap(18948, this.GUID, sFGUID);
        fyo2.eic = ahv2;
        this.MessageDelegator.abd(fyo2);
    }

    private void aaa(cqi cqi2, boolean bl) {
        assert (cqi2 != null);
        assert (cqi2.gpk > 0);
        heh heh2 = (heh)this.MessageDelegator.aap(12043, this.GUID, net.boyy);
        if (bl) {
            heh2.goz = 1;
            heh2.eiy = cqi2.aek();
            heh2.ResourceType = SFDarkfallConstants.aag(cqi2.axu(), cqi2.axw());
        } else {
            heh2.goz = 4;
        }
        heh2.gpk = cqi2.gpk;
        heh2.dak = cqi2.aqf();
        this.MessageDelegator.abd(heh2);
    }

    private void aaa(gvy gvy2) {
        SFGUID sFGUID = gvy2.aej();
        SFGUID sFGUID2 = gvy2.stv;
        SFGUID sFGUID3 = gvy2.ajzd;
        assert (sFGUID != null);
        assert (sFGUID3 != null);
        gvz gvz2 = (gvz)this.MessageDelegator.aap(11110, this.getGUID(), sFGUID);
        this.MessageDelegator.aab(gvy2, gvz2);
        if (!this.qsx.containsKey(sFGUID2)) {
            gvz2.ajzf = false;
            this.MessageDelegator.abd(gvz2);
            return;
        }
        if (!this.qsx.containsKey(sFGUID3)) {
            gvz2.ajzf = false;
            this.MessageDelegator.abd(gvz2);
            return;
        }
        gvz2.ajzf = true;
        this.MessageDelegator.abd(gvz2);
    }

    private void avx(SFGUID sFGUID) {
        assert (sFGUID != null);
        for (cqi cqi2 : this.qsx.values()) {
            if (cqi2.qsr == null) continue;
            SFGUID sFGUID2 = net.acu(net.boyy, cqi2.ego().getNodeID());
            this.aaa(sFGUID2, cqi2.qsr, true, new SFGUID[]{sFGUID});
        }
        this.abx(sFGUID, true);
    }

    private SFGUID[] gvb() {
        SFGUID[] sFGUIDArray = new SFGUID[this.qsx.size()];
        int n = 0;
        for (cqi cqi2 : this.qsx.values()) {
            SFGUID sFGUID = net.aal(this.GUID, cqi2.dcl, cqi2.aek().getObjectSpaceGUID());
            sFGUIDArray[n++] = sFGUID;
        }
        return sFGUIDArray;
    }

    private SFGUID vep() {
        cqi cqi2 = (cqi)this.qsx.get(this.qti);
        if (cqi2 == null) {
            return null;
        }
        return cqi2.aek();
    }

    private void aaa(qpj qpj2) {
        if (qpj2.stv == null) {
            return;
        }
        if (qpj2.cgxp == null) {
            return;
        }
        if (!this.aab(qpj2, qpj2.stv)) {
            return;
        }
        SFGUID sFGUID = null;
        for (Map.Entry entry : this.qsx.entrySet()) {
            SFGUID sFGUID2 = ((cqi)entry.getValue()).aek();
            if (sFGUID2 == null || !sFGUID2.equalsWithoutNodeID(qpj2.cgxp)) continue;
            sFGUID = (SFGUID)entry.getKey();
            break;
        }
        if (sFGUID == null) {
            return;
        }
        if (sFGUID.equals(this.qti)) {
            return;
        }
        SFGUID sFGUID3 = this.qti;
        this.qti = sFGUID;
        if (!this.cgvq.isEmpty()) {
            this.veu();
        }
        if (this.cgvr != null) {
            this.vew();
        }
        this.veq();
    }

    private void veq() {
        qpb qpb2;
        SFGUID sFGUID = this.vep();
        SFGUID[] sFGUIDArray = this.gvb();
        int n = sFGUIDArray.length;
        for (int i = 0; i < n; ++i) {
            qpb2 = (qpb)this.MessageDelegator.aap(17953, this.GUID, sFGUIDArray[i]);
            qpb2.apef = sFGUID;
            this.MessageDelegator.abd(qpb2);
        }
        for (SFGUID sFGUID2 : this.qsx.keySet()) {
            qpb2 = (qpb)this.MessageDelegator.aap(17953, this.GUID, sFGUID2);
            qpb2.apef = sFGUID;
            this.MessageDelegator.abd(qpb2);
        }
        this.wah();
        if (!this.cnrv.isEmpty() || this.cnrx != null) {
            this.wyl();
        }
        this.wyp();
        this.wyq();
    }

    private void aaa(rag rag2) {
        if (rag2.ckpn == null || rag2.ckpn.length == 0) {
            return;
        }
        List list = this.vkp();
        ArrayList arrayList = ner.rzj();
        for (int i = 0; i < rag2.ckpn.length; ++i) {
            SFGUID sFGUID = this.bsq(rag2.ckpn[i]);
            if (sFGUID == null || arrayList.contains(sFGUID)) continue;
            arrayList.add(sFGUID);
        }
        qzz qzz2 = qzy.aaa(list, this.cknd, arrayList);
        this.cknd = qzz2.cknc;
        for (int i = 0; i < qzz2.cioc.size(); ++i) {
            SFGUID sFGUID = (SFGUID)qzz2.cioc.get(i);
            raf raf2 = (raf)this.MessageDelegator.aap(17967, this.GUID, sFGUID);
            raf2.anq = rag2.anq;
            raf2.ajvz = rag2.ajvz;
            raf2.ckpk = rag2.ckpk;
            raf2.ajvo = rag2.ajvo;
            raf2.ckpl = i;
            raf2.ckpm = rag2.afoe != null && rag2.afoe.equalsWithoutNodeID(sFGUID);
            this.MessageDelegator.abd(raf2);
        }
        this.wah();
    }

    private List vkp() {
        ArrayList arrayList = ner.rzj();
        arrayList.addAll(this.qsx.entrySet());
        Collections.sort(arrayList, new qox(this));
        ArrayList arrayList2 = ner.rzj();
        for (Map.Entry entry : arrayList) {
            arrayList2.add((SFGUID)entry.getKey());
        }
        return arrayList2;
    }

    private void bsp(SFGUID sFGUID) {
        if (this.cknd == null || !this.cknd.equals(sFGUID)) {
            return;
        }
        this.cknd = qzy.aac(this.vkp(), sFGUID);
    }

    private SFGUID bsq(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        if (this.qsx.containsKey(sFGUID)) {
            return sFGUID;
        }
        for (SFGUID sFGUID2 : this.qsx.keySet()) {
            if (!sFGUID2.equalsWithoutNodeID(sFGUID)) continue;
            return sFGUID2;
        }
        return null;
    }

    private void wah() {
        Object object;
        cqi cqi2;
        cqi cqi3 = cqi2 = this.cknd == null ? null : (cqi)this.qsx.get(this.cknd);
        if (cqi2 == null) {
            object = this.vkp();
            cqi2 = object.isEmpty() ? null : (cqi)this.qsx.get(object.get(0));
        }
        object = cqi2 == null ? null : cqi2.aek();
        SFGUID[] sFGUIDArray = this.gvb();
        int n = sFGUIDArray.length;
        for (int i = 0; i < n; ++i) {
            rah rah2 = (rah)this.MessageDelegator.aap(17968, this.GUID, sFGUIDArray[i]);
            rah2.ckpo = object;
            this.MessageDelegator.abd(rah2);
        }
    }

    private void aaa(qpk qpk2) {
        int n;
        if (qpk2.stv == null) {
            return;
        }
        cqi cqi2 = (cqi)this.qsx.get(qpk2.stv);
        if (cqi2 == null) {
            return;
        }
        double d = this.MessageDelegator.fcs().TotalTime;
        int n2 = n = rli.exq(qpk2.cqxk) ? qpk2.cqxk : 1;
        if (this.cnsh) {
            return;
        }
        if (qpk2.citu && this.aab(qpk2, qpk2.stv)) {
            this.alo(d);
            this.wym();
            return;
        }
        if (this.cnse.contains(qpk2.stv)) {
            return;
        }
        if (this.cgzv.contains(qpk2.stv)) {
            return;
        }
        Double d2 = (Double)this.cgvl.get(qpk2.stv);
        if (d2 != null && d - d2 < 1.0) {
            return;
        }
        this.aaa(qpk2.stv, cqi2, d, n);
        this.wym();
    }

    private boolean aaa(SFGUID sFGUID, cqi cqi2, double d, int n) {
        SFGUID sFGUID2 = cqi2.aek();
        if (sFGUID2 == null) {
            return false;
        }
        this.cgvl.put(sFGUID, d);
        this.cgzv.add(sFGUID);
        float f = niu.six().siy();
        int n2 = n == 3 ? 0 : (int)(f * 100.0f) + 1;
        this.aar(sFGUID2, n2, n);
        this.cnsf.put(sFGUID, rli.ano(n, n2));
        return true;
    }

    private void alo(double d) {
        int n = 0;
        for (Map.Entry entry : this.qsx.entrySet()) {
            if (this.cgzv.contains(entry.getKey()) || this.cnse.contains(entry.getKey()) || !this.aaa((SFGUID)entry.getKey(), (cqi)entry.getValue(), d, 2)) continue;
            ++n;
        }
    }

    private void aar(SFGUID sFGUID, int n, int n2) {
        SFGUID[] sFGUIDArray = this.gvb();
        int n3 = sFGUIDArray.length;
        for (int i = 0; i < n3; ++i) {
            qpl qpl2 = (qpl)this.MessageDelegator.aap(17956, this.GUID, sFGUIDArray[i]);
            qpl2.abnx = sFGUID;
            qpl2.cgxq = n;
            qpl2.cqxk = n2;
            this.MessageDelegator.abd(qpl2);
        }
    }

    private void aab(qpa qpa2) {
        if (qpa2.stv == null) {
            return;
        }
        if (!this.aab(qpa2, qpa2.stv)) {
            return;
        }
        this.cgvo = qpa2.axzb;
        this.cgvp = qpa2.gjm;
        this.cgzv.clear();
        this.cnsf.clear();
        this.cnsg = 0.0;
        this.cnsh = false;
        this.wyo();
        this.ver();
    }

    private void ver() {
        SFGUID[] sFGUIDArray = this.gvb();
        int n = sFGUIDArray.length;
        for (int i = 0; i < n; ++i) {
            qpa qpa2 = (qpa)this.MessageDelegator.aap(17957, this.GUID, sFGUIDArray[i]);
            qpa2.stv = this.qti;
            qpa2.axzb = this.cgvo;
            qpa2.gjm = this.cgvp;
            this.MessageDelegator.abd(qpa2);
        }
    }

    private void aaa(qph qph2) {
        if (qph2.stv == null) {
            return;
        }
        if (!this.aab(qph2, qph2.stv)) {
            return;
        }
        this.cgvn = qph2.Enabled;
        this.ves();
    }

    private void aaa(rsv rsv2) {
        if (rsv2.stv == null || !this.qsx.containsKey(rsv2.stv)) {
            nhv.aav(4, "SFPartyServer", "handlePartyVoiceRequestMessage() Requester " + String.valueOf(rsv2.stv) + " is not a member of " + String.valueOf(this.GUID) + ". Rejecting.");
            return;
        }
        SFGUID sFGUID = rsv2.aej();
        if (!(cqn.bvr(sFGUID) || sFGUID != null && ((cqi)this.qsx.get((Object)rsv2.stv)).dcl == sFGUID.getNodeID())) {
            nhv.aav(4, "SFPartyServer", "handlePartyVoiceRequestMessage() Request for " + String.valueOf(rsv2.stv) + " did not come from that member's client (From=" + String.valueOf(sFGUID) + "). Rejecting.");
            return;
        }
        boolean bl = rsv2.stv.equals(this.qti);
        if (!this.cnsi.aag(rsv2.ajyf, rsv2.stv, bl)) {
            boolean bl2;
            boolean bl3 = bl2 = rsv2.ajyf == 1 || rsv2.ajyf == 2;
            if (bl2 && !bl) {
                nhv.aav(4, "SFPartyServer", "handlePartyVoiceRequestMessage() " + String.valueOf(rsv2.stv) + " is not the founder of " + String.valueOf(this.GUID) + ". Rejecting action " + rsv2.ajyf + ".");
            }
            return;
        }
        this.wyi();
        this.wyj();
    }

    private void wyi() {
        List list = this.cnsi.abl(this.qsx.keySet());
        int[] nArray = new int[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            nArray[i] = ((cqi)this.qsx.get(list.get(i))).aek().getObjectSpaceGUID();
        }
        SFGUID[] sFGUIDArray = this.gvb();
        int n = sFGUIDArray.length;
        for (int i = 0; i < n; ++i) {
            rsw rsw2 = (rsw)this.MessageDelegator.aap(17970, this.GUID, sFGUIDArray[i]);
            rsw2.Enabled = this.cnsi.isEnabled();
            rsw2.cqxw = nArray;
            this.MessageDelegator.abd(rsw2);
        }
    }

    private void wyj() {
        List list = this.cnsi.abl(this.qsx.keySet());
        rsu rsu2 = (rsu)this.MessageDelegator.aap(17971, this.GUID, net.bozc);
        rsu2.jik = this.GUID;
        rsu2.Enabled = this.cnsi.isEnabled();
        rsu2.cqxr = list.toArray(new SFGUID[list.size()]);
        this.MessageDelegator.abc(rsu2);
    }

    private void bvp(SFGUID sFGUID) {
        if (!this.cnsi.bvs(sFGUID)) {
            return;
        }
        this.wyi();
        this.wyj();
    }

    private void ves() {
        SFGUID[] sFGUIDArray = this.gvb();
        int n = sFGUIDArray.length;
        for (int i = 0; i < n; ++i) {
            qph qph2 = (qph)this.MessageDelegator.aap(17959, this.GUID, sFGUIDArray[i]);
            qph2.stv = this.qti;
            qph2.Enabled = this.cgvn;
            this.MessageDelegator.abd(qph2);
        }
    }

    private void aaa(qpg qpg2) {
        if (qpg2.cgxm == null) {
            return;
        }
        this.aaa(qpg2.cgxl, qpg2.cgxm, qpg2.cgxn, qpg2.axzb, qpg2.gjm);
    }

    private void aaa(int n, SFGUID sFGUID, String string, String string2) {
        this.aaa(n, sFGUID, string, string2, 1);
    }

    private void aaa(int n, SFGUID sFGUID, String string, String string2, int n2) {
        String[] stringArray;
        if (!this.cgvn) {
            return;
        }
        if (n == 0) {
            stringArray = new String[this.qsx.size()];
            int n3 = 0;
            Iterator iterator = this.qsx.values().iterator();
            while (iterator.hasNext()) {
                stringArray[n3++] = cqn.aaa((cqi)iterator.next());
            }
        } else {
            stringArray = new String[]{};
        }
        SFGUID[] sFGUIDArray = this.gvb();
        int n4 = sFGUIDArray.length;
        for (int i = 0; i < n4; ++i) {
            qpg qpg2 = (qpg)this.MessageDelegator.aap(17958, this.GUID, sFGUIDArray[i]);
            qpg2.cgxl = n;
            qpg2.cgxm = sFGUID;
            qpg2.cgxn = string == null ? "" : string;
            qpg2.axzb = string2;
            qpg2.gjm = n2;
            qpg2.cgxo = stringArray;
            this.MessageDelegator.abd(qpg2);
        }
    }

    private static String aaa(cqi cqi2) {
        if (cqi2 == null) {
            return "";
        }
        String string = cqi2.avw();
        String string2 = cqi2.avy();
        return ((string != null ? string : "") + " " + (string2 != null ? string2 : "")).trim();
    }

    private cqi bhh(int n) {
        for (cqi cqi2 : this.qsx.values()) {
            if (cqi2.gpk != n) continue;
            return cqi2;
        }
        return null;
    }

    private void aab(fet fet2) {
        if (fet2.qsr == null) {
            return;
        }
        if (fet2.hqo() >= 1000000) {
            Integer n = fet2.hqo() - 1000000;
            qoy qoy2 = (qoy)this.cgvy.get(n);
            if (qoy2 == null) {
                qoy qoy3 = new qoy(fet2.aej());
                qoy3.qsr = fet2.qsr;
                this.aaa(qoy3);
                return;
            }
            qoy2.qsr = fet2.qsr;
            return;
        }
        cqi cqi2 = this.bhh(fet2.hqo());
        if (cqi2 == null) {
            return;
        }
        cqi2.qsr = fet2.qsr;
        SFGUID sFGUID = net.acu(net.boyy, cqi2.ego().getNodeID());
        SFGUID[] sFGUIDArray = this.gvb();
        this.aaa(sFGUID, cqi2.qsr, true, sFGUIDArray);
        this.veq();
        if (this.cgvo != null) {
            this.ver();
        }
    }

    private void avy(SFGUID sFGUID) {
        assert (sFGUID != null);
        for (cqi cqi2 : this.qsx.values()) {
            if (cqi2.qsr == null) continue;
            SFGUID sFGUID2 = net.acu(net.boyy, cqi2.ego().getNodeID());
            this.aaa(sFGUID2, cqi2.qsr, false, new SFGUID[]{sFGUID});
        }
        this.abx(sFGUID, false);
    }

    private void aap(int n, SFGUID sFGUID) {
        assert (sFGUID != null);
        fes fes2 = (fes)this.MessageDelegator.aap(20993, this.GUID, sFGUID);
        fes2.blt(n);
        fes2.aaa(SFStateObjectConstants$CompositeStateObjectTypes.PARTY_MEMBER_INFO);
        this.MessageDelegator.abd(fes2);
    }

    private void abw(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        few few2 = (few)this.MessageDelegator.aap(20995, this.GUID, sFGUID);
        few2.qsr = sFGUID2;
        this.MessageDelegator.abd(few2);
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, boolean bl, SFGUID[] sFGUIDArray) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (sFGUIDArray != null);
        fex fex2 = (fex)this.MessageDelegator.aap(20996, this.GUID, sFGUID);
        fex2.afnn = bl ? 2 : 4;
        fex2.qsr = sFGUID2;
        fex2.ahck = sFGUIDArray;
        this.MessageDelegator.abd(fex2);
    }

    private void avz(SFGUID sFGUID) {
        assert (sFGUID != null);
        gxe gxe2 = (gxe)this.MessageDelegator.aap(11069, this.GUID, net.bozn);
        gxe2.eeq = sFGUID;
        this.MessageDelegator.abd(gxe2);
    }

    private void aaa(qpf qpf2) {
        if (!qpf2.sji) {
            return;
        }
        if (qpf2.stv != null) {
            if (!qpf2.stv.equals(this.qti) || !cqn.bvr(qpf2.aej())) {
                return;
            }
            if (this.cgvr != null) {
                return;
            }
            if (qpf2.cgxe == null) {
                return;
            }
            if (qpf2.cgxe.equals(this.GUID)) {
                return;
            }
            if (this.cgvq.containsKey(qpf2.cgxe)) {
                return;
            }
            if (this.cgvq.size() >= 9) {
                return;
            }
            int n = this.vex();
            qoz qoz2 = new qoz(qpf2.cgxf, qpf2.cgxg, qpf2.cgxe);
            qoz2.ork = n;
            qoz2.cgwe = qpf2.cgxh;
            this.cgvq.put(qpf2.cgxe, qoz2);
            qpd qpd2 = (qpd)this.MessageDelegator.aap(17962, this.GUID, qpf2.cgxe);
            qpd2.cgxc = this.GUID;
            qpd2.agms = this.qti;
            qpd2.cgxd = this.vfd();
            this.MessageDelegator.abd(qpd2);
            this.vfb();
            return;
        }
        SFGUID sFGUID = qpf2.aej();
        qoz qoz3 = (qoz)this.cgvq.get(sFGUID);
        if (qoz3 == null) {
            return;
        }
        qoz3.cezd = qpf2.cgxf == null ? "" : qpf2.cgxf;
        qoz3.cgwf = qpf2.cgxg;
        if (qpf2.cgxh != null) {
            qoz3.cgwe = qpf2.cgxh;
        }
        this.vfb();
    }

    private void aab(qpd qpd2) {
        if (qpd2.cgxc == null) {
            return;
        }
        if (!this.cgvq.isEmpty()) {
            this.aac(qpd2);
            return;
        }
        if (this.cgvr != null && !this.cgvr.equals(qpd2.cgxc)) {
            this.aac(qpd2);
            return;
        }
        if (qpd2.cgxc.equals(this.GUID)) {
            return;
        }
        this.cgvr = qpd2.cgxc;
        this.vew();
    }

    private void aac(qpd qpd2) {
        qpm qpm2 = (qpm)this.MessageDelegator.aap(17965, this.GUID, qpd2.cgxc);
        this.MessageDelegator.abd(qpm2);
        if (this.qti != null) {
            this.abs(this.qti, "Your party is already linked with another group. Unlink it before linking with a new one.");
        }
        if (qpd2.agms != null) {
            this.abs(qpd2.agms, this.vfd() + "'s party is already linked with another group, so it was not linked.");
        }
    }

    private void aab(qpm qpm2) {
        block7: {
            SFGUID sFGUID;
            block9: {
                block8: {
                    if (qpm2.stv == null) break block7;
                    if (!this.aab(qpm2, qpm2.stv)) {
                        return;
                    }
                    if (qpm2.cgxr == null) {
                        if (this.cgvr == null) {
                            return;
                        }
                        this.btm(true);
                        return;
                    }
                    sFGUID = null;
                    if (!qpm2.cgxr.startsWith(cgwd)) break block8;
                    SFGUID sFGUID2 = SFGUID.fromString(qpm2.cgxr.substring(cgwd.length()));
                    if (sFGUID2 == null || !this.cgvq.containsKey(sFGUID2)) break block9;
                    sFGUID = sFGUID2;
                    break block9;
                }
                for (Map.Entry entry : this.cgvq.entrySet()) {
                    if (!((qoz)entry.getValue()).cezd.trim().equalsIgnoreCase(qpm2.cgxr.trim())) continue;
                    sFGUID = (SFGUID)entry.getKey();
                    break;
                }
            }
            if (sFGUID == null) {
                return;
            }
            this.abw(sFGUID, true);
            return;
        }
        if (this.cgvr != null && this.cgvr.equals(qpm2.aej())) {
            this.vet();
            return;
        }
        if (this.cgvq.containsKey(qpm2.aej())) {
            this.abw(qpm2.aej(), false);
            return;
        }
    }

    private void aaa(qpc qpc2) {
        if (this.cgvr == null || !this.cgvr.equals(qpc2.aej())) {
            return;
        }
        this.cgvs = qpc2.cgww == null ? new String[]{} : qpc2.cgww;
        this.cgvt = qpc2.cgwx == null ? new int[]{} : qpc2.cgwx;
        this.cgvu = qpc2.cgwy == null ? new SFGUID[]{} : qpc2.cgwy;
        this.cgvv = qpc2.cgwz == null ? new boolean[]{} : qpc2.cgwz;
        this.cgvw = qpc2.cgxa == null ? new int[]{} : qpc2.cgxa;
        this.cgvx = qpc2.cgxb == null ? new SFGUID[]{} : qpc2.cgxb;
        this.vey();
        this.vfc();
    }

    private void vet() {
        this.cgvr = null;
        this.cgvs = new String[0];
        this.cgvt = new int[0];
        this.cgvu = new SFGUID[0];
        this.cgvv = new boolean[0];
        this.cgvw = new int[0];
        this.cgvx = new SFGUID[0];
        this.vez();
        this.vfc();
        this.wyh();
    }

    private void btm(boolean bl) {
        if (this.cgvr == null) {
            return;
        }
        if (bl) {
            qpm qpm2 = (qpm)this.MessageDelegator.aap(17965, this.GUID, this.cgvr);
            this.MessageDelegator.abd(qpm2);
        }
        this.vet();
    }

    private void abw(SFGUID sFGUID, boolean bl) {
        if (this.cgvq.remove(sFGUID) == null) {
            return;
        }
        if (bl) {
            qpm qpm2 = (qpm)this.MessageDelegator.aap(17965, this.GUID, sFGUID);
            this.MessageDelegator.abd(qpm2);
        }
        this.vfb();
    }

    private void veu() {
        if (this.cgvq.isEmpty()) {
            return;
        }
        for (SFGUID sFGUID : new ArrayList(this.cgvq.keySet())) {
            qpm qpm2 = (qpm)this.MessageDelegator.aap(17965, this.GUID, sFGUID);
            this.MessageDelegator.abd(qpm2);
        }
        this.cgvq.clear();
        this.vez();
        this.abd(new ArrayList());
        this.wyh();
    }

    private void vev() {
        if (this.cgvr != null) {
            this.vew();
        }
        if (!this.cgvq.isEmpty()) {
            this.vfb();
        }
    }

    private void vew() {
        if (this.cgvr == null) {
            return;
        }
        qpf qpf2 = (qpf)this.MessageDelegator.aap(17963, this.GUID, this.cgvr);
        qpf2.sji = true;
        qpf2.cgxe = this.GUID;
        qpf2.cgxf = this.vfd();
        qpf2.cgxg = this.qsx.size();
        qpf2.cgxh = this.qti;
        this.MessageDelegator.abd(qpf2);
    }

    private int vex() {
        for (int i = 2; i <= 10; ++i) {
            boolean bl = false;
            for (qoz qoz2 : this.cgvq.values()) {
                if (qoz2.ork != i) continue;
                bl = true;
                break;
            }
            if (bl) continue;
            return i;
        }
        return 0;
    }

    private void vey() {
        Cloneable cloneable;
        Map map2 = ner.rzk();
        if (!this.cgvq.isEmpty()) {
            for (qoz qoz2 : this.cgvq.values()) {
                if (qoz2.ork <= 0 || qoz2.cgwe == null) continue;
                map2.put(qoz2.ork, qoz2.cgwe);
            }
        } else if (this.cgvr != null) {
            int n = this.cgvw.length;
            for (int i = 0; i < n; ++i) {
                SFGUID sFGUID;
                int n2 = this.cgvw[i];
                Cloneable cloneable2 = cloneable = i < this.cgvx.length ? this.cgvx[i] : null;
                if (n2 <= 0 || cloneable == null) continue;
                SFGUID sFGUID2 = sFGUID = i < this.cgvu.length ? this.cgvu[i] : null;
                if (sFGUID != null && sFGUID.equalsWithoutNodeID(this.GUID)) continue;
                map2.put(n2, cloneable);
            }
        }
        Iterator<Object> iterator = this.cgvy.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = (Map.Entry)iterator.next();
            SFGUID sFGUID = (SFGUID)map2.get(entry.getKey());
            if (sFGUID != null && sFGUID.equals(((qoy)entry.getValue()).cgwe)) continue;
            this.aaa((qoy)entry.getValue());
            iterator.remove();
        }
        for (Map.Entry entry : map2.entrySet()) {
            if (this.cgvy.containsKey(entry.getKey())) continue;
            SFGUID sFGUID = (SFGUID)entry.getValue();
            this.cgvy.put((Integer)entry.getKey(), new qoy(sFGUID));
            cloneable = (fes)this.MessageDelegator.aap(20993, this.GUID, sFGUID);
            ((fes)cloneable).blt(1000000 + (Integer)entry.getKey());
            ((fes)cloneable).aaa(SFStateObjectConstants$CompositeStateObjectTypes.PARTY_LINK_LEADER_INFO);
            ((fes)cloneable).ahck = this.gvb();
            this.MessageDelegator.abd((SFMessageBase)cloneable);
        }
    }

    private void vez() {
        if (this.cgvy.isEmpty()) {
            return;
        }
        for (qoy qoy2 : this.cgvy.values()) {
            this.aaa(qoy2);
        }
        this.cgvy.clear();
    }

    private void aaa(qoy qoy2) {
        if (qoy2.qsr == null || qoy2.cgwe == null) {
            return;
        }
        SFGUID sFGUID = net.acu(net.boyy, qoy2.cgwe.getNodeID());
        this.abw(sFGUID, qoy2.qsr);
    }

    private void abx(SFGUID sFGUID, boolean bl) {
        if (sFGUID == null || this.cgvy.isEmpty()) {
            return;
        }
        for (qoy qoy2 : this.cgvy.values()) {
            if (qoy2.qsr == null || qoy2.cgwe == null) continue;
            SFGUID sFGUID2 = net.acu(net.boyy, qoy2.cgwe.getNodeID());
            this.aaa(sFGUID2, qoy2.qsr, bl, new SFGUID[]{sFGUID});
        }
    }

    private List vfa() {
        ArrayList arrayList = new ArrayList(this.cgvq.entrySet());
        Collections.sort(arrayList, new raa(this));
        return arrayList;
    }

    private void vfb() {
        this.vey();
        List list = this.vfa();
        if (this.cgvq.isEmpty()) {
            this.abd(new ArrayList());
            if (this.cnrt == null) {
                this.wyh();
            }
            return;
        }
        this.abd(this.aio(list));
        if (this.cgvq.isEmpty()) {
            return;
        }
        String string = this.vfd();
        int n = this.qsx.size();
        for (Map.Entry entry : list) {
            ArrayList<qoz> arrayList = new ArrayList<qoz>();
            qoz qoz2 = new qoz(string, n, this.GUID);
            qoz2.cgwh = true;
            qoz2.ork = 1;
            qoz2.cgwe = this.qti;
            arrayList.add(qoz2);
            for (Map.Entry entry2 : list) {
                arrayList.add((qoz)entry2.getValue());
            }
            this.aaa((SFGUID)entry.getKey(), arrayList);
        }
        this.wyf();
    }

    private List aio(List list) {
        ArrayList<qoz> arrayList = new ArrayList<qoz>();
        qoz qoz2 = new qoz(this.vfd(), this.qsx.size(), this.GUID);
        qoz2.cgwh = true;
        qoz2.ork = 1;
        qoz2.cgwe = this.qti;
        arrayList.add(qoz2);
        for (Map.Entry entry : list) {
            arrayList.add((qoz)entry.getValue());
        }
        return arrayList;
    }

    private void wyk() {
        if (!this.cgvq.isEmpty()) {
            this.abd(this.aio(this.vfa()));
        } else if (this.cgvr != null) {
            this.vfc();
        }
    }

    private void aaa(SFGUID sFGUID, Collection collection) {
        qpc qpc2 = (qpc)this.MessageDelegator.aap(17964, this.GUID, sFGUID);
        qpc2.cgww = cqn.abe(collection);
        qpc2.cgwx = cqn.abf(collection);
        qpc2.cgwy = cqn.abg(collection);
        qpc2.cgwz = cqn.abh(collection);
        qpc2.cgxa = cqn.abi(collection);
        qpc2.cgxb = cqn.abj(collection);
        this.MessageDelegator.abd(qpc2);
    }

    private void abd(Collection collection) {
        SFGUID[] sFGUIDArray = this.gvb();
        String[] stringArray = cqn.abe(collection);
        int[] nArray = cqn.abf(collection);
        SFGUID[] sFGUIDArray2 = cqn.abg(collection);
        boolean[] blArray = cqn.abh(collection);
        int[] nArray2 = cqn.abi(collection);
        int n = sFGUIDArray.length;
        for (int i = 0; i < n; ++i) {
            qpc qpc2 = (qpc)this.MessageDelegator.aap(17964, this.GUID, sFGUIDArray[i]);
            qpc2.cgww = stringArray;
            qpc2.cgwx = nArray;
            qpc2.cgwy = sFGUIDArray2;
            qpc2.cgwz = blArray;
            qpc2.cgxa = nArray2;
            this.MessageDelegator.abd(qpc2);
        }
    }

    private void vfc() {
        SFGUID[] sFGUIDArray = this.gvb();
        int n = sFGUIDArray.length;
        for (int i = 0; i < n; ++i) {
            qpc qpc2 = (qpc)this.MessageDelegator.aap(17964, this.GUID, sFGUIDArray[i]);
            qpc2.cgww = this.cgvs;
            qpc2.cgwx = this.cgvt;
            qpc2.cgwy = this.cgvu;
            qpc2.cgwz = this.cgvv;
            qpc2.cgxa = this.cgvw;
            this.MessageDelegator.abd(qpc2);
        }
    }

    private String vfd() {
        cqi cqi2 = (cqi)this.qsx.get(this.qti);
        return cqn.aaa(cqi2);
    }

    private static String[] abe(Collection collection) {
        String[] stringArray = new String[collection.size()];
        int n = 0;
        for (qoz qoz2 : collection) {
            stringArray[n++] = qoz2.cezd == null ? "" : qoz2.cezd;
        }
        return stringArray;
    }

    private static int[] abf(Collection collection) {
        int[] nArray = new int[collection.size()];
        int n = 0;
        for (qoz qoz2 : collection) {
            nArray[n++] = Math.max(1, qoz2.cgwf);
        }
        return nArray;
    }

    private static SFGUID[] abg(Collection collection) {
        SFGUID[] sFGUIDArray = new SFGUID[collection.size()];
        int n = 0;
        for (qoz qoz2 : collection) {
            sFGUIDArray[n++] = qoz2.cgwg;
        }
        return sFGUIDArray;
    }

    private static boolean[] abh(Collection collection) {
        boolean[] blArray = new boolean[collection.size()];
        int n = 0;
        for (qoz qoz2 : collection) {
            blArray[n++] = qoz2.cgwh;
        }
        return blArray;
    }

    private static int[] abi(Collection collection) {
        int[] nArray = new int[collection.size()];
        int n = 0;
        for (qoz qoz2 : collection) {
            nArray[n++] = qoz2.ork;
        }
        return nArray;
    }

    private static SFGUID[] abj(Collection collection) {
        SFGUID[] sFGUIDArray = new SFGUID[collection.size()];
        int n = 0;
        for (qoz qoz2 : collection) {
            sFGUIDArray[n++] = qoz2.cgwe;
        }
        return sFGUIDArray;
    }

    private void aaa(rsn rsn2) {
        switch (rsn2.ajyf) {
            case 6: {
                this.aah(rsn2);
                break;
            }
            case 7: {
                if (rsn2.cqwg == null || this.cnrv.remove(rsn2.cqwg) == null) break;
                this.wyl();
                break;
            }
            case 8: 
            case 9: {
                this.aai(rsn2);
                break;
            }
        }
    }

    private void aah(rsn rsn2) {
        SFGUID sFGUID = rsn2.cqwg;
        if (sFGUID == null || this.qsx.containsKey(sFGUID)) {
            return;
        }
        if (rlh.ann(this.qsx.size(), this.fxo)) {
            this.aag(sFGUID, 3, null);
            return;
        }
        SFRaceAlliance sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromOrdinal(this.qtn);
        SFRaceAlliance sFRaceAlliance2 = SFRaceAlliance.getRaceAllianceFromOrdinal(rsn2.cqwj);
        if (sFRaceAlliance == null || sFRaceAlliance2 == null || gfs.cra(SFRaceAlliance.validatePartyInvitation(sFRaceAlliance, this.fxx, sFRaceAlliance2, rsn2.cqwk, false))) {
            this.aag(sFGUID, 4, null);
            return;
        }
        if (!this.cnrv.containsKey(sFGUID) && this.cnrv.size() >= 20) {
            this.aag(sFGUID, 5, null);
            return;
        }
        rsn rsn3 = (rsn)rsn2.clone();
        this.cnrv.remove(sFGUID);
        this.cnrv.put(sFGUID, rsn3);
        this.aag(sFGUID, 1, null);
        if (this.qti != null) {
            rsn rsn4 = (rsn)this.MessageDelegator.aap(17972, this.GUID, this.qti);
            rsn4.ajyf = 10;
            rsn4.agn = 11;
            rsn4.cqwi = rsn3.cqwi;
            this.MessageDelegator.abd(rsn4);
        }
        this.wyl();
    }

    private void aai(rsn rsn2) {
        SFGUID sFGUID = rsn2.aej();
        if (sFGUID == null || !sFGUID.equals(this.qti)) {
            return;
        }
        String string = ((rsn2.FirstName == null ? "" : rsn2.FirstName.trim()) + " " + (rsn2.LastName == null ? "" : rsn2.LastName.trim())).trim();
        SFGUID sFGUID2 = null;
        for (Map.Entry entry : this.cnrv.entrySet()) {
            if (((rsn)entry.getValue()).cqwi == null || !((rsn)entry.getValue()).cqwi.trim().equalsIgnoreCase(string)) continue;
            sFGUID2 = (SFGUID)entry.getKey();
            break;
        }
        if (sFGUID2 == null) {
            this.aaa(sFGUID, 9, rsn2);
            return;
        }
        if (rsn2.ajyf == 8) {
            if (rlh.ann(this.qsx.size(), this.fxo)) {
                this.aaa(sFGUID, 10, rsn2);
                return;
            }
            this.cnrv.remove(sFGUID2);
            this.wyl();
            this.aag(sFGUID2, 6, this.qti);
        } else {
            this.cnrv.remove(sFGUID2);
            this.wyl();
            this.aag(sFGUID2, 7, null);
        }
    }

    private void aag(SFGUID sFGUID, int n, SFGUID sFGUID2) {
        rsn rsn2 = (rsn)this.MessageDelegator.aap(17972, this.GUID, sFGUID);
        rsn2.ajyf = 10;
        rsn2.agn = n;
        rsn2.jik = this.GUID;
        rsn2.cqwm = sFGUID2;
        rsn2.cezd = this.qti == null ? "" : cqn.aaa((cqi)this.qsx.get(this.qti));
        rsn2.cqwj = this.qtn;
        rsn2.cqwk = this.fxx;
        this.MessageDelegator.abd(rsn2);
    }

    private void aaa(SFGUID sFGUID, int n, rsn rsn2) {
        rsn rsn3 = (rsn)this.MessageDelegator.aap(17972, this.GUID, sFGUID);
        rsn3.ajyf = 10;
        rsn3.agn = n;
        rsn3.FirstName = rsn2.FirstName;
        rsn3.LastName = rsn2.LastName;
        this.MessageDelegator.abd(rsn3);
    }

    private void wyl() {
        SFGUID sFGUID;
        cqi cqi2 = this.qti == null ? null : (cqi)this.qsx.get(this.qti);
        SFGUID sFGUID2 = sFGUID = cqi2 == null ? null : net.aal(this.GUID, cqi2.dcl, cqi2.aek().getObjectSpaceGUID());
        if (this.cnrx != null && !this.cnrx.equals(sFGUID)) {
            rso rso2 = (rso)this.MessageDelegator.aap(17973, this.GUID, this.cnrx);
            this.MessageDelegator.abd(rso2);
        }
        this.cnrx = sFGUID;
        if (sFGUID == null) {
            return;
        }
        int n = this.cnrv.size();
        rso rso3 = (rso)this.MessageDelegator.aap(17973, this.GUID, sFGUID);
        rso3.cqwn = new String[n];
        rso3.cqwo = new SFGUID[n];
        rso3.cqwp = new int[n];
        int n2 = 0;
        for (rsn rsn2 : this.cnrv.values()) {
            rso3.cqwn[n2] = rsn2.cqwi == null ? "" : rsn2.cqwi;
            rso3.cqwo[n2] = rsn2.cqwh;
            rso3.cqwp[n2] = rsn2.cqwl;
            ++n2;
        }
        this.MessageDelegator.abd(rso3);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.cnsg > 0.0 && !this.cnsh && this.MessageDelegator.fcs().TotalTime >= this.cnsg) {
            this.wyn();
        }
        if (!this.cnry || !this.cnsc) {
            return;
        }
        if (this.MessageDelegator.fcs().TotalTime < this.cnsd) {
            return;
        }
        this.wyq();
    }

    private void aab(rss rss2) {
        SFGUID sFGUID = rss2.aej();
        if (sFGUID == null || !sFGUID.equals(this.qti)) {
            return;
        }
        this.cnry = rss2.cqxb;
        this.cnrz = rss2.cnra & rle.cnqt;
        this.cnsa = rss2.cnrb & 0xFF;
        this.cnsb = rle.cku(rss2.Description);
        this.wyp();
        this.wyq();
    }

    private void aab(rst rst2) {
        if (rst2.ajyf != 1 && rst2.ajyf != 3) {
            return;
        }
        if (!this.aab(rst2, rst2.stv)) {
            return;
        }
        if (rst2.ajyf == 3) {
            this.cnse.clear();
            this.wyo();
            return;
        }
        if (this.cgvo == null || this.cnsh || !rli.ezk(rst2.gbz)) {
            return;
        }
        this.cnsg = this.MessageDelegator.fcs().TotalTime + (double)rst2.gbz;
        this.wyo();
        this.abf(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_ROLL_STARTED, new nlg[]{new nly(this.cgvo), new nly(String.valueOf(rst2.gbz))});
    }

    private void wym() {
        if (this.cnsh || this.cgvo == null || this.qsx.isEmpty()) {
            return;
        }
        boolean bl = false;
        for (SFGUID sFGUID : this.qsx.keySet()) {
            if (this.cnse.contains(sFGUID)) continue;
            bl = true;
            if (this.cnsf.containsKey(sFGUID)) continue;
            return;
        }
        if (bl) {
            this.wyn();
        }
    }

    private void wyn() {
        this.cnsh = true;
        this.cnsg = 0.0;
        String string = this.cgvo == null ? "" : this.cgvo;
        List list = rli.ack(this.cnsf);
        int n = rli.ezj(rli.acj(this.cnsf));
        if (list.size() == 1) {
            this.cnse.add((SFGUID)list.get(0));
        }
        if (list.isEmpty()) {
            this.abf(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_ROLL_NONE, new nlg[]{new nly(string)});
            this.aaa(5, null, "", string, 1);
        } else if (list.size() == 1) {
            cqi cqi2 = (cqi)this.qsx.get(list.get(0));
            this.abf(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_ROLL_WINNER, new nlg[]{new nly(cqn.aaa(cqi2)), new nly(string), new nly(String.valueOf(n))});
            this.aaa(3, cqi2 == null ? null : cqi2.aek(), cqn.aaa(cqi2), string, n);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            for (SFGUID sFGUID : list) {
                stringBuilder.append(stringBuilder.length() == 0 ? "" : ", ").append(cqn.aaa((cqi)this.qsx.get(sFGUID)));
            }
            this.abf(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_ROLL_TIE, new nlg[]{new nly(stringBuilder.toString()), new nly(string), new nly(String.valueOf(n))});
            this.aaa(4, null, stringBuilder.toString(), string, n);
        }
        this.wyo();
    }

    private void wyo() {
        Object object;
        Object object22;
        int n = this.cnsg <= 0.0 ? 0 : (int)Math.max(1.0, Math.ceil(this.cnsg - this.MessageDelegator.fcs().TotalTime));
        ArrayList arrayList = ner.rzj();
        int n2 = 0;
        if (this.cnsh) {
            n2 = rli.ezj(rli.acj(this.cnsf));
            for (Object object22 : rli.ack(this.cnsf)) {
                Object object3 = (cqi)this.qsx.get(object22);
                if (object3 == null || ((cqi)object3).aek() == null) continue;
                arrayList.add(((cqi)object3).aek());
            }
        }
        ArrayList arrayList2 = ner.rzj();
        for (Object object3 : this.cnse) {
            object = (cqi)this.qsx.get(object3);
            if (object == null || ((cqi)object).aek() == null) continue;
            arrayList2.add(((cqi)object).aek());
        }
        object22 = this.gvb();
        for (int i = 0; i < ((SFGUID[])object22).length; ++i) {
            object = (rst)this.MessageDelegator.aap(17978, this.GUID, object22[i]);
            ((rst)object).ajyf = 2;
            ((rst)object).gbz = n;
            ((rst)object).aivu = this.cnsh;
            ((rst)object).cqxo = arrayList.toArray(new SFGUID[arrayList.size()]);
            ((rst)object).cqxp = n2;
            ((rst)object).cqxq = arrayList2.toArray(new SFGUID[arrayList2.size()]);
            this.MessageDelegator.abd((SFMessageBase)object);
        }
    }

    private void abf(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg[] nlgArray) {
        for (SFGUID sFGUID : this.qsx.keySet()) {
            euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
            euj2.aaf(sFChatConstants$ChatNotificationType);
            euj2.agbe = nlgArray;
            this.MessageDelegator.abc(euj2);
        }
    }

    private void wyp() {
        cqi cqi2;
        cqi cqi3 = cqi2 = this.qti == null ? null : (cqi)this.qsx.get(this.qti);
        if (cqi2 == null) {
            return;
        }
        SFGUID sFGUID = net.aal(this.GUID, cqi2.dcl, cqi2.aek().getObjectSpaceGUID());
        rss rss2 = (rss)this.MessageDelegator.aap(17974, this.GUID, sFGUID);
        rss2.cqxb = this.cnry;
        rss2.cnra = this.cnrz;
        rss2.cnrb = this.cnsa;
        rss2.Description = this.cnsb;
        this.MessageDelegator.abd(rss2);
    }

    private void wyq() {
        boolean bl;
        boolean bl2 = bl = this.cnry && !this.qsx.isEmpty();
        if (!bl && !this.cnsc) {
            return;
        }
        rsp rsp2 = (rsp)this.MessageDelegator.aap(17975, this.GUID, net.cxhv);
        rsp2.jik = this.GUID;
        if (!bl) {
            rsp2.ajyf = 2;
            this.cnsc = false;
        } else {
            rsp2.ajyf = 1;
            rsp2.cezd = this.qti == null ? "" : cqn.aaa((cqi)this.qsx.get(this.qti));
            rsp2.cgwf = this.qsx.size();
            rsp2.cnqz = this.fxo;
            rsp2.cnra = this.cnrz;
            rsp2.cnrb = this.cnsa;
            rsp2.Description = this.cnsb;
            rsp2.qtn = this.qtn;
            rsp2.fxx = this.fxx;
            this.cnsc = true;
            this.cnsd = this.MessageDelegator.fcs().TotalTime + 60.0;
        }
        this.MessageDelegator.abc(rsp2);
    }

    private void bvq(SFGUID sFGUID) {
        SFGUID sFGUID2 = rlh.aaa(this.vkp(), sFGUID, this.qti);
        if (sFGUID2 == null || sFGUID2.equals(this.qti)) {
            return;
        }
        this.qti = sFGUID2;
        if (this.cgvr != null) {
            this.vew();
        }
        this.veq();
    }

    private void aaa(gfz gfz2, SFGUID sFGUID) {
        cqi cqi2;
        cqi cqi3 = cqi2 = sFGUID == null ? null : (cqi)this.qsx.get(sFGUID);
        if (cqi2 == null) {
            return;
        }
        this.bsp(sFGUID);
        this.qsx.remove(sFGUID);
        this.aab(cqi2.ego(), this.qtj);
        this.aaa(cqi2, false);
        SFGUID sFGUID2 = net.aal(this.GUID, cqi2.dcl, cqi2.aek().getObjectSpaceGUID());
        this.avy(sFGUID2);
        SFGUID sFGUID3 = net.acu(net.boyy, cqi2.ego().getNodeID());
        this.abw(sFGUID3, cqi2.qsr);
        this.aaa(2, cqi2.aek(), cqn.aaa(cqi2), null);
        this.wah();
        this.bvp(sFGUID);
        this.bvn(sFGUID);
        this.vev();
        this.wyq();
        ggi ggi2 = (ggi)this.MessageDelegator.aap(17939, this.getGUID(), sFGUID);
        ggi2.agn = 2;
        this.MessageDelegator.abd(ggi2);
        this.qtk.remove(sFGUID);
        int n = this.qtk.size();
        for (int i = 0; i < n; ++i) {
            ggk ggk2 = (ggk)this.MessageDelegator.aap(17930, this.getGUID(), (SFGUID)this.qtk.get(i));
            ggk2.jik = this.GUID;
            ggk2.fxo = this.fxo;
            ggk2.fxn = this.qsx.size();
            ggk2.qtn = this.qtn;
            ggk2.fxx = this.fxx;
            this.MessageDelegator.abd(ggk2);
        }
        gfi gfi2 = (gfi)this.MessageDelegator.aap(17931, this.GUID, gfz2.ajbt);
        gfi2.aizz = gfz2.ajbt;
        gfi2.ajaa = sFGUID;
        gfi2.ajab = true;
        this.MessageDelegator.abd(gfi2);
        this.guz();
    }

    private boolean aab(SFMessageBase sFMessageBase, SFGUID sFGUID) {
        if (sFGUID == null || !sFGUID.equals(this.qti)) {
            return false;
        }
        SFGUID sFGUID2 = sFMessageBase.aej();
        if (sFGUID2 == null) {
            return false;
        }
        if (cqn.bvr(sFGUID2)) {
            return true;
        }
        cqi cqi2 = (cqi)this.qsx.get(this.qti);
        return cqi2 != null && cqi2.dcl == sFGUID2.getNodeID();
    }

    private static boolean bvr(SFGUID sFGUID) {
        return sFGUID != null && sFGUID.getNodeID() >= 0 && sFGUID.getNodeID() <= 1023;
    }
}

