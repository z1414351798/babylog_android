package com.z.babylog.ui;

import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import androidx.lifecycle.ViewModelProvider;

import com.z.babylog.R;
import com.z.babylog.entity.Record;
import com.z.babylog.viewModel.RecordViewModel;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import android.Manifest;
import android.content.pm.PackageManager;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class AddRecordActivity extends AppCompatActivity {

    private RecordViewModel viewModel;

    private String mediaPath;
    private int mediaType = 0;

    private ActivityResultLauncher<Uri> cameraLauncher;
    private ActivityResultLauncher<Uri> videoLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_add_record);

        EditText etTitle = findViewById(R.id.etTitle);
        EditText etContent = findViewById(R.id.etContent);

        Button btnPhoto = findViewById(R.id.btnPhoto);
        Button btnVideo = findViewById(R.id.btnVideo);
        Button btnSave = findViewById(R.id.btnSave);

        viewModel = new ViewModelProvider(this).get(RecordViewModel.class);


        cameraLauncher = registerForActivityResult(
                new ActivityResultContracts.TakePicture(),
                result -> {
                    if(result){
                        mediaType = 1;
                    }
                }
        );


        videoLauncher = registerForActivityResult(
                new ActivityResultContracts.CaptureVideo(),
                result -> {
                    if(result){
                        mediaType = 2;
                    }
                }
        );


        btnPhoto.setOnClickListener(v -> {

            if(!checkCameraPermission()){
                return;
            }
            Uri uri = createImageUri();

            cameraLauncher.launch(uri);

        });


        btnVideo.setOnClickListener(v -> {

            if(!checkCameraPermission()){
                return;
            }
            Uri uri = createVideoUri();

            videoLauncher.launch(uri);

        });



        btnSave.setOnClickListener(v -> {

            Record record = new Record();

            record.setTitle(etTitle.getText().toString());
            record.setContent(etContent.getText().toString());

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

            record.setTime(sdf.format(new Date()));

            record.setMediaPath(mediaPath);
            record.setMediaType(mediaType);

            viewModel.insert(record);

            finish();
        });

    }


    private Uri createImageUri(){

        File file = new File(
                getExternalFilesDir("images"),
                "img_" + System.currentTimeMillis() + ".jpg"
        );

        mediaPath = file.getAbsolutePath();

        return FileProvider.getUriForFile(
                this,
                getPackageName()+".provider",
                file
        );
    }



    private Uri createVideoUri(){

        File file = new File(
                getExternalFilesDir("videos"),
                "video_" + System.currentTimeMillis() + ".mp4"
        );

        mediaPath = file.getAbsolutePath();

        return FileProvider.getUriForFile(
                this,
                getPackageName()+".provider",
                file
        );
    }

    private boolean checkCameraPermission(){

        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.CAMERA
        ) != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.CAMERA},
                    100
            );

            return false;
        }

        return true;
    }

    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            String[] permissions,
            int[] grantResults
    ) {

        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if(requestCode == 100){

            if(grantResults.length > 0 &&
                    grantResults[0] == PackageManager.PERMISSION_GRANTED){

                // 权限通过
            }
        }
    }
}