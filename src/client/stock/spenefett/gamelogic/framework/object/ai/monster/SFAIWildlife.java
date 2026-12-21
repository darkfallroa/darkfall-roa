// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster;

import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.ai.internalmessage.SFAIInternalMessage$SFAIInternalMessageTypes;
import spenefett.gamelogic.framework.object.ai.monster.SFAIWildlife$FakeMoveState;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class SFAIWildlife
extends bcq {
    private boolean iix;
    private SFVector2[] iiy = null;
    private SFAIInternalMessage$SFAIInternalMessageTypes iiz;
    private final bdm ija;
    private int ijb;
    private double ijc;
    private SFAIWildlife$FakeMoveState ijd;
    private boolean ije;
    private SFGUID ijf;
    private SFGUID ijg;
    private boolean ijh = false;
    private final Map iji = ner.rzk();

    public boolean cwg() {
        if (this.ijd == SFAIWildlife$FakeMoveState.IDLE) {
            return true;
        }
        return this.ijd == SFAIWildlife$FakeMoveState.DEEP_IDLE;
    }

    public boolean cwh() {
        return this.ijd == SFAIWildlife$FakeMoveState.ROAM;
    }

    public boolean cwi() {
        return this.iix;
    }

    public boolean cwj() {
        return this.ije;
    }

    public void cwk() {
        this.ije = false;
    }

    public boolean cwl() {
        if (this.iex == null) {
            return true;
        }
        return this.iex.jfz;
    }

    public boolean aro(int n) {
        if (this.iex == null) {
            return false;
        }
        Set set2 = this.iex.dnx();
        if (set2 == null) {
            return false;
        }
        return set2.contains(n);
    }

    public boolean arp(int n) {
        if (this.iex == null) {
            return false;
        }
        Set set2 = this.iex.dny();
        if (set2 == null) {
            return false;
        }
        return set2.contains(n);
    }

    public void aaa(SFAIInternalMessage$SFAIInternalMessageTypes sFAIInternalMessage$SFAIInternalMessageTypes, SFVector2[] sFVector2Array) {
        this.iiz = sFAIInternalMessage$SFAIInternalMessageTypes;
        this.iiy = sFVector2Array;
        this.ijb = 0;
    }

    public int cwm() {
        if (this.iex == null) {
            return 1;
        }
        return this.iex.jfw;
    }

    public SFGUID cwn() {
        return this.ieq;
    }

    public SFVector3 getPosition() {
        return this.ija.getPosition();
    }

    public boolean cwo() {
        return this.iiz == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_SOURCE || this.iiz == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_PENDING || this.iiz == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_READY;
    }

    public SFAIWildlife(String string, ekm ekm2, SFVector3 sFVector3, bfw bfw2) {
        super(false, string, ekm2, sFVector3);
        this.ija = new bdm(this.iet, this.ies, bfw2);
        this.iiz = SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_NAVMESH;
        this.ijd = SFAIWildlife$FakeMoveState.NONE;
        this.ijc = 0.0;
        if (this.iex != null) {
            this.ija.abo(this.iex.jfx);
            this.ija.abn(this.iex.jfy);
            this.ija.ago(this.iex.ipg);
        }
    }

    private void cwp() {
        if (this.ijf == null) {
            return;
        }
        int[] nArray = new int[]{2, 3, 7, 5, 6};
        fmb fmb2 = (fmb)this.MessageDelegator.aap(12545, this.GUID, this.ijf);
        fmb2.ahsc = this.GUID;
        fmb2.msu = nArray;
        this.MessageDelegator.abd(fmb2);
    }

    private void cwq() {
        if (this.ijf == null) {
            return;
        }
        fmf fmf2 = (fmf)this.MessageDelegator.aap(12547, this.GUID, this.ijf);
        fmf2.ahsc = this.GUID;
        this.MessageDelegator.abd(fmf2);
    }

    private void age(boolean bl) {
        if (this.ier == null) {
            return;
        }
        if (!bl && !this.iix) {
            return;
        }
        gxz gxz2 = (gxz)this.MessageDelegator.aap(11097, this.GUID, net.boyz);
        gxz2.del = net.bowe;
        gxz2.eer = this.ier;
        gxz2.ResourceType = this.iev;
        gxz2.akcm = bl;
        this.MessageDelegator.abd(gxz2);
    }

    @Override
    public void crp() {
        super.crp();
        this.age(false);
        this.cwq();
        this.iji.clear();
    }

    private void aab(gdw gdw2) {
        this.ijg = gdw2.nla;
        this.ijf = net.acv(this.ijg, this.ier.getNodeID());
        this.cwp();
    }

    private void abi(double d) {
        if (this.ijd == SFAIWildlife$FakeMoveState.NONE) {
            return;
        }
        SFVector2 sFVector2 = null;
        boolean bl = false;
        if (this.ijd == SFAIWildlife$FakeMoveState.PANIC) {
            bl = true;
        }
        if (this.iiz == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_READY && this.iiy != null) {
            if (this.ijb < this.iiy.length) {
                sFVector2 = this.iiy[this.ijb];
            } else {
                this.ijd = SFAIWildlife$FakeMoveState.NONE;
                this.aaa(SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_NAVMESH, null);
                return;
            }
        }
        boolean bl2 = false;
        boolean bl3 = false;
        while (this.ija.abr(d)) {
            if (this.ijd == SFAIWildlife$FakeMoveState.DEEP_IDLE) continue;
            if (this.ijd != SFAIWildlife$FakeMoveState.IDLE && this.ijd != SFAIWildlife$FakeMoveState.AFRAID && this.ijd != SFAIWildlife$FakeMoveState.DEAD) {
                bl2 = this.ija.aaa(sFVector2, bl);
            }
            bl3 = true;
        }
        if (bl3) {
            this.ija.dck();
        }
        if (bl2) {
            ++this.ijb;
        }
    }

    public void aaa(SFVector3 sFVector3, double d, float f) {
        if (sFVector3 == null) {
            return;
        }
        if (this.ijd == SFAIWildlife$FakeMoveState.DEAD) {
            return;
        }
        if (this.ijd == SFAIWildlife$FakeMoveState.PANIC) {
            return;
        }
        if (this.ijd == SFAIWildlife$FakeMoveState.AFRAID) {
            return;
        }
        if (this.getPosition().distanceLength(sFVector3) > f) {
            return;
        }
        this.abj(d);
    }

    public void abj(double d) {
        if (this.ijd == SFAIWildlife$FakeMoveState.DEAD) {
            return;
        }
        if (this.ijd == SFAIWildlife$FakeMoveState.PANIC) {
            return;
        }
        if (SFAIConstants.jac) {
            return;
        }
        if (this.ijd != SFAIWildlife$FakeMoveState.AFRAID) {
            this.arj(65907);
        }
        this.ijd = SFAIWildlife$FakeMoveState.AFRAID;
        this.aaa(SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_NAVMESH, null);
        this.ijc = d + 0.6 + 0.6 * Math.random();
    }

    public void cwr() {
        if (this.ijd == SFAIWildlife$FakeMoveState.DEAD) {
            return;
        }
        if (SFAIConstants.jac) {
            return;
        }
        if (this.ijd != SFAIWildlife$FakeMoveState.PANIC) {
            this.arj(0x10000E);
        }
        this.ijd = SFAIWildlife$FakeMoveState.PANIC;
        this.ijc += 10.0 * (1.0 + Math.random());
    }

    public void cws() {
        if (this.ijd == SFAIWildlife$FakeMoveState.DEAD) {
            return;
        }
        if (this.ijd == SFAIWildlife$FakeMoveState.PANIC) {
            return;
        }
        if (this.ijd == SFAIWildlife$FakeMoveState.AFRAID) {
            return;
        }
        if (SFAIConstants.jac) {
            return;
        }
        if (this.ijd != SFAIWildlife$FakeMoveState.ROAM) {
            this.arj(983046);
        }
        this.ijd = SFAIWildlife$FakeMoveState.ROAM;
        this.ijc += 10.0 * (1.0 + Math.random());
    }

    private void aaa(fme fme2) {
        assert (fme2 != null);
        bse bse2 = fme2.ahsd;
        assert (bse2 != null);
        switch (bse2.Type) {
            case 2: 
            case 3: {
                if (this.ijd != SFAIWildlife$FakeMoveState.PANIC) {
                    this.aaa(SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_NAVMESH, null);
                }
                this.cwr();
                if (!this.cwl()) {
                    this.ijh = true;
                }
                this.ije = true;
                break;
            }
            case 5: 
            case 6: 
            case 7: {
                this.ijd = SFAIWildlife$FakeMoveState.DEAD;
            }
        }
    }

    @Override
    public void aaa(elb elb2) {
        this.iix = true;
    }

    @Override
    public void aaa(elc elc2) {
        super.aaa(elc2);
        this.age(true);
    }

    public void aaa(elm elm2) {
        if (elm2 == null) {
            return;
        }
        if (elm2.dho == null) {
            return;
        }
        if (elm2.afng) {
            this.iji.put(elm2.dho, elm2.Position);
        } else {
            this.iji.remove(elm2.dho);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 12548: {
                this.aaa((fme)sFMessageBase);
                break;
            }
            case 13314: {
                this.aaa((elb)sFMessageBase);
                break;
            }
            case 5636: {
                this.aab((gdw)sFMessageBase);
                break;
            }
            case 13333: {
                this.aaa((elm)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private boolean abk(double d) {
        if (this.iji.isEmpty()) {
            return false;
        }
        if (!this.cwl() && !this.ijh) {
            if (this.ijd == SFAIWildlife$FakeMoveState.ROAM || this.ijd == SFAIWildlife$FakeMoveState.PANIC || this.ijd == SFAIWildlife$FakeMoveState.AFRAID) {
                return false;
            }
            this.cws();
            return true;
        }
        if (this.ijc <= d && this.ijd == SFAIWildlife$FakeMoveState.PANIC) {
            this.cwr();
            return true;
        }
        if (this.ijd != SFAIWildlife$FakeMoveState.PANIC && this.ijd != SFAIWildlife$FakeMoveState.AFRAID) {
            if (this.ijh) {
                this.cwr();
            } else {
                this.abj(d);
            }
            return true;
        }
        return false;
    }

    private void abl(double d) {
        if (this.abk(d)) {
            return;
        }
        if (this.ijd == SFAIWildlife$FakeMoveState.DEAD) {
            return;
        }
        if (this.ijd != SFAIWildlife$FakeMoveState.NONE && this.ijc > d) {
            return;
        }
        double d2 = Math.random();
        if (SFAIConstants.jac) {
            d2 = 0.0;
        }
        switch (this.ijd.ordinal()) {
            case 0: {
                this.ijd = SFAIWildlife$FakeMoveState.DEEP_IDLE;
                break;
            }
            case 4: {
                this.ijd = SFAIWildlife$FakeMoveState.PANIC;
                break;
            }
            case 1: 
            case 2: 
            case 3: 
            case 6: {
                this.ijd = d2 > 0.9 && this.cwl() ? SFAIWildlife$FakeMoveState.PANIC : (d2 > 0.7 ? SFAIWildlife$FakeMoveState.ROAM : SFAIWildlife$FakeMoveState.IDLE);
            }
        }
        switch (this.ijd.ordinal()) {
            case 0: {
                if (Math.random() > 0.3) {
                    this.arj(65539);
                } else {
                    this.arj(65537);
                }
                this.ijc = d + 0.5;
                break;
            }
            case 1: {
                this.ijc = d + 5.0 * (1.0 + 2.0 * Math.random());
                break;
            }
            case 2: {
                this.arj(983046);
                this.ijc = d + 5.0 * (1.0 + 7.0 * Math.random());
                break;
            }
            case 3: {
                this.arj(0x10000E);
                this.ijc = d + 5.0 * (1.0 + 3.0 * Math.random());
            }
        }
    }

    private void cwt() {
        if (!this.ija.dcj()) {
            return;
        }
        if (this.ieq != null) {
            gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.GUID, this.ieq);
            gdv2.cqr(1);
            gdv2.aiwr = true;
            this.MessageDelegator.abd(gdv2);
        }
        this.ija.aaa(this.MessageDelegator, this.GUID, this.ieq);
    }

    public void abm(double d) {
        if (this.cro()) {
            return;
        }
        if (!this.cwi()) {
            return;
        }
        this.cwt();
        this.abl(d);
        this.abi(d);
    }
}

