// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.util.SFDarkfallConfig;

public class lrg {
    private lul beky = new lul();
    private lrq bekz = new lrq();
    private String bela;
    private String belb;
    private String belc;
    private String beld;
    private String bele;
    private String belf;
    private String belg;
    private String belh;
    private String beli;
    private String belj;
    private String belk;
    private String bell = "engine-files.xml";
    private String belm;
    private String beln;
    private String belo;
    private String belp;
    private lrv belq = new lrv();
    private List belr = ner.rzj();
    private String bels = ".\\dump\\dfdata";
    private String belt = SFDarkfallConfig.bprh;
    private lrh belu = new lrh();
    private List belv = ner.rzj();
    private String axy = "[a-zA-Z][a-fA-F]{0,1}[0-9]{2}";
    private String bejv = "terrain_";
    private lqr belw;

    public lrg() {
        this.bela = this.belt + "mesh/";
        this.belb = this.belt + "texture/";
        this.belk = this.belt + "texture/dds/";
        this.belc = this.belt + "xml/shader/";
        this.beld = this.belt + "collision/";
        this.bele = this.belt + "shader/";
        this.belf = this.belt + "xml-files/objectspace/";
        this.belg = this.belt + "xml-files/client/";
        this.belh = this.belt + "xml-files/server/";
        this.beli = this.belt + "xml-files/gamelogicinfo/";
        this.belj = this.belt + "bitmap/";
        this.bell = this.belt + "worldbuilder/dump-lists/" + this.bell;
        this.belm = this.belt + "veg/";
        this.beln = this.belt + "mesh/shf/";
        this.belo = this.belt + "xml/sfsh/";
        this.belp = this.belt + "xml/detailtexture/";
    }

    public void aaa(List list, String string, lrh lrh2, lqr lqr2) {
        this.belw = lqr2;
        this.belu = lrh2;
        this.aab(list, string);
    }

    public void aaa(List list, String string, lrh lrh2) {
        this.belu = lrh2;
        this.aab(list, string);
    }

    public void aaa(List list, String string) {
        this.aab(list, string);
    }

    private void aab(List list, String string) {
        this.bels = string;
        ArrayList arrayList = ner.rzj();
        arrayList.addAll(list);
        for (lqo lqo2 : list) {
            String string2 = lqq.bfg(lqo2.getAbsolutePath());
            if (!this.belq.bgb(string2).equals("SFWorldData")) continue;
            this.belr.clear();
            arrayList.addAll(this.aal(lqo2));
            arrayList.add(lqo2);
            for (String string3 : this.belr) {
                lqo lqo3 = new lqo(this.belf + string3);
                arrayList.add(lqo3);
                nhv.aav(0, this.getClass().getName(), "copyFilesToDump() : Adding OSFile: " + String.valueOf(lqo3));
            }
        }
        this.aer(arrayList);
    }

    private List aal(lqo lqo2) {
        String string = this.belt + "xml/";
        HashSet hashSet = null;
        luo luo2 = new luo();
        lvh lvh2 = new lvh();
        Map map2 = lvh2.aad(lqo2, false);
        ArrayList<lqo> arrayList = ner.rzj();
        if (map2 != null) {
            this.belr.addAll(lvh2.qpn());
            String string2 = null;
            SFObject sFObject2 = null;
            Iterator iterator = map2.values().iterator();
            while (iterator.hasNext()) {
                for (SFObject sFObject2 : ((Map)iterator.next()).values()) {
                    string2 = sFObject2.getObjectDescriptionFilename();
                    if (string2 != null && !string2.equals("n/a") && !string2.equals("")) {
                        arrayList.add(new lqo(string + string2));
                    }
                    this.belv.addAll(this.aar(sFObject2));
                }
            }
            nhv.aav(0, this.getClass().getName(), "getObjectsFromWorldDataFile() : \n\n\n ExtraDataFilenames Size = " + this.belv.size());
            this.aeu(arrayList);
            hashSet = new HashSet(arrayList);
            arrayList = new ArrayList<lqo>(hashSet);
            Collections.sort(arrayList);
        } else {
            nhv.aav(0, "spenefett.io.xml.SFUniqueFileFinder", "findUniqueObjectsInObjectSpace() : Could not load Worlddatafile");
        }
        return arrayList;
    }

