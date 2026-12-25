# Write your MySQL query statement below
select a.activity_date as day,
Count(DISTINCT a.user_id)AS active_users
from Activity as a
where a.activity_date between date_sub('2019-07-27', INTERVAL 29 DAY) AND '2019-07-27'
GROUP BY a.activity_date;
