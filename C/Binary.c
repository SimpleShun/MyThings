#include <stdio.h>
int main(){
	int A[] ={-1,5,6,13,19,25,46,78,102,116};
	int midValue;
	int leftMostPosition;
	int rightMostPosition;
	int valueToFind;
	int arrayLength;
	printf("Enter the value you want to search!!\n");
	scanf("%d",&valueToFind);
	printf("The value to find is : %d\n",valueToFind);

	arrayLength = sizeof(A)/sizeof(A[0]);
	leftMostPosition = 0;
	printf("leftMostPosition is %d\n",leftMostPosition);
	rightMostPosition = arrayLength-1;
	printf("rightMostPosition is %d\n",rightMostPosition);
	while(1){
		midValue = (int)((leftMostPosition+rightMostPosition)/2);
		printf(" midValue is %d\n",midValue);
		if(leftMostPosition == rightMostPosition){
			if(A[leftMostPosition] == valueToFind){
			printf("its located at postion %d\n", midValue);
			return 0;
			}
			else
			break;
		}
		else if(A[midValue] == valueToFind){
			printf("its located at postion %d\n", midValue);
			return 0;
		}
		else{
		if(A[midValue]>valueToFind){
			rightMostPosition = midValue;
			}
		else{
			leftMostPosition = midValue+1;
			}
		}
	}
	printf("Doesn't exist\n");
	return 0;
}
