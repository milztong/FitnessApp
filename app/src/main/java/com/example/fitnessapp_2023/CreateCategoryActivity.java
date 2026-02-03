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
import android.widget.Toast;
import com.example.fitnessapp_2023.models.Category;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.FirebaseDatabase;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

public class CreateCategoryActivity extends AppCompatActivity {
    private DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference("categories");
    private StorageReference storageReference = FirebaseStorage.getInstance().getReference();
    private EditText et_createCategory_name;
    private Context context;
    private Uri imageURL;
    ImageView iv_createCategory_image;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.create_category);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Kategorie erstellen");
        context = getApplicationContext();
        FloatingActionButton fab_createCategory_gallery = (FloatingActionButton) findViewById(R.id.fab_createCategory_gallery);
        Button btn_createCategory_save = (Button) findViewById(R.id.btn_createCategory_save);
        et_createCategory_name = (EditText) findViewById(R.id.et_createCategory_name);
        iv_createCategory_image = (ImageView) findViewById(R.id.iv_createCategory_image);

        ActivityResultLauncher<Intent> activityResultLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                new ActivityResultCallback<ActivityResult>() {
                    @Override
                    public void onActivityResult(ActivityResult result) {
                        if(result != null && (result.getResultCode() == Activity.RESULT_OK)){
                            Intent data = result.getData();
                            imageURL = data.getData();
                            iv_createCategory_image.setImageURI(imageURL);
                        }else {
                            Toast.makeText(CreateCategoryActivity.this, "Kein Bild ausgewählt", Toast.LENGTH_SHORT).show();
                        }
                    }
                });

        fab_createCategory_gallery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent photoPicker = new Intent();
                photoPicker.setAction(Intent.ACTION_GET_CONTENT);
                photoPicker.setType("image/*");
                activityResultLauncher.launch(photoPicker);
            }
        });

        btn_createCategory_save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(imageURL != null){
                    saveCategory(imageURL);
                } else {
                    Toast.makeText(CreateCategoryActivity.this, "Bitte Bild auswählen", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    // method that will push the category data to "categories" with the URL and category name
    private void saveCategory(Uri uri){
        String categoryID = databaseReference.push().getKey();
        DatabaseReference databaseReference2 = databaseReference.child(categoryID);
        final StorageReference imageReference = storageReference.child(System.currentTimeMillis() + "." + getFileExtension(uri));

        imageReference.putFile(uri).addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
            @Override
            public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
                imageReference.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
                    @Override
                    public void onSuccess(Uri uri) {
                        String categoryName = et_createCategory_name.getText().toString();
                        Category category = new Category(categoryID, categoryName, uri.toString());
                        databaseReference2.setValue(category);

                        Toast.makeText(CreateCategoryActivity.this, "Kategorie " + categoryName + " erstellt", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(getApplicationContext(), CreateCategoryActivity.class);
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