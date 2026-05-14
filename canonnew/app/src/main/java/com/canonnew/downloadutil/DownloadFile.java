package com.canonnew.downloadutil;

import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Environment;
import androidx.appcompat.app.AlertDialog;
import android.widget.Toast;

import com.canonnew.R;

import java.io.File;
import java.io.IOException;



public class DownloadFile extends AsyncTask<String, Void, Void> {
    String filePath;
    String urlToDownload;
    Context context;
    ProgressDialog progressDialog;
    String fileName;

    public DownloadFile(String fileName, Context context) {
        this.fileName = fileName;
        this.context = context;
        progressDialog = new ProgressDialog(context);
    }

    @Override
    protected Void doInBackground(String... strings) {

        String extStorageDirectory = Environment.getExternalStorageDirectory().toString();
        File f = new File(extStorageDirectory + "/CRM");
        if (!f.exists()) {
            f.mkdirs();
        }
        filePath = f.getPath() + "/" + fileName;
        urlToDownload = "http://demo.timescrm.com/Services.aspx?MethodName=ViewInvoice&JobId=" + fileName;

        File pdfFile = new File(filePath);

        try {
            pdfFile.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
        FileDownloder.downloadFile(urlToDownload, pdfFile);

        return null;
    }

    @Override
    protected void onPreExecute() {
        super.onPreExecute();
        progressDialog.setMessage("Downloading Report");
        progressDialog.show();
    }

    @Override
    protected void onPostExecute(Void aVoid) {
        super.onPostExecute(aVoid);
        progressDialog.dismiss();
        view();
    }

    private void view() {
        final Intent pdfIntent = new Intent(Intent.ACTION_VIEW);
        AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.AppTheme_Dialog_Dark);
        builder.setMessage("Downloading invoice completed.");
        builder.setTitle("Success");
        builder.setPositiveButton("Open PDF Invoice", (dialog, which) -> {
            pdfIntent.setDataAndType(Uri.fromFile(new File(filePath)), "application/pdf");
            pdfIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            try {
                context.startActivity(pdfIntent);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(context, "No Application available to view PDF", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());
        builder.create().show();

    }
}
