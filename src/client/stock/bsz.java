// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class bsz
extends cgf
implements cgj {
    private btc mwc = new btc();
    private SFGUID mwd = null;
    private bsv mwe = null;
    private Map mwf = ner.rzk();
    private Map mwg = ner.rzk();
    private Map mwh = ner.rzk();
    private Map mwi = ner.rzk();
    private Map mwj = ner.rzk();
    private Map mwk = ner.rzk();
    private Map mwl = ner.rzk();
    private Map mwm = ner.rzk();
    private Map mwn = ner.rzk();
    private Map mwo = ner.rzk();
    private Map mwp = ner.rzk();
    private static final int mwq = 10;
    private static final int mwr = 20;
    private List mws = ner.dwb(20);
    private List mwt = ner.dwb(20);
    private Set mwu = ner.rzl();
    private Set mwv = ner.rzl();
    private double mww = -1.0;
    private int mwx = 0;
    public boolean mwy = false;
    public boolean mwz = false;
    public double mxa = 60.0;
    public static final double cjqw = 1.0;
    private Set chxm = ner.rzl();
    private double chxq = -1.0;
    private boolean mxb = false;

    public bsz() {
        this.mwe = new bsv();
        for (int i = 0; i < 20; ++i) {
            Set set2 = ner.rzl();
            this.mws.add(set2);
            bta bta2 = new bta(this);
            bta2.glp = -1.0;
            this.mwt.add(bta2);
        }
    }

    public void aou(SFGUID sFGUID) {
        this.mwu.add(sFGUID);
    }

    public void aov(SFGUID sFGUID) {
        this.mwu.remove(sFGUID);
    }

    public Map eyv() {
        return this.mwf;
    }

    public Set eyw() {
        return this.mwu;
    }

    public Set eyx() {
        return this.mwv;
    }

    public SFGUID ako(String string) {
        return (SFGUID)this.mwg.get(string);
    }

    public SFGUID akp(String string) {
        return (SFGUID)this.mwh.get(string.toLowerCase());
    }

    public int aow(SFGUID sFGUID) {
        bsy bsy2 = (bsy)this.mwf.get(sFGUID);
        if (bsy2 == null) {
            return 0;
        }
        return bsy2.getNodeID();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        int n;
        if (this.mwu.size() == 0) {
            return;
        }
        if (this.mwz) {
            for (n = 0; n < 10; ++n) {
                this.ayg(n);
            }
        }
        if (this.mwy) {
            for (n = 10; n < 20; ++n) {
                this.ayg(n);
            }
        }
        this.vjj();
    }

    @Override
    public void initialize() {
        super.initialize();
        this.eyy();
        this.mwe.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.mwe);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.eyz();
    }

    private void ayg(int n) {
        assert (this.mwt.get(n) != null);
        if (((bta)this.mwt.get((int)n)).glp > this.MessageDelegator.fcs().TotalTime) {
            return;
        }
        bta bta2 = (bta)this.mwt.get(n);
        double d = Math.max(this.mxa, 1.0);
        bta2.glp = this.MessageDelegator.fcs().TotalTime + d + Math.random() * d;
        assert (this.mws.get(n) != null);
        if (((Set)this.mws.get(n)).isEmpty()) {
            return;
        }
        Set set2 = (Set)this.mws.get(n);
        for (SFGUID sFGUID : set2) {
            this.aox(sFGUID);
        }
    }

    private void vjj() {
        if (this.chxm.isEmpty()) {
            return;
        }
        double d = this.MessageDelegator.fcs().TotalTime;
        if (d < this.chxq) {
            return;
        }
        this.chxq = d + Math.max(this.mxa, 1.0);
        for (SFGUID sFGUID : this.chxm) {
            this.aox(sFGUID);
        }
    }

    private void aox(SFGUID sFGUID) {
        Object object;
        if (this.mxb) {
            object = (bsy)this.mwf.get(sFGUID);
            assert (object != null);
            if (((bsy)object).eys()) {
                return;
            }
            ((bsy)object).ajn(true);
        }
        object = (gvs)this.MessageDelegator.aap(11076, this.getGUID(), sFGUID);
        ((gvs)object).acom = true;
        this.MessageDelegator.abd((SFMessageBase)object);
    }

    private void aaa(gvt gvt2) {
        bsy bsy2 = (bsy)this.mwf.get(gvt2.aej());
        if (bsy2 == null) {
            return;
        }
        bsy2.ajn(false);
        if (gvt2.Position != null && !gvt2.Position.equals(bsy2.eyr())) {
            bsy2.ada(gvt2.Position);
            this.aaa(bsy2);
        }
    }

    private void aaa(bsy bsy2) {
        Iterator iterator = this.mwu.iterator();
        while (iterator.hasNext()) {
            SFObject sFObject = this.MessageDelegator.aad((SFGUID)iterator.next());
            if (sFObject == null || !(sFObject instanceof buq)) continue;
            ((buq)sFObject).aae(bsy2);
        }
    }

    private void aab(bsy bsy2) {
        if (bsy2 == null) {
            return;
        }
        Iterator iterator = this.mwu.iterator();
        while (iterator.hasNext()) {
            SFObject sFObject = this.MessageDelegator.aad((SFGUID)iterator.next());
            if (sFObject == null || !(sFObject instanceof buq)) continue;
            ((buq)sFObject).aaf(bsy2);
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        if (sFMiddlewareMessage.log() == 270) {
            return;
        }
        super.receiveMiddlewareMessage(sFMiddlewareMessage);
    }

    void aag(gxy gxy2) {
        this.aoy(gxy2.akcl);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11075: {
                this.aaa((gwr)sFMessageBase);
                break;
            }
            case 11077: {
                this.aaa((gvt)sFMessageBase);
                break;
            }
            case 11059: {
                this.aab((gwe)sFMessageBase);
                break;
            }
            case 11034: {
                this.aag((gxy)sFMessageBase);
                break;
            }
            case 12813: {
                this.aac((erz)sFMessageBase);
                break;
            }
            case 6159: {
                this.aaa((gon)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void aab(gwe gwe2) {
        if (gwe2.ajzi) {
            this.mwv.add(gwe2.ajzh.NodeID);
        } else {
            Map.Entry entry2;
            this.mwv.remove(gwe2.ajzh.NodeID);
            Set set2 = ner.rzl();
            for (Map.Entry entry2 : this.mwf.entrySet()) {
                SFGUID sFGUID = (SFGUID)entry2.getKey();
                if (sFGUID.getNodeID() != gwe2.ajzh.NodeID) continue;
                set2.add(sFGUID);
            }
            entry2 = set2.iterator();
            while (entry2.hasNext()) {
                this.aoy((SFGUID)entry2.next());
            }
        }
    }

    private void eyy() {
        this.mwd = this.getGUID();
        gwq gwq2 = (gwq)this.MessageDelegator.aap(11074, this.getGUID(), net.aagg);
        gwq2.ajzt = true;
        gwq2.dhk = this.mwd;
        this.MessageDelegator.abd(gwq2);
    }

    private void eyz() {
        if (this.mwd == null) {
            return;
        }
        gwq gwq2 = (gwq)this.MessageDelegator.aap(11074, this.getGUID(), net.aagg);
        gwq2.ajzt = false;
        gwq2.dhk = this.mwd;
        this.MessageDelegator.abd(gwq2);
        this.mwd = null;
    }

    private void aac(bsy bsy2) {
        if (bsy2 == null) {
            return;
        }
        if (bsy2.getType() != 0) {
            return;
        }
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), bsy2.eyp());
        ery2.avf(false);
        this.MessageDelegator.abd(ery2);
    }

    private void aac(erz erz2) {
        bsy bsy2 = (bsy)this.mwf.get(erz2.aej());
        if (bsy2 == null) {
            return;
        }
        bsy2.akm(SFDarkfallConstants.aal(erz2.axu()) + " " + SFDarkfallConstants.aau(erz2.axw()));
        bsy2.aye(erz2.axu());
        bsy2.ayf(erz2.axw());
        bsy2.setNodeID(erz2.axt());
    }

    private void aaa(gon gon2) {
        if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.uco)) {
            if (gon2.ResourceType == SFResourceConstants.uxb) {
                this.mwc.myg = gon2.ajmv ? ++this.mwc.myg : --this.mwc.myg;
            } else if (gon2.ResourceType == SFResourceConstants.uxe) {
                this.mwc.mye = gon2.ajmv ? ++this.mwc.mye : --this.mwc.mye;
            } else if (gon2.ResourceType == SFResourceConstants.uxc) {
                this.mwc.myc = gon2.ajmv ? ++this.mwc.myc : --this.mwc.myc;
            } else if (gon2.ResourceType == SFResourceConstants.uxd) {
                this.mwc.myd = gon2.ajmv ? ++this.mwc.myd : --this.mwc.myd;
            } else if (gon2.ResourceType == SFResourceConstants.uxf) {
                this.mwc.myf = gon2.ajmv ? ++this.mwc.myf : --this.mwc.myf;
            } else {
                this.mwc.myh = gon2.ajmv ? ++this.mwc.myh : --this.mwc.myh;
            }
            btb btb2 = (btb)this.mwn.get(gon2.aej().getNodeID());
            if (btb2 == null) {
                btb2 = new btb(this);
                this.mwn.put(gon2.aej().getNodeID(), btb2);
            }
            if (gon2.ajmv) {
                ++btb2.mxe;
                ++btb2.mxd;
            } else {
                --btb2.mxe;
            }
        } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.utv)) {
            if (gon2.ResourceType == SFResourceConstants.uwb) {
                this.mwc.mxx = gon2.ajmv ? ++this.mwc.mxx : --this.mwc.mxx;
            } else if (gon2.ResourceType == SFResourceConstants.uwd) {
                this.mwc.mxy = gon2.ajmv ? ++this.mwc.mxy : --this.mwc.mxy;
            } else if (gon2.ResourceType == SFResourceConstants.uwf) {
                this.mwc.mxz = gon2.ajmv ? ++this.mwc.mxz : --this.mwc.mxz;
            } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.utp)) {
                this.mwc.mya = gon2.ajmv ? ++this.mwc.mya : --this.mwc.mya;
            } else {
                this.mwc.myb = gon2.ajmv ? ++this.mwc.myb : --this.mwc.myb;
            }
            btb btb3 = (btb)this.mwo.get(gon2.aej().getNodeID());
            if (btb3 == null) {
                btb3 = new btb(this);
                this.mwo.put(gon2.aej().getNodeID(), btb3);
            }
            if (gon2.ajmv) {
                ++btb3.mxe;
                ++btb3.mxd;
            } else {
                --btb3.mxe;
            }
        } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.utq)) {
            if (gon2.ResourceType == SFResourceConstants.uwh) {
                this.mwc.mxs = gon2.ajmv ? ++this.mwc.mxs : --this.mwc.mxs;
            } else if (gon2.ResourceType == SFResourceConstants.uwi) {
                this.mwc.mxt = gon2.ajmv ? ++this.mwc.mxt : --this.mwc.mxt;
            } else if (gon2.ResourceType == SFResourceConstants.uwj) {
                this.mwc.mxu = gon2.ajmv ? ++this.mwc.mxu : --this.mwc.mxu;
            } else if (gon2.ResourceType == SFResourceConstants.uwk) {
                this.mwc.mxv = gon2.ajmv ? ++this.mwc.mxv : --this.mwc.mxv;
            } else {
                this.mwc.mxw = gon2.ajmv ? ++this.mwc.mxw : --this.mwc.mxw;
            }
            btb btb4 = (btb)this.mwl.get(gon2.aej().getNodeID());
            if (btb4 == null) {
                btb4 = new btb(this);
                this.mwl.put(gon2.aej().getNodeID(), btb4);
            }
            if (gon2.ajmv) {
                ++btb4.mxe;
                ++btb4.mxd;
            } else {
                --btb4.mxe;
            }
        } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.uub)) {
            if (gon2.ResourceType == SFResourceConstants.uwl) {
                this.mwc.mxf = gon2.ajmv ? ++this.mwc.mxf : --this.mwc.mxf;
            } else if (gon2.ResourceType == SFResourceConstants.uwm) {
                this.mwc.mxg = gon2.ajmv ? ++this.mwc.mxg : --this.mwc.mxg;
            } else if (gon2.ResourceType == SFResourceConstants.uwn) {
                this.mwc.mxh = gon2.ajmv ? ++this.mwc.mxh : --this.mwc.mxh;
            } else if (gon2.ResourceType == SFResourceConstants.uwo) {
                this.mwc.mxi = gon2.ajmv ? ++this.mwc.mxi : --this.mwc.mxi;
            } else if (gon2.ResourceType == SFResourceConstants.uwp) {
                this.mwc.mxj = gon2.ajmv ? ++this.mwc.mxj : --this.mwc.mxj;
            } else if (gon2.ResourceType == SFResourceConstants.uwq) {
                this.mwc.mxk = gon2.ajmv ? ++this.mwc.mxk : --this.mwc.mxk;
            } else if (gon2.ResourceType == SFResourceConstants.uwr) {
                this.mwc.mxl = gon2.ajmv ? ++this.mwc.mxl : --this.mwc.mxl;
            } else if (gon2.ResourceType == SFResourceConstants.uws) {
                this.mwc.mxm = gon2.ajmv ? ++this.mwc.mxm : --this.mwc.mxm;
            } else if (gon2.ResourceType == SFResourceConstants.uwt) {
                this.mwc.mxn = gon2.ajmv ? ++this.mwc.mxn : --this.mwc.mxn;
            } else if (gon2.ResourceType == SFResourceConstants.uwu) {
                this.mwc.mxo = gon2.ajmv ? ++this.mwc.mxo : --this.mwc.mxo;
            } else if (gon2.ResourceType == SFResourceConstants.uwv) {
                this.mwc.mxp = gon2.ajmv ? ++this.mwc.mxp : --this.mwc.mxp;
            } else if (gon2.ResourceType == SFResourceConstants.uww) {
                this.mwc.mxq = gon2.ajmv ? ++this.mwc.mxq : --this.mwc.mxq;
            } else {
                this.mwc.mxr = gon2.ajmv ? ++this.mwc.mxr : --this.mwc.mxr;
            }
            btb btb5 = (btb)this.mwm.get(gon2.aej().getNodeID());
            if (btb5 == null) {
                btb5 = new btb(this);
                this.mwm.put(gon2.aej().getNodeID(), btb5);
            }
            if (gon2.ajmv) {
                ++btb5.mxe;
                ++btb5.mxd;
            } else {
                --btb5.mxe;
            }
        } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.ufd)) {
            if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.ufe)) {
                this.mwc.myi = gon2.ajmv ? ++this.mwc.myi : --this.mwc.myi;
            } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.uff)) {
                this.mwc.myj = gon2.ajmv ? ++this.mwc.myj : --this.mwc.myj;
            } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.ufg)) {
                this.mwc.myk = gon2.ajmv ? ++this.mwc.myk : --this.mwc.myk;
            } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.ufh)) {
                this.mwc.myl = gon2.ajmv ? ++this.mwc.myl : --this.mwc.myl;
            } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.ufi)) {
                this.mwc.mym = gon2.ajmv ? ++this.mwc.mym : --this.mwc.mym;
            } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.ufj)) {
                this.mwc.myn = gon2.ajmv ? ++this.mwc.myn : --this.mwc.myn;
            } else {
                this.mwc.myo = gon2.ajmv ? ++this.mwc.myo : --this.mwc.myo;
            }
            btb btb6 = (btb)this.mwp.get(gon2.aej().getNodeID());
            if (btb6 == null) {
                btb6 = new btb(this);
                this.mwp.put(gon2.aej().getNodeID(), btb6);
            }
            if (gon2.ajmv) {
                ++btb6.mxe;
                ++btb6.mxd;
            } else {
                --btb6.mxe;
            }
        } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.veg)) {
            if (gon2.ResourceType == SFResourceConstants.ven) {
                this.mwc.myu = gon2.ajmv ? ++this.mwc.myu : --this.mwc.myu;
            } else if (gon2.ResourceType == SFResourceConstants.veo) {
                this.mwc.myv = gon2.ajmv ? ++this.mwc.myv : --this.mwc.myv;
            } else if (gon2.ResourceType == SFResourceConstants.vep) {
                this.mwc.myw = gon2.ajmv ? ++this.mwc.myw : --this.mwc.myw;
            } else if (gon2.ResourceType == SFResourceConstants.veq) {
                this.mwc.myx = gon2.ajmv ? ++this.mwc.myx : --this.mwc.myx;
            } else {
                this.mwc.myy = gon2.ajmv ? ++this.mwc.myy : --this.mwc.myy;
            }
        } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.veh)) {
            if (gon2.ResourceType == SFResourceConstants.ver) {
                this.mwc.myp = gon2.ajmv ? ++this.mwc.myp : --this.mwc.myp;
            } else if (gon2.ResourceType == SFResourceConstants.ves) {
                this.mwc.myq = gon2.ajmv ? ++this.mwc.myq : --this.mwc.myq;
            } else if (gon2.ResourceType == SFResourceConstants.vet) {
                this.mwc.myr = gon2.ajmv ? ++this.mwc.myr : --this.mwc.myr;
            } else if (gon2.ResourceType == SFResourceConstants.veu) {
                this.mwc.mys = gon2.ajmv ? ++this.mwc.mys : --this.mwc.mys;
            } else {
                this.mwc.myt = gon2.ajmv ? ++this.mwc.myt : --this.mwc.myt;
            }
        } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.vde)) {
            if (gon2.ResourceType == SFResourceConstants.vev) {
                this.mwc.myz = gon2.ajmv ? ++this.mwc.myz : --this.mwc.myz;
            } else {
                this.mwc.mzb = gon2.ajmv ? ++this.mwc.mzb : --this.mwc.mzb;
            }
        } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.vdf)) {
            if (gon2.ResourceType == SFResourceConstants.vey) {
                this.mwc.mza = gon2.ajmv ? ++this.mwc.mza : --this.mwc.mza;
            } else {
                this.mwc.mzb = gon2.ajmv ? ++this.mwc.mzb : --this.mwc.mzb;
            }
        } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.urw)) {
            if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.usn)) {
                this.mwc.mze = gon2.ajmv ? ++this.mwc.mze : --this.mwc.mze;
            } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.usg)) {
                this.mwc.mzf = gon2.ajmv ? ++this.mwc.mzf : --this.mwc.mzf;
            } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.usu)) {
                this.mwc.mzd = gon2.ajmv ? ++this.mwc.mzd : --this.mwc.mzd;
            } else if (gon2.ResourceType == SFResourceConstants.ury || gon2.ResourceType == SFResourceConstants.urz) {
                this.mwc.mzc = gon2.ajmv ? ++this.mwc.mzc : --this.mwc.mzc;
            } else if (gon2.ResourceType == SFResourceConstants.usb) {
                this.mwc.mzg = gon2.ajmv ? ++this.mwc.mzg : --this.mwc.mzg;
            } else if (gon2.ResourceType == SFResourceConstants.usc) {
                this.mwc.mzh = gon2.ajmv ? ++this.mwc.mzh : --this.mwc.mzh;
            } else {
                this.mwc.mzi = gon2.ajmv ? ++this.mwc.mzi : --this.mwc.mzi;
            }
        } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.uxq)) {
            this.mwc.mzk = gon2.ajmv ? ++this.mwc.mzk : --this.mwc.mzk;
        } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.vgb)) {
            this.mwc.mzj = gon2.ajmv ? ++this.mwc.mzj : --this.mwc.mzj;
        }
        if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.ujv)) {
            if (gon2.ResourceType == SFResourceConstants.ujy) {
                this.mwc.mzm = gon2.ajmv ? ++this.mwc.mzm : --this.mwc.mzm;
            }
        } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.vei)) {
            if (gon2.ResourceType == SFResourceConstants.vdj) {
                this.mwc.mzn = gon2.ajmv ? ++this.mwc.mzn : --this.mwc.mzn;
            }
        } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.vdo)) {
            this.mwc.mzo = gon2.ajmv ? ++this.mwc.mzo : --this.mwc.mzo;
        } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.vdr)) {
            this.mwc.mzp = gon2.ajmv ? ++this.mwc.mzp : --this.mwc.mzp;
        } else if (gon2.ResourceType == SFResourceConstants.vee) {
            this.mwc.mzq = gon2.ajmv ? ++this.mwc.mzq : --this.mwc.mzq;
        } else if (gon2.ResourceType == SFResourceConstants.vef) {
            this.mwc.mzr = gon2.ajmv ? ++this.mwc.mzr : --this.mwc.mzr;
        } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.vel)) {
            this.mwc.mzs = gon2.ajmv ? ++this.mwc.mzs : --this.mwc.mzs;
        } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.vfk)) {
            this.mwc.mzt = gon2.ajmv ? ++this.mwc.mzt : --this.mwc.mzt;
        } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.vfj)) {
            this.mwc.mzu = gon2.ajmv ? ++this.mwc.mzu : --this.mwc.mzu;
        } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.uxx)) {
            if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.uxw)) {
                this.mwc.mzw = gon2.ajmv ? ++this.mwc.mzw : --this.mwc.mzw;
            } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.uxt)) {
                this.mwc.mzv = gon2.ajmv ? ++this.mwc.mzv : --this.mwc.mzv;
            } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.uxz)) {
                this.mwc.mzx = gon2.ajmv ? ++this.mwc.mzx : --this.mwc.mzx;
            } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.uya)) {
                this.mwc.mzy = gon2.ajmv ? ++this.mwc.mzy : --this.mwc.mzy;
            } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.uyb)) {
                this.mwc.mzz = gon2.ajmv ? ++this.mwc.mzz : --this.mwc.mzz;
            } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.uxp)) {
                this.mwc.naa = gon2.ajmv ? ++this.mwc.naa : --this.mwc.naa;
            } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.uxv)) {
                this.mwc.nab = gon2.ajmv ? ++this.mwc.nab : --this.mwc.nab;
            } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.uxj)) {
                this.mwc.nac = gon2.ajmv ? ++this.mwc.nac : --this.mwc.nac;
            } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.uuf)) {
                this.mwc.nad = gon2.ajmv ? ++this.mwc.nad : --this.mwc.nad;
            } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.uum)) {
                this.mwc.nae = gon2.ajmv ? ++this.mwc.nae : --this.mwc.nae;
            } else if (SFGamelogicInfo.sby().adz(gon2.ResourceType, SFResourceConstants.umm)) {
                if (gon2.ResourceType == SFResourceConstants.umn) {
                    this.mwc.naf = gon2.ajmv ? ++this.mwc.naf : --this.mwc.naf;
                } else if (gon2.ResourceType == SFResourceConstants.umo) {
                    this.mwc.nag = gon2.ajmv ? ++this.mwc.nag : --this.mwc.nag;
                } else if (gon2.ResourceType == SFResourceConstants.ump) {
                    this.mwc.nah = gon2.ajmv ? ++this.mwc.nah : --this.mwc.nah;
                } else if (gon2.ResourceType == SFResourceConstants.ums) {
                    this.mwc.nai = gon2.ajmv ? ++this.mwc.nai : --this.mwc.nai;
                } else if (gon2.ResourceType == SFResourceConstants.umt) {
                    this.mwc.naj = gon2.ajmv ? ++this.mwc.naj : --this.mwc.naj;
                } else if (gon2.ResourceType == SFResourceConstants.umq) {
                    this.mwc.nak = gon2.ajmv ? ++this.mwc.nak : --this.mwc.nak;
                }
            }
        } else {
            this.mwc.nal = gon2.ajmv ? ++this.mwc.nal : --this.mwc.nal;
        }
    }

    private bsy aoy(SFGUID sFGUID) {
        bsy bsy2 = (bsy)this.mwf.remove(sFGUID);
        if (bsy2 == null) {
            return null;
        }
        this.chxm.remove(sFGUID);
        if (bsy2.getType() == 0) {
            this.apc(bsy2.eyp());
        } else if (bsy2.getType() == 1) {
            this.apd(bsy2.eyp());
        } else if (bsy2.getType() == 2) {
            this.ape(bsy2.eyp());
        }
        this.mwg.remove(bsy2.aen());
        if (bsy2.awb() != null) {
            this.mwh.remove(bsy2.awb().toLowerCase());
        }
        for (int i = 0; i < 20 && !((Set)this.mws.get(i)).remove(bsy2.eyp()); ++i) {
        }
        this.aab(bsy2);
        return bsy2;
    }

    private void aad(bsy bsy2) {
        if (bsy2 == null) {
            nhv.aav(5, "SFPlayerInfoSensorManager", "addPlayer() Sensor = null");
            return;
        }
        this.mwf.put(bsy2.eyp(), bsy2);
        this.mwg.put(bsy2.aen(), bsy2.eyp());
        if (bsy2.awb() != null) {
            this.mwh.put(bsy2.awb().toLowerCase(), bsy2.eyp());
        }
        this.aac(bsy2);
        if (bsy2.getType() == 0) {
            this.aoz(bsy2.eyp());
        } else if (bsy2.getType() == 1) {
            this.apa(bsy2.eyp());
        } else if (bsy2.getType() == 2) {
            this.apb(bsy2.eyp());
        }
        if (bsy2.getType() == 4 || bsy2.getType() == 5 || bsy2.getType() == 7) {
            this.chxm.add(bsy2.eyp());
        }
        int n = -1;
        if (bsy2.getType() == 0) {
            n = 0;
        }
        if (bsy2.getType() == 1) {
            n = 10;
        }
        if (n < 0) {
            return;
        }
        ((Set)this.mws.get(n + this.mwx)).add(bsy2.eyp());
        ++this.mwx;
        if (this.mwx == 10) {
            this.mwx = 0;
        }
    }

    private void aoz(SFGUID sFGUID) {
        btb btb2 = (btb)this.mwi.get(sFGUID.getNodeID());
        if (btb2 == null) {
            btb2 = new btb(this);
            this.mwi.put(sFGUID.getNodeID(), btb2);
        }
        ++btb2.mxe;
        ++btb2.mxd;
    }

    private void apa(SFGUID sFGUID) {
        btb btb2 = (btb)this.mwj.get(sFGUID.getNodeID());
        if (btb2 == null) {
            btb2 = new btb(this);
            this.mwj.put(sFGUID.getNodeID(), btb2);
        }
        ++btb2.mxe;
        ++btb2.mxd;
    }

    private void apb(SFGUID sFGUID) {
        btb btb2 = (btb)this.mwk.get(sFGUID.getNodeID());
        if (btb2 == null) {
            btb2 = new btb(this);
            this.mwj.put(sFGUID.getNodeID(), btb2);
        }
        ++btb2.mxe;
        ++btb2.mxd;
    }

    private void apc(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFPlayerInfoSensorManager", "removePlayerFromNodeList() PSOGUID == null");
            return;
        }
        btb btb2 = (btb)this.mwi.get(sFGUID.getNodeID());
        if (btb2 == null) {
            nhv.aav(5, "SFPlayerInfoSensorManager", "removePlayerFromNodeList() Can't find the node: " + String.valueOf(sFGUID));
            return;
        }
        --btb2.mxe;
    }

    private void apd(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFPlayerInfoSensorManager", "removeAIFromNodeList() PSOGUID == null");
            return;
        }
        btb btb2 = (btb)this.mwj.get(sFGUID.getNodeID());
        if (btb2 == null) {
            nhv.aav(5, "SFPlayerInfoSensorManager", "removeAIFromNodeList() Can't find the node: " + String.valueOf(sFGUID));
            return;
        }
        --btb2.mxe;
    }

    private void ape(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFPlayerInfoSensorManager", "removeSpawnFromNodeList() PSOGUID == null");
            return;
        }
        btb btb2 = (btb)this.mwk.get(sFGUID.getNodeID());
        if (btb2 == null) {
            nhv.aav(5, "SFPlayerInfoSensorManager", "removeSpawnFromNodeList() Can't find the node: " + String.valueOf(sFGUID));
            return;
        }
        --btb2.mxe;
    }

    private void aaa(gwr gwr2) {
        if (gwr2.ajzu) {
            assert (gwr2.ajzx != null);
            assert (gwr2.ajzw != null);
            assert (gwr2.ajzv != null);
            assert (gwr2.ajzx.length == gwr2.ajzw.length);
            assert (gwr2.ajzx.length == gwr2.ajzv.length);
            for (int i = 0; i < gwr2.ajzw.length; ++i) {
                bsy bsy2 = new bsy();
                bsy2.aaz(gwr2.ajzx[i]);
                bsy2.akn(gwr2.ajzw[i]);
                bsy2.akm(gwr2.ajzy[i]);
                bsy2.aot(gwr2.ajzv[i]);
                bsy2.ada(new SFVector3());
                bsy2.setType(gwr2.Type);
                this.aad(bsy2);
                this.mwe.aaj(gwr2.ajzx[i], gwr2.ajzv[i].getObjectSpaceGUID());
            }
        } else {
            assert (gwr2.ajzv != null);
            for (int i = 0; i < gwr2.ajzv.length; ++i) {
                bsy bsy3 = this.aoy(gwr2.ajzv[i]);
                if (bsy3 != null) continue;
            }
        }
    }

    public final btc eza() {
        return this.mwc;
    }

    public final Map ezb() {
        return this.mwi;
    }

    public final Map ezc() {
        return this.mwj;
    }

    public final Map ezd() {
        return this.mwk;
    }

    public final Map eze() {
        return this.mwl;
    }

    public final Map ezf() {
        return this.mwm;
    }

    public final Map ezg() {
        return this.mwn;
    }

    public final Map ezh() {
        return this.mwo;
    }

    public final Map ezi() {
        return this.mwp;
    }
}

