CREATE OR REPLACE FUNCTION NthHighestSalary(N INT) RETURNS TABLE (Salary INT) AS $$
BEGIN
  RETURN QUERY 
    WITH rankedsalary AS(
        SELECT e.salary,
        DENSE_RANK() OVER(ORDER BY e.salary DESC) AS rank
        FROM Employee e
    )
    SELECT MAX(rs.salary)
    FROM rankedsalary rs
    WHERE rs.rank=N;
  
END;
$$ LANGUAGE plpgsql;