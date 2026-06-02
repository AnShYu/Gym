import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Hall {

    private boolean open;
    private int maxNumberOfVisitors;
    private List<Coach> coaches = new ArrayList<>();

    public Hall (boolean open, int maxNumberOfVisitors) {
        this.open = open;
        this.maxNumberOfVisitors = maxNumberOfVisitors;
    }

// OPEN / CLOSE

    public boolean isOpen(){
        return open;
    }

    public void open() {
        this.open = true;
        System.out.println("Зал открыт!");
    }

    public void close() {
        this.open = false;
        System.out.println("Зал закрыт!");
    }

// Capacity

    public int getMaxNumberOfVisitors() {
        return maxNumberOfVisitors;
    }

    public void setMaxNumberOfVisitors(int maxNumberOfVisitors) {
        this.maxNumberOfVisitors = maxNumberOfVisitors;
        System.out.println("В зал может быть допущено не более " + maxNumberOfVisitors + "посетителей.");
    }

// Coaches

    public void addCoach(Coach coach) {
        coaches.add(coach);
        System.out.println("Добавили тренера: " + coach.getFirstName() + " " + coach.getFamilyName());
    }

    public boolean removeCoach(Coach coach) {
        for (int i = 0; i < coaches.size(); i++) {
            if (coach.equals(coaches.get(i))) {
                coaches.remove(i);
                return true;
            }
        }
        return false;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Hall hall = (Hall) o;
        return open == hall.open && maxNumberOfVisitors == hall.maxNumberOfVisitors && Objects.equals(coaches, hall.coaches);
    }

    @Override
    public int hashCode() {
        return Objects.hash(open, maxNumberOfVisitors, coaches);
    }
}
