package com.example.project_1_it114;

import android.content.res.AssetManager;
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

import java.io.IOException;
import java.util.Scanner;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class LoadAssestFileActivity extends AppCompatActivity {

    @Inject
    EmployeeList roster;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_load_assest_file);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }
    public void LoadAssetFile(View view){
        EditText et1;
        TextView tv;
        String filename;
        String name;
        String id;
        Double salary;
        String office;
        String extension;
        double preformanceRating;
        int startYear;
        tv = tv = (TextView) findViewById(R.id.text_main_Asset);
        et1 = (EditText) findViewById(R.id.edit_file_Asset);
        filename = et1.getText().toString();
        tv.append("\n");
        tv.append("Input file's name is: " + filename + "\n");

        try {
            //setup the scanner to get file from assset folder
            AssetManager assetManager = getAssets();
            Scanner fsc = new Scanner(assetManager.open(filename));
            // get info from file
            name = fsc.nextLine();
            id = fsc.nextLine();
            salary =Double.parseDouble(fsc.nextLine());
            office = fsc.nextLine();
            extension = fsc.nextLine();
            preformanceRating = Double.parseDouble(fsc.nextLine());
            startYear =Integer.parseInt(fsc.nextLine());
            // make an new employee object using that file then send an success message once done
            roster.add(new Employee(name, id, salary, office, extension, preformanceRating, startYear));
            Snackbar.make(findViewById(R.id.myCoordinatorLayout),
                    "Added Succesfully!",
                    Snackbar.LENGTH_SHORT).show();
        } catch (Exception e) {
            Snackbar.make(findViewById(R.id.myCoordinatorLayout),
                    e.toString(),
                    Snackbar.LENGTH_SHORT).show();
        }

    }
}