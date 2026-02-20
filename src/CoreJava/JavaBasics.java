package CoreJava;

import java.util.ArrayList;

public class JavaBasics {

	public static void main(String[] args) {
		
        int i= 9;
        String str="Lopa";
        char ch='L';
        double db=0.98;
        boolean bl=true;
         
       System.out.println(i+ " is value stored in i variable ");
       System.out.println(str+ " Is value stored in str variable ");
       System.out.println(ch+ " Is value stored in ch variable ");
       System.out.println(db+ "  Is value stored in db variable ");
       System.out.println(bl+ " Is value stored in bl variable ");
    
     //Arrays 
       int[] arr=new int[5];
       arr[0]=9;
       arr[1]=1;
       arr[2]=5;
       arr[3]=7;
       arr[4]=2;
       
     int[] arr2= {3,2,1,5,1,5,8};
      // System.out.println(arr2[3]);
       
      for(int a=0;a<arr.length;a++) {
    	  System.out.println(arr2[a]);
    	    }
       String[] name= {"lopamudra" ,"is" ,"qa"};
       System.out.println(name[0]);
       for(int s=0;s<name.length;s++) {
    	  System.out.println(name[s]);
    	  
    	  //Enhance for loop//
    	  for(String s1:name) {
    		  System.out.println(s1);
    		  
    		  
    	  }
    	  //Array list
    	  ArrayList<String> a1=new ArrayList();
    	  a1.add("hello");
    	  a1.add("work");
    	  a1.add("time");
    	  a1.add("manual");
    	  a1.add("api");
    	  System.out.println(a1.get(0));
    	  for(int p=0;p<a1.size();p++) {
    		 System.out.println(a1.get(p)); 
    	  }
    	  a1.remove(1);
    	  System.out.println(a1.get(1));
    	  for(String s2:a1) {
    		  System.out.println(s2);
    	  }
    	 ;
    	  System.out.println( a1.contains("manual"));
    	  
    	  
    	  
    	  }
    	   
	    
       }
       
	}



