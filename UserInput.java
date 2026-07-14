import java.io.IOException;
public class UserInput{
    public String printAnswer(String answer){
        String store="";
        for(int i=0;i<answer.length();i++){
            store+=answer.charAt(i);
            if(answer.charAt(i)=='.' || answer.charAt(i)=='!' || answer.charAt(i)=='?'){
                store+="\n";
            }
        }
        return store;
    }
    public String simplifyQuestion(String str){
        String s="";
        String s1[]=str.split(" ");
        String useless[] = {
            "what", "who", "where", "when", "why", "how",
            "is", "are", "am", "was", "were", "be", "been", "being",
            "do", "does", "did",
            "can", "could", "shall", "should", "will", "would",
            "may", "might", "must",
            "the", "a", "an",
            "of", "to", "in", "on", "at", "by", "for", "from", "with",
            "about", "into", "through", "during", "before", "after",
            "above", "below", "between", "under", "over",
            "and", "or", "but",
            "this", "that", "these", "those",
            "it", "its", "their", "his", "her", "our", "your",
            "me", "my", "mine", "you", "we", "they", "them",
            "tell", "explain", "define", "describe"
        };
        int j=0;
        for(int i=0;i<s1.length;i++){
            for( j=0;j<useless.length;j++){
                if(s1[i].equalsIgnoreCase(useless[j])){
                    break;
                }
            }
            if(j==useless.length){
                s+=s1[i]+" ";
            }
        }
        return s.trim();
    }
    public void question(){
        System.out.println("Hi  User. BLackBot v1 is here to answer every question of yours");
        java.util.Scanner gc =new java.util.Scanner(System.in);
        while(true){
            System.out.println("You can end the chat anytime by typing \"exit\". Otherwise, feel free to ask me anything—I’ll be happy to answer your questions.");
            String str=gc.nextLine();
            str=simplifyQuestion(str);
            MemoryFile exists =new MemoryFile();
            MemoryReader read= new MemoryReader();
            SearchEngine engine= new SearchEngine();
            if(str.toLowerCase().equals("exit")){
                break;
            }
            try{
                exists.initializeStorage();
                if(read.memoryReader(str)){
                    continue;
                }
                else{
                    String search=engine.google(str);
                    exists.MemoryWriter(str);
                    System.out.println(printAnswer(search));
                    exists.MemoryWriter(search);
                }
            }
            catch(IOException e){
                System.out.println("Sorry! An error was caused");
                //e.printStackTrace();
            }
        }
    }
}