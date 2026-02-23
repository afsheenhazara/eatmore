package com.idv.eatmore;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.google.android.material.textfield.TextInputLayout;

public class MainActivity extends AppCompatActivity {

    ConstraintLayout constraintLayout;

    TextView txtLogin, txtSignup, txtForgotPassword;
    Button btnSubmit;
    TextInputLayout edtConfirmPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        setTheme(R.style.Theme_Eatmore);

        constraintLayout = findViewById(R.id.background);
        txtLogin = findViewById(R.id.txtLogin);
        txtSignup = findViewById(R.id.txtSignup);
        txtForgotPassword = findViewById(R.id.txtForgotPassword);
        btnSubmit = findViewById(R.id.btnSubmit);
        edtConfirmPassword = findViewById(R.id.edtConfirmPassword);
        constraintLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                constraintLayout.setVisibility(View.GONE); 
            }
        });

        txtLogin.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("UseCompatLoadingForDrawables")
            @Override
            public void onClick(View v) {
                txtLogin.setBackground(getResources().getDrawable(R.drawable.text_selected));
                txtLogin.setTextColor(getResources().getColor(R.color.white));
                txtLogin.setTypeface(Typeface.DEFAULT_BOLD);
                txtLogin.setElevation(4);

                txtSignup.setBackground(getResources().getDrawable(R.drawable.text_unselected));
                txtSignup.setTextColor(getResources().getColor(R.color.red));
                txtSignup.setTypeface(Typeface.DEFAULT);
                txtSignup.setElevation(0);

                btnSubmit.setText("Log In");
                txtForgotPassword.setVisibility(View.VISIBLE);
                edtConfirmPassword.setVisibility(View.GONE);
            }
        });

        txtSignup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                txtLogin.setBackground(getResources().getDrawable(R.drawable.text_unselected));
                txtLogin.setTextColor(getResources().getColor(R.color.red));
                txtLogin.setTypeface(Typeface.DEFAULT);
                txtLogin.setElevation(0);

                txtSignup.setBackground(getResources().getDrawable(R.drawable.text_selected));
                txtSignup.setTextColor(getResources().getColor(R.color.white));
                txtSignup.setTypeface(Typeface.DEFAULT_BOLD);
                txtSignup.setElevation(4);

                btnSubmit.setText("Sign Up");
                txtForgotPassword.setVisibility(View.GONE);
                edtConfirmPassword.setVisibility(View.VISIBLE);
            }
        });

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, Home.class));
            }
        });
    }
}