# CPSC-210 Personal Project

## Proposal

This project will implement a basic Student Information System (SIS). The
program will be designed to track students' grades for specific assignments and
courses, and display some simple statistics. The program will be able to:

- Add students to the system
- Add courses
- Add assignments to weighted bins of courses, and assign grades for students

The intended users for this program are high school teachers, as this program's
model will be designed for that environment. Student Information Systems have
been an interest for me since I started attending secondary school. I've always
been curious about how they work internally, such as how different types of
information is stored and the complex relation between them. This project will
provide me a basic understanding of what makes an effective SIS.

## User Stories

- As a user, I want to be able to add multiple students to the system and
  specify their name and student numbers
- As a user, I want to be able to add multiple students to a course
- As a user, I want to be able to retrieve a list of assignments from a
  particular course
- As a user, I want to be able to list all the students in my course 
- As a user, I want to be able to view the average grade of an assignment
- As a user, I want to be able to add multiple courses to the system and specify
  its name
- As a user, I want to be able to add multiple weighted bins to a course
- As a user, I want to be able to add multiple assignments to a bin and specify
  their names
- As a user, I want to be able to add multiple student grades to an assignment
- As a user, I want to be given the option to save my SIS data to a file when
  quitting the application
- As a user, I want to be given the option to load my SIS data from a file when
  the application starts

# Instructions for End User

- You can generate the first required action related to the user story "adding
  multiple students to the system" by going to the "Students" tab and clicking
  "Add student".
- You can generate the second required action related to the user story "adding
  multiple courses to the system" by going to the "Courses" tab and clicking
  "Add course".
- You can locate my visual component by going to a course-specific page through
  "Edit course" and scroll down to just below the students table.
- You can save the state of my application by selecting File -> Save in the menu
  bar at the top
- You can reload the state of my application by selecting File -> Open in the
  menu bar at the top

# Phase 4: Task 2

```
Mon Mar 24 22:12:52 PDT 2025
Added student john (1) to system
Mon Mar 24 22:13:04 PDT 2025
Added student kors (2) to system
Mon Mar 24 22:13:10 PDT 2025
Added course math to system
Mon Mar 24 22:13:17 PDT 2025
Added student john (1) to course math
Mon Mar 24 22:13:32 PDT 2025
Added bin tests (weight 50.00) to course math
Mon Mar 24 22:14:03 PDT 2025
Added assignment test1 (total points 20.00 weight 50.00) to bin tests
Mon Mar 24 22:14:14 PDT 2025
Added grade (student john, points 17.00) to assignment test1
```

# Phase 4: Task 3

One aspect I would like to refactor had I the time to work on it is merging the
functionality of the AssignmentGrade class into the Assignment class. In my
current implementation, the Assignment class contains a field of a list of
AssignmentGrade, which represents each student's grade. To calculate the
percentage grade, AssignmentGrade requires the maximum attainable points, which
is given during the instantiation of the object. However, this creates a
coupling problem, in which all AssignmentGrade objects in an assignment must be
updated whenever the maximum points changes. It is also an annoyance to retrieve
a particular student's grade, since it requires a list traversal for every call.
The assignment grade functionality can be achieved using a map. My new
implmentation would have keys of type Student and values of type double,
representing their points. This makes it much easier to add and change grades,
as well as maintain the code.

Another aspect I would like to refactor is moving the lists of Assignment
objects into a field in Course. Currently, each WeightedBin object has their own
list of assignments. This makes adding or changing assignments a bit tedious, as
I always need to "enter into" a bin in order to make changes. My new design
would refactor my structure such that the Assignment class will have a new field
of type WeightedBin (representing the bin it belongs to), and WeightedBin will
not be in charge of handling assignments (only storing its own information, like
name and weight).
