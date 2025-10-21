package com.example.myapplication911;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;


public class MainActivity extends AppCompatActivity {
    private Button signuppp,loginnn;
    private EditText email2,pass2;

    
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        FirebaseAuth mAuth=FirebaseAuth.getInstance();
        setContentView(R.layout.activity_main);
        signuppp=findViewById(R.id.id_signup);
        loginnn=findViewById(R.id.id_login);
        email2=findViewById(R.id.id_email);
        pass2=findViewById(R.id.id_pass);
        loginnn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String email=email2.getText().toString();
                String password=pass2.getText().toString();
                if(email.isEmpty()||password.isEmpty()){
                    Toast.makeText(MainActivity.this,"fill all the fields",Toast.LENGTH_SHORT).show();
                    return;
                }
                if(password.length()<6){
                    Toast.makeText(MainActivity.this,"short password",Toast.LENGTH_SHORT).show();
                    return;
                }
                if(!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()){
                    Toast.makeText(MainActivity.this, "wrong email", Toast.LENGTH_SHORT).show();
                    return;
                }
                mAuth.signInWithEmailAndPassword(email,password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()){
                            Toast.makeText(MainActivity.this, "succeful login", Toast.LENGTH_SHORT).show();
                        }
                        else {
                            Toast.makeText(MainActivity.this, "FAILEDLOGIN", Toast.LENGTH_SHORT).show();
                        }
                    }
                });

            }
        });
        signuppp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String email=email2.getText().toString();
                String password=pass2.getText().toString();
                mAuth.signInWithEmailAndPassword(email,password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()){
                            Toast.makeText(MainActivity.this, "succeful signup", Toast.LENGTH_SHORT).show();
                        }
                        else {
                            Toast.makeText(MainActivity.this, "FAILED signup", Toast.LENGTH_SHORT).show();
                        }
                    }
                });

            }
        });



    }

}