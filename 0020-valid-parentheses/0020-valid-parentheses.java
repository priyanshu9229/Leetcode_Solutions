// class Solution {
//     public boolean isValid(String s) {
//         Stack<Character> stack = new Stack<>();
//         for (char ch : s.toCharArray()) {
//             if (ch == '(' || ch == '[' || ch == '{') {
//                 stack.push(ch);
//             } else {
//                 if (stack.isEmpty()) {
//                     return false;
//                 }
//                 char top = stack.pop();
//                 if (ch == ')' && top != '(') {
//                     return false;
//                 }
//                 if (ch == ']' && top != '[') {
//                     return false;
//                 }
//                 if (ch == '}' && top != '{') {
//                     return false;
//                 }
//             }
//         }
//         return stack.isEmpty();
//     }
// }

class Solution {
    public boolean isValid(String s) {
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='('||ch=='['||ch=='{'){
                st.push(ch);
            }
            else{
                if(st.isEmpty()) return false;
                if(ch==')'&&st.pop()!='(') return false;
                if(ch==']'&&st.pop()!='[') return false;
                if(ch=='}'&&st.pop()!='{') return false;
            }
        }
        return st.isEmpty();
    }
}