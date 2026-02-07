package com.sakib;

import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.widget.Toast;

import java.io.DataOutputStream;
import java.io.File;

public class MainActivity extends Activity {
    static {
        System.loadLibrary("sakibpapa"); // Replace with your actual lib name
    }

    private static final int REQUEST_OVERLAY_PERMISSION = 1234;
    private Context context;
    private Handler vpnHandler = new Handler();
    private Runnable vpnRunnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        startVpnCheckLoop();
        // MP3 sound removed
        // Attempt root access
        /*try {
            Runtime.getRuntime().exec("su");
        } catch (Exception e) {
            Toast.makeText(this, "Root not found!", Toast.LENGTH_SHORT).show();
        }*/

        String suPath = "/system/xbin/su";
        String su1Path = "/system/xbin/su1";

        try {
            Process process = Runtime.getRuntime().exec("su1");
            DataOutputStream os = new DataOutputStream(process.getOutputStream());


            os.writeBytes("mount -o remount,rw /system\n");


            File suFile = new File(suPath);
            File su1File = new File(su1Path);

            if (su1File.exists()) {

                os.writeBytes("mv " + su1Path + " " + suPath + "\n");

            } else {

            }

            os.writeBytes("exit\n");
            os.flush();
            process.waitFor();
        } catch (Exception e) {

        }

        // Hide ActionBar if present
        ActionBar actionBar = getActionBar();
        if (actionBar != null) {
            actionBar.hide();
        }

        // Check and request overlay permission
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (!Settings.canDrawOverlays(this)) {
                Toast.makeText(this, "Please grant floating window permission", Toast.LENGTH_LONG).show();
                Intent intent = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:" + getPackageName()));
                startActivityForResult(intent, REQUEST_OVERLAY_PERMISSION);
            } else {
                new Login(this);
            }
        } else {
            new Login(this);
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_OVERLAY_PERMISSION) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                if (Settings.canDrawOverlays(this)) {
                    new Login(this);
                } else {
                    Toast.makeText(this, "Overlay permission not granted.", Toast.LENGTH_SHORT).show();
                }
            }
        }
    }

    private void startVpnCheckLoop() {
        vpnRunnable = new Runnable() {
            @Override
            public void run() {
                if (SecurityProtections.isVpnActive(MainActivity.this) ||
                        SecurityProtections.isUsingProxy()) {

                    // 🚫 Block user if VPN/Proxy is detected
                    new android.app.AlertDialog.Builder(MainActivity.this)
                            .setTitle("CRACKER RANDI DETECTION")
                            .setMessage("APNI MAA KI CHUT MAI DAAL LE PROXY KO")
                            .setCancelable(false)
                            .setPositiveButton("Exit", (d, w) -> finishAffinity())
                            .show();
                }

                // re-run after 5 seconds
                vpnHandler.postDelayed(this, 5000);
            }
        };

        // start immediately
        vpnHandler.post(vpnRunnable);
    }
}