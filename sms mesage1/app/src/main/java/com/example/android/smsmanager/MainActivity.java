package com.example.android.smsmanager;

import android.os.Bundle;

import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;

import android.telephony.SmsManager;
import android.view.View;

import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.example.android.smsmanager.databinding.ActivityMainBinding;

import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    TextView lblDstn, lblMsg;
    EditText txtDstn, txtMsg;
    Button btnSend, btnClear;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        lblDstn = (TextView) findViewById(R.id.lblDstn);
        lblMsg = (TextView) findViewById(R.id.lblMsg);
        txtDstn=(EditText) findViewById(R.id.txtDstn);
        txtMsg=(EditText) findViewById(R.id.txtMsg);
        btnSend=(Button) findViewById(R.id.btnSend);
        btnClear=(Button) findViewById(R.id.btnClear);
    }
    public void Send(android.view.View button){
        String dstn=txtDstn.getText().toString();
        String msg=txtMsg.getText().toString();
        SmsManager smsManager=SmsManager.getDefault();
        smsManager.sendTextMessage(dstn,"+251_911_299_708",msg,null,null);
        Toast.makeText(getApplicationContext(),"Message Sent",Toast.LENGTH_LONG).show();
    }
    public void Clear(android.view.View button){
        txtDstn.setText("");
        txtMsg.setText("");
    }

}