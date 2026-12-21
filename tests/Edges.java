import java.nio.file.*;
import java.lang.invoke.*;
import java.util.*;
import jdk.internal.org.objectweb.asm.*;
class Edges extends ClassVisitor{
 static Set<String> owners=new HashSet<>();
 static int checked;
 String current;
 Edges(){super(Opcodes.ASM8);}
 public MethodVisitor visitMethod(int a,String n,String desc,String sig,String[] ex){
 return new MethodVisitor(Opcodes.ASM8){
 public void visitMethodInsn(int op,String owner,String name,String descriptor,boolean itf){
 if(!owners.contains(owner))return;
 try{
 var target=Class.forName(owner.replace('/','.'),false,Edges.class.getClassLoader());
 var type=MethodType.fromMethodDescriptorString(descriptor,Edges.class.getClassLoader());
 if(name.equals("<init>"))target.getDeclaredConstructor(type.parameterArray());
 else {
 var c=target;
 while(true){try{c.getDeclaredMethod(name,type.parameterArray());break;}catch(NoSuchMethodException e){c=c.getSuperclass();if(c==null){target.getMethod(name,type.parameterArray());break;}}}
 }
 checked++;
 }catch(Exception e){throw new AssertionError(current+" "+e,e);}
 }
 };}
 public static void main(String[] args)throws Exception{
 var root=Path.of(args[0]);var paths=Files.walk(root).filter(x->x.toString().endsWith(".class")).toList();
 for(var p:paths)owners.add(new ClassReader(Files.readAllBytes(p)).getClassName());
 for(var p:paths){var v=new Edges();v.current=p.getFileName().toString();new ClassReader(Files.readAllBytes(p)).accept(v,0);}
 System.out.println("edges "+checked);
 }
}
