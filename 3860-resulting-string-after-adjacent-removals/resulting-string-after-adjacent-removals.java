class Solution {
    public String resultingString(String s) {
        if(s.length() < 2)return s;
        Stack<Character> sk = new Stack<>();
        int top = 0;
        for(int i=0;i<s.length();i++){
                if(!sk.isEmpty()){
                    top = sk.peek() - 'a';
                }
                int curr = s.charAt(i) - 'a';
                if(!sk.isEmpty() && top == curr - 1  ||!sk.isEmpty() && top - 1 == curr){
                    sk.pop();
                }else if(!sk.isEmpty() && top == 0 && curr == 25 ||!sk.isEmpty() && top == 25 && curr == 0){
                    sk.pop();
                }else{
                    sk.push(s.charAt(i));
                }
        }
        StringBuilder sb = new StringBuilder();
        while(!sk.isEmpty()){
            sb.append(sk.pop());
        }
        return sb.reverse().toString();
    }
}