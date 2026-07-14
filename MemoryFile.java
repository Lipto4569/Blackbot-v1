import java.io.File;
import java.io.IOException;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class MemoryFile{
    public void  MemoryWriter(String str) throws IOException{
        File file=new File("Storage.txt");
        FileWriter write=new FileWriter(file,true);
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        BufferedWriter buff=new BufferedWriter(write);
        buff.write(str+"\n"+LocalDateTime.now().format(format)+"\n");
        buff.close();
    }
    public void initializeStorage() throws IOException{
        File file=new File("Storage.txt");
        if(!file.exists()){
            file.createNewFile();
        }
    }
}