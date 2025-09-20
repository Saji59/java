import java.util.List;

public class InsertationSort {
    public static void insertationSort(List<Customer> customers){
        int n = customers.size();
        for(int i = 1; i<n; i++){
            Customer key = customers.get(i);
            int j = i - 1;
            while (j>= 0 && customers.get(j).getAge()> key.getAge()) {
                customers.set(j + 1, customers.get(j));
                j--;
            }
            customers.set(j + 1, key);
        }
    }
}
