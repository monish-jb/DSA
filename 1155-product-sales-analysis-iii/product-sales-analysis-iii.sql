# Write your MySQL query statement below
select s.product_id,f.years as first_year , quantity, price
from Sales s
join (select product_id , min(year) as years from Sales group by product_id )f
on f.product_id=s.product_id
and s.year=f.years;