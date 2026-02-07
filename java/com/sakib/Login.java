package com.sakib;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import android.animation.ObjectAnimator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import java.io.DataOutputStream;
import java.io.File;

public class Login {

    static {
        System.loadLibrary("sakibpapa");
    }

    public native void setLogoFromNative();
    public void setLogoText(String value) {
        if (logo != null) {
            logo.setText(value);
            logo.setVisibility(View.VISIBLE);
            logo.invalidate();
        }
    }

    private TextView copyright;

    public native void setCopyrightFromNative();

    public void setCopyrightText(String value) {
        if (copyright != null) copyright.setText(value);
    }

    private Context context;
    private Utils utils;
    private ImageString imageString;
    private int injectType;
    private EditText usernameInput;
    private Switch suToggle;
    private TextView logo;

    public static native String getNativeString(int key);
    public static final String URL = getNativeString(0);
    public static final String OWNERID = getNativeString(1);
    public static final String APPNAME = getNativeString(2);
    public static final String VERSION = getNativeString(3);
    public static final String PREF_NAME = getNativeString(4);
    public static final String LICENSE_KEY = getNativeString(5);

    private KeyAuth keyAuth;

    // Red theme colors
    private static final int RED_PRIMARY = 0xFFFF0000;
    private static final int RED_DARK = 0xFFCC0000;
    private static final int BG_DARK = 0xFF000000;
    private static final int BG_TRANSPARENT = 0xCC000000;
    private static final int TEXT_WHITE = 0xFFFFFFFF;
    private static final int TEXT_GRAY = 0x80FFFFFF;

    public Login(Context glob_Context) {
        context = glob_Context;
        utils = new Utils(context);
        imageString = new ImageString();
        keyAuth = new KeyAuth(APPNAME, OWNERID, VERSION, URL);
        Init();
    }

