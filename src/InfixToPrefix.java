import java.util.Stack;

public class InfixToPrefix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String expression = "(x+y*z/w+u)";
		String reverseExpression = reverse(expression);
		System.out.println(reverseExpression);
		Stack<Character> prefixStack = new Stack<>();
		String result = "";
		for(int i = 0; i < reverseExpression.length(); i++) {
			if(Character.isAlphabetic(reverseExpression.charAt(i)) || Character.isDigit(reverseExpression.charAt(i))) {
				result += reverseExpression.charAt(i);
			}
			else if(reverseExpression.charAt(i) == '(') {
				prefixStack.push(reverseExpression.charAt(i));
			}
			else if(reverseExpression.charAt(i) == ')') {
				while(!prefixStack.isEmpty() && prefixStack.peek() != '(') {
					result += prefixStack.peek();
					prefixStack.pop();
				}
				prefixStack.pop();
			}
			else
			{
				while(!prefixStack.isEmpty() && priority(expression.charAt(i)) <= priority(prefixStack.peek())) {
					result += prefixStack.peek();
					prefixStack.pop();
				}
				prefixStack.push(expression.charAt(i));
			}
		}
		while(!prefixStack.isEmpty()) {
			if(prefixStack.peek() == '(') {
				result = "Invalid Expression";
			}
			else {
				result += prefixStack.peek();
				prefixStack.pop();
			}
		}
		System.out.println(result);
		reverseExpression = reverse(result);
		System.out.println(reverseExpression);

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
	
	public static String reverse(String expression) {
		String reverseExpression = "";
		for(int i = expression.length()-1; i >= 0; i--) {
			if(expression.charAt(i) == '(') {
				reverseExpression += ')';
			}
			else if(expression.charAt(i) == ')') {
				reverseExpression += '(';
			}
			else {
				reverseExpression += expression.charAt(i);
			}
		}
		return reverseExpression;
	}

}
