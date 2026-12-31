# Linear Search in Java(Here i use ChatGPT for Making Conceptual Notes in Md file Reagarding Linear Search)

> **Topic:** Java Arrays and Searching  
> **Level:** Beginner to Intermediate  
> **Goal:** Learn how to search an array one element at a time, find an element's index, and handle cases where the target is missing or duplicated.

---

## 1. What Is Searching?

Searching means checking whether a particular value exists in a collection of data and, when required, finding its position.

For example:

```java
int[] numbers = {10, 20, 30, 40, 50};
int target = 30;
```

The goal is to find `30` in the array. Since `30` is the third element, its index is `2` because Java arrays use **zero-based indexing**.

- Element/value: `30`
- Index: `2`

Do not confuse an element's value with its index.

## 2. What Is Linear Search?

**Linear Search** is a searching algorithm that checks array elements sequentially, one by one, until:

1. It finds the target value, or
2. It reaches the end of the array without finding the target.

Linear Search works on both **sorted and unsorted arrays**.

### Visual example

Search for `30` in this array:

```text
Index:    0    1    2    3    4
Array:   [10] [20] [30] [40] [50]
                    ^
                 Target found
```

The algorithm checks:

1. Index `0`: `10` is not `30`.
2. Index `1`: `20` is not `30`.
3. Index `2`: `30` matches the target.
4. The search can stop because the target has been found.

## 3. Basic Linear Search Program

```java
public class BasicLinearSearch {

    public static void main(String[] args) {

        int[] numbers = {15, 25, 35, 45, 55};
        int target = 35;

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] == target) {
                System.out.println("Found element " + target
                        + " at index: " + i);
                break;
            }
        }
    }
}
```

**Output:**

```text
Found element 35 at index: 2
```

### Explanation

```java
int[] numbers = {15, 25, 35, 45, 55};
```

Creates the array that will be searched.

```java
int target = 35;
```

Stores the value we want to find.

```java
for (int i = 0; i < numbers.length; i++)
```

Visits each valid array index, starting at `0` and continuing while `i` is less than the array length.

```java
if (numbers[i] == target)
```

Compares the current array element with the target. The `==` operator checks whether the two integer values are equal.

```java
System.out.println("Found element ... at index: " + i);
```

Displays the index where the matching value was found.

```java
break;
```

Stops the loop immediately after the first match. Without `break`, the loop continues checking the remaining elements.

> **Good practice:** Use `numbers.length` instead of hardcoding `5`. If the array size changes later, the loop condition will still be correct.

## 4. Dry Run: Follow the Search Step by Step

Given:

```java
int[] numbers = {15, 25, 35, 45, 55};
int target = 35;
```

| Iteration | `i` | `numbers[i]` | Is it equal to `35`? | Action |
|---:|---:|---:|---|---|
| 1 | 0 | 15 | No | Continue |
| 2 | 1 | 25 | No | Continue |
| 3 | 2 | 35 | Yes | Print index `2` and stop |

The loop checks three elements. It does not need to check indexes `3` and `4` because `break` ends the loop after the match.

## 5. Handling a Target That Is Not Found

A basic search program that only prints when it finds a value produces no message when the target is absent. We can fix this by tracking the index where the target was found.

A common approach is to initialize an index variable to `-1`:

```java
int foundIndex = -1;
```

Why `-1`? Valid indexes in a Java array start at `0`. Therefore, `-1` can be used as a marker meaning **not found**.

### Complete example

```java
public class LinearSearchNotFound {

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};
        int target = 100;

        int foundIndex = -1;

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] == target) {
                foundIndex = i;
                break;
            }
        }

        if (foundIndex != -1) {
            System.out.println("Element found at index: " + foundIndex);
        } else {
            System.out.println("Element not found!");
        }
    }
}
```

**Output:**

```text
Element not found!
```

### How the `foundIndex` approach works

- Initially, `foundIndex` is `-1`, meaning no match has been found yet.
- When a match is found, assign its index to `foundIndex`.
- After the loop, check whether `foundIndex` is still `-1`.
- If it is not `-1`, the element was found. Otherwise, it was not found.

## 6. Alternative: Use a Boolean Flag

You can also track whether the target was found with a boolean variable.

```java
int target = 100;
boolean found = false;

for (int i = 0; i < numbers.length; i++) {

    if (numbers[i] == target) {
        System.out.println("Element found at index: " + i);
        found = true;
        break;
    }
}

if (!found) {
    System.out.println("Element not found!");
}
```

Both approaches are valid:

| Approach | Useful when |
|---|---|
| `foundIndex = -1` | You need to keep and use the matching index after the loop |
| `boolean found = false` | You only need to know whether a match exists |

For practice with array indexes, the `foundIndex` approach is especially useful.

## 7. Linear Search With User Input (`Scanner`)

This version asks the user to enter the array elements and the target value.

```java
import java.util.Scanner;

public class LinearSearchWithInput {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] numbers = new int[5];

        // Read the array elements.
        System.out.println("===== ENTER ARRAY ELEMENTS =====");

        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        // Read the target value.
        System.out.print("Enter number to search: ");
        int target = scanner.nextInt();

        // Search for the target.
        int foundIndex = -1;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                foundIndex = i;
                break;
            }
        }

        // Display the result.
        if (foundIndex != -1) {
            System.out.println("Element found at index: " + foundIndex);
        } else {
            System.out.println("Element not found!");
        }

        scanner.close();
    }
}
```

This beginner version assumes the user enters integers. Handling non-numeric input is a separate input-validation topic.

## 8. Finding Duplicate Occurrences

An array can contain the same value more than once.

