import java.util.Objects;

public class Coach {

    private String firstName;
    private String familyName;
    private int birthDate;
    private int birthMonth;
    private int birthYear;

    public Coach(String firstName, String familyName, int birthDate, int birthMonth, int birthYear) {
        this.firstName = firstName;
        this.familyName = familyName;
        this.birthDate = birthDate;
        this.birthMonth = birthMonth;
        this.birthYear = birthYear;
    }

    public Coach() {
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
        Coach coach = (Coach) o;
        return birthDate == coach.birthDate && birthMonth == coach.birthMonth && birthYear == coach.birthYear && Objects.equals(firstName, coach.firstName) && Objects.equals(familyName, coach.familyName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, familyName, birthDate, birthMonth, birthYear);
    }
}
