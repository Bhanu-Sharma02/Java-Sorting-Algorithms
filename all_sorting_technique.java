import java.util.Scanner;
public class all_sorting_technique{
    public static void print(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
   public static void bubble_sort(int[] arr){
     int n=arr.length;
     for(int i=0;i<n-1;i++){
        for(int j=i+1;j<n;j++){
            if(arr[i]>arr[j]){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
        }
     }
     System.out.print("The Sorted Array is :");
     print(arr);
   }
   public static void selection_sort(int[] arr){
     int n=arr.length;
     for(int i=0;i<n;i++){
        int mindex=i;
        for(int j=i;j<n;j++){
            if(arr[j]<arr[mindex]) mindex=j;
        }
        int temp=arr[i];
        arr[i]=arr[mindex];
        arr[mindex]=temp;
     }
     System.out.print("The Sorted Array is :");
     print(arr);
   }
   public static void insertion_sort(int[] arr){
    int n=arr.length;
    for(int i=0;i<n;i++){
        int j=i;
        while(j>0 && arr[j]<arr[j-1]){
            int temp=arr[j];
            arr[j]=arr[j-1];
            arr[j-1]=temp;
            j--;
        }
    }
    System.out.print("The Sorted Array is :");
    print(arr);
   }
    public static void marg(int[] a,int[] b,int[] arr){
      int i=0;
      int j=0;
      int k=0;
      while(i<a.length && j<b.length){
        if(a[i]<=b[j]) arr[k++]=a[i++];
        else arr[k++]=b[j++];
      }
      while(i<a.length) arr[k++]=a[i++];
      while(j<b.length) arr[k++]=b[j++];
   }
   public static void marg_sort(int[] arr){
    int n=arr.length;
    if(n<=1) return;
    int[] a=new int[n/2];
    int[] b=new int[n-(n/2)];
    int index=0;
    for(int i=0;i<a.length;i++){
        a[i]=arr[index];
        index++;
    }
    for(int j=0;j<b.length;j++){
        b[j]=arr[index];
        index++;
    }
    // for(int i=0;i<a.length;i++) System.out.println(a[i]);
    //  for(int j=0;j<b.length;j++) System.out.println(b[j]);
    marg_sort(a);// magic 
    marg_sort(b); // magic
    marg(a,b,arr);
   }
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("--- All Searching Techniqe----");
    System.out.println("1).Bubble Sort");
    System.out.println("2) Selection Sort");
    System.out.println("3) Insertion Sort");
    System.out.println("4) Merg Sort");
    int choise;
    System.out.print("Enter Your Choise:");
    choise=sc.nextInt();
    switch (choise) {
        case 1:
            System.out.println("You choose Bubble sort");
            int n;
            System.out.print("Enter The Size of Array:");
            n=sc.nextInt();
            int[] arr=new int[n];
            for(int i=0;i<arr.length;i++){
                System.out.print("Enter The "+(i+1)+" Element :");
                arr[i]=sc.nextInt();
            }
             System.out.print("The Unsorted Array is :");
                print(arr);
                System.out.println();
            bubble_sort(arr);
            break;
        case 2:
            System.out.println("You Choose Selection Sort");
            int m;
            System.out.print("Enter The Size of Array:");
            m=sc.nextInt();
            int[] brr=new int[m];
            for(int i=0;i<brr.length;i++){
                System.out.print("Enter The "+(i+1)+" Element :");
                brr[i]=sc.nextInt();
            }
             System.out.print("The Unsorted Array is :");
                print(brr);
                System.out.println();
                selection_sort(brr);
            break;
            case 3:
                System.out.println("You Choose Insertion Sort");
            int k;
            System.out.print("Enter The Size of Array:");
            k=sc.nextInt();
            int[] crr=new int[k];
            for(int i=0;i<crr.length;i++){
                System.out.print("Enter The "+(i+1)+" Element :");
                crr[i]=sc.nextInt();
            }
             System.out.print("The Unsorted Array is :");
                print(crr);
                System.out.println();
                insertion_sort(crr);
                break;
            case 4:
                     System.out.println("You Choose Merg Sort");
            int l;
            System.out.print("Enter The Size of Array:");
            l=sc.nextInt();
            int[] drr=new int[l];
            for(int i=0;i<drr.length;i++){
                System.out.print("Enter The "+(i+1)+" Element :");
                drr[i]=sc.nextInt();
            }
             System.out.print("The Unsorted Array is :");
                print(drr);
                marg_sort(drr);
                System.out.println();
                System.out.print("The Sorted Array is :");
                print(drr);
                    break;
        default:
            System.out.println("Oo bhai options he galat he?");
    }
}
}