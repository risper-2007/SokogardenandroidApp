package com.example.sokogarden

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class Signup : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signup)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        find all views by use of their ids
        val username = findViewById<EditText>(R.id.username)
        val email = findViewById<EditText>(R.id.email)
        val password = findViewById<EditText>(R.id.password)
        val phone = findViewById<EditText>(R.id.phone)
        val signupButton = findViewById<Button>(R.id.signupBtn)
        val signinTextView = findViewById<TextView>(R.id.signintxt)

//        below when a person clicks on a textview he/she is navigated to the signin page
        signinTextView.setOnClickListener {
            val intent = Intent(applicationContext,Signin::class.java)
            startActivity(intent)
        }
//        on click of the signup button we want to register a person
        signupButton.setOnClickListener {
//            specify the api endpoint
            val api = "https://dumarisper.alwaysdata.net/api/signup"

//            create a request params
            val data = RequestParams()

//            add the username,email,password,phone on the data
            data.put("username",username.text.toString().trim())
            data.put("email",email.text.toString().trim())
            data.put("password",password.text.toString().trim())
            data.put("phone",phone.text.toString().trim())

//            import the api helper
            val helper = ApiHelper(applicationContext)


            helper.post(api,data)

            email.text.clear()
            password.text.clear()
            phone.text.clear()
            username.text.clear()

//            intent to the main activity page
            val intent = Intent(applicationContext, MainActivity::class.java)
            startActivity(intent)


        }
    }
}