public class vowel {
    public static void main(String[] args){
        String Str="yashika";
        int consonant=0;
        int vowel=0; 
        for(int i=0;i<Str.length();i++){
            char ch=Str.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                 vowel++;
            }
            else{
                consonant++;
            }
        }
        System.out.println("vowels: "+vowel);
        System.out.println("constants: "+consonant);
        
    }
}
 