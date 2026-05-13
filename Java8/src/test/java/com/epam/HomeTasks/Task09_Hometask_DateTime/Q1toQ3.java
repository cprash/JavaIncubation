package com.epam.HomeTasks.Task09_Hometask_DateTime;

import java.time.*;
import java.time.temporal.ChronoField;
import java.time.temporal.TemporalAccessor;
import java.time.temporal.TemporalAdjusters;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Q1toQ3 {
    public static void main(String[] args) {
      /*  Predicate<LocalDate> pred = (date) -> date.equals(LocalDate.now().minusDays(1));
        LocalDate yesterday = LocalDate.of(2024, 5, 8);
        boolean test = pred.test(yesterday);
        System.out.println("Given date is yesterday's date : " + test);


        Supplier<LocalTime> timeInEst = () -> {
            ZoneId zoneId = ZoneId.of("America/Toronto");
            return LocalTime.now(zoneId);
        };

        System.out.println(timeInEst.get());

        Supplier<LocalDate> nextThurs = () -> LocalDate.now().with(TemporalAdjusters.next(DayOfWeek.THURSDAY));
        Supplier<LocalDate> nextThursday = () -> LocalDate.now().with(TemporalAdjusters.next(DayOfWeek.THURSDAY));
        System.out.println("NEXT FRIDAY:"+LocalDate.now().with(TemporalAdjusters.next(DayOfWeek.FRIDAY)));
        System.out.println("NEXT THURSDAY:" + nextThursday.get());

        LocalDate date = LocalDate.of(2024, 11, 28);
        int ordinal = getOrdinal(date);
wi
        System.out.println(ordinal);*/

        LocalDate Sunday = LocalDate.of(2025, 1, 18).with(TemporalAdjusters.next(DayOfWeek.SUNDAY));
        System.out.println(Sunday.minusDays(90));
    }

    private static int getOrdinal(LocalDate temporal) {
        return temporal.get(ChronoField.ALIGNED_WEEK_OF_MONTH);
    }
}
