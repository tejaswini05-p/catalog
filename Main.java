import java.nio.file.*;
import java.util.*;
import java.util.regex.*;
import java.math.BigInteger;

public class Main {
    public static void main(String[] args) throws Exception {
        // 1. Read JSON file
        String content = new String(Files.readAllBytes(Paths.get("input.json")));

        // 2. Extract k
        Matcher km = Pattern.compile("\"k\"\\s*:\\s*(\\d+)").matcher(content);
        int k = 0;
        if (km.find()) k = Integer.parseInt(km.group(1));
        int m = k - 1;

        // 3. Extract all base/value pairs
        Pattern p = Pattern.compile("\"base\"\\s*:\\s*\"(\\d+)\"\\s*,\\s*\"value\"\\s*:\\s*\"([^\"]+)\"");
        Matcher mtr = p.matcher(content);

        List<BigInteger> roots = new ArrayList<>();
        while (mtr.find()) {
            int base = Integer.parseInt(mtr.group(1));
            String value = mtr.group(2);
            BigInteger root = new BigInteger(value, base);
            roots.add(root);
        }

        // 4. Use first m roots
        List<BigInteger> chosen = roots.subList(0, m);

        // 5. Compute constant term
        BigInteger constant = BigInteger.ONE;
        for (BigInteger r : chosen) constant = constant.multiply(r);
        if (m % 2 != 0) constant = constant.negate();

        // 6. Output
        System.out.println("Constant term = " + constant);
    }
}