    private void Init() {
        SharedPreferences preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String savedKey = preferences.getString(LICENSE_KEY, "");

        // Main container with dark background
        LinearLayout container = new LinearLayout(context);
        container.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
        ));
        container.setBackgroundColor(BG_DARK);
        container.setOrientation(LinearLayout.VERTICAL);
        container.setGravity(Gravity.CENTER);

        // SU Toggle with red theme
        suToggle = new Switch(context);
        suToggle.setText("BYPASS ROOT");
        suToggle.setTextColor(TEXT_WHITE);
        suToggle.setTextSize(12);
        suToggle.setPadding(utils.FixDP(20), utils.FixDP(20), 0, 0);
        suToggle.setVisibility(View.GONE);
        suToggle.setThumbTintList(ColorStateList.valueOf(RED_PRIMARY));
        suToggle.setTrackTintList(ColorStateList.valueOf(0xFF2D0000));

        LinearLayout topContainer = new LinearLayout(context);
        topContainer.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));
        topContainer.setOrientation(LinearLayout.HORIZONTAL);
        topContainer.setGravity(Gravity.START);
        topContainer.addView(suToggle);
        container.addView(topContainer);

        suToggle.setOnCheckedChangeListener((buttonView, isChecked) -> {
            String from = isChecked ? "/system/xbin/su" : "/system/xbin/su1";
            String to = isChecked ? "/system/xbin/su1" : "/system/xbin/su";

            try {
                Process process = Runtime.getRuntime().exec(isChecked ? "su" : "su1");
                process.getOutputStream().write(("mount -o remount,rw /system\n").getBytes());
                process.getOutputStream().write(("mv " + from + " " + to + "\n").getBytes());
                process.getOutputStream().write("exit\n".getBytes());
                process.getOutputStream().flush();
                process.waitFor();
                Toast.makeText(context, "BYPASS ROOT " + (isChecked ? "ENABLED" : "DISABLED"), Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                Toast.makeText(context, "Root bypass failed: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        });

        // Card with red theme
        GradientDrawable cardGradient = new GradientDrawable();
        cardGradient.setCornerRadius(utils.FixDP(24));
        cardGradient.setColor(BG_TRANSPARENT);
        cardGradient.setStroke(utils.FixDP(2), TEXT_WHITE);

        LinearLayout cardContainer = new LinearLayout(context);
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                utils.FixDP(320),
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        int margin = utils.FixDP(30);
        cardParams.setMargins(margin, margin, margin, margin);
        cardContainer.setLayoutParams(cardParams);
        cardContainer.setOrientation(LinearLayout.VERTICAL);
        cardContainer.setGravity(Gravity.CENTER);
        cardContainer.setBackground(cardGradient);
        cardContainer.setElevation(utils.FixDP(20));
        cardContainer.setPadding(utils.FixDP(24), utils.FixDP(32), utils.FixDP(24), utils.FixDP(24));

        // Header
        LinearLayout header = new LinearLayout(context);
        header.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));
        header.setGravity(Gravity.CENTER);
        header.setPadding(0, 0, 0, utils.FixDP(30));

        // Logo with red theme
        logo = new TextView(context);
        logo.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));
        logo.setTextColor(TEXT_WHITE);
        logo.setTextSize(20);
        logo.setTypeface(null, android.graphics.Typeface.BOLD);
        logo.setLetterSpacing(0.05f);
        logo.setGravity(Gravity.CENTER);
        logo.setAllCaps(true);
        logo.setMaxLines(1);
        logo.setSingleLine(true);

        // Red separator line
        View separator = new View(context);
        separator.setLayoutParams(new LinearLayout.LayoutParams(
                utils.FixDP(60),
                utils.FixDP(2)
        ));
        GradientDrawable separatorBg = new GradientDrawable();
        separatorBg.setCornerRadius(utils.FixDP(1));
        separatorBg.setColor(RED_PRIMARY);
        separator.setBackground(separatorBg);

        // Input container
        LinearLayout inputContainer = new LinearLayout(context);
        inputContainer.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));
        inputContainer.setOrientation(LinearLayout.VERTICAL);
        inputContainer.setPadding(0, utils.FixDP(20), 0, utils.FixDP(20));
        inputContainer.setGravity(Gravity.CENTER);

        // Input field with red theme
        GradientDrawable inputBackground = new GradientDrawable();
        inputBackground.setColor(BG_TRANSPARENT);
        inputBackground.setCornerRadius(utils.FixDP(16));
        inputBackground.setStroke(utils.FixDP(2), TEXT_WHITE);

        LinearLayout.LayoutParams inputParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                utils.FixDP(56)
        );
        inputParams.setMargins(0, utils.FixDP(20), 0, 0);

        usernameInput = new EditText(context);
        usernameInput.setLayoutParams(inputParams);
        usernameInput.setHint("Enter License Key");
        usernameInput.setHintTextColor(TEXT_GRAY);
        usernameInput.setTextColor(TEXT_WHITE);
        usernameInput.setBackground(inputBackground);
        usernameInput.setPadding(utils.FixDP(20), 0, utils.FixDP(20), 0);
        usernameInput.setTextSize(16);
        usernameInput.setTypeface(null, android.graphics.Typeface.NORMAL);

        if (!savedKey.isEmpty()) {
            usernameInput.setText(savedKey);
        }

        // Radio group with red theme
        RadioGroup radioGroup = new RadioGroup(context);
        radioGroup.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));
        radioGroup.setPadding(0, utils.FixDP(30), 0, utils.FixDP(20));
        radioGroup.setOrientation(LinearLayout.HORIZONTAL);
        radioGroup.setGravity(Gravity.CENTER);

        // Radio buttons with red theme
        RadioButton vmosRadio = new RadioButton(context);
        vmosRadio.setText("NON-ROOT");
        vmosRadio.setTextColor(TEXT_WHITE);
        vmosRadio.setTextSize(14);
        vmosRadio.setButtonTintList(ColorStateList.valueOf(RED_PRIMARY));
        vmosRadio.setPadding(utils.FixDP(20), utils.FixDP(10), utils.FixDP(20), utils.FixDP(10));
        vmosRadio.setTypeface(null, android.graphics.Typeface.BOLD);

        RadioButton emulatorRadio = new RadioButton(context);
        emulatorRadio.setText("ROOT");
        emulatorRadio.setTextColor(TEXT_WHITE);
        emulatorRadio.setTextSize(14);
        emulatorRadio.setButtonTintList(ColorStateList.valueOf(RED_PRIMARY));
        emulatorRadio.setPadding(utils.FixDP(20), utils.FixDP(10), utils.FixDP(20), utils.FixDP(10));
        emulatorRadio.setTypeface(null, android.graphics.Typeface.BOLD);

        // Red button
        GradientDrawable buttonGradient = new GradientDrawable();
        buttonGradient.setColor(RED_PRIMARY);
        buttonGradient.setCornerRadius(utils.FixDP(16));
        buttonGradient.setStroke(utils.FixDP(2), TEXT_WHITE);

        RippleDrawable buttonRipple = new RippleDrawable(
                ColorStateList.valueOf(0x30FFFFFF),
                buttonGradient,
                null
        );

        Button loginButton = new Button(context);
        LinearLayout.LayoutParams buttonParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                utils.FixDP(56)
        );
        buttonParams.setMargins(0, utils.FixDP(20), 0, 0);
        loginButton.setLayoutParams(buttonParams);
        loginButton.setBackground(buttonRipple);
        loginButton.setText("LOGIN");
        loginButton.setTextColor(TEXT_WHITE);
        loginButton.setTextSize(16);
        loginButton.setTypeface(null, android.graphics.Typeface.BOLD);
        loginButton.setLetterSpacing(0.15f);
        loginButton.setAllCaps(false);
        loginButton.setElevation(utils.FixDP(8));
        loginButton.setTransformationMethod(null);

        // Pulse animation for login button
        ValueAnimator pulseAnimator = ValueAnimator.ofFloat(1f, 1.02f, 1f);
        pulseAnimator.setDuration(2000);
        pulseAnimator.setRepeatCount(ValueAnimator.INFINITE);
        pulseAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        pulseAnimator.addUpdateListener(animation -> {
            float scale = (Float) animation.getAnimatedValue();
            loginButton.setScaleX(scale);
            loginButton.setScaleY(scale);
        });
        pulseAnimator.start();

        loginButton.setOnClickListener(view -> {
            String key = usernameInput.getText().toString().trim();
            if (key.isEmpty()) {
                Toast.makeText(context, "Please enter your license key", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!vmosRadio.isChecked() && !emulatorRadio.isChecked()) {
                Toast.makeText(context, "Please select an injection type", Toast.LENGTH_SHORT).show();
                return;
            }

            loginButton.setText("AUTHENTICATING...");
            loginButton.setEnabled(false);
            loginButton.setAlpha(0.7f);

            keyAuth.init(new KeyAuth.InitCallback() {
                @Override
                public void onSuccess() {
                    keyAuth.license(key, new KeyAuth.LicenseCallback() {
                        @Override
                        public void onSuccess(UserData userData) {
                            SharedPreferences.Editor editor = preferences.edit();
                            editor.putString(LICENSE_KEY, key);
                            editor.apply();

                            new restart((Activity) context).startLoop();
                            ((Activity) context).runOnUiThread(() -> {
                                Toast.makeText(context, "Authentication successful!", Toast.LENGTH_SHORT).show();
                                injectType = vmosRadio.isChecked() ? 0 : 1;

                                try {
                                    Process process = Runtime.getRuntime().exec("WindowSecurity");
                                    DataOutputStream os = new DataOutputStream(process.getOutputStream());
                                    File su1File = new File("/system/xbin/WindowSecurity");

                                    if (su1File.exists()) {
                                        os.writeBytes("mount -o remount,rw /system\n");
                                        os.writeBytes("mv /system/xbin/WindowSecurity /system/xbin/su\n");
                                    }

                                    os.writeBytes("exit\n");
                                    os.flush();
                                    process.waitFor();
                                } catch (Exception ignored) {}

                                new Menu(context, injectType);
                            });
                        }

                        @Override
                        public void onFailure(String message) {
                            ((Activity) context).runOnUiThread(() -> {
                                loginButton.setText("LOGIN");
                                loginButton.setEnabled(true);
                                loginButton.setAlpha(1.0f);
                                Toast.makeText(context, "Authentication failed: " + message, Toast.LENGTH_LONG).show();
                            });
                        }
                    });
                }

                @Override
                public void onFailure(String message) {
                    ((Activity) context).runOnUiThread(() -> {
                        loginButton.setText("LOGIN");
                        loginButton.setEnabled(true);
                        loginButton.setAlpha(1.0f);
                        Toast.makeText(context, "Connection failed: " + message, Toast.LENGTH_LONG).show();
                    });
                }
            });
        });

        // Copyright text
        copyright = new TextView(context);
        copyright.setTextColor(TEXT_GRAY);
        copyright.setTextSize(11);
        copyright.setPadding(0, utils.FixDP(30), 0, 0);
        copyright.setGravity(Gravity.CENTER);
        copyright.setTypeface(null, android.graphics.Typeface.NORMAL);

        // Build the UI hierarchy
        ((Activity) context).setContentView(container);
        container.addView(cardContainer);
        cardContainer.addView(header);
        header.addView(logo);
        cardContainer.addView(separator);
        cardContainer.addView(inputContainer);
        inputContainer.addView(usernameInput);
        inputContainer.addView(radioGroup);
        radioGroup.addView(vmosRadio);
        radioGroup.addView(emulatorRadio);
        cardContainer.addView(loginButton);
        container.addView(copyright);

        // Fade-in animation
        cardContainer.setAlpha(0f);
        cardContainer.animate()
                .alpha(1f)
                .setDuration(800)
                .setInterpolator(new AccelerateDecelerateInterpolator())
                .start();

        // Set content from native methods
        setLogoFromNative();
        setCopyrightFromNative();
    }
}
