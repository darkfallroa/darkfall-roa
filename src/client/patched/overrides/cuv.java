// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.duel.SFDuelMemberStatus;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.character.SFCharacterToClientSQLResultMessage;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class cuv
extends cuu {
    private final cuc rpu;
    private cui rpv = null;
    private cdm rer = null;
    private cpt qmp = null;
    private cwp rpw = null;
    private dgg rpx = null;
    private chk rpy = null;
    private coe rfx = null;
    private cvc rpz = null;
    private nhe rqa = null;
    private cvg rqb = null;
    private boolean res = false;
    private cuj rqc = null;
    private double ckne = 0.0;
    private SFGUID rqd = null;
    private SFGUID rqe = null;
    private chi pbn = null;
    private boolean rqf = false;
    private Map rqg;
    private cup rqh = null;
    private cuo rqi;
    private cun rqj = null;
    private ctz rqk = null;
    private double rql = 0.0;
    private boolean rqm = false;
    private boolean rqn = false;
    private boolean rqo = false;
    private SFGUID rqp = null;
    private int cnxy;
    private double cnxz;
    private SFDuelMemberStatus rqq = SFDuelMemberStatus.NONE;
    private boolean rqr = false;
    private Map rqs = ner.rzk();
    private Set rqt = ner.rzl();
    private final Map rqu = new EnumMap(SFPaperdollConstants$LayerTypes.class);
    private static final int rqv = 16404;

    public cuv() {
        super(false);
        this.rpu = new cuc(this);
        this.rpy = new chk(this);
        this.rfx = new coe((cnx)this.rpt);
        this.rpz = new cvc(this);
        this.rqh = new cup(this);
        this.rqj = new cun(this);
        this.rqi = new cuo(this);
    }

    public final cso hap() {
        return this.rpu;
    }

    public final cui hft() {
        return this.rpv;
    }

    public final cdl hag() {
        return this.rer;
    }

    public final void aab(cdl cdl2) {
        this.rer = (cdm)cdl2;
    }

    public final cps hcb() {
        return this.qmp;
    }

    public final void aaa(cps cps2) {
        this.qmp = (cpt)cps2;
    }

    public final cwp hfu() {
        return this.rpw;
    }

    public final dgg hfv() {
        return this.rpx;
    }

    public final chk har() {
        return this.rpy;
    }

    public final coe hfw() {
        return this.rfx;
    }

    public final cvc hfx() {
        return this.rpz;
    }

    public final boolean hal() {
        return this.res;
    }

    public final void aow(boolean bl) {
        this.res = bl;
        if (this.res) {
            this.rpv = new cui(this);
            this.rpu.hdm().hct();
        }
    }

    public final cuj hfy() {
        return this.rqc;
    }

    public final void aaa(cuj cuj2) {
        this.rqc = cuj2;
    }

    public void hfz() {
        this.rqm = false;
        this.rqo = false;
        this.rqr = false;
    }

    public void aox(boolean bl) {
        this.rqo = bl;
    }

    public void cleanUp() {
        if (this.rpw != null) {
            this.MessageDelegator.aoi(this.rpw.getGUID());
            this.rpw = null;
        }
        if (this.rqh != null) {
            this.MessageDelegator.aoi(this.rqh.getGUID());
            this.rqh = null;
        }
        if (this.rqi != null) {
            this.MessageDelegator.aoi(this.rqi.getGUID());
            this.rqi = null;
        }
        if (this.rqj != null) {
            this.MessageDelegator.aoi(this.rqj.getGUID());
            this.rqj = null;
        }
        if (this.rqb != null) {
            this.rqb.cleanUp();
            this.rqb = null;
        }
        super.cleanUp();
    }

    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.qmp != null) {
            this.qmp.adm(sFGameTime);
        }
        this.rfx.abj(sFGameTime);
        this.vvn();
        if (this.rqm && !this.rqo) {
            this.hgl();
        } else if (this.rqr && this.hga()) {
            this.hgb();
            this.hgl();
        }
        this.adh(sFGameTime);
    }

    private void adh(SFGameTime sFGameTime) {
        if (!this.hal()) {
            return;
        }
        if (sFGameTime.TotalTime - this.ckne < 0.25) {
            return;
        }
        if (this.had() == null || !this.had().bzl(SFSkillConstants.wdz)) {
            return;
        }
        if (net.dgh == null) {
            return;
        }
        nir nir2 = null;
        if (this.gdz() != null) {
            nir2 = chn.aus((SFGUID)this.gdz().getGUID());
        }
        if (nir2 == null) {
            nir2 = chn.aus((SFGUID)this.GUID);
        }
        if (nir2 == null) {
            return;
        }
        this.ckne = sFGameTime.TotalTime;
        rai rai2 = (rai)this.MessageDelegator.aap(4638, this.GUID, net.dgh);
        rai2.ckpq = new nir(nir2);
        this.MessageDelegator.abc((SFMessageBase)rai2);
    }

    private static boolean bjx(int n) {
        return n == SFSkillConstants.wgx || n == SFSkillConstants.wgy;
    }

    private boolean hga() {
        cys cys2;
        if (this.rpu == null) {
            return false;
        }
        if (this.rpu.hdr()) {
            cys cys3 = this.rpu.dtp();
            if (cys3 instanceof cyk) {
                return ((cyk)cys3).hrp();
            }
        } else if (this.rpu.hds() && (cys2 = this.rpu.dtp()) instanceof cym) {
            return ((cym)cys2).hrp();
        }
        return false;
    }

    private void hgb() {
        cys cys2;
        if (this.rpu == null) {
            return;
        }
        if (this.rpu.hdr()) {
            cys cys3 = this.rpu.dtp();
            if (cys3 instanceof cyk) {
                ((cyk)cys3).hrm();
            }
        } else if (this.rpu.hds() && (cys2 = this.rpu.dtp()) instanceof cym) {
            ((cym)cys2).hrm();
        }
    }

    public void initialize() {
        int n;
        super.initialize();
        this.rpu.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.rpu);
        this.rqh.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.rqh);
        this.rqi.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.rqi);
        this.rqj.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.rqj);
        if (this.res) {
            n = !this.rcu.jbv() ? 1 : 0;
            ((coi)this.rpt).anw(n != 0);
            this.rpx = new dgg();
            this.rpx.setGUID(this.MessageDelegator.kbu());
            this.rpx.aaa(this);
            this.MessageDelegator.aaa((SFObject)this.rpx);
            cis.aaa((rkr)new rlv(this));
            this.rpy.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa((SFObject)this.rpy);
        }
        if (!SFDarkfallConfig.saf()) {
            this.rpw = new cwp();
            this.rpw.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa((SFObject)this.rpw);
        }
        if (this.res) {
            n = this.hbf().fgo();
            net.dgh = net.acw((SFGUID)this.GUID, (int)n);
            net.bpgx = net.bms((SFGUID)net.dgh);
            this.rqk = new ctz(this);
        }
        this.rqb = new cvg(this);
    }

    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 282: {
                this.aaa((mac)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void aaa(mac mac2) {
        switch (mac2.aftq) {
            case 1: {
                mac2.biuo = "" + SFDarkfallConfig.dep.ordinal();
                mac2.ahae = true;
                mac2.bfa(mac2.aej());
                mac2.aal(this.getGUID());
                this.MessageDelegator.aab((SFMiddlewareMessage)mac2);
            }
        }
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kov()) {
            case 4864: {
                if (this.rpx == null) {
                    return;
                }
                this.rpx.receiveMessage(sFMessageBase);
                return;
            }
            case 16384: {
                if (this.qmp == null) {
                    return;
                }
                this.qmp.receiveMessage(sFMessageBase);
                return;
            }
        }
        switch (sFMessageBase.kor()) {
            case 2823: {
                this.aaa((fsq)sFMessageBase);
                break;
            }
            case 2822: {
                this.aaa((fsp)sFMessageBase);
                break;
            }
            case 5121: {
                this.rpu.receiveMessage(sFMessageBase);
                break;
            }
            case 2569: {
                this.rpx.receiveMessage(sFMessageBase);
                break;
            }
            case 9241: {
                this.aaa((foz)sFMessageBase);
                break;
            }
            case 7686: {
                this.aaa((gps)sFMessageBase);
                break;
            }
            case 7689: {
                this.aac((gpx)sFMessageBase);
                break;
            }
            case 12844: {
                this.aaa((SFCharacterToClientSQLResultMessage)sFMessageBase);
                break;
            }
            case 26636: {
                this.aaa((gbz)sFMessageBase);
                break;
            }
            case 12809: {
                if (this.rpy != null && this.rpy.fwu() != null) {
                    sFMessageBase.bfa(this.rpy.fwu());
                    this.MessageDelegator.abd(sFMessageBase);
                    break;
                }
                nhv.aav((int)5, (String)"SFPlayerObjectClient", (String)"receiveMessage() Cannot relay SFCharacterProgressMessage to listener.");
                break;
            }
            case 33301: {
                this.aaa((fkt)sFMessageBase);
                break;
            }
            case 33299: {
                fkp fkp2 = (fkp)sFMessageBase;
                if (fkp2.zie != 6 || fkp2.cief <= this.cnxy) break;
                this.cnxy = fkp2.cief;
                this.cnxz = fkp2.gog == 1 ? this.MessageDelegator.fcs().TotalTime + 5.0 : 0.0;
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fkt fkt2) {
        this.rqp = fkt2.ahoo;
        this.rqq = fkt2.ahop == null ? SFDuelMemberStatus.NONE : fkt2.ahop.euz();
        this.hgg();
    }

    protected void aaa(fei fei2) {
        switch (fei2.kor()) {
            case 16648: {
                if (this.rqk == null) break;
                this.rqk.aaa(fei2);
                break;
            }
            default: {
                super.aaa(fei2);
            }
        }
    }

    private void aaa(gps gps2) {
        switch (gps2.Type) {
            case 1: {
                this.aac(gps2);
                break;
            }
            case 2: {
                this.aad(gps2);
                break;
            }
            case 3: {
                this.hge();
                break;
            }
            case 4: {
                this.aab(gps2);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    private void aaa(SFCharacterToClientSQLResultMessage sFCharacterToClientSQLResultMessage) {
        SFCharacterToClientSQLResultMessage.ResultTypes resultTypes = SFCharacterToClientSQLResultMessage.ResultTypes.fromInt((int)sFCharacterToClientSQLResultMessage.afze);
        switch (cuw.rqx[resultTypes.ordinal()]) {
            case 1: {
                Object object;
                Object object2;
                this.rqs.clear();
                for (int i = 0; i < sFCharacterToClientSQLResultMessage.afzd.sql().length; ++i) {
                    noj[] nojArray = sFCharacterToClientSQLResultMessage.afzd.sql()[i].sqn();
                    object2 = new nje();
                    object2.aaa(nojArray);
                    object = (List)this.rqs.get(object2.eld());
                    if (object == null) {
                        object = ner.rzj();
                        this.rqs.put(object2.eld(), object);
                    }
                    object.add(object2);
                }
                this.aac(sFCharacterToClientSQLResultMessage.afzf);
                Iterator iterator = this.rqt.iterator();
                while (iterator.hasNext()) {
                    int n = (Integer)iterator.next();
                    object2 = (List)this.rqs.get(n);
                    if (object2 == null) continue;
                    object = object2.iterator();
                    while (object.hasNext()) {
                        nje nje2 = (nje)object.next();
                        gpx gpx2 = (gpx)this.MessageDelegator.aap(7689, this.GUID, this.GUID);
                        gpx2.setType(gpx.ajog);
                        gpx2.aou(nje2.fnn().ordinal());
                        gpx2.aaa(nje2);
                        this.aac(gpx2);
                    }
                }
                break;
            }
        }
    }

    public int[] hgc() {
        if (this.rqt.isEmpty()) {
            return new int[0];
        }
        int[] nArray = new int[this.rqt.size()];
        int n = 0;
        for (Integer n2 : this.rqt) {
            nArray[n] = n2;
            ++n;
        }
        return nArray;
    }

    public void aac(int[] nArray) {
        this.rqt.clear();
        int[] nArray2 = nArray;
        int n = nArray2.length;
        for (int i = 0; i < n; ++i) {
            Integer n2 = nArray2[i];
            this.rqt.add(n2);
        }
    }

    private void aac(gpx gpx2) {
        if (gpx2.getType() == gpx.ajog) {
            this.qmp.aab(gpx2);
        } else if (gpx2.getType() == gpx.ajoh) {
            this.qmp.aaa(gpx2);
        }
        if (((coi)this.rpt).gpu().heg()) {
            ((coi)this.rpt).gpu().heh();
        }
    }

    public boolean hgd() {
        if (this.MessageDelegator != null && this.MessageDelegator.fcs().TotalTime < this.cnxz) {
            return true;
        }
        if (this.MessageDelegator == null) {
            return false;
        }
        return this.MessageDelegator.fcs().TotalTime - this.rql < 1.0;
    }

    private void aaa(gbz gbz2) {
        if (this.haq() == null || !this.haq().gnz()) {
            this.gdz().aak(gbz2.Position, gbz2.Rotation);
            this.rql = this.MessageDelegator.fcs().TotalTime;
        }
    }

    private void aab(gps gps2) {
        if (!this.rqf) {
            return;
        }
        Map map = this.qmp.gso();
        this.rqg = ner.rzk();
        for (Map.Entry cpe22 : map.entrySet()) {
            this.rqg.put((SFPaperdollConstants$LayerTypes)((Object)cpe22.getKey()), ((cpf)cpe22.getValue()).gqx());
        }
        SFColorRGBA sFColorRGBA = new SFColorRGBA(this.qmp.gsr());
        cpe cpe2 = new cpe();
        cpe2.Color = sFColorRGBA;
        cpe2.hdo = SFPaperdollConstants$LayerTypes.LAYER_SKIN_COLOR;
        this.rqg.put(cpe2.hdo, cpe2);
        sFColorRGBA = new SFColorRGBA(this.qmp.gsq());
        cpe cpe3 = new cpe();
        cpe3.Color = sFColorRGBA;
        cpe3.hdo = SFPaperdollConstants$LayerTypes.LAYER_HAIR_COLOR;
        this.rqg.put(cpe3.hdo, cpe3);
        sFColorRGBA = (gpt)this.MessageDelegator.aap(7688, this.GUID, gps2.aej());
        sFColorRGBA.qmt = new HashMap(this.rqg);
        sFColorRGBA.ago = 1;
        this.MessageDelegator.abd((SFMessageBase)sFColorRGBA);
    }

    private void aac(gps gps2) {
        if (this.qmp != null) {
            this.qmp.qrh = true;
        }
        if (this.rqf) {
            return;
        }
        this.rqf = true;
        Map map = this.qmp.gso();
        this.rqg = ner.rzk();
        for (Map.Entry cpe22 : map.entrySet()) {
            this.rqg.put((SFPaperdollConstants$LayerTypes)((Object)cpe22.getKey()), ((cpf)cpe22.getValue()).gqx());
        }
        SFColorRGBA sFColorRGBA = new SFColorRGBA(this.qmp.gsr());
        cpe cpe2 = new cpe();
        cpe2.Color = sFColorRGBA;
        cpe2.hdo = SFPaperdollConstants$LayerTypes.LAYER_SKIN_COLOR;
        this.rqg.put(cpe2.hdo, cpe2);
        sFColorRGBA = new SFColorRGBA(this.qmp.gsq());
        cpe cpe3 = new cpe();
        cpe3.Color = sFColorRGBA;
        cpe3.hdo = SFPaperdollConstants$LayerTypes.LAYER_HAIR_COLOR;
        this.rqg.put(cpe3.hdo, cpe3);
        sFColorRGBA = (gpt)this.MessageDelegator.aap(7688, this.GUID, gps2.aej());
        sFColorRGBA.ago = 1;
        sFColorRGBA.qmt = new HashMap(this.rqg);
        this.MessageDelegator.abd((SFMessageBase)sFColorRGBA);
    }

    private void aad(gps gps2) {
        cpf cpf2;
        if (!this.rqf) {
            return;
        }
        this.rqf = false;
        Map map = this.qmp.gso();
        for (Map.Entry entry : map.entrySet()) {
            cpf2 = (cpf)entry.getValue();
            this.aad(cpf2.ResourceType, cpf2.hdo);
        }
        for (Map.Entry entry : this.rqg.entrySet()) {
            asi asi2;
            cpf2 = (cpf)entry.getValue();
            if (cpf2.hdo == SFPaperdollConstants$LayerTypes.LAYER_SKIN_COLOR) {
                asi2 = new asi();
                asi2.dhv = 3;
                asi2.glo = ((cpe)cpf2).Color;
                this.qmp.aad((asq)asi2);
                continue;
            }
            if (cpf2.hdo == SFPaperdollConstants$LayerTypes.LAYER_HAIR_COLOR) {
                asi2 = new asi();
                asi2.dhv = 2;
                asi2.glo = ((cpe)cpf2).Color;
                this.qmp.aad((asq)asi2);
                continue;
            }
            this.aac(cpf2.ResourceType, cpf2.hdo);
        }
        this.rqg.clear();
        this.rqu.clear();
        if (this.qmp != null) {
            this.qmp.qrh = false;
        }
    }

    private void hge() {
        cpf cpf2;
        if (!this.rqf) {
            return;
        }
        Map map = this.qmp.gso();
        for (Map.Entry entry : map.entrySet()) {
            cpf2 = (cpf)entry.getValue();
            this.aad(cpf2.ResourceType, cpf2.hdo);
        }
        for (Map.Entry entry : this.rqg.entrySet()) {
            asi asi2;
            cpf2 = (cpf)entry.getValue();
            if (cpf2.hdo == SFPaperdollConstants$LayerTypes.LAYER_SKIN_COLOR) {
                asi2 = new asi();
                asi2.dhv = 3;
                asi2.glo = ((cpe)cpf2).Color;
                this.qmp.aad((asq)asi2);
                continue;
            }
            if (cpf2.hdo == SFPaperdollConstants$LayerTypes.LAYER_HAIR_COLOR) {
                asi2 = new asi();
                asi2.dhv = 2;
                asi2.glo = ((cpe)cpf2).Color;
                this.qmp.aad((asq)asi2);
                continue;
            }
            this.aac(cpf2.ResourceType, cpf2.hdo);
        }
    }

    private void aaa(foz foz2) {
        if (foz2.hig == SFFunctionConstants.nik) {
            if (foz2.rjq == 1) {
                this.aac(foz2.ResourceType, this.getLayerType(foz2.ResourceType));
            } else if (foz2.rjq == 2) {
                this.aad(foz2.ResourceType, this.getLayerType(foz2.ResourceType));
            } else if (foz2.rjq == 3) {
                asi asi2 = new asi();
                asi2.dhv = 2;
                asi2.glo = foz2.Color;
                this.qmp.aad((asq)asi2);
            } else if (foz2.rjq == 4) {
                asi asi3 = new asi();
                asi3.dhv = 3;
                asi3.glo = foz2.Color;
                this.qmp.aad((asq)asi3);
            } else {
                nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"changeVisualFeature() : Function not supported!");
            }
        } else {
            nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"changeVisualFeature() : Something is wrong!");
            assert (false);
        }
    }

    private void aac(int n, SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        assert (n > 0);
        assert (sFPaperdollConstants$LayerTypes != null);
        if (!ResourceTree.adz(n, SFResourceConstants.ulw)) {
            return;
        }
        cpf cpf2 = (cpf)this.rqu.get((Object)sFPaperdollConstants$LayerTypes);
        if (cpf2 != null) {
            this.aad(cpf2.ResourceType, sFPaperdollConstants$LayerTypes);
        }
        cpf2 = new cpf();
        cpf2.ResourceType = n;
        cpf2.hdo = sFPaperdollConstants$LayerTypes;
        this.rqu.put(sFPaperdollConstants$LayerTypes, cpf2);
        atk atk2 = new atk();
        atk2.dhv = 16404;
        atk2.goz = 1;
        atk2.ResourceType = cpf2.ResourceType;
        this.qmp.aad((asq)atk2);
    }

    private void aad(int n, SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        assert (n > 0);
        assert (sFPaperdollConstants$LayerTypes != null);
        if (!ResourceTree.adz(n, SFResourceConstants.ulw)) {
            return;
        }
        cpf cpf2 = (cpf)this.rqu.remove((Object)sFPaperdollConstants$LayerTypes);
        if (cpf2 == null) {
            return;
        }
        atk atk2 = new atk();
        atk2.dhv = 16404;
        atk2.goz = 4;
        atk2.ResourceType = cpf2.ResourceType;
        this.qmp.aad((asq)atk2);
    }

    private SFPaperdollConstants$LayerTypes getLayerType(int n) {
        njb njb2 = (njb)ResourceTree.dxj(n);
        if (njb2 == null) {
            return null;
        }
        return njb2.fnn();
    }

    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        this.MessageDelegator.aoi(this.rpu.getGUID());
        if (this.res) {
            this.MessageDelegator.aoi(this.rpx.getGUID());
            this.MessageDelegator.aoi(this.rpy.getGUID());
        }
        if (this.rqd != null) {
            this.hgi();
        }
        if (this.rqe != null) {
            this.hgj();
        }
    }

    public final void any(boolean bl) {
        if (this.rpw == null) {
            return;
        }
        cwq cwq2 = this.rpw.hlw();
        if (cwq2 != null) {
            cwq2.api(bl);
        }
    }

    public void aaa(String string, float f, float f2) {
        if (this.rpw == null) {
            return;
        }
        cwr cwr2 = this.rpw.hlw().hlz();
        if (cwr2 != null) {
            cwr2.aaa(this.gdz().gav(), string, f, f2);
        }
    }

    private void aaa(fsq fsq2) {
        if (!this.res) {
            return;
        }
        if (fsq2.ldu() == null) {
            return;
        }
        if (fsq2.getDeltaRotation() == null) {
            return;
        }
        if (fsq2.ldv() == null) {
            return;
        }
        if (this.gdz() == null) {
            return;
        }
        this.rpu.aab(fsq2.ldu(), fsq2.getDeltaRotation(), fsq2.ldv());
    }

    private void aap(int n, boolean bl) {
        block0 : switch (n) {
            case 1: {
                cnw cnw2 = this.rpt.goy();
                if (cnw2.goe()) {
                    if (cnw2.gno() != 2) break;
                    switch (cnw2.gnj()) {
                        case 2: {
                            this.rpt.aaa(SFObjectStateConstants.EventTypes.EVENT_OBJECT_STRAIGHTENED);
                            break block0;
                        }
                        case 3: {
                            this.rpt.aaa(SFObjectStateConstants.EventTypes.EVENT_OBJECT_LEANING_LEFT);
                            if (!bl) break block0;
                            this.hgk();
                            break block0;
                        }
                        default: {
                            return;
                        }
                    }
                }
                this.rpt.aaa(SFObjectStateConstants.EventTypes.EVENT_OBJECT_LEANING_LEFT);
                if (!bl) break;
                this.hgk();
                break;
            }
            case 2: {
                cnw cnw3 = this.rpt.goy();
                if (cnw3.goe()) {
                    if (cnw3.gno() != 2) break;
                    switch (cnw3.gnj()) {
                        case 1: {
                            this.rpt.aaa(SFObjectStateConstants.EventTypes.EVENT_OBJECT_STRAIGHTENED);
                            break block0;
                        }
                        case 3: {
                            this.rpt.aaa(SFObjectStateConstants.EventTypes.EVENT_OBJECT_LEANING_RIGHT);
                            if (!bl) break block0;
                            this.hgk();
                            break block0;
                        }
                        default: {
                            return;
                        }
                    }
                }
                this.rpt.aaa(SFObjectStateConstants.EventTypes.EVENT_OBJECT_LEANING_RIGHT);
                if (!bl) break;
                this.hgk();
                break;
            }
            case 3: {
                this.rpt.aaa(SFObjectStateConstants.EventTypes.EVENT_OBJECT_STRAIGHTENED);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(fsp fsp2) {
        if (fsp2.hdp <= 0) {
            nhv.aav((int)5, (String)"SFPlayerObjectClient", (String)"handleObjectStateChangedMessage() ModeType is invalid.");
            return;
        }
        if (fsp2.hdt <= 0) {
            nhv.aav((int)5, (String)"SFPlayerObjectClient", (String)"handleObjectStateChangedMessage() ModeValue is invalid.");
            return;
        }
        switch (fsp2.hdp) {
            case 2: {
                this.aap(fsp2.hdt, fsp2.aicm);
                break;
            }
            case 5: {
                this.bjy(fsp2.hdt);
                break;
            }
            default: {
                nhv.aav((int)5, (String)"SFPlayerObjectClient", (String)("handleObjectStateChangedMessage() Invalid modetype provided: " + fsp2.hdp));
                return;
            }
        }
    }

    private void bjy(int n) {
        assert (!this.qva);
        assert (this.res);
        cnw cnw2 = this.rpt.goy();
        if (cnw2.gnm() == n) {
            nhv.aav((int)5, (String)"SFPlayerObjectClient", (String)("handlePostureModeChanged() OS.PostureMode == NewPostureMode == '" + cnw2.gnu() + "'"));
            return;
        }
        if (cnw2.dpb() || cnw2.goe()) {
            nhv.aav((int)5, (String)"SFPlayerObjectClient", (String)"handlePostureModeChanged() Can't change posturemode when attached or mounted.");
            nhv.aav((int)5, (String)"SFPlayerObjectClient", (String)("handlePostureModeChanged() NewPostureMode='" + this.rpt.goy().gnu() + "'"));
            return;
        }
        switch (n) {
            case 3: {
                if (this.rpv != null && this.rpv.hez()) {
                    return;
                }
                this.rpu.bik(n);
                break;
            }
            case 6: {
                this.rpu.bik(n);
                break;
            }
            default: {
                nhv.aav((int)5, (String)"SFPlayerObjectClient", (String)("handlePostureModeChanged() Invalid posturemode provided: " + n));
                return;
            }
        }
    }

    protected final void hbi() {
        int n;
        if (!this.Initialized) {
            return;
        }
        cho cho2 = (cho)this.MessageDelegator.kbw().kbs().aad(net.bpbf);
        cho2.fxh();
        int n2 = this.rcu.wyn;
        if (n2 > 0) {
            n = dho.aaa(n2, SFSkillConstants.RelationTypes.DEFAULT_WEAPON_SKILL);
            if (n > 0) {
                dhs dhs2 = (dhs)this.rcs.bzj(n);
                if (dhs2 == null && kps.adz(n, SFSkillConstants.waq)) {
                    ngx ngx2;
                    njq njq2 = (njq)SFGamelogicInfo.sbz().dxj(n);
                    List list = SFGamelogicInfo.sbz().aaa((ngx)njq2, true);
                    Iterator iterator = list.iterator();
                    while (iterator.hasNext() && (dhs2 = (dhs)this.rcs.bzj((ngx2 = (ngx)iterator.next()).getType())) == null) {
                    }
                }
                if (dhs2 == null) {
                    return;
                }
                this.rpz.aac(dhs2);
            }
            ((coi)this.rpt).abs(this.rcu.ili, this.rcu.gdu);
        } else {
            this.rpz.aac(null);
            ((coi)this.rpt).gpv();
        }
        if (this.res) {
            n = !this.rcu.jbv() ? 1 : 0;
            ((coi)this.rpt).anw(n != 0);
            int n3 = this.rpt.goy().gno();
            this.adl(7, n3);
        }
    }

    public void aab(afs afs2, boolean bl) {
        switch (afs2.getType()) {
            case 1344: {
                this.aae(afs2);
                break;
            }
            case 1312: {
                ((coi)this.rpt).aab(afs2);
                this.hgg();
                break;
            }
            case 10496: {
                if (this.rqh == null) break;
                this.rqh.aad(afs2);
                break;
            }
            case 10928: {
                if (this.rqj == null) break;
                this.rqj.aac(afs2);
            }
        }
        super.aab(afs2, bl);
    }

    public final void aad(afu afu2, float f) {
        switch (afu2.getType()) {
            case 352: {
                ((coi)this.rpt).aac(afu2, f);
                if (this.qmp == null) break;
                this.qmp.gsy();
                break;
            }
            case 354: {
                if (this.qmp == null) break;
                this.qmp.gsy();
                break;
            }
            case 1504: 
            case 1506: {
                if (this.rpy == null || this.rpy.fwu() == null) {
                    return;
                }
                if (!this.rpt.goy().fnf()) {
                    return;
                }
                this.rpy.aab(SFSkillConstants.ProgressTypes.PROGRESS_BREATH, this.GUID);
            }
        }
        super.aad(afu2, f);
    }

    public void aac(afx afx2, int n) {
        switch (afx2.getType()) {
            case 1296: 
            case 11104: {
                ((coi)this.rpt).aab(afx2, n);
                this.hgg();
                break;
            }
            case 1136: {
                this.aad(afx2);
                break;
            }
            case 4064: {
                if (this.rqi == null) break;
                this.rqi.aac(afx2);
                break;
            }
            case 10400: {
                this.rcs.aab(SFPhysicalObject.Aspects.ASPECT_SKILLS);
                break;
            }
            case 10912: {
                if (this.rqb == null) break;
                this.rqb.aae(afx2);
                break;
            }
            case 9843: {
                this.hgg();
            }
        }
        super.aac(afx2, n);
    }

    public final void aaa(asq asq2) {
        switch (asq2.dhv) {
            case 4: {
                cnw cnw2 = ((aso)asq2).glr;
                if (this.res) {
                    this.rpt.aab(cnw2);
                } else {
                    this.rpt.gos().aac(cnw2);
                    this.aae(cnw2);
                }
                this.aaa(SFPhysicalObject.Aspects.ASPECT_OBJECT_STATE);
                break;
            }
            case 5: {
                int n = ((asn)asq2).Value;
                if (this.res) {
                    return;
                }
                this.rpu.hdm().biz(n);
                break;
            }
            case 6: {
                if (this.res || this.gdz() == null) break;
                float f = ((ask)asq2).cxp;
                ((cjg)this.gdz()).ahx(f);
                break;
            }
            default: {
                super.aaa(asq2);
            }
        }
    }

    public final void gwm() {
        afx afx2;
        afs afs2;
        super.gwm();
        if (this.res) {
            this.rpu.gsz();
        }
        if (this.qmp != null) {
            this.qmp.gsz();
        }
        if (this.rpw != null) {
            this.rpw.aaa(this);
        }
        if ((afs2 = this.gvx().acz(1344)) != null) {
            this.aae(afs2);
        }
        if ((afx2 = this.gvx().adi(1136)) != null) {
            this.aad(afx2);
        }
        if ((afx2 = this.gvx().adi(10912)) != null && this.rqb != null) {
            this.rqb.aae(afx2);
        }
        if ((afs2 = this.gvx().acz(10496)) != null && this.rqh != null) {
            this.rqh.aad(afs2);
        }
        if ((afs2 = this.gvx().acz(10928)) != null & this.rqj != null) {
            this.rqj.aac(afs2);
        }
        if ((afx2 = this.gvx().adi(4064)) != null && this.rqi != null) {
            this.rqi.aac(afx2);
        }
        this.hgg();
    }

    public final void gwn() {
        super.gwn();
        if (this.res && !this.isScheduledForRemoval()) {
            this.rpu.gpw();
        }
        if (this.qmp != null) {
            this.qmp.gta();
        }
        if (this.rpw != null) {
            this.rpw.gta();
        }
        if (this.rqd != null) {
            this.hgi();
        }
        if (this.rqe != null) {
            this.hgj();
        }
        if (this.rqb != null) {
            this.rqb.gpw();
        }
        if (this.rqh != null) {
            this.rqh.gpw();
        }
        if (this.rqj != null) {
            this.rqj.gpw();
        }
        if (this.rqi != null) {
            this.rqi.gpw();
        }
        if (this.pbn != null && !this.isScheduledForRemoval()) {
            this.pbn.aaq(this);
        }
    }

    public final void aac(chi chi2) {
        this.pbn = chi2;
    }

    public final void aoy(boolean bl) {
        if (bl) {
            if (this.rqd != null) {
                return;
            }
            afx afx2 = this.gvx().adi(1136);
            this.aad(afx2);
        } else if (this.rqd != null) {
            this.hgi();
        }
    }

    public final void hgf() {
        if (this.rqd != null) {
            this.hgi();
            return;
        }
        afx afx2 = this.gvx().adi(1136);
        this.aad(afx2);
    }

    private void aae(afs afs2) {
        assert (this.Initialized);
        boolean bl = afs2.aoa();
        if (bl && this.rqe == null) {
            this.hgh();
        } else if (!bl && this.rqe != null) {
            this.hgj();
        }
    }

    public void hgg() {
        afo afo2 = this.gvx();
        boolean bl = afo2.ada(1312);
        int n = afo2.adj(1296);
        int n2 = afo2.adj(9843);
        mkj mkj2 = (mkj)this.MessageDelegator.aae(3329);
        mkj2.drg(1024);
        SFGUID sFGUID = azk.bui((SFGUID)this.hgm());
        if (sFGUID == null) {
            sFGUID = SFGUID.RESERVED_GUID;
        }
        mkj2.blqm = bl;
        mkj2.dak = n;
        mkj2.lgd = this.ayu();
        mkj2.qtn = SFRaceAlliance.getRaceAllianceFromRaceType(SFDarkfallConstants.aar((int)this.getResourceType())).ordinal();
        mkj2.blni = sFGUID;
        mkj2.afol = n2;
        mkj2.blu(this.GUID);
        mkj2.ahm(this.gwd());
        this.MessageDelegator.aaa((mfr)mkj2);
    }

    private void aad(afx afx2) {
        assert (afx2 != null);
        SFPlayerAccessLevelType sFPlayerAccessLevelType = SFPlayerAccessLevelType.getAccessLevelType((int)afx2.aop());
        if (sFPlayerAccessLevelType == null) {
            return;
        }
        if (this.rqd != null) {
            this.hgi();
        }
        if (sFPlayerAccessLevelType.isAdmin()) {
        } else if (sFPlayerAccessLevelType.isGM()) {
            this.bjz(SFSpecialEffectConstants.yft);
        }
    }

    private void adl(int n, int n2) {
        assert (n > 0);
        assert (n2 > 0);
        if (!this.res) {
            return;
        }
        assert (this.rqc != null);
        switch (n) {
            case 3: {
                this.rqc.bij(n2);
                break;
            }
            case 7: {
                this.rqc.bjp(n2);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void bjz(int n) {
        assert (this.rqd == null);
        if (this.gdz() == null) {
            return;
        }
        this.rqd = this.MessageDelegator.azx(net.bpfw);
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfw);
        gsk2.SpecialEffectType = n;
        gsk2.hjp = this.rqd;
        gsk2.TargetObjectGUID = this.gdz().getGUID();
        gsk2.TargetPosition = this.gdz().gav();
        this.MessageDelegator.abd((SFMessageBase)gsk2);
    }

    private void hgh() {
        assert (this.rqe == null);
        if (this.gdz() == null) {
            return;
        }
        this.rqe = this.MessageDelegator.azx(net.bpfw);
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfw);
        gsk2.SpecialEffectType = SFSpecialEffectConstants.yff;
        gsk2.hjp = this.rqe;
        gsk2.TargetObjectGUID = this.gdz().getGUID();
        gsk2.TargetPosition = this.gdz().gav();
        this.MessageDelegator.abd((SFMessageBase)gsk2);
    }

    private void hgi() {
        assert (this.rqd != null);
        gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.GUID, net.bpfw);
        gsm2.ajtn = 1;
        gsm2.hjp = this.rqd;
        this.MessageDelegator.abd((SFMessageBase)gsm2);
        this.rqd = null;
    }

    private void hgj() {
        assert (this.rqe != null);
        gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.GUID, net.bpfw);
        gsm2.ajtn = 1;
        gsm2.hjp = this.rqe;
        this.MessageDelegator.abd((SFMessageBase)gsm2);
        this.rqe = null;
    }

    public final void hfn() {
        super.hfn();
        int n = this.rpt.goy().gnk();
        this.adl(3, n);
        if (this.rcs != null) {
            nhv.aav((int)1, (String)"SFPlayerObjectClient", (String)"handlePlayerObjectDied() Clear food cooldown.");
            dhf dhf2 = this.rcs.bzj(SFSkillConstants.vxx);
            if (dhf2 != null) {
                ((SFActiveSkill)dhf2).akq(0.0f);
            }
        }
    }

    public final void hfs() {
        super.hfs();
        int n = this.rpt.goy().gnk();
        this.adl(3, n);
    }

    public final void aov(boolean bl) {
        super.aov(bl);
        int n = this.rpt.goy().gnk();
        this.adl(3, n);
        this.rcs.bzv(SFSkillConstants.vxx);
    }

    public final void hfo() {
        super.hfo();
        int n = this.rpt.goy().gnk();
        this.adl(3, n);
        this.rcs.bzv(SFSkillConstants.vxx);
    }

    public final void hfp() {
        super.hfp();
        int n = this.rpt.goy().gnk();
        this.adl(3, n);
    }

    public final void hfq() {
        super.hfq();
        int n = this.rpt.goy().gnk();
        this.adl(3, n);
    }

    public final void hfr() {
        super.hfr();
        int n = this.rpt.goy().gnk();
        this.adl(3, n);
    }

    public void ads(SFVector3 sFVector3) {
        assert (this.res);
        this.rpu.aek(sFVector3);
        ((coi)this.rpt).ajb(sFVector3.length());
        afm afm2 = this.gvx().acx(1488);
        if (afm2 != null) {
            agg agg2 = (agg)afm2;
            agg2.apx().cyx = new SFVector3(sFVector3);
        }
    }

    public final void aaa(cod cod2) {
        assert (this.res);
        this.rfx.aaa(cod2);
    }

    public final void aae(nip nip2) {
        assert (this.res);
        this.rpu.aag(nip2);
        cuv.amd(nip2.shi().sml());
    }

    private static void amd(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return;
        }
        if (sFVector3.getY() < -1000.0f) {
            SFClientStateInfo.moe = SFClientStateInfo.LocationTypes.DUNGEON;
            return;
        }
        SFClientStateInfo.moe = SFClientStateInfo.LocationTypes.TILE;
        SFClientStateInfo.mod = SFDarkfallConfig.ajp((SFVector3)sFVector3);
    }

    private void vvn() {
        if (!this.res || this.rpu == null || !this.rpu.gnz()) {
            return;
        }
        cys cys2 = this.rpu.dtp();
        if (cys2 == null || cys2.gdz() == null) {
            return;
        }
        cuv.amd(cys2.gdz().gav());
    }

    public void aap(SFVector3 sFVector3, nir nir2) {
        afm afm2 = this.gvx().acx(1488);
        if (afm2 != null) {
            this.gvx().aaa(2, afm2);
        }
    }

    public final void aaa(SFPhysicalObject.Aspects aspects) {
        switch (cuw.rqy[aspects.ordinal()]) {
            case 1: {
                if (this.rqa == null || this.rqa.bthu >= this.MessageDelegator.fcs().TickCount) break;
                this.aaa(this.rqa.ahsc, this.rqa.pnz, aspects);
                this.rqa.bthu = this.MessageDelegator.fcs().TickCount;
                break;
            }
            default: {
                super.aaa(aspects);
            }
        }
    }

    public final void aac(geo geo2) {
        SFPhysicalObject.Aspects aspects = SFPhysicalObject.Aspects.getAspect((int)geo2.aiph);
        if (aspects == null) {
            return;
        }
        switch (cuw.rqy[aspects.ordinal()]) {
            case 1: {
                if (geo2.pnz <= 0) {
                    return;
                }
                if (this.rqa != null) {
                    return;
                }
                this.rqa = new nhe();
                this.rqa.ahsc = geo2.aej();
                this.rqa.pnz = geo2.pnz;
                break;
            }
            default: {
                super.aac(geo2);
            }
        }
    }

    public final void aab(geu geu2) {
        SFPhysicalObject.Aspects aspects = SFPhysicalObject.Aspects.getAspect((int)geu2.aiph);
        if (aspects == null) {
            return;
        }
        switch (cuw.rqy[aspects.ordinal()]) {
            case 1: {
                if (this.rqa == null) {
                    return;
                }
                this.rqa = null;
                break;
            }
            default: {
                super.aab(geu2);
            }
        }
    }

    public void aab(dhs dhs2) {
        this.rpz.aab(dhs2);
    }

    protected final void aaa(erv erv2) {
        switch (erv2.kor()) {
            case 12801: {
                dhs dhs2 = this.rpz.hhe();
                esk esk2 = (esk)this.MessageDelegator.aap(12802, this.GUID, erv2.aej());
                if (dhs2 != null) {
                    esk2.afyf = dhs2.getGUID();
                }
                this.MessageDelegator.abc((SFMessageBase)esk2);
                break;
            }
            case 12803: {
                this.aaa((esl)erv2);
                break;
            }
            case 12808: {
                assert (this.rpy != null);
                esg esg2 = (esg)erv2;
                if (esg2.afxs == null) {
                    return;
                }
                if (esg2.afsn) {
                    if (this.rpy.fwu() != null) {
                        return;
                    }
                    this.rpy.aur(esg2.afxs);
                    break;
                }
                if (this.rpy.fwu() == null) {
                    return;
                }
                if (!this.rpy.fwu().equals((Object)esg2.afxs)) {
                    return;
                }
                this.rpy.aur(null);
                break;
            }
            case 12811: {
                erb erb2 = (erb)erv2;
                ((coi)this.rpt).aal(erb2.krf(), erb2.isActive());
                break;
            }
            case 12810: {
                this.aaa((esq)erv2);
                break;
            }
            case 12815: {
                esa esa2 = (esa)erv2;
                cnw cnw2 = esa2.gqz;
                this.rpt.gos().aad(cnw2);
                break;
            }
            case 12816: {
                esf esf2 = (esf)this.MessageDelegator.aap(12817, this.GUID, erv2.aej());
                if (this.rpy != null) {
                    esf2.afxr = this.rpy.fww();
                }
                this.MessageDelegator.abd((SFMessageBase)esf2);
                break;
            }
            case 12818: {
                if (this.rpy == null) break;
                esd esd2 = (esd)erv2;
                this.rpy.bdu(esd2.afxq);
                break;
            }
            default: {
                super.aaa(erv2);
            }
        }
    }

    private void aaa(esq esq2) {
        if (false) {
            return;
        }
        if (esq2.afyr <= 0) {
            return;
        }
        switch (esq2.afyr) {
            case 1: {
                this.rpz.hhf();
                break;
            }
            case 2: {
                this.rpz.hhg();
                break;
            }
            case 3: {
                if (esq2.SkillType <= 0) {
                    return;
                }
                int n = esq2.SkillType;
                if (rno.feb((int)n) && ((n = rno.aos((int)n, (int)this.haf().wyn)) <= 0 || this.rcs.bzj(n) == null)) {
                    return;
                }
                dhf dhf2 = this.rcs.bzj(n);
                if (dhf2 == null) {
                    return;
                }
                if (dhf2 instanceof dhe) {
                    return;
                }
                if (dhf2.aod() == SFSkillConstants.vyg) {
                    cdi cdi2 = this.rcs.isy().haj().fpg();
                    if (cdi2 == null) break;
                    fvo fvo2 = (fvo)this.MessageDelegator.aap(7959, this.GUID, cdi2.fqq());
                    fvo2.ili = cdi2.getGUID();
                    this.MessageDelegator.abd((SFMessageBase)fvo2);
                    break;
                }
                this.rpz.aab((dhs)dhf2);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void hgk() {
        assert (this.res);
        cnw cnw2 = this.rpt.goy();
        if (!cnw2.goe()) {
            return;
        }
        dhs dhs2 = this.rpz.hhe();
        if (dhs2 == null) {
            return;
        }
        if (cnw2.gnl() == 1 || this.rpt.gps().glu()) {
            this.rqm = false;
            boolean bl = this.rcs.aaa(SFSkillConstants.wgz, null);
            if (bl && cnw2.gnj() != 3) {
                this.rpt.aaa(SFObjectStateConstants.EventTypes.EVENT_OBJECT_STRAIGHTENED);
            }
            return;
        }
        this.rqm = SFGamelogicInfo.sbz().adz(dhs2.aod(), SFSkillConstants.wap);
        this.bka(dhs2.aod());
        LocalMeleeRepeat.startFromInput(this.rcs, dhs2.aod(), null);
        if (SFGamelogicInfo.sbz().adz(dhs2.aod(), SFSkillConstants.wap)) {
            this.rqm = false;
        }
        this.rcs.aaa(dhs2.aod(), null);
        njq njq2 = (njq)kps.dxj(dhs2.aod());
        if (njq2.sjv()) {
            this.rpz.hhh();
        }
    }

    private void aaa(esl esl2) {
        boolean bl;
        cdi cdi2 = this.rcs.isy().haj().fpg();
        assert (this.res);
        dhs dhs2 = this.rpz.hhe();
        if (dhs2 == null) {
            return;
        }
        cnw cnw2 = this.rpt.goy();
        if (cnw2.dpb() && this.rpu.hds() && this.rpu.hdx() <= 0) {
            return;
        }
        if (cnw2.goe() && (cnw2.gnl() == 1 || this.rpt.gps().glu())) {
            this.rqm = false;
            this.rqr = false;
            boolean bl2 = this.rcs.aaa(SFSkillConstants.wgz, null);
            if (bl2 && cnw2.gnj() != 3) {
                this.rpt.aaa(SFObjectStateConstants.EventTypes.EVENT_OBJECT_STRAIGHTENED);
            }
            return;
        }
        if (esl2.afyg) {
            this.rqm = SFGamelogicInfo.sbz().adz(dhs2.aod(), SFSkillConstants.wap) || this.fac(dhs2.aod());
            this.rqr = cuv.bjx(dhs2.aod());
            if (this.rqr) {
                this.hgb();
            }
            this.bka(dhs2.aod());
            this.rqn = LocalMeleeRepeat.startFromInput(this.rcs, dhs2.aod(), null);
            return;
        }
        if (SFGamelogicInfo.sbz().adz(dhs2.aod(), SFSkillConstants.wap) || cuv.ezy(dhs2.aod())) {
            this.rqm = false;
        }
        if (cuv.bjx(dhs2.aod())) {
            this.rqr = false;
        }
        this.rcs.aaa(dhs2.aod(), null);
        njq njq2 = (njq)kps.dxj(dhs2.aod());
        boolean bl3 = qsz.ekz((int)dhs2.aod()) != 0;
        boolean bl4 = bl = !this.rqn && njq2.sjv() && this.rcs.bzp(dhs2.aod());
        if (this.rqn && njq2.sjv() || bl3 || bl) {
            this.rpz.hhh();
        }
        this.rqn = false;
    }

    private void hgl() {
        dhs dhs2 = this.rpz.hhe();
        if (dhs2 == null) {
            return;
        }
        cnw cnw2 = this.rpt.goy();
        if (cnw2.dpb() && this.rpu.hds() && this.rpu.hdx() <= 0) {
            return;
        }
        if (this.rcs.bzo(dhs2.aod())) {
            if (SFSkillConstants.bxr(dhs2.aod()) || cuv.ezy(dhs2.aod())) {
                this.rpz.hhf();
            }
            return;
        }
        this.dfRepeatTrigger(dhs2.aod());
        if (SFSkillConstants.bxr(dhs2.aod()) || cuv.ezy(dhs2.aod())) {
            this.rpz.hhf();
        }
    }

    private static boolean ezy(int n) {
        return SFSkillConstants.copv > 0 && n == SFSkillConstants.copv;
    }

    private boolean fac(int n) {
        if (!cuv.ezy(n)) {
            return false;
        }
        dhs dhs2 = this.rpz.xay();
        return dhs2 != null && SFGamelogicInfo.sbz().adz(dhs2.aod(), SFSkillConstants.wap);
    }

    private void bka(int n) {
        esm esm2 = (esm)this.MessageDelegator.aap(12804, this.GUID, net.bpct);
        esm2.afyh = true;
        esm2.afyi = n;
        this.MessageDelegator.abd((SFMessageBase)esm2);
    }

    public SFGUID hgm() {
        if (this.rqp != null && this.rqq == SFDuelMemberStatus.FIGHTING) {
            return this.rqp;
        }
        return null;
    }

    public /* synthetic */ dge hfl() {
        return this.hfv();
    }

    private void dfRepeatTrigger(int n) {
        if (LocalMeleeRepeat.melee(n)) {
            if (LocalMeleeRepeat.start(this.rcs, n)) {
                this.bka(n);
            }
            return;
        }
        this.bka(n);
        this.rcs.aaa(n, null);
    }

    public final void dfResumeHeldMelee(int n) {
        dhs dhs2 = this.rpz.hhe();
        if (dhs2 == null) {
            return;
        }
        if (LocalMeleeRepeat.heldFor(this.rqm, this.rqo, dhs2.aod(), n)) {
            this.hgl();
        }
    }
}

