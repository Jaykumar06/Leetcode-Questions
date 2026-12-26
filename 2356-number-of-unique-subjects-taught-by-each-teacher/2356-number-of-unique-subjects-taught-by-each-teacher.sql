# Write your MySQL query statement below
select teacher_id, COUNT(DISTINCT subject_id) as cnt
from Teacher
Group by teacher_id;