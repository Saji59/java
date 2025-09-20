import java.util.List;

public class SelectionSort {
    public static void selectionSort(List<Customer> customers){
        int n = customers.size();

        for(int i=0; i< n - 1; i++){
            int mainIndex = i;
            for (int j = i + 1; j < n; j++){
                if (customers.get(j).getAge() < customers.get(mainIndex).getAge()) {
                    mainIndex = j;
                }
            }
            //swap customers[mainIndex] wuth <customers[i]
            Customer temp = customers.get(mainIndex);
            customers.set(mainIndex, customers.get(i));
            customers.set(i, temp);
        }
    }
}
