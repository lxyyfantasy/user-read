package com.example.usernotice;

import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class MainActivity extends AppCompatActivity {

    private static final String ENDPOINT = "http://47.93.11.7:21120/userread";
	private static final String LAST_FETCH_DATE = "last_fetch_date";
    private static final String FILE_NAME = "userread.txt";
    private static final String TITLE = "用户须知";

    private TextView tv;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    private final String FALLBACK =
            "1、为保证安全合法使用，关闭部分软件和功能，如需安装指定游戏请跟客服明确。\n" +
            "2、不要对外提供任何个人账号、密码和信息。\n" +
            "3、部分重要密码界面(锁屏、系统、转账、金融等)禁止使用会黑屏，可回退退出。\n" +
            "4、设备购买、服务及回收等问题请咨询客服。\n" +
            "5、添加的设备均为全新系统真实设备，不要对设置进行随意更改，避免断连。\n" +
            "6、每日0点设备会重启一次，网络配置中等，会出现偶尔延迟情况，不影响使用。\n" +
            "7、维护人员会实时监控，出现问题会尽快恢复，请耐心等待，可跟客服及时反馈。\n" +
            "8、用户连接为唯一操作端，会中断其他所有服务，退出连接后恢复。\n" +
            "9、每台设备请使用同一账号，大部分游戏不支持频繁切换登录账号。\n" +
            "10、游戏会不定时要求重新登录，请按时检查保持登录状态(每3-5天最佳)，主要是第一页。\n" +
            "11、如后期嫌自行登录游戏麻烦，可不退出登录用的账号。\n" +
            "12、游戏福利跳转到不可使用软件，也算正常跳转，等待返回即可。";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tv = findViewById(R.id.tv_content);

        String local = readLocal();
        if (local == null || local.trim().isEmpty()) {
            local = FALLBACK;
            writeLocal(local);
        }
        render(local);

        String today = todayStr();
        String last = getSharedPreferences("notice", MODE_PRIVATE).getString(LAST_FETCH_DATE, "");
        if (!today.equals(last)) {
            new Thread(this::fetchRemote).start();
        }
    }

    private File localFile() {
        return new File(getFilesDir(), FILE_NAME);
    }

    private String readLocal() {
        File f = localFile();
        if (!f.exists()) return null;
        try (BufferedReader r = new BufferedReader(
                new InputStreamReader(new FileInputStream(f), "UTF-8"))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = r.readLine()) != null) {
                if (sb.length() > 0) sb.append("\n");
                sb.append(line);
            }
            return sb.toString();
        } catch (Exception e) {
            return null;
        }
    }

    private void writeLocal(String content) {
        try (FileOutputStream fos = new FileOutputStream(localFile())) {
            fos.write(content.getBytes("UTF-8"));
        } catch (Exception ignored) {
        }
    }

    private void fetchRemote() {
        HttpURLConnection conn = null;
        try {
            URL url = new URL(ENDPOINT);
            conn = (HttpURLConnection) url.openConnection();
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);
            conn.setUseCaches(false);
            conn.setRequestMethod("GET");

            if (conn.getResponseCode() != 200) return;

            InputStream in = conn.getInputStream();
            BufferedReader r = new BufferedReader(new InputStreamReader(in, "UTF-8"));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = r.readLine()) != null) {
                if (sb.length() > 0) sb.append("\n");
                sb.append(line);
            }
            r.close();

            String remote = sb.toString();
            if (remote.trim().isEmpty()) return;

            writeLocal(remote);
			getSharedPreferences("notice", MODE_PRIVATE)
                    .edit()
                    .putString(LAST_FETCH_DATE, todayStr())
                    .apply();
            mainHandler.post(() -> render(remote));
        } catch (Exception ignored) {
        } finally {
            if (conn != null) conn.disconnect();
        }
    }

    private String todayStr() {
        return new java.text.SimpleDateFormat("yyyyMMdd", java.util.Locale.US).format(new java.util.Date());
    }

    private void render(String body) {
        body = body.trim();
        if (body.startsWith(TITLE)) {
            body = body.substring(TITLE.length()).trim();
        }
        String full = TITLE + "\n" + body;

        SpannableStringBuilder ssb = new SpannableStringBuilder(full);
        int idx = full.indexOf(TITLE);
        if (idx != -1) {
            ssb.setSpan(new AbsoluteSizeSpan(24, true), idx, idx + TITLE.length(), 0);
        }
        ssb.setSpan(new ForegroundColorSpan(Color.BLACK), 0, full.length(), 0);
        tv.setText(ssb);
    }
}