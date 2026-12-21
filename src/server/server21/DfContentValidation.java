import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;


public final class DfContentValidation {
    private static List<String> input;
    private static final List<String> results=new ArrayList<String>();
    private static int cursor,failures;
    private static long next;
    private static boolean done;
    private static hdl factory;
    public static void tick()throws Exception {
        String configured=System.getProperty("dfhost.contentAudit.file");
        if(configured==null || done || System.currentTimeMillis()<next)return;
        next=System.currentTimeMillis()+100;
        if(jej.gcl==null || jej.gcl.bx(bvd.cWR.getOSGUID())==null)return;
        File file=new File(configured).getCanonicalFile();
        File state=new File(System.getProperty("dfhost.worldEdit.file")).getCanonicalFile().getParentFile();
        if(!file.getPath().startsWith(state.getPath()+File.separator))throw new IllegalArgumentException("Content audit must be inside isolated state");
        if(input==null){
            if(!file.isFile())return;
            if(file.length()>1048576)throw new IllegalArgumentException("Content audit input too large");
            input=Files.readAllLines(file.toPath(),StandardCharsets.UTF_8);
            if(input.size()>4096)throw new IllegalArgumentException("Content audit is limited to 4096 resources");
            results.add("name\ttype\tresult\tmodel");factory=new hdl(true);
        }
        for(int end=Math.min(cursor+2,input.size());cursor<end;cursor++){
            String name="invalid",status="OK",model="";int type=0;
            try{
                String[] fields=input.get(cursor).split("\t",-1);
                if(fields.length!=2 || fields[0].length()>128 || !fields[0].startsWith("r_"))throw new IllegalArgumentException("Invalid audit row");
                name=fields[0];type=Integer.parseInt(fields[1]);
                if(type<=0 || hsj.bvJ().getType(name)!=type)throw new IllegalStateException("Catalog identity mismatch");
                gcu object=factory.E(type,true);
                if(object instanceof htk && !hsj.bwn().containsKey(new ckn(
                    spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT,131)))
                    throw new IllegalStateException("Nexus public state replication definition is missing");
                if(object==null || object.br()!=type || object.baX()==null)throw new IllegalStateException("Resource factory did not create an exact typed object/mesh");
                if("roa64".equals(System.getProperty("dfhost.clientProfile"))&&name.startsWith("r_Pet ")){
                    if(!(object instanceof cgv)||object instanceof beo)throw new IllegalStateException("Pet must create a native monster body, not an item/player");
                    if(!hsj.bwl().containsKey(type))keo.qg(name);
                    auo info=(auo)hsj.bwl().get(type);csg loot=(csg)hsj.bwv().get(type);
                    if(info==null||!info.isValid()||!info.EH().isEmpty())throw new IllegalStateException("Pet has missing/non-passive monster metadata");
                    if(loot==null||loot.dYz!=null&&!loot.dYz.isEmpty()||loot.dYA!=null&&!loot.dYA.isEmpty())
                        throw new IllegalStateException("Pet must have a valid empty loot/skinning container");
                }
                if("roa64".equals(System.getProperty("dfhost.clientProfile"))&&type>=905570&&type<=905574)
                    DfTalismanCombatValidation.verify();
                if("roa64".equals(System.getProperty("dfhost.clientProfile"))&&object.aup().js(9856)!=null){
                    for(int attribute:new int[]{9856,1104,416,448,464}){
                        dsy actual=object.aup().js(attribute);if(actual==null)continue;
                        if(!(actual instanceof efr)||Float.compare(((efr)actual).OX(),lft.cg(type,attribute))!=0)
                            throw new IllegalStateException("Food resource and cached native attribute disagree: "+attribute);
                    }
                }
                if("roa64".equals(System.getProperty("dfhost.clientProfile"))&&object.aup().js(2748)!=null){
                    if(!hsj.bvJ().isDescendant(type,lft.lam))throw new IllegalStateException("Permanent-stat consumable outside elixir hierarchy");
                    for(int attribute:new int[]{2748,1104,160,176,192,208,224,240}){
                        dsy actual=object.aup().js(attribute);if(actual==null)continue;
                        if(!(actual instanceof efr)||Float.compare(((efr)actual).OX(),lft.cg(type,attribute))!=0)
                            throw new IllegalStateException("Elixir resource and cached native attribute disagree: "+attribute);
                    }
                    DfRoa64ElixirValidation.verify(object);
                }
                if("roa64".equals(System.getProperty("dfhost.clientProfile"))&&object.aup().js(10384)!=null){
                    dsy binding=object.aup().js(10384);
                    if(!(binding instanceof biu))throw new IllegalStateException("Manual skill binding must be an integer");
                    int skill=((biu)binding).NS();
                    if(skill<=0||hsj.bvK().getName(skill)==null)throw new IllegalStateException("Manual references an unknown skill");
                    fln wire=gsr.xr(type);
                    if(wire==null)throw new IllegalStateException("Manual has no inventory subscription");
                    for(int[] attributes:new int[][]{wire.ggS,wire.ggT}){
                        boolean found=false;if(attributes!=null)for(int attribute:attributes)if(attribute==10384)found=true;
                        if(!found)throw new IllegalStateException("Manual binding missing from inventory replication");
                    }
                }
                if("roa64".equals(System.getProperty("dfhost.clientProfile"))&&type>=905613&&type<=905621){
                    cex metadata=(cex)hsj.bvJ().pi(type);
                    if(metadata.zr()!=spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes.LAYER_CAPE)
                        throw new IllegalStateException("Cape assigned to the wrong equipment layer");
                    efr durability=object.aup().jt(1232);
                    if(durability==null||durability.OX()!=lft.cg(type,1234))throw new IllegalStateException("Cape durability differs from native cache");
                    fln subscription=gsr.xr(type);
                    boolean replicated=false;if(subscription!=null&&subscription.ggT!=null)for(int attribute:subscription.ggT)if(attribute==1232)replicated=true;
                    if(!replicated)throw new IllegalStateException("Cape durability missing from inventory replication");
                    for(String race:new String[]{"Alfar","Dwarf","Human","Mahirim","Mirdain","Ork"})
                        for(String gender:new String[]{"Female","Male"}){
                            int body=hsj.bvJ().getType("r_"+race+" "+gender);
                            Map appearances=body<=0?null:hsj.AL(body);
                            kzt appearance=appearances==null?null:(kzt)appearances.get(new irl(type));
                            if(appearance==null||appearance.cjh()==null||appearance.cjh().length==0)
                                throw new IllegalStateException("Cape missing from loaded paperdoll map: "+race+" "+gender);
                        }
                }
                if("roa64".equals(System.getProperty("dfhost.clientProfile"))&&type==100947){
                    if(((cex)hsj.bvJ().pi(type)).zr()!=spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes.LAYER_RIGHT_EAR)
                        throw new IllegalStateException("Frozen Dragon Tear Earrings assigned to wrong layer");
                    for(String statName:new String[]{"Slashing Protection","Cold Protection","Fire Protection"}){
                        boolean found=false;float expected=statName.equals("Fire Protection")?-5:statName.equals("Cold Protection")?6:4;
                        for(Object raw:object.aup().getAttributeMap().values()){
                            dsy attribute=(dsy)raw;if(!statName.equals(attribute.getName()))continue;
                            if(!(attribute instanceof efr)||((efr)attribute).OX()!=expected||lft.cg(type,attribute.getType())!=expected)
                                throw new IllegalStateException("Native earring protection/penalty lost: "+statName);
                            found=true;
                        }
                        if(!found)throw new IllegalStateException("Missing native earring protection: "+statName);
                    }
                }
                if(name.equals("r_Ork Male")&&"roa64".equals(System.getProperty("dfhost.clientProfile"))){
                    if(!(object instanceof beo))throw new IllegalStateException("Expected native player body template");
                    beo body=(beo)object;kna inventory=body.eR()==null?null:body.eR().rK();
                    Object layer=spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes.valueOf("LAYER_RUNE_BOOK");
                    if(!(inventory instanceof jua)||!((jua)inventory).bUF().containsKey(layer))
                        throw new IllegalStateException("Player template lacks its talisman equipment layer");
                }
                model=String.valueOf(object.baX().getFileName());
                if(model.length()==0 || model.equalsIgnoreCase("null"))throw new IllegalStateException("Missing resource model");

            }catch(Exception error){failures++;status="FAIL: "+error.getClass().getSimpleName()+": "+String.valueOf(error.getMessage()).replace('\t',' ').replace('\n',' ');}
            catch(LinkageError error){failures++;status="FAIL: "+error.getClass().getSimpleName()+": "+String.valueOf(error.getMessage()).replace('\t',' ').replace('\n',' ');}
            results.add(name+"\t"+type+"\t"+status+"\t"+model);
        }
        if(cursor==input.size()){
            Path report=file.toPath().resolveSibling("content-audit-result.tsv");
            Path temp=Files.createTempFile(state.toPath(),"content-audit-",".tmp");
            try{Files.write(temp,results,StandardCharsets.UTF_8);Files.move(temp,report,StandardCopyOption.ATOMIC_MOVE,StandardCopyOption.REPLACE_EXISTING);}
            finally{Files.deleteIfExists(temp);}
            done=true;factory=null;
            dfhost.HostBridge.hostLog("content-audit: factory validation completed "+input.size()+" resources; failures="+failures+"; no world objects registered");
        }
    }
}
