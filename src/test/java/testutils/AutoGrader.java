package testutils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import com.github.javaparser.JavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.expr.MethodCallExpr;

public class AutoGrader {

	// Test if the code correctly implements recursion methods
	public boolean testRecursionMethods(String filePath) throws IOException {
		System.out.println("Starting testRecursionMethods with file: " + filePath);

		File participantFile = new File(filePath); // Path to participant's file
		if (!participantFile.exists()) {
			System.out.println("File does not exist at path: " + filePath);
			return false;
		}

		FileInputStream fileInputStream = new FileInputStream(participantFile);
		JavaParser javaParser = new JavaParser();
		CompilationUnit cu;
		try {
			cu = javaParser.parse(fileInputStream).getResult()
					.orElseThrow(() -> new IOException("Failed to parse the Java file"));
		} catch (IOException e) {
			System.out.println("Error parsing the file: " + e.getMessage());
			throw e;
		}

		System.out.println("Parsed the Java file successfully.");

		// Flags to check presence and calls of specific methods
		boolean hasCalculateFactorial = false;
		boolean hasCalculateFibonacci = false;
		boolean hasCalculateSum = false;
		boolean hasReverseString = false;

		boolean calledCalculateFactorial = false;
		boolean calledCalculateFibonacci = false;
		boolean calledCalculateSum = false;
		boolean calledReverseString = false;

		// Check for method declarations
		for (MethodDeclaration method : cu.findAll(MethodDeclaration.class)) {
			String methodName = method.getNameAsString();
			// Check for presence of methods
			if (methodName.equals("calculateFactorial")) {
				hasCalculateFactorial = true;
			} else if (methodName.equals("calculateFibonacci")) {
				hasCalculateFibonacci = true;
			} else if (methodName.equals("calculateSum")) {
				hasCalculateSum = true;
			} else if (methodName.equals("reverseString")) {
				hasReverseString = true;
			}
		}

		// Check for method calls
		for (MethodCallExpr methodCall : cu.findAll(MethodCallExpr.class)) {
			String methodName = methodCall.getNameAsString();
			if (methodName.equals("calculateFactorial")) {
				calledCalculateFactorial = true;
			} else if (methodName.equals("calculateFibonacci")) {
				calledCalculateFibonacci = true;
			} else if (methodName.equals("calculateSum")) {
				calledCalculateSum = true;
			} else if (methodName.equals("reverseString")) {
				calledReverseString = true;
			}
		}

		// Log method presence and calls
		System.out.println("Method 'calculateFactorial' is " + (hasCalculateFactorial ? "present" : "NOT present"));
		System.out.println("Method 'calculateFibonacci' is " + (hasCalculateFibonacci ? "present" : "NOT present"));
		System.out.println("Method 'calculateSum' is " + (hasCalculateSum ? "present" : "NOT present"));
		System.out.println("Method 'reverseString' is " + (hasReverseString ? "present" : "NOT present"));

		System.out.println("Method 'calculateFactorial' is " + (calledCalculateFactorial ? "called" : "NOT called"));
		System.out.println("Method 'calculateFibonacci' is " + (calledCalculateFibonacci ? "called" : "NOT called"));
		System.out.println("Method 'calculateSum' is " + (calledCalculateSum ? "called" : "NOT called"));
		System.out.println("Method 'reverseString' is " + (calledReverseString ? "called" : "NOT called"));

		// Final result
		boolean result = hasCalculateFactorial && calledCalculateFactorial && hasCalculateFibonacci
				&& calledCalculateFibonacci && hasCalculateSum && calledCalculateSum && hasReverseString
				&& calledReverseString;

		System.out.println("Test result: " + result);
		return result;
	}
}
