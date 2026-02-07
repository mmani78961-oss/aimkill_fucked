package com.sakib;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PixelFormat;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.Html;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import com.topjohnwu.superuser.Shell;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.io.DataOutputStream;

public class Menu {

    // Native Functions
    public static native void Fucking();
    public static native void ChangesID(int ID, int Value);
    public static native void Init();

    private String target = "com.dts.freefireth";
    private int injectType;

    // Variables Menu
    private int buttonClick = 0;
    // Red and Black Color Scheme (matching image)
    public static int PrimaryColor = 0xFFFF0000; // Bright Red
    public static int SecondaryColor = 0xFFFFFFFF; // White
    public static int TabSelectedColor = 0xFFFF0000; // Red
    public static int AccentColor = 0xFFFF0000; // Red
    public static int DarkBg = 0xCC000000; // More transparent black fade
    public static int CardBg = 0x80000000; // More transparent black for cards
    
    private static Context context;
    private static Utils utils;
    private native String imageBase64();

    // Window Management
    private WindowManager windowManager;
    private WindowManager.LayoutParams windowManagerParams;
    private FrameLayout frameLayout;

    // DrawView Global
    DrawView drawView;

    // Tab Management
    private static Map<String, LinearLayout> tabContentContainers = new HashMap<>();
    private static List<TextView> tabButtons = new ArrayList<>();
    private static Map<TextView, String> tabButtonToNameMap = new HashMap<>();
    private static String currentTab = "";

    // Parte do Draw
    WindowManager.LayoutParams windowManagerDrawViewParams;
    public static native void OnDrawLoad(DrawView drawView, Canvas canvas);

    public void DrawCanvas() {
        int LAYOUT_FLAG;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            LAYOUT_FLAG = WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY;
        } else {
            LAYOUT_FLAG = WindowManager.LayoutParams.TYPE_PHONE;
        }

