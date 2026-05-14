    package com.canonnew.ui.joblist;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import androidx.annotation.RequiresApi;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import com.canonnew.R;
import com.canonnew.helper.FileUtils;
import com.canonnew.model.ImageModel;
import com.canonnew.ui.joblist.adapter.ImageAdapter;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ImageActivity extends AppCompatActivity implements View.OnClickListener{

    private ImageView OpenCamera,OpenGallery,imageView;
    private static final int REQUEST_CODE_ASK_PERMISSIONS = 124;
    static final int REQUEST_TAKE_PHOTO = 1;
    String mCurrentPhotoPath;
    File image;
    RecyclerView recyclerView;
    private ArrayList<String> arrayList;
    private ImageAdapter mAdapter;
    Uri photoURI;
    int flag;
    private static final int REQUEST_CODE = 6384;
    private List<ImageModel> imageModels = new ArrayList<>();
    private Button button;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image);
        getSupportActionBar().hide();
        init();
    }

    private void init() {
        arrayList = new ArrayList<>();
        findViewById(R.id.open_camera).setOnClickListener(this);
        findViewById(R.id.open_gallery).setOnClickListener(this);
        findViewById(R.id.button_id).setOnClickListener(this);
        imageView=(ImageView) findViewById(R.id.imageviewid);
        recyclerView=(RecyclerView)findViewById(R.id.Recyler_View);
        mAdapter = new ImageAdapter(getApplicationContext(),imageModels,null,1,this);
        final LinearLayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
        layoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(mAdapter);
    }

    private void dispatchTakePictureIntent() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        // Ensure that there's a camera activity to handle the intent
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            // Create the File where the photo should go
            File photoFile = null;
            try {
                photoFile = createImageFile();
            } catch (IOException ex) {
                // Error occurred while creating the File

            }
            // Continue only if the File was successfully created
           /* try {
                if (photoFile != null) {
                    takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT,
                            Uri.fromFile(photoFile));
                    startActivityForResult(takePictureIntent, REQUEST_TAKE_PHOTO);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }*/
            if (photoFile != null) {
                photoURI = FileProvider.getUriForFile(this, "com.canonnew.provider", photoFile);
                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT,
                        photoURI);
                startActivityForResult(takePictureIntent,
                        REQUEST_TAKE_PHOTO);
            }
        }
    }

    private void showChooser() {

      /*  Intent cameraIntent = new Intent(android.provider.MediaStore.ACTION_IMAGE_CAPTURE);
        ContentValues values = new ContentValues();
        values.put(MediaStore.Images.Media.TITLE, m_username);
        uri = getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
        if(uri == null) {
            Log.e("image uri is null", "what?");
        }
        else {
            Log.e("oh nevermind", "image uri is NOT null");
        }
        cameraIntent.putExtra(MediaStore.EXTRA_OUTPUT, uri);
        startActivityForResult(cameraIntent, CAMERA_REQUEST);*/

        dispatchTakePictureIntent();
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.open_camera:
                flag=0;
                checkPermission();

                break;
            case R.id.open_gallery:
                flag=1;
                checkPermission();
                break;
            case R.id.button_id:
                passData();
                break;
        }
    }

    private void passData() {
        arrayList =new ArrayList<String>();
        for (int i = 0; i < imageModels.size(); i++) {
            if (imageModels.get(i).isChecked()) {
                arrayList.add(imageModels.get(i).getUri());
            }
        }
        // Toast.makeText(getApplicationContext(),""+arrayList.size(),Toast.LENGTH_LONG).show();
        if (arrayList.size()<1) {
            Toast.makeText(getApplicationContext(), "Select atleast one image", Toast.LENGTH_LONG).show();
            return;
        }

        if (arrayList.size()>4) {
            Toast.makeText(getApplicationContext(), "Maximum four Images", Toast.LENGTH_LONG).show();
            return;
        }

        Intent returnIntent = new Intent();
        returnIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        returnIntent.putExtra("mylist", arrayList);
        setResult(Activity.RESULT_OK,returnIntent);
        finish();
    }

    protected void checkPermission( ){
        if(ContextCompat.checkSelfPermission(this,Manifest.permission.CAMERA)
                + ContextCompat.checkSelfPermission(
                this,Manifest.permission.READ_EXTERNAL_STORAGE)
                + ContextCompat.checkSelfPermission(
                this,Manifest.permission.WRITE_EXTERNAL_STORAGE)
                != PackageManager.PERMISSION_GRANTED){

            // Do something, when permissions not granted
            if(ActivityCompat.shouldShowRequestPermissionRationale(
                    this,Manifest.permission.CAMERA)
                    || ActivityCompat.shouldShowRequestPermissionRationale(
                    this,Manifest.permission.READ_EXTERNAL_STORAGE)
                    || ActivityCompat.shouldShowRequestPermissionRationale(
                    this,Manifest.permission.WRITE_EXTERNAL_STORAGE)){
                // If we should give explanation of requested permissions

                // Show an alert dialog here with request explanation
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Camera, Read Contacts and Write External" +
                        " Storage permissions are required to do the task.");
                builder.setTitle("Please grant those permissions");
                builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        ActivityCompat.requestPermissions(
                                ImageActivity.this,
                                new String[]{
                                        Manifest.permission.CAMERA,
                                        Manifest.permission.READ_EXTERNAL_STORAGE,
                                        Manifest.permission.WRITE_EXTERNAL_STORAGE
                                },
                                REQUEST_CODE_ASK_PERMISSIONS
                        );
                    }
                });
                builder.setNeutralButton("Cancel",null);
                AlertDialog dialog = builder.create();
                dialog.show();
            }else{
                // Directly request for required permissions, without explanation
                ActivityCompat.requestPermissions(
                        ImageActivity.this,
                        new String[]{
                                Manifest.permission.CAMERA,
                                Manifest.permission.READ_EXTERNAL_STORAGE,
                                Manifest.permission.WRITE_EXTERNAL_STORAGE
                        },
                        REQUEST_CODE_ASK_PERMISSIONS
                );
            }
        }else {
            if (flag==0){
                showChooser();
            }
            else {
                showGallery();
            }

            // Do something, when permissions are already granted
            Toast.makeText(getApplicationContext(),"Permissions already granted",Toast.LENGTH_SHORT).show();
        }
    }

    private void showGallery() {
        // Use the GET_CONTENT intent from the utility class
        Intent target = FileUtils.createGetContentIntent();
        // Create the chooser Intent
        Intent intent = Intent.createChooser(
                target, getString(R.string.chooser_title));
        try {
            startActivityForResult(intent, REQUEST_CODE);
        } catch (ActivityNotFoundException e) {
            // The reason for the existence of aFileChooser
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults){
        switch (requestCode){
            case REQUEST_CODE_ASK_PERMISSIONS:{
                // When request is cancelled, the results array are empty
                if(
                        (grantResults.length >0) &&
                                (grantResults[0]
                                        + grantResults[1]
                                        + grantResults[2]
                                        == PackageManager.PERMISSION_GRANTED
                                )
                ){
                    if (flag==0){
                        showChooser();
                    }
                    else {
                        showGallery();
                    }
                    // Permissions are granted
                    Toast.makeText(getApplicationContext(),"Permissions granted.",Toast.LENGTH_SHORT).show();
                }else {
                    // Permissions are denied
                    Toast.makeText(getApplicationContext(),"Permissions denied.",Toast.LENGTH_SHORT).show();
                }
                return;
            }
        }
    }

    private File createImageFile() throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
        String imageFileName = "IMG_" + timeStamp + "_";

        File storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);

        image = File.createTempFile(
                imageFileName,  /* prefix */
                ".jpg",         /* suffix */
                storageDir      /* directory */
        );

        mCurrentPhotoPath = image.getAbsolutePath();
        return image;
    }


    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        switch (requestCode) {
            case REQUEST_CODE:
                setgallery(resultCode,data);

                break;
            case REQUEST_TAKE_PHOTO:
                if (resultCode == Activity.RESULT_OK) {
                    setPic();
                }
                break;
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    private void setgallery(int resultCode, Intent data){
        // If the file selection was successful
        if (resultCode == RESULT_OK) {
            if(data.getClipData() != null) {
                int count = data.getClipData().getItemCount();
                int currentItem = 0;
                while(currentItem < count) {
                    Uri imageUri = data.getClipData().getItemAt(currentItem).getUri();
                    //do something with the image (save it to some directory or whatever you need to do with it here)
                    currentItem = currentItem + 1;
                    Log.d("Uri Selected", imageUri.toString());
                    // Toast.makeText(getApplicationContext(),""+imageUri.toString(),Toast.LENGTH_LONG).show();
                    try {
                        // Get the file path from the URI
                        String path = FileUtils.getPath(this, imageUri);
                        Log.d("Multiple File Selected", path);
                        //  Toast.makeText(getApplicationContext(),""+path,Toast.LENGTH_LONG).show();
                        // Toast.makeText(getApplicationContext(),""+imageUri,Toast.LENGTH_LONG).show();

                        //arrayList.add(imageUri);
                        //recyclerView.setAdapter(mAdapter);
                        getClientId(path);


                    } catch (Exception e) {
                        // Log.e(TAG, "File select error", e);
                    }
                }
            } else if(data.getData() != null) {
                //do something with the image (save it to some directory or whatever you need to do with it here)
                final Uri uri = data.getData();
                // Log.i(TAG, "Uri = " + uri.toString());
                try {
                    // Get the file path from the URI
                    final String path = FileUtils.getPath(this, uri);
                    Log.d("Single File Selected", path);

                    // arrayList.add(uri);
                    //  recyclerView.setAdapter(mAdapter);
                    getClientId(path);


                } catch (Exception e) {
                    //  Log.e(TAG, "File select error", e);
                }
            }
        }

    }

    private void setPic() {
        // Toast.makeText(getApplicationContext(),""+photoURI,Toast.LENGTH_LONG).show();
        //  arrayList.add(photoURI);
        getClientId(mCurrentPhotoPath);
        // recyclerView.setAdapter(mAdapter);

    }

    private void getClientId(String uri) {
        ImageModel imageModel = new ImageModel(uri);
        imageModels.add(imageModel);
        mAdapter.notifyDataSetChanged();
    }


}
