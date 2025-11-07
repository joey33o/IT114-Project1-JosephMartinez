package com.example.project_1_it114;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;

import java.io.IOException;
import java.net.URL;
import java.util.Scanner;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class LoadListURLActivity extends AppCompatActivity {

    @Inject
    EmployeeList roster;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_load_list_url);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }
    public void LoadListURL(View view) throws IOException {

        String sitename;
        int numEmployees;
        EditText et1;
        EditText et2;


        String name;
        String id;
        Double salary;
        String office;
        String extension;
        double preformanceRating;
        int startYear;


        et1 = (EditText) findViewById(R.id.edit_file);
        et2 = (EditText) findViewById(R.id.edit_file2);
        sitename = et1.getText().toString();
        numEmployees= Integer.parseInt(et2.getText().toString());
        //empty list it will continue to remove first objects  until there's nothing left
        while(!roster.isEmpty()){
            roster.remove(0);
        }

        try {
            // set up url file reading
            URL file_url = new URL(sitename);
            Scanner fsc = new Scanner(file_url.openStream());
            for (int i = 0; i <  numEmployees; i++){
                // setups info to use later
                name = fsc.nextLine();
                id = fsc.nextLine();
                salary =Double.parseDouble(fsc.nextLine());
                office = fsc.nextLine();
                extension = fsc.nextLine();
                preformanceRating = Double.parseDouble(fsc.nextLine());
                startYear =Integer.parseInt(fsc.nextLine());

                // used info to make new empolyee object and added to list and success message
                roster.add(new Employee(name, id, salary, office, extension, preformanceRating, startYear));
                Snackbar.make(findViewById(R.id.myCoordinatorLayout),
                        "Loaded Succesfully!",
                        Snackbar.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            // show what error is brought up to the user
            Snackbar.make(findViewById(R.id.myCoordinatorLayout),
                    e.toString(),
                    Snackbar.LENGTH_SHORT).show();
        }





    }
}