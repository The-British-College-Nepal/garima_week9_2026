
package streams;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Functional Stream pipelines for Student analytics and numeric streams.
 */
public class StreamAnalytics {

    // Task 1: Returns students with grades above the threshold.
    public List<Student> getHighScoringStudents(List<Student> students) {
        return students.stream()
                .filter(s -> s.getGrade() > StreamConfig.GRADE_THRESHOLD)
                .collect(Collectors.toList());
    }

    // Task 1: Returns uppercase student names in alphabetical order.
    public List<String> getUpperCaseSortedNames(List<Student> students) {
        return students.stream()
                .map(s -> s.getName().toUpperCase())
                .sorted()
                .collect(Collectors.toList());
    }

    // Task 1: Calculates the average grade.
    public double getAverageGrade(List<Student> students) {
        return students.stream()
                .mapToDouble(Student::getGrade)
                .average()
                .orElse(0.0);
    }

    // Task 2: Returns cubes of all integers in the inclusive range.
    public List<Integer> getCubesInRange(int startInclusive, int endInclusive) {
        return IntStream.rangeClosed(startInclusive, endInclusive)
                .map(n -> n * n * n)
                .boxed()
                .collect(Collectors.toList());
    }

    // Task 2: Generates random integers from 1 to 5 and removes duplicates.
    public List<Integer> generateUniqueRandoms(int count) {
        return Stream.generate(Math::random)
                .map(n -> (int) (n * 5 + 1))
                .limit(count)
                .distinct()
                .collect(Collectors.toList());
    }
}
