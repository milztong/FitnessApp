package com.example.fitnessapp_2023;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.MimeTypeMap;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.example.fitnessapp_2023.models.Exercise;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.FirebaseDatabase;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

public class CreateExerciseActivity extends AppCompatActivity {

    private DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference("exercises");

    private StorageReference storageReference = FirebaseStorage.getInstance().getReference();
    private EditText et_createExercise_name;
    ImageView iv_createExercise_image;
    TextView tv_createExercise_categoryID;
    TextView tv_createExercise_categoryName;
    private Context context;
    private Uri imageURL;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.create_exercise);
        
        getSupportActionBar().setTitle("Übung erstellen");

        FloatingActionButton fab_createExercise_gallery = (FloatingActionButton) findViewById(R.id.fab_createExercise_gallery);
        Button btn_createExercise_save = (Button) findViewById(R.id.btn_createExercise_save);
        et_createExercise_name = (EditText) findViewById(R.id.et_createExercise_name);
        iv_createExercise_image = (ImageView) findViewById(R.id.iv_createExercise_image);


        // Receive the data from previous activity
        Intent intent = getIntent();
        String categoryId = intent.getStringExtra("categoryID");
        String categoryName = intent.getStringExtra("categoryName");

        tv_createExercise_categoryID = (TextView) findViewById(R.id.tv_createExercise_categoryID);
        tv_createExercise_categoryName = (TextView) findViewById(R.id.tv_createExercise_categoryName);
        tv_createExercise_categoryID.setText(categoryId);
        tv_createExercise_categoryName.setText(categoryName);

        fab_createExercise_gallery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent photoPicker = new Intent();
                photoPicker.setAction(Intent.ACTION_GET_CONTENT);
                photoPicker.setType("image/*");
                activityResultLauncher.launch(photoPicker);
            }
        });

        btn_createExercise_save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(imageURL != null){
                    saveExercise(imageURL);
                } else {
                    Toast.makeText(CreateExerciseActivity.this, "Bitte Bild auswählen", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }

    private void saveExercise(Uri uri){
        Intent intent = getIntent();
        String categoryId = intent.getStringExtra("categoryID");
        String categoryName = intent.getStringExtra("categoryName");
        String exerciseName = et_createExercise_name.getText().toString();
        String exerciseID = databaseReference.push().getKey();
        DatabaseReference databaseReference2 = databaseReference.child(exerciseID);
        final StorageReference imageReference = storageReference.child(System.currentTimeMillis() + "." + getFileExtension(uri));

        imageReference.putFile(uri).addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
            @Override
            public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
                imageReference.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
                    @Override
                    public void onSuccess(Uri uri) {
                        Exercise exercise = new Exercise(exerciseID, exerciseName, uri.toString(), categoryId, categoryName);
                        databaseReference2.setValue(exercise);

                        Toast.makeText(CreateExerciseActivity.this, "Übung " + exerciseName + " erstellt", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(getApplicationContext(), CategoryActivity.class);
                        startActivity(intent);
                        finish();
                    }
                });
            }
        });
    }

    private String getFileExtension(Uri fileUri) {
        ContentResolver contentResolver = getContentResolver();
        MimeTypeMap mime = MimeTypeMap.getSingleton();
        return mime.getExtensionFromMimeType(contentResolver.getType(fileUri));
    }


    private final ActivityResultLauncher<Intent> activityResultLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    if(result != null && (result.getResultCode() == Activity.RESULT_OK)){
                        Intent data = result.getData();
                        imageURL = data.getData();
                        iv_createExercise_image.setImageURI(imageURL);
                    }else {
                        Toast.makeText(CreateExerciseActivity.this, "Kein Bild ausgewählt", Toast.LENGTH_SHORT).show();
                    }
                }
            });

    @Override
    protected void onStart() {
        super.onStart();
    }

    @Override
    protected void onResume() {
        super.onResume();
    }

    @Override
    protected void onPause() {
        super.onPause();
    }

    @Override
    protected void onStop() {
        super.onStop();
    }

    @Override
    protected void onRestart() {
        super.onRestart();
    }
}