# AIPS Coding Challenge
Donovan Chong

### Assumption
- For the requirement `The 1.5 hour period with least cars (i.e. 3 contiguous half hour records)` we assume the output will contain the 3 time periods that constitute the 1.5 hours where the least number of cars were seen


### Testing

Tests can be run with `./gradlew test`

To run the jar file you will need to build the project with `./gradlew build`

The jar file can be executed from the root of this project with following 
```
java -jar ./build/libs/car-seek-1.0-SNAPSHOT.jar <fullpath-to-file>
```