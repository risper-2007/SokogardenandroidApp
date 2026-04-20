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

class Signin : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signin)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        find the two edit text,a button, and a textview by use of their ids
        val emial = findViewById<EditText>(R.id.email)
        val password = findViewById<EditText>(R.id.password)
        val signinbutton = findViewById<Button>(R.id.signinBtn)
        val signupTextView = findViewById<TextView>(R.id.signuptxt)

//        on the textview set on click listener such that when clicked it navigates you to the sign-up page
        signupTextView.setOnClickListener {
            val intent = Intent(applicationContext, Signup::class.java)
            startActivity(intent)
        }
//        onclick of the button signin, we need to interact with the api endpoint as the pass the two data info
        signinbutton.setOnClickListener {

//            specify the api endpoint
            val api = "https://kbenkamotho.alwaysdata.net/api/signin"

//            create a request that will enable you to hold your data in a form
            val data = RequestParams()
//            add/append/attach the email and password
            data.put("email",emial.text.toString())
            data.put("password",password.text.toString())

//            import the api helper
            val helper = ApiHelper(applicationContext)

//            by us eof the function post_login
            helper.post_login(api,data)

        }
    }
}