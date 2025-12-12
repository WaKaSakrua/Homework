package com.example.myhomework1;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.myhomework1.R;

public class LoginActivity extends AppCompatActivity {

    private EditText etUsername, etPassword;
    private Button btnLogin;
    private TextView tvWechatLogin, tvAppleLogin;

    // 本地验证的账号密码（硬编码）
    private static final String VALID_USERNAME = "user123";
    private static final String VALID_PASSWORD = "password123";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // 初始化组件
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvWechatLogin = findViewById(R.id.tvWechatLogin);
        tvAppleLogin = findViewById(R.id.tvAppleLogin);

        // 登录按钮点击事件
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = etUsername.getText().toString().trim();
                String password = etPassword.getText().toString().trim();

                // 验证账号密码
                if (username.isEmpty() || password.isEmpty()) {
                    Toast.makeText(LoginActivity.this, "请输入用户名和密码", Toast.LENGTH_SHORT).show();
                } else if (username.equals(VALID_USERNAME) && password.equals(VALID_PASSWORD)) {
                    // 登录成功，保存用户名到SharedPreferences
                    SharedPreferences prefs = getSharedPreferences("user_data", MODE_PRIVATE);
                    SharedPreferences.Editor editor = prefs.edit();
                    editor.putString("username", username);
                    editor.putString("signature", "这个人很懒，什么都没有留下"); // 默认签名
                    editor.apply();

                    // 跳转到个人中心页面
                    Intent intent = new Intent(LoginActivity.this, com.example.myhomework1.ProfileActivity.class);
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(LoginActivity.this, "用户名或密码错误", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // 微信登录点击事件
        tvWechatLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(LoginActivity.this, "微信登录功能需接入微信SDK", Toast.LENGTH_SHORT).show();
            }
        });

        // Apple登录点击事件
        tvAppleLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(LoginActivity.this, "Apple登录功能需接入Apple SDK", Toast.LENGTH_SHORT).show();
            }
        });
    }
}