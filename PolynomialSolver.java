
import java.util.*;
import java.math.BigInteger;

public class PolynomialSolver {
    public static void main(String[] args) {
        // ---- Test Case 1 ----
        String[] input = {
                "\"k\": 3",
                "\"base\": \"10\"", "\"value\": \"4\"",
                "\"base\": \"2\"", "\"value\": \"111\"",
                "\"base\": \"10\"", "\"value\": \"12\"",
                "\"base\": \"4\"", "\"value\": \"213\""
        };

        int k = 0;
        List<BigInteger> roots = new ArrayList<>();

        for (int i = 0; i < input.length; i++) {
            String line = input[i];
            if (line.contains("\"k\"")) {
                k = Integer.parseInt(line.replaceAll("\\D+", ""));
            }
            if (line.contains("\"base\"")) {
                int base = Integer.parseInt(line.replaceAll("\\D+", ""));
                String valLine = input[++i];
                String val = valLine.split(":")[1]
                        .replaceAll("[^0-9a-zA-Z]", "");
                roots.add(new BigInteger(val, base));
            }
        }

        // take first k roots
        BigInteger[] r = roots.subList(0, k).toArray(new BigInteger[0]);
        BigInteger[] coef = new BigInteger[k];
        Arrays.fill(coef, BigInteger.ZERO);
        coef[0] = BigInteger.ONE;

        // Vieta’s formulas
        for (BigInteger root : r) {
            for (int i = k - 1; i > 0; i--)
                coef[i] = coef[i].subtract(root.multiply(coef[i - 1]));
        }

        // Output
        for (BigInteger c : coef)
            System.out.print(c + " ");
    }
}
