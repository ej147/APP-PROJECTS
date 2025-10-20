# Example bonus functions
def festival_bonus(salary):
    return salary + 5000

def performance_bonus(salary):
    return salary * 1.10   # 10% bonus

# Higher-order function
def apply_bonus(func, salary):
    return func(salary)

# Example usage
updated_salary = apply_bonus(performance_bonus, 50000)
print("Updated Salary:", updated_salary)
