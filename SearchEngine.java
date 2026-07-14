import java.net.URL;
import java.net.HttpURLConnection;
import java.net.URI;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.BufferedWriter;
import java.io.FileWriter;

public class SearchEngine
{
    public String extract(String line){
        String store="";
        int start = line.indexOf("\"extract\":\"");
        if(start==-1){
            return "";
        }
        for(int i=start+"\"extract\":\"".length();i<line.length();i++){
            store=store+line.charAt(i);
            if(store.endsWith("\",")){
                break;
            }
        }
        return store.replaceAll("\",","");
    }
    public String address(String str){
        String address="https://en.wikipedia.org/api/rest_v1/page/summary/";
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)== ' '){
                address+="_";
            }
            else if(Character.isLetterOrDigit(str.charAt(i))){
                address+=str.charAt(i);
            }
            else{
                
            }
        }
        return address;
    }
    public String google(String str) throws IOException{
        str=address(str);
        URL url=new URL(str);
        HttpURLConnection connect= (HttpURLConnection) url.openConnection();
        connect.setRequestMethod("GET");
        connect.setRequestProperty(
            "User-Agent",
            "Mozilla/5.0"
        );
        connect.connect();
        String line="";
        InputStream input = connect.getInputStream();
        InputStreamReader reader = new InputStreamReader(input);
        BufferedReader buff = new BufferedReader(reader);
        if(connect.getResponseCode()==200){
            System.out.println("Your Answer is loading...");
        }
        while((line = buff.readLine()) != null){
            String answer=extract(line);
            if(!answer.equals("")){
                buff.close();
                connect.disconnect();
                return answer;
            }
        }
        buff.close();
        connect.disconnect();
        return "Answer not found";
    }
}