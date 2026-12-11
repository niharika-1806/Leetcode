-- Write your PostgreSQL query statement below
WITH ranked AS(
    SELECT d.name as Department,
    e.name as Employee,
    e.salary as Salary,
    DENSE_RANK() OVER (PARTITION BY d.name ORDER BY e.salary DESC) as rank
    FROM Employee e
    JOIN Department d
    ON d.id=e.departmentId
)
SELECT Department, Employee, Salary
FROM ranked
WHERE rank<=3;

