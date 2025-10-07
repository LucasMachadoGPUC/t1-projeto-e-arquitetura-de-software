package br.pucrs.lucasmachadog.demo.util;

import java.time.LocalDate;
import java.time.Period;

public class DateUtil {

    public static boolean moreThanYears(LocalDate from, int years) {
        if (from == null) {
            return false;
        }
        return Period.between(from, LocalDate.now()).getYears() > years;
    }
}
