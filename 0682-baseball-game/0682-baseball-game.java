class Solution {
    public int calPoints(String[] operations) {

        ArrayList<Integer> list = new ArrayList<>();

        for (String s : operations) {

            if (s.equals("+")) {
                int n = list.size();
                list.add(list.get(n - 1) + list.get(n - 2));
            }
            else if (s.equals("D")) {
                int n = list.size();
                list.add(list.get(n - 1) * 2);
            }
            else if (s.equals("C")) {
                list.remove(list.size() - 1);
            }
            else {
                list.add(Integer.parseInt(s));
            }
        }

        int sum = 0;

        for (int i = 0; i < list.size(); i++) {
            sum = sum + list.get(i);
        }

        return sum;
    }
} 
