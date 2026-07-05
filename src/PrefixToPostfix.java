import java.util.Stack;

public class PrefixToPostfix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String expression = "*-a/bc-/akl";
		System.out.println(preTopost(expression));

	}

	private static String preTopost(String expression) {
		// TODO Auto-generated method stub
		Stack<String> postfixStack = new Stack<>(); 
		String result = "";
		int length = expression.length();
		for(int i = length-1; i >= 0; i--) {
			if(Character.isAlphabetic(expression.charAt(i)) || Character.isDigit(expression.charAt(i))) {
				postfixStack.push(expression.charAt(i)+"");
			}
			else {
				String op1 = 
//						postfixStack.peek();
				postfixStack.pop();
				String op2 = 
//						postfixStack.peek();
				postfixStack.pop();
				result =  op1 + op2 + expression.charAt(i);
				postfixStack.push(result);
			}
		}
		return result;
	}

}