    private void aer(List list) {
        lqo lqo2;
        Object object2;
        ArrayList arrayList = ner.rzj();
        for (Object object2 : list) {
            if (object2 instanceof lqo) {
                arrayList.add(((lqo)object2).getAbsolutePath());
                continue;
            }
            arrayList.add(object2);
        }
        nhv.aav(0, this.getClass().getName(), "XMLFileStrings.size() = " + arrayList.size());
        List list2 = this.aes(arrayList);
        nhv.aav(0, this.getClass().getName(), "------------ Found These Files ----------");
        object2 = list2.iterator();
        while (object2.hasNext()) {
            lqo2 = (lqo)object2.next();
            if (!lqo2.exists()) continue;
            nhv.aav(0, this.getClass().getName(), "XXX Found file: " + String.valueOf(lqo2));
        }
        nhv.aav(0, this.getClass().getName(), "------------ Did not Find these Files ----------");
        object2 = list2.iterator();
        while (object2.hasNext()) {
            lqo2 = (lqo)object2.next();
            if (lqo2.exists()) continue;
            nhv.aav(4, this.getClass().getName(), "NOT Found file: " + String.valueOf(lqo2) + "...");
            object2.remove();
        }
        nhv.aav(0, this.getClass().getName(), "------ COPY COPY -----");
        object2 = null;
        lqo2 = new lqo(this.bels);
        if (!lqo2.exists()) {
            lqo2.mkdir();
        }
        int n = 0;
        int n2 = list2.size();
        Iterator iterator = list2.iterator();
        while (iterator.hasNext()) {
            ++n;
            lqo lqo3 = (lqo)iterator.next();
            Object object3 = lqo3.toString();
            String string = ((String)object3).substring(0, this.belt.length());
            object3 = ((String)object3).substring(this.belt.length() - 1);
            if (string.equalsIgnoreCase(this.belt)) {
                object3 = this.bels + (String)object3;
                object2 = new lqo((String)object3);
                lqq.aaa((lqo)object2, lqo3);
                if (this.belw != null) {
                    this.belw.aag(n, n2, ((File)object2).getName());
                    continue;
                }
                float f = (float)n * 100.0f / (float)n2;
                nhv.aav(0, "SFFileDumpUtility", "copyObjectFilesToDump() : Copying (" + f + "%).. ");
                continue;
            }
            nhv.aav(5, this.getClass().getName(), "Something is Wrong with this SFFile: " + String.valueOf(lqo3));
        }
    }

