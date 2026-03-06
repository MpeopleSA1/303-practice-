# Question 1 - MusicGroup Inheritance

Please read all the instructions and consider all **constraints** specified in the instructions before engaging in the exam.

---

Implement two classes: **Band** and **Orchestra**. Both classes should implement the interface **MusicGroup**.

## 1. Class `Band`

Class `Band` should have the variable `int[] memberIDs`. The 1-based index of a member is the member's ID. It should have the following methods:

- **`Band()`**: Initialize the empty array `memberIDs` to store 9 integer values. Assign the value 1 to each element in `memberIDs`. Print `"A new band has been formed"`.

- **`void calculateAvgAge(int[] age)`**: `age` contains the age of every member. Print the average age of the group with two digits after the decimal in the form `"The average age of the group is {avgAge}"`.

- **`void removeMember(int id)`**: Assign -1 to `memberIDs[id]`. Print `"Member with id: {id} has been removed"`. If the member has already been removed, print `"Member has already been removed"`.

## 2. Class `Orchestra`

Class `Orchestra` should have the variable `int[] memberIDs`. The 1-based index of a member is the member's ID. It should have the following methods:

- **`Orchestra()`**: Initialize the empty array `memberIDs` to store 9 integer values. Assign the value 1 to each element in `memberIDs`. Print `"A new orchestra has been formed"`.

- **`void calculateAvgAge(int[] age)`**: `age` contains the age of every member. Print the average age of the group with two digits after the decimal in the form `"The average age of the group is {avgAge}"`.

- **`void removeMember(int id)`**: Assign -1 to `memberIDs[id]`. Print `"Member with id: {id} has been removed"`. If the member has already been removed, print `"Member has already been removed"`.

- **`void transferMember(int fee, int id)`**: If the member is still in the group, then print `"Member with id: {id} has been transferred with a fee of {fee}"`. If the member has already been removed, print `"Member has already been removed"`.

---

**Note:** Please take a look at the locked stub code to better understand how your implementation of the required classes will be validated. The locked stub code in the editor provides the interface `MusicGroup` and also validates the implementation of the `Band` and `Orchestra` classes. Please use inheritance and encapsulation to minimize code repetition.

---

## Constraints

- 20 ≤ age ≤ 40

---

## Input Format for Custom Testing

| Line | Description |
|------|-------------|
| 1 | 9 space-separated integers representing the ages of band members |
| 2 | 9 space-separated integers representing the ages of orchestra members |
| 3 | Integer ID of first band member to remove |
| 4 | Integer ID of second band member to remove |
| 5 | Integer ID of first orchestra member to remove |
| 6 | Integer ID of second orchestra member to remove |
| 7 | Integer ID of third orchestra member to remove |
| 8 | Integer number of transfers |
| 9+ | Each transfer on its own line: `fee id` |

---

## Sample Case 0

### Sample Input for Custom Testing

```
25 33 28 36 22 39 35 30 27
30 24 29 35 21 37 26 32 28
9
5
4
2
2
1
500 7
```

### Sample Output

```
A new band has been formed
A new orchestra has been formed
The average age of the group is 30.56
The average age of the group is 29.11
Member with id: 9 has been removed
Member with id: 5 has been removed
Member with id: 4 has been removed
Member with id: 2 has been removed
Member has already been removed
Member with id: 7 has been transferred with a fee of 500
```

---

## Sample Case 1

### Sample Input for Custom Testing

```
22 28 35 30 26 40 33 24 31
20 34 27 39 23 36 29 38 25
7
3
6
1
1
2
300 4
750 8
```

### Sample Output

```
A new band has been formed
A new orchestra has been formed
The average age of the group is 29.89
The average age of the group is 30.11
Member with id: 7 has been removed
Member with id: 3 has been removed
Member with id: 6 has been removed
Member with id: 1 has been removed
Member has already been removed
Member with id: 4 has been transferred with a fee of 300
Member with id: 8 has been transferred with a fee of 750
```

---

Your output of your code should match the expected output exactly. Using custom log statements may result in your code failing all test cases. Please comment-out or remove any custom log statements that you used to debug your code before clicking the Submit button.
