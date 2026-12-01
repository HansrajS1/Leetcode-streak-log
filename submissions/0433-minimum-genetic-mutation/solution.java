class Solution {
    public int minMutation(String startGene, String endGene, String[] bank) {

        Queue<String> q = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        q.add(startGene);
        visited.add(startGene);

        char[] genes = {'A', 'C', 'G', 'T'};
        int mutations = 0;

        while (!q.isEmpty()) {

            int size = q.size();

            for (int i = 0; i < size; i++) {

                String current = q.poll();

                if (current.equals(endGene)) {
                    return mutations;
                }

                char[] arr = current.toCharArray();

                for (int j = 0; j < 8; j++) {

                    char original = arr[j];

                    for (char c : genes) {

                        arr[j] = c;
                        String next = new String(arr);

                        if (Arrays.asList(bank).contains(next) &&
                            !visited.contains(next)) {

                            q.add(next);
                            visited.add(next);
                        }
                    }

                    arr[j] = original;
                }
            }

            mutations++;
        }

        return -1;
    }
}

