import java.util.Scanner;
public class Binarysearch{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int[]arr=new int[5];
        System.out.println("enter the  element:");
        for(int i=0;i<5;i++){
         arr[i]=sc.nextInt();
    }
    System.out.println("enter the search element:");
    int key=sc.nextInt();
    int low=0;
    int high=4;
    int flag=0;
    while (low<=high){
        int mid= (low+high)/2;
        if(arr[mid]==key){
            
          
            System.out.println("element found at index:"+mid);
              flag=1; 
              break;
              
            
        }else if(arr[mid]<key){
        
            low=mid+1;
        }else{
            high=mid-1;
        }}
        if (flag==0){
            System.out.println("elemnet not found");
        }}}

         
    
          
    
        
        