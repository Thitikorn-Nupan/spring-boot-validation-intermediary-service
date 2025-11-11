package com.ttknp.validation;

import com.ttknp.validation.model.DayOfWeek;
import com.ttknp.validation.model.Status;
import com.ttknp.validation.model.Student;
import com.ttknp.validation.services.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@SpringBootApplication
public class UnderstandValidationServiceApplication {

    private static final Logger log = LoggerFactory.getLogger(UnderstandValidationServiceApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(UnderstandValidationServiceApplication.class, args);
        // DataTypeShowcase data = new DataTypeShowcase();
    }

    private static void checkCaseEnglishLanguage() {
        String text1 = "hello world";
        String text2 = "hello_world@gmail.com";
        String text3 = "บริษัท";
        String text4 = "she's mine";
        String text5 = "[$!@#$%^&*()_+ what you%&]";

        log.info("text1 : {} , text2 : {} , text3 : {} , text4 : {} , text5 : {}" ,
                ValidateHelperService.isEnglishLanguage(text1),
                ValidateHelperService.isEnglishLanguage(text2),
                ValidateHelperService.isEnglishLanguage(text3),
                ValidateHelperService.isEnglishLanguage(text4),
                ValidateHelperService.isEnglishLanguage(text5));
    }

    private static void checkCaseThaiLanguage() {
        String text1 = "hello world";
        String text2 = "hello_world@gmail.com";
        String text3 = "บริษัท";
        String text4 = "she's mine";
        String text5 = "[$!@#$%^&*()_+ อะไรวะ %&]";
        log.info("text1 : {} , text2 : {} , text3 : {} , text4 : {} , text5 : {}" ,
                ValidateHelperService.isThaiLanguage(text1),
                ValidateHelperService.isThaiLanguage(text2),
                ValidateHelperService.isThaiLanguage(text3),
                ValidateHelperService.isThaiLanguage(text4),
                ValidateHelperService.isThaiLanguage(text5));
    }

    private static void checkCaseEmptyString() {
        String text1 = "hello world";
        String text2 = "";
        String text3 = null;
        String text4 = "              ";
        log.info("text1 : {} , text2 : {} , text3 : {} : text4 : {} " ,
                ValidateHelperService.isNotEmptyString(text1),
                ValidateHelperService.isNotEmptyString(text2),
                ValidateHelperService.isNotEmptyString(text3),
                ValidateHelperService.isNotEmptyString(text4));
    }

    private static void checkCaseEmptyArrayString() {
        String[] text1 = {"hello world","1","123"};
        String[] text2 = {};
        String[] text3 = null;
        String[] text4 = {"              ","123","   "};
        log.info("text1 : {} , text2 : {} , text3 : {} : text4 : {} , text5 : {}" ,
                ValidateHelperService.isNotEmptyOnceArrayAndValueStringThenExit(text1),
                ValidateHelperService.isNotEmptyOnceArrayAndValueStringThenExit(text2),
                ValidateHelperService.isNotEmptyOnceArrayAndValueStringThenExit(text3),
                ValidateHelperService.isNotEmptyOnceArrayAndValueStringThenExit(text4) ,
                ValidateHelperService.isNotEmptyArrayAndValueString(text4).get("totalEmpty"));
    }

    private static void checkCaseDateString() {
        String date1 = "2024/12/09", format1 = "yyyy/MM/dd"; // yyyy/MM/dd
        String date2 = "2024-12-09", format2 = "yyyy-MM-dd"; // yyyy-MM-dd
        Date dataDate = DateAndTimestampHelperService.convertStringToDateCustomFormat(date2,format2);
        log.info("string date : {} class date : {} string date : {}",
                date2,
                dataDate,
                DateAndTimestampHelperService.convertDateToStringCustomFormat(dataDate,format2));
    }

    private static void checkCaseStringDateFormatToDate() {
        String date1 = "2024-12-09"; // yyyy-MM-dd
        String date2 = "2017-12-31T23:59:59.999+07:00"; // yyyy-MM-dd'T'HH:mm:ss.SSSXXX
        String date3 = "2023-10-27T15:30:00"; // yyyy-MM-dd'T'HH:mm:ss
        String date4 = "2023-10-27T14:30:55.123"; // yyyy-MM-dd'T'HH:mm:ss.SSS
        String date5 = "23:59"; // HH:mm
        String date6 = "23:59:36"; // HH:mm:ss
        String date7 = "23:59:36.123"; // HH:mm:ss.SSS
        String date8 = "01/12/2026"; // dd/MM/yyyy
        log.info("date class date1 : {} \n date class date2 : {} \n date class date3 : {} \n date class date4 : {} \n date class date5 : {} \n date class date6 : {} , \n date class date7 : {} , \n date class date8 : {} " ,
                DateAndTimestampHelperService.convertStringToDateFormatYYYYMMDD(date1),
                DateAndTimestampHelperService.convertStringToDateFormatISO8601(date2),
                DateAndTimestampHelperService.convertStringToDateFormatYYYYMMDDHH24MISS(date3),
                DateAndTimestampHelperService.convertStringToDateFormatYYYYMMDDHH24MISSmsec(date4),
                DateAndTimestampHelperService.convertStringToDateFormatHH24MI(date5),
                DateAndTimestampHelperService.convertStringToDateFormatHH24MISS(date6),
                DateAndTimestampHelperService.convertStringToDateFormatHH24MISSmsec(date7),
                DateAndTimestampHelperService.convertStringToDateFormatDdMMyyyyLocaleUS(date8)
                );
    }

