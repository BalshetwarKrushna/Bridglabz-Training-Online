//2. Weekly Temperature Sensor First Danger Spike Halt
//Scenario:
//Inside a cold-storage room, sensor readings ([4, 6, 5, 9, 7, 11]) should remain at or below 8 C.
//Anything above 8 C signals a door left ajar, so the logger halts immediately upon the first spike
//above 8 C and skips negative glitch values below -10 C.
//Walk through the readings, ignore glitches < -10 C, stop immediately on the first reading > 8 C,
//and report either the spike details or 'All Safe'.
//        1. Skip Glitches: Ignore readings below -10 C.
//2. Halt on Spike: Stop immediately on the first reading strictly above 8 C and print its 1-based
//position.
//        Problem Requirement
//Skip readings below -10 C and halt immediately on the first reading exceeding 8 C.
//        Sample Input
//Readings (C): [4, -15, 6, 9, 7, 11]
//Sample Output
//Skipped Glitch : -15 C
//Danger Spike Halted at Reading #4 (9 C)
// Online Java Compiler (Editor)
// Write and run Java online using this editor.

class Main2 {
    public static void main(String[] args) {
        int temp []= {4, -15, 6, 9, 7, 11};

        for(int i=0;i<temp.length;i++){
            if(temp[i]<-10){
                System.out.println("Skipped Glitch :"+ temp[i]+"c");
            }
            else if(temp[i]>8){
                System.out.println("Danger Spike Halted at Reading :"+ "#" +(i+1)           +" "+temp[i]+"c");
                break;
            }
        }
    }
}