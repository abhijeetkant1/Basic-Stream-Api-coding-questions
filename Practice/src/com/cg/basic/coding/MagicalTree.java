package com.cg.basic.coding;
//imocha test
public class MagicalTree {
	
      public static int magicalTree(int X,int N,int P)
      {
    	  if(N==0)
    	  {
    		  return P;
    	  }
    	  return X*magicalTree(X, N-1, P);
      }
      public static void main(String[] args) {
		
    	  int X=3;
    	  int N=2;
    	  int P=5;
    	  
    	  int result=magicalTree(X, N, P);
    	  System.out.println(result);
	}
}

