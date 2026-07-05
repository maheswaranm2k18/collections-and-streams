import java.util.Stack;

public class InfixToPostfix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String expression = "a+b*(c^d-e)^(f+g*h)-i";
		System.out.println(infixToPostfix(expression));

	}

	private static String infixToPostfix(String expression) {
		// TODO Auto-generated method stub
		Stack<Character> postfixStack = new Stack<>();
		String result = "";
		int length = expression.length();
		for(int i = 0; i < length; i++) {
			if(Character.isAlphabetic(expression.charAt(i)) || Character.isDigit(expression.charAt(i)))
			{
				result += expression.charAt(i);
			}
			else if(expression.charAt(i) == '(')
			{
				postfixStack.push(expression.charAt(i));
			}
			else if(expression.charAt(i) == ')')
			{
				while(!postfixStack.isEmpty() && postfixStack.peek() != '(') {
					result += postfixStack.peek();
					postfixStack.pop();
				}
				postfixStack.pop();
			}
			else
			{
				while(!postfixStack.isEmpty() && priority(expression.charAt(i)) <= priority(postfixStack.peek())) {
					result += postfixStack.peek();
					postfixStack.pop();
				}
				postfixStack.push(expression.charAt(i));
			}
		}
		while(!postfixStack.isEmpty()) {
			if(postfixStack.peek() == '(') {
				result = "Invalid Expression";
			}
			else {
				result += postfixStack.peek();
				postfixStack.pop();
			}
		}
		return result;
	}

	private static int priority(Character peek) {
		// TODO Auto-generated method stub
		switch(peek) {
		case '+':
		case '-':
			return 1;
		case '*':
		case '/':
			return 2;
		case '^':
			return 3;
		}
		return -1;
	}

}
