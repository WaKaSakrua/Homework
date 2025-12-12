package com.example.myhomework1;

import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;

import com.example.myhomework1.R;

public class ProfileActivity extends AppCompatActivity {

    private ImageView civAvatar;  // 改为普通ImageView
    private TextView tvUsername, tvSignature, tvItem1, tvItem2, tvItem3, tvItem4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // 初始化组件
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("个人中心");

        civAvatar = findViewById(R.id.civAvatar);  // 仍然是ImageView
        tvUsername = findViewById(R.id.tvUsername);
        tvSignature = findViewById(R.id.tvSignature);
        tvItem1 = findViewById(R.id.tvItem1);
        tvItem2 = findViewById(R.id.tvItem2);
        tvItem3 = findViewById(R.id.tvItem3);
        tvItem4 = findViewById(R.id.tvItem4);

        // 从SharedPreferences加载用户数据
        loadUserData();

        // 设置返回按钮点击事件
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // 设置头像点击事件
        civAvatar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfileActivity.this, "点击了头像", Toast.LENGTH_SHORT).show();
            }
        });

        // 设置各个信息条目的点击事件
        View.OnClickListener itemClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String itemText = "";
                if (v.getId() == R.id.tvItem1) {
                    itemText = "我的收藏";
                } else if (v.getId() == R.id.tvItem2) {
                    itemText = "我的订单";
                } else if (v.getId() == R.id.tvItem3) {
                    itemText = "设置";
                } else if (v.getId() == R.id.tvItem4) {
                    itemText = "关于我们";
                }
                Toast.makeText(ProfileActivity.this, "点击了：" + itemText, Toast.LENGTH_SHORT).show();
            }
        };

        tvItem1.setOnClickListener(itemClickListener);
        tvItem2.setOnClickListener(itemClickListener);
        tvItem3.setOnClickListener(itemClickListener);
        tvItem4.setOnClickListener(itemClickListener);

        // 用户名和签名也可以点击
        tvUsername.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfileActivity.this, "点击了用户名", Toast.LENGTH_SHORT).show();
            }
        });

        tvSignature.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfileActivity.this, "点击了签名", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadUserData() {
        SharedPreferences prefs = getSharedPreferences("user_data", MODE_PRIVATE);
        String username = prefs.getString("username", "用户名");
        String signature = prefs.getString("signature", "这个人很懒，什么都没有留下");

        tvUsername.setText(username);
        tvSignature.setText(signature);
    }
}