package com.example.project_1_it114;

import android.content.Intent;
import android.os.Bundle;
import android.os.StrictMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;
@AndroidEntryPoint
public class MainActivity extends AppCompatActivity {
    private TextView tv;

    @Inject
    EmployeeList roster;
    @Override
//////////////////////////////////////////////////////////////////////////////////
// //
// //
// Joseph Martinez //
// IT114, Section 001 //
// Dr. Halper //
// App Project #1 //
// Nov. 6, 2025 //
// //
// This app is designed to manipulate an employee list. //
// //
// //
/////////////////////////////////////////////////////////////////////////////////
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });

        Toolbar myToolbar = (Toolbar) findViewById(R.id.my_toolbar);
        setSupportActionBar(myToolbar);
        tv = (TextView) findViewById(R.id.text_main);
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);

    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
// Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
// Handle action bar item clicks here. The action bar will
// automatically handle clicks on the Home/Up button, so long
// as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();
//noinspection SimplifiableIfStatement
        if (id == R.id.action_settings) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    public void onOption1(MenuItem i)
    {// display list
        tv.append("\n");
        int j;
        // checking if roster of employee is empty before starting anything
        if(roster.isEmpty()){
            tv.append("List is empty!");
            return;
        }
        else {
            // cycling through the list and using the toString method to show name id and year started
            for (j = 0; j < roster.size(); j++)

                tv.append(roster.get(j).toString() + '\n');
        }


    }
    public void onOption2(MenuItem i)
    {//Load list from web file
        startActivity(new Intent(this, LoadListURLActivity.class));
    }
    public void onOption3(MenuItem i)
    {//Add a new employee (from an assets file)
        startActivity(new Intent(this, LoadAssestFileActivity.class));
    }
    public void onOption4(MenuItem i)
    {//Show employee details
        startActivity(new Intent(this, ShowEmployeeDetailsActivity.class));
    }
    public void onOption5(MenuItem i)
    {//Remove an employee
        startActivity(new Intent(this, RemoveEmployeeActivity.class));
    }
    public void onOption6(MenuItem i)
    {//Show geometric average of salaries
        DecimalFormat form2 = new DecimalFormat("#.00");
        tv.append("\n");
        if(roster.isEmpty()){
            Snackbar.make(findViewById(R.id.myCoordinatorLayout),
                    "List is empty!",
                    Snackbar.LENGTH_SHORT).show();
            return;
        }
        else {
            // have the total amount / employee count to calulate avg salary
            double totalSalary = 0;
            double totalEmployeeCount = roster.size();
            double avgsalary;

            for (Employee e : roster) {
                // adds the salary + the bonus using methods in class
                totalSalary =+ (e.getSalary() * e.getBonus() )+ e.getSalary();
            }
           avgsalary= totalSalary/totalEmployeeCount;

            tv.append("Average Salary is: " + form2.format(avgsalary));
        }

    }
    public void onOption7(MenuItem i)
    {//Show number of high-paid employees
        double highPayThreshold = 100000.00;
        tv.append("\n");
        // checks if list is empty
        if(roster.isEmpty()){
            Snackbar.make(findViewById(R.id.myCoordinatorLayout),
                    "List is empty!",
                    Snackbar.LENGTH_SHORT).show();
            return;
        }
        else{

            int HighPayedEmployees=0;
            // cycles through list and adds to count each time an employees salaray is at or above threshold
            for (Employee e : roster) {
                if(e.getSalary()>=highPayThreshold){
                    HighPayedEmployees++;
                }
            }
             tv.append("Number of High-Paid Employee's are: " + HighPayedEmployees);
        }

    }

}