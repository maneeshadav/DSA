# Write your MySQL query statement below
UPDATE salary
set sex=CASE
when sex='f' then 'm'
else 'f'
end;