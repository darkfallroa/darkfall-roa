// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall.logicobject.worldbuilder;

import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFThumbnailGenerator$ThumbStates;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class SFThumbnailGenerator
extends cgf
implements cgj {
    private SFThumbnailGenerator$ThumbStates azt = SFThumbnailGenerator$ThumbStates.Unitialized;
    private List azu = ner.rzj();
    private SFGUID azv = null;
    private SFObject azw = null;
    private File azx = null;
    private double azy = 0.0;
    private int azz = 0;
    private int baa = 0;
    private float bab = 1.5f;
    private int bac = 0;
    private nem bad = new nem();
    private Map bae = ner.rzk();

    public int ajm() {
        return this.azz;
    }

    public void acm(int n) {
        this.azz = n;
    }

    public int ajn() {
        return this.baa;
    }

    public void acn(int n) {
        this.baa = n;
    }

    public float ajo() {
        return this.bab;
    }

    public void aae(float f) {
        this.bab = f;
    }

    public void aaa(File file) {
        this.azu.add(file);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.azt = SFThumbnailGenerator$ThumbStates.LoadFile;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        Iterator iterator;
        Object object;
        Object object2;
        Object object3;
        if (this.azt == SFThumbnailGenerator$ThumbStates.LoadFile) {
            if (this.azu.size() == 0) {
                this.azt = SFThumbnailGenerator$ThumbStates.Finished;
                return;
            }
            object3 = (File)this.azu.get(0);
            this.azx = object3;
            this.azu.remove(0);
            this.azv = this.MessageDelegator.kbu();
            object2 = ((File)object3).getAbsolutePath();
            object = (hge)this.MessageDelegator.aap(4097, this.GUID, net.boyu);
            ((hge)object).cvj(1);
            ((hge)object).setFileName((String)object2);
            ((hge)object).ahm(this.azv);
            ((hge)object).setPosition(new SFVector3());
            ((hge)object).setRotation(new SFVector3());
            this.MessageDelegator.abd((SFMessageBase)object);
            this.azy = sFGameTime.TotalTime;
            this.azt = SFThumbnailGenerator$ThumbStates.SendBoundInfoRequest;
        }
        if (this.azt == SFThumbnailGenerator$ThumbStates.SendBoundInfoRequest && sFGameTime.TotalTime - this.azy > 0.8) {
            object3 = this.MessageDelegator.aad(this.azv);
            if (object3 == null) {
                this.azt = SFThumbnailGenerator$ThumbStates.LoadFile;
                nhv.aav(5, this.getClass().getName(), "doTick() :failed to load file " + this.azx.getAbsolutePath() + ". Move to next one.");
                return;
            }
            this.azw = object3;
            object2 = (hge)this.MessageDelegator.aap(4097, this.GUID, net.boyu);
            ((hge)object2).cvj(13);
            ((hge)object2).ahm(null);
            this.MessageDelegator.abd((SFMessageBase)object2);
            object = ner.rzj();
            if (this.azw instanceof bps) {
                iterator = (bps)this.azw;
                ((duw)((Object)iterator)).setVisible(false);
                for (Object object4 : ((bps)((Object)iterator)).esm()) {
                    object.add(object4);
                }
            } else {
                object.add(this.azw);
            }
            this.bac = object.size();
            this.bad.bopt = new SFVector3(Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE);
            this.bad.bopu = new SFVector3(-3.4028235E38f, -3.4028235E38f, -3.4028235E38f);
            iterator = object.iterator();
            while (iterator.hasNext()) {
                Object object4;
                SFObject sFObject = (SFObject)iterator.next();
                object4 = (miu)this.MessageDelegator.aae(1044);
                ((mfr)object4).blu(this.GUID);
                ((mfr)object4).bjk(false);
                ((mje)object4).ahm(sFObject.getGUID());
                this.MessageDelegator.aaa((mfr)object4);
            }
            this.azt = SFThumbnailGenerator$ThumbStates.WaitingBoundInfoResponse;
        }
        if (this.azt == SFThumbnailGenerator$ThumbStates.ReceivedBoundInfoResponse) {
            object3 = new SFVector3(SFWorldbuilderGlobals.bvxf);
            object2 = this.bad;
            object = ((nem)object2).bopt.createCopy();
            ((SFVector3)object).add(((nem)object2).bopu);
            ((SFVector3)object).multiply(0.5f);
            iterator = ((nem)object2).bopu.createCopy();
            ((SFVector3)((Object)iterator)).subtract(((nem)object2).bopt);
            float f = Math.max(((SFVector3)((Object)iterator)).z, Math.max(((SFVector3)((Object)iterator)).x, ((SFVector3)((Object)iterator)).y));
            float f2 = this.bab;
            nsk nsk2 = new nsk();
            ((SFVector3)object).negate();
            nsk2.akj((SFVector3)object);
            nsk nsk3 = new nsk();
            nsk3.ayx((float)Math.toRadians(this.azz));
            nsk nsk4 = new nsk();
            nir nir2 = new nir();
            nir2.aap(new SFVector3(1.0f, 0.0f, 0.0f), -((float)Math.toRadians(this.baa)));
            nir2.normalize();
            nsk4.acs(nir2);
            nsk nsk5 = new nsk();
            nsk5.abc(((SFVector3)object3).x, ((SFVector3)object3).y, ((SFVector3)object3).z + f2 * f);
            nsk2.aac(nsk3);
            nsk2.aac(nsk4);
            nsk2.aac(nsk5);
            SFVector3 sFVector3 = new SFVector3();
            nir2 = new nir();
            nsk2.aaz(sFVector3, nir2);
            nir2.normalize();
            miz miz2 = (miz)this.MessageDelegator.aae(1025);
            miz2.bjk(true);
            miz2.ahm(this.azw.getGUID());
            miz2.blac = 8;
            miz2.blad = sFVector3.getX();
            miz2.blae = sFVector3.getY();
            miz2.blaf = sFVector3.getZ();
            miz2.bbm = nir2.x;
            miz2.bbn = nir2.y;
            miz2.bbo = nir2.z;
            miz2.blag = nir2.btms;
            miz2.blu(this.GUID);
            this.MessageDelegator.aaa(miz2);
            this.azt = SFThumbnailGenerator$ThumbStates.WaitingObjectMovementResponse;
        }
        if (this.azt == SFThumbnailGenerator$ThumbStates.TakeScreenshot) {
            object3 = new mfd();
            ((mfd)object3).setType(1);
            ((mez)object3).blt(SFGUID.DUMMY_GUID);
            ((mez)object3).blu(SFGUID.DUMMY_GUID);
            object2 = this.azx.getName().toLowerCase().replace(".xml", ".jpg");
            object2 = ((String)object2).replace(".xlk", ".jpg");
            ((mfd)object3).blr((String)object2);
            ((mfd)object3).blq(SFDarkfallConfig.bprh + "worldbuilder/thumbnails/");
            ((mfd)object3).bjz(true);
            this.MessageDelegator.aab((mez)object3);
            this.azy = sFGameTime.TotalTime;
            this.azt = SFThumbnailGenerator$ThumbStates.RemoveObject;
        }
        if (this.azt == SFThumbnailGenerator$ThumbStates.RemoveObject && sFGameTime.TotalTime - this.azy > 0.1) {
            this.MessageDelegator.aoi(this.azw.getGUID());
            this.azt = SFThumbnailGenerator$ThumbStates.LoadFile;
        }
        if (this.azt == SFThumbnailGenerator$ThumbStates.Finished) {
            this.MessageDelegator.aoi(this.GUID);
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.roa() == 1032) {
            Object object;
            mru mru2 = (mru)sFResponseBase;
            SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
            if (this.azw instanceof bps) {
                object = (bps)this.azw;
                for (bpt bpt2 : ((bps)object).esg()) {
                    if (!bpt2.ess().equals(mru2.gau())) continue;
                    sFVector3 = bpt2.est().createCopy();
                }
                mru2.gau();
            }
            object = mru2.rom().bopt.createCopy();
            SFVector3 sFVector32 = mru2.rom().bopu.createCopy();
            ((SFVector3)object).add(sFVector3);
            sFVector32.add(sFVector3);
            this.bad.ajd((SFVector3)object);
            this.bad.ajd(sFVector32);
            --this.bac;
            if (this.bac == 0) {
                this.azt = SFThumbnailGenerator$ThumbStates.ReceivedBoundInfoResponse;
            }
        } else if (sFResponseBase.roa() == 1024) {
            this.azt = SFThumbnailGenerator$ThumbStates.TakeScreenshot;
        }
    }
}

