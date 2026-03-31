import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

class CompanyStruct{
    public EmployeeStruct[] employees;

    public CompanyStruct(int size){
        employees = new EmployeeStruct[size];
        for(int i = 0; i < size; i++){
            employees[i] = new EmployeeStruct();
        }
    }

    public int getMissingSize(int employeeId){
        int counter = 0;
        Queue<Integer> queue = new LinkedList<>();
        queue.add(employeeId);
        while(!queue.isEmpty()){
            int superior = queue.remove();
            ArrayList<Integer> subordinateList = this.employees[superior].getSubordinateList();
            for (int subordinate : subordinateList) {
                if (this.employees[subordinate].pay == 0) {
                    counter++;
                    queue.add(subordinate);
                }
            }
        }
        return counter;
    }

    public void fillKeys(int employee, LinkedList<Integer> payList){
        while(this.employees[employee].subordinateList.size() == 1){
            employee = this.employees[employee].subordinateList.get(0);
            this.employees[employee].addPay(payList.pop());
        }
        payList.clear();
    }
}

class EmployeeStruct{
    public int pay;
    public ArrayList<Integer> subordinateList;

    public EmployeeStruct() {
        this.subordinateList = new ArrayList<>();
    }

    public void addPay(int pay) {
        this.pay = pay;
    }

    public void addSubordinate(int employeeId){
        subordinateList.add(employeeId);
    }

    public int getPay() {
        return pay;
    }

    public ArrayList<Integer> getSubordinateList(){
        return subordinateList;
    }


}

public class Pensje {

    public static void main(String[] args){
        solve();
    }

    public static void solve(){

        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        try{

            String line = bufferedReader.readLine();
            int n = Integer.parseInt(line)+1;
            CompanyStruct employeeList = new CompanyStruct(n);
            int[] paycheckList = new int[n];

            for(int i = 1; i < n; i++){
                line = bufferedReader.readLine();
                StringTokenizer lineToken = new StringTokenizer(line);
                int supervisor = Integer.parseInt(lineToken.nextToken());
                int pay = Integer.parseInt(lineToken.nextToken());
                if(pay != 0){
                    paycheckList[pay] = i;
                    employeeList.employees[i].addPay(pay);
                }
                else{
                    if(supervisor != i){
                        employeeList.employees[supervisor].addSubordinate(i);
                    }else {
                        paycheckList[n-1]=i;
                        employeeList.employees[i].addPay(n-1);
                    }
                }
            }

            bufferedReader.close();

            LinkedList<Integer> payList = new LinkedList<>();

            for(int i = 1; i < n; i++){
                if(paycheckList[i] == 0){
                    payList.addFirst(i);
                }
                else{
                    int subordinateCount = employeeList.getMissingSize(paycheckList[i]);
                    if(subordinateCount == payList.size()){
                        employeeList.fillKeys(paycheckList[i], payList);
                    } else if(subordinateCount > 0){
                        for(int j=0;j<subordinateCount;j++)
                            payList.removeLast();
                        payList.replaceAll(ignored -> 0);
                    }
                }

            }

            for(int i = 1; i < n; i++){
                System.out.println(employeeList.employees[i].getPay());
            }

        }

        catch(IOException e){

            throw new RuntimeException(e);

        }

    }

}
