# Write your MySQL query statement below
select id,
sum(case when month='Jan' THEN revenue end) as Jan_Revenue,
sum(case when month='Feb' THEN revenue end) as Feb_Revenue,
sum(case when month='Mar' THEN revenue end) as Mar_Revenue,
sum(case when month='Apr' THEN revenue end) as Apr_Revenue,
sum(case when month='May' THEN revenue end) as May_Revenue,
sum(case when month='Jun' THEN revenue end) as Jun_Revenue,
sum(case when month='Jul' THEN revenue end) as Jul_Revenue,
sum(case when month='Aug' THEN revenue end) as Aug_Revenue,
sum(case when month='Sep' THEN revenue end) as Sep_Revenue,
sum(case when month='Oct' THEN revenue end) as Oct_Revenue,
sum(case when month='Nov' THEN revenue end) as Nov_Revenue,
sum(case when month='Dec' THEN revenue end) as Dec_Revenue
from department
Group by id;


