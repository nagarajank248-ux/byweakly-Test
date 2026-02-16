package byweekly;
import java.util.*;

public class CroakCroak {
    public static void main(String[] args) {
        Scanner po = new Scanner(System.in);
        String croak = "croak";
        while (po.hasNextLine()) {
            String s = po.nextLine().trim();
            if (s.isEmpty()) continue;

            int[] count = new int[5];
            int currentFrogs = 0, maxFrogs = 0;
            boolean invalid = false;

            for (char ch : s.toCharArray()) {
                int idx = croak.indexOf(ch);
                if (idx == -1) {
                    invalid = true;
                    break;
                }
                count[idx]++;
                if (idx > 0 && count[idx] > count[idx - 1]) {
                    invalid = true;
                    break;
                }
                if (ch == 'c') currentFrogs++;
                if (ch == 'k') {
                    currentFrogs--;
                    for (int i = 0; i < 5; i++) count[i]--;
                }
                maxFrogs = Math.max(maxFrogs, currentFrogs);
            }

            for (int i = 0; i < 4; i++)
                if (count[i] != 0) invalid = true;

            System.out.println(invalid ? -1 : maxFrogs);
        }
    }
}
