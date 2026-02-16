package byweekly;

public class RearrangeWordsInSentence {

    public static void main(String[] args) {
        String Sentence = "LeetCode makes me Happy";
        Sentence = Sentence.toLowerCase();
        String[] words= Sentence.split(" ");

        for (int i=0;i< words.length-1;i++){
            for(int j=0;j< words.length-1;j++){
                if(words[j].length()>words[j+1].length()){
                    String temp=words[j];
                    words[j]=words[j+1];
                    words[j+1]=temp;
                }
            }
        }
        words[0]=Character.toUpperCase(words[0].charAt(0))+words[0].substring(1);
        String result="";
        for(int i=0;i< words.length;i++){
            result+=words[i];
            if(i != words.length-1){
                result+=" ";
            }
        }
        System.out.println(result);
    }
}
