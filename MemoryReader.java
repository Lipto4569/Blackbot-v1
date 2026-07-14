import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
public class MemoryReader
{
    public boolean search(String str,String question){
        if (question == null || str==null) {
            return false;
        }
        String s1[]= str.split(" ");
        String s2[]=question.split(" ");
        int counter=0;
        for(int i=0;i<s2.length;i++){
            for(int j=0;j<s1.length;j++){
                if(s1[j].equals(s2[i])){
                    counter++;
                }
            }
        }
        if(counter==s1.length){
            return true;
        }
        else{
            return false;
        }
    }
    public boolean memoryReader(String str) throws IOException{
        FileReader file=new FileReader("Storage.txt");
        BufferedReader buff=new BufferedReader(file);
        String line =buff.readLine();
        UserInput input=new UserInput();
        while(line!=null){
            String time=buff.readLine();
            String answer=buff.readLine();
            String answertime=buff.readLine();
            if(search(str,line)){
                System.out.println(input.printAnswer(answer));
                return true;
            }
            line=buff.readLine();
        }
        return false;
    }
}