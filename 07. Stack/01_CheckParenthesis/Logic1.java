/*
20. Valid Parentheses
Solved
Easy
Topics
premium lock icon
Companies
Hint
Given a string s containing just the characters '(', ')', '{', '}', '[' and ']', determine if the input string is valid.

An input string is valid if:

Open brackets must be closed by the same type of brackets.
Open brackets must be closed in the correct order.
Every close bracket has a corresponding open bracket of the same type.
*/
/*
Solution:
- Traverse the string character by character.
- If it is an opening bracket ((, [, {), push it onto the stack.
- If it is a closing bracket (), ], }):
- Check if the stack is empty → if yes, return False.
- Otherwise, pop from the stack and ensure the popped element matches the type of closing bracket.
- If not matching, return False.
- At the end, if the stack is empty, return True; otherwise, False.
*/

import java.util.*;
import java.util.Set;

public class Logic1 {

    public static void main(String ar[]) {
        System.out.println(isValid("{[()[]]}"));
        System.out.println(isValid("{[()[]}"));
    }

    /*
        I should check stack.isEmpty() after each Character. took 4 ms
    */
    public static boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            if (!stack.isEmpty() && s.charAt(i) == ')' && stack.get(stack.size() - 1) == '(') {
                stack.pop();
            } else if (!stack.isEmpty() && s.charAt(i) == '}' && stack.get(stack.size() - 1) == '{') {
                stack.pop();
            } else if (!stack.isEmpty() && s.charAt(i) == ']' && stack.get(stack.size() - 1) == '[') {
                stack.pop();
            } else {
                stack.push(s.charAt(i));
            }

        }
        return stack.isEmpty();
    }
    /*
        we can further opitmize the code
        */
    public static boolean isValid2(String s) {
        Stack<Character> stack = new Stack<>();
        for(int i=0; i < s.length(); i++){
           
            if(s.charAt(i) == ')' || s.charAt(i) == '}' || s.charAt(i) == ']' ){

                if(stack.isEmpty()){
                    return false;
                }

                if(s.charAt(i) == ')' && stack.get(stack.size()-1) == '('){
                    stack.pop();
                }else
                if(s.charAt(i) == '}' && stack.get(stack.size()-1) == '{'){
                    stack.pop();
                }else
                if(s.charAt(i) == ']' && stack.get(stack.size()-1) == '['){
                    stack.pop();
                }else{
                    return false;
                }
            }
            else{
                stack.push(s.charAt(i)); 
            }
            
        }
        return stack.isEmpty();
    }

    /*
        further optimized code. took 2 ms
    */
    public static boolean isValid3(String s) {
        Stack<Character> stack = new Stack<>();
        for (char ch : s.toCharArray()) {
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if (ch == ')' && top != '(') {
                    return false;
                }
                if (ch == ']' && top != '[') {
                    return false;
                }
                if (ch == '}' && top != '{') {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
