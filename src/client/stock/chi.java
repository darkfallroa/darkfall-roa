// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage$OPERATION;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class chi
extends cgf {
    private List pcj = ner.rzj();
    private Map pck = ner.rzk();
    private cgq pcl = null;
    private cht pbb = null;
    private che pcm = null;
    private cgw pcn = null;

    public void aaa(cgq cgq2) {
        this.pcl = cgq2;
    }

    public void aaa(cht cht2) {
        this.pbb = cht2;
    }

    @Override
    public final void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11009: {
                this.aaa((gwt)sFMessageBase);
                break;
            }
            case 11065: {
                this.aaa((gws)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void aai(cuv cuv2) {
        assert (cuv2 != null);
        cuv2.aac(this);
        chs chs2 = this.pbb.ava(cuv2.getGUID());
        if (chs2 == null) {
            this.pcj.add(cuv2);
            return;
        }
        this.aaa(cuv2, chs2);
    }

    public void aaj(cuv cuv2) {
        assert (cuv2 != null);
        chs chs2 = this.pbb.ava(cuv2.getGUID());
        if (chs2 == null) {
            this.pcj.remove(cuv2);
            return;
        }
        chh chh2 = (chh)this.pck.remove(chs2.GUID);
        if (chh2 != null && chh2.pci) {
            this.pcl.aab(chs2.fjk, chh2.pch);
        }
        if (chh2 != null) {
            this.pcm.aag(chh2.pch);
        }
    }

    public void aaq(cuv cuv2) {
        if (cuv2 == null) {
            return;
        }
        if (this.pcl != null) {
            this.pcl.aap(cuv2);
        }
        if (this.pcm != null) {
            this.pcm.aaq(cuv2);
        }
    }

    public cuv auq(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        for (chh chh2 : this.pck.values()) {
            if (chh2 == null || chh2.pch == null || !sFGUID.equals(chh2.pch.getGUID())) continue;
            return chh2.pch;
        }
        return null;
    }

    public void aab(chs chs2) {
        assert (chs2 != null);
        if (this.pcj.isEmpty()) {
            return;
        }
        Iterator iterator = this.pcj.iterator();
        while (iterator.hasNext()) {
            cuv cuv2 = (cuv)iterator.next();
            if (!chs2.pdx.equalsObjectSpace(cuv2.getGUID())) continue;
            this.aaa(cuv2, chs2);
            iterator.remove();
            return;
        }
    }

    public void aac(chs chs2) {
        assert (chs2 != null);
        chh chh2 = (chh)this.pck.remove(chs2.GUID);
        if (chh2 == null) {
            return;
        }
        if (chh2.pci) {
            this.pcl.aab(chs2.fjk, chh2.pch);
        }
        this.pcm.aag(chh2.pch);
    }

    public void aad(chs chs2) {
        assert (chs2 != null);
        chh chh2 = (chh)this.pck.get(chs2.GUID);
        if (chh2 == null) {
            return;
        }
        if (chh2.pci) {
            if (chs2.fjk == null) {
                chh2.pci = false;
                this.pcl.aab(chh2.pch);
            }
        } else if (chs2.fjk != null) {
            chh2.pci = true;
            this.pcl.aaa(chs2.fjk, chh2.pch);
        }
    }

    private void aaa(cuv cuv2, chs chs2) {
        assert (cuv2 != null);
        assert (chs2 != null);
        if (this.pck.containsKey(cuv2)) {
            return;
        }
        chh chh2 = new chh();
        chh2.pch = cuv2;
        chh2.drz = chs2.GUID;
        chh2.pci = chs2.fjk != null;
        this.pck.put(chh2.drz, chh2);
        if (chh2.pci) {
            this.pcl.aaa(chs2.fjk, cuv2);
        }
        this.pcm.aaf(cuv2);
    }

    private void aaa(gws gws2) {
        assert (this.Initialized);
        if (this.pcn == null) {
            return;
        }
        this.fwq();
        this.pcn = null;
    }

    private void aaa(gwt gwt2) {
        assert (this.Initialized);
        if (gwt2.gqs <= 0) {
            return;
        }
        if (gwt2.ajzz == null) {
            return;
        }
        if (this.pcn == null) {
            this.pcn = new cgw();
            this.pcn.Color = new SFColorRGBA(Color.pink);
            this.pcn.ozw = new nkh(16, 16, "gui/targeticons/take.dds");
        }
        block7: for (asq asq2 : gwt2.ajzz) {
            switch (asq2.dhv) {
                case 5: {
                    SFVector3 sFVector3;
                    nip nip2 = ((asp)asq2).gls;
                    if (nip2 == null) continue block7;
                    this.pcn.Position = sFVector3 = nip2.shh();
                    continue block7;
                }
                case 1: {
                    this.pcn.FirstName = ((asu)asq2).Value;
                    continue block7;
                }
                case 2: {
                    this.pcn.LastName = ((asu)asq2).Value;
                    continue block7;
                }
                case 3: {
                    this.pcn.fjk = ((asu)asq2).Value;
                    continue block7;
                }
                case 4: {
                    this.pcn.han = ((asu)asq2).Value;
                    continue block7;
                }
                default: {
                    return;
                }
            }
        }
        this.fwr();
    }

    private void fwq() {
        assert (this.pcn != null);
        assert (this.pcn.GUID != null);
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.DELETE;
        sFGuiMarkerRequestMessage.lkt = this.pcn.GUID;
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
        this.MessageDelegator.bel(this.pcn.GUID);
    }

    private void fwr() {
        assert (this.pcn != null);
        assert (this.pcn.FirstName != null);
        assert (this.pcn.LastName != null);
        if (!SFDarkfallConfig.bpii) {
            return;
        }
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        if (this.pcn.GUID == null) {
            sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.CREATE;
            this.pcn.GUID = this.MessageDelegator.kbu();
        } else {
            sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.MODIFY;
        }
        sFGuiMarkerRequestMessage.lkt = this.pcn.GUID;
        sFGuiMarkerRequestMessage.ahxs = new nly(this.pcn.FirstName + " " + this.pcn.LastName + " " + this.pcn.fjk + " " + this.pcn.han);
        sFGuiMarkerRequestMessage.Texture = this.pcn.ozw;
        sFGuiMarkerRequestMessage.ahxt = this.pcn.Position;
        sFGuiMarkerRequestMessage.ResourceType = SFResourceConstants.uoq;
        sFGuiMarkerRequestMessage.Rotation = 0.0f;
        sFGuiMarkerRequestMessage.qsc = new SFVector2(1.0f, 1.0f);
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
    }

    public final che fws() {
        return this.pcm;
    }

    public final void aaa(che che2) {
        assert (che2 != null);
        this.pcm = che2;
        this.pcm.aaa(this);
    }
}

