package com.example.sokogardenapp

import android.os.Bundle
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.request.Request
import com.loopj.android.http.RequestParams

class Signup : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signup)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)){v,insets ->
            val systemBars=insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left,systemBars.top,systemBars.right,systemBars.bottom)
            insets

//
        }

//        variables used to store user input
        val username =findViewById<EditText>(R.id.username)
        val email=findViewById<EditText>(R.id.email)
        val password=findViewById<EditText>(R.id.password)
        val phone=findViewById<EditText>(R.id.phone_number)

        val signup_button=findViewById<EditText>(R.id.password)

        //what happens when the button is clicked
        signup_button.setOnClickListener {
            val api ="https://natalia08.alwaysdata.net/api/signup"
            val data= RequestParams()

            //add the data for submission

            data.put("username",username.text.toString().trim())
            data.put("email",email.text.toString().trim())
            data.put("passwd",password.text.toString().trim())
            data.put("phone",phone.text.toString().trim())

//            api helper to assist in the submission
            val apihelper= ApiHelper(applicationContext)

            apihelper.post(api,data)
        }
    }

}