```java
int[] numbers = {10, 20, 30, 20, 40, 20, 50};
int target = 20;
```

If you want to find **only the first occurrence**, use `break` after a match.

If you want to find **all occurrences**, do not use `break`:

```java
int count = 0;

for (int i = 0; i < numbers.length; i++) {

    if (numbers[i] == target) {
        System.out.println("Found at index: " + i);
        count++;
    }
}

System.out.println("Total occurrences: " + count);
```

**Output:**

```text
Found at index: 1
Found at index: 3
Found at index: 5
Total occurrences: 3
```

The `count` variable is an example of a **counter**: it increases by one each time a matching element is found.

## 9. Finding the First and Last Occurrence

To find both the first and last index, continue through the entire array and update the indexes whenever a match is found.

```java
int[] numbers = {10, 20, 30, 20, 40, 20, 50};
int target = 20;

int firstIndex = -1;
int lastIndex = -1;
int count = 0;

for (int i = 0; i < numbers.length; i++) {

    if (numbers[i] == target) {

        if (firstIndex == -1) {
            firstIndex = i;
        }

        lastIndex = i;
        count++;
    }
}

if (firstIndex == -1) {
    System.out.println("Element not found!");
} else {
    System.out.println("First index: " + firstIndex);
    System.out.println("Last index: " + lastIndex);
    System.out.println("Total occurrences: " + count);
}
```

**Output:**

```text
First index: 1
Last index: 5
Total occurrences: 3
```

## 10. Time and Space Complexity

Let `n` represent the number of elements in the array.

| Case | Time complexity | Explanation |
|---|---|---|
| Best case | `O(1)` | The target is at index `0`, so only one comparison is needed. |
| Average case | `O(n)` | A successful search checks about half the elements on average. |
| Worst case | `O(n)` | The target is last or does not exist, so every element is checked. |

**Space complexity:** `O(1)` auxiliary space. The algorithm uses only a fixed number of extra variables, regardless of the array size.

### Important points

- Linear Search works with sorted and unsorted arrays.
- In the worst case, it checks every element.
- It is simple and useful for small arrays or data that is not sorted.
- For a large sorted array, Binary Search may be more efficient, but Binary Search requires sorted data.

## 11. Common Beginner Mistakes

### Mistake 1: Confusing value and index

For this array:

```java
int[] numbers = {15, 25, 35, 45, 55};
```

The value `35` is at index `2`. The value is not the index.

### Mistake 2: Hardcoding the array length

Less flexible:

```java
for (int i = 0; i < 5; i++)
```

Better:

```java
for (int i = 0; i < numbers.length; i++)
```

### Mistake 3: Forgetting the not-found case

If you only print inside the `if` statement, the program prints nothing when there is no match. Use `foundIndex = -1` or a boolean flag to handle this case.

### Mistake 4: Using `break` when searching for every occurrence

`break` stops the loop after the first match. Remove it when you need all matching indexes or the total occurrence count.

### Mistake 5: Using `=` instead of `==` in the comparison

Use:

```java
if (numbers[i] == target)
```

`==` compares values. A single `=` is the assignment operator.

## 12. Practice Exercises

Complete these in order. Try writing each program yourself before checking examples.

### Exercise 19 — Basic Linear Search

Create an array:

```java
int[] numbers = {15, 25, 35, 45, 55};
```

Search for `35` and display its index.

**Expected result:**

```text
Found element 35 at index: 2
```

### Exercise 20 — Element Not Found

Create an array:

```java
int[] numbers = {10, 20, 30, 40, 50};
```

Search for `100`. Use `foundIndex`, initialized to `-1`, and display `Element not found!` if there is no match.

### Exercise 21 — User Input Search

- Create an array of 10 integers.
- Take all 10 elements from the user using `Scanner`.
- Ask the user for a target number.
- Search for it using Linear Search.
- Display its index or a not-found message.

### Exercise 22 — Find All Occurrences

Create this array:

```java
int[] numbers = {10, 20, 30, 20, 40, 20, 50};
```

Search for `20`. Display every matching index and the total number of occurrences.

**Expected indexes:** `1`, `3`, `5`  
**Expected occurrence count:** `3`

### Exercise 23 — First Index, Last Index, and Count

- Create an array of 10 integers and take input from the user.
- Ask the user for a target number.
- Display whether the number exists.
- Display its first index and last index.
- Display the total number of occurrences.

**Hint:** Use a loop without `break` and maintain `firstIndex`, `lastIndex`, and `count` variables.

## 13. Quick Knowledge Check

1. What is Linear Search?
2. Why does a search loop usually use `i < numbers.length`?
3. What is the difference between a value and its index?
4. Why is `-1` useful for `foundIndex`?
5. What does `break` do?
6. How do you find every occurrence of a target?
7. What is the worst-case time complexity of Linear Search?
8. Does Linear Search require the array to be sorted?

### Answers for revision

1. It checks elements sequentially, one by one.
2. It visits every valid index without accessing an out-of-range position.
3. A value is the data stored; an index is its position in the array.
4. `-1` is not a valid array index, so it can represent “not found.”
5. It exits the nearest loop or switch statement.
6. Continue through the array without using `break` after the first match.
7. `O(n)`.
8. No. It works on sorted and unsorted arrays.

---

## Lesson Summary

Linear Search is a foundational array-searching algorithm. You should be able to:

- Search for a target value in an array.
- Return or print the first matching index.
- Handle a target that does not exist.
- Find all occurrences of a duplicate value.
- Find the first index, last index, and occurrence count.
- Explain its best-, average-, and worst-case time complexity.

**Next topic:** Reversing an array in Java.