    private List aes(List list) {
        int n;
        Object object;
        List<Object> list2 = ner.rzj();
        Object object2 = null;
        for (String string : list) {
            lqo lqo2 = new lqo(string);
            if (lqo2.exists()) {
                nhv.aav(0, this.getClass().getName(), "findFilesForObject() : SFFile [" + String.valueOf(lqo2) + "] Being processed!");
                Document document = null;
                try {
                    Object object3;
                    Object object4;
                    Object object5;
                    document = lrq.aan(lqo2);
                    if (this.bfk(lqo2.getName())) {
                        this.belu.bir(true);
                        object2 = this.beky.aal(document);
                        if (object2 != null) {
                            nhv.aav(0, this.getClass().getSimpleName(), "findFilesForObject() : Is Terrain XML, so terrain-specific stuff");
                            object2 = ((String)object2).substring(0, ((String)object2).lastIndexOf("."));
                            object5 = (String)object2 + "_detail_textures.xml";
                            object4 = new lqo(this.belp + (String)object5);
                            if (((File)object4).exists()) {
                                nhv.aav(0, this.getClass().getSimpleName(), "findFilesForObject() : Copying DetailTextuee file: " + (String)object5);
                                list2.add(object4);
                            }
                            if (((File)(object3 = new lqo(this.belm + (String)object2 + ".sfv"))).exists()) {
                                nhv.aav(0, this.getClass().getSimpleName(), "findFilesForObject() : Copying DetailTextuee file: " + String.valueOf(object3));
                                list2.add(object3);
                            }
                        }
                        nhv.aav(0, this.getClass().getSimpleName(), "findFilesForObject() : Copying Terrain tile material xml file");
                        object5 = new lqo(this.belt + "worldbuilder/vegetation/" + lqo2.getName());
                        if (((File)object5).exists()) {
                            nhv.aav(0, this.getClass().getSimpleName(), "findFilesForObject() : Found TileMatFile = " + ((File)object5).getAbsolutePath());
                            list2.add(object5);
                        }
                        nhv.aav(0, this.getClass().getSimpleName(), "findFilesForObject() : Did not Find TileMatFile = " + ((File)object5).getAbsolutePath());
                    }
                    if (this.belu.qmt()) {
                        list2.add(lqo2);
                    }
                    if ((object5 = lrq.aaa("SFObject", (Node)document)) == null) continue;
                    if (this.belu.qmr()) {
                        object2 = this.beky.aal(document);
                        if (object2 != null) {
                            list2.add(new lqo(this.bela + (String)object2));
                        } else {
                            object4 = this.beky.aan(document);
                            object3 = object4.iterator();
                            while (object3.hasNext()) {
                                String string2 = (String)object3.next();
                                list2.add(new lqo(this.bela + string2));
                            }
                        }
                    }
                    if (this.belu.qmv() && (object2 = this.beky.aaj(document)) != null) {
                        object4 = new lqo(this.belc + (String)object2);
                        list2.add(object4);
                        object2 = this.beky.aar(lqo2);
                        if (object2 != null) {
                            list2.add(new lqo(this.bele + (String)object2));
                        }
                    }
                    if (this.belu.qms()) {
                        object4 = null;
                        object4 = this.beky.aao(document);
                        if (object4 != null) {
                            for (int i = 0; i < ((String[])object4).length; ++i) {
                                object2 = object4[i];
                                if (object2 == null || ((String)object2).equals("")) continue;
                                list2.add(new lqo(this.belb + (String)object2));
                                object2 = ((String)object2).substring(0, ((String)object2).lastIndexOf("."));
                                list2.add(new lqo(this.belb + (String)object2 + ".dds"));
                                list2.add(new lqo(this.belb + "dds/" + (String)object2 + ".dds"));
                            }
                        }
                    }
                    if (this.belu.qmp() && !(object4 = this.beky.aap(document)).isEmpty()) {
                        Iterator iterator = object4.iterator();
                        while (iterator.hasNext()) {
                            list2.add(new lqo(this.beld + (String)iterator.next()));
                        }
                    }
                    if ((object4 = this.beky.aam(document)) == null) continue;
                    list2.add(new lqo(this.belt + "xml/" + (String)object4));
                    nhv.aav(0, this.getClass().getSimpleName(), "findFilesForObject() : Adding HitConfig to dump: " + (String)object4);
                    continue;
                }
                catch (acn acn2) {
                    nhv.aav(5, "spenefett.io.xml.objectdescparser.SFMeshFileparser", "getActiveMeshFilename() : Exception: " + String.valueOf(acn2));
                    return null;
                }
            }
            nhv.aav(4, this.getClass().getName(), "findFilesForObject() : The SFFile [" + String.valueOf(lqo2) + "] Does not exist!");
        }
        if (this.belu.qmu()) {
            object = ner.rzj();
            lqq.aaa(new lqo(this.belc), null, (List)object, true);
            list2.addAll((Collection<Object>)object);
            object = ner.rzj();
            lqq.aaa(new lqo(this.bele), null, (List)object, true);
            list2.addAll((Collection<Object>)object);
        }
        if (this.belu.qmw()) {
            object = ner.rzj();
            lqq.aaa(new lqo(this.belg), null, (List)object, true);
            list2.addAll((Collection<Object>)object);
            object = ner.rzj();
            lqq.aaa(new lqo(this.belh), null, (List)object, true);
            list2.addAll((Collection<Object>)object);
            object = ner.rzj();
            lqq.aaa(new lqo(this.beli), null, (List)object, true);
            list2.addAll((Collection<Object>)object);
        }
        if (this.belu.qmy()) {
            object = ner.rzj();
            lqq.aaa(new lqo(this.belj), null, (List)object, true);
            list2.addAll((Collection<Object>)object);
            object = ner.rzj();
            lqq.aaa(new lqo(this.belb), (FileFilter)new lrc("gui_"), (List)object, true);
            list2.addAll((Collection<Object>)object);
        }
        if (this.belu.qmz()) {
            list2.addAll(this.qmo());
        }
        if (this.belu.qnb()) {
            object = ner.rzj();
            lqq.aaa(new lqo(this.belm), null, (List)object, true);
            list2.addAll((Collection<Object>)object);
            object = ner.rzj();
            lqq.aaa(new lqo(this.belk), (FileFilter)new lrc("veg_"), (List)object, true);
            list2.addAll((Collection<Object>)object);
        }
        if (this.belu.qna()) {
            object = ner.rzj();
            lqq.aaa(new lqo(this.beln), null, (List)object, true);
            list2.addAll((Collection<Object>)object);
            object = ner.rzj();
            lqq.aaa(new lqo(this.belo), null, (List)object, true);
            list2.addAll((Collection<Object>)object);
        }
        object2 = null;
        for (n = 0; n < this.belv.size(); ++n) {
            object2 = (String)this.belv.get(n);
            if (object2 == null) continue;
            list2.add(new lqo((String)object2));
        }
        list2 = this.aet(list2);
        n = list2.size();
        ++n;
        nhv.aav(0, "spenefett.io.xml.SFUniqueFileFinder", "creatfindFilesForObject() : **DONE** Found [" + list2.size() + "] files!");
        return list2;
    }

