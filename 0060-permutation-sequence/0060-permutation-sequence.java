class Solution {
    public String getPermutation(int n, int k) {

        StringBuilder ans = new StringBuilder();

        ArrayList<Integer> numbers = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            numbers.add(i);
        }

        int[] fact = new int[n + 1];
        fact[0] = 1;

        for (int i = 1; i <= n; i++) {
            fact[i] = fact[i - 1] * i;
        }

        k--;

        for (int remaining = n; remaining >= 1; remaining--) {

            int blockSize = fact[remaining - 1];

            int index = k / blockSize;

            ans.append(numbers.get(index));

            numbers.remove(index);

            k = k % blockSize;
        }

        return ans.toString();
    }
}