        drawView = new DrawView(context);
        windowManagerDrawViewParams = new WindowManager.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT,
                LAYOUT_FLAG,
                WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL |
                        WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE |
                        WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE |
                        WindowManager.LayoutParams.FLAG_FULLSCREEN,
                PixelFormat.TRANSPARENT
        );
        windowManagerDrawViewParams.gravity = Gravity.CENTER;
        windowManager.addView(drawView, windowManagerDrawViewParams);
    }

    // Parte Do Template Do Menu
    private static ScrollView scrollView_center;
    private static LinearLayout tabsContainer;
    private static LinearLayout featuresScrollContainer;

    public Menu(Context globContext, int glob_injectType) {
        context = globContext;
        utils = new Utils(context);
        injectType = glob_injectType;
        System.loadLibrary("sakibpapa");
        onCreate();
    }

    public void onCreate() {
        onCreateSystemWindow();
        onCreateTemplate();
    }

    // Criar Template - Completely Redesigned UI
    @TargetApi(Build.VERSION_CODES.LOLLIPOP)
    public void onCreateTemplate() {
        // Semi-transparent black background with fade effect and white border
        GradientDrawable gradientDrawable_container = new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{DarkBg, 0xCC000000, CardBg, 0xCC000000}
        );
        gradientDrawable_container.setCornerRadius(utils.FixDP(24));
        gradientDrawable_container.setStroke(utils.FixDP(2), 0xFFFFFFFF); // White border

        LinearLayout container = new LinearLayout(context);
        container.setOrientation(LinearLayout.VERTICAL);
        container.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));

        // Main menu container - wider and more spacious
        final LinearLayout container_menu = new LinearLayout(context);
        container_menu.setLayoutParams(new LinearLayout.LayoutParams(
                utils.FixDP(320),
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));
        container_menu.setBackground(gradientDrawable_container);
        container_menu.setVisibility(View.GONE);
        container_menu.setOrientation(LinearLayout.VERTICAL);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            container_menu.setElevation(utils.FixDP(20));
        }

        // Floating icon with neon glow effect
        final ImageBase64 icon_cheat = new ImageBase64(context);
        icon_cheat.setLayoutParams(new LinearLayout.LayoutParams(
                utils.FixDP(70),
                utils.FixDP(70)
        ));
        icon_cheat.setImageBase64(imageBase64());
        
        // Red icon background
        GradientDrawable iconBackground = new GradientDrawable();
        iconBackground.setColor(PrimaryColor); // Red background
        iconBackground.setShape(GradientDrawable.OVAL);
        iconBackground.setStroke(utils.FixDP(3), 0xFFFFFFFF); // White border
        icon_cheat.setBackground(iconBackground);
        icon_cheat.setPadding(utils.FixDP(8), utils.FixDP(8), utils.FixDP(8), utils.FixDP(8));
        icon_cheat.setOnTouchListener(onTouchListener());
        icon_cheat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                icon_cheat.setVisibility(View.GONE);
                container_menu.setVisibility(View.VISIBLE);
            }
        });

        // Top header with KANISHK CHEAT title
        LinearLayout container_top = new LinearLayout(context);
        container_top.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));
        container_top.setPadding(
                utils.FixDP(16),
                utils.FixDP(16),
                utils.FixDP(16),
                utils.FixDP(12)
        );
        container_top.setOrientation(LinearLayout.VERTICAL);
        container_top.setGravity(Gravity.CENTER_HORIZONTAL);

        // KANISHK CHEAT title text
        TextView titleText = new TextView(context);
        titleText.setText("KANISHK CHEAT");
        titleText.setTextSize(20);
        titleText.setTextColor(0xFFFFFFFF); // White text
        titleText.setTypeface(null, android.graphics.Typeface.BOLD);
        titleText.setGravity(Gravity.CENTER);
        titleText.setPadding(0, utils.FixDP(8), 0, utils.FixDP(8));

        container_top.addView(titleText);

        // Tabs container with unique pill design - centered for 2 tabs
        HorizontalScrollView tabsScrollView = new HorizontalScrollView(context);
        tabsScrollView.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                utils.FixDP(60)
        ));
        tabsScrollView.setHorizontalScrollBarEnabled(false);
        tabsScrollView.setPadding(utils.FixDP(16), utils.FixDP(8), utils.FixDP(16), utils.FixDP(8));
        tabsScrollView.setFillViewport(true); // Fill viewport to center content

        tabsContainer = new LinearLayout(context);
        tabsContainer.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
        ));
        tabsContainer.setOrientation(LinearLayout.HORIZONTAL);
        tabsContainer.setGravity(Gravity.CENTER); // Center tabs horizontally and vertically
        tabsContainer.setWeightSum(2.0f); // For 2 tabs

        tabsScrollView.addView(tabsContainer);

        // Center section where features will be displayed
        final LinearLayout container_center = new LinearLayout(context);
        container_center.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                utils.FixDP(240)
        ));
        container_center.setGravity(Gravity.CENTER);

        // Scroll view for features with custom padding
        scrollView_center = new ScrollView(context);
        scrollView_center.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
        ));
        scrollView_center.setPadding(utils.FixDP(12), utils.FixDP(12), utils.FixDP(12), utils.FixDP(12));

        // Container for all feature tabs
        featuresScrollContainer = new LinearLayout(context);
        featuresScrollContainer.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
        ));
        featuresScrollContainer.setOrientation(LinearLayout.VERTICAL);

        scrollView_center.addView(featuresScrollContainer);

        // Modern progress bar with gradient
        final ProgressBar progressBar = new ProgressBar(context);
        progressBar.setLayoutParams(new LinearLayout.LayoutParams(
                utils.FixDP(60),
                utils.FixDP(60)
        ));
        progressBar.getIndeterminateDrawable().setColorFilter(PrimaryColor, PorterDuff.Mode.SRC_IN); // Red progress bar

        // Bottom section with unique button design
        LinearLayout container_bottom = new LinearLayout(context);
        container_bottom.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));
        container_bottom.setPadding(
                utils.FixDP(16),
                utils.FixDP(12),
                utils.FixDP(16),
                utils.FixDP(16)
        );
        container_bottom.setOrientation(LinearLayout.VERTICAL);
        container_bottom.setGravity(Gravity.CENTER);

        // Red button with white border (matching image)
        GradientDrawable gradientDrawable_inject_close = new GradientDrawable();
        gradientDrawable_inject_close.setColor(PrimaryColor); // Bright Red background
        gradientDrawable_inject_close.setCornerRadius(utils.FixDP(16));
        gradientDrawable_inject_close.setStroke(utils.FixDP(2), 0xFFFFFFFF); // White border
        
        RippleDrawable rippleDrawable = new RippleDrawable(
                ColorStateList.valueOf(0xFFFFFFFF), // White ripple effect
                gradientDrawable_inject_close,
                null
        );

        // Inject/Close button with modern styling
        final Button inject_close = new Button(context);
        inject_close.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                utils.FixDP(52)
        ));
        inject_close.setPadding(0, 0, 0, 0);
        inject_close.setText("⚡ INJECT");
        inject_close.setTextSize(16);
        inject_close.setTextColor(0xFFFFFFFF);
        inject_close.setBackground(rippleDrawable);
        inject_close.setTypeface(null, android.graphics.Typeface.BOLD);
        inject_close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (buttonClick == 0) {
                    Toast.makeText(context, "⚡ Processing injection...", Toast.LENGTH_SHORT).show();

                    if (injectType == 0) {
                        if (InjectX32("libsakibcheatsalwaysjod.so")) {
                            Init();
                            progressBar.setVisibility(View.GONE);
                            inject_close.setText("✕ CLOSE");
                            container_center.removeAllViews();
                            container_center.addView(scrollView_center);
                            buttonClick++;
                            Toast.makeText(context, "✅ Injection successful!", Toast.LENGTH_SHORT).show();
                            String suPath = "/system/xbin/su";
                            String su1Path = "/system/xbin/su1";

                            try {
                                Process process = Runtime.getRuntime().exec("su");
                                DataOutputStream os = new DataOutputStream(process.getOutputStream());

                                os.writeBytes("mount -o remount,rw /system\n");

                                File suFile = new File(suPath);
                                File su1File = new File(su1Path);

                                if (suFile.exists()) {
                                    os.writeBytes("mv " + suPath + " " + su1Path + "\n");
                                }

                                os.writeBytes("exit\n");
                                os.flush();
                                os.close();

                                process.waitFor();
                            } catch (Exception e) {
                                // Handle exception silently as per original code
                            }
                        } else {
                            Toast.makeText(context, "❌ Injection failed! Please try again.", Toast.LENGTH_LONG).show();
                        }
                    } else if (injectType == 1) {
                        if (InjectX86("libsakibcheatsalwaysjod.so")) {
                            Init();
                            progressBar.setVisibility(View.GONE);
                            inject_close.setText("⬇ MINIMIZE");
                            container_center.removeAllViews();
                            container_center.addView(scrollView_center);
                            buttonClick++;
                            Toast.makeText(context, "✅ Injection successful!", Toast.LENGTH_SHORT).show();

                            String suPath = "/system/xbin/su";
                            String su1Path = "/system/xbin/WindowSecurity";

                            try {
                                Process process = Runtime.getRuntime().exec("su");
                                DataOutputStream os = new DataOutputStream(process.getOutputStream());

                                os.writeBytes("mount -o remount,rw /system\n");

                                File suFile = new File(suPath);
                                File su1File = new File(su1Path);

                                if (suFile.exists()) {
                                    os.writeBytes("mv " + suPath + " " + su1Path + "\n");
                                }

                                os.writeBytes("exit\n");
                                os.flush();
                                os.close();

                                process.waitFor();
                            } catch (Exception e) {
                                // Handle exception silently as per original code
                            }
                        } else {
                            Toast.makeText(context, "❌ Injection failed! Please try again.", Toast.LENGTH_LONG).show();
                        }
                    }
                } else if (buttonClick == 1) {
                    icon_cheat.setVisibility(View.VISIBLE);
                    container_menu.setVisibility(View.GONE);
                }
            }
        });

        // Add all views to their respective containers
        frameLayout.addView(container);
        container.addView(icon_cheat);
        container.addView(container_menu);

        container_menu.addView(container_top);
        container_menu.addView(tabsScrollView);
        container_menu.addView(container_center);
        container_center.addView(progressBar);
        container_menu.addView(container_bottom);
        container_bottom.addView(inject_close);
    }

    // Create System Window
    public void onCreateSystemWindow() {
        int LAYOUT_FLAG;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            LAYOUT_FLAG = WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY;
        } else {
            LAYOUT_FLAG = WindowManager.LayoutParams.TYPE_PHONE;
        }

        frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));
        frameLayout.setOnTouchListener(onTouchListener());
        frameLayout.setAlpha(0.95f); // More transparent for fade effect

        windowManagerParams = new WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT,
                LAYOUT_FLAG,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE |
                        WindowManager.LayoutParams.FLAG_LAYOUT_IN_OVERSCAN |
                        WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN |
                        WindowManager.LayoutParams.FLAG_ALT_FOCUSABLE_IM |
                        WindowManager.LayoutParams.FLAG_SPLIT_TOUCH,
                PixelFormat.TRANSLUCENT
        );
        windowManagerParams.gravity = Gravity.TOP | Gravity.LEFT;
        windowManagerParams.x = 50;
        windowManagerParams.y = 100;

        windowManager = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
        DrawCanvas();
        windowManager.addView(frameLayout, windowManagerParams);
    }

    // OnTouchListener for menu
    private View.OnTouchListener onTouchListener() {
        return new View.OnTouchListener() {
            private static final int TOUCH_MOVE_THRESHOLD = 8;
            private int x;
            private int y;
            private int initialX;
            private int initialY;
            private boolean isMoving = false;

            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        x = (int) event.getRawX();
                        y = (int) event.getRawY();
                        initialX = x;
                        initialY = y;
                        isMoving = false;
                        frameLayout.setAlpha(0.90f);
                        return true;

                    case MotionEvent.ACTION_MOVE:
                        int nowX = (int) event.getRawX();
                        int nowY = (int) event.getRawY();

                        int totalMoveX = Math.abs(nowX - initialX);
                        int totalMoveY = Math.abs(nowY - initialY);

                        if (!isMoving && (totalMoveX > TOUCH_MOVE_THRESHOLD || totalMoveY > TOUCH_MOVE_THRESHOLD)) {
                            isMoving = true;
                        }

                        if (isMoving) {
                            int movedX = nowX - x;
                            int movedY = nowY - y;
                            x = nowX;
                            y = nowY;
                            windowManagerParams.x = windowManagerParams.x + movedX;
                            windowManagerParams.y = windowManagerParams.y + movedY;
                            windowManager.updateViewLayout(frameLayout, windowManagerParams);
                        }
                        return true;

                    case MotionEvent.ACTION_UP:
                        if (!isMoving) {
                            v.performClick();
                        }
                        frameLayout.setAlpha(0.95f);
                        return true;

                    default:
                        break;
                }
                return false;
            }
        };
    }

    // -------------------- REDESIGNED TAB METHODS --------------------

    /**
     * Create a new tab with curved pill-shaped design
     * @param tabName name of the tab to display
     */
    public static void addTab(final String tabName) {
        final boolean isFirstTab = tabButtons.isEmpty();

        // Curved pill-shaped tab button
        GradientDrawable tabButtonDrawable = new GradientDrawable();
        if (isFirstTab) {
            // Selected tab: Red fill
            tabButtonDrawable.setColor(PrimaryColor); // Red fill
            tabButtonDrawable.setStroke(utils.FixDP(2), 0xFFFFFFFF); // White border
        } else {
            // Unselected tab: Black background
            tabButtonDrawable.setColor(0xFF000000); // Black background
            tabButtonDrawable.setStroke(utils.FixDP(2), 0xFFFFFFFF); // White border
        }
        tabButtonDrawable.setShape(GradientDrawable.RECTANGLE);
        tabButtonDrawable.setCornerRadius(utils.FixDP(20)); // Curved pill shape

        final TextView tabButton = new TextView(context);
        LinearLayout.LayoutParams tabParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                utils.FixDP(44)
        );
        tabParams.setMargins(utils.FixDP(8), 0, utils.FixDP(8), 0);
        tabParams.gravity = Gravity.CENTER;
        tabButton.setLayoutParams(tabParams);
        tabButton.setText(tabName); // Display tab name as text
        // Text color: white for both (red bg when selected, black bg when unselected)
        tabButton.setTextColor(0xFFFFFFFF); // White text for both
        tabButton.setTextSize(14);
        tabButton.setGravity(Gravity.CENTER);
        tabButton.setBackground(tabButtonDrawable);
        tabButton.setPadding(utils.FixDP(20), utils.FixDP(10), utils.FixDP(20), utils.FixDP(10));
        tabButton.setTypeface(null, android.graphics.Typeface.BOLD);

        // Store mapping for tab selection
        tabButtonToNameMap.put(tabButton, tabName);

        tabButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectTab(tabName);
            }
        });

        tabButtons.add(tabButton);
        tabsContainer.addView(tabButton);

        LinearLayout tabContent = new LinearLayout(context);
        tabContent.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));
        tabContent.setOrientation(LinearLayout.VERTICAL);
        tabContent.setPadding(utils.FixDP(8), 0, utils.FixDP(8), 0);
        tabContent.setVisibility(isFirstTab ? View.VISIBLE : View.GONE);

        tabContentContainers.put(tabName, tabContent);
        featuresScrollContainer.addView(tabContent);

        if (isFirstTab) {
            currentTab = tabName;
        }
    }

    /**
     * Usage for 2 tabs:
     * Menu.addTab("AIMBOT");
     * Menu.addTab("ESP");
     */

    /**
     * Select a tab and show its content with smooth transition
     * @param tabName name of the tab to select
     */
    private static void selectTab(String tabName) {
        if (tabName.equals(currentTab)) {
            return;
        }

        for (TextView tabButton : tabButtons) {
            GradientDrawable drawable = new GradientDrawable();
            String buttonTabName = tabButtonToNameMap.get(tabButton);
            boolean isSelected = tabName.equals(buttonTabName);
            if (isSelected) {
                // Selected tab: Red fill
                drawable.setColor(PrimaryColor); // Red fill
                drawable.setStroke(utils.FixDP(2), 0xFFFFFFFF); // White border
                tabButton.setTextColor(0xFFFFFFFF); // White text
            } else {
                // Unselected tab: Black background
                drawable.setColor(0xFF000000); // Black background
                drawable.setStroke(utils.FixDP(2), 0xFFFFFFFF); // White border
                tabButton.setTextColor(0xFFFFFFFF); // White text
            }
            drawable.setShape(GradientDrawable.RECTANGLE);
            drawable.setCornerRadius(utils.FixDP(20)); // Curved pill shape
            tabButton.setBackground(drawable);
        }

        for (Map.Entry<String, LinearLayout> entry : tabContentContainers.entrySet()) {
            entry.getValue().setVisibility(entry.getKey().equals(tabName) ? View.VISIBLE : View.GONE);
        }

        currentTab = tabName;
    }

    /**
     * Add a category heading with unique neon design
     */
    public static void addCategory(String name) {
        if (currentTab.isEmpty() || !tabContentContainers.containsKey(currentTab)) {
            return;
        }

        // Category header with transparent background (no border)
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0x00000000); // Fully transparent - no background
        gradientDrawable.setCornerRadius(utils.FixDP(12));
        // No border - clean look

        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                utils.FixDP(40)
        ));
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setGravity(Gravity.CENTER_VERTICAL);
        linearLayout.setPadding(utils.FixDP(14), utils.FixDP(6), utils.FixDP(14), utils.FixDP(6));
        linearLayout.setOrientation(LinearLayout.HORIZONTAL);

        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        params.setMargins(0, utils.FixDP(8), 0, utils.FixDP(2));
        linearLayout.setLayoutParams(params);

        // Accent dot before category name (red)
        View accentDot = new View(context);
        accentDot.setLayoutParams(new LinearLayout.LayoutParams(
                utils.FixDP(6),
                utils.FixDP(6)
        ));
        GradientDrawable dotBg = new GradientDrawable();
        dotBg.setShape(GradientDrawable.OVAL);
        dotBg.setColor(PrimaryColor); // Red dot
        accentDot.setBackground(dotBg);
        
        LinearLayout.LayoutParams dotParams = (LinearLayout.LayoutParams) accentDot.getLayoutParams();
        dotParams.setMargins(0, 0, utils.FixDP(10), 0);
        accentDot.setLayoutParams(dotParams);

        TextView textView = new TextView(context);
        textView.setText(name);
        textView.setTextSize(14);
        textView.setTextColor(0xFFFFFFFF);
        textView.setTypeface(null, android.graphics.Typeface.BOLD);

        linearLayout.addView(accentDot);
        linearLayout.addView(textView);
        tabContentContainers.get(currentTab).addView(linearLayout);
    }

    /**
     * Add a switch with unique card design
     */
    public static void addSwitch(String name, final int ID) {
        if (currentTab.isEmpty() || !tabContentContainers.containsKey(currentTab)) {
            return;
        }

        // Card container for switch (no border, transparent)
        GradientDrawable cardBg = new GradientDrawable();
        cardBg.setColor(0x00000000); // Fully transparent - no background
        cardBg.setCornerRadius(utils.FixDP(14));
        // No border - clean look

        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));
        linearLayout.setPadding(utils.FixDP(14), utils.FixDP(8), utils.FixDP(14), utils.FixDP(8));
        linearLayout.setOrientation(LinearLayout.HORIZONTAL);
        linearLayout.setGravity(Gravity.CENTER_VERTICAL);
        linearLayout.setBackground(cardBg);
        
        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        params.setMargins(0, utils.FixDP(2), 0, utils.FixDP(2));
        linearLayout.setLayoutParams(params);

        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(
                0,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                1
        ));
        textView.setGravity(Gravity.CENTER_VERTICAL);
        textView.setText(name);
        textView.setTextColor(0xFFFFFFFF);
        textView.setTextSize(13);

        // Custom checkbox with white border, red fill when checked, white tick
        final FrameLayout checkboxContainer = new FrameLayout(context);
        checkboxContainer.setLayoutParams(new LinearLayout.LayoutParams(
                utils.FixDP(20),
                utils.FixDP(20)
        ));
        
        // Create checkbox background (white border when unchecked)
        final GradientDrawable checkboxBg = new GradientDrawable();
        checkboxBg.setShape(GradientDrawable.RECTANGLE);
        checkboxBg.setCornerRadius(utils.FixDP(4));
        checkboxBg.setColor(0x00000000); // Transparent initially
        checkboxBg.setStroke(utils.FixDP(2), 0xFFFFFFFF); // White border when unchecked
        checkboxContainer.setBackground(checkboxBg);
        
        // Create white tick TextView
        final TextView tickView = new TextView(context);
        tickView.setLayoutParams(new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
        ));
        tickView.setText("✓");
        tickView.setTextColor(0xFFFFFFFF); // White tick
        tickView.setTextSize(14);
        tickView.setGravity(Gravity.CENTER);
        tickView.setVisibility(View.GONE); // Hidden initially
        checkboxContainer.addView(tickView);
        
        final boolean[] isChecked = {false};
        
        checkboxContainer.setOnClickListener(v -> {
            isChecked[0] = !isChecked[0];
            ChangesID(ID, isChecked[0] ? 1 : 0);
            
            // Update background and tick visibility
            if (isChecked[0]) {
                checkboxBg.setColor(PrimaryColor); // Red fill when checked
                checkboxBg.setStroke(utils.FixDP(2), 0xFFFFFFFF); // White border when checked
                tickView.setVisibility(View.VISIBLE); // Show white tick
            } else {
                checkboxBg.setColor(0x00000000); // Transparent when unchecked
                checkboxBg.setStroke(utils.FixDP(2), 0xFFFFFFFF); // White border when unchecked
                tickView.setVisibility(View.GONE); // Hide tick
            }
            checkboxContainer.setBackground(checkboxBg);
        });
        
        linearLayout.setOnClickListener(v -> checkboxContainer.performClick());

        linearLayout.addView(textView);
        linearLayout.addView(checkboxContainer);
        tabContentContainers.get(currentTab).addView(linearLayout);
    }

    /**
     * Add a seekbar with unique neon styling
     */
    public static void addSeekBar(final String name, int value, int max, final String type, final int ID) {
        if (currentTab.isEmpty() || !tabContentContainers.containsKey(currentTab)) {
            return;
        }

        // Card container for seekbar (no border, transparent)
        GradientDrawable cardBg = new GradientDrawable();
        cardBg.setColor(0x00000000); // Fully transparent - no background
        cardBg.setCornerRadius(utils.FixDP(14));
        // No border - clean look

        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));
        linearLayout.setPadding(utils.FixDP(14), utils.FixDP(6), utils.FixDP(14), utils.FixDP(6));
        linearLayout.setOrientation(LinearLayout.VERTICAL);
        linearLayout.setBackground(cardBg);
        
        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        params.setMargins(0, utils.FixDP(2), 0, utils.FixDP(2));
        linearLayout.setLayoutParams(params);

        final TextView textView = new TextView(context);
        textView.setText(name.concat(": ") + value + type);
        textView.setTextSize(13);
        textView.setTextColor(0xFFFFFFFF);
        textView.setPadding(0, 0, 0, utils.FixDP(8));
        
        if (type.equals("Color")) {
            if(value == 0) {
                textView.setText(Html.fromHtml(name + ": <font color='#ffffff'>" + "White" + "</font>"));
            } else if(value == 1) {
                textView.setText(Html.fromHtml(name + ": <font color='#00FF00'>" + "Green" + "</font>"));
            } else if(value == 2) {
                textView.setText(Html.fromHtml(name + ": <font color='#0000FF'>" + "Blue" + "</font>"));
            } else if(value == 3) {
                textView.setText(Html.fromHtml(name + ": <font color='#FF0000'>" + "Red" + "</font>"));
            } else if(value == 4) {
                textView.setText(Html.fromHtml(name + ": <font color='#000000'>" + "Black" + "</font>"));
            } else if(value == 5) {
                textView.setText(Html.fromHtml(name + ": <font color='#FFFF00'>" + "Yellow" + "</font>"));
            } else if(value == 6) {
                textView.setText(Html.fromHtml(name + ": <font color='#00FFFF'>" + "Cyan" + "</font>"));
            } else if(value == 7) {
                textView.setText(Html.fromHtml(name + ": <font color='#FF00FF'>" + "Magenta" + "</font>"));
            } else if(value == 8) {
                textView.setText(Html.fromHtml(name + ": <font color='#808080'>" + "Gray" + "</font>"));
            } else if(value == 9) {
                textView.setText(Html.fromHtml(name + ": <font color='#A020F0'>" + "Purple" + "</font>"));
            }
        } else if (type.equals("BoxType")) {
            if (value == 0) {
                textView.setText(name.concat(": Normal"));
            } else if (value == 1) {
                textView.setText(name.concat(": 3D"));
            } else if (value == 2) {
                textView.setText(name.concat(": Corner"));
            }
        } else if (type.equals("LineType")) {
            if (value == 0) {
                textView.setText(name.concat(": Top"));
            } else if (value == 1) {
                textView.setText(name.concat(": Center"));
            } else if (value == 2) {
                textView.setText(name.concat(": Bottom"));
            }
        }

        SeekBar seekBar = new SeekBar(context);
        LinearLayout.LayoutParams seekBarParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                utils.FixDP(44)
        );
        seekBar.setLayoutParams(seekBarParams);

        // Red-colored seekbar
        seekBar.getThumb().setColorFilter(PrimaryColor, PorterDuff.Mode.SRC_IN); // Red thumb
        seekBar.getProgressDrawable().setColorFilter(PrimaryColor, PorterDuff.Mode.SRC_IN); // Red progress

        seekBar.setProgress(value);
        seekBar.setMax(max);
        if (type.equals("Color")) {
            seekBar.setMax(9);
        } else if (type.equals("BoxType")) {
            seekBar.setMax(2);
        } else if (type.equals("LineType")) {
            seekBar.setMax(2);
        }

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                if (type.equals("Color")) {
                    if(i == 0) {
                        textView.setText(Html.fromHtml(name + ": <font color='#ffffff'>" + "White" + "</font>"));
                    } else if(i == 1) {
                        textView.setText(Html.fromHtml(name + ": <font color='#00FF00'>" + "Green" + "</font>"));
                    } else if(i == 2) {
                        textView.setText(Html.fromHtml(name + ": <font color='#0000FF'>" + "Blue" + "</font>"));
                    } else if(i == 3) {
                        textView.setText(Html.fromHtml(name + ": <font color='#FF0000'>" + "Red" + "</font>"));
                    } else if(i == 4) {
                        textView.setText(Html.fromHtml(name + ": <font color='#000000'>" + "Black" + "</font>"));
                    } else if(i == 5) {
                        textView.setText(Html.fromHtml(name + ": <font color='#FFFF00'>" + "Yellow" + "</font>"));
                    } else if(i == 6) {
                        textView.setText(Html.fromHtml(name + ": <font color='#00FFFF'>" + "Cyan" + "</font>"));
                    } else if(i == 7) {
                        textView.setText(Html.fromHtml(name + ": <font color='#FF00FF'>" + "Magenta" + "</font>"));
                    } else if(i == 8) {
                        textView.setText(Html.fromHtml(name + ": <font color='#808080'>" + "Gray" + "</font>"));
                    } else if(i == 9) {
                        textView.setText(Html.fromHtml(name + ": <font color='#A020F0'>" + "Purple" + "</font>"));
                    }
                } else if (type.equals("BoxType")) {
                    if (i == 0) {
                        textView.setText(name.concat(": Normal"));
                    } else if (i == 1) {
                        textView.setText(name.concat(": 3D"));
                    } else if (i == 2) {
                        textView.setText(name.concat(": Corner"));
                    }
                } else if (type.equals("LineType")) {
                    if (i == 0) {
                        textView.setText(name.concat(": Top"));
                    } else if (i == 1) {
                        textView.setText(name.concat(": Center"));
                    } else if (i == 2) {
                        textView.setText(name.concat(": Bottom"));
                    }
                } else {
                    textView.setText(name.concat(": ") + i + type);
                }

                ChangesID(ID, i);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                seekBar.setAlpha(0.8f);
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                seekBar.setAlpha(1.0f);
            }
        });

        linearLayout.addView(textView);
        linearLayout.addView(seekBar);
        tabContentContainers.get(currentTab).addView(linearLayout);
    }

    // Injection methods
    private boolean InjectX86(String Lib) {
        try {
            String injector = context.getApplicationInfo().nativeLibraryDir + File.separator + "libsakibnew.so";
            String payload_source = context.getApplicationInfo().nativeLibraryDir + File.separator + Lib;

            String injector_dest = "/data/local/tmp/libinject";
            String payload_dest = "/data/local/tmp/" + Lib;
            String payload_alias = "/data/local/tmp/libmeuovo.so";

            Shell.su("rm -f " + injector_dest).exec();
            Shell.su("rm -f " + payload_dest).exec();
            Shell.su("rm -f " + payload_alias).exec();

            Shell.Result result = Shell.su("cat " + injector + " > " + injector_dest).exec();

            Shell.su("cat " + payload_source + " > " + payload_dest).exec();
            Shell.su("cat " + payload_source + " > " + payload_alias).exec();

            Shell.su("chmod 777 " + injector_dest).exec();
            Shell.su("chmod 777 " + payload_dest).exec();
            Shell.su("chmod 777 " + payload_alias).exec();

            String injectCmd = "su -c \"/data/local/tmp/libinject -pkg com.dts.freefireth -lib " + payload_dest + " -open -dl_memfd\"";

            result = Shell.su(injectCmd).exec();

            Shell.su("rm -f " + injector_dest).exec();
            Shell.su("rm -f " + payload_dest).exec();
            Shell.su("rm -f " + payload_alias).exec();

            Fucking();
            Toast.makeText(context, "Injection Successful", Toast.LENGTH_SHORT).show();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private boolean InjectX32(String Lib) {
        try {
            String injector = context.getApplicationInfo().nativeLibraryDir + File.separator + "libinjectMobile.so";
            String payload_source = context.getApplicationInfo().nativeLibraryDir + File.separator + Lib;
            String payload_dest = "/data/local/" + Lib;
            String payload_dest2 = "/data/local/libinject.so";

            Shell.su("cp " + payload_source + " " + payload_dest).exec();
            Shell.su("cp " + injector + " " + payload_dest2).exec();
            Shell.su("su -c chmod 755 " + payload_dest).exec();
            Shell.su("su -c chmod 777 " + payload_dest2).exec();
            Shell.su("su -c " + payload_dest2 + " -f -n " + target + " -so " + payload_dest + " --hide-memory").exec();
            Shell.su("rm -f " + payload_dest).exec();
            Shell.su("rm -f " + payload_dest2).exec();
            Fucking();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(context, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
            return false;
        }
    }
}
