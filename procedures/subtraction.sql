-- This PL/SQL procedure adds two input numbers and returns the sum.
-- The procedure uses IN parameters for the two numbers to be added
-- and an OUT parameter to return the result.

CREATE OR REPLACE PROCEDURE add_numbers (
    p_num1   IN NUMBER,
    p_num2   IN NUMBER,
    p_result OUT NUMBER
)
AS
BEGIN
    -- Perform the addition and assign the result to the OUT parameter.
    -- p_result := p_num1 + p_num2;
	subtract_two_nums(p_num1, p_num2, p_result);
	DBMS_OUTPUT.PUT_LINE('The sum is: ' || p_result);
END add_numbers;
/
