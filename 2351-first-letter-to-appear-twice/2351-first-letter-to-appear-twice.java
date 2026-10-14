class Solution {
    public char repeatedCharacter(String s) {
        char c =' ';
        for(int i=0;i<s.length();i++){
              int count =0;
        for(int j=0;j<i;j++){
        if(s.charAt(i)==s.charAt(j)){
            count++;
        }
        }
        if(count==1){
            c =s.charAt(i);
            break;
        }
        }
        return c;
        
    }
}