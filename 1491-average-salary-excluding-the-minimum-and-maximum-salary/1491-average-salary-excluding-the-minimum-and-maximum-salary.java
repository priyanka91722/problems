class Solution {
    public double average(int[] salary) {
        double max = salary[0];
        double min = salary[0];
        double sum = 0;
        for(int i=0; i<salary.length; i++){
            if(salary[i]>max){
                max = salary[i];
            }
            if(salary[i]<min){
                min = salary[i];
            }
            sum += salary[i];
        }
        double avg = (sum - max - min) / (salary.length - 2);
        return avg;
    }
}