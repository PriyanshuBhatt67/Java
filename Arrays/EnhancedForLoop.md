# The Syntax of Enhanced For Loop(also called  for-each loop) in java is
  
  for(dataType variable : arrayOrCollection)
  {
    // code to execute for each element
  }

  Read the colon(`: ` ) as ` in ` - for example , " for each `element/variable` in `arrayOrCollection` "

 ## Parts of Syntax

* dataType: A type compatible with the elements inside the array or collection.
* variable: A local variable that holds the current element on each pass and only exists inside the loop body.
* arrayOrCollection: Any array or object implementing Iterable (such as ArrayList or Queue).

 ## Quick Example

```java
int[] numbers = {3, 9, 5, -5};

for (int num : numbers) {
    System.out.println(num);
}
```

### This prints `3`, `9`, `5`, and `-5` on separate lines without needing an index counter like i.

 
## Key rules to keep in mind

* ### No index access: 
It steps through every element in order from start to finish, so use a standard for loop if you need the index, a custom step size, or partial traversal.
* ### Reassigning doesn't change the array: 
Because variable holds a copy of each value, changing num inside the loop won't modify the original array.