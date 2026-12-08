package com.example.usernotice;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.graphics.Color;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        TextView tv = findViewById(R.id.tv_content);

        String content = "用户须知\n" +
                "1、为保证安全合法使用，关闭部分软件和功能。\n" +
                "2、不要对外提供任何个人账号、密码和信息。\n" +
                "3、部分重要密码界面禁止使用会黑屏，可回退退出。\n" +
                "4、设备购买、服务及回收等问题请咨询客服。\n\n" +
                "注意事项\n" +
                "1、用户连接会中断其他所有服务，退出连接后恢复。\n" +
                "2、游戏会不定时掉登录，请按时检查保持登录(每3-5天最佳)。\n" +
                "3、如嫌自行登录麻烦，可不退出登录游戏用的个人账号。";

        SpannableStringBuilder ssb = new SpannableStringBuilder(content);
        String raw = content;

        int idx1 = raw.indexOf("用户须知");
        if (idx1 != -1) {
            ssb.setSpan(new AbsoluteSizeSpan(24, true), idx1, idx1 + 4, 0);
        }
        int idx2 = raw.indexOf("注意事项");
        if (idx2 != -1) {
            ssb.setSpan(new AbsoluteSizeSpan(24, true), idx2, idx2 + 4, 0);
        }
        ssb.setSpan(new ForegroundColorSpan(Color.BLACK), 0, raw.length(), 0);

        tv.setText(ssb);
    }
}
