// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class dan
extends dal {
    private Map tcj = ner.rzk();
    private Map tck = ner.rzk();
    private Map tcl = ner.rzk();
    private int jnd = 0;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 23041: {
                this.aaa((glg)sFMessageBase);
                break;
            }
            case 6146: {
                this.aaa((gny)sFMessageBase);
                break;
            }
            case 23043: {
                this.aaa((glm)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(glg glg2) {
        assert (glg2.ljo() > 0);
        this.tcl.put(this.jnd, glg2);
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.getGUID(), net.bpch);
        gnx2.blt(this.jnd);
        gnx2.dpj = glg2.kqz() != null ? glg2.kqz() : this.GUID;
        gnx2.ResourceType = glg2.ljo();
        gnx2.aino = 1;
        this.MessageDelegator.abd(gnx2);
        ++this.jnd;
    }

    private void aaa(glm glm2) {
        assert (glm2.ljq() != null);
        cwn cwn2 = null;
        if (glm2.ljr()) {
            cwn2 = (cwn)this.tck.remove(glm2.ljq());
            if (cwn2 == null) {
                nhv.aav(5, "SFPortalManagerServer", "handlePortalRemoveMessage() Could not find EXTERNAL portal: " + String.valueOf(glm2.ljq()));
                return;
            }
        } else {
            cwn2 = (cwn)this.tcj.remove(glm2.ljq());
            if (cwn2 == null) {
                nhv.aav(5, "SFPortalManagerServer", "handlePortalRemoveMessage() Could not find portal: " + String.valueOf(glm2.ljq()));
                return;
            }
            this.MessageDelegator.aoi(cwn2.getGUID());
        }
    }

    private void aaa(gny gny2) {
        Object object;
        Object object2;
        glg glg2 = (glg)this.tcl.remove(gny2.hqo());
        assert (glg2 != null);
        if (gny2.ajmn == null) {
            this.aaa(glg2, null, null);
            return;
        }
        if (!(gny2.ajmn instanceof cwn)) {
            nhv.aav(5, "SFPortalManagerServer", "handleResourceCreateResponse() Created resource is not a portal: " + gny2.ajmn.getClass().getSimpleName() + " (resource type " + glg2.aggy + ") - check the resource's SFObjectName");
            this.aaa(glg2, null, null);
            return;
        }
        cwn cwn2 = (cwn)gny2.ajmn;
        this.aaa(cwn2, glg2);
        if (glg2.kqz() != null) {
            this.tck.put(cwn2.getGUID(), cwn2);
        } else {
            this.MessageDelegator.aaa(cwn2);
            this.tcj.put(cwn2.getGUID(), cwn2);
        }
        this.aaa(glg2, cwn2, cwn2.getGUID());
        cjc cjc2 = cwn2.gdz();
        if (cjc2 == null) {
            return;
        }
        SFVector3 sFVector3 = cjc2.gav();
        if (sFVector3 == null) {
            return;
        }
        if (sFVector3.y < -1000.0f) {
            return;
        }
        boolean bl = false;
        Object object3 = "";
        if (cwn2.hlr() != null && cwn2.hlr().size() > 0) {
            agi agi2;
            object2 = (SFVector3)cwn2.hlr().get(0);
            if (((SFVector3)object2).y <= -1000.0f) {
                bl = true;
                object3 = cwn2.hlo() + " " + SFGamelogicInfo.ajr(cwn2.gdz().gav());
            } else {
                object3 = "Destination::hdr::" + SFGamelogicInfo.ajs((SFVector3)object2);
            }
            object = cwn2.gvz();
            if (object != null && (agi2 = ((afo)object).adl(1328)) != null) {
                agi2.ach((String)object3);
            }
        }
        if (cwn2.hlr() == null || cwn2.hlr().size() == 0) {
            return;
        }
        object2 = this.getGUID();
        if (object2 == null) {
            object2 = net.bpam;
        }
        object = (gxa)this.MessageDelegator.aap(11118, (SFGUID)object2, net.bpgu);
        ((gxa)object).DisplayName = !((String)object3).equals("") ? object3 : cwn2.hlo();
        ((gxa)object).akan = bl ? new SFVector3[]{} : cwn2.hlr().toArray(new SFVector3[0]);
        ((gxa)object).yvw = cwn2.getGUID();
        ((gxa)object).aggx = cwn2.gdz().gav();
        ((gxa)object).ResourceType = bl ? SFResourceConstants.ups : SFResourceConstants.upq;
        this.MessageDelegator.abd((SFMessageBase)object);
    }

    private void aaa(cwn cwn2, glg glg2) {
        cjc cjc2 = cwn2.gwc();
        cwn2.aae(cjc2);
        cjc2.ado(glg2.ljj());
        cjc2.aag(glg2.ljk());
        cwn2.apa(glg2.ljm());
        int n = -1;
        if (glg2.hlp()) {
            n = SFGamelogicInfo.sby().arm(glg2.ljn());
            assert (n > 0);
        }
        if (n > 0) {
            cwn2.aph(true);
        } else {
            cwn2.aph(false);
        }
        cwn2.bku(n);
        ArrayList arrayList = ner.dwb(glg2.ljl().length);
        for (SFVector3 sFVector3 : glg2.ljl()) {
            arrayList.add(sFVector3);
        }
        cwn2.acm(arrayList);
    }

    private void aaa(glg glg2, cwn cwn2, SFGUID sFGUID) {
        glh glh2 = (glh)this.MessageDelegator.aap(23042, this.getGUID(), glg2.aej());
        glh2.aaa(cwn2);
        glh2.bih(sFGUID);
        this.MessageDelegator.aab(glg2, glh2);
        this.MessageDelegator.abd(glh2);
    }
}

