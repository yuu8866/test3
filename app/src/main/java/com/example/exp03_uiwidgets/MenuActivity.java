package com.example.exp03_uiwidgets;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    private TextView tvTestContent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        tvTestContent = findViewById(R.id.tvTestContent);

        // 设置初始文本
        tvTestContent.setText("用于测试的内容\n\n" +
                "Hello Android Menu Test!\n" +
                "这是一个测试文本，用于演示菜单功能。\n" +
                "请点击右上角菜单按钮进行操作。");
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // 加载菜单布局
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.menu_normal) {
            // 普通菜单项
            Toast.makeText(this, "您点击了普通菜单项", Toast.LENGTH_SHORT).show();
            return true;

        } else if (id == R.id.font_small) {
            // 小号字体
            tvTestContent.setTextSize(10);
            Toast.makeText(this, "已设置为小号字体(10sp)", Toast.LENGTH_SHORT).show();
            return true;

        } else if (id == R.id.font_medium) {
            // 中号字体
            tvTestContent.setTextSize(16);
            Toast.makeText(this, "已设置为中号字体(16sp)", Toast.LENGTH_SHORT).show();
            return true;

        } else if (id == R.id.font_large) {
            // 大号字体
            tvTestContent.setTextSize(20);
            Toast.makeText(this, "已设置为大号字体(20sp)", Toast.LENGTH_SHORT).show();
            return true;

        } else if (id == R.id.color_red) {
            // 红色字体
            tvTestContent.setTextColor(Color.RED);
            Toast.makeText(this, "已设置为红色字体", Toast.LENGTH_SHORT).show();
            return true;

        } else if (id == R.id.color_black) {
            // 黑色字体
            tvTestContent.setTextColor(Color.BLACK);
            Toast.makeText(this, "已设置为黑色字体", Toast.LENGTH_SHORT).show();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}