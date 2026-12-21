// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.meshobject.client;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.SortedMap;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;
import spenefett.util.animation.SFAnimationQueue;
import spenefett.util.animation.SFAnimationStateManipulator;

public class SFAnimatedMeshObjectClient
extends cjb
implements cko {
    private static final boolean pll = true;
    public boolean abf = false;
    public static boolean plm = false;
    private final List pln = new LinkedList();
    private List plo = new LinkedList();
    protected ckl plp = null;
    private static final int plq = 4;
    private static final int plr = 5;
    private String[] pls = null;
    private Map plt = null;
    private int plu = 3;
    private boolean plv = false;
    private nnm plw = new nnm();
    private nnd plx;
    private nno ply = new nno();
    private nna plz;
    private nni pma;
    private neg pmb = new neg();
    private nmv pmc;
    private nmr pmd = null;
    private final nmx pme = new nmx();
    private final nmx pmf = new nmx();
    private SFGUID pmg = null;
    public static final String pmh = "normal_idle";
    private boolean pmi = false;
    private final List pmj = ner.rzj();
    private final Map pmk = ner.rzk();
    private final SFAnimationQueue pml = new SFAnimationQueue(SFAnimationQueue.QueueTypes.PRIMARY);
    private final SFAnimationQueue pmm = new SFAnimationQueue(SFAnimationQueue.QueueTypes.PARTIAL);
    private final int pmn = 3;
    private int pmo = 3;
    private boolean pmp = true;
    private boolean pmq = false;
    private float pmr = 0.5f;
    private boolean pms = false;
    private static final double pmt = 12.0;
    private static final double pmu = 4.0;
    private double pmv = 0.0;
    private int[] pmw = nnk.bvbc;
    private final Random pmx = new Random();
    private SFGameTime CurrentTime = new SFGameTime();
    public static float pmy = 0.05f;
    public static float pmz = 0.025f;
    private int pna = 65539;
    private mgk pnb = null;
    private final mgl[] pnc = new mgl[4];
    private final long[] pnd = new long[4];
    private long pne = 0L;
    private final List pnf = ner.rzj();
    private boolean png = true;
    private boolean pnh = true;
    private static boolean pni = true;
    private final Set pnj = ner.rzl();
    private final int pnk = SFGamelogicInfo.sby().arm("r_Kraken");
    private boolean pnl;
    private boolean pnm;
    private static final int pnn = 10;
    private static final int pno = 5;
    private nkk pnp;
    private final Map pnq = ner.rzk();
    private List pnr;
    private List pns;
    protected int pnt = -1;
    protected int pnu = -1;

    public void aaa(cjl cjl2, boolean bl) {
        if (bl) {
            this.pnj.add(cjl2);
        } else {
            this.pnj.remove(cjl2);
        }
    }

    private void acz(int n, int n2) {
        if (this.pnj.isEmpty()) {
            return;
        }
        for (cjl cjl2 : this.pnj) {
            cjl2.abu(n, n2);
        }
    }

    public SFAnimatedMeshObjectClient(SFMeshObjectConstants.MeshTypes meshTypes) {
        super(meshTypes);
        switch (cjd.pnw[this.pld.ordinal()]) {
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: {
                if (!SFDarkfallConfig.sag() && !SFDarkfallConfig.sah()) break;
                this.pmd = new nmr();
            }
        }
        this.plx = new nnd();
    }

    public final ckl gbp() {
        return this.plp;
    }

    public final nmr gbq() {
        return this.pmd;
    }

    public final void gbr() {
        this.pmd = null;
    }

    public static final void amc(boolean bl) {
        plm = bl;
    }

    public static final void amd(boolean bl) {
        pni = bl;
    }

    public void initialize() {
        if (!this.Initialized) {
            if (SFDarkfallConfig.saf() || this.GUID.getNodeID() == 5) {
                this.png = false;
            }
            this.CurrentTime = this.MessageDelegator.fcs();
            if (this.GUID.getNodeID() == 3 && !SFDarkfallConfig.bpli) {
                this.abf = false;
                this.pml.bpr(false);
                this.pmm.bpr(false);
            }
            this.gcp();
            super.initialize();
            assert (this.pma != null) : "StateList is null!";
            if (this.pmq) {
                this.aah(nnk.dzk(196820), true);
            }
            if (this.abf) {
                nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("initialize() : Object [" + this.ObjectDescriptionFilename + "], GUID " + String.valueOf(this.GUID)));
            }
            this.Initialized = true;
            this.gbs();
            SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
            if (sFListItemTree.adz(this.ResourceType, SFResourceConstants.ucs) && this instanceof cjg) {
                this.pnl = true;
            }
            if (this.pmd != null && SFResourceConstants.egh((int)this.ResourceType)) {
                this.gbr();
            }
            if (this.pmd != null) {
                float f;
                if (sFListItemTree.adz(this.ResourceType, SFResourceConstants.ucs)) {
                    this.pmd.bpq(true);
                    f = SFResourceConstants.bst((int)this.ResourceType);
                } else if (sFListItemTree.adz(this.ResourceType, SFResourceConstants.ucj)) {
                    this.pmd.bpq(true);
                    f = SFResourceConstants.bst((int)SFResourceConstants.uew);
                } else {
                    this.pmd.bpq(false);
                    f = SFResourceConstants.bst((int)this.ResourceType);
                }
                this.pmd.aaa(this.MessageDelegator, this.GUID, this.gau(), f);
                this.pmd.aac(this.pma);
                this.pmd.sna();
            }
        }
    }

    public final boolean ano() {
        return false;
    }

    private void gbs() {
        for (asd asd2 : this.plo) {
            eni eni2;
            nnh nnh2 = this.pma.dzd(asd2.glg);
            if (nnh2 == null) continue;
            if (asd2.glj) {
                eni2 = (eni)this.MessageDelegator.aap(7426, this.GUID, this.GUID);
                eni2.afpz = asd2.glg;
                this.receiveMessage((SFMessageBase)eni2);
                continue;
            }
            if (nnh2.sop() != null && nnh2.sop().length != 0) {
                eni2 = (enh)this.MessageDelegator.aap(7425, this.GUID, this.GUID);
                eni2.pou = nnh2.sop()[nnh2.sop().length - 1];
                eni2.glh = 0.0f;
                if (!nnh2.soj()) {
                    this.pmo = eni2.pou;
                }
                this.receiveMessage((SFMessageBase)eni2);
                continue;
            }
            eni2 = (enh)this.MessageDelegator.aap(7425, this.GUID, this.GUID);
            eni2.pou = asd2.glg;
            eni2.glh = asd2.glh;
            this.receiveMessage((SFMessageBase)eni2);
            if (nnh2.soj()) continue;
            this.pmo = eni2.pou;
        }
        this.plo = null;
    }

    public void doTick(SFGameTime sFGameTime) {
        Object object;
        SFAnimationStateManipulator sFAnimationStateManipulator;
        Object object2;
        if (this.pnl && this.cza != null) {
            if (this.cza instanceof cuv) {
                this.pnm = true;
                this.gbt();
            }
            this.pnl = false;
        }
        if (this.pnp != null) {
            assert (this.pnm) : "Is not playerclient!";
            this.abg(sFGameTime);
        }
        if (this.pmd != null) {
            this.pmd.snb();
        }
        if (this.plv) {
            this.gbv();
        }
        if (!pni && this.pmc.snf()) {
            this.pmc.snd();
        }
        super.doTick(sFGameTime);
        assert (this.pma != null) : "Animation StateList can not be null!";
        assert (this.ply != null) : "Animation TransitionList can not be null!";
        this.CurrentTime = sFGameTime;
        this.gca();
        if (!this.plv) {
            this.gbz();
        } else if (this.plc && !this.pmi) {
            if (this.pmg == null) {
                this.gcn();
                this.gcm();
            }
            this.pmi = true;
        }
        if (!this.plc) {
            return;
        }
        if (this.pln.size() > 0) {
            if (this.isScheduledForRemoval()) {
                nhv.aav((int)3, (String)"SFAnimatedMeshObjectClient", (String)"doTick() ignoring delayed property updates, scheduled for removal");
                this.pln.clear();
            } else if (this.plc) {
                object2 = this.pln.iterator();
                while (object2.hasNext()) {
                    this.aaa(((ase)object2.next()).glk);
                }
                this.pln.clear();
            } else {
                nhv.aav((int)3, (String)"SFAnimatedMeshObjectClient", (String)"doTick() holding property updates, not assembled");
            }
        }
        if ((object2 = this.pml.acv(this.CurrentTime)) != null) {
            this.aaa((SFAnimationStateManipulator)object2);
        }
        if ((sFAnimationStateManipulator = this.pmm.acv(this.CurrentTime)) != null) {
            this.aaa(sFAnimationStateManipulator);
        }
        if (this.png) {
            Object object3;
            List list = this.pme.acu(sFGameTime);
            if (!list.isEmpty()) {
                object = list.iterator();
                while (object.hasNext()) {
                    object3 = (nnf)object.next();
                    this.aaa((nnf)object3, this.pme);
                }
            }
            if (!(object = this.pmf.acu(sFGameTime)).isEmpty()) {
                object3 = object.iterator();
                while (object3.hasNext()) {
                    nnf nnf2 = (nnf)object3.next();
                    this.aaa(nnf2, this.pmf);
                }
            }
        }
        if (this.pmv != 0.0) {
            if (this.pmv < sFGameTime.TotalTime) {
                this.gby();
                int n = this.pmx.nextInt(this.pmw.length);
                object = this.aaa(this.pmw[n], 1.0f, null);
                if (this.abf) {
                    nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("doTick() : Wanna start new random idle animation at index = " + n + ", with Animation StatedID = " + ((SFAnimationStateManipulator)object).buhd));
                }
                this.pml.aac((SFAnimationStateManipulator)object);
            }
        } else if (this.pms && this.pmb.booy != null && this.pmb.booy.soi() == 3) {
            this.gby();
            this.pmv += 10.0;
        }
        this.aaa(LocalMonsterGait.animation(this, this.pmb, this.pma, this.pna, this.CurrentTime.TotalTime));
        this.gbu();
    }

    private void gbt() {
        if (!this.pnq.isEmpty()) {
            return;
        }
        int n = nnk.dzh(65566);
        Object object2 = new ArrayList<Integer>();
        object2.add(65973);
        this.pnq.put(n, object2);
        n = nnk.dzh(65539);
        object2 = new ArrayList();
        object2.add(65972);
        this.pnq.put(n, object2);
        n = nnk.dzh(65582);
        object2 = new ArrayList();
        object2.add(65974);
        this.pnq.put(n, object2);
        n = nnk.dzh(65597);
        object2 = new ArrayList();
        object2.add(65975);
        this.pnq.put(n, object2);
        this.pnr = ner.rzj();
        for (Object object2 : this.pnq.keySet()) {
            this.pnr.add(object2);
        }
        this.pns = ner.rzj();
        Set set = ner.rzl();
        for (List list : this.pnq.values()) {
            for (Integer n2 : list) {
                set.add(nnk.dzh(n2));
            }
        }
        this.pns.addAll(set);
    }

    private void gbu() {
        if (this.pnb != null) {
            double d = this.pnb.ghx();
            if (this.abf) {
                nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("doTick() :  Sending TrackBLENDRequest. Pri = " + this.pnb.raw() + ", Global StartTime = " + d));
            }
            if (d < this.CurrentTime.TotalTime) {
                if (this.abf) {
                    nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("doTick() : Event StartTime is before GameTime! StartTime = " + d + ", GameTime TotalTime = " + this.CurrentTime.TotalTime));
                }
                this.pnb.abb(this.CurrentTime.TotalTime + 0.01);
            }
            this.MessageDelegator.aaa((mfr)this.pnb);
            this.pnb = null;
        }
        SortedMap sortedMap = ner.rzr();
        for (int i = 0; i < this.pnd.length; ++i) {
            sortedMap.put(this.pnd[i], i);
        }
        for (Integer n : sortedMap.values()) {
            if (this.pnc[n] == null) continue;
            this.MessageDelegator.aaa((mfr)this.pnc[n]);
            if (this.abf) {
                nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("doTick() :  Sending TrackRequest for Track Nr [" + n + "]"));
            }
            this.pnc[n.intValue()] = null;
        }
    }

    private void gbv() {
        int n;
        int n2;
        if (this.pnf.isEmpty()) {
            return;
        }
        if (this.abf) {
            nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("simplifyMessageQueue() : Checking [" + this.pnf.size() + "] messages."));
        }
        if (this.pnf.size() > 2 && this.abf) {
            nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"simplifyMessageQueue() : omg size!!!");
        }
        int n3 = 0;
        int n4 = 0;
        int n5 = this.pnf.size();
        for (n2 = 0; n2 < n5; ++n2) {
            enf enf2 = (enf)this.pnf.get(n2);
            if (this.abf) {
                nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("simplifyMessageQueue() : Found Message = " + String.valueOf(enf2)));
            }
            if (!(enf2 instanceof enh)) continue;
            enh enh2 = (enh)enf2;
            int n6 = enh2.pou & 0xFFFF;
            nnh nnh2 = this.pma.dzd(n6);
            if (nnh2 == null) {
                this.pnf.set(n2, null);
                continue;
            }
            if (nnh2.soj()) {
                ++n4;
            } else {
                ++n3;
            }
            int n7 = this.pnf.size();
            for (int i = 0; i < n7; ++i) {
                enf enf3 = (enf)this.pnf.get(i);
                if (!(enf3 instanceof eni)) continue;
                eni eni2 = (eni)enf3;
                int n8 = eni2.afpz & 0xFFFF;
                if (n8 != n6) continue;
                if (this.abf) {
                    nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("simplifyMessageQueue() : Canceling out Start/Stop for State = " + n6));
                }
                this.pnf.set(n2, null);
                this.pnf.set(i, null);
            }
        }
        if ((n4 > 1 || n3 > 1) && this.abf) {
            nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("simplifyMessageQueue() : PartialAnims = " + n4 + ", PrimaryAnims = " + n3));
        }
        n2 = 0;
        n5 = 0;
        boolean bl = false;
        for (n = this.pnf.size() - 1; n >= 0; --n) {
            enf enf4 = (enf)this.pnf.get(n);
            int n9 = -1;
            if (enf4 instanceof enh) {
                n9 = ((enh)enf4).pou;
                nnh nnh3 = this.pma.dzd(n9);
                if (nnh3 == null) {
                    nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("simplifyMessageQueue() : State is not mapped: [" + n9 + "]"));
                    this.pnf.set(n, null);
                    continue;
                }
                if (nnh3.soj()) {
                    if (n5 != 0) {
                        if (this.abf) {
                            nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("simplifyMessageQueue() : Removed StartPartialState Message = " + String.valueOf(nnh3)));
                        }
                        this.pnf.set(n, null);
                        continue;
                    }
                    n5 = 1;
                    continue;
                }
                if (n2 != 0) {
                    if ((nnh3.soi() & 0xFFFF) != 299) {
                        this.pnf.set(n, null);
                        if (!this.abf) continue;
                        nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("simplifyMessageQueue() : Removed StartPrimaryState Message = " + String.valueOf(nnh3) + ", i = " + n));
                        continue;
                    }
                    if (!this.abf) continue;
                    nhv.aav((int)0, (String)"SFAnimatedMeshObjectClient", (String)("simplifyMessageQueue() Not removing Jump_end anim.. w00t, i = " + n));
                    continue;
                }
                if ((nnh3.soi() & 0xFFFF) != 299) {
                    n2 = 1;
                    continue;
                }
                if (!this.abf) continue;
                nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("simplifyMessageQueue() : JUMP END FOR THE WIN!!! MONKEYS!!!! State.getStateID() = " + nnh3.soi() + ", SFAnimationStates.jump_end = 590123"));
                continue;
            }
            if (!(enf4 instanceof eni)) continue;
            if (bl) {
                if (this.abf) {
                    nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("simplifyMessageQueue() : Removed StopMessage for " + (((eni)enf4).afpz & 0xFFF)));
                }
                this.pnf.set(n, null);
                continue;
            }
            bl = true;
        }
        int n10 = this.pnf.size();
        for (n = 0; n < n10; ++n) {
            enf enf5 = (enf)this.pnf.get(n);
            if (this.abf) {
                nhv.aav((int)0, (String)"SFAnimatedMeshObjectClient", (String)("simplifyMessageQueue() Handling msg [" + n + "] of [" + n10 + "]"));
            }
            if (enf5 instanceof enh) {
                this.aaa((enh)enf5);
                continue;
            }
            if (!(enf5 instanceof eni)) continue;
            this.aaa((eni)enf5);
        }
        this.pnf.clear();
    }

    public final void ads(SFVector3 sFVector3) {
        if (this.cza == null) {
            nhv.aav((int)5, (String)"SFAnimatedMeshObjectClient", (String)("notifyPhysicsMotionStateUpdated() PhysicalObject is null for meshobject " + String.valueOf(this.GUID)));
            nhv.aav((int)5, (String)"SFAnimatedMeshObjectClient", (String)("notifyPhysicsMotionStateUpdated() " + this.toString()));
            return;
        }
        this.cza.ads(sFVector3);
    }

    public final void aaa(nip nip2) {
        if (this.cza == null) {
            nhv.aav((int)5, (String)"SFAnimatedMeshObjectClient", (String)("notifyPhysicsMovementUpdated() PhysicalObject is null for meshobject " + String.valueOf(this.GUID)));
            nhv.aav((int)5, (String)"SFAnimatedMeshObjectClient", (String)("notifyPhysicsMovementUpdated() " + this.toString()));
            return;
        }
        this.cza.aae(nip2);
    }

    public final void aaa(cod cod2) {
        if (this.cza == null) {
            nhv.aav((int)5, (String)"SFAnimatedMeshObjectClient", (String)("notifyPhysicsStateUpdated() PhysicalObject is null for meshobject " + String.valueOf(this.GUID)));
            nhv.aav((int)5, (String)"SFAnimatedMeshObjectClient", (String)("notifyPhysicsStateUpdated() " + this.toString()));
            return;
        }
        this.cza.aaa(cod2);
    }

    public void bsd(SFGUID sFGUID) {
    }

    public void aao(nip nip2) {
    }

    public final void aal(SFVector3 sFVector3, nir nir2) {
        assert (sFVector3 != null);
        assert (nir2 != null);
        this.Position = sFVector3;
        this.Rotation = nir2;
        if (this.cza != null) {
            this.cza.aap(this.gav(), this.gax());
        }
    }

    public final void gbf() {
        assert (this.GUID != null);
        assert (this.ple == null);
        this.ple = this.GUID;
        switch (cjd.pnw[this.pld.ordinal()]) {
            case 6: {
                this.gbw();
                break;
            }
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 7: 
            case 8: 
            case 9: 
            case 10: {
                this.gbx();
                break;
            }
            default: {
                nhv.aav((int)5, (String)"SFAnimatedMeshObjectClient", (String)("assembleMeshObject() Unhandled meshtype found: " + String.valueOf(this.pld)));
                return;
            }
        }
    }

    public void gbh() {
        this.plc = true;
        switch (cjd.pnw[this.pld.ordinal()]) {
            case 6: 
            case 10: {
                if (!SFDarkfallConfig.bpli) break;
                this.plp = new ckl((ckp)this);
                this.plp.setGUID(this.MessageDelegator.kbu());
                this.plp.amy(true);
                this.MessageDelegator.aaa((SFObject)this.plp);
                this.plp.ges();
                break;
            }
            case 7: {
                this.plp = new ckl((ckp)this);
                this.plp.setGUID(this.MessageDelegator.kbu());
                this.plp.amy(true);
                this.MessageDelegator.aaa((SFObject)this.plp);
                this.plp.ges();
                break;
            }
            default: {
                nhv.aav((int)5, (String)"SFAnimatedMeshObjectClient", (String)("configureMeshObject() Invalid meshtype provided: " + String.valueOf(this.pld)));
                return;
            }
        }
    }

    public void gbi() {
        super.gbi();
        this.unx();
        this.uny();
    }

    private void gbw() {
        assert (this.GUID != null);
        mpd mpd2 = (mpd)this.MessageDelegator.aag(1);
        mpd2.dtz(1);
        if (this.ple == null) {
            mpd2.dua(128);
        } else {
            mpd2.dua(64);
            mpd2.ahm(this.ple);
        }
        mpd2.blu(this.GUID);
        mpd2.bmk(this.FileName);
        mpd2.bnr(true);
        mpd2.bmm("");
        mpd2.bml("");
        mpd2.setPosition(this.Position);
        mpd2.setRotation(this.Rotation);
        mpd2.amu(this.ResourceType);
        if (this.abf) {
            nhv.aav((int)0, (String)"SFAnimatedMeshObjectClient", (String)("assembleResource() Sending ResourceAssembleRequest for object " + String.valueOf(this.GUID) + " EngineGUID=" + String.valueOf(this.ple)));
            nhv.aav((int)0, (String)"SFAnimatedMeshObjectClient", (String)("assembleResource() FileName='" + mpd2.rmn() + "'"));
        }
        this.MessageDelegator.aaa((mpu)mpd2);
    }

    private void gbx() {
        mpd mpd2 = (mpd)this.MessageDelegator.aag(1);
        mpd2.dtz(1);
        mpd2.dua(4);
        mpd2.ahm(this.ple);
        mpd2.blu(this.GUID);
        mpd2.bmk(this.FileName);
        mpd2.bnr(true);
        mpd2.bmm("");
        mpd2.bml("");
        mpd2.setPosition(this.Position);
        mpd2.setRotation(this.Rotation);
        mpd2.amu(this.ResourceType);
        if (this.abf) {
            nhv.aav((int)0, (String)"SFAnimatedMeshObjectClient", (String)("assembleResourceAndFirstTimeMove() Sending ResourceAssembleRequest for object " + String.valueOf(this.GUID) + " EngineGUID=" + String.valueOf(this.ple)));
            nhv.aav((int)0, (String)"SFAnimatedMeshObjectClient", (String)("assembleResourceAndFirstTimeMove() FileName='" + mpd2.rmn() + "'"));
            nhv.aav((int)0, (String)"SFAnimatedMeshObjectClient", (String)("assembleResourceAndFirstTimeMove() Position=" + String.valueOf(this.Position) + " Rotation=" + String.valueOf(this.Rotation)));
        }
        this.MessageDelegator.aaa((mpu)mpd2);
    }

    private void gby() {
        this.pmv = this.MessageDelegator.fcs().TotalTime + this.pmx.nextDouble() * 4.0 + 12.0;
    }

    private void gbz() {
        if (this.plu > 0) {
            --this.plu;
        } else {
            if (SFDarkfallConfig.bpli) {
                this.gco();
                this.amh(true);
            }
            this.gcb();
            this.plv = true;
        }
    }

    private void gca() {
        if (this.pmj.isEmpty()) {
            return;
        }
        Iterator iterator = this.pmj.iterator();
        while (iterator.hasNext()) {
            cje cje2 = (cje)iterator.next();
            if (!(this.CurrentTime.TotalTime > cje2.nbm)) continue;
            iterator.remove();
        }
    }

    private void gcb() {
        int n = 0;
        nnh nnh2 = this.pma.dzd(this.pmo);
        if (nnh2 == null) {
            nnh2 = new nnh();
            nnh2.dyy(3);
            nnh2.setSetName(pmh);
        }
        this.pmb.booy = nnh2;
        this.pmb.bopa = this.CurrentTime.TotalTime;
        nnl nnl2 = null;
        this.plw = new nnm();
        this.plw.cig(5);
        this.plw.cif(4);
        nnl2 = new nnl();
        nnl2.blt(nnh2.getSetName());
        nnl2.cii(2);
        nnl2.avj(true);
        nnl2.cik(0);
        nnl2.agf(0.0);
        nnl2.ari(1.0f);
        nnl2.arj(1.0f);
        this.plw.aaa(nnl2);
        n = 1559;
        this.aaa(nnl2, n);
        nnl2 = new nnl();
        nnl2.cii(1);
        nnl2.avj(true);
        nnl2.cik(2);
        nnl2.agf(0.0);
        nnl2.ari(1.0f);
        nnl2.arj(1.0f);
        nnl2.blt(pmh);
        this.plw.aab(nnl2);
        n = 23;
        this.aaa(nnl2, n);
        if (this.pma == null) {
            this.pma = new nni();
            this.pma.setName("DEFAULT NAME FOR ANIMATION");
            this.pma.avo("DEFAULT FILENAME FOR ANIMATION");
            this.pma.aab(nnh2);
        }
        this.ame(true);
        this.ame(false);
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        int n = sFMessageBase.kor();
        switch (n) {
            case 7430: {
                this.aaa((enj)sFMessageBase);
                break;
            }
            case 7425: {
                if (plm) {
                    int n2 = ((enh)sFMessageBase).pou & 0xFFFF;
                    nhv.aav((int)0, (String)"SFAnimatedMeshObjectClient", (String)("receiveMessage() : Got StartMsg:  [" + this.FileName + "], StateName = " + nnk.dzk(n2) + ", AnimationID=" + n2 + ", Duration  =" + ((enh)sFMessageBase).glh + " GUID = " + String.valueOf(this.GUID)));
                }
                this.pnf.add((enh)sFMessageBase);
                this.acz(((enh)sFMessageBase).pou, n);
                break;
            }
            case 13059: {
                this.aab((gse)sFMessageBase);
                break;
            }
            case 7426: {
                if (plm) {
                    int n3 = ((eni)sFMessageBase).afpz & 0xFFFF;
                    nhv.aav((int)0, (String)"SFAnimatedMeshObjectClient", (String)("receiveMessage() : Got StopAnimMsg:  [" + this.FileName + "] AnimationID=" + n3 + " StateName = " + nnk.dzk(n3) + " GUID = " + String.valueOf(this.GUID)));
                }
                this.pnf.add((eni)sFMessageBase);
                this.acz(((eni)sFMessageBase).afpz, n);
                break;
            }
            case 7427: {
                assert (false) : "SFANIMATION_CONTROL_SETUP_MESSAGE in Invalid!";
                break;
            }
            case 7428: {
                this.aaa((enk)sFMessageBase);
                break;
            }
            case 7429: {
                this.aaa((enl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(enj enj2) {
        if (enj2.afqc < 0) {
            nhv.aav((int)5, (String)"SFAnimatedMeshObjectClient", (String)"handleAnimationSubsetMeshChangeMessage() SubsetID is invalid.");
            return;
        }
        if (enj2.afqe == null) {
            nhv.aav((int)5, (String)"SFAnimatedMeshObjectClient", (String)"handleAnimationSubsetMeshChangeMessage() NewMeshName is null.");
            return;
        }
        if (!this.isReadyToRun()) {
            this.aav((SFMessageBase)enj2);
            return;
        }
        this.aai(enj2.afqc, enj2.afqe);
    }

    private void aai(int n, String string) {
        assert (this.isReadyToRun());
        assert (this.ple != null);
        assert (n >= 0);
        assert (string != null);
        mnn mnn2 = (mnn)this.MessageDelegator.aae(3591);
        mnn2.avf(true);
        mnn2.blu(this.GUID);
        mnn2.ahm(this.ple);
        mnn2.dtq(1);
        mnn2.alc(n);
        mnn2.bma(string);
        mnn2.bnj(true);
        mnn2.avf(true);
        this.MessageDelegator.aaa((mfr)mnn2);
    }

    private void aaa(enl enl2) {
        switch (enl2.kpw()) {
            case 2: {
                this.ply.aab(enl2.kpv());
                break;
            }
            case 4: {
                this.ply.aac(enl2.kpv());
                break;
            }
            case 8: {
                nhv.aav((int)4, (String)"spenefett.gamelogic.framework.object.worldobject.SFAnimatedMeshObjectClient", (String)("handleAnimationTransitionModifyMessage() : Removing all Transitions for Animation " + String.valueOf(this.GUID)));
                this.ply.spx();
                break;
            }
            default: {
                nhv.aav((int)5, (String)"spenefett.gamelogic.framework.object.worldobject.SFAnimatedMeshObjectClient", (String)("handleAnimationTransitionModifyMessage() : Unhandled SFAnimationTransitionModifyMessage type [" + enl2.kpw() + "]"));
            }
        }
    }

    private void aaa(enk enk2) {
        if (enk2.kpo() == 65536) {
            this.gcc();
            return;
        }
        if (enk2.kpo() != 32768) {
            int n;
            nnl nnl2 = null;
            List list = this.plw.spe();
            int n2 = list.size();
            for (n = 0; n < n2 && (nnl2 = (nnl)list.get(n)).kpp() != enk2.kpp(); ++n) {
                nnl2 = null;
            }
            if (nnl2 != null) {
                n = enk2.kpo();
                if ((n & 1) != 0) {
                    nnl2.cii(enk2.kpn());
                }
                if ((n & 0x10) != 0) {
                    nnl2.avj(enk2.kpr());
                }
                if ((n & 8) != 0) {
                    nnl2.agf(enk2.kpu());
                }
                if ((n & 2) != 0) {
                    nnl2.ari(enk2.kps());
                }
                if ((n & 4) != 0) {
                    nnl2.arj(enk2.kpt());
                }
                if ((n & 0x400) != 0) {
                    nnl2.blt(enk2.getSetName());
                }
                nnl2.blt(pmh);
                this.aaa(nnl2, enk2.kpo());
            } else {
                nhv.aav((int)5, (String)"spenefett.gamelogic.framework.object.worldobject.SFAnimatedMeshObjectClient", (String)("handleAnimationTrackMessage() : Found no track with TrackNumber[" + enk2.kpp() + "]"));
            }
        }
    }

    private void gcc() {
        nnl nnl2 = null;
        List list = this.plw.spe();
        for (int i = 0; i < list.size(); ++i) {
            nnl2 = (nnl)list.get(i);
            nnl2.agf(0.0);
            this.aaa(nnl2, 8);
            if (!this.abf) continue;
            nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("Sending SFAnimationTrackRequest. NewTrackPosition = " + nnl2.kpu()));
        }
        this.gcm();
    }

    private void aaa(eni eni2) {
        this.bec(eni2.afpz);
    }

    private void aaa(enh enh2) {
        String string;
        nnh nnh2;
        int n = enh2.pou & 0xFFFF;
        if (this.pms && n == 3) {
            this.gby();
        } else {
            this.pmv = 0.0;
        }
        if (this.abf) {
            nhv.aav((int)0, (String)"SFAnimatedMeshObjectClient", (String)("handleAnimationStartMessage()  [" + this.FileName + "] AnimationID=" + n + " StateName = " + nnk.dzk(n) + ", AnimDuration  =" + enh2.glh + " GUID = " + String.valueOf(this.GUID)));
        }
        if ((nnh2 = this.pma.dzd(n)) == null) {
            String string2 = nnk.dzk(n);
            nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("createAnimationStateController() : State With ID [" + nnk.dzh(n) + "] and name [" + string2 + "] is null for animation [" + this.ObjectDescriptionFilename + "], with supertype = " + n));
            return;
        }
        if (this.aaf(this.pmb.booy) && nnh2.soj() && n != 3) {
            string = (enh)this.MessageDelegator.aap(7425, this.GUID, this.GUID);
            ((enh)string).pou = 3;
            this.aaa((enh)string);
        }
        if (SFDarkfallConfig.sam()) {
            string = " ( " + this.gpx + " ) " + nnk.dzk(enh2.pou);
            cjk cjk2 = new cjk(string, 2.0);
            cjk2.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa((SFObject)cjk2);
        }
        float f = 1.0f;
        float f2 = enh2.glh;
        if (f2 > 0.0f) {
            if (f2 == 1.0f && this.abf) {
                nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"handleAnimationStartMessage() : HEH");
            }
            f = nnh2.sok() / f2;
            if (this.abf) {
                nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleAnimationStartMessage() : New Speed is: " + f + ", Length = " + f2));
            }
        }
        nnh2.dyz(enh2.pou);
        SFAnimationStateManipulator sFAnimationStateManipulator = this.aaa(n, f, nnh2);
        if (sFAnimationStateManipulator == null) {
            String string3 = "Could not create AnimationStateManipulator.";
            nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleAnimationStartMessage2() : " + string3));
            return;
        }
        int[] nArray = nnh2.sop();
        if (nArray != null && nArray.length > 0) {
            SFAnimationStateManipulator sFAnimationStateManipulator2;
            SFAnimationStateManipulator sFAnimationStateManipulator3 = null;
            if (nnh2.isLooping()) {
                if (this.abf) {
                    nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"handleAnimationStartMessage() : Looping chained states *not implemented*. Looping last Animation in chain.");
                }
            } else if (this.aaf(this.pmb.booy)) {
                nnh nnh3 = this.pma.dzd(3);
                if (nnh3 != null && (sFAnimationStateManipulator3 = this.aaa(3, 1.0f, nnh3)) != null) {
                    sFAnimationStateManipulator3.aits = true;
                }
            } else {
                sFAnimationStateManipulator3 = this.aaa(this.pmb.booy.soi(), 1.0f, this.pmb.booy);
                sFAnimationStateManipulator3.aits = true;
            }
            this.pml.aad(sFAnimationStateManipulator);
            this.aaa(sFAnimationStateManipulator);
            this.pml.pkh();
            if (this.abf) {
                nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleAnimationStartMessage() : Found [" + nArray.length + "] states"));
            }
            for (int i = 0; i < nArray.length; ++i) {
                if (this.abf) {
                    nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleAnimationStartMessage() : Adding ChainedState [" + nnk.dzk(nArray[i]) + "]"));
                }
                SFAnimationStateManipulator sFAnimationStateManipulator4 = this.aaa(nArray[i], f, null);
                sFAnimationStateManipulator4.aits = true;
                SFAnimationStateManipulator sFAnimationStateManipulator5 = null;
                sFAnimationStateManipulator5 = sFAnimationStateManipulator4.buhu == SFAnimationStateManipulator.AnimStateTypes.PARTIAL ? this.pmm.aaa(sFAnimationStateManipulator4, this.CurrentTime, this.pmb, this.pma, this.ply) : this.pml.aaa(sFAnimationStateManipulator4, this.CurrentTime, this.pmb, this.pma, this.ply);
                if (sFAnimationStateManipulator5 == null) continue;
                nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleAnimationStartMessage() : Chained State [" + String.valueOf(sFAnimationStateManipulator4) + "] was returned from queue!"));
            }
            if (sFAnimationStateManipulator3 != null && (sFAnimationStateManipulator2 = this.pml.aaa(sFAnimationStateManipulator3, this.MessageDelegator.fcs(), this.pmb, this.pma, this.ply)) != null) {
                nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"handleAnimationStartMessage() : Wtf.. got EndChainedState back!");
                assert (false);
            }
            return;
        }
        if (sFAnimationStateManipulator.buhu != SFAnimationStateManipulator.AnimStateTypes.PARTIAL) {
            this.pml.aad(sFAnimationStateManipulator);
            this.pml.pkh();
        }
        if (!(this.pmb.booy == null || this.pmb.booy.isLooping() || nnh2.soj() || this.pml.snx() >= 4 || this.pmb.booy.sor())) {
            if (this.bef(this.pmb.booy.soi()) || this.aaf(this.pmb.booy)) {
                if (this.abf) {
                    String string4 = nnk.dzk(n);
                    String string5 = nnk.dzk(this.pmb.booy.soi());
                }
                this.aaa(sFAnimationStateManipulator);
            } else {
                String string6;
                if (this.abf) {
                    string6 = nnk.dzk(n);
                    nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleAnimationStartMessage() : Queuing state With ID [" + nnk.dzh(n) + "] and name [" + string6 + "], StateController = " + String.valueOf(sFAnimationStateManipulator)));
                }
                if ((string6 = this.pml.aaa(sFAnimationStateManipulator, this.MessageDelegator.fcs(), this.pmb, this.pma, this.ply)) != null) {
                    if (this.abf) {
                        nhv.aav((int)3, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"handleAnimationStartMessage() : State for Queue was returned! Playing now!");
                    }
                    this.aaa(sFAnimationStateManipulator);
                }
            }
        } else {
            this.aaa(sFAnimationStateManipulator);
        }
    }

    private void aaa(SFAnimationStateManipulator sFAnimationStateManipulator) {
        Object object;
        String string;
        if (this.abf) {
            nhv.aav((int)0, (String)"SFAnimatedMeshObjectClient", (String)("startAnimation() \n----------- *START* animation fiddling for Tick [" + this.CurrentTime.TickCount + "]--------GUID " + String.valueOf(this.GUID) + " --"));
        }
        int n = sFAnimationStateManipulator.buhd;
        if (!this.plv) {
            String string2 = nnk.dzk(n);
            this.pmo = n;
            nhv.aav((int)4, (String)"SFAnimatedMeshObjectClient", (String)("startAnimation() Trying to Set new AnimationState [" + string2 + "] before AnimationObject has been setup!"));
            return;
        }
        nnh nnh2 = this.pma.dzd(n);
        if (nnh2 == null) {
            String string3 = nnk.dzk(n);
            nhv.aav((int)5, (String)"SFAnimatedMeshObjectClient", (String)("startAnimation() State With ID [" + nnk.dzh(n) + "] and name [" + string3 + "] is null for animation [" + this.ObjectDescriptionFilename + "], with supertype = " + n));
            assert (false);
            return;
        }
        if (this.abf) {
            string = sFAnimationStateManipulator.SetName;
            nhv.aav((int)2, (String)"SFAnimatedMeshObjectClient", (String)("startAnimation() : [" + this.FileName + "] Controller ID = " + (sFAnimationStateManipulator.buhd & 0xFFFF) + ", State = " + nnk.dzk(sFAnimationStateManipulator.buhd) + ", Type = " + String.valueOf(sFAnimationStateManipulator.buhu) + "\n StateController SetName  = " + string + " ### \n NewAnimation SetName     = " + nnh2.getSetName() + "\n CurrentStatus SetName    = " + this.pmb.booy.getSetName() + "\n CurrentMainTrack SetNane = " + ((nnl)this.plw.spe().get(0)).ral()));
            object = nnh2.sop();
            if (!(string.equals(nnh2.getSetName()) || object != null && ((int[])object).length != 0 || sFAnimationStateManipulator.buhu == SFAnimationStateManipulator.AnimStateTypes.PARTIAL)) {
                nhv.aav((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"startAnimation() : ### ### ## #*-  Unequal Sets!  -*# ## ### ###");
            }
        }
        if (this.pmb.booy == null) {
            string = "CurrentAnimationState is null! Something is seriously wrong.";
            nhv.aav((int)5, (String)"SFAnimatedMeshObjectClient", (String)("startAnimation() " + string));
            assert (false) : string;
            return;
        }
        if (this.pnm) {
            if (this.bee(n)) {
                this.pnp = new nkk(this.CurrentTime.TotalTime, 10.0, 5.0);
            } else {
                this.pnp = null;
                this.pnu = -1;
                this.pnt = -1;
            }
        }
        if (nnh2.sou()) {
            if (sFAnimationStateManipulator.buhu != SFAnimationStateManipulator.AnimStateTypes.COPY_PRIMARY_DISCARD_PARTIAL) {
                this.pna = sFAnimationStateManipulator.buhd;
                if (this.abf) {
                    nhv.aav((int)3, (String)"SFAnimatedMeshObjectClient", (String)("startAnimation() New Fallback State = " + nnk.dzk(this.pna)));
                }
            } else if (this.abf) {
                nhv.aav((int)3, (String)"SFAnimatedMeshObjectClient", (String)("startAnimation() Keeping Fallback State = " + nnk.dzk(this.pna)));
            }
        }
        if (this.abf) {
            nhv.aav((int)0, (String)"SFAnimatedMeshObjectClient", (String)("startAnimation() CurrentStateID = " + this.pmb.booy.soi() + ", StateController.StateID = " + sFAnimationStateManipulator.buhd));
        }
        if (this.pmb.booy.soi() == (sFAnimationStateManipulator.buhd & 0xFFFF) && this.abf) {
            nhv.aav((int)0, (String)"SFAnimatedMeshObjectClient", (String)("startAnimation() Same ANIM! StateController = " + String.valueOf(sFAnimationStateManipulator)));
            nhv.aav((int)0, (String)"SFAnimatedMeshObjectClient", (String)"startAnimation() ------------------------------------------");
        }
        if (sFAnimationStateManipulator.buhu == SFAnimationStateManipulator.AnimStateTypes.PARTIAL) {
            this.pmm.pkh();
        }
        string = this.aab(sFAnimationStateManipulator);
        if (!(sFAnimationStateManipulator.buhw || sFAnimationStateManipulator.aits && !sFAnimationStateManipulator.buhl)) {
            this.aaa(sFAnimationStateManipulator, (float)string.spt());
        }
        if (sFAnimationStateManipulator.buhu != SFAnimationStateManipulator.AnimStateTypes.COPY_PRIMARY_DISCARD_PARTIAL && !this.pmj.isEmpty()) {
            this.gcd();
        }
        if (!this.pmj.isEmpty()) {
            this.pmj.clear();
        }
        if (sFAnimationStateManipulator.buhu != SFAnimationStateManipulator.AnimStateTypes.COPY_PRIMARY_DISCARD_PARTIAL) {
            String string4;
            object = null;
            object = nnh2.soj() ? (Object)this.pmf : (Object)this.pme;
            if (sFAnimationStateManipulator.buhu == SFAnimationStateManipulator.AnimStateTypes.NEW_PRIMARY_DISCARD_PARTIAL) {
                this.aaa(this.pmf);
            }
            this.aaa((nmx)object);
            List list = nnh2.sos();
            if (this.png && list != null && !list.isEmpty() && sFAnimationStateManipulator.Speed != 0.0f) {
                object.snl();
                for (DecimalFormat decimalFormat : list) {
                    SFGameTime sFGameTime = this.MessageDelegator.fcs();
                    if (this.abf) {
                        nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("startAnimation() : Playing Effect for [" + this.FileName + "], @time [" + sFGameTime.TotalTime + "], ID =" + String.valueOf(decimalFormat)));
                    }
                    string4 = new nnf((nnf)decimalFormat);
                    string4.setStartTime((float)(sFGameTime.TotalTime + (double)string4.getStartTime()));
                    object.aaa((nnf)string4);
                }
            }
            if (SFDarkfallConfig.bpli && !sFAnimationStateManipulator.buhl) {
                DecimalFormat decimalFormat;
                String string5 = this.beb(sFAnimationStateManipulator.buhd);
                decimalFormat = new DecimalFormat("##");
                decimalFormat.setMinimumIntegerDigits(2);
                int n2 = 1;
                string4 = decimalFormat.format(n2);
                String string6 = (String)string5 + string4;
                if (SFSpecialEffectConstants.arl((String)string6)) {
                    nhv.aav((int)0, (String)"SFAnimatedMeshObjectClient", (String)("startAnimation() AudioEffect Exists for state =" + nnk.dzk(sFAnimationStateManipulator.buhd) + ", Stop@Pos = " + sFAnimationStateManipulator.buhl));
                    nnf nnf2 = new nnf();
                    nnf2.dyx(SFSpecialEffectConstants.ago((String)string6));
                    this.aaa(nnf2, (nmx)object);
                }
            }
        } else {
            this.aaa(this.pmf);
        }
        this.aaa((nnn)string, sFAnimationStateManipulator);
        if (this.abf) {
            nhv.aav((int)0, (String)".", (String)("\n----------- *END* animation fiddling for Tick [" + this.CurrentTime.TickCount + "]-------------------------------------------------------------------------"));
        }
    }

    private String beb(int n) {
        String string = this.gar().toLowerCase();
        int n2 = string.lastIndexOf(".");
        string = string.substring(0, n2);
        String string2 = nnk.dzk(n);
        String string3 = "se_animaudio:" + string + ":" + string2 + ":";
        return string3;
    }

    private void aaa(SFAnimationStateManipulator sFAnimationStateManipulator, float f) {
        int n;
        SFAnimationStateManipulator sFAnimationStateManipulator2 = null;
        boolean bl = true;
        double d = 0.0;
        if (sFAnimationStateManipulator.Speed != 0.0f) {
            d = sFAnimationStateManipulator.Length - f * 2.0f;
        }
        if (d < 0.0) {
            d = 0.0;
        }
        if (this.abf) {
            nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("stopNonLoopingAnimation() : Length = " + d + ". Orig Length = " + sFAnimationStateManipulator.Length + ", TransDur = " + f));
        }
        if (sFAnimationStateManipulator.buhl) {
            sFAnimationStateManipulator2 = this.aaa(sFAnimationStateManipulator.buhd, 1.0f, null);
            sFAnimationStateManipulator2.buhu = sFAnimationStateManipulator.buhu == SFAnimationStateManipulator.AnimStateTypes.PARTIAL ? SFAnimationStateManipulator.AnimStateTypes.PARTIAL : SFAnimationStateManipulator.AnimStateTypes.PRIMARY;
            if (this.abf) {
                nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"stopNonLoopingAnimation() : Calculating Stop position and stopcontroller delay!");
            }
            sFAnimationStateManipulator2.Speed = 0.0f;
            d = sFAnimationStateManipulator.buhx / sFAnimationStateManipulator.blvq;
            sFAnimationStateManipulator2.buhd = sFAnimationStateManipulator.buhd;
            sFAnimationStateManipulator2.buhw = true;
            bl = false;
            sFAnimationStateManipulator.buhl = false;
        } else if (sFAnimationStateManipulator.buhu == SFAnimationStateManipulator.AnimStateTypes.PRIMARY || sFAnimationStateManipulator.buhu == SFAnimationStateManipulator.AnimStateTypes.NEW_PRIMARY_DISCARD_PARTIAL) {
            n = this.pna;
            bl = false;
            if (this.abf) {
                nhv.aav((int)1, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("stopNonLoopingAnimation() : CurrentState (" + nnk.dzk(this.pmb.booy.soi()) + ") is not looping, so setting FallBackstate = " + nnk.dzk(this.pna)));
            }
            if ((sFAnimationStateManipulator2 = this.aaa(n, 1.0f, null)) != null) {
                sFAnimationStateManipulator2.buhu = SFAnimationStateManipulator.AnimStateTypes.PRIMARY;
            }
        } else if (sFAnimationStateManipulator.buhu == SFAnimationStateManipulator.AnimStateTypes.PARTIAL && (sFAnimationStateManipulator2 = this.aaa(this.pmb.booy.soi(), 1.0f, null)) != null) {
            sFAnimationStateManipulator2.buhu = SFAnimationStateManipulator.AnimStateTypes.COPY_PRIMARY_DISCARD_PARTIAL;
            sFAnimationStateManipulator2.buhd = this.pna;
            if (this.abf) {
                nhv.aav((int)0, (String)"SFAnimatedMeshObjectClient", (String)("stopNonLoopingAnimation() Stopping Partial. StateID form fallbackstate. = " + sFAnimationStateManipulator2.buhd));
            }
        }
        if (sFAnimationStateManipulator2 == null) {
            if (sFAnimationStateManipulator.buhu != SFAnimationStateManipulator.AnimStateTypes.COPY_PRIMARY_DISCARD_PARTIAL) assert (false) : "StateController is null and WRONG Type. WTF";
            n = this.pmb.booy.soi();
            if (!this.pmb.booy.isLooping()) {
                if (this.abf) {
                    nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"stopNonLoopingAnimation() : ******   *******   *****");
                    nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"stopNonLoopingAnimation() : *******   *******   ****");
                    nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"stopNonLoopingAnimation() :  *******   *******   ***");
                    nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"stopNonLoopingAnimation() :   *******   *******   **");
                    nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"stopNonLoopingAnimation() :    *******   *******   *");
                    nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"stopNonLoopingAnimation() : *   *******   *******   ");
                    nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"stopNonLoopingAnimation() : **   *******   *******  ");
                    nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"stopNonLoopingAnimation() : ***   *******   ******* ");
                    nhv.aav((int)1, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("stopNonLoopingAnimation() : CurrentState (" + nnk.dzk(this.pmb.booy.soi()) + ") is not looping, so setting FallBackstate = " + nnk.dzk(this.pna)));
                }
                n = this.pna;
            }
            sFAnimationStateManipulator2 = this.aaa(n, 1.0f, null);
            sFAnimationStateManipulator2.buhu = SFAnimationStateManipulator.AnimStateTypes.PRIMARY;
        }
        sFAnimationStateManipulator2.buhv = this.CurrentTime.TotalTime + d;
        sFAnimationStateManipulator2.aits = true;
        if (bl) {
            sFAnimationStateManipulator2.buhl = false;
        }
        String string = nnk.dzk(sFAnimationStateManipulator2.buhd);
        if (this.abf) {
            nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("stopNonLoopingAnimation() : StopControll for What! -> AnimState = " + string + ", MeshObject = " + this.gpx + "."));
        }
        if (sFAnimationStateManipulator.buhu == SFAnimationStateManipulator.AnimStateTypes.PARTIAL) {
            if (this.abf) {
                nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("stopNonLoopingAnimation() : Adding STOP State to Partial Queue: " + String.valueOf(sFAnimationStateManipulator2)));
            }
            this.pmm.pkh();
            this.pmm.aac(sFAnimationStateManipulator2);
        } else {
            if (this.abf) {
                nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("stopNonLoopingAnimation() : Adding STOP State to Primary Queue: " + String.valueOf(sFAnimationStateManipulator2)));
            }
            this.pml.aac(sFAnimationStateManipulator2);
        }
        if (this.abf) {
            nhv.aav((int)0, (String)"SFAnimatedMeshObjectClient", (String)("stopNonLoopingAnimation() NON-looping State, so sent STOP message with StateID [" + nnk.dzk(sFAnimationStateManipulator2.buhd) + "] from currentstate. CurrentTime = " + this.CurrentTime.TotalTime + ", AnimLength = " + sFAnimationStateManipulator.Length + ", Type = " + String.valueOf(sFAnimationStateManipulator2.buhu)));
        }
    }

    private nnn aab(SFAnimationStateManipulator sFAnimationStateManipulator) {
        if (this.abf) {
            nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"getAnimationTransition() : Getting DEFAULT Transition!");
        }
        nnn nnn2 = nnn.spk();
        float f = sFAnimationStateManipulator.Speed;
        if (f == 0.0f) {
            if (this.abf) {
                nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"getAnimationTransition() : OMG -> AnimationDuration was 0");
            }
            f = 1.0f;
        }
        float f2 = pmz;
        if (sFAnimationStateManipulator.buhu == SFAnimationStateManipulator.AnimStateTypes.PRIMARY && this.pmb.booy != null && !this.pmb.booy.soj()) {
            f2 = pmy;
        }
        if (this.pnk == this.ResourceType) {
            f2 = 0.2f;
        }
        float f3 = sFAnimationStateManipulator.Length;
        float f4 = sFAnimationStateManipulator.Length * f2;
        float f5 = f3 - f4;
        if (f4 > 1.0f) {
            if (this.abf) {
                nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("getAnimationTransition() : TransitionDuration Too Large ( " + f4 + " ). Correcting!"));
            }
            f4 = sFAnimationStateManipulator.Length / 5.0f;
        }
        if (f4 < 0.05f) {
            if (this.abf) {
                nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("getAnimationTransition() : TransitionDuration Too Small ( " + f4 + " ). Correcting!"));
            }
            f4 = 0.05f;
        }
        nnn2.ajj((double)f4);
        if (this.abf) {
            nhv.aav((int)0, (String)"SFAnimatedMeshObjectClient", (String)("getAnimationTransition() AnimDur= " + f3 + ", AnimDur-Trans=" + f5 + " , TransitionDur = " + f4));
        }
        return nnn2;
    }

    private SFAnimationStateManipulator aaa(int n, float f, nnh nnh2) {
        int n2 = n & 0xFFFF;
        if (nnh2 == null && (nnh2 = this.pma.dzd(n2)) == null) {
            String string = nnk.dzk(n2);
            nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("createAnimationStateController() : State With ID [" + nnk.dzh(n2) + "] and name [" + string + "] is null for animation [" + this.ObjectDescriptionFilename + "], with supertype = " + n));
            return null;
        }
        SFAnimationStateManipulator sFAnimationStateManipulator = new SFAnimationStateManipulator();
        if (nnh2.soj()) {
            sFAnimationStateManipulator.buhu = SFAnimationStateManipulator.AnimStateTypes.PARTIAL;
        } else if (nnh2.som()) {
            sFAnimationStateManipulator.buhu = SFAnimationStateManipulator.AnimStateTypes.NEW_PRIMARY_DISCARD_PARTIAL;
            if (this.abf) {
                nhv.aav((int)0, (String)"SFAnimatedMeshObjectClient", (String)"createAnimationStateController() REMOVE PARTIAL! %%%%%%%%% \u00ef\u00bf\u00bd\u00ef\u00bf\u00bd\u00ef\u00bf\u00bd\u00ef\u00bf\u00bd\u00ef\u00bf\u00bd\u00ef\u00bf\u00bd\u00ef\u00bf\u00bd ######## !!!!!! \\\\\\\\ # ********");
            }
        } else {
            sFAnimationStateManipulator.buhu = SFAnimationStateManipulator.AnimStateTypes.PRIMARY;
        }
        sFAnimationStateManipulator.aits = nnh2.isLooping();
        sFAnimationStateManipulator.Speed = f * nnh2.kps();
        sFAnimationStateManipulator.buhd = n2;
        sFAnimationStateManipulator.SetName = this.aaa(nnh2);
        sFAnimationStateManipulator.buhi = nnh2.soo();
        sFAnimationStateManipulator.buhx = nnh2.sok() * nnh2.soq();
        sFAnimationStateManipulator.buhl = nnh2.sor();
        sFAnimationStateManipulator.Length = sFAnimationStateManipulator.Speed == 0.0f ? 0.0f : nnh2.sok() / sFAnimationStateManipulator.Speed;
        sFAnimationStateManipulator.blvq = f;
        if (this.abf) {
            nhv.aav((int)0, (String)"SFAnimatedMeshObjectClient", (String)("createAnimationStateController() Created StateController: " + String.valueOf(sFAnimationStateManipulator)));
        }
        return sFAnimationStateManipulator;
    }

    private void aaa(nnn nnn2, SFAnimationStateManipulator sFAnimationStateManipulator) {
        List list = this.plw.spe();
        List list2 = this.plw.spf();
        assert (nnn2 != null) : "Null transition!";
        assert (sFAnimationStateManipulator != null) : "StateController is null.";
        assert (sFAnimationStateManipulator.buhu != null) : "StateController.AnimStateType is null.";
        assert (list2.size() == 2) : "TheCurrentNonActiveTracks is not  2. NOT SUPPORTED!";
        assert (list.size() == 2) : "TheCurrentActiveTracks is not 2. NOT SUPPORTED!";
        nnl nnl2 = (nnl)list2.get(0);
        nnl nnl3 = (nnl)list2.get(1);
        nnl nnl4 = (nnl)list.get(0);
        nnl nnl5 = (nnl)list.get(1);
        float f = 0.0f;
        if (sFAnimationStateManipulator.buhl) {
            f = sFAnimationStateManipulator.buhx;
        }
        int n = 1554;
        boolean bl = nnk.dzl(sFAnimationStateManipulator.buhd);
        this.amf(bl);
        switch (cjd.pnx[sFAnimationStateManipulator.buhu.ordinal()]) {
            case 1: 
            case 2: {
                if (this.abf) {
                    nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("changeActiveAnimation() : MainTrack, copy OLD Primary. StateControllerType = " + String.valueOf(sFAnimationStateManipulator.buhu)));
                }
                nnh nnh2 = this.pmb.booy;
                if (!nnl4.ral().equals(nnh2.getSetName())) {
                    nhv.aav((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("changeActiveAnimation() : Prmary Track and State sets are not the same! TrackSet = " + nnl4.ral() + ", StateSet = " + nnh2.getSetName()));
                }
                nnl2.blt(nnh2.getSetName());
                nnl2.ari(nnl4.kps());
                nnl2.dza(nnl4.soo());
                nnl2.dzm(nnl4.kpp());
                if (this.pnh) {
                    n |= 0x100;
                }
                this.aaa(nnl2, n);
                break;
            }
            case 3: 
            case 4: {
                if (this.abf) {
                    nhv.aav((int)0, (String)"SFAnimatedMeshObjectClient", (String)("changeActiveAnimation() Setting new Primary Animation = " + sFAnimationStateManipulator.SetName));
                }
                nnl2.agf((double)f);
                nnl2.blt(sFAnimationStateManipulator.SetName);
                nnl2.ari(sFAnimationStateManipulator.Speed);
                if (nnl2.ral().equals(this.pmb.booy.getSetName()) && !sFAnimationStateManipulator.buhl && sFAnimationStateManipulator.aits) {
                    if (this.abf) {
                        nhv.aav((int)0, (String)"SFAnimatedMeshObjectClient", (String)"changeActiveAnimation() Same anim.. relative Track!");
                    }
                    if (this.pnh) {
                        n |= 0x100;
                    }
                } else {
                    n |= 8;
                }
                this.aaa(nnl2, n);
                this.pmb.booy = this.pma.dzd(sFAnimationStateManipulator.buhd);
                this.pmb.bopa = this.CurrentTime.TotalTime;
                this.pmb.blvq = sFAnimationStateManipulator.blvq;
                break;
            }
            default: {
                assert (false) : "Case not covered!";
                break;
            }
        }
        this.amt(nnl2.ral());
        n = 1558;
        switch (cjd.pnx[sFAnimationStateManipulator.buhu.ordinal()]) {
            case 2: 
            case 4: {
                nnl3.avj(false);
                if (this.abf) {
                    nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("changeActiveAnimation() : DISABLING Track [" + nnl3.kpp() + "] @ " + String.valueOf(this.CurrentTime)));
                }
                this.aaa(nnl3, 16);
                this.aaa(nnn2, sFAnimationStateManipulator.buhv);
                return;
            }
            case 3: {
                if (!nnl5.kpr()) {
                    nnl3.avj(false);
                    if (this.abf) {
                        nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("changeActiveAnimation() : DISABLING(2) Track [" + nnl3.kpp() + "] @ " + String.valueOf(this.CurrentTime)));
                    }
                    this.aaa(nnl3, 16);
                    this.aaa(nnn2, sFAnimationStateManipulator.buhv);
                    return;
                }
                if (this.abf) {
                    nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"changeActiveAnimation() : Copy old Partial track values.");
                }
                nnl3.dzm(nnl5.kpp());
                nnl3.blt(nnl5.ral());
                nnl3.dza(nnl5.soo());
                nnl3.ari(nnl5.kps());
                nnl3.avj(true);
                if (this.pnh) {
                    n |= 0x100;
                }
                this.aaa(nnl3, n);
                if (!this.abf) break;
                nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("changeActiveAnimation() : <>Keeping ExtraTrack Nr with SetName = " + nnl3.ral()));
                break;
            }
            case 1: {
                if (this.abf) {
                    nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("changeActiveAnimation() : Setting new Partial AnimationSet = " + sFAnimationStateManipulator.SetName));
                }
                n |= 8;
                nnl3.agf(0.0);
                nnl3.blt(sFAnimationStateManipulator.SetName);
                nnl3.ari(sFAnimationStateManipulator.Speed);
                nnl3.dza(sFAnimationStateManipulator.buhi);
                nnl3.avj(true);
                if (this.abf) {
                    nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"changeActiveAnimation() : PartialTrack: Pure Partial");
                }
                this.aaa(nnl3, n);
                this.pmb.booz = this.pma.dzd(sFAnimationStateManipulator.buhd);
                this.pmb.bopb = this.CurrentTime.TotalTime;
                this.pmb.blvq = sFAnimationStateManipulator.blvq;
                break;
            }
            default: {
                assert (false) : "Case not covered!";
                break;
            }
        }
        nnl5.avj(false);
        this.aaa(nnn2, sFAnimationStateManipulator.buhv);
    }

    private void aaa(nnn nnn2, double d) {
        if (nnn2 != null) {
            double d2 = nnn2.spt();
            if (this.plw.spg()) {
                this.plw.ayq(0.0f);
                this.plw.bpx(false);
            } else {
                this.plw.ayq(1.0f);
                this.plw.bpx(true);
            }
            if (this.abf) {
                nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("doTrackPriorityBlend() : HightPri is active [" + this.plw.spg() + "], NewGLobalWeighting is [" + this.plw.spi() + "] + AbsDelayTime = " + d));
            }
            double d3 = 0.0;
            if (d != 0.0 && (d3 = d - this.CurrentTime.TotalTime - d2) < 0.0) {
                d3 = 0.0;
            }
            this.aaa(nnn2, this.plw.spi(), d3);
        } else assert (false) : "no transition!";
    }

    private String aaa(nnh nnh2) {
        String string = nnh2.getSetName();
        if (!this.pmp) {
            return string;
        }
        List list = nnh2.son();
        if (list == null || list.isEmpty()) {
            return string;
        }
        int n = (int)(this.pmx.nextFloat() * (float)(list.size() + 1));
        if (n < list.size()) {
            string = (String)list.get(n);
        }
        if (this.abf) {
            nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("getRandomAlternativeSet() : RanIndex = " + n));
        }
        return string;
    }

    private void gcd() {
        mgk mgk2 = (mgk)this.MessageDelegator.aae(3078);
        mgk2.avf(true);
        mgk2.blu(this.GUID);
        mgk2.ahm(this.GUID);
        mgk2.dom(mgk.bkhj);
        mgk2.abb(this.CurrentTime.TotalTime);
        this.MessageDelegator.aaa((mfr)mgk2);
        if (this.abf) {
            nhv.aav((int)0, (String)"SFAnimatedMeshObjectClient.removeActiveEvents()", (String)("Removing Active Event. List has size = " + this.pmj.size() + ", ReqGUID = " + String.valueOf(mgk2.getGUID()) + "\n\n"));
        }
    }

    private void ame(boolean bl) {
        nnl nnl2 = new nnl();
        nnl2.avj(false);
        nnl2.agf(0.0);
        nnl2.ari(1.0f);
        nnl2.arj(1.0f);
        nnl2.blt(pmh);
        int n = 0;
        n = bl ? 1 : 2;
        if (((nnl)this.plw.spf().get(0)).kpn() == n) {
            nnl2.cii(2);
            nnl2.cik(1);
            this.plw.aaa(nnl2);
        } else {
            nnl2.cii(1);
            nnl2.cik(3);
            this.plw.aab(nnl2);
        }
        if (this.abf) {
            nhv.aav((int)0, (String)"SFAnimatedMeshObjectClient", (String)("addExtraTrack() ### Adding Extra Track. New CurrentNonActiveTracks size= " + this.plw.spf().size() + ", TrackNr =" + nnl2.kpp() + ", Pri=" + nnl2.kpn()));
        }
        int n2 = 16;
        this.aaa(nnl2, n2);
        n2 = 3;
        this.aaa(nnl2, n2);
    }

    private void bec(int n) {
        if (this.abf) {
            nhv.aav((int)3, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("stopSecondaryAnimation() : Stoping Animation ID = " + (n & 0xFFFF)));
        }
        nnh nnh2 = this.pmb.booy;
        nnh nnh3 = this.pmb.booz;
        if (nnh3 != null && (nnh3.soi() & 0xFFFF) == (n & 0xFFFF)) {
            SFAnimationStateManipulator sFAnimationStateManipulator = this.pml.acv(this.CurrentTime);
            if (sFAnimationStateManipulator != null) {
                if (this.abf) {
                    nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("stopSecondaryAnimation() : Found pending Animation to use as StopAnim: " + String.valueOf(sFAnimationStateManipulator)));
                }
                sFAnimationStateManipulator.buhu = SFAnimationStateManipulator.AnimStateTypes.NEW_PRIMARY_DISCARD_PARTIAL;
                sFAnimationStateManipulator.buhv = this.CurrentTime.TotalTime;
                this.pml.aac(sFAnimationStateManipulator);
                return;
            }
            this.pmm.pkh();
            if (this.abf) {
                nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("stopSecondaryAnimation() : Stopping PartialState = " + n));
            }
            SFAnimationStateManipulator sFAnimationStateManipulator2 = this.aaa(this.pmb.booy.soi(), 1.0f, null);
            sFAnimationStateManipulator2.buhv = this.CurrentTime.TotalTime;
            sFAnimationStateManipulator2.buhu = SFAnimationStateManipulator.AnimStateTypes.COPY_PRIMARY_DISCARD_PARTIAL;
            this.pml.aac(sFAnimationStateManipulator2);
        } else if ((nnh2.soi() & 0xFFFF) == (n & 0xFFFF)) {
            if (this.abf) {
                nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("stopSecondaryAnimation() : Stopping Primary state (" + (n & 0xFFFF) + ") and going to FallbackState = " + (this.pna & 0xFFFF)));
            }
            SFAnimationStateManipulator sFAnimationStateManipulator = this.aaa(this.pna, 1.0f, null);
            sFAnimationStateManipulator.buhv = this.CurrentTime.TotalTime;
            sFAnimationStateManipulator.buhu = SFAnimationStateManipulator.AnimStateTypes.PRIMARY;
            this.pml.aad(sFAnimationStateManipulator);
            this.pml.pkh();
            this.pmm.pkh();
            this.pml.aac(sFAnimationStateManipulator);
        } else {
            nhv.aav((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("stopSecondaryAnimation() : AnimationID = " + n + ", Could not be stopped. Is neither current Primary or Partial state."));
        }
    }

    public void receiveResponse(SFResponseBase sFResponseBase) {
        int n = sFResponseBase.roa();
        switch (n) {
            case 5121: {
                this.aaa((mrh)sFResponseBase);
                break;
            }
            case 5122: {
                this.aaa((mre)sFResponseBase);
                break;
            }
            case 5123: {
                this.aaa((mri)sFResponseBase);
                break;
            }
            case 5124: {
                this.aaa((mrg)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void aaa(mri mri2) {
        double d;
        mgk mgk2 = (mgk)this.pmk.remove(mri2.qvs());
        if (mgk2 != null && this.CurrentTime.TotalTime < (d = mgk2.ghx() + mgk2.getDuration())) {
            cje cje2 = new cje(this, mri2.rar(), d, mgk2.ghx());
            this.pmj.add(cje2);
        }
        if (mri2.kph() != 0) {
            String string = "EventResponse ERROR Result! Result = " + mri2.kph();
            nhv.aav((int)5, (String)"SFAnimatedMeshObjectClient.handleAnimationTrackEventResponse()", (String)string);
            assert (false) : string;
        }
    }

    private void aaa(mrh mrh2) {
        double[] dArray = mrh2.roe();
        int[] nArray = mrh2.rog();
        String[] stringArray = mrh2.rof();
        nnb nnb2 = null;
        for (int i = 0; i < mrh2.rod(); ++i) {
            nnb2 = new nnb();
            nnb2.dyu(i);
            nnb2.blt(stringArray[i]);
            nnb2.setDuration(dArray[i]);
            nnb2.dyv(nArray[i]);
            this.plx.aaa(nnb2);
        }
        List list = this.pmc.sng();
        for (nmu nmu2 : list) {
            if (this.plx.btq(nmu2.ral()) == null) assert (false) : "Animation Set: " + nmu2.ral() + " does not exist!";
        }
        if (this.abf) {
            nhv.aav((int)0, (String)"spenefett.gamelogic.framework.object.worldobject.SFAnimatedMeshObjectClient", (String)("handleAnimationSetInfoResponse() :  %%%%%%% %%%%% %%%% Got SetInfoRespose. NrOfSets=" + mrh2.rod()));
        }
        if (SFDarkfallConfig.bpli) {
            for (int i = 0; i < stringArray.length; ++i) {
                this.ams(stringArray[i]);
            }
        }
    }

    private void aaa(mre mre2) {
        String[] stringArray = mre2.gcg();
        if (stringArray != null) {
            if (this.pls == null) {
                this.pls = stringArray;
            } else {
                int n;
                for (int i = 0; i < stringArray.length; ++i) {
                }
                String[] stringArray2 = new String[stringArray.length + this.pls.length];
                for (n = 0; n < this.pls.length; ++n) {
                    stringArray2[n] = this.pls[n];
                }
                for (n = 0; n < stringArray.length; ++n) {
                    stringArray2[this.pls.length + n] = stringArray[n];
                }
                this.pls = stringArray2;
            }
        }
    }

    private void aaa(mrg mrg2) {
        String[] stringArray;
        if (this.abf) {
            nhv.aav((int)0, (String)"SFAnimatedMeshObjectClient", (String)("handleAnimationFramInfoResponse() TickNr[" + this.CurrentTime.TickCount + "], Got SFAnimationFrameInfoResponse.SFResult [" + mrg2.kph() + ", NrOfFrames=" + mrg2.rob().length));
        }
        if ((stringArray = mrg2.rob()) != null) {
            if (this.plt == null) {
                this.plt = ner.rzk();
            }
            this.plt.put(mrg2.roc(), mrg2.rob());
            if (this.abf) {
                nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleAnimationSetFrameInfoResponse() : Got Response for Set: " + mrg2.roc()));
                for (int i = 0; i < stringArray.length; ++i) {
                    System.out.print("FrameName: " + stringArray[i] + ", ");
                }
                System.out.println();
            }
        }
    }

    public int gce() {
        return 4;
    }

    public int gcf() {
        return 5;
    }

    public String[] gcg() {
        return this.pls;
    }

    public List gch() {
        return this.ply.spy();
    }

    public nno gci() {
        return this.ply;
    }

    public void aaa(nno nno2) {
        this.ply = nno2;
    }

    public nni gcj() {
        return this.pma;
    }

    public void aaa(nni nni2) {
        this.pma = nni2;
    }

    public nnm gck() {
        return this.plw;
    }

    public nnd gcl() {
        return this.plx;
    }

    public void aaa(asq asq2) {
        switch (asq2.dhv) {
            case 5: {
                this.amq(((asu)asq2).Value);
                break;
            }
            case 6: {
                if (this.isScheduledForRemoval()) {
                    nhv.aav((int)3, (String)"SFAnimatedMeshObjectClient", (String)"handlePropertyUpdate() not dispatching update, scheduled for removal");
                    break;
                }
                this.pln.add((ase)asq2);
                break;
            }
            default: {
                super.aaa(asq2);
            }
        }
    }

    protected final void aaa(asd[] asdArray) {
        enh enh2 = null;
        for (asd asd2 : asdArray) {
            if (this.abf) {
                nhv.aav((int)0, (String)"SFAnimatedMeshObjectClient", (String)("handleAnimationData() AnimationState updated for " + String.valueOf(this.GUID)));
                nhv.aav((int)0, (String)"SFAnimatedMeshObjectClient", (String)("handleAnimationData() " + String.valueOf(asd2)));
            }
            if (this.Initialized) {
                if (asd2.glj) {
                    if (this.abf) {
                        nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleAnimationData() : Is StopMsg for State = " + (asd2.glg & 0xFFFF) + ", StateName = " + nnk.dzk(asd2.glg)));
                    }
                    eni eni2 = (eni)this.MessageDelegator.aap(7426, this.GUID, this.GUID);
                    eni2.afpz = asd2.glg;
                    this.receiveMessage((SFMessageBase)eni2);
                    continue;
                }
                enh2 = (enh)this.MessageDelegator.aap(7425, this.GUID, this.GUID);
                enh2.pou = asd2.glg;
                enh2.glh = asd2.glh;
                this.receiveMessage((SFMessageBase)enh2);
                continue;
            }
            this.plo.add(asd2);
        }
    }

    public void cleanUp() {
        this.aaa(this.pme);
        this.aaa(this.pmf);
        if (this.pmg != null) {
            mgj mgj2 = (mgj)this.MessageDelegator.aae(3073);
            mgj2.avf(true);
            mgj2.dok(128);
            mgj2.bmc(this.pmg);
            mgj2.ahm(this.GUID);
            mgj2.blu(this.GUID);
            mgj2.agl(this.CurrentTime.TotalTime);
            mgj2.setActive(false);
            this.MessageDelegator.aaa((mfr)mgj2);
            this.pmg = null;
        } else {
            nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"Could not remove AutoTimer. GlobalTimerGUID is null!");
        }
        if (this.pmc != null) {
            this.pmc.cleanUp();
            this.pmc = null;
        }
        if (this.plp != null) {
            this.MessageDelegator.aoi(this.plp.getGUID());
        }
        if (this.pmd != null) {
            this.pmd.clear();
        }
        this.pnj.clear();
        super.cleanUp();
    }

    private void aaa(nnn nnn2, float f, double d) {
        if (SFDarkfallConfig.saf()) {
            return;
        }
        if (d != 0.0 && this.abf) {
            nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"sendTrackBlendRequest() : ");
        }
        if (nnn2 != null) {
            double d2 = this.CurrentTime.TotalTime + nnn2.sps() + d;
            if (this.abf) {
                nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("sendTrackBlendRequest() : Animation StartTime = " + d2 + ", TransDelay = " + nnn2.sps() + ", ExtraDelay = " + d));
            }
            mgk mgk2 = (mgk)this.MessageDelegator.aae(3078);
            mgk2.avf(true);
            mgk2.dom(mgk.bkhl);
            mgk2.dol(nnn2.spu());
            mgk2.setDuration(nnn2.spt());
            mgk2.abb(this.CurrentTime.TotalTime + nnn2.sps() + d);
            mgk2.aih(nnn2.spp());
            mgk2.doo(0);
            mgk2.ahm(this.GUID);
            mgk2.blu(this.GUID);
            mgk2.avz(f);
            this.pnb = mgk2;
            if (this.abf) {
                nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("sendTrackBlendRequest() : Sendt new TrackEventRequest.ReqType [" + mgk2.raq() + "], TransType [" + mgk2.rap() + "], Duration [" + mgk2.getDuration() + "], CurrentTime [" + this.CurrentTime.TotalTime + "], GlobalStartTime [" + mgk2.ghx() + "], LocalTime [" + mgk2.rau() + "], TrackNr [" + mgk2.ras() + "], GlobalWeight [" + mgk2.raw() + "]"));
            }
            if (mgk2.raq() != mgk.bkhj || mgk2.raq() != mgk.bkhk || mgk2.raq() != mgk.bkhi) {
                this.pmk.put(mgk2.getGUID(), mgk2);
            }
        } else {
            String string = "Could not send TrackEventRequest! TransitionData is null!";
            assert (false) : string;
            nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)string);
        }
    }

    private void aaa(nnl nnl2, int n) {
        mgl mgl2 = (mgl)this.MessageDelegator.aae(3076);
        mgl2.avf(true);
        mgl2.cij(n);
        mgl2.ahm(this.GUID);
        mgl2.blu(this.GUID);
        mgl2.avf(true);
        mgl2.cii(nnl2.kpn());
        mgl2.doq(nnl2.soo());
        mgl2.arz(nnl2.lhz());
        mgl2.setSetName(nnl2.ral().toLowerCase());
        mgl2.avj(nnl2.kpr());
        mgl2.cik(nnl2.kpp());
        mgl2.dop(nnl2.spb());
        mgl2.agf(nnl2.kpu());
        mgl2.ari(nnl2.kps());
        mgl2.arj(nnl2.kpt());
        if (this.pnc[nnl2.kpp()] != null && this.abf) {
            nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("sendTrackRequest() : Number of Track Requests More than 1 -> " + nnl2.kpp()));
        }
        this.pnc[nnl2.kpp()] = mgl2;
        this.pnd[nnl2.kpp()] = this.pne++;
        assert (mgl2.getSetName() != null) : "AnimationSetName is null!!!";
        assert (!mgl2.getSetName().equals("")) : "AnimationSetName is null!!!";
        if (this.abf) {
            nhv.aav((int)0, (String)"", (String)("Sending TrackRequest. TrackNr[" + mgl2.kpp() + "], RequestType[" + mgl2.kpo() + "], SetName[" + mgl2.getSetName() + "], Weighting [" + mgl2.kpt() + "], Pri [" + mgl2.kpn() + "], Speed [" + mgl2.kps() + "], Enabled [" + mgl2.kpr() + "], Multiplier [" + mgl2.lhz() + "], RelativeTrackNr [" + mgl2.rax() + "], , Position [" + mgl2.kpu() + "]"));
        }
    }

    private void amf(boolean bl) {
        mgi mgi2 = (mgi)this.MessageDelegator.aae(3081);
        mgi2.doj(bl ? 16 : 32);
        mgi2.ajnu = false;
        mgi2.acom = false;
        mgi2.ahm(this.GUID);
        mgi2.blu(this.GUID);
        this.MessageDelegator.aaa((mfr)mgi2);
    }

    private void gcm() {
        mfy mfy2 = (mfy)this.MessageDelegator.aae(3077);
        mfy2.avf(true);
        mfy2.dob(mfy.bkeu);
        mfy2.aie(this.CurrentTime.TotalTime);
        mfy2.ahm(this.GUID);
        mfy2.blu(this.GUID);
        mfy2.cig(0);
        mfy2.cif(0);
        this.MessageDelegator.aaa((mfr)mfy2);
        if (this.abf) {
            nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("Sending SFAnimationControlSetupRequest. GlobalTime=" + this.CurrentTime.TotalTime));
        }
    }

    private void gcn() {
        this.pmg = this.MessageDelegator.kbu();
        mgj mgj2 = (mgj)this.MessageDelegator.aae(3073);
        mgj2.dok(16);
        mgj2.bmc(this.pmg);
        mgj2.ahm(this.GUID);
        mgj2.blu(this.GUID);
        mgj2.agl(this.CurrentTime.TotalTime);
        mgj2.setActive(true);
        mgj2.avf(true);
        this.MessageDelegator.aaa((mfr)mgj2);
        if (this.abf) {
            nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("Sending SFAnimationTimerRequest. GlobalTime=" + this.CurrentTime.TotalTime));
        }
    }

    private void amg(boolean bl) {
        if (this.pmg != null) {
            mgj mgj2 = (mgj)this.MessageDelegator.aae(3073);
            mgj2.dok(64);
            mgj2.bmc(this.pmg);
            mgj2.ahm(this.GUID);
            mgj2.blu(this.GUID);
            mgj2.agl(this.CurrentTime.TotalTime);
            mgj2.avf(true);
            mgj2.setActive(bl);
        }
    }

    private void gco() {
        mgh mgh2 = (mgh)this.MessageDelegator.aae(3074);
        mgh2.avf(true);
        mgh2.ahm(this.GUID);
        mgh2.blu(this.GUID);
        this.MessageDelegator.aaa((mfr)mgh2);
    }

    private void ams(String string) {
        mgg mgg2 = (mgg)this.MessageDelegator.aae(3082);
        mgg2.avf(true);
        mgg2.ahm(this.GUID);
        mgg2.blu(this.GUID);
        mgg2.bls(string.toLowerCase());
        this.MessageDelegator.aaa((mfr)mgg2);
    }

    private void amh(boolean bl) {
        mgc mgc2 = (mgc)this.MessageDelegator.aae(3075);
        mgc2.avf(true);
        mgc2.blu(this.GUID);
        mgc2.ahm(this.GUID);
        mgc2.blw(bl);
        this.MessageDelegator.aaa((mfr)mgc2);
        if (this.abf) {
            nhv.aav((int)0, (String)"SFAnimatedMeshObjectClient.sendAnimationFrameInfoRequest()", (String)("Sending TickNr[" + this.CurrentTime.TickCount + "], "));
        }
    }

    private void gcp() {
        if (this.pmc == null) {
            this.pmc = new nmv();
        }
        this.pmc.aac(this);
        this.pmc.setMessageDelegator(this.MessageDelegator);
        this.pmc.bnl(this.GUID);
    }

    private void amt(String string) {
        if (!pni) {
            return;
        }
        if (this.pmc != null) {
            boolean bl = this.pmc.btn(string = string.toLowerCase());
            if (bl) {
                // empty if block
            }
            this.amg(!bl);
        }
    }

    public void aaa(nmv nmv2) {
        if (this.pmc == null) {
            this.pmc = nmv2;
        } else if (!SFDarkfallConfig.bpli) {
            String string = "Cannot set DistanceTimerManager if it already has been set!";
            assert (false) : string;
            nhv.aav((int)5, (String)"SFAnimatedMeshObjectClient.setDistanceTimerManager()", (String)string);
        } else {
            this.pmc.cleanUp();
            this.pmc = nmv2;
        }
    }

    public nmv gcq() {
        return this.pmc;
    }

    public void ami(boolean bl) {
        this.pmq = bl;
        if (this.Initialized) {
            this.aah(nnk.dzk(196820), true);
        }
    }

    private void aah(String string, boolean bl) {
        assert (this.Initialized);
        if (string == null || string.trim().equals("")) {
            nhv.aav((int)5, (String)"SFAnimatedMeshObjectClient", (String)"setAnimationSetOverrideActive() AnimationSetName is invalid.");
            return;
        }
        if (!this.pmq) {
            return;
        }
        mgi mgi2 = (mgi)this.MessageDelegator.aae(3081);
        mgi2.avf(true);
        mgi2.blu(this.GUID);
        mgi2.ahm(this.GUID);
        if (bl) {
            mgi2.doj(9);
            mgi2.aig(0.5);
        } else {
            mgi2.doj(2);
        }
        mgi2.blt(string);
        this.MessageDelegator.aaa((mfr)mgi2);
    }

    public void aeg(double d) {
        assert (this.Initialized);
        if (!this.pmq) {
            return;
        }
        this.pmr = (float)(d *= 0.99);
        mgi mgi2 = (mgi)this.MessageDelegator.aae(3081);
        mgi2.avf(true);
        mgi2.blu(this.GUID);
        mgi2.ahm(this.GUID);
        mgi2.doj(8);
        mgi2.aig(d);
        this.MessageDelegator.aaa((mfr)mgi2);
    }

    public final nna gcr() {
        return this.plz;
    }

    public final void aaa(nna nna2) {
        this.plz = nna2;
    }

    public final Map gcs() {
        return this.plt;
    }

    public cjc gbd() {
        cjc cjc2 = cjo.aac((SFMeshObjectConstants.MeshTypes)this.pld);
        this.aac(cjc2);
        return cjc2;
    }

    public void aac(cjc cjc2) {
        super.aac(cjc2);
        SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient = (SFAnimatedMeshObjectClient)((Object)cjc2);
        sFAnimatedMeshObjectClient.gpx = this.gpx;
        if (this.pls != null) {
            sFAnimatedMeshObjectClient.pls = (String[])this.pls.clone();
        }
        sFAnimatedMeshObjectClient.plt = null;
        try {
            if (this.plw != null) {
                sFAnimatedMeshObjectClient.plw = (nnm)this.plw.clone();
            }
            if (this.plx != null) {
                sFAnimatedMeshObjectClient.plx = (nnd)this.plx.clone();
            }
            if (this.ply != null) {
                sFAnimatedMeshObjectClient.ply = (nno)this.ply.clone();
            }
            if (this.plz != null) {
                sFAnimatedMeshObjectClient.plz = (nna)this.plz.clone();
            }
            if (this.pma != null) {
                sFAnimatedMeshObjectClient.pma = (nni)this.pma.clone();
            }
            if (this.pmb != null) {
                sFAnimatedMeshObjectClient.pmb = (neg)this.pmb.clone();
            }
            if (this.pmc != null) {
                sFAnimatedMeshObjectClient.pmc = (nmv)this.pmc.clone();
            }
            if (this.pmd != null) {
                sFAnimatedMeshObjectClient.pmd = (nmr)this.pmd.clone();
            }
        }
        catch (CloneNotSupportedException cloneNotSupportedException) {
            nhv.aav((int)5, (String)"SFAnimatedMeshObjectClient", (String)("copyValues() Could not copy values for '" + this.gpx + "'"));
            nhv.aad((String)"SFAnimatedMeshObjectClient", (Throwable)cloneNotSupportedException);
        }
        sFAnimatedMeshObjectClient.pmq = this.pmq;
        sFAnimatedMeshObjectClient.pmp = this.pmp;
    }

    public String getMeshXML() {
        return this.gpx;
    }

    public neg gct() {
        return this.pmb;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFAnimatedMeshObjectClient: GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" AnimationFileName='");
        stringBuilder.append(this.gpx);
        stringBuilder.append("' Position=");
        stringBuilder.append(this.Position);
        return stringBuilder.toString();
    }

    public void aaa(boolean bl, RandomAnimationTypes randomAnimationTypes) {
        switch (randomAnimationTypes.ordinal()) {
            case 0: {
                this.pmw = nnk.bvbc;
                break;
            }
            case 1: {
                this.pmw = nnk.bvbd;
                break;
            }
            case 2: {
                this.pmw = nnk.bvbe;
                break;
            }
            case 3: {
                this.pmw = nnk.bvbf;
                break;
            }
            case 4: {
                this.pmw = nnk.bvbh;
                break;
            }
            case 5: {
                this.pmw = nnk.bvbg;
            }
        }
        this.pms = bl;
    }

    private void aaa(nnf nnf2, nmx nmx2) {
        int n = nnf2.soh();
        SFVector3 sFVector3 = new SFVector3(this.Position);
        if (n <= 0) {
            nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"sendStartEffectMessage() : EffectType is invalid!");
            assert (false);
            return;
        }
        assert (net.bpfw != null) : "SFComponentGUIDs.SpecialEffectManagerClientGUID is null!";
        SFGUID sFGUID = net.bpfw;
        if (this.abf) {
            nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("sendStartEffectMessage() : Adding specialeffect '" + SFSpecialEffectConstants.cch((int)n) + "'"));
            nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("sendStartEffectMessage() : Adding specialeffect '" + SFSpecialEffectConstants.cch((int)n) + "'"));
            nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("sendStartEffectMessage() : Adding specialeffect '" + SFSpecialEffectConstants.cch((int)n) + "'"));
            nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("sendStartEffectMessage() : ToGUID = " + String.valueOf(sFGUID)));
            nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("sendStartEffectMessage() : TargetObjectGUID = " + String.valueOf(this.GUID)));
        }
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.getGUID(), net.bpfw);
        gsk2.setSpecialEffectType(n);
        gsk2.setSourceObjectGUID(null);
        gsk2.setTargetObjectGUID(this.getGUID());
        gsk2.adm(this.gav());
        gsk2.aix(this.MessageDelegator.azx(net.bpfw));
        this.MessageDelegator.abd((SFMessageBase)gsk2);
        nmx2.aaa(new nng(n, gsk2.hjp));
    }

    private void aab(gse gse2) {
        assert (false);
        nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleSpecialEffectGUIDMessage() : Got SpecialEffectGUID = " + String.valueOf(gse2.hjp)));
    }

    private void aaa(nmx nmx2) {
        List list = nmx2.snm();
        if (list.isEmpty()) {
            return;
        }
        for (nng nng2 : list) {
            SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)SFGamelogicInfo.jde().get(nng2.bugz);
            if (sFSpecialEffect == null || sFSpecialEffect.getDuration() != -2.0) {
                if (!this.abf) continue;
                nhv.aav((int)0, (String)"SFAnimatedMeshObjectClient", (String)"stopCurrentEffects() Infinite effect!");
                continue;
            }
            SFGUID sFGUID = null;
            sFGUID = net.bpfw != null ? net.bpfw : net.bpfx;
            gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.GUID, sFGUID);
            gsm2.hjp = nng2.buha;
            gsm2.ajtn = 1;
            this.MessageDelegator.abd((SFMessageBase)gsm2);
        }
        list.clear();
    }

    public float gcu() {
        return this.pmr;
    }

    public void ahw(float f) {
        this.pmr = f;
    }

    public boolean gcv() {
        return this.pmq;
    }

    public boolean gcw() {
        return this.pnh;
    }

    public void amj(boolean bl) {
        this.pnh = bl;
    }

    public void bed(int n) {
        assert (n != 0);
        if (this.abf) {
            nhv.aav((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("setFallbackState() : Setting fallback state: " + nnk.dzk(n)));
        }
        this.pna = n;
    }

    private void abg(SFGameTime sFGameTime) {
        if (this.pnp == null || !this.pnp.aip(sFGameTime.TotalTime)) {
            return;
        }
        if (this.cza == null) {
            return;
        }
        this.pnp.aiq(sFGameTime.TotalTime);
        int n = this.pmb.booy.soi();
        List list = (List)this.pnq.get(n);
        if (list == null || list.isEmpty()) {
            String string = nnk.dzk(n);
            return;
        }
        int n2 = -1;
        n2 = list.size() == 1 ? ((Integer)list.get(0)).intValue() : ((Integer)list.get(this.pmx.nextInt(list.size()))).intValue();
        if (n == this.pnt && this.pnu == n2) {
            return;
        }
        this.pnt = n;
        this.pnu = n2;
        fdz fdz2 = (fdz)this.MessageDelegator.aap(16643, this.GUID, this.cza.getGUID());
        fdz2.glg = n2;
        this.MessageDelegator.abd((SFMessageBase)fdz2);
    }

    private boolean bee(int n) {
        if (this.pnr == null) {
            return false;
        }
        return this.pnr.contains(n);
    }

    private boolean aaf(nnh nnh2) {
        if (!this.pnm || nnh2 == null || nnh2.soj() || nnh2.isLooping()) {
            return false;
        }
        String string = nnk.dzk(nnh2.soi());
        return string != null && string.startsWith("emote_");
    }

    private boolean bef(int n) {
        if (this.pns == null) {
            return false;
        }
        return this.pns.contains(n);
    }
}

