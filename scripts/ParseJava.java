import java.nio.file.*;
import java.util.*;
import javax.tools.*;
import com.sun.source.util.JavacTask;
public class ParseJava {
 public static void main(String[] args) throws Exception {
  var compiler=ToolProvider.getSystemJavaCompiler();
  var diagnostics=new DiagnosticCollector<JavaFileObject>();
  try(var manager=compiler.getStandardFileManager(diagnostics,null,null);var paths=Files.walk(Path.of(args[0]))) {
   var files=paths.filter(p->p.toString().endsWith(".java")).map(Path::toFile).toList();
   var task=(JavacTask)compiler.getTask(null,manager,diagnostics,List.of("-proc:none"),null,manager.getJavaFileObjectsFromFiles(files));
   task.parse();
   for(var d:diagnostics.getDiagnostics()) if(d.getKind()==Diagnostic.Kind.ERROR) throw new AssertionError(d);
   System.out.println("PASS: Java syntax parsed for "+files.size()+" source files. Symbol/API resolution was not tested.");
  }
 }
}
