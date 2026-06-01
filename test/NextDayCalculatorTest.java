import org.junit.jupiter.api.Test;
import src.NextDayCalculator;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NextDayCalculatorTest {

    @Test
    void nextDay0() {
        String inputDay = "01/01/2018";
        String expected = "02/01/2018";

        String result = NextDayCalculator.firstDay(inputDay);
        assertEquals(expected, result);
    }

    @Test
    void nextDay1(){
        String inputDay = "31/01/2018";
        String expected = "01/02/2018";

        String result = NextDayCalculator.firstDay(inputDay);
        assertEquals(expected, result);
    }

    @Test
    void nextDay2(){
        String inputDay = "30/04/2018";
        String expected = "01/05/2018";

        String result = NextDayCalculator.firstDay(inputDay);
        assertEquals(expected, result);
    }

    @Test
    void nextDay3(){
        String inputDay = "28/02/2018";
        String expected = "01/03/2018";

        String result = NextDayCalculator.firstDay(inputDay);
        assertEquals(expected, result);
    }

    @Test
    void nextDay4(){
        String inputDay = "29/02/2020";
        String expected = "01/03/2020";

        String result = NextDayCalculator.firstDay(inputDay);
        assertEquals(expected, result);
    }

    @Test
    void nextDay5(){
        String inputDay = "31/12/2018";
        String expected = "01/01/2019";

        String result = NextDayCalculator.firstDay(inputDay);
        assertEquals(expected, result);
    }

}