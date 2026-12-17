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
                "1、为保证安全合法使用，关闭部分软件和功能，如需安装指定游戏请跟客服明确。\n" +
                "2、不要对外提供任何个人账号、密码和信息。\n" +
                "3、部分重要密码界面(锁屏、系统、转账、金融等)禁止使用会黑屏，可回退退出。\n" +
                "4、设备购买、服务及回收等问题请咨询客服。\n\n" +
                "注意事项\n" +
				"1、添加的设备均为全新系统真实设备，不要对设置进行随意更改，避免断连。\n" +
				"2、每日0点设备会重启一次，网络配置中等，会出现偶尔延迟情况，不影响使用。\n" +
				"3、维护人员会实时监控，出现问题会尽快恢复，请耐心等待，可跟客服及时反馈。\n" +
				"4、用户连接为唯一操作端，会中断其他所有服务，退出连接后恢复。\n" +
				"5、每台设备请使用同一账号，大部分游戏不支持频繁切换登录账号。\n" +
                "6、游戏会不定时要求重新登录，请按时检查保持登录状态(每3-5天最佳)，主要是第一页。\n" +
                "7、如后期嫌自行登录游戏麻烦，可不退出登录用的账号。";
				"8、游戏福利跳转到不可使用软件，也算正常跳转，等待返回即可。";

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
