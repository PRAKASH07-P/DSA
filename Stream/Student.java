package Tek_Pyramid.Stream;

import java.util.*;
import java.util.stream.Collectors;

public class Student {
    private String name;
    private double mark;

    public Student(String name,double mark){
        this.name=name;
        this.mark=mark;
    }

    public double getMark() {
        return mark;
    }

    public void setMark(double mark) {
        this.mark = mark;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Student student)) return false;
        return Double.compare(mark, student.mark) == 0 && Objects.equals(name, student.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, mark);
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", mark=" + mark +
                '}';
    }
}

class StudentStream{

    public static void getAllStudentNames(Student[]students){
        Arrays.stream(students).map(Student::getName).forEach(System.out::println);
    }

    public static void getAllStudentMarks(Student[]students){
        Arrays.stream(students).map(Student::getMark).forEach(System.out::println);
    }

    public static long totalNumberOfStudents(Student[]students){
        long count = Arrays.stream(students).count();
        return count;
    }

    public static Double averageMarkOfStudents(Student[]students){
        Double average = Arrays.stream(students).mapToDouble(Student::getMark).average().getAsDouble();

        return average;

    }

    public static Double maximaumMarks(Student[]students){
        Double max = Arrays.stream(students).mapToDouble(Student::getMark).max().getAsDouble();

        return max;
    }

    public static Double minimumMarks(Student[]students){
        Double min = Arrays.stream(students).mapToDouble(Student::getMark).min().getAsDouble();

        return min;

    }

    public static long scoreMoreThan60Marks(Student[]students){
        long count = Arrays.stream(students).filter(student -> student.getMark() > 60).count();
        return count;
    }

    public static void score40OrEqual(Student[]students){
        Arrays.stream(students).filter(student -> student.getMark()>=40).forEach(System.out::println);
    }

    public static void failedStudents(Student[]students){
       Arrays.stream(students).filter(student -> student.getMark()<40).forEach(System.out::println);
    }

    public static Map<String,Double> listIntoMap(Student[]students){
        Map<String, Double> collect = Arrays.stream(students).collect(Collectors.toMap(Student::getName, Student::getMark));

        return collect;
    }

    public static long aboveAverageStudents(Student[]students){
        double average = Arrays.stream(students).mapToDouble(Student::getMark).average().orElse(0);

        return Arrays.stream(students).filter(student -> student.getMark()>average).count();
    }

    public static void nameOfAboveAverageStudents(Student[]students){
        double average = Arrays.stream(students).mapToDouble(Student::getMark).average().orElse(0);
        Arrays.stream(students).filter(student -> student.getMark()>average).forEach(System.out::println);

    }
    
    public static List<String> topScorer(Student[]students){
        double max = Arrays.stream(students).mapToDouble(Student::getMark).max().orElse(Double.NaN);

        return Arrays.stream(students).filter(student -> student.getMark()==max).map(student -> student.getName()+" : "+student.getMark()).toList();
    }

    public static String secTopScorer(Student[]students){
        Double secondTopper = Arrays.stream(students).map(Student::getMark).distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElseThrow(() -> new RuntimeException("no second topper"));

        return Arrays.stream(students).filter(student -> student.getMark()==secondTopper).map(Student::getName).findFirst().orElseThrow(()->new RuntimeException("No student found"));
    }

    public static List<Student> marksBetween70And90(Student[]students){
        List<Student> listOfStudents = Arrays.stream(students).filter(student -> student.getMark() > 70 && student.getMark() < 90).toList();

        return listOfStudents;
    }

    public static boolean checkIfAllStudentsPassed(Student[]students){
        boolean isPassed = Arrays.stream(students).allMatch(student -> student.getMark() >= 40);
        return isPassed;
    }

    public static boolean checkIfAnyOneScored100(Student[]students){
        boolean isScored100 = Arrays.stream(students).anyMatch(student -> student.getMark() == 100);
        return isScored100;
    }

    public static Optional<Student> firstStudentScoredMoreThan80(Student[]students){
        Optional<Student> first = Arrays.stream(students).filter(student -> student.getMark() > 80).findFirst();

        return first;
    }

    public static long totalNumberOfStudentsscoredMore75(Student[]students){
        long count = Arrays.stream(students).filter(student -> student.getMark() >= 75).count();
        return count;
    }

    public static Student[] sortedByMarksDesc(Student[] students) {
        return Arrays.stream(students).sorted(Comparator.comparingDouble(Student::getMark).reversed()).toArray(Student[]::new);
    }


    public static void main(String[] args) {
        Student[] students = {
                new Student("John", 85),
                new Student("Michael", 100),
                new Student("David", 92),
                new Student("Joseph", 39),
                new Student("Paul", 100),
                new Student("Peter", 55),
                new Student("Daniel", 76),
                new Student("Matthew", 84),
                new Student("Thomas", 89),
                new Student("Andrew", 25)
        };

// 1.       getAllStudentNames(students);

// 2.         getAllStudentMarks(students);

// 3.      long l = totalNumberOfStudents(students);
//        System.out.println(l);

// 4.       OptionalDouble average=averageMarkOfStudents(students);
//        System.out.println(average);

// 5.       OptionalDouble maximum = maximaumMarks(students);
//        System.out.println(maximum);

// 7.       long markMoreThan60 = scoreMoreThan60Marks(students);
//        System.out.println(markMoreThan60);

// 8.       score40OrEqual(students);


// 9.           failedStudents(students);

// 10.       Map<String, Double> stringDoubleMap = listIntoMap(students);
//        System.out.println(stringDoubleMap);

// 11.       long average = aboveAverageStudents(students);
//        System.out.println(average);

//12.            nameOfAboveAverageStudents(students);

        List<String> topScorer = topScorer(students);
/*13.*/       System.out.println(topScorer);

//14.        String secTopScorer = secTopScorer(students);
//        System.out.println(secTopScorer);

//15.       List<Student> studentList = marksBetween70And90(students);
//        System.out.println(studentList);

///*16.*/        if(checkIfAllStudentsPassed(students)){
//            System.out.println("All students are pass");
//        }else{
//            System.out.println("Some of them failed");
//        }

//17.             if (checkIfAnyOneScored100(students)){
//                 System.out.println("Student was there who has reached 100");
//             }   else{
//                 System.out.println("there is no student who is reached 100");
//             }

//18.        Student student = firstStudentScoredMoreThan80(students).get();
//        System.out.println(student);

//19.        long count = totalNumberOfStudentsscoredMore75(students);
//        System.out.println("Total number of students Scored more than 75 "+"= "+ count);


//20.        Student[] students1 = sortedByMarksDesc(students);
//        System.out.println(Arrays.toString(students1));

    }
}
