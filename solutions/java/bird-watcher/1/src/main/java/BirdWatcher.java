
class BirdWatcher {
    private final int[] birdsPerDay;

    public BirdWatcher(int[] birdsPerDay) {
        this.birdsPerDay = birdsPerDay.clone();
    }

    public int[] getLastWeek() {
        
        for(int i=0; i<birdsPerDay.length; i++){
            System.out.println(birdsPerDay[i]);
        }
        return birdsPerDay;
    }

    public int getToday() {
        return birdsPerDay[birdsPerDay.length - 1];
    }

    public void incrementTodaysCount() {
        birdsPerDay[birdsPerDay.length-1]++;
    }

    public boolean hasDayWithoutBirds() {
        boolean Visited;
        for(int i=0; i<birdsPerDay.length; i++){
            if(birdsPerDay[i] == 0){
                return true;
            }
            
        }  return false;
    }

    public int getCountForFirstDays(int numberOfDays) {
    int sum = 0;
    if (numberOfDays > birdsPerDay.length) {
        numberOfDays = birdsPerDay.length;
    }
        
    for (int i = 0; i < numberOfDays; i++) {
        sum = sum + birdsPerDay[i];
    }
    return sum;
}
        
    

    public int getBusyDays() {
        int counter=0;
        for(int i =0; i< birdsPerDay.length; i++){
            if(birdsPerDay[i] >=5){
                counter++;
            }
        }
        return counter;
    }
}
