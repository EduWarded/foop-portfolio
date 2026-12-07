# Chriscian Eduard A. Oberes: FOOP Portfolio

> Grade 12 Pre-CS learner building Java programs that solve real problems for real people.

**School:** Ateneo de Davao University Senior High School
**Course:** Fundamentals of Object-Oriented Programming (Java)
**School Year:** 2026-2027

---

## About Me

Hi! I'm **Eduard**. I'm a Grade 12 learner at Ateneo de Davao Senior High School in the Pre-CS strand. I enjoy figuring out how to break a problem into small steps and turn it into code. In college, I hope to study Information Technology or Computer Science so I can keep building programs that help people.

---

## Contents

- [My Programs](#my-programs)
- [My Journey in Pre-CS](#my-journey-in-pre-cs)
- [What I Learned in Each Topic](#what-i-learned-in-each-topic)
- [Final Reflection](#final-reflection)

---

## My Programs

| Folder | Hurtado tile | What's inside |
|---|---|---|
| [01-Java-Basics](01-Java-Basics) | Topic 1 | Variables, operators, print format, user input, WW1 and ST1 programs |
| [02-Control-Structures](02-Control-Structures) | Topic 2 | If-else, switch, loops, nested loops, WW2 and PT1 |
| [03-Methods-and-Arrays](03-Methods-and-Arrays) | Topic 3 | Methods and one-dimensional arrays |
| [04-Classes-and-Objects](04-Classes-and-Objects) | Topic 4 | Classes, objects, constructors, encapsulation |
| [05-Inheritance](05-Inheritance) | Topic 5 | Extends, super, overriding |

---

## My Journey in Pre-CS

### Before and after
Before this strand, I thought programming was just typing long lines of code and hoping nothing broke.
Now, programming for me is planning first, then writing small pieces that work together, and fixing errors one at a time.

### The program I'm proudest of
I'm proudest of my **Intramurals Scoreboard Tracker** (PT1), a Java console program I made with my partners **Patrick Crismondo** and **Joefrenz Eyog**. It was the first time I built something that solves a real school problem: keeping track of scores during intramurals. Working on the whole scoreboard system with help from my partners, and seeing it all work at the end, gave me the biggest feeling of accomplishment.

### The program that almost made me give up
The **CoopItem, Uniform, and Book** inheritance activity. My program kept printing `Size: null` and I couldn't see why. It turned out I was comparing Strings with `==` instead of `.equals()`. I also got a "missing return statement" error because my `setPrice` method was written with a return type instead of `void`. It was frustrating, but once I understood both mistakes, I stopped making them.

---

## What I Learned in Each Topic

### Topic 1: Java Basics
- **What I learned:** I learned how to use variables, operators, formatted printing, and user input to make a program that talks to the user. This was the most fun topic for me and it prepared me for the later topics.
- **What was hard, and what helped:** The hardest activity was the **Samal Day Trip Budget (Hard)** VPL activity. Writing all the user inputs was a long process, and it was new to me at the time, so it was exhausting. What helped was my teacher's lessons and help. In the end, it became my best program in this topic.
- **My best program here:** [Samal Day Trip Budget (Hard)](01-Java-Basics/Samal%20Day%20Trip%20Budget%20%28Hard%29) 

### Topic 2: Control Structures
- **What I learned:** I learned how to make a program decide using if-else and switch, and repeat tasks using loops and nested loops. This topic helped me solve most of the real-life problems we had.
- **What was hard, and what helped:** The activity that was hard for me in this topic was the **Classroom Seat Plan** VPL activity. I was stuck on how to make the printing format for the classroom's seat plan. What helped me get through this was the learning materials and lessons from our teacher.
- **My best program here:** [Canteen Meal Order](02-Control-Structures/Canteen%20Meal%20Order)

### Topic 3: Methods and Arrays
- **What I learned:** I learned how to split a program into methods so code can be reused, and how to store many values in one-dimensional arrays. This topic was confusing at first but made sense in the end.
- **What was hard, and what helped:** The activity that was hard in this topic was the **Grade Classification** VPL activity. It was my first time splitting a program into methods and passing values between them, and I kept getting errors about the return type and the parameters. What helped was my teacher's lessons and testing each method on its own before putting them together.
- **My best program here:** [Grade Classification](03-Methods-and-Arrays/Grade%20Classificiation)

### Topic 4: Classes and Objects
- **What I learned:** I learned how to create classes and objects, use constructors, and protect data with private fields and getters and setters. For example, `setPrice` only changes the price if the new value is more than 0.
- **What was hard, and what helped:** The activity that was hard in this topic was the **School Coop Item** VPL activity. I struggled to understand why a setter is `void` and not `static`. What helped was learning that instance variables belong to each object, so the method needs `this` to know which object's value to change.
- **My best program here:** [School Coop Item](04-Classes-and-Objects/School%20Coop%20Item)

### Topic 5: Inheritance
- **What I learned:** I learned here how a child class like `Uniform` can extend a parent class like `CoopItem`, call `super(name, price)` in its constructor, and override `showInfo()` to add its own details. Inheritance lets `Uniform` and `Book` reuse `name` and `price` from `CoopItem` instead of rewriting them, and `super.showInfo()` lets each child print the parent's output before adding its own line, like `Size: M`.
- **What was hard, and what helped:** The **CoopItem, Uniform, and Book** VPL activity. My program kept printing `Size: null` even with a valid size. Comparing the expected output with my output line by line helped me find two mistakes: I used `==` instead of `.equals()` to compare Strings, and my error message was missing the word "or".
- **My best program here:** [School Coop Item (Inheritance)](05-Inheritance/School%20Coop%20Item%20%28Inheritance%29)

---

## Final Reflection

### Did Pre-CS help me choose my college course?
Yes, Pre-CS helped me a lot. Before this strand, I wasn't sure what I wanted to take in college. Now I know I want to work with programming, because I love helping people make their lives easier with my programs. Building the Intramurals Scoreboard Tracker and seeing it work in the end showed me how good that feels. I'm still deciding between Computer Science and Information Technology, but I know my choice will be in this field.

> There is no wrong answer here. Finding out that programming is not for you is just as useful as finding out it is.

### My advice to an incoming Grade 11 Pre-CS learner
Don't be afraid of error messages. They look scary at first, but they usually tell you exactly which line is wrong. When your output doesn't match the expected one, compare it line by line, because small things like a missing word or a `null` can show you the bug. You will get stuck, and that's normal. Ask for help early instead of struggling alone, because every bug you fix makes you a better programmer. Keep going, and you'll be proud of what you build.