    private List aet(List arrayList) {
        HashSet hashSet = new HashSet(arrayList);
        arrayList = new ArrayList(hashSet);
        Collections.sort(arrayList);
        return arrayList;
    }

    private List aar(SFObject sFObject) {
        ArrayList arrayList = ner.rzj();
        if (sFObject != null) {
            int n = sFObject.getObjectType();
            switch (n) {
                case 51: {
                    String[] stringArray = ((dvp)sFObject).jua();
                    for (int i = 0; i < stringArray.length; ++i) {
                        arrayList.add(this.belb + stringArray[i]);
                    }
                    nhv.aav(0, this.getClass().getName(), "getExtraObjectData() : GOT [" + stringArray.length + "] CLOUDs !!\n\n\n");
                    break;
                }
                case 60: {
                    nhv.aav(0, "spenefett.io.xml.SFUniqueFileFinder", "getExtraObjectData() : \n\n\nGOT LOGICOBJECT_DESCRIPTION\n\n\n");
                    Object object = sFObject.getObjectDescriptionFilename();
                    if (object == null || ((String)object).equals("") || ((String)object).equals("n/a")) break;
                    object = this.belt + "xml-files/object/logicobject/" + (String)object;
                    arrayList.add(object);
                    break;
                }
            }
        }
        return arrayList;
    }

    private List qmo() {
        pxj pxj2 = new pxj();
        List list = pxj2.aco(new lqo(this.bell));
        if (list != null) {
            for (int i = 0; i < list.size(); ++i) {
                nhv.aav(0, this.getClass().getName(), "copyEngineFiles() : Engine SFFile =" + String.valueOf(list.get(i)));
            }
        } else {
            nhv.aav(4, this.getClass().getName(), "copyEngineFiles() : FileList for Dump was null!");
        }
        return list;
    }

    private boolean bfk(String string) {
        String string2 = lqq.bfj(string);
        if (!(string2 = string2.toLowerCase()).startsWith(this.bejv)) {
            return false;
        }
        return Pattern.matches(this.axy, string2 = string2.substring(this.bejv.length()));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void aeu(List list) {
        if (list instanceof ArrayList) {
            ArrayList arrayList = (ArrayList)((ArrayList)list).clone();
            if (arrayList.isEmpty()) return;
            Iterator iterator = arrayList.iterator();
            Object e = iterator.next();
            iterator.remove();
            Object object = null;
            int n = 1;
            while (iterator.hasNext()) {
                object = iterator.next();
                if (!object.equals(e)) continue;
                iterator.remove();
                ++n;
            }
            nhv.aav(0, "spenefett.io.xml.SFUniqueFileFinder", "findDuplicateObjectCount() : Found [" + n + "] references to [" + String.valueOf(e) + "]");
            if (arrayList.isEmpty()) return;
            this.aeu(arrayList);
            return;
        } else {
            nhv.aav(5, "spenefett.io.xml.SFUniqueFileFinder", "findDuplicateObjectCount() : Cannot fint DUPE-COUNT. Only ArrayList objects supported!");
        }
    }
}

