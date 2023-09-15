#include "stdio.h"
int A[] ={-1,5,6,13,19,25,46,78,102,116};
	int midValue;
	int leftMostPosition;
	int rightMostPosition;
	int valueToFind;
	int arrayLength;

	int binaryserach(int[],int,int,int);
	int main()
	{
		arrayLength = sizeof(A)/sizeof(A[0]);
		leftMostPosition = 0;
		rightMostPosition = arrayLength-1;
	printf("Enter the value you want to search!!\n");
	scanf("%d",&valueToFind);
	printf("The value to find is : %d\n",valueToFind);
	int position = binaryserach(A,leftMostPosition,rightMostPosition,valueToFind);
	printf("The psotion is %d\n", position);
	return 0;
	}
	int binaryserach(int a[], int l, int r , int v){
		if(l==r){
			if(a[l]==v)
				return l+1;
			else
				return 0;
		}
		else{
			int m = (l+r)/2;
			if(v == a[m])
				return m+1;
			else if(v<a[m])
				return binaryserach(a, l, m,  v);
			else
				return binaryserach(a, m+1, r,  v);
		}
	}