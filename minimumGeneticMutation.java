import java.util.*;

public class minimumGeneticMutation {

    public static int minMutation(String startGene, String endGene, String[] bank) {

        Set<String> bankSet = new HashSet<>(Arrays.asList(bank));

        // If endGene is not in the bank, mutation is impossible
        if (!bankSet.contains(endGene)) {
            return -1;
        }

        char[] genes = {'A', 'C', 'G', 'T'};

        Queue<String> queue = new LinkedList<>();
        queue.offer(startGene);

        Set<String> visited = new HashSet<>();
        visited.add(startGene);

        int mutations = 0;

        while (!queue.isEmpty()) {

            int size = queue.size();

            for (int i = 0; i < size; i++) {

                String current = queue.poll();

                if (current.equals(endGene)) {
                    return mutations;
                }

                char[] currentGene = current.toCharArray();

                for (int j = 0; j < 8; j++) {

                    char original = currentGene[j];

                    for (char c : genes) {

                        if (c == original) {
                            continue;
                        }

                        currentGene[j] = c;
                        String nextGene = new String(currentGene);

                        if (bankSet.contains(nextGene) && !visited.contains(nextGene)) {
                            visited.add(nextGene);
                            queue.offer(nextGene);
                        }
                    }

                    currentGene[j] = original;
                }
            }

            mutations++;
        }

        return -1;
    }

    public static void main(String[] args) {

        String startGene = "AACCGGTT";
        String endGene = "AAACGGTA";

        String[] bank = {
            "AACCGGTA",
            "AACCGCTA",
            "AAACGGTA"
        };

        int result = minMutation(startGene, endGene, bank);

        System.out.println("Minimum Mutations = " + result);
    }
}