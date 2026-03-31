import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

public class Pensions{
    public static void main(String[] args) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        try{
        int employeeCount = Integer.parseInt(br.readLine());

        int[] paylist = new int[employeeCount+1];

        Employee[] employeeList = new Employee[employeeCount+1];

        for(int i=0;i<=employeeCount;i++){
            employeeList[i] = new Employee();
        }
            
        for(int i=1;i<=employeeCount;i++){
            String line = br.readLine();
            StringTokenizer token = new StringTokenizer(line);
            int superior = Integer.parseInt(token.nextToken());
            int pay = Integer.parseInt(token.nextToken());
            employeeList[i].addPay(pay);

            if(superior == i){
                employeeList[i].pay = employeeCount;
                paylist[employeeCount] = i;
            }
            else if(pay == 0){
                employeeList[superior].addSubordinate(i);
            } else paylist[pay]=i;
        }

        br.close();

        LinkedList<Integer> keyList = new LinkedList<>();

        for(int i=1;i<=employeeCount;i++){
            if(paylist[i]==0){
                keyList.addFirst(i);
            } else{
                int subordinateCount = countSubordinates(employeeList, paylist[i]);
                if(subordinateCount == keyList.size()){
                    fillKeys(employeeList, paylist[i], keyList);
                } else if(subordinateCount>0){
                    for(int j=0;j<subordinateCount;j++)
                        keyList.removeLast();
                    keyList.replaceAll(a -> 0);    
                }
            }
        }

        for(int i=1;i<=employeeCount;i++){
            System.out.println(employeeList[i].pay);    
        }

        } catch (IOException e){
            System.out.println(e);
        }
    }

    private static void fillKeys(Employee[] employeeList, int employeeId, LinkedList<Integer> keyList){
        while(employeeList[employeeId].subordinates.size()==1){
            employeeId = employeeList[employeeId].subordinates.get(0);
            employeeList[employeeId].addPay(keyList.pop());
        }
        keyList.clear();
    }

    private static int countSubordinates(Employee[] employeeList, int employeeId){
        int subordinateCount=0;
        Queue<Integer> employeeQueue = new LinkedList<>();
        employeeQueue.add(employeeId);
        while(!employeeQueue.isEmpty()){
            int checkedId = employeeQueue.remove();
            ArrayList<Integer> subordinateList = employeeList[checkedId].subordinates;
            for(int subordinate : subordinateList){
                if(employeeList[subordinate].pay == 0){
                    employeeQueue.add(subordinate);
                    subordinateCount++;
                }
            }
        }
        return subordinateCount;
    }
}

class Employee{
        int pay;
        ArrayList<Integer> subordinates;

        public Employee(){
            this.pay = 0;
            this.subordinates = new ArrayList<>();
        }

        public Employee(int pay){
            this.pay = pay;
            this.subordinates = new ArrayList<>();
        }

        public void addPay(int pay){
            this.pay = pay;
        }

        public void addSubordinate(int subordinate){
            this.subordinates.add(subordinate);
        }

    }