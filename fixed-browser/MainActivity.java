package com.archdroidv1.a0.a0;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.app.DownloadManager;
import android.app.NotificationManager;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SurfaceTexture;
import android.graphics.SweepGradient;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.media.MediaPlayer;
import android.media.MediaScannerConnection;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.LruCache;
import android.util.Property;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.GeolocationPermissions;
import android.webkit.JavascriptInterface;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.MimeTypeMap;
import android.webkit.PermissionRequest;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import android.window.SplashScreen;
import android.window.SplashScreenView;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.content.FileProvider;
import androidx.core.graphics.Insets;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.webkit.ProxyConfig;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import androidx.webkit.internal.AssetHelper;
import com.archdroidv1.a0.a0.MainActivity;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: Archdroid/dex/classes.dex */
public class MainActivity extends AppCompatActivity {
    private static final String CLICK_LOADER_JS;
    private static final int CLICK_LOADER_JS_ID = 14;
    private static final String DOWNLOAD_NAME_JS;
    private static final int DOWNLOAD_NAME_JS_ID = 10;
    private static final String ELASTIC_PULL_JS;
    private static final int ELASTIC_PULL_JS_ID = 8;
    private static final String EMBED_HOST = UrlObfuscator.decode(new int[]{71, 58, 25, 252, 216, 240, 198, 39, 66, 43, 7, 225, 199, 166, 132, 100, 49, 82, 50, 31, 250, 214, 246}, 47);
    private static final String DESKTOP_UA = "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0.0.0 Safari/537.36";
    private static final int ERROR_PAGE_HTML_ID = 0;
    private static final int EXIT_DIALOG_EXIT_BTN_ID = 4;
    private static final int EXIT_DIALOG_MESSAGE_ID = 3;
    private static final int EXIT_DIALOG_STAY_BTN_ID = 5;
    private static final int EXIT_DIALOG_TITLE_ID = 2;
    private static final String EXIT_THEME_JS;
    private static final int EXIT_THEME_JS_ID = 9;
    private static final int FILE_CHOOSER_REQUEST_CODE = 51426;
    private static final int INSTALL_PERMISSION_REQUEST_CODE = 51431;
    private static final int LOCATION_PERMISSION_REQUEST_CODE = 51430;
    private static final String NATIVE_FEEL_JS;
    private static final int NATIVE_FEEL_JS_ID = 7;
    private static final int NOTIFICATION_PERMISSION_REQUEST_CODE = 51429;
    private static final int NO_INTERNET_PAGE_HTML_ID = 1;
    private static final String ORIENTATION_MODE = "landscape";
    private static final String RESOURCE_ERROR_JS;
    private static final int RESOURCE_ERROR_JS_ID = 13;
    private static final String SHOW_OPEN_FILE_PICKER_POLYFILL;
    private static final int SHOW_OPEN_FILE_PICKER_POLYFILL_ID = 12;
    private static final long STALE_RELOAD_THRESHOLD_MS = 300000;
    private static final int STORAGE_PERMISSION_REQUEST_CODE = 51427;
    private static final String VIDEO_LOADER_JS;
    private static final int VIDEO_LOADER_JS_ID = 11;
    private static final int WEB_MEDIA_PERMISSION_REQUEST_CODE = 51428;
    private static final String ZOOM_LOCK_JS;
    private static final int ZOOM_LOCK_JS_ID = 6;
    private View bottomScrim;
    private ConnectivityManager connectivityManager;
    private BroadcastReceiver downloadCompleteReceiver;
    private Runnable downloadProgressRunnable;
    private String errorPageHtmlCache;
    private ValueCallback<Uri[]> filePathCallback;
    private View leftScrim;
    private BouncingDotsView navDotsRef;
    private SkeletonView navSkeletonRef;
    private ConnectivityManager.NetworkCallback networkCallback;
    private String noInternetPageHtmlCache;
    private String[] pendingDownload;
    private GeolocationPermissions.Callback pendingGeoCallback;
    private String pendingGeoOrigin;
    private Uri pendingInstallUri;
    private PermissionRequest pendingWebPermissionRequest;
    private View rightScrim;
    private FrameLayout rootLayout;
    private SwipeRefreshLayout swipeRefresh;
    private View topScrim;
    private Vibrator vibrator;
    private WebView webView;
    private boolean documentStartScriptSupported = false;
    private boolean imeWasVisible = false;
    private int lastImeBottom = 0;
    private final Runnable scrollFocusedFieldRunnable = new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity.1
        @Override // java.lang.Runnable
        public void run() {
            MainActivity.this.scrollFocusedFieldIntoView();
        }
    };
    private Integer themeColorOverride = null;
    private volatile int lastKnownScrollTop = 0;
    private volatile boolean lastTouchInPullZone = true;
    private long pendingDownloadId = -1;
    private int lastNavIndex = -1;
    private Dialog exitDialog = null;
    private boolean exitDialogPending = false;
    private JSONObject cachedDialogTheme = null;
    private View fsView = null;
    private WebChromeClient.CustomViewCallback fsCallback = null;
    private final ConcurrentHashMap<String, String> downloadNames = new ConcurrentHashMap<>();
    private OutputStream blobOut = null;
    private File blobTmp = null;
    private String blobName = null;
    private String blobMime = null;
    private final Handler downloadProgressHandler = new Handler(Looper.getMainLooper());
    private long progressDownloadId = -1;
    private long backgroundedAtMillis = 0;

    /* JADX INFO: Access modifiers changed from: private */
    interface SplashController {
        void hide();

        void hideImmediate();

        void show();
    }

    private static native String nativeDecryptScreen(int i);

    private boolean shouldBeImmersive() {
        return true;
    }

    static {
        System.loadLibrary("screennative");
        RESOURCE_ERROR_JS = nativeDecryptScreen(13);
        ZOOM_LOCK_JS = nativeDecryptScreen(6);
        NATIVE_FEEL_JS = nativeDecryptScreen(7);
        ELASTIC_PULL_JS = nativeDecryptScreen(8);
        EXIT_THEME_JS = nativeDecryptScreen(9);
        DOWNLOAD_NAME_JS = nativeDecryptScreen(10);
        VIDEO_LOADER_JS = nativeDecryptScreen(11);
        CLICK_LOADER_JS = nativeDecryptScreen(14);
        SHOW_OPEN_FILE_PICKER_POLYFILL = nativeDecryptScreen(12);
    }

    private String getErrorPageHtml() {
        if (this.errorPageHtmlCache == null) {
            this.errorPageHtmlCache = nativeDecryptScreen(0);
        }
        return this.errorPageHtmlCache;
    }

    private String getNoInternetPageHtml() {
        if (this.noInternetPageHtmlCache == null) {
            this.noInternetPageHtmlCache = nativeDecryptScreen(1);
        }
        return this.noInternetPageHtmlCache;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
    
        if (r1.hasCapability(12) == false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isOfflineError(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 1
            android.net.ConnectivityManager r1 = r3.connectivityManager     // Catch: java.lang.Exception -> L1e
            if (r1 == 0) goto L1f
            android.net.Network r1 = com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticApiModelOutline0.m(r1)     // Catch: java.lang.Exception -> L1e
            if (r1 != 0) goto Ld
            r1 = 0
            goto L13
        Ld:
            android.net.ConnectivityManager r2 = r3.connectivityManager     // Catch: java.lang.Exception -> L1e
            android.net.NetworkCapabilities r1 = r2.getNetworkCapabilities(r1)     // Catch: java.lang.Exception -> L1e
        L13:
            if (r1 == 0) goto L1d
            r2 = 12
            boolean r1 = r1.hasCapability(r2)     // Catch: java.lang.Exception -> L1e
            if (r1 != 0) goto L1f
        L1d:
            return r0
        L1e:
        L1f:
            r1 = 0
            if (r4 != 0) goto L23
            return r1
        L23:
            java.lang.String r4 = r4.toUpperCase()
            java.lang.String r2 = "INTERNET_DISCONNECTED"
            boolean r2 = r4.contains(r2)
            if (r2 != 0) goto L59
            java.lang.String r2 = "NAME_NOT_RESOLVED"
            boolean r2 = r4.contains(r2)
            if (r2 != 0) goto L59
            java.lang.String r2 = "NETWORK_CHANGED"
            boolean r2 = r4.contains(r2)
            if (r2 != 0) goto L59
            java.lang.String r2 = "CONNECTION_TIMED_OUT"
            boolean r2 = r4.contains(r2)
            if (r2 != 0) goto L59
            java.lang.String r2 = "ADDRESS_UNREACHABLE"
            boolean r2 = r4.contains(r2)
            if (r2 != 0) goto L59
            java.lang.String r2 = "PROXY_CONNECTION_FAILED"
            boolean r4 = r4.contains(r2)
            if (r4 == 0) goto L58
            goto L59
        L58:
            r0 = 0
        L59:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.archdroidv1.a0.a0.MainActivity.isOfflineError(java.lang.String):boolean");
    }

    private String[] errorCopy(String str) {
        int i;
        if (str == null) {
            str = "";
        }
        if (str.startsWith("HTTP ")) {
            try {
                i = Integer.parseInt(str.substring(5).trim());
            } catch (Exception unused) {
                i = 0;
            }
            if (i == 404 || i == 410) {
                return new String[]{"We can't find that", "What you're looking for isn't here. It may have been moved or removed."};
            }
            if (i >= 500 || i == 408 || i == 429) {
                return new String[]{"Something broke", "That one's on us, not you. You can poke it again, but no promises."};
            }
            return new String[]{"Access denied", "You don't have access to this right now."};
        }
        return new String[]{"Something went sideways", "We couldn't load this right now. You can poke it again, but no promises."};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportFrameFailure(WebView webView, String str) {
        try {
            webView.evaluateJavascript("window.__tyFrameFailed&&window.__tyFrameFailed(" + JSONObject.quote(str) + ")", null);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String renderErrorPage(String str, String str2) {
        String string;
        String str3;
        if (isOfflineError(str)) {
            try {
                string = getApplicationInfo().loadLabel(getPackageManager()).toString();
            } catch (Exception unused) {
                string = "this app";
            }
            return getNoInternetPageHtml().replace("__APP_NAME__", TextUtils.htmlEncode(string));
        }
        String strTrim = (str == null || str.trim().isEmpty() || "null".equals(str)) ? "ERR_UNKNOWN" : str.replace("net::", "").trim();
        Log.w("AppError", strTrim + " @ " + str2);
        if (strTrim.startsWith("HTTP ")) {
            str3 = "E" + strTrim.substring(5).trim();
        } else {
            str3 = String.format(Locale.US, "E%04X", Integer.valueOf(strTrim.hashCode() & SupportMenu.USER_MASK));
        }
        String[] strArrErrorCopy = errorCopy(strTrim);
        return getErrorPageHtml().replace("__ERR_CODE__", TextUtils.htmlEncode(str3)).replace("__ERR_TITLE__", TextUtils.htmlEncode(strArrErrorCopy[0])).replace("__ERR_MSG__", TextUtils.htmlEncode(strArrErrorCopy[1])).replace("__ERR_PRIMARY__", "Poke it again").replace("__HOME_URL__", "");
    }

    private String skeletonFor(String str) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(63);
        if (iIndexOf >= 0) {
            str = str.substring(0, iIndexOf);
        }
        int iIndexOf2 = str.indexOf(35);
        if (iIndexOf2 >= 0) {
            str = str.substring(0, iIndexOf2);
        }
        while (str.length() > 8 && str.endsWith("/")) {
            str = str.substring(0, str.length() - 1);
        }
        try {
            return getSharedPreferences("skeleton_v1", 0).getString("p:" + str, null);
        } catch (Exception unused) {
            return null;
        }
    }

    private static class SadMascotView extends View {
        private final Paint fill;
        private final Paint line;

        SadMascotView(Context context) {
            super(context);
            Paint paint = new Paint(1);
            this.fill = paint;
            Paint paint2 = new Paint(1);
            this.line = paint2;
            paint.setStyle(Paint.Style.FILL);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeCap(Paint.Cap.ROUND);
            paint2.setStrokeJoin(Paint.Join.ROUND);
            paint2.setColor(Color.parseColor("#0B1740"));
        }

        private void shape(Canvas canvas, Path path, int i) {
            this.fill.setColor(i);
            canvas.drawPath(path, this.fill);
            canvas.drawPath(path, this.line);
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            float width = getWidth() / 100.0f;
            if (width <= 0.0f) {
                return;
            }
            canvas.save();
            canvas.scale(width, width);
            int color = Color.parseColor("#F4F5FB");
            int color2 = Color.parseColor("#F4A3C0");
            this.line.setStrokeWidth(1.8f);
            Path path = new Path();
            path.moveTo(23.0f, 36.0f);
            path.lineTo(26.0f, 5.0f);
            path.lineTo(47.0f, 20.0f);
            path.close();
            shape(canvas, path, color);
            Path path2 = new Path();
            path2.moveTo(77.0f, 36.0f);
            path2.lineTo(74.0f, 5.0f);
            path2.lineTo(53.0f, 20.0f);
            path2.close();
            shape(canvas, path2, color);
            Path path3 = new Path();
            path3.moveTo(29.0f, 28.0f);
            path3.lineTo(30.0f, 13.0f);
            path3.lineTo(40.0f, 21.0f);
            path3.close();
            this.fill.setColor(color2);
            canvas.drawPath(path3, this.fill);
            Path path4 = new Path();
            path4.moveTo(71.0f, 28.0f);
            path4.lineTo(70.0f, 13.0f);
            path4.lineTo(60.0f, 21.0f);
            path4.close();
            this.fill.setColor(color2);
            canvas.drawPath(path4, this.fill);
            Path path5 = new Path();
            path5.addOval(new RectF(20.0f, 18.0f, 80.0f, 72.0f), Path.Direction.CW);
            shape(canvas, path5, color);
            this.fill.setColor(color2);
            canvas.drawPath(path3, this.fill);
            this.fill.setColor(color2);
            canvas.drawPath(path4, this.fill);
            this.line.setStrokeWidth(1.2f);
            this.line.setColor(Color.parseColor("#AEB8E0"));
            canvas.drawLine(22.0f, 47.0f, 9.0f, 44.0f, this.line);
            canvas.drawLine(22.0f, 52.0f, 9.0f, 53.0f, this.line);
            canvas.drawLine(78.0f, 47.0f, 91.0f, 44.0f, this.line);
            canvas.drawLine(78.0f, 52.0f, 91.0f, 53.0f, this.line);
            this.line.setColor(Color.parseColor("#0B1740"));
            this.fill.setColor(Color.parseColor("#14245C"));
            canvas.drawOval(new RectF(33.8f, 36.8f, 42.2f, 47.2f), this.fill);
            canvas.drawOval(new RectF(57.8f, 36.8f, 66.2f, 47.2f), this.fill);
            this.fill.setColor(-1);
            canvas.drawCircle(36.8f, 40.4f, 1.7f, this.fill);
            canvas.drawCircle(60.8f, 40.4f, 1.7f, this.fill);
            canvas.drawCircle(39.6f, 44.4f, 0.9f, this.fill);
            canvas.drawCircle(63.6f, 44.4f, 0.9f, this.fill);
            this.line.setStrokeWidth(2.2f);
            canvas.drawLine(30.5f, 36.5f, 43.5f, 32.5f, this.line);
            canvas.drawLine(56.5f, 32.5f, 69.5f, 36.5f, this.line);
            this.line.setStrokeWidth(1.4f);
            Path path6 = new Path();
            path6.moveTo(35.5f, 49.0f);
            path6.quadTo(31.5f, 55.0f, 35.5f, 58.0f);
            path6.quadTo(39.5f, 55.0f, 35.5f, 49.0f);
            shape(canvas, path6, Color.parseColor("#8ED8F8"));
            Path path7 = new Path();
            path7.moveTo(47.5f, 48.0f);
            path7.lineTo(52.5f, 48.0f);
            path7.lineTo(50.0f, 51.0f);
            path7.close();
            this.fill.setColor(Color.parseColor("#E8759E"));
            canvas.drawPath(path7, this.fill);
            this.line.setStrokeWidth(1.8f);
            Path path8 = new Path();
            path8.moveTo(50.0f, 51.0f);
            path8.lineTo(50.0f, 53.5f);
            path8.moveTo(43.5f, 59.0f);
            path8.quadTo(47.0f, 53.5f, 50.0f, 53.5f);
            path8.quadTo(53.0f, 53.5f, 56.5f, 59.0f);
            canvas.drawPath(path8, this.line);
            this.line.setStrokeWidth(1.8f);
            int i = 0;
            while (i < 2) {
                float f = i == 0 ? 31.0f : 69.0f;
                Path path9 = new Path();
                path9.addOval(new RectF(f - 8.0f, 57.0f, 8.0f + f, 69.0f), Path.Direction.CW);
                shape(canvas, path9, color);
                this.line.setStrokeWidth(1.2f);
                float f2 = f - 2.6f;
                canvas.drawLine(f2, 60.0f, f2, 63.5f, this.line);
                float f3 = f + 2.6f;
                canvas.drawLine(f3, 60.0f, f3, 63.5f, this.line);
                this.line.setStrokeWidth(1.8f);
                i++;
            }
            canvas.restore();
        }
    }

    private static class SignalOffIcon extends View {
        private final Paint paint;

        SignalOffIcon(Context context) {
            super(context);
            Paint paint = new Paint(1);
            this.paint = paint;
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            float width = getWidth();
            float height = getHeight();
            float f = width / 2.0f;
            float f2 = 0.64f * height;
            float fMax = Math.max(0.09f * width, 3.0f);
            this.paint.setStyle(Paint.Style.FILL);
            this.paint.setColor(Color.parseColor("#F2F2EE"));
            canvas.drawCircle(f, f2, 1.05f * fMax, this.paint);
            this.paint.setStyle(Paint.Style.STROKE);
            this.paint.setStrokeWidth(fMax);
            this.paint.setColor(Color.parseColor("#5eead4"));
            float[] fArr = {0.24f * width, 0.38f * width};
            int[] iArr = {235, 130};
            int i = 0;
            while (i < 2) {
                this.paint.setAlpha(iArr[i]);
                float f3 = fArr[i];
                canvas.drawArc(new RectF(f - f3, f2 - f3, f + f3, f3 + f2), 208.0f, 124.0f, false, this.paint);
                i++;
                fArr = fArr;
            }
            this.paint.setAlpha(255);
            this.paint.setColor(Color.parseColor("#FF6B57"));
            this.paint.setStrokeWidth(fMax * 1.1f);
            float f4 = width * 0.14f;
            canvas.drawLine(f4, f4, width - f4, height - f4, this.paint);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class BouncingDotsView extends View {
        private ValueAnimator anim;
        private final RectF arcBox;
        private final Paint arcPaint;
        private int color;
        private float rotation;
        private final Paint trackPaint;

        BouncingDotsView(Context context, int i) {
            super(context);
            Paint paint = new Paint(1);
            this.trackPaint = paint;
            Paint paint2 = new Paint(1);
            this.arcPaint = paint2;
            this.arcBox = new RectF();
            this.rotation = 0.0f;
            this.color = i;
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeCap(Paint.Cap.ROUND);
            setWillNotDraw(false);
            applyColor();
        }

        void setColor(int i) {
            this.color = i;
            applyColor();
            invalidate();
        }

        private void applyColor() {
            this.trackPaint.setColor(this.color);
            this.trackPaint.setAlpha(40);
            this.arcPaint.setColor(this.color);
            this.arcPaint.setShader(null);
        }

        @Override // android.view.View
        protected void onSizeChanged(int i, int i2, int i3, int i4) {
            super.onSizeChanged(i, i2, i3, i4);
            applyColor();
            this.arcPaint.setShader(new SweepGradient(i / 2.0f, i2 / 2.0f, new int[]{Color.argb(0, Color.red(this.color), Color.green(this.color), Color.blue(this.color)), this.color}, new float[]{0.0f, 0.75f}));
        }

        @Override // android.view.View
        protected void onVisibilityChanged(View view, int i) {
            super.onVisibilityChanged(view, i);
            if (i == 0) {
                startAnim();
            } else {
                stopAnim();
            }
        }

        @Override // android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            stopAnim();
        }

        private void startAnim() {
            if (this.anim != null) {
                return;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
            this.anim = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(900L);
            this.anim.setInterpolator(new LinearInterpolator());
            this.anim.setRepeatCount(-1);
            this.anim.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.archdroidv1.a0.a0.MainActivity$BouncingDotsView$$ExternalSyntheticLambda0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f$0.lambda$startAnim$0(valueAnimator);
                }
            });
            this.anim.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$startAnim$0(ValueAnimator valueAnimator) {
            this.rotation = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            invalidate();
        }

        private void stopAnim() {
            ValueAnimator valueAnimator = this.anim;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.anim = null;
            }
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            float fMin = Math.min(getWidth(), getHeight());
            if (fMin <= 0.0f) {
                return;
            }
            float f = 0.07f * fMin;
            this.trackPaint.setStrokeWidth(f);
            this.arcPaint.setStrokeWidth(f);
            float width = getWidth() / 2.0f;
            float height = getHeight() / 2.0f;
            float f2 = (fMin * 0.72f) / 2.0f;
            this.arcBox.set(width - f2, height - f2, width + f2, f2 + height);
            canvas.drawOval(this.arcBox, this.trackPaint);
            canvas.save();
            canvas.rotate(this.rotation, width, height);
            canvas.drawArc(this.arcBox, 0.0f, 270.0f, false, this.arcPaint);
            canvas.restore();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class SkeletonView extends View {
        private ValueAnimator anim;
        private int baseColor;
        private int blockColor;
        private final RectF box;
        private int glowColor;
        private final int[] locA;
        private final int[] locB;
        private final Paint paint;
        private float[][] rects;
        private LinearGradient shader;
        private float shaderBandW;
        private final Matrix shaderMatrix;
        private float sweep;
        private View target;

        SkeletonView(Context context, int i) {
            super(context);
            this.paint = new Paint(1);
            this.box = new RectF();
            this.shaderMatrix = new Matrix();
            this.shaderBandW = -1.0f;
            this.locA = new int[2];
            this.locB = new int[2];
            this.sweep = 0.0f;
            setWillNotDraw(false);
            setBase(i);
        }

        void setTarget(View view) {
            this.target = view;
        }

        private static int mix(int i, int i2, float f) {
            return Color.rgb(Math.round(Color.red(i) + ((Color.red(i2) - Color.red(i)) * f)), Math.round(Color.green(i) + ((Color.green(i2) - Color.green(i)) * f)), Math.round(Color.blue(i) + ((Color.blue(i2) - Color.blue(i)) * f)));
        }

        void setBase(int i) {
            this.baseColor = i;
            boolean z = ((((float) Color.red(i)) * 0.299f) + (((float) Color.green(i)) * 0.587f)) + (((float) Color.blue(i)) * 0.114f) < 140.0f;
            int iMix = mix(i, z ? -1 : ViewCompat.MEASURED_STATE_MASK, z ? 0.08f : 0.07f);
            this.blockColor = iMix;
            this.glowColor = mix(iMix, -1, z ? 0.07f : 0.55f);
            this.shader = null;
            invalidate();
        }

        boolean setLayoutJson(String str) {
            JSONArray jSONArray;
            float[][] fArr;
            this.rects = null;
            int i = 0;
            if (str == null) {
                return false;
            }
            try {
                JSONArray jSONArray2 = new JSONArray(str);
                int iMin = Math.min(jSONArray2.length(), 80);
                float[][] fArr2 = new float[iMin][];
                int i2 = 0;
                int i3 = 0;
                while (i2 < iMin) {
                    JSONArray jSONArrayOptJSONArray = jSONArray2.optJSONArray(i2);
                    if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() < 5) {
                        jSONArray = jSONArray2;
                        fArr = fArr2;
                    } else {
                        jSONArray = jSONArray2;
                        fArr = fArr2;
                        fArr[i3] = new float[]{(float) jSONArrayOptJSONArray.optDouble(i), (float) jSONArrayOptJSONArray.optDouble(1), (float) jSONArrayOptJSONArray.optDouble(2), (float) jSONArrayOptJSONArray.optDouble(3), (float) jSONArrayOptJSONArray.optDouble(4)};
                        i3++;
                    }
                    i2++;
                    jSONArray2 = jSONArray;
                    fArr2 = fArr;
                    i = 0;
                }
                float[][] fArr3 = fArr2;
                if (i3 < 4) {
                    return false;
                }
                this.rects = (float[][]) Arrays.copyOf(fArr3, i3);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }

        @Override // android.view.View
        protected void onVisibilityChanged(View view, int i) {
            super.onVisibilityChanged(view, i);
            if (i == 0) {
                startAnim();
            } else {
                stopAnim();
            }
        }

        @Override // android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            stopAnim();
        }

        private void startAnim() {
            if (this.anim != null || this.rects == null) {
                return;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.anim = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(1300L);
            this.anim.setInterpolator(new LinearInterpolator());
            this.anim.setRepeatCount(-1);
            this.anim.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.archdroidv1.a0.a0.MainActivity$SkeletonView$$ExternalSyntheticLambda0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f$0.lambda$startAnim$0(valueAnimator);
                }
            });
            this.anim.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$startAnim$0(ValueAnimator valueAnimator) {
            this.sweep = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            invalidate();
        }

        private void stopAnim() {
            ValueAnimator valueAnimator = this.anim;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.anim = null;
            }
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            float height;
            float f;
            float f2;
            char c;
            super.onDraw(canvas);
            float width = getWidth();
            float height2 = getHeight();
            if (width <= 0.0f || height2 <= 0.0f) {
                return;
            }
            canvas.drawColor(this.baseColor);
            if (this.rects == null) {
                return;
            }
            View view = this.target;
            char c2 = 0;
            if (view == null || view.getWidth() <= 0 || this.target.getHeight() <= 0) {
                height = height2;
                f = 0.0f;
                f2 = 0.0f;
            } else {
                this.target.getLocationInWindow(this.locA);
                getLocationInWindow(this.locB);
                int[] iArr = this.locA;
                int i = iArr[0];
                int[] iArr2 = this.locB;
                float f3 = i - iArr2[0];
                float f4 = iArr[1] - iArr2[1];
                float width2 = this.target.getWidth();
                height = this.target.getHeight();
                f = f4;
                width = width2;
                f2 = f3;
            }
            float f5 = 0.7f * width;
            if (this.shader == null || this.shaderBandW != f5) {
                int i2 = this.blockColor;
                c = 3;
                this.shader = new LinearGradient(0.0f, 0.0f, f5, 0.0f, new int[]{i2, this.glowColor, i2}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
                this.shaderBandW = f5;
            } else {
                c = 3;
            }
            this.shaderMatrix.setTranslate((f2 - f5) + (this.sweep * (f5 + width)), 0.0f);
            this.shader.setLocalMatrix(this.shaderMatrix);
            this.paint.setShader(this.shader);
            float[][] fArr = this.rects;
            int length = fArr.length;
            int i3 = 0;
            while (i3 < length) {
                float[] fArr2 = fArr[i3];
                float f6 = (fArr2[c2] * width) + f2;
                float f7 = (fArr2[1] * height) + f;
                float f8 = fArr2[2] * width;
                float f9 = fArr2[c] * height;
                if (f8 >= 2.0f && f9 >= 2.0f) {
                    float fMin = Math.min(fArr2[4] * width, Math.min(f8, f9) / 2.0f);
                    this.box.set(f6, f7, f8 + f6, f9 + f7);
                    canvas.drawRoundRect(this.box, fMin, fMin, this.paint);
                }
                i3++;
                c2 = 0;
            }
            this.paint.setShader(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class LoadingSplashView extends FrameLayout implements SplashController {
        static final float SPEED_MULT = 1.0f;
        static final int STYLE_FADE = 1;
        static final int STYLE_NONE = 5;
        static final int STYLE_PULSE = 3;
        static final int STYLE_SLIDE = 4;
        static final int STYLE_TUMBLE = 0;
        static final int STYLE_TYPEWRITER = 2;
        private ValueAnimator barAnim;
        private final View barFill;
        private int barFillWidth;
        private final View barTrack;
        private int barTrackWidthPx;
        private View barWrap;
        private final View cursor;
        private ValueAnimator cursorBlink;
        private final Handler hideHandler;
        private ValueAnimator idlePulse;
        private final View[] letters;
        private long minDisplayMs;
        private final Handler ringHandler;
        private final Runnable ringLoop;
        private final View[] rings;
        private final LinearLayout row;
        private long showStartTime;
        private final int style;

        private static float letterSizeFor(int i) {
            if (i <= 4) {
                return 54.0f;
            }
            if (i <= 6) {
                return 44.0f;
            }
            if (i <= 9) {
                return 35.0f;
            }
            return i <= 13 ? 27.0f : 22.0f;
        }

        private static int withAlpha(int i, int i2) {
            return (i & ViewCompat.MEASURED_SIZE_MASK) | (i2 << 24);
        }

        private static long sd(long j) {
            return Math.round(j * SPEED_MULT);
        }

        private static int sdi(int i) {
            return Math.round(i * SPEED_MULT);
        }

        LoadingSplashView(Context context, int i, String str, int i2) {
            super(context);
            this.ringHandler = new Handler(Looper.getMainLooper());
            this.ringLoop = new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$LoadingSplashView$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.runRingLoop();
                }
            };
            this.hideHandler = new Handler(Looper.getMainLooper());
            this.style = i2;
            setBackgroundColor(i);
            setVisibility(4);
            setAlpha(0.0f);
            float f = context.getResources().getDisplayMetrics().density;
            String upperCase = (str == null || str.trim().isEmpty()) ? "App" : str.trim().toUpperCase();
            if (i2 == 3) {
                this.rings = new View[3];
                for (int i3 = 0; i3 < this.rings.length; i3++) {
                    View view = new View(context);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(1);
                    gradientDrawable.setColor(0);
                    gradientDrawable.setStroke((int) (1.6f * f), withAlpha(-1, 110));
                    view.setBackground(gradientDrawable);
                    int i4 = (int) (120.0f * f);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i4, i4);
                    layoutParams.gravity = 17;
                    view.setAlpha(0.0f);
                    addView(view, layoutParams);
                    this.rings[i3] = view;
                }
            } else {
                this.rings = new View[0];
            }
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(17);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 17;
            addView(linearLayout, layoutParams2);
            LinearLayout linearLayout2 = new LinearLayout(context);
            this.row = linearLayout2;
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(17);
            linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-2, -2));
            float fLetterSizeFor = letterSizeFor(upperCase.length());
            this.letters = new View[upperCase.length()];
            int i5 = 0;
            while (i5 < upperCase.length()) {
                int i6 = i5;
                View viewBuildLetterView = buildLetterView(context, upperCase.charAt(i5), i5 == 0, fLetterSizeFor, f, -1);
                viewBuildLetterView.setAlpha(0.0f);
                this.row.addView(viewBuildLetterView);
                this.letters[i6] = viewBuildLetterView;
                i5 = i6 + 1;
                linearLayout = linearLayout;
            }
            LinearLayout linearLayout3 = linearLayout;
            int i7 = (int) (108.0f * f);
            int i8 = (int) (3.0f * f);
            this.barFillWidth = (int) (38.0f * f);
            View view2 = new View(context);
            this.barTrack = view2;
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            float f2 = i8 / 2.0f;
            gradientDrawable2.setCornerRadius(f2);
            gradientDrawable2.setColor(withAlpha(-1, 32));
            view2.setBackground(gradientDrawable2);
            View view3 = new View(context);
            this.barFill = view3;
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setShape(0);
            gradientDrawable3.setCornerRadius(f2);
            gradientDrawable3.setColor(-1);
            view3.setBackground(gradientDrawable3);
            FrameLayout frameLayout = new FrameLayout(context);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(i7, i8);
            layoutParams3.gravity = 17;
            frameLayout.addView(view2, layoutParams3);
            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(this.barFillWidth, i8);
            layoutParams4.gravity = 8388627;
            frameLayout.addView(view3, layoutParams4);
            frameLayout.setAlpha(0.0f);
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(i7, i8);
            layoutParams5.topMargin = (int) (24.0f * f);
            linearLayout3.addView(frameLayout, layoutParams5);
            this.barWrap = frameLayout;
            this.barTrackWidthPx = i7;
            if (i2 == 2) {
                View view4 = new View(context);
                this.cursor = view4;
                view4.setBackgroundColor(-1);
                LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(i8, (int) (0.95f * fLetterSizeFor * f));
                layoutParams6.leftMargin = (int) (f * 4.0f);
                view4.setAlpha(0.0f);
                this.row.addView(view4, layoutParams6);
                return;
            }
            this.cursor = null;
        }

        private static View buildLetterView(Context context, char c, boolean z, float f, float f2, int i) {
            String strValueOf = c == ' ' ? " " : String.valueOf(c);
            TextView textView = new TextView(context);
            textView.setText(strValueOf);
            textView.setTypeface(Typeface.create("sans-serif-medium", 0));
            textView.setTextSize(f * 1.3f);
            textView.setLetterSpacing(0.14f);
            textView.setTextColor(-1);
            textView.setShadowLayer(16.0f, 0.0f, 0.0f, withAlpha(i, 110));
            return textView;
        }

        @Override // com.archdroidv1.a0.a0.MainActivity.SplashController
        public void show() {
            long jShowFade;
            stopIdlePulse();
            this.hideHandler.removeCallbacksAndMessages(null);
            animate().cancel();
            this.barWrap.animate().cancel();
            setVisibility(0);
            setAlpha(0.0f);
            this.barWrap.setAlpha(0.0f);
            animate().alpha(SPEED_MULT).setDuration(sd(360L)).start();
            this.barWrap.animate().alpha(SPEED_MULT).setStartDelay(sd(160L)).setDuration(sd(500L)).start();
            startBarAnim();
            int i = this.style;
            if (i == 1) {
                jShowFade = showFade();
            } else if (i == 2) {
                jShowFade = showTypewriter();
            } else if (i == 3) {
                jShowFade = showPulse();
            } else if (i == 4) {
                jShowFade = showSlide();
            } else if (i == 5) {
                jShowFade = showNone();
            } else {
                jShowFade = showTumble();
            }
            postDelayed(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$LoadingSplashView$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.startIdlePulse();
                }
            }, jShowFade);
            this.showStartTime = SystemClock.uptimeMillis();
            this.minDisplayMs = jShowFade;
        }

        private void startBarAnim() {
            ValueAnimator valueAnimator = this.barAnim;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, this.barTrackWidthPx - this.barFillWidth);
            this.barAnim = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(sd(950L));
            this.barAnim.setRepeatMode(2);
            this.barAnim.setRepeatCount(-1);
            this.barAnim.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.archdroidv1.a0.a0.MainActivity$LoadingSplashView$$ExternalSyntheticLambda3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    this.f$0.lambda$startBarAnim$0(valueAnimator2);
                }
            });
            this.barAnim.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$startBarAnim$0(ValueAnimator valueAnimator) {
            this.barFill.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }

        private float density() {
            return getResources().getDisplayMetrics().density;
        }

        private long showTumble() {
            float fDensity = density();
            int iSdi = sdi(80);
            char c = 0;
            int i = 0;
            while (true) {
                View[] viewArr = this.letters;
                if (i < viewArr.length) {
                    View view = viewArr[i];
                    view.animate().cancel();
                    view.setAlpha(0.0f);
                    view.setTranslationX(0.0f);
                    float f = (-56.0f) * fDensity;
                    view.setTranslationY(f);
                    view.setScaleX(0.3f);
                    view.setScaleY(0.3f);
                    float f2 = (i % 2 == 0 ? -1.0f : SPEED_MULT) * (((i * 5.0f) % 14.0f) + 16.0f);
                    view.setRotation(f2);
                    long jSd = sd(200L) + (((long) i) * ((long) iSdi));
                    Property property = View.TRANSLATION_Y;
                    float[] fArr = new float[2];
                    fArr[c] = f;
                    fArr[1] = 0.0f;
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr);
                    objectAnimatorOfFloat.setDuration(sd(560L));
                    objectAnimatorOfFloat.setInterpolator(new OvershootInterpolator(1.8f));
                    Property property2 = View.ROTATION;
                    float[] fArr2 = new float[2];
                    fArr2[c] = f2;
                    fArr2[1] = 0.0f;
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fArr2);
                    objectAnimatorOfFloat2.setDuration(sd(520L));
                    objectAnimatorOfFloat2.setInterpolator(new OvershootInterpolator(2.2f));
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 0.3f, SPEED_MULT);
                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 0.3f, SPEED_MULT);
                    int i2 = i;
                    objectAnimatorOfFloat3.setDuration(sd(480L));
                    objectAnimatorOfFloat4.setDuration(sd(480L));
                    objectAnimatorOfFloat3.setInterpolator(new OvershootInterpolator(3.4f));
                    objectAnimatorOfFloat4.setInterpolator(new OvershootInterpolator(3.4f));
                    ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f, SPEED_MULT);
                    objectAnimatorOfFloat5.setDuration(sd(220L));
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5);
                    animatorSet.setStartDelay(jSd);
                    animatorSet.start();
                    i = i2 + 1;
                    c = 0;
                } else {
                    return sd(200L) + (((long) this.letters.length) * ((long) iSdi)) + sd(700L);
                }
            }
        }

        private long showFade() {
            float fDensity = density();
            for (View view : this.letters) {
                view.animate().cancel();
                view.setAlpha(SPEED_MULT);
                view.setScaleX(SPEED_MULT);
                view.setScaleY(SPEED_MULT);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                view.setRotation(0.0f);
            }
            this.row.animate().cancel();
            this.row.setAlpha(0.0f);
            this.row.setTranslationY(fDensity * 28.0f);
            this.row.animate().alpha(SPEED_MULT).translationY(0.0f).setStartDelay(sd(160L)).setDuration(sd(700L)).start();
            return sd(160L) + sd(700L);
        }

        private long showNone() {
            for (View view : this.letters) {
                view.animate().cancel();
                view.setAlpha(SPEED_MULT);
                view.setScaleX(SPEED_MULT);
                view.setScaleY(SPEED_MULT);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                view.setRotation(0.0f);
            }
            this.row.animate().cancel();
            this.row.setAlpha(SPEED_MULT);
            this.row.setTranslationY(0.0f);
            View view2 = this.cursor;
            if (view2 != null) {
                view2.setAlpha(0.0f);
            }
            return sd(360L);
        }

        private long showTypewriter() {
            View view = this.cursor;
            if (view != null) {
                view.animate().cancel();
                this.cursor.setAlpha(0.0f);
            }
            int iSdi = sdi(90);
            int i = 0;
            while (true) {
                View[] viewArr = this.letters;
                if (i >= viewArr.length) {
                    break;
                }
                View view2 = viewArr[i];
                view2.animate().cancel();
                view2.setAlpha(0.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                view2.setRotation(0.0f);
                view2.setScaleX(0.9f);
                view2.setScaleY(0.9f);
                long jSd = sd(250L) + (((long) i) * ((long) iSdi));
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.ALPHA, 0.0f, SPEED_MULT);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_X, 0.9f, SPEED_MULT);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 0.9f, SPEED_MULT);
                objectAnimatorOfFloat.setDuration(sd(160L));
                objectAnimatorOfFloat2.setDuration(sd(160L));
                objectAnimatorOfFloat3.setDuration(sd(160L));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
                animatorSet.setStartDelay(jSd);
                animatorSet.start();
                i++;
            }
            long jSd2 = sd(250L) + (((long) this.letters.length) * ((long) iSdi)) + sd(160L);
            if (this.cursor != null) {
                postDelayed(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$LoadingSplashView$$ExternalSyntheticLambda7
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$showTypewriter$1();
                    }
                }, jSd2);
            }
            return jSd2 + sd(300L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$showTypewriter$1() {
            this.cursor.setAlpha(SPEED_MULT);
            startCursorBlink();
        }

        private long showPulse() {
            for (View view : this.letters) {
                view.animate().cancel();
                view.setAlpha(SPEED_MULT);
                view.setScaleX(SPEED_MULT);
                view.setScaleY(SPEED_MULT);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                view.setRotation(0.0f);
            }
            this.row.animate().cancel();
            this.row.setAlpha(0.0f);
            this.row.animate().alpha(SPEED_MULT).setStartDelay(sd(360L)).setDuration(sd(500L)).start();
            for (View view2 : this.rings) {
                view2.animate().cancel();
                view2.setScaleX(0.4f);
                view2.setScaleY(0.4f);
                view2.setAlpha(0.0f);
            }
            this.ringHandler.removeCallbacks(this.ringLoop);
            this.ringHandler.post(this.ringLoop);
            return sd(360L) + sd(500L);
        }

        private long showSlide() {
            float fDensity = density();
            int iSdi = sdi(70);
            int i = 0;
            while (true) {
                View[] viewArr = this.letters;
                if (i < viewArr.length) {
                    View view = viewArr[i];
                    view.animate().cancel();
                    view.setAlpha(0.0f);
                    view.setTranslationY(0.0f);
                    view.setRotation(0.0f);
                    float f = SPEED_MULT;
                    view.setScaleX(SPEED_MULT);
                    view.setScaleY(SPEED_MULT);
                    if (i % 2 == 0) {
                        f = -1.0f;
                    }
                    float f2 = f * 90.0f * fDensity;
                    view.setTranslationX(f2);
                    long jSd = sd(180L) + (((long) i) * ((long) iSdi));
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_X, f2, 0.0f);
                    objectAnimatorOfFloat.setDuration(sd(520L));
                    objectAnimatorOfFloat.setInterpolator(new OvershootInterpolator(1.6f));
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f, SPEED_MULT);
                    objectAnimatorOfFloat2.setDuration(sd(320L));
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                    animatorSet.setStartDelay(jSd);
                    animatorSet.start();
                    i++;
                } else {
                    return sd(180L) + (((long) this.letters.length) * ((long) iSdi)) + sd(520L);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void runRingLoop() {
            int i = 0;
            while (true) {
                View[] viewArr = this.rings;
                if (i < viewArr.length) {
                    View view = viewArr[i];
                    view.animate().cancel();
                    view.setScaleX(0.4f);
                    view.setScaleY(0.4f);
                    view.setAlpha(0.8f);
                    view.animate().scaleX(1.6f).scaleY(1.6f).alpha(0.0f).setStartDelay(((long) i) * sd(260L)).setDuration(sd(1400L)).setInterpolator(new DecelerateInterpolator()).start();
                    i++;
                } else {
                    this.ringHandler.postDelayed(this.ringLoop, sd(1600L));
                    return;
                }
            }
        }

        @Override // com.archdroidv1.a0.a0.MainActivity.SplashController
        public void hide() {
            this.hideHandler.removeCallbacksAndMessages(null);
            long jUptimeMillis = this.minDisplayMs - (SystemClock.uptimeMillis() - this.showStartTime);
            if (jUptimeMillis > 0) {
                this.hideHandler.postDelayed(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$LoadingSplashView$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.doHide();
                    }
                }, jUptimeMillis);
            } else {
                doHide();
            }
        }

        @Override // com.archdroidv1.a0.a0.MainActivity.SplashController
        public void hideImmediate() {
            this.hideHandler.removeCallbacksAndMessages(null);
            doHide();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void doHide() {
            stopIdlePulse();
            this.ringHandler.removeCallbacks(this.ringLoop);
            ValueAnimator valueAnimator = this.barAnim;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.barAnim = null;
            }
            animate().cancel();
            animate().alpha(0.0f).setDuration(sd(320L)).withEndAction(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$LoadingSplashView$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$doHide$2();
                }
            }).start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$doHide$2() {
            setVisibility(8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void startIdlePulse() {
            int i;
            if (this.idlePulse != null || (i = this.style) == 2 || i == 5) {
                return;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, SPEED_MULT);
            this.idlePulse = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(sd(1300L));
            this.idlePulse.setRepeatMode(2);
            this.idlePulse.setRepeatCount(-1);
            this.idlePulse.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.archdroidv1.a0.a0.MainActivity$LoadingSplashView$$ExternalSyntheticLambda1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f$0.lambda$startIdlePulse$3(valueAnimator);
                }
            });
            this.idlePulse.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$startIdlePulse$3(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            float f = (0.4f * fFloatValue) + 0.6f;
            float f2 = (fFloatValue * 0.035f) + SPEED_MULT;
            for (View view : this.letters) {
                view.setAlpha(f);
                view.setScaleX(f2);
                view.setScaleY(f2);
            }
        }

        private void startCursorBlink() {
            if (this.cursorBlink != null || this.cursor == null) {
                return;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, SPEED_MULT);
            this.cursorBlink = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(sd(530L));
            this.cursorBlink.setRepeatMode(1);
            this.cursorBlink.setRepeatCount(-1);
            this.cursorBlink.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.archdroidv1.a0.a0.MainActivity$LoadingSplashView$$ExternalSyntheticLambda5
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f$0.lambda$startCursorBlink$4(valueAnimator);
                }
            });
            this.cursorBlink.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$startCursorBlink$4(ValueAnimator valueAnimator) {
            this.cursor.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue() < 0.5f ? SPEED_MULT : 0.0f);
        }

        private void stopIdlePulse() {
            ValueAnimator valueAnimator = this.idlePulse;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.idlePulse = null;
            }
            ValueAnimator valueAnimator2 = this.cursorBlink;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.cursorBlink = null;
            }
        }
    }

    private static class CropTextureView extends TextureView implements TextureView.SurfaceTextureListener {
        private int videoHeight;
        private int videoWidth;

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        CropTextureView(Context context) {
            super(context);
            this.videoWidth = 0;
            this.videoHeight = 0;
            setSurfaceTextureListener(this);
        }

        void setVideoSize(int i, int i2) {
            this.videoWidth = i;
            this.videoHeight = i2;
            applyCropTransform();
        }

        private void applyCropTransform() {
            int i;
            int i2;
            float f;
            int width = getWidth();
            int height = getHeight();
            if (width == 0 || height == 0 || (i = this.videoWidth) == 0 || (i2 = this.videoHeight) == 0) {
                return;
            }
            float f2 = width;
            float f3 = height;
            float f4 = f2 / f3;
            float f5 = i / i2;
            float f6 = 1.0f;
            if (f5 > f4) {
                f6 = f5 / f4;
                f = 1.0f;
            } else {
                f = f4 / f5;
            }
            Matrix matrix = new Matrix();
            matrix.setScale(f6, f, f2 / 2.0f, f3 / 2.0f);
            setTransform(matrix);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            applyCropTransform();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            applyCropTransform();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class CustomSplashView extends FrameLayout implements SplashController {
        private final boolean hasVideoSource;
        private final boolean isVideo;
        private MediaPlayer mediaPlayer;
        private boolean pendingHide;
        private boolean pendingPlay;
        private Surface playerSurface;
        private final CropTextureView textureView;
        private boolean videoDone;
        private final int videoResId;
        private final View[] waitDotViews;
        private final LinearLayout waitDots;
        private ValueAnimator waitDotsAnim;

        CustomSplashView(final Context context, int i, boolean z) {
            super(context);
            this.videoDone = true;
            this.pendingHide = false;
            this.pendingPlay = false;
            this.waitDotViews = new View[3];
            this.isVideo = z;
            setBackgroundColor(i);
            setVisibility(4);
            setAlpha(0.0f);
            String packageName = context.getPackageName();
            ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (z) {
                int identifier = context.getResources().getIdentifier("custom_splash", "raw", packageName);
                this.videoResId = identifier;
                boolean z2 = identifier != 0;
                this.hasVideoSource = z2;
                final CropTextureView cropTextureView = new CropTextureView(context);
                if (z2) {
                    cropTextureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.archdroidv1.a0.a0.MainActivity.CustomSplashView.1
                        @Override // android.view.TextureView.SurfaceTextureListener
                        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
                            cropTextureView.onSurfaceTextureAvailable(surfaceTexture, i2, i3);
                            CustomSplashView.this.playerSurface = new Surface(surfaceTexture);
                            CustomSplashView.this.preparePlayer(context);
                        }

                        @Override // android.view.TextureView.SurfaceTextureListener
                        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
                            cropTextureView.onSurfaceTextureSizeChanged(surfaceTexture, i2, i3);
                        }

                        @Override // android.view.TextureView.SurfaceTextureListener
                        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                            if (CustomSplashView.this.mediaPlayer != null) {
                                CustomSplashView.this.mediaPlayer.release();
                                CustomSplashView.this.mediaPlayer = null;
                            }
                            if (CustomSplashView.this.playerSurface != null) {
                                CustomSplashView.this.playerSurface.release();
                                CustomSplashView.this.playerSurface = null;
                            }
                            return cropTextureView.onSurfaceTextureDestroyed(surfaceTexture);
                        }

                        @Override // android.view.TextureView.SurfaceTextureListener
                        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                            cropTextureView.onSurfaceTextureUpdated(surfaceTexture);
                        }
                    });
                }
                this.textureView = cropTextureView;
                addView(cropTextureView, layoutParams);
            } else {
                this.textureView = null;
                this.hasVideoSource = false;
                this.videoResId = 0;
                ImageView imageView = new ImageView(context);
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                int identifier2 = context.getResources().getIdentifier("custom_splash", "drawable", packageName);
                if (identifier2 != 0) {
                    imageView.setImageURI(Uri.parse("android.resource://" + packageName + "/" + identifier2));
                }
                addView(imageView, layoutParams);
            }
            float f = context.getResources().getDisplayMetrics().density;
            int iRound = Math.round(8.0f * f);
            int iRound2 = Math.round(10.0f * f);
            LinearLayout linearLayout = new LinearLayout(context);
            this.waitDots = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setAlpha(0.0f);
            linearLayout.setVisibility(4);
            for (int i2 = 0; i2 < this.waitDotViews.length; i2++) {
                View view = new View(context);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(1);
                gradientDrawable.setColor(-1);
                view.setBackground(gradientDrawable);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iRound, iRound);
                if (i2 > 0) {
                    layoutParams2.leftMargin = iRound2;
                }
                this.waitDots.addView(view, layoutParams2);
                this.waitDotViews[i2] = view;
            }
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams3.gravity = 81;
            layoutParams3.bottomMargin = Math.round(f * 64.0f);
            addView(this.waitDots, layoutParams3);
        }

        private void startWaitDots() {
            if (this.waitDotsAnim != null) {
                return;
            }
            this.waitDots.setVisibility(0);
            this.waitDots.animate().alpha(1.0f).setDuration(220L).start();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.waitDotsAnim = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(1000L);
            this.waitDotsAnim.setRepeatCount(-1);
            this.waitDotsAnim.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.archdroidv1.a0.a0.MainActivity$CustomSplashView$$ExternalSyntheticLambda1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f$0.lambda$startWaitDots$0(valueAnimator);
                }
            });
            this.waitDotsAnim.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$startWaitDots$0(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            int i = 0;
            while (true) {
                if (i >= this.waitDotViews.length) {
                    return;
                }
                float fSin = (float) Math.sin(((double) (((i / r1.length) + fFloatValue) % 1.0f)) * 3.141592653589793d);
                float f = (0.3f * fSin) + 0.7f;
                this.waitDotViews[i].setScaleX(f);
                this.waitDotViews[i].setScaleY(f);
                this.waitDotViews[i].setAlpha((fSin * 0.6f) + 0.4f);
                i++;
            }
        }

        private void stopWaitDots() {
            ValueAnimator valueAnimator = this.waitDotsAnim;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.waitDotsAnim = null;
            }
            this.waitDots.animate().cancel();
            this.waitDots.animate().alpha(0.0f).setDuration(160L).withEndAction(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$CustomSplashView$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$stopWaitDots$1();
                }
            }).start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$stopWaitDots$1() {
            this.waitDots.setVisibility(4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void preparePlayer(Context context) {
            if (this.mediaPlayer != null || this.playerSurface == null) {
                return;
            }
            String packageName = context.getPackageName();
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.mediaPlayer = mediaPlayer;
            try {
                mediaPlayer.setDataSource(context, Uri.parse("android.resource://" + packageName + "/" + this.videoResId));
                mediaPlayer.setSurface(this.playerSurface);
                mediaPlayer.setLooping(false);
                mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.archdroidv1.a0.a0.MainActivity$CustomSplashView$$ExternalSyntheticLambda2
                    @Override // android.media.MediaPlayer.OnPreparedListener
                    public final void onPrepared(MediaPlayer mediaPlayer2) {
                        this.f$0.lambda$preparePlayer$2(mediaPlayer2);
                    }
                });
                mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.archdroidv1.a0.a0.MainActivity$CustomSplashView$$ExternalSyntheticLambda3
                    @Override // android.media.MediaPlayer.OnCompletionListener
                    public final void onCompletion(MediaPlayer mediaPlayer2) {
                        this.f$0.lambda$preparePlayer$3(mediaPlayer2);
                    }
                });
                mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.archdroidv1.a0.a0.MainActivity$CustomSplashView$$ExternalSyntheticLambda4
                    @Override // android.media.MediaPlayer.OnErrorListener
                    public final boolean onError(MediaPlayer mediaPlayer2, int i, int i2) {
                        return this.f$0.lambda$preparePlayer$4(mediaPlayer2, i, i2);
                    }
                });
                mediaPlayer.prepareAsync();
            } catch (Exception unused) {
                this.videoDone = true;
                if (this.pendingHide) {
                    doHide();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$preparePlayer$2(MediaPlayer mediaPlayer) {
            this.textureView.setVideoSize(mediaPlayer.getVideoWidth(), mediaPlayer.getVideoHeight());
            if (this.pendingPlay) {
                this.pendingPlay = false;
                this.videoDone = false;
                mediaPlayer.seekTo(0);
                mediaPlayer.start();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$preparePlayer$3(MediaPlayer mediaPlayer) {
            this.videoDone = true;
            if (this.pendingHide) {
                doHide();
            } else {
                mediaPlayer.seekTo(Math.max(0, mediaPlayer.getDuration() - 33));
                startWaitDots();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean lambda$preparePlayer$4(MediaPlayer mediaPlayer, int i, int i2) {
            this.videoDone = true;
            if (this.pendingHide) {
                doHide();
            }
            return true;
        }

        @Override // com.archdroidv1.a0.a0.MainActivity.SplashController
        public void show() {
            animate().cancel();
            setVisibility(0);
            setAlpha(0.0f);
            animate().alpha(1.0f).setDuration(280L).start();
            this.pendingHide = false;
            stopWaitDots();
            if (this.hasVideoSource) {
                MediaPlayer mediaPlayer = this.mediaPlayer;
                if (mediaPlayer != null) {
                    this.videoDone = false;
                    mediaPlayer.seekTo(0);
                    this.mediaPlayer.start();
                    return;
                }
                this.pendingPlay = true;
            }
        }

        @Override // com.archdroidv1.a0.a0.MainActivity.SplashController
        public void hide() {
            if (this.hasVideoSource && !this.videoDone) {
                this.pendingHide = true;
            } else {
                doHide();
            }
        }

        @Override // com.archdroidv1.a0.a0.MainActivity.SplashController
        public void hideImmediate() {
            this.pendingHide = false;
            doHide();
        }

        private void doHide() {
            this.pendingHide = false;
            stopWaitDots();
            animate().cancel();
            animate().alpha(0.0f).setDuration(280L).withEndAction(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$CustomSplashView$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$doHide$5();
                }
            }).start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$doHide$5() {
            MediaPlayer mediaPlayer;
            setVisibility(8);
            if (!this.isVideo || (mediaPlayer = this.mediaPlayer) == null) {
                return;
            }
            mediaPlayer.pause();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class NativeLaunchView extends FrameLayout implements SplashController {
        private static final long MIN_HOLD_MS = 350;
        private static final long SLOW_AFTER_MS = 1600;
        private final Runnable fadeOut;
        private final Handler handler;
        private final ImageView icon;
        private final Runnable showSpinner;
        private long shownAt;
        private boolean shownOnce;
        private final BouncingDotsView spinner;
        private final int variant;

        /* JADX INFO: renamed from: com.archdroidv1.a0.a0.MainActivity$NativeLaunchView$2, reason: invalid class name */
        class AnonymousClass2 implements Runnable {
            AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NativeLaunchView.this.handler.removeCallbacks(NativeLaunchView.this.showSpinner);
                NativeLaunchView.this.spinner.animate().cancel();
                NativeLaunchView.this.spinner.animate().alpha(0.0f).setDuration(120L).start();
                NativeLaunchView.this.icon.animate().cancel();
                NativeLaunchView.this.animate().cancel();
                if (NativeLaunchView.this.variant == 1) {
                    NativeLaunchView.this.setPivotX(r0.getWidth() / 2.0f);
                    NativeLaunchView.this.setPivotY(r0.getHeight() / 2.0f);
                    NativeLaunchView.this.animate().scaleX(1.12f).scaleY(1.12f).alpha(0.0f).setDuration(380L).setInterpolator(new DecelerateInterpolator()).withEndAction(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$NativeLaunchView$2$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.lambda$run$0();
                        }
                    }).start();
                    return;
                }
                if (NativeLaunchView.this.variant == 2) {
                    NativeLaunchView.this.animate().translationY(-NativeLaunchView.this.getHeight()).setDuration(420L).setInterpolator(new AccelerateDecelerateInterpolator()).withEndAction(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$NativeLaunchView$2$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.lambda$run$1();
                        }
                    }).start();
                } else if (NativeLaunchView.this.variant == 3) {
                    NativeLaunchView.this.icon.animate().scaleX(1.14f).scaleY(1.14f).setDuration(110L).withEndAction(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$NativeLaunchView$2$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.lambda$run$2();
                        }
                    }).start();
                    NativeLaunchView.this.animate().alpha(0.0f).setStartDelay(150L).setDuration(260L).setInterpolator(new DecelerateInterpolator()).withEndAction(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$NativeLaunchView$2$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.lambda$run$3();
                        }
                    }).start();
                } else {
                    NativeLaunchView.this.icon.animate().scaleX(1.06f).scaleY(1.06f).setDuration(280L).setInterpolator(new DecelerateInterpolator()).start();
                    NativeLaunchView.this.animate().alpha(0.0f).setDuration(280L).setInterpolator(new DecelerateInterpolator()).withEndAction(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$NativeLaunchView$2$$ExternalSyntheticLambda4
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.lambda$run$4();
                        }
                    }).start();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$run$0() {
                NativeLaunchView.this.finishHidden();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$run$1() {
                NativeLaunchView.this.finishHidden();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$run$2() {
                NativeLaunchView.this.icon.animate().scaleX(0.0f).scaleY(0.0f).alpha(0.0f).setDuration(220L).setInterpolator(new AccelerateInterpolator()).start();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$run$3() {
                NativeLaunchView.this.finishHidden();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$run$4() {
                NativeLaunchView.this.finishHidden();
            }
        }

        NativeLaunchView(Context context, int i, int i2, int i3) {
            super(context);
            this.handler = new Handler(Looper.getMainLooper());
            this.shownAt = 0L;
            this.shownOnce = false;
            this.showSpinner = new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity.NativeLaunchView.1
                @Override // java.lang.Runnable
                public void run() {
                    if (NativeLaunchView.this.getVisibility() != 0) {
                        return;
                    }
                    NativeLaunchView.this.spinner.setAlpha(0.0f);
                    NativeLaunchView.this.spinner.setVisibility(0);
                    NativeLaunchView.this.spinner.animate().alpha(1.0f).setDuration(250L).start();
                }
            };
            this.fadeOut = new AnonymousClass2();
            this.variant = i3;
            setBackgroundColor(i);
            setVisibility(4);
            setAlpha(0.0f);
            float f = context.getResources().getDisplayMetrics().density;
            int iRound = Math.round(136.0f * f);
            ImageView imageView = new ImageView(context);
            this.icon = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            int identifier = context.getResources().getIdentifier("wzh_splash_logo", "drawable", context.getPackageName());
            boolean z = identifier != 0;
            identifier = identifier == 0 ? context.getResources().getIdentifier("ic_launcher", "mipmap", context.getPackageName()) : identifier;
            if (identifier != 0) {
                imageView.setImageResource(identifier);
            }
            if (!z) {
                final int iRound2 = Math.round(iRound * 0.2237f);
                imageView.setOutlineProvider(new ViewOutlineProvider() { // from class: com.archdroidv1.a0.a0.MainActivity.NativeLaunchView.3
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), iRound2);
                    }
                });
                imageView.setClipToOutline(true);
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iRound, iRound);
            layoutParams.gravity = 17;
            addView(imageView, layoutParams);
            BouncingDotsView bouncingDotsView = new BouncingDotsView(context, i2);
            this.spinner = bouncingDotsView;
            bouncingDotsView.setVisibility(8);
            int iRound3 = Math.round(26.0f * f);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iRound3, iRound3);
            layoutParams2.gravity = 81;
            layoutParams2.bottomMargin = Math.round(f * 88.0f);
            addView(bouncingDotsView, layoutParams2);
        }

        private void resetLook() {
            animate().cancel();
            animate().setStartDelay(0L);
            setScaleX(1.0f);
            setScaleY(1.0f);
            setTranslationY(0.0f);
            this.icon.setScaleX(1.0f);
            this.icon.setScaleY(1.0f);
            this.icon.setAlpha(1.0f);
            this.spinner.setAlpha(1.0f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void finishHidden() {
            setVisibility(8);
            resetLook();
            this.spinner.setVisibility(8);
        }

        @Override // com.archdroidv1.a0.a0.MainActivity.SplashController
        public void show() {
            this.handler.removeCallbacks(this.fadeOut);
            this.handler.removeCallbacks(this.showSpinner);
            this.icon.animate().cancel();
            this.spinner.animate().cancel();
            resetLook();
            this.spinner.setVisibility(8);
            setVisibility(0);
            this.shownAt = System.currentTimeMillis();
            if (!this.shownOnce) {
                this.shownOnce = true;
                setAlpha(1.0f);
            } else {
                setAlpha(0.0f);
                animate().alpha(1.0f).setDuration(200L).start();
            }
            this.handler.postDelayed(this.showSpinner, SLOW_AFTER_MS);
        }

        @Override // com.archdroidv1.a0.a0.MainActivity.SplashController
        public void hide() {
            this.handler.removeCallbacks(this.fadeOut);
            this.handler.postDelayed(this.fadeOut, Math.max(0L, MIN_HOLD_MS - (System.currentTimeMillis() - this.shownAt)));
        }

        @Override // com.archdroidv1.a0.a0.MainActivity.SplashController
        public void hideImmediate() {
            this.handler.removeCallbacks(this.fadeOut);
            this.handler.removeCallbacks(this.showSpinner);
            animate().cancel();
            this.icon.animate().cancel();
            setAlpha(0.0f);
            finishHidden();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class StaticIconSplashView extends FrameLayout implements SplashController {
        private boolean shownOnce;

        StaticIconSplashView(Context context, int i) {
            super(context);
            this.shownOnce = false;
            setBackgroundColor(i);
            setVisibility(4);
            setAlpha(0.0f);
            int iRound = Math.round(context.getResources().getDisplayMetrics().density * 136.0f);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            int identifier = context.getResources().getIdentifier("wzh_splash_logo", "drawable", context.getPackageName());
            boolean z = identifier != 0;
            identifier = identifier == 0 ? context.getResources().getIdentifier("ic_launcher", "mipmap", context.getPackageName()) : identifier;
            if (identifier != 0) {
                imageView.setImageResource(identifier);
            }
            if (!z) {
                final int iRound2 = Math.round(iRound * 0.2237f);
                imageView.setOutlineProvider(new ViewOutlineProvider() { // from class: com.archdroidv1.a0.a0.MainActivity.StaticIconSplashView.1
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), iRound2);
                    }
                });
                imageView.setClipToOutline(true);
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iRound, iRound);
            layoutParams.gravity = 17;
            addView(imageView, layoutParams);
        }

        @Override // com.archdroidv1.a0.a0.MainActivity.SplashController
        public void show() {
            animate().cancel();
            setVisibility(0);
            if (!this.shownOnce) {
                this.shownOnce = true;
                setAlpha(1.0f);
            } else {
                setAlpha(0.0f);
                animate().alpha(1.0f).setDuration(220L).start();
            }
        }

        @Override // com.archdroidv1.a0.a0.MainActivity.SplashController
        public void hide() {
            animate().cancel();
            animate().alpha(0.0f).setDuration(220L).withEndAction(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$StaticIconSplashView$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$hide$0();
                }
            }).start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$hide$0() {
            setVisibility(8);
        }

        @Override // com.archdroidv1.a0.a0.MainActivity.SplashController
        public void hideImmediate() {
            animate().cancel();
            setAlpha(0.0f);
            setVisibility(8);
        }
    }

    private static class NoSplashView extends View implements SplashController {
        @Override // com.archdroidv1.a0.a0.MainActivity.SplashController
        public void hide() {
        }

        @Override // com.archdroidv1.a0.a0.MainActivity.SplashController
        public void hideImmediate() {
        }

        @Override // com.archdroidv1.a0.a0.MainActivity.SplashController
        public void show() {
        }

        NoSplashView(Context context) {
            super(context);
            setVisibility(8);
        }
    }

    private void pulseOnce(View view) {
        view.animate().cancel();
        view.setScaleX(0.5f);
        view.setScaleY(0.5f);
        view.setAlpha(0.5f);
        view.animate().scaleX(1.7f).scaleY(1.7f).alpha(0.0f).setDuration(1400L).setInterpolator(new DecelerateInterpolator()).start();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 31) {
            getSplashScreen().setOnExitAnimationListener(new SplashScreen.OnExitAnimationListener() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda34
                @Override // android.window.SplashScreen.OnExitAnimationListener
                public final void onSplashScreenExit(SplashScreenView splashScreenView) {
                    MainActivity.lambda$onCreate$0(splashScreenView);
                }
            });
        }
        UpdateChecker.check(this);
        createNotificationChannel();
        requestNotificationPermissionIfNeeded();
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(0);
        if (Build.VERSION.SDK_INT >= 29) {
            getWindow().setNavigationBarContrastEnforced(false);
        }
        applyImmersiveMode();
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().getAttributes().layoutInDisplayCutoutMode = 3;
        } else if (Build.VERSION.SDK_INT >= 28) {
            getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
        }
        final FrameLayout frameLayout = new FrameLayout(this);
        this.rootLayout = frameLayout;
        frameLayout.setBackgroundColor(Color.parseColor("#000000"));
        WebView webView = new WebView(this);
        this.webView = webView;
        webView.setBackgroundColor(-1);
        this.vibrator = (Vibrator) getSystemService("vibrator");
        this.webView.setVisibility(8);
        this.webView.setAlpha(0.0f);
        this.webView.setScaleX(0.97f);
        this.webView.setScaleY(0.97f);
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.swipeRefresh = new SwipeRefreshLayout(this) { // from class: com.archdroidv1.a0.a0.MainActivity.2
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout
            public boolean canChildScrollUp() {
                return MainActivity.this.lastKnownScrollTop > 0 || !MainActivity.this.lastTouchInPullZone;
            }
        };
        final int i = (int) (getResources().getDisplayMetrics().density * 72.0f);
        this.swipeRefresh.setOnTouchListener(new View.OnTouchListener() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda35
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f$0.lambda$onCreate$1(i, view, motionEvent);
            }
        });
        this.swipeRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda36
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                this.f$0.lambda$onCreate$2();
            }
        });
        this.swipeRefresh.setEnabled(false);
        if (this.swipeRefresh.getChildCount() > 0) {
            this.swipeRefresh.getChildAt(0).setAlpha(0.0f);
        }
        this.swipeRefresh.setColorSchemeColors(Color.parseColor("#2D6CDF"));
        this.swipeRefresh.addView(this.webView, new ViewGroup.LayoutParams(-1, -1));
        frameLayout.addView(this.swipeRefresh, layoutParams);
        View view = new View(this);
        this.leftScrim = view;
        view.setBackgroundColor(Color.parseColor("#050505"));
        frameLayout.addView(this.leftScrim, new FrameLayout.LayoutParams(0, -1, 3));
        View view2 = new View(this);
        this.rightScrim = view2;
        view2.setBackgroundColor(Color.parseColor("#050505"));
        frameLayout.addView(this.rightScrim, new FrameLayout.LayoutParams(0, -1, 5));
        View view3 = new View(this);
        this.topScrim = view3;
        view3.setBackgroundColor(Color.parseColor("#050505"));
        frameLayout.addView(this.topScrim, new FrameLayout.LayoutParams(-1, 0, 48));
        View view4 = new View(this);
        this.bottomScrim = view4;
        view4.setBackgroundColor(Color.parseColor("#050505"));
        frameLayout.addView(this.bottomScrim, new FrameLayout.LayoutParams(-1, 0, 80));
        ViewCompat.setOnApplyWindowInsetsListener(frameLayout, new OnApplyWindowInsetsListener() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda37
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view5, WindowInsetsCompat windowInsetsCompat) {
                return this.f$0.lambda$onCreate$4(view5, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(frameLayout);
        frameLayout.postDelayed(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda38
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$onCreate$5(frameLayout);
            }
        }, 600L);
        final NoSplashView noSplashView = new NoSplashView(this);
        frameLayout.addView(noSplashView, new FrameLayout.LayoutParams(-1, -1));
        noSplashView.show();
        int i2 = getResources().getConfiguration().uiMode;
        float f = getResources().getDisplayMetrics().density;
        final FrameLayout frameLayout2 = new FrameLayout(this);
        frameLayout2.setBackgroundColor(Color.parseColor("#0A0A0B"));
        frameLayout2.setVisibility(8);
        WebView webView2 = new WebView(this);
        webView2.setBackgroundColor(Color.parseColor("#0A0A0B"));
        webView2.setOverScrollMode(2);
        webView2.setVerticalScrollBarEnabled(false);
        webView2.getSettings().setJavaScriptEnabled(true);
        webView2.getSettings().setAllowFileAccess(false);
        webView2.getSettings().setAllowContentAccess(false);
        webView2.setWebViewClient(new WebViewClient() { // from class: com.archdroidv1.a0.a0.MainActivity.3
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView3, WebResourceRequest webResourceRequest) {
                return true;
            }
        });
        frameLayout2.addView(webView2, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        final FrameLayout frameLayout3 = new FrameLayout(this);
        frameLayout3.setBackgroundColor(Color.parseColor("#000000"));
        frameLayout3.setVisibility(8);
        SkeletonView skeletonView = new SkeletonView(this, Color.parseColor("#000000"));
        skeletonView.setTarget(this.webView);
        this.navSkeletonRef = skeletonView;
        frameLayout3.addView(skeletonView, new FrameLayout.LayoutParams(-1, -1));
        BouncingDotsView bouncingDotsView = new BouncingDotsView(this, Color.parseColor("#F2F2EE"));
        this.navDotsRef = bouncingDotsView;
        int i3 = (int) (getResources().getDisplayMetrics().density * 44.0f);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i3, i3);
        layoutParams2.gravity = 17;
        frameLayout3.addView(bouncingDotsView, layoutParams2);
        frameLayout.addView(frameLayout3, new FrameLayout.LayoutParams(-1, -1));
        boolean[] zArr = {false};
        final Runnable runnable = new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda26
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.lambda$onCreate$6(frameLayout3);
            }
        };
        Runnable runnable2 = new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda27
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$onCreate$8(runnable);
            }
        };
        setContentView(frameLayout);
        final boolean[] zArr2 = {false};
        final ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.archdroidv1.a0.a0.MainActivity.4
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                return zArr2[0];
            }
        };
        final Runnable runnable3 = new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda28
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.lambda$onCreate$9(zArr2, frameLayout, onPreDrawListener);
            }
        };
        frameLayout.getViewTreeObserver().addOnPreDrawListener(onPreDrawListener);
        new Handler(Looper.getMainLooper()).postDelayed(runnable3, 10000L);
        getOnBackPressedDispatcher().addCallback(this, new AnonymousClass5(true));
        Runnable[] runnableArr = {new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda29
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$onCreate$11(noSplashView, frameLayout2);
            }
        }};
        webView2.addJavascriptInterface(new AnonymousClass6(runnableArr), "AndroidError");
        WebSettings settings = this.webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
        settings.setGeolocationEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setTextZoom(100);
        settings.setUserAgentString(DESKTOP_UA);
        settings.setSupportMultipleWindows(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        settings.setDisplayZoomControls(false);
        this.webView.setLongClickable(false);
        this.webView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda30
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view5) {
                return this.f$0.lambda$onCreate$12(view5);
            }
        });
        this.webView.setHapticFeedbackEnabled(false);
        this.webView.setOverScrollMode(Build.VERSION.SDK_INT >= 31 ? 0 : 2);
        this.webView.setVerticalScrollBarEnabled(false);
        this.webView.setHorizontalScrollBarEnabled(false);
        settings.setCacheMode(1);
        settings.setDatabaseEnabled(true);
        CookieManager.getInstance().setAcceptCookie(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies(this.webView, true);
        this.webView.addJavascriptInterface(new AndroidBridge(), "AndroidBridge");
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService("connectivity");
        this.connectivityManager = connectivityManager;
        if (connectivityManager != null) {
            NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).build();
            AnonymousClass7 anonymousClass7 = new AnonymousClass7(frameLayout2, runnableArr);
            this.networkCallback = anonymousClass7;
            try {
                this.connectivityManager.registerNetworkCallback(networkRequestBuild, anonymousClass7);
            } catch (SecurityException unused) {
            }
        }
        final Runnable runnable4 = new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda31
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$onCreate$13(noSplashView, runnable3);
            }
        };
        final boolean[] zArr3 = {false};
        final long[] jArr = {0};
        final Runnable[] runnableArr2 = new Runnable[1];
        runnableArr2[0] = new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda32
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$onCreate$15(jArr, zArr3, runnable4, runnableArr2);
            }
        };
        if (WebViewFeature.isFeatureSupported(WebViewFeature.DOCUMENT_START_SCRIPT)) {
            this.documentStartScriptSupported = true;
            WebViewCompat.addDocumentStartJavaScript(this.webView, SHOW_OPEN_FILE_PICKER_POLYFILL, Collections.singleton(ProxyConfig.MATCH_ALL_SCHEMES));
            WebViewCompat.addDocumentStartJavaScript(this.webView, ZOOM_LOCK_JS, Collections.singleton(ProxyConfig.MATCH_ALL_SCHEMES));
            WebViewCompat.addDocumentStartJavaScript(this.webView, VIDEO_LOADER_JS, Collections.singleton(ProxyConfig.MATCH_ALL_SCHEMES));
            WebViewCompat.addDocumentStartJavaScript(this.webView, CLICK_LOADER_JS, Collections.singleton(ProxyConfig.MATCH_ALL_SCHEMES));
            WebViewCompat.addDocumentStartJavaScript(this.webView, ELASTIC_PULL_JS, Collections.singleton(ProxyConfig.MATCH_ALL_SCHEMES));
            WebViewCompat.addDocumentStartJavaScript(this.webView, NATIVE_FEEL_JS, Collections.singleton(ProxyConfig.MATCH_ALL_SCHEMES));
            WebViewCompat.addDocumentStartJavaScript(this.webView, RESOURCE_ERROR_JS, Collections.singleton(ProxyConfig.MATCH_ALL_SCHEMES));
        }
        this.webView.setWebViewClient(new AnonymousClass8(zArr, skeletonView, bouncingDotsView, frameLayout3, runnable2, runnable4, zArr3, jArr, runnableArr2, noSplashView, runnable3, frameLayout2, webView2));
        this.webView.setWebChromeClient(new AnonymousClass9());
        this.webView.setDownloadListener(new DownloadListener() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda33
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                this.f$0.lambda$onCreate$16(str, str2, str3, str4, j);
            }
        });
        this.downloadCompleteReceiver = new BroadcastReceiver() { // from class: com.archdroidv1.a0.a0.MainActivity.10
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                long longExtra = intent.getLongExtra("extra_download_id", -1L);
                if (longExtra == -1 || longExtra != MainActivity.this.pendingDownloadId) {
                    return;
                }
                MainActivity.this.pendingDownloadId = -1L;
                MainActivity.this.handleDownloadComplete(longExtra);
            }
        };
        IntentFilter intentFilter = new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE");
        if (Build.VERSION.SDK_INT >= 33) {
            registerReceiver(this.downloadCompleteReceiver, intentFilter, 2);
        } else {
            registerReceiver(this.downloadCompleteReceiver, intentFilter);
        }
        this.webView.loadUrl(resolveStartUrl(getIntent()));
    }

    static /* synthetic */ void lambda$onCreate$0(final SplashScreenView splashScreenView) {
        ViewPropertyAnimator duration = splashScreenView.animate().alpha(0.0f).setDuration(250L);
        Objects.requireNonNull(splashScreenView);
        duration.withEndAction(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda25
            @Override // java.lang.Runnable
            public final void run() {
                splashScreenView.remove();
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$1(int i, View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.lastTouchInPullZone = motionEvent.getY() <= ((float) i);
        } else if (motionEvent.getActionMasked() == 5) {
            this.lastTouchInPullZone = false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$2() {
        this.webView.getSettings().setCacheMode(2);
        this.webView.reload();
        this.webView.getSettings().setCacheMode(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ WindowInsetsCompat lambda$onCreate$4(View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Insets insets2 = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.ime());
        int iMax = insets.top;
        if (iMax == 0 && this.fsView == null && windowInsetsCompat.isVisible(WindowInsetsCompat.Type.statusBars())) {
            iMax = Math.max(windowInsetsCompat.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.statusBars()).top, statusBarHeightFallback());
        }
        int i = iMax;
        boolean z = this.fsView == null && shouldBeImmersive();
        applySafeArea(z ? 0 : insets.left, i, z ? 0 : insets.right, insets.bottom, insets2.bottom);
        boolean z2 = insets2.bottom > 0;
        if (z2 && (!this.imeWasVisible || insets2.bottom != this.lastImeBottom)) {
            view.removeCallbacks(this.scrollFocusedFieldRunnable);
            view.postDelayed(this.scrollFocusedFieldRunnable, 120L);
            view.postDelayed(this.scrollFocusedFieldRunnable, 420L);
        }
        if (z2) {
            final int i2 = insets2.bottom;
            final int i3 = insets.bottom;
            view.postDelayed(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda15
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$onCreate$3(i2, i3);
                }
            }, 150L);
        } else if (this.imeWasVisible) {
            lambda$onCreate$3(0, insets.bottom);
        }
        this.imeWasVisible = z2;
        this.lastImeBottom = insets2.bottom;
        return WindowInsetsCompat.CONSUMED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$5(FrameLayout frameLayout) {
        WindowInsetsCompat rootWindowInsets;
        int iMax;
        try {
            SwipeRefreshLayout swipeRefreshLayout = this.swipeRefresh;
            if (swipeRefreshLayout != null && this.fsView == null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) swipeRefreshLayout.getLayoutParams();
                if (layoutParams.topMargin == 0 && (rootWindowInsets = ViewCompat.getRootWindowInsets(frameLayout)) != null && rootWindowInsets.isVisible(WindowInsetsCompat.Type.statusBars()) && (iMax = Math.max(rootWindowInsets.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.statusBars()).top, statusBarHeightFallback())) > 0) {
                    applySafeArea(layoutParams.leftMargin, iMax, layoutParams.rightMargin, layoutParams.bottomMargin, 0);
                }
            }
        } catch (Exception unused) {
        }
    }

    static /* synthetic */ void lambda$onCreate$6(FrameLayout frameLayout) {
        frameLayout.animate().cancel();
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(0);
        frameLayout.animate().alpha(1.0f).setDuration(120L).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$8(final Runnable runnable) {
        this.webView.evaluateJavascript("(function(){try{var b=document.body;if(!b)return true;if((b.innerText||'').trim().length>0)return false;return b.querySelectorAll('img,video,canvas,svg,iframe,input,button').length===0;}catch(e){return false;}})()", new ValueCallback() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda44
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                MainActivity.lambda$onCreate$7(runnable, (String) obj);
            }
        });
    }

    static /* synthetic */ void lambda$onCreate$7(Runnable runnable, String str) {
        if ("true".equals(str)) {
            runnable.run();
        }
    }

    static /* synthetic */ void lambda$onCreate$9(boolean[] zArr, FrameLayout frameLayout, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        try {
            frameLayout.getViewTreeObserver().removeOnPreDrawListener(onPreDrawListener);
        } catch (Exception unused) {
        }
        frameLayout.invalidate();
    }

    /* JADX INFO: renamed from: com.archdroidv1.a0.a0.MainActivity$5, reason: invalid class name */
    class AnonymousClass5 extends OnBackPressedCallback {
        AnonymousClass5(boolean z) {
            super(z);
        }

        @Override // androidx.activity.OnBackPressedCallback
        public void handleOnBackPressed() {
            if (MainActivity.this.fsView != null) {
                MainActivity.this.exitVideoFullscreen();
                return;
            }
            if (MainActivity.this.webView.canGoBack()) {
                MainActivity.this.webView.goBack();
                return;
            }
            if (MainActivity.this.exitDialogPending) {
                return;
            }
            if (MainActivity.this.exitDialog == null || !MainActivity.this.exitDialog.isShowing()) {
                if (!MainActivity.this.canShowDialog()) {
                    setEnabled(false);
                    MainActivity.this.getOnBackPressedDispatcher().onBackPressed();
                } else {
                    MainActivity.this.showThemedExitDialog(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$5$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.lambda$handleOnBackPressed$0();
                        }
                    });
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$handleOnBackPressed$0() {
            setEnabled(false);
            MainActivity.this.getOnBackPressedDispatcher().onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$11(SplashController splashController, final FrameLayout frameLayout) {
        splashController.show();
        this.webView.getSettings().setCacheMode(2);
        this.webView.reload();
        this.webView.getSettings().setCacheMode(1);
        frameLayout.animate().alpha(0.0f).setDuration(180L).withEndAction(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.lambda$onCreate$10(frameLayout);
            }
        }).start();
    }

    static /* synthetic */ void lambda$onCreate$10(FrameLayout frameLayout) {
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(1.0f);
    }

    /* JADX INFO: renamed from: com.archdroidv1.a0.a0.MainActivity$6, reason: invalid class name */
    class AnonymousClass6 {
        final /* synthetic */ Runnable[] val$doRetry;

        AnonymousClass6(Runnable[] runnableArr) {
            this.val$doRetry = runnableArr;
        }

        @JavascriptInterface
        public void retry() {
            MainActivity mainActivity = MainActivity.this;
            final Runnable[] runnableArr = this.val$doRetry;
            mainActivity.runOnUiThread(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$6$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    runnableArr[0].run();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$back$1() {
            MainActivity.this.getOnBackPressedDispatcher().onBackPressed();
        }

        @JavascriptInterface
        public void back() {
            MainActivity.this.runOnUiThread(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$6$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$back$1();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$12(View view) {
        if (this.webView.onCheckIsTextEditor()) {
            return false;
        }
        WebView.HitTestResult hitTestResult = this.webView.getHitTestResult();
        return hitTestResult == null || hitTestResult.getType() != 9;
    }

    /* JADX INFO: renamed from: com.archdroidv1.a0.a0.MainActivity$7, reason: invalid class name */
    class AnonymousClass7 extends ConnectivityManager.NetworkCallback {
        final /* synthetic */ Runnable[] val$doRetry;
        final /* synthetic */ FrameLayout val$errorView;

        AnonymousClass7(FrameLayout frameLayout, Runnable[] runnableArr) {
            this.val$errorView = frameLayout;
            this.val$doRetry = runnableArr;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            super.onAvailable(network);
            MainActivity mainActivity = MainActivity.this;
            final FrameLayout frameLayout = this.val$errorView;
            final Runnable[] runnableArr = this.val$doRetry;
            mainActivity.runOnUiThread(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$7$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MainActivity.AnonymousClass7.lambda$onAvailable$0(frameLayout, runnableArr);
                }
            });
        }

        static /* synthetic */ void lambda$onAvailable$0(FrameLayout frameLayout, Runnable[] runnableArr) {
            if (frameLayout.getVisibility() == 0) {
                runnableArr[0].run();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$13(SplashController splashController, Runnable runnable) {
        splashController.hide();
        runnable.run();
        this.webView.setVisibility(0);
        this.webView.animate().cancel();
        this.webView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(new DecelerateInterpolator()).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$15(final long[] jArr, final boolean[] zArr, final Runnable runnable, final Runnable[] runnableArr) {
        this.webView.evaluateJavascript("(function(){try{var b=document.body;if(!b)return 0;if((b.innerText||'').trim().length>0)return 1;var q=b.querySelectorAll('img,video,canvas,svg,iframe,input,button');for(var i=0;i<q.length&&i<40;i++){var r=q[i].getBoundingClientRect();if(r.width>=8&&r.height>=8)return 1;}return 0;}catch(e){return 1;}})()", new ValueCallback() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda24
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                this.f$0.lambda$onCreate$14(jArr, zArr, runnable, runnableArr, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$14(long[] jArr, boolean[] zArr, Runnable runnable, Runnable[] runnableArr, String str) {
        if ("1".equals(str) || System.currentTimeMillis() >= jArr[0]) {
            zArr[0] = false;
            runnable.run();
        } else {
            this.webView.postDelayed(runnableArr[0], 100L);
        }
    }

    /* JADX INFO: renamed from: com.archdroidv1.a0.a0.MainActivity$8, reason: invalid class name */
    class AnonymousClass8 extends WebViewClient {
        final /* synthetic */ FrameLayout val$errorView;
        final /* synthetic */ WebView val$errorWeb;
        final /* synthetic */ boolean[] val$hasLoadedOnce;
        final /* synthetic */ SplashController val$loading;
        final /* synthetic */ BouncingDotsView val$navDots;
        final /* synthetic */ FrameLayout val$navOverlay;
        final /* synthetic */ SkeletonView val$navSkeleton;
        final /* synthetic */ Runnable val$releaseFirstFrame;
        final /* synthetic */ long[] val$revealDeadline;
        final /* synthetic */ Runnable[] val$revealPoll;
        final /* synthetic */ boolean[] val$revealWaiting;
        final /* synthetic */ Runnable val$revealWebView;
        final /* synthetic */ Runnable val$showNavOverlay;
        private boolean hasError = false;
        private final LruCache<String, byte[]> embedCache = new LruCache<String, byte[]>((int) Math.min(33554432L, Runtime.getRuntime().maxMemory() / 8)) { // from class: com.archdroidv1.a0.a0.MainActivity.8.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.util.LruCache
            public int sizeOf(String str, byte[] bArr) {
                return bArr.length;
            }
        };

        AnonymousClass8(boolean[] zArr, SkeletonView skeletonView, BouncingDotsView bouncingDotsView, FrameLayout frameLayout, Runnable runnable, Runnable runnable2, boolean[] zArr2, long[] jArr, Runnable[] runnableArr, SplashController splashController, Runnable runnable3, FrameLayout frameLayout2, WebView webView) {
            this.val$hasLoadedOnce = zArr;
            this.val$navSkeleton = skeletonView;
            this.val$navDots = bouncingDotsView;
            this.val$navOverlay = frameLayout;
            this.val$showNavOverlay = runnable;
            this.val$revealWebView = runnable2;
            this.val$revealWaiting = zArr2;
            this.val$revealDeadline = jArr;
            this.val$revealPoll = runnableArr;
            this.val$loading = splashController;
            this.val$releaseFirstFrame = runnable3;
            this.val$errorView = frameLayout2;
            this.val$errorWeb = webView;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            this.hasError = false;
            webView.evaluateJavascript(MainActivity.ZOOM_LOCK_JS, null);
            webView.evaluateJavascript(MainActivity.VIDEO_LOADER_JS, null);
            webView.evaluateJavascript(MainActivity.CLICK_LOADER_JS, null);
            webView.evaluateJavascript(MainActivity.DOWNLOAD_NAME_JS, null);
            webView.evaluateJavascript(MainActivity.NATIVE_FEEL_JS, null);
            webView.evaluateJavascript(MainActivity.ELASTIC_PULL_JS, null);
            webView.evaluateJavascript(MainActivity.RESOURCE_ERROR_JS, null);
            if (!MainActivity.this.documentStartScriptSupported) {
                webView.evaluateJavascript(MainActivity.SHOW_OPEN_FILE_PICKER_POLYFILL, null);
            }
            boolean z = this.val$hasLoadedOnce[0];
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            Uri url = webResourceRequest.getUrl();
            if (webResourceRequest.isForMainFrame() || webResourceRequest.hasGesture()) {
                return MainActivity.this.handleExternalScheme(url, webView);
            }
            return false;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            MainActivity.this.swipeRefresh.setRefreshing(false);
            MainActivity.this.refreshDialogTheme();
            this.val$navOverlay.removeCallbacks(this.val$showNavOverlay);
            this.val$navOverlay.animate().cancel();
            ViewPropertyAnimator duration = this.val$navOverlay.animate().alpha(0.0f).setDuration(180L);
            final FrameLayout frameLayout = this.val$navOverlay;
            duration.withEndAction(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$8$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    frameLayout.setVisibility(8);
                }
            }).start();
            if (this.hasError) {
                return;
            }
            if (this.val$hasLoadedOnce[0]) {
                this.val$revealWebView.run();
            } else {
                boolean[] zArr = this.val$revealWaiting;
                if (!zArr[0]) {
                    zArr[0] = true;
                    this.val$revealDeadline[0] = System.currentTimeMillis() + 2500;
                    this.val$revealPoll[0].run();
                }
            }
            try {
                int currentIndex = webView.copyBackForwardList().getCurrentIndex();
                if (this.val$hasLoadedOnce[0] && MainActivity.this.lastNavIndex >= 0 && currentIndex != MainActivity.this.lastNavIndex) {
                    float f = MainActivity.this.getResources().getDisplayMetrics().density * 28.0f;
                    if (currentIndex <= MainActivity.this.lastNavIndex) {
                        f = -f;
                    }
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(MainActivity.this.swipeRefresh, (Property<SwipeRefreshLayout, Float>) View.TRANSLATION_X, f, 0.0f);
                    objectAnimatorOfFloat.setDuration(220L);
                    objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                    objectAnimatorOfFloat.start();
                }
                MainActivity.this.lastNavIndex = currentIndex;
            } catch (Exception unused) {
            }
            this.val$hasLoadedOnce[0] = true;
            webView.evaluateJavascript(MainActivity.ZOOM_LOCK_JS, null);
            webView.evaluateJavascript(MainActivity.VIDEO_LOADER_JS, null);
            webView.evaluateJavascript(MainActivity.CLICK_LOADER_JS, null);
            webView.evaluateJavascript(MainActivity.DOWNLOAD_NAME_JS, null);
            webView.evaluateJavascript(MainActivity.NATIVE_FEEL_JS, null);
            webView.evaluateJavascript(MainActivity.ELASTIC_PULL_JS, null);
            webView.evaluateJavascript("(function(){try{var vp=document.querySelector('meta[name=\"viewport\"]');if(!vp){vp=document.createElement('meta');vp.setAttribute('name','viewport');document.head.appendChild(vp);}if(!document.getElementById('__androidViewportFix')){var st=document.createElement('style');st.id='__androidViewportFix';st.textContent='html,body{-webkit-text-size-adjust:100%!important;text-size-adjust:100%!important;}';document.head.appendChild(st);}}catch(e){}try{var m=document.querySelector('meta[name=\"theme-color\"]');if(m&&window.AndroidBridge&&AndroidBridge.applyThemeColor){AndroidBridge.applyThemeColor(m.getAttribute('content')||'');}}catch(e){}try{if(window.AndroidBridge&&AndroidBridge.applyPageBackground){var pickBg=function(px,py){var chain=[];var e=document.elementFromPoint(px==null?Math.floor(window.innerWidth/2):px,py==null?window.innerHeight-2:py);while(e){chain.push(e);e=e.parentElement;}if(document.body&&chain.indexOf(document.body)<0)chain.push(document.body);if(chain.indexOf(document.documentElement)<0)chain.push(document.documentElement);var parse=function(s){if(!s)return null;var a=s.indexOf('(');var b=s.indexOf(')');if(a<0||b<0)return null;var v=s.substring(a+1,b).split(',');if(v.length<3)return null;var al=v.length>3?parseFloat(v[3]):1;var r=parseInt(v[0],10),g=parseInt(v[1],10),bl=parseInt(v[2],10);if(isNaN(r)||isNaN(g)||isNaN(bl))return null;return{r:r,g:g,b:bl,a:al};};var hex=function(c){var h=function(n){n=Math.max(0,Math.min(255,n));return (n<16?'0':'')+n.toString(16);};return '#'+h(c.r)+h(c.g)+h(c.b);};for(var k=0;k<chain.length;k++){var c=parse(getComputedStyle(chain[k]).backgroundColor);if(c&&c.a>=0.99)return hex(c);}var t=parse(getComputedStyle(document.body||document.documentElement).color);if(t&&(0.299*t.r+0.587*t.g+0.114*t.b)/255>0.6)return '#050505';return '#ffffff';};var sendBg=function(){try{var h=pickBg();if(h!==window.__androidBgLast){window.__androidBgLast=h;AndroidBridge.applyPageBackground(h);}if(AndroidBridge.applyEdgeColors){var tp=pickBg(Math.floor(window.innerWidth/2),1);var lf=pickBg(1,Math.floor(window.innerHeight/2));var rt=pickBg(window.innerWidth-2,Math.floor(window.innerHeight/2));var ek=tp+lf+rt+h;if(ek!==window.__androidEdgeLast){window.__androidEdgeLast=ek;AndroidBridge.applyEdgeColors(tp,lf,rt);}}}catch(e){}};sendBg();if(!window.__androidBgBound){window.__androidBgBound=true;document.addEventListener('focusin',sendBg,true);var lastTs=0;document.addEventListener('touchstart',function(){var n=Date.now();if(n-lastTs<800)return;lastTs=n;sendBg();},{capture:true,passive:true});window.addEventListener('resize',sendBg);try{var bgT=null;var bgSched=function(){if(bgT)return;bgT=setTimeout(function(){bgT=null;sendBg();},150);};new MutationObserver(bgSched).observe(document.documentElement,{attributes:true,attributeFilter:['class','style','data-theme']});if(document.body)new MutationObserver(bgSched).observe(document.body,{attributes:true,attributeFilter:['class','style']});}catch(e){}}}}catch(e){}try{if(!window.__androidHapticsBound){window.__androidHapticsBound=true;document.addEventListener('click',function(e){var t=e.target;var el=t&&t.closest?t.closest('button,a,[role=\"button\"],input[type=\"button\"],input[type=\"submit\"]'):null;if(el&&window.AndroidBridge&&AndroidBridge.vibrate){AndroidBridge.vibrate();}},true);}}catch(e){}try{if(window.AndroidBridge&&AndroidBridge.share&&!navigator.share){navigator.share=function(data){data=data||{};try{AndroidBridge.share(String(data.title||''),String(data.text||''),String(data.url||''));return Promise.resolve();}catch(e){return Promise.reject(e);}};navigator.canShare=function(){return true;};}}catch(e){}try{if(!window.__androidScrollBound){window.__androidScrollBound=true;var pending=false,lastPos=false;window.addEventListener('scroll',function(e){if(pending)return;pending=true;requestAnimationFrame(function(){pending=false;var el=(e.target&&e.target.nodeType===1)?e.target:document.scrollingElement;var top=el?el.scrollTop:0;var pos=top>0;if(pos!==lastPos){lastPos=pos;if(window.AndroidBridge&&AndroidBridge.reportScrollTop){AndroidBridge.reportScrollTop(top|0);}}});},true);}}catch(e){}})();", null);
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            String string = webResourceRequest.getUrl().toString();
            if (!string.startsWith(MainActivity.EMBED_HOST)) {
                return super.shouldInterceptRequest(webView, webResourceRequest);
            }
            String strSubstring = string.substring(MainActivity.EMBED_HOST.length());
            int length = strSubstring.length();
            int iIndexOf = strSubstring.indexOf(63);
            if (iIndexOf >= 0 && iIndexOf < length) {
                length = iIndexOf;
            }
            int iIndexOf2 = strSubstring.indexOf(35);
            if (iIndexOf2 >= 0 && iIndexOf2 < length) {
                length = iIndexOf2;
            }
            String strSubstring2 = strSubstring.substring(0, length);
            if (strSubstring2.isEmpty()) {
                strSubstring2 = "index.html";
            }
            byte[] bArr = this.embedCache.get(strSubstring2);
            if (bArr == null && (bArr = EmbeddedAssets.get(strSubstring2)) != null) {
                this.embedCache.put(strSubstring2, bArr);
            }
            if (bArr == null) {
                return super.shouldInterceptRequest(webView, webResourceRequest);
            }
            return new WebResourceResponse(guessEmbeddedMime(strSubstring2), "UTF-8", new ByteArrayInputStream(bArr));
        }

        private String guessEmbeddedMime(String str) {
            String lowerCase = str.toLowerCase();
            if (lowerCase.endsWith(".html") || lowerCase.endsWith(".htm")) {
                return "text/html";
            }
            if (lowerCase.endsWith(".css")) {
                return "text/css";
            }
            if (lowerCase.endsWith(".js") || lowerCase.endsWith(".mjs")) {
                return "application/javascript";
            }
            if (lowerCase.endsWith(".json")) {
                return "application/json";
            }
            if (lowerCase.endsWith(".svg")) {
                return "image/svg+xml";
            }
            if (lowerCase.endsWith(".png")) {
                return "image/png";
            }
            if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg")) {
                return "image/jpeg";
            }
            return lowerCase.endsWith(".gif") ? "image/gif" : lowerCase.endsWith(".webp") ? "image/webp" : lowerCase.endsWith(".woff2") ? "font/woff2" : lowerCase.endsWith(".woff") ? "font/woff" : lowerCase.endsWith(".ttf") ? "font/ttf" : lowerCase.endsWith(".ico") ? "image/x-icon" : "application/octet-stream";
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            if (webResourceRequest.isForMainFrame()) {
                showOffline(String.valueOf(webResourceError.getDescription()), webResourceRequest.getUrl().toString());
            } else {
                MainActivity.this.reportFrameFailure(webView, webResourceRequest.getUrl().toString());
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            int statusCode = webResourceResponse.getStatusCode();
            if (statusCode < 400 || statusCode == 401 || statusCode == 407) {
                return;
            }
            if (webResourceRequest.isForMainFrame() && this.val$hasLoadedOnce[0] && !"GET".equalsIgnoreCase(webResourceRequest.getMethod())) {
                return;
            }
            if (webResourceRequest.isForMainFrame()) {
                showOffline("HTTP " + statusCode, webResourceRequest.getUrl().toString());
                return;
            }
            MainActivity.this.reportFrameFailure(webView, webResourceRequest.getUrl().toString());
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            showOffline(str, str2);
        }

        private void showOffline(String str, String str2) {
            this.hasError = true;
            this.val$navOverlay.removeCallbacks(this.val$showNavOverlay);
            this.val$navOverlay.animate().cancel();
            this.val$navOverlay.setVisibility(8);
            this.val$loading.hideImmediate();
            this.val$releaseFirstFrame.run();
            MainActivity.this.webView.setVisibility(8);
            MainActivity.this.webView.setAlpha(0.0f);
            MainActivity.this.webView.setScaleX(0.97f);
            MainActivity.this.webView.setScaleY(0.97f);
            int color = Color.parseColor(MainActivity.this.isOfflineError(str) ? "#FFFFFF" : "#0A0A0B");
            this.val$errorView.setBackgroundColor(color);
            this.val$errorWeb.setBackgroundColor(color);
            this.val$errorWeb.loadDataWithBaseURL(UrlObfuscator.decode(new int[]{40, 43, 10, 237, 207, 225, 213, 54, 93, 37, 4, 250, 198, 253, 158, 126, 83, 46, 2, 162}, 64), MainActivity.this.renderErrorPage(str, str2), "text/html", "UTF-8", null);
            this.val$errorView.setVisibility(0);
            this.val$errorView.setAlpha(0.0f);
            this.val$errorView.animate().alpha(1.0f).setDuration(220L).start();
        }
    }

    /* JADX INFO: renamed from: com.archdroidv1.a0.a0.MainActivity$9, reason: invalid class name */
    class AnonymousClass9 extends WebChromeClient {
        AnonymousClass9() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
            return MainActivity.this.showJsAlert(str, str2, jsResult);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
            return MainActivity.this.showJsConfirm(str, str2, jsResult);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
            return MainActivity.this.showJsPrompt(str, str2, str3, jsPromptResult);
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            MainActivity.this.enterVideoFullscreen(view, customViewCallback);
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            MainActivity.this.exitVideoFullscreen();
        }

        @Override // android.webkit.WebChromeClient
        public Bitmap getDefaultVideoPoster() {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.eraseColor(0);
            return bitmapCreateBitmap;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            if (MainActivity.this.filePathCallback != null) {
                MainActivity.this.filePathCallback.onReceiveValue(null);
            }
            MainActivity.this.filePathCallback = valueCallback;
            try {
                MainActivity.this.startActivityForResult(fileChooserParams.createIntent(), MainActivity.FILE_CHOOSER_REQUEST_CODE);
                return true;
            } catch (ActivityNotFoundException unused) {
                MainActivity.this.filePathCallback = null;
                return false;
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onPermissionRequest(PermissionRequest permissionRequest) {
            List listAsList = Arrays.asList(permissionRequest.getResources());
            ArrayList<String> arrayList = new ArrayList();
            if (listAsList.contains("android.webkit.resource.VIDEO_CAPTURE")) {
                arrayList.add("android.permission.CAMERA");
            }
            if (listAsList.contains("android.webkit.resource.AUDIO_CAPTURE")) {
                arrayList.add("android.permission.RECORD_AUDIO");
            }
            if (arrayList.isEmpty()) {
                permissionRequest.deny();
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (String str : arrayList) {
                if (MainActivity.this.checkSelfPermission(str) != 0) {
                    arrayList2.add(str);
                }
            }
            if (arrayList2.isEmpty()) {
                permissionRequest.grant(permissionRequest.getResources());
            } else {
                MainActivity.this.pendingWebPermissionRequest = permissionRequest;
                MainActivity.this.requestPermissions((String[]) arrayList2.toArray(new String[0]), MainActivity.WEB_MEDIA_PERMISSION_REQUEST_CODE);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
            boolean z = MainActivity.this.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0;
            boolean z2 = MainActivity.this.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0;
            if (z || z2) {
                callback.invoke(str, true, true);
                return;
            }
            MainActivity.this.pendingGeoOrigin = str;
            MainActivity.this.pendingGeoCallback = callback;
            MainActivity.this.requestPermissions(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, MainActivity.LOCATION_PERMISSION_REQUEST_CODE);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
            final WebView webView2 = new WebView(MainActivity.this);
            WebSettings settings = webView2.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setSupportZoom(false);
            settings.setBuiltInZoomControls(false);
            settings.setDisplayZoomControls(false);
            settings.setTextZoom(100);
            settings.setUserAgentString(DESKTOP_UA);
            settings.setUseWideViewPort(true);
            settings.setLoadWithOverviewMode(true);
            webView2.setVerticalScrollBarEnabled(false);
            webView2.setHorizontalScrollBarEnabled(false);
            final Dialog dialog = new Dialog(MainActivity.this, android.R.style.Theme.Black.NoTitleBar.Fullscreen);
            FrameLayout frameLayout = new FrameLayout(MainActivity.this);
            frameLayout.setBackgroundColor(Color.parseColor("#000000"));
            frameLayout.addView(webView2, new FrameLayout.LayoutParams(-1, -1));
            final FrameLayout frameLayout2 = new FrameLayout(MainActivity.this);
            frameLayout2.setBackgroundColor(Color.parseColor("#000000"));
            BouncingDotsView bouncingDotsView = new BouncingDotsView(MainActivity.this, Color.parseColor("#F2F2EE"));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (MainActivity.this.getResources().getDisplayMetrics().density * 84.0f), (int) (MainActivity.this.getResources().getDisplayMetrics().density * 36.0f));
            layoutParams.gravity = 17;
            frameLayout2.addView(bouncingDotsView, layoutParams);
            frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
            final Runnable runnable = new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$9$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    MainActivity.AnonymousClass9.lambda$onCreateWindow$1(frameLayout2);
                }
            };
            frameLayout2.postDelayed(runnable, 12000L);
            dialog.setContentView(frameLayout);
            dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.archdroidv1.a0.a0.MainActivity$9$$ExternalSyntheticLambda2
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    webView2.destroy();
                }
            });
            dialog.show();
            webView2.setWebViewClient(new WebViewClient() { // from class: com.archdroidv1.a0.a0.MainActivity.9.1
                @Override // android.webkit.WebViewClient
                public void onPageStarted(WebView webView3, String str, Bitmap bitmap) {
                    super.onPageStarted(webView3, str, bitmap);
                    if (str != null && MainActivity.this.openChatLinkExternally(Uri.parse(str))) {
                        webView3.stopLoading();
                        dialog.dismiss();
                    } else {
                        webView3.evaluateJavascript(MainActivity.ZOOM_LOCK_JS, null);
                        webView3.evaluateJavascript(MainActivity.VIDEO_LOADER_JS, null);
                        webView3.evaluateJavascript(MainActivity.NATIVE_FEEL_JS, null);
                        webView3.evaluateJavascript(MainActivity.RESOURCE_ERROR_JS, null);
                    }
                }

                @Override // android.webkit.WebViewClient
                public void onPageFinished(WebView webView3, String str) {
                    super.onPageFinished(webView3, str);
                    webView3.evaluateJavascript(MainActivity.ZOOM_LOCK_JS, null);
                    runnable.run();
                }

                @Override // android.webkit.WebViewClient
                public void onReceivedError(WebView webView3, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                    super.onReceivedError(webView3, webResourceRequest, webResourceError);
                    if (webResourceRequest.isForMainFrame()) {
                        runnable.run();
                        String string = webResourceRequest.getUrl().toString();
                        webView3.loadDataWithBaseURL(string, MainActivity.this.renderErrorPage(String.valueOf(webResourceError.getDescription()), string), "text/html", "UTF-8", string);
                    }
                }

                @Override // android.webkit.WebViewClient
                public void onReceivedHttpError(WebView webView3, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                    super.onReceivedHttpError(webView3, webResourceRequest, webResourceResponse);
                    int statusCode = webResourceResponse.getStatusCode();
                    if (statusCode < 400 || statusCode == 401 || statusCode == 407) {
                        return;
                    }
                    String string = webResourceRequest.getUrl().toString();
                    if (webResourceRequest.isForMainFrame()) {
                        runnable.run();
                        webView3.loadDataWithBaseURL(string, MainActivity.this.renderErrorPage("HTTP " + statusCode, string), "text/html", "UTF-8", string);
                        return;
                    }
                    MainActivity.this.reportFrameFailure(webView3, string);
                }

                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView3, WebResourceRequest webResourceRequest) {
                    Uri url = webResourceRequest.getUrl();
                    if (MainActivity.this.openChatLinkExternally(url)) {
                        dialog.dismiss();
                        return true;
                    }
                    String scheme = url.getScheme();
                    if (scheme == null || scheme.equals(ProxyConfig.MATCH_HTTP) || scheme.equals(ProxyConfig.MATCH_HTTPS)) {
                        return false;
                    }
                    try {
                        MainActivity.this.startActivity(new Intent("android.intent.action.VIEW", url));
                    } catch (ActivityNotFoundException unused) {
                    }
                    dialog.dismiss();
                    return true;
                }
            });
            webView2.setWebChromeClient(new WebChromeClient() { // from class: com.archdroidv1.a0.a0.MainActivity.9.2
                @Override // android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView3, int i) {
                    if (i >= 85) {
                        runnable.run();
                    }
                }

                @Override // android.webkit.WebChromeClient
                public void onCloseWindow(WebView webView3) {
                    dialog.dismiss();
                }
            });
            ((WebView.WebViewTransport) message.obj).setWebView(webView2);
            message.sendToTarget();
            return true;
        }

        static /* synthetic */ void lambda$onCreateWindow$1(final FrameLayout frameLayout) {
            if (frameLayout.getVisibility() != 0) {
                return;
            }
            frameLayout.animate().alpha(0.0f).setDuration(180L).withEndAction(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$9$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    frameLayout.setVisibility(8);
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$16(String str, String str2, String str3, String str4, long j) {
        startDownload(str, str2, str3, str4);
    }

    private String baseUrl() {
        return EMBED_HOST + "index.html";
    }

    private String resolveStartUrl(Intent intent) {
        String stringExtra;
        if (intent == null) {
            return baseUrl();
        }
        String action = intent.getAction();
        if ("android.intent.action.VIEW".equals(action) && intent.getData() != null) {
            Uri data = intent.getData();
            StringBuilder sb = new StringBuilder(baseUrl());
            String path = data.getPath();
            String query = data.getQuery();
            String fragment = data.getFragment();
            if (query != null && !query.isEmpty()) {
                sb.append('?');
                sb.append(query);
            }
            if (fragment != null && !fragment.isEmpty()) {
                sb.append('#');
                sb.append(fragment);
            } else if (path != null && !path.isEmpty() && !"/".equals(path)) {
                sb.append('#');
                sb.append(path);
            }
            return sb.toString();
        }
        if ("android.intent.action.SEND".equals(action) && AssetHelper.DEFAULT_MIME_TYPE.equals(intent.getType()) && (stringExtra = intent.getStringExtra("android.intent.extra.TEXT")) != null && !stringExtra.isEmpty()) {
            try {
                return baseUrl() + "?shared_text=" + URLEncoder.encode(stringExtra, "UTF-8");
            } catch (UnsupportedEncodingException unused) {
                return baseUrl();
            }
        }
        return baseUrl();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        if (this.webView == null || intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("shortcut_action");
        if ("reload".equals(stringExtra)) {
            this.webView.getSettings().setCacheMode(2);
            this.webView.reload();
            this.webView.getSettings().setCacheMode(1);
        } else if ("home".equals(stringExtra)) {
            this.webView.loadUrl(baseUrl());
            this.webView.clearHistory();
        } else {
            String strResolveStartUrl = resolveStartUrl(intent);
            if (strResolveStartUrl.equals(baseUrl())) {
                return;
            }
            this.webView.loadUrl(strResolveStartUrl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class AndroidBridge {
        @JavascriptInterface
        public void openDesktopUrl(String str) {
            if (str == null || str.trim().isEmpty()) {
                return;
            }
            final String url = str.trim();
            new Handler(Looper.getMainLooper()).post(new Runnable() {
                @Override
                public void run() {
                    // Load as a top-level page in this WebView. A nested frame is
                    // blocked by most desktop sites (X-Frame-Options / CSP frame-ancestors).
                    MainActivity.this.webView.getSettings().setUserAgentString(DESKTOP_UA);
                    MainActivity.this.webView.loadUrl(url);
                }
            });
        }

        @JavascriptInterface
        public boolean supportsDesktopBrowser() {
            return true;
        }

        @JavascriptInterface
        public boolean supportsDownloadProgress() {
            return true;
        }

        private AndroidBridge() {
        }

        @JavascriptInterface
        public void noteDownloadName(String str, String str2) {
            if (str == null || str2 == null) {
                return;
            }
            try {
                if (str2.isEmpty()) {
                    return;
                }
                if (MainActivity.this.downloadNames.size() > 40) {
                    MainActivity.this.downloadNames.clear();
                }
                MainActivity.this.downloadNames.put(MainActivity.downloadKey(str), str2);
            } catch (Exception unused) {
            }
        }

        @JavascriptInterface
        public void blobSaveBegin(String str, String str2) {
            try {
                if (MainActivity.this.blobOut != null) {
                    try {
                        MainActivity.this.blobOut.close();
                    } catch (Exception unused) {
                    }
                }
                if (MainActivity.this.blobTmp != null) {
                    MainActivity.this.blobTmp.delete();
                }
                MainActivity mainActivity = MainActivity.this;
                mainActivity.blobTmp = File.createTempFile("blob", ".tmp", mainActivity.getCacheDir());
                MainActivity.this.blobOut = new FileOutputStream(MainActivity.this.blobTmp);
                MainActivity.this.blobName = str;
                MainActivity.this.blobMime = str2;
            } catch (Exception unused2) {
                blobSaveFailed();
            }
        }

        @JavascriptInterface
        public void blobSaveChunk(String str) {
            try {
                if (MainActivity.this.blobOut == null) {
                    return;
                }
                MainActivity.this.blobOut.write(Base64.decode(str, 0));
            } catch (Exception unused) {
                blobSaveFailed();
            }
        }

        @JavascriptInterface
        public void blobSaveEnd() {
            try {
                if (MainActivity.this.blobOut != null && MainActivity.this.blobTmp != null) {
                    MainActivity.this.blobOut.close();
                    File file = MainActivity.this.blobTmp;
                    String str = MainActivity.this.blobName;
                    String str2 = MainActivity.this.blobMime;
                    MainActivity.this.blobOut = null;
                    MainActivity.this.blobTmp = null;
                    MainActivity.this.finishInlineSave(file, str, str2);
                }
            } catch (Exception unused) {
                blobSaveFailed();
            }
        }

        @JavascriptInterface
        public void blobSaveFailed() {
            try {
                if (MainActivity.this.blobOut != null) {
                    MainActivity.this.blobOut.close();
                }
            } catch (Exception unused) {
            }
            if (MainActivity.this.blobTmp != null) {
                MainActivity.this.blobTmp.delete();
            }
            MainActivity.this.blobOut = null;
            MainActivity.this.blobTmp = null;
            MainActivity.this.runOnUiThread(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$AndroidBridge$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$blobSaveFailed$0();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$blobSaveFailed$0() {
            Toast.makeText(MainActivity.this, "Download failed: could not read this file", 1).show();
            MainActivity.this.notifyDownloadResult(false);
        }

        @JavascriptInterface
        public void vibrate() {
            MainActivity.this.runOnUiThread(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$AndroidBridge$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$vibrate$1();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$vibrate$1() {
            if (MainActivity.this.vibrator == null || !MainActivity.this.vibrator.hasVibrator()) {
                return;
            }
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    MainActivity.this.vibrator.vibrate(VibrationEffect.createOneShot(12L, -1));
                } else {
                    MainActivity.this.vibrator.vibrate(12L);
                }
            } catch (SecurityException unused) {
            }
        }

        @JavascriptInterface
        public void reportScrollTop(int i) {
            MainActivity.this.lastKnownScrollTop = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setPullToRefreshEnabled$2(boolean z) {
            MainActivity.this.swipeRefresh.setEnabled(z);
        }

        @JavascriptInterface
        public void setPullToRefreshEnabled(final boolean z) {
            MainActivity.this.runOnUiThread(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$AndroidBridge$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$setPullToRefreshEnabled$2(z);
                }
            });
        }

        @JavascriptInterface
        public void share(final String str, final String str2, final String str3) {
            MainActivity.this.runOnUiThread(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$AndroidBridge$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$share$3(str2, str3, str);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$share$3(String str, String str2, String str3) {
            if (str == null) {
                str = "";
            }
            if (str2 != null) {
                try {
                    if (!str2.isEmpty()) {
                        if (!str.isEmpty()) {
                            str2 = str + "\n" + str2;
                        }
                        str = str2;
                    }
                } catch (Exception unused) {
                    return;
                }
            }
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(AssetHelper.DEFAULT_MIME_TYPE);
            if (str3 != null && !str3.isEmpty()) {
                intent.putExtra("android.intent.extra.SUBJECT", str3);
            }
            intent.putExtra("android.intent.extra.TEXT", str);
            MainActivity.this.startActivity(Intent.createChooser(intent, null));
        }

        @JavascriptInterface
        public void showNotification(final String str, final String str2) {
            MainActivity.this.runOnUiThread(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$AndroidBridge$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$showNotification$4(str, str2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$showNotification$4(String str, String str2) {
            NotificationManager notificationManager = (NotificationManager) MainActivity.this.getSystemService("notification");
            if (notificationManager == null) {
                return;
            }
            if (Build.VERSION.SDK_INT < 33 || MainActivity.this.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
                if (str == null || str.trim().isEmpty()) {
                    str = "ArchDroid v1.0.0";
                }
                if (str2 == null) {
                    str2 = "";
                }
                notificationManager.notify((int) System.currentTimeMillis(), new NotificationCompat.Builder(MainActivity.this, "default").setSmallIcon(android.R.drawable.ic_dialog_info).setContentTitle(str).setContentText(str2).setStyle(new NotificationCompat.BigTextStyle().bigText(str2)).setAutoCancel(true).setPriority(0).build());
            }
        }

        @JavascriptInterface
        public void openExternal(final String str) {
            if (str == null || str.isEmpty()) {
                return;
            }
            MainActivity.this.runOnUiThread(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$AndroidBridge$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$openExternal$5(str);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$openExternal$5(String str) {
            try {
                MainActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            } catch (Exception unused) {
            }
        }

        @JavascriptInterface
        public void applyThemeColor(final String str) {
            if (str == null || !str.matches("^#([A-Fa-f0-9]{6}|[A-Fa-f0-9]{3})$")) {
                return;
            }
            if (str.length() == 4) {
                str = "#" + str.charAt(1) + str.charAt(1) + str.charAt(2) + str.charAt(2) + str.charAt(3) + str.charAt(3);
            }
            MainActivity.this.runOnUiThread(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$AndroidBridge$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$applyThemeColor$6(str);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$applyThemeColor$6(String str) {
            try {
                int color = Color.parseColor(str);
                MainActivity.this.themeColorOverride = Integer.valueOf(color);
                MainActivity.this.paintSystemBarScrims(color);
            } catch (Exception unused) {
            }
        }

        @JavascriptInterface
        public void saveSkeleton(String str, String str2) {
            if (str == null || str2 == null || str.length() > 400 || str2.length() > 16000) {
                return;
            }
            try {
                if (new JSONArray(str2).length() < 4) {
                    return;
                }
                SharedPreferences sharedPreferences = MainActivity.this.getSharedPreferences("skeleton_v1", 0);
                JSONArray jSONArray = new JSONArray(sharedPreferences.getString("__idx", "[]"));
                JSONArray jSONArray2 = new JSONArray();
                for (int i = 0; i < jSONArray.length(); i++) {
                    String strOptString = jSONArray.optString(i);
                    if (!strOptString.equals(str)) {
                        jSONArray2.put(strOptString);
                    }
                }
                jSONArray2.put(str);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                while (jSONArray2.length() > 30) {
                    editorEdit.remove("p:" + jSONArray2.optString(0));
                    jSONArray2.remove(0);
                }
                editorEdit.putString("p:" + str, str2).putString("__idx", jSONArray2.toString()).apply();
            } catch (Exception unused) {
            }
        }

        @JavascriptInterface
        public void applyPageBackground(final String str) {
            if (str == null || !str.matches("^#[A-Fa-f0-9]{6}$")) {
                return;
            }
            MainActivity.this.runOnUiThread(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$AndroidBridge$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$applyPageBackground$7(str);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$applyPageBackground$7(String str) {
            try {
                int color = Color.parseColor(str);
                MainActivity.this.getWindow().setBackgroundDrawable(new ColorDrawable(color));
                if (MainActivity.this.rootLayout != null) {
                    MainActivity.this.rootLayout.setBackgroundColor(color);
                }
                if (MainActivity.this.webView != null) {
                    MainActivity.this.webView.setBackgroundColor(color);
                }
                if (MainActivity.this.navSkeletonRef != null) {
                    MainActivity.this.navSkeletonRef.setBase(color);
                }
                if (MainActivity.this.navDotsRef != null) {
                    MainActivity.this.navDotsRef.setColor(((((float) Color.red(color)) * 0.299f) + (((float) Color.green(color)) * 0.587f)) + (((float) Color.blue(color)) * 0.114f) < 140.0f ? -855314 : -15066598);
                }
                if (MainActivity.this.themeColorOverride == null) {
                    MainActivity.this.paintSystemBarScrims(color);
                }
            } catch (Exception unused) {
            }
        }

        @JavascriptInterface
        public void applyEdgeColors(final String str, final String str2, final String str3) {
            if (str == null || str2 == null || str3 == null || !str.matches("^#[A-Fa-f0-9]{6}$") || !str2.matches("^#[A-Fa-f0-9]{6}$") || !str3.matches("^#[A-Fa-f0-9]{6}$")) {
                return;
            }
            MainActivity.this.runOnUiThread(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$AndroidBridge$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$applyEdgeColors$8(str, str2, str3);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$applyEdgeColors$8(String str, String str2, String str3) {
            try {
                int color = Color.parseColor(str);
                if (MainActivity.this.leftScrim != null) {
                    MainActivity.this.leftScrim.setBackgroundColor(Color.parseColor(str2));
                }
                if (MainActivity.this.rightScrim != null) {
                    MainActivity.this.rightScrim.setBackgroundColor(Color.parseColor(str3));
                }
                if (MainActivity.this.themeColorOverride == null) {
                    if (MainActivity.this.topScrim != null) {
                        MainActivity.this.topScrim.setBackgroundColor(color);
                    }
                    WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(MainActivity.this.getWindow(), MainActivity.this.getWindow().getDecorView());
                    if (insetsController != null) {
                        insetsController.setAppearanceLightStatusBars(MainActivity.this.isLightColor(color));
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scrollFocusedFieldIntoView() {
        WebView webView = this.webView;
        if (webView == null) {
            return;
        }
        webView.evaluateJavascript("(function(){try{var p=document.getElementById('tabPanelOptions');if(!p||p.hidden||!p.classList.contains('is-active'))return;var a=document.activeElement;if(!a||a===document.body||!p.contains(a))return;var t=(a.tagName||'').toLowerCase();if(t!=='input'&&t!=='textarea'&&t!=='select'&&!a.isContentEditable)return;var r=a.getBoundingClientRect();var vv=window.visualViewport;var vh=vv?vv.height:window.innerHeight;var pad=16;var delta=0;if(r.bottom>vh-pad)delta=Math.min(r.bottom-(vh-pad),Math.max(24,vh*0.18));else if(r.top<pad)delta=-Math.min(pad-r.top,Math.max(16,vh*0.10));if(delta){var sc=a.closest('.content,.tabPanel,.options-content,[data-scroll-container]');if(sc&&sc.scrollHeight>sc.clientHeight){sc.scrollBy({top:delta,behavior:'auto'});}else{window.scrollBy({top:delta,behavior:'auto'});}}}catch(e){}})();", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: panFocusedFieldAboveKeyboard, reason: merged with bridge method [inline-methods] */
    public void lambda$onCreate$3(int i, int i2) {
        SwipeRefreshLayout swipeRefreshLayout;
        if (this.webView == null || (swipeRefreshLayout = this.swipeRefresh) == null) {
            return;
        }
        if (i <= 0) {
            swipeRefreshLayout.animate().translationY(0.0f).setDuration(120L).start();
        } else {
            final int iMax = Math.max(0, i - i2);
            this.webView.evaluateJavascript("(function(){try{var a=document.activeElement;if(!a||a===document.body)return -1;var t=(a.tagName||'').toLowerCase();if(t!=='input'&&t!=='textarea'&&t!=='select'&&!a.isContentEditable)return -1;var r=a.getBoundingClientRect();return Math.round(r.bottom*100)/100;}catch(e){return -1;}})();", new ValueCallback() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda23
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    this.f$0.lambda$panFocusedFieldAboveKeyboard$17(iMax, (String) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$panFocusedFieldAboveKeyboard$17(int i, String str) {
        String strTrim;
        if (str == null) {
            strTrim = "-1";
        } else {
            try {
                strTrim = str.trim();
            } catch (Exception unused) {
                return;
            }
        }
        double d = Double.parseDouble(strTrim);
        if (d < 0.0d) {
            return;
        }
        float f = getResources().getDisplayMetrics().density;
        this.swipeRefresh.animate().translationY((((int) (d * ((double) f))) + ((int) (24.0f * f))) - (this.swipeRefresh.getHeight() - i) > 0 ? -Math.min(r8, i) : 0.0f).setDuration(120L).start();
    }

    private int statusBarHeightFallback() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private void applySafeArea(int i, int i2, int i3, int i4, int i5) {
        SwipeRefreshLayout swipeRefreshLayout = this.swipeRefresh;
        if (swipeRefreshLayout == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) swipeRefreshLayout.getLayoutParams();
        if (layoutParams.leftMargin != i || layoutParams.topMargin != i2 || layoutParams.rightMargin != i3 || layoutParams.bottomMargin != i4) {
            layoutParams.setMargins(i, i2, i3, i4);
            this.swipeRefresh.setLayoutParams(layoutParams);
        }
        View view = this.topScrim;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2.height != i2) {
                layoutParams2.height = i2;
                this.topScrim.setLayoutParams(layoutParams2);
            }
        }
        View view2 = this.bottomScrim;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
            if (layoutParams3.height != i4) {
                layoutParams3.height = i4;
                this.bottomScrim.setLayoutParams(layoutParams3);
            }
        }
        View view3 = this.leftScrim;
        if (view3 != null) {
            ViewGroup.LayoutParams layoutParams4 = view3.getLayoutParams();
            if (layoutParams4.width != i) {
                layoutParams4.width = i;
                this.leftScrim.setLayoutParams(layoutParams4);
            }
        }
        View view4 = this.rightScrim;
        if (view4 != null) {
            ViewGroup.LayoutParams layoutParams5 = view4.getLayoutParams();
            if (layoutParams5.width != i3) {
                layoutParams5.width = i3;
                this.rightScrim.setLayoutParams(layoutParams5);
            }
        }
    }

    private String dialogTitleFor(String str) {
        try {
            CharSequence charSequenceLoadLabel = getApplicationInfo().loadLabel(getPackageManager());
            if (charSequenceLoadLabel == null || charSequenceLoadLabel.length() <= 0) {
                return null;
            }
            return charSequenceLoadLabel.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    private int dpPx(float f) {
        return Math.round(f * getResources().getDisplayMetrics().density);
    }

    private static class ExitPalette {
        int accentBottom;
        int accentText;
        int accentTop;
        int border;
        float btnRadiusDp;
        int cardBottom;
        float cardRadiusDp;
        int cardTop;
        int exitStroke;
        int exitText;
        int sub;
        int title;

        private ExitPalette() {
            this.cardRadiusDp = 22.0f;
            this.btnRadiusDp = 22.0f;
        }
    }

    private static int mixColor(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.rgb(Math.round((Color.red(i) * f2) + (Color.red(i2) * f)), Math.round((Color.green(i) * f2) + (Color.green(i2) * f)), Math.round((Color.blue(i) * f2) + (Color.blue(i2) * f)));
    }

    private static double lumOf(int i) {
        return (((((double) Color.red(i)) * 0.299d) + (((double) Color.green(i)) * 0.587d)) + (((double) Color.blue(i)) * 0.114d)) / 255.0d;
    }

    private static Integer parseCssColor(String str) {
        if (str == null) {
            return null;
        }
        String strTrim = str.trim();
        if (!strTrim.isEmpty() && !"null".equals(strTrim)) {
            try {
                if (strTrim.startsWith("#")) {
                    return Integer.valueOf(Color.parseColor(strTrim) | ViewCompat.MEASURED_STATE_MASK);
                }
                if (!strTrim.startsWith("rgb")) {
                    return null;
                }
                String[] strArrSplit = strTrim.substring(strTrim.indexOf(40) + 1).split("[^0-9.]+");
                ArrayList arrayList = new ArrayList();
                for (String str2 : strArrSplit) {
                    if (!str2.isEmpty() && !".".equals(str2)) {
                        arrayList.add(Double.valueOf(Double.parseDouble(str2)));
                    }
                }
                if (arrayList.size() < 3) {
                    return null;
                }
                return Integer.valueOf(Color.rgb((int) Math.max(0L, Math.min(255L, Math.round(((Double) arrayList.get(0)).doubleValue()))), (int) Math.max(0L, Math.min(255L, Math.round(((Double) arrayList.get(1)).doubleValue()))), (int) Math.max(0L, Math.min(255L, Math.round(((Double) arrayList.get(2)).doubleValue())))));
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private ExitPalette deriveExitPalette(JSONObject jSONObject) {
        int iHSVToColor;
        int color = Color.parseColor("#14245C");
        try {
            View view = this.topScrim;
            if (view != null && (view.getBackground() instanceof ColorDrawable)) {
                color = ((ColorDrawable) this.topScrim.getBackground()).getColor() | ViewCompat.MEASURED_STATE_MASK;
            }
        } catch (Exception unused) {
        }
        Integer cssColor = jSONObject == null ? null : parseCssColor(jSONObject.optString("bg", null));
        Integer cssColor2 = jSONObject == null ? null : parseCssColor(jSONObject.optString("theme", null));
        Integer cssColor3 = jSONObject == null ? null : parseCssColor(jSONObject.optString("btn", null));
        double dOptDouble = jSONObject != null ? jSONObject.optDouble("btnR", -1.0d) : -1.0d;
        if (cssColor != null) {
            color = cssColor.intValue();
        } else if (cssColor2 != null) {
            color = cssColor2.intValue();
        }
        boolean z = lumOf(color) < 0.5d;
        if (cssColor3 != null && Math.abs(lumOf(cssColor3.intValue()) - lumOf(color)) >= 0.15d) {
            iHSVToColor = cssColor3.intValue();
        } else if (cssColor2 != null && Math.abs(lumOf(cssColor2.intValue()) - lumOf(color)) >= 0.15d) {
            iHSVToColor = cssColor2.intValue();
        } else {
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            float f = fArr[1];
            if (f < 0.12f) {
                iHSVToColor = Color.parseColor(z ? "#F2F2F7" : "#17171C");
            } else {
                fArr[1] = Math.max(f, 0.55f);
                fArr[2] = z ? 0.95f : 0.6f;
                iHSVToColor = Color.HSVToColor(fArr);
            }
        }
        ExitPalette exitPalette = new ExitPalette();
        exitPalette.cardTop = z ? mixColor(color, -1, 0.1f) : color;
        exitPalette.cardBottom = z ? mixColor(color, ViewCompat.MEASURED_STATE_MASK, 0.12f) : mixColor(color, ViewCompat.MEASURED_STATE_MASK, 0.05f);
        exitPalette.title = lumOf(exitPalette.cardTop) < 0.5d ? -1 : Color.parseColor("#14141A");
        exitPalette.sub = mixColor(exitPalette.title, exitPalette.cardTop, 0.35f);
        exitPalette.border = mixColor(iHSVToColor, exitPalette.cardTop, 0.45f);
        exitPalette.accentTop = mixColor(iHSVToColor, -1, 0.12f);
        exitPalette.accentBottom = mixColor(iHSVToColor, ViewCompat.MEASURED_STATE_MASK, 0.12f);
        exitPalette.accentText = lumOf(iHSVToColor) >= 0.55d ? Color.parseColor("#14141A") : -1;
        exitPalette.exitStroke = mixColor(exitPalette.title, exitPalette.cardTop, 0.55f);
        exitPalette.exitText = exitPalette.sub;
        if (dOptDouble >= 0.0d && dOptDouble < 18.0d) {
            float fMax = (float) Math.max(4.0d, Math.min(14.0d, dOptDouble));
            exitPalette.btnRadiusDp = fMax;
            exitPalette.cardRadiusDp = fMax + 8.0f;
        }
        return exitPalette;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showThemedExitDialog(final Runnable runnable) {
        this.exitDialogPending = true;
        final boolean[] zArr = {false};
        Runnable runnable2 = new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda40
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$showThemedExitDialog$18(zArr, runnable);
            }
        };
        try {
            this.webView.evaluateJavascript(EXIT_THEME_JS, new ValueCallback() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda41
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    this.f$0.lambda$showThemedExitDialog$19(zArr, runnable, (String) obj);
                }
            });
            this.webView.postDelayed(runnable2, 350L);
        } catch (Exception unused) {
            runnable2.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showThemedExitDialog$18(boolean[] zArr, Runnable runnable) {
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        presentExitDialog(null, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showThemedExitDialog$19(boolean[] zArr, Runnable runnable, String str) {
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        JSONObject jSONObject = null;
        try {
            Object objNextValue = new JSONTokener(str).nextValue();
            if (objNextValue instanceof String) {
                jSONObject = new JSONObject((String) objNextValue);
            }
        } catch (Exception unused) {
        }
        presentExitDialog(jSONObject, runnable);
    }

    private void presentExitDialog(JSONObject jSONObject, Runnable runnable) {
        this.exitDialogPending = false;
        if (!canShowDialog()) {
            runnable.run();
            return;
        }
        try {
            Dialog dialogBuildExitDialog = buildExitDialog(runnable, deriveExitPalette(jSONObject));
            this.exitDialog = dialogBuildExitDialog;
            dialogBuildExitDialog.show();
        } catch (Exception unused) {
            runnable.run();
        }
    }

    private Dialog buildExitDialog(final Runnable runnable, ExitPalette exitPalette) {
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(1);
        int iMin = Math.min(getResources().getDisplayMetrics().widthPixels - dpPx(48.0f), dpPx(320.0f));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.addView(new SadMascotView(this), new LinearLayout.LayoutParams(dpPx(112.0f), dpPx(72.0f)));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setPadding(dpPx(22.0f), dpPx(22.0f), dpPx(22.0f), dpPx(22.0f));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{exitPalette.cardTop, exitPalette.cardBottom});
        gradientDrawable.setCornerRadius(dpPx(exitPalette.cardRadiusDp));
        gradientDrawable.setStroke(dpPx(1.0f), exitPalette.border);
        linearLayout2.setBackground(gradientDrawable);
        TextView textView = new TextView(this);
        textView.setText(nativeDecryptScreen(2));
        textView.setTextColor(exitPalette.title);
        textView.setTextSize(18.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setGravity(17);
        linearLayout2.addView(textView, new LinearLayout.LayoutParams(-1, -2));
        TextView textView2 = new TextView(this);
        textView2.setText(nativeDecryptScreen(3));
        textView2.setTextColor(exitPalette.sub);
        textView2.setTextSize(14.0f);
        textView2.setGravity(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dpPx(6.0f);
        linearLayout2.addView(textView2, layoutParams);
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = dpPx(22.0f);
        linearLayout2.addView(linearLayout3, layoutParams2);
        TextView textView3 = new TextView(this);
        textView3.setText(nativeDecryptScreen(4));
        textView3.setTextColor(exitPalette.exitText);
        textView3.setTextSize(13.0f);
        textView3.setTypeface(Typeface.DEFAULT_BOLD);
        textView3.setLetterSpacing(0.12f);
        textView3.setGravity(17);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(0);
        gradientDrawable2.setCornerRadius(dpPx(exitPalette.btnRadiusDp));
        gradientDrawable2.setStroke(dpPx(1.0f), exitPalette.exitStroke);
        textView3.setBackground(gradientDrawable2);
        TextView textView4 = new TextView(this);
        textView4.setText(nativeDecryptScreen(5));
        textView4.setTextColor(exitPalette.accentText);
        textView4.setTextSize(13.0f);
        textView4.setTypeface(Typeface.DEFAULT_BOLD);
        textView4.setLetterSpacing(0.12f);
        textView4.setGravity(17);
        GradientDrawable gradientDrawable3 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{exitPalette.accentTop, exitPalette.accentBottom});
        gradientDrawable3.setCornerRadius(dpPx(exitPalette.btnRadiusDp));
        textView4.setBackground(gradientDrawable3);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, dpPx(44.0f), 1.0f);
        layoutParams3.rightMargin = dpPx(6.0f);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, dpPx(44.0f), 1.0f);
        layoutParams4.leftMargin = dpPx(6.0f);
        linearLayout3.addView(textView3, layoutParams3);
        linearLayout3.addView(textView4, layoutParams4);
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda17
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.lambda$buildExitDialog$20(dialog, runnable, view);
            }
        });
        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda18
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialog.dismiss();
            }
        });
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        dialog.setContentView(linearLayout, new ViewGroup.LayoutParams(iMin, -2));
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setLayout(iMin, -2);
            window.setDimAmount(0.6f);
        }
        return dialog;
    }

    static /* synthetic */ void lambda$buildExitDialog$20(Dialog dialog, Runnable runnable, View view) {
        dialog.dismiss();
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean canShowDialog() {
        return (isFinishing() || isDestroyed()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshDialogTheme() {
        try {
            this.webView.postDelayed(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda39
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$refreshDialogTheme$23();
                }
            }, 400L);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$refreshDialogTheme$23() {
        try {
            this.webView.evaluateJavascript(EXIT_THEME_JS, new ValueCallback() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda43
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    this.f$0.lambda$refreshDialogTheme$22((String) obj);
                }
            });
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$refreshDialogTheme$22(String str) {
        try {
            Object objNextValue = new JSONTokener(str).nextValue();
            if (objNextValue instanceof String) {
                this.cachedDialogTheme = new JSONObject((String) objNextValue);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean showJsAlert(String str, String str2, JsResult jsResult) {
        return showThemedJsDialog(0, str2, null, jsResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean showJsConfirm(String str, String str2, JsResult jsResult) {
        return showThemedJsDialog(1, str2, null, jsResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean showJsPrompt(String str, String str2, String str3, JsPromptResult jsPromptResult) {
        return showThemedJsDialog(2, str2, str3, jsPromptResult);
    }

    private boolean showThemedJsDialog(final int i, String str, String str2, final JsResult jsResult) {
        if (!canShowDialog()) {
            jsResult.cancel();
            return true;
        }
        try {
            try {
                ExitPalette exitPaletteDeriveExitPalette = deriveExitPalette(this.cachedDialogTheme);
                final boolean[] zArr = {false};
                final EditText[] editTextArr = {null};
                final Dialog dialog = new Dialog(this);
                dialog.requestWindowFeature(1);
                int iMin = Math.min(getResources().getDisplayMetrics().widthPixels - dpPx(48.0f), dpPx(340.0f));
                LinearLayout linearLayout = new LinearLayout(this);
                linearLayout.setOrientation(1);
                linearLayout.setPadding(dpPx(22.0f), dpPx(22.0f), dpPx(22.0f), dpPx(20.0f));
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{exitPaletteDeriveExitPalette.cardTop, exitPaletteDeriveExitPalette.cardBottom});
                gradientDrawable.setCornerRadius(dpPx(exitPaletteDeriveExitPalette.cardRadiusDp));
                gradientDrawable.setStroke(dpPx(1.0f), exitPaletteDeriveExitPalette.border);
                linearLayout.setBackground(gradientDrawable);
                String strDialogTitleFor = dialogTitleFor(null);
                if (strDialogTitleFor != null) {
                    TextView textView = new TextView(this);
                    textView.setText(strDialogTitleFor);
                    textView.setTextColor(exitPaletteDeriveExitPalette.title);
                    textView.setTextSize(18.0f);
                    textView.setTypeface(Typeface.DEFAULT_BOLD);
                    textView.setSingleLine(true);
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    linearLayout.addView(textView, new LinearLayout.LayoutParams(-1, -2));
                }
                TextView textView2 = new TextView(this);
                String str3 = "";
                textView2.setText(str == null ? "" : str);
                textView2.setTextColor(exitPaletteDeriveExitPalette.sub);
                textView2.setTextSize(15.0f);
                textView2.setLineSpacing(0.0f, 1.15f);
                ScrollView scrollView = new ScrollView(this);
                scrollView.addView(textView2);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.topMargin = dpPx(strDialogTitleFor != null ? 8.0f : 0.0f);
                linearLayout.addView(scrollView, layoutParams);
                if (i == 2) {
                    EditText editText = new EditText(this);
                    editTextArr[0] = editText;
                    editText.setSingleLine(true);
                    if (str2 != null) {
                        str3 = str2;
                    }
                    editText.setText(str3);
                    editText.setSelectAllOnFocus(true);
                    editText.setTextColor(exitPaletteDeriveExitPalette.title);
                    editText.setHintTextColor(exitPaletteDeriveExitPalette.sub);
                    editText.setTextSize(15.0f);
                    editText.setHighlightColor(mixColor(exitPaletteDeriveExitPalette.accentTop, exitPaletteDeriveExitPalette.cardTop, 0.55f));
                    editText.setPadding(dpPx(14.0f), 0, dpPx(14.0f), 0);
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    gradientDrawable2.setColor(mixColor(exitPaletteDeriveExitPalette.cardTop, exitPaletteDeriveExitPalette.title, 0.07f));
                    gradientDrawable2.setCornerRadius(dpPx(exitPaletteDeriveExitPalette.btnRadiusDp));
                    gradientDrawable2.setStroke(dpPx(1.0f), exitPaletteDeriveExitPalette.border);
                    editText.setBackground(gradientDrawable2);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, dpPx(46.0f));
                    layoutParams2.topMargin = dpPx(14.0f);
                    linearLayout.addView(editText, layoutParams2);
                }
                LinearLayout linearLayout2 = new LinearLayout(this);
                linearLayout2.setOrientation(0);
                linearLayout2.setGravity(17);
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams3.topMargin = dpPx(20.0f);
                linearLayout.addView(linearLayout2, layoutParams3);
                TextView textView3 = new TextView(this);
                textView3.setText("OK");
                textView3.setTextColor(exitPaletteDeriveExitPalette.accentText);
                textView3.setTextSize(13.0f);
                textView3.setTypeface(Typeface.DEFAULT_BOLD);
                textView3.setLetterSpacing(0.12f);
                textView3.setGravity(17);
                GradientDrawable gradientDrawable3 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{exitPaletteDeriveExitPalette.accentTop, exitPaletteDeriveExitPalette.accentBottom});
                gradientDrawable3.setCornerRadius(dpPx(exitPaletteDeriveExitPalette.btnRadiusDp));
                textView3.setBackground(gradientDrawable3);
                textView3.setOnClickListener(new View.OnClickListener() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda19
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        MainActivity.lambda$showThemedJsDialog$24(zArr, i, jsResult, editTextArr, dialog, view);
                    }
                });
                if (i != 0) {
                    TextView textView4 = new TextView(this);
                    textView4.setText("CANCEL");
                    textView4.setTextColor(exitPaletteDeriveExitPalette.exitText);
                    textView4.setTextSize(13.0f);
                    textView4.setTypeface(Typeface.DEFAULT_BOLD);
                    textView4.setLetterSpacing(0.12f);
                    textView4.setGravity(17);
                    GradientDrawable gradientDrawable4 = new GradientDrawable();
                    gradientDrawable4.setColor(0);
                    gradientDrawable4.setCornerRadius(dpPx(exitPaletteDeriveExitPalette.btnRadiusDp));
                    gradientDrawable4.setStroke(dpPx(1.0f), exitPaletteDeriveExitPalette.exitStroke);
                    textView4.setBackground(gradientDrawable4);
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda20
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            dialog.cancel();
                        }
                    });
                    LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, dpPx(44.0f), 1.0f);
                    layoutParams4.rightMargin = dpPx(6.0f);
                    linearLayout2.addView(textView4, layoutParams4);
                    LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, dpPx(44.0f), 1.0f);
                    layoutParams5.leftMargin = dpPx(6.0f);
                    linearLayout2.addView(textView3, layoutParams5);
                } else {
                    linearLayout2.addView(textView3, new LinearLayout.LayoutParams(dpPx(140.0f), dpPx(44.0f)));
                }
                dialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda21
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        MainActivity.lambda$showThemedJsDialog$26(zArr, jsResult, dialogInterface);
                    }
                });
                dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda22
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        this.f$0.lambda$showThemedJsDialog$27(zArr, jsResult, dialogInterface);
                    }
                });
                dialog.setContentView(linearLayout, new ViewGroup.LayoutParams(iMin, -2));
                dialog.setCancelable(true);
                dialog.setCanceledOnTouchOutside(i != 2);
                Window window = dialog.getWindow();
                if (window != null) {
                    window.setBackgroundDrawable(new ColorDrawable(0));
                    window.setLayout(iMin, -2);
                    window.setDimAmount(0.6f);
                    if (i == 2) {
                        window.setSoftInputMode(20);
                    }
                }
                dialog.show();
                EditText editText2 = editTextArr[0];
                if (editText2 == null) {
                    return true;
                }
                editText2.requestFocus();
                return true;
            } catch (Exception unused) {
                return true;
            }
            return true;
        } catch (Exception unused2) {
            jsResult.cancel();
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020 A[Catch: Exception -> 0x0023, TRY_LEAVE, TryCatch #0 {Exception -> 0x0023, blocks: (B:7:0x000c, B:9:0x0010, B:10:0x0020), top: B:15:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ void lambda$showThemedJsDialog$24(boolean[] r1, int r2, android.webkit.JsResult r3, android.widget.EditText[] r4, android.app.Dialog r5, android.view.View r6) {
        /*
            r6 = 0
            boolean r0 = r1[r6]
            if (r0 == 0) goto L6
            return
        L6:
            r0 = 1
            r1[r6] = r0
            r1 = 2
            if (r2 != r1) goto L20
            boolean r1 = r3 instanceof android.webkit.JsPromptResult     // Catch: java.lang.Exception -> L23
            if (r1 == 0) goto L20
            android.webkit.JsPromptResult r3 = (android.webkit.JsPromptResult) r3     // Catch: java.lang.Exception -> L23
            r1 = r4[r6]     // Catch: java.lang.Exception -> L23
            android.text.Editable r1 = r1.getText()     // Catch: java.lang.Exception -> L23
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L23
            r3.confirm(r1)     // Catch: java.lang.Exception -> L23
            goto L23
        L20:
            r3.confirm()     // Catch: java.lang.Exception -> L23
        L23:
            r5.dismiss()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.archdroidv1.a0.a0.MainActivity.lambda$showThemedJsDialog$24(boolean[], int, android.webkit.JsResult, android.widget.EditText[], android.app.Dialog, android.view.View):void");
    }

    static /* synthetic */ void lambda$showThemedJsDialog$26(boolean[] zArr, JsResult jsResult, DialogInterface dialogInterface) {
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        try {
            jsResult.cancel();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showThemedJsDialog$27(boolean[] zArr, JsResult jsResult, DialogInterface dialogInterface) {
        if (!zArr[0]) {
            zArr[0] = true;
            try {
                jsResult.cancel();
            } catch (Exception unused) {
            }
        }
        refreshDialogTheme();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enterVideoFullscreen(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        if (this.fsView != null || this.rootLayout == null) {
            try {
                customViewCallback.onCustomViewHidden();
                return;
            } catch (Exception unused) {
                return;
            }
        }
        this.fsView = view;
        this.fsCallback = customViewCallback;
        view.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        this.rootLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
        getWindow().addFlags(128);
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        if (insetsController != null) {
            insetsController.setSystemBarsBehavior(2);
            insetsController.hide(WindowInsetsCompat.Type.systemBars());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void exitVideoFullscreen() {
        View view = this.fsView;
        if (view == null) {
            return;
        }
        WebChromeClient.CustomViewCallback customViewCallback = this.fsCallback;
        this.fsView = null;
        this.fsCallback = null;
        FrameLayout frameLayout = this.rootLayout;
        if (frameLayout != null) {
            frameLayout.removeView(view);
        }
        getWindow().clearFlags(128);
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        if (shouldBeImmersive()) {
            applyImmersiveMode();
        } else if (insetsController != null) {
            insetsController.show(WindowInsetsCompat.Type.systemBars());
        }
        if (customViewCallback != null) {
            try {
                customViewCallback.onCustomViewHidden();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void paintSystemBarScrims(int i) {
        View view = this.topScrim;
        if (view != null) {
            view.setBackgroundColor(i);
        }
        View view2 = this.bottomScrim;
        if (view2 != null) {
            view2.setBackgroundColor(i);
        }
        boolean zIsLightColor = isLightColor(i);
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        if (insetsController != null) {
            insetsController.setAppearanceLightStatusBars(zIsLightColor);
            insetsController.setAppearanceLightNavigationBars(zIsLightColor);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isLightColor(int i) {
        return (((((double) Color.red(i)) * 0.299d) + (((double) Color.green(i)) * 0.587d)) + (((double) Color.blue(i)) * 0.114d)) / 255.0d > 0.6d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean openChatLinkExternally(Uri uri) {
        try {
            String host = uri.getHost();
            if (host == null) {
                return false;
            }
            String lowerCase = host.toLowerCase(Locale.ROOT);
            if (!lowerCase.equals("t.me") && !lowerCase.endsWith(".t.me") && !lowerCase.equals("telegram.me") && !lowerCase.equals("telegram.dog") && !lowerCase.equals("wa.me") && !lowerCase.equals("api.whatsapp.com")) {
                return false;
            }
            startActivity(new Intent("android.intent.action.VIEW", uri));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean handleExternalScheme(Uri uri, WebView webView) {
        String stringExtra;
        Intent intent;
        String scheme = uri.getScheme();
        if (scheme == null) {
            return false;
        }
        String lowerCase = scheme.toLowerCase(Locale.ROOT);
        if (lowerCase.equals(ProxyConfig.MATCH_HTTP) || lowerCase.equals(ProxyConfig.MATCH_HTTPS) || lowerCase.equals("file") || lowerCase.equals("about") || lowerCase.equals("data") || lowerCase.equals("blob") || lowerCase.equals("javascript") || lowerCase.equals("content")) {
            return false;
        }
        try {
            try {
                if (lowerCase.equals("intent")) {
                    intent = Intent.parseUri(uri.toString(), 1);
                    intent.addCategory("android.intent.category.BROWSABLE");
                    intent.setComponent(null);
                    intent.setSelector(null);
                } else {
                    intent = new Intent("android.intent.action.VIEW", uri);
                }
                startActivity(intent);
            } catch (Exception unused) {
                Toast.makeText(this, "No app found to open this link", 0).show();
                return true;
            }
        } catch (Exception unused2) {
            if (lowerCase.equals("intent") && (stringExtra = Intent.parseUri(uri.toString(), 1).getStringExtra("browser_fallback_url")) != null && (stringExtra.startsWith(UrlObfuscator.decode(new int[]{57, 4, 251, 222, 190, 214, 36, 5}, 81)) || stringExtra.startsWith("http://"))) {
                webView.loadUrl(stringExtra);
                return true;
            }
            Toast.makeText(this, "No app found to open this link", 0).show();
            return true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String downloadKey(String str) {
        return str.length() + ":" + str.hashCode();
    }

    private String cleanDownloadName(String str, String str2) {
        String extensionFromMimeType;
        String strTrim = str == null ? "" : str.replaceAll("[\\\\/:*?\"<>|]", "_").trim();
        if (strTrim.length() > 120) {
            strTrim = strTrim.substring(strTrim.length() - 120);
        }
        if (strTrim.isEmpty() || strTrim.equals(".") || strTrim.equals("..")) {
            strTrim = "download";
        }
        if (strTrim.lastIndexOf(46) > 0 || str2 == null || str2.isEmpty() || (extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str2)) == null) {
            return strTrim;
        }
        return strTrim + "." + extensionFromMimeType;
    }

    private void handleInlineDownload(String str, String str2, String str3) {
        byte[] bytes;
        try {
            String strGuessFileName = this.downloadNames.get(downloadKey(str));
            if (!str.startsWith("data:")) {
                if (str3 == null || str3.isEmpty()) {
                    str3 = "";
                }
                if (strGuessFileName == null) {
                    strGuessFileName = URLUtil.guessFileName(str, str2, str3);
                }
                String strCleanDownloadName = cleanDownloadName(strGuessFileName, str3);
                Toast.makeText(this, "Downloading " + strCleanDownloadName + "…", 0).show();
                this.webView.evaluateJavascript("(function(u,n,m){try{var x=new XMLHttpRequest();x.open('GET',u,true);x.responseType='blob';x.onerror=function(){AndroidBridge.blobSaveFailed();};x.onload=function(){try{var b=x.response,CH=786432,off=0;AndroidBridge.blobSaveBegin(n,m||b.type||'');(function next(){if(off>=b.size){AndroidBridge.blobSaveEnd();return;}var r=new FileReader();r.onload=function(){var s=String(r.result);AndroidBridge.blobSaveChunk(s.substring(s.indexOf(',')+1));off+=CH;next();};r.onerror=function(){AndroidBridge.blobSaveFailed();};r.readAsDataURL(b.slice(off,off+CH));})();}catch(e){AndroidBridge.blobSaveFailed();}};x.send();}catch(e){try{AndroidBridge.blobSaveFailed();}catch(_){}}})(" + JSONObject.quote(str) + "," + JSONObject.quote(strCleanDownloadName) + "," + JSONObject.quote(str3) + ");", null);
                return;
            }
            int iIndexOf = str.indexOf(44);
            if (iIndexOf < 0) {
                throw new IllegalArgumentException("bad data URL");
            }
            String strSubstring = str.substring(5, iIndexOf);
            String strSubstring2 = str.substring(iIndexOf + 1);
            String str4 = strSubstring.split(";")[0];
            if (str4.isEmpty()) {
                if (str3 == null || str3.isEmpty()) {
                    str3 = AssetHelper.DEFAULT_MIME_TYPE;
                }
                str4 = str3;
            }
            if (strSubstring.contains(";base64")) {
                if (strSubstring2.indexOf(37) >= 0) {
                    strSubstring2 = Uri.decode(strSubstring2);
                }
                bytes = Base64.decode(strSubstring2, 0);
            } else {
                bytes = Uri.decode(strSubstring2).getBytes("UTF-8");
            }
            if (strGuessFileName == null) {
                strGuessFileName = URLUtil.guessFileName(str, str2, str4);
            }
            String strCleanDownloadName2 = cleanDownloadName(strGuessFileName, str4);
            File fileCreateTempFile = File.createTempFile("dl", ".tmp", getCacheDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            try {
                fileOutputStream.write(bytes);
                fileOutputStream.close();
                finishInlineSave(fileCreateTempFile, strCleanDownloadName2, str4);
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (Exception unused) {
            Toast.makeText(this, "Download failed: could not read this file", 1).show();
            notifyDownloadResult(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishInlineSave(File file, final String str, String str2) {
        final boolean z = false;
        try {
        } catch (Exception unused) {
            file.delete();
        } catch (Throwable th) {
            file.delete();
            throw th;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", str);
            if (str2 == null || str2.isEmpty()) {
                str2 = "application/octet-stream";
            }
            contentValues.put("mime_type", str2);
            contentValues.put("relative_path", Environment.DIRECTORY_DOWNLOADS + "/ArchDroid v1.0.0");
            contentValues.put("is_pending", (Integer) 1);
            ContentResolver contentResolver = getContentResolver();
            Uri uriInsert = contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
            if (uriInsert == null) {
                throw new IOException("MediaStore insert failed");
            }
            OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[65536];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i <= 0) {
                        break;
                    } else {
                        outputStreamOpenOutputStream.write(bArr, 0, i);
                    }
                }
                contentValues.clear();
                contentValues.put("is_pending", (Integer) 0);
                contentResolver.update(uriInsert, contentValues, null, null);
            } finally {
                fileInputStream.close();
                if (outputStreamOpenOutputStream != null) {
                    outputStreamOpenOutputStream.close();
                }
            }
            runOnUiThread(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda42
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$finishInlineSave$28(z, str);
                }
            });
        }
        File file2 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "ArchDroid v1.0.0");
        if (!file2.exists() && !file2.mkdirs()) {
            throw new IOException("mkdirs failed");
        }
        File file3 = new File(file2, str);
        int iLastIndexOf = str.lastIndexOf(46);
        String strSubstring = iLastIndexOf > 0 ? str.substring(0, iLastIndexOf) : str;
        String strSubstring2 = iLastIndexOf > 0 ? str.substring(iLastIndexOf) : "";
        for (int i2 = 1; file3.exists() && i2 < 1000; i2++) {
            file3 = new File(file2, strSubstring + " (" + i2 + ")" + strSubstring2);
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file3);
        FileInputStream fileInputStream2 = new FileInputStream(file);
        try {
            byte[] bArr2 = new byte[65536];
            while (true) {
                int i3 = fileInputStream2.read(bArr2);
                if (i3 <= 0) {
                    break;
                } else {
                    fileOutputStream.write(bArr2, 0, i3);
                }
            }
            fileInputStream2.close();
            fileOutputStream.close();
            MediaScannerConnection.scanFile(this, new String[]{file3.getAbsolutePath()}, null, null);
        } catch (Throwable th2) {
            fileInputStream2.close();
            fileOutputStream.close();
            throw th2;
        }
        file.delete();
        z = true;
        runOnUiThread(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda42
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$finishInlineSave$28(z, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$finishInlineSave$28(boolean z, String str) {
        String str2;
        if (z) {
            str2 = str + " downloaded — find it in your ArchDroid v1.0.0 folder";
        } else {
            str2 = "Download failed: could not save " + str;
        }
        Toast.makeText(this, str2, 1).show();
        notifyDownloadResult(z);
    }

    private void startDownload(String str, String str2, String str3, String str4) {
        if (Build.VERSION.SDK_INT >= 23 && Build.VERSION.SDK_INT <= 28 && checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            this.pendingDownload = new String[]{str, str2, str3, str4};
            requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, STORAGE_PERMISSION_REQUEST_CODE);
            return;
        }
        if (str != null && (str.startsWith("blob:") || str.startsWith("data:"))) {
            handleInlineDownload(str, str3, str4);
            return;
        }
        String strGuessFileName = URLUtil.guessFileName(str, str3, str4);
        String cookie = CookieManager.getInstance().getCookie(str);
        try {
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
            request.addRequestHeader("User-Agent", str2);
            if (cookie != null) {
                request.addRequestHeader("Cookie", cookie);
            }
            request.setTitle(strGuessFileName);
            request.setNotificationVisibility(1);
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, "ArchDroid v1.0.0/" + strGuessFileName);
            request.setAllowedOverMetered(true);
            request.setAllowedOverRoaming(true);
            request.setVisibleInDownloadsUi(true);
            long jEnqueue = ((DownloadManager) getSystemService("download")).enqueue(request);
            this.pendingDownloadId = jEnqueue;
            startDownloadProgressPolling(jEnqueue);
            Toast.makeText(this, "Downloading " + strGuessFileName + "…", 1).show();
        } catch (Exception unused) {
            Toast.makeText(this, "Download failed -- check your connection and try again", 1).show();
            notifyDownloadResult(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleDownloadComplete(long j) {
        Cursor cursorQuery;
        String path;
        DownloadManager downloadManager = (DownloadManager) getSystemService("download");
        if (downloadManager == null || (cursorQuery = downloadManager.query(new DownloadManager.Query().setFilterById(j))) == null) {
            return;
        }
        try {
            if (cursorQuery.moveToFirst()) {
                int columnIndex = cursorQuery.getColumnIndex(NotificationCompat.CATEGORY_STATUS);
                int columnIndex2 = cursorQuery.getColumnIndex("title");
                int columnIndex3 = cursorQuery.getColumnIndex("local_uri");
                int columnIndex4 = cursorQuery.getColumnIndex("reason");
                int i = columnIndex >= 0 ? cursorQuery.getInt(columnIndex) : -1;
                String string = (columnIndex2 < 0 || cursorQuery.getString(columnIndex2) == null) ? "File" : cursorQuery.getString(columnIndex2);
                if (i == 8) {
                    String str = null;
                    String string2 = columnIndex3 >= 0 ? cursorQuery.getString(columnIndex3) : null;
                    String strSubstring = "Downloads";
                    if (string2 != null && (path = Uri.parse(string2).getPath()) != null) {
                        MediaScannerConnection.scanFile(this, new String[]{path}, null, null);
                        String strSubstring2 = path.endsWith("/") ? path.substring(0, path.length() - 1) : path;
                        int iLastIndexOf = strSubstring2.lastIndexOf(47);
                        int iLastIndexOf2 = iLastIndexOf > 0 ? strSubstring2.lastIndexOf(47, iLastIndexOf - 1) : -1;
                        if (iLastIndexOf > 0 && iLastIndexOf2 >= 0) {
                            strSubstring = strSubstring2.substring(iLastIndexOf2 + 1, iLastIndexOf);
                        }
                        str = path;
                    }
                    Toast.makeText(this, string + " downloaded — find it in your " + strSubstring + " folder", 1).show();
                    notifyDownloadResult(true);
                    if (str != null && string != null && string.toLowerCase().endsWith(".apk")) {
                        File file = new File(str);
                        if (file.exists()) {
                            try {
                                requestInstall(FileProvider.getUriForFile(this, getPackageName() + ".fileprovider", file));
                            } catch (Exception unused) {
                            }
                        }
                    }
                } else if (i == 16) {
                    Toast.makeText(this, "Download failed: " + string + " (error " + (columnIndex4 >= 0 ? cursorQuery.getInt(columnIndex4) : -1) + ")", 1).show();
                    notifyDownloadResult(false);
                }
            }
        } finally {
            cursorQuery.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyDownloadResult(final boolean z) {
        runOnUiThread(new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticLambda45
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$notifyDownloadResult$29(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyDownloadResult$29(boolean z) {
        try {
            this.webView.evaluateJavascript("try{if(window.__onNativeDownloadComplete){window.__onNativeDownloadComplete(" + z + ");}}catch(e){}", null);
        } catch (Exception unused) {
        }
    }

    private void startDownloadProgressPolling(final long j) {
        stopDownloadProgressPolling();
        this.progressDownloadId = j;
        Runnable runnable = new Runnable() { // from class: com.archdroidv1.a0.a0.MainActivity.11
            /* JADX WARN: Removed duplicated region for block: B:22:0x0072 A[Catch: all -> 0x0086, Exception -> 0x008d, TRY_LEAVE, TryCatch #2 {Exception -> 0x008d, all -> 0x0086, blocks: (B:9:0x0030, B:11:0x0036, B:13:0x0058, B:16:0x0061, B:20:0x006b, B:22:0x0072), top: B:36:0x0030 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() {
                /*
                    r13 = this;
                    com.archdroidv1.a0.a0.MainActivity r0 = com.archdroidv1.a0.a0.MainActivity.this
                    long r0 = com.archdroidv1.a0.a0.MainActivity.m209$$Nest$fgetprogressDownloadId(r0)
                    long r2 = r2
                    int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                    if (r4 == 0) goto Ld
                    return
                Ld:
                    com.archdroidv1.a0.a0.MainActivity r0 = com.archdroidv1.a0.a0.MainActivity.this
                    java.lang.String r1 = "download"
                    java.lang.Object r0 = r0.getSystemService(r1)
                    android.app.DownloadManager r0 = (android.app.DownloadManager) r0
                    if (r0 == 0) goto L94
                    android.app.DownloadManager$Query r1 = new android.app.DownloadManager$Query
                    r1.<init>()
                    long r2 = r2
                    r4 = 1
                    long[] r5 = new long[r4]
                    r6 = 0
                    r5[r6] = r2
                    android.app.DownloadManager$Query r1 = r1.setFilterById(r5)
                    android.database.Cursor r0 = r0.query(r1)
                    if (r0 == 0) goto L72
                    boolean r1 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L86 java.lang.Exception -> L8d
                    if (r1 == 0) goto L72
                    java.lang.String r1 = "status"
                    int r1 = r0.getColumnIndexOrThrow(r1)     // Catch: java.lang.Throwable -> L86 java.lang.Exception -> L8d
                    int r12 = r0.getInt(r1)     // Catch: java.lang.Throwable -> L86 java.lang.Exception -> L8d
                    java.lang.String r1 = "bytes_so_far"
                    int r1 = r0.getColumnIndexOrThrow(r1)     // Catch: java.lang.Throwable -> L86 java.lang.Exception -> L8d
                    long r8 = r0.getLong(r1)     // Catch: java.lang.Throwable -> L86 java.lang.Exception -> L8d
                    java.lang.String r1 = "total_size"
                    int r1 = r0.getColumnIndexOrThrow(r1)     // Catch: java.lang.Throwable -> L86 java.lang.Exception -> L8d
                    long r10 = r0.getLong(r1)     // Catch: java.lang.Throwable -> L86 java.lang.Exception -> L8d
                    r1 = 8
                    if (r12 != r1) goto L65
                    com.archdroidv1.a0.a0.MainActivity r7 = com.archdroidv1.a0.a0.MainActivity.this     // Catch: java.lang.Throwable -> L86 java.lang.Exception -> L8d
                    r1 = 0
                    int r3 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
                    if (r3 <= 0) goto L61
                    r8 = r10
                L61:
                    com.archdroidv1.a0.a0.MainActivity.m238$$Nest$mnotifyDownloadProgress(r7, r8, r10, r12)     // Catch: java.lang.Throwable -> L86 java.lang.Exception -> L8d
                    goto L69
                L65:
                    r1 = 16
                    if (r12 != r1) goto L6b
                L69:
                    r4 = 0
                    goto L70
                L6b:
                    com.archdroidv1.a0.a0.MainActivity r7 = com.archdroidv1.a0.a0.MainActivity.this     // Catch: java.lang.Throwable -> L86 java.lang.Exception -> L8d
                    com.archdroidv1.a0.a0.MainActivity.m238$$Nest$mnotifyDownloadProgress(r7, r8, r10, r12)     // Catch: java.lang.Throwable -> L86 java.lang.Exception -> L8d
                L70:
                    r6 = r4
                    goto L7e
                L72:
                    com.archdroidv1.a0.a0.MainActivity r1 = com.archdroidv1.a0.a0.MainActivity.this     // Catch: java.lang.Throwable -> L86 java.lang.Exception -> L8d
                    r2 = -1
                    com.archdroidv1.a0.a0.MainActivity.m224$$Nest$fputpendingDownloadId(r1, r2)     // Catch: java.lang.Throwable -> L86 java.lang.Exception -> L8d
                    com.archdroidv1.a0.a0.MainActivity r1 = com.archdroidv1.a0.a0.MainActivity.this     // Catch: java.lang.Throwable -> L86 java.lang.Exception -> L8d
                    com.archdroidv1.a0.a0.MainActivity.m237$$Nest$mnotifyDownloadCancelled(r1)     // Catch: java.lang.Throwable -> L86 java.lang.Exception -> L8d
                L7e:
                    if (r0 == 0) goto L83
                    r0.close()
                L83:
                    if (r6 == 0) goto L9f
                    goto L94
                L86:
                    r1 = move-exception
                    if (r0 == 0) goto L8c
                    r0.close()
                L8c:
                    throw r1
                L8d:
                    if (r0 == 0) goto L9f
                    r0.close()
                    goto L9f
                L94:
                    com.archdroidv1.a0.a0.MainActivity r0 = com.archdroidv1.a0.a0.MainActivity.this
                    android.os.Handler r0 = com.archdroidv1.a0.a0.MainActivity.m197$$Nest$fgetdownloadProgressHandler(r0)
                    r1 = 250(0xfa, double:1.235E-321)
                    r0.postDelayed(r13, r1)
                L9f:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.archdroidv1.a0.a0.MainActivity.AnonymousClass11.run():void");
            }
        };
        this.downloadProgressRunnable = runnable;
        this.downloadProgressHandler.post(runnable);
    }

    private void stopDownloadProgressPolling() {
        this.progressDownloadId = -1L;
        Runnable runnable = this.downloadProgressRunnable;
        if (runnable != null) {
            this.downloadProgressHandler.removeCallbacks(runnable);
            this.downloadProgressRunnable = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyDownloadProgress(long j, long j2, int i) {
        try {
            this.webView.evaluateJavascript("try{if(window.__onNativeDownloadProgress){window.__onNativeDownloadProgress(" + j + "," + j2 + "," + i + ");}}catch(e){}", null);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyDownloadCancelled() {
        try {
            this.webView.evaluateJavascript("try{if(window.__onNativeDownloadComplete){window.__onNativeDownloadComplete(false,'cancelled');}}catch(e){}", null);
        } catch (Exception unused) {
        }
    }

    private void requestInstall(Uri uri) {
        if (Build.VERSION.SDK_INT >= 26 && !getPackageManager().canRequestPackageInstalls()) {
            this.pendingInstallUri = uri;
            Toast.makeText(this, "Allow installs from this app, then it'll continue automatically", 1).show();
            try {
                startActivityForResult(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + getPackageName())), INSTALL_PERMISSION_REQUEST_CODE);
                return;
            } catch (ActivityNotFoundException unused) {
                this.pendingInstallUri = null;
                return;
            }
        }
        launchInstall(uri);
    }

    private void launchInstall(Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(uri, "application/vnd.android.package-archive");
        intent.addFlags(268435457);
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(this, "No installer found -- open the file from your Downloads folder instead", 1).show();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        GeolocationPermissions.Callback callback;
        boolean z;
        PermissionRequest permissionRequest;
        String[] strArr2;
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == STORAGE_PERMISSION_REQUEST_CODE && (strArr2 = this.pendingDownload) != null) {
            this.pendingDownload = null;
            if (iArr.length > 0 && iArr[0] == 0) {
                startDownload(strArr2[0], strArr2[1], strArr2[2], strArr2[3]);
                return;
            } else {
                Toast.makeText(this, "Storage permission is needed to save the download", 1).show();
                notifyDownloadResult(false);
                return;
            }
        }
        if (i == WEB_MEDIA_PERMISSION_REQUEST_CODE && (permissionRequest = this.pendingWebPermissionRequest) != null) {
            this.pendingWebPermissionRequest = null;
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (i2 < iArr.length && iArr[i2] == 0) {
                    if ("android.permission.CAMERA".equals(strArr[i2])) {
                        arrayList.add("android.webkit.resource.VIDEO_CAPTURE");
                    }
                    if ("android.permission.RECORD_AUDIO".equals(strArr[i2])) {
                        arrayList.add("android.webkit.resource.AUDIO_CAPTURE");
                    }
                }
            }
            if (arrayList.isEmpty()) {
                permissionRequest.deny();
                Toast.makeText(this, "Camera/microphone permission is needed for this", 1).show();
                return;
            } else {
                permissionRequest.grant((String[]) arrayList.toArray(new String[0]));
                return;
            }
        }
        if (i != LOCATION_PERMISSION_REQUEST_CODE || (callback = this.pendingGeoCallback) == null) {
            if (i == NOTIFICATION_PERMISSION_REQUEST_CODE) {
                if (iArr.length <= 0 || iArr[0] != 0) {
                    Toast.makeText(this, "Notifications are off for this app -- turn them on in Settings any time", 1).show();
                    return;
                }
                return;
            }
            return;
        }
        String str = this.pendingGeoOrigin;
        this.pendingGeoCallback = null;
        this.pendingGeoOrigin = null;
        int length = iArr.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                z = false;
                break;
            } else {
                if (iArr[i3] == 0) {
                    z = true;
                    break;
                }
                i3++;
            }
        }
        callback.invoke(str, z, false);
        if (z) {
            return;
        }
        Toast.makeText(this, "Location permission is needed for this", 1).show();
    }

    private void createNotificationChannel() {
        NotificationManager notificationManager;
        if (Build.VERSION.SDK_INT >= 26 && (notificationManager = (NotificationManager) getSystemService("notification")) != null) {
            notificationManager.createNotificationChannel(MainActivity$$ExternalSyntheticApiModelOutline0.m("default", "General", 3));
        }
    }

    private void requestNotificationPermissionIfNeeded() {
        if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, NOTIFICATION_PERMISSION_REQUEST_CODE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0076  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onActivityResult(int r4, int r5, android.content.Intent r6) {
        /*
            r3 = this;
            r0 = 51431(0xc8e7, float:7.207E-41)
            r1 = 1
            r2 = 0
            if (r4 != r0) goto L30
            super.onActivityResult(r4, r5, r6)
            android.net.Uri r4 = r3.pendingInstallUri
            if (r4 != 0) goto Lf
            return
        Lf:
            r3.pendingInstallUri = r2
            int r5 = android.os.Build.VERSION.SDK_INT
            r6 = 26
            if (r5 < r6) goto L2c
            android.content.pm.PackageManager r5 = r3.getPackageManager()
            boolean r5 = com.archdroidv1.a0.a0.MainActivity$$ExternalSyntheticApiModelOutline0.m(r5)
            if (r5 == 0) goto L22
            goto L2c
        L22:
            java.lang.String r4 = "Install permission wasn't granted -- open the file from your Downloads folder to install manually"
            android.widget.Toast r4 = android.widget.Toast.makeText(r3, r4, r1)
            r4.show()
            goto L2f
        L2c:
            r3.launchInstall(r4)
        L2f:
            return
        L30:
            r0 = 51426(0xc8e2, float:7.2063E-41)
            if (r4 == r0) goto L39
            super.onActivityResult(r4, r5, r6)
            return
        L39:
            android.webkit.ValueCallback<android.net.Uri[]> r4 = r3.filePathCallback
            if (r4 != 0) goto L3e
            return
        L3e:
            r4 = -1
            if (r5 != r4) goto L76
            if (r6 == 0) goto L76
            android.content.ClipData r4 = r6.getClipData()
            r5 = 0
            if (r4 == 0) goto L67
            android.content.ClipData r4 = r6.getClipData()
            int r4 = r4.getItemCount()
            android.net.Uri[] r0 = new android.net.Uri[r4]
        L54:
            if (r5 >= r4) goto L77
            android.content.ClipData r1 = r6.getClipData()
            android.content.ClipData$Item r1 = r1.getItemAt(r5)
            android.net.Uri r1 = r1.getUri()
            r0[r5] = r1
            int r5 = r5 + 1
            goto L54
        L67:
            android.net.Uri r4 = r6.getData()
            if (r4 == 0) goto L76
            android.net.Uri[] r0 = new android.net.Uri[r1]
            android.net.Uri r4 = r6.getData()
            r0[r5] = r4
            goto L77
        L76:
            r0 = r2
        L77:
            android.webkit.ValueCallback<android.net.Uri[]> r4 = r3.filePathCallback
            r4.onReceiveValue(r0)
            r3.filePathCallback = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.archdroidv1.a0.a0.MainActivity.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        ConnectivityManager.NetworkCallback networkCallback;
        super.onDestroy();
        ConnectivityManager connectivityManager = this.connectivityManager;
        if (connectivityManager != null && (networkCallback = this.networkCallback) != null) {
            try {
                connectivityManager.unregisterNetworkCallback(networkCallback);
            } catch (Exception unused) {
            }
        }
        stopDownloadProgressPolling();
        BroadcastReceiver broadcastReceiver = this.downloadCompleteReceiver;
        if (broadcastReceiver != null) {
            try {
                unregisterReceiver(broadcastReceiver);
            } catch (Exception unused2) {
            }
        }
    }

    private void applyImmersiveMode() {
        try {
            boolean zShouldBeImmersive = shouldBeImmersive();
            if (Build.VERSION.SDK_INT >= 28) {
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                if (attributes.layoutInDisplayCutoutMode != zShouldBeImmersive) {
                    attributes.layoutInDisplayCutoutMode = zShouldBeImmersive ? 1 : 0;
                    getWindow().setAttributes(attributes);
                }
            }
            WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
            WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
            if (insetsController == null) {
                return;
            }
            if (zShouldBeImmersive) {
                insetsController.setSystemBarsBehavior(2);
                insetsController.hide(WindowInsetsCompat.Type.systemBars());
            } else {
                insetsController.show(WindowInsetsCompat.Type.systemBars());
            }
            FrameLayout frameLayout = this.rootLayout;
            if (frameLayout != null) {
                ViewCompat.requestApplyInsets(frameLayout);
            }
        } catch (Exception unused) {
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.fsView == null) {
            applyImmersiveMode();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z && this.fsView == null && shouldBeImmersive()) {
            applyImmersiveMode();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        try {
            CookieManager.getInstance().flush();
        } catch (Exception unused) {
        }
        this.backgroundedAtMillis = System.currentTimeMillis();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        WebView webView;
        super.onResume();
        if (shouldBeImmersive()) {
            applyImmersiveMode();
        }
        if (this.backgroundedAtMillis != 0 && System.currentTimeMillis() - this.backgroundedAtMillis > STALE_RELOAD_THRESHOLD_MS && (webView = this.webView) != null) {
            webView.getSettings().setCacheMode(2);
            this.webView.reload();
            this.webView.getSettings().setCacheMode(1);
        }
        this.backgroundedAtMillis = 0L;
    }
}
