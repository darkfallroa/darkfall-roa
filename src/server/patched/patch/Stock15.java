import jdk.internal.org.objectweb.asm.*;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;
class Stock15 implements Opcodes {
 static Set<String> keep=Set.of(("ActionBarLayout ActionBars HudDrag ChatStyle CombatHud ArrowVisual SpellMissiles BootLoading LoadingFrame FirstUseWarmup CraftingExitState InventoryScroll InventoryStack StackQueue MeleeRepeat MonsterGait RawMouse RayContact RenderReuse UiPersistence VendorSafety").split(" "));
 static boolean remove(String owner){return owner.startsWith("Local")&&!keep.contains(owner.substring(5).split("[$]")[0]);}
 static Set<String> mixed=Set.of("cgc","cho","cuv","SFActiveSkill","SFComponentInventory","SFGuiManagerDarkfall","SFGamelogicActionHandler","LocalUiPersistence","LocalInventoryScroll");
 public static void main(String[] args)throws Exception{
  Path root=Path.of(args[0]),ui=root.resolve("ui-overrides");
  try(var jar=new ZipFile(root.resolve("client-api.jar").toFile());var paths=Files.walk(ui)){
   for(Path p:paths.filter(t->t.toString().endsWith(".class")).toList()){
    String name=ui.relativize(p).toString().replace('\\','/'),simple=p.getFileName().toString().replace(".class","");
    if(remove(simple)||simple.startsWith("LocalChatStyle$")&&!simple.endsWith("$LegacyBarsToggle")||simple.startsWith("LocalCombatHud$")){Files.delete(p);continue;}
    byte[] data=Files.readAllBytes(p);
    ClassReader r=new ClassReader(data);
    ClassWriter w=new ClassWriter(0);
    boolean[] changed={false};
    r.accept(new ClassVisitor(ASM8,w){
     public MethodVisitor visitMethod(int a,String n,String desc,String signature,String[] ex){
      return new MethodVisitor(ASM8,super.visitMethod(a,n,desc,signature,ex)){
       public void visitMethodInsn(int op,String owner,String method,String sig,boolean itf){
        if(!remove(owner)){super.visitMethodInsn(op,owner,method,sig,itf);return;}
        changed[0]=true;
        if(!mixed.contains(simple))return;
        if(op!=INVOKESTATIC)throw new IllegalArgumentException(simple+owner);
        System.out.println(simple+" "+owner+"."+method);
        if(method.equals("restart")){visitInsn(POP);return;}
        if(method.equals("select")){visitInsn(SWAP);visitInsn(POP);return;}
        if(method.equals("footprint")){super.visitMethodInsn(INVOKEVIRTUAL,"ipi","ovv","()Lspenefett/util/SFRectangle;",false);return;}
        Type[] types=Type.getArgumentTypes(sig);
        for(int i=types.length-1;i>=0;i--)visitInsn(types[i].getSize()==2?POP2:POP);
        switch(Type.getReturnType(sig).getSort()){
         case Type.VOID:break;
         case Type.BOOLEAN:visitInsn(method.equals("visible")?ICONST_1:ICONST_0);break;
         case Type.OBJECT:visitInsn(ACONST_NULL);break;
         default:throw new IllegalArgumentException(sig);
        }
       }
      };
     }
    },0);
    if(changed[0]||Set.of("hsr","hpj","dhk","qii","qkv","qub","qyi","SFManagerForCharacter","ipi").contains(simple)){
     if(mixed.contains(simple))Files.write(p,w.toByteArray());
     else {var e=jar.getEntry(name);if(e==null)throw new IllegalStateException(name);Files.write(p,jar.getInputStream(e).readAllBytes());}
    }
   }
  }
 }
}
