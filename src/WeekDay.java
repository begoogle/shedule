import java.util.Objects;

public class WeekDay {
    private String name;
    private String[] slotList = new String[7];
    private boolean shedule_week_day = false;

    public enum DAYS {
        SUNDAY ("Воскресение"),
        MONDAY ("Понедельник"),
        TUESDAY ("Вторник"),
        WEDNESDAY ("Среда"),
        THURSDAY ("Четверг"),
        FRIDAY ("Пятница"),
        SATURDAY("Суббота");

        public String title;

        DAYS(String title) {
            this.title = title;
        }

        public String getTitle() {
            return title;
        }
    }

    public void Owerwriting(int number) {
        String[] slotList_temp = new String[7];

        for (int i = 0, j = 0; j < slotList.length - 1; i++, j++) {
            if (i == number) {
                j++;
            }

            slotList_temp[i] = slotList[j];
        }

        for (int i = 0; i < slotList_temp.length; i++) {
            slotList[i] = slotList_temp[i];
        }
    }

    public WeekDay(int dayNumber) throws Exception {
        if(dayNumber > 6 || dayNumber < 1) {
            throw(new Exception("Некорректный день недели!"));
        }
        this.name = DAYS.values()[dayNumber].getTitle();
    }

    public WeekDay(DAYS day) {
        this.name = day.getTitle();
    }

    public void add(int slotNumber, String title) throws Exception {
        if(slotNumber < 0 || slotNumber >= slotList.length) {
            throw new Exception("Некорректный номер слота!");
        }

        slotList[slotNumber] = title;
    }

    public void delete(int slotNumber) throws Exception {
        if(slotNumber < 0 || slotNumber >= slotList.length) {
            throw new Exception("Некорректный номер слота!");
        }

        Owerwriting(slotNumber);
    }

    public void print() {
        System.out.println("================="+ name +"===============");
        for(int i = 0; i < slotList.length; i++) {
            if(slotList[i] != null) {
                System.out.print(i + ") ");
                System.out.println(slotList[i]);
                shedule_week_day = true;
            }
        }
        if (!shedule_week_day) {
            System.out.println("В этот день расписаний нет");
        }
        System.out.println("==========================================");
        shedule_week_day = false;
    }

    public int getSubjectCount() {
        int count_item = 0;

        for (int i = 0; i < slotList.length; i++) {
            if (slotList[i] != null) {
                count_item++;
            }
        }
        return count_item;
    }

    public boolean findSlotByTitle(String title) {
        for (int i = 0; i < slotList.length; i++) {
            if (Objects.equals(slotList[i], title)) {
                System.out.print(title + " находится на " + i + " слоту");
                return true;
            }
        }
        return false;
    }
}