    private static void checkCaseStringDateFormatToSQLTimestamp(){
        String date1 = "2024-12-09"; // yyyy-MM-dd
        String date2 = "2017-12-31T23:59:59.999+07:00"; // yyyy-MM-dd'T'HH:mm:ss.SSSXXX
        String date3 = "2023-10-27T15:30:00"; // yyyy-MM-dd'T'HH:mm:ss
        String date4 = "2023-10-27T14:30:55.123"; // yyyy-MM-dd'T'HH:mm:ss.SSS
        String date5 = "23:59"; // HH:mm
        String date6 = "23:59:36"; // HH:mm:ss
        String date7 = "23:59:36.123"; // HH:mm:ss.SSS
        String date8 = "01/12/2026"; // dd/MM/yyyy
        log.info("date class date1 : {} \n date class date2 : {} \n date class date3 : {} \n date class date4 : {} \n date class date5 : {} \n date class date6 : {} , \n date class date7 : {} , \n date class date8 : {} " ,
                DateAndTimestampHelperService.convertStringYYYYMMDDToSQLTimestamp(date1),
                DateAndTimestampHelperService.convertStringISO8601oSQLTimestamp(date2),
                DateAndTimestampHelperService.convertStringYYYYMMDDHH24MISSSQLTimestamp(date3),
                DateAndTimestampHelperService.convertStringYYYYMMDDHH24MISSmsecSQLTimestamp(date4),
                DateAndTimestampHelperService.convertStringHH24MISQLTimestamp(date5),
                DateAndTimestampHelperService.convertStringHH24MISSSQLTimestamp(date6),
                DateAndTimestampHelperService.convertStringHH24MISSmsecSQLTimestamp(date7),
                DateAndTimestampHelperService.convertStringDdMMyyyyLocaleUSSQLTimestamp(date8)
        );
    }

    private static void checkCaseBooleanType() {
        String bool1 = "true";
        Object bool2 = "false";
        Boolean bool3 = true;
        boolean bool4 = false;
        Boolean bool5 = null;
        Object bool6 = null;
        log.info("bool1 : {} bool2 : {} bool3 : {} : bool4 : {} : bool5 : {} , bool6 : {} " ,
                ValidateHelperService.isBooleanType(bool1),
                ValidateHelperService.isBooleanType(bool2),
                ValidateHelperService.isBooleanType(bool3),
                ValidateHelperService.isBooleanType(bool4),
                ValidateHelperService.isBooleanType(bool5),
                ValidateHelperService.isBooleanType(bool6));
    }

    private static void checkCaseNumericType() {
        Double double1 = 1.1d;
        double double2 = 1.1d;
        String double3 = "1.1";
        int integer4 = 1;
        Integer integer5 = 1;
        Double double6 = null;
        Integer integer7 = null;
        Object double8 = null;
        Object integer9 = "1.1";
        Object integer10 = 1.1;
        float float11 = 1.1f;
        Float float12 = 1.1f;
        Float float13 = null;
        BigDecimal bigDecimal14 = BigDecimal.valueOf(13652);
        log.info("double1 : {} , double2 : {} , double3 : {} , integer4 : {} , integer5 : {} , double6 : {} , integer7 : {} , double8 : {} , integer9 : {} , integer10 : {} , float11 : {} , float12 : {} , float13 : {} , bigDecimal14 : {} " ,
                ValidateHelperService.isNumericType(double1),
                ValidateHelperService.isNumericType(double2),
                ValidateHelperService.isNumericType(double3),
                ValidateHelperService.isNumericType(integer4),
                ValidateHelperService.isNumericType(integer5),
                ValidateHelperService.isNumericType(double6),
                ValidateHelperService.isNumericType(integer7),
                ValidateHelperService.isNumericType(double8),
                ValidateHelperService.isNumericType(integer9),
                ValidateHelperService.isNumericType(integer10),
                ValidateHelperService.isNumericType(float11),
                ValidateHelperService.isNumericType(float12),
                ValidateHelperService.isNumericType(float13),
                ValidateHelperService.isNumericType(bigDecimal14)
                );
    }

