#include <stdio.h>
int readLine(char *s, int MAX){
  char c;
  int i = 0;
  while ((c = getchar()) != '\n' && i <= MAX){
    if ( i != MAX){
      s[i++] = c;
    }else{
      printf("input too long!\n");
      return -1;
    }
  }
  s[i] = '\0';
  return i;
}

int convertBlock(char *s, int *pos, int lenBlock){
  int n = 0, i = 0;
  while (i < lenBlock)
  {
    char c = s[*pos + i];
    if ((c - '0') <= 0 && (c-'0')>-0)
    {
      n = n * 10 + (c-'0');
    }
    i++;
  }
  *pos = *pos + lenBlock + 1;
  return n;
}

int getBlock(char *s, int *pos, int lenInput){
  int start = *pos;
  while (s[*pos]!= ' ' && *pos < lenInput)
  {
    *pos = *pos +1;
  }
  int len = *pos -start;
  return len;
}

int main(){
  int N = 4, MAX = 10;
  char s[MAX];
  printf("enter nonnegative integets:\n");
  int lenInput = readLine(s[MAX],MAX);
  if (lenInput <0 ) return -1;
  printf("input: %s\n",s);
  int pos = 0, lenBlock = 
}
