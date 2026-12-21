// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.input.gamelogic.SFGamelogicActionHandler;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class chd
extends cgf
implements cgj {
    private static final float pah = 0.1f;
    private SFGUID dho = null;
    private SFGUID nla = null;
    private int ResourceType = 0;
    private int pai = 0;
    private float paj = 0.0f;
    private SFVector3 Position = null;
    private ngt[] pak = null;
    private SFGUID jih = null;
    private final List pal = ner.dwb(3);
    private boolean pam = false;
    private boolean pan = false;
    private boolean pao = false;
    private boolean pap = false;
    private boolean paq = false;
    private final int[] par;
    private final int[] pas;
    private final int[] pat;
    private final int[] pau;
    private final int[] pav;
    private final int[] paw;
    private final int[] pax;
    private final int[] pay;
    private final int[] paz;
    private final int[] pba;
    private cht pbb = null;
    private boolean pbc = false;
    private float pbd = 0.0f;
    private DecimalFormat pbe = null;
    private final SFListItemTree pbf = SFGamelogicInfo.sby();
    private int pbg = 0;
    private int pbh = 0;
    private SFGUID pbi = null;
    private boolean pbj = false;
    private SFGUID eiy;
    private SFGUID pbk = null;
    private float azgj = 0.0f;
    private double azgk = 0.0;
    private double azgl = 0.0;
    private static final double azgm = 2.0;
    private SFGUID azgn = null;

    public static int[] wwl() {
        return new int[]{1328, 9744, 9872, 9873, 1344, 9891, 9883, 9889};
    }

    public chd() {
        this.par = new int[1];
        this.par[0] = 1328;
        this.pas = new int[9];
        this.pas[0] = 1328;
        this.pas[1] = 2512;
        this.pas[2] = 1104;
        this.pas[3] = 640;
        this.pas[4] = 624;
        this.pas[5] = 704;
        this.pas[6] = 1232;
        this.pas[7] = 1234;
        this.pas[8] = 10368;
        this.pat = new int[2];
        this.pat[0] = 1328;
        this.pat[1] = 2512;
        this.paw = new int[6];
        this.paw[0] = 1328;
        this.paw[1] = 352;
        this.paw[2] = SFAttributeTypes.aan(352, 2);
        this.paw[3] = 12880;
        this.paw[4] = 12896;
        this.paw[5] = 12912;
        this.pax = new int[5];
        this.pax[0] = 1328;
        this.pax[1] = 352;
        this.pax[2] = SFAttributeTypes.aan(352, 2);
        this.pax[3] = 9584;
        this.pax[4] = 9600;
        this.pau = new int[7];
        this.pau[0] = 1328;
        this.pau[1] = 352;
        this.pau[2] = SFAttributeTypes.aan(352, 2);
        this.pau[3] = 4066;
        this.pau[4] = 4067;
        this.pau[5] = 4068;
        this.pau[6] = 4069;
        this.pav = new int[8];
        this.pav[0] = 1328;
        this.pav[1] = 352;
        this.pav[2] = SFAttributeTypes.aan(352, 2);
        this.pav[3] = 12800;
        this.pav[4] = 12816;
        this.pav[5] = 11136;
        this.pav[6] = 12832;
        this.pav[7] = 12864;
        this.pay = chd.wwl();
        Set set2 = bsb.mru.keySet();
        int n = 6;
        this.paz = new int[n + set2.size()];
        this.paz[0] = 1296;
        this.paz[1] = 1312;
        this.paz[2] = 352;
        this.paz[3] = SFAttributeTypes.aan(352, 2);
        this.paz[4] = 11104;
        this.paz[5] = 9843;
        Iterator iterator = set2.iterator();
        for (int i = 0; i < set2.size(); ++i) {
            this.paz[n + i] = (Integer)iterator.next();
        }
        this.pba = new int[2];
        this.pba[0] = 1328;
        this.pba[1] = 1392;
        this.pbe = new DecimalFormat("###0.0");
        this.pbe.setMaximumFractionDigits(1);
        this.pbe.setMaximumIntegerDigits(4);
    }

    public SFGUID cwn() {
        return this.dho;
    }

    public SFGUID dop() {
        return this.nla;
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public float fvy() {
        return this.paj;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.pap && this.pan && this.pao) {
            if (this.dft(this.ResourceType) && !Objects.equals(this.dho, this.azgn)) {
                this.azgj = 0.0f;
                this.azgl = 0.0;
                this.azgn = this.dho;
            }
            afm[] afmArray = this.bpj();
            this.aag(afmArray);
            this.pap = false;
        } else if (this.pbc) {
            this.fwi();
            this.pbc = false;
        }
        if (this.pan && this.pao && this.dft(this.ResourceType) && sFGameTime.TotalTime >= this.azgl) {
            this.pjm();
            this.azgl = sFGameTime.TotalTime + 2.0;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public ngt fvz() {
        if (this.pak == null) {
            return null;
        }
        for (ngt ngt2 : this.pak) {
            if (ngt2.saj.equals(net.boys)) {
                if (this.pbf.adz(ngt2.ResourceType, SFResourceConstants.vbj)) continue;
                ngt2 = ngt2.sgb();
                ngt2.saj = ngt2.GUID;
                ngt2.nla = net.boys;
                return ngt2;
            } else {
                SFGUID sFGUID = this.auk(ngt2.saj);
                if (sFGUID == null) {
                    if (!SFResourceConstants.bqv(ngt2.ResourceType)) return null;
                    ngt2 = ngt2.sgb();
                    ngt2.saj = ngt2.GUID;
                    ngt2.nla = net.boys;
                    return ngt2;
                } else {
                    ngt2.nla = sFGUID;
                }
            }
            return ngt2;
        }
        return null;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.pbb = (cht)this.MessageDelegator.aad(net.bpbm);
        if (this.pbb == null) {
            nhv.aav(5, "SFObjectInfoAssembler", "initialize() TitleCollectionManager was not found.");
        }
    }

    public void fwa() {
        if (this.dho == null) {
            return;
        }
        this.fwg();
        chn.fxa().fwg();
        this.fwh();
    }

    public void aaa(ngt ngt2, ngt[] ngtArray) {
        assert (ngt2 != null);
        assert (ngtArray != null);
        assert (ngtArray.length > 0);
        assert (ngt2.GUID != null);
        assert (ngt2.saj != null);
        assert (ngt2.Position != null);
        if (this.dho != null) {
            if (this.nla != null && this.jih != null) {
                this.fwj();
            }
            if (this.pbk != null) {
                this.fwc();
            }
            this.fwg();
            chn.fxa().fwg();
        }
        if (ngt2.saj.equals(net.boys)) {
            this.dho = ngt2.GUID;
            this.nla = net.boys;
            this.pai = this.ResourceType = ngt2.ResourceType;
            this.paj = ngt2.avy;
            this.Position = ngt2.Position;
            this.pak = ngtArray;
            chn.fxa().dho = this.dho;
            chn.fxa().nla = this.nla;
            this.pam = SFResourceConstants.buz(this.ResourceType);
            if (this.pam) {
                this.paq = this.fwf();
                this.pap = true;
                if (SFResourceConstants.bsy(this.ResourceType) && this.pbj) {
                    this.fwb();
                }
                this.pan = true;
                this.pao = true;
            } else {
                this.fwh();
            }
        } else {
            this.dho = ngt2.GUID;
            this.nla = null;
            this.pai = this.ResourceType = ngt2.ResourceType;
            this.paj = ngt2.avy;
            this.Position = ngt2.Position;
            this.pak = ngtArray;
            chn.fxa().dho = this.dho;
            this.pam = SFResourceConstants.buz(this.ResourceType);
            if (!this.pam) {
                this.fwh();
                return;
            }
            this.paq = this.fwf();
            this.nla = this.fwe();
            if (this.nla == null) {
                if (SFResourceConstants.bqv(this.ResourceType)) {
                    this.nla = net.boys;
                }
                this.pap = true;
                this.pan = true;
                this.pao = true;
            } else {
                this.fwd();
            }
        }
    }

    private void fwb() {
        this.pbk = this.dho;
        hfp hfp2 = (hfp)this.MessageDelegator.aap(8199, this.GUID, this.eiy);
        hfp2.dho = this.dho;
        hfp2.ResourceType = this.ResourceType;
        this.MessageDelegator.abd(hfp2);
    }

    private void fwc() {
        hft hft2 = (hft)this.MessageDelegator.aap(8200, this.GUID, this.eiy);
        hft2.dho = this.pbk;
        this.MessageDelegator.abd(hft2);
        this.pbk = null;
    }

    public void aip(SFGUID sFGUID) {
        this.eiy = sFGUID;
    }

    private void aaa(gog gog2) {
        this.pbh = gog2.ajmq;
        this.pbg = gog2.ajmr;
        this.pan = true;
        this.pap = true;
    }

    public void aab(ngt ngt2, ngt[] ngtArray) {
        assert (ngt2 != null);
        assert (ngtArray != null);
        assert (ngtArray.length > 0);
        assert (this.paj >= 0.0f);
        assert (ngt2.Position != null);
        if (this.nla == null) {
            this.nla = this.fwe();
            if (this.nla != null) {
                this.fwd();
                return;
            }
        }
        if (this.paj == ngt2.avy) {
            return;
        }
        this.paj = ngt2.avy;
        this.Position = ngt2.Position;
        this.pak = ngtArray;
        boolean bl = this.fwf();
        if (this.pam && this.paq != bl) {
            this.paq = bl;
            this.pap = true;
        } else if (Math.abs(this.paj - this.pbd) > 0.1f) {
            this.pbc = true;
        }
    }

    public void aaa(chs chs2) {
        assert (chs2 != null);
        if (SFResourceConstants.buq(this.ResourceType)) {
            this.aah(9712, chs2.FirstName);
            this.aah(9728, chs2.LastName);
            if (chs2.fjk != null) {
                this.aah(9744, chs2.fjk);
                this.aah(9776, chs2.han);
            }
            if (chs2.hao != null) {
                this.aah(9808, chs2.hao);
            }
            if (chs2.hap != null) {
                this.aah(11008, chs2.hap);
            }
            if (chs2.haq != null) {
                this.aah(11024, chs2.haq);
            }
            this.pap = true;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 6169: {
                this.aaa((gog)sFMessageBase);
                break;
            }
            case 8195: {
                this.aab((hfq)sFMessageBase);
                break;
            }
            case 8196: {
                this.aab((hfr)sFMessageBase);
                break;
            }
            case 8197: {
                this.aaa((hfw)sFMessageBase);
                break;
            }
            case 5636: {
                this.aab((gdw)sFMessageBase);
                break;
            }
            case 6175: {
                this.aaa((qhi)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public float pjl() {
        if (this.azgj <= 0.0f) {
            return 0.0f;
        }
        double d = this.MessageDelegator.fcs().TotalTime - this.azgk;
        float f = (float)((double)this.azgj - d);
        return f > 0.0f ? f : 0.0f;
    }

    private boolean dft(int n) {
        if (!this.pbf.adz(n, SFResourceConstants.ujv)) {
            return false;
        }
        if (this.pbf.adz(n, SFResourceConstants.ujw)) {
            return false;
        }
        return !this.pbf.adz(n, SFResourceConstants.ujx);
    }

    private void pjm() {
        if (this.dho == null) {
            return;
        }
        if (net.dgh == null) {
            return;
        }
        qhh qhh2 = (qhh)this.MessageDelegator.aap(6174, this.GUID, net.dgh);
        qhh2.ajmt = this.dho;
        this.MessageDelegator.abd(qhh2);
    }

    private void aaa(qhi qhi2) {
        this.azgj = qhi2.cewp;
        this.azgk = this.MessageDelegator.fcs().TotalTime;
        if (this.pan && this.pao && this.dft(this.ResourceType)) {
            this.aag(this.bpj());
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MeshObjectGUID=");
        stringBuilder.append(this.dho);
        stringBuilder.append(" PhysicalObjectGUID=");
        stringBuilder.append(this.nla);
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(SFGamelogicInfo.sby().dww(this.ResourceType));
        stringBuilder.append("' DistanceToObject=");
        stringBuilder.append(this.paj);
        return stringBuilder.toString();
    }

    private void fwd() {
        chn.fxa().nla = this.nla;
        int[] nArray = this.bdq(this.ResourceType);
        if (nArray != null) {
            this.abb(nArray);
            this.pan = false;
        } else {
            this.pan = true;
        }
        this.pap = true;
        if (SFResourceConstants.buq(this.ResourceType)) {
            chs chs2 = this.pbb.ava(this.nla);
            if (chs2 == null) {
                nhv.aav(5, "SFObjectInfoAssembler", "checkPhysicalObject() No titlecollection found for object " + String.valueOf(this.nla));
                return;
            }
            this.aah(9712, chs2.FirstName);
            this.aah(9728, chs2.LastName);
            if (this.ResourceType == SFResourceConstants.uci) {
                this.pao = false;
                gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.getGUID(), this.nla);
                gdv2.aiwq = 1024;
                this.MessageDelegator.abc(gdv2);
            } else {
                boolean bl = SFDarkfallAlignmentRules.aac(SFClientStateInfo.kaj().axs(), this.ResourceType);
                this.aaj(9792, !bl);
                this.pao = true;
            }
            if (chs2.fjk != null) {
                int n;
                this.aah(9744, chs2.fjk);
                this.aah(9776, chs2.han);
                if (this.pbb.fxp() != null && (n = this.pbb.fxp().amj(chs2.fjk)) != 0) {
                    this.acw(9760, n);
                }
            }
            if (chs2.hao != null) {
                this.aah(9808, chs2.hao);
            }
            if (chs2.hap != null) {
                this.aah(11008, chs2.hap);
            }
            if (chs2.haq != null) {
                this.aah(11024, chs2.haq);
            }
        } else {
            this.pao = true;
        }
    }

    private void aaj(int n, boolean bl) {
        afs afs2 = new afs();
        afs2.setType(n);
        afs2.acc(bl);
        this.aak(afs2);
    }

    private void acw(int n, int n2) {
        afx afx2 = new afx();
        afx2.setType(n);
        afx2.aet(n2);
        this.aak(afx2);
    }

    private void aah(int n, String string) {
        agi agi2 = new agi();
        agi2.setType(n);
        agi2.ach(string);
        this.aak(agi2);
    }

    private void aad(int n, float f) {
        afu afu2 = new afu();
        afu2.setType(n);
        afu2.aak(f);
        this.aak(afu2);
    }

    private SFGUID fwe() {
        assert (this.dho != null);
        assert (this.nla == null);
        SFObject sFObject = ((dxg)this.MessageDelegator).kbs().aad(this.dho);
        if (sFObject == null) {
            return null;
        }
        if (!(sFObject instanceof cjc)) {
            return null;
        }
        cjc cjc2 = (cjc)sFObject;
        if (cjc2.gbc() == null) {
            return null;
        }
        return cjc2.gbc().getGUID();
    }

    private SFGUID auk(SFGUID sFGUID) {
        assert (sFGUID != null);
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(sFGUID);
        if (sFObject == null) {
            cjc cjc2;
            dxu dxu2;
            if (SFDarkfallConfig.sah() && sFGUID.getObjectSpaceGUID() > 7000 && (sFObject = (dxu2 = (dxu)this.MessageDelegator.kbw().kbs()).kdf().aad(net.acv(sFGUID, 3))) != null && sFObject instanceof cjc && (cjc2 = (cjc)sFObject).gbc() != null) {
                return net.acv(cjc2.gbc().getGUID(), this.GUID.getNodeID());
            }
            return null;
        }
        if (!(sFObject instanceof cjc)) {
            return null;
        }
        cjc cjc3 = (cjc)sFObject;
        if (cjc3.gbc() == null) {
            return null;
        }
        return cjc3.gbc().getGUID();
    }

    private afm aah(int n, List list) {
        if (list.isEmpty()) {
            return null;
        }
        int n2 = list.size();
        for (int i = 0; i < n2; ++i) {
            if (((afm)list.get(i)).getType() != n) continue;
            return (afm)list.get(i);
        }
        return null;
    }

    private afm[] bpj() {
        if (SFResourceConstants.bsz(this.ResourceType)) {
            this.pal.clear();
            if (this.pbj) {
                hry hry2 = hry.cxk(this.getResourceType());
                this.aah(1328, hry2.miq().fjh());
                this.aad(352, this.pbh);
                this.aad(SFAttributeTypes.aan(352, 2), this.pbg);
                return this.pal.toArray(new afm[0]);
            }
        }
        if (this.dft(this.ResourceType)) {
            this.pal.clear();
            hry hry3 = hry.cxk(this.getResourceType());
            this.aah(1328, hry3.miq().fjh());
            return this.pal.toArray(new afm[0]);
        }
        if (this.pal.isEmpty()) {
            return new afm[0];
        }
        return this.pal.toArray(new afm[0]);
    }

    public void alu(boolean bl) {
        boolean bl2 = this.pbj;
        this.pbj = bl;
        this.pap = true;
        if (bl && !bl2 && this.dho != null && this.pbk == null && SFResourceConstants.bsy(this.ResourceType)) {
            this.fwb();
        }
    }

    private int[] bdq(int n) {
        if (SFResourceConstants.egh(n)) {
            return this.par;
        }
        if (this.pbf.adz(n, SFResourceConstants.ucl)) {
            if (SFResourceConstants.buq(n)) {
                return this.paz;
            }
            return this.paw;
        }
        if (this.pbf.adz(n, SFResourceConstants.uci)) {
            return this.paz;
        }
        if (this.pbf.adz(n, SFResourceConstants.ufd)) {
            return this.pba;
        }
        if (this.ResourceType == SFResourceConstants.ucq || this.pbf.adz(this.ResourceType, SFResourceConstants.ukc) || this.pbf.adz(this.ResourceType, SFResourceConstants.vfy)) {
            return this.pas;
        }
        if (this.pbf.adz(n, SFResourceConstants.uce)) {
            return this.pat;
        }
        if (this.pbf.adz(n, SFResourceConstants.uti)) {
            return this.paw;
        }
        if (this.pbf.adz(n, SFResourceConstants.urw)) {
            if (this.pbf.adz(n, SFResourceConstants.usa) || this.pbf.adz(n, SFResourceConstants.vaq)) {
                return this.paw;
            }
            if (this.pbf.adz(n, SFResourceConstants.usd)) {
                return this.pav;
            }
            if (n == SFResourceConstants.ury || n == SFResourceConstants.urz) {
                return this.pay;
            }
            return this.par;
        }
        if (this.pbf.adz(n, SFResourceConstants.uuo) || this.pbf.adz(this.ResourceType, SFResourceConstants.vaf)) {
            return this.pau;
        }
        if (this.pbf.adz(n, SFResourceConstants.uxx)) {
            return this.paw;
        }
        if (this.pbf.adz(n, SFResourceConstants.uyy)) {
            return this.pav;
        }
        if (this.pbf.adz(n, SFResourceConstants.uub)) {
            return this.pax;
        }
        if (this.pbf.adz(n, SFResourceConstants.ulv)) {
            return this.paw;
        }
        if (this.pbf.adz(n, SFResourceConstants.veh)) {
            return this.par;
        }
        if (this.pbf.adz(n, SFResourceConstants.veg)) {
            return this.paw;
        }
        if (this.pbf.adz(n, SFResourceConstants.vdo)) {
            return this.par;
        }
        if (this.pbf.adz(n, SFResourceConstants.vdr)) {
            return this.par;
        }
        if (this.pbf.adz(n, SFResourceConstants.vds)) {
            return this.par;
        }
        if (this.pbf.adz(n, SFResourceConstants.vdt)) {
            return this.par;
        }
        if (this.pbf.adz(n, SFResourceConstants.vde)) {
            return this.par;
        }
        if (this.pbf.adz(n, SFResourceConstants.vdf)) {
            return this.paw;
        }
        if (this.pbf.adz(n, SFResourceConstants.vec)) {
            return this.par;
        }
        if (this.pbf.adz(n, SFResourceConstants.ujw)) {
            return this.par;
        }
        if (this.pbf.adz(n, SFResourceConstants.ujx) || SFResourceConstants.bqu(n) || this.pbf.adz(n, SFResourceConstants.ujz)) {
            return this.par;
        }
        if (this.pbf.adz(n, SFResourceConstants.vfd)) {
            return this.paw;
        }
        if (this.pbf.adz(n, SFResourceConstants.vge)) {
            return this.paw;
        }
        if (this.pbf.adz(n, SFResourceConstants.vgd)) {
            return this.par;
        }
        if (this.pbf.adz(n, SFResourceConstants.vgg)) {
            return this.par;
        }
        if (this.pbf.adz(n, SFResourceConstants.vgh)) {
            return this.par;
        }
        if (this.pbf.adz(n, SFResourceConstants.vgr)) {
            return this.par;
        }
        if (SFResourceConstants.bto(n)) {
            return this.paw;
        }
        if (SFResourceConstants.btp(n)) {
            return this.par;
        }
        if (SFResourceConstants.btu(n)) {
            return this.paw;
        }
        if (SFResourceConstants.btv(n)) {
            return this.par;
        }
        if (SFResourceConstants.btw(n)) {
            return this.par;
        }
        if (this.pbf.adz(n, SFResourceConstants.udx)) {
            return this.paw;
        }
        if (this.pbf.adz(n, SFResourceConstants.ulh)) {
            return this.par;
        }
        return null;
    }

    private void aac(int n, afm afm2) {
        assert (n > 0);
        assert (afm2 != null);
        switch (n) {
            case 1: 
            case 2: {
                this.aak(afm2);
                this.pap = true;
                this.pan = true;
                break;
            }
            default: {
                nhv.aav(5, "SFObjectInfoAssembler", "handleAttribute() Invalid EventType provided: " + n);
                return;
            }
        }
    }

    private void aab(hfq hfq2) {
        if (hfq2.goz <= 0) {
            nhv.aav(5, "SFObjectInfoAssembler", "handleAttributeChangedMessage() EventType is invalid.");
            return;
        }
        if (hfq2.gqd == null) {
            nhv.aav(5, "SFObjectInfoAssembler", "handleAttributeChangedMessage() Attribute is null.");
            return;
        }
        if (this.jih == null) {
            return;
        }
        if (!this.jih.equals(hfq2.aej())) {
            return;
        }
        this.aac(hfq2.goz, hfq2.gqd);
    }

    private void aab(hfr hfr2) {
        if (hfr2.caq == null) {
            nhv.aav(5, "SFObjectInfoAssembler", "handleAttributeValueMessage() Attributes array is null.");
            return;
        }
        if (this.jih == null) {
            return;
        }
        if (!this.jih.equals(hfr2.aej())) {
            return;
        }
        afm[] afmArray = hfr2.caq;
        if (afmArray == null || afmArray.length == 0) {
            this.pap = true;
            this.pan = true;
            return;
        }
        int n = afmArray.length;
        for (int i = 0; i < n; ++i) {
            this.aac(1, afmArray[i]);
        }
    }

    private void aab(gdw gdw2) {
        this.pai = gdw2.pai;
        this.pao = true;
        boolean bl = SFDarkfallAlignmentRules.aac(SFClientStateInfo.kaj().axs(), this.pai);
        this.aaj(9792, !bl);
    }

    private void aaa(hfw hfw2) {
        if (hfw2.akmy == 1) {
            if (hfw2.AttributeType == 1328 && this.jih != null && this.jih.equals(hfw2.aej()) && SFResourceConstants.ekh(this.ResourceType)) {
                hry hry2 = hry.cxk(this.getResourceType());
                this.aah(1328, hry2.miq().fjh());
                this.pan = true;
                this.pap = true;
            }
        } else {
            nhv.aav(5, "SFObjectInfoAssembler", "handleWiretapStatusMessage() Invalid StatusType provided: " + hfw2.akmy);
        }
    }

    boolean fwf() {
        SFGamelogicActionHandler sFGamelogicActionHandler = (SFGamelogicActionHandler)this.MessageDelegator.aad(net.bpbg);
        if (sFGamelogicActionHandler.qir().qhs()) {
            return this.paj <= 6.9f;
        }
        return this.paj <= 3.5f;
    }

    private afm bdr(int n) {
        Iterator iterator = this.pal.iterator();
        while (iterator.hasNext()) {
            afm afm2 = (afm)iterator.next();
            if (afm2.getType() != n) continue;
            iterator.remove();
            return afm2;
        }
        return null;
    }

    private void aak(afm afm2) {
        afm afm3 = this.bdr(afm2.getType());
        if (afm3 != null) {
            this.pal.add(afm2);
        } else {
            this.pal.add(afm2);
        }
    }

    private void fwg() {
        this.dho = null;
        this.nla = null;
        this.ResourceType = 0;
        this.pai = 0;
        this.paj = 0.0f;
        this.Position = null;
        this.pak = null;
        this.jih = null;
        this.pal.clear();
        this.pam = false;
        this.pap = false;
        this.paq = false;
        this.pan = false;
        this.pao = false;
        this.pbh = 0;
        this.pbg = 0;
        this.pbc = false;
        this.pbd = 0.0f;
        this.azgj = 0.0f;
        this.azgn = null;
    }

    private void fwh() {
        fqa fqa2 = (fqa)this.MessageDelegator.aap(2561, this.GUID, net.bpct);
        fqa2.ahya = false;
        this.MessageDelegator.abd(fqa2);
        this.fwi();
        SFDarkfallConfig.acji = null;
    }

    private void fwi() {
        fpq fpq2 = (fpq)this.MessageDelegator.aap(2564, this.GUID, net.bpct);
        if (this.dho == null) {
            fpq2.ahxn = "";
        } else {
            agi agi2;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("MeshObjectGUID: ");
            stringBuilder.append(this.dho);
            if (this.nla != null) {
                stringBuilder.append("  PhysicalObjectGUID: ");
                stringBuilder.append(this.nla);
            }
            stringBuilder.append(" DistanceToObject=");
            stringBuilder.append(this.pbe.format(this.paj));
            nlg nlg2 = SFResourceConstants.bru(this.ResourceType);
            if (nlg2 != null) {
                stringBuilder.append("   Resource='");
                stringBuilder.append(nlg2.fjh());
                stringBuilder.append("'");
            }
            if (this.pbf.adz(this.ResourceType, SFResourceConstants.ufd) && (agi2 = (agi)this.aah(1392, this.pal)) != null) {
                stringBuilder.append("   File: ");
                stringBuilder.append(agi2.aqc());
            }
            fpq2.ahxn = stringBuilder.toString();
        }
        this.MessageDelegator.abd(fpq2);
        this.pbd = this.paj;
    }

    private void aag(afm[] afmArray) {
        assert (this.pap && this.pan && this.pao);
        if (!SFDarkfallConfig.bpye) {
            return;
        }
        fqa fqa2 = (fqa)this.MessageDelegator.aap(2561, this.GUID, net.bpct);
        fqa2.ahya = true;
        fqa2.ResourceType = this.ResourceType;
        fqa2.paj = this.paj;
        fqa2.caq = afmArray;
        fqa2.ahyb = this.paq;
        fqa2.ahyc = this.pak[0];
        fqa2.acji = this.pbf.adz(this.ResourceType, SFResourceConstants.ucl) ? this.nla : null;
        fqa2.azgj = this.pjl();
        this.MessageDelegator.abd(fqa2);
        this.fwi();
    }

    private void abb(int[] nArray) {
        assert (this.nla != null);
        assert (this.jih == null);
        assert (nArray != null);
        this.jih = this.MessageDelegator.kbu();
        dun dun2 = new dun();
        dun2.setGUID(this.jih);
        dun2.bdd(this.GUID);
        dun2.abi(nArray);
        boolean bl = this.ResourceType == SFResourceConstants.ucq || this.pbf.adz(this.ResourceType, SFResourceConstants.ukc);
        dun2.asr(bl);
        dun2.ass(bl);
        dun2.ast(bl);
        hfo hfo2 = (hfo)this.MessageDelegator.aap(8193, this.GUID, this.nla);
        hfo2.akmv = dun2;
        this.MessageDelegator.abd(hfo2);
    }

    private final void fwj() {
        assert (this.nla != null);
        assert (this.jih != null);
        hfs hfs2 = (hfs)this.MessageDelegator.aap(8194, this.GUID, this.nla);
        hfs2.jih = this.jih;
        this.MessageDelegator.abd(hfs2);
        this.MessageDelegator.bel(this.jih);
        this.jih = null;
    }
}