    private static void checkCaseNumericFromString() {
        String string1 = "1.1";
        String string2 = "1";
        String string3 = null;
        String string4 = "10AD";
        log.info("string1 : {} , string2 : {} , string3 : {} , string4 : {} " ,
                ValidateHelperService.isNumeric(string1),
                ValidateHelperService.isNumeric(string2),
                ValidateHelperService.isNotEmptyString(string3) ? ValidateHelperService.isNumeric(string3) : false,
                ValidateHelperService.isNumeric(string4)
        );
    }

    private static void checkCaseEmptyArrayGeneric() {
        String[] string1 = {"1.1"};
        Boolean[] bool2 = {false,true};
        Object[] object3 = null;
        Object[] object4 = {null,"1",true};
        log.info("string1 : {} , bool2 : {} , object3 : {} , object4 : {} " ,
                ValidateHelperService.isNotEmptyArray(string1),
                ValidateHelperService.isNotEmptyArray(bool2),
                ValidateHelperService.isNotEmptyArray(object3),
                ValidateHelperService.isNotEmptyArray(object4)
        );
    }

    private static void checkCaseHostAddress() {
        String hostName = NetHelperService.getHostName();
        String hostAddress = NetHelperService.getHostAddress();
        log.info("hostName = {} " , hostName);
        log.info("hostAddress = {} " , hostAddress);
    }

    private static void checkCaseObjectToList() {
        log.info("objects = {} " , ObjectHelperService.objectsToObjectLists(1,"1",true,1.1D,1.1F)); // objects = [1, 1, true, 1.1, 1.1]
    }

    private static void checkCaseListAndObject() {
        List<Student> students = new ArrayList<>();
        students.add(new Student(1,"A",1));
        students.add(new Student(2,"B",2));
        students.add(new Student(3,"C",3));
        students.add(new Student(4,"D",4));
        Object[] objects = ObjectHelperService.listsToObjects(students);
        log.info("objects = {} " , objects); // you will see only first element
        List<Student> studentsBak = ObjectHelperService.objectsToLists(objects);
        log.info("studentsBak = {} " , studentsBak); // you will see only first element
        log.info("studentsBak is not empty = {} " , ValidateHelperService.isNotEmptyList(studentsBak));
    }

    private static void checkConvertList() {
        List<Student> students = new ArrayList<>();
        students.add(new Student(1,"A",1));
        students.add(new Student(2,"B",2));
        students.add(new Student(3,"C",3));
        students.add(new Student(4,"D",4));
        log.info("student first = {} " , ConvertHelperService.getListFirstElement(students));
        log.info("student last = {} " , ConvertHelperService.getListLastElement(students));

        Object[] objects = ObjectHelperService.listsToObjects(students);
        /*for (Object object : objects) {
            log.info("object = {} " , object);
        }*/
        List<Object> objectsBak = ObjectHelperService.objectsToLists(objects);
        log.info("objectsBak = {} " , objectsBak); //  [Student{id=1, name='A', age=1}, Student{id=2, name='B', age=2}, Student{id=3, name='C', age=3}, Student{id=4, name='D', age=4}]
    }

    private static void checkCaseStringTOEnum() {
        // Enum a = ConvertHelperService.convertStringToEnum(DayOfWeek.class,"THURSDAY")
        log.info("DayOfWeek enum = {}", ObjectHelperService.stringToExistEnum(DayOfWeek.class,"THURSDAY")); // Output: MONDAY
        log.info("Status enum = {}", ObjectHelperService.stringToExistEnum(Status.class,"APPROVED")); // Output: MONDAY
        log.info("Status.APPROVED == Enum.APPROVED = {}",Status.APPROVED == ObjectHelperService.stringToExistEnum(Status.class,"APPROVED")); // Output: MONDAY
    }

    private static void checkUtilityString() {
        String target = "[Student{id=1, name='A', age=1}, Student{id=2, name='B', age=2}, Student{id=3, name='C', age=3}, Student{id=4, name='D', age=4}]";
        String find1 = "Student";
        String find2 = "[";
        String find3 = "]";
        String replace1 = " ";
        String replace2 = " ";
        String replace3 = " ";
        String result1 = UtilityStringHelper.replaceAll(target, find1, replace1);
        String result2 = UtilityStringHelper.replaceAll(result1, find2, replace2);
        log.info("result1 = {}",result1);
        log.info("result2 = {}",result2);
        log.info("result2 = {}",UtilityStringHelper.replaceAll(result2, find3, replace3));

        String text = "hEllO";
        log.info("text (to uppercase)= {}",UtilityStringHelper.toUpperCase(text));
        log.info("text (to lowercase)= {}",UtilityStringHelper.toLowerCase(text));
    }
}
