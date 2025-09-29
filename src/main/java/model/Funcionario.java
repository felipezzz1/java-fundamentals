package model;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.Locale;

public class Funcionario extends Pessoa{
    private BigDecimal salary;
    private String function;

    public Funcionario(String name, LocalDate birthDate, BigDecimal salary, String function) {
        super(name, birthDate);
        this.salary = salary;
        this.function = function;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public String getFunction() {
        return function;
    }

    public void setSalary(BigDecimal salary){
        this.salary = salary;
    }

    public void setFunction(String function) {
        this.function = function;
    }

    public String getFormattedSalary(){
        NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        return format.format(salary);
    }

    public void salaryIncrease(Double percentage){
        salary = salary.add(salary.multiply(BigDecimal.valueOf(percentage)));
    }

    public BigDecimal quantosSalariosMinimos(){
        return this.salary.divide(BigDecimal.valueOf(1212.00), RoundingMode.FLOOR).round(new MathContext(3));
    }

    @Override
    public String toString() {
        return "Name: " + getName() +
                " Function: " + getFunction() +
                " Birth Date: " + getFormattedBirthDate(getBirthDate()) +
                " Salary: " + getFormattedSalary() +
                '\'' +
                '}';
    }
}
