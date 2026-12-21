import jdk.internal.org.objectweb.asm.*;
import java.nio.file.*;
class OptionalTypes implements Opcodes {
 public static void main(String[] args)throws Exception{
  var path=Path.of(args[0]);
  var r=new ClassReader(Files.readAllBytes(path));
  var w=new ClassWriter(r,0);
  int[] count={0};
  r.accept(new ClassVisitor(ASM8,w){
   public MethodVisitor visitMethod(int access,String name,String desc,String sig,String[] ex){
    return new MethodVisitor(ASM8,super.visitMethod(access,name,desc,sig,ex)){
     boolean table;
     public void visitMethodInsn(int op,String owner,String n,String d,boolean itf){
      if(n.equals("defaultTypeTable"))table=true;
      if(table&&n.equals("read")&&owner.equals("DfStaticObjects")){
       table=false;count[0]++;
       var present=new Label();var end=new Label();
       visitInsn(DUP);
       super.visitMethodInsn(INVOKEVIRTUAL,"java/io/File","isFile","()Z",false);
       visitJumpInsn(IFNE,present);
       visitInsn(POP);visitInsn(ICONST_0);visitIntInsn(NEWARRAY,T_BYTE);visitJumpInsn(GOTO,end);
       visitLabel(present);super.visitMethodInsn(op,owner,n,d,itf);visitLabel(end);
      }else super.visitMethodInsn(op,owner,n,d,itf);
     }
    };
   }
  },0);
  if(count[0]!=1||r.readShort(6)>50)throw new IllegalStateException("Unexpected static table reader "+r.readShort(6));
  Files.write(path,w.toByteArray());
 }
}
