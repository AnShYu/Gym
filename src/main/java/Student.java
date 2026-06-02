import java.util.Objects;

public class Student {

    private String firstName;
    private String familyName;
    private int birthDate;
    private int birthMonth;
    private int birthYear;

    public Student(String firstName, String familyName, int birthDate, int birthMonth, int birthYear) {
        this.firstName = firstName;
        this.familyName = familyName;
        this.birthDate = birthDate;
        this.birthMonth = birthMonth;
        this.birthYear = birthYear;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getFamilyName() {
        return familyName;
    }

    public void setFamilyName(String familyName) {
        this.familyName = familyName;
    }

    public int getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(int birthDate) {
        this.birthDate = birthDate;
    }

    public int getBirthMonth() {
        return birthMonth;
    }

    public void setBirthMonth(int birthMonth) {
        this.birthMonth = birthMonth;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public void setBirthYear(int birthYear) {
        this.birthYear = birthYear;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return birthDate == student.birthDate && birthMonth == student.birthMonth && birthYear == student.birthYear && Objects.equals(firstName, student.firstName) && Objects.equals(familyName, student.familyName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, familyName, birthDate, birthMonth, birthYear);
    }
}
