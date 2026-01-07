package com.example.exp03_uiwidgets;

import android.Manifest;
import android.app.AlertDialog;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private static final String CHANNEL_ID = "animal_channel";
    private static final int REQ_POST_NOTIF = 1001;
    private ListView listView;
    private List<Map<String, Object>> data;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Android 13+ 需要运行时通知权限
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, REQ_POST_NOTIF);
            }
        }

        createNotificationChannel();

        listView = findViewById(R.id.listView);

        data = new ArrayList<>();
        data.add(item("Lion", R.drawable.lion));
        data.add(item("Tiger", R.drawable.tiger));
        data.add(item("Monkey", R.drawable.monkey));
        data.add(item("Dog", R.drawable.dog));
        data.add(item("Cat", R.drawable.cat));
        data.add(item("Elephant", R.drawable.elephant));

        SimpleAdapter adapter = new SimpleAdapter(
                this,
                data,
                R.layout.item_animal,
                new String[]{"name", "img"},
                new int[]{R.id.tvName, R.id.ivIcon}
        );

        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            String name = (String) data.get(position).get("name");

            // 1. 显示Toast
            Toast.makeText(MainActivity.this, "您点击了: " + name, Toast.LENGTH_SHORT).show();

            // 2. 发送通知
            showNotification(name);

            // 3. 显示自定义对话框
            showCustomDialog(name);
        });
    }

    private Map<String, Object> item(String name, int imgRes) {
        Map<String, Object> map = new HashMap<>();
        map.put("name", name);
        map.put("img", imgRes);
        return map;
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel =
                    new NotificationChannel(CHANNEL_ID, "Animal List", NotificationManager.IMPORTANCE_DEFAULT);
            channel.setDescription("Notification for selected item");
            NotificationManager nm = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
            if (nm != null) nm.createNotificationChannel(channel);
        }
    }

    private void showNotification(String title) {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(R.mipmap.ic_launcher)
                .setContentTitle("动物选择通知")
                .setContentText("您点击了: " + title)
                .setAutoCancel(true)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT);

        NotificationManager nm = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        if (nm != null) nm.notify((int) System.currentTimeMillis(), builder.build());
    }

    private void showCustomDialog(String animalName) {
        // 1. 加载自定义布局
        android.view.LayoutInflater inflater = getLayoutInflater();
        android.view.View dialogView = inflater.inflate(R.layout.dialog_custom, null);

        // 2. 获取布局中的控件
        TextView tvTitle = dialogView.findViewById(R.id.tvDialogTitle);
        EditText etUsername = dialogView.findViewById(R.id.etUsername);
        EditText etPassword = dialogView.findViewById(R.id.etPassword);
        Button btnCancel = dialogView.findViewById(R.id.btnCancel);
        Button btnConfirm = dialogView.findViewById(R.id.btnConfirm);

        // 3. 设置标题
        tvTitle.setText("选择动物: " + animalName);

        // 4. 创建AlertDialog
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(dialogView);

        AlertDialog dialog = builder.create();
        dialog.setCanceledOnTouchOutside(false);

        // 5. 设置按钮点击事件
        btnCancel.setOnClickListener(v -> {
            Toast.makeText(MainActivity.this, "操作已取消", Toast.LENGTH_SHORT).show();
            dialog.dismiss();
        });

        btnConfirm.setOnClickListener(v -> {
            String username = etUsername.getText().toString();
            String password = etPassword.getText().toString();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(MainActivity.this, "请输入用户名和密码", Toast.LENGTH_SHORT).show();
            } else {
                String message = String.format("动物: %s\n用户名: %s\n密码: %s",
                        animalName, username, password);
                Toast.makeText(MainActivity.this, message, Toast.LENGTH_LONG).show();
                dialog.dismiss();
            }
        });

        // 6. 显示对话框
        dialog.show();

        // 7. 设置对话框大小
        if (dialog.getWindow() != null) {
            dialog.getWindow().setLayout(
                    (int)(getResources().getDisplayMetrics().widthPixels * 0.85),
                    android.view.WindowManager.LayoutParams.WRAP_CONTENT
            );
        }
    }

    // 在MainActivity中添加以下方法：
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menu_normal) {
            // 跳转到菜单测试Activity
            startActivity(new Intent(this, MenuActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}