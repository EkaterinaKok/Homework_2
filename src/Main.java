public class Main {
    public static void main(String[] args) {

        //Task 1
        System.out.println("Задача 1 - начальные значения:");
        var dog=8.0;
        System.out.println("dog = "+dog);
        var cat=3.6;
        System.out.println("cat = "+cat);
        var paper=763789;
        System.out.println("paper = "+paper);
        System.out.println();

        //Task 2
        System.out.println("Задача 2 - ко всем прибавляем 4:");
        dog=dog+4;
        System.out.println("dog = "+dog);
        cat=cat+4;
        System.out.println("cat = "+cat);
        paper=paper+4;
        System.out.println("paper = "+paper);
        System.out.println();

        //Task 3
        System.out.println("Задача 3 - вычитание:");
        dog=dog-3.5;
        System.out.println("У dog вычли 3.5 = "+dog);
        cat=cat-1.6;
        System.out.println("У cat вычли 1.6 = "+cat);
        paper=paper-7639;
        System.out.println("У paper вычли 7639 = "+paper);
        System.out.println();

        //Task 4
        System.out.println("Задача 4");
        var friend=19;
        System.out.println("friend начальное значение = "+friend);
        friend=friend+2;
        System.out.println("Прибавили 2 = "+friend);
        friend=friend/7;
        System.out.println("Разделили на 7 = "+friend);
        System.out.println();

        //Task 5
        System.out.println("Задача 5");
        var frog=3.5;
        System.out.println("Начальное значение frog = "+frog);
        frog=frog*10;
        System.out.println("Умножили на 10 = "+frog);
        frog=frog/3.5;
        System.out.println("Разделили на 3.5 = "+frog);
        frog=frog+4;
        System.out.println("Прибавили 4 = "+frog);
        System.out.println();

        //Task 6
        System.out.println("Задача 6");
        var boxer1=78.2;
        var boxer2=82.7;
        System.out.println("Вес 1 бойца = "+boxer1+ " кг, вес второго бойца = "+boxer2+" кг");
        var weightBoxers=boxer1+boxer2;
        System.out.println("Общий вес боксеров = "+weightBoxers+" кг");
        var weightDifference=boxer2-boxer1;
        System.out.println("Разница в весе бойцов = "+ weightDifference+" кг");
        System.out.println();

        //Task 7
        System.out.println("Задача 7");
        var surplus=boxer2%boxer1;
        System.out.println("Остаток от деления между двумя весами бойцов = "+surplus );
        System.out.println();

        //Task 8
        System.out.println("Задача 8");
        var time=640;
        var workEmployee=8;
        var employee=time/workEmployee;
        System.out.println("1. Всего работников в компании — "+employee + " человек.");
        employee=employee+94;
        workEmployee=employee*8;
        System.out.println("2. Если в компании работает "+employee+" человека, то всего "+workEmployee+" часов работы может быть поделено между сотрудниками.");

    }
}