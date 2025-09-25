package com.example.hosocanhan;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.app.Dialog;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    private ImageView imgStudent, imgLogo;
    private GestureDetector gestureDetector;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Ánh xạ tới TextView họ tên
        TextView txtName = findViewById(R.id.txtName);

        // Gắn sự kiện click để hiện Toast
        txtName.setOnClickListener(v -> {
            String name = txtName.getText().toString();
            Toast.makeText(MainActivity.this, "Bạn vừa nhấn vào: " + name, Toast.LENGTH_SHORT).show();
        });

        // Ánh xạ tới TextView tiêu đề trường
        TextView txtTitle = findViewById(R.id.txtTitle);

        // Gắn sự kiện click để phát audio "xin chào"
        txtTitle.setOnClickListener(v -> {
            MediaPlayer mediaPlayer = MediaPlayer.create(MainActivity.this, R.raw.amthanh);
            mediaPlayer.start();

            // Giải phóng bộ nhớ khi phát xong
            mediaPlayer.setOnCompletionListener(mp -> mp.release());
        });

        // Ánh xạ tới ImageView thẻ sinh viên
        imgStudent = findViewById(R.id.imgStudent);

        // Khởi tạo GestureDetector để bắt double tap
        gestureDetector = new GestureDetector(this, new GestureDetector.SimpleOnGestureListener() {
            @Override
            public boolean onDoubleTap(@NonNull MotionEvent e) {
                showZoomDialog(); // gọi hàm hiển thị popup
                return true;
            }
        });

        // Hiện tại mình gắn click 1 lần để phóng to
        imgStudent.setOnClickListener(v -> showZoomDialog());

        // 👉 Ánh xạ tới logo trường
        imgLogo = findViewById(R.id.imgLogo2);

        // Nhấn vào logo -> mở VideoActivity
        imgLogo.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, VideoActivity.class);

            // Truyền link video (có thể đổi sang video trong raw)
            intent.putExtra("VIDEO_URL", "https://www.html5rocks.com/en/tutorials/video/basics/devstories.webm");

            startActivity(intent);
        });
    }

    private void showZoomDialog() {
        Dialog dialog = new Dialog(this, android.R.style.Theme_Black_NoTitleBar_Fullscreen);
        dialog.setContentView(R.layout.dialog_zoom_image);

        ImageView imgZoom = dialog.findViewById(R.id.imgZoom);
        imgZoom.setImageResource(R.drawable.anh38); // thay ảnh sinh viên của bạn ở đây

        // Nhấn vào ảnh trong popup để đóng
        imgZoom.setOnClickListener(v -> dialog.dismiss());

        dialog.show();
    }
}
