package com.example.mambasokogarden

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams
import org.w3c.dom.Text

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
        val email=findViewById<EditText>(R.id.email)
        val password=findViewById<EditText>(R.id.password)
        val signinbutton=findViewById<Button>(R.id.signin)
        val signuptext=findViewById<TextView>(R.id.sinuptext)


        signinbutton.setOnClickListener {


//initialize api helper
            val helper= ApiHelper(applicationContext)

//            prepare the data
            val data= RequestParams()
            data.put("email",email.text.toString())
            data.put("password",password.text.toString())

            val api="http://lugalia.alwaysdata.net/api/signin"

            helper.post_login(api,data)
        }
    }
}