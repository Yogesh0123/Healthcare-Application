package com.example.helthcare;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.HashMap;


public class DictorDetailsActivity extends AppCompatActivity {
    private String [][] doctor_details1=
            {
                    {"Doctor name : Yogesh gadhave", "Hospital Address : Pune", "Exp: 5yrs", "Mobile no :9373999926", "600"},
                    {"Doctor name : Harikesh gadhave", "Hospital Address : Mumbai", "Exp: 10yrs", "Mobile no :9764478029", "700"},
                    {"Doctor name : Vivek gadhave", "Hospital Address : Delhi", "Exp: 9yrs", "Mobile no :9317399992", "800"},
                    {"Doctor name : Prasad gadhave", "Hospital Address : Ahilyadevinagar", "Exp: 4yrs", "Mobile no :9372399992", "900"},
                    {"Doctor name : Amit gadhave", "Hospital Address : Pathardi", "Exp: 2yrs", "Mobile no :9373399923", "500"}
            };
    private String [][] doctor_details2=
            {
                    {"Doctor name : Yogesh gadhave", "Hospital Address : Pune", "Exp: 5yrs", "Mobile no :9373999926", "600"},
                    {"Doctor name : Harikesh gadhave", "Hospital Address : Mumbai", "Exp: 10yrs", "Mobile no :9764478029", "700"},
                    {"Doctor name : Vivek gadhave", "Hospital Address : Delhi", "Exp: 9yrs", "Mobile no :9317399992", "800"},
                    {"Doctor name : Prasad gadhave", "Hospital Address : Ahilyadevinagar", "Exp: 4yrs", "Mobile no :9372399992", "900"},
                    {"Doctor name : Amit gadhave", "Hospital Address : Pathardi", "Exp: 2yrs", "Mobile no :9373399923", "500"}
            };
    private String [][] doctor_details3=
            {
                    {"Doctor name : Yogesh gadhave", "Hospital Address : Pune", "Exp: 5yrs", "Mobile no :9373999926", "600"},
                    {"Doctor name : Harikesh gadhave", "Hospital Address : Mumbai", "Exp: 10yrs", "Mobile no :9764478029", "700"},
                    {"Doctor name : Vivek gadhave", "Hospital Address : Delhi", "Exp: 9yrs", "Mobile no :9317399992", "800"},
                    {"Doctor name : Prasad gadhave", "Hospital Address : Ahilyadevinagar", "Exp: 4yrs", "Mobile no :9372399992", "900"},
                    {"Doctor name : Amit gadhave", "Hospital Address : Pathardi", "Exp: 2yrs", "Mobile no :9373399923", "500"}
            };
    private String [][] doctor_details4=
            {
                    {"Doctor name : Yogesh gadhave", "Hospital Address : Pune", "Exp: 5yrs", "Mobile no :9373999926", "600"},
                    {"Doctor name : Harikesh gadhave", "Hospital Address : Mumbai", "Exp: 10yrs", "Mobile no :9764478029", "700"},
                    {"Doctor name : Vivek gadhave", "Hospital Address : Delhi", "Exp: 9yrs", "Mobile no :9317399992", "800"},
                    {"Doctor name : Prasad gadhave", "Hospital Address : Ahilyadevinagar", "Exp: 4yrs", "Mobile no :9372399992", "900"},
                    {"Doctor name : Amit gadhave", "Hospital Address : Pathardi", "Exp: 2yrs", "Mobile no :9373399923", "500"}
            };
    private String [][] doctor_details5=
            {
                    {"Doctor name : Yogesh gadhave", "Hospital Address : Pune", "Exp: 5yrs", "Mobile no :9373999926", "600"},
                    {"Doctor name : Harikesh gadhave", "Hospital Address : Mumbai", "Exp: 10yrs", "Mobile no :9764478029", "700"},
                    {"Doctor name : Vivek gadhave", "Hospital Address : Delhi", "Exp: 9yrs", "Mobile no :9317399992", "800"},
                    {"Doctor name : Prasad gadhave", "Hospital Address : Ahilyadevinagar", "Exp: 4yrs", "Mobile no :9372399992", "900"},
                    {"Doctor name : Amit gadhave", "Hospital Address : Pathardi", "Exp: 2yrs", "Mobile no :9373399923", "500"}
            };
    TextView tv;
    Button btn;
    String[][] doctor_details ={};
    HashMap<String,String>item;
    ArrayList list;
    SimpleAdapter sa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dictor_details);

        tv = findViewById( R.id.textViewBMtitle);
        btn = findViewById(R.id.buttonBMBack);

        Intent it = getIntent();
        String title = it.getStringExtra("title");
        tv.setText(title);

        if(title.compareTo("Family Physicians")==0)
            doctor_details= doctor_details1;
        else
        if(title.compareTo("Dietician")==0)
            doctor_details= doctor_details2;
        else
        if(title.compareTo("Dentist")==0)
            doctor_details= doctor_details3;
        else
        if(title.compareTo("Surgeon")==0)
            doctor_details= doctor_details4;
        else
            doctor_details= doctor_details5;


        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(DictorDetailsActivity.this,FindDoctorActivity.class));
            }
        });
        list= new ArrayList();
        for (int i=0;i<doctor_details.length;i++){
            item=new HashMap<String,String>();
            item.put("line1",doctor_details[i][0]);
            item.put("line2",doctor_details[i][1]);
            item.put("line3",doctor_details[i][2]);
            item.put("line4",doctor_details[i][3]);
            item.put("line5","Cons Fees:"+doctor_details[i][4]+"/-");
            list.add(item);
        }
        sa =new SimpleAdapter(this,list,
                R.layout.multi_lines,
                new String[]{"line1","line2","line3","line4","line5"},
                new int[]{R.id.line_a,R.id.line_b,R.id.line_c,R.id.line_d,R.id.line_e}
        );
        ListView lst = findViewById(R.id.listViewBM);
        lst.setAdapter(sa);

        lst.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int i, long l) {
                Intent it =new Intent(DictorDetailsActivity.this,BookAppointmentActivity.class);
                it.putExtra("text1",title);
                it.putExtra("text2",doctor_details[i][0]);
                it.putExtra("text3",doctor_details[i][1]);
                it.putExtra("text4",doctor_details[i][3]);
                it.putExtra("text5",doctor_details[i][4]);
                startActivity(it);
            }
        });


    }
}