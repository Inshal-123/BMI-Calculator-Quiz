package com.example.mad

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.*

class MainActivity : AppCompatActivity() {

    private lateinit var etFullName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPhone: EditText
    private lateinit var etPassword: EditText
    private lateinit var cbTerms: CheckBox
    private lateinit var btnCreateAccount: Button
    private lateinit var btnOpenBmi: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initViews()
        setupListeners()
    }

    private fun initViews() {
        etFullName = findViewById(R.id.etFullName)
        etEmail = findViewById(R.id.etEmail)
        etPhone = findViewById(R.id.etPhone)
        etPassword = findViewById(R.id.etPassword)
        cbTerms = findViewById(R.id.cbTerms)
        btnCreateAccount = findViewById(R.id.btnCreateAccount)
        btnOpenBmi = findViewById(R.id.btnOpenBmi)
        
        cbTerms.isEnabled = false 
    }

    private fun setupListeners() {
        val watcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                validateForm()
            }
            override fun afterTextChanged(s: Editable?) {}
        }

        etFullName.addTextChangedListener(watcher)
        etEmail.addTextChangedListener(watcher)
        etPhone.addTextChangedListener(watcher)
        etPassword.addTextChangedListener(watcher)

        etFullName.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) validateFullNameField()
        }
        etEmail.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) validateEmailField()
        }
        etPhone.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) validatePhoneField()
        }
        etPassword.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) validatePasswordField()
        }

        cbTerms.setOnCheckedChangeListener { _, _ -> validateForm() }

        btnCreateAccount.setOnClickListener {
            val intent = Intent(this, WelcomeActivity::class.java).apply {
                putExtra("USER_NAME", etFullName.text.toString())
                putExtra("USER_PHONE", etPhone.text.toString())
            }
            startActivity(intent)
        }

        btnOpenBmi.setOnClickListener {
            val intent = Intent(this, BmiInputActivity::class.java)
            startActivity(intent)
        }
    }

    private fun validateFullNameField(): Boolean {
        val fullName = etFullName.text.toString()
        val isValid = fullName.isNotEmpty() && fullName.all { it.isLetter() || it.isWhitespace() }
        if (!isValid && fullName.isNotEmpty()) etFullName.error = "Only letters allowed"
        return isValid
    }

    private fun validateEmailField(): Boolean {
        val email = etEmail.text.toString().trim()
        val isValid = android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
        if (!isValid && email.isNotEmpty()) etEmail.error = "Invalid email"
        return isValid
    }

    private fun validatePhoneField(): Boolean {
        val phone = etPhone.text.toString().trim()
        val isValid = phone.length == 11 && phone.startsWith("03")
        if (!isValid && phone.isNotEmpty()) etPhone.error = "Start with 03 (11 digits)"
        return isValid
    }

    private fun validatePasswordField(): Boolean {
        val password = etPassword.text.toString()
        val isValid = password.length >= 8 && password.any { it.isDigit() }
        if (!isValid && password.isNotEmpty()) etPassword.error = "Min 8 chars + number"
        return isValid
    }

    private fun validateForm() {
        val fullName = etFullName.text.toString()
        val email = etEmail.text.toString().trim()
        val phone = etPhone.text.toString().trim()
        val password = etPassword.text.toString()

        val isFullNameValid = fullName.isNotEmpty() && fullName.all { it.isLetter() || it.isWhitespace() }
        val isEmailValid = android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
        val isPhoneValid = phone.length == 11 && phone.startsWith("03")
        val isPasswordValid = password.length >= 8 && password.any { it.isDigit() }

        val areFieldsValid = isFullNameValid && isEmailValid && isPhoneValid && isPasswordValid

        cbTerms.isEnabled = areFieldsValid
        if (!areFieldsValid) cbTerms.isChecked = false
        
        btnCreateAccount.isEnabled = areFieldsValid && cbTerms.isChecked
    }
}