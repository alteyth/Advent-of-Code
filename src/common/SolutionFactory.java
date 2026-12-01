package common;

public class SolutionFactory {
    public static Solution getSolution(int year, int day) {
        String className = String.format(
                "aoc%d.Day%dSolution", year, day
        );

        try {
            Class<?> clazz = Class.forName(className);

            if (!Solution.class.isAssignableFrom(clazz)) {
                throw new IllegalArgumentException(
                        "Class does not implement Solution: " + className
                );
            }

            return (Solution) clazz.getDeclaredConstructor().newInstance();

        } catch (ClassNotFoundException e) {
            throw new IllegalArgumentException(
                    "Solution not found: " + className, e
            );
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(
                    "Unable to instantiate: " + className, e
            );
        }
    }
}
