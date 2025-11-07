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
public class RemoveEmployeeActivity extends AppCompatActivity {
    @Inject
    EmployeeList roster;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_remove_employee);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void RemoveEmployee(View view){
        TextView tv = (TextView) findViewById(R.id.text_main_Remove);
        EditText et1 = (EditText) findViewById(R.id.edit_file_Remove);
        String id = et1.getText().toString();
        tv.append("\n");
        // check if list is empty, exit out of method if so
        if(roster.isEmpty()){
            Snackbar.make(findViewById(R.id.myCoordinatorLayout),
                    "No employees in list!",
                    Snackbar.LENGTH_SHORT).show();
            return;
        }
        // set a loop to find the matching id and position to remove with a success message
        boolean found = false;
        for (int i = 0; i <roster.size() ; i++) {

            if(roster.get(i).getId().equals(id)){
                roster.remove(i);
                found= true;
                Snackbar.make(findViewById(R.id.myCoordinatorLayout),
                        "Employee Removed!",
                        Snackbar.LENGTH_SHORT).show();
                break;
            }
        }
        // if matching employee not found send a failure message to user
        if(!found){
            Snackbar.make(findViewById(R.id.myCoordinatorLayout),
                    "Employee not found!",
                    Snackbar.LENGTH_SHORT).show();
        }
    }


}