-- Write your PostgreSQL query statement below
WITH Friends AS(
    SELECT requester_id as id
    FROM RequestAccepted

    UNION ALL
    
    SELECT accepter_id as id
    FROM RequestAccepted
),
Friendcounts AS(
    SELECT id,COUNT(*) as num
    FROM Friends
    GROUP BY id
)
SELECT id, num
FROM Friendcounts
ORDER BY num DESC
LIMIT 1;