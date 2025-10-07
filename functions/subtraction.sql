CREATE OR REPLACE FUNCTION subtract_two_nums (
  p_num1 IN NUMBER,
  p_num2 IN NUMBER
) RETURN NUMBER AS
  l_sum NUMBER;
BEGIN
  l_sum := p_num1 - p_num2;
  RETURN l_sum;
END;
/
