// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import spenefett.gamelogic.framework.clientcontrol.SFObjectSpaceInfoManager$SFObjectSpaceConfigType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class cdc
extends esw {
    private final jnw qY;
    private HashMap dyP = (HashMap)kvs.cgz();
    private cyl[] dyQ = new cyl[65500];
    private sx[] dyR = new sx[65500];
    private ArrayList dyS = kvs.cgy();
    private HashMap dyT = (HashMap)kvs.cgz();
    private HashMap dyU = (HashMap)kvs.cgz();
    private IdentityHashMap[] dyV = new IdentityHashMap[10];
    private int jV = 1;
    private int dyW = 0;

    cdc(jnw jnw2) {
        this.qY = jnw2;
    }

    public final void kV(int n2) {
        int n3;
        StringBuilder stringBuilder = new StringBuilder();
        for (int i2 = 0; i2 < n2; ++i2) {
            stringBuilder.append("  ");
        }
        String string = stringBuilder.toString();
        dkh.c(3, "SUBS", string + "BEGIN ObjectSpaceMappings");
        for (SFGUID sFGUID : this.dyP.keySet()) {
            dkh.c(3, "SUBS", string + "  ObjectSpaceGUID " + sFGUID + " mapped to " + this.dyP.get(sFGUID));
        }
        dkh.c(3, "SUBS", string + "BEGIN SubscriberArray (" + this.dyW + " subscribers)");
        for (n3 = 0; n3 < 65500; ++n3) {
            if (this.dyQ[n3] == null) continue;
            dkh.c(3, "SUBS", string + "  Subscriber " + n3 + ": " + this.dyQ[n3]);
            this.dyQ[n3].kV(n2 + 2);
        }
        dkh.c(3, "SUBS", string + "BEGIN SubscriberInfoArray");
        for (n3 = 0; n3 < 65500; ++n3) {
            if (this.dyR[n3] == null) continue;
            dkh.c(3, "SUBS", string + "  Subscriber " + n3 + ": " + this.dyR[n3]);
        }
    }

    public cnn s(SFGUID sFGUID, SFGUID sFGUID2) {
        cnn cnn2 = new cnn(this.qY, sFGUID, sFGUID.getNodeID() < 1024);
        this.dyQ[sFGUID.getNodeID()] = cnn2;
        cnn2.aD(sFGUID2);
        ++this.dyW;
        return cnn2;
    }

    public cyl el(SFGUID sFGUID) {
        return this.dyQ[sFGUID.getNodeID()];
    }

    public sx em(SFGUID sFGUID) {
        return this.dyR[sFGUID.getNodeID()];
    }

    public void en(SFGUID sFGUID) {
        sx sx2 = this.em(sFGUID);
        if (sx2 == null) {
            dkh.c(5, "SFSubscriberManagerNew", "removeSubscriber(): Could not find subscriberinfo for " + sFGUID);
        } else {
            this.dyR[sFGUID.getNodeID()] = null;
        }
        cyl cyl2 = this.el(sFGUID);
        if (cyl2 == null) {
            return;
        }
        cyl2.cleanUp();
        this.dyQ[sFGUID.getNodeID()] = null;
        --this.dyW;
        if (!cyl2.egS) {
            SFGUID sFGUID2 = bvd.i(bvd.cWm, 65534);
            ok ok2 = (ok)this.MessageDelegator.a(11067, this.GUID, sFGUID2);
            ok2.mv = sFGUID;
            this.MessageDelegator.w(ok2);
            if (!cyl2.egR) {
                this.qY.jLI.lI(cyl2.GUID);
            }
        }
    }

    public void xc() {
        if (!this.dyS.isEmpty()) {
            int n2 = this.dyS.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                sp sp2 = (sp)this.dyS.get(i2);
                this.a(sp2);
            }
            this.dyS.clear();
        }
    }

    private void a(sp sp2) {
        if (sp2.mv == null) {
            dkh.c(5, "SFSubscriberManager", "handleCreateSubscriberRequest() SubscriberGUID is null.");
            return;
        }
        if (this.el(sp2.mv) != null) {
            dkh.c(5, "SFSubscriberManager", "handleCreateSubscriberRequest() Subscriber " + sp2.mv + " already exists.");
            return;
        }
        if (sp2.Ob) {
            if (this.em(sp2.mv) != null) {
                dkh.c(5, "SFSubscriberManager", "handleCreateSubscriberRequest() SubscriberInfo for subscriber " + sp2.mv + " already exists.");
                return;
            }
            this.dyR[sp2.mv.getNodeID()] = new sx(this, sp2.mv, null, null);
            sx sx2 = this.em(sp2.mv);
            this.eo(sx2.mv);
            fi fi2 = new fi(this.qY, sx2.mv);
            this.dyQ[sx2.mv.getNodeID()] = fi2;
            ++this.dyW;
            int n2 = this.jV++;
            this.dyT.put(n2, fi2);
            this.Y(n2, 4);
            if (hip.bqA() && hip.iei) {
                this.qY.qZ.a(fi2, new SFGUID(1024, 5000, 0), SFObjectSpaceInfoManager$SFObjectSpaceConfigType.IGNORE).je(null);
            }
        } else {
            lek lek2 = new lek(this.qY, sp2.mv, null);
            this.dyQ[sp2.mv.getNodeID()] = lek2;
            this.qY.jLI.lH(lek2.GUID);
            ine ine2 = (ine)this.dyU.remove(lek2.GUID);
            if (ine2 == null) {
                return;
            }
            aer[] aerArray = ine2.iYs;
            assert (aerArray != null);
            int n3 = aerArray.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                lek2.a(aerArray[i2]);
            }
            lek2.alT();
            SFGUID sFGUID = ine2.cC().getOSGUID();
            lek2.fc(sFGUID);
        }
    }

    private void Y(int n2, int n3) {
        assert (n2 > 0);
        assert (n3 > 0);
        lck lck2 = (lck)this.MessageDelegator.a(18945, this.GUID, bvd.cWo);
        lck2.bu = n2;
        lck2.gYN = n3;
        this.MessageDelegator.w(lck2);
    }

    private void eo(SFGUID sFGUID) {
        assert (sFGUID != null);
        SFGUID sFGUID2 = bvd.i(bvd.cWm, 65534);
        lyn lyn2 = (lyn)this.MessageDelegator.a(11066, this.GUID, sFGUID2);
        lyn2.mv = sFGUID;
        lyn2.Ob = true;
        this.MessageDelegator.w(lyn2);
    }

    private void a(lyn lyn2) {
        if (this.el(lyn2.mv) != null) {
            dkh.c(5, "SFSubscriberManagerNew", "handleSystemSubscriberInfoCreateMessage(): SubscriberInfo already exists. SI=" + this.dyR[lyn2.mv.getNodeID()]);
            assert (false);
            return;
        }
        this.dyR[lyn2.mv.getNodeID()] = new sx(this, lyn2.mv, lyn2.my, lyn2.OC);
    }

    private void a(ok ok2) {
        if (this.em(ok2.mv) == null) {
            dkh.c(5, "SFSubscriberManagerNew", "handleSystemSubscriberInfoRemoveMessage(): SubscriberInfo doesn't exist for " + ok2.mv);
            return;
        }
        this.en(ok2.mv);
    }

    private void a(yf yf2) {
        cyl cyl2;
        if (yf2.mv == null) {
            dkh.c(5, "SFSubscriberManager", "handleSubscriberInfoUpdateMessage() SubscriberGUID is null.");
            return;
        }
        if (yf2.OB == null) {
            dkh.c(5, "SFSubscriberManager", "handleSubscriberInfoUpdateMessage() PlayerObjectGUID is null.");
            return;
        }
        sx sx2 = this.em(yf2.mv);
        if (sx2 == null) {
            dkh.c(5, "SFSubscriberManager", "handleSubscriberInfoUpdateMessage() Could not find subscriberinfo for subscriber " + yf2.mv);
            return;
        }
        assert (sx2.OB == null);
        sx2.OB = yf2.OB;
        if (sx2.my == null) {
            sx2.my = yf2.cC();
        }
        if ((cyl2 = this.el(yf2.mv)) != null) {
            cyl2.fb(yf2.OB);
            cyl2.aD(yf2.cC());
        }
    }

    private void a(bif bif2) {
        if (bif2.mv == null) {
            dkh.c(5, "SFSubscriberManagerNew", "handlePersonalizedQuestListResponse(): SubscriberGUID is null.");
            return;
        }
        cyl cyl2 = this.el(bif2.mv);
        if (cyl2 == null) {
            dkh.c(5, "SFSubscriberManagerNew", "handlePersonalizedQuestListResponse(): Subscriber " + bif2.mv + " was not found.");
            return;
        }
        if (bif2.ctV == null) {
            return;
        }
        assert (cyl2.CC() != null);
        fxk fxk2 = cyl2.eZ(bif2.cC());
        if (fxk2 == null) {
            dkh.c(5, "SFSubscriberManagerNew", "handlePersonalizedQuestListResponse(): Subscriber " + cyl2 + " doesn't subscribe to InteractionQuestLogic " + bif2.cC());
            return;
        }
        bif2.l(this.GUID);
        bif2.mv = cyl2.GUID;
        bif2.mu = cyl2.CC();
        SFGUID sFGUID = bvd.i(fxk2.eqI.getGUID(), cyl2.GUID.getNodeID());
        bif2.hD(sFGUID);
        this.MessageDelegator.w(bif2);
    }

    private void a(eil eil2) {
        if (eil2.mv == null) {
            dkh.c(5, "SFSubscriberManagerNew", "handleSystemCreateSubscriberHintMessage() SubscriberGUID is null.");
            return;
        }
        cyl cyl2 = this.el(eil2.mv);
        if (cyl2 != null) {
            return;
        }
        sx sx2 = this.em(eil2.mv);
        if (sx2 == null) {
            return;
        }
        cyl2 = this.s(sx2.mv, sx2.my);
        if (sx2.OB != null) {
            cyl2.fb(sx2.OB);
        }
    }

    private void a(ine ine2) {
        Object object;
        if (ine2.mv == null) {
            return;
        }
        if (ine2.RV != 4 && (object = this.em(ine2.mv)) == null) {
            if (hip.bqA() && ine2.mv.getNodeID() == 7000) {
                this.dyR[ine2.mv.getNodeID()] = object = new sx(this, ine2.mv, null, new aer[0]);
            } else {
                dkh.c(5, "SFSubscriberManager", "handleSubscriberUpdateMessage() Could not find subscriberinfo for subscriber " + ine2.mv);
                return;
            }
        }
        switch (ine2.RV) {
            case 1: {
                if (ine2.cHt == null) {
                    dkh.c(5, "SFSubscriberManager", "handleSubscriberUpdateMessage(ADD_KEY) Key is null.");
                    return;
                }
                object = this.el(ine2.mv);
                if (object == null) {
                    return;
                }
                if (((cyl)object).c(ine2.cHt)) {
                    dkh.c(5, "SFSubscriberManager", "handleSubscriberUpdateMessage(ADD_KEY) Subscriber " + object + " already contains key " + ine2.cHt);
                    return;
                }
                if (!((cyl)object).a(ine2.cHt)) break;
                ((cyl)object).alT();
                this.qY.jLJ.a((cyl)object, ine2.cHt);
                break;
            }
            case 2: {
                object = this.el(ine2.mv);
                if (object == null) {
                    return;
                }
                if (ine2.cHt == null) {
                    return;
                }
                if (!((cyl)object).c(ine2.cHt)) {
                    return;
                }
                if (!((cyl)object).b(ine2.cHt)) break;
                ((cyl)object).alT();
                this.qY.jLJ.b((cyl)object, ine2.cHt);
                break;
            }
            case 3: {
                if (ine2.iYs == null || ine2.iYs.length == 0) {
                    return;
                }
                object = this.el(ine2.mv);
                if (object != null) {
                    return;
                }
                this.dyU.put(ine2.mv, ine2);
                break;
            }
            case 4: {
                if (ine2.cKV == null) {
                    return;
                }
                object = this.el(ine2.mv);
                if (object == null) {
                    return;
                }
                ((cyl)object).fc(ine2.cKV);
                break;
            }
            case 5: {
                if (ine2.cKV == null) {
                    return;
                }
                object = this.el(ine2.mv);
                if (object == null) {
                    return;
                }
                ((cyl)object).fd(ine2.cKV);
                break;
            }
            default: {
                return;
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11018: {
                this.dyS.add((sp)sFMessageBase);
                break;
            }
            case 11049: {
                this.a((ine)sFMessageBase);
                break;
            }
            case 11066: {
                this.a((lyn)sFMessageBase);
                break;
            }
            case 11067: {
                this.a((ok)sFMessageBase);
                break;
            }
            case 11068: {
                this.a((yf)sFMessageBase);
                break;
            }
            case 11069: {
                this.a((eil)sFMessageBase);
                break;
            }
            case 11788: {
                this.a((bif)sFMessageBase);
                break;
            }
            case 13322: {
                break;
            }
            case 13326: {
                break;
            }
            case 18946: {
                this.a((kkk)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    IdentityHashMap kW(int n2) {
        if (n2 <= 0) {
            return null;
        }
        return this.dyV[n2 % 10];
    }

    void a(cyl cyl2, int n2) {
        if (n2 <= 0) {
            return;
        }
        IdentityHashMap<cyl, Object> identityHashMap = this.dyV[n2 % 10];
        if (identityHashMap == null) {
            this.dyV[n2 % 10] = identityHashMap = new IdentityHashMap<cyl, Object>();
        }
        identityHashMap.put(cyl2, null);
    }

    private void i(SFGUID sFGUID, boolean bl2) {
        bth bth2 = (bth)this.MessageDelegator.a(11019, this.GUID, sFGUID);
        bth2.cPP = bl2;
        this.MessageDelegator.d(bth2);
    }

    private void a(kkk kkk2) {
        if (kkk2.ac() == -1) {
            return;
        }
        if (kkk2.cHt == null) {
            return;
        }
        cyl cyl2 = (cyl)this.dyT.remove(kkk2.ac());
        if (cyl2 == null) {
            return;
        }
        if (cyl2.a(kkk2.cHt)) {
            cyl2.alT();
            this.qY.jLJ.a(cyl2, kkk2.cHt);
        }
        this.i(cyl2.GUID, true);
    }

    void a(SFGUID sFGUID, cyl cyl2) {
        this.dyP.put(sFGUID, cyl2);
    }

    void b(SFGUID sFGUID, cyl cyl2) {
        this.dyP.remove(sFGUID);
    }

    public cyl ep(SFGUID sFGUID) {
        assert (sFGUID.getObjectGUID() == 0);
        return (cyl)this.dyP.get(sFGUID);
    }

    void a(lcl lcl2, ltv ltv2) {
        ltv2.lux = lpw.lqS.RD();
        ltv2.luu = ilx.iVK;
        ltv2.luv = (int)lpw.lqS.RD() * 3;
        ltv2.luw = (int)(this.MessageDelegator.yx().TotalTime * 10.0);
        double d2 = 0.0;
        double d3 = ilx.iVK;
        double d4 = 0.0;
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        long l2 = 0L;
        int n5 = 10000;
        int n6 = 0;
        for (int i2 = 1024; i2 < 65500; ++i2) {
            if (this.dyQ[i2] == null) continue;
            ++n2;
            if (this.dyQ[i2] instanceof cnn) {
                ++n4;
                continue;
            }
            lek lek2 = (lek)this.dyQ[i2];
            ++n3;
            int n7 = lek2.iu.cll();
            if (n7 > n6) {
                n6 = n7;
            }
            if (n7 < n5) {
                n5 = n7;
            }
            l2 += (long)n7;
            float f2 = lek2.iu.cli();
            if (f2 < 1.0f) {
                f2 = lpw.lqS.RD();
            }
            if ((double)f2 < d3) {
                d3 = f2;
            }
            if ((double)f2 > d4) {
                d4 = f2;
            }
            d2 += (double)f2;
        }
        if (n3 == 0) {
            ltv2.luz = ilx.iVK;
            ltv2.luA = ilx.iVK;
            ltv2.luy = ilx.iVK;
            ltv2.kUM = 0;
            ltv2.kUN = 0;
            ltv2.kUL = 0;
        } else {
            ltv2.luz = (float)(d2 / (double)n3);
            ltv2.luy = (float)d3;
            ltv2.luA = (float)d4;
            ltv2.kUM = (int)(l2 / (long)n3);
            ltv2.kUL = n5;
            ltv2.kUN = n6;
        }
        ltv2.kUO = n3;
        ltv2.kUP = n4;
        ltv2.dyW = n2;
    }
}

