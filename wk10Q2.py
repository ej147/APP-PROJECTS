def filter_students(criteria, students):
    return list(filter(criteria, students))
students = [
    {"name": "ABC", "cgpa": 9.1},
    {"name": "DEF", "cgpa": 7.8},
    {"name": "GHI", "cgpa": 8.5}
]
high_cgpa = lambda s: s["cgpa"] > 8
top_students = filter_students(high_cgpa, students)
print("Top Students:", top_students)
