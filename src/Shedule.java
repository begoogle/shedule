public class Shedule {
    private WeekDay[] dayList = new WeekDay[7];

    public Shedule() {
        WeekDay.DAYS[] weekDayList = WeekDay.DAYS.values();

        for (int i = 0; i < weekDayList.length; i++) {
            dayList[i] = new WeekDay(weekDayList[i]);
        }
    }

    public void add(int dayNumber, int slot, String title) throws Exception {
        if(dayNumber > 6 || dayNumber < 1) {
            throw(new Exception("Некорректный день недели!"));
        }
        dayList[dayNumber].add(slot, title);
    }

    public void delete(int dayNumber, int slot) throws Exception {
        if(dayNumber > 6 || dayNumber < 1) {
            throw(new Exception("Некорректный день недели!"));
        }
        dayList[dayNumber].delete(slot);
    }

    public void printAll() {
        for (int i = 1; i < dayList.length; i++) {
            dayList[i].print();
        }
    }

    public int findTitle(String title) {
        for (int i = 0; i < dayList.length; i++) {
            if (dayList[i].findSlotByTitle(title)) {
                System.out.println(" в " + i + " день");
                return 0;
            }
        }
        System.out.println("Ничего не найдено");
        return -1;
    }

    public void printStats() {
        int all_count_item = 0;
        int max_count_item_week = dayList[0].getSubjectCount();
        WeekDay.DAYS name_max_item_day = WeekDay.DAYS.values()[1];

        for (int i = 0; i < dayList.length; i++) {
            all_count_item += dayList[i].getSubjectCount();
            if (dayList[i].getSubjectCount() > max_count_item_week) {
                max_count_item_week = dayList[i].getSubjectCount();
                name_max_item_day = WeekDay.DAYS.values()[i];
            }
        }

        System.out.println("Кол-во предметов за всю неделю -> " + all_count_item);
        System.out.println("В " + name_max_item_day.getTitle() + " всего " + max_count_item_week + " предметов");
    }

    public void printDay(int dayNumber) throws Exception {
        if(dayNumber > 6 || dayNumber < 1) {
            throw(new Exception("Некорректный день недели!"));
        }
        dayList[dayNumber].print();
    }

}
