import java.util.Stack;

public class PostfixToPrefix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String expression = "abc/-ak/l-*";
		System.out.println(postTopre(expression));

	}

	private static String postTopre(String expression) {
		// TODO Auto-generated method stub
		Stack<String> postfixStack = new Stack<>(); 
		String result = "";
		int length = expression.length();
		for(int i = 0; i < length; i++) {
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
				result =  expression.charAt(i) + op2 + op1;
				postfixStack.push(result);
			}
		}
		return result;
	}

}
