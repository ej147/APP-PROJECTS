def student_profile(name):
    marks = []
    def add_marks(subject, mark):
        marks.append(mark)
        avg = sum(marks) / len(marks)
        print(f"{name}'s Average after adding {subject}: {avg:.2f}")
    return add_marks
name = input("Enter student name: ")
student = student_profile(name)
n = int(input("How many subjects to add? "))
for i in range(n):
    subject = input(f"Enter subject {i+1} name: ")
    mark = float(input(f"Enter marks for {subject}: "))
    student(subject, mark)
