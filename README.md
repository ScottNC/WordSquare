# Word Square Generator

## Overview

This project builds a word square from a given number `n` and string `s`. This program will rearrange the string into a square of words of size `n x n`.

Example Input: `n = 4` and `s = aaccdeeeemmnnnoo`

Output: 
```
moan
once
acme
need
```

The words need to be the same for rows and for columns. For example both the first row and column spell the word `moan`.

## Requirements

This project uses:
- Java 25
- Apache Maven 3.9

## Running Program

Here are a few examples of inputs to run on the command line:

`mvn clean compile exec:java -Dexec.args="4 aaccdeeeemmnnnoo"`

`mvn clean compile exec:java -Dexec.args="5 aaaeeeefhhmoonssrrrrttttw"`

The program will only run of the string has a length equal to the square of the number.

Using Maven will show you the total time it took to run.

## Complexity

### Depth-First Search

This program uses a depth first search to find the first possible solution to the word square problem even though there may be multiple.

For example using `5` and `aaaeeeefhhmoonssrrrrttttw` as my arguments the output will be:

```
feast
earth
armer
steno
throw
```

even though there is another solution:

```
feast
earth
armor
stone
threw
```

The outputs have two Es and two Os swapped and since E appears earlier in the alphabet the solution with Es towards the start of the square take priority.

### Storing the Square

There are many ways to store a grid of characters in Java but given 2x2 dimensional arrays are difficult to maintain, this program stores a list of indices instead. I have chosen this approach as removing or adding an integer from a list is less complex and cheaper than removing words from a grid as well as finding their coordinates.

Here's an example of how it works:

If I have a dictionary `["cat", "dog", "ant"]`, We can store `[2, 0, 1]` to represent the square `ant, cat, dog`. This is enough information to print the word square when a solution is found.


### Looping Through the Dictionary

If we try every dictionary word at every row, the complexity becomes O(Dⁿ), where D is the number of available words. As n increases the time taken will increase exponentially. For example, with 10,000 words, 10,000⁵ is significantly larger than 10,000⁴. This is costly but we can reduce the amount of words.

The initial solution to the problem was to create a smaller dictionary. Given all words are going to have length n we can filter by length. We can also filter by finding if the letters in a word can be made from the words in the input. We can call the length of the subset F where F<<D so O(Fⁿ) is cheaper. However, as n increases F also increases.

Mapping the prefixes narrows the possible values even further. This is done by storing each possible prefix with an index to the position of the word on the filtered dictionary, F. If P is the average amount of words in each prefix map and P<<F the O(Pⁿ) is the cheapest search method. For example with the dictionary ["cat", "car", "cut", "dog"], the prefix map will be {c: [0,1,2], ca: [0,1], cu: [2], d: [3], do: [3]}.

## Future Work

- Set this up as an API server with input number and string as query parameters.
- Use dictionaries from other languages or different scripts (i.e French or Greek).
- Use multithread searching to increase speed.
