package com.example.bookinghotels;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import java.util.regex.Pattern;

public class RegisterActivity extends AppCompatActivity {
    private TextInputEditText etLogin, etEmail, etPassword, etFullName, etPreferences;
    private MaterialButton btnRegister;
    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.register);

        session = new SessionManager(this);
        etLogin = findViewById(R.id.etLogin);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etFullName = findViewById(R.id.etFullName);
        etPreferences = findViewById(R.id.etPreferences);
        btnRegister = findViewById(R.id.btnRegister);

        findViewById(R.id.tvLogin).setOnClickListener(v -> {
            startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
        });

        btnRegister.setOnClickListener(v -> {
            String login = etLogin.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String fullName = etFullName.getText().toString().trim();
            String prefs = etPreferences.getText().toString().trim();

            // Валидация
            if (login.length() < 3 || login.contains(" ")) {
                Toast.makeText(this, "Логин: минимум 3 символа без пробелов", Toast.LENGTH_SHORT).show();
                return;
            }
            if (!isValidEmailOrPhone(email)) {
                Toast.makeText(this, "Введите корректный Email или телефон (11 цифр)", Toast.LENGTH_SHORT).show();
                return;
            }
            if (!isStrongPassword(password)) {
                Toast.makeText(this, "Пароль: минимум 6 символов, содержит цифру и букву", Toast.LENGTH_SHORT).show();
                return;
            }
            String[] nameParts = fullName.split(" ");
            if (nameParts.length < 2) {
                Toast.makeText(this, "Введите хотя бы Фамилию и Имя", Toast.LENGTH_SHORT).show();
                return;
            }

            session.saveUser(login, password, email, fullName, prefs);
            Toast.makeText(this, "Регистрация успешна", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(RegisterActivity.this, SearchActivity.class));
            finish();
        });
    }

    private boolean isValidEmailOrPhone(String input) {
        return Pattern.matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}", input) ||
                Pattern.matches("^(\\+7|8)\\d{10}$", input.replaceAll("[^0-9+]", ""));
    }

    private boolean isStrongPassword(String password) {
        return password.length() >= 6 &&
                password.matches(".*[a-zA-Z].*") &&
                password.matches(".*\\d.*");
    }
}