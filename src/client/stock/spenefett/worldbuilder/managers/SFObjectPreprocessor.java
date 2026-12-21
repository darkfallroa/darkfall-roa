// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder.managers;

import java.util.List;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.worldbuilder.managers.SFObjectPreprocessor$ProcessingStates;

public class SFObjectPreprocessor
extends cgf
implements cgj,
lqr {
    public boolean cbxm = false;
    public boolean cbxn = false;
    public boolean cbxo = true;
    public boolean cbxp = true;
    public float cbxq = 1.0f;
    public List bzdp = ner.rzj();
    public List cbxr;
    public boolean aksv;
    public boolean cbxs = false;
    public boolean aksw = false;
    public int akdz = 0;
    public boolean cbxt = false;
    private lqo cbxu;
    private int cbxv;
    private int cbxw;
    private String cbxx = ".\\dump\\dfdata\\";
    private SFObjectPreprocessor$ProcessingStates cbxy = SFObjectPreprocessor$ProcessingStates.START;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.uhm();
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.cbxp) {
            this.cbxr = ner.rzj();
            this.cbxr.addAll(this.bzdp);
        }
        assert (this.bzdp != null && !this.bzdp.isEmpty());
        this.aaa("Starting preprocessing..", "no title", true, 3);
        this.cbxv = this.bzdp.size();
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        switch (sFResourceResponseBase.rnu()) {
            case 9: {
                this.aaa((mqg)sFResourceResponseBase);
                break;
            }
            default: {
                super.receiveResourceResponse(sFResourceResponseBase);
                nhv.aav(0, this.getClass().getSimpleName(), "receiveResourceResponse() : Got unhandled Response = " + String.valueOf(sFResourceResponseBase));
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            default: 
        }
        nhv.aav(0, this.getClass().getSimpleName(), "receiveResourceResponse() : Got unhandled Response = " + String.valueOf(sFResponseBase));
        super.receiveResponse(sFResponseBase);
    }

    private void aaa(mqg mqg2) {
        nhv.aav(0, this.getClass().getName(), "Got SFResourceCollisionPreProcessMeshResponse Result is [" + mqg2.kph() + "] , ErrorString [" + mqg2.ezv() + "]");
        if (mqg2.kph() != 0) {
            this.aaa(mqg2.ezv(), "Collision Processing Error!", true, 2);
        } else {
            this.cbxy = SFObjectPreprocessor$ProcessingStates.STEP5_COLLISION_PREPROCESS;
        }
    }

    private void uhm() {
        switch (this.cbxy.ordinal()) {
            case 0: {
                assert (!this.bzdp.isEmpty());
                this.cbxu = (lqo)this.bzdp.remove(0);
                this.uho();
                break;
            }
            case 1: {
                this.uhp();
                break;
            }
            case 2: {
                this.uhq();
                break;
            }
            case 3: {
                this.uht();
                break;
            }
            case 4: {
                this.uhs();
                break;
            }
            case 5: {
                break;
            }
            case 6: {
                this.uhr();
                break;
            }
            case 7: {
                if (this.bzdp.isEmpty()) {
                    this.cbxy = SFObjectPreprocessor$ProcessingStates.STEP_DONE_ALL;
                } else {
                    nhv.aav(0, this.getClass().getSimpleName(), "handleAutomaticFullPreProcessing() : Finished with file = " + String.valueOf(this.cbxu));
                    this.cbxy = SFObjectPreprocessor$ProcessingStates.START;
                }
                ++this.cbxw;
                if (this.cbxw == this.cbxv && this.cbxp) {
                    ++this.cbxv;
                }
                this.aaa("Processed: " + this.cbxu.getAbsolutePath(), "no title", true, 3);
                break;
            }
            case 8: {
                if (this.cbxp) {
                    this.cbxy = SFObjectPreprocessor$ProcessingStates.STEP_DUMP_FILES;
                    break;
                }
                this.cbxy = SFObjectPreprocessor$ProcessingStates.STEP_REMOVE_ME;
                break;
            }
            case 9: {
                this.cbxy = SFObjectPreprocessor$ProcessingStates.STEP_DUMPING_FILES;
                pyn pyn2 = new pyn(this);
                pyn2.bmb();
                break;
            }
            case 10: {
                break;
            }
            case 11: {
                String string = "Done Full Processing of [" + this.cbxv + "] files!";
                nhv.aav(0, this.getClass().getSimpleName(), "handleAutomaticFullPreProcessing() : " + string);
                this.aaa(string, "Full Preprocessing", true, 0);
                this.MessageDelegator.aoi(this.GUID);
            }
        }
        nhv.aav(0, this.getClass().getSimpleName(), "handleAutomaticFullPreProcessing() : StepCompleted = " + this.cbxy.name() + ", CurrentFile = " + String.valueOf(this.cbxu));
    }

    public void uhn() {
        this.cbxw = 0;
        this.cbxv = 0;
        this.aaa("Dumping the files to: " + this.cbxx, "File dumping", true, 3);
        nhv.aav(0, "SFObjectPreprocessor", "dumpFiles() Doing FileDump!");
        assert (this.cbxr != null);
        this.aaf(this.cbxr, this.cbxx);
        this.cbxy = SFObjectPreprocessor$ProcessingStates.STEP_REMOVE_ME;
    }

    private Object aaf(List list, String string) {
        lrh lrh2 = new lrh();
        lrg lrg2 = new lrg();
        lrg2.aaa(list, string, lrh2, this);
        return "done";
    }

    @Override
    public void aag(int n, int n2, String string) {
        this.cbxw = n;
        this.cbxv = n2;
        this.aaa("Copying: " + string, "File dumping", true, 3);
    }

    protected void uho() {
        boolean bl;
        this.cbxy = SFObjectPreprocessor$ProcessingStates.STEP1_CREATE_XML;
        lul lul2 = new lul();
        Object object = lul2.aas(this.cbxu);
        if (object == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "moveMeshToMeshDir() : File does not have an active Mesh! -> " + String.valueOf(this.cbxu));
            assert (false);
            return;
        }
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "mesh/_newmeshfiles/" + (String)object);
        lqo lqo3 = new lqo(SFDarkfallConfig.bprh + "mesh/" + (String)object);
        if (!lqo2.exists()) {
            nhv.aav(3, this.getClass().getSimpleName(), "moveMeshToMeshDir() : Did not find Mesh [" + lqo3.getName() + "]. Checking for .x files.");
            object = ((String)object).substring(0, ((String)object).lastIndexOf(".")) + ".x";
            lqo2 = new lqo(SFDarkfallConfig.bprh + "mesh/_newmeshfiles/" + (String)object);
            if (!lqo2.exists()) {
                nhv.aav(3, this.getClass().getSimpleName(), "moveMeshToMeshDir() : Did not find Mesh [" + lqo2.getName() + "]. Already copied?");
                return;
            }
            if (lqo3.exists()) {
                lqo3.delete();
            }
            lqo3 = new lqo(SFDarkfallConfig.bprh + "mesh/" + (String)object);
            nhv.aav(0, this.getClass().getSimpleName(), "moveMeshToMeshDir() : Found File to copy: " + String.valueOf(lqo2));
        }
        if (lqo3.exists()) {
            lqo3.delete();
        }
        if (!(bl = lqo2.renameTo(lqo3))) assert (false) : "Could not rename [" + String.valueOf(lqo2) + "] to [" + String.valueOf(lqo3) + "]";
    }

    protected void uhp() {
        lqo lqo2;
        lul lul2 = new lul();
        String string = SFDarkfallConfig.bprh + "mesh/";
        lqo lqo3 = this.cbxu;
        Object object = lul2.aas(lqo3).replace('\\', '/');
        if (!((String)object).toLowerCase().endsWith(".x")) {
            nhv.aav(0, this.getClass().getSimpleName(), "convertToSFM() : Existing file does not refer to a mesh");
            object = lqq.bfj((String)object) + ".x";
        }
        if (!(lqo2 = new lqo(string + (String)object)).exists()) {
            nhv.aav(0, this.getClass().getSimpleName(), "convertToSFM() : Mesh *.X- does not exist. Nothing to convert to SFM. File = " + String.valueOf(lqo2));
            this.cbxy = SFObjectPreprocessor$ProcessingStates.STEP3_CONVERT_TO_SFM;
            return;
        }
        String string2 = lqo2.getAbsolutePath().replace('\\', '/');
        Object object2 = string + lqq.bfj(string2) + ".sfm";
        object2 = ((String)object2).replace('\\', '/');
        mpp mpp2 = (mpp)this.MessageDelegator.aag(17);
        mpp2.dug(1);
        mpp2.bmo(string2);
        mpp2.bmp((String)object2);
        mpp2.duf(0);
        mpp2.blu(this.GUID);
        this.MessageDelegator.aaa(mpp2);
        nhv.aav(0, this.getClass().getSimpleName(), "convertToSFM() : Sent Convert2SFM Request. OldFile = " + string2 + ", NewFile = " + (String)object2);
        this.cbxy = SFObjectPreprocessor$ProcessingStates.STEP3_CONVERT_TO_SFM;
    }

    private void uhq() {
        lul lul2 = new lul();
        String string = SFDarkfallConfig.bprh + "mesh/";
        lqo lqo2 = this.cbxu;
        String string2 = string + lul2.aas(lqo2);
        lqo lqo3 = new lqo(string2);
        if (string2.toLowerCase().endsWith(".x")) {
            String string3 = lqq.bfj(string2) + ".sfm";
            lul2.aae(lqo2, string3);
        } else {
            nhv.aav(1, this.getClass().getSimpleName(), "setNewActiveMeshInXMLFiles() : Not changing active MeshFilename for file = [" + String.valueOf(lqo3) + "]");
        }
        this.cbxy = SFObjectPreprocessor$ProcessingStates.STEP4_UPDATE_XML_FILES;
    }

    private void uhr() {
        lul lul2 = new lul();
        String string = SFDarkfallConfig.bprh + "mesh/";
        lqo lqo2 = this.cbxu;
        Object object = string + lul2.aas(lqo2);
        object = ((String)object).toLowerCase();
        lqo lqo3 = new lqo(string + (String)(object = lqq.bfj((String)object) + ".x"));
        if (!lqo3.exists()) {
            this.cbxy = SFObjectPreprocessor$ProcessingStates.STEP_FILE_DONE;
            return;
        }
        nhv.aav(0, this.getClass().getSimpleName(), "removeOldXFiles() : Deleting file = " + String.valueOf(lqo3));
        boolean bl = lqo3.delete();
        assert (bl);
        this.cbxy = SFObjectPreprocessor$ProcessingStates.STEP_FILE_DONE;
    }

    private void uhs() {
        nhv.aav(0, this.getClass().getSimpleName(), "BEGIN Collision PreProcessing [" + this.bzdp.size() + "] Meshes");
        String string = null;
        lqo lqo2 = null;
        lqo2 = this.cbxu;
        string = lqo2.getAbsolutePath();
        string = string.toLowerCase();
        if (pym.cbxl == null) {
            pym.uhl();
        }
        if (pym.cbxl == null) {
            nhv.aav(3, this.getClass().getSimpleName(), "preprocessCollisionFiles() : Ignore Textures is null!");
        } else {
            nhv.aav(3, this.getClass().getSimpleName(), "preprocessCollisionFiles() : Ignore Textures size = " + pym.cbxl.length);
        }
        boolean bl = true;
        if (this.cbxt || string.contains("_newxmlfiles")) {
            nhv.aav(0, "SFObjectPreprocessor", "preprocessCollisionFiles() CreateNewCollisionFiles = " + this.cbxt + ", Filename = " + string + ",  UseValuesFromXMLFile set to FALSE.");
            bl = false;
        }
        mpg mpg2 = (mpg)this.MessageDelegator.aag(22);
        mpg2.blu(this.GUID);
        mpg2.bmsy = string;
        mpg2.bmsz = string;
        mpg2.bmsx = this.akdz;
        mpg2.bmtc = bl;
        mpg2.bmta = true;
        mpg2.bmtb = pym.cbxl;
        mpg2.Scale = this.cbxq;
        if (this.aksv) {
            mpg2.bmtd = 1;
            mpg2.bmte = 1;
            mpg2.bmtf = 1;
        } else if (this.cbxs || this.aksw) {
            mpg2.bmtf = 4;
        }
        this.MessageDelegator.aaa(mpg2);
        nhv.aav(0, this.getClass().getSimpleName(), "Collision PreProcessing. Scale [" + this.cbxq + "] ");
        this.cbxy = SFObjectPreprocessor$ProcessingStates.STEP5_DOING_COLLISION_PREPROCESS;
    }

    private void uht() {
        String string = this.cbxu.getAbsolutePath();
        mpl mpl2 = (mpl)this.MessageDelegator.aag(4);
        mpl2.cvv(32);
        mpl2.blu(this.GUID);
        mpl2.azy(false);
        mpl2.setXMLFileName(string);
        mpl2.ata(string);
        mpl2.ahm(this.MessageDelegator.azx(net.bowf));
        mpl2.azx(true);
        mpl2.axf("1");
        mpl2.axg(string);
        mpl2.axh(string);
        mpl2.axe(string + ".bkp");
        mpl2.setScale(this.cbxq);
        mpl2.azw(false);
        this.MessageDelegator.aaa(mpl2);
        this.cbxy = SFObjectPreprocessor$ProcessingStates.STEP4_ENGINE_FIX_XML;
    }

    private void aaa(String string, String string2, boolean bl, int n) {
        hhc hhc2 = (hhc)this.MessageDelegator.aap(4098, this.GUID, net.bowf);
        hhc2.ayd(string);
        hhc2.ctw(n);
        hhc2.aye(string2);
        hhc2.bak(bl);
        hhc2.akvn = this.cbxw;
        hhc2.akvm = this.cbxv;
        this.MessageDelegator.abd(hhc2);
    }
}

