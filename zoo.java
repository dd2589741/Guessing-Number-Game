package exercise;

import java.util.*;

class zoo{
	public static void main(String[] args) {
		int count=0;
		int i=1;
	    Scanner obj=new Scanner(System.in);
	    Random rand=new Random();
	    int n=rand.nextInt(100);
		int num=rand.nextInt(11);
		  while(count==0) {
			System.out.println("enter number:");
			int inp=obj.nextInt();
			if(i==4) {
				System.out.println("your chance over ");
				System.out.println("answer is "+n);
				break;
			}
			if(inp==n) {
				System.out.println("your guess corect");
				count+=1;
				break;
			}
			else if(inp>n) {
				System.out.println("your number is higher than guesing value");
				i++;
			}
			else if(inp<n) {
				System.out.println("your number is lower than guessing value");
				i++;
			}
				
			}
		   
				
			}
		}

		
		