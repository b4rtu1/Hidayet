package com.hidayet.app;

import android.Manifest;
import android.app.Activity;
import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.webkit.GeolocationPermissions;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

import org.json.JSONObject;
import java.util.Calendar;

import com.google.android.libraries.ads.mobile.sdk.MobileAds;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.banner.AdView;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdRequest;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;

public final class MainActivity extends Activity {
    private static final String APP_URL = "https://b4rtu1.github.io/Hidayet/";
    private static final int LOCATION_REQUEST = 401;
    private static final int NOTIFICATION_REQUEST = 402;
    private static final String CHANNEL_ONGOING = "hidayet_prayer_ongoing";
    private static final int ONGOING_NOTIF_ID = 1001;
    private static final String TEST_BANNER_ID = "ca-app-pub-2154658219012986/2636244803";

    private WebView webView;
    private AdView adView;
    private GeolocationPermissions.Callback pendingGeoCallback;
    private String pendingGeoOrigin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestNotificationPermissionIfNeeded();

        getWindow().setStatusBarColor(Color.rgb(246, 247, 242));
        getWindow().setNavigationBarColor(Color.rgb(246, 247, 242));
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);

        webView = new WebView(this);
        webView.setBackgroundColor(Color.rgb(246, 247, 242));
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setGeolocationEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri uri = request.getUrl();
                if ("https".equalsIgnoreCase(uri.getScheme())
                        && "b4rtu1.github.io".equalsIgnoreCase(uri.getHost())) {
                    return false;
                }
                if ("https".equalsIgnoreCase(uri.getScheme())
                        || "http".equalsIgnoreCase(uri.getScheme())
                        || "mailto".equalsIgnoreCase(uri.getScheme())) {
                    try {
                        startActivity(new Intent(Intent.ACTION_VIEW, uri));
                    } catch (android.content.ActivityNotFoundException ignored) {
                        Toast.makeText(MainActivity.this, "Bağlantı açılamadı.", Toast.LENGTH_SHORT).show();
                    }
                }
                return true;
            }
        });

        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onGeolocationPermissionsShowPrompt(String origin, GeolocationPermissions.Callback callback) {
                if (!APP_URL.startsWith(origin)) {
                    callback.invoke(origin, false, false);
                    return;
                }
                if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M
                        || (checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED
                        || checkSelfPermission(Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED)) {
                    callback.invoke(origin, true, false);
                    return;
                }
                pendingGeoOrigin = origin;
                pendingGeoCallback = callback;
                requestPermissions(new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION}, LOCATION_REQUEST);
            }
        });

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setBackgroundColor(Color.rgb(246, 247, 242));
        layout.addView(webView, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f));

        adView = new AdView(this);
        adView.setBackgroundColor(Color.rgb(246, 247, 242));
        LinearLayout.LayoutParams adLayout = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        adLayout.gravity = Gravity.CENTER_HORIZONTAL;
        layout.addView(adView, adLayout);
        setContentView(layout);
        webView.addJavascriptInterface(new HidayetBridge(), "HidayetAndroid");
        webView.loadUrl(APP_URL);
        initializeAds();
    }

    private void requestNotificationPermissionIfNeeded() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU
                && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, NOTIFICATION_REQUEST);
        }
    }

    private final class HidayetBridge {
        @JavascriptInterface
        public void updatePrayerTimes(String timingsJson) {
            runOnUiThread(() -> handlePrayerTimes(timingsJson));
        }
    }

    private static String cleanTime(String raw) {
        if (raw == null) return "--:--";
        String s = raw.trim();
        int sp = s.indexOf(' ');
        return sp > 0 ? s.substring(0, sp) : s;
    }

    private void handlePrayerTimes(String timingsJson) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU
                && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            return;
        }
        try {
            JSONObject obj = new JSONObject(timingsJson);
            String fajr = cleanTime(obj.optString("Fajr"));
            String sunrise = cleanTime(obj.optString("Sunrise"));
            String dhuhr = cleanTime(obj.optString("Dhuhr"));
            String asr = cleanTime(obj.optString("Asr"));
            String maghrib = cleanTime(obj.optString("Maghrib"));
            String isha = cleanTime(obj.optString("Isha"));

            showOngoingPrayerNotification(fajr, sunrise, dhuhr, asr, maghrib, isha);

            scheduleAlert(2101, fajr, 0, "İmsak vakti girdi", "İmsak: " + fajr);
            scheduleAlert(2102, sunrise, 0, "Güneş vakti girdi", "Güneş: " + sunrise);
            scheduleAlert(2103, dhuhr, 0, "Öğle vakti girdi", "Öğle: " + dhuhr);
            scheduleAlert(2104, asr, 0, "İkindi vakti girdi", "İkindi: " + asr);
            scheduleAlert(2105, maghrib, 0, "Akşam vakti girdi", "Akşam: " + maghrib);
            scheduleAlert(2106, isha, 0, "Yatsı vakti girdi", "Yatsı: " + isha);

            // Keraat vaktine 30 dakika kala uyarılar
            scheduleAlert(2201, sunrise, -30, "Keraate 30 dk kaldı", "Güneş doğmasına 30 dakika kaldı (" + sunrise + ").");
            scheduleAlert(2202, dhuhr, -30, "Keraate 30 dk kaldı", "Öğle vaktine / zeval keraatine 30 dakika kaldı (" + dhuhr + ").");
            scheduleAlert(2203, maghrib, -30, "Keraate 30 dk kaldı", "Akşam vaktine 30 dakika kaldı (" + maghrib + ").");
        } catch (Exception e) {
            android.util.Log.e("HidayetNotif", "Failed to handle prayer times", e);
        }
    }

    private void showOngoingPrayerNotification(String fajr, String sunrise, String dhuhr, String asr, String maghrib, String isha) {
        NotificationManager nm = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        if (nm == null) return;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel ch = new NotificationChannel(
                    CHANNEL_ONGOING,
                    "Günlük Namaz Vakitleri",
                    NotificationManager.IMPORTANCE_LOW
            );
            ch.setDescription("Bildirim çubuğunda günlük vakitleri kalıcı olarak gösterir.");
            nm.createNotificationChannel(ch);
        }

        Intent openIntent = new Intent(this, MainActivity.class);
        PendingIntent contentIntent = PendingIntent.getActivity(
                this,
                ONGOING_NOTIF_ID,
                openIntent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        String summary = "İmsak " + fajr + " • Güneş " + sunrise + " • Öğle " + dhuhr
                + " • İkindi " + asr + " • Akşam " + maghrib + " • Yatsı " + isha;

        Notification.Builder builder = Build.VERSION.SDK_INT >= Build.VERSION_CODES.O
                ? new Notification.Builder(this, CHANNEL_ONGOING)
                : new Notification.Builder(this);

        builder.setSmallIcon(R.drawable.notification_mark)
                .setColor(Color.rgb(36, 87, 71))
                .setCustomContentView(PrayerNotificationViews.compact(
                        this, "Bugünün vakitleri", summary))
                .setCustomBigContentView(PrayerNotificationViews.expanded(
                        this, "Bugünün namaz vakitleri", summary))
                .setContentTitle("Hidayet · Günlük Vakitler")
                .setContentText(summary)
                .setStyle(new Notification.BigTextStyle().bigText(summary))
                .setOngoing(true)
                .setOnlyAlertOnce(true)
                .setContentIntent(contentIntent);

        nm.notify(ONGOING_NOTIF_ID, builder.build());
    }

    private void scheduleAlert(int id, String timeStr, int offsetMinutes, String title, String text) {
        if (timeStr == null || !timeStr.contains(":")) return;
        String[] parts = timeStr.split(":");
        int h = Integer.parseInt(parts[0].trim());
        int m = Integer.parseInt(parts[1].trim());
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, h);
        cal.set(Calendar.MINUTE, m);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        cal.add(Calendar.MINUTE, offsetMinutes);
        if (cal.getTimeInMillis() <= System.currentTimeMillis()) return;

        AlarmManager am = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
        if (am == null) return;
        Intent intent = new Intent(this, PrayerAlarmReceiver.class);
        intent.putExtra(PrayerAlarmReceiver.EXTRA_ID, id);
        intent.putExtra(PrayerAlarmReceiver.EXTRA_TITLE, title);
        intent.putExtra(PrayerAlarmReceiver.EXTRA_TEXT, text);
        PendingIntent pi = PendingIntent.getBroadcast(
                this,
                id,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, cal.getTimeInMillis(), pi);
            } else {
                am.setExact(AlarmManager.RTC_WAKEUP, cal.getTimeInMillis(), pi);
            }
        } catch (SecurityException ignored) {
            am.set(AlarmManager.RTC_WAKEUP, cal.getTimeInMillis(), pi);
        }
    }

    private void initializeAds() {
        new Thread(() -> MobileAds.initialize(
                this,
                new InitializationConfig.Builder("ca-app-pub-2154658219012986~5262408144").build(),
                status -> runOnUiThread(() -> loadBannerAd()))).start();
    }

    private void loadBannerAd() {
        if (adView == null || isFinishing() || isDestroyed()) return;
        DisplayMetrics metrics = getResources().getDisplayMetrics();
        int widthDp = (int) (metrics.widthPixels / metrics.density);
        AdSize adSize = AdSize.getLargeAnchoredAdaptiveBannerAdSize(this, widthDp);
        BannerAdRequest request = new BannerAdRequest.Builder(TEST_BANNER_ID, adSize).build();
        adView.loadAd(request, new com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback<com.google.android.libraries.ads.mobile.sdk.banner.BannerAd>() {
            @Override
            public void onAdLoaded(com.google.android.libraries.ads.mobile.sdk.banner.BannerAd bannerAd) {
                // The SDK displays the loaded banner in adView.
            }

            @Override
            public void onAdFailedToLoad(com.google.android.libraries.ads.mobile.sdk.common.LoadAdError error) {
                android.util.Log.w("HidayetAds", "Banner failed to load: " + error);
            }
        });
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == NOTIFICATION_REQUEST) {
            boolean allowed = false;
            for (int i = 0; i < permissions.length; i++) {
                if (Manifest.permission.POST_NOTIFICATIONS.equals(permissions[i])
                        && i < grantResults.length
                        && grantResults[i] == PackageManager.PERMISSION_GRANTED) {
                    allowed = true;
                    break;
                }
            }
            if (allowed) {
                if (webView != null) {
                    webView.reload();
                }
            }
            return;
        }

        if (requestCode == LOCATION_REQUEST && pendingGeoCallback != null) {
            boolean allowed = false;
            for (int result : grantResults) {
                if (result == PackageManager.PERMISSION_GRANTED) {
                    allowed = true;
                    break;
                }
            }
            pendingGeoCallback.invoke(pendingGeoOrigin, allowed, false);
            pendingGeoCallback = null;
            pendingGeoOrigin = null;
            if (!allowed) Toast.makeText(this, "Kıble ve vakitler için konum izni gerekli.", Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public void onBackPressed() {
        if (webView != null) {
            webView.evaluateJavascript("(()=>{const b=document.querySelector('.page.active-page [data-back]');if(b){b.click();return 1}return 0})()", value -> {
                if (!"1".equals(value)) super.onBackPressed();
            });
            return;
        }
        super.onBackPressed();
    }

    @Override
    protected void onDestroy() {
        if (webView != null) {
            webView.stopLoading();
            webView.destroy();
        }
        if (adView != null) {
            adView.destroy();
            adView = null;
        }
        super.onDestroy();
    }
}
