// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFThumbnailGenerator$ThumbStates;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class gox
extends esw
implements lct {
    private SFThumbnailGenerator$ThumbStates hxh = SFThumbnailGenerator$ThumbStates.Unitialized;
    private List hrH = kvs.cgy();
    private SFGUID hxi = null;
    private kof hxj = null;
    private File hxk = null;
    private double brE = 0.0;
    private int hxl = 0;
    private int hxm = 0;
    private float hxn = 1.5f;
    private int adv = 0;
    private fcx eax = new fcx();
    private Map hxo = kvs.cgz();

    public int bhz() {
        return this.hxl;
    }

    public void wT(int n2) {
        this.hxl = n2;
    }

    public int bhA() {
        return this.hxm;
    }

    public void wU(int n2) {
        this.hxm = n2;
    }

    public float bhB() {
        return this.hxn;
    }

    public void gL(float f2) {
        this.hxn = f2;
    }

    public void addFile(File file) {
        this.hrH.add(file);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.hxh = SFThumbnailGenerator$ThumbStates.LoadFile;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        Iterator iterator;
        Object object;
        Object object2;
        Object object3;
        if (this.hxh == SFThumbnailGenerator$ThumbStates.LoadFile) {
            if (this.hrH.size() == 0) {
                this.hxh = SFThumbnailGenerator$ThumbStates.Finished;
                return;
            }
            object3 = (File)this.hrH.get(0);
            this.hxk = object3;
            this.hrH.remove(0);
            this.hxi = this.MessageDelegator.DT();
            object2 = ((File)object3).getAbsolutePath();
            object = (gky)this.MessageDelegator.a(4097, this.GUID, bvd.cVT);
            ((gky)object).wu(1);
            ((gky)object).setFileName((String)object2);
            ((gky)object).c(this.hxi);
            ((gky)object).setPosition(new SFVector3());
            ((gky)object).setRotation(new SFVector3());
            this.MessageDelegator.w((SFMessageBase)object);
            this.brE = sFGameTime.TotalTime;
            this.hxh = SFThumbnailGenerator$ThumbStates.SendBoundInfoRequest;
        }
        if (this.hxh == SFThumbnailGenerator$ThumbStates.SendBoundInfoRequest && sFGameTime.TotalTime - this.brE > 0.8) {
            object3 = this.MessageDelegator.br(this.hxi);
            if (object3 == null) {
                this.hxh = SFThumbnailGenerator$ThumbStates.LoadFile;
                dkh.c(5, this.getClass().getName(), "doTick() :failed to load file " + this.hxk.getAbsolutePath() + ". Move to next one.");
                return;
            }
            this.hxj = object3;
            object2 = (gky)this.MessageDelegator.a(4097, this.GUID, bvd.cVT);
            ((gky)object2).wu(13);
            ((gky)object2).c(null);
            this.MessageDelegator.w((SFMessageBase)object2);
            object = kvs.cgy();
            if (this.hxj instanceof gqn) {
                iterator = (gqn)this.hxj;
                ((izh)((Object)iterator)).setVisible(false);
                for (Object object4 : ((gqn)((Object)iterator)).bih()) {
                    object.add(object4);
                }
            } else {
                object.add(this.hxj);
            }
            this.adv = object.size();
            this.eax.fWU = new SFVector3(Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE);
            this.eax.fWV = new SFVector3(-3.4028235E38f, -3.4028235E38f, -3.4028235E38f);
            iterator = object.iterator();
            while (iterator.hasNext()) {
                Object object4;
                kof kof2 = (kof)iterator.next();
                object4 = (ktn)this.MessageDelegator.ef(1044);
                ((jad)object4).i(this.GUID);
                ((jad)object4).ey(false);
                ((cxd)object4).c(kof2.getGUID());
                this.MessageDelegator.a((jad)object4);
            }
            this.hxh = SFThumbnailGenerator$ThumbStates.WaitingBoundInfoResponse;
        }
        if (this.hxh == SFThumbnailGenerator$ThumbStates.ReceivedBoundInfoResponse) {
            object3 = new SFVector3(act.agL);
            object2 = this.eax;
            object = ((fcx)object2).fWU.createCopy();
            ((SFVector3)object).add(((fcx)object2).fWV);
            ((SFVector3)object).multiply(0.5f);
            iterator = ((fcx)object2).fWV.createCopy();
            ((SFVector3)((Object)iterator)).subtract(((fcx)object2).fWU);
            float f2 = Math.max(((SFVector3)((Object)iterator)).z, Math.max(((SFVector3)((Object)iterator)).x, ((SFVector3)((Object)iterator)).y));
            float f3 = this.hxn;
            eii eii2 = new eii();
            ((SFVector3)object).negate();
            eii2.aI((SFVector3)object);
            eii eii3 = new eii();
            eii3.fC((float)Math.toRadians(this.hxl));
            eii eii4 = new eii();
            jei jei2 = new jei();
            jei2.i(new SFVector3(1.0f, 0.0f, 0.0f), -((float)Math.toRadians(this.hxm)));
            jei2.normalize();
            eii4.y(jei2);
            eii eii5 = new eii();
            eii5.h(((SFVector3)object3).x, ((SFVector3)object3).y, ((SFVector3)object3).z + f3 * f2);
            eii2.c(eii3);
            eii2.c(eii4);
            eii2.c(eii5);
            SFVector3 sFVector3 = new SFVector3();
            jei2 = new jei();
            eii2.n(sFVector3, jei2);
            jei2.normalize();
            bog bog2 = (bog)this.MessageDelegator.ef(1025);
            bog2.ey(true);
            bog2.c(this.hxj.getGUID());
            bog2.cIB = 8;
            bog2.cIC = sFVector3.getX();
            bog2.cID = sFVector3.getY();
            bog2.cIE = sFVector3.getZ();
            bog2.cym = jei2.x;
            bog2.cyn = jei2.y;
            bog2.cyo = jei2.z;
            bog2.cIF = jei2.jxk;
            bog2.i(this.GUID);
            this.MessageDelegator.a(bog2);
            this.hxh = SFThumbnailGenerator$ThumbStates.WaitingObjectMovementResponse;
        }
        if (this.hxh == SFThumbnailGenerator$ThumbStates.TakeScreenshot) {
            object3 = new amn();
            ((amn)object3).setType(1);
            ((ayp)object3).y(SFGUID.DUMMY_GUID);
            ((ayp)object3).i(SFGUID.DUMMY_GUID);
            object2 = this.hxk.getName().toLowerCase().replace(".xml", ".jpg");
            object2 = ((String)object2).replace(".xlk", ".jpg");
            ((amn)object3).setPrefix((String)object2);
            ((amn)object3).setDirectory(hip.igT + "worldbuilder/thumbnails/");
            ((amn)object3).bk(true);
            this.MessageDelegator.a((ayp)object3);
            this.brE = sFGameTime.TotalTime;
            this.hxh = SFThumbnailGenerator$ThumbStates.RemoveObject;
        }
        if (this.hxh == SFThumbnailGenerator$ThumbStates.RemoveObject && sFGameTime.TotalTime - this.brE > 0.1) {
            this.MessageDelegator.bv(this.hxj.getGUID());
            this.hxh = SFThumbnailGenerator$ThumbStates.LoadFile;
        }
        if (this.hxh == SFThumbnailGenerator$ThumbStates.Finished) {
            this.MessageDelegator.bv(this.GUID);
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.azW() == 1032) {
            Object object;
            cuw cuw2 = (cuw)sFResponseBase;
            SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
            if (this.hxj instanceof gqn) {
                object = (gqn)this.hxj;
                for (cxw cxw2 : ((gqn)object).bib()) {
                    if (!cxw2.alC().equals(cuw2.Jr())) continue;
                    sFVector3 = cxw2.alD().createCopy();
                }
                cuw2.Jr();
            }
            object = cuw2.ajJ().fWU.createCopy();
            SFVector3 sFVector32 = cuw2.ajJ().fWV.createCopy();
            ((SFVector3)object).add(sFVector3);
            sFVector32.add(sFVector3);
            this.eax.aZ((SFVector3)object);
            this.eax.aZ(sFVector32);
            --this.adv;
            if (this.adv == 0) {
                this.hxh = SFThumbnailGenerator$ThumbStates.ReceivedBoundInfoResponse;
            }
        } else if (sFResponseBase.azW() == 1024) {
            this.hxh = SFThumbnailGenerator$ThumbStates.TakeScreenshot;
        }
    }
}

