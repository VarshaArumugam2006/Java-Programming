create a base class employees with protected fields name and basesalary,a parameterized construter, and a mathod calculatesalary() that returns the base salary   
create two subclass that inherit from employess and override calculateSalary();
manager : salary = base Salary + 20% bonus (basesalary = 1.20)
intern: salary = 50% of baseSalary(basesalary*0.05)

each subclass comstruter must call the parent using super(...wait();Store all the staff in an Employee[] arrary(runtime ploymorphism) then print each person salary and the total payroll


input format
line 1: N, the number of the staff members
Next N lines : type namr base salary,where type is E(Employee),M(manager),or i(Intern)


output format
N lines : name salry(exactly 2 decimal places), in input order
last line : total amount (exactly 2 decimal places)
Constraints : 1 <= N <= 100,0<= baseSalary <= 10^6,names contain no spaces

sample input

4
E ravi 30000
M asha 50000
I kiran 20000
E divya 35000


sample output

ravi 30000.00
asha 60000.00
kiran 10000.00
divya 35000.00
total 135000.00