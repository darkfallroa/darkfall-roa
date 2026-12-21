// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient$RandomAnimationTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class adb
extends cgf
implements cgj {
    protected SFVector3 Position = new SFVector3(0.0f, 0.0f, 0.0f);
    protected nir Rotation = new nir();
    protected int ResourceType = -1;
    private SFGUID ajg;
    private String ajh;
    private List aji = ner.rzj();
    private List ajj = ner.rzj();
    private static final boolean ajk = true;
    private boolean aih = true;
    private SFAnimatedMeshObjectClient$RandomAnimationTypes ajl = SFAnimatedMeshObjectClient$RandomAnimationTypes.RANDOM_ACTION;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.aih && SFDarkfallConfig.bpiv) {
            this.acl();
            this.aih = false;
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        nhv.aav(2, "SFCharacterRepresentationLogic", "initialize() GUID=" + String.valueOf(this.GUID));
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 9475: {
                this.aaa((fdu)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fdu fdu2) {
        SFObject sFObject = fdu2.kwx();
        if (!(sFObject instanceof SFAnimatedMeshObjectClient)) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleObjectAddMessage() : loaded object not correct type!");
            assert (false);
            return;
        }
        this.MessageDelegator.aaa(sFObject);
        SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient = (SFAnimatedMeshObjectClient)sFObject;
        sFAnimatedMeshObjectClient.aaa(true, this.ajl);
        String string = lqq.bfj(sFAnimatedMeshObjectClient.getFileName()) + ".xml";
        nhv.aav(0, this.getClass().getSimpleName(), "handleObjectAddMessage() : Added Char [" + string + "]");
        int n = SFResourceConstants.aqe(string);
        if (n < 0) {
            nhv.aav(0, this.getClass().getSimpleName(), "handleObjectAddMessage() : Cannot dress char = " + string);
            return;
        }
        sFAnimatedMeshObjectClient.amq(string);
        cow cow2 = new cow();
        cow2.aab(sFAnimatedMeshObjectClient);
        SFGUID sFGUID = this.MessageDelegator.kbu();
        cow2.setGUID(sFGUID);
        this.MessageDelegator.aaa(cow2);
        String string2 = SFDarkfallConstants.aap(n);
        if (string2 == null) {
            assert (false);
            nhv.aav(5, this.getClass().getSimpleName(), "handleObjectAddMessage() : Invalid resourceType!");
            sFAnimatedMeshObjectClient.aaa(true, SFAnimatedMeshObjectClient$RandomAnimationTypes.RANDOM_ATTACK);
            this.aaa(sFAnimatedMeshObjectClient);
            return;
        }
        this.aaa(this.aji, sFGUID);
        this.aab(this.ajj, sFGUID);
        nhv.aav(0, this.getClass().getSimpleName(), "handleObjectAddMessage() : Setting up Anim [" + string + "] with AppearanceManagerGUID = " + String.valueOf(sFGUID));
    }

    private void aaa(SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient) {
        if (!sFAnimatedMeshObjectClient.gar().contains("undead_dwarf")) {
            return;
        }
        nhv.aav(0, this.getClass().getSimpleName(), "addWeaponsForMonster() : Adding wepon to monster: " + sFAnimatedMeshObjectClient.gar());
        ArrayList arrayList = ner.rzj();
        arrayList.add("r_dwarven maul");
        cow cow2 = new cow();
        cow2.aab(sFAnimatedMeshObjectClient);
        SFGUID sFGUID = this.MessageDelegator.kbu();
        cow2.setGUID(sFGUID);
        this.MessageDelegator.aaa(cow2);
        this.aaa(arrayList, sFGUID);
    }

    private void acl() {
        this.ajg = this.MessageDelegator.kbu();
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(this.ResourceType);
        if (njb2 == null) {
            nhv.aav(5, "SFResourceConstants", "getMeshFileName() ResourceType is invalid. Checking AnimationFilename");
            if (this.ajh == null) {
                nhv.aav(0, this.getClass().getSimpleName(), "addCharacter() : Invalid ResourceType and AnimationFilename == null. Not loading!");
                return;
            }
        } else {
            this.ajh = njb2.kfe();
        }
        SFGUID sFGUID = this.MessageDelegator.kbu();
        fxx fxx2 = (fxx)this.MessageDelegator.aap(11521, this.GUID, net.bowh);
        fxx2.avo("xml-files/object/animation/" + this.ajh);
        fxx2.bhv(sFGUID);
        fxx2.setPosition(new SFVector3(this.Position));
        fxx2.setRotation(new SFVector3(this.Rotation.shq()));
        fxx2.bhw(this.GUID);
        fxx2.ams(false);
        fxx2.axg(true);
        fxx2.aae(SFMeshObjectConstants$MeshTypes.GENERIC_ANIMATED_MESH);
        this.MessageDelegator.abd(fxx2);
    }

    private void aaa(List list, SFGUID sFGUID) {
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            boolean bl = false;
            String string = (String)iterator.next();
            int n = SFGamelogicInfo.sby().arm(string);
            gew gew2 = (gew)this.MessageDelegator.aap(20737, this.GUID, sFGUID);
            gew2.afnn = 1;
            if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugx)) {
                nhv.aav(0, this.getClass().getSimpleName(), "addResourceTocharacter() : Resource [" + string + "] is weapon! Attaching as weapon");
                gew2.afnn = 5;
                bl = true;
            }
            gew2.ResourceType = n;
            this.MessageDelegator.abd(gew2);
            if (!bl) continue;
            gew2 = (gew)this.MessageDelegator.aap(20737, this.GUID, sFGUID);
            gew2.afnn = 8;
            gew2.ResourceType = n;
            this.MessageDelegator.abd(gew2);
        }
    }

    private void aaa(int n, SFGUID sFGUID, boolean bl) {
        assert (n > 0);
        int n2 = 3;
        if (!bl) {
            n2 = 4;
        }
        gew gew2 = (gew)this.MessageDelegator.aap(20737, this.GUID, sFGUID);
        gew2.ResourceType = n;
        gew2.afnn = n2;
        this.MessageDelegator.abd(gew2);
    }

    private void aab(List list, SFGUID sFGUID) {
        for (String string : list) {
            int n = SFGamelogicInfo.sby().arm(string);
            this.aaa(n, sFGUID, true);
        }
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public nir getRotation() {
        return this.Rotation;
    }

    public void setRotation(nir nir2) {
        this.Rotation = nir2;
    }

    public void aab(SFVector3 sFVector3) {
        if (this.Rotation == null) {
            this.Rotation = new nir(sFVector3);
        } else {
            this.Rotation.akb(sFVector3);
        }
    }

    public List acm() {
        return this.aji;
    }

    public void aab(List list) {
        this.aji = new ArrayList(list);
    }

    public List acn() {
        return this.ajj;
    }

    public void aac(List list) {
        this.ajj = new ArrayList(list);
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public void aai(int n) {
        this.ResourceType = n;
    }

    public void aao(String string) {
        this.ajh = string;
    }

    public SFAnimatedMeshObjectClient$RandomAnimationTypes aco() {
        return this.ajl;
    }

    public void aaa(SFAnimatedMeshObjectClient$RandomAnimationTypes sFAnimatedMeshObjectClient$RandomAnimationTypes) {
        this.ajl = sFAnimatedMeshObjectClient$RandomAnimationTypes;
    }
}

