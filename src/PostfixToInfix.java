import java.util.Stack;

public class PostfixToInfix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String expression = "ab*c+";
		System.out.println(getInfix(expression));

	}

	private static String getInfix(String expression) {
		// TODO Auto-generated method stub
		int length = expression.length();
		String result = "";
		Stack<String> infixStack = new Stack<>();
		for(int i = 0; i < length; i++) {
			if(Character.isAlphabetic(expression.charAt(i)) || Character.isDigit(expression.charAt(i))) {
				infixStack.push(expression.charAt(i)+"");
			}
			else {
				String op1 = infixStack.peek();
				infixStack.pop();
				String op2 = infixStack.peek();
				infixStack.pop();
				infixStack.push("(" + op2 + expression.charAt(i)+"" + op1 + ")");
			}
		}
		return infixStack.peek();
	}

}
