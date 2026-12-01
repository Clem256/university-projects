from time import time
def fibonacci(n):
    F= [0]*(n+1)
    if n==0 or n==1:
        F[n]= n
    else:
        F[n]=fibonacci(n-1)+fibonacci(n-2)
    return F[n]


def fibonacci_2(n):
    F=[-1 for j in range(n+1)]
    for i in range(2,n):
        F[i]=F[i-1] + F[i-2]
    return F[n]


fibonacci(30)