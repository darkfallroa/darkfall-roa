// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGameTime$DayPeriods;
import spenefett.util.SFVector3;

public class bmy
extends esw
implements lct {
    private static final float cEZ = 0.1f;
    private static final float cFa = 10.0f;
    private SFGameTime$DayPeriods cFb = null;
    private static Map cFc = null;
    private Map cFd = kvs.cgz();
    private List cFe = kvs.cgy();
    private double cFf = 0.0;
    gqz acF = null;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime - this.cFf > (double)0.1f) {
            this.SN();
            this.cFf = sFGameTime.TotalTime;
            this.q(sFGameTime);
            this.r(sFGameTime);
            this.s(sFGameTime);
        }
    }

    private void q(SFGameTime sFGameTime) {
        if (sFGameTime.getDayPeriod() != this.cFb) {
            boolean bl2 = false;
        }
        this.cFb = sFGameTime.getDayPeriod();
    }

    private void r(SFGameTime sFGameTime) {
        LinkedList linkedList = kvs.cgD();
        for (Map.Entry object : this.cFd.entrySet()) {
            gql gql2 = (gql)object.getValue();
            if (!(gql2.hAW > 0.0) || !(sFGameTime.TotalTime - gql2.hAW > 10.0)) continue;
            if (gql2.hAV != null) {
                awh awh2 = (awh)this.MessageDelegator.ef(1287);
                awh2.i(this.GUID);
                awh2.ey(false);
                awh2.gH(gql2.hAV);
                this.MessageDelegator.a(awh2);
                this.MessageDelegator.gA(gql2.hAV);
            }
            linkedList.add(object.getKey());
        }
        for (Integer n2 : linkedList) {
            this.cFd.remove(n2);
        }
    }

    private void s(SFGameTime sFGameTime) {
        Object object;
        for (Map.Entry object2 : this.cFd.entrySet()) {
            object = (guf)bmy.SP().get(object2.getKey());
            float f2 = ((gql)object2.getValue()).aAD;
            bnw bnw2 = ((guf)object).a(sFGameTime.TotalTime, guf.c(sFGameTime.getDayPeriod()), 16);
            if (bnw2 == null || !(f2 > 0.05f)) continue;
            ixy ixy2 = bnw2.TR();
            f2 = ixy2.aAD * f2;
            float f3 = 50.0f;
            double d2 = Math.random() * 6.28;
            SFVector3 sFVector3 = new SFVector3(Math.cos(d2) * (double)f3, 0.0, Math.sin(d2) * (double)f3);
            sFVector3.add(this.getCameraPosition());
            SFGUID sFGUID = this.MessageDelegator.DT();
            byn byn2 = new byn();
            byn2.i(this.GUID);
            byn2.kx(1);
            byn2.ky(2);
            byn2.aH(true);
            byn2.c(sFGUID);
            byn2.bt("audio/" + ixy2.FileName);
            byn2.dU(true);
            byn2.aJ(false);
            byn2.setMaxDistance(f3);
            byn2.setMinDistance(f3 * f2);
            byn2.setInsideConeAngle(0);
            byn2.setOutsideConeAngle(360);
            byn2.setConeOrientation(new SFVector3(0.0f, 0.0f, 0.0f));
            byn2.setConeOutsideVolume(0L);
            byn2.setVelocity(new SFVector3(0.0f, 0.0f, 0.0f));
            byn2.setMode(0);
            byn2.setRollOffType(0);
            byn2.setPosition(sFVector3);
            this.MessageDelegator.a(byn2);
        }
        int n2 = 0;
        while (n2 < this.cFe.size()) {
            gms gms2 = (gms)this.cFe.get(n2);
            if (sFGameTime.TotalTime > (Double)gms2.fGJ) {
                object = (awh)this.MessageDelegator.ef(1287);
                ((awh)object).gj(1);
                ((jad)object).i(this.GUID);
                ((hrv)object).gH((SFGUID)gms2.fGI);
                ((jad)object).mP(false);
                ((jad)object).ey(false);
                this.MessageDelegator.a((jad)object);
                this.MessageDelegator.gA((SFGUID)gms2.fGI);
                this.cFe.remove(n2);
                continue;
            }
            ++n2;
        }
    }

    private void SN() {
        dho dho2 = (dho)this.MessageDelegator.ef(2818);
        dho2.i(this.GUID);
        dho2.fk(true);
        dho2.fl(false);
        dho2.nR(2);
        dho2.fm(false);
        dho2.nS(2);
        dho2.r(this.getCameraPosition());
        dho2.Y(new SFVector3(0.0f, -1.0f, 0.0f));
        dho2.setLength(500.0f);
        this.MessageDelegator.a(dho2);
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        if (sFResourceResponseBase.aFn() == 6) {
            ll ll2 = (ll)sFResourceResponseBase;
            float f2 = 0.2f + (float)ll2.hP() / 1000.0f;
            this.cFe.add(new gms(ll2.aj(), this.cFf + (double)f2));
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.azW() == 4866) {
            bpi bpi2 = (bpi)sFResponseBase;
            jtp jtp2 = (jtp)this.MessageDelegator.ef(1045);
            jtp2.c(new SFGUID(0, 0, 0));
            jtp2.i(this.GUID);
            jtp2.o(bpi2.cKp);
            jtp2.k(bpi2.cKr);
            jtp2.i(bpi2.cKs);
            jtp2.Y(bpi2.cKv);
            this.MessageDelegator.a(jtp2);
        } else if (sFResponseBase.azW() == 1033) {
            gx gx2 = (gx)sFResponseBase;
            for (Map.Entry entry : this.cFd.entrySet()) {
                int n2;
                for (n2 = 0; n2 < gx2.eX().length && (Integer)entry.getKey() != gx2.eX()[n2]; ++n2) {
                }
                if (n2 != gx2.eX().length) continue;
                this.a((Integer)entry.getKey(), 0.0f, 0.0f);
            }
            for (int i2 = 0; i2 < gx2.eX().length; ++i2) {
                this.a(gx2.eX()[i2], gx2.eY()[i2], gx2.eZ());
            }
        }
    }

    private void a(int n2, float f2, float f3) {
        gql gql2;
        guf guf2 = (guf)cFc.get(n2);
        if (guf2 == null) {
            return;
        }
        int n3 = guf.c(this.cFb);
        f2 *= guf2.a(f3, n3, 16);
        String string = guf2.bn(n3, 16);
        ifu ifu2 = null;
        if (string != null) {
            ifu2 = (ifu)this.MessageDelegator.ef(1282);
            ifu2.ResourceName = string;
        }
        if ((gql2 = (gql)this.cFd.get(n2)) == null) {
            if ((double)f2 < 1.0E-4) {
                return;
            }
            gql2 = new gql(this);
            gql2.aAD = 0.0f;
            this.cFd.put(n2, gql2);
            if (ifu2 != null) {
                ifu2.iOs = 11;
                gql2.hAV = this.MessageDelegator.DT();
            }
        } else if (ifu2 != null) {
            ifu2.iOs = 8;
        }
        float f4 = 0.08f;
        float f5 = -0.08f;
        if (f2 - gql2.aAD > f4) {
            f2 = gql2.aAD + f4;
        }
        if (f2 - gql2.aAD < f5) {
            f2 = gql2.aAD + f5;
        }
        if (gql2.aAD >= 0.001f && f2 < 0.001f) {
            gql2.hAW = this.cFf;
        }
        if (gql2.aAD < 0.001f && f2 >= 0.001f) {
            gql2.hAW = 0.0;
        }
        if (ifu2 != null && (gql2.aAD != f2 || (ifu2.iOs & 1) != 0)) {
            ifu2.i(this.GUID);
            ifu2.iOt = f2;
            ifu2.aAE = 0.1f;
            ifu2.gH(gql2.hAV);
            this.MessageDelegator.a(ifu2);
        }
        gql2.aAD = f2;
    }

    public static void SO() {
        cFc = kvs.cgz();
        String string = "xml-files/zones/env_audio_list.xml";
        Document document = null;
        try {
            document = jqv.pK(string);
            Node node = jqv.i("SFEnvironmentAudios", document);
            List list = jqv.h("SFEnvironmentAudio", node);
            for (Node node2 : list) {
                guf guf2 = new guf();
                int n2 = guf2.bF(node2);
                cFc.put(n2, guf2);
            }
        }
        catch (iyg iyg2) {
            dkh.c(5, "SFEnvironmentAudioObject2", "parseEnvironmentalAudioXml() : failed to parse " + string + " because " + iyg2.toString());
            return;
        }
    }

    private SFVector3 getCameraPosition() {
        if (hip.bqE()) {
            return act.agL;
        }
        if (this.acF == null) {
            kof kof2 = this.MessageDelegator.aKm().bkz().br(bvd.cyr);
            if (kof2 == null) {
                dkh.c(5, this.getClass().getName(), "getEnvironmentAudioMap() : camera manager was not there? ");
                return new SFVector3(0.0f, 0.0f, 0.0f);
            }
            this.acF = (gqz)kof2;
        }
        return this.acF.getPosition();
    }

    public static Map SP() {
        return cFc;
    }
}

