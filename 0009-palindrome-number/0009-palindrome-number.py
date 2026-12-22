class Solution:
    def isPalindrome(self, x: int) -> bool:
        num=[]
        n=x
        if x<0:
            return False
        elif x==0:
            return True
        while n>0:
            val=n%10
            num.append(val)
            n=n//10
        dig=int("".join(map(str,num)))
        if(dig==x):
            return True 
        else:
            return False