package com.example.project_1_it114;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class ShowEmployeeDetailsActivity extends AppCompatActivity {
    @Inject
    EmployeeList roster;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_show_employee_details);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }
    public void ShowEmpolyeeDetails(View view){
        TextView tv = (TextView) findViewById(R.id.text_main_Details);
        EditText et1 = (EditText) findViewById(R.id.edit_file_Details);
        String id = et1.getText().toString();
        tv.append("\n");
        //check if list is empty, exit out of function if so
        if(roster.isEmpty()){
            Snackbar.make(findViewById(R.id.myCoordinatorLayout),
                    "No employees in list!",
                    Snackbar.LENGTH_SHORT).show();
            return;
        }
        //looks for employee and if found shows detailed info in text view
        boolean found = false;
        for(Employee e: roster){
            if(e.getId().equals(id)){
                tv.append("Name: "+ e.getName() +"\n");
                tv.append("Salary: "+ e.getSalary() +"\n");
                tv.append("Office: " + e.getOffice()+ "\n");
                tv.append("Extension: "+ e.getExtension() +"\n");
                tv.append("Perforamce Rating: "+e.getPerformance_rating()+ "\n");
                // if bonus is greater than 0 show in textview if not, don't show bonus
                if(e.getBonus()>0.0){
                    tv.append("Bonus: "+ e.getBonus() +"\n");
                }
                // if years of service is 0 so started this year then just show new employee
                if (e.getYearsService()==0){
                    tv.append("new employee");
                }
                // otherwise show years of service
                else{
                    tv.append("Years of Service: "+ e.getYearsService());
                }
                found= true;
                break;
            }
        }
        // if not found send message to user
        if(!found){
            Snackbar.make(findViewById(R.id.myCoordinatorLayout),
                    "Employee not found!",
                    Snackbar.LENGTH_SHORT).show();
        }
    }
}