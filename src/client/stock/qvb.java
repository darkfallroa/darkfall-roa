// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.gamelogic.framework.object.beneathroots.SFBeneathTheRootsArenaBuff;
import spenefett.gamelogic.framework.object.beneathroots.SFBeneathTheRootsArenaSize;
import spenefett.gamelogic.framework.object.beneathroots.SFBeneathTheRootsTier;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class qvb
extends cgf
implements cgj {
    private qux cjdr;
    private List cjds = ner.rzj();
    private qvc cjdt;
    private Map cjdu = ner.rzk();
    private List cjdv = ner.rzj();
    private Map cjdw = ner.rzk();
    private Map cjdx = ner.rzk();
    private Map cjdy = ner.rzk();
    private List mua = ner.rzj();
    private List cjdz = ner.rzj();
    private ddl cjea;
    private boolean Initialized = false;
    private boolean muc = false;
    private double cjeb = 0.0;
    private int cjec = 0;
    private int cjed = 0;
    private double cjee = 0.0;
    private double cjef = 0.0;
    private long cjei = 0L;
    private int cjej = 0;
    private boolean cjek = false;
    private String cjel = "";
    private String cjem = "";
    private qwk[] cjen = null;
    private long cjeo = 0L;
    private long cjep = 0L;
    private static final SFVector3 cjeq = new SFVector3(0.0f, -1.0f, 0.0f);
    private static final float cjer = 3000.0f;
    private static final double cjes = 10.0;
    private static final double cjet = 5.0;
    private static final double cjeu = 30.0;
    private static final int cjev = 3;
    private static final int cjew = 3000;
    private int cjex = -1;
    private mhp zkr;
    private double zks = 0.0;
    private double zlb = 0.0;
    private int cjey = -1;
    private double zkz = 0.0;
    private static qvb cjez;
    private int[] cjfa = null;

    public qvb() {
        cjez = this;
    }

    public qvb(ddl ddl2) {
        this();
        this.cjea = ddl2;
    }

    public static qvb vqo() {
        return cjez;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.gkp()) {
            return;
        }
        if (!this.Initialized) {
            this.vqv();
            this.Initialized = true;
        }
        if (this.cjdr == null) {
            return;
        }
        double d = sFGameTime.TotalTime;
        long l = System.currentTimeMillis();
        if (!nju.cjmg) {
            this.adn(l);
        }
        this.alh(d);
        this.ali(d);
    }

    private void adn(long l) {
        if (l < this.cjei) {
            return;
        }
        SFGUID sFGUID = this.vqq();
        if (sFGUID == null) {
            return;
        }
        long l2 = nju.cjmr;
        if (l2 < 5000L) {
            l2 = 5000L;
        }
        this.cjei = l + l2;
        this.cjej = (int)(l & Integer.MAX_VALUE);
        maz[] mazArray = new maz[]{new maz()};
        mazArray[0].chy(5);
        mazArray[0].ahm(SFGUID.DUMMY_GUID);
        mazArray[0].bll("");
        mazArray[0].blk("instance_hosts");
        gbl gbl2 = (gbl)this.MessageDelegator.aap(28673, this.GUID, net.bovu);
        gbl2.airq = mazArray;
        this.MessageDelegator.abc(gbl2);
    }

    private void aac(gbm gbm2) {
        if (gbm2.airr == null || gbm2.airr.length <= 0) {
            return;
        }
        mba mba2 = gbm2.airr[0];
        if (mba2 == null || mba2.kkn() != 5) {
            return;
        }
        boolean bl = mba2.kph() == 0;
        qwk[] qwkArray = new qwk[]{};
        if (bl && mba2.qrv() instanceof qwl) {
            qwl qwl2 = (qwl)mba2.qrv();
            if (qwl2.cjal != null) {
                qwkArray = qwl2.cjal;
            }
        } else if (mba2.kph() == 2) {
            bl = true;
        } else if (bl) {
            bl = false;
            nhv.aav(5, "SFBeneathTheRootsManager", "handleMongoStorageResponse() registry read returned an unexpected storable type; treating as unavailable.");
        }
        this.aaa(bl, qwkArray);
    }

    private void aaa(boolean bl, qwk[] qwkArray) {
        String string;
        this.cjej = 0;
        boolean bl2 = this.cjek;
        String string2 = string = this.cjem != null ? this.cjem : "";
        if (!bl) {
            this.cjek = false;
            this.cjel = "";
            this.cjem = "";
            nhv.aav(4, "SFBeneathTheRootsManager", "handleLoadInstanceHostsResponse() registry read failed - treating the instance as unavailable and retiring any live trees.");
            this.vqp();
            return;
        }
        long l = System.currentTimeMillis();
        long l2 = nju.cjms;
        if (l2 < 15000L) {
            l2 = 15000L;
        }
        this.cjek = false;
        this.cjel = "";
        this.cjem = "";
        Object object = null;
        String string3 = "";
        int n = -1;
        this.cjen = qwkArray;
        this.cjeo = l;
        this.cjep = l2;
        if (qwkArray != null) {
            for (int i = 0; i < qwkArray.length; ++i) {
                boolean bl3;
                String string4;
                String string5;
                String string6;
                Object object2 = qwkArray[i];
                if (object2 == null || !((qwk)object2).aag(l, l2) || ((qwk)object2).vtj() <= 0) continue;
                String string7 = string6 = nju.cjmp != null ? nju.cjmp.trim() : "";
                if (!string6.equals("")) {
                    String string8 = string5 = ((qwk)object2).eyr != null ? ((qwk)object2).eyr.trim() : "";
                    if (!string5.equalsIgnoreCase(string6)) continue;
                }
                if ((string5 = ((qwk)object2).cjlp) == null || string5.trim().equals("")) {
                    String string9 = string5 = nju.cjmm != null ? nju.cjmm : "";
                    if (!string5.trim().equals("")) {
                        nhv.aav(4, "SFBeneathTheRootsManager", "handleLoadInstanceHostsResponse() satellite " + ((qwk)object2).cjak + " published no address; falling back to this cluster's configured " + string5 + ". Set InstanceSatelliteAddress on the satellite.");
                    }
                }
                if (string5.trim().equals("")) continue;
                int n2 = ((qwk)object2).vtj();
                String string10 = string4 = ((qwk)object2).cjak != null ? ((qwk)object2).cjak : "";
                boolean bl4 = object == null || n2 > n || n2 == n && string4.compareTo(((qwk)object).cjak != null ? ((qwk)object).cjak : "") < 0 ? true : (bl3 = false);
                if (!bl3) continue;
                object = object2;
                string3 = string5.trim();
                n = n2;
            }
        }
        if (object != null) {
            this.cjek = true;
            this.cjel = string3;
            this.cjem = ((qwk)object).cjak != null ? ((qwk)object).cjak : "";
        }
        for (Object object2 : this.cjdv) {
            if (object2 == null || !((qvg)object2).vsm() || this.cfb(((qvg)object2).vrq()) != null) continue;
            nhv.aav(3, "SFBeneathTheRootsManager", "handleLoadInstanceHostsResponse() tree[" + ((qvg)object2).vso() + "] was bound to " + ((qvg)object2).vrq() + " (" + ((qvg)object2).vsl() + ") which is no longer usable - unbinding.");
            ((qvg)object2).vsn();
        }
        if (bl2 != this.cjek) {
            nhv.aav(3, "SFBeneathTheRootsManager", "handleLoadInstanceHostsResponse() instance hosting is now " + (String)(this.cjek ? "AVAILABLE via " + this.cjem + " at " + this.cjel : "UNAVAILABLE - no satellite has stamped a ready record recently") + "; trees will " + (this.cjek ? "spawn." : "stop spawning and live ones are retired."));
        } else if (this.cjek && !string.equals(this.cjem)) {
            nhv.aav(3, "SFBeneathTheRootsManager", "handleLoadInstanceHostsResponse() instance host CHANGED from " + (string.equals("") ? "(none)" : string) + " to " + this.cjem + " at " + this.cjel + " (" + this.aaa(qwkArray, l, l2) + ")");
        }
        if (!this.cjek) {
            this.vqp();
        }
    }

    private String aaa(qwk[] qwkArray, long l, long l2) {
        if (qwkArray == null || qwkArray.length == 0) {
            return "no hosts in registry";
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < qwkArray.length; ++i) {
            qwk qwk2 = qwkArray[i];
            if (qwk2 == null) continue;
            if (stringBuilder.length() > 0) {
                stringBuilder.append("; ");
            }
            stringBuilder.append(qwk2.cjak).append(" load=").append(qwk2.cjly).append("/").append(qwk2.cjlz);
            if (!qwk2.aag(l, l2)) {
                stringBuilder.append(" STALE-OR-NOTREADY");
            } else if (qwk2.vtj() <= 0) {
                stringBuilder.append(" FULL-OR-DRAINED");
            }
            String string = qwk2.eyr != null ? qwk2.eyr.trim() : "";
            stringBuilder.append(" tile='").append(string).append("'");
        }
        return stringBuilder.toString();
    }

    private void vqp() {
        int n = 0;
        for (qvg qvg2 : this.cjdv) {
            if (qvg2.hcv() != 3) continue;
            this.aae(qvg2);
            this.aai(qvg2);
            qvg2.cef(5);
            ++n;
        }
        if (n > 0) {
            nhv.aav(3, "SFBeneathTheRootsManager", "retireTreesForUnavailableInstance() removed " + n + " live tree(s): no satellite can host, so their entrances could not have been honoured.");
        }
    }

    private SFGUID vqq() {
        int n = this.vqs();
        if (n <= 0) {
            n = 300;
        }
        return net.acu(net.tzr, n);
    }

    private boolean vqr() {
        return this.cjek;
    }

    private boolean gkp() {
        return this.MessageDelegator.kbw().kbs().qro() == SFModuleBase$ModuleStates.MODULE_STATE_RUNNING;
    }

    private int ljo() {
        if (this.cjdr != null && this.cjdr.vpw() > 0) {
            return this.cjdr.vpw();
        }
        return SFResourceConstants.cjgs;
    }

    private int vqs() {
        if (this.cjea != null) {
            return this.cjea.bsb();
        }
        if (SFDarkfallConfig.sah()) {
            return net.bpaz.getNodeID();
        }
        if (this.mua.isEmpty()) {
            return -1;
        }
        int n = this.cjec++;
        if (this.cjec >= this.mua.size()) {
            this.cjec = 0;
        }
        return ((SFNodeInfo)this.mua.get((int)n)).NodeID;
    }

    private boolean vqt() {
        if (SFDarkfallConfig.sah()) {
            return true;
        }
        if (this.cjea != null) {
            return this.cjea.ifd().isEmpty();
        }
        return this.mua.isEmpty();
    }

    private SFGUID eoh(int n) {
        if (SFDarkfallConfig.sah() || n < 0) {
            return net.bpaz;
        }
        return net.acu(net.bpaz, n);
    }

    private boolean aaa(int n, qvg qvg2, SFVector3 sFVector3, nir nir2) {
        return this.aaa(n, qvg2, sFVector3, nir2, this.ljo());
    }

    private boolean aaa(int n, qvg qvg2, SFVector3 sFVector3, nir nir2, int n2) {
        SFGUID sFGUID;
        if (n2 <= 0) {
            nhv.aav(5, "SFBeneathTheRootsManager", "sendArenaGPOCreateRequest() invalid resourceType " + n2 + " for tag " + n);
            return false;
        }
        int n3 = -1;
        if (this.vqt()) {
            sFGUID = net.bpaz;
            n3 = net.bpaz.getNodeID();
        } else {
            n3 = this.vqs();
            if (n3 < 0) {
                return false;
            }
            sFGUID = this.eoh(n3);
        }
        if (qvg2 != null) {
            qvg2.eov(n3);
        }
        fpa fpa2 = (fpa)this.MessageDelegator.aap(25345, this.getGUID(), sFGUID);
        fpa2.blt(n);
        fpa2.col(n2);
        fpa2.aha(sFVector3);
        fpa2.abw(nir2);
        fpa2.ars(1.0f);
        fpa2.aww(true);
        fpa2.bhj(null);
        this.MessageDelegator.abd(fpa2);
        return true;
    }

    public int vto() {
        int n = 0;
        for (quv quv2 : this.cjds) {
            if (quv2 == null || quv2.isAvailable()) continue;
            ++n;
        }
        return n;
    }

    private void vqu() {
        this.muc = true;
        if (!SFDarkfallConfig.sah()) {
            gyb gyb2 = (gyb)this.MessageDelegator.aap(11100, this.getGUID(), net.aagg);
            this.MessageDelegator.abd(gyb2);
        } else {
            SFNodeInfo sFNodeInfo = new SFNodeInfo();
            sFNodeInfo.setNodeType("GameLogic");
            sFNodeInfo.setNodeID(300);
            SFNodeInfo[] sFNodeInfoArray = new SFNodeInfo[]{sFNodeInfo};
            gyc gyc2 = (gyc)this.MessageDelegator.aap(11101, this.getGUID(), this.getGUID());
            gyc2.akco = sFNodeInfoArray;
            this.receiveMessage(gyc2);
        }
    }

    private void vqv() {
        Object object;
        qun.aae(this.MessageDelegator);
        this.cjdr = SFGamelogicInfo.vtk();
        if (this.cjdr == null) {
            nhv.aav(5, "SFBeneathTheRootsManager", "No config loaded, system disabled");
            return;
        }
        for (quw quw2 : this.cjdr.vpa()) {
            object = new quv(quw2);
            this.cjds.add(object);
        }
        this.cjdt = new qvc(this.cjds, this.cjdr);
        int n = this.cjdr.vpv();
        for (int i = 0; i < n; ++i) {
            object = new qvg(i);
            double d = this.cjdr.vqc() * (0.5 + Math.random() * 0.5);
            ((qvg)object).aan(this.MessageDelegator.fcs().TotalTime, d);
            this.cjdv.add(object);
        }
        nhv.aav(0, "SFBeneathTheRootsManager", "Initialized with " + this.cjds.size() + " arena slots, " + this.cjdr.vpb().size() + " tier configs, " + n + " tree slots, tree portal resource " + SFGamelogicInfo.sby().dww(this.ljo()));
        if (!this.muc && this.cjea == null) {
            this.vqu();
        }
    }

    private void alh(double d) {
        for (qvg qvg2 : this.cjdv) {
            switch (qvg2.hcv()) {
                case 0: {
                    this.aaa(qvg2, d);
                    break;
                }
                case 1: {
                    this.aab(qvg2, d);
                    break;
                }
                case 2: {
                    this.aac(qvg2, d);
                    break;
                }
                case 3: {
                    this.aad(qvg2, d);
                    break;
                }
                case 4: 
                case 5: {
                    qvg2.aan(d, this.cjdr.vqc());
                }
            }
        }
    }

    private void aaa(qvg qvg2, double d) {
        if (d < qvg2.vsp()) {
            return;
        }
        if (!this.vqr()) {
            qvg2.aan(d, this.cjdr.vqc());
            return;
        }
        List list = this.cjdr.vpb();
        if (list.isEmpty()) {
            qvg2.aan(d, this.cjdr.vqc());
            return;
        }
        qvf qvf2 = null;
        if (qvf2 == null) {
            qvf2 = (qvf)list.get((int)(Math.random() * (double)list.size()));
        }
        qvg2.aab(qvf2.vrp());
        qvg2.aaa(qvf2.vns());
        this.aaa(qvg2);
        String[] stringArray = this.vqw();
        if (stringArray.length > 0) {
            qvg2.cfd(stringArray[(int)(Math.random() * (double)stringArray.length)]);
        }
        qvg2.cef(1);
    }

    private qwk cfb(String string) {
        if (this.cjen == null || string == null || string.length() == 0) {
            return null;
        }
        for (int i = 0; i < this.cjen.length; ++i) {
            qwk qwk2 = this.cjen[i];
            if (qwk2 == null || !string.equals(qwk2.cjak) || !qwk2.aag(this.cjeo, this.cjep) || qwk2.vtj() <= 0) continue;
            return qwk2;
        }
        return null;
    }

    private void aaa(qvg qvg2) {
        qvg2.vsn();
        if (this.cjen == null) {
            return;
        }
        String string = nju.cjmp != null ? nju.cjmp.trim() : "";
        HashMap<String, Integer> hashMap = new HashMap<String, Integer>();
        for (qvg qvg3 : this.cjdv) {
            if (qvg3 == null || qvg3 == qvg2 || !qvg3.vsm() || qvg3.hcv() == 0) continue;
            Integer n = (Integer)hashMap.get(qvg3.vsl());
            hashMap.put(qvg3.vsl(), new Integer(n == null ? 1 : n + 1));
        }
        Object object = null;
        int n = Integer.MAX_VALUE;
        int n2 = -1;
        for (int i = 0; i < this.cjen.length; ++i) {
            boolean bl;
            String string2;
            qwk qwk2 = this.cjen[i];
            if (qwk2 == null || !qwk2.aag(this.cjeo, this.cjep) || qwk2.vtj() <= 0) continue;
            if (!string.equals("")) {
                String string3 = string2 = qwk2.eyr != null ? qwk2.eyr.trim() : "";
                if (!string2.equalsIgnoreCase(string)) continue;
            }
            String string4 = string2 = qwk2.cjlp != null ? qwk2.cjlp.trim() : "";
            if (string2.equals("")) {
                String string5 = string2 = nju.cjmm != null ? nju.cjmm.trim() : "";
            }
            if (string2.equals("")) continue;
            String string6 = qwk2.uac != null ? qwk2.uac.trim().toLowerCase() : "";
            Integer n3 = (Integer)hashMap.get(string6);
            int n4 = n3 == null ? 0 : n3;
            int n5 = qwk2.vtj();
            String string7 = qwk2.cjak != null ? qwk2.cjak : "";
            String string8 = object != null && ((qwk)object).cjak != null ? ((qwk)object).cjak : "";
            boolean bl2 = bl = object == null || n4 < n || n4 == n && n5 > n2 || n4 == n && n5 == n2 && string7.compareTo(string8) < 0;
            if (!bl) continue;
            object = qwk2;
            n = n4;
            n2 = n5;
        }
        if (object == null) {
            return;
        }
        String string9 = ((qwk)object).cjlp != null && !((qwk)object).cjlp.trim().equals("") ? ((qwk)object).cjlp.trim() : (nju.cjmm != null ? nju.cjmm.trim() : "");
        qvg2.aak(((qwk)object).cjak, string9, ((qwk)object).uac != null ? ((qwk)object).uac.trim().toLowerCase() : "");
    }

    private String[] vqw() {
        return this.cjdr.vpc().keySet().toArray(new String[0]);
    }

    private void aab(qvg qvg2, double d) {
        if (this.cjex >= 0) {
            if (d > this.zks + 10.0) {
                this.cjex = -1;
                this.zkr = null;
            }
            return;
        }
        if (d < this.zlb + 5.0) {
            return;
        }
        this.zlb = d;
        this.aab(qvg2);
    }

    private void aac(qvg qvg2, double d) {
        if (d > this.zkz + 30.0) {
            nhv.aav(5, "SFBeneathTheRootsManager", "Tree spawn timeout for tree[" + qvg2.vso() + "], rescheduling");
            this.cjey = -1;
            qvg2.aan(d, this.cjdr.vqc());
        }
    }

    private void aad(qvg qvg2, double d) {
        if (d >= qvg2.jpe()) {
            this.aag(qvg2);
            this.aae(qvg2);
            this.aai(qvg2);
            qvg2.cef(5);
        }
    }

    private void aab(qvg qvg2) {
        float f;
        float f2;
        qvd qvd2 = null;
        if (qvg2.vss() != null) {
            qvd2 = (qvd)this.cjdr.vpc().get(qvg2.vss().toUpperCase());
        }
        if (qvd2 != null) {
            f2 = qvd2.vri();
            f = qvd2.vrj();
        } else {
            f2 = nhd.aad(-9502, 7900, (float)Math.random());
            f = nhd.aad(-6772, 7064, (float)Math.random());
        }
        SFVector3 sFVector3 = new SFVector3(f2, 1000.0f, f);
        mhp mhp2 = (mhp)this.MessageDelegator.aae(2818);
        mhp2.bme(true);
        mhp2.bmf(false);
        mhp2.afs = this.GUID;
        mhp2.bkqx = 0;
        mhp2.dpn(2);
        mhp2.dpo(2);
        mhp2.afs(sFVector3);
        mhp2.agl(cjeq);
        mhp2.setLength(3000.0f);
        this.MessageDelegator.aaa(mhp2);
        this.zkr = mhp2;
        this.cjex = qvg2.vso();
        this.zks = this.MessageDelegator.fcs().TotalTime;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 4866: {
                this.handleLineContainmentResponse((mrn)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void handleLineContainmentResponse(mrn mrn2) {
        float f;
        if (this.cjex < 0 || this.cjex >= this.cjdv.size()) {
            return;
        }
        qvg qvg2 = (qvg)this.cjdv.get(this.cjex);
        this.zkr = null;
        this.cjex = -1;
        if (mrn2.ResourceTypes == null || mrn2.ResourceTypes.length <= 0) {
            return;
        }
        if (mrn2.aghs == null) {
            return;
        }
        int n = -1;
        for (int i = 0; i < mrn2.ResourceTypes.length; ++i) {
            if (mrn2.ResourceTypes[i] != SFResourceConstants.ulk) continue;
            n = i;
            break;
        }
        if (n < 0) {
            return;
        }
        if (mrn2.bldl != null && mrn2.bldl.length == mrn2.ResourceTypes.length) {
            float f2 = mrn2.bldl[n];
            for (int i = 0; i < mrn2.ResourceTypes.length; ++i) {
                if (mrn2.ResourceTypes[i] != SFResourceConstants.vbm || !(mrn2.bldl[i] < f2)) continue;
                return;
            }
        }
        SFVector3 sFVector3 = mrn2.aghs[n];
        qvd qvd2 = null;
        if (qvg2.vss() != null) {
            qvd2 = (qvd)this.cjdr.vpc().get(qvg2.vss().toUpperCase());
        }
        int n2 = qvd2 != null ? qvd2.vrf() : 50;
        float f3 = qvd2 != null ? qvd2.vrg() : 0.0f;
        float f4 = f = qvd2 != null ? qvd2.vrh() : 800.0f;
        if (mrn2.bncw != null && n < mrn2.bncw.length && mrn2.bncw[n] > (float)n2) {
            return;
        }
        if (sFVector3.y < f3 || sFVector3.y > f) {
            return;
        }
        qvg2.aea(sFVector3);
        qvg2.arx(this.agb(sFVector3));
        this.aaf(qvg2);
        this.aad(qvg2);
    }

    private float aac(qvg qvg2) {
        qvd qvd2;
        if (qvg2.vss() != null && (qvd2 = (qvd)this.cjdr.vpc().get(qvg2.vss().toUpperCase())) != null && qvd2.jqs() != 0.0f) {
            return qvd2.jqs();
        }
        return this.cjdr.vpx();
    }

    private void aad(qvg qvg2) {
        if (qvg2.cvt() == null) {
            return;
        }
        SFVector3 sFVector3 = qvg2.cvt();
        float f = this.aac(qvg2);
        if (f != 0.0f) {
            sFVector3 = new SFVector3(sFVector3.x, sFVector3.y + f, sFVector3.z);
        }
        float f2 = (float)(Math.PI * Math.random());
        if (!this.aaa(qvg2.vso(), qvg2, sFVector3, new nir(new SFVector3(0.0f, f2, 0.0f)))) {
            qvg2.aan(this.MessageDelegator.fcs().TotalTime, 10.0);
            qvg2.cef(0);
            return;
        }
        this.cjey = qvg2.vso();
        this.zkz = this.MessageDelegator.fcs().TotalTime;
        qvg2.cef(2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 25346: {
                this.aae((fpb)sFMessageBase);
                break;
            }
            case 11101: {
                this.aab((gyc)sFMessageBase);
                break;
            }
            case 28674: {
                this.aac((gbm)sFMessageBase);
                break;
            }
            case 37126: {
                this.aaa((qvn)sFMessageBase);
                break;
            }
            case 37127: {
                this.aaa((qvo)sFMessageBase);
                break;
            }
            case 6152: {
                this.aab((gol)sFMessageBase);
                break;
            }
            case 37121: {
                this.aaa((qvh)sFMessageBase);
                break;
            }
            case 37128: {
                this.aaa((qvk)sFMessageBase);
                break;
            }
            case 37124: {
                this.aaa((qvj)sFMessageBase);
                break;
            }
            case 37125: {
                this.aaa((qvq)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aab(gyc gyc2) {
        this.mua.clear();
        this.cjdz.clear();
        if (gyc2.akco != null) {
            for (int i = 0; i < gyc2.akco.length; ++i) {
                SFNodeInfo sFNodeInfo = gyc2.akco[i];
                if (sFNodeInfo == null) continue;
                if ("GameLogic".equals(sFNodeInfo.getNodeType())) {
                    this.mua.add(sFNodeInfo);
                    continue;
                }
                if (!"AIGameLogic".equals(sFNodeInfo.getNodeType())) continue;
                this.cjdz.add(sFNodeInfo);
            }
        }
    }

    private int vqx() {
        if (this.cjdz.isEmpty()) {
            return -1;
        }
        int n = this.cjed++;
        if (this.cjed >= this.cjdz.size()) {
            this.cjed = 0;
        }
        return ((SFNodeInfo)this.cjdz.get(n)).getNodeID();
    }

    private void aae(fpb fpb2) {
        int n = fpb2.hqo();
        SFGUID sFGUID = fpb2.lcj();
        if (sFGUID == null) {
            if (n >= 0 && n < this.cjdv.size()) {
                this.cjey = -1;
                ((qvg)this.cjdv.get(n)).cef(0);
            }
            return;
        }
        if (n >= 3000) {
            quv quv2;
            int n2 = n - 3000;
            int n3 = n2 / 100;
            int n4 = n2 % 100;
            boolean bl = false;
            if (n3 >= 0 && n3 < this.cjds.size() && (quv2 = (quv)this.cjds.get(n3)).voi()) {
                quv2.abg(n4, sFGUID);
                boolean bl2 = bl = quv2.voh() != null && n4 >= 0 && n4 < quv2.voh().length;
            }
            if (!bl) {
                this.adh(sFGUID, -1);
            }
            return;
        }
        if (n >= 2000) {
            int n5 = n - 2000;
            if (n5 >= 0 && n5 < this.cjds.size()) {
                ((quv)this.cjds.get(n5)).bri(sFGUID);
                this.cjdy.put(sFGUID, n5);
            }
            return;
        }
        if (n >= 1000) {
            int n6 = n - 1000;
            if (n6 >= 0 && n6 < this.cjds.size()) {
                ((quv)this.cjds.get(n6)).brj(sFGUID);
                this.cjdx.put(sFGUID, n6);
            }
            return;
        }
        this.cjey = -1;
        if (n < 0 || n >= this.cjdv.size()) {
            return;
        }
        qvg qvg2 = (qvg)this.cjdv.get(n);
        qvg2.bru(sFGUID);
        this.cjdw.put(sFGUID, qvg2);
        double d = this.MessageDelegator.fcs().TotalTime;
        qvg2.agc(d + this.cjdr.vpf());
        qvg2.cef(3);
        this.aah(qvg2);
        nhv.aav(0, "SFBeneathTheRootsManager", "Tree SPAWNED: " + qvg2.vrp().getDisplayName() + " " + qvg2.vns().getDisplayName() + " at " + String.valueOf(qvg2.cvt()) + " GUID=" + String.valueOf(sFGUID) + " node=" + qvg2.vsr() + (String)(qvg2.vsm() ? " host=" + qvg2.vrq() + " (" + qvg2.vsl() + ") at " + qvg2.vsk() : " host=cluster pick"));
    }

    private void aaa(qvn qvn2) {
        float f;
        float f2;
        float f3;
        if (qvn2.afoe == null) {
            return;
        }
        Integer n = (Integer)this.cjdu.get(qvn2.afoe);
        if (n == null || n < 0 || n >= this.cjds.size()) {
            return;
        }
        quv quv2 = (quv)this.cjds.get(n);
        if (quv2.hcv() != 2 && quv2.hcv() != 3) {
            return;
        }
        SFVector3 sFVector3 = quv2.vot();
        if (sFVector3 != null && qvn2.ajvo != null && (f3 = qvn2.ajvo.x - sFVector3.x) * f3 + (f2 = qvn2.ajvo.z - sFVector3.z) * f2 > (f = quv2.vnq().vou() * 2.0f) * f) {
            return;
        }
        quv2.vop();
        qvf qvf2 = quv2.voa();
        if (qvf2 != null) {
            int n2 = this.aac(qvf2);
            if (quv2.voo() >= n2) {
                quv2.buc(true);
            }
            this.aaa(quv2, 0, 0.0f, 1.0f);
        }
    }

    private void aaa(qvo qvo2) {
        if (qvo2.afny == null) {
            return;
        }
        Integer n = (Integer)this.cjdu.get(qvo2.afny);
        if (n == null || n < 0 || n >= this.cjds.size()) {
            return;
        }
        quv quv2 = (quv)this.cjds.get(n);
        if (quv2.hcv() != 3 && quv2.hcv() != 4) {
            return;
        }
        qve qve2 = quv2.brm(qvo2.afny);
        if (qve2 == null) {
            return;
        }
        qve2.vrk().remove(qvo2.afny);
        qve2.vrl().remove(qvo2.afny);
        this.cjdu.remove(qvo2.afny);
        if (qve2.vry() == 0) {
            qve2.buf(true);
        }
        this.aaa(quv2, qvo2.afny, 9);
    }

    private int aac(qvf qvf2) {
        int n = qvf2.vsd();
        return n;
    }

    private void aae(qvg qvg2) {
        if (qvg2.vsq() == null) {
            return;
        }
        this.adh(qvg2.vsq(), qvg2.vsr());
        this.cjdw.remove(qvg2.vsq());
        qvg2.bru(null);
    }

    public void bro(SFGUID sFGUID) {
        qvg qvg2 = (qvg)this.cjdw.get(sFGUID);
        if (qvg2 != null && qvg2.hcv() == 3) {
            this.aae(qvg2);
            this.aai(qvg2);
            qvg2.cef(4);
        }
    }

    public qvg brp(SFGUID sFGUID) {
        return (qvg)this.cjdw.get(sFGUID);
    }

    private void aaf(qvg qvg2) {
        if (qvg2.vrp() == null) {
            return;
        }
        String string = qvg2.vrp().getDisplayName();
        String string2 = qvg2.vns().getDisplayName();
        String string3 = qvg2.jpf();
        String string4 = "A " + string + " Mystical Tree (" + string2 + ") has appeared " + string3 + ".";
        etw etw2 = (etw)this.MessageDelegator.aap(2332, this.getGUID(), net.bozb);
        etw2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_WORLD_EVENT_ANNOUNCEMENT);
        etw2.agbe = new nlg[]{new nmc(string4)};
        this.MessageDelegator.abd(etw2);
    }

    private void aag(qvg qvg2) {
        if (qvg2.vrp() == null) {
            return;
        }
        String string = qvg2.vrp().getDisplayName();
        String string2 = qvg2.jpf();
        String string3 = "A " + string + " Mystical Tree " + string2 + " has withered away.";
        etw etw2 = (etw)this.MessageDelegator.aap(2332, this.getGUID(), net.bozb);
        etw2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_WORLD_EVENT_ANNOUNCEMENT);
        etw2.agbe = new nlg[]{new nmc(string3)};
        this.MessageDelegator.abd(etw2);
    }

    private void aah(qvg qvg2) {
        SFGUID sFGUID = this.MessageDelegator.kbu();
        qvg2.bdg(sFGUID);
        gwk gwk2 = (gwk)this.MessageDelegator.aap(11099, this.getGUID(), net.bpgu);
        gwk2.Position = qvg2.cvt();
        gwk2.Duration = this.cjdr.vpf() / 1.0;
        gwk2.dnr = this.MessageDelegator.fcs().TotalTime;
        gwk2.ajwp = 0;
        gwk2.pjv = sFGUID;
        String string = qvg2.vsl().length() > 0 ? " [" + qvg2.vsl().toUpperCase() + "]" : "";
        gwk2.DisplayName = qvg2.vrp().getDisplayName() + " Mystical Tree (" + qvg2.vns().getDisplayName() + ")" + string;
        gwk2.ResourceType = SFResourceConstants.upe;
        this.MessageDelegator.abd(gwk2);
    }

    private void aai(qvg qvg2) {
        if (qvg2.fzv() == null) {
            return;
        }
        gwk gwk2 = (gwk)this.MessageDelegator.aap(11099, this.getGUID(), net.bpgu);
        gwk2.Position = qvg2.cvt();
        gwk2.Duration = 0.0;
        gwk2.dnr = this.MessageDelegator.fcs().TotalTime;
        gwk2.ajwp = 1;
        gwk2.pjv = qvg2.fzv();
        gwk2.DisplayName = "";
        this.MessageDelegator.abd(gwk2);
        qvg2.bdg(null);
    }

    private String agb(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return "in the wilderness";
        }
        String string = SFDarkfallConfig.ajk(sFVector3);
        if (string == null) {
            string = "the wilderness";
        }
        String string2 = dus.aga(sFVector3);
        return "in the tile of " + string + ", to the " + string2;
    }

    private void ali(double d) {
        boolean bl;
        boolean bl2 = bl = d >= this.cjef;
        if (bl) {
            this.cjef = d + 1.0;
        }
        for (quv quv2 : this.cjds) {
            switch (quv2.hcv()) {
                case 0: {
                    break;
                }
                case 1: {
                    this.aaa(quv2, d);
                    break;
                }
                case 2: {
                    this.aab(quv2, d);
                    if (!bl) break;
                    this.aaa(quv2, 0, 0.0f, 1.0f);
                    break;
                }
                case 3: {
                    this.aac(quv2, d);
                    if (!bl) break;
                    float f = (float)Math.max(0.0, (quv2.voc() - d) / 1.0);
                    this.aaa(quv2, 2, f, 1.0f);
                    break;
                }
                case 4: {
                    this.aaf(quv2, d);
                    if (!bl) break;
                    this.aaa(quv2, 4, 0.0f, quv2.vog());
                    break;
                }
                case 5: {
                    this.aag(quv2, d);
                    break;
                }
                case 6: {
                    this.aah(quv2, d);
                }
            }
        }
    }

    private void aaa(quv quv2, double d) {
        if (this.vqx() < 0) {
            if (d - this.cjee > 10.0) {
                this.cjee = d;
                this.vqu();
                nhv.aav(5, "SFBeneathTheRootsManager", "Slot " + quv2.vnr() + " waiting in PREPARING: no AIGameLogic node registered yet - mobs cannot spawn");
            }
            return;
        }
        SFBeneathTheRootsArenaBuff sFBeneathTheRootsArenaBuff = SFBeneathTheRootsArenaBuff.getRandomBuff();
        quv2.aaa(sFBeneathTheRootsArenaBuff);
        quv2.aaj(2, d);
        this.aaa(quv2, 0, 0.0f, 1.0f);
    }

    private void aab(quv quv2, double d) {
        if (quv2.voq() && quv2.vny()) {
            quv2.aaj(3, d);
            double d2 = this.cjdr.vpg();
            quv2.ala(d + d2);
            this.aaa(quv2, 1, 0.0f, 1.0f);
            this.aaa(quv2, 2, (float)(d2 / 1.0), 1.0f);
            this.aaf(quv2);
        } else if (quv2.voq() && !quv2.vny()) {
            this.aaa(quv2, 6, 0.0f, 1.0f);
            quv2.aaj(5, d);
            this.aaa(quv2, 7, 0.0f, 1.0f);
        }
    }

    private void aac(quv quv2, double d) {
        if (quv2.vnu().vrx() || quv2.vnv().vrx()) {
            this.aaa(quv2, 5, 0.0f, 1.0f);
            quv2.aaj(5, d);
            this.aaa(quv2, 7, 0.0f, 1.0f);
            return;
        }
        if (d >= quv2.voc()) {
            quv2.aaj(4, d);
            quv2.alb(d + this.cjdr.vph());
            this.aaa(quv2, 3, (float)(this.cjdr.vph() / 1.0), 1.0f);
            this.aaa(quv2);
        }
    }

    private float aad(quv quv2, double d) {
        double d2 = quv2.vod();
        if (d <= d2) {
            return 1.0f;
        }
        double d3 = this.cjdr.vpo();
        if (d3 <= 0.0) {
            return this.cjdr.vpp();
        }
        double d4 = Math.min(1.0, (d - d2) / d3);
        float f = this.cjdr.vpp();
        return (float)(1.0 - d4 * (1.0 - (double)f));
    }

    private void aae(quv quv2, double d) {
        if (!quv2.voi()) {
            return;
        }
        if (d < quv2.voj()) {
            return;
        }
        double d2 = this.cjdr.vpq();
        if (d2 <= 0.0) {
            d2 = 0.5;
        }
        quv2.alc(d + d2);
        SFGUID[] sFGUIDArray = quv2.voh();
        SFVector3 sFVector3 = quv2.vot();
        if (sFGUIDArray == null || sFGUIDArray.length == 0 || sFVector3 == null) {
            return;
        }
        float f = quv2.vou() * quv2.vog();
        float f2 = quv2.vou() * this.aad(quv2, d + d2);
        if (f2 >= f) {
            return;
        }
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            if (sFGUIDArray[i] == null) continue;
            gdl gdl2 = (gdl)this.MessageDelegator.aap(1038, this.getGUID(), sFGUIDArray[i]);
            gdl2.StartPosition = this.aaa(sFVector3, f, i, sFGUIDArray.length);
            gdl2.EndPosition = this.aaa(sFVector3, f2, i, sFGUIDArray.length);
            gdl2.aivs = new nir();
            gdl2.aivt = new nir();
            gdl2.Duration = d2;
            gdl2.StartTime = d;
            this.MessageDelegator.abd(gdl2);
        }
    }

    private SFVector3 aaa(SFVector3 sFVector3, float f, int n, int n2) {
        double d = Math.PI * 2 * (double)n / (double)n2;
        SFVector3 sFVector32 = new SFVector3();
        sFVector32.x = sFVector3.x + (float)(Math.cos(d) * (double)f);
        sFVector32.y = sFVector3.y;
        sFVector32.z = sFVector3.z + (float)(Math.sin(d) * (double)f);
        return sFVector32;
    }

    private void aaa(quv quv2) {
        SFVector3 sFVector3 = quv2.vot();
        if (sFVector3 == null || this.cjdr == null) {
            return;
        }
        int n = SFGamelogicInfo.sby().arm(this.cjdr.vpn());
        if (n <= 0) {
            nhv.aav(5, "SFBeneathTheRootsManager", "spawnStormRing() unknown StormMarkerResourceName '" + this.cjdr.vpn() + "'");
            return;
        }
        int n2 = this.cjdr.vpm();
        if (n2 < 4) {
            n2 = 4;
        }
        if (n2 > 99) {
            n2 = 99;
        }
        float f = quv2.vou() * quv2.vog();
        quv2.enw(n2);
        for (int i = 0; i < n2; ++i) {
            SFVector3 sFVector32 = this.aaa(sFVector3, f, i, n2);
            int n3 = 3000 + quv2.vnr() * 100 + i;
            this.aaa(n3, null, sFVector32, new nir(), n);
        }
        quv2.bub(true);
    }

    private void aab(quv quv2) {
        SFGUID[] sFGUIDArray = quv2.voh();
        if (sFGUIDArray != null) {
            for (int i = 0; i < sFGUIDArray.length; ++i) {
                if (sFGUIDArray[i] == null) continue;
                this.adh(sFGUIDArray[i], -1);
            }
        }
        quv2.enw(0);
        quv2.bub(false);
    }

    private void aaf(quv quv2, double d) {
        if (quv2.vnu().vrx() || quv2.vnv().vrx()) {
            quv2.bdc(1.0f);
            this.aaa(quv2, 5, 0.0f, 1.0f);
            quv2.aaj(5, d);
            this.aaa(quv2, 7, 0.0f, 1.0f);
            return;
        }
        quv2.bdc(this.aad(quv2, d));
        this.aae(quv2, d);
    }

    private void aag(quv quv2, double d) {
        boolean bl;
        if (!quv2.vor()) {
            this.aad(quv2);
            this.aae(quv2);
            this.aac(quv2);
            this.aab(quv2);
            quv2.bud(true);
        }
        boolean bl2 = quv2.vnu().vry() + quv2.vnv().vry() == 0;
        boolean bl3 = bl = d - quv2.vob() > 600.0;
        if (bl2 || bl) {
            quv2.aaj(6, d);
        }
    }

    private void aac(quv quv2) {
        if (this.cjdr == null) {
            return;
        }
        qve qve2 = quv2.vnu();
        qve qve3 = quv2.vnv();
        boolean bl = !qve2.vrx();
        boolean bl2 = !qve3.vrx();
        boolean bl3 = quv2.vny() || qve2.vrx() || qve3.vrx();
        int n = qve2.vrn();
        int n2 = qve3.vrn();
        if (!bl3 || qve2.vry() <= 0 || qve3.vry() > 0) {
            // empty if block
        }
    }

    private void aad(quv quv2) {
        SFVector3 sFVector3 = quv2.voy();
        if (sFVector3 == null) {
            return;
        }
        this.aaa(1000 + quv2.vnr(), null, sFVector3, new nir());
    }

    private void aae(quv quv2) {
        SFVector3 sFVector3 = quv2.vox();
        if (sFVector3 == null) {
            return;
        }
        this.aaa(2000 + quv2.vnr(), null, sFVector3, new nir(), SFResourceConstants.cjgr);
    }

    private void aab(gol gol2) {
        Integer n;
        SFGUID sFGUID = gol2.ajmt;
        Integer n2 = n = sFGUID != null ? (Integer)this.cjdy.get(sFGUID) : null;
        if (n == null || n < 0 || n >= this.cjds.size()) {
            this.aaa(gol2, null);
            return;
        }
        quv quv2 = (quv)this.cjds.get(n);
        ddr[] ddrArray = this.aad(quv2.voa());
        this.aaa(gol2, ddrArray);
        this.cjdy.remove(sFGUID);
        if (sFGUID.equals(quv2.vol())) {
            quv2.bri(null);
        }
        this.adh(sFGUID, -1);
    }

    private void aaa(gol gol2, ddr[] ddrArray) {
        gom gom2 = (gom)this.MessageDelegator.aap(6153, this.getGUID(), gol2.aej());
        gom2.nra = ddrArray;
        this.MessageDelegator.abd(gom2);
    }

    private ddr[] aad(qvf qvf2) {
        int[] nArray;
        ddr ddr2;
        int n;
        int n2 = qvf2 != null && qvf2.vrp() != null ? qvf2.vrp().getMinEquipmentTier() : 1;
        int n3 = qvf2 != null ? Math.max(1, qvf2.jpq()) : 2;
        int n4 = qvf2 != null ? Math.max(n3, qvf2.jpr()) : 5;
        ArrayList arrayList = ner.rzj();
        if (SFResourceConstants.ukv > 0) {
            int n5 = qvf2 != null ? qvf2.vsg() : 0;
            int n6 = qvf2 != null ? qvf2.vsh() : 0;
            n = n6 > 0 && n6 >= n5 ? n5 + (int)(Math.random() * (double)(n6 - n5 + 1)) : 100 * (n2 + 1) + (int)(Math.random() * 100.0 * (double)(n2 + 1));
            if (n > 0) {
                ddr2 = new ddr();
                ddr2.ResourceType = SFResourceConstants.ukv;
                ddr2.gjm = n;
                ddr2.twr = false;
                arrayList.add(ddr2);
            }
        }
        if (qvf2 != null && !qvf2.vsi().isEmpty()) {
            List list = qvf2.vsi();
            nArray = new int[list.size()];
            for (n = 0; n < list.size(); ++n) {
                nArray[n] = (Integer)list.get(n);
            }
        } else {
            nArray = this.vqy();
        }
        if (nArray.length > 0) {
            int n7 = n3 + (int)(Math.random() * (double)(n4 - n3 + 1));
            for (n = 0; n < n7; ++n) {
                ddr2 = new ddr();
                ddr2.ResourceType = nArray[(int)(Math.random() * (double)nArray.length)];
                ddr2.gjm = 1 + (int)(Math.random() * (double)(n2 + 2));
                ddr2.twr = false;
                arrayList.add(ddr2);
            }
        }
        ddr[] ddrArray = new ddr[arrayList.size()];
        arrayList.toArray(ddrArray);
        return ddrArray;
    }

    private int[] vqy() {
        int n;
        if (this.cjfa != null) {
            return this.cjfa;
        }
        int[] nArray = new int[]{SFResourceConstants.vgt, SFResourceConstants.uqo, SFResourceConstants.uqn, SFResourceConstants.uqp, SFResourceConstants.apv("r_Iron Ingot")};
        ArrayList arrayList = ner.rzj();
        for (n = 0; n < nArray.length; ++n) {
            if (nArray[n] <= 0) continue;
            arrayList.add(nArray[n]);
        }
        this.cjfa = new int[arrayList.size()];
        for (n = 0; n < arrayList.size(); ++n) {
            this.cjfa[n] = (Integer)arrayList.get(n);
        }
        return this.cjfa;
    }

    private void aaf(quv quv2) {
        this.aaa(quv2, 2, (float)(this.cjdr.vpg() / 1.0), 1.0f);
    }

    private void aaa(quv quv2, int n, float f, float f2) {
        this.aaa(quv2, quv2.vnu(), n, f, f2);
        this.aaa(quv2, quv2.vnv(), n, f, f2);
    }

    private void aaa(quv quv2, SFGUID sFGUID, int n) {
        if (sFGUID == null) {
            return;
        }
        qvp qvp2 = (qvp)this.MessageDelegator.aap(37123, this.getGUID(), sFGUID);
        qvp2.dqd = sFGUID;
        qvp2.cjiz = n;
        qvp2.cjic = quv2 != null ? quv2.vnr() : -1;
        qvp2.uac = nju.cjmq != null ? nju.cjmq : "";
        this.MessageDelegator.abd(qvp2);
    }

    private void aaa(quv quv2, qve qve2, int n, float f, float f2) {
        if (qve2 == null) {
            return;
        }
        qvf qvf2 = quv2.voa();
        int n2 = qvf2 != null ? this.aac(qvf2) : 0;
        for (SFGUID sFGUID : qve2.vrk()) {
            qvp qvp2 = (qvp)this.MessageDelegator.aap(37123, this.getGUID(), sFGUID);
            qvp2.dqd = sFGUID;
            qvp2.cjiz = n;
            qvp2.cjic = quv2.vnr();
            qvp2.uac = nju.cjmq != null ? nju.cjmq : "";
            qvp2.cjja = f;
            qvp2.cjjb = f2;
            qvp2.drk = quv2.voo();
            qvp2.cjjc = n2;
            this.MessageDelegator.abd(qvp2);
        }
    }

    private void aah(quv quv2, double d) {
        for (SFGUID sFGUID : quv2.vnu().vrk()) {
            this.cjdu.remove(sFGUID);
        }
        for (SFGUID sFGUID : quv2.vnv().vrk()) {
            this.cjdu.remove(sFGUID);
        }
        if (quv2.vnw()) {
            this.cjdt.aaa(quv2.vnu());
        }
        if (quv2.vom() != null) {
            this.cjdx.remove(quv2.vom());
        }
        if (quv2.vol() != null) {
            this.cjdy.remove(quv2.vol());
        }
        this.adh(quv2.vom(), -1);
        this.adh(quv2.vol(), -1);
        this.adh(quv2.von(), -1);
        this.aab(quv2);
        quv2.aiq(d);
    }

    private void adh(SFGUID sFGUID, int n) {
        if (sFGUID == null) {
            return;
        }
        fpe fpe2 = (fpe)this.MessageDelegator.aap(25347, this.getGUID(), this.eoh(n >= 0 ? n : sFGUID.getNodeID()));
        fpe2.awx(false);
        fpe2.bhl(sFGUID);
        this.MessageDelegator.abd(fpe2);
    }

    private void aaa(qvh qvh2) {
        qvg qvg2;
        SFGUID sFGUID = qvh2.aej();
        SFGUID sFGUID2 = qvh2.mvx;
        if (this.cjdr == null || this.cjdt == null) {
            this.aaa(sFGUID, sFGUID2, 6, -1, null);
            return;
        }
        if (sFGUID2 == null) {
            this.aaa(sFGUID, null, 6, -1, null);
            return;
        }
        if (qvh2.cjgi != null && this.cjdx.containsKey(qvh2.cjgi)) {
            this.aae(sFGUID, sFGUID2, qvh2.cjgi);
            return;
        }
        if (this.cjdu.containsKey(sFGUID2)) {
            this.aaa(sFGUID, sFGUID2, 4, -1, null);
            return;
        }
        qvg qvg3 = qvg2 = qvh2.cjgi != null ? (qvg)this.cjdw.get(qvh2.cjgi) : null;
        if (qvg2 == null || qvg2.vrp() == null || qvg2.vns() == null) {
            this.aaa(sFGUID, sFGUID2, 6, -1, null);
            return;
        }
        qvf qvf2 = this.cjdr.aaa(qvg2.vrp(), qvg2.vns());
        if (qvf2 == null) {
            this.aaa(sFGUID, sFGUID2, 6, -1, null);
            return;
        }
        int n = qvf2.eou(qvf2.vsa());
        int n2 = this.cjdr.vpy() > 0 ? this.cjdr.vpy() : 1000;
        qve qve2 = new qve(0);
        qve2.awn(sFGUID2);
        qve2.eok(n2);
        qve2.eol(n);
        qve2.aab(qvg2.vrp());
        qve2.cfc(qvg2.vrq());
        qve2.aaa(qvg2.vns());
        qve2.ama(qvg2.cvt());
        double d = this.MessageDelegator.fcs().TotalTime;
        quv quv2 = this.cjdt.aaa(qve2, d);
        if (quv2 == null) {
            this.aaa(sFGUID, sFGUID2, 3, -1, null);
            return;
        }
        quv2.aaa(qvf2);
        this.cjdu.put(sFGUID2, quv2.vnr());
        if (quv2.hcv() == 0) {
            quv2.aaj(1, d);
        }
        if (qvh2.cjgi != null) {
            this.bro(qvh2.cjgi);
        }
        SFVector3 sFVector3 = quv2.vnw() && !quv2.vnx() ? quv2.vov() : quv2.vow();
        this.aaa(sFGUID, sFGUID2, 0, quv2.vnr(), sFVector3, qvg2);
    }

    private void aaa(qvk qvk2) {
        if (this.cjdr == null || this.cjdt == null || qvk2 == null || qvk2.dqd == null) {
            nhv.aav(5, "SFBeneathTheRootsManager", "handleInstanceAdmit() not ready, or no player: " + String.valueOf(qvk2));
            return;
        }
        if (this.cjdu.containsKey(qvk2.dqd)) {
            nhv.aav(3, "SFBeneathTheRootsManager", "handleInstanceAdmit() player " + String.valueOf(qvk2.dqd) + " is already in an arena; ignoring");
            return;
        }
        List list = this.cjdr.vpb();
        if (list == null || list.isEmpty()) {
            nhv.aav(5, "SFBeneathTheRootsManager", "handleInstanceAdmit() no tier configs loaded - cannot open an arena");
            return;
        }
        qvf qvf2 = (qvf)list.get(0);
        int n = this.cjdr.vpy() > 0 ? this.cjdr.vpy() : 1000;
        qve qve2 = new qve(0);
        qve2.awn(qvk2.dqd);
        qve2.eok(n);
        qve2.eol(qvf2.eou(qvf2.vsa()));
        qve2.aab(qvf2.vrp());
        qve2.aaa(qvf2.vns());
        double d = this.MessageDelegator.fcs().TotalTime;
        quv quv2 = this.aaa(qvk2.cjby, qvf2);
        if (quv2 == null) {
            nhv.aav(5, "SFBeneathTheRootsManager", "handleInstanceAdmit() no usable slot for " + String.valueOf(qvk2.dqd) + " (lease reserved " + qvk2.cjby + ")");
            return;
        }
        qve qve3 = quv2.vnu().vrk().isEmpty() || quv2.vnu().vrk().contains(qvk2.dqd) ? quv2.vnu() : quv2.vnv();
        boolean bl = qve3 == quv2.vnu();
        SFVector3 sFVector3 = bl ? quv2.vov() : quv2.vow();
        qve2.ama(sFVector3);
        if (!qve3.vrk().contains(qvk2.dqd)) {
            qve3.awn(qvk2.dqd);
            if (qvk2.mvx != null && !qve3.vrl().contains(qvk2.mvx)) {
                qve3.vrl().add(qvk2.mvx);
            }
        }
        qve3.eok(n);
        qve3.eol(qve2.vro());
        qve3.aab(qvf2.vrp());
        qve3.aaa(qvf2.vns());
        qve3.ama(sFVector3);
        qve3.alj(d);
        quv2.aaa(qvf2.vrp());
        quv2.aaa(qvf2);
        this.cjdu.put(qvk2.dqd, quv2.vnr());
        if (quv2.hcv() == 0) {
            quv2.aaj(1, d);
        }
        nhv.aav(3, "SFBeneathTheRootsManager", "handleInstanceAdmit() admitted " + String.valueOf(qvk2.dqd) + " to slot " + quv2.vnr() + " (tier " + String.valueOf((Object)qvf2.vrp()) + ", size " + String.valueOf((Object)qvf2.vns()) + ") - arena opening on this satellite");
    }

    private quv aaa(int n, qvf qvf2) {
        if (n >= 0 && n < this.cjds.size()) {
            boolean bl;
            quv quv2 = (quv)this.cjds.get(n);
            int n2 = quv2.hcv();
            boolean bl2 = bl = n2 == 0 || n2 == 1 || n2 == 2;
            if (bl) {
                return quv2;
            }
            nhv.aav(4, "SFBeneathTheRootsManager", "resolveReservedSlot() lease reserved slot " + n + " but it is " + quv2.vnt() + " - falling back to a free slot");
        } else if (n != -1) {
            nhv.aav(4, "SFBeneathTheRootsManager", "resolveReservedSlot() lease reserved slot " + n + " which does not exist on this satellite - falling back to a free slot");
        }
        for (int i = 0; i < this.cjds.size(); ++i) {
            quv quv3 = (quv)this.cjds.get(i);
            if (!quv3.isAvailable() || quv3.vns() != qvf2.vns()) continue;
            return quv3;
        }
        return null;
    }

    private void aae(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3) {
        SFVector3 sFVector3;
        Integer n = (Integer)this.cjdx.get(sFGUID3);
        if (n == null || n < 0 || n >= this.cjds.size()) {
            this.aaa(sFGUID, sFGUID2, 6, -1, null);
            return;
        }
        quv quv2 = (quv)this.cjds.get(n);
        qve qve2 = quv2.brm(sFGUID2);
        SFVector3 sFVector32 = sFVector3 = qve2 != null ? qve2.vrs() : null;
        if (sFVector3 == null && quv2.vnw()) {
            sFVector3 = quv2.vnu().vrs();
        }
        if (sFVector3 == null && quv2.vnx()) {
            sFVector3 = quv2.vnv().vrs();
        }
        if (sFVector3 == null) {
            this.aaa(sFGUID, sFGUID2, 6, -1, null);
            return;
        }
        this.aaa(quv2, sFGUID2, 8);
        if (qve2 != null) {
            qve2.vrk().remove(sFGUID2);
            qve2.vrl().remove(sFGUID2);
            if (qve2.vry() == 0) {
                qve2.buf(true);
            }
        }
        this.cjdu.remove(sFGUID2);
        if (this.cjdt != null && this.cjdt.brs(sFGUID2)) {
            nhv.aav(3, "SFBeneathTheRootsManager", "handleExitPortalUse() dropped the matchmaker queue entry for " + String.valueOf(sFGUID2));
        }
        this.aaa(sFGUID, sFGUID2, 0, n, sFVector3);
    }

    private void aaa(qvj qvj2) {
        quv quv2;
        qve qve2;
        Integer n;
        if (this.cjdt != null && this.cjdt.brs(qvj2.dqd)) {
            nhv.aav(3, "SFBeneathTheRootsManager", "handleExitMessage() dropped the matchmaker queue entry for " + String.valueOf(qvj2.dqd));
        }
        if ((n = (Integer)this.cjdu.get(qvj2.dqd)) == null) {
            return;
        }
        if (n >= 0 && n < this.cjds.size() && (qve2 = (quv2 = (quv)this.cjds.get(n)).brm(qvj2.dqd)) != null) {
            qve2.vrk().remove(qvj2.dqd);
            qve2.vrl().remove(qvj2.dqd);
            if (qve2.vry() == 0) {
                qve2.buf(true);
            }
        }
        this.cjdu.remove(qvj2.dqd);
        if (n >= 0 && n < this.cjds.size() && (quv2 = (quv)this.cjds.get(n)).hcv() == 1 && !quv2.vnw() && !quv2.vnx()) {
            nhv.aav(3, "SFBeneathTheRootsManager", "handleExitMessage() slot " + n + " was reserved but never started and is now empty - releasing it.");
            this.aah(quv2, this.MessageDelegator.fcs().TotalTime);
        }
    }

    private void aaa(qvq qvq2) {
        switch (qvq2.ajyf) {
            case 1: {
                this.vqz();
                break;
            }
            case 0: {
                this.eoi(qvq2.cjim);
                break;
            }
            case 2: {
                this.biv();
            }
        }
    }

    private void eoi(int n) {
        for (qvg qvg2 : this.cjdv) {
            if (qvg2.hcv() != 0) continue;
            qvg2.all(0.0);
            if (n >= 0 && n < SFBeneathTheRootsTier.values().length) {
                qvg2.aab(SFBeneathTheRootsTier.values()[n]);
            }
            nhv.aav(0, "SFBeneathTheRootsManager", "Triggered immediate tree spawn");
            return;
        }
        nhv.aav(0, "SFBeneathTheRootsManager", "No idle tree slots available for trigger");
    }

    private void biv() {
        double d = this.MessageDelegator.fcs().TotalTime;
        for (Object object : this.cjdv) {
            if (((qvg)object).hcv() == 3) {
                this.aae((qvg)object);
                this.aai((qvg)object);
            }
            ((qvg)object).aan(d, this.cjdr.vqc());
        }
        for (Object object : this.cjds) {
            if (((quv)object).isAvailable()) continue;
            this.aab((quv)object);
            ((quv)object).aiq(d);
        }
        this.cjdu.clear();
        nhv.aav(0, "SFBeneathTheRootsManager", "System reset complete");
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, int n, int n2, SFVector3 sFVector3) {
        this.aaa(sFGUID, sFGUID2, n, n2, sFVector3, null);
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, int n, int n2, SFVector3 sFVector3, qvg qvg2) {
        if (sFGUID == null) {
            return;
        }
        qvi qvi2 = (qvi)this.MessageDelegator.aap(37122, this.getGUID(), sFGUID);
        qvi2.dqd = sFGUID2;
        qvi2.cdzw = n;
        qvi2.cjic = n2;
        qvi2.aak = sFVector3;
        if (qvi2.bsg() && qvg2 != null && qvg2.vsm() && this.cfb(qvg2.vrq()) != null) {
            qvi2.cjid = qvg2.vsk();
            qvi2.cjie = qvg2.vrq();
        } else if (qvi2.bsg() && this.cjek) {
            qvi2.cjid = this.cjel != null ? this.cjel : "";
            qvi2.cjie = this.cjem != null ? this.cjem : "";
        }
        this.MessageDelegator.abd(qvi2);
    }

    private void vqz() {
        int n = 0;
        int n2 = 0;
        for (quv object : this.cjds) {
            if (object.isAvailable()) {
                ++n;
                continue;
            }
            ++n2;
        }
        int n3 = 0;
        for (qvg qvg2 : this.cjdv) {
            if (qvg2.hcv() != 3) continue;
            ++n3;
        }
        nhv.aav(0, "SFBeneathTheRootsManager", "Status: " + this.cjds.size() + " slots (" + n + " avail, " + n2 + " active), " + n3 + " live trees, " + this.cjdu.size() + " players in arenas");
        for (SFBeneathTheRootsArenaSize sFBeneathTheRootsArenaSize : SFBeneathTheRootsArenaSize.values()) {
            nhv.aav(0, "SFBeneathTheRootsManager", "  " + sFBeneathTheRootsArenaSize.getDisplayName() + " queue: " + this.cjdt.aad(sFBeneathTheRootsArenaSize));
        }
    }

    public quv brq(SFGUID sFGUID) {
        Integer n = (Integer)this.cjdu.get(sFGUID);
        if (n == null || n < 0 || n >= this.cjds.size()) {
            return null;
        }
        return (quv)this.cjds.get(n);
    }

    public boolean brr(SFGUID sFGUID) {
        return this.cjdu.containsKey(sFGUID);
    }

    public qux vra() {
        return this.cjdr;
    }
}

