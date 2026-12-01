-- Write your PostgreSQL query statement be
WITH rankedsalary AS(
    SELECT e.name, e.salary, e.departmentId,
    DENSE_RANK() OVER(
        PARTITION BY e.departmentId 
        ORDER BY e.salary DESC) as rank
    FROM Employee e
)
SELECT d.name as Department, r.name as Employee, r.salary as Salary
FROM rankedsalary r
JOIN Department d
ON d.id=r.departmentId
WHERE r.rank=1;