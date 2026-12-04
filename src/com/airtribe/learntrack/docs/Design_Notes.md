Why ArrayList instead of an array

The application stores students, courses and enrollments, and the number of each changes while the program runs. A plain array has a fixed size set at creation, so adding the 11th student to an array of 10 would mean creating a bigger array and copying everything over by hand. `ArrayList` grows automatically, so `add()` just works.

It also gives ready-made methods such as `add()`, `remove()`, `size()`, `isEmpty()` and `removeIf()`, and it works with the enhanced `for` loop and streams. This kept the service classes (`StudentService`, `CourseService`, `EnrollmentService`) short, with no manual resizing or index handling.



Where static members are used and why

to create values which can be maintained constant through out the application, its common to the application. 
also it doesnt need to have object to be created , can be accessed by class name.


Where inheritance is used and what it gives us?

`Person` is the parent class. It holds the fields and behaviour common to every person in the system: `firstName`, `lastName`, `id`, `email`, their getters and setters, and `getDisplayedName()`.

`Student` and `Trainer` both extend `Person`

it gives us ability to overide, getDisplayedName was overriden in child class.
