// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGameTime$DayPeriods;
import spenefett.util.SFVector3;
import spenefett.util.jni.SFJNStub;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class dvm
extends cgf
implements cgj {
    private static final float zpt = 0.1f;
    private static final float zpu = 10.0f;
    private static final float ccen = 0.343f;
    private static final float cceo = 1200.0f;
    private static final float ccep = 150.0f;
    private SFGameTime$DayPeriods zpv = null;
    private static Map zpw = null;
    private Map zpx = ner.rzk();
    private List zpy = ner.rzj();
    private double zpz = 0.0;
    private int cceq = -1;
    private boolean ccer = false;
    private List cces = ner.rzj();
    dpv rha = null;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime - this.zpz > (double)0.1f) {
            this.fdm();
            this.zpz = sFGameTime.TotalTime;
            this.acg(sFGameTime);
            this.ach(sFGameTime);
            this.aci(sFGameTime);
            this.acz(sFGameTime);
        }
    }

    private void acg(SFGameTime sFGameTime) {
        if (sFGameTime.getDayPeriod() != this.zpv) {
            boolean bl = false;
        }
        this.zpv = sFGameTime.getDayPeriod();
    }

    private void ach(SFGameTime sFGameTime) {
        LinkedList linkedList = ner.rzo();
        for (Map.Entry object : this.zpx.entrySet()) {
            dvn dvn2 = (dvn)object.getValue();
            if (!(dvn2.zqb > 0.0) || !(sFGameTime.TotalTime - dvn2.zqb > 10.0)) continue;
            if (dvn2.zqa != null) {
                mgp mgp2 = (mgp)this.MessageDelegator.aae(1287);
                mgp2.blu(this.GUID);
                mgp2.bjk(false);
                mgp2.bme(dvn2.zqa);
                this.MessageDelegator.aaa(mgp2);
                this.MessageDelegator.bel(dvn2.zqa);
            }
            linkedList.add((Integer)object.getKey());
        }
        for (Integer n : linkedList) {
            this.zpx.remove(n);
        }
    }

    private void aci(SFGameTime sFGameTime) {
        Object object;
        for (Map.Entry object2 : this.zpx.entrySet()) {
            object = (dvg)dvm.jtu().get(object2.getKey());
            float f = ((dvn)object2.getValue()).zov;
            dvj dvj2 = ((dvg)object).aab(sFGameTime.TotalTime, dvg.aac(sFGameTime.getDayPeriod()), 16);
            if (dvj2 == null || !(f > 0.05f)) continue;
            dvh dvh2 = dvj2.jtl();
            f = dvh2.zov * f;
            float f2 = 50.0f;
            double d = Math.random() * 6.28;
            SFVector3 sFVector3 = new SFVector3(Math.cos(d) * (double)f2, 0.0, Math.sin(d) * (double)f2);
            sFVector3.add(this.getCameraPosition());
            SFGUID sFGUID = this.MessageDelegator.kbu();
            mpf mpf2 = new mpf();
            mpf2.blu(this.GUID);
            mpf2.dud(1);
            mpf2.due(2);
            mpf2.bnr(true);
            mpf2.ahm(sFGUID);
            mpf2.bmk("audio/" + dvh2.FileName);
            mpf2.bns(true);
            mpf2.axr(false);
            mpf2.setMaxDistance(f2);
            mpf2.setMinDistance(f2 * f);
            mpf2.setInsideConeAngle(0);
            mpf2.setOutsideConeAngle(360);
            mpf2.setConeOrientation(new SFVector3(0.0f, 0.0f, 0.0f));
            mpf2.setConeOutsideVolume(0L);
            mpf2.setVelocity(new SFVector3(0.0f, 0.0f, 0.0f));
            mpf2.setMode(0);
            mpf2.setRollOffType(0);
            mpf2.setPosition(sFVector3);
            this.MessageDelegator.aaa(mpf2);
        }
        int n = 0;
        while (n < this.zpy.size()) {
            nhz nhz2 = (nhz)this.zpy.get(n);
            if (sFGameTime.TotalTime > (Double)nhz2.bszw) {
                object = (mgp)this.MessageDelegator.aae(1287);
                ((mgp)object).dov(1);
                ((mfr)object).blu(this.GUID);
                ((mgr)object).bme((SFGUID)nhz2.bszv);
                ((mfr)object).avf(false);
                ((mfr)object).bjk(false);
                this.MessageDelegator.aaa((mfr)object);
                this.MessageDelegator.bel((SFGUID)nhz2.bszv);
                this.zpy.remove(n);
                continue;
            }
            ++n;
        }
    }

    private void acz(SFGameTime sFGameTime) {
        int n;
        int n2;
        if (this.ccer) {
            return;
        }
        try {
            n2 = SFJNStub.pollLightningStrikeId();
        }
        catch (UnsatisfiedLinkError unsatisfiedLinkError) {
            this.ccer = true;
            return;
        }
        if (this.cceq < 0) {
            this.cceq = n2;
        } else if (n2 != this.cceq) {
            this.cceq = n2;
            float f = SFJNStub.getLightningAzimuth();
            float f2 = SFJNStub.getLightningDistance();
            n = 1 + n2 % 8;
            long l = (long)(f2 / 0.343f);
            float f3 = Math.min(f2, 1200.0f);
            SFVector3 sFVector3 = new SFVector3(Math.sin(f) * (double)f3, 150.0, Math.cos(f) * (double)f3);
            sFVector3.add(this.getCameraPosition());
            pzd pzd2 = new pzd(this);
            pzd2.ccet = System.currentTimeMillis() + l;
            pzd2.cceu = n;
            pzd2.Position = sFVector3;
            this.cces.add(pzd2);
        }
        long l = System.currentTimeMillis();
        n = 0;
        while (n < this.cces.size()) {
            pzd pzd3 = (pzd)this.cces.get(n);
            if (l >= pzd3.ccet) {
                SFGUID sFGUID = this.MessageDelegator.kbu();
                mpf mpf2 = new mpf();
                mpf2.blu(this.GUID);
                mpf2.dud(1);
                mpf2.due(2);
                mpf2.bnr(true);
                mpf2.ahm(sFGUID);
                mpf2.bmk("audio/environmental/rand_thunder_" + pzd3.cceu + ".xml");
                mpf2.bns(true);
                mpf2.axr(false);
                mpf2.setMaxDistance(4000.0f);
                mpf2.setMinDistance(300.0f);
                mpf2.setInsideConeAngle(0);
                mpf2.setOutsideConeAngle(360);
                mpf2.setConeOrientation(new SFVector3(0.0f, 0.0f, 0.0f));
                mpf2.setConeOutsideVolume(0L);
                mpf2.setVelocity(new SFVector3(0.0f, 0.0f, 0.0f));
                mpf2.setMode(0);
                mpf2.setRollOffType(0);
                mpf2.setPosition(pzd3.Position);
                this.MessageDelegator.aaa(mpf2);
                this.cces.remove(n);
                continue;
            }
            ++n;
        }
    }

    private void fdm() {
        mhp mhp2 = (mhp)this.MessageDelegator.aae(2818);
        mhp2.blu(this.GUID);
        mhp2.bme(true);
        mhp2.bmf(false);
        mhp2.dpn(2);
        mhp2.bmg(false);
        mhp2.dpo(2);
        mhp2.afs(this.getCameraPosition());
        mhp2.agl(new SFVector3(0.0f, -1.0f, 0.0f));
        mhp2.setLength(500.0f);
        this.MessageDelegator.aaa(mhp2);
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        if (sFResourceResponseBase.rnu() == 6) {
            mqf mqf2 = (mqf)sFResourceResponseBase;
            float f = 0.2f + (float)mqf2.rno() / 1000.0f;
            this.zpy.add(new nhz(mqf2.bsf(), this.zpz + (double)f));
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.roa() == 4866) {
            mrn mrn2 = (mrn)sFResponseBase;
            mjo mjo2 = (mjo)this.MessageDelegator.aae(1045);
            mjo2.ahm(new SFGUID(0, 0, 0));
            mjo2.blu(this.GUID);
            mjo2.aaz(mrn2.ajev);
            mjo2.aaj(mrn2.bldl);
            mjo2.aaf(mrn2.aghs);
            mjo2.acx(mrn2.bncx);
            this.MessageDelegator.aaa(mjo2);
        } else if (sFResponseBase.roa() == 1033) {
            msc msc2 = (msc)sFResponseBase;
            for (Map.Entry entry : this.zpx.entrySet()) {
                int n;
                for (n = 0; n < msc2.ror().length && (Integer)entry.getKey() != msc2.ror()[n]; ++n) {
                }
                if (n != msc2.ror().length) continue;
                this.aab((Integer)entry.getKey(), 0.0f, 0.0f);
            }
            for (int i = 0; i < msc2.ror().length; ++i) {
                this.aab(msc2.ror()[i], msc2.ros()[i], msc2.rlh());
            }
        }
    }

    private void aab(int n, float f, float f2) {
        dvn dvn2;
        dvg dvg2 = (dvg)zpw.get(n);
        if (dvg2 == null) {
            return;
        }
        int n2 = dvg.aac(this.zpv);
        f *= dvg2.aaa(f2, n2, 16);
        String string = dvg2.afj(n2, 16);
        mgv mgv2 = null;
        if (string != null) {
            mgv2 = (mgv)this.MessageDelegator.aae(1282);
            mgv2.ResourceName = string;
        }
        if ((dvn2 = (dvn)this.zpx.get(n)) == null) {
            if ((double)f < 1.0E-4) {
                return;
            }
            dvn2 = new dvn(this);
            dvn2.zov = 0.0f;
            this.zpx.put(n, dvn2);
            if (mgv2 != null) {
                mgv2.bkku = 11;
                dvn2.zqa = this.MessageDelegator.kbu();
            }
        } else if (mgv2 != null) {
            mgv2.bkku = 8;
        }
        float f3 = 0.08f;
        float f4 = -0.08f;
        if (f - dvn2.zov > f3) {
            f = dvn2.zov + f3;
        }
        if (f - dvn2.zov < f4) {
            f = dvn2.zov + f4;
        }
        if (dvn2.zov >= 0.001f && f < 0.001f) {
            dvn2.zqb = this.zpz;
        }
        if (dvn2.zov < 0.001f && f >= 0.001f) {
            dvn2.zqb = 0.0;
        }
        if (mgv2 != null && (dvn2.zov != f || (mgv2.bkku & 1) != 0)) {
            mgv2.blu(this.GUID);
            mgv2.bkkv = f;
            mgv2.zpm = 0.1f;
            mgv2.bme(dvn2.zqa);
            this.MessageDelegator.aaa(mgv2);
        }
        dvn2.zov = f;
    }

    public static void jtt() {
        zpw = ner.rzk();
        String string = "xml-files/zones/env_audio_list.xml";
        Document document = null;
        try {
            document = lrq.bfw(string);
            Node node = lrq.aad("SFEnvironmentAudios", document);
            List list = lrq.aac("SFEnvironmentAudio", node);
            for (Node node2 : list) {
                dvg dvg2 = new dvg();
                int n = dvg2.aam(node2);
                zpw.put(n, dvg2);
            }
        }
        catch (acf acf2) {
            nhv.aav(5, "SFEnvironmentAudioObject2", "parseEnvironmentalAudioXml() : failed to parse " + string + " because " + acf2.toString());
            return;
        }
    }

    private SFVector3 getCameraPosition() {
        if (SFDarkfallConfig.sam()) {
            return SFWorldbuilderGlobals.bvxf;
        }
        if (this.rha == null) {
            SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(net.bbr);
            if (sFObject == null) {
                nhv.aav(5, this.getClass().getName(), "getEnvironmentAudioMap() : camera manager was not there? ");
                return new SFVector3(0.0f, 0.0f, 0.0f);
            }
            this.rha = (dpv)sFObject;
        }
        return this.rha.getPosition();
    }

    public static Map jtu() {
        return zpw;
    }
}

