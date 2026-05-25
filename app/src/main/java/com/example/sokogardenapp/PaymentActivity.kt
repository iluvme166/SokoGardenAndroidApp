package com.example.sokogardenapp

import android.os.Bundle
import android.os.PersistableBundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity(){
    override fun onCreate(savedInstanceState: Bundle?, persistentState: PersistableBundle?) {
        super.onCreate(savedInstanceState, persistentState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)){v,insets ->
            val systemBars=insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left,systemBars.top,systemBars.right,systemBars.bottom)
            insets
        }
        //retrieve/receive extras from extras data the product_name and product_cost
        //this data is going to be passed via Intent
        val name=intent.getStringExtra("product_name")
        val cost=intent.getIntExtra("product_cost",0)

        //find the Name and cost from the views that is TextView
        val txtName : TextView= findViewById(R.id.txtProductName)
        val txtCost : TextView=findViewById(R.id.txtProductCost)

        //update the views
        txtName.text=name
        txtCost.text="Ksh $cost"

        //find the pay button
        val btnPay : Button =findViewById(R.id.pay)

        //find phone number
        val edtPhone : EditText=findViewById(R.id.phone)

        //set the click listener
        btnPay.setOnClickListener {
            //set the api endpoint
            val api="https://makena.alwaysdata.net/api/mpesa_payment"

            //get the phone number
            val phone=edtPhone.text.toString().trim()

            //create data using RequestParams,put phone number and cost as a key-value pairs
            val data= RequestParams()
            data.put("amount",cost)
            data.put("phone",phone)

            //access the ApiHelper
            val helper= ApiHelper(applicationContext)


            //post the data to api endpoint
            helper.post(api,data)
        }
    }
}