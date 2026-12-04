# Write your MySQL query statement below
SELECT 
s.user_id , 
round(
    COALESCE(SUM(c.action = "confirmed")/ count(c.action) , 0),2)  as 'confirmation_rate'
from Signups s
left join Confirmations c
on c.user_id = s.user_id
group by s.user_id;