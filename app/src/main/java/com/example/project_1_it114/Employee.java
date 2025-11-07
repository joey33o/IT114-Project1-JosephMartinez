package com.example.project_1_it114;

public class Employee {
    private String name;
    private String id;
    private Double salary;
    private String office;
    private String extension;
    private Double performance_rating;
    private int start_year;
    // threshold used to calucte bonus%
    public final double High_Threshold  = 3.5;
    public final double Medium_Threshold  = 2.0;

    public final double High_Bonus  = 0.05;
    public final double Low_Bonus  = 0.02;


    public Employee(String name, String id, Double salary, String office, String extension, Double performance_rating, int start_year ){
        this.name =name;
        this.id = id;
        this.salary = salary;
        this.office = office;
        this.extension = extension;
        this.performance_rating = performance_rating;
        this.start_year = start_year;

    }
    public double getYearsService(){
        return DateUtil.get_current_year() - start_year;
    }
    public Double getBonus(){
        if(High_Threshold<performance_rating){
            return 0.05;
        }
        if(Medium_Threshold <=performance_rating || performance_rating<= High_Threshold){
            return 0.02;
        }
        else{
            return 0.0;
        }

    }

    public String toString(){

        return ""+name+", "+id+", "+ start_year +"\n";
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }



    public String getOffice() {
        return office;
    }

    public void setOffice(String office) {
        this.office = office;
    }


    public String getExtension() {
        return extension;
    }

    public void setExtension(String extension) {
        this.extension = extension;
    }







    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public Double getPerformance_rating() {
        return performance_rating;
    }

    public void setPerformance_rating(Double performance_rating) {
        this.performance_rating = performance_rating;
    }

    public int getStart_year() {
        return start_year;
    }

    public void setStart_year(int start_year) {
        this.start_year = start_year;
    }
}
