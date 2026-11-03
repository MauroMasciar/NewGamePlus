package com.masciar.util;

import com.masciar.logging.ErrorHandler;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.Arrays;
import java.util.List;

public class DateUtils {
    public static String getFormattedDate() {
        String date;
        date = LocalDate.now().getYear() + "-" + LocalDate.now().getMonthValue() + "-" + LocalDate.now().getDayOfMonth();
        return date;
    }

    public static String getFormattedDateTime() {
        String time, sHour, sMinute, sSecond;
        int hour, minute, second;
        String monthValue, dayOfMonth;
        hour = LocalTime.now().getHour();
        minute = LocalTime.now().getMinute();
        second = LocalTime.now().getSecond();

        if(second < 10) sSecond = "0" + second;
        else sSecond = String.valueOf(second);

        if(minute < 10) sMinute = "0" + minute;
        else sMinute = String.valueOf(minute);

        if(hour < 10) sHour = "0" + hour;
        else sHour = String.valueOf(hour);

        if(LocalDate.now().getMonthValue() < 10) monthValue = "0" + LocalDate.now().getMonthValue();
        else monthValue = "" + LocalDate.now().getMonthValue();

        if(LocalDate.now().getDayOfMonth() < 10) dayOfMonth = "0" + LocalDate.now().getDayOfMonth();
        else dayOfMonth = "" + LocalDate.now().getDayOfMonth();

        time = LocalDate.now().getYear() + "-" + monthValue + "-" + dayOfMonth + " " + sHour + ":" + sMinute + ":" + sSecond;
        return time;
    }

    public static String formatDateFromString(String dateString, int opt) {
        List<String> dateArray = Arrays.asList(dateString);
        DateTimeFormatter formatterFlex = new DateTimeFormatterBuilder()
                .appendOptional(DateTimeFormatter.ofPattern("yyyy-M-d HH:mm:ss"))
                .appendOptional(DateTimeFormatter.ofPattern("yyyy-M-d"))
                .appendOptional(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))
                .appendOptional(DateTimeFormatter.ofPattern("yyyy/MM/dd'T'HH:mm:ss"))
                .appendOptional(DateTimeFormatter.ISO_DATE_TIME)
                .toFormatter();
        DateTimeFormatter formatter;

        if(opt == 1) 
            formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        else if(opt == 2)
            formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        else if(opt == 3)
            formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        else if(opt == 4)
            formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        else if(opt == 5)
            formatter = DateTimeFormatter.ofPattern("HH:mm");
        else
            formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        
        String result = "";
        for (String fechaTexto : dateArray) {
            try {
                LocalDateTime fecha = LocalDateTime.parse(fechaTexto, formatterFlex);
                result = fecha.format(formatter);
            } catch (NullPointerException e) {
                return "No registrado";
            } catch (java.time.format.DateTimeParseException e) {
                return "Fecha inválida";
            } catch (Exception e) {
                ErrorHandler.handle(e);
            }
        }
        return result;
    }

    public static String formatUnixDate(int date) {
        return Instant.ofEpochSecond(date).atZone(ZoneId.systemDefault()).format(DateTimeFormatter.ofPattern("YYYY-MM-dd HH:mm:ss"));
    }
}
