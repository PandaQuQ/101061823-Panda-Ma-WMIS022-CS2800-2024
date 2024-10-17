#include <stdio.h>
#define N 32
int main(){
  int i = 0;
  int sum = 0;
  while (i<N){
    i++;
    sum = sum + i;
  }
  printf("The sum from 1 to 32 is %d\n",sum);
}
