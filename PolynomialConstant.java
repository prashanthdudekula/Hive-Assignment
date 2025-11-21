import org.json.JSONArray;
import org.json.JSONObject;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class PolynomialConstant {
    static class Pair {
        int x;
        BigInteger y;
        Pair(int x, BigInteger y) { this.x = x; this.y = y; }
    }

    public static BigInteger lagrangeConstant(List<Pair> pts) {
        int n = pts.size();
        BigInteger res = BigInteger.ZERO;
        for (int i = 0; i < n; i++) {
            BigInteger num = BigInteger.ONE, den = BigInteger.ONE;
            for (int j = 0; j < n; j++) {
                if (i == j) continue;
                num = num.multiply(BigInteger.valueOf(-pts.get(j).x));
                den = den.multiply(BigInteger.valueOf(pts.get(i).x - pts.get(j).x));
            }
            BigInteger term = pts.get(i).y.multiply(num).divide(den);
            res = res.add(term);
        }
        return res;
    }

    public static void main(String[] args) throws Exception {
        // Read file contents into a string
        String content = new String(Files.readAllBytes(Paths.get("testcases.json")));
        // Parse as JSON array
        JSONArray testcases = new JSONArray(content);

        for (int t = 0; t < testcases.length(); t++) {
            JSONObject obj = testcases.getJSONObject(t);
            JSONObject keysObj = obj.getJSONObject("keys");
            int n = keysObj.getInt("n");
            int k = keysObj.getInt("k");

            List<Pair> pts = new ArrayList<>();
            // Filter out "keys" entry
            for (String key : obj.keySet()) {
                if (key.equals("keys")) continue;
                JSONObject root = obj.getJSONObject(key);
                int base = Integer.parseInt(root.getString("base"));
                String value = root.getString("value");
                BigInteger decoded = new BigInteger(value, base);
                int x = Integer.parseInt(key);
                pts.add(new Pair(x, decoded));
            }

            // Use first k points sorted by x
            pts.sort(Comparator.comparingInt(a -> a.x));
            List<Pair> usedPts = pts.subList(0, k);
            BigInteger c = lagrangeConstant(usedPts);
            System.out.println(c);
        }
    }
}
