package com.canonnew.Map;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Toast;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;

public class GetSignature extends AppCompatActivity {

    signature mSignature;
    signature1 mSignature1;
    RelativeLayout rela;
    Paint paint;
    LinearLayout mContent,mContent1,lincs1,lincs2;
    Button clear, save,upload,cs,ts;
    ImageView clear1,clear2;
    private Retrofit mClient;
    private API mAPI;
    ByteArrayOutputStream bs,bs1;
    String jobId;
    private EditText txtName,txtName1,mobile;
    String name="",smobile="";
    String name1="";
    Bitmap returnedBitmap;
    boolean first=false,second=false;
    int length=10;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_get_signature);

        jobId= getIntent().getStringExtra("JOB_ID");
        rela=(RelativeLayout)findViewById( R.id.rela );
        mobile =  findViewById(R.id.mobile);
        save = (Button) findViewById(R.id.save);
        cs = (Button) findViewById(R.id.cs);
        ts = (Button) findViewById(R.id.ts);
        save.setEnabled(false);
        clear = (Button) findViewById(R.id.clear);
        clear1 = (ImageView) findViewById(R.id.clear1);
        clear2 = (ImageView) findViewById(R.id.clear2);
        clear1.setOnClickListener(onButtonClick);
        upload = (Button) findViewById(R.id.id_update);
        upload.setOnClickListener(onButtonClick);
        upload.setEnabled(true);
        mContent = (LinearLayout) findViewById(R.id.mysignature);
        mContent1 = (LinearLayout) findViewById(R.id.mysignature1);
        lincs1 = (LinearLayout) findViewById(R.id.lincs1);
        lincs2 = (LinearLayout) findViewById(R.id.lincs2);
          mClient = RestAdapter.getInstance().getRetrofit();
         mAPI = mClient.create(API.class);

        mSignature = new signature(getApplicationContext(), null);
        mContent.addView(mSignature);
        mSignature1 = new signature1(getApplicationContext(), null);
        mContent1.addView(mSignature1);
        save.setOnClickListener(onButtonClick);
        clear.setOnClickListener(onButtonClick);
        cs.setOnClickListener(onButtonClick);
        ts.setOnClickListener(onButtonClick);
        clear2.setOnClickListener(onButtonClick);
        txtName=findViewById(R.id.name_id);
        //txtName1=findViewById(R.id.name_id1);
    }

    Button.OnClickListener onButtonClick = new Button.OnClickListener() {
        @Override
        public void onClick(View v) {
            // TODO Auto-generated method stub
            if (v == clear) {
                mSignature.clear();
            } else if (v == save) {
                mSignature.save();
            }
            else if (v == clear1) {
                mSignature.clear();
            }
            else if (v == clear2) {
                mSignature1.clear1();
            }
            else if (v == cs) {
                if(lincs1.getVisibility()==View.VISIBLE)
                {
                    lincs1.setVisibility( View.GONE );
                    lincs2.setVisibility( View.GONE );

                }
                else
                {
                    lincs1.setVisibility( View.VISIBLE );
                    lincs2.setVisibility( View.GONE );
                }
            }
            else if (v == ts) {
               rela.setFocusable( true );
                rela.setFocusableInTouchMode(true);
                if(lincs2.getVisibility()==View.VISIBLE)
                {
                    lincs1.setVisibility( View.GONE );
                    lincs2.setVisibility( View.GONE );

                }
                else
                {
                    lincs2.setVisibility( View.VISIBLE );
                    lincs1.setVisibility( View.GONE );


                }
            }
            else if (v == upload) {
                name=txtName.getText().toString();
                smobile=mobile.getText().toString();

                if(lincs1.getVisibility()==View.VISIBLE){
                    if (TextUtils.isEmpty(name)) {
                        txtName.setError("Enter Customer Name");
                        txtName.requestFocus();
                        return;
                    }
                    if (TextUtils.isEmpty(smobile)||smobile.length()<length) {
                        mobile.setError("Enter Mobile Number");
                        mobile.requestFocus();
                        return;
                    }
                }else{

                    if (TextUtils.isEmpty(name)) {
                        Toast.makeText(getApplicationContext(),"Enter Customer Name",Toast.LENGTH_SHORT).show();
                        return;

                    }
                    if (TextUtils.isEmpty(smobile)||smobile.length()<length) {
                        Toast.makeText(getApplicationContext(),"Enter Mobile Number",Toast.LENGTH_SHORT).show();
                        return;
                    }
                }
                if(first&&second) {
                    alert();
                }else{
                    Toast.makeText(getApplicationContext(),"Draw Signature",Toast.LENGTH_SHORT).show();
                }
            }
        }
    };

    public class signature extends View {
        static final float STROKE_WIDTH = 10f;
        static final float HALF_STROKE_WIDTH = STROKE_WIDTH / 2;
        Paint paint = new Paint();
        Path path = new Path();
        float lastTouchX;
        float lastTouchY;
        final RectF dirtyRect = new RectF();

        public signature(Context context,AttributeSet attrs) {
            super(context, attrs);
            paint.setAntiAlias(true);
            paint.setColor( Color.BLACK);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeJoin(Paint.Join.ROUND);
            paint.setStrokeWidth(STROKE_WIDTH);
        }

        public void clear() {
            path.reset();
            invalidate();
            first=false;
            save.setEnabled(false);
            //upload.setEnabled(false);
        }

        @SuppressLint("WrongThread")
        public void save() {
             returnedBitmap = Bitmap.createBitmap(mContent.getWidth(),
                    mContent.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(returnedBitmap);
            Drawable bgDrawable = mContent.getBackground();

            if (bgDrawable != null) {
                bgDrawable.draw(canvas);
            }
            else
                canvas.drawColor(Color.WHITE);
            mContent.draw(canvas);

            bs = new ByteArrayOutputStream();


            returnedBitmap.compress(Bitmap.CompressFormat.JPEG, 50, bs);

            // Intent intent = new Intent();
            // intent.putExtra("byteArray", bs.toByteArray());
            // setResult(1, intent);
            // finish();
        }

        @Override
        protected void onDraw(Canvas canvas) {
            // TODO Auto-generated method stub
            canvas.drawPath(path, paint);
        }

        @Override
        public boolean onTouchEvent(MotionEvent event) {
            float eventX = event.getX();
            float eventY = event.getY();
            save.setEnabled(true);
            upload.setEnabled(true);
            first=true;

            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:
                    path.moveTo(eventX, eventY);
                    lastTouchX = eventX;
                    lastTouchY = eventY;
                    return true;

                case MotionEvent.ACTION_MOVE:

                case MotionEvent.ACTION_UP:

                    resetDirtyRect(eventX, eventY);
                    int historySize = event.getHistorySize();
                    for (int i = 0; i < historySize; i++) {
                        float historicalX = event.getHistoricalX(i);
                        float historicalY = event.getHistoricalY(i);
                        path.lineTo(historicalX, historicalY);
                    }
                    path.lineTo(eventX, eventY);
                    break;
            }

            invalidate((int) (dirtyRect.left - HALF_STROKE_WIDTH),
                    (int) (dirtyRect.top - HALF_STROKE_WIDTH),
                    (int) (dirtyRect.right + HALF_STROKE_WIDTH),
                    (int) (dirtyRect.bottom + HALF_STROKE_WIDTH));

            lastTouchX = eventX;
            lastTouchY = eventY;

            return true;
        }

        private void resetDirtyRect(float eventX, float eventY) {
            dirtyRect.left = Math.min(lastTouchX, eventX);
            dirtyRect.right = Math.max(lastTouchX, eventX);
            dirtyRect.top = Math.min(lastTouchY, eventY);
            dirtyRect.bottom = Math.max(lastTouchY, eventY);
        }

    }
    public class signature1 extends View {
        static final float STROKE_WIDTH = 10f;
        static final float HALF_STROKE_WIDTH = STROKE_WIDTH / 2;
        Paint paint = new Paint();
        Path path = new Path();
        float lastTouchX;
        float lastTouchY;
        final RectF dirtyRect = new RectF();

        public signature1(Context context,AttributeSet attrs) {
            super(context, attrs);
            paint.setAntiAlias(true);
            paint.setColor( Color.BLACK);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeJoin(Paint.Join.ROUND);
            paint.setStrokeWidth(STROKE_WIDTH);
        }

        public void clear1() {
            path.reset();
            invalidate();
            save.setEnabled(false);
           // upload.setEnabled(false);
            second=false;
        }


        @SuppressLint("WrongThread")
        public void save1() {
            Bitmap returnedBitmap = Bitmap.createBitmap(mContent1.getWidth(),
                    mContent1.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(returnedBitmap);
            Drawable bgDrawable = mContent1.getBackground();

            if (bgDrawable != null)
                bgDrawable.draw(canvas);
            else
                canvas.drawColor(Color.WHITE);
            mContent1.draw(canvas);

            bs1 = new ByteArrayOutputStream();
            returnedBitmap.compress(Bitmap.CompressFormat.JPEG, 50, bs1);
            // Intent intent = new Intent();
            // intent.putExtra("byteArray", bs.toByteArray());
            // setResult(1, intent);
            // finish();
        }
        @Override
        protected void onDraw(Canvas canvas) {
            // TODO Auto-generated method stub
            canvas.drawPath(path, paint);
        }

        @Override
        public boolean onTouchEvent(MotionEvent event) {
            float eventX = event.getX();
            float eventY = event.getY();
            save.setEnabled(true);
            upload.setEnabled(true);
            second=true;

            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:
                    path.moveTo(eventX, eventY);
                    lastTouchX = eventX;
                    lastTouchY = eventY;
                    return true;

                case MotionEvent.ACTION_MOVE:

                case MotionEvent.ACTION_UP:

                    resetDirtyRect(eventX, eventY);
                    int historySize = event.getHistorySize();
                    for (int i = 0; i < historySize; i++) {
                        float historicalX = event.getHistoricalX(i);
                        float historicalY = event.getHistoricalY(i);
                        path.lineTo(historicalX, historicalY);
                    }
                    path.lineTo(eventX, eventY);
                    break;
            }

            invalidate((int) (dirtyRect.left - HALF_STROKE_WIDTH),
                    (int) (dirtyRect.top - HALF_STROKE_WIDTH),
                    (int) (dirtyRect.right + HALF_STROKE_WIDTH),
                    (int) (dirtyRect.bottom + HALF_STROKE_WIDTH));

            lastTouchX = eventX;
            lastTouchY = eventY;

            return true;
        }

        private void resetDirtyRect(float eventX, float eventY) {
            dirtyRect.left = Math.min(lastTouchX, eventX);
            dirtyRect.right = Math.max(lastTouchX, eventX);
            dirtyRect.top = Math.min(lastTouchY, eventY);
            dirtyRect.bottom = Math.max(lastTouchY, eventY);
        }

    }
   public void Upload(){

        name=txtName.getText().toString();
       smobile=mobile.getText().toString();


        if (Helper.isConnected(this)) {
            showLoadingDialog(this);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            RequestBody surveyBody = RequestBody.create(MediaType.parse("image/*"), bs.toByteArray());
            RequestBody surveyBody1 = RequestBody.create(MediaType.parse("image/*"), bs1.toByteArray());
            MultipartBody.Part body  = MultipartBody.Part.createFormData("SignImage", jobId+"sign", surveyBody);
            MultipartBody.Part body1  = MultipartBody.Part.createFormData("SignImage1", jobId+"sign", surveyBody1);
            RequestBody uId1 = RequestBody.create(MediaType.parse("text/plain"), jobId);
            RequestBody uId2 = RequestBody.create( MediaType.parse("text/plain"), name);
            RequestBody uId3 = RequestBody.create(MediaType.parse("text/plain"), smobile);
            //RequestBody uId3 = RequestBody.create(MediaType.parse("text/plain"), jobId);
            RequestBody uId4 = RequestBody.create( MediaType.parse("text/plain"), id);

            mAPI.getUpdateSignature( uId1,uId2,uId3,body,body1,uId4).enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {

                    if (response.body() != null) {
                        String responseMessage = Helper.fromStream(response.body().byteStream());
                        try {
                            //JSONArray jsonArray = new JSONArray(responseMessage);
                            JSONObject jsonObject = new JSONObject(responseMessage);
                            //JSONObject techObj = jsonArray.getJSONObject(0);
                            if (jsonObject.has("Info")) {
                                String result = jsonObject.getString("Info");
                                if (result.equals("true")) {
                                    hideLoading();
                                    Intent returnIntent = new Intent();
                                   setResult( Activity.RESULT_OK,returnIntent);
                                   finish();
                                   /* Intent returnIntent1 = new Intent();
                                    setResult( Activity.RESULT_OK,returnIntent1);
                                    finish();*/

                                    Toast.makeText(GetSignature.this, "Updated", Toast.LENGTH_LONG).show();
                                } else {
                                    hideLoading();
                                    Toast.makeText(GetSignature.this, "Please Try again", Toast.LENGTH_LONG).show();

                                }
                            }
                            hideLoading();
                        } catch (JSONException e) {
                            hideLoading();
                            e.printStackTrace();
                        }
                    }
                    else {
                        hideLoading();
                        Toast.makeText(GetSignature.this, "Please try again", Toast.LENGTH_LONG).show();
                    }
                }

                @Override
                public void onFailure(Call<ResponseBody> call,Throwable t) {
                    hideLoading();
                    Helper.showAlert(GetSignature.this, "Could not Update Location. Try again.");

                }
            });

        } else {
            Helper.showAlert(this, "Internet is not connected");
        }

    }

    private void alert(){
        new AlertDialog.Builder(GetSignature.this)
                //.setTitle("Delete entry")
                .setMessage("Are you sure you want to Upload")

                // Specifying a listener allows you to take an action before dismissing the dialog.
                // The dialog is automatically dismissed when a dialog button is clicked.
                .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        // Continue with delete operation


                          mSignature.save();
                          mSignature1.save1();
                          Upload();



                    }
                })
                // A null listener allows the button to dismiss the dialog and take no further action.
                .setNegativeButton(android.R.string.no, null)
                .setIcon(android.R.drawable.ic_dialog_alert)
                .show();

    }
}
